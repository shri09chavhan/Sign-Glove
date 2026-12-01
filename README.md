# Sign Language Glove — ESP32-C3 sensor BLE firmware

This firmware is the first glove prototype task: read five finger flex sensors and two MPU6050 motion sensors, then send each sample to an Android phone over Bluetooth Low Energy (BLE). It follows **Hardware Guide 1, shared contract C1.0**. The stream is 50 samples/second and uses the guide's fixed BLE service and packet format so the app can parse it consistently.

This sketch does not implement the speaker/audio path, microphone, battery gauge, or sign recognition. The phone receives raw sensor inputs; it can display and record them, while sign classification and speech are later app/model tasks.

## Hardware connections

All ESP32-C3 GPIO signals are 3.3 V only. Connect all sensor grounds to ESP32 GND. The flex dividers and both MPU6050 boards use the ESP32 3V3 rail.

| ESP32-C3 SuperMini | Connect to | Notes |
|---|---|---|
| 3V3 | MPU6050 VCC x2; top of each flex divider | Confirm the MPU6050 breakout accepts 3.3 V logic. |
| GND | MPU6050 GND x2; bottom of each flex sensor; common ground | |
| GPIO0 | Flex 1 (thumb) divider midpoint | |
| GPIO1 | Flex 2 (index) divider midpoint | |
| GPIO2 | Flex 3 (middle) divider midpoint | GPIO2 is a boot strapping pin; disconnect this flex signal if USB flashing fails. |
| GPIO3 | Flex 4 (ring) divider midpoint | |
| GPIO4 | Flex 5 (little) divider midpoint | |
| GPIO8 | SDA on both MPU6050 boards | I2C SDA; guide pin map. |
| GPIO9 | SCL on both MPU6050 boards | I2C SCL; guide pin map and BOOT strapping pin. Keep pull-ups to 3.3 V. |
| MPU1 AD0 | GND | Hand sensor address `0x68`. |
| MPU2 AD0 | 3V3 | Wrist sensor address `0x69`. |

For **each** flex sensor, wire a voltage divider as shown:

```text
3V3 ── 47 kΩ fixed resistor ──┬── flex sensor ── GND
                              ├── ESP32 ADC GPIO
                              └── 0.1 µF capacitor ── GND
```

The divider node voltage rises as the flex sensor bends. The firmware reports the five ADC readings as millivolts. Use a 47 kΩ, 1% fixed resistor and one 0.1 µF capacitor per ADC node, as the guide specifies. Do not connect a divider midpoint to 5 V.

### Pin map at a glance

```text
Flex thumb/index/middle/ring/little -> GPIO 0/1/2/3/4
MPU6050 hand  SDA/SCL -> GPIO 8/9, AD0 -> GND (0x68)
MPU6050 wrist SDA/SCL -> GPIO 8/9, AD0 -> 3V3 (0x69)
```

Mount both IMUs with X toward the fingertips, Y toward the thumb side, and Z out from the back of the hand. The two boards must have the same orientation.

## Arduino IDE setup

1. Install Arduino IDE 2.x and the Espressif **esp32** board package (Arduino-ESP32 core 3.x).
2. Install **NimBLE-Arduino 2.x** by h2zero through Library Manager.
3. Open `Hardware/firmware/SignGloveBLE/SignGloveBLE.ino`.
4. Select **ESP32C3 Dev Module**. Enable **USB CDC On Boot**, use 4 MB flash and the default partition scheme.
5. Connect USB, select the board's serial port, and upload. If it does not enter upload mode, hold BOOT while connecting. If upload still fails, temporarily unplug the GPIO2 flex signal as the guide notes.
6. Open Serial Monitor at 115200 baud. It reports whether each IMU was detected and the BLE device name (`SignGlove-XXXX`).

Record the exact ESP32 core and NimBLE-Arduino versions used for your build in the hardware log. The guide marks library and board behavior for verification on the actual SuperMini clone.

## How the firmware works

1. At startup it configures the ADC, starts I2C on GPIO8/9, and initializes each MPU6050 at addresses `0x68` and `0x69`. The IMUs are set to ±4 g accelerometer, ±500 °/s gyro, and a 21 Hz digital low-pass filter.
2. It starts a BLE GATT server named `SignGlove-XXXX` and advertises the C1.0 service UUID. Only one phone connection is intended at a time.
3. The app writes `01 32` (hex) to **CONTROL** to start the fixed 50 Hz sensor stream. `02` stops it; `40` requests an immediate status notification. The firmware also sends status once per second. Disconnecting stops sampling and restarts advertising.
4. Every 20 ms, the firmware samples five flex ADC voltages and reads the six accelerometer/gyroscope axes from each available MPU6050. It sends one 40-byte notification on **SENSOR**.
5. The unsigned sequence number increments on each sample. The Android app can compare it with the previous value to show dropped notifications. `t_ms` is the ESP32 `millis()` timestamp at sampling time.

### BLE service and payload

| Characteristic | UUID | Properties | Purpose |
|---|---|---|---|
| Service | `7d5a0001-3b6e-4f1a-9c2d-5e8a1b4c7f90` | — | SignGlove C1.0 |
| SENSOR | `7d5a0002-3b6e-4f1a-9c2d-5e8a1b4c7f90` | Notify | 40-byte sensor sample, 50 Hz after START |
| CONTROL | `7d5a0003-3b6e-4f1a-9c2d-5e8a1b4c7f90` | Write | Start/stop/status commands |
| STATUS | `7d5a0004-3b6e-4f1a-9c2d-5e8a1b4c7f90` | Read, Notify | 11-byte status packet |

