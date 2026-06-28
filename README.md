# Camera Filter — LSPosed Module

LSPosed/Xposed module for devices with missing physical camera sensors (e.g. Poco X3 Pro without wide/macro/depth modules).

Hooks `android.hardware.camera2.CameraManager.getCameraIdList()` and returns only camera ID `"0"` (main rear camera), hiding all other IDs from apps and the system camera stack.

## Build

```bash
./gradlew assembleDebug
```

Debug APK: `app/build/outputs/apk/debug/app-debug.apk`

## Install

1. Install the APK on your device.
2. Enable the module in **LSPosed Manager**.
3. Select scope: at minimum **System Framework** (`android`) and your **Camera** app.
4. Reboot the device.

## Logs

Filter logcat by tag `CameraFilter` to see filtered camera ID lists.
