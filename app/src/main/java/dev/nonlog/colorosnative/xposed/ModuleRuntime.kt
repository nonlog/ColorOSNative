package dev.nonlog.colorosnative.xposed

import android.content.SharedPreferences
import android.os.ParcelFileDescriptor
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import java.lang.reflect.Constructor
import java.lang.reflect.Executable
import java.lang.reflect.Method
import java.util.concurrent.ConcurrentHashMap

abstract class MethodHook {
    class Param(val thisObject: Any?, val args: Array<Any?>) {
        var result: Any? = null
            set(value) {
                field = value
                returnEarly = true
            }
        var throwable: Throwable? = null
        var returnEarly: Boolean = false
            internal set
    }

    open fun before(param: Param) {}
    open fun after(param: Param) {}
}

object ModuleRuntime {
    private val experiment: String by lazy {
        val name = runCatching {
            Class.forName("android.os.SystemProperties").getMethod("get", String::class.java)
                .invoke(null, "debug.cn.shade_test") as String
        }.getOrDefault("")
        android.util.Log.i("CN-FrameStudy", "group=$name")
        name
    }

    @JvmStatic fun skipForStudy(group: String): Boolean {
        if (experiment != group) return false
        android.util.Log.i("CN-FrameStudy", "skipped=$group")
        return true
    }
    @Volatile
    private var module: XposedModule? = null

    @Volatile
    private var nativePrefs: SharedPreferences? = null

    @Volatile
    private var fontPrefs: SharedPreferences? = null

    private val installedKeys = ConcurrentHashMap.newKeySet<String>()
    private val boolCache = ConcurrentHashMap<String, Boolean>()
    private val intCache = ConcurrentHashMap<String, Int>()
    private val stringCache = ConcurrentHashMap<String, String>()
    private const val NULL_SENTINEL = "\u0000__NULL__"

    @JvmField
    @Volatile
    var prefGeneration: Int = 1

    @Volatile
    var onPrefsChanged: (() -> Unit)? = null

    private val nativePrefChangeListener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        if (key == null) {
            boolCache.clear()
            intCache.clear()
            stringCache.clear()
        } else {
            boolCache.remove(key)
            intCache.remove(key)
            stringCache.remove(key)
        }
        prefGeneration++
        onPrefsChanged?.invoke()
    }

    @JvmStatic
    fun attach(m: XposedModule) {
        module = m
        boolCache.clear()
        intCache.clear()
        stringCache.clear()
        prefGeneration++
        onPrefsChanged?.invoke()
        runCatching {
            val prefs = m.getRemotePreferences(PrefKeys.GROUP_NATIVE)
            nativePrefs = prefs
            prefs.registerOnSharedPreferenceChangeListener(nativePrefChangeListener)
        }.onFailure { HookLog.w(HookLog.TAG, "Failed to attach native remote prefs", it) }
        runCatching { fontPrefs = m.getRemotePreferences(PrefKeys.GROUP_FONTS) }
            .onFailure { HookLog.w(HookLog.TAG, "Failed to attach font remote prefs", it) }
    }

    @JvmStatic
    fun moduleOrNull(): XposedModule? = module

    @JvmStatic
    fun requireModule(): XposedModule = requireNotNull(module) { "XposedModule not attached" }

    @JvmStatic
    fun nativePrefs(): SharedPreferences? = nativePrefs

    @JvmStatic
    fun fontPrefs(): SharedPreferences? = fontPrefs

    @JvmStatic
    fun openRemoteFile(name: String): ParcelFileDescriptor = requireModule().openRemoteFile(name)

    @JvmStatic
    fun moduleSourceDir(): String = requireModule().moduleApplicationInfo.sourceDir

    @JvmStatic
    fun getBool(key: String, default: Boolean = false): Boolean {
        boolCache[key]?.let { return it }
        val prefs = nativePrefs ?: return default
        val resolved = runCatching { prefs.getBoolean(key, default) }.getOrDefault(default)
        boolCache[key] = resolved
        return resolved
    }

    @JvmStatic
    fun getInt(key: String, default: Int = 0): Int {
        intCache[key]?.let { return it }
        val prefs = nativePrefs ?: return default
        val resolved = runCatching { prefs.getInt(key, default) }.getOrDefault(default)
        intCache[key] = resolved
        return resolved
    }

    @JvmStatic
    fun getString(key: String, default: String? = null): String? {
        stringCache[key]?.let { return if (it == NULL_SENTINEL) default else it }
        val prefs = nativePrefs ?: return default
        val resolved = runCatching { prefs.getString(key, default) }.getOrNull()
        stringCache[key] = resolved ?: NULL_SENTINEL
        return resolved ?: default
    }

    @JvmStatic
    fun deoptimize(executable: Executable) {
        runCatching { requireModule().deoptimize(executable) }
    }

    @JvmStatic
    fun hookFast(key: String, executable: Executable, hooker: XposedInterface.Hooker): Boolean {
        if (!installedKeys.add(key)) return false
        when (executable) {
            is Method -> requireModule().hook(executable).intercept(hooker)
            is Constructor<*> -> requireModule().hook(executable).intercept(hooker)
            else -> return false
        }
        return true
    }

    @JvmStatic
    fun hookMethod(executable: Executable, callback: MethodHook) {
        val hooker = XposedInterface.Hooker { chain ->
            val args = chain.args.toTypedArray()
            val param = MethodHook.Param(chain.thisObject, args)
            callback.before(param)
            if (!param.returnEarly) {
                try {
                    param.result = chain.proceed(param.args)
                } catch (t: Throwable) {
                    param.throwable = t
                }
            }
            callback.after(param)
            param.throwable?.let { throw it }
            param.result
        }
        when (executable) {
            is Method -> requireModule().hook(executable).intercept(hooker)
            is Constructor<*> -> requireModule().hook(executable).intercept(hooker)
        }
    }

    @JvmStatic
    fun hookAllMethods(clazz: Class<*>, name: String, callback: MethodHook): Int {
        var count = 0
        clazz.declaredMethods.filter { it.name == name }.forEach { m ->
            hookMethod(m, callback)
            count++
        }
        return count
    }

    @JvmStatic
    fun hookAllConstructors(clazz: Class<*>, callback: MethodHook): Int {
        var count = 0
        clazz.declaredConstructors.forEach { c ->
            hookMethod(c, callback)
            count++
        }
        return count
    }
}
