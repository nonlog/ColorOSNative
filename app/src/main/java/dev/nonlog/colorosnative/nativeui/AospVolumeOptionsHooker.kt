package dev.nonlog.colorosnative.nativeui

import dev.nonlog.colorosnative.xposed.HookLog

import android.app.Dialog
import android.os.Handler
import android.os.Looper
import android.view.View

import dev.nonlog.colorosnative.xposed.ModuleRuntime

import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.util.WeakHashMap

internal object AospVolumeOptionsHooker {
    private const val TAG = "ColorOSNative-AospVolume"
    private const val PRODUCER = "com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor\$VolumeDialogEventModelProducer"
    private val subscribers = WeakHashMap<Any, Boolean>()
    private var shadeState = WeakReference<Any>(null)

    fun hook(loader: ClassLoader) {
        install("size") { hookSize(loader) }
        install("control-center visibility") { hookQsVisibility(loader) }
    }

    private fun install(name: String, action: () -> Unit) {
        runCatching(action).onFailure { HookLog.i(TAG, "Native volume $name adapter unavailable: $it") }
    }

    private fun hookSize(loader: ClassLoader) {
        val sizer = AospVolumeViewSize()
        HotReloadLifecycle.register("aosp-volume:size", detach = sizer::restore, restore = { sizer.reapply() },
            canPrepare = { !sizer.isShowing() }, canReload = { !sizer.isShowing() })
        val binder = HostClassLookup.load("com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder", false, loader)
        val bind = binder.declaredMethods.single { it.name == "bind" && Dialog::class.java in it.parameterTypes }
        var cachedVolumeDialogId = -1
        ModuleRuntime.hookFast("aosp-volume:size:dialog", bind, XposedInterface.Hooker { chain ->
            val result = chain.proceed()
            runCatching {
                val dialog = chain.args.filterIsInstance<Dialog>().single()
                if (cachedVolumeDialogId < 0) {
                    cachedVolumeDialogId = dialog.context.resources.getIdentifier("volume_dialog", "id", "com.android.systemui")
                }
                if (cachedVolumeDialogId != 0) {
                    dialog.findViewById<View>(cachedVolumeDialogId)?.let { sizer.apply(it, AospVolumeSettings.scaleXposed()) }
                }
            }.onFailure { HookLog.i(TAG, "Native volume sizing failed: $it") }
            result
        })
        // Floating stream sliders are inflated after the main dialog is bound.
        val slider = HostClassLookup.load("com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinder", false, loader)
        ModuleRuntime.hookFast("aosp-volume:size:slider", slider.getDeclaredMethod("bind", View::class.java),
            XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                runCatching { sizer.apply(chain.getArg(0) as View, AospVolumeSettings.scaleXposed()) }
                result
            })
        val dimensions = HostClassLookup.load("com.android.systemui.volume.dialog.sliders.ui.VolumeSliderDimensions", false, loader)
        val constructor = dimensions.getDeclaredConstructor(*Array(4) { Float::class.javaPrimitiveType!! }).apply { isAccessible = true }
        val fields = listOf("iconSize", "thumbHeight", "thumbWidth", "trackSize").map { dimensions.getDeclaredField(it).apply { isAccessible = true } }
        val companion = HostClassLookup.load("${dimensions.name}\$Companion", false, loader)
        listOf("getVertical", "getHorizontal").forEach { name ->
            ModuleRuntime.hookFast("aosp-volume:size:$name", companion.getDeclaredMethod(name), XposedInterface.Hooker { chain ->
                val original = chain.proceed() ?: return@Hooker null
                val percent = AospVolumeSettings.scaleXposed()
                if (percent == 100) original else runCatching {
                    constructor.newInstance(*fields.map { it.getFloat(original) * percent / 100f }.toTypedArray())
                }.getOrDefault(original)
            })
        }
        // The small dimension getters can be inlined into the native Compose call site.
        HostClassLookup.load("com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinderKt", false, loader)
            .declaredMethods.filter { it.name == "VolumeDialogSlider" }.forEach { method ->
                runCatching { ModernHookRuntime.requireModule().deoptimize(method) }
            }
    }

    private fun hookQsVisibility(loader: ClassLoader) {
        val producer = HostClassLookup.load(PRODUCER, false, loader)
        val dismiss = producer.getMethod("onDismissRequested", Int::class.javaPrimitiveType)
        val main = Handler(Looper.getMainLooper())
        var wasQsVisible = false
        fun dismissIfNeeded() {
            if (!AospVolumeSettings.hideInQsXposed() || !qsVisible()) return
            val targets = synchronized(subscribers) { subscribers.keys.toList() }
            targets.forEach { runCatching { dismiss.invoke(it, 2) } }
        }
        HotReloadLifecycle.registerReplay("aosp-volume:qs-state", capture = {
            arrayOf(shadeState.get(), synchronized(subscribers) { subscribers.keys.toTypedArray() })
        }, replay = { saved ->
            val values = saved as? Array<*>
            shadeState = WeakReference(values?.getOrNull(0))
            wasQsVisible = qsVisible()
            (values?.getOrNull(1) as? Array<*>)?.filterNotNull()?.forEach { synchronized(subscribers) { subscribers[it] = true } }
        })
        producer.declaredConstructors.forEachIndexed { index, ctor ->
            ModuleRuntime.hookFast("aosp-volume:subscriber:$index", ctor, XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                chain.thisObject?.let { synchronized(subscribers) { subscribers[it] = true } }
                result
            })
        }
        val show = producer.getMethod("onShowRequested", Int::class.javaPrimitiveType, Boolean::class.javaPrimitiveType, Int::class.javaPrimitiveType)
        ModuleRuntime.hookFast("aosp-volume:qs:show", show, XposedInterface.Hooker { chain ->
            if (AospVolumeSettings.hideInQsXposed() && qsVisible()) {
                chain.thisObject?.let { runCatching { dismiss.invoke(it, 2) } }
                null
            } else chain.proceed()
        })
        val controller = HostClassLookup.load("com.android.systemui.shade.NotificationShadeWindowControllerImpl", false, loader)
        val apply = controller.declaredMethods.single { it.name == "apply" && it.parameterTypes.singleOrNull()?.simpleName == "NotificationShadeWindowState" }
        ModuleRuntime.hookFast("aosp-volume:qs:state", apply, XposedInterface.Hooker { chain ->
            shadeState = WeakReference(chain.getArg(0))
            val result = chain.proceed()
            val visible = qsVisible()
            val justOpened = visible && !wasQsVisible
            wasQsVisible = visible
            if (justOpened) {
                if (Looper.myLooper() == Looper.getMainLooper()) dismissIfNeeded()
                else main.post { HotReloadLifecycle.withHook(fallback = {}, action = ::dismissIfNeeded) }
            }
            result
        })
    }

    private fun qsVisible() = AospVolumeQsState.visible(shadeState.get())
}

internal object AospVolumeQsState {
    @Volatile
    private var resolvedClass: Class<*>? = null
    @Volatile
    private var qsExpandedField: java.lang.reflect.Field? = null
    @Volatile
    private var qsPanelVisibleField: java.lang.reflect.Field? = null

    fun visible(state: Any?): Boolean {
        if (state == null) return false
        val cls = state.javaClass
        if (resolvedClass !== cls) {
            qsExpandedField = runCatching { cls.getDeclaredField("qsExpanded").apply { isAccessible = true } }.getOrNull()
            qsPanelVisibleField = runCatching { cls.getDeclaredField("qsPanelVisible").apply { isAccessible = true } }.getOrNull()
            resolvedClass = cls
        }
        val f1 = qsExpandedField
        if (f1 != null && runCatching { f1.getBoolean(state) }.getOrDefault(false)) return true
        val f2 = qsPanelVisibleField
        return f2 != null && runCatching { f2.getBoolean(state) }.getOrDefault(false)
    }
}
