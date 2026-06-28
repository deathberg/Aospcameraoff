package com.vayu.camfilter

import android.hardware.camera2.CameraManager
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage

class MainHook : IXposedHookLoadPackage {

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        try {
            XposedHelpers.findAndHookMethod(
                CameraManager::class.java,
                "getCameraIdList",
                object : XC_MethodHook() {
                    override fun afterHookedMethod(param: MethodHookParam) {
                        val original = param.result as? Array<*> ?: return
                        val filtered = original
                            .filterIsInstance<String>()
                            .filter { it == "0" }
                            .toTypedArray()

                        if (filtered.size != original.size) {
                            XposedBridge.log(
                                TAG + " [${lpparam.packageName}] " +
                                    "Filtered camera IDs: ${original.contentToString()} -> ${filtered.contentToString()}"
                            )
                        }

                        param.result = filtered
                    }
                }
            )
        } catch (t: Throwable) {
            XposedBridge.log(TAG + " Failed to hook getCameraIdList in ${lpparam.packageName}: ${t.message}")
        }
    }

    companion object {
        private const val TAG = "CameraFilter"
    }
}
