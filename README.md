# Camera Off Filter

LSPosed module for Poco X3 Pro (vayu) and similar devices where extra camera sensors (wide, macro, depth) are missing on the board but still exposed by the HAL.

## What it does

Hooks `android.hardware.camera2.CameraManager.getCameraIdList()` and returns only camera ID `"0"` (main rear camera). All other camera IDs are hidden from apps.

## Build

```bash
./gradlew assembleDebug
```

Output: `app/build/outputs/apk/debug/app-debug.apk`

## Install & enable

1. Install the APK on a rooted device with LSPosed.
2. Open LSPosed Manager → Modules → enable **Camera Off Filter**.
3. Scope the module to the system camera app (e.g. `org.codeaurora.snapcam`, `com.android.camera`) and/or `android` if needed.
4. Reboot or force-stop the camera app.

## Logs

Filter logcat by tag `CameraOff` or XposedBridge for hook activity.
