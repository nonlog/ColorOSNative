package dev.nonlog.colorosnative.nativeui

import java.util.WeakHashMap

internal class NativeLiveUpdateChipRelay(
    private val empty: Any,
    private val hasActive: (Any) -> Boolean,
    private val write: (Any, Any) -> Unit
) {
    private val rawLatest = WeakHashMap<Any, Any>()
    private val effectiveLatest = WeakHashMap<Any, Any>()

    @Synchronized fun accept(
        sink: Any,
        bundle: Any,
        enabled: Boolean,
        transform: ((Any) -> Any)? = null
    ): Boolean {
        rawLatest[sink] = bundle
        val effective = if (enabled) (transform?.invoke(bundle) ?: bundle) else empty
        effectiveLatest[sink] = effective
        if (enabled) write(sink, effective)
        return hasAnyActive(enabled)
    }

    @Synchronized fun reconcile(
        enabled: Boolean,
        transform: ((Any) -> Any)? = null
    ): Boolean {
        rawLatest.entries.toList().forEach { (sink, raw) ->
            val effective = if (enabled) (transform?.invoke(raw) ?: raw) else empty
            effectiveLatest[sink] = effective
            write(sink, effective)
        }
        return hasAnyActive(enabled)
    }

    @Synchronized fun hasAnyActive(enabled: Boolean): Boolean {
        if (!enabled) return false
        return effectiveLatest.values.any { hasActive(it) }
    }
}
