/*
  SignGlove sensor streamer, contract C1.0 (rev 2: IMU detection fix)
  ESP32-C3 SuperMini / Arduino-ESP32 core 3.x / NimBLE-Arduino 2.x

  Streams five flex sensors and two MPU6050s to an Android BLE central.
  Audio hardware and the V3 microphone are intentionally outside this first sketch.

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
  uint16_t audio_free;  // 0: audio is not implemented in this sketch
  uint8_t fw_major;
  uint8_t fw_minor;
  uint8_t caps;  // 0: audio/mic unavailable in this sensor-only firmware
};
#pragma pack(pop)
static_assert(sizeof(SensorPacket) == 40, "C1.0 SENSOR packet must be 40 bytes");
static_assert(sizeof(StatusPacket) == 11, "C1.0 STATUS packet must be 11 bytes");

NimBLECharacteristic *sensorCharacteristic = nullptr;
NimBLECharacteristic *statusCharacteristic = nullptr;
volatile bool sensorsRunning = false;
volatile bool phoneConnected = false;
volatile bool statusRequested = false;
bool imu1Ok = false;
bool imu2Ok = false;
uint8_t imu1Fails = 0;
uint8_t imu2Fails = 0;
uint16_t sequenceNumber = 0;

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
    0, 1, 1, 0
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
  service->start();

  NimBLEAdvertising *advertising = NimBLEDevice::getAdvertising();
  advertising->addServiceUUID(SERVICE_UUID);
  advertising->setName(deviceName);
  advertising->enableScanResponse(true);
  advertising->start();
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