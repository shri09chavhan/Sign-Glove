"""Train a Random Forest classifier for smart-glove hand sign recognition.

Current hardware configuration:
- 4 flex sensors (Thumb, Index, Middle, Ring)  [set NUM_FLEX_SENSORS = 5 later for 17 features]
- 12 values from two MPU6050 IMUs (ax, ay, az, gx, gy, gz for each sensor)
Total active features = 16 (expands to 17 when 5th flex sensor is connected).
"""

from __future__ import annotations

from pathlib import Path

import joblib
import numpy as np
import pandas as pd
from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import accuracy_score, classification_report, confusion_matrix
from sklearn.model_selection import StratifiedKFold, cross_val_score, train_test_split

from export_android import export_to_json, export_to_kotlin

# Change to 5 once your 5th flex sensor (Pinky) is connected -> 17 total features.
NUM_FLEX_SENSORS = 4
SAMPLES_PER_SIGN = 150
RANDOM_SEED = 42

BASE_DIR = Path(__file__).resolve().parent
DATA_PATH = BASE_DIR / "data" / "dummy_hand_signs.csv"
JOBLIB_PATH = BASE_DIR / "artifacts" / "hand_sign_rf.joblib"
JSON_PATH = BASE_DIR / "artifacts" / "hand_sign_rf.json"
KOTLIN_PATH = BASE_DIR / "android" / "HandSignClassifier.kt"

# Approximate physical ranges for dummy training data:
# - Flex sensors (10-bit ADC 0..1023): ~260 = straight, ~520 = half-bent, ~780 = fully bent
# - MPU6050 Accel (g): gravity ~1.0g along the downward axis
# - MPU6050 Gyro (deg/s): ~0 when static, larger magnitude during wrist/hand motion
#
# Each profile specifies (mean_flex_1..5, mean_mpu1_6, mean_mpu2_6) and per-group noise std.
SIGN_PROFILES: dict[str, dict] = {
    "HELLO": {
        # Open palm upright, waving side-to-side (gz active on hand)
        "flex5": [260, 250, 255, 260, 265],
        "mpu1": [0.05, 0.96, 0.15, 10.0, 20.0, 95.0],
        "mpu2": [0.10, 0.95, 0.20, 5.0, 10.0, 25.0],
        "flex_std": 32.0,
        "accel_std": 0.12,
        "gyro_std": 18.0,
    },
    "YES": {
        # Closed fist upright, nodding forward/back (gy active)
        "flex5": [740, 780, 790, 785, 775],
        "mpu1": [0.20, 0.92, 0.25, 15.0, 85.0, 10.0],
        "mpu2": [0.15, 0.96, 0.18, 5.0, 20.0, 5.0],
        "flex_std": 35.0,
        "accel_std": 0.12,
        "gyro_std": 16.0,
    },
    "NO": {
        # Thumb + Index pinching/tapping, Middle/Ring bent, palm tilted sideways
        "flex5": [500, 480, 770, 780, 780],
        "mpu1": [-0.85, 0.35, 0.30, 55.0, -25.0, 15.0],
        "mpu2": [-0.45, 0.80, 0.30, 15.0, -10.0, 8.0],
        "flex_std": 38.0,
        "accel_std": 0.10,
        "gyro_std": 14.0,
    },
    "THANK_YOU": {
        # Flat hand starting near chin, moving forward & down
        "flex5": [270, 260, 260, 265, 270],
        "mpu1": [0.55, 0.40, 0.72, -15.0, 70.0, 10.0],
        "mpu2": [0.40, 0.65, 0.60, -8.0, 35.0, 5.0],
        "flex_std": 30.0,
        "accel_std": 0.12,
        "gyro_std": 15.0,
    },
    "PLEASE": {
        # Open flat hand facing inward (chest), circular rubbing motion
        "flex5": [280, 265, 265, 270, 275],
        "mpu1": [0.15, 0.20, -0.94, 45.0, 45.0, 30.0],
        "mpu2": [0.25, 0.60, -0.72, 18.0, 18.0, 12.0],
        "flex_std": 32.0,
        "accel_std": 0.11,
        "gyro_std": 16.0,
    },
    "HELP": {
        # Closed fist lifted upward (strong vertical accel + upright forearm)
        "flex5": [750, 790, 795, 790, 785],
        "mpu1": [0.10, 0.25, 1.18, -30.0, 10.0, 8.0],
        "mpu2": [0.05, 0.15, 1.05, -12.0, 5.0, 5.0],
        "flex_std": 34.0,
        "accel_std": 0.13,
        "gyro_std": 12.0,
    },
    "WATER": {
        # Index, Middle, Ring straight ('W' shape), Thumb bent across palm
        "flex5": [730, 265, 260, 265, 760],
        "mpu1": [0.10, 0.96, 0.10, 8.0, 12.0, -10.0],
        "mpu2": [0.08, 0.97, 0.12, 4.0, 5.0, -4.0],
        "flex_std": 34.0,
        "accel_std": 0.09,
        "gyro_std": 10.0,
    },
    "STOP": {
        # All fingers straight, palm vertical facing forward, nearly static
        "flex5": [255, 245, 250, 255, 260],
        "mpu1": [0.05, 0.98, -0.05, 2.0, 2.0, 2.0],
        "mpu2": [0.05, 0.98, 0.05, 1.0, 1.0, 1.0],
        "flex_std": 28.0,
        "accel_std": 0.07,
        "gyro_std": 6.0,
    },
    "GOOD": {
        # Thumbs-up: Thumb straight, Index/Middle/Ring bent, sideways palm
        "flex5": [255, 780, 790, 785, 780],
        "mpu1": [0.88, 0.38, 0.15, 5.0, -10.0, 8.0],
        "mpu2": [0.75, 0.60, 0.18, 3.0, -5.0, 4.0],
        "flex_std": 33.0,
        "accel_std": 0.09,
        "gyro_std": 9.0,
    },
    "SORRY": {
        # Closed fist facing chest, circular wrist rotation
        "flex5": [745, 785, 795, 790, 780],
        "mpu1": [-0.15, 0.25, -0.92, 55.0, -40.0, 35.0],
        "mpu2": [-0.10, 0.55, -0.78, 22.0, -18.0, 14.0],
        "flex_std": 35.0,
        "accel_std": 0.11,
        "gyro_std": 17.0,
    },
}