All multi-byte fields are little-endian. SENSOR offsets:

| Offset | Type | Field |
|---:|---|---|
| 0 | `uint16` | Sequence number |
| 2 | `uint32` | ESP32 timestamp in milliseconds |
| 6 | `uint16[5]` | Flex sensor millivolts: thumb, index, middle, ring, little |
| 16 | `int16[6]` | Hand IMU: ax, ay, az, gx, gy, gz (raw MPU6050 LSB) |
| 28 | `int16[6]` | Wrist IMU: ax, ay, az, gx, gy, gz (raw MPU6050 LSB) |

For the configured IMU ranges, acceleration is 8192 LSB/g and angular rate is 65.5 LSB/(°/s). STATUS marks IMU1 and IMU2 present in flags bits 0 and 1. Battery fields are zero because this firmware version does not read a battery divider. Mode is 0 idle or 1 sensor/sign mode. Capabilities are zero because audio and microphone firmware are not included yet.

## Android app build prompt for Gemini

Paste this prompt into Gemini Build (or Gemini's Android app builder):

> Build a clean Android app called **SignGlove** that connects to an ESP32-C3 sign-language glove over Bluetooth Low Energy (BLE). Use native Android Kotlin (Jetpack Compose preferred). Implement real BLE scanning, connection, GATT discovery, notification subscription, and control writes; do not create a simulated-only UI. Ask for and handle the Bluetooth permissions required by the Android version at runtime. Scan/filter by this service UUID: `7d5a0001-3b6e-4f1a-9c2d-5e8a1b4c7f90`; display matching device name `SignGlove-XXXX`, connection state, and a Connect/Disconnect action.
>
> GATT contract C1.0: SENSOR UUID `7d5a0002-3b6e-4f1a-9c2d-5e8a1b4c7f90` (Notify); CONTROL UUID `7d5a0003-3b6e-4f1a-9c2d-5e8a1b4c7f90` (Write); STATUS UUID `7d5a0004-3b6e-4f1a-9c2d-5e8a1b4c7f90` (Read/Notify). After connecting, request MTU 247 and wait for the MTU callback before enabling notifications. Enable SENSOR and STATUS notifications using Android's required local notification registration and CCCD writes. Write bytes `01 32` to CONTROL to start 50 Hz sensor streaming, `02` to stop, and `40` to request status.
>
> Parse each SENSOR notification as exactly 40 little-endian bytes: byte offset 0 `uint16 sequence`; offset 2 `uint32 timestampMs`; offset 6 five `uint16` flex millivolt values in thumb/index/middle/ring/little order; offset 16 six signed `int16` raw hand MPU6050 values ax,ay,az,gx,gy,gz; offset 28 six signed `int16` raw wrist MPU6050 values in the same order. Do not parse sensor values as text. Parse STATUS as 11 bytes: type at 0, battery millivolts uint16 at 1, battery percent at 3, mode at 4, flags at 5, audio-free uint16 at 6, firmware major/minor at 8/9, caps at 10. Battery is currently reported as zero and audio/mic capabilities are not implemented; show these as unavailable rather than as a real zero-percent battery.
>
> Make a dashboard showing BLE connection and streaming state, packet rate, latest sample timestamp, packet-loss count derived from sequence gaps (handle uint16 wraparound), and separate live values for all five flex sensors, both IMUs, and their six axes. Show sensor connection flags from STATUS; a missing IMU should be clearly indicated. Add readable live line graphs for flex readings and IMU motion, a Start/Stop Streaming button, and a Reset Session action for counters/graphs. Include a calibration screen that records each finger's open-hand and fist flex millivolt values and saves them locally; display a normalized bend value computed as `(mV - open_mV) / (fist_mV - open_mV)`, with safe handling when calibration values are equal. This app should display raw sensor data only and must not claim to recognize signs until a model is integrated.
>
> Use a foreground connection service or another appropriate Android lifecycle design so a screen change does not silently drop an active BLE session. Handle scan/connect failures, permission denial, GATT disconnects, malformed packets, notification loss, and reconnecting. Keep BLE callbacks lightweight and update the Compose UI through a state holder. Include an in-app help page with the glove pin map: flex GPIO0–4, I2C SDA GPIO8, SCL GPIO9, hand MPU at 0x68, wrist MPU at 0x69. Include a debug/export screen that can save timestamped sensor samples as CSV. Provide the complete Android project, setup/build instructions, and a short explanation of each screen.

## Bring-up checks

- Use an I2C scanner or the serial startup log to confirm `0x68` and `0x69`.
- With a BLE inspector app, connect, discover the service, subscribe to SENSOR, then write `01 32` to CONTROL. Confirm notifications are 40 bytes and arrive near 50 Hz.
- Bend each finger separately and verify only its corresponding flex channel changes. The guide's target is at least 600 mV difference between flat and a 90° bend, with under 10 mV peak-to-peak rest noise.
- Move each IMU separately and verify the corresponding six raw values change. Keep the boards still to verify the readings settle.
- Compare sequence numbers for gaps during a multi-minute stream. The guide's target is under 1% packet loss.

## Notes and limitations

- This implements only the sensor transport slice of the hardware guide. The C1.0 Android app can use the same BLE UUIDs and 40-byte input contract, but this version does not produce audio or classify signs.
- No test or compile was run here because the Arduino toolchain and board are not available in the workspace. Verify the sketch against the installed core/library versions and your exact SuperMini/MPU6050 modules before soldering the glove.
- GPIO8/GPIO9 and GPIO2 have board-specific boot behavior called out by the guide. If upload/boot is unreliable, test without the related sensor wire and follow the guide's troubleshooting steps.
