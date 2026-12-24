package dev.nonlog.colorosnative.nativeui

import android.app.Dialog
import android.view.View
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.util.WeakHashMap

/**
 * Applies Android 17 M3 Expressive spatial spring (`ExpressiveMotionScheme.defaultSpatialSpec`:
 * `stiffness = 380f`, `dampingRatio = 0.8f`) and clean right-edge entry/exit geometry to the
 * native AOSP Volume Dialog without clipping or opacity flash-back.
 *
 * Android 17 AOSP Volume dialog fling & slide motion physics hook.
 */
internal object AospVolumeMotionHooker {
    private const val TAG = "ColorOSNative-AospVolume"
    private const val DEFAULT_STIFFNESS = 380f
    private const val DEFAULT_DAMPING = 0.8f

    private class Surface(background: View) {
        val background = WeakReference(background)
        var entering = true
        var alpha = 0f
        var activeAnim: WeakReference<Any>? = null
    }

    private val surfaces = WeakHashMap<View, Surface>()
    @Volatile private var cachedRootId = -1
    @Volatile private var cachedBgId = -1

    private fun bind(root: View, background: View) {
        synchronized(surfaces) { surfaces[root] = Surface(background) }
    }

    private fun resolveExpressiveSpatialSpec(loader: ClassLoader): Pair<Float, Float> {
        return runCatching {
            val themeKt = HostClassLookup.load("com.android.compose.theme.PlatformThemeKt", false, loader)
            val schemeField = themeKt.declaredFields.firstOrNull { it.name == "ExpressiveMotionScheme" }
                ?.apply { isAccessible = true } ?: return@runCatching DEFAULT_STIFFNESS to DEFAULT_DAMPING
            val scheme = schemeField.get(null) ?: return@runCatching DEFAULT_STIFFNESS to DEFAULT_DAMPING
            val motionClass = HostClassLookup.load("androidx.compose.material3.MotionScheme", false, loader)
            val spec = motionClass.getMethod("defaultSpatialSpec").invoke(scheme)
                ?: return@runCatching DEFAULT_STIFFNESS to DEFAULT_DAMPING
            val stiff = (spec.javaClass.getMethod("getStiffness").invoke(spec) as? Number)?.toFloat() ?: DEFAULT_STIFFNESS
            val damp = (spec.javaClass.getMethod("getDampingRatio").invoke(spec) as? Number)?.toFloat() ?: DEFAULT_DAMPING
            stiff to damp
        }.getOrDefault(DEFAULT_STIFFNESS to DEFAULT_DAMPING)
    }

