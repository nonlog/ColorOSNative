package dev.nonlog.colorosnative.nativeui

import android.view.View
import java.util.WeakHashMap

/** MotionLayout creates/replaces the ringer buttons after bind and owns their constraints. */
internal class AospVolumeRingerSize {
    private data class Original(val scaleX: Float, val scaleY: Float, val pivotX: Float, val pivotY: Float,
        val explicitPivot: Boolean, val listener: View.OnLayoutChangeListener)
    private val originals = WeakHashMap<View, Original>()
    @Volatile private var cachedPkg: String? = null
    @Volatile private var cachedDrawerId: Int = 0

    fun accepts(view: View): Boolean {
        val id = view.id
        if (id <= 0 || (id ushr 24) == 0 || (id ushr 24) == 0xff) return false
        val pkg = view.context?.packageName ?: return false
        var drawerId = cachedDrawerId
        if (pkg != cachedPkg) {
            drawerId = runCatching {
                view.resources.getIdentifier("volume_ringer_drawer", "id", pkg)
            }.getOrDefault(0)
            cachedDrawerId = drawerId
            cachedPkg = pkg
        }
        return drawerId != 0 && id == drawerId
    }

    fun apply(view: View, percent: Int) {
        if (AospVolumeSize.percent(percent) == 100) {
            val original = originals.remove(view) ?: return
            view.removeOnLayoutChangeListener(original.listener)
            view.scaleX = original.scaleX
            view.scaleY = original.scaleY
            if (original.explicitPivot) {
                view.pivotX = original.pivotX
                view.pivotY = original.pivotY
            } else view.resetPivot()
            return
        }
        val original = originals.getOrPut(view) {
            val listener = View.OnLayoutChangeListener { target, _, _, _, _, _, _, _, _ -> anchor(target) }
            Original(view.scaleX, view.scaleY, view.pivotX, view.pivotY, view.isPivotSet, listener)
                .also { view.addOnLayoutChangeListener(listener) }
        }
        // Scale the whole native drawer, including buttons added later and their backgrounds.
        // View's matrix also transforms touch coordinates; native open/close constraints stay intact.
        val scale = AospVolumeSize.percent(percent) / 100f
        view.scaleX = original.scaleX * scale
        view.scaleY = original.scaleY * scale
        anchor(view)
    }

    private fun anchor(view: View) {
        view.pivotX = view.width.toFloat()
        view.pivotY = view.height.toFloat()
    }
}
