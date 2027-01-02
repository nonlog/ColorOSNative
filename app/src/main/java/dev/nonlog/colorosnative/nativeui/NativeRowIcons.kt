package dev.nonlog.colorosnative.nativeui

import android.app.Notification
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Outline
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.os.Looper
import android.service.notification.StatusBarNotification
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.concurrent.CompletableFuture
import kotlin.math.roundToInt

/** Keep status bar/shelf icons independent of the Android 17 notification template. */
internal object NativeRowIcons {
    private const val ROW = "com.android.systemui.statusbar.notification.row."
    private const val OEM = "com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp"
    private const val TAG = "ColorOSNative-NotifyIcon"

    private enum class Kind(val mono: Boolean = false) {
        APP, BADGE, GLYPH(true), LOADING, GRAY(true), COLOR
    }

    // Keep the binding on the UI thread, with the view. CachingIconView can save and
    // restore an older background, so the plate alone is not proof of the source.
    private class Plate(val kind: Kind, val fill: Int, val foreground: Int) : Drawable() {
        val filter = if (kind.mono) PorterDuffColorFilter(foreground, PorterDuff.Mode.SRC_IN) else null
        private val paint = if (kind.mono) Paint(Paint.ANTI_ALIAS_FLAG).apply { color = fill } else null
        private var bound: WeakReference<Drawable>? = null

        fun bind(drawable: Drawable?) {
            if (drawable == null) bound = null
            else if (bound?.get() !== drawable) bound = WeakReference(drawable)
        }

        fun matches(drawable: Drawable): Boolean = bound?.get() === drawable

