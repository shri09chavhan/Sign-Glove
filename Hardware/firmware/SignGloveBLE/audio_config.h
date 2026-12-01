#pragma once
#include <stdint.h>

// Android must send signed little-endian PCM16 mono at 16 kHz.
#define AUDIO_SAMPLE_RATE 16000
#define AUDIO_FRAME_SAMPLES 256
#define AUDIO_RING_BYTES 8192
#define AUDIO_START_BYTES 3200       // 100 ms startup buffer
#define BLE_ATT_PAYLOAD_MAX 244      // MTU 247 minus ATT opcode+handle

// Fixed conservative software gain: Q8 128 = 0.5x. Adjust only after listening.
#define AUDIO_VOLUME_Q8 224
#define AUDIO_LIMITER_PEAK 28000     // about -1.4 dBFS; does not guarantee speaker power
