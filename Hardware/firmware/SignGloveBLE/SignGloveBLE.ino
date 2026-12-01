/*
  SignGlove sensor + BLE speech streamer, C1.1
  ESP32-C3 SuperMini / Arduino-ESP32 core 3.x / NimBLE-Arduino 2.x

  Streams five flex sensors and two MPU6050s to Android while receiving 16 kHz
  mono PCM speech over BLE and playing it continuously through MAX98357A I2S.

  Changes in rev 2:
  - WHO_AM_I check no longer requires exactly 0x68 (many GY-521 clones report 0x70/0x71/0x72/0x98).
  - Startup I2C scan and WHO_AM_I printout on Serial to help diagnose wiring.
  - I2C clock lowered to 100 kHz for reliability on glove wiring.
  - An IMU that fails a read is no longer "missing" forever; it is retried and re-initialised.
  - Startup printout of all five flex readings.
*/
#include <Arduino.h>
#include <Wire.h>
#include <NimBLEDevice.h>
#include <esp_mac.h>  // Declares esp_read_mac() and ESP_MAC_BT in Arduino-ESP32 core 3.x
#include <driver/i2s_std.h>
#include "pins.h"
#include "audio_config.h"

static constexpr uint8_t FLEX_PINS[5] = { 0, 1, 2, 3, 4 };  // thumb, index, middle, ring, pinky
static constexpr uint8_t PIN_SDA = 8;
static constexpr uint8_t PIN_SCL = 9;
static constexpr uint8_t IMU1_ADDR = 0x68;
static constexpr uint8_t IMU2_ADDR = 0x69;
static constexpr uint32_t SAMPLE_PERIOD_MS = 20;  // 50 Hz

static constexpr char SERVICE_UUID[] = "7d5a0001-3b6e-4f1a-9c2d-5e8a1b4c7f90";
static constexpr char SENSOR_UUID[] = "7d5a0002-3b6e-4f1a-9c2d-5e8a1b4c7f90";
static constexpr char CONTROL_UUID[] = "7d5a0003-3b6e-4f1a-9c2d-5e8a1b4c7f90";
static constexpr char STATUS_UUID[] = "7d5a0004-3b6e-4f1a-9c2d-5e8a1b4c7f90";
static constexpr char AUDIO_UUID[] = "7d5a0005-3b6e-4f1a-9c2d-5e8a1b4c7f90";

// Wire fields are little-endian on ESP32-C3. Packed sizes match Hardware Guide A.4/A.6.
#pragma pack(push, 1)
struct SensorPacket {
  uint16_t seq;
  uint32_t t_ms;
  uint16_t flex_mv[5];
  int16_t imu1[6];  // ax, ay, az, gx, gy, gz; raw MPU6050 LSB
  int16_t imu2[6];
};
struct StatusPacket {
  uint8_t type;         // 0x01 = status
  uint16_t battery_mv;  // 0 until battery divider is connected
  uint8_t battery_pct;
  uint8_t mode;         // 0 IDLE, 1 SIGN
  uint8_t flags;        // bit 0 IMU1 OK, bit 1 IMU2 OK
  uint16_t audio_free;  // free bytes in PCM ring buffer
  uint8_t fw_major;
  uint8_t fw_minor;
  uint8_t caps;  // bit 0: BLE PCM playback available
};
#pragma pack(pop)
static_assert(sizeof(SensorPacket) == 40, "C1.0 SENSOR packet must be 40 bytes");
static_assert(sizeof(StatusPacket) == 11, "C1.0 STATUS packet must be 11 bytes");

NimBLECharacteristic *sensorCharacteristic = nullptr;
NimBLECharacteristic *statusCharacteristic = nullptr;
NimBLECharacteristic *audioCharacteristic = nullptr;
volatile bool sensorsRunning = false;
volatile bool phoneConnected = false;
volatile bool statusRequested = false;
bool imu1Ok = false;
bool imu2Ok = false;
uint8_t imu1Fails = 0;
uint8_t imu2Fails = 0;
uint16_t sequenceNumber = 0;

