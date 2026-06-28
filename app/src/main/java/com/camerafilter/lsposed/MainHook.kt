package com.camerafilter.lsposed

import android.util.Log
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage

class MainHook : IXposedHookLoadPackage {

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
                            .filterIsInstance<String>()
                            .filter { it == MAIN_CAMERA_ID }
                            .toTypedArray()

                        param.result = if (filtered.isNotEmpty()) {
                            filtered
                        } else {
                            arrayOf(MAIN_CAMERA_ID)
                        }

                        Log.i(
                            TAG,
                            "getCameraIdList() in ${lpparam.packageName}: " +
                                "original=${original.contentToString()} -> " +
                                "filtered=${(param.result as Array<*>).contentToString()}"
                        )
                    }
                }
            )

            XposedBridge.log("$TAG: hooked CameraManager.getCameraIdList() in ${lpparam.packageName}")
        } catch (t: Throwable) {
            XposedBridge.log("$TAG: failed to hook in ${lpparam.packageName}: ${t.message}")
        }
    }

    companion object {
        private const val TAG = "CameraFilterLsposed"
        private const val MAIN_CAMERA_ID = "0"
    }
}
