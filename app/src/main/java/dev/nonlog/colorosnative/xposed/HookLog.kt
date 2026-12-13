package dev.nonlog.colorosnative.xposed

import android.util.Log

internal object HookLog {
    const val TAG = "ColorOSNative"

    @JvmStatic
    fun i(tag: String, message: String) {
        Log.i(tag, message)
        try {
            ModuleRuntime.moduleOrNull()?.log(Log.INFO, tag, message)
        } catch (_: Throwable) {
        }
    }

    @JvmStatic
    fun w(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) {
            Log.w(tag, message, throwable)
            try {
                ModuleRuntime.moduleOrNull()?.log(Log.WARN, tag, message, throwable)
            } catch (_: Throwable) {
            }
        } else {
            Log.w(tag, message)
            try {
                ModuleRuntime.moduleOrNull()?.log(Log.WARN, tag, message)
            } catch (_: Throwable) {
            }
        }
    }

    @JvmStatic
    fun e(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) {
            Log.e(tag, message, throwable)
            try {
                ModuleRuntime.moduleOrNull()?.log(Log.ERROR, tag, message, throwable)
            } catch (_: Throwable) {
            }
        } else {
            Log.e(tag, message)
            try {
                ModuleRuntime.moduleOrNull()?.log(Log.ERROR, tag, message)
            } catch (_: Throwable) {
            }
        }
    }
}