// Single producer (NimBLE write callback), single consumer (I2S task).
static uint8_t audioRing[AUDIO_RING_BYTES];
static volatile uint32_t ringRead = 0, ringWrite = 0;
static portMUX_TYPE audioMux = portMUX_INITIALIZER_UNLOCKED;
static volatile bool audioEnableRequested = false, audioStopRequested = false;
static volatile uint32_t audioPackets = 0, audioGaps = 0, audioBadPackets = 0;
static volatile uint32_t audioOverruns = 0, audioUnderruns = 0, i2sErrors = 0;
static uint32_t lastAudioSequence = 0;
static bool haveAudioSequence = false;
static i2s_chan_handle_t txChannel = nullptr;

static uint32_t ringUsed() {
  uint32_t r, w;
  portENTER_CRITICAL(&audioMux); r = ringRead; w = ringWrite; portEXIT_CRITICAL(&audioMux);
  return w - r;
}
static void clearAudioRing() {
  portENTER_CRITICAL(&audioMux); ringRead = ringWrite = 0; portEXIT_CRITICAL(&audioMux);
}
static bool queueAudio(const uint8_t *data, size_t len) {
  bool accepted = false;
  portENTER_CRITICAL(&audioMux);
  const uint32_t used = ringWrite - ringRead;
  if (len <= AUDIO_RING_BYTES - used) {
    for (size_t i = 0; i < len; ++i) audioRing[(ringWrite + i) % AUDIO_RING_BYTES] = data[i];
    ringWrite += len; accepted = true;
  }
  portEXIT_CRITICAL(&audioMux);
  return accepted;
}
static size_t popAudio(uint8_t *dst, size_t len) {
  size_t n = 0;
  portENTER_CRITICAL(&audioMux);
  const uint32_t available = ringWrite - ringRead;
  n = available < len ? available : len;
  for (size_t i = 0; i < n; ++i) dst[i] = audioRing[(ringRead + i) % AUDIO_RING_BYTES];
  ringRead += n;
  portEXIT_CRITICAL(&audioMux);
  return n;
}

