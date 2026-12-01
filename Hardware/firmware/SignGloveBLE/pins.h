#pragma once
// ESP32-C3 SuperMini audio pins. Verify the exact clone exposes these pads.
// GPIO5/6/7 are used for I2S; GPIO10 drives MAX98357A SD_MODE (LOW=mute).
#ifndef PIN_I2S_BCLK
#define PIN_I2S_BCLK 5
#endif
#ifndef PIN_I2S_LRC
#define PIN_I2S_LRC 6
#endif
#ifndef PIN_I2S_DIN
#define PIN_I2S_DIN 7
#endif
#ifndef PIN_AUDIO_SD
#define PIN_AUDIO_SD 10
#endif
