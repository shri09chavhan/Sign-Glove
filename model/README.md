# Hand Sign Random Forest Model (Android Ready)

Random Forest classifier for predicting **10 hand-sign words** from smart-glove sensor readings, configured for your current **4 flex sensors + two MPU6050 IMUs (16 features total)** and ready to expand to **5 flex sensors (17 features)** later.

## 1. Sensor Input Order (`16` features now)

Pass a `FloatArray(16)` in this exact order:

| Index | Feature | Sensor | Dummy Data Unit / Range |
|---|---|---|---|
| `0..3` | `flex_1` .. `flex_4` | 4 Flex sensors (Thumb, Index, Middle, Ring) | 10-bit ADC `0..1023` (~260 straight, ~520 half, ~780 bent) |
| `4..6` | `mpu1_ax`, `mpu1_ay`, `mpu1_az` | MPU6050 #1 (Hand/Palm) Accelerometer | `g` (`-2.0 .. +2.0`) |
| `7..9` | `mpu1_gx`, `mpu1_gy`, `mpu1_gz` | MPU6050 #1 (Hand/Palm) Gyroscope | `deg/s` (`-250 .. +250`) |
| `10..12` | `mpu2_ax`, `mpu2_ay`, `mpu2_az` | MPU6050 #2 (Wrist/Forearm) Accelerometer | `g` (`-2.0 .. +2.0`) |
| `13..15` | `mpu2_gx`, `mpu2_gy`, `mpu2_gz` | MPU6050 #2 (Wrist/Forearm) Gyroscope | `deg/s` (`-250 .. +250`) |

## 2. Supported 10 Signs (Words)

`GOOD`, `HELLO`, `HELP`, `NO`, `PLEASE`, `SORRY`, `STOP`, `THANK_YOU`, `WATER`, `YES`

## 3. Generated Files

- `train_rf_model.py` — Generates dummy data (`150` samples/sign), trains a 30-tree `RandomForestClassifier`, evaluates accuracy/CV, and exports artifacts.
- `export_android.py` — Exports any trained `RandomForestClassifier` to Kotlin and JSON.
- `verify_export.py` — Verifies exported tree predictions match `scikit-learn`.
- `data/dummy_hand_signs.csv` — Generated dummy dataset (`1500` rows).
- `artifacts/hand_sign_rf.joblib` — Trained Python model bundle.
- `artifacts/hand_sign_rf.json` — Portable JSON representation of all 30 trees (for `app/src/main/assets/`).
- `android/HandSignClassifier.kt` — **Zero-dependency Kotlin classifier** ready to drop into Android Studio.

## 4. Android Studio Integration

1. Copy `android/HandSignClassifier.kt` into your Android app package (e.g., `app/src/main/java/com/example/handsign/HandSignClassifier.kt`, and update `package` at line 1 if your app package differs).
2. Feed your 16 live sensor values from Bluetooth/BLE/USB into `predict(...)`:

```kotlin
val classifier = HandSignClassifier()

val sensorValues = floatArrayOf(
    flex1, flex2, flex3, flex4,
    mpu1Ax, mpu1Ay, mpu1Az, mpu1Gx, mpu1Gy, mpu1Gz,
    mpu2Ax, mpu2Ay, mpu2Az, mpu2Gx, mpu2Gy, mpu2Gz
)

val result = classifier.predict(sensorValues)
if (result.confidence >= 0.60f) {
    // Display or speak result.word (e.g., "HELLO")
}
```

> Note: No TensorFlow Lite, ONNX Runtime, or external ML dependencies are needed in `build.gradle`. Inference runs offline in microseconds.

## 5. Upgrading to 5 Flex Sensors (17 Values) & Real Data

- **When your 5th flex sensor arrives:** Open `train_rf_model.py`, change `NUM_FLEX_SENSORS = 4` to `NUM_FLEX_SENSORS = 5`, and run `python train_rf_model.py`. `HandSignClassifier.kt` and `hand_sign_rf.json` will automatically update to `17` features.
- **When you record real glove readings:** Ensure your microcontroller sends the exact same units used during training (or replace `data/dummy_hand_signs.csv` with your real CSV readings and re-train/export using `export_android.py`).