static void audioTask(void *) {
  pinMode(PIN_AUDIO_SD, OUTPUT);
  digitalWrite(PIN_AUDIO_SD, LOW);  // hardware mute while configuring I2S
  i2s_chan_config_t chan = I2S_CHANNEL_DEFAULT_CONFIG(I2S_NUM_0, I2S_ROLE_MASTER);
  chan.dma_desc_num = 8; chan.dma_frame_num = 256; chan.auto_clear = true;
  esp_err_t err = i2s_new_channel(&chan, &txChannel, nullptr);
  if (err == ESP_OK) {
    i2s_std_config_t cfg = {};
    cfg.clk_cfg = I2S_STD_CLK_DEFAULT_CONFIG(AUDIO_SAMPLE_RATE);
    cfg.slot_cfg = I2S_STD_PHILIPS_SLOT_DEFAULT_CONFIG(I2S_DATA_BIT_WIDTH_16BIT, I2S_SLOT_MODE_MONO);
    cfg.slot_cfg.slot_mask = I2S_STD_SLOT_LEFT;
    cfg.gpio_cfg.mclk = I2S_GPIO_UNUSED; cfg.gpio_cfg.bclk = (gpio_num_t)PIN_I2S_BCLK;
    cfg.gpio_cfg.ws = (gpio_num_t)PIN_I2S_LRC; cfg.gpio_cfg.dout = (gpio_num_t)PIN_I2S_DIN;
    cfg.gpio_cfg.din = I2S_GPIO_UNUSED; cfg.gpio_cfg.invert_flags = {};
    err = i2s_channel_init_std_mode(txChannel, &cfg);
    if (err == ESP_OK) err = i2s_channel_enable(txChannel);
  }
  if (err != ESP_OK) { ++i2sErrors; Serial.printf("I2S init failed: %d\n", (int)err); vTaskDelete(nullptr); }
  static int16_t samples[AUDIO_FRAME_SAMPLES];
  static uint8_t pcmBytes[AUDIO_FRAME_SAMPLES * 2];
  bool ampOn = false, playbackStarted = false;
  int32_t gainQ8 = 0;
  int16_t lastOutput = 0;
  uint32_t lastReport = millis();
  for (;;) {
    if (audioStopRequested) {
      audioStopRequested = false;
      if (ampOn && lastOutput != 0) {
        for (size_t i = 0; i < AUDIO_FRAME_SAMPLES; ++i) {
          const int32_t remaining = (int32_t)(AUDIO_FRAME_SAMPLES - i);
          samples[i] = (int16_t)(((int32_t)lastOutput * remaining) / AUDIO_FRAME_SAMPLES);
        }
        size_t faded = 0;
        if (i2s_channel_write(txChannel, samples, sizeof(samples), &faded, pdMS_TO_TICKS(30)) != ESP_OK || faded != sizeof(samples)) ++i2sErrors;
      }
      clearAudioRing(); audioEnableRequested = false; playbackStarted = false; gainQ8 = 0; lastOutput = 0;
      if (ampOn) { digitalWrite(PIN_AUDIO_SD, LOW); ampOn = false; }
    }
    if (audioEnableRequested && !ampOn && ringUsed() >= AUDIO_START_BYTES) {
      digitalWrite(PIN_AUDIO_SD, HIGH); ampOn = true;
    }
    if (!ampOn || (!playbackStarted && ringUsed() < AUDIO_START_BYTES)) { vTaskDelay(pdMS_TO_TICKS(2)); continue; }
    playbackStarted = true;
    const size_t got = popAudio(pcmBytes, sizeof(pcmBytes));
    if (got < sizeof(pcmBytes)) { memset(pcmBytes + got, 0, sizeof(pcmBytes) - got); ++audioUnderruns; }
    for (size_t i = 0; i < AUDIO_FRAME_SAMPLES; ++i) {
      const uint16_t raw = (uint16_t)pcmBytes[i * 2] | ((uint16_t)pcmBytes[i * 2 + 1] << 8);
      int32_t s = (int16_t)raw;
      if (gainQ8 < AUDIO_VOLUME_Q8) ++gainQ8;  // smooth 128-sample fade-in
      s = (s * gainQ8) >> 8;
      if (s > AUDIO_LIMITER_PEAK) s = AUDIO_LIMITER_PEAK;
      if (s < -AUDIO_LIMITER_PEAK) s = -AUDIO_LIMITER_PEAK;
      samples[i] = (int16_t)s;
    }
    lastOutput = samples[AUDIO_FRAME_SAMPLES - 1];
    size_t written = 0;
    err = i2s_channel_write(txChannel, samples, sizeof(samples), &written, pdMS_TO_TICKS(30));
    if (err != ESP_OK || written != sizeof(samples)) ++i2sErrors;
    if (millis() - lastReport >= 5000) {
      Serial.printf("AUDIO pkts=%lu gaps=%lu bad=%lu overrun=%lu underrun=%lu ring=%lu i2sErr=%lu heap=%lu\n",
        (unsigned long)audioPackets, (unsigned long)audioGaps, (unsigned long)audioBadPackets,
        (unsigned long)audioOverruns, (unsigned long)audioUnderruns, (unsigned long)ringUsed(),
        (unsigned long)i2sErrors, (unsigned long)ESP.getFreeHeap());
      lastReport = millis();
    }
  }
}

