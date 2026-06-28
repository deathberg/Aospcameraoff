# Aosp Camera Off

LSPosed-модуль для Poco X3 Pro (vayu) и аналогичных устройств, где физически отсутствуют дополнительные модули камер (ширик, макро, depth).

## Что делает модуль

Перехватывает `android.hardware.camera2.CameraManager.getCameraIdList()` и возвращает только ID `0` (основная камера). Все остальные ID камер скрываются от приложений.

## Сборка

```bash
./gradlew assembleDebug
```

Готовый APK: `app/build/outputs/apk/debug/app-debug.apk`

## Установка

1. Установите APK на устройство с root и LSPosed.
2. Откройте LSPosed Manager → включите модуль **Aosp Camera Off**.
3. В scope выберите целевые приложения:
   - `android` (system framework)
   - системное приложение камеры (`org.codeaurora.snapcam`, `com.android.camera2` и т.д.)
4. Перезагрузите устройство или принудительно остановите целевые приложения.

## Логи

Фильтрация камер логируется в Xposed/LSPosed log с тегом `AospCameraOff`.
