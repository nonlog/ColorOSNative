package dev.nonlog.colorosnative.nativeui

import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.util.TypedValue
import java.lang.reflect.Field
import java.util.WeakHashMap
import kotlin.math.roundToInt

/** Resize the measured native layout; its own insets and touch regions then use the new bounds. */
internal class AospVolumeViewSize {
    private data class Original(
        val width: Int, val height: Int, val minWidth: Int, val minHeight: Int,
        val padding: IntArray, val margins: IntArray?, val constraintFields: Array<Field>?,
        val constraintValues: IntArray?, val textSize: Float?,
    )
    private val originals = WeakHashMap<View, Original>()
    private val lastPercents = WeakHashMap<View, Int>()
    private val ringer = AospVolumeRingerSize()
    private val constraintFieldCache = HashMap<Class<*>, Array<Field>>()

    private fun constraintFieldsFor(cls: Class<*>): Array<Field> {
        constraintFieldCache[cls]?.let { return it }
        val resolved = CONSTRAINT_FIELD_NAMES.mapNotNull { name ->
            runCatching { cls.getField(name) }.getOrNull()
        }.toTypedArray()
        constraintFieldCache[cls] = resolved
        return resolved
    }

    fun apply(view: View, percent: Int) {
        lastPercents[view] = percent
        if (ringer.accepts(view)) {
            ringer.apply(view, percent)
            return
        }
        val params = view.layoutParams
        val original = originals.getOrPut(view) {
            val fields = if (params != null) constraintFieldsFor(params.javaClass) else EMPTY_FIELDS
            val values = if (fields.isNotEmpty() && params != null) {
                IntArray(fields.size) { idx -> runCatching { fields[idx].getInt(params) }.getOrDefault(0) }
            } else {
                null
            }
            Original(params?.width ?: -2, params?.height ?: -2, view.minimumWidth, view.minimumHeight,
                intArrayOf(view.paddingLeft, view.paddingTop, view.paddingRight, view.paddingBottom),
                (params as? ViewGroup.MarginLayoutParams)?.let {
                    intArrayOf(it.leftMargin, it.topMargin, it.rightMargin, it.bottomMargin, it.marginStart, it.marginEnd)
                }, if (fields.isNotEmpty()) fields else null, values,
                (view as? TextView)?.textSize)
        }
        val scale = AospVolumeSize.percent(percent) / 100f
        fun size(value: Int) = AospVolumeSize.pixels(value, percent)
        if (params != null) {
            params.width = size(original.width)
            params.height = size(original.height)
            val cFields = original.constraintFields
            val cValues = original.constraintValues
            if (cFields != null && cValues != null) {
                for (i in cFields.indices) {
                    runCatching { cFields[i].setInt(params, size(cValues[i])) }
                }
            }
            if (params is ViewGroup.MarginLayoutParams) original.margins?.let { m ->
                params.setMargins((m[0] * scale).roundToInt(), (m[1] * scale).roundToInt(),
                    (m[2] * scale).roundToInt(), (m[3] * scale).roundToInt())
                params.marginStart = (m[4] * scale).roundToInt()
                params.marginEnd = (m[5] * scale).roundToInt()
            }
            view.layoutParams = params
        }
        view.minimumWidth = size(original.minWidth)
        view.minimumHeight = size(original.minHeight)
        original.padding.let { p -> view.setPadding(size(p[0]), size(p[1]), size(p[2]), size(p[3])) }
        if (view is TextView && original.textSize != null) view.setTextSize(TypedValue.COMPLEX_UNIT_PX, original.textSize * scale)
        if (view is ViewGroup) for (i in 0 until view.childCount) apply(view.getChildAt(i), percent)
    }

    fun restore() {
        val saved = lastPercents.toMap()
        lastPercents.keys.toList().forEach { apply(it, 100) }
        lastPercents.putAll(saved)
    }
    fun reapply() { lastPercents.toMap().forEach { (view, percent) -> apply(view, percent) } }
    fun isShowing() = originals.keys.any { it.isAttachedToWindow && it.isShown }

    companion object {
        private val CONSTRAINT_FIELD_NAMES = arrayOf(
            "matchConstraintMaxWidth",
            "matchConstraintMaxHeight",
            "matchConstraintMinWidth",
            "matchConstraintMinHeight",
        )
        private val EMPTY_FIELDS = emptyArray<Field>()
    }
}
