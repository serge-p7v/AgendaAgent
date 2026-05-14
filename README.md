# AgendaAgent

1. Download gemma-4-E2B-it.litertlm from litert-community on Hugging Face
2. Push the file to the emulator
```
adb shell mkdir -p /data/local/tmp/llm/

adb push gemma-4-E2B-it.litertlm /data/local/tmp/llm/gemma-4-E2B-it.litertlm
```
3. Run `MainActivity.kt` in Android Studio