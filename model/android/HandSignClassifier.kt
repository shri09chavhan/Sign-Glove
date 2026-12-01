package com.example.handsign

/**
 * Auto-generated Random Forest Hand Sign Classifier.
 * Expected input: FloatArray of length 16 in exact order:
 * [flex_1, flex_2, flex_3, flex_4, mpu1_ax, mpu1_ay, mpu1_az, mpu1_gx, mpu1_gy, mpu1_gz, mpu2_ax, mpu2_ay, mpu2_az, mpu2_gx, mpu2_gy, mpu2_gz]
 */
class HandSignClassifier {

    data class Prediction(
        val word: String,
        val confidence: Float,
        val probabilities: Map<String, Float>
    )

    companion object {
        const val NUM_FEATURES = 16
        val LABELS = arrayOf("GOOD", "HELLO", "HELP", "NO", "PLEASE", "SORRY", "STOP", "THANK_YOU", "WATER", "YES")
        val FEATURE_NAMES = arrayOf("flex_1", "flex_2", "flex_3", "flex_4", "mpu1_ax", "mpu1_ay", "mpu1_az", "mpu1_gx", "mpu1_gy", "mpu1_gz", "mpu2_ax", "mpu2_ay", "mpu2_az", "mpu2_gx", "mpu2_gy", "mpu2_gz")
    }

    fun predict(features: FloatArray): Prediction {
        require(features.size == NUM_FEATURES) {
            "Expected $NUM_FEATURES sensor features, got ${features.size}"
        }

        val avgProbs = FloatArray(10)
        accumulate(avgProbs, tree0(features))
        accumulate(avgProbs, tree1(features))
        accumulate(avgProbs, tree2(features))
        accumulate(avgProbs, tree3(features))
        accumulate(avgProbs, tree4(features))
        accumulate(avgProbs, tree5(features))
        accumulate(avgProbs, tree6(features))
        accumulate(avgProbs, tree7(features))
        accumulate(avgProbs, tree8(features))
        accumulate(avgProbs, tree9(features))
        accumulate(avgProbs, tree10(features))
        accumulate(avgProbs, tree11(features))
        accumulate(avgProbs, tree12(features))
        accumulate(avgProbs, tree13(features))
        accumulate(avgProbs, tree14(features))
        accumulate(avgProbs, tree15(features))
        accumulate(avgProbs, tree16(features))
        accumulate(avgProbs, tree17(features))
        accumulate(avgProbs, tree18(features))
        accumulate(avgProbs, tree19(features))
        accumulate(avgProbs, tree20(features))
        accumulate(avgProbs, tree21(features))
        accumulate(avgProbs, tree22(features))
        accumulate(avgProbs, tree23(features))
        accumulate(avgProbs, tree24(features))
        accumulate(avgProbs, tree25(features))
        accumulate(avgProbs, tree26(features))
        accumulate(avgProbs, tree27(features))
        accumulate(avgProbs, tree28(features))
        accumulate(avgProbs, tree29(features))

        val invTrees = 1.0f / 30.0f
        var bestIdx = 0
        var bestProb = -1.0f
        val probMap = LinkedHashMap<String, Float>(10)
        for (i in LABELS.indices) {
            val p = avgProbs[i] * invTrees
            probMap[LABELS[i]] = p
            if (p > bestProb) {
                bestProb = p
                bestIdx = i
            }
        }
        return Prediction(word = LABELS[bestIdx], confidence = bestProb, probabilities = probMap)
    }

    private fun accumulate(acc: FloatArray, treeProbs: FloatArray) {
        for (i in acc.indices) {
            acc[i] += treeProbs[i]
        }
    }

