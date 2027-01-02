package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Color
import android.graphics.PorterDuff
import android.graphics.drawable.Drawable
import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Outline
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.drawable.Icon
import android.service.notification.StatusBarNotification
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import kotlin.math.roundToInt

/** Keep status bar/shelf icons independent of the Android 17 notification template. */
internal object NativeRowIcons {
    private const val ROW = "com.android.systemui.statusbar.notification.row."
    private const val OEM = "com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp"
    // CachingIconView.setOriginalIconColor and setGrayedOut apply their own filter to
    // the background after RemoteViews binding. Keep the pair of theme colors together.
    private class Plate(val monochrome: Boolean, val night: Boolean, val fill: Int) : Drawable() {
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = fill }
        override fun draw(canvas: Canvas) {
            if (monochrome) canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), bounds.width() / 2f, paint)
        }
        override fun getOutline(outline: Outline) = outline.setOval(bounds)
        override fun setAlpha(alpha: Int) {
            if (monochrome && paint.alpha != alpha) {
                paint.alpha = alpha
                invalidateSelf()
            }
        }
        override fun setColorFilter(colorFilter: ColorFilter?) = Unit
        override fun getOpacity() = PixelFormat.TRANSLUCENT
    }

    private fun enabled() = ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFY_ICON, false)

    fun hook(loader: ClassLoader) {
        val provider = Reflect.findClassIfExists(ROW + "icon.NotificationIconStyleProviderBase", loader) ?: return
        val wrapper = Reflect.findClassIfExists(ROW + "wrapper.NotificationHeaderViewWrapper", loader) ?: return
        val ex = Reflect.findClassIfExists(OEM, loader) ?: return
        val rowIcon = Reflect.findClassIfExists("com.android.internal.widget.NotificationRowIconView", loader) ?: return
        val shared = Reflect.findClassIfExists("com.oplus.systemui.notification.icon.SharedIconManagerImpl", loader) ?: return
        val headerLoad = Reflect.findClassIfExists(OEM + "\$updateSharedHeaderIcon\$1\$1", loader) ?: return
        val material = Reflect.findClassIfExists("com.oplus.systemui.notification.row.material.wrapper.NotificationIconMaterialWrapper", loader) ?: return
        val getShared = shared.declaredMethods.firstOrNull { it.name == "getSharedNotificationIcon" && it.parameterCount == 3 } ?: return
        val applyColor = material.declaredMethods.firstOrNull { it.name == "applyIconColor" && it.parameterCount == 6 } ?: return
        val getBase = ex.getMethod("getBase")
        val iconField = wrapper.getDeclaredField("mIcon").apply { isAccessible = true }
        val appIcon = rowIcon.getDeclaredField("mAppIcon").apply { isAccessible = true }
        val target = headerLoad.getDeclaredField("\$this_apply").apply { isAccessible = true }
        val groupLoad = Reflect.findClassIfExists(
            "com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl\$updateGroupSummaryIcon\$1", loader
        )
        val groupTarget = groupLoad?.getDeclaredField("\$summaryIcon")?.apply { isAccessible = true }
        val groupRow = groupLoad?.getDeclaredField("\$row")?.apply { isAccessible = true }
        val getPrivate = Reflect.findClassIfExists(ROW + "ExpandableNotificationRow", loader)?.getMethod("getPrivateLayout")
        val getContracted = getPrivate?.returnType?.getMethod("getContractedChild")
        val hasIcon = provider.getMethod("packageHasAppIcon", StatusBarNotification::class.java, Context::class.java)
        val select = provider.getMethod("shouldShowAppIcon", StatusBarNotification::class.java, Context::class.java)
        val roundness = ex.getDeclaredMethod("updateIconRoundness", Boolean::class.javaPrimitiveType)
        val color = ex.getDeclaredMethod("updateIconColor")
        val bind = wrapper.declaredMethods.firstOrNull { it.name == "resolveHeaderViews" && it.parameterCount == 0 } ?: return
        fun icon(base: Any?): ImageView? {
            if (!wrapper.isInstance(base)) return null
            val image = iconField.get(base) as? ImageView ?: return null
            return image.takeIf { it.id == android.R.id.icon && rowIcon.isInstance(it) }
        }

        val entrySbn = getShared.parameterTypes[0].getMethod("getSbn")
        val resolved = java.util.WeakHashMap<ImageView, java.lang.ref.WeakReference<Drawable>>()
        fun remember(image: ImageView) {
            val drawable = image.drawable ?: return
            resolved[image] = java.lang.ref.WeakReference(drawable)
            style(image, true)
        }
        // Resolve the source while RemoteViews is inflating, before the OEM shared-icon
        // coroutine can substitute a precomposed badge. No app resources or PM queries.
        for (name in arrayOf("setImageIconAsync", "setImageIcon")) {
            val method = rowIcon.getDeclaredMethod(name, Icon::class.java)
            ModuleRuntime.hookFast("sysui:row-icon:$name", method, XposedInterface.Hooker { chain ->
                val source = chain.getArg(0) as? Icon ?: return@Hooker chain.proceed()
                val image = chain.thisObject as ImageView
                if (image.id != android.R.id.icon || !enabled()) return@Hooker chain.proceed()
                val glyph = SystemNotificationGlyphs.resolve(source)
                if (glyph == null) return@Hooker chain.proceed()
                val result = chain.proceed(arrayOf(glyph))
                if (appIcon.get(image) != null) return@Hooker result
                if (result is Runnable) Runnable {
                    result.run()
                    remember(image)
                } else {
                    if (name == "setImageIcon") remember(image)
                    result
                }
            })
        }

        // RemoteViews already resolved the app/bridged drawable. Do not replace it with
        // SharedIconManager's status-bar small icon in the later ColorOS header coroutine.
        ModuleRuntime.hookFast("sysui:row-icon:shared", getShared, XposedInterface.Hooker { chain ->
            val request = chain.getArg(2)
            if (headerLoad.isInstance(request) && enabled()) {
                val image = icon(target.get(request))
                if (image != null && (appIcon.get(image) != null || image.drawable != null && resolved[image]?.get() === image.drawable)) {
                    return@Hooker null
                }
            }
            if (groupLoad?.isInstance(request) == true && enabled()) {
                // The separate summary RemoteViews may lack an icon provider. Reuse the
                // summary row's own selection, never a child's icon or a second PM lookup.
                val image = groupTarget?.get(request) as? ImageView ?: return@Hooker chain.proceed()
                if (!rowIcon.isInstance(image)) return@Hooker chain.proceed()
                // null here makes ColorOS restore $summaryDrawable (the old solid tile).
                // Use the entry even if the standalone summary didn't run setImageIcon.
                if (appIcon.get(image) == null) {
                    val sbn = entrySbn.invoke(chain.getArg(0)) as StatusBarNotification
                    val symbol = sbn.notification.smallIcon?.let(SystemNotificationGlyphs::resolve)
                    val glyph = symbol?.loadDrawable(image.context)
                    if (glyph != null) {
                        style(image, true)
                        return@Hooker glyph
                    }
                }
                val drawable = appIcon.get(image) as? Drawable ?: run {
                    val row = groupRow?.get(request) ?: return@Hooker chain.proceed()
                    val content = getPrivate?.invoke(row) ?: return@Hooker chain.proceed()
                    val contracted = getContracted?.invoke(content) as? View ?: return@Hooker chain.proceed()
                    val source = contracted.findViewById<View>(android.R.id.icon)
                    if (!rowIcon.isInstance(source)) return@Hooker chain.proceed()
                    appIcon.get(source) as? Drawable ?: return@Hooker chain.proceed()
                }
                val copy = drawable.constantState?.newDrawable(image.resources)?.mutate()
                    ?: return@Hooker chain.proceed()
                style(image, false)
                return@Hooker copy
            }
            chain.proceed()
        })
        ModuleRuntime.hookFast("sysui:row-icon:bind", bind, XposedInterface.Hooker { chain ->
            val result = chain.proceed()
            if (enabled()) icon(chain.thisObject)?.let { image ->
                layout(image)
                if (appIcon.get(image) != null) style(image, false)
            }
            result
        })
        ModuleRuntime.hookFast("sysui:row-icon:color", color, XposedInterface.Hooker { chain ->
            if (!enabled()) return@Hooker chain.proceed()
            val image = icon(getBase.invoke(chain.thisObject)) ?: return@Hooker chain.proceed()
            if (appIcon.get(image) != null) {
                style(image, false)
                return@Hooker false
            }
            if (image.drawable != null && resolved[image]?.get() === image.drawable) {
                style(image, true)
                return@Hooker true
            }
            val gray = chain.proceed()
            if (image.drawable != null) style(image, gray == true)
            gray
        })
        ModuleRuntime.hookFast("sysui:row-icon:shape", roundness, XposedInterface.Hooker { chain ->
            if (enabled() && icon(getBase.invoke(chain.thisObject))?.background is Plate) null else chain.proceed()
        })
        ModuleRuntime.hookFast("sysui:row-icon:palette", applyColor, XposedInterface.Hooker { chain ->
            val image = chain.getArg(1) as? ImageView ?: return@Hooker chain.proceed()
            val plate = image.background as? Plate ?: return@Hooker chain.proceed()
            if (!enabled()) return@Hooker chain.proceed()
            if (plate.monochrome) style(image, true)
            null
        })
        // Keep Android's per-package cache, preferSmallIcon opt-out, user badges and
        // bridged notifications. Only remove ColorOS's extra opt-in for row icons.
        ModuleRuntime.hookFast("sysui:row-icon:select", select, XposedInterface.Hooker { chain ->
            if (!enabled()) return@Hooker chain.proceed()
            val sbn = chain.getArg(0) as StatusBarNotification
            if (sbn.notification.extras?.getBoolean("android.app.preferSmallIcon") == true) return@Hooker false
            hasIcon.invoke(chain.thisObject, sbn, chain.getArg(1))
        })
        HookLog.i("ColorOSNative-NotifyIcon", "Android 17 row icon provider installed")
    }

    private val ids by lazy {
        arrayOf("notification_headerless_view_row", "notification_top_line", "notification_main_column", "alternate_expand_target")
            .map { Resources.getSystem().getIdentifier(it, "id", "android") }
    }

    private fun layout(image: ImageView) {
        val lp = image.layoutParams as? ViewGroup.MarginLayoutParams ?: return
        val density = image.resources.displayMetrics.density
        fun px(dp: Int) = (density * dp).roundToInt()
        // Only the standard 32dp slot. Leave compact group children and avatars alone.
        if (lp.width != px(32) || lp.height != lp.width) return
        val parent = image.parent as? ViewGroup ?: return
        lp.width = px(40)
        lp.height = lp.width
        lp.marginStart = px(16)
        image.layoutParams = lp
        val root = if (parent.javaClass.name == "android.view.NotificationHeaderView") parent.parent as? ViewGroup ?: parent else parent
        val old = px(58)
        val start = px(72)
        for (id in ids) {
            if (id == 0) continue
            val child = root.findViewById<View>(id) ?: continue
            val params = child.layoutParams as? ViewGroup.MarginLayoutParams ?: continue
            if (params.marginStart == old) {
                params.marginStart = start
                child.layoutParams = params
            } else if (child.paddingStart == old) {
                child.setPaddingRelative(start, child.paddingTop, child.paddingEnd, child.paddingBottom)
            } else if (params.width == old && id == ids.last()) {
                params.width = start
                child.layoutParams = params
            }
        }
    }

    private fun style(image: ImageView, mono: Boolean) {
        val night = image.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
        val old = image.background as? Plate
        val bg = if (!mono) Color.TRANSPARENT else image.context.getColor(
            if (night) android.R.color.system_primary_dark else android.R.color.system_primary_light
        )
        if (image.backgroundTintList != null) image.backgroundTintList = null
        if (old == null || old.monochrome != mono || old.night != night || old.fill != bg) {
            image.background = Plate(mono, night, bg)
            image.clipToOutline = true
        }
        val inset = if (mono) (image.resources.displayMetrics.density * 8).roundToInt() else 0
        if (image.paddingLeft != inset || image.paddingTop != inset) image.setPadding(inset, inset, inset, inset)
        if (image.imageTintList != null) image.imageTintList = null
        if (mono) {
            val fg = image.context.getColor(if (night) android.R.color.system_on_primary_dark else android.R.color.system_on_primary_light)
            if (old !== image.background || image.colorFilter == null) image.setColorFilter(fg, PorterDuff.Mode.SRC_IN)
        } else if (image.colorFilter != null) image.clearColorFilter()
    }
}