    fun hook(loader: ClassLoader) {
        runCatching {
            val owner = "com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder"
            val binder = HostClassLookup.load(owner, false, loader)
            val scopeClass = HostClassLookup.load("kotlinx.coroutines.CoroutineScope", false, loader)
            val bindMethod = binder.getDeclaredMethod(
                "bind",
                scopeClass,
                Dialog::class.java,
                Boolean::class.javaPrimitiveType,
            )
            ModuleRuntime.hookFast("aosp-volume:motion-surface", bindMethod, XposedInterface.Hooker { chain ->
                if (AospVolumeSettings.enabledXposed() && chain.getArg(2) == true) {
                    runCatching {
                        val dialog = chain.getArg(1) as? Dialog ?: return@runCatching
                        val res = dialog.context.resources
                        var rootId = cachedRootId
                        var bgId = cachedBgId
                        if (rootId < 0 || bgId < 0) {
                            rootId = res.getIdentifier("volume_dialog", "id", "com.android.systemui")
                            bgId = res.getIdentifier("volume_dialog_background", "id", "com.android.systemui")
                            cachedRootId = rootId
                            cachedBgId = bgId
                        }
                        val root = if (rootId != 0) dialog.findViewById<View>(rootId) else null
                        val bg = if (bgId != 0) dialog.findViewById<View>(bgId) else null
                        if (root != null && bg != null) {
                            bind(root, bg)
                        }
                    }
                }
                chain.proceed()
            })
            ModuleRuntime.deoptimize(bindMethod)
            runCatching {
                val caller = HostClassLookup.load(
                    "com.android.systemui.volume.dialog.VolumeDialog\$onCreate\$1\$invokeSuspend\$\$inlined\$coroutineScopeTraced\$1",
                    false,
                    loader
                )
                ModuleRuntime.deoptimize(caller.getDeclaredMethod("invokeSuspend", Any::class.java))
            }

            val (specStiffness, specDamping) = resolveExpressiveSpatialSpec(loader)
            val transition = HostClassLookup.load("$owner\$animateVisibility\$1", false, loader)
            val transitionView = transition.getDeclaredField("\$view").apply { isAccessible = true }
            val springClass = HostClassLookup.load("androidx.dynamicanimation.animation.SpringAnimation", false, loader)
            val forceClass = HostClassLookup.load("androidx.dynamicanimation.animation.SpringForce", false, loader)
            val getSpring = springClass.getDeclaredMethod("getSpring")
            val setStiffness = forceClass.getDeclaredMethod("setStiffness", Float::class.javaPrimitiveType)
            val setDamping = forceClass.getDeclaredMethod("setDampingRatio", Float::class.javaPrimitiveType)
            val startMethod = HostClassLookup.load("com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt", false, loader)
                .getDeclaredMethod(
                    "suspendAnimate\$default",
                    springClass,
                    Float::class.javaPrimitiveType,
                    HostClassLookup.load("kotlin.jvm.functions.Function1", false, loader),
                    HostClassLookup.load("kotlin.coroutines.jvm.internal.SuspendLambda", false, loader),
                    Int::class.javaPrimitiveType,
                )

            ModuleRuntime.hookFast("aosp-volume:expressive-spring", startMethod, XposedInterface.Hooker { chain ->
                val continuation = chain.getArg(3)
                if (AospVolumeSettings.enabledXposed() && continuation != null && transition.isInstance(continuation)) {
                    val root = transitionView.get(continuation) as? View
                    val surface = if (root != null) synchronized(surfaces) { surfaces[root] } else null
                    if (root != null && surface != null) {
                        val nativeSpring = getSpring.invoke(chain.getArg(0))
                        setStiffness.invoke(nativeSpring, specStiffness)
                        setDamping.invoke(nativeSpring, specDamping)
                        surface.entering = ((chain.getArg(1) as? Float) ?: 0f) > 0f
                        surface.alpha = root.alpha.coerceIn(0f, 1f)
                        surface.activeAnim = WeakReference(chain.getArg(0))
                    }
                }
                chain.proceed()
            })
            ModuleRuntime.deoptimize(transition.getDeclaredMethod("invokeSuspend", Any::class.java))

            val callback = HostClassLookup.load("$owner\$animateVisibility\$animation\$1", false, loader)
            val cbView = callback.getDeclaredField("\$view").apply { isAccessible = true }
            val dynAnimClass = HostClassLookup.load("androidx.dynamicanimation.animation.DynamicAnimation", false, loader)
            val updateMethod = callback.getDeclaredMethod(
                "onAnimationUpdate",
                dynAnimClass,
                Float::class.javaPrimitiveType,
                Float::class.javaPrimitiveType,
            )

            ModuleRuntime.hookFast("aosp-volume:expressive-frame", updateMethod, XposedInterface.Hooker { chain ->
                if (!AospVolumeSettings.enabledXposed()) {
                    (cbView.get(chain.thisObject) as? View)?.let { v ->
                        if (v.scaleX != 1f) v.scaleX = 1f
                        if (v.scaleY != 1f) v.scaleY = 1f
                    }
                    return@Hooker chain.proceed()
                }
                val root = cbView.get(chain.thisObject) as? View ?: return@Hooker chain.proceed()
                val surface = synchronized(surfaces) { surfaces[root] } ?: return@Hooker chain.proceed()
                val active = surface.activeAnim?.get()
                if (active != null && active !== chain.getArg(0)) return@Hooker null
                val background = surface.background.get() ?: return@Hooker chain.proceed()
                val progress = (chain.getArg(1) as? Float) ?: return@Hooker chain.proceed()
                if (!progress.isFinite()) return@Hooker chain.proceed()

                val bgWidth = (if (background.width > 0) background.width else background.layoutParams?.width ?: 0)
                    .coerceAtLeast(0)
                val edgeGap = if (root.width > 0) (root.width - background.left - bgWidth).coerceAtLeast(0) else 0
                val travel = (bgWidth + edgeGap).toFloat()
                if (background.width > 0 && background.height > 0) {
                    root.pivotX = background.right.toFloat()
                    root.pivotY = background.top + background.height / 2f
                }
                val clampedAlpha = progress.coerceIn(0f, 1f)
                surface.alpha = if (surface.entering) maxOf(surface.alpha, clampedAlpha) else minOf(surface.alpha, clampedAlpha)
                root.alpha = surface.alpha
                root.translationX = (1f - progress.coerceIn(-0.1f, 1.15f)) * travel
                val scale = 0.94f + 0.06f * progress.coerceIn(0f, 1.15f)
                root.scaleX = scale
                root.scaleY = scale
                null
            })
            ModuleRuntime.deoptimize(updateMethod)
            ModuleRuntime.deoptimize(dynAnimClass.getDeclaredMethod("setPropertyValue", Float::class.javaPrimitiveType))
            HookLog.i(TAG, "Installed native volume expressive motion (stiffness=$specStiffness, damping=$specDamping)")
        }.onFailure {
            HookLog.i(TAG, "Native volume expressive motion unavailable: $it")
        }
    }
}