class AudioCallbacks : public NimBLECharacteristicCallbacks {
  void onWrite(NimBLECharacteristic *characteristic, NimBLEConnInfo &info) override {
    (void)info;
    const NimBLEAttValue value = characteristic->getValue();
    const size_t len = value.length();
    if (len <= 4 || len > BLE_ATT_PAYLOAD_MAX || ((len - 4) & 1)) { ++audioBadPackets; return; }
    const uint8_t *p = value.data();
    const uint32_t seq = (uint32_t)p[0] | ((uint32_t)p[1] << 8) | ((uint32_t)p[2] << 16) | ((uint32_t)p[3] << 24);
    if (haveAudioSequence) {
      const uint32_t delta = seq - lastAudioSequence;
      if (delta == 0 || delta > 0x7fffffffUL) { ++audioBadPackets; return; }
      if (delta > 1) audioGaps += delta - 1;
    }
    lastAudioSequence = seq; haveAudioSequence = true;
    if (!queueAudio(p + 4, len - 4)) { ++audioOverruns; return; }
    ++audioPackets; audioEnableRequested = true;
  }
};

// MPU6050 register helpers. The board's AD0 pin sets its I2C address.
bool writeRegister(uint8_t address, uint8_t reg, uint8_t value) {
  Wire.beginTransmission(address);
  Wire.write(reg);
  Wire.write(value);
  return Wire.endTransmission() == 0;
}

bool readRegister(uint8_t address, uint8_t reg, uint8_t &value) {
  Wire.beginTransmission(address);
  Wire.write(reg);
  if (Wire.endTransmission(false) != 0) return false;
  if (Wire.requestFrom(address, (uint8_t)1) != 1) return false;
  value = Wire.read();
  return true;
}

bool readImu(uint8_t address, int16_t out[6]) {
  Wire.beginTransmission(address);
  Wire.write(0x3B);  // ACCEL_XOUT_H, then accel, temperature, gyro burst
  if (Wire.endTransmission(false) != 0) return false;
  if (Wire.requestFrom(address, static_cast<uint8_t>(14), static_cast<uint8_t>(true)) != 14) return false;
  auto readWord = []() -> int16_t {
    const uint16_t hi = static_cast<uint8_t>(Wire.read());
    const uint16_t lo = static_cast<uint8_t>(Wire.read());
    return static_cast<int16_t>((hi << 8) | lo);
  };
  out[0] = readWord();
  out[1] = readWord();
  out[2] = readWord();
  (void)readWord();  // discard temperature
  out[3] = readWord();
  out[4] = readWord();
  out[5] = readWord();
  return true;
}

bool initImu(uint8_t address) {
  uint8_t who = 0;
  // Is anything there at all?
  if (!readRegister(address, 0x75, who)) {
    Serial.printf("IMU 0x%02X: no I2C response (check wiring/power/AD0)\n", address);
    return false;
  }
  Serial.printf("IMU 0x%02X: WHO_AM_I = 0x%02X\n", address, who);
  // 0x00 / 0xFF mean a floating or stuck bus. Genuine MPU6050 = 0x68; clones/MPU6500/9250 use
  // 0x70, 0x71, 0x72, 0x98 and share the same register map for what we use, so accept them.
  if (who == 0x00 || who == 0xFF) return false;

  writeRegister(address, 0x6B, 0x80);  // device reset
  delay(100);
  if (!writeRegister(address, 0x6B, 0x01)) return false;  // wake, PLL with X gyro
  delay(50);
  // Gyro +/-500 dps, accel +/-4 g, DLPF 21 Hz.
  if (!writeRegister(address, 0x1B, 0x08)) return false;
  if (!writeRegister(address, 0x1C, 0x08)) return false;
  if (!writeRegister(address, 0x1A, 0x04)) return false;
  return true;
}

void i2cScan() {
  Serial.println("I2C scan:");
  uint8_t found = 0;
  for (uint8_t addr = 1; addr < 127; ++addr) {
    Wire.beginTransmission(addr);
    if (Wire.endTransmission() == 0) {
      Serial.printf("  found device at 0x%02X\n", addr);
      ++found;
    }
  }
  if (!found) Serial.println("  nothing found: check SDA/SCL wires, 3V3 and GND");
}

