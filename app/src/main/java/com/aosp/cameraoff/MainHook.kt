package com.aosp.cameraoff

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage

class MainHook : IXposedHookLoadPackage {

    companion object {
        private const val TAG = "CameraOff"
        private const val MAIN_CAMERA_ID = "0"
        private const val CAMERA_MANAGER = "android.hardware.camera2.CameraManager"
    }

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        hookGetCameraIdList(lpparam.classLoader)
    }

    private fun hookGetCameraIdList(classLoader: ClassLoader) {
        try {
            XposedHelpers.findAndHookMethod(
                CAMERA_MANAGER,
                classLoader,
                "getCameraIdList",
                object : XC_MethodHook() {
                    override fun afterHookedMethod(param: MethodHookParam) {
                        val original = param.result as? Array<*> ?: return
                        val originalIds = original.map { it.toString() }

                        if (originalIds == listOf(MAIN_CAMERA_ID)) {
                            return
                        }

                        val filtered = if (MAIN_CAMERA_ID in originalIds) {
                            arrayOf(MAIN_CAMERA_ID)
                        } else {
                            emptyArray()
                        }

                        param.result = filtered
                        XposedBridge.log(
                            "$TAG [${param.thisObject?.javaClass?.name}]: " +
                                "getCameraIdList ${originalIds.joinToString()} -> ${filtered.contentToString()}"
                        )
                    }
                }
            )
            XposedBridge.log("$TAG: hooked CameraManager.getCameraIdList()")
        } catch (t: Throwable) {
            XposedBridge.log("$TAG: failed to hook getCameraIdList: ${t.message}")
        }
    }
}
