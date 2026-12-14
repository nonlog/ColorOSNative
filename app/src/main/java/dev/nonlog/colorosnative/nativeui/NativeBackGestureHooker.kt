package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.provider.Settings
import android.view.HapticFeedbackConstants
import android.view.InputDevice
import android.view.MotionEvent
import android.view.View
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Field
import java.lang.reflect.Proxy
import java.util.WeakHashMap

/**
 * Restores Android 17 Material 3 Expressive floating pill back-gesture arrow (`BackPanelController`)
 * and native AOSP edge threshold haptics on ColorOS 17 while preserving ColorOS's gesture commit
 * ownership so back navigation never double-triggers.
 *
 * Adapted from Amalor / ONextBox `AospBackPanelHook` & `BackGestureHapticsHook` (GPL-3.0).
 */
internal object NativeBackGestureHooker {
    private const val TAG = "ColorOSNative-BackGesture"

    private fun isEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_BACK_GESTURE, true)

    fun hook(loader: ClassLoader) {
        runCatching { PanelVisualBridge(loader).install() }
            .onFailure { HookLog.w(TAG, "Native back gesture visual hook skipped", it) }
        runCatching { EdgeHapticsBridge(loader).install() }
            .onFailure { HookLog.w(TAG, "Native back gesture haptics hook skipped", it) }
    }

    private fun field(cls: Class<*>, name: String): Field =
        generateSequence<Class<*>>(cls) { it.superclass }
            .mapNotNull { c -> runCatching { c.getDeclaredField(name) }.getOrNull() }
            .first()
            .apply { isAccessible = true }

    private class PanelVisualBridge(loader: ClassLoader) {
        private val detector = Reflect.findClass(
            "com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector",
            loader
        )
        private val managerType = Reflect.findClass(
            "com.oplus.systemui.navigationbar.gesture.sidegesture.view.SideGestureViewManager",
            loader
        )
        private val point = Reflect.findClass(
            "com.android.systemui.navigationbar.GesturePointContainerEx",
            loader
        )
        private val panel = Reflect.findClass(
            "com.android.systemui.navigationbar.gestural.BackPanelController",
            loader
        )
        private val handlerType = Reflect.findClass(
            "com.android.systemui.navigationbar.gestural.DisplayBackGestureHandlerImpl",
            loader
        )
        private val plugin = field(handlerType, "edgeBackPlugin")
        private val allowed = field(detector, "mAllowGesture")
        private val manager = field(detector, "mSideGestureViewManager")
        private val detectorContext = field(detector, "mContext")
        private val callback = field(panel, "backCallback")
        private val panelHandler = field(panel, "mainHandler")
        private val state = field(panel, "currentState")
        private val gone = checkNotNull(state.type.enumConstants).single { (it as Enum<*>).name == "GONE" }
        private val motion = panel.getDeclaredMethod("onMotionEvent", MotionEvent::class.java).apply {
            isAccessible = true
        }
        private val updateState = panel.getDeclaredMethod(
            "updateArrowState",
            state.type,
            Boolean::class.javaPrimitiveType!!
        ).apply { isAccessible = true }
        private val leftPanel = panel.getDeclaredMethod(
            "setIsLeftPanel",
            Boolean::class.javaPrimitiveType!!
        ).apply { isAccessible = true }
        private val panelView = panel.declaredMethods.single {
            it.name.startsWith("getBackPanelView\$") && it.parameterCount == 0
        }.apply { isAccessible = true }
        private val getContext = panel.getMethod("getContext")
        private val eventDisplay = MotionEvent::class.java.getMethod("getDisplayId")
        private val contextDisplay = Context::class.java.getMethod("getDisplayId")
        private val pointState = point.getDeclaredMethod("getState").apply { isAccessible = true }
        private val downVisual = managerType.getDeclaredMethod(
            "onDownEvent",
            Int::class.javaPrimitiveType!!,
            MotionEvent::class.java,
            Int::class.javaPrimitiveType!!
        ).apply { isAccessible = true }
        private val updateVisual = managerType.getDeclaredMethod("onUpdateGestureView", point).apply {
            isAccessible = true
        }

        private val gestures = WeakHashMap<Any, Gesture>()
        private val panels = WeakHashMap<Any, Binding>()
        private val lock = Any()
        private val frame = ThreadLocal<Frame?>()
        @Volatile private var broken = false

        private class Gesture(val panel: Any, val manager: Any, val down: MotionEvent) {
            var native = false
            var accepted = false
            var fedOnStart = false
            var side = 0
            var rotation = 0
            var point: Any? = null
        }

        private class Frame(val gesture: Gesture?, val event: MotionEvent)
        private class Binding(val stock: Any, val visual: Any, var lastEvent: Long, var destroyed: Boolean = false)

        fun install() {
            ModuleRuntime.hookFast("back-gesture:destroy", panel.getDeclaredMethod("onDestroy"), XposedInterface.Hooker { chain ->
                try {
                    chain.proceed()
                } finally {
                    val owner = chain.thisObject
                    if (owner != null) {
                        synchronized(lock) {
                            panels[owner]?.let {
                                it.destroyed = true
                                it.lastEvent = SystemClock.uptimeMillis()
                            }
                            val active = gestures.entries.filter { it.value.panel === owner }.map { it.key }
                            active.forEach { key ->
                                gestures.remove(key)?.let { g ->
                                    g.native = false
                                    g.down.recycle()
                                }
                            }
                        }
                        runCatching { updateState.invoke(owner, gone, true) }
                    }
                }
            })

            val visuals = listOf(
                downVisual,
                updateVisual,
                managerType.getDeclaredMethod("onGestureFinished", point).apply { isAccessible = true },
                managerType.getDeclaredMethod("onUpEvent", Int::class.javaPrimitiveType!!).apply { isAccessible = true },
            )
            visuals.forEachIndexed { index, method ->
                ModuleRuntime.hookFast("back-gesture:visual:$index", method, XposedInterface.Hooker { chain ->
                    if (interceptVisual(index, chain.thisObject, chain.args)) null else chain.proceed()
                })
                ModuleRuntime.deoptimize(method)
            }

            val onMotionImpl = detector.getDeclaredMethod("onMotionEventImpl", MotionEvent::class.java, Map::class.java)
            ModuleRuntime.hookFast("back-gesture:motion", onMotionImpl, XposedInterface.Hooker { chain ->
                val owner = chain.thisObject
                val event = chain.args.getOrNull(0) as? MotionEvent
                val handlers = chain.args.getOrNull(1) as? Map<*, *>
                if (owner == null || event == null || handlers == null) {
                    chain.proceed()
                } else {
                    dispatch(owner, event, handlers) { chain.proceed() }
                }
            })
            ModuleRuntime.deoptimize(motion)
            HookLog.i(TAG, "Installed Android 17 M3 floating pill back gesture hook")
        }

        private fun own(target: Any) = synchronized(lock) {
            panels[target]?.let {
                check(callback.get(target) === it.visual)
                return@synchronized
            }
            val original = checkNotNull(callback.get(target))
            check(!Proxy.isProxyClass(original.javaClass))
            val visual = Proxy.newProxyInstance(callback.type.classLoader, arrayOf(callback.type)) { proxy, method, args ->
                when (method.name) {
                    "equals" -> proxy === args?.getOrNull(0)
                    "hashCode" -> System.identityHashCode(proxy)
                    "toString" -> "ColorOSNative Back Visual"
                    else -> null
                }
            }
            callback.set(target, visual)
            panels[target] = Binding(original, visual, SystemClock.uptimeMillis())
        }

        private fun dispatch(owner: Any, event: MotionEvent, handlers: Map<*, *>, action: () -> Any?): Any? {
            if (event.actionMasked == MotionEvent.ACTION_DOWN) {
                removeGesture(owner)
                val enabled = isEnabled()
                synchronized(lock) {
                    val now = SystemClock.uptimeMillis()
                    panels.entries.filter { (target, binding) ->
                        (!enabled || binding.destroyed || broken) && state.get(target) === gone && now - binding.lastEvent >= 700L
                    }.map { it.key }.forEach { target ->
                        panels.remove(target)?.let {
                            if (callback.get(target) === it.visual) callback.set(target, it.stock)
                        }
                    }
                }
                if (enabled &&
                    !broken &&
                    event.pointerCount == 1 &&
                    event.isFromSource(InputDevice.SOURCE_TOUCHSCREEN) &&
                    event.getToolType(0) == MotionEvent.TOOL_TYPE_FINGER
                ) {
                    runCatching {
                        val displayId = eventDisplay.invoke(event)
                        val target = handlers[displayId]?.let { plugin.get(it) } ?: return@runCatching
                        if (!panel.isInstance(target) || (panelHandler.get(target) as Handler).looper != Looper.myLooper()) {
                            return@runCatching
                        }
                        if (!(panelView.invoke(target) as View).isAttachedToWindow) return@runCatching
                        if (contextDisplay.invoke(detectorContext.get(owner)) != displayId ||
                            contextDisplay.invoke(getContext.invoke(target)) != displayId
                        ) {
                            return@runCatching
                        }
                        val viewManager = manager.get(owner) ?: return@runCatching
                        synchronized(lock) { gestures[owner] = Gesture(target, viewManager, MotionEvent.obtain(event)) }
                    }.onFailure(::unavailable)
                }
            }
            val gesture = synchronized(lock) { gestures[owner] }
            val previous = frame.get()
            frame.set(Frame(gesture, event))
            var success = false
            return try {
                action().also { success = true }
            } finally {
                try {
                    if (gesture != null) complete(owner, gesture, event, success)
                } finally {
                    if (previous == null) frame.remove() else frame.set(previous)
                }
            }
        }

        private fun interceptVisual(index: Int, owner: Any?, args: List<Any?>): Boolean {
            val current = frame.get() ?: return false
            val gesture = current.gesture ?: return false
            if (owner !== gesture.manager) return false
            if (index == 0 && !gesture.native && !broken) {
                val event = args.getOrNull(1) as? MotionEvent ?: return false
                if (event !== current.event || event.pointerCount != 1) return false
                gesture.side = args[0] as Int
                gesture.rotation = args[2] as Int
                runCatching {
                    own(gesture.panel)
                    leftPanel.invoke(gesture.panel, gesture.side == 0)
                    send(gesture.panel, gesture.down)
                    send(gesture.panel, event)
                    gesture.native = true
                    gesture.fedOnStart = true
                }.onFailure {
                    abort(gesture)
                    unavailable(it)
                }
            }
            if (!gesture.native) return false
            if (index == 1) gesture.point = args.getOrNull(0)
            if (index == 2) gesture.accepted = runCatching { pointState.invoke(args[0]) == 2 }.getOrDefault(false)
            return true
        }

        private fun complete(owner: Any, gesture: Gesture, event: MotionEvent, success: Boolean) {
            val terminal = event.actionMasked == MotionEvent.ACTION_UP || event.actionMasked == MotionEvent.ACTION_CANCEL
            val permitted = runCatching { allowed.getBoolean(owner) }.getOrDefault(false)
            try {
                if (gesture.native) {
                    runCatching {
                        when {
                            !success || (!terminal && (!permitted || event.pointerCount != 1)) -> {
                                sendAction(gesture.panel, event, MotionEvent.ACTION_CANCEL)
                                gesture.native = false
                            }
                            terminal -> {
                                val endAction = if (event.actionMasked == MotionEvent.ACTION_UP && gesture.accepted) {
                                    MotionEvent.ACTION_UP
                                } else {
                                    MotionEvent.ACTION_CANCEL
                                }
                                sendAction(gesture.panel, event, endAction)
                                gesture.native = false
                            }
                            gesture.fedOnStart -> gesture.fedOnStart = false
                            else -> send(gesture.panel, event)
                        }
                    }.onFailure {
                        abort(gesture)
                        unavailable(it)
                        if (success && !terminal && permitted) {
                            runCatching {
                                downVisual.invoke(gesture.manager, gesture.side, event, gesture.rotation)
                                gesture.point?.let { p -> updateVisual.invoke(gesture.manager, p) }
                            }
                        }
                    }
                }
            } finally {
                if (terminal || !permitted || !success || event.pointerCount != 1) removeGesture(owner)
            }
        }

        private fun send(target: Any, event: MotionEvent) {
            synchronized(lock) {
                val binding = checkNotNull(panels[target])
                check(callback.get(target) === binding.visual)
                binding.lastEvent = SystemClock.uptimeMillis()
            }
            motion.invoke(target, event)
        }

        private fun sendAction(target: Any, event: MotionEvent, action: Int) {
            val copy = MotionEvent.obtain(event)
            try {
                copy.action = action
                send(target, copy)
            } finally {
                copy.recycle()
            }
        }

        private fun abort(gesture: Gesture) {
            gesture.native = false
            runCatching {
                if (synchronized(lock) { panels[gesture.panel]?.visual === callback.get(gesture.panel) }) {
                    updateState.invoke(gesture.panel, gone, true)
                }
            }
        }

        private fun unavailable(error: Throwable) {
            if (!broken) HookLog.w(TAG, "Native back visual failed; retaining ColorOS fallback", error)
            broken = true
        }

        private fun removeGesture(owner: Any) {
            val removed = synchronized(lock) { gestures.remove(owner) } ?: return
            try {
                if (removed.native) {
                    runCatching { sendAction(removed.panel, removed.down, MotionEvent.ACTION_CANCEL) }
                        .onFailure {
                            abort(removed)
                            unavailable(it)
                        }
                }
            } finally {
                removed.down.recycle()
            }
        }
    }

    private class EdgeHapticsBridge(private val loader: ClassLoader) {
        private class Session(val haptics: Int)
        private data class Feedback(val view: View, val scheme: Int, val nativeAosp: Boolean)

        private val gestures = WeakHashMap<Any, Session>()
        private val frame = ThreadLocal<Session?>()
        private val feedback = ThreadLocal<Feedback?>()
        private val emitting = ThreadLocal<Boolean?>()

        private val helper = Reflect.findClass("com.oplus.systemui.navigationbar.gesture.VibrationHelper", loader)
        private val getHelper = helper.getDeclaredMethod("getInstance", Context::class.java).apply { isAccessible = true }
        private val nativeFeedback = helper.getDeclaredMethod("onPerformHapticFeedback").apply { isAccessible = true }

        fun install() {
            val detector = Reflect.findClass("com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector", loader)
            val input = detector.getDeclaredMethod("onMotionEventImpl", MotionEvent::class.java, Map::class.java)
            val side = Reflect.findClass("com.oplus.systemui.navigationbar.gesture.sidegesture.view.SideGestureNavView", loader)
            val pointType = Reflect.findClass("com.android.systemui.navigationbar.GesturePointContainerEx", loader)
            val update = side.getDeclaredMethod("onUpdateGestureView", pointType)
            val panel = Reflect.findClass("com.android.systemui.navigationbar.gestural.BackPanelController", loader)
            val panelView = panel.declaredMethods.single {
                it.name.startsWith("getBackPanelView\$") && it.parameterCount == 0 && View::class.java.isAssignableFrom(it.returnType)
            }.apply { isAccessible = true }
            val state = field(panel, "currentState")
            val updatePanel = panel.getDeclaredMethod("updateArrowState", state.type, Boolean::class.javaPrimitiveType)
            val perform = View::class.java.getDeclaredMethod("performHapticFeedback", Int::class.javaPrimitiveType)
            val methods = listOf(
                helper.getDeclaredMethod("doVibrateCustomized", Context::class.java, Int::class.javaPrimitiveType, Boolean::class.javaPrimitiveType),
                helper.getDeclaredMethod("performKeyboardTouchFeedback"),
            )

            ModuleRuntime.hookFast("back-gesture:haptic-input", input, XposedInterface.Hooker { chain ->
                val owner = chain.thisObject ?: return@Hooker chain.proceed()
                val event = chain.args.getOrNull(0) as? MotionEvent ?: return@Hooker chain.proceed()
                if (event.actionMasked == MotionEvent.ACTION_DOWN) {
                    synchronized(gestures) {
                        gestures.remove(owner)
                        if (event.pointerCount == 1 &&
                            event.isFromSource(InputDevice.SOURCE_TOUCHSCREEN) &&
                            event.getToolType(0) == MotionEvent.TOOL_TYPE_FINGER
                        ) {
                            gestures[owner] = Session(if (isEnabled()) 0 else 1)
                        }
                    }
                }
                val session = synchronized(gestures) { gestures[owner] } ?: return@Hooker chain.proceed()
                val previous = frame.get()
                frame.set(session)
                try {
                    chain.proceed()
                } finally {
                    if (event.actionMasked == MotionEvent.ACTION_UP ||
                        event.actionMasked == MotionEvent.ACTION_CANCEL ||
                        event.pointerCount != 1
                    ) {
                        synchronized(gestures) { gestures.remove(owner) }
                    }
                    if (previous == null) frame.remove() else frame.set(previous)
                }
            })

            ModuleRuntime.hookFast("back-gesture:haptic-scope", update, XposedInterface.Hooker { chain ->
                val v = chain.thisObject as? View ?: return@Hooker chain.proceed()
                withFeedback(v, false) { chain.proceed() }
            })

            ModuleRuntime.hookFast("back-gesture:haptic-panel", updatePanel, XposedInterface.Hooker { chain ->
                val v = runCatching { panelView.invoke(chain.thisObject) as? View }.getOrNull() ?: return@Hooker chain.proceed()
                withFeedback(v, true) { chain.proceed() }
            })

            ModuleRuntime.hookFast("back-gesture:haptic-view", perform, XposedInterface.Hooker { chain ->
                val current = feedback.get() ?: return@Hooker chain.proceed()
                val effect = (chain.args.getOrNull(0) as? Int) ?: return@Hooker chain.proceed()
                if (emitting.get() == true ||
                    current.view !== chain.thisObject ||
                    !current.nativeAosp ||
                    current.scheme != 1 ||
                    effect !in 23..24
                ) {
                    return@Hooker chain.proceed()
                }
                if (effect == HapticFeedbackConstants.GESTURE_THRESHOLD_DEACTIVATE || emit(current.view, false)) {
                    true
                } else {
                    chain.proceed()
                }
            })

            methods.forEachIndexed { idx, method ->
                ModuleRuntime.hookFast("back-gesture:haptic-oem:$idx", method, XposedInterface.Hooker { chain ->
                    val current = feedback.get()
                    if (current == null || emitting.get() == true || current.nativeAosp || current.scheme != 0) {
                        chain.proceed()
                    } else if (emit(current.view, true)) {
                        null
                    } else {
                        chain.proceed()
                    }
                })
            }

            (methods + listOf(input, update, updatePanel, perform)).forEach { ModuleRuntime.deoptimize(it) }
            HookLog.i(TAG, "Installed native AOSP back gesture haptic bridge")
        }

        private fun resolveScheme(configured: Int, nativeAosp: Boolean): Int =
            if (configured in 0..1) configured else if (nativeAosp) 0 else 1

        private fun withFeedback(view: View, nativeAosp: Boolean, action: () -> Any?): Any? {
            val previous = feedback.get()
            val configured = frame.get()?.haptics ?: if (isEnabled()) 0 else 1
            feedback.set(Feedback(view, resolveScheme(configured, nativeAosp), nativeAosp))
            return try {
                action()
            } finally {
                if (previous == null) feedback.remove() else feedback.set(previous)
            }
        }

        private fun emit(view: View, aosp: Boolean): Boolean {
            if (!view.isAttachedToWindow ||
                !view.isHapticFeedbackEnabled ||
                Settings.System.getInt(view.context.contentResolver, Settings.System.HAPTIC_FEEDBACK_ENABLED, 1) == 0
            ) {
                return false
            }
            val previous = emitting.get()
            emitting.set(true)
            return try {
                if (aosp) {
                    view.performHapticFeedback(HapticFeedbackConstants.GESTURE_THRESHOLD_ACTIVATE)
                } else {
                    nativeFeedback.invoke(getHelper.invoke(null, view.context))
                    true
                }
            } catch (error: Exception) {
                HookLog.w(TAG, "Native back haptic feedback unavailable", error)
                false
            } finally {
                if (previous == null) emitting.remove() else emitting.set(previous)
            }
        }
    }
}
