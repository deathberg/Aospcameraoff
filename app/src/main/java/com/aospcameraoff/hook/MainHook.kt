package com.aospcameraoff.hook

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage

class MainHook : IXposedHookLoadPackage {

    companion object {
        private const val TAG = "AospCameraOff"
        private const val MAIN_CAMERA_ID = "0"
    }

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        try {
            XposedHelpers.findAndHookMethod(
                "android.hardware.camera2.CameraManager",
                lpparam.classLoader,
                "getCameraIdList",
                object : XC_MethodHook() {
                    override fun afterHookedMethod(param: MethodHookParam) {
                        val original = param.result as? Array<*> ?: return
                        val filtered = original
                            .mapNotNull { it as? String }
                            .filter { it == MAIN_CAMERA_ID }
                            .toTypedArray()

                        if (filtered.size != original.size) {
                            XposedBridge.log(
                                "$TAG [${lpparam.packageName}]: " +
                                    "${original.contentToString()} -> ${filtered.contentToString()}"
                            )
                            param.result = filtered
                        }
                    }
                }
            )
        } catch (t: Throwable) {
            XposedBridge.log("$TAG: Failed to hook in ${lpparam.packageName}: ${t.message}")
        }
    }
}
