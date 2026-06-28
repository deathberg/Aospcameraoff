# Camera Filter LSPosed Module

LSPosed module that hooks `android.hardware.camera2.CameraManager.getCameraIdList()` and exposes only camera ID `0` (main camera). Useful on devices where extra camera modules are missing but still reported by the HAL.

## Build

```bash
./gradlew assembleDebug
```

## Output APK

```
app/build/outputs/apk/debug/app-debug.apk
```

## Installation

1. Install the APK on a device with LSPosed (Magisk + Zygisk).
2. Enable the module in LSPosed Manager.
3. Set scope to the system camera app and any other apps that crash when probing missing cameras (e.g. `com.android.camera`, `org.codeaurora.snapcam`, or your vendor camera package).
4. Reboot.

## Hook behavior

- Target: `CameraManager.getCameraIdList()`
- Result: only `"0"` is returned; all other camera IDs are filtered out.

## Logs

Filter logcat by tag `CameraFilterLsposed`.