void sendStatus() {
  if (!statusCharacteristic || !phoneConnected) return;
  const StatusPacket status = {
    0x01, 0, 0, static_cast<uint8_t>(sensorsRunning ? 1 : 0),
    static_cast<uint8_t>((imu1Ok ? 1 : 0) | (imu2Ok ? 2 : 0)),
    static_cast<uint16_t>(AUDIO_RING_BYTES - ringUsed()), 1, 1, 1
  };
  statusCharacteristic->setValue(reinterpret_cast<const uint8_t *>(&status), sizeof(status));
  statusCharacteristic->notify();
}

class ServerCallbacks : public NimBLEServerCallbacks {
  void onConnect(NimBLEServer *server, NimBLEConnInfo &info) override {
    (void)server;
    (void)info;
    phoneConnected = true;
    statusRequested = true;
  }
  void onDisconnect(NimBLEServer *server, NimBLEConnInfo &info, int reason) override {
    (void)server;
    (void)info;
    (void)reason;
    phoneConnected = false;
    sensorsRunning = false;
    audioStopRequested = true;
    haveAudioSequence = false;
    NimBLEDevice::startAdvertising();
  }
};

class ControlCallbacks : public NimBLECharacteristicCallbacks {
  void onWrite(NimBLECharacteristic *characteristic, NimBLEConnInfo &info) override {
    (void)info;
    const NimBLEAttValue value = characteristic->getValue();
    if (value.length() < 1) return;
    const uint8_t opcode = value[0];
    if (opcode == 0x01) {  // START_SENSORS; optional rate argument, fixed at 50 Hz here
      sensorsRunning = true;
      statusRequested = true;
    } else if (opcode == 0x02) {  // STOP_SENSORS
      sensorsRunning = false;
      statusRequested = true;
    } else if (opcode == 0x40) {  // GET_STATUS
      statusRequested = true;
    } else if (opcode == 0x50) {  // AUDIO_START
      clearAudioRing();
      haveAudioSequence = false;
      audioStopRequested = false;
      audioEnableRequested = true;
    } else if (opcode == 0x51) {  // AUDIO_STOP
      audioStopRequested = true;
    }
  }
};

void setup() {
  Serial.begin(115200);
  delay(300);

  analogReadResolution(12);
  for (uint8_t pin : FLEX_PINS) analogSetPinAttenuation(pin, ADC_11db);

  // Flex diagnostic: a pin reading ~0 mV or stuck near 3300 mV usually means a wiring fault.
  const char *names[5] = { "Thumb", "Index", "Middle", "Ring", "Pinky" };
  for (uint8_t i = 0; i < 5; ++i) {
    Serial.printf("Flex %s (GPIO%u): %u mV\n", names[i], FLEX_PINS[i], analogReadMilliVolts(FLEX_PINS[i]));
  }

  Wire.begin(PIN_SDA, PIN_SCL);
  Wire.setClock(100000);
  Wire.setTimeOut(50);
  delay(100);  // let the IMU boards power up
  i2cScan();
  imu1Ok = initImu(IMU1_ADDR);
  imu2Ok = initImu(IMU2_ADDR);
  Serial.printf("IMU 0x68: %s; IMU 0x69: %s\n", imu1Ok ? "OK" : "NOT FOUND", imu2Ok ? "OK" : "NOT FOUND");

  uint8_t mac[6];
  esp_read_mac(mac, ESP_MAC_BT);
  char deviceName[24];
  snprintf(deviceName, sizeof(deviceName), "SignGlove-%02X%02X", mac[4], mac[5]);
  NimBLEDevice::init(deviceName);
  NimBLEDevice::setMTU(247);
  NimBLEServer *server = NimBLEDevice::createServer();
  server->setCallbacks(new ServerCallbacks());
  NimBLEService *service = server->createService(SERVICE_UUID);
  sensorCharacteristic = service->createCharacteristic(SENSOR_UUID, NIMBLE_PROPERTY::NOTIFY);
  NimBLECharacteristic *control = service->createCharacteristic(CONTROL_UUID, NIMBLE_PROPERTY::WRITE);
  control->setCallbacks(new ControlCallbacks());
  statusCharacteristic = service->createCharacteristic(STATUS_UUID, NIMBLE_PROPERTY::READ | NIMBLE_PROPERTY::NOTIFY);
  audioCharacteristic = service->createCharacteristic(AUDIO_UUID, NIMBLE_PROPERTY::WRITE | NIMBLE_PROPERTY::WRITE_NR);
  audioCharacteristic->setCallbacks(new AudioCallbacks());
  service->start();

  NimBLEAdvertising *advertising = NimBLEDevice::getAdvertising();
  advertising->addServiceUUID(SERVICE_UUID);
  advertising->setName(deviceName);
  advertising->enableScanResponse(true);
  advertising->start();
  xTaskCreate(audioTask, "audio_i2s", 4096, nullptr, 4, nullptr);
  Serial.printf("Advertising as %s; connect and write 01 32 to CONTROL to start\n", deviceName);
}

