package com.bepinex.android.fusion

import android.content.Context
import android.os.Looper
import android.widget.Toast
import com.bepinex.android.BepInExLog
import top.canyie.pine.Pine
import top.canyie.pine.callback.MethodHook

object ToastHooks {

    @Volatile
    private var hostContext: Context? = null

    private var installed = false

    fun installHooks(context: Context) {
        // Desactivado para evitar crash SIGSEGV en libart.so (Android 12 / MIUI 14)
        BepInExLog.i("ToastHooks disabled for Android 12 fix")
        installed = true
        return
    }
}
