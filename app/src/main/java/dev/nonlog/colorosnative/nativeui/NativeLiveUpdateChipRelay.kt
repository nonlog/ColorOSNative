package dev.nonlog.colorosnative.nativeui

import java.util.WeakHashMap

internal class NativeLiveUpdateChipRelay(
    private val empty: Any,
    private val hasActive: (Any) -> Boolean,
    private val write: (Any, Any) -> Unit
) {
    private val latest = WeakHashMap<Any, Any>()

    @Synchronized fun accept(sink: Any, bundle: Any, enabled: Boolean): Boolean {
        latest[sink] = bundle
        if (enabled) write(sink, bundle)
        return hasAnyActive(enabled)
    }

    @Synchronized fun reconcile(enabled: Boolean): Boolean {
        latest.entries.toList().forEach { (sink, bundle) ->
            write(sink, if (enabled) bundle else empty)
        }
        return hasAnyActive(enabled)
    }

    @Synchronized fun hasAnyActive(enabled: Boolean): Boolean {
        if (!enabled) return false
        return latest.values.any { hasActive(it) }
    }
}
