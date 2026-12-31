package dev.nonlog.colorosnative.nativeui

import android.app.Dialog
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.ListView
import android.widget.RadioButton
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.MethodHook
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import kotlin.math.roundToInt

/** Keep UsbService's actual dialog and adapter, including device policy, power roles and dismissal. */
internal object NativeUsbDialogHooker {
    private const val TAG = "ColorOSNative-UsbDialog"

    fun hook(loader: ClassLoader) {
        val service = Reflect.findClassIfExists("com.oplus.systemui.usb.UsbService", loader) ?: return
        runCatching {
            val dialog = Reflect.findField(service, "mUsbSelectDialog")
            val show = service.getDeclaredMethod("showUsbDialog", java.lang.Boolean.TYPE)
            ModuleRuntime.hookMethod(show, object : MethodHook() {
                override fun after(param: Param) {
                    val sheet = dialog.get(param.thisObject) as? Dialog ?: return
                    if (!sheet.isShowing) return
                    val content = sheet.findViewById<ViewGroup>(android.R.id.content) ?: return
                    val list = content.descendants().filterIsInstance<ListView>().firstOrNull() ?: return
                    val ctx = list.context
                    val dark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
                    val surface = ctx.getColor(if (dark) android.R.color.system_neutral1_900 else android.R.color.system_neutral1_50)
                    val text = ctx.getColor(if (dark) android.R.color.system_neutral1_50 else android.R.color.system_neutral1_900)
                    val accent = ctx.getColor(if (dark) android.R.color.system_accent1_200 else android.R.color.system_accent1_700)
                    val container = ctx.getColor(if (dark) android.R.color.system_accent2_700 else android.R.color.system_accent2_100)
                    val density = ctx.resources.displayMetrics.density
                    val panel = content.getChildAt(0) ?: return
                    panel.background = GradientDrawable().apply {
                        cornerRadius = 28f * density
                        setColor(surface)
                    }
                    panel.clipToOutline = true
                    content.descendants().filterIsInstance<TextView>().forEach { label ->
                        if (label is Button && label !is RadioButton) {
                            label.setTextColor(accent)
                            label.isAllCaps = false
                        } else if (label.id == android.R.id.title || (label.id > 0 && runCatching { label.resources.getResourceEntryName(label.id) }.getOrNull() == "alertTitle")) {
                            label.setTextColor(text)
                            label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22f)
                            label.typeface = Typeface.DEFAULT
                        }
                    }
                    list.divider = null
                    list.addOnLayoutChangeListener(object : View.OnLayoutChangeListener {
                        override fun onLayoutChange(v: View, l: Int, t: Int, r: Int, b: Int, ol: Int, ot: Int, oldRight: Int, ob: Int) {
                            if (list.childCount == 0) return
                            list.removeOnLayoutChangeListener(this)
                            for (index in 0 until list.childCount) {
                                val row = list.getChildAt(index)
                                row.minimumHeight = (64 * density).roundToInt()
                                val radio = row.descendants().filterIsInstance<RadioButton>().firstOrNull()
                                val selected = list.isItemChecked(index + list.firstVisiblePosition) || radio?.isChecked == true
                                val enabled = row.isEnabled && radio?.isEnabled != false
                                val color = if (enabled) text else (text and 0x00ffffff) or 0x61000000
                                val tint = if (selected && enabled) accent else color
                                radio?.buttonTintList = ColorStateList.valueOf(tint)
                                row.descendants().filterIsInstance<TextView>().filter { it.id == android.R.id.text1 }.forEach {
                                    it.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
                                    it.setTextColor(color)
                                }
                                val icon = row.descendants().filterIsInstance<ImageView>().firstOrNull { it.drawable != null && it.height > 8 * density } ?: continue
                                icon.imageTintList = ColorStateList.valueOf(tint)
                                icon.background = GradientDrawable().apply {
                                    shape = GradientDrawable.OVAL
                                    setColor(if (selected) container else surface)
                                }
                                val inset = (9f * density).roundToInt()
                                icon.setPadding(inset, inset, inset, inset)
                                icon.layoutParams = icon.layoutParams.apply {
                                    width = (40f * density).roundToInt()
                                    height = width
                                }
                            }
                        }
                    })
                }
            })
        }.onFailure { HookLog.w(TAG, "USB mode dialog unavailable", it) }
    }

    private fun View.descendants(): Sequence<View> = sequence {
        yield(this@descendants)
        if (this@descendants is ViewGroup) {
            for (i in 0 until childCount) yieldAll(getChildAt(i).descendants())
        }
    }
}
