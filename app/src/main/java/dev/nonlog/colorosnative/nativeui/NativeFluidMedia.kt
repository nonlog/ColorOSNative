package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.view.ViewOutlineProvider
import android.widget.SeekBar

/** Keep the real session, dynamic playback glyph and seek actions supplied by MediaLiveAlert. */
internal object NativeFluidMedia {
    fun background(context: Context, radius: Float) = GradientDrawable(
        GradientDrawable.Orientation.TL_BR,
        intArrayOf(context.getColor(android.R.color.system_accent1_800), context.getColor(android.R.color.system_neutral1_900)),
    ).apply { cornerRadius = radius }

    fun bind(view: View, id: String, accent: Int, unit: Float) {
        when (id) {
            "bg_1" -> if (view.javaClass.simpleName == "MediaBackGroundView") view.alpha = 0f
            "btn_play_pause_container" -> {
                view.background = GradientDrawable().apply {
                    cornerRadius = 18f * unit
                    setColor(view.context.getColor(android.R.color.system_accent1_600))
                }
            }
            "img_album_art" -> {
                view.background = GradientDrawable().apply {
                    cornerRadius = 12f * unit
                    setColor(view.context.getColor(android.R.color.system_accent1_700))
                }
                view.outlineProvider = ViewOutlineProvider.BACKGROUND
                view.clipToOutline = true
            }
            "seekbar_progress" -> if (view is SeekBar) {
                view.thumbTintList = ColorStateList.valueOf(accent)
                view.progressBackgroundTintList = ColorStateList.valueOf(view.context.getColor(android.R.color.system_neutral2_600))
            }
        }
    }
}
