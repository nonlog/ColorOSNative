package dev.nonlog.colorosnative.nativeui

import dev.nonlog.colorosnative.xposed.HookLog

import dev.nonlog.colorosnative.xposed.ModuleRuntime


import io.github.libxposed.api.XposedInterface
import android.os.Handler
import android.util.SparseArray
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.concurrent.atomic.AtomicBoolean

/** Deliver OEM state changes on the native subscriber's own handler. */
internal object AospVolumeCallbackBridge {
    @Volatile private var installed = false
    private const val PRODUCER = "com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor\$VolumeDialogEventModelProducer"
    private const val FALLBACK_STREAM_NAME_RES_ID = android.R.string.unknownName

    fun registerHotReload(loader: ClassLoader, producerName: String = PRODUCER) {
        HotReloadLifecycle.registerReplay("aosp-volume:callback-bridge@${System.identityHashCode(loader)}",
            capture = { installed }, replay = { if (it == true) install(loader, producerName) })
        val previous = ModernHotReloadSession.current?.previousTargets.orEmpty()
        if (previous.any { it is Method &&
                it.declaringClass.name == "com.android.systemui.volume.VolumeDialogControllerImpl\$C" &&
                it.name == "onStateChanged" && it.returnType == Void.TYPE &&
                it.parameterTypes.firstOrNull()?.name ==
                    "com.android.systemui.plugins.VolumeDialogController\$State" }) {
            install(loader, producerName)
        }
    }

    @Synchronized
    fun install(loader: ClassLoader, producerName: String = PRODUCER) {
        if (installed) return
        val callbacks = HostClassLookup.load("com.android.systemui.plugins.VolumeDialogController\$Callbacks", false, loader)
        val state = HostClassLookup.load("com.android.systemui.plugins.VolumeDialogController\$State", false, loader)
        val streamState = runCatching { HostClassLookup.load("com.android.systemui.plugins.VolumeDialogController\$StreamState", false, loader) }.getOrNull()
        val producer = HostClassLookup.load(producerName, false, loader)
        val update = producer.getMethod("onStateChanged", state).apply { isAccessible = true }
        val statesField = runCatching { state.getDeclaredField("states").apply { isAccessible = true } }.getOrNull()
        val nameField = runCatching { streamState?.getDeclaredField("name")?.apply { isAccessible = true } }.getOrNull()
        val remoteLabelField = runCatching { streamState?.getDeclaredField("remoteLabel")?.apply { isAccessible = true } }.getOrNull()
        val sanitizedLogged = AtomicBoolean()
        fun sanitize(stateObj: Any?) {
            if (statesField == null || nameField == null || remoteLabelField == null) return
            val count = sanitizeState(stateObj, statesField, nameField, remoteLabelField)
            if (count > 0 && sanitizedLogged.compareAndSet(false, true)) {
                HookLog.i("ColorOSNative-AospVolume", "Sanitized $count volume stream(s) with invalid name resId")
            }
        }
        // Guard both initial 1-arg delivery and bridged live delivery against OEM streams with name <= 0 (e.g. -1 / 0xffffffff).
        ModuleRuntime.hookFast("aosp-volume:producer:state", update, XposedInterface.Hooker { chain ->
            runCatching { sanitize(chain.getArg(0)) }
            chain.proceed()
        })
        // Do not intercept inherited interface defaults: ART can dispatch to a copied
        // default implementation instead. Hook the concrete OEM dispatcher instead.
        val dispatcher = HostClassLookup.load("com.android.systemui.volume.VolumeDialogControllerImpl\$C", false, loader)
        val methods = AospVolumeCallbackMethods.bridgeTargets(callbacks, state, producer, dispatcher)
        if (methods.isEmpty()) {
            installed = true
            HookLog.i("ColorOSNative-AospVolume", "Native volume callbacks already compatible")
            return
        }
        val callbackMap = dispatcher.getDeclaredField("mCallbackMap").apply { isAccessible = true }
        val copy = state.getMethod("copy")
        val delivered = AtomicBoolean()
        val failed = AtomicBoolean()
        fun reportFailure(error: Throwable) {
            if (failed.compareAndSet(false, true)) {
                HookLog.i("ColorOSNative-AospVolume", "Native volume state delivery failed: $error")
            }
        }
        methods.forEach { method ->
            ModuleRuntime.hookFast("aosp-volume:dispatcher:state:${method.parameterCount}", method,
                XposedInterface.Hooker { chain ->
                    val result = chain.proceed()
                    runCatching {
                        val listeners = callbackMap.get(chain.thisObject) as Map<*, *>
                        val source = chain.getArg(0)
                        val targets = listeners.entries.filter { shouldForward(producer.isInstance(it.key), source != null) }
                        if (targets.isNotEmpty()) {
                            val snapshot = copy.invoke(source)
                            sanitize(snapshot)
                            targets.forEach { entry ->
                                val target = entry.key
                                val handler = entry.value as Handler
                                handler.post {
                                    HotReloadLifecycle.withHook(fallback = {}, action = {
                                        // destroy() may unregister the subscriber before this runs.
                                        if (listeners[target] === handler) {
                                            runCatching {
                                                update.invoke(target, snapshot)
                                                if (delivered.compareAndSet(false, true)) {
                                                    HookLog.i("ColorOSNative-AospVolume", "Native volume live state delivered")
                                                }
                                            }.onFailure(::reportFailure)
                                        }
                                    })
                                }
                            }
                        }
                    }.onFailure(::reportFailure)
                    result
                })
        }
        installed = true
        // Initial-state delivery already invokes the one-argument callback on this ROM.
        HookLog.i("ColorOSNative-AospVolume", "Native volume dispatcher bridge ready: ${methods.map { it.parameterCount }} arguments")
    }

    internal fun sanitizeState(stateObj: Any?, statesField: Field, nameField: Field, remoteLabelField: Field): Int {
        if (stateObj == null) return 0
        val sparse = statesField.get(stateObj) as? SparseArray<*> ?: return 0
        var sanitized = 0
        for (index in 0 until sparse.size()) {
            val item = sparse.valueAt(index) ?: continue
            if (nameField.getInt(item) <= 0) {
                nameField.setInt(item, FALLBACK_STREAM_NAME_RES_ID)
                if (remoteLabelField.get(item) == null) {
                    remoteLabelField.set(item, "")
                }
                sanitized++
            }
        }
        return sanitized
    }

    internal fun shouldForward(nativeProducer: Boolean, hasState: Boolean) = nativeProducer && hasState
}
