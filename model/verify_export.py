"""Verify that exported JSON tree inference matches scikit-learn RandomForestClassifier."""

from __future__ import annotations

import json
from pathlib import Path

import joblib
import numpy as np
import pandas as pd

BASE_DIR = Path(__file__).resolve().parent
DATA_PATH = BASE_DIR / "data" / "dummy_hand_signs.csv"
JOBLIB_PATH = BASE_DIR / "artifacts" / "hand_sign_rf.joblib"
JSON_PATH = BASE_DIR / "artifacts" / "hand_sign_rf.json"


def predict_json_tree(node: dict, x: np.ndarray) -> np.ndarray:
    while "probs" not in node:
        if x[node["feature"]] <= node["threshold"]:
            node = node["left"]
        else:
            node = node["right"]
    return np.array(node["probs"], dtype=np.float64)


def predict_json_forest(forest: dict, X: np.ndarray) -> tuple[list[str], np.ndarray]:
    classes = forest["classes"]
    trees = forest["trees"]
    preds: list[str] = []
    all_probs = np.zeros((len(X), len(classes)), dtype=np.float64)

    for i, row in enumerate(X):
        probs = np.zeros(len(classes), dtype=np.float64)
        for tree in trees:
            probs += predict_json_tree(tree, row)
        probs /= len(trees)
        all_probs[i] = probs
        preds.append(classes[int(np.argmax(probs))])

    return preds, all_probs


def main() -> None:
    bundle = joblib.load(JOBLIB_PATH)
    model = bundle["model"]
    feature_names = bundle["feature_names"]

    forest_json = json.loads(JSON_PATH.read_text(encoding="utf-8"))
    df = pd.read_csv(DATA_PATH)
    X = df[feature_names].to_numpy(dtype=np.float32)

    sk_preds = list(model.predict(X))
    sk_probs = model.predict_proba(X)

    js_preds, js_probs = predict_json_forest(forest_json, X)

    mismatches = sum(a != b for a, b in zip(sk_preds, js_preds))
    max_prob_diff = float(np.max(np.abs(sk_probs - js_probs)))

    print(f"Checked {len(X)} samples across {len(forest_json['classes'])} signs.")
    print(f"Prediction mismatches (sklearn vs exported JSON): {mismatches}")
    print(f"Max probability difference: {max_prob_diff:.8f}")

    assert mismatches == 0, "Exported model predictions diverged from scikit-learn!"
    assert max_prob_diff < 1e-5, "Exported probabilities diverged too much!"

    # Print one sample prediction per sign
    print("\nSample predictions (1 per sign):")
    for sign in forest_json["classes"]:
        row_idx = int(df.index[df["label"] == sign][0])
        sample = X[row_idx : row_idx + 1]
        pred = model.predict(sample)[0]
        conf = float(np.max(model.predict_proba(sample)[0]))
        print(f"  True={sign:<10} -> Pred={pred:<10} (confidence={conf:.2f})")


if __name__ == "__main__":
    main()