        override fun draw(canvas: Canvas) {
            if (paint != null) canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), bounds.width() / 2f, paint)
        }
        override fun getOutline(outline: Outline) {
            if (kind.mono) outline.setOval(bounds) else outline.setEmpty()
        }
        override fun setAlpha(alpha: Int) {
            if (paint != null && paint.alpha != alpha) {
                paint.alpha = alpha
                invalidateSelf()
            }
        }
        override fun setColorFilter(colorFilter: ColorFilter?) = Unit
        override fun getOpacity() = PixelFormat.TRANSLUCENT
    }

    // ColorOS tints notification glyphs on the Drawable itself after setting the
    // ImageView's filter. Only isolate classified monochrome artwork. Do not wrap
    // app icons, full-color avatars, status bar icons or the right-hand large icon.
    private class ThemedGlyph(source: Drawable, private val tint: PorterDuffColorFilter) :
        android.graphics.drawable.DrawableWrapper(source.mutate()) {
        init { source.colorFilter = tint }
        override fun mutate(): Drawable = this
        override fun setColorFilter(colorFilter: ColorFilter?) {
            val child = drawable ?: return
            if (child.colorFilter !== tint) child.colorFilter = tint
        }
        override fun getColorFilter(): ColorFilter = tint
        override fun setTintList(tint: android.content.res.ColorStateList?) = Unit
        override fun setTint(tintColor: Int) = Unit
        override fun getConstantState(): ConstantState? = null
    }

    private fun enabled() = ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFY_ICON, false)
    private fun StatusBarNotification.prefersSmall() = notification.extras?.getBoolean("android.app.preferSmallIcon") == true
    private fun plate(image: ImageView): Plate? {
        val plate = image.background as? Plate ?: return null
        val drawable = image.drawable ?: return null
        return plate.takeIf { it.matches(drawable) }
    }

    private fun Class<*>?.field(name: String): Field? = this?.let { runCatching { Reflect.findField(it, name) }.getOrNull() }
    private fun Class<*>?.declared(name: String, vararg args: Class<*>): Method? = this?.let {
        runCatching { it.getDeclaredMethod(name, *args).apply { isAccessible = true } }.getOrNull()
    }

    private fun install(key: String, method: Method?, hooker: XposedInterface.Hooker) {
        if (method == null) return
        runCatching { ModuleRuntime.hookFast("sysui:row-icon:$key", method, hooker) }
            .onFailure { HookLog.w(TAG, "Row icon hook unavailable: $key", it) }
    }

    fun hook(loader: ClassLoader) {
        val rowIcon = Reflect.findClassIfExists("com.android.internal.widget.NotificationRowIconView", loader) ?: return
        val appIcon = rowIcon.field("mAppIcon") ?: return
        val hooks = Hooks(loader, rowIcon, appIcon)
        hooks.installProvider()
        hooks.installBindings()
        hooks.installHeader()
        hooks.installShared()
        HookLog.i(TAG, "Android 17 row icon hooks installed")
    }

    private class Hooks(private val loader: ClassLoader, private val rowIcon: Class<*>, private val appIcon: Field) {
        private fun type(name: String) = Reflect.findClassIfExists(name, loader)
        private val row = type(ROW + "ExpandableNotificationRow")
        private val entry = type("com.android.systemui.statusbar.notification.collection.NotificationEntry")
        private val getEntry = row.declared("getEntry")
        private val getSbn = entry.declared("getSbn")
        private val getPrivate = row.declared("getPrivateLayout")
        private val getContracted = getPrivate?.returnType.declared("getContractedChild")
        private val factory = type(ROW + "icon.NotificationRowIconViewInflaterFactory\$createIconProvider\$2")
        private val iconProvider = rowIcon.field("mIconProvider")
        private val providerRow = factory.field("\$row")
        private val providerSbn = factory.field("\$sbn")
        private val getBridge = Notification::class.java.declared("getBridgedNotificationMetadata")
        private val wrapper = type(ROW + "wrapper.NotificationHeaderViewWrapper")
        private val iconField = wrapper.field("mIcon")
        private val ex = type(OEM)
        private val getBase = ex?.let { runCatching { Reflect.findMethodExact(it, "getBase") }.getOrNull() }

        private fun icon(base: Any?): ImageView? {
            if (wrapper?.isInstance(base) != true) return null
            val image = iconField?.get(base) as? ImageView ?: return null
            return image.takeIf { it.id == android.R.id.icon && rowIcon.isInstance(it) }
        }

        private fun sbn(owner: Any?): StatusBarNotification? {
            if (entry?.isInstance(owner) != true) return null
            return getSbn?.invoke(owner) as? StatusBarNotification
        }

        private fun provider(image: ImageView): Any? = iconProvider?.get(image)?.takeIf { factory?.isInstance(it) == true }

        private fun captured(image: ImageView): StatusBarNotification? =
            provider(image)?.let { providerSbn?.get(it) as? StatusBarNotification }

        private fun current(provider: Any): StatusBarNotification? {
            val owner = providerRow?.get(provider) ?: return null
            if (row?.isInstance(owner) != true) return null
            return sbn(getEntry?.invoke(owner))
        }

        // The factory captures the inflation-time SBN. During reapply both setters
        // short-circuit on mAppIcon, even before consulting that stale provider.
        private fun refresh(image: ImageView): StatusBarNotification? {
            val provider = provider(image) ?: return null
            val field = providerSbn ?: return null
            val old = field.get(provider) as? StatusBarNotification ?: return null
            val current = current(provider) ?: return old
            if (old.user != current.user || !field.type.isInstance(current)) return null
            if (old !== current) field.set(provider, current)
            if (appIcon.get(image) != null && (current.prefersSmall() || old !== current &&
                    (old.key != current.key || old.prefersSmall() || getBridge?.invoke(old.notification) != null ||
                        getBridge?.invoke(current.notification) != null))) {
                appIcon.set(image, null)
            }
            return current
        }

        fun installProvider() {
            // Never opt additional apps into a launcher cache we cannot rebind.
            if (iconProvider == null || providerRow == null || providerSbn == null || getEntry == null || getSbn == null) return
            val provider = type(ROW + "icon.NotificationIconStyleProviderBase") ?: return
            val hasIcon = provider.declared("packageHasAppIcon", StatusBarNotification::class.java, Context::class.java) ?: return
            val select = provider.declared("shouldShowAppIcon", StatusBarNotification::class.java, Context::class.java)
            // Keep Android's package cache, user badges and bridged-icon selection.
            install("select", select, XposedInterface.Hooker { chain ->
                if (!enabled()) return@Hooker chain.proceed()
                val sbn = chain.getArg(0) as? StatusBarNotification ?: return@Hooker chain.proceed()
                if (sbn.prefersSmall()) return@Hooker false
                hasIcon.invoke(chain.thisObject, sbn, chain.getArg(1))
            })
        }

        fun installBindings() {
            for (name in arrayOf("setImageIconAsync", "setImageIcon")) {
                install(name, rowIcon.declared(name, Icon::class.java), XposedInterface.Hooker { chain ->
                    val source = chain.getArg(0) as? Icon ?: return@Hooker chain.proceed()
                    val image = chain.thisObject as ImageView
                    if (image.id != android.R.id.icon || !enabled()) return@Hooker chain.proceed()
                    val owner = refresh(image)
                    val request = if (appIcon.get(image) == null) SystemNotificationGlyphs.resolve(source) else null
                    val pending = request?.takeUnless { it.isDone }
                    val glyph = if (pending == null) request?.getNow(null) else null
                    val result = if (glyph == null) chain.proceed() else chain.proceed(arrayOf(glyph.icon))
                    if (result is Runnable) Runnable {
                        if (owner != null && captured(image) !== owner) return@Runnable
                        result.run()
                        if (enabled()) finish(image, owner, glyph, pending)
                    } else {
                        if (name == "setImageIcon") {
                            if (Looper.getMainLooper().isCurrentThread) finish(image, owner, glyph, pending)
                            else image.post {
                                if (enabled() && (owner == null || captured(image) === owner)) finish(image, owner, glyph, pending)
                            }
                        }
                        result
                    }
                })
            }
            install("override", rowIcon.declared("setIconTypeOverride", Integer.TYPE), XposedInterface.Hooker { chain ->
                val image = chain.thisObject as ImageView
                if (image.id != android.R.id.icon || !Looper.getMainLooper().isCurrentThread || !enabled()) return@Hooker chain.proceed()
                val previous = appIcon.get(image)
                val owner = refresh(image)
                val result = chain.proceed()
                if (appIcon.get(image) != null) style(image, Kind.APP)
                else if (previous != null) owner?.notification?.smallIcon?.let { image.setImageIcon(it) }
                result
            })
            install("original-color", rowIcon.declared("setOriginalIconColor", Integer.TYPE), XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                val image = chain.thisObject as ImageView
                if (Looper.getMainLooper().isCurrentThread && enabled()) plate(image)?.let { applyFilter(image, it) }
                result
            })
            val caching = type("com.android.internal.widget.CachingIconView")
            install("configuration", caching.declared("onConfigurationChanged", Configuration::class.java), XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                val image = chain.thisObject as ImageView
                if (enabled()) plate(image)?.let { style(image, it.kind) }
                result
            })
            val material = type("com.oplus.systemui.notification.row.material.wrapper.NotificationIconMaterialWrapper")
            if (caching != null && row != null) {
                val apply = material.declared("applyIconColor", Context::class.java, caching, Integer.TYPE, row, java.lang.Boolean.TYPE, Integer.TYPE)
                install("palette", apply, XposedInterface.Hooker { chain ->
                    val image = chain.getArg(1) as? ImageView ?: return@Hooker chain.proceed()
                    val plate = plate(image) ?: return@Hooker chain.proceed()
                    if (!enabled()) return@Hooker chain.proceed()
                    if (plate.kind.mono) style(image, plate.kind) else applyFilter(image, plate)
                    null
                })
            }
        }

        private fun finish(
            image: ImageView, owner: StatusBarNotification?, glyph: SystemNotificationGlyphs.Glyph?,
            pending: CompletableFuture<SystemNotificationGlyphs.Glyph?>?
        ) {
            val app = appIcon.get(image) as? Drawable
            if (app != null) {
                // A composed badge replaces the drawable but not mAppIcon. A later
                // no-op framework setter must still restore the original launcher.
                if (image.drawable !== app) image.setImageDrawable(app)
                style(image, Kind.APP)
                return
            }
            if (glyph != null) {
                style(image, Kind.GLYPH)
                return
            }
            if (pending == null || pending.isDone) {
                val loaded = pending?.getNow(null)
                if (loaded != null) {
                    image.setImageDrawable(loaded.newDrawable(image.resources))
                    style(image, Kind.GLYPH)
                } else if (image.background is Plate) {
                    // Preserve a grayscale classification on a resource cache hit.
                    style(image, if (plate(image)?.kind == Kind.GRAY) Kind.GRAY else Kind.COLOR)
                }
                return
            }
            style(image, Kind.LOADING)
            val expected = image.drawable
            pending.thenAcceptAsync({ loaded ->
                if (!enabled() || image.drawable !== expected || appIcon.get(image) != null ||
                    owner != null && provider(image)?.let(::current) !== owner) return@thenAcceptAsync
                if (loaded != null) {
                    image.setImageDrawable(loaded.newDrawable(image.resources))
                    style(image, Kind.GLYPH)
                } else if (plate(image)?.kind == Kind.LOADING) style(image, Kind.COLOR)
            }, image.context.mainExecutor)
        }

        fun installHeader() {
            install("bind", wrapper.declared("resolveHeaderViews"), XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                if (enabled()) icon(chain.thisObject)?.let { image ->
                    layout(image)
                    val kind = plate(image)?.kind
                    if (kind != null) style(image, kind)
                    else if (image.drawable != null && image.drawable === appIcon.get(image)) style(image, Kind.APP)
                }
                result
            })
            val badge = ex.declared("applyExpandedCanvasIconWithBadge", Drawable::class.java, Integer.TYPE, Integer.TYPE, String::class.java)
            install("badge", badge, XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                if (enabled()) icon(getBase?.invoke(chain.thisObject))?.let { image ->
                    if (image.drawable === chain.getArg(0)) style(image, Kind.BADGE)
                }
                result
            })
            // onContentUpdated runs a second crop pass after a cached badge was applied.
            install("crop", wrapper.declared("updateCropToPaddingForImageViews"), XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                if (enabled()) icon(chain.thisObject)?.let { image ->
                    if (plate(image)?.kind == Kind.BADGE) image.cropToPadding = false
                }
                result
            })
            install("color", ex.declared("updateIconColor"), XposedInterface.Hooker { chain ->
                if (!enabled()) return@Hooker chain.proceed()
                val image = icon(getBase?.invoke(chain.thisObject)) ?: return@Hooker chain.proceed()
                val kind = plate(image)?.kind
                if (kind == Kind.APP || kind == Kind.BADGE || kind == Kind.GLYPH || kind == Kind.GRAY) {
                    style(image, kind)
                    return@Hooker kind.mono
                }
                val gray = chain.proceed()
                if (image.drawable != null) style(image, if (gray == true) Kind.GRAY else Kind.COLOR)
                gray
            })
            install("shape", ex.declared("updateIconRoundness", java.lang.Boolean.TYPE), XposedInterface.Hooker { chain ->
                if (enabled() && icon(getBase?.invoke(chain.thisObject))?.let(::plate) != null) null else chain.proceed()
            })
        }

        fun installShared() {
            val shared = type("com.oplus.systemui.notification.icon.SharedIconManagerImpl") ?: return
            val continuation = type("kotlin.coroutines.Continuation") ?: return
            val getShared = shared.declared("getSharedNotificationIcon", entry ?: return, java.lang.Boolean.TYPE, continuation)
            val header = type(OEM + "\$updateSharedHeaderIcon\$1\$1")
            val target = header.field("\$this_apply")
            val groupType = "com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl"
            val group = type("$groupType\$updateGroupSummaryIcon\$1")
            val ext = type(groupType)
            val iconView = ext.field("icon")
            val badgeView = ext.field("oplusIcon")
            val container = type("com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer")
            val initIcon = container?.let { ext.declared("initIcon", it) }
            // The ROM installs the returned drawable on the badge, then an independent
            // ConstantState clone on the header. Bind the clone before the palette runs.
            if (iconView != null && badgeView != null) {
                install("group-clone", initIcon, XposedInterface.Hooker { chain ->
                    if (enabled()) {
                        val image = iconView.get(chain.thisObject) as? ImageView
                        val plate = image?.background as? Plate
                        val source = (badgeView.get(chain.thisObject) as? ImageView)?.drawable
                        if (image != null && plate != null && source != null && plate.matches(source)) {
                            style(image, plate.kind)
                        }
                    }
                    chain.proceed()
                })
            }
            val summaryIcon = group.field("\$summaryIcon")
            val groupIcon = group.field("\$groupIcon")
            val groupRow = group.field("\$row")
            install("shared", getShared, XposedInterface.Hooker { chain ->
                val request = chain.getArg(2)
                if (!Looper.getMainLooper().isCurrentThread || !enabled()) return@Hooker chain.proceed()
                if (header?.isInstance(request) == true) {
                    val image = icon(target?.get(request)) ?: return@Hooker chain.proceed()
                    val kind = plate(image)?.kind
                    if (kind == Kind.APP || kind == Kind.GLYPH || kind == Kind.GRAY || kind == Kind.BADGE || kind == Kind.LOADING ||
                        image.drawable != null && (image.drawable === appIcon.get(image) || sbn(chain.getArg(0))?.prefersSmall() == true)) {
                        return@Hooker null
                    }
                } else if (group?.isInstance(request) == true) {
                    val image = summaryIcon?.get(request) as? ImageView ?: return@Hooker chain.proceed()
                    val owner = groupRow?.get(request) ?: return@Hooker chain.proceed()
                    val item = chain.getArg(0) ?: return@Hooker chain.proceed()
                    if (!rowIcon.isInstance(image) || row?.isInstance(owner) != true || getEntry?.invoke(owner) !== item) {
                        return@Hooker chain.proceed()
                    }
                    // Returning null restores ColorOS's captured solid tile. Give it a
                    // private drawable from this exact summary, never from a child.
                    if (initIcon != null && iconView != null && badgeView != null) {
                        groupDrawable(image, owner, item, groupIcon?.get(request) as? ImageView)?.let { return@Hooker it }
                    }
                }
                chain.proceed()
            })
        }

        private fun groupDrawable(image: ImageView, owner: Any, item: Any, group: ImageView?): Drawable? {
            val current = sbn(item) ?: return null
            fun from(source: ImageView): Drawable? {
                if (!rowIcon.isInstance(source)) return null
                val kind = plate(source)?.kind ?: return null
                val ownerSbn = captured(source)
                if (ownerSbn !== current && !(source === image && ownerSbn == null && kind.mono)) return null
                if (kind != Kind.APP && !kind.mono && kind != Kind.BADGE) return null
                // A contracted template's badge can include a private avatar. Only
                // borrow its provider icon, never the private composite itself.
                val borrowApp = kind == Kind.BADGE && source !== image
                val drawable = if (borrowApp) appIcon.get(source) as? Drawable else source.drawable
                val sourceArt = if (drawable is ThemedGlyph) drawable.drawable else drawable
                val copy = sourceArt?.constantState?.newDrawable(image.resources)?.mutate() ?: return null
                style(image, if (borrowApp) Kind.APP else kind, groupSource = copy)
                return copy
            }
            from(image)?.let { return it }
            val content = getPrivate?.invoke(owner)
            val contracted = content?.let { getContracted?.invoke(it) as? View }
            val source = contracted?.findViewById<View>(android.R.id.icon) as? ImageView
            if (source != null && source !== image) from(source)?.let { return it }

            // A standalone summary can lack a provider and even a RemoteViews setter.
            val request = SystemNotificationGlyphs.resolve(current.notification.smallIcon ?: return null) ?: return null
            if (request.isDone) {
                val glyph = request.getNow(null) ?: return null
                return glyph.newDrawable(image.resources).also { style(image, Kind.GLYPH, groupSource = it) }
            }
            if (group == null) return null
            val interim = image.drawable?.constantState?.newDrawable(group.resources)?.mutate() ?: return null
            request.thenAcceptAsync({ glyph ->
                if (glyph != null && enabled() && group.drawable === interim && getEntry?.invoke(owner) === item && sbn(item) === current) {
                    group.setImageDrawable(glyph.newDrawable(group.resources))
                    image.setImageDrawable(glyph.newDrawable(image.resources))
                    style(image, Kind.GLYPH)
                }
            }, image.context.mainExecutor)
            return interim
        }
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

    private fun style(image: ImageView, kind: Kind, groupSource: Drawable? = null) {
        val night = image.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
        val bg = if (!kind.mono) Color.TRANSPARENT else image.context.getColor(
            if (night) android.R.color.system_primary_dark else android.R.color.system_primary_light
        )
        val fg = if (!kind.mono) Color.TRANSPARENT else image.context.getColor(
            if (night) android.R.color.system_on_primary_dark else android.R.color.system_on_primary_light
        )
        val old = image.background as? Plate
        val plate = if (old != null && old.kind == kind && old.fill == bg && old.foreground == fg) old
            else Plate(kind, bg, fg).also { image.background = it }
        if (image.backgroundTintList != null) image.backgroundTintList = null
        if (image.clipToOutline != kind.mono) image.clipToOutline = kind.mono
        val crop = kind != Kind.BADGE
        if (image.cropToPadding != crop) image.cropToPadding = crop
        val inset = if (kind.mono) (image.resources.displayMetrics.density * 8).roundToInt() else 0
        if (image.paddingLeft != inset || image.paddingTop != inset || image.paddingRight != inset || image.paddingBottom != inset) {
            image.setPadding(inset, inset, inset, inset)
        }
        // Only the matching group callback can complete this handoff. A palette
        // lookup on the outgoing image must never claim the incoming binding.
        if (groupSource != null) {
            plate.bind(groupSource)
            return
        }
        val current = image.drawable
        val raw = if (current is ThemedGlyph) current.drawable else current
        if (raw != null && plate.filter != null &&
            (current !is ThemedGlyph || current.colorFilter !== plate.filter)) {
            val copy = raw.constantState?.newDrawable(image.resources)?.mutate() ?: raw
            image.setImageDrawable(ThemedGlyph(copy, plate.filter))
        } else if (current is ThemedGlyph && !kind.mono) {
            image.setImageDrawable(raw)
        }
        applyFilter(image, plate)
        plate.bind(image.drawable)
    }

    private fun applyFilter(image: ImageView, plate: Plate) {
        if (image.imageTintList != null) image.imageTintList = null
        if (image.colorFilter !== plate.filter) image.colorFilter = plate.filter
        // CachingIconView also writes SRC_ATOP directly to the Drawable while the
        // ImageView's own filter may still point at our previous SRC_IN instance.
        val drawable = image.drawable ?: return
        if (drawable.colorFilter !== plate.filter) drawable.mutate().colorFilter = plate.filter
    }
}