def get_feature_names(num_flex: int = NUM_FLEX_SENSORS) -> list[str]:
    if num_flex not in (4, 5):
        raise ValueError(f"Expected 4 or 5 flex sensors, got {num_flex}")
    flex_cols = [f"flex_{i}" for i in range(1, num_flex + 1)]
    mpu1_cols = ["mpu1_ax", "mpu1_ay", "mpu1_az", "mpu1_gx", "mpu1_gy", "mpu1_gz"]
    mpu2_cols = ["mpu2_ax", "mpu2_ay", "mpu2_az", "mpu2_gx", "mpu2_gy", "mpu2_gz"]
    return flex_cols + mpu1_cols + mpu2_cols


def generate_dummy_dataset(
    num_flex: int = NUM_FLEX_SENSORS,
    samples_per_sign: int = SAMPLES_PER_SIGN,
    seed: int = RANDOM_SEED,
) -> pd.DataFrame:
    """Create a synthetic dataset of approximate sensor readings for 10 hand signs."""
    rng = np.random.default_rng(seed)
    feature_names = get_feature_names(num_flex)
    rows: list[np.ndarray] = []
    labels: list[str] = []

    for sign, cfg in SIGN_PROFILES.items():
        flex_mean = np.array(cfg["flex5"][:num_flex], dtype=np.float64)
        mpu1_mean = np.array(cfg["mpu1"], dtype=np.float64)
        mpu2_mean = np.array(cfg["mpu2"], dtype=np.float64)

        flex_samples = rng.normal(
            loc=flex_mean,
            scale=cfg["flex_std"],
            size=(samples_per_sign, num_flex),
        )
        flex_samples = np.clip(flex_samples, 0.0, 1023.0)

        mpu1_accel = rng.normal(mpu1_mean[:3], cfg["accel_std"], size=(samples_per_sign, 3))
        mpu1_gyro = rng.normal(mpu1_mean[3:], cfg["gyro_std"], size=(samples_per_sign, 3))
        mpu2_accel = rng.normal(mpu2_mean[:3], cfg["accel_std"], size=(samples_per_sign, 3))
        mpu2_gyro = rng.normal(mpu2_mean[3:], cfg["gyro_std"], size=(samples_per_sign, 3))

        combined = np.hstack([flex_samples, mpu1_accel, mpu1_gyro, mpu2_accel, mpu2_gyro])
        rows.append(combined)
        labels.extend([sign] * samples_per_sign)

    df = pd.DataFrame(np.vstack(rows), columns=feature_names)
    df["label"] = labels
    return df.sample(frac=1.0, random_state=seed).reset_index(drop=True)


def train_and_export() -> None:
    feature_names = get_feature_names(NUM_FLEX_SENSORS)
    print(f"Generating dummy dataset with {len(feature_names)} features "
          f"({NUM_FLEX_SENSORS} flex + 12 MPU6050) for {len(SIGN_PROFILES)} signs...")

    df = generate_dummy_dataset()
    DATA_PATH.parent.mkdir(parents=True, exist_ok=True)
    df.to_csv(DATA_PATH, index=False)
    print(f"Saved dataset -> {DATA_PATH} ({len(df)} rows)")

    X = df[feature_names].to_numpy(dtype=np.float32)
    y = df["label"].to_numpy()

    X_train, X_test, y_train, y_test = train_test_split(
        X, y, test_size=0.2, stratify=y, random_state=RANDOM_SEED
    )

    # Compact Random Forest suitable for fast mobile inference
    model = RandomForestClassifier(
        n_estimators=30,
        max_depth=10,
        min_samples_leaf=2,
        random_state=RANDOM_SEED,
        n_jobs=-1,
    )
    model.fit(X_train, y_train)

    y_pred = model.predict(X_test)
    acc = accuracy_score(y_test, y_pred)
    cv = StratifiedKFold(n_splits=5, shuffle=True, random_state=RANDOM_SEED)
    cv_scores = cross_val_score(model, X, y, cv=cv)

    print(f"\nTest Accuracy : {acc:.4f}")
    print(f"5-Fold CV Mean: {cv_scores.mean():.4f} (+/- {cv_scores.std():.4f})")
    print("\nClassification Report:")
    print(classification_report(y_test, y_pred))
    print("Confusion Matrix (rows=true, cols=pred):")
    print(pd.DataFrame(confusion_matrix(y_test, y_pred, labels=model.classes_),
                       index=model.classes_, columns=model.classes_))

    JOBLIB_PATH.parent.mkdir(parents=True, exist_ok=True)
    joblib.dump({"model": model, "feature_names": feature_names}, JOBLIB_PATH)
    print(f"\nSaved Python model -> {JOBLIB_PATH}")

    export_to_json(model, feature_names, JSON_PATH)
    print(f"Exported JSON model -> {JSON_PATH}")

    export_to_kotlin(model, feature_names, KOTLIN_PATH)
    print(f"Exported Android Kotlin classifier -> {KOTLIN_PATH}")


if __name__ == "__main__":
    train_and_export()