void loop() {
  static uint32_t nextStatusMs = 0;
  static uint32_t nextSampleMs = 0;
  static uint32_t nextRetryMs = 0;
  const uint32_t now = millis();

  // Retry IMUs that are marked missing (only while idle, so streaming timing is not disturbed).
  if (!sensorsRunning && (!imu1Ok || !imu2Ok) && static_cast<int32_t>(now - nextRetryMs) >= 0) {
    nextRetryMs = now + 3000;
    bool changed = false;
    if (!imu1Ok && initImu(IMU1_ADDR)) {
      imu1Ok = true;
      imu1Fails = 0;
      changed = true;
    }
    if (!imu2Ok && initImu(IMU2_ADDR)) {
      imu2Ok = true;
      imu2Fails = 0;
      changed = true;
    }
    if (changed) statusRequested = true;
  }

  if (phoneConnected && statusRequested) {
    statusRequested = false;
    sendStatus();
    nextStatusMs = now + 1000;
  }
  if (phoneConnected && static_cast<int32_t>(now - nextStatusMs) >= 0) {
    sendStatus();
    nextStatusMs = now + 1000;
  }
  if (!sensorsRunning || !phoneConnected) {
    delay(2);
    return;
  }
  if (static_cast<int32_t>(now - nextSampleMs) < 0) return;
  nextSampleMs += SAMPLE_PERIOD_MS;
  if (static_cast<int32_t>(now - nextSampleMs) > static_cast<int32_t>(SAMPLE_PERIOD_MS)) {
    nextSampleMs = now + SAMPLE_PERIOD_MS;  // recover after a long stall
  }

  SensorPacket packet{};
  packet.seq = sequenceNumber++;
  packet.t_ms = now;
  for (uint8_t i = 0; i < 5; ++i) {
    (void)analogReadMilliVolts(FLEX_PINS[i]);  // dummy read to flush the previous channel
    uint32_t sum = 0;
    for (uint8_t k = 0; k < 4; ++k) sum += analogReadMilliVolts(FLEX_PINS[i]);
    packet.flex_mv[i] = sum / 4;
  }

  // Only declare an IMU missing after several consecutive failed reads, not a single glitch.
  if (imu1Ok) {
    if (readImu(IMU1_ADDR, packet.imu1)) imu1Fails = 0;
    else if (++imu1Fails >= 5) {
      imu1Ok = false;
      statusRequested = true;
    }
  }
  if (imu2Ok) {
    if (readImu(IMU2_ADDR, packet.imu2)) imu2Fails = 0;
    else if (++imu2Fails >= 5) {
      imu2Ok = false;
      statusRequested = true;
    }
  }

  sensorCharacteristic->setValue(reinterpret_cast<const uint8_t *>(&packet), sizeof(packet));
  sensorCharacteristic->notify();  // if BLE is busy, the next packet continues; seq reveals loss
}
