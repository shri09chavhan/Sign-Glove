"""Export a trained scikit-learn RandomForestClassifier for Android integration.

Produces:
1. A zero-dependency Kotlin classifier (`HandSignClassifier.kt`) with soft-voting
   identical to `RandomForestClassifier.predict_proba()`.
2. A compact JSON representation (`hand_sign_rf.json`) for loading dynamically
   from Android `assets/` if preferred.
"""

from __future__ import annotations

import json
from pathlib import Path
from typing import Iterable

import numpy as np
from sklearn.ensemble import RandomForestClassifier


def _build_tree_dict(tree, node_id: int = 0) -> dict:
    """Recursively serialize a single sklearn DecisionTree into a JSON-friendly dict."""
    left = int(tree.children_left[node_id])
    right = int(tree.children_right[node_id])

    if left == right:  # Leaf node
        counts = tree.value[node_id][0]
        total = float(np.sum(counts))
        probs = [round(float(c / total), 6) for c in counts] if total > 0 else [0.0] * len(counts)
        return {"probs": probs}

    return {
        "feature": int(tree.feature[node_id]),
        "threshold": float(tree.threshold[node_id]),
        "left": _build_tree_dict(tree, left),
        "right": _build_tree_dict(tree, right),
    }


def export_to_json(
    model: RandomForestClassifier,
    feature_names: Iterable[str],
    output_path: str | Path,
) -> Path:
    """Export RandomForestClassifier to a portable JSON file for Android assets."""
    output_path = Path(output_path)
    output_path.parent.mkdir(parents=True, exist_ok=True)

    payload = {
        "model_type": "RandomForestClassifier",
        "num_features": int(model.n_features_in_),
        "feature_names": list(feature_names),
        "classes": [str(c) for c in model.classes_],
        "n_estimators": len(model.estimators_),
        "trees": [_build_tree_dict(est.tree_) for est in model.estimators_],
    }

    output_path.write_text(json.dumps(payload, indent=2), encoding="utf-8")
    return output_path


def _emit_kotlin_tree_body(tree, node_id: int, indent: int = 2) -> list[str]:
    """Emit Kotlin if/else statements returning FloatArray of leaf class probabilities."""
    pad = "    " * indent
    left = int(tree.children_left[node_id])
    right = int(tree.children_right[node_id])

    if left == right:  # Leaf node
        counts = tree.value[node_id][0]
        total = float(np.sum(counts))
        probs = [float(c / total) if total > 0 else 0.0 for c in counts]
        vals = ", ".join(f"{p:.6f}f" for p in probs)
        return [f"{pad}return floatArrayOf({vals})"]

    feat_idx = int(tree.feature[node_id])
    threshold = float(tree.threshold[node_id])

    lines = [f"{pad}if (f[{feat_idx}] <= {threshold:.6f}f) {{"]
    lines.extend(_emit_kotlin_tree_body(tree, left, indent + 1))
    lines.append(f"{pad}}} else {{")
    lines.extend(_emit_kotlin_tree_body(tree, right, indent + 1))
    lines.append(f"{pad}}}")
    return lines


def export_to_kotlin(
    model: RandomForestClassifier,
    feature_names: Iterable[str],
    output_path: str | Path,
    package_name: str = "com.example.handsign",
    class_name: str = "HandSignClassifier",
) -> Path:
    """Export RandomForestClassifier as a standalone zero-dependency Kotlin class."""
    output_path = Path(output_path)
    output_path.parent.mkdir(parents=True, exist_ok=True)

    features = list(feature_names)
    classes = [str(c) for c in model.classes_]
    num_features = int(model.n_features_in_)
    num_classes = len(classes)
    num_trees = len(model.estimators_)

    classes_literal = ", ".join(f'"{c}"' for c in classes)
    features_literal = ", ".join(f'"{f}"' for f in features)

    lines: list[str] = [
        f"package {package_name}",
        "",
        "/**",
        " * Auto-generated Random Forest Hand Sign Classifier.",
        f" * Expected input: FloatArray of length {num_features} in exact order:",
        f" * [{', '.join(features)}]",
        " */",
        f"class {class_name} {{",
        "",
        "    data class Prediction(",
        "        val word: String,",
        "        val confidence: Float,",
        "        val probabilities: Map<String, Float>",
        "    )",
        "",
        "    companion object {",
        f"        const val NUM_FEATURES = {num_features}",
        f"        val LABELS = arrayOf({classes_literal})",
        f"        val FEATURE_NAMES = arrayOf({features_literal})",
        "    }",
        "",
        "    fun predict(features: FloatArray): Prediction {",
        "        require(features.size == NUM_FEATURES) {",
        '            "Expected $NUM_FEATURES sensor features, got ${features.size}"',
        "        }",
        "",
        f"        val avgProbs = FloatArray({num_classes})",
    ]

    for idx in range(num_trees):
        lines.append(f"        accumulate(avgProbs, tree{idx}(features))")

    lines.extend(
        [
            "",
            f"        val invTrees = 1.0f / {num_trees}.0f",
            "        var bestIdx = 0",
            "        var bestProb = -1.0f",
            f"        val probMap = LinkedHashMap<String, Float>({num_classes})",
            "        for (i in LABELS.indices) {",
            "            val p = avgProbs[i] * invTrees",
            "            probMap[LABELS[i]] = p",
            "            if (p > bestProb) {",
            "                bestProb = p",
            "                bestIdx = i",
            "            }",
            "        }",
            "        return Prediction(word = LABELS[bestIdx], confidence = bestProb, probabilities = probMap)",
            "    }",
            "",
            "    private fun accumulate(acc: FloatArray, treeProbs: FloatArray) {",
            "        for (i in acc.indices) {",
            "            acc[i] += treeProbs[i]",
            "        }",
            "    }",
        ]
    )

    for idx, est in enumerate(model.estimators_):
        lines.append("")
        lines.append(f"    private fun tree{idx}(f: FloatArray): FloatArray {{")
        lines.extend(_emit_kotlin_tree_body(est.tree_, 0, indent=2))
        lines.append("    }")

    lines.append("}")
    lines.append("")

    output_path.write_text("\n".join(lines), encoding="utf-8")
    return output_path