    private fun tree0(f: FloatArray): FloatArray {
        if (f[12] <= -0.309378f) {
            if (f[1] <= 531.956421f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[9] <= 52.755457f) {
                if (f[5] <= 0.634633f) {
                    if (f[1] <= 347.730499f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[10] <= 0.446672f) {
                            if (f[4] <= -0.451259f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                if (f[8] <= 41.729860f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f)
                                }
                            }
                        } else {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    if (f[1] <= 525.533661f) {
                        if (f[7] <= 13.170810f) {
                            if (f[8] <= 10.128298f) {
                                if (f[0] <= 505.508789f) {
                                    if (f[14] <= 11.996597f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        if (f[13] <= 8.687950f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                if (f[8] <= 13.673811f) {
                                    if (f[8] <= 13.052999f) {
                                        if (f[0] <= 500.397049f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    if (f[15] <= 7.046951f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.500000f, 0.000000f)
                                    }
                                }
                            }
                        } else {
                            if (f[10] <= -0.085575f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    }
                }
            } else {
                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        }
    }

    private fun tree1(f: FloatArray): FloatArray {
        if (f[2] <= 513.169052f) {
            if (f[12] <= -0.320739f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[9] <= 42.169891f) {
                    if (f[6] <= 0.370617f) {
                        if (f[4] <= 0.098669f) {
                            if (f[0] <= 492.174500f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            if (f[0] <= 492.381363f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[1] <= 629.893127f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[12] <= -0.281143f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[5] <= 0.627292f) {
                        if (f[0] <= 501.347198f) {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    }
                }
            }
        }
    }

    private fun tree2(f: FloatArray): FloatArray {
        if (f[6] <= 0.938453f) {
            if (f[2] <= 525.029648f) {
                if (f[5] <= 0.676366f) {
                    if (f[10] <= 0.418493f) {
                        if (f[4] <= 0.337926f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[7] <= 27.946204f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        if (f[13] <= 12.926466f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[9] <= 2.048960f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                } else {
                    if (f[14] <= 12.242996f) {
                        if (f[6] <= 0.019073f) {
                            if (f[12] <= 0.120765f) {
                                if (f[0] <= 508.673187f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                if (f[0] <= 485.865082f) {
                                    if (f[0] <= 242.288345f) {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        if (f[12] <= 0.257677f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[13] <= 13.458036f) {
                                if (f[13] <= -8.689661f) {
                                    if (f[5] <= 0.933543f) {
                                        if (f[0] <= 301.264740f) {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f)
                                        }
                                    } else {
                                        if (f[12] <= 0.054109f) {
                                            return floatArrayOf(0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    if (f[8] <= 34.592239f) {
                                        if (f[15] <= 20.975009f) {
                                            if (f[9] <= -0.665028f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.076923f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.423077f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                if (f[3] <= 277.404968f) {
                                    if (f[7] <= 11.286148f) {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        if (f[14] <= 8.344490f) {
                                            if (f[9] <= 45.254421f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f)
                                }
                            }
                        }
                    } else {
                        if (f[9] <= 28.001538f) {
                            if (f[14] <= 15.316189f) {
                                if (f[8] <= 7.000399f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            } else {
                if (f[12] <= -0.281143f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[10] <= -0.155633f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[10] <= 0.508891f) {
                            if (f[6] <= 0.495397f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f)
                            }
                        } else {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            }
        } else {
            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
        }
    }

    private fun tree3(f: FloatArray): FloatArray {
        if (f[2] <= 525.029648f) {
            if (f[6] <= 0.415455f) {
                if (f[9] <= 57.023413f) {
                    if (f[6] <= -0.458244f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[9] <= -4.969316f) {
                            if (f[0] <= 437.731720f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            if (f[3] <= 308.775513f) {
                                if (f[4] <= 0.135352f) {
                                    if (f[5] <= 0.837877f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    } else {
                                        if (f[9] <= 15.747778f) {
                                            if (f[6] <= 0.105156f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.973214f, 0.000000f, 0.026786f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    if (f[6] <= 0.011171f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        if (f[0] <= 500.589706f) {
                                            return floatArrayOf(0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    }
                                }
                            } else {
                                if (f[10] <= 0.055250f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            }
                        }
                    }
                } else {
                    if (f[12] <= -0.442386f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[6] <= 0.747425f) {
                if (f[12] <= -0.340753f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[1] <= 629.893127f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[0] <= 495.534637f) {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        }
                    }
                }
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        }
    }

    private fun tree4(f: FloatArray): FloatArray {
        if (f[10] <= -0.290862f) {
            if (f[11] <= 0.406558f) {
                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[4] <= -0.429777f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[2] <= 525.029648f) {
                if (f[4] <= 0.363061f) {
                    if (f[12] <= -0.325248f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[9] <= 35.930531f) {
                            if (f[12] <= 0.135213f) {
                                if (f[8] <= 13.673811f) {
                                    if (f[6] <= 0.060551f) {
                                        if (f[5] <= 0.898861f) {
                                            if (f[9] <= -10.479730f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.714286f, 0.000000f, 0.285714f, 0.000000f)
                                            }
                                        } else {
                                            if (f[9] <= -8.899440f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.960000f, 0.000000f, 0.040000f, 0.000000f)
                                            }
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                if (f[7] <= 6.803663f) {
                                    if (f[3] <= 279.422256f) {
                                        if (f[0] <= 481.209122f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    } else {
                                        if (f[8] <= 10.603937f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            }
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    if (f[9] <= 42.008560f) {
                        if (f[13] <= 20.339892f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                if (f[6] <= -0.377282f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[10] <= 0.482143f) {
                        if (f[11] <= 0.626330f) {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[8] <= 17.490690f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            }
        }
    }

    private fun tree5(f: FloatArray): FloatArray {
        if (f[12] <= -0.301055f) {
            if (f[8] <= -2.312289f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[0] <= 387.504364f) {
                if (f[2] <= 511.584030f) {
                    if (f[9] <= 43.964302f) {
                        if (f[8] <= 15.788407f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            } else {
                if (f[0] <= 623.818756f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[2] <= 515.693024f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                    } else {
                        if (f[12] <= 0.659046f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            }
        }
    }

    private fun tree6(f: FloatArray): FloatArray {
        if (f[1] <= 632.090302f) {
            if (f[10] <= -0.185980f) {
                if (f[2] <= 706.101746f) {
                    return floatArrayOf(0.000000f, 0.666667f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            } else {
                if (f[5] <= 0.676366f) {
                    if (f[13] <= 1.907397f) {
                        if (f[10] <= 0.406722f) {
                            if (f[4] <= 0.340784f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[6] <= -0.057469f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    if (f[0] <= 509.102051f) {
                        if (f[9] <= 38.725772f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                    }
                }
            }
        } else {
            if (f[12] <= -0.340753f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[6] <= 0.717026f) {
                    if (f[11] <= 0.746377f) {
                        if (f[4] <= 0.438183f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        } else {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[11] <= 0.804624f) {
                            if (f[13] <= 0.925142f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            } else {
                                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }

    private fun tree7(f: FloatArray): FloatArray {
        if (f[10] <= 0.578611f) {
            if (f[1] <= 634.345581f) {
                if (f[10] <= -0.241637f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[4] <= 0.363061f) {
                        if (f[0] <= 566.779602f) {
                            if (f[15] <= 10.530457f) {
                                if (f[12] <= -0.320932f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    if (f[8] <= 15.420864f) {
                                        if (f[7] <= 16.369744f) {
                                            if (f[9] <= 46.801755f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        if (f[9] <= 91.096455f) {
                                            return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                }
                            } else {
                                if (f[6] <= -0.424984f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    if (f[5] <= 0.547286f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                                    } else {
                                        if (f[9] <= 35.809575f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                }
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                        }
                    } else {
                        if (f[6] <= 0.275308f) {
                            return floatArrayOf(0.000000f, 0.400000f, 0.000000f, 0.000000f, 0.600000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            } else {
                if (f[12] <= 0.659046f) {
                    if (f[5] <= 0.539769f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[4] <= 0.461559f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        } else {
                            return floatArrayOf(0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f)
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[13] <= -9.884368f) {
                if (f[6] <= 0.185389f) {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                }
            } else {
                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        }
    }

    private fun tree8(f: FloatArray): FloatArray {
        if (f[1] <= 632.090302f) {
            if (f[0] <= 389.697052f) {
                if (f[6] <= 0.415455f) {
                    if (f[9] <= 58.991638f) {
                        if (f[6] <= -0.471942f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[5] <= 0.510183f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                }
            } else {
                if (f[1] <= 357.498886f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[8] <= 51.050463f) {
                if (f[10] <= 0.479127f) {
                    if (f[8] <= -15.702157f) {
                        if (f[6] <= -0.696288f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[4] <= -0.141689f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[11] <= 0.425141f) {
                                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                if (f[10] <= 0.046532f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f)
                                }
                            }
                        }
                    }
                } else {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
            }
        }
    }

    private fun tree9(f: FloatArray): FloatArray {
        if (f[4] <= -0.565739f) {
            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
        } else {
            if (f[3] <= 515.986023f) {
                if (f[6] <= -0.469330f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[5] <= 0.698355f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[6] <= 0.065561f) {
                            if (f[7] <= 14.083085f) {
                                if (f[9] <= -8.899440f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                } else {
                                    if (f[10] <= 0.172545f) {
                                        if (f[12] <= 0.145885f) {
                                            if (f[15] <= 18.080817f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.965517f, 0.000000f, 0.034483f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        } else {
                                            if (f[10] <= 0.030084f) {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.400000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.400000f, 0.000000f, 0.200000f, 0.000000f)
                                            }
                                        }
                                    } else {
                                        if (f[6] <= 0.024458f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f)
                                        }
                                    }
                                }
                            } else {
                                if (f[7] <= 28.027182f) {
                                    if (f[10] <= 0.015648f) {
                                        return floatArrayOf(0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[9] <= 35.170344f) {
                                if (f[10] <= 0.033201f) {
                                    if (f[0] <= 476.962692f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                }
            } else {
                if (f[9] <= 27.114932f) {
                    if (f[11] <= 0.354673f) {
                        return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[8] <= 37.782005f) {
                            if (f[10] <= 0.479127f) {
                                if (f[7] <= 6.592653f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        }
                    }
                } else {
                    if (f[8] <= -0.741688f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[12] <= 0.283375f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f)
                        }
                    }
                }
            }
        }
    }

    private fun tree10(f: FloatArray): FloatArray {
        if (f[2] <= 518.109955f) {
            if (f[6] <= 0.415455f) {
                if (f[11] <= 0.804662f) {
                    if (f[12] <= -0.300286f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[1] <= 262.006927f) {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[9] <= 34.848916f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                } else {
                    if (f[6] <= 0.065561f) {
                        if (f[15] <= 19.412265f) {
                            if (f[0] <= 508.673187f) {
                                if (f[15] <= -16.760149f) {
                                    return floatArrayOf(0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    if (f[12] <= 0.216486f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            if (f[12] <= -0.376084f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        if (f[9] <= 28.705332f) {
                            if (f[6] <= 0.102788f) {
                                if (f[10] <= 0.034098f) {
                                    if (f[0] <= 501.902939f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[1] <= 632.266174f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[4] <= 0.603757f) {
                    if (f[6] <= -0.302990f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[6] <= 0.708702f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }

    private fun tree11(f: FloatArray): FloatArray {
        if (f[1] <= 369.498230f) {
            if (f[12] <= -0.300325f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[5] <= 0.676366f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[8] <= 7.824483f) {
                        if (f[6] <= 0.065561f) {
                            if (f[9] <= -8.811160f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            } else {
                                if (f[10] <= 0.151228f) {
                                    if (f[9] <= 14.084997f) {
                                        if (f[5] <= 1.051908f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            if (f[11] <= 0.874128f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    if (f[7] <= 11.762237f) {
                                        if (f[6] <= -0.101251f) {
                                            return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                }
                            }
                        } else {
                            if (f[9] <= 28.705332f) {
                                if (f[4] <= 0.099071f) {
                                    if (f[8] <= 0.520336f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    } else {
                                        if (f[4] <= 0.028727f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.833333f, 0.000000f, 0.166667f, 0.000000f)
                                        }
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        if (f[15] <= 11.111184f) {
                            if (f[8] <= 42.614098f) {
                                if (f[12] <= 0.243500f) {
                                    if (f[0] <= 484.704330f) {
                                        if (f[14] <= 1.879492f) {
                                            return floatArrayOf(0.000000f, 0.600000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.400000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            if (f[8] <= 12.314542f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    if (f[4] <= 0.027705f) {
                                        return floatArrayOf(0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.666667f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            if (f[15] <= 22.844118f) {
                                if (f[9] <= 32.013001f) {
                                    if (f[3] <= 290.850754f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.333333f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                }
            }
        } else {
            if (f[10] <= 0.493065f) {
                if (f[7] <= -7.131010f) {
                    if (f[13] <= 5.215870f) {
                        if (f[6] <= 0.930330f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[6] <= 0.570340f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    if (f[8] <= 23.930951f) {
                        if (f[0] <= 619.111450f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    }
                }
            } else {
                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        }
    }

    private fun tree12(f: FloatArray): FloatArray {
        if (f[0] <= 614.897888f) {
            if (f[6] <= 0.502626f) {
                if (f[4] <= -0.442853f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[12] <= -0.330339f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[9] <= 37.825756f) {
                            if (f[4] <= 0.454804f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            } else {
                if (f[8] <= 1.342022f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[8] <= -11.141859f) {
                if (f[4] <= 0.085946f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.666667f, 0.000000f)
                }
            } else {
                if (f[3] <= 515.986023f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                } else {
                    if (f[10] <= 0.019302f) {
                        if (f[4] <= 0.263414f) {
                            if (f[12] <= 0.449794f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.666667f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            if (f[11] <= 0.515087f) {
                                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            }
                        }
                    } else {
                        if (f[12] <= 0.682150f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            }
        }
    }

    private fun tree13(f: FloatArray): FloatArray {
        if (f[6] <= 0.934104f) {
            if (f[10] <= -0.271845f) {
                if (f[0] <= 636.657410f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            } else {
                if (f[6] <= -0.448663f) {
                    if (f[8] <= -2.312289f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    if (f[2] <= 525.164703f) {
                        if (f[12] <= 0.358039f) {
                            if (f[0] <= 496.688919f) {
                                if (f[9] <= 22.246318f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    if (f[9] <= 55.992327f) {
                                        return floatArrayOf(0.000000f, 0.750000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.250000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            if (f[10] <= 0.201516f) {
                                if (f[11] <= 0.747352f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        if (f[10] <= 0.497970f) {
                            if (f[0] <= 579.329376f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            }
                        } else {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            }
        } else {
            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
        }
    }

    private fun tree14(f: FloatArray): FloatArray {
        if (f[0] <= 618.505127f) {
            if (f[0] <= 394.798370f) {
                if (f[12] <= -0.308346f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[5] <= 0.681904f) {
                        if (f[1] <= 521.512817f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[8] <= 11.787297f) {
                            if (f[1] <= 297.090973f) {
                                if (f[7] <= 14.314109f) {
                                    if (f[9] <= 32.313210f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            } else {
                                if (f[4] <= 0.160818f) {
                                    return floatArrayOf(0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[8] <= 14.812412f) {
                                if (f[8] <= 12.870015f) {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    if (f[9] <= 10.905510f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                }
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[3] <= 511.184799f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
            } else {
                if (f[5] <= 0.655135f) {
                    if (f[14] <= -12.178573f) {
                        if (f[9] <= -4.166295f) {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[8] <= 6.694799f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        if (f[6] <= 0.081431f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                }
            }
        }
    }

    private fun tree15(f: FloatArray): FloatArray {
        if (f[10] <= 0.591167f) {
            if (f[2] <= 528.160416f) {
                if (f[12] <= -0.317753f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[11] <= 0.728907f) {
                        if (f[4] <= 0.206255f) {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[6] <= -0.003448f) {
                            if (f[14] <= 12.731248f) {
                                if (f[0] <= 526.176727f) {
                                    if (f[9] <= 58.550523f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            } else {
                                if (f[8] <= 23.408546f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[0] <= 501.946274f) {
                                if (f[12] <= 0.374895f) {
                                    if (f[6] <= 0.062267f) {
                                        if (f[15] <= 13.930360f) {
                                            if (f[15] <= -12.461079f) {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        if (f[4] <= 0.375306f) {
                                            if (f[3] <= 206.920219f) {
                                                return floatArrayOf(0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 0.200000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.800000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    if (f[9] <= 55.541903f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        }
                    }
                }
            } else {
                if (f[8] <= 51.050463f) {
                    if (f[0] <= 617.798340f) {
                        if (f[5] <= 0.604934f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.750000f, 0.000000f, 0.000000f, 0.250000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[8] <= -15.719460f) {
                            if (f[7] <= 22.803851f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            if (f[6] <= 0.058910f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                }
            }
        } else {
            if (f[6] <= 0.483972f) {
                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
            }
        }
    }

    private fun tree16(f: FloatArray): FloatArray {
        if (f[3] <= 520.555466f) {
            if (f[6] <= -0.458244f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[6] <= 0.415455f) {
                    if (f[0] <= 488.947281f) {
                        if (f[15] <= 10.580638f) {
                            if (f[9] <= 44.969220f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            if (f[9] <= 34.321139f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[1] <= 629.893127f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[4] <= 0.608092f) {
                    if (f[8] <= -17.399055f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[11] <= 0.452925f) {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[6] <= -0.564650f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            }
                        }
                    }
                } else {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }

    private fun tree17(f: FloatArray): FloatArray {
        if (f[6] <= -0.453796f) {
            if (f[8] <= 1.081409f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[12] <= 0.818397f) {
                if (f[1] <= 629.893127f) {
                    if (f[9] <= 53.362232f) {
                        if (f[10] <= -0.169917f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[6] <= 0.368269f) {
                                if (f[6] <= 0.053110f) {
                                    if (f[0] <= 508.673187f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    if (f[8] <= 1.429998f) {
                                        if (f[0] <= 477.831985f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    if (f[0] <= 501.606140f) {
                        return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    }
                }
            } else {
                if (f[6] <= 0.943017f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }

    private fun tree18(f: FloatArray): FloatArray {
        if (f[12] <= -0.317753f) {
            if (f[1] <= 535.732544f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[5] <= 0.646877f) {
                if (f[1] <= 633.787048f) {
                    if (f[8] <= 10.963049f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    if (f[0] <= 512.196014f) {
                        return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                if (f[2] <= 526.514832f) {
                    if (f[9] <= 30.703818f) {
                        if (f[3] <= 235.638451f) {
                            if (f[9] <= -7.258293f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            } else {
                                if (f[8] <= 15.790915f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[15] <= -11.920692f) {
                                if (f[12] <= 0.294683f) {
                                    if (f[0] <= 482.531265f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.500000f, 0.000000f)
                                }
                            } else {
                                if (f[10] <= 0.030571f) {
                                    if (f[8] <= 13.711777f) {
                                        if (f[15] <= -6.396500f) {
                                            if (f[11] <= 0.994632f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.333333f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            }
                                        } else {
                                            if (f[0] <= 526.101212f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            }
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    if (f[6] <= 0.024921f) {
                                        if (f[9] <= -10.920138f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        } else {
                                            if (f[0] <= 509.884384f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            }
                                        }
                                    } else {
                                        if (f[6] <= 0.085016f) {
                                            if (f[1] <= 266.360657f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            }
                                        } else {
                                            if (f[4] <= 0.224897f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.500000f, 0.000000f)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                }
            }
        }
    }

    private fun tree19(f: FloatArray): FloatArray {
        if (f[4] <= -0.529332f) {
            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
        } else {
            if (f[1] <= 515.844254f) {
                if (f[5] <= 0.673545f) {
                    if (f[4] <= 0.371776f) {
                        if (f[10] <= 0.458800f) {
                            if (f[7] <= 5.858697f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.800000f, 0.000000f, 0.000000f, 0.200000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[2] <= 184.689316f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    if (f[9] <= 37.237336f) {
                        if (f[6] <= 0.065561f) {
                            if (f[0] <= 492.757233f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            if (f[11] <= 0.835148f) {
                                if (f[11] <= 0.802682f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                if (f[7] <= -11.769356f) {
                    if (f[6] <= 0.663699f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    if (f[6] <= -0.359783f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[7] <= 10.867489f) {
                            if (f[10] <= 0.475653f) {
                                if (f[5] <= 0.564368f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                                }
                            } else {
                                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            if (f[10] <= 0.505629f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            } else {
                                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                }
            }
        }
    }

    private fun tree20(f: FloatArray): FloatArray {
        if (f[0] <= 614.897888f) {
            if (f[1] <= 371.676483f) {
                if (f[11] <= 0.819324f) {
                    if (f[12] <= -0.224327f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[5] <= 0.749940f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    if (f[9] <= 40.527844f) {
                        if (f[10] <= 0.195127f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                if (f[4] <= 0.012101f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[3] <= 518.120758f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
            } else {
                if (f[8] <= 49.789295f) {
                    if (f[7] <= 11.808876f) {
                        return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                }
            }
        }
    }

    private fun tree21(f: FloatArray): FloatArray {
        if (f[11] <= 0.362171f) {
            if (f[7] <= 18.151832f) {
                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[4] <= 0.747099f) {
                if (f[3] <= 520.555466f) {
                    if (f[0] <= 501.946274f) {
                        if (f[12] <= -0.317753f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[11] <= 0.841019f) {
                                if (f[4] <= 0.154853f) {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    if (f[6] <= 0.500600f) {
                                        return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                if (f[12] <= 0.145058f) {
                                    if (f[9] <= 47.115151f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    if (f[5] <= 0.734139f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        if (f[14] <= 6.476017f) {
                                            if (f[15] <= 6.546446f) {
                                                return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                    }
                } else {
                    if (f[8] <= 37.782005f) {
                        if (f[5] <= 0.338396f) {
                            if (f[6] <= -0.281085f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                if (f[0] <= 632.359283f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[4] <= -0.496257f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                if (f[8] <= -9.079047f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.666667f, 0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    }
                }
            } else {
                if (f[2] <= 480.107452f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }

    private fun tree22(f: FloatArray): FloatArray {
        if (f[6] <= -0.416612f) {
            if (f[8] <= -2.312289f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[2] <= 518.109955f) {
                if (f[4] <= 0.329977f) {
                    if (f[12] <= 0.145134f) {
                        if (f[0] <= 505.508789f) {
                            if (f[6] <= 0.094817f) {
                                if (f[7] <= 14.905859f) {
                                    if (f[13] <= -8.798901f) {
                                        if (f[8] <= 19.549170f) {
                                            if (f[12] <= 0.106802f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        if (f[9] <= 66.191083f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                } else {
                                    if (f[6] <= 0.031376f) {
                                        return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                        }
                    } else {
                        if (f[8] <= 25.572327f) {
                            if (f[0] <= 475.775360f) {
                                if (f[12] <= 0.194103f) {
                                    if (f[9] <= 35.417423f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            if (f[9] <= 66.441185f) {
                                return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                } else {
                    if (f[0] <= 222.823929f) {
                        return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                if (f[10] <= 0.497970f) {
                    if (f[8] <= 49.789295f) {
                        if (f[12] <= 0.618715f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    }
                } else {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }

    private fun tree23(f: FloatArray): FloatArray {
        if (f[10] <= 0.575076f) {
            if (f[12] <= -0.291648f) {
                if (f[4] <= -0.015539f) {
                    if (f[1] <= 487.644775f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    if (f[1] <= 558.698242f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                if (f[2] <= 518.109955f) {
                    if (f[0] <= 501.946274f) {
                        if (f[6] <= 0.415455f) {
                            if (f[11] <= 0.887683f) {
                                if (f[8] <= 7.575901f) {
                                    if (f[9] <= 31.840211f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    if (f[15] <= 6.346062f) {
                                        return floatArrayOf(0.000000f, 0.750000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.250000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                if (f[6] <= 0.070218f) {
                                    if (f[12] <= 0.216486f) {
                                        if (f[15] <= 18.253120f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                    }
                } else {
                    if (f[6] <= 0.715356f) {
                        if (f[2] <= 752.895966f) {
                            if (f[8] <= 29.925121f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            }
                        } else {
                            if (f[4] <= -0.367452f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            }
        } else {
            if (f[4] <= 0.678198f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
            } else {
                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        }
    }

    private fun tree24(f: FloatArray): FloatArray {
        if (f[1] <= 632.090302f) {
            if (f[12] <= -0.317753f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[3] <= 523.334961f) {
                    if (f[6] <= 0.425599f) {
                        if (f[15] <= 15.408606f) {
                            if (f[7] <= 13.170810f) {
                                if (f[2] <= 288.663757f) {
                                    if (f[9] <= -5.060220f) {
                                        if (f[0] <= 478.286880f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    } else {
                                        if (f[12] <= 0.201752f) {
                                            if (f[8] <= 14.715215f) {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.952000f, 0.000000f, 0.048000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.235294f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.764706f, 0.000000f)
                                            }
                                        } else {
                                            if (f[0] <= 521.408936f) {
                                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                            }
                                        }
                                    }
                                } else {
                                    if (f[0] <= 487.519012f) {
                                        if (f[9] <= 39.128528f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                }
                            } else {
                                if (f[4] <= -0.014273f) {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    if (f[0] <= 472.911682f) {
                                        if (f[7] <= 14.935892f) {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        } else {
                                            return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                }
                            }
                        } else {
                            if (f[15] <= 17.776382f) {
                                if (f[3] <= 269.228737f) {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.250000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.750000f, 0.000000f)
                                }
                            } else {
                                if (f[2] <= 202.359711f) {
                                    if (f[15] <= 25.926732f) {
                                        return floatArrayOf(0.000000f, 0.750000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.250000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        } else {
            if (f[5] <= 0.671085f) {
                if (f[12] <= 0.582573f) {
                    if (f[6] <= -0.360050f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[14] <= 14.767028f) {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.333333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.666667f)
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
            }
        }
    }

    private fun tree25(f: FloatArray): FloatArray {
        if (f[5] <= 0.664605f) {
            if (f[8] <= 21.156599f) {
                if (f[4] <= -0.565739f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[9] <= 27.146401f) {
                        if (f[4] <= 0.531150f) {
                            if (f[7] <= 11.546136f) {
                                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                if (f[0] <= 493.889709f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[6] <= -0.197899f) {
                            if (f[11] <= 0.433631f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.166667f, 0.000000f, 0.833333f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                }
            } else {
                if (f[6] <= -0.223518f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[6] <= 0.975361f) {
                        if (f[0] <= 330.366501f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.250000f, 0.000000f, 0.750000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            }
        } else {
            if (f[0] <= 496.587921f) {
                if (f[8] <= 13.771864f) {
                    if (f[9] <= 32.313210f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            } else {
                if (f[1] <= 517.989990f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                }
            }
        }
    }

    private fun tree26(f: FloatArray): FloatArray {
        if (f[1] <= 367.012863f) {
            if (f[11] <= 0.836878f) {
                if (f[6] <= 0.374867f) {
                    if (f[5] <= 0.690677f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[6] <= 0.012315f) {
                            if (f[14] <= 1.470595f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            }
                        } else {
                            if (f[10] <= -0.009231f) {
                                return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f)
                            } else {
                                if (f[9] <= 26.599648f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                }
            } else {
                if (f[0] <= 504.329559f) {
                    if (f[12] <= 0.132189f) {
                        if (f[9] <= 51.853094f) {
                            if (f[12] <= -0.442206f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[9] <= 30.994087f) {
                            if (f[13] <= -12.637558f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                }
            }
        } else {
            if (f[4] <= -0.496257f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[0] <= 501.606140f) {
                    return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[6] <= -0.298338f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        if (f[8] <= 48.531488f) {
                            return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        }
                    }
                }
            }
        }
    }

    private fun tree27(f: FloatArray): FloatArray {
        if (f[4] <= -0.565739f) {
            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
        } else {
            if (f[12] <= 0.816228f) {
                if (f[5] <= 0.665697f) {
                    if (f[12] <= -0.240271f) {
                        if (f[3] <= 529.459854f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[3] <= 510.188492f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        } else {
                            if (f[8] <= 22.116333f) {
                                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.333333f)
                            }
                        }
                    }
                } else {
                    if (f[1] <= 517.989990f) {
                        if (f[15] <= 13.215289f) {
                            if (f[14] <= 8.563066f) {
                                if (f[9] <= -9.694122f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                } else {
                                    if (f[8] <= 8.248156f) {
                                        if (f[7] <= 16.496264f) {
                                            if (f[4] <= 0.176739f) {
                                                return floatArrayOf(0.000000f, 0.028302f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.962264f, 0.000000f, 0.009434f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.400000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.400000f, 0.000000f, 0.200000f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                        }
                                    } else {
                                        if (f[8] <= 24.679728f) {
                                            if (f[5] <= 0.852662f) {
                                                return floatArrayOf(0.000000f, 0.750000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.250000f, 0.000000f)
                                            } else {
                                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.117647f, 0.000000f, 0.882353f, 0.000000f)
                                            }
                                        } else {
                                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                        }
                                    }
                                }
                            } else {
                                if (f[9] <= 39.528111f) {
                                    if (f[0] <= 475.976242f) {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                    } else {
                                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                                    }
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[9] <= 33.107295f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                    }
                }
            } else {
                if (f[1] <= 468.577225f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }

    private fun tree28(f: FloatArray): FloatArray {
        if (f[0] <= 614.897888f) {
            if (f[8] <= 13.618562f) {
                if (f[2] <= 506.009720f) {
                    if (f[15] <= 15.002509f) {
                        if (f[4] <= 0.228144f) {
                            if (f[11] <= 0.787249f) {
                                return floatArrayOf(0.000000f, 0.333333f, 0.000000f, 0.000000f, 0.666667f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                if (f[7] <= 19.663605f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                } else {
                    if (f[0] <= 382.704712f) {
                        return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            } else {
                if (f[12] <= -0.278693f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[9] <= 51.727774f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                    } else {
                        return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                    }
                }
            }
        } else {
            if (f[6] <= 0.688035f) {
                if (f[11] <= 0.714936f) {
                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                } else {
                    if (f[2] <= 526.514832f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                    } else {
                        if (f[12] <= -0.377430f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        }
                    }
                }
            } else {
                return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        }
    }

    private fun tree29(f: FloatArray): FloatArray {
        if (f[0] <= 394.798370f) {
            if (f[1] <= 545.193054f) {
                if (f[11] <= 0.817719f) {
                    if (f[5] <= 0.334317f) {
                        if (f[4] <= 0.392412f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    } else {
                        if (f[4] <= 0.320886f) {
                            if (f[5] <= 0.634897f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                        }
                    }
                } else {
                    if (f[12] <= 0.114853f) {
                        if (f[9] <= 30.541074f) {
                            if (f[3] <= 309.551361f) {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        } else {
                            if (f[6] <= -0.024325f) {
                                return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            }
                        }
                    } else {
                        if (f[15] <= 10.005354f) {
                            if (f[12] <= 0.195763f) {
                                if (f[10] <= -0.060364f) {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            } else {
                                if (f[9] <= 46.374047f) {
                                    return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f)
                                } else {
                                    return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                                }
                            }
                        } else {
                            if (f[12] <= 0.462327f) {
                                return floatArrayOf(0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                            } else {
                                return floatArrayOf(0.000000f, 0.500000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.500000f, 0.000000f, 0.000000f)
                            }
                        }
                    }
                }
            } else {
                return floatArrayOf(1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            }
        } else {
            if (f[4] <= -0.541546f) {
                return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
            } else {
                if (f[12] <= 0.659046f) {
                    if (f[3] <= 524.890411f) {
                        return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f)
                    } else {
                        if (f[5] <= 0.539769f) {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                        } else {
                            return floatArrayOf(0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 1.000000f)
                        }
                    }
                } else {
                    return floatArrayOf(0.000000f, 0.000000f, 1.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f, 0.000000f)
                }
            }
        }
    }
}
