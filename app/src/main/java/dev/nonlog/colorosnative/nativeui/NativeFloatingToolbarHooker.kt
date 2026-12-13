package dev.nonlog.colorosnative.nativeui

import android.os.Build
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.InvocationHandler
import java.lang.reflect.Proxy
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Restores pure stock Android 16/17 long-press text selection `FloatingToolbar`
 * (`LocalFloatingToolbarPopup`) by replacing ColorOS's COUI/AIWriter `IFloatingToolbarExt`,
 * `ILocalFloatingToolbarPopupExt`, and `IOverflowPanel*Ext` implementations with AOSP's default
 * interface implementations.
 */
internal object NativeFloatingToolbarHooker {
    private const val TAG = "ColorOSNative-TextMenu"
    private val installed = AtomicBoolean(false)
    private val proxyCache = ConcurrentHashMap<Class<*>, Any>()

    private val EXT_INTERFACES = setOf(
        "com.android.internal.widget.floatingtoolbar.IFloatingToolbarExt",
        "com.android.internal.widget.floatingtoolbar.ILocalFloatingToolbarPopupExt",
        "com.android.internal.widget.floatingtoolbar.ILocalFloatingToolbarPopupHelperExt",
        "com.android.internal.widget.floatingtoolbar.IOverflowPanelExt",
        "com.android.internal.widget.floatingtoolbar.IOverflowPanelViewHelperExt",
    )

    private fun isEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.NATIVE_FLOATING_TOOLBAR, true)

    fun hook(loader: ClassLoader) {
        if (!installed.compareAndSet(false, true)) return
        runCatching {
            var count = 0
            // 1. Intercept ExtLoader$ExtBuilder.create() when constructing floating toolbar extensions
            val builderClass = Reflect.findClassIfExists("system.ext.loader.core.ExtLoader\$ExtBuilder", loader)
            if (builderClass != null) {
                val typeField = builderClass.declaredFields.firstOrNull { it.type == Class::class.java }?.apply {
                    isAccessible = true
                }
                val createMethod = builderClass.declaredMethods.firstOrNull {
                    it.name == "create" && it.parameterCount == 0
                }
                if (typeField != null && createMethod != null) {
                    if (ModuleRuntime.hookFast("text-menu:extloader-create", createMethod, XposedInterface.Hooker { chain ->
                            val builder = chain.thisObject ?: return@Hooker chain.proceed()
                            val extType = runCatching { typeField.get(builder) as? Class<*> }.getOrNull()
                            if (extType != null && extType.isInterface && EXT_INTERFACES.contains(extType.name) && isEnabled()) {
                                buildAospDefaultProxy(extType)
                            } else {
                                chain.proceed()
                            }
                        })) {
                        count++
                    }
                }
            }

            // 2. Also hook FloatingToolbar & LocalFloatingToolbarPopup constructors directly in case fields were pre-bound
            listOf(
                "com.android.internal.widget.floatingtoolbar.FloatingToolbar",
                "com.android.internal.widget.floatingtoolbar.LocalFloatingToolbarPopup",
            ).forEach { className ->
                val cls = Reflect.findClassIfExists(className, loader) ?: return@forEach
                val extFields = cls.declaredFields.filter { f ->
                    f.type.isInterface && EXT_INTERFACES.contains(f.type.name)
                }.onEach { it.isAccessible = true }
                if (extFields.isEmpty()) return@forEach
                cls.declaredConstructors.forEachIndexed { idx, ctor ->
                    if (ModuleRuntime.hookFast("text-menu:ctor:${cls.simpleName}:$idx", ctor, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val self = chain.thisObject
                            if (self != null && isEnabled()) {
                                extFields.forEach { f ->
                                    runCatching { f.set(self, buildAospDefaultProxy(f.type)) }
                                }
                            }
                            res
                        })) {
                        count++
                    }
                }
            }
            if (count > 0) {
                HookLog.i(TAG, "Installed native AOSP FloatingToolbar hooks ($count hooks)")
            }
        }.onFailure {
            HookLog.w(TAG, "FloatingToolbar hook skipped", it)
        }
    }

    @Volatile private var invokeDefaultMethod: java.lang.reflect.Method? = null
    @Volatile private var invokeDefaultResolved = false

    private fun resolveInvokeDefault(): java.lang.reflect.Method? {
        if (invokeDefaultResolved) return invokeDefaultMethod
        invokeDefaultMethod = runCatching {
            InvocationHandler::class.java.getMethod(
                "invokeDefault",
                Any::class.java,
                java.lang.reflect.Method::class.java,
                Array<Any>::class.java,
            )
        }.getOrNull()
        invokeDefaultResolved = true
        return invokeDefaultMethod
    }

    private fun buildAospDefaultProxy(iface: Class<*>): Any {
        return proxyCache.getOrPut(iface) {
            Proxy.newProxyInstance(iface.classLoader, arrayOf(iface)) { proxy, method, args ->
                when (method.name) {
                    "equals" -> proxy === args?.firstOrNull()
                    "hashCode" -> System.identityHashCode(proxy)
                    "toString" -> "AospDefaultProxy(${iface.simpleName})"
                    else -> {
                        if (method.isDefault) {
                            val inv = resolveInvokeDefault()
                            if (inv != null) {
                                try {
                                    inv.invoke(null, proxy, method, args ?: emptyArray<Any?>())
                                } catch (_: Throwable) {
                                    fallbackValue(method.returnType, args)
                                }
                            } else {
                                fallbackValue(method.returnType, args)
                            }
                        } else {
                            fallbackValue(method.returnType, args)
                        }
                    }
                }
            }
        }
    }

    private fun fallbackValue(returnType: Class<*>, args: Array<out Any?>?): Any? {
        return when (returnType) {
            Void.TYPE -> null
            Boolean::class.javaPrimitiveType -> false
            Int::class.javaPrimitiveType -> (args?.lastOrNull { it is Int } as? Int) ?: 0
            Long::class.javaPrimitiveType -> 0L
            Float::class.javaPrimitiveType -> 0f
            Double::class.javaPrimitiveType -> 0.0
            else -> null
        }
    }
}
