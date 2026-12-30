package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Outline
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.InsetDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.os.Build
import android.os.SystemClock
import android.os.VibrationAttributes
import android.os.VibrationEffect
import android.os.Vibrator
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.util.TypedValue
import android.view.Gravity
import android.view.HapticFeedbackConstants
import android.view.MotionEvent
import android.view.VelocityTracker
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sqrt

/**
 * ColorOS 17 (`CPH2573_17.0.0.100`) Android 17 M3 Expressive Notification suite (Shade + Lockscreen + HUN):
 * 1. Contrast & color mode normalization across Shade, Keyguard/Lockscreen, and Heads-Up Banner.
 * 2. Suppression of ColorOS 3D bottom stacking on Shade + unstacked flat list on Lockscreen.
 * 3. Lockscreen UDFPS fingerprint clearance (`isNeedNotificationOverlayFingerPrint -> false` + bottom padding cap)
 *    so notification cards fold cleanly into the shelf above the UDFPS icon.
 * 4. Complete suppression of ColorOS `ViewBlurProxy` / `AutoBlurDrawable` local frosted white glass blur,
 *    native Android 17 M3 Heads-Up Banner (`28dp` opaque M3 card, no bottom `zoomDragView` drag handle,
 *    M3 text/pill action buttons without ColorOS gray blur box).
 * 5. `marble` notification card & group spacing (`2.0dp` card/child gap, `16.0dp` section divider gap).
 * 6. Suppression of ColorOS touch shrink/rebound (`RowAnimationStateExImpl` + `COUISpringAnimation`) and
 *    M3 Touch Ripple hotspot/state bridge.
 * 7. Horizontal swipe 1:1 card translation & corner rounding, `32x20dp` M3 expand pill, compact `14sp` section headers,
 *    and restoration of AOSP `FooterView` (`History` / `Settings` / `Clear all`) while hiding ColorOS's round `×`.
 *
 * IMPORTANT: Never read static fields (`Field.get(null)`) on `NotificationMaterialColorConfig` during `install(loader)`
 * before `SystemUIApplication.onCreate()` initializes `DependencyEx`!
 */
internal object ColorOs17NotificationFixes {
    private const val TAG = "ColorOSNative-Panels"
    private val palettesInitialized = AtomicBoolean(false)
    private val savedClipState = Collections.synchronizedMap(WeakHashMap<View, ClipSnapshot>())
    private val dismissReflowActive = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val pendingExpandedSurfaceHandoff = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val styledExpandPills = Collections.synchronizedMap(WeakHashMap<View, Int>())
    private val styledActionButtons = Collections.synchronizedMap(WeakHashMap<View, Int>())
    private val styledSmartChips = Collections.synchronizedMap(WeakHashMap<View, Int>())
    private val touchScaleAnimators = Collections.synchronizedMap(WeakHashMap<Any, Boolean>())
    private val surfaceOwners = Collections.synchronizedMap(WeakHashMap<View, WeakReference<View>>())
    private val hunStyledRows = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val hunStyledDark = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val savedHunOutlines = Collections.synchronizedMap(WeakHashMap<View, Pair<WeakReference<ViewOutlineProvider>?, Boolean>>())
    private val swipeThresholdArmed = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val watchedTimeViews = Collections.synchronizedMap(WeakHashMap<TextView, Boolean>())
    private val recordedDateTimeMillis = Collections.synchronizedMap(WeakHashMap<TextView, Long>())
    private val keyguardHiddenHeaders = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val groupChildClearedSlotTriggered = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val rowContrastStamps = Collections.synchronizedMap(WeakHashMap<View, Long>())
    private val drawingHunBg = ThreadLocal<Boolean>()
    @Volatile private var cachedExpandableRowClass: Class<*>? = null
    @Volatile private var cachedOplusCustomRowClass: Class<*>? = null
    @Volatile private var customRowClassChecked: Boolean = false

    private fun isExpandableRowFast(view: View?): Boolean {
        if (view == null) return false
        val cls = cachedExpandableRowClass
        if (cls != null) return cls.isInstance(view)
        val loader = view.javaClass.classLoader ?: return view.javaClass.name.endsWith("ExpandableNotificationRow")
        val loaded = Reflect.findClassIfExists(
            "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
            loader
        )?.also { cachedExpandableRowClass = it }
        return loaded?.isInstance(view) ?: view.javaClass.name.endsWith("ExpandableNotificationRow")
    }

    private fun isCustomOrExpandableRowFast(view: View?): Boolean {
        if (view == null) return false
        if (isExpandableRowFast(view)) return true
        var customCls = cachedOplusCustomRowClass
        if (!customRowClassChecked && customCls == null) {
            customRowClassChecked = true
            view.javaClass.classLoader?.let { loader ->
                customCls = Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow",
                    loader
                )
                cachedOplusCustomRowClass = customCls
            }
        }
        return customCls?.isInstance(view) ?: view.javaClass.name.endsWith("CustomRow")
    }

    // P0-3 single-owner whole-row swipe fade factor (never paired with setContentAlpha to avoid alpha^2 split)
    private val swipeFadeFactor = Collections.synchronizedMap(WeakHashMap<View, Float>())

    private fun applySwipeFadeFactor(row: View, offsetPx: Float, canBeDismissed: Boolean) {
        val absTx = abs(offsetPx)
        if (!canBeDismissed || absTx <= 0.5f) {
            val prev = swipeFadeFactor.remove(row)
            if (prev != null && row.alpha != 1f) {
                row.alpha = 1f
            }
            return
        }
        val colW = (row.width.takeIf { it > 0 }
            ?: row.measuredWidth.takeIf { it > 0 }
            ?: dp(row, 328f)).toFloat()
        val frac = (absTx / colW).coerceIn(0f, 1f)
        val fade = (1f - (frac / 0.6f).coerceIn(0f, 1f))
        swipeFadeFactor[row] = fade
        if (abs(row.alpha - fade) > 0.002f) {
            row.alpha = fade
        }
    }

    private fun isGroupChildRemovedOrDismissedFlag(ch: View): Boolean {
        val removed = runCatching { findFieldInHierarchy(ch.javaClass, "mRemoved")?.getBoolean(ch) == true }.getOrDefault(false)
        if (removed) return true
        val dismissed = runCatching { findFieldInHierarchy(ch.javaClass, "mDismissed")?.getBoolean(ch) == true }.getOrDefault(false)
        if (dismissed) return true
        return runCatching { findFieldInHierarchy(ch.javaClass, "mInRemovalAnimation")?.getBoolean(ch) == true }.getOrDefault(false)
    }

    private fun isChildVisuallyOccupyingGroupSlot(ch: View, container: View? = ch.parent as? View): Boolean {
        if (!isExpandableRowFast(ch) || ch.visibility != View.VISIBLE || ch.alpha <= 0.04f) return false
        val removed = runCatching { findFieldInHierarchy(ch.javaClass, "mRemoved")?.getBoolean(ch) == true }.getOrDefault(false)
        if (removed) return false
        val dismissed = runCatching { findFieldInHierarchy(ch.javaClass, "mDismissed")?.getBoolean(ch) == true }.getOrDefault(false)
        val inRemoval = runCatching { findFieldInHierarchy(ch.javaClass, "mInRemovalAnimation")?.getBoolean(ch) == true }.getOrDefault(false)
        if (!dismissed && !inRemoval) return true
        val colW = (container?.width?.takeIf { it > 0 } ?: ch.width.takeIf { it > 0 } ?: dp(ch, 328f)).toFloat()
        return abs(ch.translationX) < colW * 0.85f
    }

    private fun countNonDismissedGroupChildren(container: View?): Int {
        if (container == null) return 0
        val attached = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*>
        if (attached != null) {
            var count = 0
            for (item in attached) {
                val ch = item as? View ?: continue
                if (!isGroupChildRemovedOrDismissedFlag(ch)) count++
            }
            return count
        }
        if (container is ViewGroup) {
            var count = 0
            for (i in 0 until container.childCount) {
                val ch = container.getChildAt(i) ?: continue
                if (isExpandableRowFast(ch) && !isGroupChildRemovedOrDismissedFlag(ch)) count++
            }
            return count
        }
        return 0
    }

    private fun syncRowTimestampDividers(root: View) {
        runCatching {
            val stack = ArrayDeque<View>(16)
            stack.add(root)
            var visited = 0
            while (stack.isNotEmpty() && visited < 120) {
                val v = stack.removeFirst()
                visited++
                if (v is TextView && v.tag == "cosnative_time_divider") {
                    val parent = v.parent as? ViewGroup ?: continue
                    val idx = parent.indexOfChild(v)
                    val timeTv = if (idx >= 0 && idx + 1 < parent.childCount) parent.getChildAt(idx + 1) as? TextView else null
                    if (timeTv != null) {
                        val tc = timeTv.currentTextColor
                        if (v.currentTextColor != tc) v.setTextColor(tc)
                        val hasRec = (recordedDateTimeMillis[timeTv] ?: 0L) > 0L
                        val wantVis = if (timeTv.visibility == View.VISIBLE && (!timeTv.text.isNullOrBlank() || hasRec)) View.VISIBLE else View.GONE
                        if (v.visibility != wantVis) v.visibility = wantVis
                    }
                } else if (v is ViewGroup) {
                    for (i in 0 until v.childCount) {
                        v.getChildAt(i)?.let { stack.add(it) }
                    }
                }
            }
        }
    }

    private data class ClipSnapshot(
        val clipToOutline: Boolean,
        val clipChildren: Boolean?,
        val clipToPadding: Boolean?,
        val changedClipToOutline: Boolean,
        val changedClipChildren: Boolean,
        val changedClipToPadding: Boolean,
        val clearedClipBounds: Boolean,
    )

    private class PillGradientDrawable : GradientDrawable() {
        private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
        }
        private val pillPath = Path()
        private val strokePath = Path()
        private val startOval = RectF()
        private val endOval = RectF()
        private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
        }
        private var managedFillColor: Int = Color.TRANSPARENT
        private var managedStrokeWidth: Int = 0
        private var managedStrokeColor: Int = Color.TRANSPARENT
        private var drawAlpha: Int = 255

        init {
            shape = RECTANGLE
            cornerRadius = 999f
        }

        override fun mutate(): Drawable = this

        override fun setColor(argb: Int) {
            managedFillColor = argb
            super.setColor(argb)
            invalidateSelf()
        }

        override fun setColor(colorStateList: ColorStateList?) {
            managedFillColor = colorStateList?.defaultColor ?: Color.TRANSPARENT
            super.setColor(colorStateList)
            invalidateSelf()
        }

        override fun setStroke(width: Int, color: Int) {
            managedStrokeWidth = width.coerceAtLeast(0)
            managedStrokeColor = color
            super.setStroke(width, color)
            invalidateSelf()
        }

        override fun setStroke(width: Int, colorStateList: ColorStateList?) {
            managedStrokeWidth = width.coerceAtLeast(0)
            managedStrokeColor = colorStateList?.defaultColor ?: Color.TRANSPARENT
            super.setStroke(width, colorStateList)
            invalidateSelf()
        }

        override fun setAlpha(alpha: Int) {
            drawAlpha = alpha.coerceIn(0, 255)
            super.setAlpha(drawAlpha)
            invalidateSelf()
        }

        override fun getAlpha(): Int = drawAlpha

        override fun onBoundsChange(bounds: Rect) {
            super.onBoundsChange(bounds)
            val w = bounds.width()
            val h = bounds.height()
            cornerRadius = if (w > 0 && h > 0) minOf(w, h) / 2f else 999f
        }

        override fun draw(canvas: Canvas) {
            val b = bounds
            val bw = b.width().toFloat()
            val bh = b.height().toFloat()
            if (bw <= 1f || bh <= 1f) return
            val baseA = Color.alpha(managedFillColor)
            val effA = ((baseA * drawAlpha) / 255).coerceIn(0, 255)
            val l = b.left.toFloat()
            val t = b.top.toFloat()
            val r = b.right.toFloat()
            val bot = b.bottom.toFloat()
            if (effA > 0) {
                fillPaint.color = (managedFillColor and 0x00FFFFFF) or (effA shl 24)
                pillPath.reset()
                if (bw >= bh) {
                    val d = bh
                    startOval.set(l, t, l + d, bot)
                    endOval.set(r - d, t, r, bot)
                    pillPath.arcTo(startOval, 90f, 180f, true)
                    pillPath.arcTo(endOval, 270f, 180f, false)
                    pillPath.close()
                } else {
                    val d = bw
                    startOval.set(l, t, r, t + d)
                    endOval.set(l, bot - d, r, bot)
                    pillPath.arcTo(startOval, 180f, 180f, true)
                    pillPath.arcTo(endOval, 0f, 180f, false)
                    pillPath.close()
                }
                canvas.drawPath(pillPath, fillPaint)
            }
            if (managedStrokeWidth > 0) {
                val strokeBaseA = Color.alpha(managedStrokeColor)
                val strokeEffA = ((strokeBaseA * drawAlpha) / 255).coerceIn(0, 255)
                if (strokeEffA > 0) {
                    val half = managedStrokeWidth * 0.5f
                    val sl = l + half
                    val st = t + half
                    val sr = r - half
                    val sbot = bot - half
                    val sbw = sr - sl
                    val sbh = sbot - st
                    if (sbw > 1f && sbh > 1f) {
                        strokePath.reset()
                        if (sbw >= sbh) {
                            val d = sbh
                            startOval.set(sl, st, sl + d, sbot)
                            endOval.set(sr - d, st, sr, sbot)
                            strokePath.arcTo(startOval, 90f, 180f, true)
                            strokePath.arcTo(endOval, 270f, 180f, false)
                            strokePath.close()
                        } else {
                            val d = sbw
                            startOval.set(sl, st, sr, st + d)
                            endOval.set(sl, sbot - d, sr, sbot)
                            strokePath.arcTo(startOval, 180f, 180f, true)
                            strokePath.arcTo(endOval, 0f, 180f, false)
                            strokePath.close()
                        }
                        strokePaint.strokeWidth = managedStrokeWidth.toFloat()
                        strokePaint.color = (managedStrokeColor and 0x00FFFFFF) or (strokeEffA shl 24)
                        canvas.drawPath(strokePath, strokePaint)
                    }
                }
            }
        }
    }

    private class TopLineBinding(
        timeTvObj: TextView?,
        dividerTvObj: TextView?,
    ) {
        private val timeRef: WeakReference<TextView>? = timeTvObj?.let { WeakReference(it) }
        private val dividerRef: WeakReference<TextView>? = dividerTvObj?.let { WeakReference(it) }
        val timeTv: TextView? get() = timeRef?.get()
        val dividerTv: TextView? get() = dividerRef?.get()
    }

    private class UntintedDrawableWrapper(dr: Drawable) : android.graphics.drawable.DrawableWrapper(dr) {
        override fun setTint(tintColor: Int) {}
        override fun setTintList(tint: ColorStateList?) {}
        override fun setTintMode(tintMode: PorterDuff.Mode?) {}
        override fun setTintBlendMode(blendMode: android.graphics.BlendMode?) {}
        override fun setColorFilter(colorFilter: android.graphics.ColorFilter?) {}
        override fun mutate(): Drawable = this
    }

    private class ResIds(res: Resources) {
        val topLine: Int = res.getIdentifier("notification_top_line", "id", "android")
        val time: Int = res.getIdentifier("time", "id", "android")
        val timeDivider: Int = res.getIdentifier("time_divider", "id", "android")
        val headerTextDivider: Int = res.getIdentifier("header_text_divider", "id", "android")
        val headerTextSecondaryDivider: Int = res.getIdentifier("header_text_secondary_divider", "id", "android")
        val appNameDivider: Int = res.getIdentifier("app_name_divider", "id", "android")
        val headerText: Int = res.getIdentifier("header_text", "id", "android")
        val headerTextSecondary: Int = res.getIdentifier("header_text_secondary", "id", "android")
        val headerlessRow: Int = res.getIdentifier("notification_headerless_view_row", "id", "android")
        val appNameText: Int = res.getIdentifier("app_name_text", "id", "android")
        val convText: Int = res.getIdentifier("conversation_text", "id", "android")
        val messageName: Int = res.getIdentifier("message_name", "id", "android")
        val expandPill: Int = res.getIdentifier("expand_button_pill", "id", "android")
        val expandBtn: Int = res.getIdentifier("expand_button", "id", "android")
        val expandNum: Int = res.getIdentifier("expand_button_number", "id", "android")
        val expandIcon: Int = res.getIdentifier("expand_button_icon", "id", "android")
        val actions: Int = res.getIdentifier("actions", "id", "android")
        val actionIds: IntArray = intArrayOf(
            res.getIdentifier("action0", "id", "android"),
            res.getIdentifier("action1", "id", "android"),
            res.getIdentifier("action2", "id", "android"),
            res.getIdentifier("action3", "id", "android"),
            res.getIdentifier("action4", "id", "android"),
        )
        val historyButton: Int = res.getIdentifier("history_button", "id", "com.android.systemui")
        val settingsButton: Int = res.getIdentifier("settings_button", "id", "com.android.systemui")
        val footerIds: IntArray = intArrayOf(
            res.getIdentifier("manage_text", "id", "com.android.systemui"),
            historyButton,
            settingsButton,
            res.getIdentifier("dismiss_text", "id", "com.android.systemui"),
        )
        val closeAll: Int = res.getIdentifier("close_all", "id", "com.android.systemui")
    }

    @Volatile private var cachedResIds: ResIds? = null
    @Volatile private var cachedCloseAllViewRef: WeakReference<View>? = null
    private fun resIds(res: Resources): ResIds =
        cachedResIds ?: ResIds(res).also { cachedResIds = it }

    @Volatile private var lastCloseAllLookupMs: Long = 0L

    private fun suppressOplusCloseAllView(anchor: View?) {
        if (anchor == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
        runCatching {
            val existing = cachedCloseAllViewRef?.get()
            val target = if (existing != null && existing.isAttachedToWindow) {
                existing
            } else {
                val now = SystemClock.uptimeMillis()
                if (now - lastCloseAllLookupMs < 500L) return
                lastCloseAllLookupMs = now
                val closeId = resIds(anchor.resources).closeAll
                if (closeId != 0) {
                    anchor.rootView?.findViewById<View>(closeId)?.also {
                        cachedCloseAllViewRef = WeakReference(it)
                    }
                } else null
            }
            if (target != null) {
                if (target.alpha != 0f) target.alpha = 0f
                if (target.visibility != View.GONE) target.visibility = View.GONE
                if (target.isClickable) target.isClickable = false
            }
        }
    }

    private val NO_FIELD_SENTINEL: Field = ClipSnapshot::class.java.declaredFields.first()
    private val NO_METHOD_SENTINEL: Method = Any::class.java.declaredMethods.first()
    private val EMPTY_INT_ARRAY = IntArray(0)
    private val FALSE_ONE_ARG = arrayOf<Any?>(false)
    private val ZERO_INT_ONE_ARG = arrayOf<Any?>(0)
    private val ONE_INT_ONE_ARG = arrayOf<Any?>(1)
    private val ZERO_FLOAT_ONE_ARG = arrayOf<Any?>(0f)
    private val ONE_FLOAT_ONE_ARG = arrayOf<Any?>(1.0f)
    private val GONE_ONE_ARG = arrayOf<Any?>(View.GONE)
    private val PAIR_FIRST_FLOAT_COMPARATOR = Comparator<Pair<Float, View>> { a, b -> a.first.compareTo(b.first) }
    private val LAYOUT_FIELD_NAMES = arrayOf("mPrivateLayout", "mPublicLayout")
    private val CHILD_VIEW_FIELD_NAMES = arrayOf("mContractedChild", "mExpandedChild", "mHeadsUpChild")
    private val ROW_EXT_FIELD_NAMES = arrayOf("mRowEx", "mExt")
    private val SHELF_TINT_DARK = ColorStateList.valueOf(0xFFE1E3E3.toInt())
    private val SHELF_TINT_LIGHT = ColorStateList.valueOf(0xFF191C1C.toInt())
    private val RIPPLE_CSL_DARK = ColorStateList.valueOf(0x33FFFFFF)
    private val RIPPLE_CSL_LIGHT = ColorStateList.valueOf(0x22000000)
    private val styledExpandIcons = Collections.synchronizedMap(WeakHashMap<ImageView, Int>())
    private val styledFooterButtons = Collections.synchronizedMap(WeakHashMap<View, Long>())
    private val declaredFieldsMapCache = ConcurrentHashMap<Class<*>, Map<String, Field>>()
    private val hierarchyFieldCache = ConcurrentHashMap<Class<*>, ConcurrentHashMap<String, Field>>()
    private val classMethodCache0 = ConcurrentHashMap<Class<*>, ConcurrentHashMap<String, Method>>()
    private val classMethodCache1 = ConcurrentHashMap<Class<*>, ConcurrentHashMap<String, Method>>()
    private val classMethodCache2 = ConcurrentHashMap<Class<*>, ConcurrentHashMap<String, Method>>()
    private val classMethodCache3 = ConcurrentHashMap<Class<*>, ConcurrentHashMap<String, Method>>()
    private val classMethodCacheN = ConcurrentHashMap<String, Method>()
    private val appliedStackSpacingDensity = Collections.synchronizedMap(WeakHashMap<View, Int>())
    private val topLineBindings = Collections.synchronizedMap(WeakHashMap<ViewGroup, TopLineBinding>())
    private val updatingCompactTime = ThreadLocal<Boolean>()
    @Volatile private var dateTimeMillisField: Field? = null
    @Volatile private var geminiSummarySyncer: ((View) -> Unit)? = null
    @Volatile private var geminiSingleRowHeaderSyncer: ((View) -> Unit)? = null
    @Volatile private var hunContrastSyncer: ((View, Boolean) -> Unit)? = null
    @Volatile private var dateTimeFieldResolved = false
    @Volatile private var activeMagneticRowManager: Any? = null
    @Volatile private var magneticIsDismissibleMethod: Method? = null
    @Volatile private var expandButtonStylist: ((View) -> Unit)? = null
    @Volatile private var smartReplyStylist: ((View) -> Unit)? = null
    @Volatile private var cachedGeminiMonoSmallIcon: android.graphics.drawable.Icon? = null
    @Volatile private var cachedGeminiColoredIcon: android.graphics.drawable.Icon? = null
    @Volatile private var cachedGeminiColoredDataIcon: android.graphics.drawable.Icon? = null
    @Volatile private var cachedGeminiColoredBitmap: android.graphics.Bitmap? = null
    private val geminiLockedHeaderIcons = Collections.synchronizedMap(WeakHashMap<ImageView, Drawable>())
    private val knownGeminiGroupKeys = Collections.synchronizedSet(HashSet<String>())
    @Volatile private var latestKeyguardBottomBorder: Float = 0f
    @Volatile private var latestKeyguardDragAmount: Float = 0f
    @Volatile private var latestLsCenterFraction: Float = 0f
    @Volatile private var latestLsCenterActive: Boolean = false
    @Volatile private var latestLsAnimatingToExpand: Boolean = false
    @Volatile private var latestLsAnimatingToCollapse: Boolean = false

    // Use the same 2dp tolerance during layout, shelf packing and live clipping.
    private fun keyguardRowBottomLimit(border: Float, density: Float): Float =
        border + (2f * density).roundToInt()

    private fun setLockscreenCenterState(
        active: Boolean,
        expanding: Boolean,
        collapsing: Boolean,
        fraction: Float? = null,
    ) {
        latestLsAnimatingToExpand = expanding
        latestLsAnimatingToCollapse = collapsing
        latestLsCenterActive = active
        if (fraction != null) {
            latestLsCenterFraction = fraction
            AospPanelsBridge.updateLockscreenCenterFraction(fraction)
        }
        AospPanelsBridge.updateLockscreenCenterTransition(active = active, closing = collapsing)
    }
    @Volatile private var latestOplusLsShadeCtrlRef: WeakReference<Any>? = null
    @Volatile private var latestFpUnlockHelperRef: WeakReference<Any>? = null
    @Volatile private var latestUdfpsIconViewRef: WeakReference<View>? = null
    @Volatile private var latestUdfpsPressedIconViewRef: WeakReference<View>? = null
    @Volatile private var latestLsCapsuleActive: Boolean = false
    @Volatile private var lastPreCollapseScrollYPx: Int = 0
    @Volatile private var groupCollapseSurfaceFinalizer: ((View) -> Unit)? = null
    private val preservingExpandOnLsEnter = ThreadLocal<Boolean>()

    private fun invalidateRowResetPassCache(rowView: View?) {
        if (rowView == null) return
        runCatching {
            val evEx = getObjectFieldInHierarchy(rowView, "mExpandableViewEx") ?: return@runCatching
            cachedPublicMethod(evEx.javaClass, "invalidateResetPassCache", 1)?.invoke(evEx, false)
        }
    }
    private val keyguardOverflowSuppressedRows = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val NULL_ONE_ARG = arrayOf<Any?>(null)

    private class SbnRowHandles(
        val getEntry: Method?,
        val mEntryField: Field?,
        val getEntryAdapter: Method?,
    )

    private class SbnEntryHandles(
        val getSbn: Method?,
        val mSbnField: Field?,
    )

    private val sbnRowHandlesCache = ConcurrentHashMap<Class<*>, SbnRowHandles>()
    private val sbnEntryHandlesCache = ConcurrentHashMap<Class<*>, SbnEntryHandles>()
    private val sbnAdapterEntryFieldCache = ConcurrentHashMap<Class<*>, Field>()
    private val notifIsColorizedMethod: Method? by lazy {
        cachedPublicMethod(android.app.Notification::class.java, "isColorized", 0)
    }
    private val sbnColorizedCache = Collections.synchronizedMap(WeakHashMap<Any, Boolean>())

    private fun extractNotificationSbn(row: View?): android.service.notification.StatusBarNotification? {
        if (row == null) return null
        return runCatching {
            val rCls = row.javaClass
            val rh = sbnRowHandlesCache[rCls] ?: SbnRowHandles(
                getEntry = cachedPublicMethod(rCls, "getEntry", 0),
                mEntryField = findFieldInHierarchy(rCls, "mEntry"),
                getEntryAdapter = cachedPublicMethod(rCls, "getEntryAdapter", 0),
            ).also { sbnRowHandlesCache[rCls] = it }

            var entry = rh.getEntry?.invoke(row) ?: rh.mEntryField?.get(row)
            var adapter: Any? = null
            if (entry == null && rh.getEntryAdapter != null) {
                adapter = rh.getEntryAdapter.invoke(row)
                if (adapter != null) {
                    val aCls = adapter.javaClass
                    val af = sbnAdapterEntryFieldCache[aCls]
                        ?: (findFieldInHierarchy(aCls, "entry")
                            ?: findFieldInHierarchy(aCls, "mEntry")
                            ?: NO_FIELD_SENTINEL).also { sbnAdapterEntryFieldCache[aCls] = it }
                    if (af !== NO_FIELD_SENTINEL) {
                        entry = af.get(adapter)
                    }
                }
            }
            if (entry != null) {
                val eCls = entry.javaClass
                val eh = sbnEntryHandlesCache[eCls] ?: SbnEntryHandles(
                    getSbn = cachedPublicMethod(eCls, "getSbn", 0),
                    mSbnField = findFieldInHierarchy(eCls, "mSbn"),
                ).also { sbnEntryHandlesCache[eCls] = it }
                val sbn = (eh.getSbn?.invoke(entry) ?: eh.mSbnField?.get(entry))
                    as? android.service.notification.StatusBarNotification
                if (sbn != null) return@runCatching sbn
            }
            if (adapter == null && rh.getEntryAdapter != null) {
                adapter = rh.getEntryAdapter.invoke(row)
            }
            if (adapter != null) {
                val aCls = adapter.javaClass
                val ah = sbnEntryHandlesCache[aCls] ?: SbnEntryHandles(
                    getSbn = cachedPublicMethod(aCls, "getSbn", 0),
                    mSbnField = findFieldInHierarchy(aCls, "mSbn"),
                ).also { sbnEntryHandlesCache[aCls] = it }
                (ah.getSbn?.invoke(adapter) ?: ah.mSbnField?.get(adapter))
                    as? android.service.notification.StatusBarNotification
            } else null
        }.getOrNull()
    }

    private fun isNotificationColorized(row: View?): Boolean {
        val sbn = extractNotificationSbn(row) ?: return false
        sbnColorizedCache[sbn]?.let { return it }
        val notif = sbn.notification ?: return false
        val result = runCatching {
            (notifIsColorizedMethod?.invoke(notif) as? Boolean)
                ?: (notif.extras?.getBoolean(android.app.Notification.EXTRA_COLORIZED, false) == true && notif.color != 0)
        }.getOrDefault(false)
        sbnColorizedCache[sbn] = result
        return result
    }

    private fun tightenCallLayoutActionButtons(callRoot: View) {
        if (!AospPanelsBridge.isNotificationCardsEnabled()) return
        runCatching {
            val ids = resIds(callRoot.resources)
            val actionsGroup = (if (ids.actions != 0) callRoot.findViewById<View>(ids.actions) else null) as? ViewGroup
                ?: return@runCatching
            var visCount = 0
            for (i in 0 until actionsGroup.childCount) {
                val c = actionsGroup.getChildAt(i) ?: continue
                if (c.visibility != View.GONE && c is TextView) visCount++
            }
            if (visCount < 2) return@runCatching
            val maxPadH = dp(callRoot, if (visCount >= 3) 8f else 12f)
            val maxDrawablePad = dp(callRoot, 4f)
            for (i in 0 until actionsGroup.childCount) {
                val btn = actionsGroup.getChildAt(i) as? TextView ?: continue
                if (btn.visibility == View.GONE) continue
                val newStart = minOf(btn.paddingStart, maxPadH)
                val newEnd = minOf(btn.paddingEnd, maxPadH)
                if (newStart != btn.paddingStart || newEnd != btn.paddingEnd) {
                    btn.setPaddingRelative(newStart, btn.paddingTop, newEnd, btn.paddingBottom)
                }
                if (btn.compoundDrawablePadding > maxDrawablePad) {
                    btn.compoundDrawablePadding = maxDrawablePad
                }
            }
        }
    }

    private fun isAggregateSilentSectionRow(row: View?): Boolean {
        if (row == null) return false
        return extractNotificationSbn(row)?.groupKey?.endsWith("Aggregate_SilentSection") == true
    }

    private fun encodeColoredBitmapAsDataIcon(bmp: android.graphics.Bitmap): android.graphics.drawable.Icon? {
        return runCatching {
            val baos = java.io.ByteArrayOutputStream(2048)
            if (bmp.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, baos)) {
                val bytes = baos.toByteArray()
                android.graphics.drawable.Icon.createWithData(bytes, 0, bytes.size)
            } else {
                null
            }
        }.getOrNull()
    }

    private fun isGeminiNotifDirect(sbn: android.service.notification.StatusBarNotification?): Boolean {
        if (sbn == null || sbn.packageName != "com.google.android.googlequicksearchbox") return false
        val notif = sbn.notification ?: return false
        if (notif.channelId?.contains("gemini", ignoreCase = true) == true) return true
        if (notif.shortcutId?.contains("gemini", ignoreCase = true) == true) return true
        val extras = notif.extras
        if (extras != null) {
            if (extras.getString("chime.client_id")?.contains("gemini", ignoreCase = true) == true) return true
            if (extras.getCharSequence("android.substName")?.toString()?.contains("gemini", ignoreCase = true) == true) return true
        }
        val gk = sbn.groupKey
        if (!gk.isNullOrEmpty() && knownGeminiGroupKeys.contains(gk)) return true
        return false
    }

    private fun extractMessagingSenderIcon(notif: android.app.Notification?): android.graphics.drawable.Icon? {
        val extras = notif?.extras ?: return null
        return runCatching {
            @Suppress("DEPRECATION")
            val rawArr = extras.getParcelableArray("android.messages") ?: return@runCatching null
            val msgs = android.app.Notification.MessagingStyle.Message.getMessagesFromBundleArray(rawArr)
            @Suppress("DEPRECATION")
            val selfUser = extras.getParcelable<android.app.Person>("android.messagingUser")
            for (i in msgs.indices.reversed()) {
                val sender = msgs[i].senderPerson
                if (sender != null && sender != selfUser && sender.icon != null) {
                    return@runCatching sender.icon
                }
            }
            for (i in msgs.indices.reversed()) {
                val ic = msgs[i].senderPerson?.icon
                if (ic != null) return@runCatching ic
            }
            null
        }.getOrNull()
    }

    private fun getOrCreateGeminiSparkleMonoIcon(): android.graphics.drawable.Icon {
        cachedGeminiMonoSmallIcon?.let { return it }
        val sz = 96
        val bmp = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        val c = sz * 0.5f
        val tip = sz * 0.055f
        val end = sz - tip
        val ctrl = sz * 0.195f
        val tan = sz * 0.045f
        val path = Path().apply {
            moveTo(c, tip)
            cubicTo(c + tan, c - ctrl, c + ctrl, c - tan, end, c)
            cubicTo(c + ctrl, c + tan, c + tan, c + ctrl, c, end)
            cubicTo(c - tan, c + ctrl, c - ctrl, c + tan, tip, c)
            cubicTo(c - ctrl, c - tan, c - tan, c - ctrl, c, tip)
            close()
        }
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.WHITE
        }
        canvas.drawPath(path, paint)
        return android.graphics.drawable.Icon.createWithBitmap(bmp).also {
            cachedGeminiMonoSmallIcon = it
        }
    }

    private fun harvestGeminiIconsFromSbn(
        ctx: Context?,
        sbn: android.service.notification.StatusBarNotification?,
        launcherApps: android.content.pm.LauncherApps? = null,
    ) {
        if (!isGeminiNotifDirect(sbn) || sbn == null) return
        val notif = sbn.notification ?: return
        sbn.groupKey?.takeIf { it.isNotEmpty() }?.let { knownGeminiGroupKeys.add(it) }
        // Never mutate notif.mSmallIcon: keeping rawSmallIcon untouched preserves colorful Lockscreen headers
        // (oplusGroupIconGray=false) and lets Pixel AOD ExternalStatusBarIconCache detect TYPE_BITMAP replacements.
        getOrCreateGeminiSparkleMonoIcon()
        extractMessagingSenderIcon(notif)?.let { senderIcon ->
            cachedGeminiColoredIcon = senderIcon
            if (cachedGeminiColoredBitmap == null && ctx != null) {
                runCatching {
                    val d = senderIcon.loadDrawable(ctx)
                    if (d != null) {
                        val sz = (24f * ctx.resources.displayMetrics.density).roundToInt().coerceIn(48, 128)
                        val bmp = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
                        d.setBounds(0, 0, sz, sz)
                        d.draw(Canvas(bmp))
                        cachedGeminiColoredBitmap = bmp
                        if (cachedGeminiColoredDataIcon == null) {
                            cachedGeminiColoredDataIcon = encodeColoredBitmapAsDataIcon(bmp)
                        }
                    }
                }
            }
        }
        if (cachedGeminiColoredBitmap == null && ctx != null) {
            runCatching {
                val la = launcherApps ?: ctx.getSystemService(android.content.pm.LauncherApps::class.java)
                if (la != null) {
                    val q = android.content.pm.LauncherApps.ShortcutQuery()
                        .setPackage("com.google.android.googlequicksearchbox")
                        .setShortcutIds(listOf("Gemini_shortcut_id"))
                        .setQueryFlags(
                            android.content.pm.LauncherApps.ShortcutQuery.FLAG_MATCH_DYNAMIC or
                                android.content.pm.LauncherApps.ShortcutQuery.FLAG_MATCH_PINNED or
                                android.content.pm.LauncherApps.ShortcutQuery.FLAG_MATCH_MANIFEST or
                                android.content.pm.LauncherApps.ShortcutQuery.FLAG_MATCH_CACHED
                        )
                    val shortcuts = la.getShortcuts(q, sbn.user)
                    val info = shortcuts?.firstOrNull()
                    if (info != null) {
                        val d = la.getShortcutIconDrawable(info, ctx.resources.displayMetrics.densityDpi)
                        if (d != null) {
                            val sz = (24f * ctx.resources.displayMetrics.density).roundToInt().coerceIn(48, 128)
                            val bmp = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
                            d.setBounds(0, 0, sz, sz)
                            d.draw(Canvas(bmp))
                            cachedGeminiColoredBitmap = bmp
                            if (cachedGeminiColoredIcon == null) {
                                cachedGeminiColoredIcon = android.graphics.drawable.Icon.createWithBitmap(bmp)
                            }
                            if (cachedGeminiColoredDataIcon == null) {
                                cachedGeminiColoredDataIcon = encodeColoredBitmapAsDataIcon(bmp)
                            }
                        }
                    }
                }
            }
        }
        if (cachedGeminiColoredDataIcon == null) {
            cachedGeminiColoredBitmap?.let { bmp ->
                cachedGeminiColoredDataIcon = encodeColoredBitmapAsDataIcon(bmp)
            }
        }
    }

    private fun resolveGeminiColoredHeaderDrawable(
        ctx: Context,
        summarySbn: android.service.notification.StatusBarNotification?,
        childSbn: android.service.notification.StatusBarNotification?,
    ): Drawable? {
        harvestGeminiIconsFromSbn(ctx, childSbn)
        harvestGeminiIconsFromSbn(ctx, summarySbn)
        cachedGeminiColoredBitmap?.let { bmp ->
            return android.graphics.drawable.BitmapDrawable(ctx.resources, bmp)
        }
        val icon = extractMessagingSenderIcon(childSbn?.notification)
            ?: extractMessagingSenderIcon(summarySbn?.notification)
            ?: cachedGeminiColoredIcon
        return icon?.let { runCatching { it.loadDrawable(ctx) }.getOrNull() }
    }

    fun install(loader: ClassLoader) {
        installNotificationContrastFix(loader)
        installShadeAndKeyguardStackingFix(loader)
        installLockscreenUdfpsCutoffFix(loader)
        installLockscreenVisibilityAndShelfFix(loader)
        installFlashlightNotificationSuppression(loader)
        installLocalBlurSuppressionAndHunFix(loader)
        installSmartReplyChipContrastFix(loader)
        installNotificationSpacingFix(loader)
        installPressBounceSuppressionAndRippleBridge(loader)
        installAndroid17MagneticSwipe(loader)
        installHorizontalSwipeAndCornerFix(loader)
        installOutlineSmoothClipSuppression(loader)
        installSingleCardTransformFix(loader)
        installExpandPillAndSectionHeaderFix(loader)
        installNativeFooterAndHideOplusClearAll(loader)
        installFluidCloudStatusBarAvoidanceFix(loader)
        installNativeLockscreenMediaAndWaveformFix(loader)
        installLockscreenGroupExpandAndMotionFix(loader)
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    private fun enumConst(cls: Class<*>?, name: String): Any? {
        if (cls == null) return null
        return runCatching {
            cls.enumConstants?.firstOrNull { (it as? Enum<*>)?.name == name }
                ?: cls.getField(name).get(null)
        }.getOrNull()
    }

    private fun dp(view: View, dpVal: Float): Int =
        (dpVal * view.resources.displayMetrics.density).roundToInt()

    private val classSimpleNameCache = ConcurrentHashMap<Class<*>, String>()

    private fun cachedSimpleName(cls: Class<*>): String =
        classSimpleNameCache[cls] ?: cls.simpleName.also { classSimpleNameCache[cls] = it }

    private fun cachedPublicMethod(cls: Class<*>, name: String, paramCount: Int): Method? {
        val bucket: ConcurrentHashMap<String, Method>? = when (paramCount) {
            0 -> classMethodCache0[cls] ?: classMethodCache0.computeIfAbsent(cls) { ConcurrentHashMap(8) }
            1 -> classMethodCache1[cls] ?: classMethodCache1.computeIfAbsent(cls) { ConcurrentHashMap(8) }
            2 -> classMethodCache2[cls] ?: classMethodCache2.computeIfAbsent(cls) { ConcurrentHashMap(4) }
            3 -> classMethodCache3[cls] ?: classMethodCache3.computeIfAbsent(cls) { ConcurrentHashMap(4) }
            else -> null
        }
        if (bucket != null) {
            val existing = bucket[name]
            if (existing != null) return if (existing === NO_METHOD_SENTINEL) null else existing
            val found = runCatching {
                cls.methods.firstOrNull { it.name == name && it.parameterCount == paramCount }?.apply {
                    isAccessible = true
                }
            }.getOrNull()
            bucket[name] = found ?: NO_METHOD_SENTINEL
            return found
        }
        val key = "${cls.name}#$name/$paramCount"
        val existing = classMethodCacheN[key]
        if (existing != null) return if (existing === NO_METHOD_SENTINEL) null else existing
        val found = runCatching {
            cls.methods.firstOrNull { it.name == name && it.parameterCount == paramCount }?.apply {
                isAccessible = true
            }
        }.getOrNull()
        classMethodCacheN[key] = found ?: NO_METHOD_SENTINEL
        return found
    }

    private fun invokeRequestChildrenUpdate(nssl: View) {
        val m = cachedPublicMethod(nssl.javaClass, "requestChildrenUpdate\$1", 0)
            ?: cachedPublicMethod(nssl.javaClass, "requestChildrenUpdate", 0)
        m?.invoke(nssl)
    }

    private fun setNumericFieldInHierarchy(target: Any, fieldName: String, value: Int) {
        val f = findFieldInHierarchy(target.javaClass, fieldName) ?: return
        runCatching {
            when (f.type) {
                Int::class.javaPrimitiveType, Int::class.javaObjectType -> {
                    if (f.getInt(target) != value) f.setInt(target, value)
                }
                Float::class.javaPrimitiveType, Float::class.javaObjectType -> {
                    val fv = value.toFloat()
                    if (f.getFloat(target) != fv) f.setFloat(target, fv)
                }
            }
        }
    }

    private fun getObjectFieldInHierarchy(target: Any, fieldName: String): Any? {
        val f = findFieldInHierarchy(target.javaClass, fieldName) ?: return null
        return runCatching { f.get(target) }.getOrNull()
    }

    private class GroupTransitionRowHandles(
        val isGroupExpChanging: Method?,
        val groupExpChangingField: Field?,
        val rowExField: Field?,
        val extField: Field?,
        val userExpandingField: Field?,
        val userSwipingField: Field?,
    )

    private val groupTransRowHandlesCache = ConcurrentHashMap<Class<*>, GroupTransitionRowHandles>()
    private val rowExAnimMethodCache = ConcurrentHashMap<Class<*>, Method>()
    private val containerSwipingFieldCache = ConcurrentHashMap<Class<*>, Field>()

    private fun isGroupTransitioning(summaryRow: View?, container: View?): Boolean {
        if (summaryRow != null) {
            val rowCls = summaryRow.javaClass
            val h = groupTransRowHandlesCache[rowCls] ?: GroupTransitionRowHandles(
                isGroupExpChanging = cachedPublicMethod(rowCls, "isGroupExpansionChanging", 0),
                groupExpChangingField = findFieldInHierarchy(rowCls, "mGroupExpansionChanging"),
                rowExField = findFieldInHierarchy(rowCls, "mRowEx"),
                extField = findFieldInHierarchy(rowCls, "mExt"),
                userExpandingField = findFieldInHierarchy(rowCls, "mUserExpanding"),
                userSwipingField = findFieldInHierarchy(rowCls, "mIsUserSwipingToExpandRow"),
            ).also { groupTransRowHandlesCache[rowCls] = it }

            val expChanging = runCatching {
                (h.isGroupExpChanging?.invoke(summaryRow) as? Boolean)
                    ?: h.groupExpChangingField?.getBoolean(summaryRow)
            }.getOrNull() ?: false
            if (expChanging) return true
            val animRunning = runCatching {
                val rowEx = h.rowExField?.get(summaryRow) ?: h.extField?.get(summaryRow)
                if (rowEx != null) {
                    val exCls = rowEx.javaClass
                    val animM = rowExAnimMethodCache[exCls]
                        ?: (cachedPublicMethod(exCls, "isChildrenExpandedAnimating", 0) ?: NO_METHOD_SENTINEL).also {
                            rowExAnimMethodCache[exCls] = it
                        }
                    animM !== NO_METHOD_SENTINEL && (animM.invoke(rowEx) as? Boolean) == true
                } else false
            }.getOrNull() ?: false
            if (animRunning) return true
            if (h.userExpandingField != null && runCatching { h.userExpandingField.getBoolean(summaryRow) }.getOrDefault(false)) {
                return true
            }
            if (h.userSwipingField != null && runCatching { h.userSwipingField.getBoolean(summaryRow) }.getOrDefault(false)) {
                return true
            }
        }
        if (container != null) {
            val cCls = container.javaClass
            val f = containerSwipingFieldCache[cCls]
                ?: (findFieldInHierarchy(cCls, "mIsUserSwipingToExpandRow") ?: NO_FIELD_SENTINEL).also {
                    containerSwipingFieldCache[cCls] = it
                }
            if (f !== NO_FIELD_SENTINEL && runCatching { f.getBoolean(container) }.getOrDefault(false)) {
                return true
            }
        }
        return false
    }

    private fun resolvePrimaryAccentColor(ctx: Context): Int {
        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        return ctx.getColor(
            if (isDark) android.R.color.system_accent1_200 else android.R.color.system_accent1_600
        )
    }

    private fun installNotificationContrastFix(loader: ClassLoader) {
        runCatching {
            val ctrlClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController",
                loader
            ) ?: return
            val modeClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.MaterialColorMode",
                loader
            ) ?: Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorMode",
                loader
            )
            val blurClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationBlurMode",
                loader
            ) ?: Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialBlurMode",
                loader
            )
            val colorExImplClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl",
                loader
            )

            val ctrlContextField = runCatching {
                ctrlClass.getDeclaredField("context").apply { isAccessible = true }
            }.getOrNull()
            val exContextField = runCatching {
                colorExImplClass?.getDeclaredField("context")?.apply { isAccessible = true }
            }.getOrNull()

            fun ensureNormalPalettesLoaded() {
                if (palettesInitialized.get()) return
                runCatching {
                    val configClass = Reflect.findClassIfExists(
                        "com.oplus.systemui.notification.row.material.NotificationMaterialColorConfig",
                        loader
                    ) ?: return
                    val instance = runCatching {
                        configClass.getDeclaredField("INSTANCE").apply { isAccessible = true }.get(null)
                    }.getOrNull()
                    if (instance != null) {
                        val lightField = runCatching {
                            configClass.getDeclaredField("couiColorPrimaryNeutralLight").apply { isAccessible = true }
                        }.getOrNull()
                        val darkField = runCatching {
                            configClass.getDeclaredField("couiColorPrimaryNeutralDark").apply { isAccessible = true }
                        }.getOrNull()
                        val l0 = runCatching { lightField?.getInt(null) ?: 0 }.getOrDefault(0)
                        val d0 = runCatching { darkField?.getInt(null) ?: 0 }.getOrDefault(0)
                        if (l0 == 0 || d0 == 0 || l0 == d0) {
                            runCatching {
                                configClass.getDeclaredMethod("loadConfig", String::class.java)
                                    .apply { isAccessible = true }
                                    .invoke(instance, "cosnative")
                            }
                        }
                        val l1 = runCatching { lightField?.getInt(null) ?: 0 }.getOrDefault(0)
                        val d1 = runCatching { darkField?.getInt(null) ?: 0 }.getOrDefault(0)
                        if (l1 != 0 && d1 != 0 && l1 != d1) {
                            palettesInitialized.set(true)
                        }
                        return
                    }
                    val companionField = configClass.getDeclaredField("Companion").apply { isAccessible = true }
                    val companion = companionField.get(null) ?: return
                    val getNormalLight = companion.javaClass.getMethod("getNORMAL_LIGHT")
                    val getNormalDark = companion.javaClass.getMethod("getNORMAL_DARK")
                    if (getNormalLight.invoke(companion) == null) {
                        runCatching { companion.javaClass.getMethod("updateNormalLightColorConfig").invoke(companion) }
                    }
                    if (getNormalDark.invoke(companion) == null) {
                        runCatching { companion.javaClass.getMethod("updateNormalDarkColorConfig").invoke(companion) }
                    }
                    if (getNormalLight.invoke(companion) != null && getNormalDark.invoke(companion) != null) {
                        palettesInitialized.set(true)
                    }
                }
            }

            fun isNightContext(owner: Any?, ctxField: Field?, row: View?): Boolean {
                val ctx = (runCatching { if (owner != null) ctxField?.get(owner) as? Context else null }.getOrNull())
                    ?: row?.context
                    ?: return false
                val uiMode = ctx.resources.configuration.uiMode
                return (uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController\$start\$2\$2",
                loader
            )?.declaredMethods?.filter { it.name == "invokeSuspend" }?.forEach { deoptimizeSafe(it) }

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "access\$updateMaterialColorMode" && it.parameterCount == 5
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-colormode", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        ensureNormalPalettesLoaded()
                        if (chain.getArg(4) == true) return@Hooker chain.proceed()
                        val modified = chain.args.toTypedArray()
                        modified[4] = true
                        chain.proceed(modified)
                    } else {
                        chain.proceed()
                    }
                })
            }

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "access\$updateBlurMode" && it.parameterCount == 6
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-blurmode", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        if (chain.getArg(3) == true) return@Hooker chain.proceed()
                        val modified = chain.args.toTypedArray()
                        modified[3] = true
                        chain.proceed(modified)
                    } else {
                        chain.proceed()
                    }
                })
            }

            colorExImplClass?.declaredMethods?.filter {
                it.name == "getColorModeForRow" ||
                    it.name == "getBlurModeForRow" ||
                    (it.name == "updateNotificationColorMode" && it.parameterCount == 1)
            }?.forEach { deoptimizeSafe(it) }

            val modeAod = enumConst(modeClass, "PANORAMIC_AOD")
            val modeColorNotif = enumConst(modeClass, "COLOR_NOTIFICATION")
            val modeNormalDark = enumConst(modeClass, "NORMAL_DARK")
            val modeNormalLight = enumConst(modeClass, "NORMAL_LIGHT")
            val blurAod = enumConst(blurClass, "PANORAMIC_AOD")
            val blurNoBlurDark = enumConst(blurClass, "NO_BLUR_DARK")
            val blurNoBlurLight = enumConst(blurClass, "NO_BLUR_LIGHT")

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "getMaterialColorModeForRow" && it.parameterCount == 2
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-row-colormode", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val row = chain.getArg(0) as? View
                    if (!AospPanelsBridge.isNotificationCardsEnabled() || res == null) return@Hooker res
                    if (res !== modeAod && res !== modeColorNotif) {
                        ensureNormalPalettesLoaded()
                        val target = if (isNightContext(chain.thisObject, ctrlContextField, row)) {
                            modeNormalDark
                        } else {
                            modeNormalLight
                        }
                        target ?: res
                    } else {
                        res
                    }
                })
            }

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "getMaterialBlurModeForRow" && it.parameterCount == 2
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-row-blurmode", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val row = chain.getArg(0) as? View
                    if (!AospPanelsBridge.isNotificationCardsEnabled() || res == null) return@Hooker res
                    if (res !== blurAod) {
                        val target = if (isNightContext(chain.thisObject, ctrlContextField, row)) {
                            blurNoBlurDark
                        } else {
                            blurNoBlurLight
                        }
                        target ?: res
                    } else {
                        res
                    }
                })
            }

            val applyColorModeForRowMethod = colorExImplClass?.declaredMethods?.firstOrNull {
                it.name == "applyColorModeForRow" && it.parameterCount == 2
            }
            applyColorModeForRowMethod?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-apply-row-colormode", method, XposedInterface.Hooker { chain ->
                    val row = chain.getArg(0) as? View
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    val mode = chain.getArg(1)
                    if (mode != null && mode !== modeAod && mode !== modeColorNotif) {
                        ensureNormalPalettesLoaded()
                        val replacement = if (isNightContext(chain.thisObject, exContextField, row)) {
                            modeNormalDark
                        } else {
                            modeNormalLight
                        }
                        if (replacement != null && replacement !== mode) {
                            val modified = chain.args.toTypedArray()
                            modified[1] = replacement
                            val out = chain.proceed(modified)
                            if (row != null) {
                                (getObjectFieldInHierarchy(row, "mChildrenContainer") as? View)?.let {
                                    geminiSummarySyncer?.invoke(it)
                                }
                                geminiSingleRowHeaderSyncer?.invoke(row)
                                hunContrastSyncer?.invoke(row, true)
                                syncRowTimestampDividers(row)
                            }
                            return@Hooker out
                        }
                    }
                    val out = chain.proceed()
                    if (row != null) {
                        (getObjectFieldInHierarchy(row, "mChildrenContainer") as? View)?.let {
                            geminiSummarySyncer?.invoke(it)
                        }
                        geminiSingleRowHeaderSyncer?.invoke(row)
                        hunContrastSyncer?.invoke(row, true)
                        syncRowTimestampDividers(row)
                    }
                    out
                })
            }

            colorExImplClass?.declaredMethods?.firstOrNull {
                it.name == "applyColorModeForHeadsUp" && it.parameterCount == 2
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-apply-hun-colormode", method, XposedInterface.Hooker { chain ->
                    val out = chain.proceed()
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker out
                    val row = chain.getArg(0) as? View ?: return@Hooker out
                    if (!isNotificationColorized(row)) {
                        ensureNormalPalettesLoaded()
                        val target = if (isNightContext(chain.thisObject, exContextField, row)) {
                            modeNormalDark
                        } else {
                            modeNormalLight
                        }
                        if (target != null && chain.thisObject != null && applyColorModeForRowMethod != null) {
                            runCatching { applyColorModeForRowMethod.invoke(chain.thisObject, row, target) }
                        }
                        hunContrastSyncer?.invoke(row, true)
                        syncRowTimestampDividers(row)
                    }
                    out
                })
            }

            colorExImplClass?.declaredMethods?.firstOrNull {
                it.name == "updateColorOnModeChanged" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-update-row-uimode", method, XposedInterface.Hooker { chain ->
                    val out = chain.proceed()
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        (chain.getArg(0) as? View)?.let { row ->
                            hunContrastSyncer?.invoke(row, true)
                            syncRowTimestampDividers(row)
                        }
                    }
                    out
                })
            }
            HookLog.i(TAG, "Installed ColorOS 17 Shade + Lockscreen + HUN notification contrast hooks")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 notification contrast hook skipped", it)
        }
    }

    private fun installShadeAndKeyguardStackingFix(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.oplus.systemui.notification.stackednotification.ruler.ShadeNotificationStackedRuler",
            ).forEach { rulerFqcn ->
                val rulerClass = Reflect.findClassIfExists(rulerFqcn, loader) ?: return@forEach
                val tagSlug = rulerClass.simpleName
                val curStackedField = runCatching {
                    generateSequence<Class<*>>(rulerClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("currentIsStackedNotification") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
                }.getOrNull()
                val flowField = runCatching {
                    generateSequence<Class<*>>(rulerClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("_isStackedNotification") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
                }.getOrNull()

                var cachedFlowGetVal: Method? = null
                var cachedFlowSetVal: Method? = null
                val seededUnstackedRulers = Collections.synchronizedMap(WeakHashMap<Any, Boolean>())

                fun forceUnstacked(ruler: Any?) {
                    if (ruler == null || AospPanelsBridge.isFullQsOrEditorCoveringNotifications()) return
                    var wasStacked = false
                    if (curStackedField != null) {
                        runCatching {
                            if (curStackedField.getBoolean(ruler)) {
                                curStackedField.setBoolean(ruler, false)
                                wasStacked = true
                            }
                        }
                    }
                    if (!wasStacked && seededUnstackedRulers[ruler] == true) return
                    runCatching {
                        val flow = flowField?.get(ruler)
                        if (flow != null) {
                            val getVal = cachedFlowGetVal ?: cachedPublicMethod(flow.javaClass, "getValue", 0)?.also {
                                cachedFlowGetVal = it
                            }
                            if (getVal == null || getVal.invoke(flow) != false) {
                                val setVal = cachedFlowSetVal ?: cachedPublicMethod(flow.javaClass, "setValue", 1)?.also {
                                    cachedFlowSetVal = it
                                }
                                setVal?.invoke(flow, false)
                            }
                        }
                        seededUnstackedRulers[ruler] = true
                    }
                }

                rulerClass.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-ruler-init:$tagSlug:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            forceUnstacked(chain.thisObject)
                        }
                        res
                    })
                }

                rulerClass.declaredMethods.filter {
                    it.name == "updateStackedState" ||
                        it.name == "access\$onConfigChanged"
                }.forEach { deoptimizeSafe(it) }

                rulerClass.declaredMethods.firstOrNull {
                    it.name == "setCurrentIsStackedNotification" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ruler-set:$tagSlug", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != false) {
                            chain.proceed(FALSE_ONE_ARG)
                        } else {
                            chain.proceed()
                        }
                    })
                }

                rulerClass.declaredMethods.filter {
                    (it.name == "getCurrentIsStackedNotification" || it.name == "isStackedNotification") &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-ruler-bool:$tagSlug:${method.name}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            forceUnstacked(chain.thisObject)
                            false
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.observer.LockScreenNotificationEnableSinkingObserver",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "getLockScreenNotificationEnableSinking" && it.parameterCount == 0
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-ls-sinking-off", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        false
                    } else {
                        chain.proceed()
                    }
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.observer.LockScreenNotificationStyleObserver",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "getLockScreenNotificationStyle" && it.parameterCount == 0
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-ls-style-cards", method, XposedInterface.Hooker { chain ->
                    val style = (chain.proceed() as? Number)?.toInt() ?: 0
                    if (AospPanelsBridge.isNotificationCardsEnabled() && style == 1) {
                        0
                    } else {
                        style
                    }
                })
            }

            // Never shrink Lockscreen / Shade notification cards to 0.9x / 0.8x width
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.NotificationStackedRuler\$Companion",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "requestStackedScale" && it.parameterCount == 2
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-flat-card-scale", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled() || chain.getArg(1) == 1.0f) return@Hooker chain.proceed()
                    val modified = chain.args.toTypedArray()
                    modified[1] = 1.0f
                    chain.proceed(modified)
                })
            }

            // Keep OplusStackedNotificationExImpl & KeyguardNotificationStackedRuler.shelfPosition intact
            // (so StackScrollAlgorithm never traps Lockscreen cards behind a y=893 shelf), while bypassing
            // TopStackUpdater / SinkingStackUpdater 3D card tucking and cleanly hiding overflowing cards
            // whose bottom would cross stackedBottomBorder (UDFPS clearance) on Lockscreen.
            val stackTypeClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.lockscreen.stack.StackCardControl\$StackType",
                loader
            )
            val notStackEnum = enumConst(stackTypeClass, "NOT_STACK")

            fun syncSectionHeaderKeyguardVisibility(headerView: View, hideOnKeyguard: Boolean) {
                keyguardHiddenHeaders[headerView] = hideOnKeyguard
                val contents = getObjectFieldInHierarchy(headerView, "mContents") as? View
                if (hideOnKeyguard) {
                    if (contents != null) {
                        if (contents.visibility != View.INVISIBLE) contents.visibility = View.INVISIBLE
                        if (contents.alpha != 0f) contents.alpha = 0f
                    }
                    if (headerView.alpha != 0f) headerView.alpha = 0f
                } else {
                    if (contents?.visibility == View.INVISIBLE) {
                        contents.visibility = View.VISIBLE
                    }
                    if ((contents?.alpha ?: 1f) < 1f) {
                        contents?.alpha = 1f
                    }
                    if (headerView.alpha < 1f) {
                        headerView.alpha = 1f
                    }
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.ruler.KeyguardNotificationStackedRuler",
                loader
            )?.let { kgRulerClass ->
                val shadeTransField = runCatching {
                    kgRulerClass.getDeclaredField("shadeTransitionControllerEx").apply { isAccessible = true }
                }.getOrNull()
                kgRulerClass.declaredMethods.firstOrNull {
                    it.name == "fixSectionHeaderPosition" && it.parameterCount == 3
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-kg-hide-section-header", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker res
                        val self = chain.thisObject
                        val dragAmount = runCatching {
                            val ctrl = if (self != null) shadeTransField?.get(self) else null
                            val m = if (ctrl != null) cachedPublicMethod(ctrl.javaClass, "getNotificationDragAmount", 0) else null
                            (m?.invoke(ctrl) as? Number)?.toFloat() ?: 0f
                        }.getOrDefault(0f)
                        val list = chain.getArg(1) as? Iterable<*>
                        val hideHdr = latestLsAnimatingToCollapse || (!latestLsAnimatingToExpand && !latestLsCenterActive) || latestLsCenterFraction < 0.60f
                        val hdrFade = if (hideHdr) 0f else ((latestLsCenterFraction - 0.60f) / 0.40f).coerceIn(0f, 1f)
                        list?.forEach { item ->
                            val v = item as? View ?: return@forEach
                            if (cachedSimpleName(v.javaClass).contains("SectionHeader")) {
                                syncSectionHeaderKeyguardVisibility(v, hideHdr)
                                runCatching {
                                    val vs = cachedPublicMethod(v.javaClass, "getViewState", 0)?.invoke(v)
                                    if (hideHdr) {
                                        if (vs != null) setViewStateAlpha(vs, 0f)
                                    } else if (latestLsAnimatingToExpand) {
                                        if (v.alpha != hdrFade) v.alpha = hdrFade
                                        if (vs != null) setViewStateAlpha(vs, hdrFade)
                                    }
                                }
                            }
                        }
                        res
                    })
                }
            }

            listOf(
                "com.oplus.systemui.notification.lockscreen.stack.updater.TopStackUpdater",
                "com.oplus.systemui.notification.lockscreen.stack.updater.SinkingStackUpdater",
            ).forEach { updaterFqcn ->
                val updaterClass = Reflect.findClassIfExists(updaterFqcn, loader) ?: return@forEach
                val isStackedField = runCatching {
                    updaterClass.getDeclaredField("isStacked").apply { isAccessible = true }
                }.getOrNull()
                val setStackTypeMethod = updaterClass.declaredMethods.firstOrNull {
                    it.name == "setStackType" && it.parameterCount == 1
                }
                val overlayField = runCatching {
                    updaterClass.getDeclaredField("overlayInteractor").apply { isAccessible = true }
                }.getOrNull()
                val nsslExtLazyField = runCatching {
                    updaterClass.getDeclaredField("nsslExt").apply { isAccessible = true }
                }.getOrNull()
                val shadeTransField = runCatching {
                    updaterClass.getDeclaredField("shadeTransitionControllerEx").apply { isAccessible = true }
                }.getOrNull()

                updaterClass.declaredMethods.firstOrNull {
                    it.name == "updateToExt" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-flat-updater:${updaterClass.simpleName}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject
                        if (self != null) {
                            runCatching { isStackedField?.setBoolean(self, false) }
                            if (notStackEnum != null) {
                                runCatching { setStackTypeMethod?.invoke(self, notStackEnum) }
                            }
                            runCatching {
                                val overlay = overlayField?.get(self)
                                if (overlay != null) {
                                    cachedPublicMethod(overlay.javaClass, "setOverlayInfo", 2)?.invoke(overlay, null, null)
                                }
                            }
                            runCatching {
                                val lazyObj = nsslExtLazyField?.get(self)
                                val nsslExt = if (lazyObj != null) cachedPublicMethod(lazyObj.javaClass, "get", 0)?.invoke(lazyObj) else null
                                val bottomBorder = (if (nsslExt != null) {
                                    cachedPublicMethod(nsslExt.javaClass, "getStackedBottomBorder", 0)?.invoke(nsslExt) as? Number
                                } else null)?.toFloat() ?: 0f

                                val shadeCtrl = shadeTransField?.get(self)
                                val dragAmount = (if (shadeCtrl != null) {
                                    cachedPublicMethod(shadeCtrl.javaClass, "getNotificationDragAmount", 0)?.invoke(shadeCtrl) as? Number
                                } else null)?.toFloat() ?: 0f
                                if (bottomBorder > 100f) {
                                    latestKeyguardBottomBorder = bottomBorder
                                }
                                latestKeyguardDragAmount = dragAmount

                                val list = chain.getArg(0) as? Iterable<*>
                                val activeKeyguardClip = latestLsAnimatingToCollapse || (!latestLsAnimatingToExpand && !latestLsCenterActive)
                                if (list != null && bottomBorder > 100f && activeKeyguardClip) {
                                    var visibleCardCount = 0
                                    var rowBottomLimit = bottomBorder
                                    for (item in list) {
                                        val view = item as? View ?: continue
                                        val simple = cachedSimpleName(view.javaClass)
                                        if (simple == "EmptyShadeView") continue
                                        val vs = cachedPublicMethod(view.javaClass, "getViewState", 0)?.invoke(view)
                                            ?: continue
                                        if (simple.contains("SectionHeader")) {
                                            syncSectionHeaderKeyguardVisibility(view, true)
                                            setViewStateAlpha(vs, 0f)
                                            continue
                                        }
                                        if (!isExpandableRowFast(view)) continue
                                        val hiddenField = findFieldInHierarchy(vs.javaClass, "hidden")
                                        if (hiddenField?.getBoolean(vs) == true) continue
                                        if (visibleCardCount++ == 0) {
                                            rowBottomLimit = keyguardRowBottomLimit(bottomBorder, view.resources.displayMetrics.density)
                                            continue
                                        }
                                        val yTrans = (cachedPublicMethod(vs.javaClass, "getYTranslation", 0)
                                            ?.invoke(vs) as? Number)?.toFloat() ?: 0f
                                        val h = (findFieldInHierarchy(vs.javaClass, "height")?.getInt(vs) ?: view.height).toFloat()
                                        if (yTrans + h > rowBottomLimit) {
                                            // This is only a target state. Live clipping releases the blur once hidden.
                                            hiddenField?.setBoolean(vs, true)
                                            setViewStateAlpha(vs, 0f)
                                        }
                                    }
                                }
                            }
                        }
                        null
                    })
                }
            }

            HookLog.i(TAG, "Installed ColorOS 17 flat full-width Lockscreen & Shade stack with clean UDFPS boundary")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 stacking suppression hook skipped", it)
        }
    }

    /**
     * Prevents flat Lockscreen notification cards from overlapping the white optical UDFPS circle
     * by disabling ColorOS's `isNeedNotificationOverlayFingerPrint()` bypass. ColorOS's own
     * `getUdfpsIconPadding()` already includes `keyguard_notification_margin_bottom_with_udfps` when
     * `isNeedNotificationOverlayFingerPrint == false` — we intentionally do NOT add extra bottom
     * padding in `getKeyguardNotificationBottomPadding` and NEVER touch `stackScrollerPadding` or
     * `getMaxVerticalSpaceForLockScreenNotification` (`Pixel AOD` zero-conflict contract).
     */
    private fun installLockscreenUdfpsCutoffFix(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.oplus.systemui.biometrics.OplusBiometricAuthController",
                "com.oplus.systemui.biometrics.OplusBiometricAuthControllerImpl",
                "com.oplus.systemui.keyguard.biometrics.OplusBiometricAuthController",
                "com.oplus.systemui.keyguard.biometrics.OplusBiometricAuthControllerImpl",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                    it.name == "isNeedNotificationOverlayFingerPrint" &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }?.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-udfps-no-overlay:${method.declaringClass.simpleName}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            false
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 Lockscreen UDFPS overlay suppression (zero-conflict)")
        }.onFailure {
            HookLog.w(TAG, "Lockscreen UDFPS cutoff hook skipped", it)
        }
    }

    private fun declaredFieldsMap(cls: Class<*>): Map<String, Field> {
        declaredFieldsMapCache[cls]?.let { return it }
        val built = runCatching {
            val fs = cls.declaredFields
            if (fs.isEmpty()) {
                emptyMap()
            } else {
                val m = HashMap<String, Field>(fs.size * 2)
                for (f in fs) {
                    f.isAccessible = true
                    m[f.name] = f
                }
                m
            }
        }.getOrDefault(emptyMap())
        declaredFieldsMapCache.putIfAbsent(cls, built)
        return declaredFieldsMapCache[cls] ?: built
    }

    private fun findFieldInHierarchy(startClass: Class<*>?, fieldName: String): Field? {
        if (startClass == null) return null
        val classBucket = hierarchyFieldCache[startClass]
            ?: hierarchyFieldCache.computeIfAbsent(startClass) { ConcurrentHashMap(12) }
        val existing = classBucket[fieldName]
        if (existing != null) return if (existing === NO_FIELD_SENTINEL) null else existing
        var cur: Class<*>? = startClass
        while (cur != null && cur != Any::class.java) {
            val f = declaredFieldsMap(cur)[fieldName]
            if (f != null) {
                classBucket[fieldName] = f
                return f
            }
            cur = cur.superclass
        }
        classBucket[fieldName] = NO_FIELD_SENTINEL
        return null
    }

    private class ViewStateAlphaHandles(
        val setAlpha2: Method?,
        val setAlpha1: Method?,
        val getAlpha: Method?,
        val alphaField: Field?,
    )

    private val viewStateAlphaHandlesCache = ConcurrentHashMap<Class<*>, ViewStateAlphaHandles>()

    private fun resolveViewStateAlphaHandles(cls: Class<*>): ViewStateAlphaHandles {
        return viewStateAlphaHandlesCache[cls] ?: run {
            val m2 = cachedPublicMethod(cls, "setAlpha", 2)
                ?.takeIf { it.parameterTypes[0] == Float::class.javaPrimitiveType }
            val m1 = if (m2 == null) {
                cachedPublicMethod(cls, "setAlpha", 1)
                    ?.takeIf { it.parameterTypes[0] == Float::class.javaPrimitiveType }
            } else null
            val getter = cachedPublicMethod(cls, "getAlpha", 0)
            val field = findFieldInHierarchy(cls, "mAlpha") ?: findFieldInHierarchy(cls, "alpha")
            ViewStateAlphaHandles(m2, m1, getter, field).also { viewStateAlphaHandlesCache[cls] = it }
        }
    }

    private fun setViewStateAlpha(viewState: Any, alpha: Float) {
        runCatching {
            val h = resolveViewStateAlphaHandles(viewState.javaClass)
            when {
                h.setAlpha2 != null -> h.setAlpha2.invoke(viewState, alpha, "ColorOSNative")
                h.setAlpha1 != null -> h.setAlpha1.invoke(viewState, alpha)
                else -> h.alphaField?.setFloat(viewState, alpha)
            }
        }
    }

    private fun getViewStateAlpha(viewState: Any): Float? {
        return runCatching {
            val h = resolveViewStateAlphaHandles(viewState.javaClass)
            if (h.getAlpha != null) {
                (h.getAlpha.invoke(viewState) as? Number)?.toFloat()
            } else {
                h.alphaField?.getFloat(viewState)
            }
        }.getOrNull()
    }

    /**
     * Preserves ColorOS 17 Flashlight Fluid Cloud (`FlashlightSeedlingChecker`) and notification card
     * (`FlashlightNotification`) whenever Fluid Cloud fallback is enabled (or Native Live Update is off).
     * Only when Pure Native Live Update mode explicitly disables Fluid Cloud fallback (`!cosFallback`),
     * `triggerFlashlightSeedling(true, ...)` returns `false` so `FlashlightNotification` falls back to
     * its standard Android notification card (`sendNotification$1(true)`) rather than dropping both.
     */
    private fun installFlashlightNotificationSuppression(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.flashlight.FlashlightSeedlingChecker",
                loader
            )?.declaredMethods?.filter {
                it.name == "triggerFlashlightSeedling"
            }?.forEach { method ->
                val hasArgs = method.parameterCount >= 1
                ModuleRuntime.hookFast("panels:cos17-torch-seedling-routing:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val turningOn = if (hasArgs) (chain.getArg(0) as? Boolean) == true else false
                    val pureNativeNoFluidCloud = ModuleRuntime.getBool(PrefKeys.NATIVE_LIVE_UPDATE, false) &&
                        !ModuleRuntime.getBool(PrefKeys.NATIVE_LIVE_UPDATE_COS_FALLBACK, true)
                    if (turningOn && pureNativeNoFluidCloud) false else chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed ColorOS Flashlight Fluid Cloud & notification card routing")
        }.onFailure {
            HookLog.w(TAG, "Flashlight Fluid Cloud routing hook skipped", it)
        }
    }

    /**
     * 1. Styles `NotificationShelf` (`mBackgroundNormal`) with Android 17 M3 surface tint.
     * 2. Stops ColorOS ROM from hiding Lockscreen notifications after unlock/re-lock
     *    (`OplusNotificationDebug.getSkipCheckPostedBeforeLock -> true`) and respects AOSP
     *    `lock_screen_show_silent_notifications` (`OplusKeyguardNotificationVisibilityProviderExImpl`).
     */
    private fun installLockscreenVisibilityAndShelfFix(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.NotificationShelf",
                loader
            )?.let { shelfClass ->
                val customBgField = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.row.NotificationBackgroundView",
                    loader
                )?.let { bgCls ->
                    runCatching { bgCls.getDeclaredField("mBackground").apply { isAccessible = true } }.getOrNull()
                }

                var ambSbStateField: Field? = null
                var ambExpansionChangingField: Field? = null
                var ambQsExpFracField: Field? = null
                var ambScrollYField: Field? = null
                var ambTopPadField: Field? = null
                var ambStackYField: Field? = null
                var ambFieldsResolved = false
                var restingUnlockedTopPad = 0f
                var lastKgShelfCompactW = 0
                var lastKgShelfTargetY = 0f
                val aospStandardInterpolator = android.view.animation.PathInterpolator(0.2f, 0f, 0f, 1f)

                fun ensureAmbientFields(ambient: Any) {
                    if (ambFieldsResolved) return
                    val cls = ambient.javaClass
                    ambSbStateField = findFieldInHierarchy(cls, "mStatusBarState")
                    ambExpansionChangingField = findFieldInHierarchy(cls, "mExpansionChanging")
                    ambQsExpFracField = findFieldInHierarchy(cls, "mQsExpansionFraction")
                    ambScrollYField = findFieldInHierarchy(cls, "mScrollY")
                    ambTopPadField = findFieldInHierarchy(cls, "mTopPadding")
                    ambStackYField = findFieldInHierarchy(cls, "mStackY")
                    ambFieldsResolved = true
                }

                fun isAmbientOnKeyguard(ambient: Any?): Boolean {
                    if (ambient == null) return false
                    ensureAmbientFields(ambient)
                    val state = runCatching { ambSbStateField?.getInt(ambient) }.getOrNull()
                    if (state != null) {
                        if (state == 2 && latestLsAnimatingToCollapse) return true
                        if (state == 1 && latestLsAnimatingToExpand) return false
                        return state == 1
                    }
                    return runCatching {
                        cachedPublicMethod(ambient.javaClass, "isOnKeyguard", 0)?.invoke(ambient) as? Boolean
                    }.getOrNull() ?: false
                }

                fun isShelfOnKeyguard(shelf: View?, ambient: Any? = null): Boolean {
                    val amb = ambient ?: (if (shelf != null) getObjectFieldInHierarchy(shelf, "mAmbientState") else null)
                    if (amb != null) return isAmbientOnKeyguard(amb)
                    return shelf != null && AospPanelsBridge.isRowOnKeyguard(shelf)
                }

                class PackedShelfPlan(
                    views: List<View>,
                    dot: View,
                    val padH: Int,
                    val iconSize: Int,
                    val iconGap: Int,
                    val dotSize: Int,
                    val shelfH: Int,
                ) {
                    val viewRefs: List<WeakReference<View>> = views.map { WeakReference(it) }
                    val dotViewRef: WeakReference<View> = WeakReference(dot)
                }

                val restoredShelfIcons = Collections.synchronizedMap(WeakHashMap<Any, WeakReference<ImageView>>())
                val packedShelfCloneIcons = Collections.synchronizedMap(WeakHashMap<View, ImageView>())
                val normalizedMonoIconCache = ConcurrentHashMap<String, android.graphics.Bitmap>()

                fun buildRowIconCacheKey(sbn: android.service.notification.StatusBarNotification?): String? {
                    if (sbn == null) return null
                    val ic = sbn.notification?.smallIcon ?: return null
                    val type = runCatching { ic.type }.getOrDefault(0)
                    return when (type) {
                        android.graphics.drawable.Icon.TYPE_RESOURCE -> {
                            val resPkg = runCatching { ic.resPackage }.getOrNull().orEmpty().ifEmpty { sbn.packageName }
                            val resId = runCatching { ic.resId }.getOrDefault(0)
                            if (resId != 0) "$resPkg:$resId" else null
                        }
                        else -> null
                    }
                }

                fun normalizeShelfMonochromeDrawable(
                    raw: Drawable,
                    hostContext: Context,
                    cacheKey: String? = null,
                ): Drawable {
                    if (!cacheKey.isNullOrEmpty()) {
                        normalizedMonoIconCache[cacheKey]?.let { cachedBmp ->
                            if (!cachedBmp.isRecycled) {
                                return android.graphics.drawable.BitmapDrawable(hostContext.resources, cachedBmp)
                            }
                        }
                    }
                    return runCatching {
                        val sz = 64
                        val probe = (raw.constantState?.newDrawable(hostContext.resources)?.mutate())
                            ?: (raw.constantState?.newDrawable()?.mutate())
                            ?: raw
                        val bmp = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
                        val c = Canvas(bmp)
                        probe.setBounds(0, 0, sz, sz)
                        probe.draw(c)
                        val pixels = IntArray(sz * sz)
                        bmp.getPixels(pixels, 0, sz, 0, 0, sz, sz)
                        var opaqueCount = 0
                        var minLuma = 255
                        var maxLuma = 0
                        var maxSat = 0
                        var minX = sz
                        var minY = sz
                        var maxX = -1
                        var maxY = -1
                        for (y in 0 until sz) {
                            val rowOff = y * sz
                            for (x in 0 until sz) {
                                val p = pixels[rowOff + x]
                                val a = p ushr 24
                                if (a >= 180) {
                                    opaqueCount++
                                    if (x < minX) minX = x
                                    if (x > maxX) maxX = x
                                    if (y < minY) minY = y
                                    if (y > maxY) maxY = y
                                    if (a >= 210) {
                                        val r = (p shr 16) and 0xFF
                                        val g = (p shr 8) and 0xFF
                                        val b = p and 0xFF
                                        val luma = (r * 77 + g * 150 + b * 29) shr 8
                                        if (luma < minLuma) minLuma = luma
                                        if (luma > maxLuma) maxLuma = luma
                                        val hi = maxOf(r, maxOf(g, b))
                                        val lo = minOf(r, minOf(g, b))
                                        val sat = hi - lo
                                        if (sat > maxSat) maxSat = sat
                                    }
                                }
                            }
                        }
                        if (opaqueCount < (sz * sz * 46) / 100 || ((maxLuma - minLuma) <= 36 && maxSat <= 36) || maxX <= minX || maxY <= minY) {
                            // Normalize over-full-bleed transparent monochrome icons (e.g. edge-to-edge 24dp glyphs
                            // lacking AOSP's 2dp safe margin) down to AOSP's 20/24 (~83.3%) live-glyph proportion.
                            if (opaqueCount < (sz * sz * 46) / 100 && maxSat <= 36) {
                                var tx0 = sz
                                var ty0 = sz
                                var tx1 = -1
                                var ty1 = -1
                                for (y in 0 until sz) {
                                    val rowOff = y * sz
                                    for (x in 0 until sz) {
                                        if ((pixels[rowOff + x] ushr 24) >= 48) {
                                            if (x < tx0) tx0 = x
                                            if (x > tx1) tx1 = x
                                            if (y < ty0) ty0 = y
                                            if (y > ty1) ty1 = y
                                        }
                                    }
                                }
                                val tw = (tx1 - tx0 + 1)
                                val th = (ty1 - ty0 + 1)
                                val tMax = maxOf(tw, th)
                                if (tx1 >= tx0 && ty1 >= ty0 && tMax > (sz * 86) / 100) {
                                    val targetSpan = sz * 0.83f
                                    val dstW = targetSpan * tw / tMax
                                    val dstH = targetSpan * th / tMax
                                    val dstLeft = (sz - dstW) * 0.5f
                                    val dstTop = (sz - dstH) * 0.5f
                                    val scaled = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
                                    val sc = Canvas(scaled)
                                    val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
                                    sc.drawBitmap(
                                        bmp,
                                        Rect(tx0, ty0, tx1 + 1, ty1 + 1),
                                        RectF(dstLeft, dstTop, dstLeft + dstW, dstTop + dstH),
                                        paint
                                    )
                                    bmp.recycle()
                                    if (!cacheKey.isNullOrEmpty()) {
                                        if (normalizedMonoIconCache.size > 128) normalizedMonoIconCache.clear()
                                        normalizedMonoIconCache[cacheKey] = scaled
                                    }
                                    return@runCatching android.graphics.drawable.BitmapDrawable(hostContext.resources, scaled)
                                }
                            }
                            bmp.recycle()
                            return@runCatching raw
                        }
                        val bw = (maxX - minX + 1).coerceAtLeast(1)
                        val bh = (maxY - minY + 1).coerceAtLeast(1)
                        val innerX0 = minX + (bw * 22) / 100
                        val innerX1 = maxX - (bw * 22) / 100
                        val innerY0 = minY + (bh * 22) / 100
                        val innerY1 = maxY - (bh * 22) / 100
                        val ringR = ArrayList<Int>(512)
                        val ringG = ArrayList<Int>(512)
                        val ringB = ArrayList<Int>(512)
                        for (y in minY..maxY) {
                            val rowOff = y * sz
                            for (x in minX..maxX) {
                                if (x in innerX0..innerX1 && y in innerY0..innerY1) continue
                                val p = pixels[rowOff + x]
                                if ((p ushr 24) >= 215) {
                                    ringR.add((p shr 16) and 0xFF)
                                    ringG.add((p shr 8) and 0xFF)
                                    ringB.add(p and 0xFF)
                                }
                            }
                        }
                        if (ringR.size < 24) {
                            bmp.recycle()
                            return@runCatching raw
                        }
                        ringR.sort()
                        ringG.sort()
                        ringB.sort()
                        val midIdx = ringR.size / 2
                        val bgR = ringR[midIdx]
                        val bgG = ringG[midIdx]
                        val bgB = ringB[midIdx]

                        val dists = FloatArray(sz * sz)
                        val innerDists = ArrayList<Float>(1024)
                        for (y in 0 until sz) {
                            val rowOff = y * sz
                            for (x in 0 until sz) {
                                val p = pixels[rowOff + x]
                                val a = p ushr 24
                                if (a <= 16) continue
                                val dr = ((p shr 16) and 0xFF) - bgR
                                val dg = ((p shr 8) and 0xFF) - bgG
                                val db = (p and 0xFF) - bgB
                                val d = kotlin.math.sqrt((dr * dr + dg * dg + db * db).toFloat())
                                dists[rowOff + x] = d
                                if (a >= 180 && x in innerX0..innerX1 && y in innerY0..innerY1) {
                                    innerDists.add(d)
                                }
                            }
                        }
                        if (innerDists.isEmpty()) {
                            bmp.recycle()
                            return@runCatching raw
                        }
                        innerDists.sort()
                        val p95 = innerDists[((innerDists.size - 1) * 95) / 100]
                        if (p95 < 52f) {
                            bmp.recycle()
                            return@runCatching raw
                        }
                        val low = (p95 * 0.24f).coerceIn(26f, 68f)
                        val high = (p95 * 0.70f).coerceAtLeast(low + 26f)
                        val outPixels = IntArray(sz * sz)
                        var gx0 = sz
                        var gy0 = sz
                        var gx1 = -1
                        var gy1 = -1
                        var fgCount = 0
                        for (y in 0 until sz) {
                            val rowOff = y * sz
                            for (x in 0 until sz) {
                                val origA = pixels[rowOff + x] ushr 24
                                if (origA <= 16) continue
                                val strength = ((dists[rowOff + x] - low) / (high - low)).coerceIn(0f, 1f)
                                val outA = (strength * origA).roundToInt().coerceIn(0, 255)
                                if (outA >= 24) {
                                    outPixels[rowOff + x] = (outA shl 24) or 0x00FFFFFF
                                    if (outA >= 64) {
                                        fgCount++
                                        if (x < gx0) gx0 = x
                                        if (x > gx1) gx1 = x
                                        if (y < gy0) gy0 = y
                                        if (y > gy1) gy1 = y
                                    }
                                }
                            }
                        }
                        bmp.recycle()
                        if (fgCount < 20 || fgCount > (opaqueCount * 82) / 100 || gx1 < gx0 || gy1 < gy0) {
                            return@runCatching raw
                        }
                        val rawMask = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
                        rawMask.setPixels(outPixels, 0, sz, 0, 0, sz, sz)
                        val gw = (gx1 - gx0 + 1).coerceAtLeast(1)
                        val gh = (gy1 - gy0 + 1).coerceAtLeast(1)
                        val gMax = maxOf(gw, gh)
                        val finalBmp = if (gMax in 10..48) {
                            val targetSpan = (sz * 0.80f).coerceAtMost(gMax * 1.45f)
                            val dstW = targetSpan * gw / gMax
                            val dstH = targetSpan * gh / gMax
                            val dstLeft = (sz - dstW) * 0.5f
                            val dstTop = (sz - dstH) * 0.5f
                            val scaled = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
                            val sc = Canvas(scaled)
                            val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
                            sc.drawBitmap(
                                rawMask,
                                Rect(gx0, gy0, gx1 + 1, gy1 + 1),
                                RectF(dstLeft, dstTop, dstLeft + dstW, dstTop + dstH),
                                paint
                            )
                            rawMask.recycle()
                            scaled
                        } else {
                            rawMask
                        }
                        if (!cacheKey.isNullOrEmpty()) {
                            if (normalizedMonoIconCache.size > 128) normalizedMonoIconCache.clear()
                            normalizedMonoIconCache[cacheKey] = finalBmp
                        }
                        android.graphics.drawable.BitmapDrawable(hostContext.resources, finalBmp)
                    }.getOrDefault(raw)
                }
                val shelfPackedPlans = Collections.synchronizedMap(WeakHashMap<ViewGroup, PackedShelfPlan>())
                val shelfOverflowDots = Collections.synchronizedMap(WeakHashMap<ViewGroup, WeakReference<View>>())
                var latestNotifIconMgrRef: WeakReference<Any>? = null
                var latestIconBuilderField: Field? = null
                var latestGetDescriptorsMethod: Method? = null
                var latestSetIcon3Method: Method? = null
                var latestLsShadeTransitionRef: WeakReference<Any>? = null
                var goToLockedShade2Method: Method? = null
                var goToLockedShade1Method: Method? = null

                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.LockscreenShadeTransitionController",
                    loader
                )?.let { lstcClass ->
                    goToLockedShade2Method = lstcClass.methods.firstOrNull {
                        it.name == "goToLockedShade" && it.parameterCount == 2
                    }
                    goToLockedShade1Method = lstcClass.methods.firstOrNull {
                        it.name == "goToLockedShade" && it.parameterCount == 1
                    }
                    lstcClass.declaredConstructors.forEachIndexed { idx, ctor ->
                        ModuleRuntime.hookFast("panels:cos17-lstc-ctor:$idx", ctor, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            chain.thisObject?.let { if (latestLsShadeTransitionRef?.get() !== it) latestLsShadeTransitionRef = WeakReference(it) }
                            res
                        })
                    }
                }

                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.icon.IconPack",
                    loader
                )?.let { iconPackClass ->
                    iconPackClass.declaredMethods.firstOrNull {
                        it.name == "getShelfIcon" && it.parameterCount == 0
                    }?.let { m ->
                        ModuleRuntime.hookFast("panels:cos17-iconpack-shelf-icon", m, XposedInterface.Hooker { chain ->
                            val orig = chain.proceed()
                            if (orig != null || !AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker orig
                            val pack = chain.thisObject ?: return@Hooker null
                            restoredShelfIcons[pack]?.get()
                        })
                    }
                }

                // Restore shelfIcon creation stripped by ColorOS 17 in IconManager.createIcons(NotificationEntry)
                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.icon.IconManager",
                    loader
                )?.let { notifIconMgrClass ->
                    val iconBuilderField = runCatching {
                        notifIconMgrClass.getDeclaredField("iconBuilder").apply { isAccessible = true }
                    }.getOrNull()
                    val notifCollectionField = runCatching {
                        notifIconMgrClass.getDeclaredField("notifCollection").apply { isAccessible = true }
                    }.getOrNull()
                    val launcherAppsField = runCatching {
                        notifIconMgrClass.getDeclaredField("launcherApps").apply { isAccessible = true }
                    }.getOrNull()
                    val shadeContextField = runCatching {
                        notifIconMgrClass.getDeclaredField("shadeContext").apply { isAccessible = true }
                    }.getOrNull()
                    val getDescriptorsMethod = notifIconMgrClass.declaredMethods.firstOrNull {
                        it.name == "getIconDescriptors" && it.parameterCount == 1 && !Modifier.isStatic(it.modifiers)
                    }?.apply { isAccessible = true }
                    val setIcon3Method = notifIconMgrClass.declaredMethods.firstOrNull {
                        it.name == "setIcon" && it.parameterCount == 3
                    }?.apply { isAccessible = true }
                    latestIconBuilderField = iconBuilderField
                    latestGetDescriptorsMethod = getDescriptorsMethod
                    latestSetIcon3Method = setIcon3Method
                    val toSbIconMethod = notifIconMgrClass.declaredMethods.firstOrNull {
                        it.name == "toStatusBarIcon" && it.parameterCount == 3
                    }?.apply { isAccessible = true }
                    val notifSmallIconField = findFieldInHierarchy(android.app.Notification::class.java, "mSmallIcon")
                    val sbIconTypeClass = Reflect.findClassIfExists("com.android.internal.statusbar.StatusBarIcon\$Type", loader)
                    val typePeopleAvatar = enumConst(sbIconTypeClass, "PeopleAvatar")
                    val typeNotifSmallIcon = enumConst(sbIconTypeClass, "NotifSmallIcon")

                    fun scanGeminiSiblingsIfNeeded(mgr: Any, targetSbn: android.service.notification.StatusBarNotification) {
                        val ctx = (runCatching { shadeContextField?.get(mgr) as? Context }.getOrNull())
                            ?: AospPanelsBridge.hostApplicationContext()
                        val la = runCatching { launcherAppsField?.get(mgr) as? android.content.pm.LauncherApps }.getOrNull()
                        val coll = runCatching { notifCollectionField?.get(mgr) }.getOrNull()
                        val all = runCatching {
                            cachedPublicMethod(coll?.javaClass ?: return@runCatching null, "getAllNotifs", 0)?.invoke(coll) as? Collection<*>
                        }.getOrNull()
                        all?.forEach { item ->
                            if (item == null) return@forEach
                            val itemSbn = runCatching {
                                cachedPublicMethod(item.javaClass, "getSbn", 0)?.invoke(item) as? android.service.notification.StatusBarNotification
                            }.getOrNull() ?: return@forEach
                            if (itemSbn.packageName == "com.google.android.googlequicksearchbox") {
                                if (isGeminiNotifDirect(itemSbn)) {
                                    harvestGeminiIconsFromSbn(ctx, itemSbn, la)
                                }
                            }
                        }
                        harvestGeminiIconsFromSbn(ctx, targetSbn, la)
                    }

                    // Normalize Gemini group summary & child status-bar / shelf icons so Google 'G' (0x7f080ebc)
                    // NEVER appears in the status bar or NotificationShelf!
                    notifIconMgrClass.declaredMethods.firstOrNull {
                        it.name == "getIconDescriptor" && it.parameterCount == 2 &&
                            it.parameterTypes[1] == Boolean::class.javaPrimitiveType
                    }?.let { descMethod ->
                        ModuleRuntime.hookFast("panels:cos17-gemini-icon-descriptor", descMethod, XposedInterface.Hooker { chain ->
                            val mgr = chain.thisObject ?: return@Hooker chain.proceed()
                            val entry = chain.getArg(0) ?: return@Hooker chain.proceed()
                            val redact = (chain.getArg(1) as? Boolean) ?: false
                            val sbn = runCatching {
                                cachedPublicMethod(entry.javaClass, "getSbn", 0)?.invoke(entry) as? android.service.notification.StatusBarNotification
                            }.getOrNull()
                            if (sbn != null && sbn.packageName == "com.google.android.googlequicksearchbox") {
                                if (!isGeminiNotifDirect(sbn)) {
                                    scanGeminiSiblingsIfNeeded(mgr, sbn)
                                }
                                if (isGeminiNotifDirect(sbn)) {
                                    if (cachedGeminiMonoSmallIcon == null || cachedGeminiColoredDataIcon == null) {
                                        scanGeminiSiblingsIfNeeded(mgr, sbn)
                                    } else {
                                        val ctx = (runCatching { shadeContextField?.get(mgr) as? Context }.getOrNull())
                                            ?: AospPanelsBridge.hostApplicationContext()
                                        val la = runCatching { launcherAppsField?.get(mgr) as? android.content.pm.LauncherApps }.getOrNull()
                                        harvestGeminiIconsFromSbn(ctx, sbn, la)
                                    }
                                    val notif = sbn.notification
                                    notif?.extras?.putCharSequence("android.substName", "Gemini")
                                    val iconsPack = runCatching { cachedPublicMethod(entry.javaClass, "getIcons", 0)?.invoke(entry) }.getOrNull()
                                    val monoIcon = getOrCreateGeminiSparkleMonoIcon()
                                    val useAospMono = ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFY_ICON, false)
                                    if (!redact && !useAospMono) {
                                        // Use Icon.TYPE_DATA for status-bar rainbow icon so PixelAodHook (which filters for TYPE_BITMAP)
                                        // never overwrites ExternalStatusBarIconCache[sbn.key] with the multi-color bitmap.
                                        val colorDataIcon = cachedGeminiColoredDataIcon
                                        if (colorDataIcon != null && toSbIconMethod != null && typePeopleAvatar != null) {
                                            val built = runCatching { toSbIconMethod.invoke(mgr, colorDataIcon, entry, typePeopleAvatar) }.getOrNull()
                                            if (built != null) {
                                                if (iconsPack != null) {
                                                    runCatching {
                                                        cachedPublicMethod(iconsPack.javaClass, "setPeopleAvatarDescriptor", 1)?.invoke(iconsPack, built)
                                                    }
                                                }
                                                return@Hooker built
                                            }
                                        }
                                    }
                                    if (monoIcon != null && toSbIconMethod != null && typeNotifSmallIcon != null) {
                                        val builtMono = runCatching { toSbIconMethod.invoke(mgr, monoIcon, entry, typeNotifSmallIcon) }.getOrNull()
                                        if (builtMono != null) {
                                            if (iconsPack != null) {
                                                runCatching {
                                                    cachedPublicMethod(iconsPack.javaClass, "setSmallIconDescriptor", 1)?.invoke(iconsPack, builtMono)
                                                    if (useAospMono) {
                                                        cachedPublicMethod(iconsPack.javaClass, "setPeopleAvatarDescriptor", 1)?.invoke(iconsPack, *NULL_ONE_ARG)
                                                    }
                                                }
                                            }
                                            return@Hooker builtMono
                                        }
                                    }
                                }
                            }
                            chain.proceed()
                        })
                    }

                    val lastAppliedShelfDesc = Collections.synchronizedMap(WeakHashMap<Any, Any>())
                    notifIconMgrClass.declaredMethods.filter {
                        (it.name == "createIcons" || it.name == "updateIcons") && it.parameterCount >= 1
                    }.forEach { method ->
                        ModuleRuntime.hookFast("panels:cos17-restore-shelf-icon:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker res
                            val mgr = chain.thisObject ?: return@Hooker res
                            if (latestNotifIconMgrRef?.get() !== mgr) latestNotifIconMgrRef = WeakReference(mgr)
                            val entry = chain.getArg(0) ?: return@Hooker res
                            val sbn = runCatching {
                                cachedPublicMethod(entry.javaClass, "getSbn", 0)?.invoke(entry) as? android.service.notification.StatusBarNotification
                            }.getOrNull()
                            if (sbn != null && sbn.packageName == "com.google.android.googlequicksearchbox" && !isGeminiNotifDirect(sbn)) {
                                runCatching { scanGeminiSiblingsIfNeeded(mgr, sbn) }
                            }
                            val isGemini = isGeminiNotifDirect(sbn)
                            runCatching {
                                val icons = cachedPublicMethod(entry.javaClass, "getIcons", 0)?.invoke(entry) ?: return@runCatching
                                val avail = (cachedPublicMethod(icons.javaClass, "getAreIconsAvailable", 0)?.invoke(icons) as? Boolean) ?: false
                                val existingShelf = (cachedPublicMethod(icons.javaClass, "getShelfIcon", 0)?.invoke(icons) as? ImageView)
                                    ?: restoredShelfIcons[icons]?.get()
                                val sbIcon = cachedPublicMethod(icons.javaClass, "getStatusBarIcon", 0)?.invoke(icons)
                                if (!avail || sbIcon == null) return@runCatching
                                val geminiMonoDesc = if (isGemini && toSbIconMethod != null && typeNotifSmallIcon != null) {
                                    runCatching { toSbIconMethod.invoke(mgr, getOrCreateGeminiSparkleMonoIcon(), entry, typeNotifSmallIcon) }.getOrNull()
                                } else null
                                if (geminiMonoDesc != null) {
                                    runCatching {
                                        val aodIconView = cachedPublicMethod(icons.javaClass, "getAodIcon", 0)?.invoke(icons) as? ImageView
                                        if (aodIconView != null) {
                                            setIcon3Method?.invoke(mgr, entry, geminiMonoDesc, aodIconView)
                                        }
                                        cachedPublicMethod(icons.javaClass, "setAodIconDescriptor", 1)?.invoke(icons, geminiMonoDesc)
                                    }
                                }
                                // Prefer cached IconPack.getSmallIconDescriptor() (O(1), zero Resource lookup)
                                // instead of re-invoking getIconDescriptors(entry) which duplicates ResStringPool lookups on every updateIcons!
                                val desc2 = geminiMonoDesc
                                    ?: cachedPublicMethod(icons.javaClass, "getSmallIconDescriptor", 0)?.invoke(icons)
                                    ?: getDescriptorsMethod?.invoke(mgr, entry)?.let {
                                        cachedPublicMethod(it.javaClass, "component2", 0)?.invoke(it)
                                    }
                                    ?: return@runCatching
                                if (existingShelf != null) {
                                    val prevDesc = lastAppliedShelfDesc[icons]
                                    if (existingShelf.drawable == null || prevDesc != desc2 || isGemini) {
                                        setIcon3Method?.invoke(mgr, entry, desc2, existingShelf)
                                        lastAppliedShelfDesc[icons] = desc2
                                    }
                                    restoredShelfIcons[icons] = WeakReference(existingShelf)
                                    runCatching {
                                        val entryRow = (cachedPublicMethod(entry.javaClass, "getRow", 0)?.invoke(entry) as? View)
                                            ?: (getObjectFieldInHierarchy(entry, "row") as? View)
                                            ?: (getObjectFieldInHierarchy(entry, "mRow") as? View)
                                        val cloneIv = if (entryRow != null) packedShelfCloneIcons[entryRow] else null
                                        if (cloneIv != null && (cloneIv.drawable == null || prevDesc != desc2 || isGemini)) {
                                            val srcDr = existingShelf.drawable
                                            val clonedDr = (srcDr?.constantState?.newDrawable(cloneIv.resources)?.mutate())
                                                ?: (srcDr?.constantState?.newDrawable()?.mutate())
                                            if (clonedDr != null) {
                                                val sbnForKey = if (entryRow != null) runCatching {
                                                    (cachedPublicMethod(entry.javaClass, "getSbn", 0)?.invoke(entry) as? android.service.notification.StatusBarNotification)
                                                }.getOrNull() else null
                                                val normDr = if (isGeminiNotifDirect(sbnForKey)) clonedDr
                                                else normalizeShelfMonochromeDrawable(clonedDr, cloneIv.context, buildRowIconCacheKey(sbnForKey))
                                                cloneIv.setImageDrawable(normDr)
                                                (cloneIv.parent as? ViewGroup)?.let { p ->
                                                    if (shelfPackedPlans.containsKey(p)) {
                                                        val isNightNow = (p.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
                                                        val tintCsl = if (isNightNow) SHELF_TINT_DARK else SHELF_TINT_LIGHT
                                                        if (cloneIv.colorFilter != null) cloneIv.colorFilter = null
                                                        if (cloneIv.imageTintList !== tintCsl) cloneIv.imageTintList = tintCsl
                                                        p.invalidate()
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return@runCatching
                                }
                                val builder = iconBuilderField?.get(mgr) ?: return@runCatching
                                val createView = cachedPublicMethod(builder.javaClass, "createIconView", 1) ?: return@runCatching
                                val shelfIconView = createView.invoke(builder, entry) as? ImageView ?: return@runCatching
                                shelfIconView.scaleType = ImageView.ScaleType.CENTER_INSIDE
                                shelfIconView.visibility = View.VISIBLE
                                setIcon3Method?.invoke(mgr, entry, desc2, shelfIconView)
                                lastAppliedShelfDesc[icons] = desc2
                                restoredShelfIcons[icons] = WeakReference(shelfIconView)
                                runCatching { findFieldInHierarchy(icons.javaClass, "mShelfIcon")?.set(icons, shelfIconView) }
                            }
                            res
                        })
                    }
                }

                val configuredShelfHeights = Collections.synchronizedMap(WeakHashMap<View, Int>())
                var lastNsslRef: WeakReference<ViewGroup>? = null
                val showShelfField = findFieldInHierarchy(shelfClass, "mShowNotificationShelf")
                val enableShelfClipField = findFieldInHierarchy(shelfClass, "mEnableNotificationClipping")
                val shelfPaddingField = findFieldInHierarchy(shelfClass, "mPaddingBetweenElements")
                val shelfCornerAnimField = findFieldInHierarchy(shelfClass, "mCornerAnimationDistance")
                val shelfNormalColorField = findFieldInHierarchy(shelfClass, "mNormalColor")
                val setActualHeightMethod = shelfClass.methods.firstOrNull {
                    it.name == "setActualHeight" && it.parameterCount == 1
                }
                val setActualWidthMethod = shelfClass.methods.firstOrNull {
                    it.name == "setActualWidth" && it.parameterCount == 1
                }
                val getActualHeightMethod = cachedPublicMethod(shelfClass, "getActualHeight", 0)
                val bgNormalField = findFieldInHierarchy(shelfClass, "mBackgroundNormal")
                val shelfIconsField = findFieldInHierarchy(shelfClass, "mShelfIcons")
                val shelfSetHasStableMethod = shelfClass.declaredMethods.firstOrNull {
                    it.name == "setHasItemsInStableShelf" && it.parameterCount == 1
                }?.apply { isAccessible = true }
                val shelfStateClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.NotificationShelf\$ShelfState",
                    loader
                )
                val shelfStateHasStableField = shelfStateClass?.let { findFieldInHierarchy(it, "hasItemsInStableShelf") }
                val shelfStateFirstViewField = shelfStateClass?.let { findFieldInHierarchy(it, "firstViewInShelf") }
                val sbIconViewClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.StatusBarIconView",
                    loader
                )
                val sbIconAppearAmountField = sbIconViewClass?.let { findFieldInHierarchy(it, "mIconAppearAmount") }
                val sbIconAppearAnimField = sbIconViewClass?.let { findFieldInHierarchy(it, "mIconAppearAnimator") }
                val sbIconDotAppearAmountField = sbIconViewClass?.let { findFieldInHierarchy(it, "mDotAppearAmount") }
                val sbIconDotAppearAnimField = sbIconViewClass?.let { findFieldInHierarchy(it, "mDotAppearAnimator") }
                val shelfFadedSliverRows = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
                var continuousClippingTagId = -1

                fun computeUnlockedShelfFade(shadeExp: Float, nssl: View? = lastNsslRef?.get()): Float {
                    val stackAlpha = if (nssl != null) (nssl.alpha * nssl.transitionAlpha).coerceIn(0f, 1f) else 1f
                    if (stackAlpha <= 0.02f) return 0f
                    if (latestLsAnimatingToExpand) {
                        return if (lastKgShelfCompactW > 0) stackAlpha else (((latestLsCenterFraction - 0.25f) / 0.55f).coerceIn(0f, 1f) * stackAlpha)
                    }
                    val eff = when {
                        latestLsCenterActive && !latestLsAnimatingToCollapse -> {
                            if (shadeExp in 0.001f..0.999f) shadeExp else 1f
                        }
                        else -> shadeExp
                    }
                    // Match marble AOSP ShadeInterpolation.getContentAlpha(expansionFraction) 1:1 with notification cards
                    // so NotificationShelf fades in/out together with the stack instead of lagging until 0.88 or vanishing early!
                    val cardAlpha = if (AospPanelsBridge.isSplitShadeActive()) {
                        ((eff - 0.39f) / 0.27f).coerceIn(0f, 1f)
                    } else {
                        ((eff - 0.30f) / 0.58f).coerceIn(0f, 1f)
                    }
                    return (cardAlpha * stackAlpha).coerceIn(0f, 1f)
                }

                fun clearContinuousClippingOnIcon(v: View) {
                    if (continuousClippingTagId == -1) {
                        continuousClippingTagId = runCatching {
                            v.resources.getIdentifier("continuous_clipping_tag", "id", "com.android.systemui")
                        }.getOrDefault(0)
                    }
                    if (continuousClippingTagId != 0) {
                        val listener = v.getTag(continuousClippingTagId) as? android.view.ViewTreeObserver.OnPreDrawListener
                        if (listener != null) {
                            val vto = v.viewTreeObserver
                            if (vto.isAlive) vto.removeOnPreDrawListener(listener)
                            v.setTag(continuousClippingTagId, null)
                        }
                    }
                    if (v.clipBounds != null) {
                        v.clipBounds = null
                    }
                }

                val shelfIconsClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.shelf.NotificationShelfIconContainer",
                    loader
                )
                val shelfIconSizeField = shelfIconsClass?.let { findFieldInHierarchy(it, "mIconSize") }
                val shelfDotDiamField = shelfIconsClass?.let { findFieldInHierarchy(it, "mStaticDotDiameter") }
                val shelfStaticDotRadiusField = shelfIconsClass?.let { findFieldInHierarchy(it, "mStaticDotRadius") }
                val shelfDotPadField = shelfIconsClass?.let { findFieldInHierarchy(it, "mDotPadding") }
                val shelfThemedPrimaryField = shelfIconsClass?.let { findFieldInHierarchy(it, "mThemedTextColorPrimary") }
                val shelfThemedInverseField = shelfIconsClass?.let { findFieldInHierarchy(it, "mThemedTextColorPrimaryInverse") }
                val shelfOverrideColorField = shelfIconsClass?.let { findFieldInHierarchy(it, "mOverrideIconColor") }
                val shelfUseInverseField = shelfIconsClass?.let { findFieldInHierarchy(it, "mUseInverseOverrideIconColor") }

                // Prevent StatusIconContainer.initDimens() on uiMode/config reloads from resetting shelf iconSize back to 0
                if (shelfIconsClass != null) {
                    generateSequence<Class<*>>(shelfIconsClass) { it.superclass }
                        .mapNotNull { cls ->
                            cls.declaredMethods.firstOrNull { it.name == "initDimens" && it.parameterCount == 0 }
                        }
                        .firstOrNull()?.let { initDimensMethod ->
                            ModuleRuntime.hookFast("panels:cos17-shelf-icons-dimens", initDimensMethod, XposedInterface.Hooker { chain ->
                                val res = chain.proceed()
                                val self = chain.thisObject as? View
                                if (self != null && shelfIconsClass.isInstance(self) && AospPanelsBridge.isNotificationCardsEnabled()) {
                                    runCatching {
                                        shelfIconSizeField?.setInt(self, dp(self, 22f))
                                        shelfDotDiamField?.setInt(self, dp(self, 4f))
                                        shelfDotPadField?.setInt(self, dp(self, 3f))
                                    }
                                }
                                res
                            })
                        }
                }

                val expandableViewClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.row.ExpandableView",
                    loader
                )
                val getViewStateMethod = expandableViewClass?.let { cachedPublicMethod(it, "getViewState", 0) }
                val setClipBottomMethod = expandableViewClass?.methods?.firstOrNull {
                    it.name == "setClipBottomAmount" && it.parameterCount == 1 &&
                        it.parameterTypes[0] == Int::class.javaPrimitiveType
                }
                val getClipBottomMethod = expandableViewClass?.let { cachedPublicMethod(it, "getClipBottomAmount", 0) }
                val viewStateClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.stack.ViewState",
                    loader
                )
                val expViewStateClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.stack.ExpandableViewState",
                    loader
                )
                val vsYField = viewStateClass?.let { findFieldInHierarchy(it, "mYTranslation") }
                val vsGoneField = viewStateClass?.let { findFieldInHierarchy(it, "gone") }
                val vsHiddenField = viewStateClass?.let { findFieldInHierarchy(it, "hidden") }
                val vsHeightField = expViewStateClass?.let { findFieldInHierarchy(it, "height") }
                val vsClipBottomField = expViewStateClass?.let { findFieldInHierarchy(it, "clipBottomAmount") }
                val vsInShelfField = expViewStateClass?.let { findFieldInHierarchy(it, "inShelf") }
                val rowInShelfField = expandableViewClass?.let { findFieldInHierarchy(it, "mInShelf") }

                val keyguardShelfCompactWidth = Collections.synchronizedMap(WeakHashMap<View, Int>())
                val unlockedShelfOverflowActive = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
                val unlockedShelfTargetTop = Collections.synchronizedMap(WeakHashMap<View, Float>())
                val unlockedShelfEffectiveTop = Collections.synchronizedMap(WeakHashMap<View, Float>())
                val activePackedShelfIcons = Collections.synchronizedMap(WeakHashMap<View, Int>())
                val lockingShelfIcon = ThreadLocal<Boolean>()
                val sbCurrentSetColorField = sbIconViewClass?.let { findFieldInHierarchy(it, "mCurrentSetColor") }
                val sbSetVisState2Method = sbIconViewClass?.let { cachedPublicMethod(it, "setVisibleState", 2) }
                val sbSetVisState1Method = sbIconViewClass?.let { cachedPublicMethod(it, "setVisibleState", 1) }
                val sbSetShowsConvMethod = sbIconViewClass?.let { cachedPublicMethod(it, "setShowsConversation", 1) }
                val sbSetStaticColorMethod = sbIconViewClass?.let { cachedPublicMethod(it, "setStaticDrawableColor", 1) }
                val sbSetDecorColorMethod = sbIconViewClass?.let { cachedPublicMethod(it, "setDecorColor", 1) }

                fun ensureUnlockedShelfFlags(shelf: View, force: Boolean = false) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    (shelf.parent as? ViewGroup)?.let { parentGroup ->
                        if (lastNsslRef?.get() !== parentGroup) {
                            if (lastNsslRef?.get() !== parentGroup) lastNsslRef = WeakReference(parentGroup)
                        }
                    }
                    val density = shelf.resources.displayMetrics.density
                    val targetH = (48f * density).roundToInt()
                    val targetIconSize = (22f * density).roundToInt()
                    val iconsObj = runCatching { shelfIconsField?.get(shelf) as? View }.getOrNull()
                    if (!force &&
                        configuredShelfHeights[shelf] == targetH &&
                        shelf.layoutParams?.height == targetH &&
                        shelf.height >= targetH
                    ) {
                        val curIconSize = if (iconsObj != null && shelfIconSizeField != null) {
                            runCatching { shelfIconSizeField.getInt(iconsObj) }.getOrDefault(0)
                        } else {
                            targetIconSize
                        }
                        if (curIconSize >= targetIconSize) {
                            return
                        }
                    }
                    val curActual = (runCatching { getActualHeightMethod?.invoke(shelf) as? Number }.getOrNull())?.toInt() ?: 0
                    val curIconSize = if (iconsObj != null && shelfIconSizeField != null) {
                        runCatching { shelfIconSizeField.getInt(iconsObj) }.getOrDefault(0)
                    } else {
                        targetIconSize
                    }
                    if (!force &&
                        configuredShelfHeights[shelf] == targetH &&
                        shelf.layoutParams?.height == targetH &&
                        curActual >= targetH &&
                        curIconSize >= targetIconSize
                    ) {
                        return
                    }
                    runCatching {
                        if (shelf.clipToOutline) shelf.clipToOutline = false
                        showShelfField?.setBoolean(shelf, true)
                        enableShelfClipField?.setBoolean(shelf, true)
                        runCatching { findFieldInHierarchy(shelf.javaClass, "mDisableNotificationShelfOnKeyguard")?.setBoolean(shelf, false) }
                        shelfPaddingField?.setInt(shelf, dp(shelf, 2f))
                        shelfCornerAnimField?.setFloat(shelf, dp(shelf, 48f).toFloat())
                        val isNight = (shelf.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
                        val shelfSurfaceBg = AospPanelsBridge.resolveCardColorForSurface(shelf.context, isShelfOnKeyguard(shelf))
                        shelfNormalColorField?.setInt(shelf, shelfSurfaceBg)
                        shelf.layoutParams?.let { lp ->
                            if (lp.height != targetH) {
                                lp.height = targetH
                                shelf.layoutParams = lp
                            }
                        }
                        if (curActual != targetH) {
                            setActualHeightMethod?.invoke(shelf, targetH)
                        }
                        (bgNormalField?.get(shelf) as? View)?.let { bg ->
                            if (bg.clipToOutline) bg.clipToOutline = false
                            bg.layoutParams?.let { blp ->
                                if (blp.height != targetH) {
                                    blp.height = targetH
                                    bg.layoutParams = blp
                                }
                            }
                        }
                        iconsObj?.let { icons ->
                            icons.layoutParams?.let { ilp ->
                                if (ilp.height != targetH) {
                                    ilp.height = targetH
                                    icons.layoutParams = ilp
                                }
                            }
                            val padH = dp(shelf, 13f)
                            if (icons.paddingLeft != padH || icons.paddingRight != padH) {
                                icons.setPadding(padH, 0, padH, 0)
                            }
                            val shelfIconTint = if (isNight) 0xFFE1E3E3.toInt() else 0xFF191C1C.toInt()
                            shelfThemedPrimaryField?.setInt(icons, shelfIconTint)
                            shelfThemedInverseField?.setInt(icons, shelfIconTint)
                            shelfOverrideColorField?.setBoolean(icons, true)
                            shelfUseInverseField?.setBoolean(icons, false)
                            if (shelfIconSizeField != null) shelfIconSizeField.setInt(icons, targetIconSize)
                            else setNumericFieldInHierarchy(icons, "mIconSize", targetIconSize)
                            if (shelfDotDiamField != null) shelfDotDiamField.setInt(icons, dp(shelf, 4f))
                            else setNumericFieldInHierarchy(icons, "mStaticDotDiameter", dp(shelf, 4f))
                            if (shelfDotPadField != null) shelfDotPadField.setInt(icons, dp(shelf, 3f))
                            else setNumericFieldInHierarchy(icons, "mDotPadding", dp(shelf, 3f))
                        }
                        configuredShelfHeights[shelf] = targetH
                    }
                }

                fun isNsslInSplitShade(nssl: View?, ambient: Any? = null): Boolean {
                    if (AospPanelsBridge.isSplitShadeActive()) return true
                    if (nssl != null && nssl.resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
                        val ambSplit = runCatching {
                            if (ambient != null) {
                                cachedPublicMethod(ambient.javaClass, "getUseSplitShade", 0)?.invoke(ambient) as? Boolean
                            } else null
                        }.getOrNull()
                        if (ambSplit == true) return true
                        val nsslSplit = runCatching {
                            findFieldInHierarchy(nssl.javaClass, "mShouldUseSplitNotificationShade")?.getBoolean(nssl)
                        }.getOrNull()
                        if (nsslSplit == true) return true
                        val rootW = nssl.rootView?.width ?: 0
                        if (rootW > 0 && nssl.width in 1..(rootW * 7 / 10)) return true
                    }
                    return false
                }

                fun isQsCoveringNotificationStack(nssl: View?, ambient: Any? = null): Boolean {
                    if (AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                        AospPanelsBridge.shouldSuppressNotificationStackDraw()
                    ) {
                        return true
                    }
                    if (isNsslInSplitShade(nssl, ambient)) return false
                    return AospPanelsBridge.currentQsExpansionFraction() > 0.15f
                }

                fun resolveUnlockedStackBottomMargin(
                    nssl: View?,
                    ambient: Any?,
                    baseMargin: Int,
                    density: Float,
                ): Int {
                    val minGutter = (16f * density).roundToInt()
                    if (nssl == null) return maxOf(baseMargin, minGutter)
                    if (isNsslInSplitShade(nssl, ambient)) return minGutter
                    val screenH = nssl.resources.displayMetrics.heightPixels
                    val nsslBottomInRoot = nssl.top + nssl.height
                    return if (nssl.height > 200 && screenH > 0 && (screenH - nsslBottomInRoot) >= (24f * density).roundToInt()) {
                        0
                    } else {
                        maxOf(baseMargin, minGutter)
                    }
                }

                fun resolveUnlockedAbsStackEnd(
                    nssl: ViewGroup?,
                    ambient: Any?,
                    fallbackRelEnd: Float = 0f,
                    fallbackNsslH: Int = 0,
                    fallbackDensity: Float = 3f,
                ): Float {
                    val topPad = runCatching {
                        if (ambient != null) {
                            ensureAmbientFields(ambient)
                            (ambTopPadField?.get(ambient) as? Number)?.toFloat()
                        } else null
                    }.getOrNull() ?: 0f
                    val relStackEnd = runCatching {
                        if (ambient != null) {
                            (cachedPublicMethod(ambient.javaClass, "getStackEndHeight", 0)?.invoke(ambient) as? Number)?.toFloat()
                        } else null
                    }.getOrNull() ?: fallbackRelEnd
                    val density = nssl?.resources?.displayMetrics?.density ?: fallbackDensity
                    val nsslH = (nssl?.height?.takeIf { it > 200 } ?: fallbackNsslH).toFloat()
                    val fromRel = if (relStackEnd > 100f) topPad + relStackEnd else 0f
                    return when {
                        nsslH > 200f -> nsslH
                        fromRel > 200f -> fromRel
                        else -> (fallbackNsslH - 48f * density).coerceAtLeast(200f)
                    }
                }

                fun resolveUnlockedBaseTopPad(
                    nssl: ViewGroup?,
                    ambient: Any?,
                    liveTopPad: Float,
                    density: Float,
                ): Float {
                    if (isNsslInSplitShade(nssl, ambient)) {
                        return liveTopPad.coerceAtLeast(0f)
                    }
                    if (AospPanelsBridge.currentShadeExpansionFraction() >= 0.99f &&
                        AospPanelsBridge.currentQsExpansionFraction() <= 0.02f &&
                        liveTopPad > 80f * density
                    ) {
                        restingUnlockedTopPad = liveTopPad
                    }
                    return when {
                        restingUnlockedTopPad > 80f * density -> restingUnlockedTopPad
                        liveTopPad > 80f * density -> liveTopPad
                        else -> 210f * density
                    }
                }

                var overflowRowDismissedField: Field? = null
                var overflowRowRemovedField: Field? = null
                var overflowRowIntrinsicHeightMethod: Method? = null
                var overflowRowClass: Class<*>? = null

                var lastOverflowCheckMs = 0L
                var lastOverflowNssl: ViewGroup? = null
                var lastOverflowStackEnd = Float.NaN
                var lastOverflowMargin = Int.MIN_VALUE
                var lastOverflowScrollY = Int.MIN_VALUE
                var lastOverflowChildCount = -1
                var lastOverflowResult = false

                fun doesUnlockedStackOverflow(
                    nssl: ViewGroup?,
                    ambient: Any?,
                    stackEnd: Float,
                    margin: Int,
                    tol: Float,
                ): Boolean {
                    if (nssl == null || AospPanelsBridge.isFullQsOrEditorCoveringNotifications()) return false
                    if (ambient != null) {
                        ensureAmbientFields(ambient)
                    }
                    val scrollY = runCatching {
                        (if (ambient != null) ambScrollYField?.getInt(ambient) else null)
                            ?: (cachedPublicMethod(nssl.javaClass, "getOwnScrollY", 0)?.invoke(nssl) as? Number)?.toInt()
                            ?: nssl.scrollY
                    }.getOrDefault(0).coerceAtLeast(0)
                    val nowMs = SystemClock.uptimeMillis()
                    val childCount = nssl.childCount
                    if (nowMs - lastOverflowCheckMs < 12L &&
                        lastOverflowNssl === nssl &&
                        lastOverflowStackEnd == stackEnd &&
                        lastOverflowMargin == margin &&
                        lastOverflowScrollY == scrollY &&
                        lastOverflowChildCount == childCount
                    ) {
                        return lastOverflowResult
                    }
                    val density = nssl.resources.displayMetrics.density
                    val inSplit = isNsslInSplitShade(nssl, ambient)
                    val effMargin = resolveUnlockedStackBottomMargin(nssl, ambient, margin, density)
                    val effStackEnd = stackEnd - effMargin

                    val liveTopPad = runCatching {
                        (if (ambient != null) (ambTopPadField?.get(ambient) as? Number)?.toFloat() else null)
                    }.getOrNull() ?: 0f
                    val baseTopPad = resolveUnlockedBaseTopPad(nssl, ambient, liveTopPad, density)

                    val rowGap = 2f * density
                    val sectionGap = 6f * density
                    val scrimTopPad = if (inSplit) 0f else 16f * density
                    var cumHeight = 0f
                    var rowCount = 0
                    var itemCount = 0

                    for (i in 0 until childCount) {
                        val child = nssl.getChildAt(i) ?: continue
                        if (child.visibility == View.GONE) continue
                        if (isCustomOrExpandableRowFast(child)) {
                            val childCls = child.javaClass
                            val dismissedF: Field?
                            val removedF: Field?
                            val intrinsicM: Method?
                            if (childCls === overflowRowClass) {
                                dismissedF = overflowRowDismissedField
                                removedF = overflowRowRemovedField
                                intrinsicM = overflowRowIntrinsicHeightMethod
                            } else {
                                dismissedF = findFieldInHierarchy(childCls, "mDismissed")
                                removedF = findFieldInHierarchy(childCls, "mRemoved")
                                intrinsicM = cachedPublicMethod(childCls, "getIntrinsicHeight", 0)
                                if (overflowRowClass == null) {
                                    overflowRowClass = childCls
                                    overflowRowDismissedField = dismissedF
                                    overflowRowRemovedField = removedF
                                    overflowRowIntrinsicHeightMethod = intrinsicM
                                }
                            }
                            val dismissed = runCatching { dismissedF?.getBoolean(child) ?: false }.getOrDefault(false)
                            val removed = runCatching { removedF?.getBoolean(child) ?: false }.getOrDefault(false)
                            if (dismissed || removed) continue
                            val vs = runCatching { getViewStateMethod?.invoke(child) }.getOrNull()
                            val isGone = (vs?.let { runCatching { vsGoneField?.getBoolean(it) }.getOrNull() }) ?: false
                            if (isGone) continue
                            val intrinsicH = (runCatching {
                                (intrinsicM?.invoke(child) as? Number)?.toInt()
                            }.getOrNull()
                                ?: (vs?.let { runCatching { vsHeightField?.getInt(it) }.getOrNull() })
                                ?: child.height).coerceAtLeast(0)
                            cumHeight += intrinsicH + (if (itemCount > 0) rowGap else 0f)
                            rowCount++
                            itemCount++
                        } else if (cachedSimpleName(child.javaClass).contains("SectionHeader")) {
                            val vs = runCatching { getViewStateMethod?.invoke(child) }.getOrNull()
                            val isGone = (vs?.let { runCatching { vsGoneField?.getBoolean(it) }.getOrNull() }) ?: false
                            if (isGone) continue
                            val hdrH = ((vs?.let { runCatching { vsHeightField?.getInt(it) }.getOrNull() }) ?: child.height).coerceAtLeast(0)
                            cumHeight += hdrH + (if (itemCount > 0) sectionGap else 0f)
                            itemCount++
                        }
                    }
                    val result = rowCount > 0 &&
                        effStackEnd >= baseTopPad + 80f * density &&
                        (baseTopPad + scrimTopPad + cumHeight - scrollY) > (effStackEnd + tol)
                    lastOverflowCheckMs = nowMs
                    lastOverflowNssl = nssl
                    lastOverflowStackEnd = stackEnd
                    lastOverflowMargin = margin
                    lastOverflowScrollY = scrollY
                    lastOverflowChildCount = childCount
                    lastOverflowResult = result
                    return result
                }

                fun syncShelfHorizontalAlignment(shelf: View, explicitCompactWidth: Int? = null) {
                    if (shelf.clipToOutline) shelf.clipToOutline = false
                    val bgNormal = (bgNormalField?.get(shelf) as? View)
                        ?: (getObjectFieldInHierarchy(shelf, "mBackgroundNormal") as? View)
                    if (bgNormal != null && bgNormal.clipToOutline) bgNormal.clipToOutline = false
                    val onKg = isShelfOnKeyguard(shelf)
                    if (!onKg && explicitCompactWidth == null) {
                        keyguardShelfCompactWidth.remove(shelf)
                    }
                    val compactW = explicitCompactWidth ?: (if (onKg) (keyguardShelfCompactWidth[shelf] ?: 0) else 0)
                    if (onKg && compactW <= 0) return
                    val nssl = shelf.parent as? ViewGroup ?: return
                    var refRow: View? = null
                    for (i in 0 until nssl.childCount) {
                        val c = nssl.getChildAt(i) ?: continue
                        if (c.visibility != View.GONE && c.width > 0 && isExpandableRowFast(c)) {
                            refRow = c
                            break
                        }
                    }
                    val targetRow = refRow ?: return
                    val targetH = dp(shelf, 48f)
                    val desiredW = if (compactW > 0) compactW else targetRow.width
                    if (shelf.width > 0) {
                        val targetTx = (targetRow.left - shelf.left).toFloat()
                        if (abs(shelf.translationX - targetTx) > 0.5f) {
                            shelf.translationX = targetTx
                        }
                        if (abs(shelf.width - desiredW) > 2 || compactW > 0) {
                            runCatching { setActualWidthMethod?.invoke(shelf, desiredW.toFloat()) }
                        }
                        if (shelf.height != targetH) {
                            runCatching { setActualHeightMethod?.invoke(shelf, targetH) }
                        }
                    }
                    if (bgNormal != null) {
                        val desiredBgW = if (compactW > 0) compactW else ViewGroup.LayoutParams.MATCH_PARENT
                        bgNormal.layoutParams?.let { blp ->
                            if (blp.width != desiredBgW || blp.height != targetH) {
                                blp.width = desiredBgW
                                blp.height = targetH
                                bgNormal.layoutParams = blp
                            }
                        }
                        val layoutW = if (compactW > 0) compactW else desiredW
                        if (layoutW > 0 && (bgNormal.width != layoutW || bgNormal.height != targetH)) {
                            bgNormal.measure(
                                View.MeasureSpec.makeMeasureSpec(layoutW, View.MeasureSpec.EXACTLY),
                                View.MeasureSpec.makeMeasureSpec(targetH, View.MeasureSpec.EXACTLY)
                            )
                            bgNormal.layout(0, 0, layoutW, targetH)
                        }
                    }
                    (runCatching { shelfIconsField?.get(shelf) as? ViewGroup }.getOrNull())?.let { iconsVg ->
                        if (iconsVg.clipChildren) iconsVg.clipChildren = false
                        if (iconsVg.clipToPadding) iconsVg.clipToPadding = false
                        if (iconsVg.clipBounds != null) iconsVg.clipBounds = null
                        val desiredIconsW = if (compactW > 0) compactW else ViewGroup.LayoutParams.MATCH_PARENT
                        iconsVg.layoutParams?.let { ilp ->
                            if (ilp.width != desiredIconsW || ilp.height != targetH) {
                                ilp.width = desiredIconsW
                                ilp.height = targetH
                                iconsVg.layoutParams = ilp
                            }
                        }
                        val layoutW = if (compactW > 0) compactW else desiredW
                        if (layoutW > 0 && (iconsVg.width != layoutW || iconsVg.height != targetH)) {
                            iconsVg.measure(
                                View.MeasureSpec.makeMeasureSpec(layoutW, View.MeasureSpec.EXACTLY),
                                View.MeasureSpec.makeMeasureSpec(targetH, View.MeasureSpec.EXACTLY)
                            )
                            iconsVg.layout(0, 0, layoutW, targetH)
                        }
                    }
                }

                fun styleShelfSurface(shelf: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val isNight = (shelf.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
                    val shelfSurfaceBg = AospPanelsBridge.resolveCardColorForSurface(shelf.context, isShelfOnKeyguard(shelf))
                    runCatching { shelfNormalColorField?.setInt(shelf, shelfSurfaceBg) }
                    (runCatching { shelfIconsField?.get(shelf) as? View }.getOrNull())?.let { icons ->
                        val shelfIconTint = if (isNight) 0xFFE1E3E3.toInt() else 0xFF191C1C.toInt()
                        runCatching {
                            shelfThemedPrimaryField?.setInt(icons, shelfIconTint)
                            shelfThemedInverseField?.setInt(icons, shelfIconTint)
                            shelfOverrideColorField?.setBoolean(icons, true)
                            shelfUseInverseField?.setBoolean(icons, false)
                            // Keep dynamic shelf mMaxIcons = Int.MAX_VALUE so visible rows (index 0..2) never consume
                            // the icon quota and collapse actual overflowed shelf icons into a lone dot!
                            shelfStaticDotRadiusField?.let { f ->
                                val cur = (f.get(icons) as? Number)?.toFloat() ?: 0f
                                if (cur <= 0.5f) {
                                    val d = shelf.resources.displayMetrics.density
                                    if (f.type == Float::class.javaPrimitiveType) f.setFloat(icons, 2.5f * d)
                                    else f.setInt(icons, (2.5f * d).roundToInt())
                                }
                            }
                            shelfDotPadField?.let { f ->
                                val cur = (f.get(icons) as? Number)?.toInt() ?: 0
                                if (cur <= 0) f.setInt(icons, dp(shelf, 6f))
                            }
                        }
                    }
                    syncShelfHorizontalAlignment(shelf)
                    val bgNormal = (bgNormalField?.get(shelf) as? View)
                        ?: (getObjectFieldInHierarchy(shelf, "mBackgroundNormal") as? View)
                        ?: return
                    AospPanelsBridge.syncShelfSurface(shelf, bgNormal, customBgField)
                }

                val rowShelfIconCache = Collections.synchronizedMap(WeakHashMap<View, WeakReference<ImageView>>())
                val keyguardShelfTargetY = Collections.synchronizedMap(WeakHashMap<View, Float>())

                fun extractRowSbn(row: View): android.service.notification.StatusBarNotification? =
                    extractNotificationSbn(row)

                fun forEachUnpackedRow(row: View, action: (View) -> Unit) {
                    val sbn = extractRowSbn(row)
                    val isOplusSyntheticAggregate = sbn != null &&
                        sbn.packageName == "com.android.systemui" &&
                        (sbn.groupKey?.contains("Aggregate_") == true || sbn.key?.contains("Aggregate_") == true)
                    if (isOplusSyntheticAggregate) {
                        val container = getObjectFieldInHierarchy(row, "mChildrenContainer") as? View
                        val attached = container?.let { getObjectFieldInHierarchy(it, "mAttachedChildren") as? List<*> }
                        if (attached != null && attached.isNotEmpty()) {
                            var emitted = false
                            for (i in attached.indices) {
                                val c = attached[i] as? View ?: continue
                                if (c.visibility == View.GONE) continue
                                if (runCatching { findFieldInHierarchy(c.javaClass, "mDismissed")?.getBoolean(c) ?: false }.getOrDefault(false)) continue
                                if (runCatching { findFieldInHierarchy(c.javaClass, "mRemoved")?.getBoolean(c) ?: false }.getOrDefault(false)) continue
                                emitted = true
                                action(c)
                            }
                            if (emitted) return
                        }
                    }
                    action(row)
                }

                fun resolveRowShelfIcon(row: View): View? {
                    rowShelfIconCache[row]?.get()?.let { if (it.drawable != null) return it }
                    (runCatching {
                        cachedPublicMethod(row.javaClass, "getShelfIcon", 0)?.invoke(row) as? ImageView
                    }.getOrNull())?.let { if (it.drawable != null) { rowShelfIconCache[row] = WeakReference(it); return it } }
                    val adapter = runCatching {
                        cachedPublicMethod(row.javaClass, "getEntryAdapter", 0)?.invoke(row)
                    }.getOrNull()
                    val entry = runCatching {
                        cachedPublicMethod(row.javaClass, "getEntry", 0)?.invoke(row)
                            ?: getObjectFieldInHierarchy(row, "mEntry")
                            ?: adapter?.let { getObjectFieldInHierarchy(it, "entry") ?: getObjectFieldInHierarchy(it, "mEntry") }
                    }.getOrNull()
                    val sbnDirect = extractRowSbn(row)
                    val iconsObj = runCatching {
                        adapter?.let { cachedPublicMethod(it.javaClass, "getIcons", 0)?.invoke(it) }
                            ?: entry?.let {
                                cachedPublicMethod(it.javaClass, "getIcons", 0)?.invoke(it)
                                    ?: getObjectFieldInHierarchy(it, "mIcons")
                            }
                    }.getOrNull()
                    val existing = iconsObj?.let { icPack ->
                        restoredShelfIcons[icPack]?.get() ?: (runCatching {
                            cachedPublicMethod(icPack.javaClass, "getShelfIcon", 0)?.invoke(icPack) as? ImageView
                        }.getOrNull()) ?: (getObjectFieldInHierarchy(icPack, "mShelfIcon") as? ImageView) ?: (getObjectFieldInHierarchy(icPack, "shelfIcon") as? ImageView)
                    }
                    if (existing != null && existing.drawable != null) {
                        if (iconsObj != null) restoredShelfIcons[iconsObj] = WeakReference(existing)
                        rowShelfIconCache[row] = WeakReference(existing)
                        return existing
                    }
                    val mgr = latestNotifIconMgrRef?.get()
                    if (mgr != null && entry != null && iconsObj != null) {
                        val built = runCatching {
                            val builder = latestIconBuilderField?.get(mgr) ?: return@runCatching null
                            val createView = cachedPublicMethod(builder.javaClass, "createIconView", 1)
                                ?.takeIf { it.parameterTypes[0].isInstance(entry) }
                                ?: return@runCatching null
                            val v = createView.invoke(builder, entry) as? ImageView ?: return@runCatching null
                            v.scaleType = ImageView.ScaleType.CENTER_INSIDE
                            v.visibility = View.VISIBLE
                            val pair = latestGetDescriptorsMethod?.takeIf { it.parameterTypes[0].isInstance(entry) }?.invoke(mgr, entry)
                            val desc2 = pair?.let { cachedPublicMethod(it.javaClass, "component2", 0)?.invoke(it) }
                            val setM = latestSetIcon3Method
                            if (desc2 != null && setM != null &&
                                setM.parameterTypes[0].isInstance(entry) &&
                                setM.parameterTypes[1].isInstance(desc2) &&
                                setM.parameterTypes[2].isInstance(v)
                            ) {
                                setM.invoke(mgr, entry, desc2, v)
                            }
                            if (v.drawable == null) {
                                val smallIc = if (isGeminiNotifDirect(sbnDirect)) getOrCreateGeminiSparkleMonoIcon() else sbnDirect?.notification?.smallIcon
                                smallIc?.let { v.setImageIcon(it) }
                            }
                            if (v.drawable != null) v else null
                        }.getOrNull()
                        if (built != null) {
                            restoredShelfIcons[iconsObj] = WeakReference(built)
                            rowShelfIconCache[row] = WeakReference(built)
                            runCatching { findFieldInHierarchy(iconsObj.javaClass, "mShelfIcon")?.set(iconsObj, built) }
                            return built
                        }
                    }
                    val typedFallback = runCatching {
                        val sbIconView = iconsObj?.let {
                            (cachedPublicMethod(it.javaClass, "getStatusBarIcon", 0)?.invoke(it) as? ImageView)
                                ?: (getObjectFieldInHierarchy(it, "mStatusBarIcon") as? ImageView)
                        }
                        val sbn = sbnDirect
                            ?: (sbIconView?.let { findFieldInHierarchy(it.javaClass, "mNotification")?.get(it) as? android.service.notification.StatusBarNotification })
                        val sbViewCls = sbIconView?.javaClass
                            ?: Reflect.findClassIfExists("com.android.systemui.statusbar.StatusBarIconView", loader)
                            ?: return@runCatching null
                        val slot = (sbIconView?.let { findFieldInHierarchy(it.javaClass, "mSlot")?.get(it) as? String })
                            ?: sbn?.packageName ?: "notif"
                        val ctor = sbViewCls.constructors.firstOrNull {
                            it.parameterCount == 3 &&
                                Context::class.java.isAssignableFrom(it.parameterTypes[0]) &&
                                it.parameterTypes[1] == String::class.java
                        } ?: return@runCatching null
                        val created = ctor.newInstance(row.context, slot, sbn) as? ImageView ?: return@runCatching null
                        created.scaleType = ImageView.ScaleType.CENTER_INSIDE
                        val curSbIcon = sbIconView?.let { cachedPublicMethod(it.javaClass, "getStatusBarIcon", 0)?.invoke(it) }
                        if (curSbIcon != null && !isGeminiNotifDirect(sbn)) {
                            val clonedSbIcon = cachedPublicMethod(curSbIcon.javaClass, "clone", 0)?.invoke(curSbIcon) ?: curSbIcon
                            val setSbMethod = cachedPublicMethod(created.javaClass, "set", 1)
                                ?.takeIf { it.parameterTypes[0].isInstance(clonedSbIcon) }
                            setSbMethod?.invoke(created, clonedSbIcon)
                        }
                        if (created.drawable == null) {
                            val smallIc = if (isGeminiNotifDirect(sbn)) getOrCreateGeminiSparkleMonoIcon() else sbn?.notification?.smallIcon
                            if (smallIc != null) {
                                val loaded = runCatching {
                                    val loadUserM = cachedPublicMethod(smallIc.javaClass, "loadDrawableAsUser", 2)
                                    if (loadUserM != null && sbn != null) {
                                        loadUserM.invoke(smallIc, row.context, sbn.user.hashCode()) as? Drawable
                                    } else {
                                        smallIc.loadDrawable(row.context)
                                    }
                                }.getOrNull() ?: runCatching { smallIc.loadDrawable(row.context) }.getOrNull()
                                if (loaded != null) {
                                    created.setImageDrawable(loaded.mutate())
                                } else {
                                    created.setImageIcon(smallIc)
                                }
                            }
                        }
                        if (created.drawable == null && sbIconView?.drawable != null) {
                            sbIconView.drawable.constantState?.newDrawable()?.mutate()?.let { created.setImageDrawable(it) }
                        }
                        if (created.drawable == null) return@runCatching null
                        if (iconsObj != null) {
                            restoredShelfIcons[iconsObj] = WeakReference(created)
                            runCatching { findFieldInHierarchy(iconsObj.javaClass, "mShelfIcon")?.set(iconsObj, created) }
                        }
                        rowShelfIconCache[row] = WeakReference(created)
                        created
                    }.getOrNull()
                    if (typedFallback != null) return typedFallback
                    // Final plain ImageView fallback so no notification in overflow is ever silently dropped
                    return runCatching {
                        val sbn = sbnDirect ?: return@runCatching null
                        val smallIc = (if (isGeminiNotifDirect(sbn)) getOrCreateGeminiSparkleMonoIcon() else sbn.notification?.smallIcon)
                            ?: return@runCatching null
                        val d = runCatching {
                            val loadUserM = cachedPublicMethod(smallIc.javaClass, "loadDrawableAsUser", 2)
                            if (loadUserM != null) loadUserM.invoke(smallIc, row.context, sbn.user.hashCode()) as? Drawable else smallIc.loadDrawable(row.context)
                        }.getOrNull() ?: smallIc.loadDrawable(row.context) ?: return@runCatching null
                        ImageView(row.context).apply {
                            scaleType = ImageView.ScaleType.CENTER_INSIDE
                            setImageDrawable(d.mutate())
                        }.also { rowShelfIconCache[row] = WeakReference(it) }
                    }.getOrNull()
                }

                fun loadRowSmallIconDrawable(row: View, hostContext: Context): Drawable? {
                    val sbn = extractRowSbn(row)
                    val isGem = isGeminiNotifDirect(sbn)
                    val cacheKey = if (isGem) null else buildRowIconCacheKey(sbn)
                    val smallIc = (if (isGem) getOrCreateGeminiSparkleMonoIcon() else sbn?.notification?.smallIcon)
                    if (smallIc != null) {
                        val loaded = runCatching {
                            val loadUserM = cachedPublicMethod(smallIc.javaClass, "loadDrawableAsUser", 2)
                            if (loadUserM != null && sbn != null) {
                                loadUserM.invoke(smallIc, hostContext, sbn.user.hashCode()) as? Drawable
                            } else {
                                smallIc.loadDrawable(hostContext)
                            }
                        }.getOrNull() ?: runCatching { smallIc.loadDrawable(hostContext) }.getOrNull()
                        if (loaded != null) {
                            val mut = loaded.mutate()
                            return if (isGem) mut else normalizeShelfMonochromeDrawable(mut, hostContext, cacheKey)
                        }
                    }
                    val srcIv = resolveRowShelfIcon(row) as? ImageView
                    val srcDrawable = srcIv?.drawable ?: return null
                    val fallbackDr = (srcDrawable.constantState?.newDrawable(hostContext.resources)?.mutate())
                        ?: (srcDrawable.constantState?.newDrawable()?.mutate())
                        ?: srcDrawable
                    return if (isGem) fallbackDr else normalizeShelfMonochromeDrawable(fallbackDr, hostContext, cacheKey)
                }

                fun resolvePackedShelfCloneIcon(row: View, hostContext: Context): ImageView? {
                    val slotSize = (22f * hostContext.resources.displayMetrics.density).roundToInt()
                    val drawSize = (15.0f * hostContext.resources.displayMetrics.density).roundToInt()
                    val inset = ((slotSize - drawSize) / 2).coerceAtLeast(0)
                    val existing = packedShelfCloneIcons[row]
                    if (existing != null && existing.drawable != null) {
                        if (existing.paddingLeft != inset || existing.paddingTop != inset) {
                            existing.setPadding(inset, inset, inset, inset)
                        }
                        return existing
                    }
                    val freshDrawable = loadRowSmallIconDrawable(row, hostContext) ?: return null
                    if (existing != null) {
                        existing.setPadding(inset, inset, inset, inset)
                        existing.setImageDrawable(freshDrawable)
                        return existing
                    }
                    return ImageView(hostContext).apply {
                        scaleType = ImageView.ScaleType.FIT_CENTER
                        setPadding(inset, inset, inset, inset)
                        importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                        setImageDrawable(freshDrawable)
                    }.also {
                        packedShelfCloneIcons[row] = it
                    }
                }

                fun countRenderableShelfIcons(shelf: View): Int {
                    val iconsGroup = runCatching { shelfIconsField?.get(shelf) as? ViewGroup }.getOrNull() ?: return 0
                    val dotView = shelfOverflowDots[iconsGroup]?.get()
                    var count = 0
                    for (idx in 0 until iconsGroup.childCount) {
                        val ic = iconsGroup.getChildAt(idx) ?: continue
                        if (dotView != null && ic === dotView) {
                            if (ic.visibility == View.VISIBLE && ic.alpha > 0.01f) {
                                count++
                            }
                            continue
                        }
                        if (ic.visibility == View.VISIBLE && ic.alpha > 0.01f && (ic as? ImageView)?.drawable != null) {
                            count++
                        }
                    }
                    return count
                }

                fun resolveShelfPrimaryTint(view: View): Int {
                    val isNight = (view.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
                    val fallback = if (isNight) 0xFFE1E3E3.toInt() else 0xFF191C1C.toInt()
                    val themed = runCatching {
                        val f = if (shelfIconsClass?.isInstance(view) == true) shelfThemedPrimaryField
                        else findFieldInHierarchy(view.javaClass, "mThemedTextColorPrimary")
                        (f?.get(view) as? Number)?.toInt()
                    }.getOrNull()
                    return if (themed != null && themed != 0) (themed or -0x1000000) else fallback
                }

                var ambRowCls: Class<*>? = null
                var ambRowGetAdapter: Method? = null
                var ambRowGetEntry: Method? = null
                var ambRowEntryField: Field? = null
                var ambAdapterCls: Class<*>? = null
                var ambAdapterIsAmbient: Method? = null
                var ambEntryCls: Class<*>? = null
                var ambEntryIsAmbient: Method? = null
                var ambEntryGetRanking: Method? = null
                var ambEntryRankingField: Field? = null
                var ambRankingCls: Class<*>? = null
                var ambRankingIsAmbient: Method? = null

                fun isRowAmbientMinimized(row: View): Boolean {
                    return runCatching {
                        val rCls = row.javaClass
                        if (rCls !== ambRowCls) {
                            ambRowGetAdapter = cachedPublicMethod(rCls, "getEntryAdapter", 0)
                            ambRowGetEntry = cachedPublicMethod(rCls, "getEntry", 0)
                            ambRowEntryField = findFieldInHierarchy(rCls, "mEntry")
                            ambRowCls = rCls
                        }
                        val adapter = ambRowGetAdapter?.invoke(row)
                        if (adapter != null) {
                            val aCls = adapter.javaClass
                            if (aCls !== ambAdapterCls) {
                                ambAdapterIsAmbient = cachedPublicMethod(aCls, "isAmbient", 0)
                                ambAdapterCls = aCls
                            }
                            (ambAdapterIsAmbient?.invoke(adapter) as? Boolean)?.let { return@runCatching it }
                        }
                        val entry = ambRowGetEntry?.invoke(row)
                            ?: ambRowEntryField?.get(row)
                            ?: adapter?.let { getObjectFieldInHierarchy(it, "entry") ?: getObjectFieldInHierarchy(it, "mEntry") }
                        if (entry != null) {
                            val eCls = entry.javaClass
                            if (eCls !== ambEntryCls) {
                                ambEntryIsAmbient = cachedPublicMethod(eCls, "isAmbient", 0)
                                ambEntryGetRanking = cachedPublicMethod(eCls, "getRanking", 0)
                                ambEntryRankingField = findFieldInHierarchy(eCls, "mRanking")
                                ambEntryCls = eCls
                            }
                            (ambEntryIsAmbient?.invoke(entry) as? Boolean)?.let { return@runCatching it }
                            val ranking = ambEntryGetRanking?.invoke(entry) ?: ambEntryRankingField?.get(entry)
                            if (ranking != null) {
                                val rkCls = ranking.javaClass
                                if (rkCls !== ambRankingCls) {
                                    ambRankingIsAmbient = cachedPublicMethod(rkCls, "isAmbient", 0)
                                    ambRankingCls = rkCls
                                }
                                (ambRankingIsAmbient?.invoke(ranking) as? Boolean)?.let { return@runCatching it }
                            }
                        }
                        false
                    }.getOrDefault(false)
                }

                // Exact marble AOSP NotificationIconContainer.calculateIconXTranslations() + NotificationShelfViewModel
                // icon & overflow-dot packer:
                // - Non-ambient notifications sit at indices [0 .. iconLimit-1]; ambient/minimized (isAmbient == true)
                //   sit at indices >= iconLimit and immediately force overflow into the trailing 4dp dot (`•`).
                // - Given maxSlots (4 on Lockscreen where mMaxIconsOnLockscreen = 3 + 1 dot slot; ~13 across full 328dp
                //   pill on Unlocked Shade), NotificationIconContainer.isOverflowing() checks:
                //     isLastChild -> idx + 1 > maxSlots
                //     !isLastChild -> idx + 2 > maxSlots (reserving 1 slot for the dot when more icons follow).
                fun selectAospShelfIconsAndDot(
                    nonAmbientIcons: List<View>,
                    ambientIcons: List<View>,
                    maxSlots: Int,
                ): Pair<List<View>, Boolean> {
                    val effSlots = maxSlots.coerceAtLeast(1)
                    val allIcons = ArrayList<View>(nonAmbientIcons.size + ambientIcons.size)
                    allIcons.addAll(nonAmbientIcons)
                    allIcons.addAll(ambientIcons)
                    if (allIcons.isEmpty()) return emptyList<View>() to false
                    val iconLimit = nonAmbientIcons.size
                    var firstOverflowIdx = -1
                    for (idx in allIcons.indices) {
                        val forceOverflow = idx >= iconLimit
                        val isLast = idx == allIcons.size - 1
                        val spatialOverflow = if (isLast) (idx + 1 > effSlots) else (idx + 2 > effSlots)
                        if (forceOverflow || spatialOverflow) {
                            firstOverflowIdx = idx
                            break
                        }
                    }
                    return if (firstOverflowIdx == -1) {
                        allIcons to false
                    } else {
                        allIcons.subList(0, firstOverflowIdx) to true
                    }
                }

                val shelfOverflowScratch = ArrayList<View>(16)
                val shelfNonAmbientScratch = ArrayList<View>(16)
                val shelfAmbientScratch = ArrayList<View>(8)
                val shelfCandidatesScratch = ArrayList<Pair<Float, View>>(16)
                val shelfDotLastColor = Collections.synchronizedMap(WeakHashMap<View, Int>())

                fun getOrCreateOverflowDot(iconsGroup: ViewGroup, shelf: View): View {
                    val dotColor = resolveShelfPrimaryTint(iconsGroup)
                    val existing = shelfOverflowDots[iconsGroup]?.get()
                    if (existing != null) {
                        if (shelfDotLastColor[existing] != dotColor) {
                            (existing.background as? GradientDrawable)?.setColor(dotColor)
                            shelfDotLastColor[existing] = dotColor
                        }
                        return existing
                    }
                    val dot = View(shelf.context).apply {
                        background = GradientDrawable().apply {
                            shape = GradientDrawable.OVAL
                            setColor(dotColor)
                        }
                        importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                    }
                    shelfDotLastColor[dot] = dotColor
                    shelfOverflowDots[iconsGroup] = WeakReference(dot)
                    return dot
                }

                fun lockShelfIconAppearance(v: View, tintColor: Int) {
                    if (lockingShelfIcon.get() == true) return
                    lockingShelfIcon.set(true)
                    try {
                        val prevTint = activePackedShelfIcons.put(v, tintColor)
                        clearContinuousClippingOnIcon(v)
                        val isSbIcon = sbIconViewClass != null && sbIconViewClass.isInstance(v)
                        if (isSbIcon) {
                            var needsFullLock = prevTint != tintColor
                            runCatching {
                                (sbIconAppearAnimField?.get(v) as? android.animation.Animator)?.let { anim ->
                                    if (anim.isRunning || anim.isStarted) {
                                        anim.cancel()
                                        needsFullLock = true
                                    }
                                }
                                (sbIconDotAppearAnimField?.get(v) as? android.animation.Animator)?.let { anim ->
                                    if (anim.isRunning || anim.isStarted) {
                                        anim.cancel()
                                        needsFullLock = true
                                    }
                                }
                                var needsInvalid = false
                                if (sbIconAppearAmountField != null && sbIconAppearAmountField.getFloat(v) < 0.999f) {
                                    sbIconAppearAmountField.setFloat(v, 1f)
                                    needsInvalid = true
                                }
                                if (sbIconDotAppearAmountField != null && sbIconDotAppearAmountField.getFloat(v) > 0.001f) {
                                    sbIconDotAppearAmountField.setFloat(v, 0f)
                                    needsInvalid = true
                                }
                                if (needsInvalid) {
                                    v.invalidate()
                                    needsFullLock = true
                                }
                            }
                            val iv = v as? ImageView
                            if (iv != null) {
                                if (iv.imageTintList != null) {
                                    iv.imageTintList = null
                                    needsFullLock = true
                                }
                                if (iv.colorFilter == null) {
                                    runCatching { sbCurrentSetColorField?.setInt(v, 0) }
                                    needsFullLock = true
                                }
                            }
                            if (!needsFullLock && sbCurrentSetColorField != null) {
                                val curColor = runCatching { sbCurrentSetColorField.getInt(v) }.getOrDefault(0)
                                if (curColor != tintColor) needsFullLock = true
                            }
                            if (needsFullLock) {
                                runCatching { v.animate().cancel() }
                                runCatching {
                                    sbSetVisState2Method?.invoke(v, 0, false)
                                        ?: sbSetVisState1Method?.invoke(v, 0)
                                }
                                runCatching { sbSetShowsConvMethod?.invoke(v, false) }
                                runCatching { sbSetStaticColorMethod?.invoke(v, tintColor) }
                                runCatching { sbSetDecorColorMethod?.invoke(v, tintColor) }
                                if (iv != null && iv.colorFilter == null) {
                                    iv.setColorFilter(tintColor, PorterDuff.Mode.SRC_IN)
                                }
                            }
                        } else {
                            (v as? ImageView)?.let { iv ->
                                if (iv.colorFilter != null) iv.colorFilter = null
                                if (iv.imageTintList?.defaultColor != tintColor) {
                                    iv.imageTintList = when (tintColor) {
                                        0xFFE1E3E3.toInt() -> SHELF_TINT_DARK
                                        0xFF191C1C.toInt() -> SHELF_TINT_LIGHT
                                        else -> ColorStateList.valueOf(tintColor)
                                    }
                                }
                            }
                        }
                    } finally {
                        lockingShelfIcon.remove()
                    }
                }

                if (sbIconViewClass != null) {
                    sbIconViewClass.declaredMethods.filter {
                        it.name == "updateDrawable" ||
                            it.name == "updateIconColor" ||
                            it.name == "updateContrastedStaticColor" ||
                            it.name == "setVisibleState" ||
                            it.name == "onDarkChanged"
                    }.forEach { sbMethod ->
                        ModuleRuntime.hookFast(
                            "panels:cos17-shelf-sbicon-lock:${sbMethod.name}:${sbMethod.parameterCount}",
                            sbMethod,
                            XposedInterface.Hooker { chain ->
                                val res = chain.proceed()
                                val v = chain.thisObject as? View ?: return@Hooker res
                                val tint = activePackedShelfIcons[v] ?: return@Hooker res
                                val parentVg = v.parent as? ViewGroup
                                if (parentVg != null && shelfPackedPlans.containsKey(parentVg) && AospPanelsBridge.isNotificationCardsEnabled()) {
                                    lockShelfIconAppearance(v, tint)
                                } else {
                                    activePackedShelfIcons.remove(v)
                                }
                                res
                            }
                        )
                    }
                }

                fun clearPackedShelfIcons(shelf: View, iconsGroup: ViewGroup?, vs: Any?) {
                    if (iconsGroup != null) {
                        shelfPackedPlans.remove(iconsGroup)
                        for (idx in iconsGroup.childCount - 1 downTo 0) {
                            val existing = iconsGroup.getChildAt(idx) ?: continue
                            activePackedShelfIcons.remove(existing)
                            clearContinuousClippingOnIcon(existing)
                            if (existing.alpha != 1f) existing.alpha = 1f
                            if (existing.translationX != 0f) existing.translationX = 0f
                            if (existing.translationY != 0f) existing.translationY = 0f
                            iconsGroup.removeViewAt(idx)
                        }
                    }
                    if (vs != null) {
                        runCatching { shelfStateHasStableField?.setBoolean(vs, false) }
                        runCatching { shelfStateFirstViewField?.set(vs, null) }
                        runCatching { vsHiddenField?.setBoolean(vs, true) }
                        setViewStateAlpha(vs, 0f)
                    }
                    runCatching { shelfSetHasStableMethod?.invoke(shelf, false) }
                }

                fun applyPackedShelfLayout(iconsGroup: ViewGroup) {
                    val plan = shelfPackedPlans[iconsGroup] ?: return
                    if (iconsGroup.clipChildren) iconsGroup.clipChildren = false
                    if (iconsGroup.clipToPadding) iconsGroup.clipToPadding = false
                    if (iconsGroup.clipBounds != null) iconsGroup.clipBounds = null
                    val iconTint = resolveShelfPrimaryTint(iconsGroup)
                    val dotColor = iconTint
                    val dotView = plan.dotViewRef.get()
                    if (dotView != null && shelfDotLastColor[dotView] != dotColor) {
                        (dotView.background as? GradientDrawable)?.setColor(dotColor)
                        shelfDotLastColor[dotView] = dotColor
                    }
                    var requiredEnd = plan.padH
                    val refs = plan.viewRefs
                    for (i in refs.indices) {
                        val v = refs[i].get() ?: continue
                        if (v.parent !== iconsGroup) continue
                        requiredEnd += plan.iconSize + plan.iconGap
                    }
                    val minW = (requiredEnd - plan.iconGap + plan.padH).coerceAtLeast(plan.shelfH)
                    if (iconsGroup.width < minW || iconsGroup.height < plan.shelfH) {
                        val targetW = maxOf(iconsGroup.width, minW)
                        val targetH = plan.shelfH
                        iconsGroup.measure(
                            View.MeasureSpec.makeMeasureSpec(targetW, View.MeasureSpec.EXACTLY),
                            View.MeasureSpec.makeMeasureSpec(targetH, View.MeasureSpec.EXACTLY)
                        )
                        iconsGroup.layout(0, 0, targetW, targetH)
                    }
                    val h = if (iconsGroup.height > 0) iconsGroup.height else plan.shelfH
                    val drawSize = (15.0f * iconsGroup.resources.displayMetrics.density).roundToInt()
                    val iconInset = ((plan.iconSize - drawSize) / 2).coerceAtLeast(0)
                    var curX = plan.padH
                    for (i in refs.indices) {
                        val v = refs[i].get() ?: continue
                        if (v.parent !== iconsGroup) continue
                        val isDot = dotView != null && v === dotView
                        if (isDot) {
                            val dSz = plan.dotSize
                            val dLeft = curX + ((plan.iconSize - dSz) / 2).coerceAtLeast(0)
                            val dTop = ((h - dSz) / 2).coerceAtLeast(0)
                            if (v.left != dLeft || v.top != dTop || v.width != dSz || v.height != dSz) {
                                val dSpec = View.MeasureSpec.makeMeasureSpec(dSz, View.MeasureSpec.EXACTLY)
                                v.measure(dSpec, dSpec)
                                v.layout(dLeft, dTop, dLeft + dSz, dTop + dSz)
                            }
                        } else {
                            val sz = plan.iconSize
                            if (v.paddingLeft != iconInset || v.paddingTop != iconInset) {
                                v.setPadding(iconInset, iconInset, iconInset, iconInset)
                            }
                            val top = ((h - sz) / 2).coerceAtLeast(0)
                            if (v.left != curX || v.top != top || v.width != sz || v.height != sz) {
                                val exactSpec = View.MeasureSpec.makeMeasureSpec(sz, View.MeasureSpec.EXACTLY)
                                v.measure(exactSpec, exactSpec)
                                v.layout(curX, top, curX + sz, top + sz)
                            }
                        }
                        if (v.translationX != 0f) v.translationX = 0f
                        if (v.translationY != 0f) v.translationY = 0f
                        if (v.scaleX != 1f) v.scaleX = 1f
                        if (v.scaleY != 1f) v.scaleY = 1f
                        if (v.alpha != 1f) v.alpha = 1f
                        if (v.visibility != View.VISIBLE) v.visibility = View.VISIBLE
                        if (!isDot) {
                            lockShelfIconAppearance(v, iconTint)
                        }
                        curX += plan.iconSize + plan.iconGap
                    }
                }

                // Enforce packed horizontal layout on NotificationShelfIconContainer so ColorOS/AOSP
                // icon-state animations never spread 2 icons apart or hide the trailing overflow dot.
                if (shelfIconsClass != null) {
                    listOf("onLayout", "applyIconStates", "calculateIconXTranslations").forEach { mName ->
                        val skipNativeWhenPacked = mName != "onLayout"
                        generateSequence<Class<*>>(shelfIconsClass) { it.superclass }
                            .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                            .mapNotNull { cls -> cls.declaredMethods.firstOrNull { it.name == mName } }
                            .firstOrNull()?.let { m ->
                                ModuleRuntime.hookFast("panels:cos17-shelf-icons-pack:$mName", m, XposedInterface.Hooker { chain ->
                                    val self = chain.thisObject as? ViewGroup
                                    if (skipNativeWhenPacked && self != null && shelfIconsClass.isInstance(self) &&
                                        AospPanelsBridge.isNotificationCardsEnabled() && shelfPackedPlans[self] != null
                                    ) {
                                        applyPackedShelfLayout(self)
                                        return@Hooker null
                                    }
                                    val res = chain.proceed()
                                    if (self != null && shelfIconsClass.isInstance(self) && AospPanelsBridge.isNotificationCardsEnabled()) {
                                        applyPackedShelfLayout(self)
                                    }
                                    res
                                })
                            }
                    }
                }

                fun isLockscreenCapsuleModeActive(nssl: ViewGroup): Boolean {
                    if (latestLsCapsuleActive) return true
                    return runCatching {
                        val ext = findFieldInHierarchy(nssl.javaClass, "mExt")?.get(nssl)
                        if (ext != null) {
                            val m = cachedPublicMethod(ext.javaClass, "isCapsuleState", 0)
                            if (m != null && (m.invoke(ext) as? Boolean) == true) return@runCatching true
                        }
                        val ctrl = latestOplusLsShadeCtrlRef?.get()
                        if (ctrl != null) {
                            val m2 = cachedPublicMethod(ctrl.javaClass, "isCapsuleState", 0)
                            if (m2 != null && (m2.invoke(ctrl) as? Boolean) == true) return@runCatching true
                        }
                        false
                    }.getOrDefault(false)
                }

                fun computeLiveKeyguardCutoff(shelf: View, nssl: ViewGroup): Float {
                    val d = shelf.resources.displayMetrics.density
                    val screenH = (if (nssl.height > 400) nssl.height else shelf.resources.displayMetrics.heightPixels).toFloat()
                    val bottomShortcutTop = screenH - (132f * d + 0.5f).toInt().toFloat()
                    val cutoffBottom = latestKeyguardBottomBorder
                    return if (cutoffBottom > 200f) minOf(keyguardRowBottomLimit(cutoffBottom, d), bottomShortcutTop) else bottomShortcutTop
                }

                fun applyLiveKeyguardRowClipping(shelf: View, nssl: ViewGroup): Float {
                    val d = shelf.resources.displayMetrics.density
                    val minVisH = (20f * d + 0.5f).toInt()
                    val liveCutoff = computeLiveKeyguardCutoff(shelf, nssl)
                    val wholeRowsOnly = latestKeyguardDragAmount == 0f && !latestLsCenterActive &&
                        !latestLsAnimatingToExpand && !latestLsAnimatingToCollapse
                    var liveVisibleCount = 0
                    var liveHitBorder = false
                    var lastLiveBottom = 0f
                    for (idx in 0 until nssl.childCount) {
                        val r = nssl.getChildAt(idx) ?: continue
                        if (r === shelf || r.visibility == View.GONE) continue
                        if (!isExpandableRowFast(r)) continue
                        val dismissed = runCatching {
                            (findFieldInHierarchy(r.javaClass, "mDismissed")?.getBoolean(r)) ?: false
                        }.getOrDefault(false)
                        val removed = runCatching {
                            (findFieldInHierarchy(r.javaClass, "mRemoved")?.getBoolean(r)) ?: false
                        }.getOrDefault(false)
                        if (dismissed || removed) continue
                        val rvs = getViewStateMethod?.invoke(r)
                        val rGone = (rvs?.let { runCatching { vsGoneField?.getBoolean(it) }.getOrNull() }) ?: false
                        if (rGone) continue
                        val rH = (rvs?.let { runCatching { vsHeightField?.getInt(it) }.getOrNull() }) ?: r.height
                        val liveH = ((runCatching {
                            (cachedPublicMethod(r.javaClass, "getActualHeight", 0)?.invoke(r) as? Number)?.toInt()
                        }.getOrNull()) ?: rH).coerceAtLeast(0)
                        val liveFullH = maxOf(liveH, r.height).coerceAtLeast(1)
                        val liveY = r.translationY
                        val liveBot = liveY + liveH
                        val crossesCutoff = liveVisibleCount > 0 && liveBot > liveCutoff
                        if (liveY >= liveCutoff - minVisH || (wholeRowsOnly && crossesCutoff)) {
                            liveHitBorder = true
                        }
                        // At rest, updateAppearance must not reveal a row already packed into the shelf.
                        if (liveHitBorder || (wholeRowsOnly && keyguardOverflowSuppressedRows.containsKey(r))) {
                            runCatching { setClipBottomMethod?.invoke(r, liveFullH) }
                            if (r.alpha != 0f) r.alpha = 0f
                            AospPanelsBridge.releaseCardBlur(r)
                        } else if (crossesCutoff) {
                            val liveClip = kotlin.math.ceil((liveBot - liveCutoff).toDouble()).toInt().coerceIn(0, liveFullH)
                            if (liveH - liveClip < minVisH) {
                                liveHitBorder = true
                                runCatching { setClipBottomMethod?.invoke(r, liveFullH) }
                                if (r.alpha != 0f) r.alpha = 0f
                                AospPanelsBridge.releaseCardBlur(r)
                            } else {
                                runCatching { setClipBottomMethod?.invoke(r, liveClip) }
                                if (r.visibility == View.INVISIBLE) r.visibility = View.VISIBLE
                                if (r.alpha < 0.99f) r.alpha = 1f
                                if (liveCutoff > lastLiveBottom) lastLiveBottom = liveCutoff
                                liveVisibleCount++
                                liveHitBorder = true
                            }
                        } else if (liveH >= minVisH) {
                            runCatching { setClipBottomMethod?.invoke(r, 0) }
                            if (r.visibility == View.INVISIBLE) r.visibility = View.VISIBLE
                            if (r.alpha < 0.99f) r.alpha = 1f
                            if (liveBot > lastLiveBottom) lastLiveBottom = liveBot
                            liveVisibleCount++
                        }
                    }
                    return lastLiveBottom
                }

                fun syncKeyguardOverflowShelf(shelf: View, nssl: ViewGroup, vs: Any) {
                    val iconsGroup = runCatching { shelfIconsField?.get(shelf) as? ViewGroup }.getOrNull()
                    if (iconsGroup == null ||
                        latestLsAnimatingToExpand ||
                        (latestLsCenterActive && !latestLsAnimatingToCollapse) ||
                        (latestLsAnimatingToCollapse && latestLsCenterFraction > 0.22f) ||
                        isLockscreenCapsuleModeActive(nssl) ||
                        AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                        AospPanelsBridge.shouldSuppressNotificationStackDraw()
                    ) {
                        keyguardShelfCompactWidth.remove(shelf)
                        keyguardShelfTargetY.remove(shelf)
                        clearPackedShelfIcons(shelf, iconsGroup, vs)
                        runCatching { cachedPublicMethod(shelf.javaClass, "setCanInteract", 1)?.invoke(shelf, false) }
                        if (shelf.visibility != View.INVISIBLE) shelf.visibility = View.INVISIBLE
                        if (shelf.alpha != 0f) shelf.alpha = 0f
                        AospPanelsBridge.releaseShelfBlur(shelf)
                        return
                    }
                    runCatching {
                        val d = shelf.resources.displayMetrics.density
                        val minVisH = (20f * d + 0.5f).toInt()
                        val cutoffBottom = latestKeyguardBottomBorder
                        val rowBottomLimit = keyguardRowBottomLimit(cutoffBottom, d)
                        val screenH = (if (nssl.height > 400) nssl.height else shelf.resources.displayMetrics.heightPixels).toFloat()
                        val bottomShortcutTop = screenH - (132f * d + 0.5f).toInt().toFloat()
                        var visibleCount = 0
                        var lastVisibleBottom = 0f
                        var lastLiveVisibleBottom = 0f
                        var firstOverflowRow: View? = null
                        var totalOverflowCount = 0
                        var hitBorderOverflow = false
                        val overflowIcons = shelfOverflowScratch.apply { clear() }
                        val nonAmbientOverflowIcons = shelfNonAmbientScratch.apply { clear() }
                        val ambientOverflowIcons = shelfAmbientScratch.apply { clear() }
                        for (i in 0 until nssl.childCount) {
                            val child = nssl.getChildAt(i) ?: continue
                            if (child === shelf) continue
                            if (!isExpandableRowFast(child)) continue
                            val dismissed = runCatching {
                                (findFieldInHierarchy(child.javaClass, "mDismissed")?.getBoolean(child)) ?: false
                            }.getOrDefault(false)
                            val removed = runCatching {
                                (findFieldInHierarchy(child.javaClass, "mRemoved")?.getBoolean(child)) ?: false
                            }.getOrDefault(false)
                            if (dismissed || removed) {
                                keyguardOverflowSuppressedRows.remove(child)
                                continue
                            }
                            val rvs = getViewStateMethod?.invoke(child)
                            val rGone = (rvs?.let { runCatching { vsGoneField?.getBoolean(it) }.getOrNull() }) ?: (child.visibility == View.GONE)
                            if (rGone) {
                                keyguardOverflowSuppressedRows.remove(child)
                                continue
                            }
                            val rHidden = (rvs?.let { runCatching { vsHiddenField?.getBoolean(it) }.getOrNull() }) ?: false
                            val rH = (rvs?.let { runCatching { vsHeightField?.getInt(it) }.getOrNull() }) ?: child.height
                            val rY = (rvs?.let { runCatching { vsYField?.getFloat(it) }.getOrNull() }) ?: child.translationY
                            val rClip = (rvs?.let { runCatching { vsClipBottomField?.getInt(it) }.getOrNull() }) ?: 0
                            val wasClippedOrHidden = rHidden || (rH > 0 && rClip > 0)
                            val firstCardPushedToCapsuleZone = visibleCount == 0 && (
                                (cutoffBottom > 200f && rY >= cutoffBottom - minVisH) ||
                                    (screenH > 400f && (rY + minVisH) >= bottomShortcutTop)
                                )
                            val exceedsBorder = firstCardPushedToCapsuleZone ||
                                (visibleCount > 0 && cutoffBottom > 200f && (rY + rH) > rowBottomLimit) ||
                                (screenH > 400f && (rY + rH) > bottomShortcutTop)
                            if (exceedsBorder) hitBorderOverflow = true
                            // Never suppress a non-gone Aggregate_SilentSection row in-place before hitBorderOverflow:
                            // StackScrollAlgorithm already laid out subsequent cards below it, so hiding it in-place
                            // punches a full card-height blank hole right in the middle of the lockscreen list.
                            val isVis = !hitBorderOverflow && rH >= minVisH
                            if (isVis) {
                                keyguardOverflowSuppressedRows.remove(child)
                                if (rvs != null) {
                                    runCatching { vsClipBottomField?.setInt(rvs, 0) }
                                    runCatching { vsHiddenField?.setBoolean(rvs, false) }
                                    runCatching { vsInShelfField?.setBoolean(rvs, false) }
                                    val curVsAlpha = runCatching {
                                        (cachedPublicMethod(rvs.javaClass, "getAlpha", 0)?.invoke(rvs) as? Number)?.toFloat()
                                    }.getOrNull() ?: 1f
                                    if (wasClippedOrHidden || curVsAlpha <= 0.01f) {
                                        setViewStateAlpha(rvs, 1f)
                                    }
                                }
                                runCatching { rowInShelfField?.setBoolean(child, false) }
                                visibleCount++
                                if (rY + rH > lastVisibleBottom) lastVisibleBottom = rY + rH
                            } else {
                                if (firstOverflowRow == null) firstOverflowRow = child
                                keyguardOverflowSuppressedRows[child] = true
                                if (rvs != null) {
                                    if (rH > 0) runCatching { vsClipBottomField?.setInt(rvs, rH) }
                                    runCatching { vsHiddenField?.setBoolean(rvs, true) }
                                    runCatching { vsInShelfField?.setBoolean(rvs, true) }
                                    setViewStateAlpha(rvs, 0f)
                                }
                                runCatching { rowInShelfField?.setBoolean(child, true) }
                                forEachUnpackedRow(child) { uRow ->
                                    totalOverflowCount++
                                    if (overflowIcons.size < 8) {
                                        resolvePackedShelfCloneIcon(uRow, shelf.context)?.let { ic ->
                                            if (!overflowIcons.contains(ic)) {
                                                overflowIcons.add(ic)
                                                if (isRowAmbientMinimized(uRow)) {
                                                    ambientOverflowIcons.add(ic)
                                                } else {
                                                    nonAmbientOverflowIcons.add(ic)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        lastLiveVisibleBottom = applyLiveKeyguardRowClipping(shelf, nssl)
                        if (visibleCount == 0 || overflowIcons.isEmpty() || lastVisibleBottom <= 0f) {
                            lastKgShelfCompactW = 0
                            lastKgShelfTargetY = 0f
                            keyguardShelfCompactWidth.remove(shelf)
                            keyguardShelfTargetY.remove(shelf)
                            clearPackedShelfIcons(shelf, iconsGroup, vs)
                            runCatching { cachedPublicMethod(shelf.javaClass, "setCanInteract", 1)?.invoke(shelf, false) }
                            if (shelf.visibility != View.INVISIBLE) shelf.visibility = View.INVISIBLE
                            if (shelf.alpha != 0f) shelf.alpha = 0f
                            AospPanelsBridge.releaseShelfBlur(shelf)
                            return
                        }
                        val targetShelfH = (48f * d + 0.5f).toInt()
                        val iconSize = (22f * d + 0.5f).toInt()
                        val iconGap = 0
                        val padH = (13f * d + 0.5f).toInt()
                        // marble NotificationShelf.java:660 -> mMaxIconsOnLockscreen = 3, max physical slots = 3 + 1 = 4 (114dp max width)
                        val (shownIcons, showDot) = selectAospShelfIconsAndDot(
                            nonAmbientIcons = nonAmbientOverflowIcons,
                            ambientIcons = ambientOverflowIcons,
                            maxSlots = 4,
                        )
                        val dotSize = (4f * d + 0.5f).toInt()
                        val slotCount = shownIcons.size + (if (showDot) 1 else 0)
                        val compactW = (padH * 2 + slotCount * iconSize).coerceAtLeast(targetShelfH)
                        keyguardShelfCompactWidth[shelf] = compactW
                        val dotView = getOrCreateOverflowDot(iconsGroup, shelf)
                        val ordered = ArrayList<View>(shownIcons.size + (if (showDot) 1 else 0))
                        ordered.addAll(shownIcons)
                        if (showDot) ordered.add(dotView)
                        for (idx in iconsGroup.childCount - 1 downTo 0) {
                            val ex = iconsGroup.getChildAt(idx) ?: continue
                            if (!ordered.contains(ex)) {
                                activePackedShelfIcons.remove(ex)
                                clearContinuousClippingOnIcon(ex)
                                iconsGroup.removeViewAt(idx)
                            }
                        }
                        ordered.forEach { childV ->
                            if (childV.visibility != View.VISIBLE) childV.visibility = View.VISIBLE
                            if (childV.alpha != 1f) childV.alpha = 1f
                            if (childV.translationX != 0f) childV.translationX = 0f
                            if (childV.translationY != 0f) childV.translationY = 0f
                            val curP = childV.parent
                            val sz = if (childV === dotView) dotSize else iconSize
                            if (curP !== iconsGroup) {
                                (curP as? ViewGroup)?.removeView(childV)
                                iconsGroup.addView(childV, ViewGroup.LayoutParams(sz, sz))
                            }
                        }
                        shelfPackedPlans[iconsGroup] = PackedShelfPlan(ordered, dotView, padH, iconSize, iconGap, dotSize, targetShelfH)
                        applyPackedShelfLayout(iconsGroup)
                        val gapPx = (4f * d + 0.5f).toInt().toFloat()
                        val liveCutoff = computeLiveKeyguardCutoff(shelf, nssl)
                        val targetPillY = lastVisibleBottom + gapPx
                        val livePillY = if (lastLiveVisibleBottom > 0f) minOf(lastLiveVisibleBottom, liveCutoff) + gapPx else targetPillY
                        val effPillY = livePillY
                        if ((cutoffBottom > 200f && effPillY > cutoffBottom + (28f * d + 0.5f).toInt()) ||
                            (screenH > 400f && effPillY + targetShelfH > screenH - (88f * d + 0.5f).toInt())
                        ) {
                            lastKgShelfCompactW = 0
                            lastKgShelfTargetY = 0f
                            keyguardShelfCompactWidth.remove(shelf)
                            keyguardShelfTargetY.remove(shelf)
                            clearPackedShelfIcons(shelf, iconsGroup, vs)
                            runCatching { cachedPublicMethod(shelf.javaClass, "setCanInteract", 1)?.invoke(shelf, false) }
                            if (shelf.visibility != View.INVISIBLE) shelf.visibility = View.INVISIBLE
                            if (shelf.alpha != 0f) shelf.alpha = 0f
                            AospPanelsBridge.releaseShelfBlur(shelf)
                            return
                        }
                        lastKgShelfCompactW = compactW
                        lastKgShelfTargetY = effPillY
                        keyguardShelfTargetY[shelf] = effPillY
                        vsHeightField?.setInt(vs, targetShelfH)
                        vsYField?.setFloat(vs, targetPillY)
                        if (shelf.translationY != effPillY) shelf.translationY = effPillY
                        val collapseShelfAlpha = if (latestLsAnimatingToCollapse) {
                            ((0.22f - latestLsCenterFraction) / 0.22f).coerceIn(0f, 1f)
                        } else {
                            1f
                        }
                        vsGoneField?.setBoolean(vs, false)
                        vsHiddenField?.setBoolean(vs, false)
                        setViewStateAlpha(vs, collapseShelfAlpha)
                        runCatching { shelfStateHasStableField?.setBoolean(vs, true) }
                        runCatching { shelfStateFirstViewField?.set(vs, firstOverflowRow) }
                        runCatching { cachedPublicMethod(shelf.javaClass, "setCanInteract", 1)?.invoke(shelf, true) }
                        runCatching { shelfSetHasStableMethod?.invoke(shelf, true) }
                        if (!shelf.hasOnClickListeners()) {
                            shelf.setOnClickListener { clickedView ->
                                if (isShelfOnKeyguard(clickedView) && (keyguardShelfCompactWidth[clickedView] ?: 0) > 0) {
                                    runCatching {
                                        val oplusCtrl = latestOplusLsShadeCtrlRef?.get()
                                        val gotoShadeLock = oplusCtrl?.let {
                                            cachedPublicMethod(it.javaClass, "gotoShadeLockState", 3)
                                        }
                                        if (oplusCtrl != null && gotoShadeLock != null) {
                                            gotoShadeLock.invoke(oplusCtrl, true, "shelfClick", 0f)
                                        } else {
                                            val lstc = latestLsShadeTransitionRef?.get()
                                            if (lstc != null) {
                                                val m2 = goToLockedShade2Method
                                                val m1 = goToLockedShade1Method
                                                if (m2 != null) {
                                                    m2.invoke(lstc, null, true)
                                                } else if (m1 != null) {
                                                    m1.invoke(lstc, *NULL_ONE_ARG)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        runCatching { findFieldInHierarchy(shelf.javaClass, "mHideBackground")?.setBoolean(shelf, false) }
                        if (shelf.visibility != View.VISIBLE) shelf.visibility = View.VISIBLE
                        if (shelf.alpha != collapseShelfAlpha) shelf.alpha = collapseShelfAlpha
                        (bgNormalField?.get(shelf) as? View)?.let { if (it.alpha != 1f) it.alpha = 1f }
                        if (iconsGroup.visibility != View.VISIBLE) iconsGroup.visibility = View.VISIBLE
                        if (iconsGroup.alpha != 1f) iconsGroup.alpha = 1f
                        syncShelfHorizontalAlignment(shelf)
                        styleShelfSurface(shelf)
                    }
                }

                fun syncVisibleRowShelfIcons(
                    shelf: View,
                    allowOverflow: Boolean = unlockedShelfOverflowActive[shelf] == true,
                    explicitShelfTop: Float? = unlockedShelfTargetTop[shelf],
                ): Int {
                    val iconsGroup = runCatching { shelfIconsField?.get(shelf) as? ViewGroup }.getOrNull() ?: return 0
                    val shelfVs = runCatching { getViewStateMethod?.invoke(shelf) }.getOrNull()
                    if (!allowOverflow || AospPanelsBridge.isFullQsOrEditorCoveringNotifications()) {
                        clearPackedShelfIcons(shelf, iconsGroup, shelfVs)
                        return 0
                    }
                    val nssl = shelf.parent as? ViewGroup ?: run {
                        clearPackedShelfIcons(shelf, iconsGroup, shelfVs)
                        return 0
                    }
                    return runCatching {
                        val density = shelf.resources.displayMetrics.density
                        val shelfH = (48f * density).roundToInt()
                        val shelfTop = explicitShelfTop
                            ?: (shelfVs?.let { runCatching { vsYField?.getFloat(it) }.getOrNull() })
                            ?: (if (shelf.y > 100f) shelf.y else (nssl.height - shelfH - (16f * density).roundToInt()).toFloat())
                        val tol = (4f * density).roundToInt().toFloat()
                        val enter46 = (46f * density).roundToInt()
                        val enter24 = (24f * density).roundToInt()
                        val enter160 = (160f * density).roundToInt()
                        val overflowCandidates = shelfCandidatesScratch.apply { clear() }
                        for (i in 0 until nssl.childCount) {
                            val child = nssl.getChildAt(i) ?: continue
                            if (child === shelf) continue
                            if (!isExpandableRowFast(child)) continue
                            val childCls = child.javaClass
                            val dismissedF: Field?
                            val removedF: Field?
                            val intrinsicM: Method?
                            if (childCls === overflowRowClass) {
                                dismissedF = overflowRowDismissedField
                                removedF = overflowRowRemovedField
                                intrinsicM = overflowRowIntrinsicHeightMethod
                            } else {
                                dismissedF = findFieldInHierarchy(childCls, "mDismissed")
                                removedF = findFieldInHierarchy(childCls, "mRemoved")
                                intrinsicM = cachedPublicMethod(childCls, "getIntrinsicHeight", 0)
                                if (overflowRowClass == null) {
                                    overflowRowClass = childCls
                                    overflowRowDismissedField = dismissedF
                                    overflowRowRemovedField = removedF
                                    overflowRowIntrinsicHeightMethod = intrinsicM
                                }
                            }
                            val dismissed = runCatching { dismissedF?.getBoolean(child) ?: false }.getOrDefault(false)
                            val removed = runCatching { removedF?.getBoolean(child) ?: false }.getOrDefault(false)
                            if (dismissed || removed) continue
                            val rvs = getViewStateMethod?.invoke(child)
                            val rGone = (rvs?.let { runCatching { vsGoneField?.getBoolean(it) }.getOrNull() }) ?: (child.visibility == View.GONE)
                            if (rGone) continue
                            val rY = (rvs?.let { runCatching { vsYField?.getFloat(it) }.getOrNull() }) ?: child.translationY
                            val rH = (runCatching {
                                (intrinsicM?.invoke(child) as? Number)?.toInt()
                            }.getOrNull() ?: (rvs?.let { runCatching { vsHeightField?.getInt(it) }.getOrNull() }) ?: child.height).coerceAtLeast(0)
                            val rHidden = (rvs?.let { runCatching { vsHiddenField?.getBoolean(it) }.getOrNull() })
                                ?: (child.visibility == View.INVISIBLE || child.alpha <= 0.05f)
                            // Match marble NotificationShelf.java:214-247: a card's icon enters NotificationShelf
                            // when NotificationShelf covers the card's header/icon transformation target (~46dp),
                            // NEVER duplicating the icon while the card's own header icon is clearly visible above the shelf!
                            val iconEnterOffset = minOf(enter46, (rH * 0.55f).toInt()).coerceAtLeast(enter24)
                            val entersShelf = (rH > 0 && rY + iconEnterOffset >= shelfTop - tol) ||
                                (rHidden && rY >= shelfTop - enter160)
                            if (!entersShelf) continue
                            overflowCandidates.add(rY to child)
                        }
                        if (overflowCandidates.isEmpty()) {
                            clearPackedShelfIcons(shelf, iconsGroup, shelfVs)
                            return@runCatching 0
                        }
                        if (overflowCandidates.size > 1) {
                            overflowCandidates.sortWith(PAIR_FIRST_FLOAT_COMPARATOR)
                        }
                        var firstOverflowRow: View? = null
                        val overflowIcons = shelfOverflowScratch.apply { clear() }
                        val nonAmbientOverflowIcons = shelfNonAmbientScratch.apply { clear() }
                        val ambientOverflowIcons = shelfAmbientScratch.apply { clear() }
                        for ((_, child) in overflowCandidates) {
                            if (firstOverflowRow == null) firstOverflowRow = child
                            forEachUnpackedRow(child) { uRow ->
                                val shelfIcon = resolvePackedShelfCloneIcon(uRow, shelf.context) ?: return@forEachUnpackedRow
                                if (!overflowIcons.contains(shelfIcon)) {
                                    overflowIcons.add(shelfIcon)
                                    if (isRowAmbientMinimized(uRow)) {
                                        ambientOverflowIcons.add(shelfIcon)
                                    } else {
                                        nonAmbientOverflowIcons.add(shelfIcon)
                                    }
                                }
                            }
                        }
                        if (overflowIcons.isEmpty()) {
                            clearPackedShelfIcons(shelf, iconsGroup, shelfVs)
                            return@runCatching 0
                        }
                        val iconSize = (22f * density).roundToInt()
                        val iconGap = 0
                        val padH = (13f * density).roundToInt()
                        val dotSize = (4f * density).roundToInt()
                        val min120 = (120f * density).roundToInt()
                        // marble Unlocked Shade NotificationShelf uses full card width (getWidth() = 328dp -> ~13 slots),
                        // NEVER an artificial 3- or 4-icon cutoff!
                        val pillWidth = shelf.width.takeIf { it > min120 }
                            ?: (nssl.width - (32f * density).roundToInt()).takeIf { it > min120 }
                            ?: (328f * density).roundToInt()
                        val maxSlots = ((pillWidth - padH * 2) / iconSize.coerceAtLeast(1)).coerceIn(4, 16)
                        val (shownIcons, showDot) = selectAospShelfIconsAndDot(
                            nonAmbientIcons = nonAmbientOverflowIcons,
                            ambientIcons = ambientOverflowIcons,
                            maxSlots = maxSlots,
                        )
                        val dotView = getOrCreateOverflowDot(iconsGroup, shelf)
                        val ordered = ArrayList<View>(shownIcons.size + (if (showDot) 1 else 0))
                        ordered.addAll(shownIcons)
                        if (showDot) ordered.add(dotView)
                        for (idx in iconsGroup.childCount - 1 downTo 0) {
                            val existing = iconsGroup.getChildAt(idx) ?: continue
                            if (!ordered.contains(existing)) {
                                activePackedShelfIcons.remove(existing)
                                clearContinuousClippingOnIcon(existing)
                                if (existing.alpha != 1f) existing.alpha = 1f
                                if (existing.translationX != 0f) existing.translationX = 0f
                                if (existing.translationY != 0f) existing.translationY = 0f
                                iconsGroup.removeViewAt(idx)
                            }
                        }
                        ordered.forEach { v ->
                            if (v.visibility != View.VISIBLE) v.visibility = View.VISIBLE
                            val sz = if (v === dotView) dotSize else iconSize
                            val curParent = v.parent
                            if (curParent !== iconsGroup) {
                                (curParent as? ViewGroup)?.removeView(v)
                                iconsGroup.addView(v, ViewGroup.LayoutParams(sz, sz))
                            }
                        }
                        if (shelfIconSizeField != null) {
                            shelfIconSizeField.setInt(iconsGroup, iconSize)
                        }
                        if (shelfVs != null) {
                            runCatching { shelfStateHasStableField?.setBoolean(shelfVs, true) }
                            runCatching { shelfStateFirstViewField?.set(shelfVs, firstOverflowRow) }
                        }
                        runCatching { shelfSetHasStableMethod?.invoke(shelf, true) }
                        shelfPackedPlans[iconsGroup] = PackedShelfPlan(ordered, dotView, padH, iconSize, iconGap, dotSize, shelfH)
                        applyPackedShelfLayout(iconsGroup)
                        overflowIcons.size
                    }.getOrDefault(0)
                }

                shelfClass.declaredMethods.filter {
                    it.name == "updateAppearance" ||
                        it.name == "updateIconAppearance" ||
                        it.name == "onFinishInflate" ||
                        it.name == "bind" ||
                        it.name.startsWith("updateResources")
                }.forEach { method ->
                    val isInitOrRes = method.name != "updateAppearance"
                    ModuleRuntime.hookFast("panels:cos17-shelf-style:${method.name}", method, XposedInterface.Hooker { chain ->
                        (chain.thisObject as? View)?.let { shelf ->
                            ensureUnlockedShelfFlags(shelf, force = isInitOrRes)
                            if (method.name == "updateAppearance" &&
                                AospPanelsBridge.isNotificationCardsEnabled() &&
                                isShelfOnKeyguard(shelf)
                            ) {
                                val compactW = keyguardShelfCompactWidth[shelf] ?: 0
                                val hideKg = compactW <= 0 ||
                                    countRenderableShelfIcons(shelf) == 0 ||
                                    AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                                    AospPanelsBridge.shouldSuppressNotificationStackDraw()
                                if (hideKg) {
                                    shelf.visibility = View.INVISIBLE
                                    shelf.alpha = 0f
                                } else {
                                    runCatching { findFieldInHierarchy(shelf.javaClass, "mHideBackground")?.setBoolean(shelf, false) }
                                    shelf.visibility = View.VISIBLE
                                    shelf.alpha = 1f
                                    runCatching {
                                        (shelfIconsField?.get(shelf) as? View)?.let {
                                            it.visibility = View.VISIBLE
                                            it.alpha = 1f
                                        }
                                    }
                                    syncShelfHorizontalAlignment(shelf)
                                }
                            }
                        }
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { shelf ->
                            ensureUnlockedShelfFlags(shelf, force = isInitOrRes)
                            if (method.name == "updateAppearance" &&
                                AospPanelsBridge.isNotificationCardsEnabled() &&
                                isShelfOnKeyguard(shelf)
                            ) {
                                val compactW = keyguardShelfCompactWidth[shelf] ?: 0
                                val hideKg = compactW <= 0 ||
                                    countRenderableShelfIcons(shelf) == 0 ||
                                    AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                                    AospPanelsBridge.shouldSuppressNotificationStackDraw()
                                val nsslParent = shelf.parent as? ViewGroup
                                if (hideKg) {
                                    runCatching { shelfSetHasStableMethod?.invoke(shelf, false) }
                                    shelf.visibility = View.INVISIBLE
                                    shelf.alpha = 0f
                                    if (nsslParent != null) {
                                        if (!latestLsAnimatingToExpand &&
                                            !latestLsCenterActive &&
                                            !isLockscreenCapsuleModeActive(nsslParent) &&
                                            !AospPanelsBridge.isFullQsOrEditorCoveringNotifications() &&
                                            !AospPanelsBridge.shouldSuppressNotificationStackDraw()
                                        ) {
                                            applyLiveKeyguardRowClipping(shelf, nsslParent)
                                        } else {
                                            for (idx in 0 until nsslParent.childCount) {
                                                val r = nsslParent.getChildAt(idx) ?: continue
                                                if (r === shelf || r.visibility == View.GONE) continue
                                                if (!isExpandableRowFast(r)) continue
                                                runCatching { setClipBottomMethod?.invoke(r, 0) }
                                            }
                                        }
                                    }
                                } else {
                                    runCatching { shelfSetHasStableMethod?.invoke(shelf, true) }
                                    runCatching { findFieldInHierarchy(shelf.javaClass, "mHideBackground")?.setBoolean(shelf, false) }
                                    val liveVisBot = if (nsslParent != null) applyLiveKeyguardRowClipping(shelf, nsslParent) else 0f
                                    val desiredPillY = if (nsslParent != null && liveVisBot > 0f) {
                                        val d = shelf.resources.displayMetrics.density
                                        val gapPx = (4f * d + 0.5f).toInt().toFloat()
                                        val liveCutoff = computeLiveKeyguardCutoff(shelf, nsslParent)
                                        minOf(liveVisBot, liveCutoff) + gapPx
                                    } else {
                                        keyguardShelfTargetY[shelf]
                                    }
                                    desiredPillY?.let { targetY ->
                                        keyguardShelfTargetY[shelf] = targetY
                                        lastKgShelfTargetY = targetY
                                        if (kotlin.math.abs(shelf.translationY - targetY) > 0.5f) {
                                            shelf.translationY = targetY
                                        }
                                    }
                                    shelf.visibility = View.VISIBLE
                                    shelf.alpha = 1f
                                    runCatching {
                                        (shelfIconsField?.get(shelf) as? View)?.let {
                                            it.visibility = View.VISIBLE
                                            it.alpha = 1f
                                        }
                                    }
                                    syncShelfHorizontalAlignment(shelf)
                                    styleShelfSurface(shelf)
                                }
                            } else if (method.name == "updateAppearance" &&
                                AospPanelsBridge.isNotificationCardsEnabled() &&
                                !isShelfOnKeyguard(shelf)
                            ) {
                                if (AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                                    (!AospPanelsBridge.isSplitShadeActive() && AospPanelsBridge.isMidQsExpansion() && AospPanelsBridge.currentQsExpansionFraction() > 0.18f)
                                ) {
                                    val noUnlockedShelf = unlockedShelfOverflowActive[shelf] != true
                                    if (noUnlockedShelf ||
                                        AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                                        (!AospPanelsBridge.isSplitShadeActive() && AospPanelsBridge.currentQsExpansionFraction() >= 0.45f)
                                    ) {
                                        if (shelf.visibility == View.VISIBLE) shelf.visibility = View.INVISIBLE
                                        if (shelf.alpha != 0f) shelf.alpha = 0f
                                    }
                                    if (noUnlockedShelf && setClipBottomMethod != null) {
                                        val nssl = shelf.parent as? ViewGroup
                                        if (nssl != null) {
                                            for (i in 0 until nssl.childCount) {
                                                val child = nssl.getChildAt(i) ?: continue
                                                if (child.visibility == View.GONE || child === shelf) continue
                                                if (!isExpandableRowFast(child)) continue
                                                val curClip = (runCatching { getClipBottomMethod?.invoke(child) as? Number }.getOrNull())?.toInt() ?: 0
                                                if (curClip > 0) runCatching { setClipBottomMethod.invoke(child, 0) }
                                                val rvs = runCatching { getViewStateMethod?.invoke(child) }.getOrNull()
                                                if (rvs != null && vsClipBottomField != null && runCatching { vsClipBottomField.getInt(rvs) }.getOrDefault(0) > 0) {
                                                    runCatching { vsClipBottomField.setInt(rvs, 0) }
                                                }
                                            }
                                        }
                                    }
                                    return@let
                                }
                                syncShelfHorizontalAlignment(
                                    shelf,
                                    explicitCompactWidth = if (latestLsAnimatingToExpand && lastKgShelfCompactW > 0) {
                                        val fullW = shelf.width.takeIf { it > dp(shelf, 120f) } ?: dp(shelf, 328f)
                                        val t = aospStandardInterpolator.getInterpolation(latestLsCenterFraction.coerceIn(0f, 1f))
                                        (lastKgShelfCompactW + (fullW - lastKgShelfCompactW) * t).roundToInt()
                                    } else null
                                )
                                val allowOverflow = unlockedShelfOverflowActive[shelf] == true
                                val activeTop = unlockedShelfTargetTop[shelf] ?: unlockedShelfEffectiveTop[shelf]
                                val packedCount = syncVisibleRowShelfIcons(
                                    shelf,
                                    allowOverflow = allowOverflow,
                                    explicitShelfTop = activeTop,
                                )
                                val shelfVs = runCatching { getViewStateMethod?.invoke(shelf) }.getOrNull()
                                val shadeExp = AospPanelsBridge.currentShadeExpansionFraction()
                                val shelfFade = computeUnlockedShelfFade(shadeExp)
                                val hasShelfOverflow = allowOverflow &&
                                    packedCount > 0 &&
                                    countRenderableShelfIcons(shelf) > 0 &&
                                    !isQsCoveringNotificationStack(shelf.parent as? View)
                                if (!hasShelfOverflow) {
                                    val iconsGroup = runCatching { shelfIconsField?.get(shelf) as? ViewGroup }.getOrNull()
                                    clearPackedShelfIcons(shelf, iconsGroup, shelfVs)
                                    runCatching { shelfSetHasStableMethod?.invoke(shelf, false) }
                                    shelf.visibility = View.INVISIBLE
                                    shelf.alpha = 0f
                                    val nssl = shelf.parent as? ViewGroup
                                    if (nssl != null && setClipBottomMethod != null) {
                                        val restoreAlpha = if (shadeExp >= 0.98f) 1f else shelfFade
                                        for (i in 0 until nssl.childCount) {
                                            val child = nssl.getChildAt(i) ?: continue
                                            if (child.visibility == View.GONE || child === shelf) continue
                                            if (!isExpandableRowFast(child)) continue
                                            if (shelfFadedSliverRows.remove(child) == true) {
                                                if (child.alpha < restoreAlpha) child.alpha = restoreAlpha
                                                val rvs = runCatching { getViewStateMethod?.invoke(child) }.getOrNull()
                                                if (rvs != null) {
                                                    runCatching { vsHiddenField?.setBoolean(rvs, false) }
                                                    if ((getViewStateAlpha(rvs) ?: 0f) < restoreAlpha) setViewStateAlpha(rvs, restoreAlpha)
                                                }
                                            }
                                            val curClip = (runCatching { getClipBottomMethod?.invoke(child) as? Number }.getOrNull())?.toInt() ?: 0
                                            if (curClip > 0) {
                                                runCatching { setClipBottomMethod.invoke(child, 0) }
                                            }
                                        }
                                    }
                                } else {
                                    val effTop = unlockedShelfEffectiveTop[shelf] ?: unlockedShelfTargetTop[shelf]
                                    if (effTop != null && kotlin.math.abs(shelf.translationY - effTop) > 0.5f) {
                                        shelf.translationY = effTop
                                        if (shelfVs != null) runCatching { vsYField?.setFloat(shelfVs, effTop) }
                                    }
                                    if (shelfFade <= 0.01f) {
                                        if (shelfVs != null) {
                                            runCatching { vsHiddenField?.setBoolean(shelfVs, true) }
                                            setViewStateAlpha(shelfVs, 0f)
                                        }
                                        runCatching { shelfSetHasStableMethod?.invoke(shelf, false) }
                                        shelf.visibility = View.INVISIBLE
                                        shelf.alpha = 0f
                                    } else {
                                        runCatching { findFieldInHierarchy(shelf.javaClass, "mHideBackground")?.setBoolean(shelf, false) }
                                        if (shelfVs != null) {
                                            runCatching { vsGoneField?.setBoolean(shelfVs, false) }
                                            runCatching { vsHiddenField?.setBoolean(shelfVs, false) }
                                            setViewStateAlpha(shelfVs, shelfFade)
                                        }
                                        shelf.visibility = View.VISIBLE
                                        shelf.alpha = shelfFade
                                        (bgNormalField?.get(shelf) as? View)?.let { if (it.alpha != 1f) it.alpha = 1f }
                                        runCatching {
                                            (shelfIconsField?.get(shelf) as? View)?.let {
                                                it.visibility = View.VISIBLE
                                                if (it.alpha != 1f) it.alpha = 1f
                                            }
                                        }
                                        styleShelfSurface(shelf)
                                    }
                                    val nsslParent = shelf.parent as? ViewGroup
                                    if (nsslParent != null) {
                                        val activeShelfTop = effTop ?: shelf.translationY
                                        val clipEdge = activeShelfTop - dp(shelf, 2f)
                                        val suppressCutoff = clipEdge - dp(shelf, 6f)
                                        for (i in 0 until nsslParent.childCount) {
                                            val row = nsslParent.getChildAt(i) ?: continue
                                            if (row === shelf || row.visibility == View.GONE) continue
                                            if (!isExpandableRowFast(row)) continue
                                            val rvs = runCatching { getViewStateMethod?.invoke(row) }.getOrNull()
                                            val rY = (rvs?.let { runCatching { vsYField?.getFloat(it) }.getOrNull() }) ?: row.translationY
                                            val rH = ((rvs?.let { runCatching { vsHeightField?.getInt(it) }.getOrNull() }) ?: row.height).coerceAtLeast(0)
                                            val liveY = row.translationY
                                            val liveH = ((runCatching { (cachedPublicMethod(row.javaClass, "getActualHeight", 0)?.invoke(row) as? Number)?.toInt() }.getOrNull()) ?: rH).coerceAtLeast(0)
                                            if (rY >= suppressCutoff) {
                                                if (rvs != null) {
                                                    runCatching { vsHiddenField?.setBoolean(rvs, true) }
                                                    setViewStateAlpha(rvs, 0f)
                                                }
                                            } else if (rvs != null) {
                                                val restoreAlpha = if (shadeExp >= 0.98f) 1f else shelfFade.coerceAtLeast(0.01f)
                                                if (shelfFadedSliverRows.containsKey(row)) {
                                                    runCatching { vsHiddenField?.setBoolean(rvs, false) }
                                                    if ((getViewStateAlpha(rvs) ?: 0f) < restoreAlpha) setViewStateAlpha(rvs, restoreAlpha)
                                                }
                                                if (rH > 0) {
                                                    val targetClip = if (rY + rH > clipEdge) (rY + rH - clipEdge).toInt().coerceIn(0, rH) else 0
                                                    runCatching { vsClipBottomField?.setInt(rvs, targetClip) }
                                                }
                                            }
                                            if (liveY >= suppressCutoff) {
                                                shelfFadedSliverRows[row] = true
                                                if (row.alpha != 0f) row.alpha = 0f
                                                if (setClipBottomMethod != null && liveH > 0) {
                                                    runCatching { setClipBottomMethod.invoke(row, liveH) }
                                                }
                                            } else {
                                                if (shelfFadedSliverRows.remove(row) == true) {
                                                    val restoreAlpha = if (shadeExp >= 0.98f) 1f else shelfFade.coerceAtLeast(0.01f)
                                                    if (row.alpha < restoreAlpha) row.alpha = restoreAlpha
                                                }
                                                if (setClipBottomMethod != null && liveH > 0) {
                                                    val liveClip = if (liveY + liveH > clipEdge) (liveY + liveH - clipEdge).toInt().coerceIn(0, liveH) else 0
                                                    runCatching { setClipBottomMethod.invoke(row, liveClip) }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (AospPanelsBridge.isNotificationCardsEnabled()) {
                                (runCatching { shelfIconsField?.get(shelf) as? ViewGroup }.getOrNull())?.let { iconsVg ->
                                    if (shelfPackedPlans.containsKey(iconsVg)) {
                                        applyPackedShelfLayout(iconsVg)
                                    }
                                }
                                if (isShelfOnKeyguard(shelf)) {
                                    val compactW = keyguardShelfCompactWidth[shelf] ?: 0
                                    if (compactW <= 0 || countRenderableShelfIcons(shelf) == 0) {
                                        shelf.visibility = View.INVISIBLE
                                        shelf.alpha = 0f
                                    } else {
                                        styleShelfSurface(shelf)
                                    }
                                } else {
                                    if (unlockedShelfOverflowActive[shelf] != true || countRenderableShelfIcons(shelf) == 0) {
                                        shelf.visibility = View.INVISIBLE
                                        shelf.alpha = 0f
                                    } else {
                                        styleShelfSurface(shelf)
                                    }
                                }
                            }
                        }
                        res
                    })
                }

                // Restore AOSP NotificationShelf capsule on Unlocked Shade (!isOnKeyguard) while keeping Keyguard untouched
                Reflect.findClassIfExists(
                    "com.oplus.systemui.notification.row.OplusShelfExImpl",
                    loader
                )?.let { shelfExClass ->
                    val topClipMethod = shelfExClass.declaredMethods.firstOrNull {
                        it.name == "updateNotificationTopClip" && it.parameterCount == 3
                    }?.apply { isAccessible = true }

                    shelfExClass.declaredMethods.firstOrNull {
                        it.name == "tryForceDisableFeature" && it.parameterCount == 2
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-shelf-keep-enabled", method, XposedInterface.Hooker { chain ->
                            val shelf = chain.getArg(0) as? View
                            if (AospPanelsBridge.isNotificationCardsEnabled() && shelf != null) {
                                (chain.getArg(1) as? View)?.let { icons ->
                                    if (icons.visibility != View.VISIBLE) icons.visibility = View.VISIBLE
                                }
                                return@Hooker null
                            }
                            chain.proceed()
                        })
                    }

                    shelfExClass.declaredMethods.firstOrNull {
                        it.name == "updateAppearanceJustClipChildren" && it.parameterCount == 6
                    }?.let { method ->
                        var clipNsslAlgoField: Field? = null
                        var clipAlgoExtField: Field? = null
                        var clipDrawStartMethod: Method? = null
                        var clipAlgoResolved = false
                        var clipRowClass: Class<*>? = null
                        var clipRowNeedsMethod: Method? = null
                        ModuleRuntime.hookFast("panels:cos17-shelf-aosp-appearance", method, XposedInterface.Hooker { chain ->
                            val shelf = chain.getArg(0) as? View
                            val nssl = chain.getArg(1) as? ViewGroup
                            val ambient = chain.getArg(2)
                            if (AospPanelsBridge.isNotificationCardsEnabled() &&
                                shelf != null && nssl != null && ambient != null
                            ) {
                                if (AospPanelsBridge.isFullQsOrEditorCoveringNotifications()) {
                                    if (shelf.visibility == View.VISIBLE) shelf.visibility = View.INVISIBLE
                                    if (shelf.alpha != 0f) shelf.alpha = 0f
                                    return@Hooker false
                                }
                                if (!isShelfOnKeyguard(shelf, ambient) || (keyguardShelfCompactWidth[shelf] ?: 0) > 0) {
                                    if (lastNsslRef?.get() !== nssl) {
                                        lastNsslRef = WeakReference(nssl)
                                    }
                                    ensureUnlockedShelfFlags(shelf)
                                    if (!(AospPanelsBridge.isMidQsExpansion() &&
                                            AospPanelsBridge.currentQsExpansionFraction() >= 0.45f &&
                                            !AospPanelsBridge.isSplitShadeActive())
                                    ) {
                                        runCatching {
                                            if (!clipAlgoResolved) {
                                                clipNsslAlgoField = findFieldInHierarchy(nssl.javaClass, "mStackScrollAlgorithm")
                                                val algoSample = clipNsslAlgoField?.get(nssl)
                                                if (algoSample != null) {
                                                    clipAlgoExtField = findFieldInHierarchy(algoSample.javaClass, "mExt")
                                                    val extSample = clipAlgoExtField?.get(algoSample)
                                                    if (extSample != null) {
                                                        clipDrawStartMethod = cachedPublicMethod(extSample.javaClass, "calculateNotificationStackDrawStart", 2)
                                                    }
                                                }
                                                clipAlgoResolved = true
                                            }
                                            val algo = clipNsslAlgoField?.get(nssl)
                                            val algoExt = if (algo != null) clipAlgoExtField?.get(algo) else null
                                            val drawStart = if (algoExt != null) {
                                                (clipDrawStartMethod?.invoke(algoExt, nssl, ambient) as? Number)?.toFloat() ?: 0f
                                            } else {
                                                0f
                                            }
                                            val self = chain.thisObject
                                            if (self != null && topClipMethod != null) {
                                                for (i in 0 until nssl.childCount) {
                                                    val child = nssl.getChildAt(i) ?: continue
                                                    if (child.visibility == View.GONE || child === shelf) continue
                                                    val cCls = child.javaClass
                                                    val needsM = if (cCls === clipRowClass) {
                                                        clipRowNeedsMethod
                                                    } else {
                                                        cachedPublicMethod(cCls, "needsClippingToShelf", 0).also { found ->
                                                            if (clipRowClass == null && found != null) {
                                                                clipRowClass = cCls
                                                                clipRowNeedsMethod = found
                                                            }
                                                        }
                                                    }
                                                    val needsClip = (needsM?.invoke(child) as? Boolean) ?: false
                                                    if (needsClip) {
                                                        topClipMethod.invoke(self, child, drawStart, false)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    (shelfIconsField?.get(shelf) as? View)?.let { icons ->
                                        if (icons.visibility != View.VISIBLE) icons.visibility = View.VISIBLE
                                    }
                                    return@Hooker false
                                }
                            }
                            chain.proceed()
                        })
                    }
                }

                // Restore AOSP getShelfStart = (stackEndHeight - marginBottom) - 48dp ONLY when rows actually overflow stackEnd;
                // when all rows already fit above stackEnd (unfull drawer), place shelf below rows so zero cards get clipped!
                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmExImpl",
                    loader
                )?.let { algoExClass ->
                    val algoOnKeyguard = ThreadLocal<Boolean>()
                    var cachedDensity = 4.0f
                    var cachedNsslHeight = 3168

                    var lastAmbientRef: WeakReference<Any>? = null
                    var cachedStackEnd = 3000f
                    var cachedMarginBottom = 0

                    // Guard NotificationShelf draw/dispatchDraw so it NEVER paints over Full QS or Edit Tiles footer
                    listOf("draw", "dispatchDraw").forEach { drawName ->
                        var cls: Class<*>? = shelfClass
                        var m: Method? = null
                        while (cls != null && m == null) {
                            m = cls.declaredMethods.firstOrNull {
                                it.name == drawName && it.parameterCount == 1 && it.parameterTypes[0] == android.graphics.Canvas::class.java
                            }
                            cls = cls.superclass
                        }
                        if (m != null && m.declaringClass == shelfClass) {
                            ModuleRuntime.hookFast("panels:cos17-shelf-qs-draw-guard:$drawName", m, XposedInterface.Hooker { chain ->
                                val shelf = chain.thisObject as? View
                                if (shelf != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                    if (isShelfOnKeyguard(shelf)) {
                                        val screenHPx = shelf.resources.displayMetrics.heightPixels
                                        val shelfBot = shelf.top + shelf.translationY + (if (shelf.height > 0) shelf.height else dp(shelf, 48f))
                                        val inBottomShortcutZone = screenHPx > 400 && shelfBot > (screenHPx - dp(shelf, 88f))
                                        val capsuleNow = (shelf.parent as? ViewGroup)?.let { isLockscreenCapsuleModeActive(it) } ?: latestLsCapsuleActive
                                        if ((keyguardShelfCompactWidth[shelf] ?: 0) <= 0 ||
                                            inBottomShortcutZone ||
                                            capsuleNow ||
                                            countRenderableShelfIcons(shelf) == 0 ||
                                            AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                                            AospPanelsBridge.shouldSuppressNotificationStackDraw()
                                        ) {
                                            if (shelf.visibility == View.VISIBLE) shelf.visibility = View.INVISIBLE
                                            if (shelf.alpha > 0f) shelf.alpha = 0f
                                            AospPanelsBridge.releaseShelfBlur(shelf)
                                            return@Hooker null
                                        }
                                        (runCatching { shelfIconsField?.get(shelf) as? ViewGroup }.getOrNull())?.let { iconsVg ->
                                            if (shelfPackedPlans.containsKey(iconsVg)) {
                                                applyPackedShelfLayout(iconsVg)
                                            }
                                        }
                                    } else {
                                        if (unlockedShelfOverflowActive[shelf] != true ||
                                            computeUnlockedShelfFade(AospPanelsBridge.currentShadeExpansionFraction()) <= 0.01f ||
                                            countRenderableShelfIcons(shelf) == 0 ||
                                            isQsCoveringNotificationStack(shelf.parent as? View)
                                        ) {
                                            if (shelf.visibility == View.VISIBLE) shelf.visibility = View.INVISIBLE
                                            if (shelf.alpha > 0f) shelf.alpha = 0f
                                            AospPanelsBridge.releaseShelfBlur(shelf)
                                            return@Hooker null
                                        }
                                    }
                                }
                                chain.proceed()
                            })
                        }
                    }

                    Reflect.findClassIfExists(
                        "com.oplus.systemui.notification.stackednotification.OplusStackedNotificationExImpl",
                        loader
                    )?.let { stackedExCls ->
                        stackedExCls.declaredMethods.firstOrNull {
                            it.name == "updateShelfStateForStackedNotification" && it.parameterCount == 3
                        }?.let { method ->
                            ModuleRuntime.hookFast("panels:cos17-shelf-no-stacked-clobber", method, XposedInterface.Hooker { chain ->
                                if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                                val ambient = chain.getArg(1) ?: return@Hooker null
                                ensureAmbientFields(ambient)
                                if (ambSbStateField?.getInt(ambient) == 0 &&
                                    ambExpansionChangingField?.getBoolean(ambient) == true &&
                                    AospPanelsBridge.isCombinedQsEnabled() && !AospPanelsBridge.isSplitShadeActive() &&
                                    AospPanelsBridge.currentQsExpansionFraction() <= 0.02f
                                ) {
                                    // NSSL's next pass zeros row alpha below its provisional, shrinking shelf.
                                    // Defer that cutoff to afterResetViewStates, which places the shelf and
                                    // clips rows together. Only change the pending state, not the live view.
                                    val state = getViewStateMethod?.invoke(chain.getArg(0))
                                    if (state != null) vsHiddenField?.setBoolean(state, true)
                                }
                                null
                            })
                        }
                        stackedExCls.declaredMethods.firstOrNull {
                            it.name == "updateStackedStateForChildren" && it.parameterCount == 4
                        }?.let { method ->
                            ModuleRuntime.hookFast("panels:cos17-group-no-stacked-children", method, XposedInterface.Hooker { chain ->
                                if (AospPanelsBridge.isNotificationCardsEnabled()) {
                                    runCatching {
                                        val childVs = chain.getArg(1)
                                        val vsEx = if (childVs != null) getObjectFieldInHierarchy(childVs, "mExpandableViewStateEx") else null
                                        if (vsEx != null) {
                                            cachedPublicMethod(vsEx.javaClass, "setNotificationStackedProgress", 1)?.invoke(vsEx, 0f)
                                        }
                                    }
                                    return@Hooker null
                                }
                                chain.proceed()
                            })
                        }
                    }

                    algoExClass.declaredMethods.firstOrNull {
                        it.name == "beforeResetViewStates"
                    }?.let { method ->
                        val paramCount = method.parameterCount
                        val ambientIndex = method.parameterTypes.indexOfFirst { it.simpleName.endsWith("AmbientState") }
                        ModuleRuntime.hookFast("panels:cos17-algo-before-reset", method, XposedInterface.Hooker { chain ->
                            val ambient = if (ambientIndex >= 0) {
                                chain.getArg(ambientIndex)
                            } else {
                                chain.args.firstOrNull { it != null && cachedSimpleName(it.javaClass).endsWith("AmbientState") }
                            }
                            val onKg = if (ambient != null) {
                                if (lastAmbientRef?.get() !== ambient) lastAmbientRef = WeakReference(ambient)
                                isAmbientOnKeyguard(ambient).also { algoOnKeyguard.set(it) }
                            } else {
                                algoOnKeyguard.get()
                            }
                            val nssl = if (paramCount >= 1) chain.getArg(0) as? ViewGroup else null
                            if (nssl != null) {
                                if (lastNsslRef?.get() !== nssl) lastNsslRef = WeakReference(nssl)
                                cachedDensity = nssl.resources.displayMetrics.density
                                val h = nssl.height
                                cachedNsslHeight = if (h > 0) h else nssl.resources.displayMetrics.heightPixels
                                if (AospPanelsBridge.isNotificationCardsEnabled()) {
                                    for (idx in 0 until nssl.childCount) {
                                        val child = nssl.getChildAt(idx) ?: continue
                                        if (!isExpandableRowFast(child)) continue
                                        val wasSuppressed = keyguardOverflowSuppressedRows.remove(child) == true
                                        if (wasSuppressed || onKg) {
                                            runCatching { setClipBottomMethod?.invoke(child, 0) }
                                        }
                                        if (child.visibility == View.INVISIBLE) {
                                            val dismissed = runCatching {
                                                findFieldInHierarchy(child.javaClass, "mDismissed")?.getBoolean(child) ?: false
                                            }.getOrDefault(false)
                                            val removed = runCatching {
                                                findFieldInHierarchy(child.javaClass, "mRemoved")?.getBoolean(child) ?: false
                                            }.getOrDefault(false)
                                            val rvs = runCatching { getViewStateMethod?.invoke(child) }.getOrNull()
                                            val rGone = (rvs?.let { runCatching { vsGoneField?.getBoolean(it) }.getOrNull() }) ?: false
                                            if (!dismissed && !removed && !rGone) {
                                                child.visibility = View.VISIBLE
                                            }
                                        }
                                    }
                                }
                            }
                            chain.proceed()
                        })
                    }

                    algoExClass.declaredMethods.firstOrNull {
                        it.name == "afterResetViewStates" && it.parameterCount == 3
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-algo-shelf-kg-track", method, XposedInterface.Hooker { chain ->
                            val nssl = chain.getArg(0)
                            val ambient = chain.getArg(2)
                            if (ambient != null && lastAmbientRef?.get() !== ambient) lastAmbientRef = WeakReference(ambient)
                            val onKg = isAmbientOnKeyguard(ambient)
                            algoOnKeyguard.set(onKg)
                            if (nssl is ViewGroup) {
                                if (lastNsslRef?.get() !== nssl) lastNsslRef = WeakReference(nssl)
                                cachedDensity = nssl.resources.displayMetrics.density
                                val h = nssl.height
                                cachedNsslHeight = if (h > 0) h else nssl.resources.displayMetrics.heightPixels
                            }
                            val res = chain.proceed()
                            if (AospPanelsBridge.isNotificationCardsEnabled() && nssl is ViewGroup) {
                                suppressOplusCloseAllView(nssl)
                            }
                            if (AospPanelsBridge.isNotificationCardsEnabled() &&
                                onKg &&
                                nssl is ViewGroup
                            ) {
                                runCatching {
                                    for (i in 0 until nssl.childCount) {
                                        val child = nssl.getChildAt(i) ?: continue
                                        if (cachedSimpleName(child.javaClass).endsWith("NotificationShelf")) {
                                            ensureUnlockedShelfFlags(child)
                                            val vs = getViewStateMethod?.invoke(child) ?: continue
                                            syncKeyguardOverflowShelf(child, nssl, vs)
                                        }
                                    }
                                }
                            } else if (AospPanelsBridge.isNotificationCardsEnabled() &&
                                !onKg &&
                                nssl is ViewGroup
                            ) {
                                runCatching {
                                    if (keyguardOverflowSuppressedRows.isNotEmpty()) {
                                        val suppressedSnapshot = synchronized(keyguardOverflowSuppressedRows) {
                                            keyguardOverflowSuppressedRows.keys.toList().also { keyguardOverflowSuppressedRows.clear() }
                                        }
                                        for (sRow in suppressedSnapshot) {
                                            val srvs = getViewStateMethod?.invoke(sRow)
                                            if (srvs != null) {
                                                runCatching { vsClipBottomField?.setInt(srvs, 0) }
                                                runCatching { vsHiddenField?.setBoolean(srvs, false) }
                                                setViewStateAlpha(srvs, 1f)
                                            }
                                            runCatching { setClipBottomMethod?.invoke(sRow, 0) }
                                            if (sRow.visibility == View.INVISIBLE) sRow.visibility = View.VISIBLE
                                            if (sRow.alpha < 1f) sRow.alpha = 1f
                                        }
                                    }
                                    val tol = 4f * cachedDensity
                                    val absStackEnd = resolveUnlockedAbsStackEnd(nssl, ambient, cachedStackEnd, cachedNsslHeight, cachedDensity)
                                    val shadeExp = AospPanelsBridge.currentShadeExpansionFraction()
                                    val qsExp = AospPanelsBridge.currentQsExpansionFraction()
                                    val shelfFade = computeUnlockedShelfFade(shadeExp)
                                    val qsCovering = isQsCoveringNotificationStack(nssl, ambient)
                                    if (qsCovering && (AospPanelsBridge.isFullQsOrEditorCoveringNotifications() ||
                                            (qsExp >= 0.55f && !isNsslInSplitShade(nssl, ambient)))
                                    ) {
                                        for (i in 0 until nssl.childCount) {
                                            val child = nssl.getChildAt(i) ?: continue
                                            if (cachedSimpleName(child.javaClass).endsWith("NotificationShelf")) {
                                                unlockedShelfOverflowActive[child] = false
                                                if (child.visibility == View.VISIBLE) child.visibility = View.INVISIBLE
                                                if (child.alpha != 0f) child.alpha = 0f
                                                val svs = getViewStateMethod?.invoke(child)
                                                if (svs != null) {
                                                    runCatching { vsHiddenField?.setBoolean(svs, true) }
                                                    setViewStateAlpha(svs, 0f)
                                                }
                                            } else if (isExpandableRowFast(child) && child.visibility != View.GONE) {
                                                val rvs = getViewStateMethod?.invoke(child)
                                                if (rvs != null && vsClipBottomField != null && runCatching { vsClipBottomField.getInt(rvs) }.getOrDefault(0) > 0) {
                                                    runCatching { vsClipBottomField.setInt(rvs, 0) }
                                                }
                                                if (setClipBottomMethod != null) {
                                                    val curClip = (runCatching { getClipBottomMethod?.invoke(child) as? Number }.getOrNull())?.toInt() ?: 0
                                                    if (curClip > 0) runCatching { setClipBottomMethod.invoke(child, 0) }
                                                }
                                            }
                                        }
                                        return@runCatching
                                    }
                                    val effMargin = resolveUnlockedStackBottomMargin(nssl, ambient, cachedMarginBottom, cachedDensity)
                                    val rawOverflow = !qsCovering && doesUnlockedStackOverflow(nssl, ambient, absStackEnd, 0, tol)
                                    val targetShelfH = dp(nssl, 48f)
                                    val maxShelfTop = (absStackEnd - effMargin) - targetShelfH
                                    val liveTopPad = runCatching {
                                        if (ambient != null) {
                                            ensureAmbientFields(ambient)
                                            (ambTopPadField?.get(ambient) as? Number)?.toFloat()
                                        } else null
                                    }.getOrNull() ?: 0f
                                    val baseTopPad = resolveUnlockedBaseTopPad(nssl, ambient, liveTopPad, cachedDensity)
                                    val liveStackY = runCatching {
                                        if (ambient != null) {
                                            ensureAmbientFields(ambient)
                                            (ambStackYField?.get(ambient) as? Number)?.toFloat()
                                        } else null
                                    }.getOrNull() ?: liveTopPad
                                    val restingRelShelfTop = (maxShelfTop - baseTopPad).coerceAtLeast(dp(nssl, 120f).toFloat())
                                    // Match marble AOSP NotificationStackScrollLayout.java:694-705:
                                    // - At rest (shadeExp >= 0.99f), NotificationShelf stays anchored to maxShelfTop unless a
                                    //   hidden trailing SectionHeader (e.g., "Silent" whose rows are all in shelf) would leave
                                    //   a ~280px blank gap above the shelf, in which case compact smoothly to stableVisibleBottom.
                                    // - During pull-down / swipe-up collapse (shadeExp < 0.99f), NotificationShelf translates rigidly 1:1 with liveStackY.
                                    // - During Lockscreen -> Locked Shade drag-down (latestLsAnimatingToExpand), smoothly lerp Y and width from Lockscreen pill!
                                    val stackLockedShelfTop = if (shadeExp >= 0.99f && !latestLsAnimatingToExpand) {
                                        maxShelfTop
                                    } else {
                                        (liveStackY + restingRelShelfTop).coerceIn(dp(nssl, 48f).toFloat(), maxShelfTop)
                                    }
                                    val liveShelfTop = if (latestLsAnimatingToExpand && lastKgShelfCompactW > 0 && lastKgShelfTargetY > 0f) {
                                        val t = aospStandardInterpolator.getInterpolation(latestLsCenterFraction.coerceIn(0f, 1f))
                                        lastKgShelfTargetY + (maxShelfTop - lastKgShelfTargetY) * t
                                    } else {
                                        stackLockedShelfTop
                                    }

                                    var shelfChild: View? = null
                                    for (i in 0 until nssl.childCount) {
                                        val child = nssl.getChildAt(i) ?: continue
                                        if (cachedSimpleName(child.javaClass).endsWith("NotificationShelf")) {
                                            shelfChild = child
                                            break
                                        }
                                    }

                                    // Evaluate SectionHeaderViews & detect hidden trailing headers against liveShelfTop
                                    // so compactShelfTop closes any blank hole left by a hidden "Silent" SectionHeaderView.
                                    val headerStackBottom = if (rawOverflow) (liveShelfTop - dp(nssl, 2f)) else (liveStackY + (absStackEnd - baseTopPad))
                                    var stableVisibleBottom = -1f
                                    var partialSectionReveal = -1f
                                    var blockedByHiddenHeader = false
                                    for (i in 0 until nssl.childCount) {
                                        val child = nssl.getChildAt(i) ?: continue
                                        val simple = cachedSimpleName(child.javaClass)
                                        if (simple.contains("SectionHeader")) {
                                            val vs = getViewStateMethod?.invoke(child)
                                            val vsGone = vs?.let { vsGoneField?.getBoolean(it) } ?: (child.visibility == View.GONE)
                                            val vsHidden = vs?.let { vsHiddenField?.getBoolean(it) } ?: false
                                            val algoAlpha = (vs?.let { getViewStateAlpha(it) } ?: child.alpha).coerceIn(0f, 1f)
                                            val wasKgHidden = keyguardHiddenHeaders[child] == true
                                            val hdrY = (vs?.let { vsYField?.getFloat(it) } ?: child.translationY)
                                            val hdrH = ((vs?.let { vsHeightField?.getInt(it) } ?: child.height)).coerceAtLeast(0)
                                            var secReveal = 0f
                                            if (!vsGone && !vsHidden && hdrY + hdrH <= headerStackBottom + tol) {
                                                for (nextIdx in (i + 1) until nssl.childCount) {
                                                    val nextChild = nssl.getChildAt(nextIdx) ?: continue
                                                    if (nextChild.visibility == View.GONE) continue
                                                    val nextSimple = cachedSimpleName(nextChild.javaClass)
                                                    if (nextSimple.contains("SectionHeader") || nextSimple.endsWith("FooterView")) {
                                                        break
                                                    }
                                                    if (!isCustomOrExpandableRowFast(nextChild)) continue
                                                    val nvs = getViewStateMethod?.invoke(nextChild)
                                                    val nGone = nvs?.let { vsGoneField?.getBoolean(it) } ?: false
                                                    if (nGone) continue
                                                    val nY = (nvs?.let { vsYField?.getFloat(it) } ?: nextChild.translationY)
                                                    val peekPx = headerStackBottom - nY
                                                    if (peekPx > dp(child, 6f)) {
                                                        secReveal = ((peekPx - dp(child, 6f)) / dp(child, 14f).toFloat()).coerceIn(0f, 1f)
                                                        break
                                                    }
                                                }
                                            }
                                            val pullAlpha = if (shadeExp >= 0.98f) {
                                                1f
                                            } else if (AospPanelsBridge.isSplitShadeActive()) {
                                                ((shadeExp - 0.39f) / 0.27f).coerceIn(0f, 1f)
                                            } else {
                                                AospPanelsBridge.portraitQsPullAlpha(shadeExp)
                                            }
                                            val baseDesired = if (latestLsAnimatingToExpand) {
                                                ((latestLsCenterFraction - 0.60f) / 0.40f).coerceIn(0f, 1f)
                                            } else if (wasKgHidden) {
                                                pullAlpha
                                            } else {
                                                minOf(algoAlpha, pullAlpha)
                                            }
                                            val hdrAlpha = if (secReveal <= 0f || vsGone || vsHidden) 0f else (baseDesired * secReveal)
                                            if (wasKgHidden && shadeExp >= 0.35f) {
                                                keyguardHiddenHeaders[child] = false
                                            }
                                            val contents = getObjectFieldInHierarchy(child, "mContents") as? View
                                            if (hdrAlpha <= 0.01f) {
                                                contents?.alpha = 0f
                                                child.alpha = 0f
                                                if (vs != null) setViewStateAlpha(vs, 0f)
                                                if (!vsGone && rawOverflow && hdrY < liveShelfTop + tol) {
                                                    blockedByHiddenHeader = true
                                                }
                                            } else {
                                                if (contents?.visibility == View.INVISIBLE) {
                                                    contents.visibility = View.VISIBLE
                                                }
                                                if ((contents?.alpha ?: 1f) < 1f) {
                                                    contents?.alpha = 1f
                                                }
                                                if (vs != null) setViewStateAlpha(vs, hdrAlpha)
                                                child.alpha = hdrAlpha
                                                if (rawOverflow && secReveal < 0.999f) {
                                                    if (partialSectionReveal < 0f) partialSectionReveal = secReveal
                                                    blockedByHiddenHeader = true
                                                } else if (!blockedByHiddenHeader && hdrH > 0 && hdrY < liveShelfTop) {
                                                    stableVisibleBottom = maxOf(stableVisibleBottom, minOf(liveShelfTop, hdrY + hdrH))
                                                }
                                            }
                                        } else if (rawOverflow && !blockedByHiddenHeader && isCustomOrExpandableRowFast(child) && child.visibility != View.GONE) {
                                            val dismissed = runCatching {
                                                findFieldInHierarchy(child.javaClass, "mDismissed")?.getBoolean(child) == true
                                            }.getOrDefault(false)
                                            val removed = runCatching {
                                                findFieldInHierarchy(child.javaClass, "mRemoved")?.getBoolean(child) == true
                                            }.getOrDefault(false)
                                            if (dismissed || removed) continue
                                            val rvs = getViewStateMethod?.invoke(child)
                                            val rGone = rvs?.let { vsGoneField?.getBoolean(it) } ?: false
                                            if (rGone) continue
                                            val rY = (rvs?.let { vsYField?.getFloat(it) } ?: child.translationY)
                                            val rH = ((rvs?.let { vsHeightField?.getInt(it) } ?: child.height)).coerceAtLeast(0)
                                            if (rH > 0 && rY < liveShelfTop - dp(nssl, 8f)) {
                                                stableVisibleBottom = maxOf(stableVisibleBottom, minOf(liveShelfTop, rY + rH))
                                            }
                                        }
                                    }

                                    val effectiveShelfTop = if (rawOverflow && blockedByHiddenHeader && stableVisibleBottom > 0f && shadeExp >= 0.98f) {
                                        val compactTop = (stableVisibleBottom + dp(nssl, 10f)).coerceAtMost(liveShelfTop)
                                        if (partialSectionReveal in 0.001f..0.999f) {
                                            compactTop + (liveShelfTop - compactTop) * partialSectionReveal
                                        } else {
                                            compactTop
                                        }
                                    } else {
                                        liveShelfTop
                                    }

                                    // Position & pack NotificationShelf: use liveShelfTop for stable icon membership
                                    // and effectiveShelfTop for visual position & bottom clipping so hidden SectionHeaders
                                    // never leave a blank gap above the shelf.
                                    shelfChild?.let { child ->
                                        keyguardShelfCompactWidth.remove(child)
                                        keyguardShelfTargetY.remove(child)
                                        ensureUnlockedShelfFlags(child)
                                        val lsExpandCompactW = if (latestLsAnimatingToExpand && lastKgShelfCompactW > 0) {
                                            val fullW = child.width.takeIf { it > dp(child, 120f) } ?: dp(child, 328f)
                                            val t = aospStandardInterpolator.getInterpolation(latestLsCenterFraction.coerceIn(0f, 1f))
                                            (lastKgShelfCompactW + (fullW - lastKgShelfCompactW) * t).roundToInt()
                                        } else null
                                        syncShelfHorizontalAlignment(child, explicitCompactWidth = lsExpandCompactW)
                                        runCatching { cachedPublicMethod(child.javaClass, "setCanInteract", 1)?.invoke(child, false) }
                                        unlockedShelfOverflowActive[child] = rawOverflow
                                        if (rawOverflow) {
                                            unlockedShelfTargetTop[child] = liveShelfTop
                                            unlockedShelfEffectiveTop[child] = effectiveShelfTop
                                        } else {
                                            unlockedShelfTargetTop.remove(child)
                                            unlockedShelfEffectiveTop.remove(child)
                                        }
                                        val vs = getViewStateMethod?.invoke(child)
                                        if (vs != null) {
                                            vsHeightField?.setInt(vs, targetShelfH)
                                            val packedCount = syncVisibleRowShelfIcons(
                                                child,
                                                allowOverflow = rawOverflow,
                                                explicitShelfTop = if (rawOverflow) liveShelfTop else null,
                                            )
                                            val hasIcons = rawOverflow && packedCount > 0 && countRenderableShelfIcons(child) > 0
                                            if (!hasIcons) {
                                                val iconsGroup = runCatching { shelfIconsField?.get(child) as? ViewGroup }.getOrNull()
                                                unlockedShelfOverflowActive[child] = false
                                                unlockedShelfTargetTop.remove(child)
                                                unlockedShelfEffectiveTop.remove(child)
                                                clearPackedShelfIcons(child, iconsGroup, vs)
                                                if (child.visibility == View.VISIBLE) {
                                                    child.visibility = View.INVISIBLE
                                                }
                                                child.alpha = 0f
                                                for (j in 0 until nssl.childCount) {
                                                    val rowChild = nssl.getChildAt(j) ?: continue
                                                    if (!isExpandableRowFast(rowChild)) continue
                                                    val rvs = getViewStateMethod?.invoke(rowChild)
                                                    if (shelfFadedSliverRows.remove(rowChild) == true) {
                                                        val restoreAlpha = if (shadeExp >= 0.98f) 1f else shelfFade
                                                        if (restoreAlpha > 0.01f) {
                                                            if (rowChild.alpha < restoreAlpha) rowChild.alpha = restoreAlpha
                                                            if (rvs != null) {
                                                                runCatching { vsHiddenField?.setBoolean(rvs, false) }
                                                                if ((getViewStateAlpha(rvs) ?: 0f) < restoreAlpha) setViewStateAlpha(rvs, restoreAlpha)
                                                            }
                                                        }
                                                    }
                                                    if (rvs != null && vsClipBottomField != null && vsClipBottomField.getInt(rvs) > 0) {
                                                        vsClipBottomField.setInt(rvs, 0)
                                                    }
                                                    if (setClipBottomMethod != null) {
                                                        val curClip = (runCatching { getClipBottomMethod?.invoke(rowChild) as? Number }.getOrNull())?.toInt() ?: 0
                                                        if (curClip > 0) runCatching { setClipBottomMethod.invoke(rowChild, 0) }
                                                    }
                                                }
                                            } else {
                                                vsYField?.setFloat(vs, effectiveShelfTop)
                                                child.translationY = effectiveShelfTop
                                                if (shelfFade <= 0.01f) {
                                                    vsHiddenField?.setBoolean(vs, true)
                                                    setViewStateAlpha(vs, 0f)
                                                    if (child.visibility == View.VISIBLE) child.visibility = View.INVISIBLE
                                                    child.alpha = 0f
                                                } else {
                                                    vsGoneField?.setBoolean(vs, false)
                                                    vsHiddenField?.setBoolean(vs, false)
                                                    setViewStateAlpha(vs, shelfFade)
                                                    runCatching { findFieldInHierarchy(child.javaClass, "mHideBackground")?.setBoolean(child, false) }
                                                    child.visibility = View.VISIBLE
                                                    child.alpha = shelfFade
                                                    (bgNormalField?.get(child) as? View)?.let { if (it.alpha != 1f) it.alpha = 1f }
                                                    runCatching {
                                                        (shelfIconsField?.get(child) as? View)?.let {
                                                            it.visibility = View.VISIBLE
                                                            if (it.alpha != 1f) it.alpha = 1f
                                                        }
                                                    }
                                                    styleShelfSurface(child)
                                                }
                                                // Always clip/suppress overflow rows against effectiveShelfTop even during early pull-down
                                                // (shelfFade <= 0.01f) so overflowing bottom cards NEVER appear before morphing into shelf!
                                                val clipEdge = effectiveShelfTop - dp(child, 2f)
                                                val suppressCutoff = clipEdge - dp(child, 6f)
                                                for (j in 0 until nssl.childCount) {
                                                    val rowChild = nssl.getChildAt(j) ?: continue
                                                    if (rowChild === child || rowChild.visibility == View.GONE) continue
                                                    if (!isExpandableRowFast(rowChild)) continue
                                                    val rvs = getViewStateMethod?.invoke(rowChild)
                                                    val rGone = rvs?.let { vsGoneField?.getBoolean(it) } ?: false
                                                    if (rGone) continue
                                                    val rY = (rvs?.let { vsYField?.getFloat(it) } ?: rowChild.translationY)
                                                    val rH = ((rvs?.let { vsHeightField?.getInt(it) } ?: rowChild.height)).coerceAtLeast(0)
                                                    val liveY = rowChild.translationY
                                                    val liveH = ((runCatching { (cachedPublicMethod(rowChild.javaClass, "getActualHeight", 0)?.invoke(rowChild) as? Number)?.toInt() }.getOrNull()) ?: rH).coerceAtLeast(0)
                                                    val dismissed = runCatching {
                                                        findFieldInHierarchy(rowChild.javaClass, "mDismissed")?.getBoolean(rowChild) == true
                                                    }.getOrDefault(false)
                                                    val removed = runCatching {
                                                        findFieldInHierarchy(rowChild.javaClass, "mRemoved")?.getBoolean(rowChild) == true
                                                    }.getOrDefault(false)
                                                    val restoreAlpha = if (shadeExp >= 0.98f) 1f else shelfFade
                                                    val rvsInShelf = rvs?.let { runCatching { vsInShelfField?.getBoolean(it) == true }.getOrDefault(false) } ?: false
                                                    val rowInShelf = runCatching { rowInShelfField?.getBoolean(rowChild) == true }.getOrDefault(false)
                                                    val hadShelfFlag = shelfFadedSliverRows.containsKey(rowChild)
                                                    if (rY >= suppressCutoff) {
                                                        if (rvs != null) {
                                                            vsHiddenField?.setBoolean(rvs, true)
                                                            setViewStateAlpha(rvs, 0f)
                                                        }
                                                    } else {
                                                        if (!dismissed && !removed && (hadShelfFlag || rvsInShelf || rowInShelf)) {
                                                            if (rowInShelf) runCatching { rowInShelfField?.setBoolean(rowChild, false) }
                                                            if (rvs != null) {
                                                                runCatching { vsInShelfField?.setBoolean(rvs, false) }
                                                                if (restoreAlpha > 0.01f) {
                                                                    runCatching { vsHiddenField?.setBoolean(rvs, false) }
                                                                    if ((getViewStateAlpha(rvs) ?: 0f) < restoreAlpha) setViewStateAlpha(rvs, restoreAlpha)
                                                                }
                                                            }
                                                        }
                                                        if (rH > 0 && rvs != null && vsClipBottomField != null) {
                                                            val targetClip = if (rY + rH > clipEdge) (rY + rH - clipEdge).toInt().coerceIn(0, rH) else 0
                                                            vsClipBottomField.setInt(rvs, targetClip)
                                                        }
                                                    }
                                                    if (liveY >= suppressCutoff) {
                                                        shelfFadedSliverRows[rowChild] = true
                                                        if (rowChild.alpha != 0f) rowChild.alpha = 0f
                                                        if (setClipBottomMethod != null && liveH > 0) {
                                                            runCatching { setClipBottomMethod.invoke(rowChild, liveH) }
                                                        }
                                                    } else {
                                                        val wasFadedByUs = shelfFadedSliverRows.remove(rowChild) == true
                                                        if (!dismissed && !removed && (wasFadedByUs || rvsInShelf || rowInShelf)) {
                                                            if (restoreAlpha > 0.01f) {
                                                                if (rowChild.visibility == View.INVISIBLE) {
                                                                    rowChild.visibility = View.VISIBLE
                                                                }
                                                                if (rowChild.alpha < restoreAlpha) rowChild.alpha = restoreAlpha
                                                            }
                                                        }
                                                        if (setClipBottomMethod != null && liveH > 0) {
                                                            val liveClip = if (liveY + liveH > clipEdge) (liveY + liveH - clipEdge).toInt().coerceIn(0, liveH) else 0
                                                            runCatching { setClipBottomMethod.invoke(rowChild, liveClip) }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            res
                        })
                    }

                    algoExClass.declaredMethods.firstOrNull {
                        it.name == "getShelfStart" && it.parameterCount == 3
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-algo-shelf-start", method, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isNotificationCardsEnabled() || algoOnKeyguard.get() == true) {
                                return@Hooker chain.proceed()
                            }
                            val relStackEnd = (chain.getArg(0) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
                            val shelfIntrinsicH = (chain.getArg(2) as? Number)?.toInt() ?: 0
                            val nssl = lastNsslRef?.get()
                            val ambient = lastAmbientRef?.get()
                            val tol = 4f * cachedDensity
                            val absStackEnd = resolveUnlockedAbsStackEnd(nssl, ambient, relStackEnd, cachedNsslHeight, cachedDensity)
                            val topPad = runCatching {
                                if (ambient != null) {
                                    ensureAmbientFields(ambient)
                                    (ambTopPadField?.get(ambient) as? Number)?.toFloat()
                                } else null
                            }.getOrNull() ?: 0f
                            val effMargin = resolveUnlockedStackBottomMargin(nssl, ambient, cachedMarginBottom, cachedDensity)
                            val baseTopPad = resolveUnlockedBaseTopPad(nssl, ambient, topPad, cachedDensity)
                            val fullRelEnd = if (absStackEnd > baseTopPad + 120f) {
                                (absStackEnd - baseTopPad - effMargin).coerceAtLeast(120f)
                            } else {
                                relStackEnd
                            }
                            cachedStackEnd = fullRelEnd
                            val effShelfH = maxOf(shelfIntrinsicH.toFloat(), 48f * cachedDensity)
                            if (!doesUnlockedStackOverflow(nssl, ambient, absStackEnd, 0, tol)) {
                                return@Hooker relStackEnd + effShelfH + tol
                            }
                            (fullRelEnd - effShelfH).coerceAtLeast(0f)
                        })
                    }
                }
            }

            // 2. Prevent ColorOS from hiding Lockscreen notifications posted before unlock/re-lock
            listOf(
                "com.oplus.systemui.statusbar.notification.OplusNotificationDebug",
                "com.oplus.systemui.statusbar.notification.OplusNotificationDebug\$Companion",
                "com.oplusos.systemui.notification.util.OplusNotificationDebug",
                "com.oplusos.systemui.notification.util.OplusNotificationDebug\$Companion",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                    it.name == "getSkipCheckPostedBeforeLock" &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }?.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-keep-before-lock:${method.declaringClass.simpleName}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) true else chain.proceed()
                    })
                }
            }

            listOf(
                "com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper",
                "com.oplusos.systemui.notification.helper.NotificationKeyguardHelper",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                    it.name.contains("Keyguard", ignoreCase = true) ||
                        it.name.contains("Lock", ignoreCase = true) ||
                        it.name.contains("Show", ignoreCase = true)
                }?.forEach { deoptimizeSafe(it) }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.interruption.OplusKeyguardNotificationVisibilityProviderExImpl",
                loader
            )?.let { visExClass ->
                val ctxField = runCatching {
                    visExClass.getDeclaredField("context").apply { isAccessible = true }
                }.getOrNull()

                visExClass.declaredMethods.filter {
                    it.name == "shouldHideNotification" || it.name == "shouldForceHideNotification"
                }.forEach { deoptimizeSafe(it) }

                visExClass.declaredMethods.firstOrNull {
                    it.name == "shouldShowSilentNotification" && it.parameterCount == 0
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-show-silent", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) true else chain.proceed()
                    })
                }

                visExClass.declaredMethods.firstOrNull {
                    it.name == "shouldHideSilentNotification" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-hide-silent-setting", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val ctx = (chain.thisObject?.let { runCatching { ctxField?.get(it) as? Context }.getOrNull() })
                            ?: AospPanelsBridge.hostApplicationContext()
                            ?: return@Hooker false
                        val showSilent = runCatching {
                            Settings.Secure.getInt(ctx.contentResolver, "lock_screen_show_silent_notifications", 1)
                        }.getOrDefault(1)
                        showSilent == 0
                    })
                }
            }
            // 3. Single-finger swipe-up collapse for expanded notification groups & user-expanded cards (marble 1000011304.mp4 parity)
            runCatching {
                val ehClass = Reflect.findClassIfExists("com.android.systemui.ExpandHelper", loader)
                if (ehClass != null) {
                    val fWatching = findFieldInHierarchy(ehClass, "mWatchingForPull")
                    val fResized = findFieldInHierarchy(ehClass, "mResizedView")
                    val fInitY = findFieldInHierarchy(ehClass, "mInitialTouchY")
                    val fInitX = findFieldInHierarchy(ehClass, "mInitialTouchX")
                    val fTouchSlop = findFieldInHierarchy(ehClass, "mTouchSlop")
                    val fExt = findFieldInHierarchy(ehClass, "mExt")
                    val fEventSource = findFieldInHierarchy(ehClass, "mEventSource")
                    val swipeCollapsedInGesture = Collections.synchronizedMap(WeakHashMap<Any, Boolean>())

                    listOf("onInterceptTouchEvent", "onTouchEvent").forEach { mName ->
                        ehClass.declaredMethods.firstOrNull {
                            it.name == mName && it.parameterCount == 1 && it.parameterTypes[0] == android.view.MotionEvent::class.java
                        }?.let { m ->
                            ModuleRuntime.hookFast("panels:cos17-expandhelper-swipe-collapse:$mName", m, XposedInterface.Hooker { chain ->
                                val self = chain.thisObject
                                val ev = chain.getArg(0) as? android.view.MotionEvent
                                if (self != null && ev != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                    val action = ev.actionMasked
                                    if (action == android.view.MotionEvent.ACTION_DOWN) {
                                        swipeCollapsedInGesture[self] = false
                                    } else if (action == android.view.MotionEvent.ACTION_UP || action == android.view.MotionEvent.ACTION_CANCEL) {
                                        val wasCollapsed = swipeCollapsedInGesture[self] == true
                                        swipeCollapsedInGesture[self] = false
                                        if (wasCollapsed) return@Hooker true
                                    } else if (action == android.view.MotionEvent.ACTION_MOVE) {
                                        if (swipeCollapsedInGesture[self] == true) return@Hooker true
                                        val watching = runCatching { fWatching?.getBoolean(self) }.getOrNull() ?: false
                                        val resized = runCatching { fResized?.get(self) as? View }.getOrNull()
                                        if (watching && resized != null && cachedSimpleName(resized.javaClass).endsWith("ExpandableNotificationRow")) {
                                            val initY = runCatching { fInitY?.getFloat(self) }.getOrNull() ?: ev.rawY
                                            val initX = runCatching { fInitX?.getFloat(self) }.getOrNull() ?: ev.rawX
                                            val slop = (runCatching { fTouchSlop?.getInt(self) }.getOrNull() ?: 24).coerceAtLeast(16)
                                            val dy = ev.rawY - initY
                                            val dx = ev.rawX - initX
                                            if (dy < -(slop * 1.35f) && -dy > kotlin.math.abs(dx) * 1.35f) {
                                                // Resolve expanded group summary (either this row or its parent) or user-expanded single row
                                                val targetRow = runCatching {
                                                    val isSummary = findFieldInHierarchy(resized.javaClass, "mIsSummaryWithChildren")?.getBoolean(resized) ?: false
                                                    val chExp = findFieldInHierarchy(resized.javaClass, "mChildrenExpanded")?.getBoolean(resized) ?: false
                                                    if (isSummary && chExp) {
                                                        resized
                                                    } else {
                                                        val parentRow = cachedPublicMethod(resized.javaClass, "getNotificationParent", 0)?.invoke(resized) as? View
                                                        val parentExp = parentRow != null &&
                                                            (findFieldInHierarchy(parentRow.javaClass, "mChildrenExpanded")?.getBoolean(parentRow) ?: false)
                                                        if (parentExp) {
                                                            parentRow
                                                        } else {
                                                            val userExp = (cachedPublicMethod(resized.javaClass, "isUserExpanded", 0)?.invoke(resized) as? Boolean) ?: false
                                                            if (!isSummary && userExp) resized else null
                                                        }
                                                    }
                                                }.getOrNull()
                                                if (targetRow != null) {
                                                    val listener = runCatching {
                                                        findFieldInHierarchy(targetRow.javaClass, "mExpandClickListener")?.get(targetRow) as? View.OnClickListener
                                                    }.getOrNull()
                                                    if (listener != null) {
                                                        listener.onClick(targetRow)
                                                        runCatching { (fEventSource?.get(self) as? View)?.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY) }
                                                        runCatching { fWatching?.setBoolean(self, false) }
                                                        runCatching {
                                                            val ext = fExt?.get(self)
                                                            if (ext != null) findFieldInHierarchy(ext.javaClass, "expandTriggeredFlag")?.setBoolean(ext, true)
                                                        }
                                                        swipeCollapsedInGesture[self] = true
                                                        return@Hooker true
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                chain.proceed()
                            })
                        }
                    }
                    HookLog.i(TAG, "Installed ExpandHelper single-finger swipe-up collapse hook for groups & expanded cards")
                }
            }
            HookLog.i(TAG, "Installed AOSP NotificationShelf restore + Lockscreen notification persistence hooks")
        }.onFailure {
            HookLog.w(TAG, "Lockscreen visibility / NotificationShelf hook skipped", it)
        }
    }

    /**
     * Strips ColorOS `ViewBlurProxy` / `AutoBlurDrawable` local frosted white glass blur across ALL
     * notification surfaces (HUN, Lockscreen, Shade group overlays) and renders native Android 17 M3
     * Heads-Up Notification cards (`28dp` corners, opaque M3 surface, no bottom `zoomDragView` bar,
     * M3 text/pill action buttons).
     */
    private fun installLocalBlurSuppressionAndHunFix(loader: ClassLoader) {
        runCatching {
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return
            val bgViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.NotificationBackgroundView",
                loader
            )
            val blurProxyClass = Reflect.findClassIfExists(
                "com.oplusos.systemui.common.blurability.ViewBlurProxy",
                loader
            )
            val headsUpLayoutClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout",
                loader
            )

            val isHeadsUpField = runCatching {
                rowClass.getDeclaredField("mIsHeadsUp").apply { isAccessible = true }
            }.getOrNull()
            val isPinnedField = runCatching {
                rowClass.getDeclaredField("mIsPinned").apply { isAccessible = true }
            }.getOrNull()
            val headsUpAnimAwayField = runCatching {
                rowClass.getDeclaredField("mHeadsUpAnimatingAway").apply { isAccessible = true }
            }.getOrNull()
            val isHeadsUpStateMethod = runCatching {
                rowClass.getMethod("isHeadsUpState").apply { isAccessible = true }
            }.getOrNull()
            val customBgField = runCatching {
                bgViewClass?.getDeclaredField("mBackground")?.apply { isAccessible = true }
            }.getOrNull()
            val tintColorField = runCatching {
                bgViewClass?.getDeclaredField("mTintColor")?.apply { isAccessible = true }
            }.getOrNull()

            fun findOwningRow(view: View?): View? {
                var cur: View? = view
                while (cur != null) {
                    if (rowClass.isInstance(cur)) return cur
                    surfaceOwners[cur]?.get()?.let { return it }
                    cur = cur.parent as? View
                }
                return null
            }

            fun isNotificationBlurTarget(view: View?): Boolean {
                if (view == null || !AospPanelsBridge.isNotificationCardsEnabled()) return false
                if (bgViewClass?.isInstance(view) == true) return true
                if (findOwningRow(view) != null) return true
                if (headsUpLayoutClass != null) {
                    var cur: View? = view
                    while (cur != null) {
                        if (headsUpLayoutClass.isInstance(cur)) return true
                        cur = cur.parent as? View
                    }
                }
                val simple = cachedSimpleName(view.javaClass)
                return simple == "GroupOverlayContainerView" || simple == "GroupOverlayContainer" || simple == "NotificationShelf" || simple == "StackedNotificationContainer"
            }

            val rowExField = runCatching {
                rowClass.getDeclaredField("mRowEx").apply { isAccessible = true }
            }.getOrNull()
            val nsslClassForHun = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout",
                loader
            )
            val bgNormalFieldLocal = findFieldInHierarchy(rowClass, "mBackgroundNormal")
            val bgDimmedFieldLocal = findFieldInHierarchy(rowClass, "mBackgroundDimmed")
            val fakeShadowFieldLocal = findFieldInHierarchy(rowClass, "mFakeShadow")
            val rowGetActualHeightMethod = cachedPublicMethod(rowClass, "getActualHeight", 0)
            val rowGetClipBottomMethod = cachedPublicMethod(rowClass, "getClipBottomAmount", 0)
            val privLayoutFieldLocal = findFieldInHierarchy(rowClass, "mPrivateLayout")
            val pubLayoutFieldLocal = findFieldInHierarchy(rowClass, "mPublicLayout")
            val singleLineFieldLocal = findFieldInHierarchy(rowClass, "mSingleLineView")
            val childrenContainerFieldLocal = findFieldInHierarchy(rowClass, "mChildrenContainer")
            var rowExIsHeadsUpMethod: Method? = null
            var rowExMethodResolved = false

            fun isHeadsUpRow(row: View): Boolean {
                if (runCatching { isHeadsUpStateMethod?.invoke(row) as? Boolean == true }.getOrDefault(false)) return true
                if (runCatching { isHeadsUpField?.getBoolean(row) == true }.getOrDefault(false)) return true
                if (runCatching { isPinnedField?.getBoolean(row) == true }.getOrDefault(false)) return true
                if (runCatching { headsUpAnimAwayField?.getBoolean(row) == true }.getOrDefault(false)) return true
                val rowEx = runCatching { rowExField?.get(row) }.getOrNull()
                if (rowEx != null) {
                    if (!rowExMethodResolved) {
                        rowExIsHeadsUpMethod = cachedPublicMethod(rowEx.javaClass, "isHeadsUpView", 0)
                        rowExMethodResolved = true
                    }
                    if (runCatching { rowExIsHeadsUpMethod?.invoke(rowEx) as? Boolean == true }.getOrDefault(false)) {
                        return true
                    }
                }
                var p = row.parent
                if (p != null && nsslClassForHun?.isInstance(p) == true) return false
                while (p is View) {
                    if (headsUpLayoutClass != null) {
                        if (headsUpLayoutClass.isInstance(p)) return true
                    } else if (p.javaClass.name.endsWith("HeadsUpLayout")) {
                        return true
                    }
                    if (nsslClassForHun?.isInstance(p) == true) return false
                    p = p.parent
                }
                return false
            }

            fun extractDealiasedGradient(bgView: View): GradientDrawable? {
                val drawable = runCatching { customBgField?.get(bgView) as? Drawable }.getOrNull() ?: return null
                val fill = (if (drawable is LayerDrawable && drawable.numberOfLayers > 0) drawable.getDrawable(0) else drawable)
                    as? GradientDrawable ?: return null
                if (drawable is LayerDrawable && drawable.numberOfLayers > 1) {
                    for (idx in 1 until drawable.numberOfLayers) {
                        val upper = drawable.getDrawable(idx)
                        if (upper === fill) {
                            val feedback = (fill.constantState?.newDrawable(bgView.resources)?.mutate() as? GradientDrawable)
                                ?.takeUnless { it === fill } ?: GradientDrawable()
                            feedback.cornerRadii = fill.cornerRadii
                            if (fill.cornerRadii == null) feedback.cornerRadius = fill.cornerRadius
                            feedback.setColor(Color.TRANSPARENT)
                            drawable.setDrawable(idx, feedback)
                            fill.callback = drawable
                        } else if (upper is GradientDrawable) {
                            // ColorOS NotificationBackgroundView.setTint sets layer[1] to mDarkColoredStatefulColors (#FF404040)!
                            upper.mutate()
                            upper.clearColorFilter()
                            upper.setTintList(null)
                            upper.setColor(Color.TRANSPARENT)
                        }
                    }
                }
                return fill
            }

            val lastFallbackFillColor = Collections.synchronizedMap(WeakHashMap<View, Int>())

            fun applyFallbackSurfaceToTarget(t: View, surfaceColor: Int) {
                if (t.isForceDarkAllowed) t.isForceDarkAllowed = false
                if (lastFallbackFillColor[t] == surfaceColor) {
                    val curTint = runCatching { tintColorField?.getInt(t) }.getOrNull()
                    if (curTint == surfaceColor) return
                }
                val fill = extractDealiasedGradient(t)
                if (fill != null) {
                    fill.clearColorFilter()
                    fill.setTintList(null)
                    if (fill.color?.defaultColor != surfaceColor) {
                        fill.setColor(surfaceColor)
                    }
                }
                runCatching { tintColorField?.setInt(t, surfaceColor) }
                lastFallbackFillColor[t] = surfaceColor
            }

            fun ensureFallbackRowSurfaceFill(row: View, bgView: View? = null, knownNotHun: Boolean = false) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                if (!knownNotHun && isHeadsUpRow(row)) return
                val surfaceColor = AospPanelsBridge.resolveCardColorForRow(row)
                if (bgView != null) {
                    applyFallbackSurfaceToTarget(bgView, surfaceColor)
                } else {
                    val bgN = (runCatching { bgNormalFieldLocal?.get(row) as? View }.getOrNull())
                        ?: (getObjectFieldInHierarchy(row, "mBackgroundNormal") as? View)
                    if (bgN != null) applyFallbackSurfaceToTarget(bgN, surfaceColor)
                    val bgD = (runCatching { bgDimmedFieldLocal?.get(row) as? View }.getOrNull())
                        ?: (getObjectFieldInHierarchy(row, "mBackgroundDimmed") as? View)
                    if (bgD != null) applyFallbackSurfaceToTarget(bgD, surfaceColor)
                }
                if (!AospPanelsBridge.isMidQsExpansion()) {
                    hunContrastSyncer?.invoke(row, false)
                }
            }

            fun hasOpaqueCustomContentBackground(v: View, rootStop: View): Boolean {
                var cur: View? = v
                var depth = 0
                while (cur != null && depth < 14) {
                    depth++
                    val cName = cur.javaClass.name
                    if (cName.endsWith("NotificationContentView") ||
                        cName.endsWith("ExpandableNotificationRow") ||
                        cName.endsWith("GroupOverlayContainerView")
                    ) {
                        break
                    }
                    val bg = cur.background
                    if (bg != null && bg !is RippleDrawable) {
                        val opaque = when (bg) {
                            is ColorDrawable -> Color.alpha(bg.color) >= 40
                            is GradientDrawable -> (bg.color?.defaultColor?.let { Color.alpha(it) } ?: 0) >= 40
                            is LayerDrawable -> false
                            else -> bg.alpha >= 40
                        }
                        if (opaque) return true
                    }
                    if (cur === rootStop) break
                    cur = cur.parent as? View
                }
                return false
            }

            fun normalizeNeutralSpansIfNeeded(tv: TextView, isDark: Boolean, primaryColor: Int) {
                val cs = tv.text as? android.text.Spanned ?: return
                val len = cs.length
                if (len <= 0) return
                val fgSpans = cs.getSpans(0, len, android.text.style.ForegroundColorSpan::class.java)
                val taSpans = cs.getSpans(0, len, android.text.style.TextAppearanceSpan::class.java)
                if (fgSpans.isNullOrEmpty() && taSpans.isNullOrEmpty()) return
                var ssb: android.text.SpannableStringBuilder? = null
                if (!fgSpans.isNullOrEmpty()) {
                    for (sp in fgSpans) {
                        val c = sp.foregroundColor
                        if (Color.alpha(c) < 32) continue
                        val r = Color.red(c)
                        val g = Color.green(c)
                        val b = Color.blue(c)
                        val luma = (0.2126f * r + 0.7152f * g + 0.0722f * b) / 255f
                        val chroma = (maxOf(r, maxOf(g, b)) - minOf(r, minOf(g, b))) / 255f
                        if (chroma <= 0.25f && ((isDark && luma < 0.50f) || (!isDark && luma > 0.58f))) {
                            val builder = ssb ?: android.text.SpannableStringBuilder(cs).also { ssb = it }
                            val st = builder.getSpanStart(sp)
                            val en = builder.getSpanEnd(sp)
                            val fl = builder.getSpanFlags(sp)
                            if (st >= 0 && en > st) {
                                builder.removeSpan(sp)
                                builder.setSpan(android.text.style.ForegroundColorSpan(primaryColor), st, en, fl)
                            }
                        }
                    }
                }
                if (!taSpans.isNullOrEmpty()) {
                    for (sp in taSpans) {
                        val c = sp.textColor?.defaultColor ?: continue
                        if (Color.alpha(c) < 32) continue
                        val r = Color.red(c)
                        val g = Color.green(c)
                        val b = Color.blue(c)
                        val luma = (0.2126f * r + 0.7152f * g + 0.0722f * b) / 255f
                        val chroma = (maxOf(r, maxOf(g, b)) - minOf(r, minOf(g, b))) / 255f
                        if (chroma <= 0.25f && ((isDark && luma < 0.50f) || (!isDark && luma > 0.58f))) {
                            val builder = ssb ?: android.text.SpannableStringBuilder(cs).also { ssb = it }
                            val st = builder.getSpanStart(sp)
                            val en = builder.getSpanEnd(sp)
                            val fl = builder.getSpanFlags(sp)
                            if (st >= 0 && en > st) {
                                builder.removeSpan(sp)
                                builder.setSpan(
                                    android.text.style.TextAppearanceSpan(
                                        sp.family,
                                        sp.textStyle,
                                        sp.textSize,
                                        ColorStateList.valueOf(primaryColor),
                                        sp.linkTextColor,
                                    ),
                                    st,
                                    en,
                                    fl,
                                )
                            }
                        }
                    }
                }
                if (ssb != null) {
                    tv.text = ssb
                }
            }

            fun normalizeHunSubtreeTextContrast(hunRoot: View, row: View, isDark: Boolean) {
                val ids = resIds(hunRoot.resources)
                val primaryColor = if (isDark) 0xFFE1E3E3.toInt() else 0xFF191C1C.toInt()
                val secondaryColor = if (isDark) 0xFFBFC8C9.toInt() else 0xFF40484C.toInt()
                val accentColor = resolvePrimaryAccentColor(row.context)
                val stack = ArrayDeque<View>(28)
                stack.add(hunRoot)
                var visited = 0
                while (stack.isNotEmpty() && visited < 180) {
                    val v = stack.removeFirst()
                    visited++
                    val vId = v.id
                    if (vId != 0 && (vId == ids.actions || vId == ids.expandBtn || vId == ids.expandPill)) {
                        continue
                    }
                    val clsName = v.javaClass.name
                    if (clsName.endsWith("SmartReplyView") || clsName.endsWith("NotificationExpandButton")) {
                        continue
                    }
                    if (v is TextView && v !is Button) {
                        if (hasOpaqueCustomContentBackground(v, hunRoot)) continue
                        v.isForceDarkAllowed = false
                        if (v.shadowRadius > 0f) {
                            v.setShadowLayer(0f, 0f, 0f, Color.TRANSPARENT)
                        }
                        val cur = v.currentTextColor
                        val a = Color.alpha(cur)
                        if (a >= 32) {
                            val r = Color.red(cur)
                            val g = Color.green(cur)
                            val b = Color.blue(cur)
                            val luma = (0.2126f * r + 0.7152f * g + 0.0722f * b) / 255f
                            val chroma = (maxOf(r, maxOf(g, b)) - minOf(r, minOf(g, b))) / 255f
                            val isTitle = vId == android.R.id.title ||
                                (ids.convText != 0 && vId == ids.convText) ||
                                (ids.messageName != 0 && vId == ids.messageName)
                            if (chroma > 0.25f) {
                                if ((isDark && luma < 0.34f) || (!isDark && luma > 0.76f)) {
                                    v.setTextColor(accentColor)
                                }
                            } else if ((isDark && luma < 0.50f) || (!isDark && luma > 0.58f)) {
                                v.setTextColor(if (isTitle) primaryColor else secondaryColor)
                            }
                        }
                        normalizeNeutralSpansIfNeeded(v, isDark, primaryColor)
                    } else if (v is ViewGroup) {
                        for (i in 0 until v.childCount) {
                            v.getChildAt(i)?.let { stack.add(it) }
                        }
                    }
                }
                expandButtonStylist?.invoke(hunRoot)
                smartReplyStylist?.invoke(hunRoot)
                syncRowTimestampDividers(hunRoot)
            }

            var contentFieldsResolved = false
            var contentHeadsUpField: Field? = null
            var contentContractedField: Field? = null
            var contentExpandedField: Field? = null
            var contentSingleLineField: Field? = null
            var ccFieldsResolved = false
            var ccGroupHeaderField: Field? = null
            var ccNotifHeaderField: Field? = null
            var ccMinHeaderField: Field? = null
            var ccLowPrioHeaderField: Field? = null
            var ccAttachedChildrenField: Field? = null

            fun mixStamp(s: Long, v: View?): Long =
                s * 31L + (if (v != null) (System.identityHashCode(v).toLong() * 7L + v.visibility) else 0L)

            fun syncHunContentContrast(row: View, force: Boolean = false) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                if (!force && AospPanelsBridge.isMidQsExpansion() && rowContrastStamps.containsKey(row)) return
                runCatching {
                    val isDark = (row.context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                        Configuration.UI_MODE_NIGHT_YES
                    val currentlyHun = isHeadsUpRow(row)
                    val priv = privLayoutFieldLocal?.get(row)
                    val pub = pubLayoutFieldLocal?.get(row)
                    val contentSample = priv ?: pub
                    if (contentSample != null && !contentFieldsResolved) {
                        val cCls = contentSample.javaClass
                        contentHeadsUpField = findFieldInHierarchy(cCls, "mHeadsUpChild")
                        contentContractedField = findFieldInHierarchy(cCls, "mContractedChild")
                        contentExpandedField = findFieldInHierarchy(cCls, "mExpandedChild")
                        contentSingleLineField = findFieldInHierarchy(cCls, "mSingleLineView")
                        contentFieldsResolved = true
                    }
                    val privHun = priv?.let { contentHeadsUpField?.get(it) as? View }
                    val privCon = priv?.let { contentContractedField?.get(it) as? View }
                    val privExp = priv?.let { contentExpandedField?.get(it) as? View }
                    val privSl = (singleLineFieldLocal?.get(row) as? View)
                        ?: priv?.let { contentSingleLineField?.get(it) as? View }
                    val pubHun = pub?.let { contentHeadsUpField?.get(it) as? View }
                    val pubCon = pub?.let { contentContractedField?.get(it) as? View }
                    val pubExp = pub?.let { contentExpandedField?.get(it) as? View }
                    val cc = childrenContainerFieldLocal?.get(row) as? ViewGroup
                    if (cc != null && !ccFieldsResolved) {
                        val ccCls = cc.javaClass
                        ccGroupHeaderField = findFieldInHierarchy(ccCls, "mGroupHeader")
                        ccNotifHeaderField = findFieldInHierarchy(ccCls, "mNotificationHeader")
                        ccMinHeaderField = findFieldInHierarchy(ccCls, "mMinimizedGroupHeader")
                        ccLowPrioHeaderField = findFieldInHierarchy(ccCls, "mNotificationHeaderLowPriority")
                        ccAttachedChildrenField = findFieldInHierarchy(ccCls, "mAttachedChildren")
                        ccFieldsResolved = true
                    }
                    val grpHdr = cc?.let {
                        (ccGroupHeaderField?.get(it) as? View) ?: (ccNotifHeaderField?.get(it) as? View)
                    }
                    val minHdr = cc?.let {
                        (ccMinHeaderField?.get(it) as? View) ?: (ccLowPrioHeaderField?.get(it) as? View)
                    }
                    var stamp = if (isDark) 0x5A17_0001L else 0x5A17_0002L
                    if (currentlyHun) stamp = stamp xor 0x1000_0000L
                    stamp = mixStamp(stamp, privHun)
                    stamp = mixStamp(stamp, privCon)
                    stamp = mixStamp(stamp, privExp)
                    stamp = mixStamp(stamp, privSl)
                    stamp = mixStamp(stamp, pubHun)
                    stamp = mixStamp(stamp, pubCon)
                    stamp = mixStamp(stamp, pubExp)
                    stamp = mixStamp(stamp, grpHdr)
                    stamp = mixStamp(stamp, minHdr)
                    if (cc != null) {
                        stamp = stamp * 31L + cc.childCount
                    }
                    if (!force && rowContrastStamps[row] == stamp) return
                    if (isNotificationColorized(row)) {
                        rowContrastStamps[row] = stamp
                        return
                    }
                    rowContrastStamps[row] = stamp

                    if (privHun != null) normalizeHunSubtreeTextContrast(privHun, row, isDark)
                    if (privCon != null) normalizeHunSubtreeTextContrast(privCon, row, isDark)
                    if (privExp != null) normalizeHunSubtreeTextContrast(privExp, row, isDark)
                    if (privSl != null) normalizeHunSubtreeTextContrast(privSl, row, isDark)
                    if (pubHun != null) normalizeHunSubtreeTextContrast(pubHun, row, isDark)
                    if (pubCon != null) normalizeHunSubtreeTextContrast(pubCon, row, isDark)
                    if (pubExp != null) normalizeHunSubtreeTextContrast(pubExp, row, isDark)
                    if (grpHdr != null) normalizeHunSubtreeTextContrast(grpHdr, row, isDark)
                    if (minHdr != null) normalizeHunSubtreeTextContrast(minHdr, row, isDark)
                    if (cc != null) {
                        val attached = ccAttachedChildrenField?.get(cc) as? List<*>
                        if (attached != null) {
                            for (item in attached) {
                                val childRow = item as? View ?: continue
                                if (childRow !== row) syncHunContentContrast(childRow, force)
                            }
                        }
                    }
                }
            }
            hunContrastSyncer = ::syncHunContentContrast

            fun styleHunRowAndBackground(row: View, bgView: View? = null): Boolean {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return false
                if (!isHeadsUpRow(row)) {
                    if (hunStyledRows.remove(row) == true) {
                        hunStyledDark.remove(row)
                        AospPanelsBridge.releaseHunBlur(row)
                        row.elevation = 0f
                        if (row.foreground is RippleDrawable) {
                            row.foreground = null
                        }
                        savedHunOutlines.remove(row)?.let { (origProviderRef, origClip) ->
                            row.outlineProvider = origProviderRef?.get() ?: ViewOutlineProvider.BOUNDS
                            row.clipToOutline = origClip
                        } ?: run {
                            row.clipToOutline = false
                            row.outlineProvider = ViewOutlineProvider.BOUNDS
                        }
                        row.invalidateOutline()
                    }
                    return false
                }
                val ctx = row.context
                // Aligned with marble Android 17 & Shade cards: symmetric 24dp HUN banner corners.
                // Also disable clipToOutline on enclosing HeadsUpLayout (ColorOS applies a ~30dp top-only
                // smooth-corner outline on HeadsUpLayout that shaves top corners asymmetrically vs bottom).
                val radiusPx = dp(row, 24f).toFloat()
                var hunAncestor = row.parent
                while (hunAncestor is View) {
                    val ancName = hunAncestor.javaClass.name
                    if (headsUpLayoutClass?.isInstance(hunAncestor) == true || ancName.endsWith("HeadsUpLayout")) {
                        if (hunAncestor.clipToOutline) {
                            hunAncestor.clipToOutline = false
                            hunAncestor.invalidateOutline()
                        }
                        break
                    }
                    hunAncestor = hunAncestor.parent
                }
                val targetBg = bgView ?: (runCatching { bgNormalFieldLocal?.get(row) as? View }.getOrNull())
                if (targetBg != null) {
                    extractDealiasedGradient(targetBg)
                    AospPanelsBridge.syncHunSurface(row, targetBg, customBgField, tintColorField, radiusPx)
                    if (targetBg.clipToOutline) {
                        targetBg.clipToOutline = false
                        targetBg.invalidateOutline()
                    }
                }

                // Apply crisp symmetric 24dp outline clipping, clean HUN elevation (no lingering bottom grey fake-shadow), and M3 ripple
                // NOTE: Do NOT call row.clipToOutline = true when HUN bgView already draws exact 24dp RoundedRect!
                // On ColorOS 17, GradientDrawable.draw inside NotificationBackgroundView uses Oplus SmoothCorner (~1.25x
                // optical radius expansion: 24dp -> ~30dp), so we draw an explicit standard Canvas roundRect in onDraw
                // for HUN and keep outline crisp without double-clipping.
                (runCatching { fakeShadowFieldLocal?.get(row) as? View }.getOrNull())?.let { fakeShadow ->
                    if (fakeShadow.visibility != View.GONE) fakeShadow.visibility = View.GONE
                }
                val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                    Configuration.UI_MODE_NIGHT_YES
                if (hunStyledRows[row] != true || hunStyledDark[row] != isDark || row.foreground !is RippleDrawable) {
                    val savedOutline = savedHunOutlines.getOrPut(row) {
                        (row.outlineProvider?.let { WeakReference(it) }) to row.clipToOutline
                    }
                    row.outlineProvider = object : ViewOutlineProvider() {
                        override fun getOutline(view: View, outline: Outline) {
                            if (!isHeadsUpRow(view)) {
                                val origP = savedOutline.first?.get()
                                if (origP != null && origP !== this) {
                                    origP.getOutline(view, outline)
                                } else {
                                    outline.setRect(0, 0, view.width.coerceAtLeast(1), view.height.coerceAtLeast(1))
                                }
                                return
                            }
                            val bgNow = runCatching { bgNormalFieldLocal?.get(view) as? View }.getOrNull()
                            val rawActualH = (runCatching {
                                (rowGetActualHeightMethod?.invoke(view) as? Number)?.toInt()
                            }.getOrNull() ?: bgNow?.height?.takeIf { it > 0 } ?: view.height).coerceAtLeast(1)
                            val clipTop = (runCatching {
                                (cachedPublicMethod(view.javaClass, "getClipTopAmount", 0)?.invoke(view) as? Number)?.toInt()
                            }.getOrNull() ?: 0).coerceAtLeast(0)
                            val clipBot = (runCatching {
                                (rowGetClipBottomMethod?.invoke(view) as? Number)?.toInt()
                            }.getOrNull() ?: 0).coerceAtLeast(0)
                            val bottom = (rawActualH - clipBot).coerceIn(clipTop + 1, view.height.coerceAtLeast(clipTop + 1))
                            val effectiveR = radiusPx.coerceAtMost((bottom - clipTop) / 2f)
                            outline.setRoundRect(0, clipTop, view.width.coerceAtLeast(1), bottom, effectiveR)
                        }
                    }
                    row.clipToOutline = true
                    row.outlineAmbientShadowColor = 0x1F000000
                    row.outlineSpotShadowColor = 0x2E000000
                    row.elevation = dp(row, 4f).toFloat()
                    val mask = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = radiusPx
                        setColor(Color.WHITE)
                    }
                    row.foreground = RippleDrawable(if (isDark) RIPPLE_CSL_DARK else RIPPLE_CSL_LIGHT, null, mask)
                    hunStyledRows[row] = true
                    hunStyledDark[row] = isDark
                } else {
                    row.invalidateOutline()
                }
                syncHunContentContrast(row)
                geminiSingleRowHeaderSyncer?.invoke(row)
                smartReplyStylist?.invoke(row)
                return true
            }

            // 1. Suppress ViewBlurProxy local white glass blur on ALL notification rows & overlays
            if (blurProxyClass != null) {
                val getViewMethod = runCatching {
                    blurProxyClass.getDeclaredMethod("getView").apply { isAccessible = true }
                }.getOrNull()
                val getBlurEnabledMethod = runCatching {
                    blurProxyClass.getDeclaredMethod("getBlurEnabled").apply { isAccessible = true }
                }.getOrNull()
                val setBlurEnabledMethod = runCatching {
                    blurProxyClass.getDeclaredMethod("setBlurEnabled", Boolean::class.javaPrimitiveType).apply { isAccessible = true }
                }.getOrNull()

                fun disableProxy(proxy: Any?) {
                    if (proxy == null || getBlurEnabledMethod == null || setBlurEnabledMethod == null) return
                    runCatching {
                        if (getBlurEnabledMethod.invoke(proxy) == true) {
                            setBlurEnabledMethod.invoke(proxy, false)
                        }
                    }
                }

                setBlurEnabledMethod?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-local-blur", method, XposedInterface.Hooker { chain ->
                        val view = runCatching { getViewMethod?.invoke(chain.thisObject) as? View }.getOrNull()
                        if (isNotificationBlurTarget(view) && chain.getArg(0) != false) {
                            chain.proceed(FALSE_ONE_ARG)
                        } else {
                            chain.proceed()
                        }
                    })
                }

                blurProxyClass.declaredMethods.firstOrNull {
                    it.name == "getBlurDrawable" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-blur-drawable", method, XposedInterface.Hooker { chain ->
                        val proxy = chain.thisObject
                        val view = runCatching { getViewMethod?.invoke(proxy) as? View }.getOrNull()
                        if (!isNotificationBlurTarget(view)) return@Hooker chain.proceed()
                        disableProxy(proxy)
                        val fallback = chain.getArg(0) as? Drawable
                        val owner = findOwningRow(view)
                        if (owner != null) {
                            val color = if (isHeadsUpRow(owner)) {
                                AospPanelsBridge.resolveHunFallbackSurfaceColor(owner.context)
                            } else {
                                AospPanelsBridge.resolveCardColorForRow(owner)
                            }
                            val grad = when (fallback) {
                                is GradientDrawable -> fallback
                                is LayerDrawable -> if (fallback.numberOfLayers > 0) fallback.getDrawable(0) as? GradientDrawable else null
                                else -> null
                            }
                            if (grad != null) {
                                grad.setTintList(null)
                                grad.clearColorFilter()
                                grad.setColor(color)
                            }
                            if (view != null && bgViewClass?.isInstance(view) == true) {
                                if (!styleHunRowAndBackground(owner, view)) {
                                    ensureFallbackRowSurfaceFill(owner, view)
                                }
                            }
                        }
                        fallback
                    })
                }

                Reflect.findClassIfExists(
                    "com.oplus.systemui.notification.blur.ViewBlurManager",
                    loader
                )?.let { mgrClass ->
                    mgrClass.declaredMethods.filter {
                        it.name == "getBlurProxyForView" || it.name == "requireBlurProxyForView"
                    }.forEach { method ->
                        val hasArgs = method.parameterCount >= 1
                        ModuleRuntime.hookFast("panels:cos17-blur-mgr:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                            val proxy = chain.proceed()
                            val view = if (hasArgs) chain.getArg(0) as? View else null
                            if (proxy != null && isNotificationBlurTarget(view)) {
                                disableProxy(proxy)
                            }
                            proxy
                        })
                    }
                    mgrClass.declaredMethods.filter {
                        it.name == "refreshCardBlurType" || it.name == "updateRowsBlur" || it.name == "blurForHeadsUp"
                    }.forEach { deoptimizeSafe(it) }
                }
            }

            // 2. Suppress HeadsUpLayout.setHeadsUpBlur directly
            headsUpLayoutClass?.declaredMethods?.filter {
                it.name == "setHeadsUpBlur"
            }?.forEach { method ->
                val paramCount = method.parameterCount
                ModuleRuntime.hookFast("panels:cos17-hun-no-blur:$paramCount", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    val res = if (paramCount >= 2 && chain.getArg(1) == true) {
                        val args = chain.args.toTypedArray()
                        args[1] = false
                        chain.proceed(args)
                    } else {
                        chain.proceed()
                    }
                    if (paramCount >= 1) {
                        (chain.getArg(0) as? View)?.let { styleHunRowAndBackground(it) }
                    }
                    res
                })
            }

            // 3. Suppress group transition RenderEffect / blur radio & spotlight
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "setupBlurRadio" && it.parameterCount == 2
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-group-no-blur-radio", method, XposedInterface.Hooker { chain ->
                    val view = chain.getArg(1) as? View
                    if (isNotificationBlurTarget(view) && chain.getArg(0) != 0f) {
                        chain.proceed(arrayOf(0f, view))
                    } else {
                        chain.proceed()
                    }
                })
            }

            fun ensureTransparentNonNullBackground(view: View) {
                val bg = view.background
                if (bg !is ColorDrawable || bg.color != Color.TRANSPARENT) {
                    view.background = ColorDrawable(Color.TRANSPARENT)
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.oplusgroup.GroupIconManager",
                loader
            )?.declaredMethods?.filter {
                it.name == "updateGroupBadgePillShadow"
            }?.forEach { method ->
                val paramCount = method.parameterCount
                ModuleRuntime.hookFast("panels:cos17-no-group-badge-shadow:$paramCount", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    if (paramCount >= 1) {
                        (chain.getArg(0) as? View)?.let { pill ->
                            if (pill.elevation != 0f) pill.elevation = 0f
                            if (pill.translationZ != 0f) pill.translationZ = 0f
                            if (pill.outlineProvider != null) pill.outlineProvider = null
                        }
                    }
                    null
                })
            }

            val nccClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer",
                loader
            )
            val nccExpandedField = nccClass?.let { findFieldInHierarchy(it, "mChildrenExpanded") }
            val nccContainingField = nccClass?.let { findFieldInHierarchy(it, "mContainingNotification") }
            val nccGroupHeaderField = nccClass?.let { findFieldInHierarchy(it, "mGroupHeader") }
            val nccFromParent = nccClass?.let { runCatching { findFieldInHierarchy(it, "FROM_PARENT")?.get(null) }.getOrNull() }
            val sysIconResId = Resources.getSystem().getIdentifier("icon", "id", "android")

            fun clearHeaderWrapperRoundnessClip(container: View) {
                val hdrWrapper = runCatching {
                    cachedPublicMethod(container.javaClass, "getRoundableHeaderWrapper", 0)?.invoke(container)
                }.getOrNull() ?: getObjectFieldInHierarchy(container, "mGroupHeaderWrapper") ?: return
                if (nccFromParent != null) {
                    cachedPublicMethod(hdrWrapper.javaClass, "requestTopRoundness", 3)?.let { req ->
                        runCatching { req.invoke(hdrWrapper, 0f, nccFromParent, false) }
                    }
                    cachedPublicMethod(hdrWrapper.javaClass, "requestBottomRoundness", 3)?.let { req ->
                        runCatching { req.invoke(hdrWrapper, 0f, nccFromParent, false) }
                    }
                }
            }

            val headerSysIconCache = Collections.synchronizedMap(WeakHashMap<View, WeakReference<View>>())
            val collapsedHeaderMaxH = WeakHashMap<View, Int>()

            fun syncExpandedGroupHeaderCardSurface(container: View?, explicitHeader: View? = null) {
                if (container == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                if (AospPanelsBridge.isMidQsExpansion() && AospPanelsBridge.currentQsExpansionFraction() >= 0.45f) return
                val groupHeader = explicitHeader
                    ?: (runCatching { nccGroupHeaderField?.get(container) as? View }.getOrNull())
                    ?: (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                    ?: return
                val summaryRow = (runCatching { nccContainingField?.get(container) as? View }.getOrNull())
                    ?: (getObjectFieldInHierarchy(container, "mContainingNotification") as? View)
                val rawExpanded = runCatching { nccExpandedField?.getBoolean(container) }.getOrNull() ?: false
                val expanded = rawExpanded || AospPanelsBridge.isGroupCollapsingWithCards(summaryRow)
                if (!expanded) {
                    val cachedMaxH = collapsedHeaderMaxH[groupHeader]
                    if (cachedMaxH != null &&
                        groupHeader.background == null &&
                        groupHeader.visibility == View.VISIBLE &&
                        groupHeader.alpha >= 1f &&
                        groupHeader.translationY == 0f &&
                        (groupHeader.bottom - groupHeader.top) <= cachedMaxH
                    ) {
                        return
                    }
                }
                var activeChildRows = 0
                var singleActiveChildTopPx = 0f
                if (expanded && container is ViewGroup) {
                    for (ci in 0 until container.childCount) {
                        val ch = container.getChildAt(ci) ?: continue
                        if (isChildVisuallyOccupyingGroupSlot(ch, container)) {
                            activeChildRows++
                            singleActiveChildTopPx = ch.top + ch.translationY
                        }
                    }
                }
                val density = groupHeader.resources.displayMetrics.density
                val nonDismissedCount = countNonDismissedGroupChildren(container)
                val effectiveExpanded = expanded && nonDismissedCount >= 2
                if (effectiveExpanded || !expanded) {
                    if (groupHeader.visibility != View.VISIBLE) groupHeader.visibility = View.VISIBLE
                    if (groupHeader.alpha < 1f) groupHeader.alpha = 1f
                } else if (expanded) {
                    if (groupHeader.alpha != 0f) groupHeader.alpha = 0f
                    if (groupHeader.visibility == View.VISIBLE) groupHeader.visibility = View.INVISIBLE
                    getObjectFieldInHierarchy(container, "mHeaderViewState")?.let { hvs ->
                        runCatching { findFieldInHierarchy(hvs.javaClass, "mAlpha")?.setFloat(hvs, 0f) }
                        runCatching { findFieldInHierarchy(hvs.javaClass, "hidden")?.setBoolean(hvs, true) }
                    }
                }
                if (groupHeader.translationY != 0f) groupHeader.translationY = 0f
                if (sysIconResId != 0) {
                    val cachedIc = headerSysIconCache[groupHeader]?.get()
                    val ic = if (cachedIc != null && cachedIc.isAttachedToWindow) {
                        cachedIc
                    } else {
                        groupHeader.findViewById<View>(sysIconResId)?.also {
                            headerSysIconCache[groupHeader] = WeakReference(it)
                        }
                    }
                    if (ic != null) {
                        if (ic.visibility != View.VISIBLE) ic.visibility = View.VISIBLE
                        if (ic.alpha < 1f) ic.alpha = 1f
                    }
                }
                val maxHdrH = (48f * density).roundToInt()
                if (groupHeader.bottom - groupHeader.top > maxHdrH) {
                    groupHeader.bottom = groupHeader.top + maxHdrH
                }
                if (effectiveExpanded && summaryRow != null) {
                    collapsedHeaderMaxH.remove(groupHeader)
                    val outerR = (24f * density).roundToInt().toFloat()
                    val innerR = (4f * density).roundToInt().toFloat()
                    val joinFlags = AospPanelsBridge.getGroupSummaryJoinFlags(summaryRow)
                    val topR = if ((joinFlags and AospPanelsBridge.GROUP_JOIN_TOP) != 0) innerR else outerR
                    val hdrCard = AospPanelsBridge.obtainExpandedGroupHeaderSurface(
                        groupHeader,
                        summaryRow,
                        topR,
                        innerR,
                    )
                    if (groupHeader.background !== hdrCard) {
                        clearHeaderWrapperRoundnessClip(container)
                        val setHdrBg = cachedPublicMethod(groupHeader.javaClass, "setHeaderBackgroundDrawable", 1)
                        if (setHdrBg != null) {
                            runCatching { setHdrBg.invoke(groupHeader, hdrCard) }
                        } else {
                            groupHeader.background = hdrCard
                        }
                        cachedPublicMethod(groupHeader.javaClass, "setAcceptAllTouches", 1)?.let {
                            runCatching { it.invoke(groupHeader, true) }
                        }
                    }
                } else {
                    if (collapsedHeaderMaxH[groupHeader] == null ||
                        groupHeader.background != null ||
                        AospPanelsBridge.hasExpandedGroupHeaderEntry(groupHeader)
                    ) {
                        AospPanelsBridge.releaseExpandedGroupHeaderSurface(groupHeader)
                        val setHdrBg = cachedPublicMethod(groupHeader.javaClass, "setHeaderBackgroundDrawable", 1)
                        if (setHdrBg != null) {
                            runCatching { setHdrBg.invoke(groupHeader, *NULL_ONE_ARG) }
                        }
                        if (groupHeader.background != null) {
                            groupHeader.background = null
                        }
                        collapsedHeaderMaxH[groupHeader] = maxHdrH
                    }
                    if (expanded && !effectiveExpanded) {
                        if (groupHeader.alpha != 0f) groupHeader.alpha = 0f
                        if (groupHeader.visibility != View.INVISIBLE) groupHeader.visibility = View.INVISIBLE
                    }
                }
            }

            val physAnimClassForGroup = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator",
                loader
            )
            val physAbortMethodForGroup = physAnimClassForGroup?.declaredMethods?.firstOrNull {
                it.name == "abortAnimation" && it.parameterCount == 2
            }?.apply { isAccessible = true }
            val heightAnimTagId: Int = runCatching {
                val hp = physAnimClassForGroup?.getDeclaredField("HEIGHT_PROPERTY")?.apply { isAccessible = true }?.get(null)
                (hp?.let { findFieldInHierarchy(it.javaClass, "mAnimatorTag")?.getInt(it) }) ?: 0
            }.getOrDefault(0)
            val yTransAnimTagId: Int = runCatching {
                val yp = physAnimClassForGroup?.getDeclaredField("Y_TRANSLATION")?.apply { isAccessible = true }?.get(null)
                (yp?.let { findFieldInHierarchy(it.javaClass, "mAnimatorTag")?.getInt(it) }) ?: 0
            }.getOrDefault(0)
            val allGroupAnimTags: IntArray? = runCatching {
                Reflect.findClassIfExists("com.oplus.systemui.notification.base.RowAnimatorExtImpl", loader)
                    ?.getDeclaredField("ANIMATOR_TYPE_TAGS")
                    ?.apply { isAccessible = true }
                    ?.get(null) as? IntArray
            }.getOrNull()
            val vsClassForGroup = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.ViewState",
                loader
            )
            val vsCancelAnimsForGroup = vsClassForGroup?.declaredMethods?.firstOrNull {
                it.name == "cancelAnimations" && it.parameterCount == 1
            }?.apply { isAccessible = true }
            val vsAbortAnimMethod = vsClassForGroup?.declaredMethods?.firstOrNull {
                it.name == "abortAnimation" && it.parameterCount == 2 &&
                    it.parameterTypes[1] == Int::class.javaPrimitiveType
            }?.apply { isAccessible = true }
            val vsTagAnimatorAlpha: Int = runCatching {
                vsClassForGroup?.getDeclaredField("TAG_ANIMATOR_ALPHA")?.apply { isAccessible = true }?.getInt(null)
            }.getOrNull() ?: 0

            fun abortViewStateAlphaAnimator(v: View) {
                if (vsTagAnimatorAlpha != 0 && vsAbortAnimMethod != null) {
                    runCatching { vsAbortAnimMethod.invoke(null, v, vsTagAnimatorAlpha) }
                }
            }

            fun resolveActiveRowContentLayout(childRow: View): View? {
                val showingPublic = runCatching {
                    (cachedPublicMethod(childRow.javaClass, "isShowingPublic", 0)?.invoke(childRow) as? Boolean)
                        ?: findFieldInHierarchy(childRow.javaClass, "mShowingPublic")?.getBoolean(childRow)
                }.getOrNull() == true
                val primaryName = if (showingPublic) "mPublicLayout" else "mPrivateLayout"
                return (getObjectFieldInHierarchy(childRow, primaryName) as? View)
                    ?: (getObjectFieldInHierarchy(childRow, "mPrivateLayout") as? View)
            }

            fun reconcileActiveChildLayoutImmediate(childRow: View) {
                runCatching {
                    val layout = resolveActiveRowContentLayout(childRow) ?: return
                    findFieldInHierarchy(layout.javaClass, "mTransformationStartVisibleType")?.setInt(layout, -1)
                    findFieldInHierarchy(layout.javaClass, "mAnimationStartVisibleType")?.setInt(layout, -1)
                    cachedPublicMethod(layout.javaClass, "selectLayout", 2)?.invoke(layout, false, true)
                    if (layout.alpha < 0.99f) layout.alpha = 1f
                    val visType = runCatching { findFieldInHierarchy(layout.javaClass, "mVisibleType")?.getInt(layout) }.getOrNull() ?: -1
                    val slotViews = arrayOf(
                        getObjectFieldInHierarchy(layout, "mContractedChild") as? View,
                        getObjectFieldInHierarchy(layout, "mExpandedChild") as? View,
                        getObjectFieldInHierarchy(layout, "mHeadsUpChild") as? View,
                        getObjectFieldInHierarchy(layout, "mSingleLineView") as? View,
                    )
                    val rowLevelSingleLine = getObjectFieldInHierarchy(childRow, "mSingleLineView") as? View
                    if (visType in 0..3 && (slotViews[visType] != null || (visType == 3 && rowLevelSingleLine != null))) {
                        for (si in slotViews.indices) {
                            val sv = slotViews[si] ?: continue
                            sv.animate().cancel()
                            if (si == visType) {
                                if (sv.visibility != View.VISIBLE) sv.visibility = View.VISIBLE
                                if (sv.alpha < 0.99f) sv.alpha = 1f
                                if (sv.translationY != 0f) sv.translationY = 0f
                            } else if (sv.visibility == View.VISIBLE) {
                                sv.visibility = View.INVISIBLE
                            }
                        }
                        if (rowLevelSingleLine != null && rowLevelSingleLine !== slotViews[3]) {
                            rowLevelSingleLine.animate().cancel()
                            if (visType == 3) {
                                if (rowLevelSingleLine.visibility != View.VISIBLE) rowLevelSingleLine.visibility = View.VISIBLE
                                if (rowLevelSingleLine.alpha < 0.99f) rowLevelSingleLine.alpha = 1f
                                if (rowLevelSingleLine.translationY != 0f) rowLevelSingleLine.translationY = 0f
                            } else if (rowLevelSingleLine.visibility == View.VISIBLE) {
                                rowLevelSingleLine.visibility = View.INVISIBLE
                            }
                        }
                    } else if (layout is ViewGroup) {
                        for (ci in 0 until layout.childCount) {
                            val sub = layout.getChildAt(ci) ?: continue
                            if (sub.visibility == View.VISIBLE && sub.alpha < 0.99f) {
                                sub.animate().cancel()
                                sub.alpha = 1f
                            }
                        }
                    }
                }
            }

            fun isChildSurfaceGeometryReady(childRow: View): Boolean {
                if (!childRow.isAttachedToWindow || childRow.visibility != View.VISIBLE || childRow.alpha <= 0.05f || childRow.width <= 0) {
                    return false
                }
                val ah = (runCatching { (cachedPublicMethod(childRow.javaClass, "getActualHeight", 0)?.invoke(childRow) as? Number)?.toInt() }.getOrNull())
                    ?: childRow.height
                val ct = (runCatching { (cachedPublicMethod(childRow.javaClass, "getClipTopAmount", 0)?.invoke(childRow) as? Number)?.toInt() }.getOrNull()) ?: 0
                val cb = (runCatching { (cachedPublicMethod(childRow.javaClass, "getClipBottomAmount", 0)?.invoke(childRow) as? Number)?.toInt() }.getOrNull()) ?: 0
                if (ah - maxOf(0, ct) - maxOf(0, cb) < dp(childRow, 48f)) return false
                val activeLayout = resolveActiveRowContentLayout(childRow) ?: return false
                return activeLayout.isShown && activeLayout.alpha > 0.01f
            }

            fun isExpandedGroupDismissReflow(summaryRow: View?, container: View?): Boolean {
                if (summaryRow == null || container == null) return false
                val isUserSwiping = runCatching { findFieldInHierarchy(container.javaClass, "mIsUserSwipingToExpandRow")?.getBoolean(container) == true }.getOrDefault(false)
                if (isUserSwiping) {
                    dismissReflowActive.remove(summaryRow)
                    return false
                }
                val isExp = runCatching { nccExpandedField?.getBoolean(container) == true }.getOrDefault(false)
                val isCollapsingCards = AospPanelsBridge.isGroupCollapsingWithCards(summaryRow)
                if (!isExp && !isCollapsingCards) {
                    dismissReflowActive.remove(summaryRow)
                    return false
                }
                val attached = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*> ?: return false
                val sumAh = (runCatching { (cachedPublicMethod(summaryRow.javaClass, "getActualHeight", 0)?.invoke(summaryRow) as? Number)?.toInt() }.getOrNull())
                    ?: summaryRow.height
                var dismissedCount = 0
                var activeCount = 0
                var anySurvivorExceedsSummary = false
                for (c in attached) {
                    val ch = c as? View ?: continue
                    if (isGroupChildRemovedOrDismissedFlag(ch)) {
                        dismissedCount++
                    } else {
                        activeCount++
                        val chAh = (runCatching { (cachedPublicMethod(ch.javaClass, "getActualHeight", 0)?.invoke(ch) as? Number)?.toInt() }.getOrNull())
                            ?: ch.height
                        if (chAh > 0 && sumAh > 0 && ch.translationY + chAh > sumAh + 2f) {
                            anySurvivorExceedsSummary = true
                        }
                    }
                }
                // Preserve legitimate multi-child group collapse clipping
                if (isCollapsingCards && activeCount >= 2) {
                    dismissReflowActive.remove(summaryRow)
                    return false
                }
                if (dismissedCount > 0) {
                    dismissReflowActive[summaryRow] = true
                    return true
                }
                if (dismissReflowActive[summaryRow] == true) {
                    if (anySurvivorExceedsSummary) return true
                    dismissReflowActive.remove(summaryRow)
                }
                return false
            }

            fun reconcileDismissReflowSurvivors(summaryRow: View?, container: View?) {
                if (summaryRow == null || container == null) return
                val nccClipBottom = runCatching { findFieldInHierarchy(container.javaClass, "mClipBottomAmount")?.getInt(container) ?: 0 }.getOrDefault(0)
                // Preserve shelf clipping when the container itself is clipped at the bottom
                if (nccClipBottom > 0) return
                val attached = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*> ?: return
                val activeSurvivors = ArrayList<View>(attached.size)
                for (c in attached) {
                    val ch = c as? View ?: continue
                    if (ch.visibility == View.GONE || isGroupChildRemovedOrDismissedFlag(ch)) continue
                    if (ch.visibility == View.INVISIBLE) {
                        ch.visibility = View.VISIBLE
                    }
                    val curCb = (runCatching { (cachedPublicMethod(ch.javaClass, "getClipBottomAmount", 0)?.invoke(ch) as? Number)?.toInt() }.getOrNull()) ?: 0
                    if (curCb > 0) {
                        runCatching { cachedPublicMethod(ch.javaClass, "setClipBottomAmount", 1)?.invoke(ch, 0) }
                        runCatching {
                            val vs = cachedPublicMethod(ch.javaClass, "getViewState", 0)?.invoke(ch)
                            if (vs != null) findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, 0)
                        }
                    }
                    activeSurvivors.add(ch)
                }
                val sumH = ((runCatching { (cachedPublicMethod(summaryRow.javaClass, "getActualHeight", 0)?.invoke(summaryRow) as? Number)?.toInt() }.getOrNull()) ?: summaryRow.height).coerceAtLeast(0)
                if (sumH > 0 && activeSurvivors.isNotEmpty()) {
                    val gapPx = dp(container, 2f).toFloat()
                    val headerMinTop = if (activeSurvivors.size >= 2) {
                        val hdr = (runCatching { nccGroupHeaderField?.get(container) as? View }.getOrNull())
                            ?: (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                        val hdrH = if (hdr != null && hdr.visibility == View.VISIBLE && hdr.alpha > 0.05f) {
                            (hdr.bottom - hdr.top).coerceAtLeast(0)
                        } else 0
                        if (hdrH > 0) hdrH + gapPx else 0f
                    } else 0f
                    var maxBottom = sumH.toFloat()
                    for (idx in activeSurvivors.lastIndex downTo 0) {
                        val ch = activeSurvivors[idx]
                        val chAh = ((runCatching { (cachedPublicMethod(ch.javaClass, "getActualHeight", 0)?.invoke(ch) as? Number)?.toInt() }.getOrNull()) ?: ch.height).coerceAtLeast(0)
                        if (chAh <= 0) continue
                        val minAllowedTop = if (idx == 0) headerMinTop else 0f
                        if (maxBottom >= chAh) {
                            val maxTop = (maxBottom - chAh).coerceAtLeast(minAllowedTop)
                            if (ch.translationY > maxTop) {
                                ch.translationY = maxTop
                            }
                        }
                        if (activeSurvivors.size == 1) {
                            val hdr = (runCatching { nccGroupHeaderField?.get(container) as? View }.getOrNull())
                                ?: (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                            if (hdr != null) {
                                val hdrH = (hdr.bottom - hdr.top).coerceAtLeast(dp(container, 24f))
                                if (ch.translationY < hdrH.toFloat()) {
                                    if (hdr.alpha != 0f) hdr.alpha = 0f
                                    if (hdr.visibility != View.INVISIBLE) hdr.visibility = View.INVISIBLE
                                    getObjectFieldInHierarchy(container, "mHeaderViewState")?.let { hvs ->
                                        runCatching { findFieldInHierarchy(hvs.javaClass, "mAlpha")?.setFloat(hvs, 0f) }
                                        runCatching { findFieldInHierarchy(hvs.javaClass, "hidden")?.setBoolean(hvs, true) }
                                    }
                                }
                            }
                        }
                        if (ch.translationY + chAh > sumH + 1f) {
                            val chFullH = maxOf(chAh, ch.height).coerceAtLeast(1)
                            val safetyClip = kotlin.math.ceil((ch.translationY + chAh - sumH).toDouble()).toInt().coerceIn(0, chFullH)
                            runCatching { cachedPublicMethod(ch.javaClass, "setClipBottomAmount", 1)?.invoke(ch, safetyClip) }
                            runCatching {
                                val vs = cachedPublicMethod(ch.javaClass, "getViewState", 0)?.invoke(ch)
                                if (vs != null) findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, safetyClip)
                            }
                        }
                        maxBottom = ch.translationY - gapPx
                    }
                }
            }

            fun enforceGroupChildrenBottomClip(container: View, summaryRowHint: View? = null) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                runCatching {
                    val sumRow = summaryRowHint
                        ?: (runCatching { nccContainingField?.get(container) as? View }.getOrNull())
                        ?: (getObjectFieldInHierarchy(container, "mContainingNotification") as? View)
                        ?: return
                    if (isHeadsUpRow(sumRow)) return
                    if (isExpandedGroupDismissReflow(sumRow, container)) return
                    val sumAh = (runCatching {
                        (cachedPublicMethod(sumRow.javaClass, "getActualHeight", 0)?.invoke(sumRow) as? Number)?.toInt()
                    }.getOrNull()) ?: sumRow.height
                    if (sumAh <= 0) return
                    val nccCb = runCatching {
                        findFieldInHierarchy(container.javaClass, "mClipBottomAmount")?.getInt(container) ?: 0
                    }.getOrDefault(0).coerceAtLeast(0)
                    val availH = (sumAh - nccCb).coerceAtLeast(0)
                    val isExp = runCatching { nccExpandedField?.getBoolean(container) == true }.getOrDefault(false)
                    val isCollapsingCards = AospPanelsBridge.isGroupCollapsingWithCards(sumRow)
                    val isPendingExpand = pendingExpandedSurfaceHandoff[container] == true || AospPanelsBridge.isGroupPendingExpandedHandoff(sumRow)
                    val attached = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*> ?: return
                    if (!isExp && isCollapsingCards) {
                        var activeCount = 0
                        var firstActiveAh = 0
                        for (c in attached) {
                            val ch = c as? View ?: continue
                            if (!isGroupChildRemovedOrDismissedFlag(ch)) {
                                activeCount++
                                if (firstActiveAh == 0) {
                                    firstActiveAh = ((runCatching {
                                        (cachedPublicMethod(ch.javaClass, "getActualHeight", 0)?.invoke(ch) as? Number)?.toInt()
                                    }.getOrNull()) ?: ch.height).coerceAtLeast(0)
                                }
                            }
                        }
                        val collapsedH = (runCatching {
                            (cachedPublicMethod(container.javaClass, "getCollapsedHeight", 0)?.invoke(container) as? Number)?.toInt()
                        }.getOrNull()) ?: 0
                        if (activeCount >= 2 && (
                                (firstActiveAh in 1..dp(container, 48f)) ||
                                    (collapsedH > 0 && sumAh <= collapsedH + dp(container, 24f))
                                )
                        ) {
                            groupCollapseSurfaceFinalizer?.invoke(container)
                            return
                        }
                    }
                    val gapPx = dp(container, 2f).toFloat()
                    // Keep child 0 top unclipped as it glides 50 -> 44dp; only clip overlapping lower siblings.
                    var prevMinTop = 0f
                    var collapsedSlotIdx = 0
                    for (c in attached) {
                        val ch = c as? View ?: continue
                        if (ch.visibility == View.GONE || isGroupChildRemovedOrDismissedFlag(ch)) continue
                        val curCollapsedSlot = collapsedSlotIdx++
                        val chAh = ((runCatching {
                            (cachedPublicMethod(ch.javaClass, "getActualHeight", 0)?.invoke(ch) as? Number)?.toInt()
                        }.getOrNull()) ?: ch.height).coerceAtLeast(0)
                        val chFullH = maxOf(chAh, ch.height).coerceAtLeast(1)
                        val chY = ch.translationY
                        val swipingHoriz = abs(ch.translationX) > dp(ch, 2f) || AospPanelsBridge.shouldForceSwipedOuterCorners(ch)
                        val vs = runCatching { cachedPublicMethod(ch.javaClass, "getViewState", 0)?.invoke(ch) }.getOrNull()
                        val curCt = (runCatching {
                            (cachedPublicMethod(ch.javaClass, "getClipTopAmount", 0)?.invoke(ch) as? Number)?.toInt()
                        }.getOrNull()) ?: 0
                        val needClipTop = if (!swipingHoriz && !isPendingExpand && (isCollapsingCards || isExp) && chAh > 0 && chY < prevMinTop - 0.5f) {
                            kotlin.math.ceil((prevMinTop - chY).toDouble()).toInt().coerceIn(0, chFullH)
                        } else 0
                        if (curCt != needClipTop) {
                            runCatching { cachedPublicMethod(ch.javaClass, "setClipTopAmount", 1)?.invoke(ch, needClipTop) }
                        }
                        if (vs != null && (needClipTop > 0 || curCt > 0)) {
                            runCatching { findFieldInHierarchy(vs.javaClass, "clipTopAmount")?.setInt(vs, needClipTop) }
                        }
                        if (!swipingHoriz && chAh > 0) {
                            prevMinTop = maxOf(prevMinTop, chY + chAh + gapPx)
                        }
                        if (chY >= availH - 1f) {
                            runCatching { cachedPublicMethod(ch.javaClass, "setClipBottomAmount", 1)?.invoke(ch, chFullH) }
                            if (vs != null) {
                                runCatching { findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, chFullH) }
                            }
                            // Never poison the 2 primary collapsed preview slots with View.INVISIBLE when the
                            // collapsed summary row transiently passes through Lockscreen shelf overflow (availH == 0).
                            if (!swipingHoriz && ch.visibility == View.VISIBLE && (isExp || isCollapsingCards || curCollapsedSlot >= 2)) {
                                ch.visibility = View.INVISIBLE
                            }
                        } else {
                            val needClip = if (chAh > 0 && chY + chAh > availH) {
                                kotlin.math.ceil((chY + chAh - availH).toDouble()).toInt().coerceIn(0, chFullH)
                            } else 0
                            val curCb = (runCatching {
                                (cachedPublicMethod(ch.javaClass, "getClipBottomAmount", 0)?.invoke(ch) as? Number)?.toInt()
                            }.getOrNull()) ?: 0
                            if (curCb != needClip) {
                                runCatching { cachedPublicMethod(ch.javaClass, "setClipBottomAmount", 1)?.invoke(ch, needClip) }
                            }
                            if (vs != null) {
                                runCatching { findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, needClip) }
                            }
                            if (isExp || isCollapsingCards) {
                                val remVis = chAh - needClipTop - needClip
                                if (chAh > 0 && remVis < dp(ch, 2f)) {
                                    if (!swipingHoriz && ch.visibility == View.VISIBLE) {
                                        ch.visibility = View.INVISIBLE
                                    }
                                } else if (ch.visibility == View.INVISIBLE) {
                                    val vsHidden = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "hidden")?.getBoolean(it) == true }.getOrNull() } ?: false
                                    val vsAlpha = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "mAlpha")?.getFloat(it) }.getOrNull() } ?: 1f
                                    if (!vsHidden && vsAlpha > 0.01f) {
                                        ch.visibility = View.VISIBLE
                                    }
                                }
                            } else if (curCollapsedSlot < 2) {
                                val remVis = chAh - needClipTop - needClip
                                if (chAh <= 0 || remVis >= dp(ch, 2f)) {
                                    val vsHidden = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "hidden")?.getBoolean(it) == true }.getOrNull() } ?: false
                                    val vsAlpha = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "mAlpha")?.getFloat(it) }.getOrNull() } ?: 1f
                                    if (!vsHidden && vsAlpha > 0.01f) {
                                        if (ch.visibility == View.INVISIBLE) ch.visibility = View.VISIBLE
                                        if (!swipingHoriz && ch.alpha < 0.99f) ch.alpha = 1f
                                        val activeLayout = resolveActiveRowContentLayout(ch)
                                        val rowSl = getObjectFieldInHierarchy(ch, "mSingleLineView") as? View
                                        val layoutSl = activeLayout?.let { getObjectFieldInHierarchy(it, "mSingleLineView") as? View }
                                        val slView = rowSl ?: layoutSl
                                        val layoutStuckHidden = activeLayout != null && (activeLayout.visibility != View.VISIBLE || activeLayout.alpha < 0.99f)
                                        val slStuckHidden = slView != null && (slView.visibility != View.VISIBLE || slView.alpha < 0.99f)
                                        if (layoutStuckHidden || slStuckHidden) {
                                            reconcileActiveChildLayoutImmediate(ch)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            fun commitExpandedGroupSurfaces(
                container: View,
                summaryRow: View?,
                attached: List<*>?,
                groupHeaderView: View?,
            ) {
                pendingExpandedSurfaceHandoff.remove(container)
                AospPanelsBridge.setGroupPendingExpandedHandoff(summaryRow, false)
                if (summaryRow != null) {
                    AospPanelsBridge.clearRowTouchAndRipple(summaryRow)
                    runCatching { findFieldInHierarchy(summaryRow.javaClass, "mShowNoBackground")?.setBoolean(summaryRow, true) }
                    (getObjectFieldInHierarchy(summaryRow, "mBackgroundNormal") as? View)?.let { sBg ->
                        AospPanelsBridge.clearRowTouchAndRipple(sBg)
                        if (sBg.visibility == View.VISIBLE) sBg.visibility = View.INVISIBLE
                    }
                    AospPanelsBridge.releaseCardBlur(summaryRow)
                }
                val totalChildren = attached?.size ?: 0
                if (groupHeaderView != null) {
                    groupHeaderView.translationZ = (totalChildren + 1) * 0.01f
                }
                attached?.forEachIndexed { idx, c ->
                    val childRow = c as? View ?: return@forEachIndexed
                    childRow.translationZ = (totalChildren - idx).coerceAtLeast(1) * 0.01f
                    if (!isGroupChildRemovedOrDismissedFlag(childRow)) {
                        abortViewStateAlphaAnimator(childRow)
                        reconcileActiveChildLayoutImmediate(childRow)
                        runCatching { findFieldInHierarchy(childRow.javaClass, "mShowNoBackground")?.setBoolean(childRow, false) }
                        (getObjectFieldInHierarchy(childRow, "mBackgroundNormal") as? View)?.let { cBg ->
                            AospPanelsBridge.clearRowTouchAndRipple(cBg)
                            (getObjectFieldInHierarchy(cBg, "mBackground") as? RippleDrawable)?.let { rp ->
                                rp.state = EMPTY_INT_ARRAY
                                rp.jumpToCurrentState()
                            }
                            if (cBg.visibility != View.VISIBLE) cBg.visibility = View.VISIBLE
                            if (cBg.alpha < 0.99f) cBg.alpha = 1f
                            runCatching { findFieldInHierarchy(cBg.javaClass, "mDrawableAlpha")?.setInt(cBg, 255) }
                        }
                    }
                    childRow.invalidate()
                }
                if (!isExpandedGroupDismissReflow(summaryRow, container)) {
                    runCatching { cachedPublicMethod(container.javaClass, "updateChildrenClipping", 0)?.invoke(container) }
                }
                syncExpandedGroupHeaderCardSurface(container)
                if (summaryRow != null) {
                    AospPanelsBridge.driveCardsImmediateNow(summaryRow)
                    summaryRow.invalidate()
                }
            }

            // P0-2 / P0-3 / P0-4 single-owner surface convergence: atomic surface ownership handoff,
            // exact TAG_ANIMATOR_ALPHA cancellation (never touching Y/height/scale), and explicit
            // collapsed child layout reconciliation without timers or fallback/card double ownership.
            fun finalizeCollapsedGroupSurfacesNow(container: View) {
                runCatching {
                    val summaryRow = (runCatching { nccContainingField?.get(container) as? View }.getOrNull())
                        ?: (getObjectFieldInHierarchy(container, "mContainingNotification") as? View)
                    pendingExpandedSurfaceHandoff.remove(container)
                    AospPanelsBridge.setGroupPendingExpandedHandoff(summaryRow, false)
                    if (summaryRow != null) dismissReflowActive.remove(summaryRow)
                    AospPanelsBridge.setGroupCollapsingWithCards(summaryRow, false)
                    invalidateRowResetPassCache(summaryRow)
                    val attached = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*>
                    val groupHeaderView = (runCatching { nccGroupHeaderField?.get(container) as? View }.getOrNull())
                        ?: (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                    if (groupHeaderView != null && groupHeaderView.translationZ != 0f) {
                        groupHeaderView.translationZ = 0f
                    }
                    attached?.forEach { c ->
                        val childRow = c as? View ?: return@forEach
                        AospPanelsBridge.clearRowTouchAndRipple(childRow)
                        if (childRow.translationZ != 0f) childRow.translationZ = 0f
                        runCatching { cachedPublicMethod(childRow.javaClass, "setClipTopAmount", 1)?.invoke(childRow, 0) }
                        runCatching { cachedPublicMethod(childRow.javaClass, "setClipBottomAmount", 1)?.invoke(childRow, 0) }
                        runCatching {
                            val vs = cachedPublicMethod(childRow.javaClass, "getViewState", 0)?.invoke(childRow)
                            if (vs != null) {
                                findFieldInHierarchy(vs.javaClass, "clipTopAmount")?.setInt(vs, 0)
                                findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, 0)
                            }
                        }
                        runCatching { findFieldInHierarchy(childRow.javaClass, "mShowNoBackground")?.setBoolean(childRow, true) }
                        (getObjectFieldInHierarchy(childRow, "mBackgroundNormal") as? View)?.let { cBg ->
                            if (cBg.visibility == View.VISIBLE) cBg.visibility = View.INVISIBLE
                        }
                        AospPanelsBridge.releaseCardBlur(childRow)
                        if (!isGroupChildRemovedOrDismissedFlag(childRow)) {
                            // Reconcile suppressed CONTRACTED -> SINGLELINE layout immediately on collapse commit
                            reconcileActiveChildLayoutImmediate(childRow)
                        }
                        childRow.invalidate()
                    }
                    if (summaryRow != null) {
                        AospPanelsBridge.clearRowTouchAndRipple(summaryRow)
                        runCatching { findFieldInHierarchy(summaryRow.javaClass, "mShowNoBackground")?.setBoolean(summaryRow, false) }
                        runCatching { cachedPublicMethod(summaryRow.javaClass, "setBottomOverlap", 1)?.invoke(summaryRow, 0) }
                        (getObjectFieldInHierarchy(summaryRow, "mBackgroundNormal") as? View)?.let { sBg ->
                            AospPanelsBridge.clearRowTouchAndRipple(sBg)
                            (getObjectFieldInHierarchy(sBg, "mBackground") as? RippleDrawable)?.let { rp ->
                                rp.state = EMPTY_INT_ARRAY
                                rp.jumpToCurrentState()
                            }
                            runCatching { findFieldInHierarchy(sBg.javaClass, "mBottomOverlap")?.setInt(sBg, 0) }
                            if (sBg.visibility != View.VISIBLE) sBg.visibility = View.VISIBLE
                            if (sBg.alpha < 0.99f) sBg.alpha = 1f
                            runCatching { findFieldInHierarchy(sBg.javaClass, "mDrawableAlpha")?.setInt(sBg, 255) }
                            ensureFallbackRowSurfaceFill(summaryRow, sBg)
                        }
                    }
                    runCatching { cachedPublicMethod(container.javaClass, "updateChildrenClipping", 0)?.invoke(container) }
                    syncExpandedGroupHeaderCardSurface(container)
                    if (summaryRow != null) {
                        AospPanelsBridge.driveCardsImmediateNow(summaryRow)
                        summaryRow.invalidate()
                    }
                }
            }
            groupCollapseSurfaceFinalizer = ::finalizeCollapsedGroupSurfacesNow

            fun syncGroupSurfacesImmediateOnToggle(container: View, nowExpanded: Boolean) {
                runCatching {
                    val summaryRow = (runCatching { nccContainingField?.get(container) as? View }.getOrNull())
                        ?: (getObjectFieldInHierarchy(container, "mContainingNotification") as? View)
                    invalidateRowResetPassCache(summaryRow)
                    val attached = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*>
                    val groupHeaderView = (runCatching { nccGroupHeaderField?.get(container) as? View }.getOrNull())
                        ?: (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                    if (nowExpanded) {
                        AospPanelsBridge.setGroupCollapsingWithCards(summaryRow, false)
                        if (summaryRow != null) dismissReflowActive.remove(summaryRow)
                        val totalChildren = attached?.size ?: 0
                        if (groupHeaderView != null) {
                            groupHeaderView.translationZ = (totalChildren + 1) * 0.01f
                        }
                        var firstEligibleChild: View? = null
                        var preparedVisible = 0
                        attached?.forEachIndexed { idx, c ->
                            val childRow = c as? View ?: return@forEachIndexed
                            AospPanelsBridge.clearRowTouchAndRipple(childRow)
                            invalidateRowResetPassCache(childRow)
                            childRow.translationZ = (totalChildren - idx).coerceAtLeast(1) * 0.01f
                            if (!isGroupChildRemovedOrDismissedFlag(childRow) && preparedVisible < 8) {
                                preparedVisible++
                                if (firstEligibleChild == null) firstEligibleChild = childRow
                                abortViewStateAlphaAnimator(childRow)
                                if (childRow.visibility != View.VISIBLE) childRow.visibility = View.VISIBLE
                                if (childRow.alpha < 0.99f && !AospPanelsBridge.shouldForceSwipedOuterCorners(childRow)) {
                                    childRow.alpha = 1f
                                }
                            }
                        }
                        // Atomic surface handoff (Invariant B2.1): keep SINGLELINE + unified summaryRow
                        // until child visible height reaches >= 48dp so headers are never horizontally sliced.
                        val readyChild = firstEligibleChild
                        if (readyChild != null && isChildSurfaceGeometryReady(readyChild)) {
                            commitExpandedGroupSurfaces(container, summaryRow, attached, groupHeaderView)
                        } else {
                            pendingExpandedSurfaceHandoff[container] = true
                            AospPanelsBridge.setGroupPendingExpandedHandoff(summaryRow, true)
                            syncExpandedGroupHeaderCardSurface(container)
                        }
                    } else {
                        pendingExpandedSurfaceHandoff.remove(container)
                        AospPanelsBridge.setGroupPendingExpandedHandoff(summaryRow, false)
                        var activeChildCount = 0
                        var occupyingChildCount = 0
                        var anyChildShowingCardBg = false
                        attached?.forEach { c ->
                            val ch = c as? View ?: return@forEach
                            val chNoBg = runCatching { findFieldInHierarchy(ch.javaClass, "mShowNoBackground")?.getBoolean(ch) == true }.getOrDefault(true)
                            val chBgVis = (getObjectFieldInHierarchy(ch, "mBackgroundNormal") as? View)?.visibility == View.VISIBLE
                            if (!chNoBg && chBgVis) anyChildShowingCardBg = true
                            if (isChildVisuallyOccupyingGroupSlot(ch, container)) occupyingChildCount++
                            if (!isGroupChildRemovedOrDismissedFlag(ch)) activeChildCount++
                        }
                        val summaryWasCardless = summaryRow != null && (
                            AospPanelsBridge.isGroupCollapsingWithCards(summaryRow) ||
                                anyChildShowingCardBg ||
                                runCatching { findFieldInHierarchy(summaryRow.javaClass, "mShowNoBackground")?.getBoolean(summaryRow) == true }.getOrDefault(false)
                            )
                        val collapsedH = (runCatching {
                            (cachedPublicMethod(container.javaClass, "getCollapsedHeight", 0)?.invoke(container) as? Number)?.toInt()
                        }.getOrNull()) ?: 0
                        val curSummaryH = if (summaryRow != null) {
                            (runCatching { (cachedPublicMethod(summaryRow.javaClass, "getActualHeight", 0)?.invoke(summaryRow) as? Number)?.toInt() }.getOrNull()) ?: summaryRow.height
                        } else 0
                        val parentNssl = summaryRow?.parent as? View
                        val nsslAnimEnabled = if (parentNssl != null) {
                            runCatching { findFieldInHierarchy(parentNssl.javaClass, "mAnimationsEnabled")?.getBoolean(parentNssl) ?: true }.getOrDefault(true)
                        } else false
                        val ungroupingSingleSurvivor = summaryRow != null &&
                            summaryRow.isAttachedToWindow &&
                            summaryWasCardless &&
                            activeChildCount == 1
                        val keepExpandedCardsDuringCollapse = summaryRow != null &&
                            summaryRow.isAttachedToWindow &&
                            !latestLsAnimatingToCollapse &&
                            nsslAnimEnabled &&
                            activeChildCount >= 2 &&
                            collapsedH > 0 &&
                            curSummaryH > collapsedH + dp(container, 12f)
                        if (ungroupingSingleSurvivor || keepExpandedCardsDuringCollapse) {
                            AospPanelsBridge.setGroupCollapsingWithCards(summaryRow, true)
                            if (ungroupingSingleSurvivor) {
                                dismissReflowActive[summaryRow!!] = true
                            }
                            val totalChildren = attached?.size ?: 0
                            if (groupHeaderView != null) {
                                groupHeaderView.translationZ = (totalChildren + 1) * 0.01f
                                if (ungroupingSingleSurvivor) {
                                    groupHeaderView.alpha = 0f
                                }
                            }
                            runCatching { findFieldInHierarchy(summaryRow!!.javaClass, "mShowNoBackground")?.setBoolean(summaryRow, true) }
                            (getObjectFieldInHierarchy(summaryRow!!, "mBackgroundNormal") as? View)?.let { sBg ->
                                if (sBg.visibility == View.VISIBLE) sBg.visibility = View.INVISIBLE
                            }
                            AospPanelsBridge.releaseCardBlur(summaryRow)
                            attached?.forEachIndexed { idx, c ->
                                val childRow = c as? View ?: return@forEachIndexed
                                childRow.translationZ = (totalChildren - idx).coerceAtLeast(1) * 0.01f
                                if (!isGroupChildRemovedOrDismissedFlag(childRow)) {
                                    runCatching { findFieldInHierarchy(childRow.javaClass, "mShowNoBackground")?.setBoolean(childRow, false) }
                                    (getObjectFieldInHierarchy(childRow, "mBackgroundNormal") as? View)?.let { cBg ->
                                        if (cBg.visibility != View.VISIBLE) cBg.visibility = View.VISIBLE
                                        if (cBg.alpha < 0.99f) cBg.alpha = 1f
                                        runCatching { findFieldInHierarchy(cBg.javaClass, "mDrawableAlpha")?.setInt(cBg, 255) }
                                    }
                                }
                            }
                            if (!ungroupingSingleSurvivor) {
                                runCatching { cachedPublicMethod(container.javaClass, "updateChildrenClipping", 0)?.invoke(container) }
                            } else {
                                reconcileDismissReflowSurvivors(summaryRow, container)
                            }
                            syncExpandedGroupHeaderCardSurface(container)
                            AospPanelsBridge.driveCardsImmediateNow(summaryRow)
                            summaryRow.invalidate()
                        } else {
                            finalizeCollapsedGroupSurfacesNow(container)
                        }
                    }
                }
            }

            listOfNotNull(
                nccClass,
                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainer",
                    loader
                ),
                Reflect.findClassIfExists(
                    "com.oplus.systemui.notification.row.oplusgroup.OplusNotificationChildrenContainer",
                    loader
                ),
            ).distinct().forEach { cls ->
                cls.declaredMethods.filter {
                    ((it.name == "updateHeaderForExpansion" || it.name == "setChildrenExpanded" || it.name == "removeNotification") && it.parameterCount == 1) ||
                        ((it.name == "updateChildrenClipping" || it.name == "applyRoundnessAndInvalidate" || it.name == "prepareExpansionChanged") && it.parameterCount == 0) ||
                        (it.name == "startAnimationToState" && it.parameterCount >= 1)
                }.forEach { method ->
                    val isSetExpanded = method.name == "setChildrenExpanded"
                    val isPrepareExp = method.name == "prepareExpansionChanged"
                    val isStartAnim = method.name == "startAnimationToState"
                    val isUpdateClip = method.name == "updateChildrenClipping"
                    val isRemoveNotif = method.name == "removeNotification"
                    ModuleRuntime.hookFast("panels:cos17-ncc-hdr-card:${cls.simpleName}:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (isSetExpanded && AospPanelsBridge.isNotificationCardsEnabled()) {
                            val expArgPre = (chain.getArg(0) as? Boolean) ?: false
                            if (!expArgPre) {
                                (chain.thisObject as? View)?.let { ncc ->
                                    val sumRowPre = (runCatching { nccContainingField?.get(ncc) as? View }.getOrNull())
                                        ?: (getObjectFieldInHierarchy(ncc, "mContainingNotification") as? View)
                                    if (sumRowPre != null && sumRowPre.isAttachedToWindow && !latestLsAnimatingToCollapse) {
                                        val attachedPre = getObjectFieldInHierarchy(ncc, "mAttachedChildren") as? List<*>
                                        var activeCntPre = 0
                                        var anyCardBgPre = false
                                        attachedPre?.forEach { c ->
                                            val ch = c as? View ?: return@forEach
                                            if (!isGroupChildRemovedOrDismissedFlag(ch)) activeCntPre++
                                            val chNoBg = runCatching { findFieldInHierarchy(ch.javaClass, "mShowNoBackground")?.getBoolean(ch) == true }.getOrDefault(true)
                                            val chBgVis = (getObjectFieldInHierarchy(ch, "mBackgroundNormal") as? View)?.visibility == View.VISIBLE
                                            if (!chNoBg && chBgVis) anyCardBgPre = true
                                        }
                                        val collapsedHPre = (runCatching {
                                            (cachedPublicMethod(ncc.javaClass, "getCollapsedHeight", 0)?.invoke(ncc) as? Number)?.toInt()
                                        }.getOrNull()) ?: 0
                                        val curSumHPre = (runCatching {
                                            (cachedPublicMethod(sumRowPre.javaClass, "getActualHeight", 0)?.invoke(sumRowPre) as? Number)?.toInt()
                                        }.getOrNull()) ?: sumRowPre.height
                                        val parentNsslPre = sumRowPre.parent as? View
                                        val nsslAnimPre = if (parentNsslPre != null) {
                                            runCatching { findFieldInHierarchy(parentNsslPre.javaClass, "mAnimationsEnabled")?.getBoolean(parentNsslPre) ?: true }.getOrDefault(true)
                                        } else false
                                        val summaryCardlessPre = AospPanelsBridge.isGroupCollapsingWithCards(sumRowPre) ||
                                            anyCardBgPre ||
                                            runCatching { findFieldInHierarchy(sumRowPre.javaClass, "mShowNoBackground")?.getBoolean(sumRowPre) == true }.getOrDefault(false)
                                        val singleUngroupPre = summaryCardlessPre && activeCntPre == 1
                                        val multiCollapsePre = nsslAnimPre && activeCntPre >= 2 && collapsedHPre > 0 && curSumHPre > collapsedHPre + dp(ncc, 12f)
                                        if (singleUngroupPre || multiCollapsePre) {
                                            AospPanelsBridge.setGroupCollapsingWithCards(sumRowPre, true)
                                        }
                                    }
                                }
                            }
                        }
                        // Pre-hook startAnimationToState (Invariant B2.2): align expanding child alpha=1f
                        // BEFORE viewState2.animateTo() runs so ViewState.startAlphaAnimation never
                        // creates an unwanted 0->1 alpha ObjectAnimator (milky translucent flash).
                        if (isStartAnim && AospPanelsBridge.isNotificationCardsEnabled()) {
                            (chain.thisObject as? View)?.let { ncc ->
                                val curExp = runCatching { nccExpandedField?.getBoolean(ncc) == true }.getOrDefault(false)
                                if (curExp) {
                                    val sumRowPre = (runCatching { nccContainingField?.get(ncc) as? View }.getOrNull())
                                        ?: (getObjectFieldInHierarchy(ncc, "mContainingNotification") as? View)
                                    val sumAhPre = sumRowPre?.let { sr ->
                                        (runCatching { (cachedPublicMethod(sr.javaClass, "getActualHeight", 0)?.invoke(sr) as? Number)?.toInt() }.getOrNull()) ?: sr.height
                                    } ?: 0
                                    val attached = getObjectFieldInHierarchy(ncc, "mAttachedChildren") as? List<*>
                                    attached?.forEach { c ->
                                        val childRow = c as? View ?: return@forEach
                                        if (isGroupChildRemovedOrDismissedFlag(childRow)) return@forEach
                                        if (AospPanelsBridge.shouldForceSwipedOuterCorners(childRow)) return@forEach
                                        if (abs(childRow.translationX) > dp(childRow, 2f)) return@forEach
                                        val vs = runCatching { cachedPublicMethod(childRow.javaClass, "getViewState", 0)?.invoke(childRow) }.getOrNull()
                                        val targetAlpha = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "mAlpha")?.getFloat(it) }.getOrNull() } ?: 1f
                                        val targetHidden = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "hidden")?.getBoolean(it) == true }.getOrNull() } ?: false
                                        if (!targetHidden && targetAlpha >= 0.99f) {
                                            abortViewStateAlphaAnimator(childRow)
                                            if ((sumAhPre <= 0 || childRow.translationY < sumAhPre - 1f) && childRow.visibility != View.VISIBLE) {
                                                childRow.visibility = View.VISIBLE
                                            }
                                            if (childRow.alpha < 0.99f) childRow.alpha = 1f
                                        }
                                    }
                                }
                            }
                        }
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            (chain.thisObject as? View)?.let { ncc ->
                                if (isSetExpanded) {
                                    val expArg = (chain.getArg(0) as? Boolean) ?: false
                                    syncGroupSurfacesImmediateOnToggle(ncc, expArg)
                                } else if (isPrepareExp || isStartAnim) {
                                    val curExp = runCatching { nccExpandedField?.getBoolean(ncc) == true }.getOrDefault(false)
                                    val sumRow = (runCatching { nccContainingField?.get(ncc) as? View }.getOrNull())
                                        ?: (getObjectFieldInHierarchy(ncc, "mContainingNotification") as? View)
                                    val attached = getObjectFieldInHierarchy(ncc, "mAttachedChildren") as? List<*>
                                    val groupHeaderView = (runCatching { nccGroupHeaderField?.get(ncc) as? View }.getOrNull())
                                        ?: (getObjectFieldInHierarchy(ncc, "mGroupHeader") as? View)
                                    if (curExp) {
                                        if (!isPrepareExp) {
                                            attached?.forEach { c ->
                                                val childRow = c as? View ?: return@forEach
                                                if (isGroupChildRemovedOrDismissedFlag(childRow)) return@forEach
                                                if (AospPanelsBridge.shouldForceSwipedOuterCorners(childRow)) return@forEach
                                                if (abs(childRow.translationX) > dp(childRow, 2f)) return@forEach
                                                val vs = runCatching { cachedPublicMethod(childRow.javaClass, "getViewState", 0)?.invoke(childRow) }.getOrNull()
                                                val targetAlpha = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "mAlpha")?.getFloat(it) }.getOrNull() } ?: 1f
                                                val targetHidden = vs?.let { runCatching { findFieldInHierarchy(it.javaClass, "hidden")?.getBoolean(it) == true }.getOrNull() } ?: false
                                                if (!targetHidden && targetAlpha >= 0.99f && childRow.alpha < 0.99f) {
                                                    abortViewStateAlphaAnimator(childRow)
                                                    val sumAhPost = sumRow?.let { sr ->
                                                        (runCatching { (cachedPublicMethod(sr.javaClass, "getActualHeight", 0)?.invoke(sr) as? Number)?.toInt() }.getOrNull()) ?: sr.height
                                                    } ?: 0
                                                    if ((sumAhPost <= 0 || childRow.translationY < sumAhPost - 1f) && childRow.visibility != View.VISIBLE) {
                                                        childRow.visibility = View.VISIBLE
                                                    }
                                                    childRow.alpha = 1f
                                                }
                                            }
                                            // Phase B atomic surface handoff once replacement children have drawable bounds
                                            val needCommit = pendingExpandedSurfaceHandoff[ncc] == true ||
                                                (sumRow != null && runCatching { findFieldInHierarchy(sumRow.javaClass, "mShowNoBackground")?.getBoolean(sumRow) == false }.getOrDefault(false))
                                            if (needCommit) {
                                                val firstReady = attached?.firstOrNull { c ->
                                                    val ch = c as? View ?: return@firstOrNull false
                                                    !isGroupChildRemovedOrDismissedFlag(ch) && isChildSurfaceGeometryReady(ch)
                                                }
                                                if (firstReady != null) {
                                                    commitExpandedGroupSurfaces(ncc, sumRow, attached, groupHeaderView)
                                                }
                                            }
                                            if (isExpandedGroupDismissReflow(sumRow, ncc)) {
                                                reconcileDismissReflowSurvivors(sumRow, ncc)
                                            } else {
                                                enforceGroupChildrenBottomClip(ncc, sumRow)
                                            }
                                        }
                                        syncExpandedGroupHeaderCardSurface(ncc)
                                        if (sumRow != null) {
                                            AospPanelsBridge.driveCardsImmediateNow(sumRow)
                                        }
                                    } else if (AospPanelsBridge.isGroupCollapsingWithCards(sumRow)) {
                                        if (isExpandedGroupDismissReflow(sumRow, ncc)) {
                                            reconcileDismissReflowSurvivors(sumRow, ncc)
                                        } else {
                                            enforceGroupChildrenBottomClip(ncc, sumRow)
                                        }
                                        syncExpandedGroupHeaderCardSurface(ncc)
                                    }
                                } else if (isUpdateClip) {
                                    val sumRow = (runCatching { nccContainingField?.get(ncc) as? View }.getOrNull())
                                        ?: (getObjectFieldInHierarchy(ncc, "mContainingNotification") as? View)
                                    if (pendingExpandedSurfaceHandoff[ncc] == true &&
                                        runCatching { nccExpandedField?.getBoolean(ncc) == true }.getOrDefault(false)
                                    ) {
                                        val attached = getObjectFieldInHierarchy(ncc, "mAttachedChildren") as? List<*>
                                        val firstReady = attached?.firstOrNull { c ->
                                            val ch = c as? View ?: return@firstOrNull false
                                            !isGroupChildRemovedOrDismissedFlag(ch) && isChildSurfaceGeometryReady(ch)
                                        }
                                        if (firstReady != null) {
                                            val groupHeaderView = (runCatching { nccGroupHeaderField?.get(ncc) as? View }.getOrNull())
                                                ?: (getObjectFieldInHierarchy(ncc, "mGroupHeader") as? View)
                                            commitExpandedGroupSurfaces(ncc, sumRow, attached, groupHeaderView)
                                        }
                                    }
                                    if (isExpandedGroupDismissReflow(sumRow, ncc)) {
                                        reconcileDismissReflowSurvivors(sumRow, ncc)
                                    } else {
                                        enforceGroupChildrenBottomClip(ncc, sumRow)
                                    }
                                    syncExpandedGroupHeaderCardSurface(ncc)
                                } else if (isRemoveNotif) {
                                    val sumRow = (runCatching { nccContainingField?.get(ncc) as? View }.getOrNull())
                                        ?: (getObjectFieldInHierarchy(ncc, "mContainingNotification") as? View)
                                    if (sumRow != null && (runCatching { nccExpandedField?.getBoolean(ncc) == true }.getOrDefault(false) || AospPanelsBridge.isGroupCollapsingWithCards(sumRow))) {
                                        dismissReflowActive[sumRow] = true
                                        if (isExpandedGroupDismissReflow(sumRow, ncc)) {
                                            reconcileDismissReflowSurvivors(sumRow, ncc)
                                        }
                                    }
                                    syncExpandedGroupHeaderCardSurface(ncc)
                                } else {
                                    syncExpandedGroupHeaderCardSurface(ncc)
                                }
                            }
                        }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl",
                loader
            )?.let { grpClass ->
                val headerField = runCatching { grpClass.getDeclaredField("oplusExpandHeader").apply { isAccessible = true } }.getOrNull()
                val badgeField = runCatching { grpClass.getDeclaredField("oplusCollapsedHeaderBage").apply { isAccessible = true } }.getOrNull()
                val iconField = runCatching { grpClass.getDeclaredField("icon").apply { isAccessible = true } }.getOrNull()
                val expandedPillField = runCatching { grpClass.getDeclaredField("expandedPill").apply { isAccessible = true } }.getOrNull()
                val numberViewField = runCatching { grpClass.getDeclaredField("numberView").apply { isAccessible = true } }.getOrNull()
                val wrapperField = runCatching { grpClass.getDeclaredField("headerWrapper").apply { isAccessible = true } }.getOrNull()

                fun syncNativeCollapsedGroupHeader(extObj: Any?, containerArg: Any? = null, explicitCount: Int? = null) {
                    if (extObj == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                    runCatching {
                        (headerField?.get(extObj) as? View)?.let { hdr ->
                            hdr.setRenderEffect(null)
                            hdr.alpha = 0f
                            hdr.visibility = View.GONE
                            hdr.isClickable = false
                            ensureTransparentNonNullBackground(hdr)
                        }
                        (badgeField?.get(extObj) as? View)?.let { badge ->
                            badge.alpha = 0f
                            badge.visibility = View.GONE
                        }
                        (iconField?.get(extObj) as? View)?.let { ic ->
                            ic.visibility = View.VISIBLE
                            ic.alpha = 1f
                        }
                        (expandedPillField?.get(extObj) as? View)?.let { pill ->
                            pill.visibility = View.GONE
                            pill.alpha = 0f
                            pill.background = null
                            pill.elevation = 0f
                            pill.translationZ = 0f
                        }
                        (numberViewField?.get(extObj) as? View)?.let { num ->
                            num.visibility = View.GONE
                            num.alpha = 0f
                        }

                        val wrapper = wrapperField?.get(extObj)
                        val container = (containerArg as? ViewGroup) ?: runCatching {
                            val row = if (wrapper != null) getObjectFieldInHierarchy(wrapper, "mRow") else null
                            if (row != null) cachedPublicMethod(row.javaClass, "getChildrenContainer", 0)?.invoke(row) as? ViewGroup else null
                        }.getOrNull()
                        val groupHeader = (if (container != null) getObjectFieldInHierarchy(container, "mGroupHeader") as? View else null)
                            ?: (if (wrapper != null) getObjectFieldInHierarchy(wrapper, "mView") as? View else null)
                            ?: return@runCatching
                        val summaryRowForHdr = if (container != null) {
                            getObjectFieldInHierarchy(container, "mContainingNotification") as? View
                        } else if (wrapper != null) {
                            getObjectFieldInHierarchy(wrapper, "mRow") as? View
                        } else null
                        val isChanging = isGroupTransitioning(summaryRowForHdr, container)

                        if (groupHeader.visibility != View.VISIBLE) groupHeader.visibility = View.VISIBLE
                        if (groupHeader.alpha < 1f) groupHeader.alpha = 1f
                        if (groupHeader.translationY != 0f) groupHeader.translationY = 0f
                        if (sysIconResId != 0) {
                            groupHeader.findViewById<View>(sysIconResId)?.let { ic ->
                                if (ic.visibility != View.VISIBLE) ic.visibility = View.VISIBLE
                                if (ic.alpha < 1f) ic.alpha = 1f
                            }
                        }

                        val ids = resIds(groupHeader.resources)
                        if (ids.topLine != 0) {
                            groupHeader.findViewById<View>(ids.topLine)?.let { tl ->
                                if (tl.visibility != View.VISIBLE) tl.visibility = View.VISIBLE
                            }
                        }
                        if (!isChanging) {
                            val count = explicitCount ?: runCatching {
                                if (container != null) {
                                    (cachedPublicMethod(container.javaClass, "getUntruncatedChildCount", 0)?.invoke(container) as? Number)?.toInt()
                                } else {
                                    null
                                }
                            }.getOrNull() ?: 0
                            if (ids.expandBtn != 0) {
                                groupHeader.findViewById<View>(ids.expandBtn)?.let { expBtn ->
                                    cachedPublicMethod(expBtn.javaClass, "setNumber", 1)?.invoke(expBtn, count)
                                }
                            }
                            expandButtonStylist?.invoke(groupHeader)
                        }
                        if (container != null) {
                            syncExpandedGroupHeaderCardSurface(container, groupHeader)
                        }
                    }
                }

                grpClass.declaredMethods.firstOrNull {
                    it.name == "updateSummaryHeaderBlurRadius" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-no-expand-hdr-fade", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        syncNativeCollapsedGroupHeader(chain.thisObject)
                        null
                    })
                }

                grpClass.declaredMethods.filter {
                    it.name == "reInflate" ||
                        it.name == "recreateOplusNotificationHeader" ||
                        it.name == "attachCollapsedGroupBadge" ||
                        it.name == "flushIcon" ||
                        it.name == "setExpandButtonNumber" ||
                        it.name == "updatePillBgAndNumberColor" ||
                        it.name == "updateGroupHeaderColor"
                }.forEach { method ->
                    val isSetNumber = method.name == "setExpandButtonNumber"
                    val isAttachBadge = method.name == "attachCollapsedGroupBadge"
                    val paramCount = method.parameterCount
                    ModuleRuntime.hookFast("panels:cos17-group-hdr-no-rendereffect:${method.name}:$paramCount", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            val containerArg = when {
                                isAttachBadge -> if (paramCount >= 3) chain.getArg(2) else null
                                isSetNumber -> null
                                else -> if (paramCount >= 1) chain.getArg(0) else null
                            }
                            val explicitCount = if (isSetNumber && paramCount >= 1) (chain.getArg(0) as? Number)?.toInt() else null
                            syncNativeCollapsedGroupHeader(chain.thisObject, containerArg, explicitCount)
                        }
                        res
                    })
                }

                // Restore AOSP collapsedHeaderMargin so 2 child single-line previews sit cleanly below AppName • timestamp topLine
                grpClass.declaredMethods.firstOrNull {
                    it.name == "getGroupTopMargin" && it.parameterCount == 7
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-top-margin", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        (chain.getArg(3) as? Number)?.toInt() ?: chain.proceed()
                    })
                }

                // Keep collapsing/expanded group child 0 anchored below mGroupHeader instead of piling at y=0 during 800ms collapse
                grpClass.declaredMethods.firstOrNull {
                    it.name == "getFirstYPosition" && it.parameterCount == 5
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-first-y-pos", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        (chain.getArg(4) as? Number)?.toInt() ?: chain.proceed()
                    })
                }

                grpClass.declaredMethods.firstOrNull {
                    it.name == "getGroupTopPaddingWhenCollapsed" && it.parameterCount == 3
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-collapsed-top-pad", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        (chain.getArg(0) as? Number)?.toInt() ?: chain.proceed()
                    })
                }

                grpClass.declaredMethods.firstOrNull {
                    it.name == "updateSingleLinePadding" && it.parameterCount == 2
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-singleline-pad", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val row = chain.getArg(0) as? View ?: return@Hooker null
                        val singleLine = runCatching {
                            cachedPublicMethod(row.javaClass, "getSingleLineView", 0)?.invoke(row) as? View
                        }.getOrNull() ?: return@Hooker null
                        val padStart = (getObjectFieldInHierarchy(chain.thisObject, "contentPaddingStart") as? Number)?.toInt()
                            ?: dp(singleLine, 16f)
                        val padEnd = (getObjectFieldInHierarchy(chain.thisObject, "contentPaddingEnd") as? Number)?.toInt()
                            ?: dp(singleLine, 16f)
                        if (singleLine.paddingStart != padStart || singleLine.paddingEnd != padEnd) {
                            singleLine.setPaddingRelative(padStart, singleLine.paddingTop, padEnd, singleLine.paddingBottom)
                        }
                        null
                    })
                }

                grpClass.declaredMethods.filter {
                    it.name == "layoutHeader"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-layout-hdr-clamp:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching {
                                val hdr = chain.args.firstOrNull { it is View } as? View
                                    ?: (wrapperField?.get(chain.thisObject)?.let { getObjectFieldInHierarchy(it, "mView") as? View })
                                if (hdr != null) {
                                    val maxH = dp(hdr, 48f)
                                    if (hdr.bottom - hdr.top > maxH) {
                                        hdr.bottom = hdr.top + maxH
                                    }
                                }
                            }
                        }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.NotificationChildrenContainerExtImp",
                loader
            )?.let { nccExtImpClass ->
                // Return false for isStackState() when native flat AOSP cards are active so
                // NotificationChildrenContainer.updateChildrenClipping() updates child visibility (0 vs 4)
                // live during group expansion on KEYGUARD and SHADE_LOCKED as well as SHADE!
                nccExtImpClass.declaredMethods.firstOrNull {
                    it.name == "isStackState" && it.parameterCount == 0
                }?.let { isStackMethod ->
                    ModuleRuntime.hookFast("panels:cos17-ncc-ext-not-stack-state", isStackMethod, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) false else chain.proceed()
                    })
                }
                nccExtImpClass.declaredMethods.firstOrNull {
                    it.name == "getScaleHeaderHeight"
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ncc-ext-scale-hdr", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val v = chain.args.firstOrNull { it is View } as? View
                        if (v != null) dp(v, 48f) else chain.proceed()
                    })
                }
                // When mChildrenExpanded == false, NotificationChildrenContainerExtImp.updateIntrinsicHeight
                // only returns getCollapsedHeight() if isChildrenExpandedAnimating() == true (which we force false);
                // otherwise it returns i3 (stale 880px expanded height!), freezing summaryRow at 880px for 120ms!
                nccExtImpClass.declaredMethods.firstOrNull {
                    it.name == "updateIntrinsicHeight" && it.parameterCount == 5
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ncc-ext-collapsed-intrinsic-h", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val ncc = chain.getArg(0) as? View
                        if (ncc != null) {
                            val isExp = runCatching { nccExpandedField?.getBoolean(ncc) == true }.getOrDefault(false)
                            if (!isExp) {
                                val colH = runCatching {
                                    (cachedPublicMethod(ncc.javaClass, "getCollapsedHeight", 0)?.invoke(ncc) as? Number)?.toInt()
                                }.getOrNull()
                                if (colH != null && colH > 0) {
                                    return@Hooker colH
                                }
                            }
                        }
                        chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl",
                loader
            )?.let { overlayClass ->
                val overlayContainerField = findFieldInHierarchy(overlayClass, "overlayContainer")
                val collapsedHdrField = findFieldInHierarchy(overlayClass, "opusCollapsedGroupHeader")
                val expandHdrField = findFieldInHierarchy(overlayClass, "expandGroupHeader")
                val iconContainerField = findFieldInHierarchy(overlayClass, "iconContainer")
                val getChildrenContainerMethod = cachedPublicMethod(overlayClass, "getChildrenContainer", 0)
                val groupOverlayViewClass = Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView",
                    loader
                )
                val setOverlayMaskMethod = groupOverlayViewClass?.let { cachedPublicMethod(it, "setOverlayMaskDrawer", 1) }
                val setStackMaskMethod = groupOverlayViewClass?.let { cachedPublicMethod(it, "setStackMaskDrawer", 1) }
                val setAodMaskMethod = groupOverlayViewClass?.let { cachedPublicMethod(it, "setAodMaskDrawer", 1) }
                val clearedOverlayMaskDrawers = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
                val nccCollapsedHdrVisAmtField = nccClass?.let { findFieldInHierarchy(it, "mCollapsedHeaderVisibleAmount") }
                val nccSetCollapsedHdrVisAmtMethod = nccClass?.let { cachedPublicMethod(it, "setCollapsedHeaderVisibleAmount", 1) }
                val sharedNullOneArg = arrayOf<Any?>(null)

                fun stripSingleOverlayView(ov: View) {
                    // OplusNotificationChildrenContainerOverlayExImpl.updateOverlayClipping() line 1401 calls
                    // overlayContainer.getBackground().setBounds(...) without a null check — keep non-null transparent!
                    ensureTransparentNonNullBackground(ov)
                    if (ov.alpha != 0f) ov.alpha = 0f
                    if (ov.visibility == View.VISIBLE) ov.visibility = View.INVISIBLE
                    if (groupOverlayViewClass?.isInstance(ov) == true && clearedOverlayMaskDrawers[ov] != true) {
                        clearedOverlayMaskDrawers[ov] = true
                        runCatching { setOverlayMaskMethod?.invoke(ov, *sharedNullOneArg) }
                        runCatching { setStackMaskMethod?.invoke(ov, *sharedNullOneArg) }
                        runCatching { setAodMaskMethod?.invoke(ov, *sharedNullOneArg) }
                    }
                }

                fun stripGroupOverlayWhiteMask(extObj: Any?, explicitView: View? = null) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    if (explicitView != null) stripSingleOverlayView(explicitView)
                    val fromField = if (extObj != null) {
                        runCatching { overlayContainerField?.get(extObj) as? View }.getOrNull()
                    } else null
                    if (fromField != null && fromField !== explicitView) stripSingleOverlayView(fromField)
                    if (extObj != null) {
                        runCatching {
                            (expandHdrField?.get(extObj) as? View)?.let { eh ->
                                if (eh.alpha != 0f) eh.alpha = 0f
                                if (eh.visibility != View.GONE) eh.visibility = View.GONE
                                if (eh.isClickable) eh.isClickable = false
                            }
                            val ncc = getChildrenContainerMethod?.invoke(extObj) as? View
                            (collapsedHdrField?.get(extObj) as? View)?.let { ch ->
                                if (ch.alpha != 1f) ch.alpha = 1f
                                if (ch.visibility != View.VISIBLE) ch.visibility = View.VISIBLE
                                if (ch.translationY != 0f) ch.translationY = 0f
                                if (ncc != null) syncExpandedGroupHeaderCardSurface(ncc, ch)
                            }
                            (iconContainerField?.get(extObj) as? View)?.let { ic ->
                                if (ic.translationY != 0f) ic.translationY = 0f
                            }
                            if (ncc != null) {
                                val curAmt = nccCollapsedHdrVisAmtField?.let { runCatching { it.getFloat(ncc) }.getOrNull() }
                                if (curAmt == null || curAmt < 0.999f) {
                                    (nccSetCollapsedHdrVisAmtMethod
                                        ?: cachedPublicMethod(ncc.javaClass, "setCollapsedHeaderVisibleAmount", 1))?.invoke(ncc, 1f)
                                }
                            }
                        }
                    }
                }

                overlayClass.declaredMethods.filter {
                    it.name == "onGroupOverlayAlphaChange" ||
                        it.name == "setOverlayVisibility" ||
                        it.name == "updateOverlayTranslation"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-overlay-keep-hdr:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        stripGroupOverlayWhiteMask(chain.thisObject)
                        null
                    })
                }

                overlayClass.declaredMethods.filter {
                    it.name == "updateGroupChildStateEx"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-overlay-child-state:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            stripGroupOverlayWhiteMask(chain.thisObject)
                        }
                        res
                    })
                }

                overlayClass.declaredMethods.filter {
                    it.name == "onAttachedChildrenCountChanged" ||
                        it.name == "flushBackground" ||
                        it.name == "updateOverlayClipping" ||
                        it.name == "onUiModeChanged" ||
                        it.name == "onOplusNotificationHeaderCreated"
                }.forEach { method ->
                    val isFlush = method.name == "flushBackground"
                    val paramCount = method.parameterCount
                    ModuleRuntime.hookFast("panels:cos17-group-overlay-strip:${method.name}:$paramCount", method, XposedInterface.Hooker { chain ->
                        val view = if (isFlush && paramCount >= 1) chain.getArg(0) as? View else null
                        val owner = if (isFlush && paramCount >= 2) chain.getArg(1) as? View else null
                        if (view != null && owner != null && surfaceOwners[view]?.get() !== owner) {
                            surfaceOwners[view] = WeakReference(owner)
                        }
                        if (isFlush && AospPanelsBridge.isNotificationCardsEnabled()) {
                            stripGroupOverlayWhiteMask(chain.thisObject, view)
                            return@Hooker null
                        }
                        val res = chain.proceed()
                        stripGroupOverlayWhiteMask(chain.thisObject, view)
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.material.NotificationSpotLightDelegate\$Companion",
                loader
            )?.declaredMethods?.filter { it.name == "draw" }?.forEach { method ->
                val paramCount = method.parameterCount
                ModuleRuntime.hookFast("panels:cos17-no-spotlight:$paramCount", method, XposedInterface.Hooker { chain ->
                    val view = if (paramCount >= 1) chain.getArg(0) as? View else null
                    if (isNotificationBlurTarget(view)) null else chain.proceed()
                })
            }

            // 4. Visually hide ColorOS HUN bottom gray drag bar (zoomDragView) via alpha=0f WITHOUT setting View.GONE,
            //    preserving HeadsUpZoomParamsKt.isSupportZoom (dragView.visibility == VISIBLE) for pull-down mini-window!
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl",
                loader
            )?.let { rowExClass ->
                val zoomDragField = runCatching {
                    rowExClass.getDeclaredField("zoomDragView").apply { isAccessible = true }
                }.getOrNull()
                rowExClass.declaredMethods.filter {
                    it.name == "onFinishInflate" ||
                        it.name == "reInflateViews" ||
                        it.name == "updateDragViewState" ||
                        it.name == "updateZoomViewVisible"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-hide-hun-drag:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching {
                                val drag = zoomDragField?.get(chain.thisObject) as? View ?: return@runCatching
                                drag.alpha = 0f
                                drag.background = null
                                (drag as? ImageView)?.imageAlpha = 0
                            }
                        }
                        res
                    })
                }

                // Prevent ColorOS stuck isChildrenExpandedAnimating=true and setGroupExpandContentAlpha(0f)
                // from zeroing collapsed single-line preview alpha & child spacing after GroupOverlayContainerView suppression!
                rowExClass.declaredMethods.firstOrNull {
                    it.name == "setChildrenExpandedAnimating" && it.parameterCount == 1
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-no-stuck-group-anim-set", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != false) chain.proceed(FALSE_ONE_ARG) else chain.proceed()
                    })
                }
                rowExClass.declaredMethods.firstOrNull {
                    it.name == "isChildrenExpandedAnimating" && it.parameterCount == 0
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-no-stuck-group-anim-get", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) false else chain.proceed()
                    })
                }
                rowExClass.declaredMethods.firstOrNull {
                    it.name == "setGroupExpandContentAlpha" && it.parameterCount == 1
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-keep-group-content-alpha-rowex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != 1.0f) chain.proceed(ONE_FLOAT_ONE_ARG) else chain.proceed()
                    })
                }
                rowExClass.declaredMethods.firstOrNull {
                    it.name == "getGroupExpandContentAlpha" && it.parameterCount == 0
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-get-group-content-alpha-rowex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) 1.0f else chain.proceed()
                    })
                }
                rowExClass.declaredMethods.firstOrNull {
                    it.name == "setGroupExpandHeaderAlpha" && it.parameterCount == 1
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-keep-group-header-alpha-rowex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != 1.0f) chain.proceed(ONE_FLOAT_ONE_ARG) else chain.proceed()
                    })
                }
                rowExClass.declaredMethods.firstOrNull {
                    it.name == "getGroupExpandHeaderAlpha" && it.parameterCount == 0
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-get-group-header-alpha-rowex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) 1.0f else chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl",
                loader
            )?.let { vsExClass ->
                vsExClass.declaredMethods.firstOrNull {
                    it.name == "setGroupExpandContentAlpha" && it.parameterCount == 1
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-keep-group-content-alpha-vsex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != 1.0f) chain.proceed(ONE_FLOAT_ONE_ARG) else chain.proceed()
                    })
                }
                vsExClass.declaredMethods.firstOrNull {
                    it.name == "getGroupExpandContentAlpha" && it.parameterCount == 0
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-get-group-content-alpha-vsex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) 1.0f else chain.proceed()
                    })
                }
                vsExClass.declaredMethods.firstOrNull {
                    it.name == "setGroupExpandHeaderAlpha" && it.parameterCount == 1
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-keep-group-header-alpha-vsex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != 1.0f) chain.proceed(ONE_FLOAT_ONE_ARG) else chain.proceed()
                    })
                }
                vsExClass.declaredMethods.firstOrNull {
                    it.name == "getGroupExpandHeaderAlpha" && it.parameterCount == 0
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-get-group-header-alpha-vsex", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) 1.0f else chain.proceed()
                    })
                }
            }

            // 5. Paint opaque M3 HUN card surface on NotificationBackgroundView & suppress Oplus material overwrite
            if (bgViewClass != null) {
                val hunFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
                val bgGetActualW = cachedPublicMethod(bgViewClass, "getActualWidth", 0)
                val rowGetActualH = cachedPublicMethod(rowClass, "getActualHeight", 0)
                val rowGetClipTop = cachedPublicMethod(rowClass, "getClipTopAmount", 0)
                val rowGetClipBot = cachedPublicMethod(rowClass, "getClipBottomAmount", 0)
                val rowIsChildInGroup = cachedPublicMethod(rowClass, "isChildInGroup", 0)
                val rowGetNotifParent = cachedPublicMethod(rowClass, "getNotificationParent", 0)
                val rowAreChildrenExpanded = cachedPublicMethod(rowClass, "areChildrenExpanded", 0)
                val rowIsSummaryWithChildren = cachedPublicMethod(rowClass, "isSummaryWithChildren", 0)
                bgViewClass.declaredMethods.firstOrNull {
                    it.name == "onDraw" && it.parameterCount == 1 && it.parameterTypes[0] == Canvas::class.java
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-hun-bg-draw", method, XposedInterface.Hooker { chain ->
                        val bgView = chain.thisObject as? View ?: return@Hooker chain.proceed()
                        val owner = findOwningRow(bgView)
                        val isHun = owner != null && styleHunRowAndBackground(owner, bgView)
                        if (isHun && owner != null) {
                            val canvas = chain.getArg(0) as? Canvas
                            if (canvas != null) {
                                val actualW = (runCatching {
                                    (bgGetActualW?.invoke(bgView) as? Number)?.toInt()
                                }.getOrNull() ?: bgView.width).coerceAtLeast(0).let { if (it > 0) it else bgView.width }
                                val actualH = (runCatching {
                                    (rowGetActualH?.invoke(owner) as? Number)?.toInt()
                                }.getOrNull() ?: bgView.height).coerceAtLeast(0).let { if (it > 0) it else bgView.height }
                                val clipTop = (runCatching {
                                    (rowGetClipTop?.invoke(owner) as? Number)?.toInt()
                                }.getOrNull() ?: 0).coerceAtLeast(0)
                                val clipBot = (runCatching {
                                    (rowGetClipBot?.invoke(owner) as? Number)?.toInt()
                                }.getOrNull() ?: 0).coerceAtLeast(0)
                                val topF = clipTop.toFloat()
                                val botF = (actualH - clipBot).coerceAtLeast(clipTop).toFloat()
                                if (actualW > 0 && botF > topF + 1f) {
                                    val r = dp(owner, 24f).toFloat().coerceAtMost((botF - topF) / 2f)
                                    hunFillPaint.color = AospPanelsBridge.resolveHunOpaqueSurfaceColor(owner.context)
                                    canvas.drawRoundRect(0f, topF, actualW.toFloat(), botF, r, r, hunFillPaint)
                                    return@Hooker null
                                }
                            }
                        }
                        if (!isHun && owner != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            val isChild = runCatching {
                                (rowIsChildInGroup?.invoke(owner) as? Boolean) == true
                            }.getOrDefault(false)
                            if (isChild) {
                                val parentRow = runCatching {
                                    rowGetNotifParent?.invoke(owner) as? View
                                }.getOrNull()
                                val parentExpanded = parentRow != null &&
                                    !AospPanelsBridge.isGroupPendingExpandedHandoff(parentRow) && (
                                    AospPanelsBridge.isGroupCollapsingWithCards(parentRow) ||
                                        runCatching { (rowAreChildrenExpanded?.invoke(parentRow) as? Boolean) == true }
                                            .getOrDefault(false)
                                    )
                                if (!parentExpanded) {
                                    return@Hooker null
                                }
                            } else {
                                val isSummary = runCatching {
                                    (rowIsSummaryWithChildren?.invoke(owner) as? Boolean) == true
                                }.getOrDefault(false)
                                if (isSummary) {
                                    val summaryExp = !AospPanelsBridge.isGroupPendingExpandedHandoff(owner) && (
                                        AospPanelsBridge.isGroupCollapsingWithCards(owner) ||
                                            runCatching { (rowAreChildrenExpanded?.invoke(owner) as? Boolean) == true }
                                                .getOrDefault(false)
                                        )
                                    if (summaryExp) {
                                        return@Hooker null
                                    }
                                }
                            }
                        }
                        if (!isHun && owner != null) {
                            ensureFallbackRowSurfaceFill(owner, bgView, knownNotHun = true)
                        }
                        val prev = drawingHunBg.get()
                        drawingHunBg.set(isHun || (owner != null && AospPanelsBridge.isNotificationCardsEnabled()))
                        try {
                            chain.proceed()
                        } finally {
                            if (prev == null) drawingHunBg.remove() else drawingHunBg.set(prev)
                        }
                    })
                }

                bgViewClass.declaredMethods.filter {
                    it.name == "setRadius" && it.parameterCount >= 2 &&
                        it.parameterTypes[0] == Float::class.javaPrimitiveType &&
                        it.parameterTypes[1] == Float::class.javaPrimitiveType
                }.forEach { method ->
                    ModuleRuntime.hookFast(
                        "panels:cos17-hun-bg-set-radius:${method.parameterCount}",
                        method,
                        XposedInterface.Hooker { chain ->
                            val bgView = chain.thisObject as? View
                            val owner = findOwningRow(bgView)
                            if (owner != null && bgView != null && AospPanelsBridge.isNotificationCardsEnabled() && isHeadsUpRow(owner)) {
                                val hunR = dp(owner, 24f).toFloat()
                                if (chain.getArg(0) == hunR && chain.getArg(1) == hunR) {
                                    return@Hooker chain.proceed()
                                }
                                val modified = chain.args.toTypedArray()
                                modified[0] = hunR
                                modified[1] = hunR
                                return@Hooker chain.proceed(modified)
                            }
                            chain.proceed()
                        },
                    )
                }

                bgViewClass.declaredMethods.filter {
                    it.name == "setCustomBackground" || it.name == "setTint"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-hun-bg-${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val bgView = chain.thisObject as? View
                        val owner = findOwningRow(bgView)
                        if (method.name == "setTint" && owner != null && bgView != null && AospPanelsBridge.isNotificationCardsEnabled() && isHeadsUpRow(owner)) {
                            val color = AospPanelsBridge.resolveHunFallbackSurfaceColor(owner.context)
                            val res = chain.proceed(arrayOf<Any?>(color))
                            styleHunRowAndBackground(owner, bgView)
                            return@Hooker res
                        }
                        val res = chain.proceed()
                        if (owner != null && bgView != null) {
                            if (!styleHunRowAndBackground(owner, bgView)) {
                                lastFallbackFillColor.remove(bgView)
                                ensureFallbackRowSurfaceFill(owner, bgView, knownNotHun = true)
                            }
                        }
                        res
                    })
                }

                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp",
                    loader
                )?.let { extClass ->
                    val getBgViewMethod = cachedPublicMethod(extClass, "getBgView", 0)
                    val bgViewField = findFieldInHierarchy(extClass, "bgView")

                    // Bypass ColorOS NotificationBackgroundViewExtImp.draw (ViewBlurProxy / PlatformBlurDrawable #404040 / HeadsUpShadowEdgeController)
                    // Deoptimize NotificationBackgroundView.onDraw as well so AOT-inlined getOplusStyle()==true never paints PlatformBlurDrawable!
                    bgViewClass?.declaredMethods?.firstOrNull {
                        it.name == "onDraw" && it.parameterCount == 1
                    }?.let { deoptimizeSafe(it) }
                    extClass.declaredMethods.firstOrNull {
                        it.name == "getOplusStyle" && it.parameterCount == 0
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-nbv-aosp-draw", method, XposedInterface.Hooker { chain ->
                            if (AospPanelsBridge.isNotificationCardsEnabled()) false else chain.proceed()
                        })
                    }

                    extClass.declaredMethods.firstOrNull {
                        it.name == "onHeadsUpStateChanged" && it.parameterCount == 1
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-hun-no-oplus-shadow-edge", method, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                            val res = chain.proceed()
                            val self = chain.thisObject
                            val bgv = runCatching {
                                (if (self != null) getBgViewMethod?.invoke(self) else null) as? View
                                    ?: (if (self != null) bgViewField?.get(self) else null) as? View
                            }.getOrNull()
                            val owner = findOwningRow(bgv)
                            if (owner != null && bgv != null) {
                                styleHunRowAndBackground(owner, bgv)
                            }
                            res
                        })
                    }

                    extClass.declaredMethods.firstOrNull {
                        it.name == "setDrawableMaterialColor" && it.parameterCount == 0
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-hun-no-oplus-matcolor", method, XposedInterface.Hooker { chain ->
                            if (drawingHunBg.get() == true) return@Hooker null
                            if (AospPanelsBridge.isNotificationCardsEnabled()) {
                                val self = chain.thisObject
                                val bgv = runCatching {
                                    (if (self != null) getBgViewMethod?.invoke(self) else null) as? View
                                        ?: (if (self != null) bgViewField?.get(self) else null) as? View
                                }.getOrNull()
                                val owner = findOwningRow(bgv)
                                if (owner != null) {
                                    if (bgv != null && isHeadsUpRow(owner)) {
                                        styleHunRowAndBackground(owner, bgv)
                                    }
                                    return@Hooker null
                                }
                            }
                            chain.proceed()
                        })
                    }
                }
            }

            rowClass.declaredMethods.filter {
                it.name == "setHeadsUp" || it.name == "setPinned" || it.name == "onFinishInflate"
            }.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-hun-state:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    (chain.thisObject as? View)?.let {
                        syncHunContentContrast(it, true)
                        if (!styleHunRowAndBackground(it)) {
                            ensureFallbackRowSurfaceFill(it)
                        }
                    }
                    res
                })
            }

            // 6. Style notification action buttons (strip ColorOS frosted gray box -> M3 transparent pill ripple + Monet accent text,
            //    while preserving Android 17 CallStyle colored Answer/Hang-up/Speaker pills!)
            fun styleActionButton(btn: TextView) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                if (btn is Button && btn.parent?.javaClass?.name?.endsWith("SmartReplyView") == true) {
                    smartReplyStylist?.invoke(btn)
                    return
                }
                var anc = btn.parent
                while (anc is View) {
                    val ancName = anc.javaClass.name
                    if (ancName.endsWith("CallLayout")) {
                        tightenCallLayoutActionButtons(anc)
                        return
                    }
                    if (ancName.endsWith("NotificationContentView") || ancName.endsWith("ExpandableNotificationRow")) break
                    anc = anc.parent
                }
                if (btn.text.isNullOrBlank()) return
                val ctx = btn.context
                val liveCtx = ctx.applicationContext ?: ctx
                val isDark = (liveCtx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                    Configuration.UI_MODE_NIGHT_YES
                val accent = resolvePrimaryAccentColor(liveCtx)
                if (styledActionButtons[btn] == accent && btn.background is RippleDrawable) {
                    if (btn.currentTextColor != accent) btn.setTextColor(accent)
                    return
                }
                if (btn.isForceDarkAllowed) btn.isForceDarkAllowed = false
                if (btn.currentTextColor != accent) btn.setTextColor(accent)
                if (btn.shadowRadius != 0f) btn.setShadowLayer(0f, 0f, 0f, Color.TRANSPARENT)
                if (btn.backgroundTintList != null) btn.backgroundTintList = null
                if (btn.minimumHeight != 0) btn.minimumHeight = 0
                if (btn.minHeight != 0) btn.minHeight = 0
                if (btn.includeFontPadding) btn.includeFontPadding = false
                val content = PillGradientDrawable().apply {
                    setColor(Color.TRANSPARENT)
                }
                val mask = PillGradientDrawable().apply {
                    setColor(Color.WHITE)
                }
                val rippleTint = ColorStateList.valueOf(
                    Color.argb(if (isDark) 42 else 30, Color.red(accent), Color.green(accent), Color.blue(accent))
                )
                btn.background = RippleDrawable(rippleTint, content, mask)
                val d = btn.resources.displayMetrics.density
                val padH = (12f * d).toInt()
                val padV = (4f * d).toInt()
                val newStart = maxOf(btn.paddingStart, padH)
                val newTop = minOf(btn.paddingTop, padV)
                val newEnd = maxOf(btn.paddingEnd, padH)
                val newBot = minOf(btn.paddingBottom, padV)
                if (btn.paddingStart != newStart || btn.paddingTop != newTop ||
                    btn.paddingEnd != newEnd || btn.paddingBottom != newBot
                ) {
                    btn.setPaddingRelative(newStart, newTop, newEnd, newBot)
                }
                styledActionButtons[btn] = accent
            }

            fun styleActionsInTree(root: View?) {
                if (root == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                val ids = resIds(root.resources)
                for (id in ids.actionIds) {
                    if (id != 0) {
                        (root.findViewById<View>(id) as? TextView)?.let { styleActionButton(it) }
                    }
                }
                val actionsGroup = (if (ids.actions != 0) root.findViewById<View>(ids.actions) else null) as? ViewGroup
                if (actionsGroup != null) {
                    actionsGroup.clipChildren = false
                    actionsGroup.clipToPadding = false
                    (actionsGroup.parent as? ViewGroup)?.let { p ->
                        p.clipChildren = false
                        p.clipToPadding = false
                    }
                    for (i in 0 until actionsGroup.childCount) {
                        (actionsGroup.getChildAt(i) as? TextView)?.let { styleActionButton(it) }
                    }
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.wrapper.ButtonMaterialWrapper",
                loader
            )?.let { wrapperClass ->
                wrapperClass.methods.filter {
                    (it.name == "applyMaterial" || it.name == "applyNormal") && it.parameterCount >= 2
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-btn-wrapper:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.getArg(1) as? TextView)?.let { styleActionButton(it) }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.NotificationContentView",
                loader
            )?.let { contentViewClass ->
                contentViewClass.declaredMethods.filter {
                    (it.name == "setContractedChild" || it.name == "setExpandedChild" || it.name == "setHeadsUpChild") &&
                        it.parameterCount == 1
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-content-actions:${method.name}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val child = chain.getArg(0) as? View
                        styleActionsInTree(child)
                        if (child != null) {
                            smartReplyStylist?.invoke(child)
                            expandButtonStylist?.invoke(child)
                        }
                        (chain.thisObject as? View)?.let { cv ->
                            findOwningRow(cv)?.let { row ->
                                syncHunContentContrast(row, true)
                                geminiSingleRowHeaderSyncer?.invoke(row)
                                styleHunRowAndBackground(row)
                            }
                        }
                        res
                    })
                }

                // Prevent 160ms double-text cross-fade (mSingleLineView <-> mContractedChild) when toggling group expansion,
                // matching NotificationContentView.java:1075-1082 instant updateViewVisibilities switch!
                val ncvContainingField = findFieldInHierarchy(contentViewClass, "mContainingNotification")
                val ncvVisibleTypeField = findFieldInHierarchy(contentViewClass, "mVisibleType")
                val ncvTransStartField = findFieldInHierarchy(contentViewClass, "mTransformationStartVisibleType")
                val ncvAnimStartField = findFieldInHierarchy(contentViewClass, "mAnimationStartVisibleType")
                val ncvUserExpandingField = findFieldInHierarchy(contentViewClass, "mUserExpanding")
                contentViewClass.declaredMethods.firstOrNull {
                    it.name == "selectLayout" && it.parameterCount == 2 &&
                        it.parameterTypes[0] == Boolean::class.javaPrimitiveType &&
                        it.parameterTypes[1] == Boolean::class.javaPrimitiveType
                }?.let { selectMethod ->
                    val selectFalseFalse = arrayOf<Any?>(false, false)
                    val selectFalseTrue = arrayOf<Any?>(false, true)
                    ModuleRuntime.hookFast("panels:cos17-ncv-no-singleline-crossfade", selectMethod, XposedInterface.Hooker { chain ->
                        val cv = chain.thisObject
                        val row = runCatching { ncvContainingField?.get(cv) as? View }.getOrNull()
                        fun finishSelect(result: Any?): Any? {
                            if (row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                syncHunContentContrast(row, isHeadsUpRow(row))
                            }
                            return result
                        }
                        val animate = (chain.getArg(0) as? Boolean) ?: false
                        val force = (chain.getArg(1) as? Boolean) ?: false
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            if (animate && (latestLsAnimatingToExpand || latestLsAnimatingToCollapse)) {
                                return@Hooker finishSelect(chain.proceed(if (force) selectFalseTrue else selectFalseFalse))
                            }
                            if (row != null) {
                                val isChild = runCatching {
                                    (cachedPublicMethod(row.javaClass, "isChildInGroup", 0)?.invoke(row) as? Boolean) == true
                                }.getOrDefault(false)
                                if (isChild) {
                                    val visType = runCatching { ncvVisibleTypeField?.getInt(cv) }.getOrNull() ?: -1
                                    val parentRow = runCatching {
                                        cachedPublicMethod(row.javaClass, "getNotificationParent", 0)?.invoke(row) as? View
                                    }.getOrNull()
                                    val collapsingCards = AospPanelsBridge.isGroupCollapsingWithCards(parentRow)
                                    if (collapsingCards && (visType == 0 || visType == 1)) {
                                        // Keep CONTRACTED (0) and auto-EXPANDED first child (1) steady while group card collapses!
                                        return@Hooker null
                                    }
                                    if (AospPanelsBridge.isGroupPendingExpandedHandoff(parentRow) && visType == 3) {
                                        // Keep SINGLELINE (3) steady until child visible height reaches >= 48dp and commits!
                                        return@Hooker null
                                    }
                                    val wasUserExp = cv != null && runCatching { ncvUserExpandingField?.getBoolean(cv) == true }.getOrDefault(false)
                                    val transStart = if (cv != null) runCatching { ncvTransStartField?.getInt(cv) ?: -1 }.getOrDefault(-1) else -1
                                    val animStart = if (cv != null) runCatching { ncvAnimStartField?.getInt(cv) ?: -1 }.getOrDefault(-1) else -1
                                    if (animate || wasUserExp || transStart != -1 || animStart != -1) {
                                        if (cv != null) {
                                            if (wasUserExp) runCatching { ncvUserExpandingField?.setBoolean(cv, false) }
                                            if (transStart != -1) runCatching { ncvTransStartField?.setInt(cv, -1) }
                                            if (animStart != -1) runCatching { ncvAnimStartField?.setInt(cv, -1) }
                                        }
                                        val argsToUse = if (force || wasUserExp || transStart != -1 || animStart != -1) selectFalseTrue else selectFalseFalse
                                        return@Hooker try {
                                            finishSelect(chain.proceed(argsToUse))
                                        } finally {
                                            if (cv != null && wasUserExp) {
                                                runCatching { ncvUserExpandingField?.setBoolean(cv, true) }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        finishSelect(chain.proceed())
                    })
                }
            }

            // Skip ColorOS StackStateAnimator.java:471-480 reset (child.setTranslationY(0f) + setScaleX/Y(1 - i*0.05f))
            // so expanding group children never overlap mGroupHeader at y=0 or shrink into a ColorOS stacked pyramid!
            val nsslRuntimeClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout",
                loader
            )
            nsslRuntimeClass?.declaredMethods?.firstOrNull {
                it.name == "getAnimExpandBecauseOfUserSlide" && it.parameterCount == 0
            }?.let { slideFlagMethod ->
                ModuleRuntime.hookFast("panels:cos17-nssl-no-group-pyramid-start", slideFlagMethod, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) true else chain.proceed()
                })
            }

            // Upper-card occlusion clip during transient overlap (group expansion & shelf emergence):
            // prevents a lower card sliding out from behind an upper card from drawing on top of the upper card!
            val rowDismissedField = findFieldInHierarchy(rowClass, "mDismissed")
            val rowRemovedField = findFieldInHierarchy(rowClass, "mRemoved")
            val rowActualHeightMethod = cachedPublicMethod(rowClass, "getActualHeight", 0)
            val rowIntrinsicHeightMethod = cachedPublicMethod(rowClass, "getIntrinsicHeight", 0)
            val rowClipBottomMethod = cachedPublicMethod(rowClass, "getClipBottomAmount", 0)
            val rowGetViewStateMethod = cachedPublicMethod(rowClass, "getViewState", 0)
            var vsNotGoneIndexField: java.lang.reflect.Field? = null

            val rowInRemovalField = findFieldInHierarchy(rowClass, "mInRemovalAnimation")
            val rowShowNoBgField = findFieldInHierarchy(rowClass, "mShowNoBackground")

            fun isEligibleStackRow(v: View, maxSwipePx: Float, minAlpha: Float): Boolean {
                if (!rowClass.isInstance(v) || v.visibility != View.VISIBLE || v.alpha < minAlpha) return false
                if (abs(v.translationX) > maxSwipePx || AospPanelsBridge.shouldForceSwipedOuterCorners(v)) return false
                if (isHeadsUpRow(v)) return false
                val dismissed = runCatching { rowDismissedField?.getBoolean(v) == true }.getOrDefault(false)
                if (dismissed) return false
                val removed = runCatching { rowRemovedField?.getBoolean(v) == true }.getOrDefault(false)
                if (removed) return false
                val inRemoval = runCatching { rowInRemovalField?.getBoolean(v) == true }.getOrDefault(false)
                return !inRemoval
            }

            fun visibleRowHeightPx(v: View): Int {
                var ah = (runCatching { (rowActualHeightMethod?.invoke(v) as? Number)?.toInt() }.getOrNull()) ?: v.height
                val cb = (runCatching { (rowClipBottomMethod?.invoke(v) as? Number)?.toInt() }.getOrNull()) ?: 0
                if (runCatching { findFieldInHierarchy(v.javaClass, "mIsSummaryWithChildren")?.getBoolean(v) == true }.getOrDefault(false)) {
                    val cont = runCatching { findFieldInHierarchy(v.javaClass, "mChildrenContainer")?.get(v) as? ViewGroup }.getOrNull()
                    if (cont != null && (AospPanelsBridge.isGroupCollapsingWithCards(v) || runCatching { nccExpandedField?.getBoolean(cont) == true }.getOrDefault(false))) {
                        var maxChildBot = 0
                        var activeKids = 0
                        for (ci in 0 until cont.childCount) {
                            val ch = cont.getChildAt(ci) ?: continue
                            if (!isChildVisuallyOccupyingGroupSlot(ch, cont)) continue
                            val chAh = (runCatching { (rowActualHeightMethod?.invoke(ch) as? Number)?.toInt() }.getOrNull()) ?: ch.height
                            val chBot = (ch.top + ch.translationY + chAh).roundToInt()
                            if (chBot > maxChildBot) maxChildBot = chBot
                            activeKids++
                        }
                        if (activeKids == 0 && runCatching { rowShowNoBgField?.getBoolean(v) == true }.getOrDefault(false)) {
                            return 0
                        }
                        if (maxChildBot > 0 && maxChildBot < ah) {
                            ah = maxChildBot
                        }
                    }
                }
                return (ah - cb).coerceAtLeast(0)
            }

            // Inside NotificationChildrenContainer, updateChildrenClipping() already sets mClipBottomAmount against
            // summaryRow.actualHeight; subtracting mClipBottomAmount here would collapse curBottom to summaryRow.actualHeight
            // or stale pre-expand clip values! Always use each child card's unclipped card height for inter-sibling seams.
            fun unclippedChildCardHeightPx(v: View): Int {
                val ah = (runCatching { (rowActualHeightMethod?.invoke(v) as? Number)?.toInt() }.getOrNull()) ?: 0
                if (ah > 0) return ah
                val ih = (runCatching { (rowIntrinsicHeightMethod?.invoke(v) as? Number)?.toInt() }.getOrNull()) ?: 0
                return if (ih > 0) ih else v.height.coerceAtLeast(0)
            }

            val nccActualHeightField = nccClass?.let { findFieldInHierarchy(it, "mActualHeight") }
            val nccUserSwipingField = nccClass?.let { findFieldInHierarchy(it, "mIsUserSwipingToExpandRow") }
            val nccUpdateClippingMethod = nccClass?.let { cachedPublicMethod(it, "updateChildrenClipping", 0) }
            val rowChildrenContainerField = findFieldInHierarchy(rowClass, "mChildrenContainer")
            val rowIsSummaryField = findFieldInHierarchy(rowClass, "mIsSummaryWithChildren")

            // P0-2 / P0-3 single-owner AOSP-parity clipping trigger: run NCC.updateChildrenClipping()
            // on non-HeadsUp summary height frames during expand/collapse transitions, while gating out
            // confirmed expanded-group dismiss reflow (2->1 / 3->2) so rising surviving children are
            // never squashed into thin slivers against the shrinking summaryRow.actualHeight.
            val nccAttachedFieldForClip = nccClass?.let { findFieldInHierarchy(it, "mAttachedChildren") }
            val nccClipBottomFieldForClip = nccClass?.let { findFieldInHierarchy(it, "mClipBottomAmount") }
            rowClass.declaredMethods.firstOrNull {
                it.name == "setActualHeight" && it.parameterCount == 2 &&
                    it.parameterTypes[0] == Int::class.javaPrimitiveType &&
                    it.parameterTypes[1] == Boolean::class.javaPrimitiveType
            }?.let { rowSetAh ->
                ModuleRuntime.hookFast("panels:cos17-enr-summary-clip-parity", rowSetAh, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        val row = chain.thisObject as? View
                        if (row != null && !isHeadsUpRow(row) &&
                            runCatching { rowIsSummaryField?.getBoolean(row) == true }.getOrDefault(false)
                        ) {
                            val container = runCatching { rowChildrenContainerField?.get(row) as? View }.getOrNull()
                            if (container != null) {
                                val isUserSwiping = runCatching { nccUserSwipingField?.getBoolean(container) == true }.getOrDefault(false)
                                val isExp = runCatching { nccExpandedField?.getBoolean(container) == true }.getOrDefault(false)
                                val isCollapsingCards = AospPanelsBridge.isGroupCollapsingWithCards(row)
                                val actualH = (runCatching {
                                    (rowActualHeightMethod?.invoke(row) as? Number)?.toInt()
                                }.getOrNull()) ?: (chain.getArg(0) as? Number)?.toInt()
                                if (!isUserSwiping && (isExp || isCollapsingCards) && actualH != null && actualH >= 0) {
                                    runCatching { nccActualHeightField?.setInt(container, actualH) }
                                }
                                var inDismissReflow = false
                                var loneActiveSurvivor: View? = null
                                var activeSurvivorCount = 0
                                if (!isUserSwiping && (isExp || isCollapsingCards)) {
                                    val attached = runCatching { nccAttachedFieldForClip?.get(container) as? List<*> }.getOrNull()
                                    if (attached != null) {
                                        var dismissedCount = 0
                                        var activeCount = 0
                                        var anySurvivorExceeds = false
                                        val sumH = actualH ?: row.height
                                        for (c in attached) {
                                            val ch = c as? View ?: continue
                                            if (isGroupChildRemovedOrDismissedFlag(ch)) {
                                                dismissedCount++
                                            } else {
                                                activeCount++
                                                loneActiveSurvivor = ch
                                                val chAh = (runCatching { (rowActualHeightMethod?.invoke(ch) as? Number)?.toInt() }.getOrNull()) ?: ch.height
                                                if (chAh > 0 && sumH > 0 && ch.translationY + chAh > sumH + 2f) {
                                                    anySurvivorExceeds = true
                                                }
                                            }
                                        }
                                        activeSurvivorCount = activeCount
                                        if (isCollapsingCards && activeCount >= 2) {
                                            dismissReflowActive.remove(row)
                                        } else if (dismissedCount > 0) {
                                            dismissReflowActive[row] = true
                                            inDismissReflow = true
                                        } else if (dismissReflowActive[row] == true) {
                                            if (anySurvivorExceeds) {
                                                inDismissReflow = true
                                            } else {
                                                dismissReflowActive.remove(row)
                                            }
                                        }
                                    }
                                }
                                if (inDismissReflow) {
                                    val sumH = (actualH ?: row.height).coerceAtLeast(0)
                                    val nccClipBottom = runCatching { nccClipBottomFieldForClip?.getInt(container) ?: 0 }.getOrDefault(0)
                                    if (nccClipBottom <= 0) {
                                        val attached = runCatching { nccAttachedFieldForClip?.get(container) as? List<*> }.getOrNull()
                                        val activeSurvivors = ArrayList<View>(attached?.size ?: 0)
                                        attached?.forEach { c ->
                                            val ch = c as? View ?: return@forEach
                                            if (ch.visibility == View.GONE || isGroupChildRemovedOrDismissedFlag(ch)) return@forEach
                                            if (ch.visibility == View.INVISIBLE) ch.visibility = View.VISIBLE
                                            val curCb = (runCatching { (rowClipBottomMethod?.invoke(ch) as? Number)?.toInt() }.getOrNull()) ?: 0
                                            if (curCb > 0) {
                                                runCatching { cachedPublicMethod(ch.javaClass, "setClipBottomAmount", 1)?.invoke(ch, 0) }
                                                runCatching {
                                                    val vs = rowGetViewStateMethod?.invoke(ch)
                                                    if (vs != null) findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, 0)
                                                }
                                            }
                                            activeSurvivors.add(ch)
                                        }
                                        if (sumH > 0 && activeSurvivors.isNotEmpty()) {
                                            val gapPx = dp(container, 2f).toFloat()
                                            val headerMinTop = if (activeSurvivors.size >= 2) {
                                                val hdr = (runCatching { nccGroupHeaderField?.get(container) as? View }.getOrNull())
                                                    ?: (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                                                val hdrH = if (hdr != null && hdr.visibility == View.VISIBLE && hdr.alpha > 0.05f) {
                                                    (hdr.bottom - hdr.top).coerceAtLeast(0)
                                                } else 0
                                                if (hdrH > 0) hdrH + gapPx else 0f
                                            } else 0f
                                            var maxBottom = sumH.toFloat()
                                            for (idx in activeSurvivors.lastIndex downTo 0) {
                                                val ch = activeSurvivors[idx]
                                                val chAh = ((runCatching { (rowActualHeightMethod?.invoke(ch) as? Number)?.toInt() }.getOrNull()) ?: ch.height).coerceAtLeast(0)
                                                if (chAh <= 0) continue
                                                val minAllowedTop = if (idx == 0) headerMinTop else 0f
                                                if (maxBottom >= chAh) {
                                                    val maxTop = (maxBottom - chAh).coerceAtLeast(minAllowedTop)
                                                    if (ch.translationY > maxTop) {
                                                        ch.translationY = maxTop
                                                    }
                                                }
                                                if (activeSurvivors.size == 1) {
                                                    val hdr = (runCatching { nccGroupHeaderField?.get(container) as? View }.getOrNull())
                                                        ?: (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                                                    if (hdr != null) {
                                                        val hdrH = (hdr.bottom - hdr.top).coerceAtLeast(dp(container, 24f))
                                                        if (ch.translationY < hdrH.toFloat()) {
                                                            if (hdr.alpha != 0f) hdr.alpha = 0f
                                                            if (hdr.visibility != View.INVISIBLE) hdr.visibility = View.INVISIBLE
                                                            getObjectFieldInHierarchy(container, "mHeaderViewState")?.let { hvs ->
                                                                runCatching { findFieldInHierarchy(hvs.javaClass, "mAlpha")?.setFloat(hvs, 0f) }
                                                                runCatching { findFieldInHierarchy(hvs.javaClass, "hidden")?.setBoolean(hvs, true) }
                                                            }
                                                        }
                                                    }
                                                }
                                                if (ch.translationY + chAh > sumH + 1f) {
                                                    val chFullH = maxOf(chAh, ch.height).coerceAtLeast(1)
                                                    val safetyClip = kotlin.math.ceil((ch.translationY + chAh - sumH).toDouble()).toInt().coerceIn(0, chFullH)
                                                    runCatching { cachedPublicMethod(ch.javaClass, "setClipBottomAmount", 1)?.invoke(ch, safetyClip) }
                                                    runCatching {
                                                        val vs = rowGetViewStateMethod?.invoke(ch)
                                                        if (vs != null) findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, safetyClip)
                                                    }
                                                }
                                                maxBottom = ch.translationY - gapPx
                                            }
                                        }
                                    }
                                } else {
                                    if (!isUserSwiping && !isExp && isCollapsingCards && activeSurvivorCount >= 2) {
                                        val attachedCheck = runCatching { nccAttachedFieldForClip?.get(container) as? List<*> }.getOrNull()
                                        var firstActiveAh = 0
                                        if (attachedCheck != null) {
                                            for (c in attachedCheck) {
                                                val ch = c as? View ?: continue
                                                if (!isGroupChildRemovedOrDismissedFlag(ch)) {
                                                    firstActiveAh = ((runCatching { (rowActualHeightMethod?.invoke(ch) as? Number)?.toInt() }.getOrNull()) ?: ch.height).coerceAtLeast(0)
                                                    break
                                                }
                                            }
                                        }
                                        val collapsedH = (runCatching {
                                            (cachedPublicMethod(container.javaClass, "getCollapsedHeight", 0)?.invoke(container) as? Number)?.toInt()
                                        }.getOrNull()) ?: 0
                                        if ((firstActiveAh in 1..dp(row, 48f)) ||
                                            (collapsedH > 0 && actualH != null && actualH <= collapsedH + dp(row, 24f))
                                        ) {
                                            finalizeCollapsedGroupSurfacesNow(container)
                                        } else {
                                            runCatching { nccUpdateClippingMethod?.invoke(container) }
                                            enforceGroupChildrenBottomClip(container, row)
                                        }
                                    } else {
                                        runCatching { nccUpdateClippingMethod?.invoke(container) }
                                    }
                                }
                            }
                        }
                    }
                    res
                })
            }

            // Keep updateBackgroundForGroupState aligned with actual areChildrenExpanded (not isGroupExpansionChanging)
            // so collapsing group children never turn mBackgroundNormal back ON as inner rounded pills during collapse!
            rowClass.declaredMethods.firstOrNull {
                it.name == "updateBackgroundForGroupState" && it.parameterCount == 0
            }?.let { updBgMethod ->
                ModuleRuntime.hookFast("panels:cos17-enr-group-bg-state", updBgMethod, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val row = chain.thisObject as? View
                    if (row != null && AospPanelsBridge.isNotificationCardsEnabled() && !isHeadsUpRow(row)) {
                        runCatching {
                            val isChild = (cachedPublicMethod(row.javaClass, "isChildInGroup", 0)?.invoke(row) as? Boolean) == true
                            if (isChild) {
                                val parentRow = cachedPublicMethod(row.javaClass, "getNotificationParent", 0)?.invoke(row) as? View
                                val parentExp = parentRow != null &&
                                    !AospPanelsBridge.isGroupPendingExpandedHandoff(parentRow) && (
                                    AospPanelsBridge.isGroupCollapsingWithCards(parentRow) ||
                                        (cachedPublicMethod(parentRow.javaClass, "areChildrenExpanded", 0)?.invoke(parentRow) as? Boolean) == true
                                    )
                                val keepChildBg = parentExp ||
                                    abs(row.translationX) > dp(row, 4f) ||
                                    isGroupChildRemovedOrDismissedFlag(row)
                                findFieldInHierarchy(row.javaClass, "mShowNoBackground")?.setBoolean(row, !keepChildBg)
                                (getObjectFieldInHierarchy(row, "mBackgroundNormal") as? View)?.let { bg ->
                                    bg.visibility = if (keepChildBg) View.VISIBLE else View.INVISIBLE
                                    if (keepChildBg) {
                                        if (bg.alpha < 0.99f) bg.alpha = 1f
                                        findFieldInHierarchy(bg.javaClass, "mDrawableAlpha")?.setInt(bg, 255)
                                    }
                                }
                                if (!keepChildBg) AospPanelsBridge.releaseCardBlur(row)
                            } else {
                                val isSummary = (cachedPublicMethod(row.javaClass, "isSummaryWithChildren", 0)?.invoke(row) as? Boolean) == true
                                if (isSummary) {
                                    val summaryExp = !AospPanelsBridge.isGroupPendingExpandedHandoff(row) && (
                                        AospPanelsBridge.isGroupCollapsingWithCards(row) ||
                                            (cachedPublicMethod(row.javaClass, "areChildrenExpanded", 0)?.invoke(row) as? Boolean) == true
                                        )
                                    findFieldInHierarchy(row.javaClass, "mShowNoBackground")?.setBoolean(row, summaryExp)
                                    (getObjectFieldInHierarchy(row, "mBackgroundNormal") as? View)?.let { bg ->
                                        bg.visibility = if (summaryExp) View.INVISIBLE else View.VISIBLE
                                        if (!summaryExp) {
                                            if (bg.alpha < 0.99f) bg.alpha = 1f
                                            findFieldInHierarchy(bg.javaClass, "mDrawableAlpha")?.setInt(bg, 255)
                                        }
                                    }
                                    if (summaryExp) AospPanelsBridge.releaseCardBlur(row)
                                }
                            }
                        }
                    }
                    res
                })
            }

            HookLog.i(TAG, "Installed ColorOS 17 local blur suppression + Android 17 M3 Heads-Up Banner hooks")
        }.onFailure {
            HookLog.w(TAG, "Local blur suppression / HUN hook skipped", it)
        }
    }

    /**
     * Fixes ColorOS `SmartReplyView.setButtonColors(Button)` early-return (`if (z) return;`) so
     * smart action & reply pills (`[M] Email contact`, etc.) always render high-contrast M3 text,
     * stroke, and subtle tonal fill in both Light Mode and Dark Mode while keeping colorful app
     * compound drawables (like Gmail's `M`) completely untouched.
     */
    private fun installSmartReplyChipContrastFix(loader: ClassLoader) {
        runCatching {
            val smartReplyClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.policy.SmartReplyView",
                loader
            ) ?: return

            fun styleSmartChip(btn: Button) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                // Preserve ROM's contrast-computed colors on colorized notifications
                var p: View? = btn.parent as? View
                var depth = 0
                while (p != null && depth < 14) {
                    if (p.javaClass.name.endsWith("ExpandableNotificationRow")) {
                        if (isNotificationColorized(p)) return
                        break
                    }
                    p = p.parent as? View
                    depth++
                }
                val ctx = btn.context
                val liveCtx = ctx.applicationContext ?: ctx
                val isDark = (liveCtx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                    Configuration.UI_MODE_NIGHT_YES
                val textColor = liveCtx.getColor(
                    if (isDark) android.R.color.system_neutral1_50 else android.R.color.system_neutral1_900
                )
                val strokeColor = if (isDark) 0x42FFFFFF else 0x2E000000
                val fillColor = if (isDark) 0x16FFFFFF else 0x0C000000
                val styleKey = (textColor * 31) xor strokeColor xor fillColor

                val curRipple = btn.background as? RippleDrawable
                val curLayer0 = if (curRipple != null && curRipple.numberOfLayers > 0) curRipple.getDrawable(0) else null
                if (styledSmartChips[btn] == styleKey && curLayer0 is PillGradientDrawable) {
                    if (btn.currentTextColor != textColor) btn.setTextColor(textColor)
                    return
                }

                if (btn.isForceDarkAllowed) btn.isForceDarkAllowed = false
                if (btn.currentTextColor != textColor) btn.setTextColor(textColor)
                btn.setShadowLayer(0f, 0f, 0f, Color.TRANSPARENT)
                if (btn.backgroundTintList != null) btn.backgroundTintList = null
                if (btn.stateListAnimator != null) btn.stateListAnimator = null
                if (btn.elevation != 0f) btn.elevation = 0f

                val strokePx = dp(btn, 1f).coerceAtLeast(1)
                val rippleColor = if (isDark) 0x2EFFFFFF else 0x1F000000
                val content = PillGradientDrawable().apply {
                    setColor(fillColor)
                    setStroke(strokePx, strokeColor)
                }
                val mask = PillGradientDrawable().apply {
                    setColor(Color.WHITE)
                }
                btn.background = RippleDrawable(ColorStateList.valueOf(rippleColor), content, mask)
                val padH = dp(btn, 12f)
                val minH = dp(btn, 32f)
                if (btn.minimumHeight < minH) {
                    btn.minimumHeight = minH
                }
                if (btn.paddingStart < padH || btn.paddingEnd < padH) {
                    btn.setPaddingRelative(padH, btn.paddingTop, padH, btn.paddingBottom)
                }
                styledSmartChips[btn] = styleKey
            }

            fun styleSmartRepliesInTree(root: View?) {
                if (root == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                if (root is Button && root.parent?.let { smartReplyClass.isInstance(it) } == true) {
                    styleSmartChip(root)
                    return
                }
                if (smartReplyClass.isInstance(root) && root is ViewGroup) {
                    for (i in 0 until root.childCount) {
                        (root.getChildAt(i) as? Button)?.let { styleSmartChip(it) }
                    }
                    return
                }
                if (root is ViewGroup) {
                    for (i in 0 until root.childCount) {
                        styleSmartRepliesInTree(root.getChildAt(i))
                    }
                }
            }

            smartReplyStylist = ::styleSmartRepliesInTree

            smartReplyClass.declaredMethods.firstOrNull {
                it.name == "setButtonColors" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-smart-reply-btn-colors", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    (chain.getArg(0) as? Button)?.let { styleSmartChip(it) }
                    res
                })
            }

            smartReplyClass.declaredMethods.filter {
                it.name == "addPreInflatedButtons" ||
                    it.name == "setBackgroundTintColor" ||
                    it.name == "onMeasure"
            }.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-smart-reply-sync:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val group = chain.thisObject as? ViewGroup
                    if (group != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                        for (i in 0 until group.childCount) {
                            (group.getChildAt(i) as? Button)?.let { styleSmartChip(it) }
                        }
                    }
                    res
                })
            }
            HookLog.i(TAG, "Installed SmartReplyView M3 full-pill capsule styling (untouched app icons)")
        }.onFailure {
            HookLog.w(TAG, "SmartReplyView contrast hook skipped", it)
        }
    }

    /**
     * Enforces `marble` Android 17 M3 notification spacing:
     * - `6.0dp` between lockscreen media and the first notification
     * - `2.0dp` between adjacent notification cards (`mPaddingBetweenElements = 2dp`)
     * - `16.0dp` between Alerting and Silent sections (`mGapHeight = 16dp`)
     * - `2.0dp` between expanded group children (`mChildPadding = 2dp`, `mDividerHeight = 2dp`)
     */
    private fun installNotificationSpacingFix(loader: ClassLoader) {
        runCatching {
            fun applyAlgorithmDimens(algo: Any, density: Float) {
                val cardGap = (2f * density).roundToInt()
                val sectionGap = (16f * density).roundToInt()
                // SectionHeaderView is hidden on Lockscreen, so Alerting & Silent cards join with 2dp (4dp inner corners)
                val lsSectionGap = cardGap
                setNumericFieldInHierarchy(algo, "mPaddingBetweenElements", cardGap)
                setNumericFieldInHierarchy(algo, "mGapHeight", sectionGap)
                setNumericFieldInHierarchy(algo, "mGapHeightOnLockscreen", lsSectionGap)
                setNumericFieldInHierarchy(algo, "mBundleGapHeight", cardGap)
                setNumericFieldInHierarchy(algo, "mBundleExpandedGapHeight", cardGap)
                setNumericFieldInHierarchy(algo, "mGroupingDisabledSectionGapHeight", sectionGap)
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout",
                loader
            )?.let { nsslClass ->
                fun applyStackSpacing(nssl: View, force: Boolean = false) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val density = nssl.resources.displayMetrics.density
                    val densityKey = (density * 1000f).roundToInt()
                    if (!force && appliedStackSpacingDensity[nssl] == densityKey) return
                    val cardGap = (2f * density).roundToInt()
                    val sectionGap = (16f * density).roundToInt()
                    setNumericFieldInHierarchy(nssl, "mPaddingBetweenElements", cardGap)
                    setNumericFieldInHierarchy(nssl, "mGapHeight", sectionGap)
                    getObjectFieldInHierarchy(nssl, "mStackScrollAlgorithm")?.let { algo ->
                        applyAlgorithmDimens(algo, density)
                    }
                    appliedStackSpacingDensity[nssl] = densityKey
                }

                nsslClass.declaredMethods.filter {
                    it.name == "initView" || it.name == "onConfigurationChanged" || it.name == "onMeasure"
                }.forEach { method ->
                    val isMeasure = method.name == "onMeasure"
                    ModuleRuntime.hookFast("panels:cos17-stack-spacing:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (isMeasure) {
                            (chain.thisObject as? View)?.let { applyStackSpacing(it, force = false) }
                            chain.proceed()
                        } else {
                            val res = chain.proceed()
                            (chain.thisObject as? View)?.let {
                                applyStackSpacing(it, force = true)
                                it.requestLayout()
                            }
                            res
                        }
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm",
                loader
            )?.let { algoClass ->

                algoClass.declaredMethods.filter {
                    it.name == "initView" && it.parameterCount >= 1 && Context::class.java.isAssignableFrom(it.parameterTypes[0])
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-algo-init:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            val ctx = chain.getArg(0) as? Context
                            val self = chain.thisObject
                            if (ctx != null && self != null) {
                                applyAlgorithmDimens(self, ctx.resources.displayMetrics.density)
                            }
                        }
                        res
                    })
                }

                val sbnIsCallCache = Collections.synchronizedMap(WeakHashMap<Any, Boolean>())
                var cachedRowClass: Class<*>? = null
                var cachedRowGetEntry: Method? = null
                var cachedRowEntryField: Field? = null
                var cachedRowGetEntryAdapter: Method? = null
                var cachedEntryClass: Class<*>? = null
                var cachedEntryGetSbn: Method? = null

                algoClass.declaredMethods.firstOrNull {
                    it.name == "getGapHeightForChild" && it.parameterCount == 6
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-algo-section-gap", method, XposedInterface.Hooker { chain ->
                        val rawGap = (chain.proceed() as? Number)?.toFloat() ?: 0f
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker rawGap
                        val visibleIdx = (chain.getArg(1) as? Number)?.toInt() ?: 0
                        if (visibleIdx <= 0) return@Hooker rawGap
                        val curr = chain.getArg(2) as? View ?: return@Hooker rawGap
                        val prev = chain.getArg(3) as? View ?: return@Hooker rawGap
                        val prevName = cachedSimpleName(prev.javaClass)
                        if (prevName == "MediaContainerView" && chain.getArg(5) == true &&
                            isExpandableRowFast(curr) && AospPanelsBridge.isPanelFeatureEnabled("media")
                        ) {
                            // The stack adds its 2dp divider separately, including for bundled rows.
                            val density = curr.resources.displayMetrics.density
                            val extraGap = (6f * density).roundToInt() - (2f * density).roundToInt()
                            val fractionToShade = ((chain.getArg(4) as? Number)?.toFloat() ?: 0f).coerceIn(0f, 1f)
                            return@Hooker extraGap + (rawGap - extraGap) * fractionToShade
                        }
                        if (rawGap > 0.5f) return@Hooker rawGap
                        val currName = cachedSimpleName(curr.javaClass)
                        if (prevName.contains("SectionHeader") || currName.contains("FooterView")) {
                            return@Hooker rawGap
                        }
                        if (currName.contains("SectionHeader")) {
                            val density = curr.resources.displayMetrics.density
                            val fractionToShade = ((chain.getArg(4) as? Number)?.toFloat() ?: 0f).coerceIn(0f, 1f)
                            val onKeyguard = (chain.getArg(5) as? Boolean) ?: false
                            // ColorOS SectionHeaderView (54dp) already embeds 17.25dp top & bottom padding;
                            // 4dp divider gap yields total visual section spacing matching marble AOSP 48dp header.
                            return@Hooker if (onKeyguard) (4f * density * fractionToShade) else (4f * density)
                        }
                        // Aligned with marble Android 17: keep 12dp/16dp detached gap after CallStyle / ongoing call
                        // notifications (so Ongoing call is a standalone 24dp card on lockscreen & shade).
                        val prevIsCall = runCatching {
                            val prevCls = prev.javaClass
                            if (prevCls !== cachedRowClass) {
                                cachedRowGetEntry = cachedPublicMethod(prevCls, "getEntry", 0)
                                cachedRowEntryField = findFieldInHierarchy(prevCls, "mEntry")
                                cachedRowGetEntryAdapter = cachedPublicMethod(prevCls, "getEntryAdapter", 0)
                                cachedRowClass = prevCls
                            }
                            val entry = cachedRowGetEntry?.invoke(prev)
                                ?: cachedRowEntryField?.get(prev)
                                ?: cachedRowGetEntryAdapter?.invoke(prev)
                                ?: return@runCatching false
                            val entryCls = entry.javaClass
                            if (entryCls !== cachedEntryClass) {
                                cachedEntryGetSbn = cachedPublicMethod(entryCls, "getSbn", 0)
                                cachedEntryClass = entryCls
                            }
                            val sbn = cachedEntryGetSbn?.invoke(entry) as? android.service.notification.StatusBarNotification
                                ?: return@runCatching false
                            sbnIsCallCache[sbn] ?: run {
                                val n = sbn.notification
                                val isCall = n != null && (n.category == android.app.Notification.CATEGORY_CALL ||
                                    n.extras?.getString(android.app.Notification.EXTRA_TEMPLATE)?.contains("CallStyle") == true)
                                sbnIsCallCache[sbn] = isCall
                                isCall
                            }
                        }.getOrDefault(false)
                        if (prevIsCall) {
                            val onKeyguard = (chain.getArg(5) as? Boolean) ?: false
                            val density = curr.resources.displayMetrics.density
                            return@Hooker if (onKeyguard) (10f * density) else (14f * density)
                        }
                        return@Hooker rawGap
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer",
                loader
            )?.let { childrenClass ->
                fun applyGroupSpacing(container: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val gap = dp(container, 2f)
                    setNumericFieldInHierarchy(container, "mChildPadding", gap)
                    setNumericFieldInHierarchy(container, "mDividerHeight", gap)
                    setNumericFieldInHierarchy(container, "mHeaderHeight", dp(container, 48f))
                    setNumericFieldInHierarchy(container, "mCollapsedHeaderMargin", dp(container, 44f))
                    setNumericFieldInHierarchy(container, "mAdditionalExpandedHeaderMargin", dp(container, 4f))
                    setNumericFieldInHierarchy(container, "mCollapsedBottomPadding", dp(container, 12f))
                    runCatching {
                        findFieldInHierarchy(container.javaClass, "mShowGroupCountInExpander")?.setBoolean(container, true)
                    }
                    runCatching {
                        val grpExt = getObjectFieldInHierarchy(container, "mGroupExt")
                            ?: getObjectFieldInHierarchy(container, "mOplusNotificationGroupExt")
                        if (grpExt != null) {
                            setNumericFieldInHierarchy(grpExt, "groupCollapsedTopPadding", dp(container, 44f))
                            setNumericFieldInHierarchy(grpExt, "collapsedBottomPadding", dp(container, 12f))
                            setNumericFieldInHierarchy(grpExt, "scaleHeaderHeight", dp(container, 48f))
                        }
                    }
                }

                val savedGeminiConvMargins = Collections.synchronizedMap(WeakHashMap<View, Int>())
                val savedGeminiConvPadStarts = Collections.synchronizedMap(WeakHashMap<View, Int>())
                val convIconContainerId = Resources.getSystem().getIdentifier("conversation_icon_container", "id", "android")
                val convIconId = Resources.getSystem().getIdentifier("conversation_icon", "id", "android")
                val altExpandTargetId = Resources.getSystem().getIdentifier("alternate_expand_target", "id", "android")
                val convHeaderId = Resources.getSystem().getIdentifier("conversation_header", "id", "android")
                val convTextId = Resources.getSystem().getIdentifier("conversation_text", "id", "android")
                val topLineSysId = Resources.getSystem().getIdentifier("notification_top_line", "id", "android")
                val headerlessRowId = Resources.getSystem().getIdentifier("notification_headerless_view_row", "id", "android")
                val headerlessColId = Resources.getSystem().getIdentifier("notification_headerless_view_column", "id", "android")
                val mainColId = Resources.getSystem().getIdentifier("notification_main_column", "id", "android")
                val msgGroupContentId = Resources.getSystem().getIdentifier("messaging_group_content_container", "id", "android")
                val notifHeaderSysId = Resources.getSystem().getIdentifier("notification_header", "id", "android")

                Reflect.findClassIfExists(
                    "com.android.internal.widget.CachingIconView",
                    loader
                )?.let { cachingIconClass ->
                    cachingIconClass.declaredMethods.firstOrNull {
                        it.name == "setImageDrawable" && it.parameterCount == 1 &&
                            Drawable::class.java.isAssignableFrom(it.parameterTypes[0])
                    }?.let { setDrawableMethod ->
                        ModuleRuntime.hookFast("panels:cos17-gemini-header-icon-lock", setDrawableMethod, XposedInterface.Hooker { chain ->
                            val iv = chain.thisObject as? ImageView
                            val locked = if (iv != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                geminiLockedHeaderIcons[iv]
                            } else null
                            if (iv != null && locked != null) {
                                if (iv.imageTintList != null) iv.imageTintList = null
                                if (iv.colorFilter != null) iv.colorFilter = null
                                runCatching { cachedPublicMethod(iv.javaClass, "setOriginalIconColor", 1)?.invoke(iv, 1) }
                                if (chain.getArg(0) !== locked) {
                                    return@Hooker chain.proceed(arrayOf<Any?>(locked))
                                }
                            }
                            chain.proceed()
                        })
                    }
                    cachingIconClass.declaredMethods.filter {
                        (it.name == "setGrayIcon" || it.name == "setOriginalIconColor" || it.name == "setImageIcon") &&
                            it.parameterCount == 1
                    }.forEach { m ->
                        ModuleRuntime.hookFast("panels:cos17-gemini-header-nogray:${m.name}", m, XposedInterface.Hooker { chain ->
                            val iv = chain.thisObject as? ImageView
                            val locked = if (iv != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                geminiLockedHeaderIcons[iv]
                            } else null
                            if (iv != null && locked != null) {
                                if (iv.imageTintList != null) iv.imageTintList = null
                                if (iv.colorFilter != null) iv.colorFilter = null
                                if (m.name == "setGrayIcon") {
                                    return@Hooker if (chain.getArg(0) == false) chain.proceed() else chain.proceed(FALSE_ONE_ARG)
                                }
                                if (m.name == "setOriginalIconColor") {
                                    return@Hooker if (chain.getArg(0) == 1) chain.proceed() else chain.proceed(ONE_INT_ONE_ARG)
                                }
                                if (m.name == "setImageIcon") {
                                    if (iv.drawable !== locked) iv.setImageDrawable(locked)
                                    return@Hooker null
                                }
                            }
                            chain.proceed()
                        })
                    }
                }

                fun applyLockedColorfulGeminiHeader(hdr: View?, appNameId: Int, coloredDrawable: Drawable?, res: Resources) {
                    if (hdr == null) return
                    val ids = resIds(res)
                    val convTv = if (ids.convText != 0) hdr.findViewById<View>(ids.convText) as? TextView else null
                    val hasGeminiConvTitle = convTv != null &&
                        convTv.visibility == View.VISIBLE &&
                        convTv.text?.toString()?.trim()?.equals("Gemini", ignoreCase = true) == true
                    if (appNameId != 0) {
                        (hdr.findViewById<View>(appNameId) as? TextView)?.let { tv ->
                            if (hasGeminiConvTitle && tv !== convTv) {
                                if (tv.visibility != View.GONE) tv.visibility = View.GONE
                            } else if (tv.text?.toString() != "Gemini") {
                                tv.text = "Gemini"
                            }
                        }
                    }
                    if (hasGeminiConvTitle) {
                        for (dupId in intArrayOf(ids.headerText, ids.headerTextSecondary)) {
                            if (dupId == 0) continue
                            val dupTv = hdr.findViewById<View>(dupId) as? TextView ?: continue
                            if (dupTv !== convTv && dupTv.text?.toString()?.trim()?.equals("Gemini", ignoreCase = true) == true) {
                                if (dupTv.visibility != View.GONE) dupTv.visibility = View.GONE
                            }
                        }
                        for (divId in intArrayOf(ids.appNameDivider, ids.headerTextDivider, ids.headerTextSecondaryDivider)) {
                            if (divId == 0) continue
                            val divV = hdr.findViewById<View>(divId) ?: continue
                            if (divV.tag != "cosnative_time_divider" && divV.visibility != View.GONE) {
                                divV.visibility = View.GONE
                            }
                        }
                    }
                    if (coloredDrawable != null) {
                        (hdr.findViewById<View>(android.R.id.icon) as? ImageView)?.let { iv ->
                            val existing = geminiLockedHeaderIcons[iv]
                            val fresh = existing ?: run {
                                val raw = coloredDrawable.constantState?.newDrawable(res)?.mutate() ?: coloredDrawable
                                val untinted = if (raw is UntintedDrawableWrapper) raw else UntintedDrawableWrapper(raw)
                                geminiLockedHeaderIcons[iv] = untinted
                                untinted
                            }
                            if (iv.drawable !== fresh) {
                                if (iv.imageTintList != null) iv.imageTintList = null
                                if (iv.colorFilter != null) iv.colorFilter = null
                                runCatching { cachedPublicMethod(iv.javaClass, "setOriginalIconColor", 1)?.invoke(iv, 1) }
                                iv.setImageDrawable(fresh)
                            } else {
                                if (iv.imageTintList != null) iv.imageTintList = null
                                if (iv.colorFilter != null) iv.colorFilter = null
                            }
                        }
                    }
                }

                fun clearOplusGroupIconGrayFlags(row: View?) {
                    if (row == null) return
                    for (target in listOfNotNull(row, getObjectFieldInHierarchy(row, "mRowEx"), getObjectFieldInHierarchy(row, "mExt"))) {
                        runCatching { findFieldInHierarchy(target.javaClass, "originGroupIconGray")?.set(target, false) }
                        runCatching { findFieldInHierarchy(target.javaClass, "oplusGroupIconGray")?.set(target, false) }
                    }
                }

                val geminiChildSyncStamps = Collections.synchronizedMap(WeakHashMap<View, Long>())

                fun syncGeminiConversationChildIconVisibility(row: View?) {
                    if (row == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                    runCatching {
                        val sbn = extractNotificationSbn(row) ?: return@runCatching
                        if (!isGeminiNotifDirect(sbn)) return@runCatching
                        val inGroup = (runCatching {
                            cachedPublicMethod(row.javaClass, "isChildInGroup", 0)?.invoke(row) as? Boolean
                        }.getOrNull()) == true
                        val privObj = getObjectFieldInHierarchy(row, "mPrivateLayout")
                        val pubObj = getObjectFieldInHierarchy(row, "mPublicLayout")
                        val conV = if (privObj != null) getObjectFieldInHierarchy(privObj, "mContractedChild") as? View else null
                        val expV = if (privObj != null) getObjectFieldInHierarchy(privObj, "mExpandedChild") as? View else null
                        val hunV = if (privObj != null) getObjectFieldInHierarchy(privObj, "mHeadsUpChild") as? View else null
                        val singleLine = (getObjectFieldInHierarchy(row, "mSingleLineView") as? ViewGroup)
                            ?: (if (privObj != null) getObjectFieldInHierarchy(privObj, "mSingleLineView") as? ViewGroup else null)
                        var stamp = sbn.postTime xor System.identityHashCode(sbn.notification).toLong()
                        stamp = stamp * 31L + (if (inGroup) 1L else 0L)
                        stamp = stamp * 31L + System.identityHashCode(conV).toLong()
                        stamp = stamp * 31L + System.identityHashCode(expV).toLong()
                        stamp = stamp * 31L + System.identityHashCode(hunV).toLong()
                        stamp = stamp * 31L + System.identityHashCode(singleLine).toLong()
                        stamp = stamp * 31L + System.identityHashCode(pubObj).toLong()
                        if (geminiChildSyncStamps[row] == stamp) return@runCatching
                        geminiChildSyncStamps[row] = stamp

                        clearOplusGroupIconGrayFlags(row)
                        sbn.notification?.extras?.putCharSequence("android.substName", "Gemini")
                        val appNameId = resIds(row.resources).appNameText
                        val coloredDrawable = resolveGeminiColoredHeaderDrawable(row.context, sbn, sbn)
                        for (layout in arrayOf(privObj, pubObj)) {
                            if (layout == null) continue
                            for (cf in CHILD_VIEW_FIELD_NAMES) {
                                val rootV = getObjectFieldInHierarchy(layout, cf) as? View ?: continue
                                applyLockedColorfulGeminiHeader(rootV, appNameId, coloredDrawable, row.resources)
                            }
                        }
                        // 1. Collapsed group summary single-line preview (`HybridConversationNotificationView`):
                        //    hide child 0 (`FrameLayout` wrapping the duplicate conversation icon + 8dp margin).
                        if (singleLine != null && cachedSimpleName(singleLine.javaClass).contains("HybridConversation")) {
                            val firstChild = if (singleLine.childCount > 0) singleLine.getChildAt(0) else null
                            if (firstChild is ViewGroup && firstChild.visibility != View.GONE) {
                                firstChild.visibility = View.GONE
                            }
                            if (convIconId != 0) {
                                singleLine.findViewById<View>(convIconId)?.let { iv ->
                                    if (iv.visibility != View.GONE) iv.visibility = View.GONE
                                }
                            }
                        }
                        // 2. Expanded group child `ConversationLayout`: hide left avatar circle when `isChildInGroup == true`
                        //    so grouped Gemini items match other app groups (no duplicate per-child group icon).
                        val priv = privObj ?: return@runCatching
                        val roots = listOfNotNull(conV, expV, hunV)
                        val targetStartPx = dp(row, 16f)
                        val minIndentThreshold = dp(row, 38f)
                        for (root in roots) {
                            if (!cachedSimpleName(root.javaClass).contains("ConversationLayout")) continue
                            val iconBox = (if (convIconContainerId != 0) root.findViewById<View>(convIconContainerId) else null)
                                ?: (if (convIconId != 0) root.findViewById<View>(convIconId) else null)
                            val altTarget = if (altExpandTargetId != 0) root.findViewById<View>(altExpandTargetId) else null
                            val indentIds = intArrayOf(
                                convHeaderId,
                                convTextId,
                                notifHeaderSysId,
                                topLineSysId,
                                headerlessRowId,
                                headerlessColId,
                                mainColId,
                                msgGroupContentId,
                            )
                            if (inGroup) {
                                if (iconBox != null && iconBox.visibility != View.GONE) iconBox.visibility = View.GONE
                                if (altTarget != null && altTarget.visibility != View.GONE) altTarget.visibility = View.GONE
                                indentIds.forEach { id ->
                                    if (id == 0) return@forEach
                                    val v = root.findViewById<View>(id) ?: return@forEach
                                    (v.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                                        val curStart = lp.marginStart
                                        if (curStart >= minIndentThreshold) {
                                            if (!savedGeminiConvMargins.containsKey(v)) {
                                                savedGeminiConvMargins[v] = curStart
                                            }
                                            lp.marginStart = targetStartPx
                                            v.layoutParams = lp
                                        }
                                    }
                                    val curPadStart = v.paddingStart
                                    if (curPadStart >= minIndentThreshold) {
                                        if (!savedGeminiConvPadStarts.containsKey(v)) {
                                            savedGeminiConvPadStarts[v] = curPadStart
                                        }
                                        val newPadStart = if (v.parent is View && savedGeminiConvMargins.containsKey(v)) 0 else targetStartPx
                                        v.setPaddingRelative(newPadStart, v.paddingTop, v.paddingEnd, v.paddingBottom)
                                    }
                                }
                            } else {
                                if (iconBox != null && iconBox.visibility == View.GONE) iconBox.visibility = View.VISIBLE
                                if (altTarget != null && altTarget.visibility == View.GONE) altTarget.visibility = View.VISIBLE
                                indentIds.forEach { id ->
                                    if (id == 0) return@forEach
                                    val v = root.findViewById<View>(id) ?: return@forEach
                                    savedGeminiConvMargins.remove(v)?.let { orig ->
                                        val lp = v.layoutParams as? ViewGroup.MarginLayoutParams
                                        if (lp != null && lp.marginStart != orig) {
                                            lp.marginStart = orig
                                            v.layoutParams = lp
                                        }
                                    }
                                    savedGeminiConvPadStarts.remove(v)?.let { origPad ->
                                        if (v.paddingStart != origPad) {
                                            v.setPaddingRelative(origPad, v.paddingTop, v.paddingEnd, v.paddingBottom)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                fun syncGeminiOrDistinctChildSummaryHeader(container: View) {
                    runCatching {
                        val summaryRow = getObjectFieldInHierarchy(container, "mContainingNotification") as? View ?: return@runCatching
                        val sbn = extractNotificationSbn(summaryRow) ?: return@runCatching
                        val pkg = sbn.packageName ?: return@runCatching
                        if (pkg != "com.google.android.googlequicksearchbox") return@runCatching
                        val summaryNotif = sbn.notification ?: return@runCatching
                        val attached = (getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*>).orEmpty()
                        var geminiChildSbn: android.service.notification.StatusBarNotification? = null
                        var fallbackChildSbn: android.service.notification.StatusBarNotification? = null
                        for (item in attached) {
                            val cRow = item as? View ?: continue
                            val cSbn = extractNotificationSbn(cRow) ?: continue
                            if (fallbackChildSbn == null) fallbackChildSbn = cSbn
                            if (isGeminiNotifDirect(cSbn)) {
                                geminiChildSbn = cSbn
                                break
                            }
                        }
                        val childSbn = geminiChildSbn ?: fallbackChildSbn
                        val isGemini = isGeminiNotifDirect(sbn) || (childSbn != null && isGeminiNotifDirect(childSbn))
                        if (!isGemini) return@runCatching
                        sbn.groupKey?.takeIf { it.isNotEmpty() }?.let { knownGeminiGroupKeys.add(it) }
                        clearOplusGroupIconGrayFlags(summaryRow)
                        attached.forEach { item ->
                            val cRow = item as? View ?: return@forEach
                            syncGeminiConversationChildIconVisibility(cRow)
                        }
                        summaryNotif.extras?.putCharSequence("android.substName", "Gemini")
                        val appNameId = resIds(container.resources).appNameText
                        val coloredHeaderDrawable = resolveGeminiColoredHeaderDrawable(container.context, sbn, childSbn)
                        val headers = LinkedHashSet<View>()
                        listOfNotNull(
                            getObjectFieldInHierarchy(container, "mGroupHeader") as? View,
                            getObjectFieldInHierarchy(container, "mMinimizedGroupHeader") as? View,
                            getObjectFieldInHierarchy(container, "oplusExpandHeader") as? View,
                            getObjectFieldInHierarchy(container, "mNotificationHeaderLowPriority") as? View,
                        ).forEach { headers.add(it) }
                        if (container is ViewGroup) {
                            for (idx in 0 until container.childCount) {
                                val c = container.getChildAt(idx) ?: continue
                                if (cachedSimpleName(c.javaClass).contains("Header")) headers.add(c)
                            }
                        }
                        for (lf in LAYOUT_FIELD_NAMES) {
                            val layout = getObjectFieldInHierarchy(summaryRow, lf) ?: continue
                            for (cf in CHILD_VIEW_FIELD_NAMES) {
                                (getObjectFieldInHierarchy(layout, cf) as? View)?.let { headers.add(it) }
                            }
                        }
                        headers.forEach { hdr ->
                            applyLockedColorfulGeminiHeader(hdr, appNameId, coloredHeaderDrawable, container.resources)
                        }
                    }
                }
                geminiSummarySyncer = ::syncGeminiOrDistinctChildSummaryHeader
                geminiSingleRowHeaderSyncer = ::syncGeminiConversationChildIconVisibility

                fun syncContainerExpanderCount(container: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    syncGeminiOrDistinctChildSummaryHeader(container)
                    runCatching {
                        findFieldInHierarchy(container.javaClass, "mShowGroupCountInExpander")?.setBoolean(container, true)
                        (getObjectFieldInHierarchy(container, "mOverflowNumber") as? View)?.let { ov ->
                            if (ov.visibility != View.GONE) ov.visibility = View.GONE
                        }
                        val summaryRow = getObjectFieldInHierarchy(container, "mContainingNotification") as? View
                        val childrenExp = (summaryRow?.let {
                            (runCatching { cachedPublicMethod(it.javaClass, "areChildrenExpanded", 0)?.invoke(it) as? Boolean }.getOrNull()) == true
                        } ?: false) || (findFieldInHierarchy(container.javaClass, "mChildrenExpanded")?.getBoolean(container) == true)
                        val untruncated = findFieldInHierarchy(container.javaClass, "mUntruncatedChildCount")?.getInt(container) ?: 0
                        val attachedSize = (getObjectFieldInHierarchy(container, "mAttachedChildren") as? Collection<*>)?.size ?: 0
                        val count = maxOf(untruncated, attachedSize)
                        val ids = resIds(container.resources)
                        listOfNotNull(
                            getObjectFieldInHierarchy(container, "mGroupHeader") as? View,
                            getObjectFieldInHierarchy(container, "mMinimizedGroupHeader") as? View,
                        ).forEach { hdr ->
                            val maxH = dp(container, 48f)
                            if (hdr.bottom - hdr.top > maxH) {
                                hdr.bottom = hdr.top + maxH
                            }
                            if (ids.topLine != 0) {
                                hdr.findViewById<View>(ids.topLine)?.let { tl ->
                                    if (tl.visibility != View.VISIBLE) tl.visibility = View.VISIBLE
                                }
                            }
                            if (ids.expandBtn != 0) {
                                hdr.findViewById<View>(ids.expandBtn)?.let { expBtn ->
                                    cachedPublicMethod(expBtn.javaClass, "setExpanded", 1)?.invoke(expBtn, childrenExp)
                                    cachedPublicMethod(expBtn.javaClass, "setNumber", 1)?.invoke(expBtn, if (childrenExp) 0 else count)
                                }
                            }
                            expandButtonStylist?.invoke(hdr)
                        }
                    }
                }

                fun clearRowExpandAnimFlags(rowView: View?) {
                    if (rowView == null) return
                    runCatching { findFieldInHierarchy(rowView.javaClass, "mExpandAnimationRunning")?.setBoolean(rowView, false) }
                    for (fieldName in ROW_EXT_FIELD_NAMES) {
                        runCatching {
                            val ext = getObjectFieldInHierarchy(rowView, fieldName)
                            if (ext != null) {
                                cachedPublicMethod(ext.javaClass, "setChildrenExpandedAnimating", 1)?.invoke(ext, false)
                            }
                        }
                    }
                }

                fun isRowGroupExpansionChanging(summaryRow: View?, container: View?): Boolean =
                    isGroupTransitioning(summaryRow, container)

                fun enforceGroupCollapseAndSurface(container: View, expanded: Boolean) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    runCatching {
                        val summaryRow = getObjectFieldInHierarchy(container, "mContainingNotification") as? View
                        if (isRowGroupExpansionChanging(summaryRow, container)) return@runCatching
                        val attached = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*>
                        var activeNonDismissed = 0
                        var occupyingCount = 0
                        var loneSurvivor: View? = null
                        attached?.forEach { c ->
                            val childRow = c as? View ?: return@forEach
                            if (isChildVisuallyOccupyingGroupSlot(childRow, container)) {
                                occupyingCount++
                            }
                            if (!isGroupChildRemovedOrDismissedFlag(childRow)) {
                                activeNonDismissed++
                                loneSurvivor = childRow
                            }
                        }
                        // 2 -> 1 auto-ungroup: keep lone surviving child as a full standalone M3 card immediately
                        // (both while still expanded during the ~400ms pre-ungroup window and during collapse)
                        // until ShadeListBuilder finishes ungrouping it out of summaryRow!
                        if (activeNonDismissed == 1 && loneSurvivor != null &&
                            (expanded || AospPanelsBridge.isGroupCollapsingWithCards(summaryRow))
                        ) {
                            invalidateRowResetPassCache(summaryRow)
                            clearRowExpandAnimFlags(summaryRow)
                            clearRowExpandAnimFlags(loneSurvivor)
                            syncGeminiConversationChildIconVisibility(loneSurvivor)
                            if (summaryRow != null) {
                                runCatching { findFieldInHierarchy(summaryRow.javaClass, "mShowNoBackground")?.setBoolean(summaryRow, true) }
                                (getObjectFieldInHierarchy(summaryRow, "mBackgroundNormal") as? View)?.let { sBg ->
                                    if (sBg.visibility == View.VISIBLE) sBg.visibility = View.INVISIBLE
                                }
                            }
                            (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)?.let { gh ->
                                if (gh.alpha != 0f) gh.alpha = 0f
                                if (gh.visibility != View.INVISIBLE) gh.visibility = View.INVISIBLE
                            }
                            getObjectFieldInHierarchy(container, "mHeaderViewState")?.let { hvs ->
                                runCatching { findFieldInHierarchy(hvs.javaClass, "mAlpha")?.setFloat(hvs, 0f) }
                                runCatching { findFieldInHierarchy(hvs.javaClass, "hidden")?.setBoolean(hvs, true) }
                            }
                            val survivor = loneSurvivor!!
                            for (lf in LAYOUT_FIELD_NAMES) {
                                val layout = getObjectFieldInHierarchy(survivor, lf)
                                if (layout != null) {
                                    runCatching { cachedPublicMethod(layout.javaClass, "selectLayout", 2)?.invoke(layout, false, true) }
                                }
                            }
                            runCatching { cachedPublicMethod(survivor.javaClass, "setClipBottomAmount", 1)?.invoke(survivor, 0) }
                            runCatching { findFieldInHierarchy(survivor.javaClass, "mShowNoBackground")?.setBoolean(survivor, false) }
                            (getObjectFieldInHierarchy(survivor, "mBackgroundNormal") as? View)?.let { cBg ->
                                if (cBg.visibility != View.VISIBLE) cBg.visibility = View.VISIBLE
                                if (cBg.alpha < 0.99f) cBg.alpha = 1f
                            }
                            if (summaryRow != null) {
                                AospPanelsBridge.driveCardsImmediateNow(summaryRow)
                                summaryRow.invalidate()
                            }
                            return@runCatching
                        }
                        AospPanelsBridge.setGroupCollapsingWithCards(summaryRow, false)
                        invalidateRowResetPassCache(summaryRow)
                        clearRowExpandAnimFlags(summaryRow)
                        listOfNotNull(
                            getObjectFieldInHierarchy(container, "mGroupHeaderWrapper"),
                            getObjectFieldInHierarchy(container, "mMinimizedGroupHeaderWrapper"),
                        ).forEach { wrapper ->
                            runCatching { cachedPublicMethod(wrapper.javaClass, "setExpanded", 1)?.invoke(wrapper, expanded) }
                        }
                        attached?.forEach { c ->
                            val cView = c as? View
                            clearRowExpandAnimFlags(cView)
                            syncGeminiConversationChildIconVisibility(cView)
                        }
                        syncContainerExpanderCount(container)
                        if (expanded) {
                            if (summaryRow != null) {
                                runCatching { findFieldInHierarchy(summaryRow.javaClass, "mShowNoBackground")?.setBoolean(summaryRow, true) }
                                (getObjectFieldInHierarchy(summaryRow, "mBackgroundNormal") as? View)?.let { sBg ->
                                    if (sBg.visibility == View.VISIBLE) sBg.visibility = View.INVISIBLE
                                }
                                AospPanelsBridge.releaseCardBlur(summaryRow)
                            }
                            attached?.forEach { c ->
                                val childRow = c as? View ?: return@forEach
                                if (isGroupChildRemovedOrDismissedFlag(childRow)) return@forEach
                                runCatching { findFieldInHierarchy(childRow.javaClass, "mShowNoBackground")?.setBoolean(childRow, false) }
                                (getObjectFieldInHierarchy(childRow, "mBackgroundNormal") as? View)?.let { cBg ->
                                    if (cBg.visibility != View.VISIBLE) cBg.visibility = View.VISIBLE
                                    if (cBg.alpha < 0.99f) cBg.alpha = 1f
                                    runCatching { findFieldInHierarchy(cBg.javaClass, "mDrawableAlpha")?.setInt(cBg, 255) }
                                }
                            }
                        } else {
                            if (activeNonDismissed >= 2) {
                                groupCollapseSurfaceFinalizer?.invoke(container)
                            } else {
                                if (summaryRow != null) {
                                    runCatching { findFieldInHierarchy(summaryRow.javaClass, "mShowNoBackground")?.setBoolean(summaryRow, false) }
                                    runCatching { cachedPublicMethod(summaryRow.javaClass, "setBottomOverlap", 1)?.invoke(summaryRow, 0) }
                                    (getObjectFieldInHierarchy(summaryRow, "mBackgroundNormal") as? View)?.let { sBg ->
                                        runCatching { findFieldInHierarchy(sBg.javaClass, "mBottomOverlap")?.setInt(sBg, 0) }
                                        if (sBg.visibility != View.VISIBLE) sBg.visibility = View.VISIBLE
                                        if (sBg.alpha < 0.99f) sBg.alpha = 1f
                                        runCatching { findFieldInHierarchy(sBg.javaClass, "mDrawableAlpha")?.setInt(sBg, 255) }
                                    }
                                }
                                attached?.forEach { c ->
                                    val childRow = c as? View ?: return@forEach
                                    if (isGroupChildRemovedOrDismissedFlag(childRow)) return@forEach
                                    runCatching { findFieldInHierarchy(childRow.javaClass, "mShowNoBackground")?.setBoolean(childRow, false) }
                                    (getObjectFieldInHierarchy(childRow, "mBackgroundNormal") as? View)?.let { cBg ->
                                        if (cBg.visibility != View.VISIBLE) cBg.visibility = View.VISIBLE
                                        if (cBg.alpha < 0.99f) cBg.alpha = 1f
                                        runCatching { findFieldInHierarchy(cBg.javaClass, "mDrawableAlpha")?.setInt(cBg, 255) }
                                    }
                                }
                            }
                        }
                        if (summaryRow != null) {
                            summaryRow.requestLayout()
                            (summaryRow.parent as? View)?.let { parentNssl ->
                                runCatching { invokeRequestChildrenUpdate(parentNssl) }
                            }
                            AospPanelsBridge.driveCardsImmediateNow(summaryRow)
                            summaryRow.invalidate()
                        }
                    }
                }

                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                    loader
                )?.let { enrClass ->
                    enrClass.declaredMethods.firstOrNull {
                        it.name == "setSingleLineWidthIndention" && it.parameterCount == 1
                    }?.let { indentMethod ->
                        ModuleRuntime.hookFast("panels:cos17-child-no-singleline-indent", indentMethod, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                            val row = chain.thisObject as? View
                            val isChild = row != null && (runCatching {
                                cachedPublicMethod(row.javaClass, "isChildInGroup", 0)?.invoke(row) as? Boolean
                            }.getOrNull() == true)
                            if (isChild && chain.getArg(0) != 0) chain.proceed(ZERO_INT_ONE_ARG) else chain.proceed()
                        })
                    }
                    enrClass.declaredMethods.firstOrNull {
                        it.name == "onFinishedExpansionChange" && it.parameterCount == 0
                    }?.let { finishMethod ->
                        ModuleRuntime.hookFast("panels:cos17-row-finished-expansion", finishMethod, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val row = chain.thisObject as? View
                            if (row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                val isSummary = (runCatching { cachedPublicMethod(row.javaClass, "isSummaryWithChildren", 0)?.invoke(row) as? Boolean }.getOrNull()) == true
                                if (isSummary) {
                                    val container = getObjectFieldInHierarchy(row, "mChildrenContainer") as? View
                                    val nowExp = (runCatching { cachedPublicMethod(row.javaClass, "areChildrenExpanded", 0)?.invoke(row) as? Boolean }.getOrNull()) == true
                                    if (container != null && !isRowGroupExpansionChanging(row, container)) {
                                        enforceGroupCollapseAndSurface(container, nowExp)
                                    }
                                }
                                AospPanelsBridge.onRowGeometryChanged(row)
                            }
                            res
                        })
                    }
                    enrClass.declaredMethods.filter {
                        it.name == "onExpansionChanged" && it.parameterCount == 2
                    }.forEach { expChangedMethod ->
                        ModuleRuntime.hookFast("panels:cos17-row-on-expansion-changed", expChangedMethod, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val row = chain.thisObject as? View
                            if (row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                AospPanelsBridge.onRowGeometryChanged(row)
                            }
                            res
                        })
                    }
                    // P0-4 single-owner confirmed-dismiss reflow trigger: when a group child is
                    // confirmed dismissed via performDismiss(boolean), notify summaryRow/NSSL once so
                    // StackScrollAlgorithm immediately re-queries NCC.getIntrinsicHeight() (no 200-330px hole).
                    enrClass.declaredMethods.firstOrNull {
                        it.name == "performDismiss" && it.parameterCount == 1 &&
                            it.parameterTypes[0] == Boolean::class.javaPrimitiveType
                    }?.let { dismissMethod ->
                        ModuleRuntime.hookFast("panels:cos17-child-perform-dismiss-reflow", dismissMethod, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val row = chain.thisObject as? View
                            if (row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                runCatching {
                                    val isChild = (cachedPublicMethod(row.javaClass, "isChildInGroup", 0)?.invoke(row) as? Boolean) == true
                                    if (isChild) {
                                        val sumRow = cachedPublicMethod(row.javaClass, "getNotificationParent", 0)?.invoke(row) as? View
                                        if (sumRow != null) {
                                            dismissReflowActive[sumRow] = true
                                            cachedPublicMethod(sumRow.javaClass, "notifyHeightChanged", 1)?.invoke(sumRow, true)
                                            (sumRow.parent as? View)?.let { nssl ->
                                                findFieldInHierarchy(nssl.javaClass, "mNeedsAnimation")?.setBoolean(nssl, true)
                                                invokeRequestChildrenUpdate(nssl)
                                            }
                                            AospPanelsBridge.driveCardsImmediateNow(sumRow)
                                        }
                                    }
                                }
                            }
                            res
                        })
                    }
                    enrClass.declaredMethods.filter {
                        (it.name == "setIsChildInGroup" && it.parameterCount == 2) ||
                            (it.name == "onNotificationUpdated" && it.parameterCount == 0)
                    }.forEach { childStateMethod ->
                        val isSetChildFlag = childStateMethod.name == "setIsChildInGroup"
                        ModuleRuntime.hookFast("panels:cos17-gemini-child-conv-icon:${childStateMethod.name}", childStateMethod, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val row = chain.thisObject as? View
                            if (!isSetChildFlag && row != null && abs(row.translationX) <= 0.5f) {
                                applySwipeFadeFactor(row, 0f, true)
                            }
                            syncGeminiConversationChildIconVisibility(row)
                            if (isSetChildFlag && row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                val isChildNow = (chain.getArg(0) as? Boolean)
                                    ?: (chain.getArg(1) as? Boolean)
                                    ?: true
                                if (!isChildNow) {
                                    runCatching {
                                        if (row.translationZ != 0f) row.translationZ = 0f
                                        findFieldInHierarchy(row.javaClass, "mShowNoBackground")?.setBoolean(row, false)
                                        cachedPublicMethod(row.javaClass, "setClipBottomAmount", 1)?.invoke(row, 0)
                                        runCatching {
                                            val vs = cachedPublicMethod(row.javaClass, "getViewState", 0)?.invoke(row)
                                            if (vs != null) findFieldInHierarchy(vs.javaClass, "clipBottomAmount")?.setInt(vs, 0)
                                        }
                                        for (lf in LAYOUT_FIELD_NAMES) {
                                            val layout = getObjectFieldInHierarchy(row, lf)
                                            if (layout != null) {
                                                cachedPublicMethod(layout.javaClass, "selectLayout", 2)?.invoke(layout, false, true)
                                            }
                                        }
                                        val bg = getObjectFieldInHierarchy(row, "mBackgroundNormal") as? View
                                        if (bg != null) {
                                            if (bg.visibility != View.VISIBLE) bg.visibility = View.VISIBLE
                                            if (bg.alpha < 0.99f) bg.alpha = 1f
                                            findFieldInHierarchy(bg.javaClass, "mDrawableAlpha")?.setInt(bg, 255)
                                        }
                                        val intrH = (cachedPublicMethod(row.javaClass, "getIntrinsicHeight", 0)?.invoke(row) as? Number)?.toInt() ?: 0
                                        val curAh = (cachedPublicMethod(row.javaClass, "getActualHeight", 0)?.invoke(row) as? Number)?.toInt() ?: 0
                                        if (intrH > 0 && curAh != intrH) {
                                            cachedPublicMethod(row.javaClass, "setActualHeight", 2)?.invoke(row, intrH, false)
                                        }
                                        AospPanelsBridge.onRowGeometryChanged(row)
                                        AospPanelsBridge.driveCardsImmediateNow(row)
                                    }
                                }
                            }
                            res
                        })
                    }
                    enrClass.declaredMethods.firstOrNull {
                        it.name == "setGroupExpansionChanging" && it.parameterCount == 1
                    }?.let { setChangingMethod ->
                        ModuleRuntime.hookFast("panels:cos17-row-group-change-finish", setChangingMethod, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val row = chain.thisObject as? View
                            val changing = (chain.getArg(0) as? Boolean) ?: true
                            if (!changing && row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                val isSummary = (runCatching { cachedPublicMethod(row.javaClass, "isSummaryWithChildren", 0)?.invoke(row) as? Boolean }.getOrNull()) == true
                                if (isSummary) {
                                    val container = getObjectFieldInHierarchy(row, "mChildrenContainer") as? View
                                    val nowExp = (runCatching { cachedPublicMethod(row.javaClass, "areChildrenExpanded", 0)?.invoke(row) as? Boolean }.getOrNull()) == true
                                    if (container != null) {
                                        enforceGroupCollapseAndSurface(container, nowExp)
                                    }
                                }
                                AospPanelsBridge.onRowGeometryChanged(row)
                            }
                            res
                        })
                    }
                }

                listOfNotNull(
                    childrenClass,
                    Reflect.findClassIfExists(
                        "com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainer",
                        loader
                    ),
                    Reflect.findClassIfExists(
                        "com.oplus.systemui.notification.row.oplusgroup.OplusNotificationChildrenContainer",
                        loader
                    ),
                ).distinct().forEach { cls ->
                    cls.declaredMethods.filter {
                        it.name.startsWith("initDimens") || it.name == "onConfigurationChanged"
                    }.forEach { method ->
                        ModuleRuntime.hookFast(
                            "panels:cos17-group-spacing:${cls.simpleName}:${method.name}:${method.parameterCount}",
                            method,
                            XposedInterface.Hooker { chain ->
                                val res = chain.proceed()
                                (chain.thisObject as? View)?.let {
                                    applyGroupSpacing(it)
                                    syncContainerExpanderCount(it)
                                    it.requestLayout()
                                }
                                res
                            }
                        )
                    }

                    cls.declaredMethods.filter {
                        it.name == "addNotification" ||
                            it.name == "removeNotification" ||
                            it.name == "updateChildrenHeaderAppearance" ||
                            it.name == "setUntruncatedChildCount" ||
                            it.name == "updateGroupOverflow" ||
                            it.name == "onNotificationUpdated" ||
                            it.name == "recreateNotificationHeader" ||
                            it.name == "recreateLowPriorityHeader" ||
                            it.name == "setChildrenExpanded"
                    }.forEach { method ->
                        val isSetExpanded = method.name == "setChildrenExpanded"
                        val isSetExpandedHasArg = isSetExpanded && method.parameterCount >= 1
                        val isRemoveChild = method.name == "removeNotification"
                        val isHdrApp = method.name == "updateChildrenHeaderAppearance"
                        ModuleRuntime.hookFast(
                            "panels:cos17-group-expander-count:${cls.simpleName}:${method.name}:${method.parameterCount}",
                            method,
                            XposedInterface.Hooker { chain ->
                                if (!isHdrApp) {
                                    (chain.thisObject as? View)?.let { applyGroupSpacing(it) }
                                }
                                val res = chain.proceed()
                                (chain.thisObject as? View)?.let { container ->
                                    if (isHdrApp && AospPanelsBridge.isNotificationCardsEnabled()) {
                                        (getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*>)?.forEach { item ->
                                            (item as? View)?.let { cRow ->
                                                geminiChildSyncStamps.remove(cRow)
                                                syncGeminiConversationChildIconVisibility(cRow)
                                            }
                                        }
                                        return@Hooker res
                                    }
                                    val summaryRowForCheck = getObjectFieldInHierarchy(container, "mContainingNotification") as? View
                                    val transitioning = isRowGroupExpansionChanging(summaryRowForCheck, container)
                                    syncContainerExpanderCount(container)
                                    if (isRemoveChild && AospPanelsBridge.isNotificationCardsEnabled() && summaryRowForCheck != null) {
                                        val isExpNow = runCatching { findFieldInHierarchy(container.javaClass, "mChildrenExpanded")?.getBoolean(container) == true }.getOrDefault(false)
                                        val isCollapsing = AospPanelsBridge.isGroupCollapsingWithCards(summaryRowForCheck)
                                        if ((isExpNow || isCollapsing) && countNonDismissedGroupChildren(container) >= 1) {
                                            runCatching {
                                                cachedPublicMethod(summaryRowForCheck.javaClass, "notifyHeightChanged", 1)?.invoke(summaryRowForCheck, true)
                                                (summaryRowForCheck.parent as? View)?.let { nssl ->
                                                    findFieldInHierarchy(nssl.javaClass, "mNeedsAnimation")?.setBoolean(nssl, true)
                                                    invokeRequestChildrenUpdate(nssl)
                                                }
                                                AospPanelsBridge.driveCardsImmediateNow(summaryRowForCheck)
                                            }
                                        }
                                    }
                                    if (isSetExpanded && AospPanelsBridge.isNotificationCardsEnabled()) {
                                        val expanded = if (isSetExpandedHasArg) (chain.getArg(0) as? Boolean) ?: false else false
                                        val summaryRow = summaryRowForCheck
                                        fun clearSingleRowPress(v: View?) {
                                            if (v == null) return
                                            AospPanelsBridge.clearRowTouchAndRipple(v)
                                            runCatching {
                                                val bgNorm = getObjectFieldInHierarchy(v, "mBackgroundNormal") as? View
                                                if (bgNorm != null) {
                                                    AospPanelsBridge.clearRowTouchAndRipple(bgNorm)
                                                    val customBg = getObjectFieldInHierarchy(bgNorm, "mBackground") as? Drawable
                                                    if (customBg is RippleDrawable) {
                                                        customBg.state = EMPTY_INT_ARRAY
                                                        customBg.jumpToCurrentState()
                                                    }
                                                    cachedPublicMethod(bgNorm.javaClass, "setPressedAllowed", 1)?.invoke(bgNorm, false)
                                                }
                                                cachedPublicMethod(v.javaClass, "setOverrideTintColor", 2)?.invoke(v, 0, 0f)
                                            }
                                        }
                                        fun clearGroupPressedAndRippleState() {
                                            clearSingleRowPress(summaryRow)
                                            clearSingleRowPress(getObjectFieldInHierarchy(container, "mGroupHeader") as? View)
                                            val attachedList = getObjectFieldInHierarchy(container, "mAttachedChildren") as? List<*>
                                            attachedList?.forEach { c -> clearSingleRowPress(c as? View) }
                                        }
                                        clearGroupPressedAndRippleState()
                                        container.postOnAnimation { clearGroupPressedAndRippleState() }
                                        // P0-4 single-owner convergence: terminal surface cleanup is owned by
                                        // onFinishedExpansionChange / setGroupExpansionChanging(false), not duplicated here.
                                    }
                                }
                                res
                            }
                        )
                    }

                    cls.declaredMethods.firstOrNull {
                        it.name == "onLayout" && it.parameterCount == 5
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-ncc-layout-hdr-clamp:${cls.simpleName}", method, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val container = chain.thisObject as? View
                            if (container != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                (getObjectFieldInHierarchy(container, "mGroupHeader") as? View)?.let { hdr ->
                                    val maxH = dp(container, 48f)
                                    if (hdr.bottom - hdr.top > maxH) {
                                        hdr.bottom = hdr.top + maxH
                                    }
                                }
                            }
                            res
                        })
                    }

                    val uNccExpandedField = findFieldInHierarchy(cls, "mChildrenExpanded")
                    val uNccUserLockedField = findFieldInHierarchy(cls, "mUserLocked")
                    val uNccContainingField = findFieldInHierarchy(cls, "mContainingNotification")
                    val uNccGroupHeaderField = findFieldInHierarchy(cls, "mGroupHeader")
                    val uNccAttachedField = findFieldInHierarchy(cls, "mAttachedChildren")
                    val uEnrClass = Reflect.findClassIfExists(
                        "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                        loader
                    )
                    val uNcvClass = Reflect.findClassIfExists(
                        "com.android.systemui.statusbar.notification.row.NotificationContentView",
                        loader
                    )
                    val uRowGetVsMethod = uEnrClass?.let { cachedPublicMethod(it, "getViewState", 0) }
                    val uRowActualHMethod = uEnrClass?.let { cachedPublicMethod(it, "getActualHeight", 0) }
                    val uRowIntrinsicHMethod = uEnrClass?.let { cachedPublicMethod(it, "getIntrinsicHeight", 0) }
                    val uRowSingleLineField = uEnrClass?.let { findFieldInHierarchy(it, "mSingleLineView") }
                    val uRowPrivLayoutField = uEnrClass?.let { findFieldInHierarchy(it, "mPrivateLayout") }
                    val uRowRemovedField = uEnrClass?.let { findFieldInHierarchy(it, "mRemoved") }
                    val uNcvSingleLineField = uNcvClass?.let { findFieldInHierarchy(it, "mSingleLineView") }
                    var uVsResolvedClass: Class<*>? = null
                    var uVsAlphaField: Field? = null
                    var uVsHiddenField: Field? = null
                    var uVsZField: Field? = null
                    var uVsYField: Field? = null
                    var uVsHeightField: Field? = null

                    cls.declaredMethods.firstOrNull {
                        it.name == "updateState" && it.parameterCount >= 1
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-ncc-collapsed-state:${cls.simpleName}", method, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val container = chain.thisObject as? View
                            if (container != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                runCatching {
                                    val expanded = uNccExpandedField?.getBoolean(container) ?: false
                                    val userLocked = uNccUserLockedField?.getBoolean(container) ?: false
                                    val summaryRow = uNccContainingField?.get(container) as? View
                                    val collapsingWithCards = AospPanelsBridge.isGroupCollapsingWithCards(summaryRow)
                                    val settlingCollapse = !expanded && !collapsingWithCards && !userLocked && isRowGroupExpansionChanging(summaryRow, container)
                                    if (!expanded && !collapsingWithCards && !userLocked) {
                                        val availHForSettle = if (settlingCollapse && summaryRow != null) {
                                            val sumAhForSettle = (runCatching {
                                                ((uRowActualHMethod ?: cachedPublicMethod(summaryRow.javaClass, "getActualHeight", 0))
                                                    ?.invoke(summaryRow) as? Number)?.toInt()
                                            }.getOrNull()) ?: summaryRow.height
                                            val nccCbForSettle = runCatching {
                                                findFieldInHierarchy(container.javaClass, "mClipBottomAmount")?.getInt(container) ?: 0
                                            }.getOrDefault(0).coerceAtLeast(0)
                                            (sumAhForSettle - nccCbForSettle).coerceAtLeast(0)
                                        } else 0
                                        val collapsedHForSettle = if (settlingCollapse) {
                                            (runCatching {
                                                (cachedPublicMethod(container.javaClass, "getCollapsedHeight", 0)?.invoke(container) as? Number)?.toInt()
                                            }.getOrNull()) ?: 0
                                        } else 0
                                        val settleSlackPx = dp(container, 12f)
                                        (uNccGroupHeaderField?.get(container) as? View)?.let { gh ->
                                            if (gh.translationZ != 0f) gh.translationZ = 0f
                                        }
                                        val attached = uNccAttachedField?.get(container) as? List<*>
                                        if (attached != null && attached.isNotEmpty()) {
                                            var curY = dp(container, 44f).toFloat()
                                            val gap = dp(container, 2f).toFloat()
                                            val fallbackLineH = dp(container, 22f).toFloat()
                                            val maxSlH = dp(container, 36f)
                                            val minOverflowPad = dp(container, 8f)
                                            var visibleSlot = 0
                                            for (idx in attached.indices) {
                                                val childRow = attached[idx] as? View ?: continue
                                                val dismissed = isGroupChildRemovedOrDismissedFlag(childRow)
                                                if (childRow.translationZ != 0f) childRow.translationZ = 0f
                                                val vs = (uRowGetVsMethod ?: cachedPublicMethod(childRow.javaClass, "getViewState", 0))
                                                    ?.invoke(childRow) ?: continue
                                                val vsCls = vs.javaClass
                                                if (vsCls !== uVsResolvedClass) {
                                                    uVsAlphaField = findFieldInHierarchy(vsCls, "mAlpha")
                                                    uVsHiddenField = findFieldInHierarchy(vsCls, "hidden")
                                                    uVsZField = findFieldInHierarchy(vsCls, "mZTranslation")
                                                    uVsYField = findFieldInHierarchy(vsCls, "mYTranslation")
                                                    uVsHeightField = findFieldInHierarchy(vsCls, "height")
                                                    uVsResolvedClass = vsCls
                                                }
                                                uVsZField?.setFloat(vs, 0f)
                                                val keepOverflowWhileSettling = settlingCollapse && !dismissed &&
                                                    availHForSettle > 0 &&
                                                    (curY + fallbackLineH + minOverflowPad < availHForSettle) &&
                                                    (collapsedHForSettle <= 0 || availHForSettle > collapsedHForSettle + settleSlackPx)
                                                if (!dismissed && (visibleSlot < 2 || keepOverflowWhileSettling)) {
                                                    visibleSlot++
                                                    val singleLineView = (uRowSingleLineField?.get(childRow) as? View)
                                                        ?: ((uRowPrivLayoutField?.get(childRow) as? View)?.let { uNcvSingleLineField?.get(it) as? View })
                                                    val minSlH = dp(container, 20f)
                                                    val slH = singleLineView?.measuredHeight?.takeIf { it in minSlH..maxSlH }
                                                        ?: singleLineView?.height?.takeIf { it in minSlH..maxSlH }
                                                    val lineH = (slH?.toFloat() ?: fallbackLineH).coerceAtLeast(minSlH.toFloat())
                                                    uVsYField?.setFloat(vs, curY)
                                                    uVsAlphaField?.setFloat(vs, 1f)
                                                    uVsHiddenField?.setBoolean(vs, false)
                                                    val curVsH = runCatching { uVsHeightField?.getInt(vs) ?: 0 }.getOrDefault(0)
                                                    if (keepOverflowWhileSettling || curVsH < minSlH) {
                                                        uVsHeightField?.setInt(vs, lineH.roundToInt())
                                                    }
                                                    val nccClipB = runCatching {
                                                        findFieldInHierarchy(container.javaClass, "mClipBottomAmount")?.getInt(container) ?: 0
                                                    }.getOrDefault(0)
                                                    if (keepOverflowWhileSettling || nccClipB <= 0) {
                                                        if (nccClipB <= 0) {
                                                            runCatching { findFieldInHierarchy(vsCls, "clipBottomAmount")?.setInt(vs, 0) }
                                                            val curChildCb = (runCatching {
                                                                (cachedPublicMethod(childRow.javaClass, "getClipBottomAmount", 0)?.invoke(childRow) as? Number)?.toInt()
                                                            }.getOrNull()) ?: 0
                                                            if (curChildCb > 0) {
                                                                runCatching { cachedPublicMethod(childRow.javaClass, "setClipBottomAmount", 1)?.invoke(childRow, 0) }
                                                            }
                                                        }
                                                        if (childRow.visibility == View.INVISIBLE) childRow.visibility = View.VISIBLE
                                                        if (abs(childRow.translationX) <= dp(container, 2f) && childRow.alpha < 0.99f) {
                                                            childRow.alpha = 1f
                                                        }
                                                        if (singleLineView != null && (singleLineView.visibility != View.VISIBLE || singleLineView.alpha < 0.99f)) {
                                                            val privLayout = uRowPrivLayoutField?.get(childRow) as? View
                                                            val visType = privLayout?.let { runCatching { findFieldInHierarchy(it.javaClass, "mVisibleType")?.getInt(it) }.getOrNull() } ?: -1
                                                            if (visType == 3 || visType == -1) {
                                                                if (privLayout != null) {
                                                                    if (privLayout.visibility == View.INVISIBLE) privLayout.visibility = View.VISIBLE
                                                                    if (privLayout.alpha < 0.99f) privLayout.alpha = 1f
                                                                }
                                                                if (singleLineView.visibility != View.VISIBLE) singleLineView.visibility = View.VISIBLE
                                                                if (singleLineView.alpha < 0.99f) singleLineView.alpha = 1f
                                                            }
                                                        }
                                                    }
                                                    curY += lineH + gap
                                                } else {
                                                    // Keep collapsed overflow children tucked at curY (not stale expanded 250..380dp)
                                                    // so all children 1..N fan downward together in unison on next expand!
                                                    uVsYField?.setFloat(vs, curY)
                                                    if (childRow.translationY > curY + gap) {
                                                        childRow.translationY = curY
                                                    }
                                                    uVsAlphaField?.setFloat(vs, 0f)
                                                    uVsHiddenField?.setBoolean(vs, true)
                                                    if (settlingCollapse && !dismissed && childRow.alpha > 0f) {
                                                        childRow.alpha = 0f
                                                    }
                                                }
                                            }
                                        }
                                    } else if (expanded || collapsingWithCards) {
                                        val collapsingCards = !expanded && collapsingWithCards
                                        val attached = uNccAttachedField?.get(container) as? List<*>
                                        if (attached != null && attached.isNotEmpty()) {
                                            var nonDismissedKids = 0
                                            var occupyingKids = 0
                                            for (i in attached.indices) {
                                                val ch = attached[i] as? View ?: continue
                                                if (isChildVisuallyOccupyingGroupSlot(ch, container)) occupyingKids++
                                                if (!isGroupChildRemovedOrDismissedFlag(ch)) nonDismissedKids++
                                            }
                                            val ungroupingSingle = (collapsingCards || expanded) && nonDismissedKids == 1
                                            val total = attached.size
                                            (uNccGroupHeaderField?.get(container) as? View)?.let { gh ->
                                                gh.translationZ = (total + 1) * 0.01f
                                                if (ungroupingSingle) {
                                                    if (gh.alpha != 0f) gh.alpha = 0f
                                                    if (gh.visibility != View.INVISIBLE) gh.visibility = View.INVISIBLE
                                                    getObjectFieldInHierarchy(container, "mHeaderViewState")?.let { hvs ->
                                                        runCatching { findFieldInHierarchy(hvs.javaClass, "mAlpha")?.setFloat(hvs, 0f) }
                                                        runCatching { findFieldInHierarchy(hvs.javaClass, "hidden")?.setBoolean(hvs, true) }
                                                    }
                                                }
                                            }
                                            var curCardY = if (ungroupingSingle) 0f else dp(container, 50f).toFloat()
                                            var collapseCurY = dp(container, 44f).toFloat()
                                            val fallbackCollapseLineH = dp(container, 22f).toFloat()
                                            val minCollapseSlH = dp(container, 20f)
                                            val maxCollapseSlH = dp(container, 36f)
                                            val cardGap = dp(container, 2f).toFloat()
                                            var singleTargetH = 0
                                            for (idx in attached.indices) {
                                                val childRow = attached[idx] as? View ?: continue
                                                val zOrder = (total - idx).coerceAtLeast(1) * 0.01f
                                                childRow.translationZ = zOrder
                                                val vs = (uRowGetVsMethod ?: cachedPublicMethod(childRow.javaClass, "getViewState", 0))
                                                    ?.invoke(childRow)
                                                if (vs != null) {
                                                    val vsCls = vs.javaClass
                                                    if (vsCls !== uVsResolvedClass) {
                                                        uVsAlphaField = findFieldInHierarchy(vsCls, "mAlpha")
                                                        uVsHiddenField = findFieldInHierarchy(vsCls, "hidden")
                                                        uVsZField = findFieldInHierarchy(vsCls, "mZTranslation")
                                                        uVsYField = findFieldInHierarchy(vsCls, "mYTranslation")
                                                        uVsHeightField = findFieldInHierarchy(vsCls, "height")
                                                        uVsResolvedClass = vsCls
                                                    }
                                                    uVsZField?.setFloat(vs, zOrder)
                                                    val occupiesSlot = if (ungroupingSingle || (expanded && !collapsingCards)) {
                                                        !isGroupChildRemovedOrDismissedFlag(childRow)
                                                    } else {
                                                        isChildVisuallyOccupyingGroupSlot(childRow, container)
                                                    }
                                                    if (occupiesSlot) {
                                                        val vsH = runCatching { uVsHeightField?.getInt(vs) ?: 0 }.getOrDefault(0)
                                                        val curAh = (runCatching {
                                                            ((uRowActualHMethod ?: cachedPublicMethod(childRow.javaClass, "getActualHeight", 0))
                                                                ?.invoke(childRow) as? Number)?.toInt()
                                                        }.getOrNull()) ?: childRow.height
                                                        val intrH = (runCatching {
                                                            ((uRowIntrinsicHMethod ?: cachedPublicMethod(childRow.javaClass, "getIntrinsicHeight", 0))
                                                                ?.invoke(childRow) as? Number)?.toInt()
                                                        }.getOrNull()) ?: 0
                                                        val effH = if (ungroupingSingle) {
                                                            val fullH = if (intrH > 0) maxOf(intrH, curAh) else curAh
                                                            if (fullH > 0) {
                                                                uVsHeightField?.setInt(vs, fullH)
                                                                singleTargetH = fullH
                                                            }
                                                            fullH
                                                        } else if (collapsingCards) {
                                                            val singleLineView = (uRowSingleLineField?.get(childRow) as? View)
                                                                ?: ((uRowPrivLayoutField?.get(childRow) as? View)?.let { uNcvSingleLineField?.get(it) as? View })
                                                            val slH = singleLineView?.measuredHeight?.takeIf { it in minCollapseSlH..maxCollapseSlH }
                                                                ?: singleLineView?.height?.takeIf { it in minCollapseSlH..maxCollapseSlH }
                                                            val lineH = (slH?.toFloat() ?: fallbackCollapseLineH).coerceAtLeast(minCollapseSlH.toFloat())
                                                            uVsHeightField?.setInt(vs, lineH.roundToInt())
                                                            lineH.roundToInt()
                                                        } else {
                                                            if (vsH > 0) vsH else curAh
                                                        }
                                                        // Symmetric mirror of EXP: compress multi-child cards smoothly toward
                                                        // collapsed SINGLELINE slots (y=44,68,92, h=lineH) with 2dp seams;
                                                        // finalizeCollapsedGroupSurfacesNow hands off to SINGLELINE at <= 48dp.
                                                        if (collapsingCards && !ungroupingSingle) {
                                                            uVsYField?.setFloat(vs, collapseCurY)
                                                            collapseCurY += effH + cardGap
                                                        } else {
                                                            uVsYField?.setFloat(vs, curCardY)
                                                        }
                                                        val swipeMul = swipeFadeFactor[childRow] ?: 1f
                                                        uVsAlphaField?.setFloat(vs, swipeMul)
                                                        uVsHiddenField?.setBoolean(vs, false)
                                                        if (expanded && !collapsingCards && swipeMul > 0.05f && abs(childRow.translationX) <= dp(container, 2f)) {
                                                            if (childRow.visibility == View.INVISIBLE) childRow.visibility = View.VISIBLE
                                                        }
                                                        if (effH > 0) {
                                                            curCardY += effH + cardGap
                                                        }
                                                    } else {
                                                        childRow.translationZ = 0f
                                                        val colW = (container.width.takeIf { it > 0 } ?: childRow.width.takeIf { it > 0 } ?: dp(container, 328f)).toFloat()
                                                        val offScreen = abs(childRow.translationX) >= colW * 0.95f ||
                                                            runCatching { uRowRemovedField?.getBoolean(childRow) == true }.getOrDefault(false)
                                                        if (offScreen) {
                                                            uVsAlphaField?.setFloat(vs, 0f)
                                                            uVsHiddenField?.setBoolean(vs, true)
                                                            if (childRow.alpha != 0f) childRow.alpha = 0f
                                                        }
                                                    }
                                                }
                                            }
                                            if (ungroupingSingle && singleTargetH > 0) {
                                                val parentVs = chain.getArg(0)
                                                if (parentVs != null) {
                                                    runCatching { findFieldInHierarchy(parentVs.javaClass, "height")?.setInt(parentVs, singleTargetH) }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            res
                        })
                    }
                }

                // P0-4 single-owner intrinsic height: OEM NCC.getIntrinsicHeight() counts confirmed-dismissed
                // children while still in mAttachedChildren, leaving a 200-330px hole in StackScrollAlgorithm
                // before updateState() runs. Exclude ONLY confirmed dismissed/removed children (never alpha/raw tx).
                val ihExpandedField = findFieldInHierarchy(childrenClass, "mChildrenExpanded")
                val ihContainingField = findFieldInHierarchy(childrenClass, "mContainingNotification")
                val ihAttachedField = findFieldInHierarchy(childrenClass, "mAttachedChildren")
                val ihDividerField = findFieldInHierarchy(childrenClass, "mDividerHeight")
                val ihMaxVisMethod = cachedPublicMethod(childrenClass, "getMaxAllowedVisibleChildren", 0)
                childrenClass.declaredMethods.firstOrNull {
                    it.name == "getIntrinsicHeight" && it.parameterCount == 0
                }?.let { ihMethod ->
                    ModuleRuntime.hookFast("panels:cos17-ncc-intrinsic-exclude-dismissed", ihMethod, XposedInterface.Hooker { chain ->
                        val container = chain.thisObject as? View ?: return@Hooker chain.proceed()
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val summaryRow = runCatching { ihContainingField?.get(container) as? View }.getOrNull()
                        val isHun = summaryRow != null && runCatching {
                            (cachedPublicMethod(summaryRow.javaClass, "isHeadsUpState", 0)?.invoke(summaryRow) as? Boolean) == true
                        }.getOrDefault(false)
                        if (isHun) return@Hooker chain.proceed()
                        val isExp = runCatching { ihExpandedField?.getBoolean(container) == true }.getOrDefault(false)
                        val isCollapsing = AospPanelsBridge.isGroupCollapsingWithCards(summaryRow)
                        if (!isExp && !isCollapsing) return@Hooker chain.proceed()
                        val attached = runCatching { ihAttachedField?.get(container) as? List<*> }.getOrNull()
                            ?: return@Hooker chain.proceed()
                        if (attached.isEmpty()) return@Hooker chain.proceed()
                        var dismissedCount = 0
                        var activeCount = 0
                        var loneSurvivor: View? = null
                        for (i in attached.indices) {
                            val ch = attached[i] as? View ?: continue
                            if (isGroupChildRemovedOrDismissedFlag(ch)) {
                                dismissedCount++
                            } else {
                                activeCount++
                                loneSurvivor = ch
                            }
                        }
                        if (dismissedCount == 0) return@Hooker chain.proceed()
                        if (activeCount == 0) return@Hooker 0
                        if (activeCount == 1 && loneSurvivor != null) {
                            val loneH = (runCatching {
                                (cachedPublicMethod(loneSurvivor.javaClass, "getIntrinsicHeight", 0)?.invoke(loneSurvivor) as? Number)?.toInt()
                            }.getOrNull()) ?: 0
                            if (loneH > 0) return@Hooker loneH
                        }
                        val origH = (chain.proceed() as? Number)?.toInt() ?: return@Hooker 0
                        if (activeCount >= 2) {
                            val divH = runCatching { ihDividerField?.getInt(container) ?: 0 }.getOrDefault(0)
                            val maxVis = (runCatching { (ihMaxVisMethod?.invoke(container) as? Number)?.toInt() }.getOrNull()) ?: 8
                            var subtract = 0
                            var counted = 0
                            for (i in attached.indices) {
                                if (counted >= maxVis) break
                                val ch = attached[i] as? View ?: continue
                                counted++
                                if (isGroupChildRemovedOrDismissedFlag(ch)) {
                                    val chH = (runCatching {
                                        (cachedPublicMethod(ch.javaClass, "getIntrinsicHeight", 0)?.invoke(ch) as? Number)?.toInt()
                                    }.getOrNull()) ?: 0
                                    if (chH > 0) subtract += chH + divH
                                }
                            }
                            val minH = (runCatching {
                                (cachedPublicMethod(container.javaClass, "getCollapsedHeight", 0)?.invoke(container) as? Number)?.toInt()
                            }.getOrNull()) ?: 0
                            if (subtract > 0) return@Hooker (origH - subtract).coerceAtLeast(minH)
                        }
                        origH
                    })
                }

                // Match marble's 2 collapsed child preview lines under AppName • timestamp topLine (keep 8 during expand)
                childrenClass.declaredMethods.firstOrNull {
                    it.name == "getMaxAllowedVisibleChildren" &&
                        it.parameterCount == 1 &&
                        it.parameterTypes[0] == Boolean::class.javaPrimitiveType
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-group-collapsed-max-2", method, XposedInterface.Hooker { chain ->
                        val count = (chain.proceed() as? Number)?.toInt() ?: return@Hooker 2
                        if (AospPanelsBridge.isNotificationCardsEnabled() && count == 3) 2 else count
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            )?.let { rowClass ->
                rowClass.declaredMethods.firstOrNull {
                    it.name == "setUserExpanded" && it.parameterCount == 2
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-row-user-expanded-sync", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val row = chain.thisObject as? View
                        if (row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            val expanded = (chain.getArg(0) as? Boolean) ?: false
                            runCatching {
                                if (!expanded) {
                                    cachedPublicMethod(row.javaClass, "notifyHeightChanged", 1)?.invoke(row, true)
                                }
                                val parentRow = cachedPublicMethod(row.javaClass, "getNotificationParent", 0)?.invoke(row) as? View
                                if (parentRow != null) {
                                    cachedPublicMethod(parentRow.javaClass, "notifyHeightChanged", 1)?.invoke(parentRow, true)
                                    (parentRow.parent as? View)?.let { nssl ->
                                        findFieldInHierarchy(nssl.javaClass, "mNeedsAnimation")?.setBoolean(nssl, true)
                                        invokeRequestChildrenUpdate(nssl)
                                    }
                                }
                            }
                            AospPanelsBridge.onRowGeometryChanged(row)
                        }
                        res
                    })
                }

                generateSequence<Class<*>>(rowClass) { it.superclass }
                    .mapNotNull { cls ->
                        cls.declaredMethods.firstOrNull { it.name == "setActualHeight" && it.parameterCount == 2 }
                    }
                    .firstOrNull()?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-row-actual-height-sync", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val row = chain.thisObject as? View
                        if (row != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            val actualH = (chain.getArg(0) as? Number)?.toInt() ?: 0
                            if (actualH > 0) {
                                runCatching {
                                    (getObjectFieldInHierarchy(row, "mBackgroundNormal") as? View)?.let { bg ->
                                        cachedPublicMethod(bg.javaClass, "setActualHeight", 1)?.invoke(bg, actualH)
                                    }
                                }
                                AospPanelsBridge.onRowGeometryChanged(row)
                            }
                        }
                        res
                    })
                }
            }
            // Suppress ColorOS LevelPositionAlgorithmImpl rubber-band card spread during pull-down so adjacent cards stay joined at 2dp/4dp
            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.LevelPositionAlgorithmImpl",
                loader
            )?.let { lpaClass ->
                val curFracField = findFieldInHierarchy(lpaClass, "currentFraction")
                lpaClass.declaredMethods.forEach { method ->
                    when {
                        method.name == "isInPanelAnimation" && method.parameterCount == 0 -> {
                            ModuleRuntime.hookFast("panels:cos17-lpa-no-anim", method, XposedInterface.Hooker { chain ->
                                if (AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                            })
                        }
                        (method.name == "getPaddingWithIndex" || method.name == "getFirstViewMoveDistance" || method.name == "getScrollHeight" || method.name == "getGapWithIndex") &&
                            method.returnType == Float::class.javaPrimitiveType -> {
                            ModuleRuntime.hookFast("panels:cos17-lpa-zero-gap:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                                if (AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) 0.0f else chain.proceed()
                            })
                        }
                        method.name == "initAlgorithm" -> {
                            ModuleRuntime.hookFast("panels:cos17-lpa-skip-init:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                                if (AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) {
                                    chain.thisObject?.let { self -> runCatching { curFracField?.setFloat(self, 0f) } }
                                    null
                                } else {
                                    chain.proceed()
                                }
                            })
                        }
                    }
                }
            }

            HookLog.i(TAG, "Installed Android 17 2dp card / 16dp section notification spacing hooks")
        }.onFailure {
            HookLog.w(TAG, "Notification spacing hook skipped", it)
        }
    }

    /**
     * Suppresses ColorOS's notification card touch shrink/rebound bounce (`scale_for_touch` +
     * `COUISpringAnimation` + `setClickEffectAlpha`) and bridges touch coordinates & press state
     * into `AospPanelsBridge` so every card tap emits a crisp Android 17 M3 `RippleDrawable` wave.
     */
    private fun installPressBounceSuppressionAndRippleBridge(loader: ClassLoader) {
        runCatching {
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return

            // 1. Block RowAnimationStateExImpl.requestRowScale("scale_for_touch") AND requestRowAlpha("tag_for_show_animation")
            //    (Fixes 1st notification row disappearing into 722px blank alpha=0.0 space after Heads-Up pop!)
            val scaleStateClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.animation.ScaleState",
                loader
            )
            val identityScaleState = runCatching {
                scaleStateClass?.getConstructor(Float::class.javaPrimitiveType, Float::class.javaPrimitiveType)
                    ?.newInstance(1.0f, 1.0f)
            }.getOrNull()

            val alphaStateClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.animation.AlphaState",
                loader
            )
            val identityAlphaState = runCatching {
                val comp = alphaStateClass?.getDeclaredField("Companion")?.apply { isAccessible = true }?.get(null)
                comp?.javaClass?.getMethod("getINVALID")?.invoke(comp)
                    ?: alphaStateClass?.getConstructor(Float::class.javaPrimitiveType)?.newInstance(1.0f)
            }.getOrNull()

            val rowAnimExImplClass = Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl",
                loader
            )

            if (identityScaleState != null) {
                rowAnimExImplClass?.declaredMethods?.filter {
                    it.name == "requestRowScale" && it.parameterCount >= 2
                }?.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-row-touch-scale:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val tag = chain.getArg(0)
                        if ((AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) &&
                            (tag == "scale_for_touch" || tag == "tag_for_show_animation" || tag == "key_grouped_notification_expanding") &&
                            chain.getArg(1) !== identityScaleState
                        ) {
                            val args = chain.args.toTypedArray()
                            args[1] = identityScaleState
                            chain.proceed(args)
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            if (identityAlphaState != null) {
                rowAnimExImplClass?.declaredMethods?.filter {
                    it.name == "requestRowAlpha" && it.parameterCount >= 2
                }?.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-stuck-show-alpha:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val tag = chain.getArg(0)
                        if ((AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) &&
                            tag == "tag_for_show_animation" &&
                            chain.getArg(1) !== identityAlphaState
                        ) {
                            val args = chain.args.toTypedArray()
                            args[1] = identityAlphaState
                            chain.proceed(args)
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.notification.OplusNotificationRowShowAnimationExImpl",
                loader
            )?.let { showAnimClass ->
                val clearStateMethod = showAnimClass.declaredMethods.firstOrNull {
                    it.name == "clearShowAnimationState" && it.parameterCount == 1
                }?.apply { isAccessible = true }

                showAnimClass.declaredMethods.firstOrNull {
                    it.name == "resetViewState" && it.parameterCount == 2
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-show-anim-reset-visible", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) {
                            if (chain.getArg(1) == false) return@Hooker chain.proceed()
                            val args = chain.args.toTypedArray()
                            args[1] = false
                            chain.proceed(args)
                        } else {
                            chain.proceed()
                        }
                    })
                }

                showAnimClass.declaredMethods.firstOrNull {
                    it.name == "updateViewAlphaAndScale" && it.parameterCount == 5
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-show-anim-bypass-layered", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) {
                            val rowView = chain.getArg(0)
                            if (rowView != null && chain.thisObject != null) {
                                runCatching { clearStateMethod?.invoke(chain.thisObject, rowView) }
                            }
                            null
                        } else {
                            chain.proceed()
                        }
                    })
                }

                showAnimClass.declaredMethods.firstOrNull {
                    it.name == "updateViewStateAlpha" && it.parameterCount == 3
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-show-anim-clamp-alpha", method, XposedInterface.Hooker { chain ->
                        if ((AospPanelsBridge.isNotificationCardsEnabled() || AospPanelsBridge.isCombinedQsEnabled()) &&
                            AospPanelsBridge.currentShadeExpansionFraction() >= 0.98f
                        ) {
                            if (chain.getArg(1) == 1.0f) return@Hooker chain.proceed()
                            val args = chain.args.toTypedArray()
                            args[1] = 1.0f
                            chain.proceed(args)
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            // 2. Clamp OplusExpandableViewExImpl.getTouchScaleAnimator -> COUISpringAnimation.animateToFinalPosition(1f)
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "getTouchScaleAnimator"
            }?.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-track-touch-spring:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val anim = chain.proceed()
                    if (anim != null) {
                        touchScaleAnimators[anim] = true
                    }
                    anim
                })
            }

            Reflect.findClassIfExists(
                "com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "animateToFinalPosition" && it.parameterCount == 1
            }?.let { method ->
                val oneFArg = arrayOf<Any?>(1.0f)
                ModuleRuntime.hookFast("panels:cos17-clamp-touch-spring", method, XposedInterface.Hooker { chain ->
                    val self = chain.thisObject
                    val target = (chain.getArg(0) as? Number)?.toFloat()
                    if (self != null &&
                        target != null &&
                        target < 1.0f &&
                        AospPanelsBridge.isNotificationCardsEnabled() &&
                        touchScaleAnimators.containsKey(self)
                    ) {
                        chain.proceed(oneFArg)
                    } else {
                        chain.proceed()
                    }
                })
            }

            // 3. Suppress ColorOS flat gray click alpha overlay
            val zeroIntArg = arrayOf<Any?>(0)
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp",
                loader
            )?.declaredMethods?.filter {
                it.name == "setClickEffectAlpha" && it.parameterCount == 1
            }?.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-no-click-alpha", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != 0) {
                        chain.proceed(zeroIntArg)
                    } else {
                        chain.proceed()
                    }
                })
            }

            // 4. Touch hotspot & ripple state bridge on ExpandableNotificationRow
            fun hitsInteractiveChildControl(parent: View, x: Float, y: Float): Boolean {
                if (parent !is ViewGroup) return false
                for (i in parent.childCount - 1 downTo 0) {
                    val child = parent.getChildAt(i) ?: continue
                    if (child.visibility != View.VISIBLE || child.alpha <= 0.01f) continue
                    val cx = x + parent.scrollX - child.left - child.translationX
                    val cy = y + parent.scrollY - child.top - child.translationY
                    if (cx < 0f || cy < 0f || cx >= child.width || cy >= child.height) continue
                    val clsName = child.javaClass.name
                    if (child is Button ||
                        clsName.endsWith("NotificationExpandButton") ||
                        clsName.contains("ExpandButton", ignoreCase = true) ||
                        clsName.contains("ExpandGroupHeader", ignoreCase = true) ||
                        (child.isClickable && (child is ImageView || (child is TextView && child !is ViewGroup)))
                    ) {
                        return true
                    }
                    if (hitsInteractiveChildControl(child, cx, cy)) return true
                }
                return false
            }

            val dispatchTouch: Method? = generateSequence<Class<*>>(rowClass) { it.superclass }
                .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                .mapNotNull { c ->
                    runCatching { c.getDeclaredMethod("dispatchTouchEvent", MotionEvent::class.java) }.getOrNull()
                }.firstOrNull()

            dispatchTouch?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-row-ripple-touch", method, XposedInterface.Hooker { chain ->
                    val view = chain.thisObject as? View
                    val ev = chain.getArg(0) as? MotionEvent
                    if (view != null && ev != null && rowClass.isInstance(view) && AospPanelsBridge.isNotificationCardsEnabled()) {
                        val hitControl = if (ev.actionMasked == MotionEvent.ACTION_DOWN) {
                            val isCollapsedChild = runCatching {
                                val isChild = cachedPublicMethod(view.javaClass, "isChildInGroup", 0)?.invoke(view) == true
                                if (!isChild) false else {
                                    val pRow = cachedPublicMethod(view.javaClass, "getNotificationParent", 0)?.invoke(view) as? View
                                    pRow != null && cachedPublicMethod(pRow.javaClass, "areChildrenExpanded", 0)?.invoke(pRow) != true
                                }
                            }.getOrDefault(false)
                            isCollapsedChild || hitsInteractiveChildControl(view, ev.x, ev.y)
                        } else {
                            false
                        }
                        AospPanelsBridge.onCardTouchEvent(view, ev, hitControl)
                    }
                    chain.proceed()
                })
            }

            generateSequence<Class<*>>(rowClass) { it.superclass }
                .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                .mapNotNull { c -> runCatching { c.getDeclaredMethod("onDetachedFromWindow") }.getOrNull() }
                .firstOrNull()?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-row-ripple-detach", method, XposedInterface.Hooker { chain ->
                        (chain.thisObject as? View)?.let {
                            if (rowClass.isInstance(it)) AospPanelsBridge.clearCardTouchState(it)
                        }
                        chain.proceed()
                    })
                }

            listOf(
                "com.oplus.systemui.notification.row.click.NotificationClickEffectControllerImpl",
                "com.oplus.systemui.notification.clickeffect.NotificationClickEffectControllerImpl",
            ).forEach { clickCtrlFqcn ->
                Reflect.findClassIfExists(clickCtrlFqcn, loader)?.declaredMethods?.filter {
                    it.name == "startClickAnimation" && it.parameterCount >= 2
                }?.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-click-ripple-bridge:${method.declaringClass.simpleName}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            val target = chain.getArg(0) as? View
                            val reverse = chain.getArg(1) as? Boolean
                            if (target != null && reverse != null && rowClass.isInstance(target)) {
                                AospPanelsBridge.onSystemClickAnimation(target, reverse)
                            }
                        }
                        res
                    })
                }
            }

            HookLog.i(TAG, "Installed ColorOS 17 touch bounce suppression + M3 touch ripple bridge")
        }.onFailure {
            HookLog.w(TAG, "Press bounce suppression / ripple bridge skipped", it)
        }
    }

    private fun installHorizontalSwipeAndCornerFix(loader: ClassLoader) {
        runCatching {
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return
            val activatableClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ActivatableNotificationView",
                loader
            )
            val bgNormalField: Field? = runCatching {
                (activatableClass ?: rowClass).getDeclaredField("mBackgroundNormal").apply { isAccessible = true }
            }.getOrElse {
                runCatching {
                    generateSequence<Class<*>>(rowClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("mBackgroundNormal") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
                }.getOrNull()
            }
            val bgDimmedField: Field? = runCatching {
                generateSequence<Class<*>>(rowClass) { it.superclass }
                    .mapNotNull { c -> runCatching { c.getDeclaredField("mBackgroundDimmed") }.getOrNull() }
                    .firstOrNull()?.apply { isAccessible = true }
            }.getOrNull()
            val dismissRowTxField: Field? = runCatching {
                generateSequence<Class<*>>(rowClass) { it.superclass }
                    .mapNotNull { c -> runCatching { c.getDeclaredField("mDismissUsingRowTranslationX") }.getOrNull() }
                    .firstOrNull()?.apply { isAccessible = true }
            }.getOrNull()
            val getTranslationMethod = runCatching {
                rowClass.getMethod("getTranslation").apply { isAccessible = true }
            }.getOrNull()
            val getShowingLayoutMethod = runCatching {
                rowClass.getMethod("getShowingLayout").apply { isAccessible = true }
            }.getOrNull()

            // P0-3 single-owner swipe fade: ColorOS 17 SwipeHelper skips fade because getHasOplusLogic()==true.
            // Apply uniform whole-row AOSP swipe fade (1 - clamp(|offset|/(0.6*W), 0, 1)) using SwipeHelper's
            // exact offset and canBeDismissed flag (never calling setContentAlpha alongside row.alpha).
            Reflect.findClassIfExists("com.android.systemui.SwipeHelper", loader)?.declaredMethods?.firstOrNull {
                it.name == "updateSwipeProgressFromOffset" && it.parameterCount == 3 &&
                    it.parameterTypes[1] == Float::class.javaPrimitiveType &&
                    it.parameterTypes[2] == Boolean::class.javaPrimitiveType
            }?.let { swipeProgMethod ->
                ModuleRuntime.hookFast("panels:cos17-swipe-aosp-fade", swipeProgMethod, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        val view = chain.getArg(0) as? View
                        if (view != null && rowClass.isInstance(view)) {
                            val offset = (chain.getArg(1) as? Number)?.toFloat() ?: 0f
                            val canDismiss = (chain.getArg(2) as? Boolean) ?: false
                            applySwipeFadeFactor(view, offset, canDismiss)
                        }
                    }
                    res
                })
            }

            listOf(
                "com.android.systemui.SwipeHelper",
                "com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper",
                "com.oplus.systemui.statusbar.notification.stack.OplusNotificationSwipeHelper",
            ).forEach { helperFqcn ->
                Reflect.findClassIfExists(helperFqcn, loader)?.declaredMethods?.filter {
                    it.name == "setTranslation" ||
                        it.name == "onMoveUpdate" ||
                        it.name == "snapChild"
                }?.forEach { deoptimizeSafe(it) }
            }

            fun findNotificationStack(row: View): ViewGroup? {
                var p = row.parent
                while (p is ViewGroup) {
                    if (p.javaClass.name.endsWith("NotificationStackScrollLayout")) return p
                    p = p.parent
                }
                return null
            }

            fun hasAnyActiveSwipe(group: ViewGroup): Boolean {
                for (i in 0 until group.childCount) {
                    val child = group.getChildAt(i) ?: continue
                    if (rowClass.isInstance(child)) {
                        val tx = (runCatching { (getTranslationMethod?.invoke(child) as? Number)?.toFloat() }.getOrNull())
                            ?: AospPanelsBridge.computeInnerContentSwipeTx(child)
                        if (abs(tx) > 0.5f || abs(child.translationX) > 0.5f) return true
                        val ncc = getObjectFieldInHierarchy(child, "mChildrenContainer") as? ViewGroup
                        if (ncc != null && ncc !== group && hasAnyActiveSwipe(ncc)) return true
                    } else if (child is ViewGroup && cachedSimpleName(child.javaClass).contains("NotificationChildrenContainer")) {
                        if (hasAnyActiveSwipe(child)) return true
                    }
                }
                return false
            }

            fun releaseClipForSwipe(target: View) {
                val vg = target as? ViewGroup
                val hadOutline = target.clipToOutline
                val hadClipChildren = vg?.clipChildren == true
                val hadClipToPadding = vg?.clipToPadding == true
                val hadClipBounds = target.clipBounds != null
                synchronized(savedClipState) {
                    val existing = savedClipState[target]
                    if (existing == null) {
                        savedClipState[target] = ClipSnapshot(
                            clipToOutline = hadOutline,
                            clipChildren = vg?.clipChildren,
                            clipToPadding = vg?.clipToPadding,
                            changedClipToOutline = hadOutline,
                            changedClipChildren = hadClipChildren,
                            changedClipToPadding = hadClipToPadding,
                            clearedClipBounds = hadClipBounds,
                        )
                    } else if (hadOutline || hadClipChildren || hadClipToPadding || hadClipBounds) {
                        savedClipState[target] = existing.copy(
                            changedClipToOutline = existing.changedClipToOutline || hadOutline,
                            changedClipChildren = existing.changedClipChildren || hadClipChildren,
                            changedClipToPadding = existing.changedClipToPadding || hadClipToPadding,
                            clearedClipBounds = existing.clearedClipBounds || hadClipBounds,
                        )
                    }
                }
                if (hadOutline) {
                    target.clipToOutline = false
                }
                if (hadClipBounds) {
                    target.clipBounds = null
                }
                if (vg != null) {
                    if (hadClipChildren) vg.clipChildren = false
                    if (hadClipToPadding) vg.clipToPadding = false
                }
            }

            // Ownership-aware cleanup (Invariant B3.2): restore only boolean clip flags this swipe
            // actually mutated; never replay stale pre-swipe clipBounds Rect after reflow/ungroup
            // and never clobber a fresh clipBounds written by another subsystem.
            fun restoreClipAfterSwipe(target: View) {
                val prev = synchronized(savedClipState) { savedClipState.remove(target) } ?: return
                if (prev.changedClipToOutline && target.clipToOutline != prev.clipToOutline) {
                    target.clipToOutline = prev.clipToOutline
                }
                if (target is ViewGroup) {
                    if (prev.changedClipChildren) {
                        prev.clipChildren?.let { if (target.clipChildren != it) target.clipChildren = it }
                    }
                    if (prev.changedClipToPadding) {
                        prev.clipToPadding?.let { if (target.clipToPadding != it) target.clipToPadding = it }
                    }
                }
                if (prev.clearedClipBounds && target.clipBounds == null) {
                    target.invalidate()
                }
            }

            // Activate real Android 17 MagneticNotificationRowManagerImpl (0.5x damped pull, 0.12x/0.04x neighbor
            // pull, 72dp magnetic detach spring 800f/0.95f, 56dp magnetic re-attach spring 850f/0.95f)
            if (activeMagneticRowManager == null) {
                // Fallback haptics only if native MagneticNotificationRowManagerImpl is unavailable
            }

            fun triggerFallbackSwipeHaptics(row: View, absTx: Float) {
                if (activeMagneticRowManager != null) return
                val density = row.resources.displayMetrics.density
                val detachThresholdPx = if (row.width > 0) {
                    minOf(96f * density, row.width * 0.28f).coerceAtLeast(64f * density)
                } else {
                    84f * density
                }
                val reattachThresholdPx = detachThresholdPx * 0.70f
                val wasArmed = swipeThresholdArmed[row] == true
                if (!wasArmed && absTx >= detachThresholdPx) {
                    swipeThresholdArmed[row] = true
                    if (!row.performHapticFeedback(
                            HapticFeedbackConstants.GESTURE_THRESHOLD_ACTIVATE,
                            HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                        )
                    ) {
                        row.performHapticFeedback(
                            HapticFeedbackConstants.CLOCK_TICK,
                            HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                        )
                    }
                } else if (wasArmed && absTx <= 2f * density) {
                    swipeThresholdArmed[row] = false
                } else if (wasArmed && absTx < reattachThresholdPx && row.isPressed) {
                    swipeThresholdArmed[row] = false
                    if (!row.performHapticFeedback(
                            HapticFeedbackConstants.GESTURE_THRESHOLD_DEACTIVATE,
                            HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                        )
                    ) {
                        row.performHapticFeedback(
                            HapticFeedbackConstants.CLOCK_TICK,
                            HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                        )
                    }
                }
            }

            fun syncRowSwipeState(row: View) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                val usesRowTx = runCatching { dismissRowTxField?.getBoolean(row) == true }.getOrDefault(false)
                val rawTx = if (usesRowTx) {
                    0f
                } else {
                    (runCatching { (getTranslationMethod?.invoke(row) as? Number)?.toFloat() }.getOrNull())
                        ?: AospPanelsBridge.computeInnerContentSwipeTx(row)
                }

                val bgView = runCatching { bgNormalField?.get(row) as? View }.getOrNull()
                if (bgView != null && bgView.translationX != rawTx) {
                    bgView.translationX = rawTx
                    bgView.invalidate()
                }
                val bgDimmed = runCatching { bgDimmedField?.get(row) as? View }.getOrNull()
                if (bgDimmed != null && bgDimmed.translationX != rawTx) {
                    bgDimmed.translationX = rawTx
                    bgDimmed.invalidate()
                }

                val showingLayout = runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull()
                val stack = findNotificationStack(row)
                val effectiveTx = if (usesRowTx) row.translationX else rawTx
                val absTx = maxOf(abs(rawTx), abs(row.translationX))
                val swiping = absTx > 0.5f

                // Keep magnetic fling / setTranslation / resetTranslation synchronized with single swipeFadeFactor
                if (!swiping) {
                    applySwipeFadeFactor(row, 0f, true)
                } else {
                    val canDismiss = runCatching {
                        cachedPublicMethod(row.javaClass, "canViewBeDismissed", 0)?.invoke(row) as? Boolean
                    }.getOrNull() ?: (swipeFadeFactor.containsKey(row) || isGroupChildRemovedOrDismissedFlag(row))
                    applySwipeFadeFactor(row, effectiveTx, canDismiss)
                }

                if (absTx <= 2f * row.resources.displayMetrics.density) {
                    groupChildClearedSlotTriggered.remove(row)
                } else {
                    val parentCont = row.parent as? View
                    val colW = (parentCont?.width?.takeIf { it > 0 } ?: row.width.takeIf { it > 0 } ?: dp(row, 328f)).toFloat()
                    if (absTx >= colW * 0.85f &&
                        isGroupChildRemovedOrDismissedFlag(row) &&
                        runCatching { (cachedPublicMethod(row.javaClass, "isChildInGroup", 0)?.invoke(row) as? Boolean) == true }.getOrDefault(false) &&
                        groupChildClearedSlotTriggered.put(row, true) != true
                    ) {
                        runCatching {
                            val sumRow = cachedPublicMethod(row.javaClass, "getNotificationParent", 0)?.invoke(row) as? View
                            if (sumRow != null) {
                                cachedPublicMethod(sumRow.javaClass, "notifyHeightChanged", 1)?.invoke(sumRow, true)
                            }
                            if (stack != null) {
                                findFieldInHierarchy(stack.javaClass, "mNeedsAnimation")?.setBoolean(stack, true)
                                invokeRequestChildrenUpdate(stack)
                            }
                            if (sumRow != null) {
                                AospPanelsBridge.driveCardsImmediateNow(sumRow)
                            }
                        }
                    }
                }

                triggerFallbackSwipeHaptics(row, absTx)
                if (swiping) {
                    releaseClipForSwipe(row)
                    if (showingLayout != null) {
                        releaseClipForSwipe(showingLayout)
                    }
                    var anc = row.parent
                    while (anc is ViewGroup && anc !== stack) {
                        releaseClipForSwipe(anc)
                        anc = anc.parent
                    }
                    if (stack != null) {
                        releaseClipForSwipe(stack)
                    }
                } else {
                    restoreClipAfterSwipe(row)
                    if (showingLayout != null) {
                        restoreClipAfterSwipe(showingLayout)
                    }
                    var anc = row.parent
                    while (anc is ViewGroup && anc !== stack) {
                        if (!hasAnyActiveSwipe(anc)) {
                            restoreClipAfterSwipe(anc)
                        }
                        anc = anc.parent
                    }
                    if (stack != null && !hasAnyActiveSwipe(stack)) {
                        restoreClipAfterSwipe(stack)
                        runCatching {
                            cachedPublicMethod(stack.javaClass, "updateClipping", 0)?.invoke(stack)
                        }
                    }
                }

                row.invalidate()
                showingLayout?.invalidate()
                (row.parent as? View)?.invalidate()
            }

            val setDismissRowTxMethod = runCatching {
                rowClass.getDeclaredMethod(
                    "setDismissUsingRowTranslationX",
                    Boolean::class.javaPrimitiveType,
                    Boolean::class.javaPrimitiveType,
                ).apply { isAccessible = true }
            }.getOrNull()

            if (setDismissRowTxMethod != null) {
                val trueFalseArg = arrayOf<Any?>(true, false)
                val trueTrueArg = arrayOf<Any?>(true, true)
                ModuleRuntime.hookFast(
                    "panels:cos17-force-row-tx-dismiss",
                    setDismissRowTxMethod,
                    XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && (chain.getArg(0) as? Boolean) == false) {
                            return@Hooker chain.proceed(if (chain.getArg(1) == true) trueTrueArg else trueFalseArg)
                        }
                        chain.proceed()
                    }
                )
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout",
                loader
            )?.let { nsslCls ->
                val nsslDismissRowTxField = runCatching {
                    nsslCls.getDeclaredField("mDismissUsingRowTranslationX").apply { isAccessible = true }
                }.getOrNull()
                val nsslExtField = runCatching {
                    nsslCls.getDeclaredField("mExt").apply { isAccessible = true }
                }.getOrNull()
                val nsslSectionsField = runCatching {
                    nsslCls.getDeclaredField("mSectionsManager").apply { isAccessible = true }
                }.getOrNull()
                nsslCls.declaredMethods.firstOrNull {
                    it.name == "updateDismissBehavior" && it.parameterCount == 0
                }?.let { updDismissMethod ->
                    ModuleRuntime.hookFast(
                        "panels:cos17-nssl-qs-clip-dismiss",
                        updDismissMethod,
                        XposedInterface.Hooker { chain ->
                            val nssl = chain.thisObject as? ViewGroup
                            if (nssl != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                runCatching { nsslDismissRowTxField?.setBoolean(nssl, true) }
                                val ext = runCatching { nsslExtField?.get(nssl) }.getOrNull()
                                val sec = runCatching { nsslSectionsField?.get(nssl) }.getOrNull()
                                val extSetChild = ext?.let { cachedPublicMethod(it.javaClass, "setChildDismissUsingRowTranslationX", 3) }
                                for (idx in 0 until nssl.childCount) {
                                    val child = nssl.getChildAt(idx) ?: continue
                                    if (rowClass.isInstance(child)) {
                                        runCatching { setDismissRowTxMethod?.invoke(child, true, false) }
                                    }
                                    runCatching { extSetChild?.invoke(ext, child, true, sec) }
                                }
                                return@Hooker null
                            }
                            chain.proceed()
                        }
                    )
                }
            }

            listOf(
                rowClass,
                Reflect.findClassIfExists("com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow", loader),
            ).filterNotNull().forEach { cls ->
                cls.declaredMethods.filter {
                    it.name == "setTranslation" ||
                        it.name == "resetTranslation" ||
                        it.name == "setDismissUsingRowTranslationXInner"
                }.forEach { method ->
                    val isSetTx = method.name == "setTranslation"
                    ModuleRuntime.hookFast(
                        "panels:cos17-swipe:${cls.simpleName}:${method.name}:${method.parameterCount}",
                        method,
                        XposedInterface.Hooker { chain ->
                            val row = chain.thisObject as? View
                            if (isSetTx && row != null && rowClass.isInstance(row) && AospPanelsBridge.isNotificationCardsEnabled()) {
                                val curUsesRowTx = runCatching { dismissRowTxField?.getBoolean(row) == true }.getOrDefault(true)
                                if (!curUsesRowTx && abs(row.translationX) < 0.05f) {
                                    runCatching { setDismissRowTxMethod?.invoke(row, true, false) }
                                }
                            }
                            val res = chain.proceed()
                            if (row != null) {
                                syncRowSwipeState(row)
                            }
                            res
                        }
                    )
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 horizontal notification swipe & outline clip sync")
        }.onFailure {
            HookLog.w(TAG, "Horizontal swipe sync hook skipped", it)
        }
    }

    /**
     * Activates Android 17's native `MagneticNotificationRowManagerImpl` (already compiled inside OP12
     * `SystemUI.apk` `classes7.dex`, where Dagger injected `MagneticNotificationRowManager.Empty`):
     * - `0.5x` damped magnetic drag resistance on the swiped card (`0.325x` rubber-band on non-dismissible rows)
     * - `0.12x` / `0.04x` sympathetic magnetic pull on adjacent `±1` / `±2` neighbor cards + smooth corner ungrouping
     * - `72dp` magnetic detach snap (`SpringForce(800f, 0.95f)`) with neighbor snap-back (`SpringForce(550f, 0.6f)`)
     * - `56dp` magnetic re-attach snap (`SpringForce(850f, 0.95f)`) + tactile `MSDLPlayer` haptics
     * - Bypasses ColorOS's side-swipe gear drawer on horizontal swipes while keeping long-press channels intact.
     */
    private fun installAndroid17MagneticSwipe(loader: ClassLoader) {
        runCatching {
            val ctrlClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController",
                loader
            ) ?: return
            val magInterface = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager",
                loader
            ) ?: return
            val magImplClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManagerImpl",
                loader
            ) ?: return
            val msdlInterface = Reflect.findClassIfExists(
                "com.google.android.msdl.domain.MSDLPlayer",
                loader
            ) ?: return
            val targetsInterface = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationTargetsHelper",
                loader
            ) ?: return
            val targetsImplClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationTargetsHelperImpl",
                loader
            )
            val roundnessMgrClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationRoundnessManager",
                loader
            ) ?: return
            val rowLoggerClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.NotificationRowLogger",
                loader
            ) ?: return
            val logBufferClass = Reflect.findClassIfExists(
                "com.android.systemui.log.LogBuffer",
                loader
            ) ?: return
            val sysClockInterface = Reflect.findClassIfExists(
                "com.android.systemui.util.time.SystemClock",
                loader
            ) ?: return
            val sysClockImplClass = Reflect.findClassIfExists(
                "com.android.systemui.util.time.SystemClockImpl",
                loader
            )
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return

            val magCtor = magImplClass.getConstructor(
                msdlInterface,
                targetsInterface,
                roundnessMgrClass,
                rowLoggerClass,
                sysClockInterface,
            ).apply { isAccessible = true }

            val setInfoProviderMethod = magImplClass.methods.firstOrNull {
                it.name == "setInfoProvider" && it.parameterCount == 1
            }?.apply { isAccessible = true }
            val onDensityChangeMethod = magImplClass.methods.firstOrNull {
                it.name == "onDensityChange" && it.parameterCount == 1
            }?.apply { isAccessible = true }
            val isDismissibleMethod = magImplClass.methods.firstOrNull {
                it.name == "isMagneticRowSwipedDismissible" && it.parameterCount == 2
            }?.apply { isAccessible = true }
            magneticIsDismissibleMethod = isDismissibleMethod

            val viewField = ctrlClass.getDeclaredField("mView").apply { isAccessible = true }
            val magField = ctrlClass.getDeclaredField("mMagneticNotificationRowManager").apply { isAccessible = true }
            val infoProviderField = ctrlClass.getDeclaredField("mMagneticSwipeInfoProvider").apply { isAccessible = true }
            val targetsField = runCatching {
                ctrlClass.getDeclaredField("mNotificationTargetsHelper").apply { isAccessible = true }
            }.getOrNull()
            val roundnessField = ctrlClass.getDeclaredField("mNotificationRoundnessManager").apply { isAccessible = true }
            val loggerField = ctrlClass.getDeclaredField("mLogger").apply { isAccessible = true }

            val msdlImplClass = Reflect.findClassIfExists(
                "com.google.android.msdl.domain.MSDLPlayerImpl",
                loader
            )
            val msdlPlayerFieldOnMag = runCatching {
                magImplClass.getDeclaredField("msdlPlayer").apply { isAccessible = true }
            }.getOrNull()

            val touchImmediateAttrs = runCatching {
                VibrationAttributes.Builder()
                    .setUsage(VibrationAttributes.USAGE_TOUCH)
                    .build()
            }.getOrNull()
            val touchPipelinedAttrs = runCatching {
                VibrationAttributes.Builder()
                    .setUsage(VibrationAttributes.USAGE_TOUCH)
                    .setFlags(8, 8) // VibrationAttributes.FLAG_PIPELINED_EFFECT
                    .build()
            }.getOrNull() ?: touchImmediateAttrs

            var cachedVibCapsFor: Vibrator? = null
            var cachedSupportsClick = false
            var cachedSupportsLowTick = false
            var cachedSupportsTick = false
            var cachedHasAmpCtrl = false
            var cachedPropsCls: Class<*>? = null
            var cachedScaleField: Field? = null
            var cachedScaleGetter: Method? = null
            var cachedAttrsGetter: Method? = null
            var lastContinuousVibMs = 0L

            fun ensureVibCaps(v: Vibrator) {
                if (v === cachedVibCapsFor) return
                cachedSupportsClick = Build.VERSION.SDK_INT >= 30 && runCatching {
                    v.areAllPrimitivesSupported(VibrationEffect.Composition.PRIMITIVE_CLICK)
                }.getOrDefault(false)
                cachedSupportsLowTick = Build.VERSION.SDK_INT >= 31 && runCatching {
                    v.areAllPrimitivesSupported(VibrationEffect.Composition.PRIMITIVE_LOW_TICK)
                }.getOrDefault(false)
                cachedSupportsTick = Build.VERSION.SDK_INT >= 30 && runCatching {
                    v.areAllPrimitivesSupported(VibrationEffect.Composition.PRIMITIVE_TICK)
                }.getOrDefault(false)
                cachedHasAmpCtrl = runCatching { v.hasAmplitudeControl() }.getOrDefault(false)
                cachedVibCapsFor = v
            }

            fun readRawScale(props: Any?): Float {
                if (props == null) return 0f
                val cls = props.javaClass
                if (cls !== cachedPropsCls) {
                    cachedScaleField = findFieldInHierarchy(cls, "scale")
                    cachedScaleGetter = cls.methods.firstOrNull { it.name == "getScale" && it.parameterCount == 0 }
                        ?.apply { isAccessible = true }
                    cachedAttrsGetter = cls.methods.firstOrNull { it.name == "getVibrationAttributes" && it.parameterCount == 0 }
                        ?.apply { isAccessible = true }
                    cachedPropsCls = cls
                }
                cachedScaleField?.let { f -> runCatching { return f.getFloat(props) } }
                cachedScaleGetter?.let { m -> runCatching { (m.invoke(props) as? Number)?.toFloat()?.let { return it } } }
                return 0f
            }

            fun readVibAttrs(props: Any?, fallback: VibrationAttributes?): VibrationAttributes? {
                if (props != null) {
                    cachedAttrsGetter?.let { m ->
                        runCatching { (m.invoke(props) as? VibrationAttributes)?.let { return it } }
                    }
                }
                return fallback
            }

            fun dispatchVibrate(v: Vibrator, eff: VibrationEffect, attrs: VibrationAttributes?) {
                if (attrs != null && Build.VERSION.SDK_INT >= 33) {
                    v.vibrate(eff, attrs)
                } else {
                    v.vibrate(eff)
                }
            }

            fun playMagneticTokenHaptic(vibrator: Vibrator?, tokenName: String, props: Any?): Boolean {
                if (vibrator == null || !AospPanelsBridge.isNotificationCardsEnabled()) return false
                return when (tokenName) {
                    "SWIPE_THRESHOLD_INDICATOR" -> {
                        runCatching {
                            ensureVibCaps(vibrator)
                            // Guard 42ms after detach/re-attach click so the 35ms CLICK completes crisply
                            // before continuous magnetic ticks resume on the next VSync after <56dp re-adsorption.
                            lastContinuousVibMs = SystemClock.uptimeMillis()
                            val eff = if (cachedSupportsClick) {
                                VibrationEffect.startComposition()
                                    .addPrimitive(VibrationEffect.Composition.PRIMITIVE_CLICK, 0.72f)
                                    .compose()
                            } else {
                                VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK)
                            }
                            dispatchVibrate(vibrator, eff, touchImmediateAttrs)
                        }
                        true
                    }
                    "DRAG_INDICATOR_CONTINUOUS" -> {
                        runCatching {
                            ensureVibCaps(vibrator)
                            val rawScale = readRawScale(props)
                            // Dismissible notifications span rawScale = 0.0002f..0.0609f across 0..72dp
                            // (and up to ~0.16f on non-dismissible rubber-band rows), matching marble's 0.00..0.06 scale.
                            if (rawScale > 0.0001f) {
                                if (cachedSupportsLowTick) {
                                    val s = rawScale.coerceIn(0.005f, 1.0f)
                                    val comp = VibrationEffect.startComposition()
                                    repeat(5) {
                                        comp.addPrimitive(VibrationEffect.Composition.PRIMITIVE_LOW_TICK, s)
                                    }
                                    dispatchVibrate(vibrator, comp.compose(), readVibAttrs(props, touchPipelinedAttrs))
                                } else if (cachedSupportsTick) {
                                    val s = (rawScale * 0.85f).coerceIn(0.005f, 1.0f)
                                    val comp = VibrationEffect.startComposition()
                                    repeat(5) {
                                        comp.addPrimitive(VibrationEffect.Composition.PRIMITIVE_TICK, s)
                                    }
                                    dispatchVibrate(vibrator, comp.compose(), readVibAttrs(props, touchPipelinedAttrs))
                                } else if (cachedHasAmpCtrl) {
                                    // On ColorOS 17 OP12 (supportedPrimitives=[]), VibratorManagerServiceExtImpl translates
                                    // an 8ms amplitude-scaled one-shot StepSegment into OplusPrebakedSegment{mEffectId=68,
                                    // mWaveformId=7, mDuration=30} (~39ms total hardware duration), fitting cleanly inside
                                    // MagneticNotificationRowManagerImpl's 60ms cadence with zero ignored_for_ongoing drops.
                                    val nowMs = SystemClock.uptimeMillis()
                                    if (nowMs - lastContinuousVibMs >= 42L) {
                                        lastContinuousVibMs = nowMs
                                        val norm = (rawScale / 0.061f).coerceIn(0f, 1.35f)
                                        val amp = (58f + sqrt(norm) * 136f).roundToInt().coerceIn(58, 215)
                                        val eff = VibrationEffect.createOneShot(8L, amp)
                                        dispatchVibrate(vibrator, eff, touchImmediateAttrs)
                                    }
                                } else {
                                    val nowMs = SystemClock.uptimeMillis()
                                    if (nowMs - lastContinuousVibMs >= 45L) {
                                        lastContinuousVibMs = nowMs
                                        dispatchVibrate(
                                            vibrator,
                                            VibrationEffect.createPredefined(VibrationEffect.EFFECT_TICK),
                                            touchImmediateAttrs,
                                        )
                                    }
                                }
                            }
                        }
                        true
                    }
                    else -> false
                }
            }

            fun createMsdlProxy(ctx: Context): Any {
                val vibrator = runCatching { ctx.getSystemService(Vibrator::class.java) }.getOrNull()
                return Proxy.newProxyInstance(loader, arrayOf(msdlInterface)) { _, method, args ->
                    when (method.name) {
                        "playToken" -> {
                            val tokenName = args?.getOrNull(0)?.toString().orEmpty()
                            playMagneticTokenHaptic(vibrator, tokenName, args?.getOrNull(1))
                            null
                        }
                        "getHistory" -> emptyList<Any>()
                        "hashCode" -> System.identityHashCode(this)
                        "equals" -> false
                        "toString" -> "ColorOSNativeMSDLPlayer"
                        else -> null
                    }
                }
            }

            // Intercept stock MSDLPlayerImpl.playToken directly as well: on ColorOS 17 OP12, Dagger injects a real
            // MagneticNotificationRowManagerImpl bound to Google's MSDLPlayerImpl, whose DRAG_INDICATOR_CONTINUOUS
            // token has no fallback when supportedPrimitives=[] and frequencyProfile=NaN.
            magImplClass.declaredMethods.filter {
                it.name == "pullTargets" || it.name == "setMagneticRowTranslation" || it.name == "setCurrentState"
            }.forEach { deoptimizeSafe(it) }

            val currentListenersField = findFieldInHierarchy(magImplClass, "currentMagneticListeners")
            val swipedListenerMethod = magImplClass.declaredMethods.firstOrNull {
                it.name == "swipedListener" && it.parameterCount == 1
            }?.apply { isAccessible = true }
            var cachedListenerOuterField: Field? = null

            fun resolveSwipedRow(mgr: Any): View? {
                val list = runCatching { currentListenersField?.get(mgr) as? List<*> }.getOrNull() ?: return null
                val listener = runCatching { swipedListenerMethod?.invoke(mgr, list) }.getOrNull() ?: return null
                val f = cachedListenerOuterField ?: runCatching {
                    listener.javaClass.declaredFields.firstOrNull {
                        it.name == "this$0" || View::class.java.isAssignableFrom(it.type)
                    }?.apply { isAccessible = true }
                }.getOrNull().also { cachedListenerOuterField = it }
                return runCatching { f?.get(listener) as? View }.getOrNull()
            }

            magImplClass.declaredMethods.filter {
                it.name == "setCurrentState" && it.parameterCount == 1
            }.forEach { stateMethod ->
                ModuleRuntime.hookFast("panels:cos17-magnetic-state-corners", stateMethod, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val mgr = chain.thisObject ?: return@Hooker res
                    val stateName = chain.getArg(0)?.toString().orEmpty()
                    AospPanelsBridge.setMagneticManagerActive(true)
                    if (stateName == "DETACHED") {
                        AospPanelsBridge.setMagneticDetachedRow(resolveSwipedRow(mgr))
                    } else {
                        AospPanelsBridge.setMagneticDetachedRow(null)
                    }
                    res
                })
            }

            magImplClass.declaredMethods.filter {
                it.name == "reset" && it.parameterCount == 0
            }.forEach { resetMethod ->
                ModuleRuntime.hookFast("panels:cos17-magnetic-reset-corners", resetMethod, XposedInterface.Hooker { chain ->
                    AospPanelsBridge.setMagneticDetachedRow(null)
                    chain.proceed()
                })
            }

            if (msdlImplClass != null) {
                val implVibField = findFieldInHierarchy(msdlImplClass, "vibrator")
                msdlImplClass.declaredMethods.filter {
                    it.name == "playToken" && it.parameterCount == 2
                }.forEach { playMethod ->
                    ModuleRuntime.hookFast("panels:cos17-msdl-play-token", playMethod, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) {
                            return@Hooker chain.proceed()
                        }
                        val tokenName = chain.getArg(0)?.toString().orEmpty()
                        if (tokenName != "DRAG_INDICATOR_CONTINUOUS" && tokenName != "SWIPE_THRESHOLD_INDICATOR") {
                            return@Hooker chain.proceed()
                        }
                        val self = chain.thisObject
                        val vib = (self?.let { runCatching { implVibField?.get(it) as? Vibrator }.getOrNull() })
                            ?: runCatching {
                                AospPanelsBridge.hostApplicationContext()?.getSystemService(Vibrator::class.java)
                            }.getOrNull()
                        if (playMagneticTokenHaptic(vib, tokenName, chain.getArg(1))) {
                            return@Hooker null
                        }
                        chain.proceed()
                    })
                }
            }

            fun createSystemClockInstance(): Any {
                sysClockImplClass?.let { impl ->
                    runCatching { return impl.getDeclaredConstructor().apply { isAccessible = true }.newInstance() }
                }
                return Proxy.newProxyInstance(loader, arrayOf(sysClockInterface)) { _, method, _ ->
                    when (method.name) {
                        "elapsedRealtime" -> SystemClock.elapsedRealtime()
                        "uptimeMillis" -> SystemClock.uptimeMillis()
                        "currentTimeMillis" -> System.currentTimeMillis()
                        "elapsedRealtimeNanos" -> SystemClock.elapsedRealtimeNanos()
                        else -> 0L
                    }
                }
            }

            ctrlClass.declaredConstructors.forEachIndexed { idx, ctor ->
                ModuleRuntime.hookFast("panels:cos17-magnetic-nssl-ctor:$idx", ctor, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val ctrl = chain.thisObject ?: return@Hooker res
                    runCatching {
                        val nsslView = viewField.get(ctrl) as? View ?: return@runCatching
                        val origMag = magField.get(ctrl)
                        if (origMag != null && magImplClass.isInstance(origMag)) {
                            activeMagneticRowManager = origMag
                            AospPanelsBridge.setMagneticManagerActive(true)
                            runCatching {
                                msdlPlayerFieldOnMag?.set(origMag, createMsdlProxy(nsslView.context))
                            }
                            return@runCatching
                        }
                        val targetsHelper = (targetsField?.get(ctrl))
                            ?: targetsImplClass?.getDeclaredConstructor()?.apply { isAccessible = true }?.newInstance()
                            ?: return@runCatching
                        val roundnessMgr = roundnessField.get(ctrl) ?: return@runCatching
                        val stackLogger = loggerField.get(ctrl) ?: return@runCatching
                        val bufField = stackLogger.javaClass.declaredFields.firstOrNull {
                            logBufferClass.isAssignableFrom(it.type)
                        }?.apply { isAccessible = true } ?: return@runCatching
                        val logBuf = bufField.get(stackLogger) ?: return@runCatching
                        val rowLogger = rowLoggerClass.getConstructor(logBufferClass, logBufferClass)
                            .apply { isAccessible = true }
                            .newInstance(logBuf, logBuf)

                        val msdlProxy = createMsdlProxy(nsslView.context)
                        val sysClock = createSystemClockInstance()
                        val realMag = magCtor.newInstance(msdlProxy, targetsHelper, roundnessMgr, rowLogger, sysClock)
                        val infoProvider = infoProviderField.get(ctrl)
                        if (infoProvider != null) {
                            setInfoProviderMethod?.invoke(realMag, infoProvider)
                        }
                        onDensityChangeMethod?.invoke(realMag, nsslView.resources.displayMetrics.density)
                        activeMagneticRowManager = realMag
                        AospPanelsBridge.setMagneticManagerActive(true)

                        val dynamicMag = Proxy.newProxyInstance(loader, arrayOf(magInterface)) { _, method, args ->
                            val safeArgs = args ?: emptyArray()
                            when (method.name) {
                                "setInfoProvider", "onDensityChange" -> {
                                    if (origMag != null) runCatching { method.invoke(origMag, *safeArgs) }
                                    method.invoke(realMag, *safeArgs)
                                }
                                "hashCode" -> System.identityHashCode(realMag)
                                "equals" -> args?.getOrNull(0) === realMag
                                "toString" -> "DynamicMagneticNotificationRowManager"
                                else -> {
                                    val target = if (AospPanelsBridge.isNotificationCardsEnabled() || origMag == null) {
                                        realMag
                                    } else {
                                        origMag
                                    }
                                    method.invoke(target, *safeArgs)
                                }
                            }
                        }
                        magField.set(ctrl, dynamicMag)
                        HookLog.i(TAG, "Activated Android 17 MagneticNotificationRowManagerImpl (0.5x damping + 72dp/56dp snap)")
                    }.onFailure {
                        HookLog.w(TAG, "Failed to bind MagneticNotificationRowManagerImpl", it)
                    }
                    res
                })
            }

            // Hook SwipeHelper.isDismissGesture(MotionEvent) to honor MagneticNotificationRowManagerImpl detach state
            val swipeHelperClass = Reflect.findClassIfExists("com.android.systemui.SwipeHelper", loader)
            if (swipeHelperClass != null) {
                val touchedViewField = findFieldInHierarchy(swipeHelperClass, "mTouchedView")
                val velTrackerField = findFieldInHierarchy(swipeHelperClass, "mVelocityTracker")
                val falsingMgrField = findFieldInHierarchy(swipeHelperClass, "mFalsingManager")
                val callbackField = findFieldInHierarchy(swipeHelperClass, "mCallback")

                swipeHelperClass.declaredMethods.firstOrNull {
                    it.name == "isDismissGesture" && it.parameterCount == 1
                }?.let { isDismissMethod ->
                    ModuleRuntime.hookFast("panels:cos17-magnetic-is-dismiss", isDismissMethod, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val realMag = activeMagneticRowManager ?: return@Hooker chain.proceed()
                        val dismissCheck = magneticIsDismissibleMethod ?: return@Hooker chain.proceed()
                        val helper = chain.thisObject ?: return@Hooker chain.proceed()
                        val ev = chain.getArg(0) as? MotionEvent ?: return@Hooker false
                        val touched = touchedViewField?.get(helper) as? View ?: return@Hooker false
                        if (!rowClass.isInstance(touched)) return@Hooker chain.proceed()
                        if (ev.actionMasked != MotionEvent.ACTION_UP) return@Hooker false

                        val falsingMgr = falsingMgrField?.get(helper)
                        val unlockDisabled = (falsingMgr?.let {
                            cachedPublicMethod(it.javaClass, "isUnlockingDisabled", 0)?.invoke(it) as? Boolean
                        }) == true
                        if (unlockDisabled) return@Hooker false

                        val vt = velTrackerField?.get(helper) as? VelocityTracker
                        val xVel = vt?.xVelocity ?: 0f
                        val magDismissible = (runCatching {
                            dismissCheck.invoke(realMag, touched, xVel) as? Boolean
                        }.getOrNull()) ?: return@Hooker chain.proceed()
                        if (!magDismissible) return@Hooker false

                        val cb = callbackField?.get(helper) ?: return@Hooker true
                        (cachedPublicMethod(cb.javaClass, "canChildBeDismissed", 1)?.invoke(cb, touched) as? Boolean) ?: false
                    })
                }
            }

            // Suppress ColorOS side-swipe gear drawer via INVISIBLE + shouldShowMenu=false (preserving native menu
            // measurements & long-press guts) AND unlock bidirectional left/right swipe dismissal (1:1 marble)
            fun silenceMenuView(view: View) {
                if (view.visibility != View.INVISIBLE) view.visibility = View.INVISIBLE
                if (view.alpha != 0f) view.alpha = 0f
                if (view.importantForAccessibility != View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS) {
                    view.importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
                }
                fun disableNode(node: View) {
                    if (node.hasOnClickListeners()) node.setOnClickListener(null)
                    if (node.isClickable) node.isClickable = false
                    if (node.isEnabled) node.isEnabled = false
                    if (node is ViewGroup) {
                        for (i in 0 until node.childCount) {
                            node.getChildAt(i)?.let { disableNode(it) }
                        }
                    }
                }
                disableNode(view)
            }

            listOf(
                "com.android.systemui.statusbar.notification.row.NotificationMenuRow",
                "com.oplus.systemui.statusbar.notification.customcard.OplusCustomMenuRow",
            ).forEach { menuFqcn ->
                val menuCls = Reflect.findClassIfExists(menuFqcn, loader) ?: return@forEach
                val shouldShowField = findFieldInHierarchy(menuCls, "mShouldShowMenu")
                val getMenuViewMethod = runCatching {
                    menuCls.getDeclaredMethod("getMenuView").apply { isAccessible = true }
                }.getOrNull()

                menuCls.declaredMethods.filter {
                    (it.name == "shouldShowMenu" || it.name == "isMenuVisible") && it.parameterCount == 0
                }.forEach { m ->
                    ModuleRuntime.hookFast("panels:cos17-menu-hide-flag:${menuCls.simpleName}:${m.name}", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) false else chain.proceed()
                    })
                }

                menuCls.declaredMethods.firstOrNull {
                    it.name == "setMenuAlpha" && it.parameterCount == 1
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-menu-alpha-zero:${menuCls.simpleName}", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.getArg(0) != 0f) chain.proceed(ZERO_FLOAT_ONE_ARG) else chain.proceed()
                    })
                }

                menuCls.declaredMethods.filter {
                    it.name == "createMenu" || it.name == "populateMenuViews" || it.name == "createMenuViews"
                }.forEach { m ->
                    ModuleRuntime.hookFast("panels:cos17-menu-invisible:${menuCls.simpleName}:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject
                        if (self != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching { shouldShowField?.setBoolean(self, false) }
                        }
                        val res = chain.proceed()
                        if (self != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching {
                                shouldShowField?.setBoolean(self, false)
                                (getMenuViewMethod?.invoke(self) as? View)?.let { silenceMenuView(it) }
                            }
                        }
                        res
                    })
                }

                menuCls.declaredMethods.filter {
                    it.name == "onClick" || it.name == "onSnapOpen"
                }.forEach { m ->
                    ModuleRuntime.hookFast("panels:cos17-menu-noop:${menuCls.simpleName}:${m.name}", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) null else chain.proceed()
                    })
                }

                menuCls.declaredMethods.filter {
                    it.name == "onParentTranslationUpdate" || it.name == "onTouchMove"
                }.forEach { deoptimizeSafe(it) }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.NotificationMenuRowExtImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "setMenuChildrenTranslation" || it.name == "onDismissRow"
            }?.forEach { m ->
                ModuleRuntime.hookFast("panels:cos17-menu-ext-noop:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) null else chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.swipe.OplusSwipeHelperExImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "startMenuDismissAnimation"
            }?.forEach { deoptimizeSafe(it) }

            // Harden expanded group child hit-testing so inter-card 2dp gaps, clipTopAmount/topOverlap strips,
            // bottom container padding, and mid-reflow animations NEVER fall through to summaryRow (this)!
            val rowIsSummaryHitField = findFieldInHierarchy(rowClass, "mIsSummaryWithChildren")
            val rowChildrenExpHitField = findFieldInHierarchy(rowClass, "mChildrenExpanded")
            val rowChildrenContainerHitField = findFieldInHierarchy(rowClass, "mChildrenContainer")
            val rowNotifParentHitField = findFieldInHierarchy(rowClass, "mNotificationParent")
            val rowActualHeightHitMethod = cachedPublicMethod(rowClass, "getActualHeight", 0)
            val rowGetVsHitMethod = cachedPublicMethod(rowClass, "getViewState", 0)
            val rowClipTopHitMethod = cachedPublicMethod(rowClass, "getClipTopAmount", 0)
            val rowClipBottomHitMethod = cachedPublicMethod(rowClass, "getClipBottomAmount", 0)
            rowClass.declaredMethods.firstOrNull {
                it.name == "getViewAtPosition" && it.parameterCount == 1 &&
                    it.parameterTypes[0] == Float::class.javaPrimitiveType
            }?.let { hitMethod ->
                var cachedNccAttachedField: Field? = null
                var cachedVsYHitField: Field? = null
                var cachedVsHHitField: Field? = null
                ModuleRuntime.hookFast("panels:cos17-expanded-group-hit-test", hitMethod, XposedInterface.Hooker { chain ->
                    val row = chain.thisObject as? View ?: return@Hooker chain.proceed()
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) {
                        return@Hooker chain.proceed()
                    }
                    val isSummary = runCatching { rowIsSummaryHitField?.getBoolean(row) == true }.getOrDefault(false)
                    val isExpanded = isSummary && runCatching { rowChildrenExpHitField?.getBoolean(row) == true }.getOrDefault(false)
                    if (!isExpanded) {
                        return@Hooker chain.proceed()
                    }
                    // Let stock ExpandableNotificationRow / NotificationChildrenContainer resolve direct child hits first!
                    val stockHit = chain.proceed() as? View
                    if (stockHit != null && stockHit !== row && rowClass.isInstance(stockHit) &&
                        !isGroupChildRemovedOrDismissedFlag(stockHit)
                    ) {
                        return@Hooker stockHit
                    }
                    val y = (chain.getArg(0) as? Number)?.toFloat() ?: return@Hooker (stockHit ?: row)
                    val container = runCatching { rowChildrenContainerHitField?.get(row) as? ViewGroup }.getOrNull()
                        ?: return@Hooker (stockHit ?: row)
                    if (container.visibility != View.VISIBLE) {
                        return@Hooker (stockHit ?: row)
                    }
                    val attachedField = cachedNccAttachedField
                        ?: findFieldInHierarchy(container.javaClass, "mAttachedChildren")?.also { cachedNccAttachedField = it }
                    val attached = runCatching { attachedField?.get(container) as? List<*> }.getOrNull()
                        ?: return@Hooker (stockHit ?: row)
                    val localY = y - (container.top + container.translationY)
                    val colW = (container.width.takeIf { it > 0 } ?: row.width.takeIf { it > 0 } ?: dp(container, 328f)).toFloat()
                    var minChildTop = Float.MAX_VALUE
                    var directHit: View? = null
                    var targetSlotHit: View? = null
                    var nearestChild: View? = null
                    var nearestDist = Float.MAX_VALUE
                    for (idx in attached.indices) {
                        val ch = attached[idx] as? View ?: continue
                        if (!rowClass.isInstance(ch) || ch.visibility != View.VISIBLE) continue
                        if (isGroupChildRemovedOrDismissedFlag(ch)) continue
                        if (kotlin.math.abs(ch.translationX) >= colW * 0.85f) continue
                        // CRITICAL: Use getActualHeight() (contracted 84dp card height), NEVER .coerceAtLeast(ch.height)
                        // because ch.height on ExpandableNotificationRow is maxContentHeight (~220dp BigText), which
                        // made Child #1's hitbox swallow Child #2 below it!
                        val rawActualH = (runCatching { rowActualHeightHitMethod?.invoke(ch) as? Number }.getOrNull())?.toInt() ?: 0
                        val vs = runCatching { rowGetVsHitMethod?.invoke(ch) }.getOrNull()
                        val vsH = if (vs != null) {
                            (cachedVsHHitField ?: findFieldInHierarchy(vs.javaClass, "height")?.also { cachedVsHHitField = it })
                                ?.let { runCatching { it.getInt(vs) }.getOrNull() } ?: 0
                        } else 0
                        val actualH = when {
                            rawActualH > 0 -> rawActualH
                            vsH > 0 -> vsH
                            else -> ch.height
                        }
                        if (actualH <= 0) continue
                        val clipTop = ((runCatching { rowClipTopHitMethod?.invoke(ch) as? Number }.getOrNull())?.toInt() ?: 0).coerceAtLeast(0)
                        val clipBottom = ((runCatching { rowClipBottomHitMethod?.invoke(ch) as? Number }.getOrNull())?.toInt() ?: 0).coerceAtLeast(0)
                        val liveTop = ch.top + ch.translationY + clipTop
                        val liveBottom = (ch.top + ch.translationY + actualH - clipBottom).coerceAtLeast(liveTop + 1f)
                        if (liveTop < minChildTop) minChildTop = liveTop
                        if (localY in liveTop..liveBottom) {
                            directHit = ch
                            break
                        }
                        val dist = when {
                            localY < liveTop -> liveTop - localY
                            localY > liveBottom -> localY - liveBottom
                            else -> 0f
                        }
                        if (dist < nearestDist) {
                            nearestDist = dist
                            nearestChild = ch
                        }
                        if (targetSlotHit == null && vs != null) {
                            val vsY = (cachedVsYHitField ?: findFieldInHierarchy(vs.javaClass, "mYTranslation")?.also { cachedVsYHitField = it })
                                ?.let { runCatching { it.getFloat(vs) }.getOrNull() }
                            val slotH = if (vsH > 0) vsH else actualH
                            if (vsY != null && slotH > 0 && localY in vsY..(vsY + slotH)) {
                                targetSlotHit = ch
                            }
                        }
                    }
                    // Preserve the entire group summary header bar (above first child's top - 4dp) for summary taps & collapse chevron.
                    val headerCutoff = if (minChildTop < Float.MAX_VALUE * 0.5f) {
                        (minChildTop - dp(container, 4f)).coerceAtLeast(dp(container, 44f).toFloat())
                    } else {
                        dp(container, 56f).toFloat()
                    }
                    if (localY < headerCutoff) {
                        return@Hooker (stockHit ?: row)
                    }
                    directHit ?: targetSlotHit ?: nearestChild ?: stockHit ?: row
                })
            }

            // Unlock bidirectional (left & right) magnetic swipe dismissal & pin expanded-group child targets across ACTION_MOVE
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController\$10",
                loader
            )?.let { cbCls ->
                val outerCtrlField = runCatching { cbCls.getDeclaredField("this\$0").apply { isAccessible = true } }.getOrNull()
                var cachedCtrlSwipeHelperField: Field? = null
                var cachedMenuExposedViewField: Field? = null
                var pinnedChildDownTime = -1L
                var pinnedChildRef: WeakReference<View>? = null

                val canDismissMethod = runCatching {
                    cbCls.getDeclaredMethod("canChildBeDismissed", View::class.java).apply { isAccessible = true }
                }.getOrNull()
                cbCls.declaredMethods.firstOrNull {
                    it.name == "canChildBeDismissedInDirection" && it.parameterCount == 2
                }?.let { dirMethod ->
                    ModuleRuntime.hookFast("panels:cos17-swipe-both-directions", dirMethod, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && canDismissMethod != null && chain.thisObject != null) {
                            canDismissMethod.invoke(chain.thisObject, chain.getArg(0))
                        } else {
                            chain.proceed()
                        }
                    })
                }

                cbCls.declaredMethods.firstOrNull {
                    it.name == "getChildAtPosition" && it.parameterCount == 1
                }?.let { childAtPosMethod ->
                    ModuleRuntime.hookFast("panels:cos17-swipe-pin-group-child", childAtPosMethod, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) {
                            return@Hooker chain.proceed()
                        }
                        val cb = chain.thisObject
                        val ev = chain.getArg(0) as? MotionEvent
                        // Clear stale mMenuExposedView before stock line 230 promotes childAtPosition -> notificationParent
                        if (cb != null && outerCtrlField != null) {
                            runCatching {
                                val ctrl = outerCtrlField.get(cb)
                                if (ctrl != null) {
                                    val shField = cachedCtrlSwipeHelperField
                                        ?: findFieldInHierarchy(ctrl.javaClass, "mSwipeHelper")?.also { cachedCtrlSwipeHelperField = it }
                                    val sh = shField?.get(ctrl)
                                    if (sh != null) {
                                        val expField = cachedMenuExposedViewField
                                            ?: findFieldInHierarchy(sh.javaClass, "mMenuExposedView")?.also { cachedMenuExposedViewField = it }
                                        val exposed = expField?.get(sh) as? View
                                        if (exposed != null && rowClass.isInstance(exposed) &&
                                            rowChildrenExpHitField?.getBoolean(exposed) == true
                                        ) {
                                            expField.set(sh, null)
                                        }
                                    }
                                }
                            }
                        }
                        val resolved = chain.proceed() as? View
                        if (ev == null) return@Hooker resolved
                        val action = ev.actionMasked
                        if (action == MotionEvent.ACTION_DOWN) {
                            val parent = if (resolved != null && rowClass.isInstance(resolved)) {
                                runCatching { rowNotifParentHitField?.get(resolved) as? View }.getOrNull()
                            } else null
                            val parentExpanded = parent != null &&
                                runCatching { rowChildrenExpHitField?.getBoolean(parent) == true }.getOrDefault(false)
                            if (resolved != null && parentExpanded && !isGroupChildRemovedOrDismissedFlag(resolved)) {
                                pinnedChildDownTime = ev.downTime
                                pinnedChildRef = WeakReference(resolved)
                            } else {
                                pinnedChildDownTime = -1L
                                pinnedChildRef = null
                            }
                            return@Hooker resolved
                        }
                        if (ev.downTime == pinnedChildDownTime) {
                            val pinned = pinnedChildRef?.get()
                            if (action == MotionEvent.ACTION_CANCEL) {
                                pinnedChildDownTime = -1L
                                pinnedChildRef = null
                            }
                            if (pinned != null && pinned.isAttachedToWindow && !isGroupChildRemovedOrDismissedFlag(pinned)) {
                                val pinnedParent = runCatching { rowNotifParentHitField?.get(pinned) as? View }.getOrNull()
                                val parentStillExpanded = pinnedParent != null &&
                                    runCatching { rowChildrenExpHitField?.getBoolean(pinnedParent) == true }.getOrDefault(false)
                                // If mid-gesture ACTION_MOVE arced vertically onto summaryRow (pinnedParent) or seam gap, keep pinned child!
                                if (parentStillExpanded && (resolved === pinnedParent || resolved == null)) {
                                    return@Hooker pinned
                                }
                            }
                        }
                        resolved
                    })
                }

                cbCls.declaredMethods.firstOrNull {
                    it.name == "getSwipeTarget" && it.parameterCount == 1
                }?.let { swipeTargetMethod ->
                    ModuleRuntime.hookFast("panels:cos17-swipe-target-guard", swipeTargetMethod, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) {
                            return@Hooker chain.proceed()
                        }
                        val rowArg = chain.getArg(0) as? View ?: return@Hooker chain.proceed()
                        val parent = if (rowClass.isInstance(rowArg)) {
                            runCatching { rowNotifParentHitField?.get(rowArg) as? View }.getOrNull()
                        } else null
                        if (parent != null && runCatching { rowChildrenExpHitField?.getBoolean(parent) == true }.getOrDefault(false)) {
                            val container = runCatching { rowChildrenContainerHitField?.get(parent) as? View }.getOrNull()
                            if (countNonDismissedGroupChildren(container) >= 2) {
                                return@Hooker rowArg
                            }
                        }
                        chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper",
                loader
            )?.let { notifSwipeClass ->
                val dismissMethod = notifSwipeClass.declaredMethods.firstOrNull {
                    it.name == "dismiss" && it.parameterCount == 2
                }?.apply { isAccessible = true }
                val snapClosedMethod = notifSwipeClass.declaredMethods.firstOrNull {
                    it.name == "snapClosed" && it.parameterCount == 2
                }?.apply { isAccessible = true }
                val isDismissMethod = swipeHelperClass?.declaredMethods?.firstOrNull {
                    it.name == "isDismissGesture" && it.parameterCount == 1
                }?.apply { isAccessible = true }

                notifSwipeClass.declaredMethods.firstOrNull {
                    it.name == "handleMenuRowSwipe" && it.parameterCount == 4
                }?.let { menuSwipeMethod ->
                    ModuleRuntime.hookFast("panels:cos17-magnetic-menu-swipe-fallback", menuSwipeMethod, XposedInterface.Hooker { chain ->
                        val helper = chain.thisObject
                        val ev = chain.getArg(0) as? MotionEvent
                        val view = chain.getArg(1) as? View
                        val vel = (chain.getArg(2) as? Number)?.toFloat() ?: 0f
                        val menuPlugin = chain.getArg(3)
                        if (helper != null && ev != null && view != null &&
                            AospPanelsBridge.isNotificationCardsEnabled() &&
                            rowClass.isInstance(view)
                        ) {
                            val shouldDismiss = (runCatching { isDismissMethod?.invoke(helper, ev) as? Boolean }.getOrNull()) == true
                            if (shouldDismiss) {
                                dismissMethod?.invoke(helper, view, vel)
                                menuPlugin?.let { cachedPublicMethod(it.javaClass, "onDismiss", 0)?.invoke(it) }
                            } else {
                                snapClosedMethod?.invoke(helper, view, vel)
                                menuPlugin?.let { cachedPublicMethod(it.javaClass, "onSnapClosed", 0)?.invoke(it) }
                            }
                            return@Hooker null
                        }
                        chain.proceed()
                    })
                }
            }
        }.onFailure {
            HookLog.w(TAG, "Android 17 magnetic swipe hook skipped", it)
        }
    }

    private val RELATIVE_EN_REGEX = Regex(
        """^\s*(\d+)\s*(?:m|min|mins|minute|minutes|h|hr|hrs|hour|hours|d|day|days)(?:\.)?\s*ago\s*$""",
        RegexOption.IGNORE_CASE,
    )
    private val RELATIVE_EN_UNIT_REGEX = Regex(
        """^\s*(\d+)\s*([mhd])""",
        RegexOption.IGNORE_CASE,
    )
    private val RELATIVE_ZH_REGEX = Regex(
        """^\s*(\d+)\s*(分钟|小时|天)前\s*$"""
    )

    private fun formatCompactFromDiffMs(diffMs: Long, isZh: Boolean): String? {
        if (diffMs < -60_000L || diffMs >= 7L * 86_400_000L) return null
        return when {
            diffMs < 60_000L -> if (isZh) "刚刚" else "now"
            diffMs < 3_600_000L -> {
                val m = (diffMs / 60_000L).coerceAtLeast(1L)
                if (isZh) "${m}分钟" else "${m}m"
            }
            diffMs < 86_400_000L -> {
                val h = (diffMs / 3_600_000L).coerceAtLeast(1L)
                if (isZh) "${h}小时" else "${h}h"
            }
            else -> {
                val d = (diffMs / 86_400_000L).coerceAtLeast(1L)
                if (isZh) "${d}天" else "${d}d"
            }
        }
    }

    private fun formatCompactNotificationTime(timeTv: TextView): String? {
        val lang = timeTv.resources.configuration.locales.let {
            if (!it.isEmpty) it[0].language else "en"
        }
        val isZh = lang.startsWith("zh", ignoreCase = true)

        recordedDateTimeMillis[timeTv]?.takeIf { it > 0L }?.let { recordedMs ->
            formatCompactFromDiffMs(System.currentTimeMillis() - recordedMs, isZh)?.let { return it }
        }

        if (!dateTimeFieldResolved) {
            synchronized(this) {
                if (!dateTimeFieldResolved) {
                    dateTimeMillisField = runCatching {
                        Class.forName("android.widget.DateTimeView")
                            .getDeclaredField("mTimeMillis")
                            .apply { isAccessible = true }
                    }.getOrNull()
                    dateTimeFieldResolved = true
                }
            }
        }
        dateTimeMillisField?.let { field ->
            if (field.declaringClass.isInstance(timeTv)) {
                val timeMs = runCatching { field.getLong(timeTv) }.getOrDefault(0L)
                if (timeMs > 0L) {
                    formatCompactFromDiffMs(System.currentTimeMillis() - timeMs, isZh)?.let { return it }
                }
            }
        }

        // Fallback parser for pre-formatted strings ("Just now", "3 minutes ago", "42 mins ago", "3 分钟前")
        val raw = timeTv.text?.toString()?.trim().orEmpty()
        if (raw.isEmpty()) return null
        if (raw.equals("just now", ignoreCase = true) || raw.equals("now", ignoreCase = true)) {
            return if (isZh) "刚刚" else "now"
        }
        if (raw == "刚刚") return "刚刚"
        if (RELATIVE_EN_REGEX.matches(raw)) {
            val unitMatch = RELATIVE_EN_UNIT_REGEX.find(raw) ?: return null
            val num = unitMatch.groupValues[1]
            val unit = unitMatch.groupValues[2].lowercase()
            return "$num$unit"
        }
        RELATIVE_ZH_REGEX.matchEntire(raw)?.let { m ->
            return "${m.groupValues[1]}${m.groupValues[2]}"
        }
        return null
    }

    private fun applyCompactTimeIfPossible(timeTv: TextView) {
        if (updatingCompactTime.get() == true) return
        val compact = formatCompactNotificationTime(timeTv) ?: return
        if (timeTv.text?.toString() != compact) {
            updatingCompactTime.set(true)
            try {
                timeTv.text = compact
            } finally {
                updatingCompactTime.remove()
            }
        }
    }

    /**
     * Prevents ColorOS `OplusActivatableNotificationViewExImpl.shouldUseSmoothClip` and
     * `OplusExpandableOutlineViewExImpl.shouldClipBackgroundView` from shaving `NotificationCards`
     * `4dp` inner joined corners (such as FGS `LinkCube` -> `Xposed module`) back to `28dp` (`64px`),
     * while preserving vertical scroll/shelf clipping whenever `clipTopAmount > 0 || clipBottomAmount > 0`.
     */
    private fun installOutlineSmoothClipSuppression(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl",
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.let { cls ->
                    cls.declaredMethods.firstOrNull {
                        it.name == "shouldUseSmoothClip" && it.parameterCount == 0
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-no-smooth-clip:${cls.simpleName}", method, XposedInterface.Hooker { chain ->
                            if (AospPanelsBridge.isNotificationCardsEnabled()) false else chain.proceed()
                        })
                    }

                    // NotificationCards.lambda$installNativeClip$10 already owns syncClipCanvasToBgView
                    // with animated Card.radii; do NOT clobber radii to 0f here.
                }
            }

            val expandableViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableView",
                loader
            )
            val expClipTopMethod = expandableViewClass?.let { cachedPublicMethod(it, "getClipTopAmount", 0) }
            val expClipBottomMethod = expandableViewClass?.let { cachedPublicMethod(it, "getClipBottomAmount", 0) }
            val shelfClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.NotificationShelf",
                loader
            )

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl",
                loader
            )?.let { outlineExClass ->
                val outlineGetViewMethod = cachedPublicMethod(outlineExClass, "getView", 0)

                outlineExClass.declaredMethods.firstOrNull {
                    it.name == "getRoundedRectPath" && it.parameterCount == 7
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-std-roundrect-path", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        if (chain.getArg(6) == false) return@Hooker chain.proceed()
                        val modified = chain.args.toTypedArray()
                        modified[6] = false
                        chain.proceed(modified)
                    })
                }

                outlineExClass.declaredMethods.firstOrNull {
                    it.name == "shouldClipBackgroundView" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-unclipped-bg-shave", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val bgView = chain.getArg(0) as? View
                        val host = (bgView?.parent as? View)
                            ?: (chain.thisObject?.let { runCatching { outlineGetViewMethod?.invoke(it) as? View }.getOrNull() })
                        if (host != null) {
                            if (shelfClass?.isInstance(host) == true || cachedSimpleName(host.javaClass) == "NotificationShelf") {
                                return@Hooker false
                            }
                            if (expandableViewClass?.isInstance(host) == true) {
                                val clipTop = (runCatching { expClipTopMethod?.invoke(host) as? Number }.getOrNull())?.toInt() ?: 0
                                if (clipTop <= 0) {
                                    val clipBottom = (runCatching { expClipBottomMethod?.invoke(host) as? Number }.getOrNull())?.toInt() ?: 0
                                    if (clipBottom <= 0) {
                                        return@Hooker false
                                    }
                                }
                            }
                        }
                        chain.proceed()
                    })
                }
            }
            // Block ColorOS childResetRoundness from forcing 1.0f (64px) roundness onto expanded group children
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.NotificationChildrenContainerExtImp",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "childResetRoundness" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-no-child-reset-roundness", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) null else chain.proceed()
                })
            }

            // Override ExpandableOutlineView.getRoundedRectPath(l, t, r, b, topR, botR, path) so mAlwaysRoundBothCorners (64px)
            // never shaves NotificationCards' 4dp (16px) joined inner corners on Shade or Lockscreen!
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableOutlineView",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "getRoundedRectPath" && it.parameterCount == 7
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-owned-outline-radii", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    val view = chain.thisObject as? View
                    if (view != null) {
                        if (hunStyledRows[view] == true) {
                            val hunR = dp(view, 24f).toFloat()
                            if (chain.getArg(4) == hunR && chain.getArg(5) == hunR) {
                                return@Hooker chain.proceed()
                            }
                            val modified = chain.args.toTypedArray()
                            modified[4] = hunR
                            modified[5] = hunR
                            return@Hooker chain.proceed(modified)
                        }
                        val owned = AospPanelsBridge.getOwnedCardRadii(view)
                        if (owned != null) {
                            if (chain.getArg(4) == owned.first && chain.getArg(5) == owned.second) {
                                return@Hooker chain.proceed()
                            }
                            val modified = chain.args.toTypedArray()
                            modified[4] = owned.first
                            modified[5] = owned.second
                            return@Hooker chain.proceed(modified)
                        }
                    }
                    chain.proceed()
                })
            }

            HookLog.i(TAG, "Installed ColorOS 17 outline smooth-clip suppression hooks")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 outline smooth-clip suppression hook skipped", it)
        }
    }

    /**
     * Eliminates `+52px` horizontal text drift (`translationX`) during single-card expand/collapse
     * transitions on Shade & Lockscreen caused by ColorOS `OplusNotificationHeaderViewWrapperExImp`
     * registering `TextView` / `NotificationTopLineView` / `NotificationHeaderView` for full 2D `TRANSFORM_X | TRANSFORM_Y`.
     */
    private fun installSingleCardTransformFix(loader: ClassLoader) {
        runCatching {
            val tsClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.TransformState",
                loader
            ) ?: return
            val transformedViewField = findFieldInHierarchy(tsClass, "mTransformedView")

            fun isVerticalOnlyTextTarget(view: View?): Boolean {
                if (view == null) return false
                if (view is TextView) return true
                val simple = cachedSimpleName(view.javaClass)
                return simple.contains("TopLine") || simple.contains("HeaderView")
            }

            tsClass.declaredMethods.filter {
                (it.name == "transformViewTo" || it.name == "transformViewFrom") && it.parameterCount == 4
            }.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-transform-no-xdrift:${method.name}", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    val self = chain.thisObject
                    val targetView = runCatching {
                        if (self != null) transformedViewField?.get(self) as? View else null
                    }.getOrNull()
                    if (isVerticalOnlyTextTarget(targetView)) {
                        val flags = (chain.getArg(1) as? Number)?.toInt() ?: 0
                        val res = if ((flags and 0x1) != 0) {
                            val modified = chain.args.toTypedArray()
                            modified[1] = flags and 0x1.inv()
                            chain.proceed(modified)
                        } else {
                            chain.proceed()
                        }
                        if (targetView != null && targetView.translationX != 0f) {
                            targetView.translationX = 0f
                        }
                        return@Hooker res
                    }
                    chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed ColorOS 17 single-card vertical-only transform fix")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 single-card transform fix skipped", it)
        }
    }

    private fun installExpandPillAndSectionHeaderFix(loader: ClassLoader) {
        runCatching {
            val mediumTf = Typeface.create("sans-serif-medium", Typeface.NORMAL)

            // 1. Android 17 M3 SectionHeaderView ("Silent" / "Alerting") aligned to 32dp card icon column
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.SectionHeaderViewExImpl",
                loader
            )?.let { headerExClass ->
                val labelField = runCatching { headerExClass.getDeclaredField("labelView").apply { isAccessible = true } }.getOrNull()
                val clearBtnField = runCatching { headerExClass.getDeclaredField("clearButton").apply { isAccessible = true } }.getOrNull()
                val ctxField = runCatching { headerExClass.getDeclaredField("context").apply { isAccessible = true } }.getOrNull()

                fun applySectionHeaderStyle(self: Any?) {
                    if (self == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                    runCatching {
                        val label = (labelField?.get(self) as? WeakReference<*>)?.get() as? TextView ?: return@runCatching
                        val clearBtn = (clearBtnField?.get(self) as? WeakReference<*>)?.get() as? ImageView
                        val ctx = (ctxField?.get(self) as? Context) ?: label.context
                        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                            Configuration.UI_MODE_NIGHT_YES
                        val fg = ctx.getColor(
                            if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_800
                        )
                        if (label.currentTextColor != fg) label.setTextColor(fg)
                        if (label.typeface !== mediumTf) label.typeface = mediumTf
                        if (label.shadowRadius != 0f) label.setShadowLayer(0f, 0f, 0f, 0)
                        val dm = label.resources.displayMetrics
                        val targetTextPx = 14f * dm.scaledDensity
                        if (kotlin.math.abs(label.textSize - targetTextPx) > 0.5f) {
                            label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
                        }

                        val contents = label.parent as? ViewGroup
                        if (contents != null) {
                            val d = dm.density
                            val existingMarginStart = (contents.layoutParams as? ViewGroup.MarginLayoutParams)?.marginStart ?: 0
                            val targetStart = ((24f * d).toInt() - existingMarginStart).coerceAtLeast((12f * d).toInt())
                            val targetEnd = ((20f * d).toInt() - existingMarginStart).coerceAtLeast((10f * d).toInt())
                            val padTop = (6f * d).toInt()
                            val padBottom = padTop
                            if (contents.paddingStart != targetStart || contents.paddingEnd != targetEnd ||
                                contents.paddingTop != padTop || contents.paddingBottom != padBottom
                            ) {
                                contents.setPaddingRelative(targetStart, padTop, targetEnd, padBottom)
                            }
                            if (label.paddingStart != 0 || label.paddingEnd != 0 || label.paddingTop != 0 || label.paddingBottom != 0) {
                                label.setPaddingRelative(0, 0, 0, 0)
                            }
                        }
                        if (clearBtn != null) {
                            if (clearBtn.background != null) clearBtn.background = null
                            if (clearBtn.imageTintList?.defaultColor != fg) {
                                clearBtn.drawable?.mutate()?.setTint(fg)
                                clearBtn.imageTintList = ColorStateList.valueOf(fg)
                            }
                        }

                        val hdr = contents?.parent as? View
                        if (hdr != null && !AospPanelsBridge.isRowOnKeyguard(hdr)) {
                            if (keyguardHiddenHeaders[hdr] == true) {
                                keyguardHiddenHeaders[hdr] = false
                                if (hdr.alpha < 1f) hdr.alpha = 1f
                            }
                            if (contents.visibility == View.INVISIBLE) contents.visibility = View.VISIBLE
                            if (contents.alpha < 1f) contents.alpha = 1f
                        }
                    }
                }

                headerExClass.declaredMethods.filter {
                    it.name == "updateSectionHeaderColor" || it.name == "bindContents"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-section-header:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        applySectionHeaderStyle(chain.thisObject)
                        res
                    })
                }
            }

            // Hide SectionHeaderView ("Silent" + "X") completely on Lockscreen & restore visibility immediately on Unlocked Shade
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.SectionHeaderView",
                loader
            )?.let { sectionHeaderClass ->
                val contentsField = runCatching {
                    sectionHeaderClass.getDeclaredField("mContents").apply { isAccessible = true }
                }.getOrNull()

                fun isHiddenOnKeyguard(hdr: View): Boolean =
                    AospPanelsBridge.isNotificationCardsEnabled() &&
                        (keyguardHiddenHeaders[hdr] == true || (AospPanelsBridge.isRowOnKeyguard(hdr) && hdr.alpha < 0.1f))

                // Collapse SectionHeaderView's intrinsic/actual height to 0 on Lockscreen when hidden so
                // StackScrollAlgorithm does not reserve a 54dp (216px) invisible gap between Alerting and Silent cards.
                listOf("getIntrinsicHeight", "getCollapsedHeight", "getMaxContentHeight").forEach { mName ->
                    generateSequence<Class<*>>(sectionHeaderClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredMethod(mName) }.getOrNull() }
                        .firstOrNull()?.let { method ->
                            ModuleRuntime.hookFast("panels:cos17-section-hdr-kg-zero-$mName", method, XposedInterface.Hooker { chain ->
                                val hdr = chain.thisObject as? View
                                if (hdr != null &&
                                    sectionHeaderClass.isInstance(hdr) &&
                                    AospPanelsBridge.isNotificationCardsEnabled() &&
                                    AospPanelsBridge.isRowOnKeyguard(hdr) &&
                                    (keyguardHiddenHeaders[hdr] == true || latestLsAnimatingToCollapse || (!latestLsAnimatingToExpand && !latestLsCenterActive))
                                ) {
                                    return@Hooker 0
                                }
                                chain.proceed()
                            })
                        }
                }

                fun restoreUnlockedSectionHeaderIfNeeded(hdr: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    if (AospPanelsBridge.isRowOnKeyguard(hdr)) return
                    val contents = runCatching { contentsField?.get(hdr) as? View }.getOrNull()
                    if (keyguardHiddenHeaders[hdr] == true) {
                        keyguardHiddenHeaders[hdr] = false
                        if (contents?.visibility == View.INVISIBLE) contents.visibility = View.VISIBLE
                        contents?.alpha = 1f
                        if (hdr.alpha < 1f) hdr.alpha = 1f
                    } else if (hdr.visibility == View.VISIBLE && hdr.alpha > 0.05f) {
                        if (contents?.visibility == View.INVISIBLE) contents.visibility = View.VISIBLE
                        if ((contents?.alpha ?: 1f) < 1f) contents?.alpha = 1f
                    }
                }

                sectionHeaderClass.declaredMethods.firstOrNull {
                    it.name == "setAlpha" && it.parameterCount == 1 && it.parameterTypes[0] == Float::class.javaPrimitiveType
                }?.let { method ->
                    val zeroFArg = arrayOf<Any?>(0f)
                    ModuleRuntime.hookFast("panels:cos17-section-hdr-alpha", method, XposedInterface.Hooker { chain ->
                        val hdr = chain.thisObject as? View ?: return@Hooker chain.proceed()
                        val reqAlpha = (chain.getArg(0) as? Number)?.toFloat() ?: 1f
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val onKg = AospPanelsBridge.isRowOnKeyguard(hdr)
                        if (!onKg && keyguardHiddenHeaders[hdr] == true) {
                            keyguardHiddenHeaders[hdr] = false
                        }
                        val hide = onKg && (keyguardHiddenHeaders[hdr] == true || reqAlpha <= 0.05f)
                        val contents = runCatching { contentsField?.get(hdr) as? View }.getOrNull()
                        if (hide) {
                            if (contents != null) {
                                if (contents.visibility != View.INVISIBLE) contents.visibility = View.INVISIBLE
                                if (contents.alpha != 0f) contents.alpha = 0f
                            }
                            return@Hooker if (reqAlpha == 0f) chain.proceed() else chain.proceed(zeroFArg)
                        } else {
                            if (contents != null) {
                                if (contents.visibility == View.INVISIBLE) contents.visibility = View.VISIBLE
                                if (contents.alpha != 1f) contents.alpha = 1f
                            }
                        }
                        chain.proceed()
                    })
                }

                generateSequence<Class<*>>(sectionHeaderClass) { it.superclass }
                    .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                    .mapNotNull { c ->
                        runCatching {
                            c.getDeclaredMethod(
                                "onLayout",
                                Boolean::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                            )
                        }.getOrNull()
                    }
                    .firstOrNull()?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-section-hdr-unlock-restore", method, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val hdr = chain.thisObject as? View
                            if (hdr != null && sectionHeaderClass.isInstance(hdr)) {
                                restoreUnlockedSectionHeaderIfNeeded(hdr)
                            }
                            res
                        })
                    }

                generateSequence<Class<*>>(sectionHeaderClass) { it.superclass }
                    .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                    .mapNotNull { c -> runCatching { c.getDeclaredMethod("dispatchTouchEvent", MotionEvent::class.java) }.getOrNull() }
                    .firstOrNull()?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-section-hdr-touch-guard", method, XposedInterface.Hooker { chain ->
                            val hdr = chain.thisObject as? View
                            if (hdr != null && sectionHeaderClass.isInstance(hdr) && isHiddenOnKeyguard(hdr)) {
                                return@Hooker false
                            }
                            chain.proceed()
                        })
                    }
            }

            // Compact Android 17 relative timestamps (`now`, `1m`, `13m`, `3h`, `2d`) on DateTimeView
            Reflect.findClassIfExists(
                "android.widget.DateTimeView",
                loader
            )?.let { dtClass ->
                val timeResId = Resources.getSystem().getIdentifier("time", "id", "android")

                dtClass.declaredMethods.firstOrNull {
                    it.name == "setTime" && it.parameterCount == 1 && it.parameterTypes[0] == Long::class.javaPrimitiveType
                }?.let { setTimeMethod ->
                    ModuleRuntime.hookFast("panels:cos17-datetime-record", setTimeMethod, XposedInterface.Hooker { chain ->
                        val tv = chain.thisObject as? TextView
                        val ms = (chain.getArg(0) as? Number)?.toLong() ?: 0L
                        if (tv != null && ms > 0L) {
                            recordedDateTimeMillis[tv] = ms
                        }
                        val res = chain.proceed()
                        if (tv != null && (timeResId == 0 || tv.id == timeResId) && AospPanelsBridge.isNotificationCardsEnabled()) {
                            applyCompactTimeIfPossible(tv)
                        }
                        res
                    })
                }

                val updateTimeMillisField = runCatching {
                    dtClass.getDeclaredField("mUpdateTimeMillis").apply { isAccessible = true }
                }.getOrNull()

                dtClass.declaredMethods.firstOrNull {
                    it.name == "update" && it.parameterCount == 0
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-compact-datetime", method, XposedInterface.Hooker { chain ->
                        val tv = chain.thisObject as? TextView
                        if (tv != null && (timeResId == 0 || tv.id == timeResId) && AospPanelsBridge.isNotificationCardsEnabled()) {
                            val compact = formatCompactNotificationTime(tv)
                            if (compact != null) {
                                // Advance next minute tick without triggering stock "14 minutes ago" layout jitter
                                runCatching {
                                    val nextTick = ((System.currentTimeMillis() / 60_000L) + 1L) * 60_000L
                                    updateTimeMillisField?.setLong(tv, nextTick)
                                }
                                if (tv.text?.toString() != compact) {
                                    updatingCompactTime.set(true)
                                    try {
                                        tv.text = compact
                                    } finally {
                                        updatingCompactTime.remove()
                                    }
                                }
                                return@Hooker null
                            }
                        }
                        val res = chain.proceed()
                        if (tv != null && (timeResId == 0 || tv.id == timeResId) && AospPanelsBridge.isNotificationCardsEnabled()) {
                            applyCompactTimeIfPossible(tv)
                        }
                        res
                    })
                }
            }

            // 2. Android 17 M3 inline timestamp (`Title • 4m`) across BOTH NotificationTopLineView AND ConversationLayout/NotificationHeaderView
            fun bindDividerStyleAndWatcher(dividerTv: TextView, timeTv: TextView, hostGroup: ViewGroup) {
                if (dividerTv.text?.toString() != "•") {
                    dividerTv.text = "•"
                }
                val pad4 = dp(hostGroup, 4f)
                (dividerTv.layoutParams as? ViewGroup.MarginLayoutParams)?.let { dlp ->
                    if (dlp.leftMargin != pad4 || dlp.rightMargin != pad4) {
                        dlp.leftMargin = pad4
                        dlp.rightMargin = pad4
                        dlp.marginStart = pad4
                        dlp.marginEnd = pad4
                        dividerTv.layoutParams = dlp
                    }
                }
                if (dividerTv.includeFontPadding != timeTv.includeFontPadding) {
                    dividerTv.includeFontPadding = timeTv.includeFontPadding
                }
                dividerTv.setPaddingRelative(0, timeTv.paddingTop, 0, timeTv.paddingBottom)
                dividerTv.setTextColor(timeTv.currentTextColor)
                dividerTv.setTextSize(TypedValue.COMPLEX_UNIT_PX, timeTv.textSize)
                dividerTv.typeface = timeTv.typeface
                applyCompactTimeIfPossible(timeTv)
                val hasRecordedTime = (recordedDateTimeMillis[timeTv] ?: 0L) > 0L
                val shouldShow = timeTv.visibility == View.VISIBLE && (!timeTv.text.isNullOrBlank() || hasRecordedTime)
                val targetVis = if (shouldShow) View.VISIBLE else View.GONE
                if (dividerTv.visibility != targetVis) {
                    dividerTv.visibility = targetVis
                }
                if (watchedTimeViews[timeTv] != true) {
                    watchedTimeViews[timeTv] = true
                    timeTv.addTextChangedListener(object : TextWatcher {
                        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                        override fun afterTextChanged(s: Editable?) {
                            if (updatingCompactTime.get() != true) {
                                applyCompactTimeIfPossible(timeTv)
                            }
                            val hasRec = (recordedDateTimeMillis[timeTv] ?: 0L) > 0L
                            val vis = if (timeTv.visibility == View.VISIBLE && (!timeTv.text.isNullOrBlank() || hasRec)) View.VISIBLE else View.GONE
                            if (dividerTv.visibility != vis) dividerTv.visibility = vis
                        }
                    })
                }
            }

            fun syncInlineTimestampInContainer(anchorView: View) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                runCatching {
                    val ids = resIds(anchorView.resources)
                    val topLineId = ids.topLine
                    val timeId = ids.time
                    val dividerId = ids.timeDivider
                    val headerDividerId = ids.headerTextDivider
                    if (timeId == 0) return@runCatching

                    var topLineHost: ViewGroup? = null
                    var fallbackRoot: ViewGroup? = null
                    var cur: Any? = anchorView
                    var steps = 0
                    while (cur is View && steps < 7) {
                        if (cur is ViewGroup && cur.findViewById<View>(timeId) != null) {
                            if (fallbackRoot == null) fallbackRoot = cur
                            if (topLineId != 0 && cur.findViewById<View>(topLineId) != null) {
                                topLineHost = cur
                                break
                            }
                        }
                        val sName = cachedSimpleName(cur.javaClass)
                        if (sName.endsWith("ExpandableNotificationRow") || sName.endsWith("NotificationContentView")) break
                        cur = cur.parent
                        steps++
                    }

                    val host = topLineHost
                    if (host != null && topLineId != 0) {
                        val topLine = host.findViewById<View>(topLineId) as? ViewGroup ?: return@runCatching
                        val timeTv = host.findViewById<View>(timeId) as? TextView ?: return@runCatching

                        val headerlessRowId = ids.headerlessRow
                        if (headerlessRowId != 0 && (host.id == headerlessRowId || host.findViewById<View>(headerlessRowId) != null)) {
                            (topLine.layoutParams as? ViewGroup.MarginLayoutParams)?.let { tlp ->
                                val minEnd = dp(topLine, 44f)
                                if (tlp.marginEnd < minEnd) {
                                    tlp.marginEnd = minEnd
                                    topLine.layoutParams = tlp
                                }
                            }
                        }

                        if (dividerId != 0) {
                            (topLine.findViewById<View>(dividerId))?.let { stockDiv ->
                                if (stockDiv.tag != "cosnative_time_divider" && stockDiv.visibility != View.GONE) {
                                    stockDiv.visibility = View.GONE
                                }
                            }
                        }

                        var dividerTv = topLine.findViewWithTag<View>("cosnative_time_divider") as? TextView
                        if (dividerTv == null) {
                            dividerTv = TextView(topLine.context).apply {
                                id = View.NO_ID
                                tag = "cosnative_time_divider"
                                text = "•"
                                isSingleLine = true
                                includeFontPadding = false
                            }
                        }

                        val pad4 = dp(topLine, 4f)
                        val divLp = ViewGroup.MarginLayoutParams(
                            ViewGroup.LayoutParams.WRAP_CONTENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT,
                        ).apply {
                            leftMargin = pad4
                            rightMargin = pad4
                            marginStart = pad4
                            marginEnd = pad4
                        }

                        if (timeTv.parent !== topLine) {
                            (timeTv.parent as? ViewGroup)?.removeView(timeTv)
                            (dividerTv.parent as? ViewGroup)?.removeView(dividerTv)
                            topLine.addView(dividerTv, divLp)
                            timeTv.setPaddingRelative(0, 0, 0, 0)
                            timeTv.isSingleLine = true
                            val timeLp = ViewGroup.MarginLayoutParams(
                                ViewGroup.LayoutParams.WRAP_CONTENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT,
                            )
                            topLine.addView(timeTv, timeLp)
                        } else {
                            timeTv.setPaddingRelative(0, 0, 0, 0)
                            timeTv.isSingleLine = true
                            val timeIdx = topLine.indexOfChild(timeTv)
                            if (dividerTv.parent !== topLine) {
                                (dividerTv.parent as? ViewGroup)?.removeView(dividerTv)
                                topLine.addView(dividerTv, timeIdx.coerceAtLeast(0), divLp)
                            } else {
                                val divIdx = topLine.indexOfChild(dividerTv)
                                if (divIdx != timeIdx - 1 && timeIdx >= 0) {
                                    topLine.removeView(dividerTv)
                                    val newTimeIdx = topLine.indexOfChild(timeTv).coerceAtLeast(0)
                                    topLine.addView(dividerTv, newTimeIdx, divLp)
                                }
                            }
                        }

                        bindDividerStyleAndWatcher(dividerTv, timeTv, topLine)
                        topLineBindings[topLine] = TopLineBinding(timeTv, dividerTv)
                        return@runCatching
                    }

                    // ConversationLayout / MessagingLayout / NotificationHeaderView branch (e.g. Gemini, Gmail, Messages)
                    val convRoot = fallbackRoot ?: return@runCatching
                    val timeTv = convRoot.findViewById<View>(timeId) as? TextView ?: return@runCatching
                    applyCompactTimeIfPossible(timeTv)
                    val timeParent = timeTv.parent as? ViewGroup ?: return@runCatching
                    var dividerTv = timeParent.findViewWithTag<View>("cosnative_time_divider") as? TextView
                        ?: (if (dividerId != 0) timeParent.findViewById<View>(dividerId) as? TextView else null)

                    if (dividerTv != null) {
                        dividerTv.tag = "cosnative_time_divider"
                        if (dividerTv.text?.toString()?.trim() != "•") {
                            dividerTv.text = "•"
                        }
                    } else {
                        val timeIdx = timeParent.indexOfChild(timeTv)
                        val prevChild = if (timeIdx > 0) timeParent.getChildAt(timeIdx - 1) as? TextView else null
                        if (prevChild != null && (prevChild.id == headerDividerId || prevChild.text?.toString()?.trim() == "•")) {
                            dividerTv = prevChild.also {
                                it.tag = "cosnative_time_divider"
                                if (it.text?.toString()?.trim() != "•") it.text = "•"
                            }
                        } else if (timeIdx > 0 && (timeParent is LinearLayout ||
                                timeParent.javaClass.name.endsWith("NotificationHeaderView") ||
                                timeParent.javaClass.name.endsWith("NotificationTopLineView") ||
                                cachedSimpleName(timeParent.javaClass).contains("Header"))
                        ) {
                            val pad4 = dp(timeParent, 4f)
                            val created = TextView(timeParent.context).apply {
                                tag = "cosnative_time_divider"
                                text = "•"
                                isSingleLine = true
                                includeFontPadding = false
                            }
                            val lp = if (timeParent is LinearLayout) {
                                LinearLayout.LayoutParams(
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                ).apply {
                                    gravity = Gravity.CENTER_VERTICAL
                                    leftMargin = pad4
                                    rightMargin = pad4
                                    marginStart = pad4
                                    marginEnd = pad4
                                }
                            } else {
                                ViewGroup.MarginLayoutParams(
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                ).apply {
                                    leftMargin = pad4
                                    rightMargin = pad4
                                    marginStart = pad4
                                    marginEnd = pad4
                                }
                            }
                            timeTv.setPaddingRelative(0, 0, 0, 0)
                            timeParent.addView(created, timeIdx, lp)
                            dividerTv = created
                        }
                    }
                    dividerTv?.let { bindDividerStyleAndWatcher(it, timeTv, timeParent) }
                }
            }

            val isUpdatingExpandBtn = ThreadLocal<Boolean>()
            var expandBtnCachedClass: Class<*>? = null
            var expandBtnNumberField: Field? = null
            var expandBtnExpandedField: Field? = null
            var expandBtnSetExpandedMethod: Method? = null
            var expandGroupCachedClass: Class<*>? = null
            var expandGroupChildrenExpandedField: Field? = null
            var expandGroupUntruncatedField: Field? = null
            var expandGroupAttachedChildrenField: Field? = null
            var expandAncRowCachedClass: Class<*>? = null
            var expandAncRowChildrenExpandedMethod: Method? = null

            fun stripExpandPillElevation(v: View?) {
                if (v == null) return
                if (v.elevation != 0f) v.elevation = 0f
                if (v.translationZ != 0f) v.translationZ = 0f
                if (v.stateListAnimator != null) v.stateListAnimator = null
                if (v.clipToOutline) v.clipToOutline = false
                if (v.outlineProvider != null) v.outlineProvider = null
            }

            fun styleExpandButtonTarget(rootOrButton: View) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                syncInlineTimestampInContainer(rootOrButton)
                runCatching {
                    val ids = resIds(rootOrButton.resources)
                    val pillId = ids.expandPill
                    val btnId = ids.expandBtn
                    val pillView = when {
                        pillId != 0 && rootOrButton.id == pillId -> rootOrButton
                        pillId != 0 -> rootOrButton.findViewById<View>(pillId)
                            ?: (if (btnId != 0 && rootOrButton.id == btnId) rootOrButton else rootOrButton.findViewById(btnId))
                        btnId != 0 -> if (rootOrButton.id == btnId) rootOrButton else rootOrButton.findViewById(btnId)
                        rootOrButton.javaClass.name == "com.android.internal.widget.NotificationExpandButton" -> rootOrButton
                        else -> null
                    } ?: return@runCatching

                    var ancRow: View? = null
                    var containerAnc: View? = null
                    var anc = pillView.parent
                    while (anc is View) {
                        val name = cachedSimpleName(anc.javaClass)
                        if (containerAnc == null && name.contains("ChildrenContainer", ignoreCase = true)) {
                            containerAnc = anc
                        }
                        if (name.endsWith("ExpandableNotificationRow") || name.endsWith("OplusCustomRow")) {
                            ancRow = anc
                            break
                        }
                        anc = anc.parent
                    }

                    var clipParent = pillView.parent
                    var depth = 0
                    while (clipParent is ViewGroup && depth < 2) {
                        if (clipParent.clipChildren) clipParent.clipChildren = false
                        if (clipParent.clipToPadding) clipParent.clipToPadding = false
                        clipParent = clipParent.parent
                        depth++
                    }

                    val ctx = pillView.context
                    val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                        Configuration.UI_MODE_NIGHT_YES
                    val accentTone = ctx.getColor(
                        if (isDark) android.R.color.system_accent2_100 else android.R.color.system_accent2_800
                    )
                    val pillColor = Color.argb(
                        if (isDark) 44 else 30,
                        Color.red(accentTone),
                        Color.green(accentTone),
                        Color.blue(accentTone),
                    )
                    val fgColor = ctx.getColor(
                        if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_800
                    )

                    val expandBtnHost = when {
                        rootOrButton.javaClass.name == "com.android.internal.widget.NotificationExpandButton" -> rootOrButton
                        btnId != 0 && rootOrButton.id == btnId -> rootOrButton
                        btnId != 0 -> rootOrButton.findViewById<View>(btnId)
                            ?: ((pillView.parent as? View)?.takeIf { it.id == btnId || cachedSimpleName(it.javaClass) == "NotificationExpandButton" })
                        else -> (pillView.parent as? View)?.takeIf { cachedSimpleName(it.javaClass) == "NotificationExpandButton" }
                    }

                    // Strip ColorOS expand pill drop-shadow / outline elevation halo
                    stripExpandPillElevation(pillView)
                    if (expandBtnHost !== pillView) stripExpandPillElevation(expandBtnHost)

                    val numId = ids.expandNum
                    val numTv = if (numId != 0) (rootOrButton.findViewById<TextView>(numId) ?: pillView.findViewById(numId)) else null
                    // Fix ColorOS framework bug in NotificationExpandButton.updateNumber() + OplusNotificationGroupExtImpl:
                    // mNumberView starts android:visibility="gone", ColorOS omitted mNumberView.setVisibility(VISIBLE),
                    // and Oplus group headers may bypass expandBtn.setNumber(count) entirely.
                    if (numTv != null && expandBtnHost != null) {
                        val btnCls = expandBtnHost.javaClass
                        val numberField: Field?
                        val expandedField: Field?
                        val setExpandedM: Method?
                        if (btnCls === expandBtnCachedClass) {
                            numberField = expandBtnNumberField
                            expandedField = expandBtnExpandedField
                            setExpandedM = expandBtnSetExpandedMethod
                        } else {
                            numberField = findFieldInHierarchy(btnCls, "mNumber")
                            expandedField = findFieldInHierarchy(btnCls, "mExpanded")
                            setExpandedM = cachedPublicMethod(btnCls, "setExpanded", 1)
                            if (expandBtnCachedClass == null) {
                                expandBtnCachedClass = btnCls
                                expandBtnNumberField = numberField
                                expandBtnExpandedField = expandedField
                                expandBtnSetExpandedMethod = setExpandedM
                            }
                        }
                        val rawNumberVal = runCatching { numberField?.getInt(expandBtnHost) }.getOrNull() ?: 0
                        val groupContainer = containerAnc
                        val effectiveNumberVal = if (groupContainer != null) {
                            val gcCls = groupContainer.javaClass
                            val gcExpF: Field?
                            val gcUntruncF: Field?
                            val gcAttachedF: Field?
                            if (gcCls === expandGroupCachedClass) {
                                gcExpF = expandGroupChildrenExpandedField
                                gcUntruncF = expandGroupUntruncatedField
                                gcAttachedF = expandGroupAttachedChildrenField
                            } else {
                                gcExpF = findFieldInHierarchy(gcCls, "mChildrenExpanded")
                                gcUntruncF = findFieldInHierarchy(gcCls, "mUntruncatedChildCount")
                                gcAttachedF = findFieldInHierarchy(gcCls, "mAttachedChildren")
                                if (expandGroupCachedClass == null) {
                                    expandGroupCachedClass = gcCls
                                    expandGroupChildrenExpandedField = gcExpF
                                    expandGroupUntruncatedField = gcUntruncF
                                    expandGroupAttachedChildrenField = gcAttachedF
                                }
                            }
                            val isGroupExpanded = (ancRow?.let { r ->
                                val rCls = r.javaClass
                                val m = if (rCls === expandAncRowCachedClass) {
                                    expandAncRowChildrenExpandedMethod
                                } else {
                                    cachedPublicMethod(rCls, "areChildrenExpanded", 0).also { found ->
                                        if (expandAncRowCachedClass == null) {
                                            expandAncRowCachedClass = rCls
                                            expandAncRowChildrenExpandedMethod = found
                                        }
                                    }
                                }
                                (runCatching { m?.invoke(r) as? Boolean }.getOrNull()) == true
                            } ?: false) ||
                                (runCatching { gcExpF?.getBoolean(groupContainer) }.getOrNull() == true)
                            val curBtnExp = runCatching { expandedField?.getBoolean(expandBtnHost) }.getOrNull()
                            if (curBtnExp != null && curBtnExp != isGroupExpanded && isUpdatingExpandBtn.get() != true) {
                                isUpdatingExpandBtn.set(true)
                                try {
                                    runCatching { setExpandedM?.invoke(expandBtnHost, isGroupExpanded) }
                                } finally {
                                    isUpdatingExpandBtn.remove()
                                }
                            }
                            if (isGroupExpanded) {
                                0
                            } else {
                                val untruncated = runCatching { gcUntruncF?.getInt(groupContainer) }.getOrNull() ?: 0
                                val attachedSize = (runCatching { gcAttachedF?.get(groupContainer) as? Collection<*> }.getOrNull())?.size ?: 0
                                maxOf(rawNumberVal, untruncated, attachedSize)
                            }
                        } else {
                            val isBtnExpanded = runCatching {
                                expandedField?.getBoolean(expandBtnHost)
                            }.getOrNull() ?: false
                            if (isBtnExpanded) 0 else rawNumberVal
                        }
                        if (effectiveNumberVal > 1) {
                            if (rawNumberVal != effectiveNumberVal) {
                                runCatching { numberField?.setInt(expandBtnHost, effectiveNumberVal) }
                            }
                            val expectedText = if (effectiveNumberVal >= 100) "99+" else effectiveNumberVal.toString()
                            if (numTv.text?.toString() != expectedText) {
                                numTv.text = expectedText
                            }
                            if (numTv.visibility != View.VISIBLE) numTv.visibility = View.VISIBLE
                            if (numTv.alpha < 1f) numTv.alpha = 1f
                            numTv.typeface = mediumTf
                            numTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f)
                            (numTv.layoutParams as? ViewGroup.MarginLayoutParams)?.let { nlp ->
                                val endGap = dp(numTv, 2f)
                                if (nlp.marginEnd != endGap) {
                                    nlp.marginEnd = endGap
                                    numTv.layoutParams = nlp
                                }
                            }
                        } else {
                            if (!numTv.text.isNullOrEmpty()) numTv.text = ""
                            if (numTv.visibility != View.GONE) numTv.visibility = View.GONE
                        }
                    }
                    val hasNumberBadge = numTv != null && numTv.visibility == View.VISIBLE && !numTv.text.isNullOrBlank()

                    val pillD = pillView.resources.displayMetrics.density
                    val minWPx = (26f * pillD).toInt()
                    val hPx = (18f * pillD).toInt()
                    val padX = if (hasNumberBadge) (6f * pillD).toInt() else 0
                    if (pillView is LinearLayout && pillView.gravity != Gravity.CENTER) {
                        pillView.gravity = Gravity.CENTER
                    }
                    if (pillView.minimumWidth != minWPx) pillView.minimumWidth = minWPx
                    if (pillView.minimumHeight != hPx) pillView.minimumHeight = hPx
                    if (pillView.paddingStart != padX || pillView.paddingTop != 0 || pillView.paddingEnd != padX || pillView.paddingBottom != 0) {
                        pillView.setPaddingRelative(padX, 0, padX, 0)
                    }
                    (pillView.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                        val targetW = if (hasNumberBadge) ViewGroup.LayoutParams.WRAP_CONTENT else minWPx
                        val marginStart = (2f * pillD).toInt()
                        if (lp.width != targetW || lp.height != hPx || lp.marginStart != marginStart) {
                            lp.width = targetW
                            lp.height = hPx
                            lp.marginStart = marginStart
                            pillView.layoutParams = lp
                        }
                    }

                    if (styledExpandPills[pillView] != pillColor || pillView.background !is RippleDrawable) {
                        val bg = PillGradientDrawable().apply {
                            setColor(pillColor)
                        }
                        val mask = PillGradientDrawable().apply {
                            setColor(Color.WHITE)
                        }
                        pillView.background = RippleDrawable(if (isDark) RIPPLE_CSL_DARK else RIPPLE_CSL_LIGHT, bg, mask)
                        styledExpandPills[pillView] = pillColor
                    }

                    val iconId = ids.expandIcon
                    val iconIv = (if (iconId != 0) rootOrButton.findViewById<ImageView>(iconId) ?: pillView.findViewById(iconId) else null)
                        ?: (pillView as? ImageView)
                    if (iconIv != null) {
                        val iconSize = (15f * pillD).toInt()
                        val iconPad = (1.5f * pillD).toInt()
                        (iconIv.layoutParams as? LinearLayout.LayoutParams)?.let { ilp ->
                            if (ilp.width != iconSize || ilp.height != iconSize || ilp.gravity != Gravity.CENTER) {
                                ilp.width = iconSize
                                ilp.height = iconSize
                                ilp.gravity = Gravity.CENTER
                                iconIv.layoutParams = ilp
                            }
                        } ?: iconIv.layoutParams?.let { lp ->
                            if (lp.width != iconSize || lp.height != iconSize) {
                                lp.width = iconSize
                                lp.height = iconSize
                                iconIv.layoutParams = lp
                            }
                        }
                        if (iconIv.scaleType != ImageView.ScaleType.FIT_CENTER) {
                            iconIv.scaleType = ImageView.ScaleType.FIT_CENTER
                        }
                        if (iconIv.paddingLeft != iconPad || iconIv.paddingTop != iconPad ||
                            iconIv.paddingRight != iconPad || iconIv.paddingBottom != iconPad
                        ) {
                            iconIv.setPadding(iconPad, iconPad, iconPad, iconPad)
                        }
                        if (iconIv.minimumWidth != 0) iconIv.minimumWidth = 0
                        if (iconIv.minimumHeight != 0) iconIv.minimumHeight = 0
                        if (styledExpandIcons[iconIv] != fgColor || iconIv.imageTintList?.defaultColor != fgColor) {
                            iconIv.drawable?.mutate()?.let { d ->
                                d.setTint(fgColor)
                                d.setColorFilter(fgColor, PorterDuff.Mode.SRC_IN)
                            }
                            iconIv.imageTintList = ColorStateList.valueOf(fgColor)
                            iconIv.setColorFilter(fgColor, PorterDuff.Mode.SRC_IN)
                            styledExpandIcons[iconIv] = fgColor
                        }
                    }
                    numTv?.setTextColor(fgColor)
                }
            }
            expandButtonStylist = ::styleExpandButtonTarget

            Reflect.findClassIfExists(
                "com.android.internal.widget.NotificationExpandButton",
                loader
            )?.let { expandBtnClass ->
                expandBtnClass.declaredMethods.filter {
                    it.name == "onFinishInflate" ||
                        it.name == "updateExpandedVisibility" ||
                        it.name == "setExpanded" ||
                        it.name == "updateColors" ||
                        it.name == "setHighlighted" ||
                        it.name == "setDefaultTextColor" ||
                        it.name == "setNumber" ||
                        it.name == "updateNumber"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-expand-btn:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { styleExpandButtonTarget(it) }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "android.view.NotificationTopLineView",
                loader
            )?.let { topLineClass ->
                topLineClass.declaredMethods.firstOrNull {
                    it.name == "onMeasure" && it.parameterCount == 2
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-topline-measure", method, XposedInterface.Hooker { chain ->
                        val topLine = chain.thisObject as? ViewGroup
                        if (topLine != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            var binding = topLineBindings[topLine]
                            if (binding == null ||
                                binding.timeTv?.parent !== topLine ||
                                binding.dividerTv?.parent !== topLine
                            ) {
                                syncInlineTimestampInContainer(topLine)
                                binding = topLineBindings[topLine]
                            }
                            val ids = resIds(topLine.resources)
                            if (ids.timeDivider != 0) {
                                (topLine.findViewById<View>(ids.timeDivider))?.let { stockDiv ->
                                    if (stockDiv.tag != "cosnative_time_divider" && stockDiv.visibility != View.GONE) {
                                        stockDiv.visibility = View.GONE
                                    }
                                }
                            }
                            val timeTv = binding?.timeTv
                            val div = binding?.dividerTv
                            if (div != null && timeTv != null) {
                                bindDividerStyleAndWatcher(div, timeTv, topLine)
                            }
                        }
                        chain.proceed()
                    })
                }
                topLineClass.declaredMethods.firstOrNull {
                    it.name == "onLayout" && it.parameterCount == 5
                }?.let { layoutMethod ->
                    ModuleRuntime.hookFast("panels:cos17-topline-layout-sync", layoutMethod, XposedInterface.Hooker { chain ->
                        val vg = chain.thisObject as? ViewGroup
                        if (vg != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            val binding = topLineBindings[vg]
                            val timeTv = binding?.timeTv
                            val div = binding?.dividerTv
                            if (div != null && timeTv != null) {
                                val tc = timeTv.currentTextColor
                                if (div.currentTextColor != tc) {
                                    div.setTextColor(tc)
                                }
                                val wantVis = if (timeTv.visibility == View.VISIBLE && !timeTv.text.isNullOrBlank()) View.VISIBLE else View.GONE
                                if (div.visibility != wantVis) {
                                    div.visibility = wantVis
                                }
                            }
                        }
                        chain.proceed()
                    })
                }
            }

            // ColorOS 17 NotificationHeaderViewWrapper.setExpanded(boolean) early-returns when
            // mRow.mIsSummaryWithChildren == true, leaving group summary NotificationExpandButton arrow
            // stuck pointing down ('v') forever. Force mExpandButton.setExpanded(z) on group summaries too.
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper",
                loader
            )?.let { hdrWrapperClass ->
                val expBtnField = findFieldInHierarchy(hdrWrapperClass, "mExpandButton")
                hdrWrapperClass.declaredMethods.firstOrNull {
                    it.name == "setExpanded" && it.parameterCount == 1 && it.parameterTypes[0] == Boolean::class.javaPrimitiveType
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-hdr-wrapper-set-expanded", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            val expanded = (chain.getArg(0) as? Boolean) ?: false
                            val wrapper = chain.thisObject
                            val expBtn = runCatching { expBtnField?.get(wrapper) as? View }.getOrNull()
                            if (expBtn != null) {
                                runCatching { cachedPublicMethod(expBtn.javaClass, "setExpanded", 1)?.invoke(expBtn, expanded) }
                                styleExpandButtonTarget(expBtn)
                            }
                        }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.wrapper.ExpandButtonMaterialWrapper",
                loader
            )?.let { wrapperClass ->
                wrapperClass.declaredMethods.filter {
                    it.name == "applyMaterial" || it.name == "applyNormal"
                }.forEach { method ->
                    val hasSecondArg = method.parameterCount >= 2
                    ModuleRuntime.hookFast("panels:cos17-expand-wrapper:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (hasSecondArg) (chain.getArg(1) as? View)?.let { styleExpandButtonTarget(it) }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "android.view.NotificationHeaderView",
                loader
            )?.let { headerViewClass ->
                headerViewClass.declaredMethods.filter {
                    it.name == "onFinishInflate" || it.name == "updateExpandButton"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-expand-pill:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { styleExpandButtonTarget(it) }
                        res
                    })
                }
            }

            val appNameResId = Resources.getSystem().getIdentifier("app_name_text", "id", "android")
            val notifHeaderResId = Resources.getSystem().getIdentifier("notification_header", "id", "android")
            listOf(
                "com.android.internal.widget.ConversationLayout",
                "com.android.internal.widget.MessagingLayout",
                "com.android.internal.widget.CallLayout",
            ).forEach { fqcn ->
                val isCallLayout = fqcn.endsWith("CallLayout")
                Reflect.findClassIfExists(fqcn, loader)?.let { convClass ->
                    convClass.declaredMethods.filter {
                        it.name == "onFinishInflate"
                    }.forEach { method ->
                        ModuleRuntime.hookFast("panels:cos17-conv-header:${convClass.simpleName}:${method.name}", method, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            (chain.thisObject as? View)?.let { root ->
                                if (isCallLayout && AospPanelsBridge.isNotificationCardsEnabled()) {
                                    if (notifHeaderResId != 0) {
                                        root.findViewById<View>(notifHeaderResId)?.let { hdr ->
                                            if (hdr.visibility != View.VISIBLE) hdr.visibility = View.VISIBLE
                                        }
                                    }
                                    if (appNameResId != 0) {
                                        root.findViewById<View>(appNameResId)?.let { appTv ->
                                            if (appTv.visibility != View.VISIBLE) appTv.visibility = View.VISIBLE
                                        }
                                    }
                                }
                                styleExpandButtonTarget(root)
                            }
                            res
                        })
                    }
                    if (isCallLayout) {
                        convClass.declaredMethods.firstOrNull {
                            it.name == "onMeasure" && it.parameterCount == 2
                        }?.let { measureMethod ->
                            ModuleRuntime.hookFast("panels:cos17-call-layout-measure", measureMethod, XposedInterface.Hooker { chain ->
                                (chain.thisObject as? View)?.let { root ->
                                    tightenCallLayoutActionButtons(root)
                                }
                                chain.proceed()
                            })
                        }
                    }
                    if (fqcn.endsWith("ConversationLayout")) {
                        convClass.declaredMethods.firstOrNull {
                            it.name == "onMeasure" && it.parameterCount == 2
                        }?.let { measureMethod ->
                            val cIconBoxId = Resources.getSystem().getIdentifier("conversation_icon_container", "id", "android")
                            val cAltId = Resources.getSystem().getIdentifier("alternate_expand_target", "id", "android")
                            val cHdrlessRowId = Resources.getSystem().getIdentifier("notification_headerless_view_row", "id", "android")
                            val cHdrlessColId = Resources.getSystem().getIdentifier("notification_headerless_view_column", "id", "android")
                            val cMainColId = Resources.getSystem().getIdentifier("notification_main_column", "id", "android")
                            val cMsgGrpId = Resources.getSystem().getIdentifier("messaging_group_content_container", "id", "android")
                            val convOrigMargins = Collections.synchronizedMap(WeakHashMap<View, Int>())
                            ModuleRuntime.hookFast("panels:cos17-gemini-conv-measure", measureMethod, XposedInterface.Hooker { chain ->
                                val root = chain.thisObject as? View
                                if (root != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                                    runCatching {
                                        var p = root.parent
                                        var row: View? = null
                                        var depth = 0
                                        while (p is View && depth < 6) {
                                            if (cachedSimpleName(p.javaClass).endsWith("ExpandableNotificationRow")) {
                                                row = p
                                                break
                                            }
                                            p = p.parent
                                            depth++
                                        }
                                        if (row != null) {
                                            val sbn = extractNotificationSbn(row)
                                            if (isGeminiNotifDirect(sbn)) {
                                                val inGroup = (runCatching { cachedPublicMethod(row.javaClass, "isChildInGroup", 0)?.invoke(row) as? Boolean }.getOrNull()) == true
                                                val iconBox = if (cIconBoxId != 0) root.findViewById<View>(cIconBoxId) else null
                                                val altBox = if (cAltId != 0) root.findViewById<View>(cAltId) else null
                                                val targetStart = dp(root, 16f)
                                                val threshold = dp(root, 38f)
                                                if (inGroup) {
                                                    if (iconBox != null && iconBox.visibility != View.GONE) iconBox.visibility = View.GONE
                                                    if (altBox != null && altBox.visibility != View.GONE) altBox.visibility = View.GONE
                                                    intArrayOf(cHdrlessRowId, cHdrlessColId, cMainColId, cMsgGrpId, notifHeaderResId).forEach { id ->
                                                        if (id == 0) return@forEach
                                                        val v = root.findViewById<View>(id) ?: return@forEach
                                                        val lp = v.layoutParams as? ViewGroup.MarginLayoutParams ?: return@forEach
                                                        if (lp.marginStart >= threshold) {
                                                            if (!convOrigMargins.containsKey(v)) convOrigMargins[v] = lp.marginStart
                                                            lp.marginStart = targetStart
                                                        }
                                                    }
                                                } else {
                                                    if (iconBox != null && iconBox.visibility == View.GONE) iconBox.visibility = View.VISIBLE
                                                    if (altBox != null && altBox.visibility == View.GONE) altBox.visibility = View.VISIBLE
                                                    intArrayOf(cHdrlessRowId, cHdrlessColId, cMainColId, cMsgGrpId, notifHeaderResId).forEach { id ->
                                                        if (id == 0) return@forEach
                                                        val v = root.findViewById<View>(id) ?: return@forEach
                                                        val orig = convOrigMargins.remove(v) ?: return@forEach
                                                        val lp = v.layoutParams as? ViewGroup.MarginLayoutParams ?: return@forEach
                                                        if (lp.marginStart != orig) lp.marginStart = orig
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                chain.proceed()
                            })
                        }
                    }
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.HybridConversationNotificationView",
                loader
            )?.let { hybridConvClass ->
                hybridConvClass.declaredMethods.filter {
                    it.name == "onMeasure" || it.name == "bind" || it.name == "setAvatar"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-gemini-hybrid-conv:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val vg = chain.thisObject as? ViewGroup
                        if (vg != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching {
                                var p = vg.parent
                                var row: View? = null
                                var depth = 0
                                while (p is View && depth < 6) {
                                    if (cachedSimpleName(p.javaClass).endsWith("ExpandableNotificationRow")) {
                                        row = p
                                        break
                                    }
                                    p = p.parent
                                    depth++
                                }
                                if (row != null) {
                                    val sbn = extractNotificationSbn(row)
                                    if (isGeminiNotifDirect(sbn) && vg.childCount > 0) {
                                        val first = vg.getChildAt(0)
                                        if (first is ViewGroup && first.visibility != View.GONE) {
                                            first.visibility = View.GONE
                                        }
                                    }
                                }
                            }
                        }
                        res
                    })
                }
            }
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 expand pill / section header hook skipped", it)
        }
    }

    @Volatile
    private var latestFooterViewRef: WeakReference<View>? = null

    @Volatile
    private var cachedNsslStatusBarStateField: Field? = null

    private fun isFooterOnRestingKeyguard(footer: View): Boolean {
        if (latestLsCenterActive || AospPanelsBridge.isShadeDecorOpen() || AospPanelsBridge.currentQsExpansionFraction() >= 0.02f) {
            return false
        }
        val parent = footer.parent as? View ?: return false
        if (!parent.javaClass.name.endsWith("NotificationStackScrollLayout")) return false
        val field = cachedNsslStatusBarStateField ?: findFieldInHierarchy(parent.javaClass, "mStatusBarState")?.also {
            cachedNsslStatusBarStateField = it
        } ?: return false
        val sbState = runCatching { field.getInt(parent) }.getOrNull() ?: return false
        return sbState == 1
    }

    private fun syncFooterForLockscreenTransition(footer: View?) {
        if (footer == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
        if (latestFooterViewRef?.get() !== footer) {
            if (latestFooterViewRef?.get() !== footer) latestFooterViewRef = WeakReference(footer)
        }
        val targetAlpha = when {
            latestLsAnimatingToCollapse || latestLsAnimatingToExpand -> ((latestLsCenterFraction - 0.65f) / 0.35f).coerceIn(0f, 1f)
            isFooterOnRestingKeyguard(footer) -> 0f
            else -> 1f
        }
        if (abs(footer.transitionAlpha - targetAlpha) > 0.004f) {
            footer.transitionAlpha = targetAlpha
            footer.invalidate()
        }
    }

    private fun syncNsslFooter(nsslView: ViewGroup?) {
        if (nsslView == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
        val footer = runCatching { getObjectFieldInHierarchy(nsslView, "mFooterView") as? View }.getOrNull()
        if (footer != null) {
            syncFooterForLockscreenTransition(footer)
        }
    }

    /**
     * Un-hides native AOSP `FooterView` (`History` + `Settings` + `Clear all` pills at the bottom of
     * the notification list, matching `marble`) while hiding ColorOS's floating bottom-center round `×`
     * button (`ClearAllController` / `OplusCloseAllController`).
     */
    private fun installNativeFooterAndHideOplusClearAll(loader: ClassLoader) {
        runCatching {
            // 1. Short-circuit OplusNotificationFooterViewExImpl.hideFooterView -> return false
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.container.OplusNotificationFooterViewExImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "hideFooterView"
            }?.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-unhide-aosp-footer:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        false
                    } else {
                        chain.proceed()
                    }
                })
            }

            // OplusNotificationFooterViewEx.hideFooterView is an interface dispatch (never AOT-inlined into ViewBinders);
            // never deoptimize NotificationListViewBinder / FooterViewBinder flow collectors so per-frame shade scroll runs in native OAT.

            // Style AOSP FooterView pills cleanly for Android 17 M3 contrast
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.footer.ui.view.FooterView",
                loader
            )?.let { footerClass ->
                fun styleFooterButtons(footer: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    if (footer.clipToOutline) footer.clipToOutline = false
                    val ctx = footer.context
                    val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                        Configuration.UI_MODE_NIGHT_YES
                    val pillBg = AospPanelsBridge.resolveCardColorForSurface(ctx, onKeyguard = false)
                    val fgColor = ctx.getColor(
                        if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_900
                    )
                    val ids = resIds(footer.resources)
                    val fd = footer.resources.displayMetrics.density
                    val minBtnH = (48f * fd).toInt()
                    val iconMinW = (68f * fd).toInt()
                    val iconPadH = (24f * fd).toInt()
                    val textPadH = (20f * fd).toInt()
                    val defaultPadV = (12f * fd).toInt()
                    val styleKey = (pillBg.toLong() shl 32) or (fgColor.toLong() and 0xFFFFFFFFL)
                    var fgCsl: ColorStateList? = null
                    for (id in ids.footerIds) {
                        val btn = (if (id != 0) footer.findViewById<View>(id) else null) ?: continue
                        if (btn.clipToOutline) btn.clipToOutline = false
                        val curRipple = btn.background as? RippleDrawable
                        if (styledFooterButtons[btn] == styleKey && curRipple != null && curRipple.numberOfLayers > 0 && curRipple.getDrawable(0) is PillGradientDrawable) continue
                        val isIconPill = id == ids.historyButton || id == ids.settingsButton ||
                            (btn is TextView && btn.text.isNullOrEmpty())
                        val prePadStart = btn.paddingStart
                        val prePadEnd = btn.paddingEnd
                        val prePadTop = btn.paddingTop
                        val prePadBot = btn.paddingBottom
                        val fill = PillGradientDrawable().apply { setColor(pillBg) }
                        val mask = PillGradientDrawable().apply { setColor(Color.WHITE) }
                        btn.background = RippleDrawable(if (isDark) RIPPLE_CSL_DARK else RIPPLE_CSL_LIGHT, fill, mask)
                        val targetPadH = if (isIconPill) iconPadH else textPadH
                        val padStart = maxOf(prePadStart, targetPadH)
                        val padEnd = maxOf(prePadEnd, targetPadH)
                        val padTop = if (prePadTop > 0) prePadTop else defaultPadV
                        val padBot = if (prePadBot > 0) prePadBot else defaultPadV
                        if (btn.minimumHeight != minBtnH) btn.minimumHeight = minBtnH
                        if (isIconPill && btn.minimumWidth != iconMinW) {
                            btn.minimumWidth = iconMinW
                        }
                        if (btn.paddingStart != padStart || btn.paddingTop != padTop ||
                            btn.paddingEnd != padEnd || btn.paddingBottom != padBot
                        ) {
                            btn.setPaddingRelative(padStart, padTop, padEnd, padBot)
                        }
                        val csl = fgCsl ?: ColorStateList.valueOf(fgColor).also { fgCsl = it }
                        if (btn is TextView) {
                            if (btn.currentTextColor != fgColor) btn.setTextColor(fgColor)
                            btn.compoundDrawableTintList = csl
                            btn.compoundDrawablesRelative.forEach { d -> d?.mutate()?.setTint(fgColor) }
                            btn.compoundDrawables.forEach { d -> d?.mutate()?.setTint(fgColor) }
                        } else if (btn is ImageView) {
                            btn.imageTintList = csl
                        }
                        styledFooterButtons[btn] = styleKey
                    }
                }

                footerClass.declaredMethods.filter {
                    it.name == "onFinishInflate" || it.name.startsWith("updateColors")
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-footer-style:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let {
                            styleFooterButtons(it)
                            syncFooterForLockscreenTransition(it)
                        }
                        res
                    })
                }

                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.footer.ui.view.FooterView\$FooterViewState",
                    loader
                )?.declaredMethods?.filter {
                    (it.name == "applyToView" && it.parameterCount == 1) ||
                        (it.name == "animateTo" && it.parameterCount == 2)
                }?.forEach { stateMethod ->
                    ModuleRuntime.hookFast("panels:cos17-footer-ls-alpha:${stateMethod.name}", stateMethod, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.getArg(0) as? View)?.let { syncFooterForLockscreenTransition(it) }
                        res
                    })
                }
            }

            // 2. Hide ColorOS floating bottom-center round `x` button (ClearAllController & OplusCloseAllController)
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.clearall.ClearAllController",
                loader
            )?.let { clearClass ->
                val clearAllField = runCatching {
                    clearClass.getDeclaredField("clearAll").apply { isAccessible = true }
                }.getOrNull()

                fun hideOplusClearAll(ctrl: Any?) {
                    if (ctrl == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                    runCatching {
                        val btn = clearAllField?.get(ctrl) as? View ?: return@runCatching
                        if (btn.alpha != 0f) btn.alpha = 0f
                        if (btn.visibility != View.GONE) btn.visibility = View.GONE
                        if (btn.isClickable) btn.isClickable = false
                    }
                }

                clearClass.declaredMethods.filter {
                    it.name == "bindViews" ||
                        it.name == "onHeightUpdated" ||
                        it.name == "updatePlatformBlurDrawable" ||
                        it.name == "updatePlatformBlurDrawable\$default" ||
                        it.name == "updateClearAllBackgroundTint"
                }.forEach { method ->
                    val hasArgs = method.parameterCount >= 1
                    ModuleRuntime.hookFast("panels:cos17-hide-clearall:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val ctrl = chain.thisObject ?: (if (hasArgs) chain.getArg(0) else null)
                        hideOplusClearAll(ctrl)
                        res
                    })
                }

                clearClass.declaredMethods.filter {
                    it.name == "setShowDismiss" || it.name == "setVisible"
                }.forEach { method ->
                    val hasArgs = method.parameterCount >= 1
                    ModuleRuntime.hookFast("panels:cos17-block-clearall:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val res = if (hasArgs && chain.getArg(0) == true) {
                            val args = chain.args.toTypedArray()
                            args[0] = false
                            chain.proceed(args)
                        } else {
                            chain.proceed()
                        }
                        hideOplusClearAll(chain.thisObject)
                        res
                    })
                }
            }

            listOf(
                "com.oplus.systemui.statusbar.notification.OplusCloseAllController",
                "com.oplus.systemui.notification.closeall.OplusCloseAllController",
            ).forEach { closeCtrlFqcn ->
                Reflect.findClassIfExists(closeCtrlFqcn, loader)?.let { closeClass ->
                    val allFields = closeClass.declaredFields.onEach { it.isAccessible = true }
                    closeClass.declaredMethods.filter {
                        it.name.contains("Visible", ignoreCase = true) ||
                            it.name.contains("bind", ignoreCase = true) ||
                            it.name.contains("update", ignoreCase = true) ||
                            it.name.contains("show", ignoreCase = true) ||
                            it.name.contains("init", ignoreCase = true)
                    }.forEach { method ->
                        val hasArgs = method.parameterCount >= 1
                        ModuleRuntime.hookFast("panels:cos17-hide-closeall:${closeClass.simpleName}:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            if (AospPanelsBridge.isNotificationCardsEnabled()) {
                                val self = chain.thisObject ?: (if (hasArgs) chain.getArg(0) else null) ?: return@Hooker res
                                allFields.forEach { f ->
                                    runCatching {
                                        val raw = f.get(self)
                                        val v = (raw as? View)
                                            ?: ((raw as? Lazy<*>)?.takeIf { it.isInitialized() }?.value as? View)
                                        if (v != null) {
                                            if (v.alpha != 0f) v.alpha = 0f
                                            if (v.visibility != View.GONE) v.visibility = View.GONE
                                            if (v.isClickable) v.isClickable = false
                                            suppressOplusCloseAllView(v)
                                        }
                                    }
                                }
                            }
                            res
                        })
                    }
                }
            }

            // Permanently suppress OplusCloseAllButton ("Show less") even when OplusCloseAllController$bindView$2
            // coroutine collects notificationCenterAnimFraction per frame and calls setVisibility(0) / setAlpha(f).
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.view.OplusCloseAllButton",
                loader
            )?.let { closeBtnClass ->
                generateSequence<Class<*>>(closeBtnClass) { it.superclass }
                    .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                    .mapNotNull { c ->
                        c.declaredMethods.firstOrNull {
                            it.name == "setVisibility" && it.parameterCount == 1 && it.parameterTypes[0] == Int::class.javaPrimitiveType
                        }
                    }
                    .firstOrNull()?.let { setVisMethod ->
                        ModuleRuntime.hookFast("panels:cos17-closeall-btn-vis", setVisMethod, XposedInterface.Hooker { chain ->
                            val self = chain.thisObject
                            if (self != null && closeBtnClass.isInstance(self) && AospPanelsBridge.isNotificationCardsEnabled()) {
                                return@Hooker if (chain.getArg(0) == View.GONE) chain.proceed() else chain.proceed(GONE_ONE_ARG)
                            }
                            chain.proceed()
                        })
                    }

                closeBtnClass.declaredMethods.firstOrNull {
                    it.name == "draw" && it.parameterCount == 1
                }?.let { drawMethod ->
                    ModuleRuntime.hookFast("panels:cos17-closeall-btn-nodraw", drawMethod, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            (chain.thisObject as? View)?.let { btn ->
                                if (btn.alpha != 0f) btn.alpha = 0f
                                if (btn.isClickable) btn.isClickable = false
                            }
                            null
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            HookLog.i(TAG, "Installed native AOSP FooterView restore + ColorOS ClearAll/CloseAll suppression")
        }.onFailure {
            HookLog.w(TAG, "Native FooterView / ClearAll suppression hook skipped", it)
        }
    }

    /**
     * Fixes ColorOS 17 EX01 Fluid Cloud (`Seedling`) status bar collisions & icon overlap:
     * 1. Restores `shouldScale = true` in `HiddenIconDispatcherImpl.handHiddenChange` (where ColorOS 17 EX01
     *    hardcoded `Boolean.FALSE` at line 230), smoothly shrinking `StartSideExceptHeadsUpLayout` (`0.95x`)
     *    and `EndSideContentLayout` (`0.85x`) toward screen edges when Fluid Cloud is active.
     * 2. Clamps status-bar `NotificationIconContainer.getRightBound()` before Fluid Cloud's left edge so excess
     *    left notification icons fold cleanly into AOSP's native overflow dot (`•`) instead of colliding.
     * 3. Replaces `OplusSeedlingCardController.calculateIconTranslations` asymmetric Wi-Fi hit-box bias with
     *    true `0.85x`-projected screen bounds and contiguous hiding, re-packs `StatusIconContainer` whenever
     *    Compose signal icons (`5G SA !!!!`) resize, and locks `LocationBasedBatteryViewModel.setForceShowStyle(0)`
     *    so AOSP `HomeStatusBattery` never drops back to ColorOS's green stock battery.
     */
    private fun installFluidCloudStatusBarAvoidanceFix(loader: ClassLoader) {
        runCatching {
            val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
            val activeFluidCloudRects = ConcurrentHashMap<String, List<Rect>>()
            val notifContainerKindCache = Collections.synchronizedMap(WeakHashMap<View, Int>())
            val trackedNotifContainers = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
            val trackedStatusContainers = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<ViewGroup, Boolean>()))
            val lastChildWidthsHash = Collections.synchronizedMap(WeakHashMap<ViewGroup, Int>())

            val notifContainerClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.phone.NotificationIconContainer",
                loader
            )
            val statusContainerClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.phone.StatusIconContainer",
                loader
            )

            val nicUpdateStateMethod = runCatching {
                notifContainerClass?.getMethod("updateState")?.apply { isAccessible = true }
            }.getOrNull()
            val nicCalcMethod = runCatching {
                notifContainerClass?.getMethod("calculateIconXTranslations")?.apply { isAccessible = true }
            }.getOrNull()
            val nicApplyMethod = runCatching {
                notifContainerClass?.getMethod("applyIconStates")?.apply { isAccessible = true }
            }.getOrNull()
            val sicUpdateStatesMethod = runCatching {
                statusContainerClass?.getMethod("updateStates")?.apply { isAccessible = true }
            }.getOrNull()

            fun classifyNotifContainer(view: View): Int {
                notifContainerKindCache[view]?.let { return it }
                var kind = 0
                var hasStartSideOrPhoneBar = false
                var p = view.parent
                while (p is View) {
                    val name = p.javaClass.name
                    if (name.endsWith("NotificationShelf") ||
                        name.endsWith("NotificationStackScrollLayout") ||
                        name.contains("AmbientIndication") ||
                        name.endsWith("KeyguardStatusView")
                    ) {
                        kind = 0
                        hasStartSideOrPhoneBar = false
                        break
                    }
                    if (name.contains("KeyguardStatusBarView")) {
                        kind = 2
                        break
                    }
                    if (name.contains("PhoneStatusBarView") ||
                        name.endsWith("StartSideExceptHeadsUpLayout") ||
                        name.contains("CollapsedStatusBar")
                    ) {
                        hasStartSideOrPhoneBar = true
                    }
                    p = p.parent
                }
                if (kind == 0 && hasStartSideOrPhoneBar) {
                    kind = 1
                }
                if (view.isAttachedToWindow) {
                    notifContainerKindCache[view] = kind
                }
                return kind
            }

            fun refreshTrackedStatusBarContainers() {
                val nics = synchronized(trackedNotifContainers) { trackedNotifContainers.toList() }
                for (nic in nics) {
                    if (!nic.isAttachedToWindow) continue
                    runCatching {
                        if (nicUpdateStateMethod != null) {
                            nicUpdateStateMethod.invoke(nic)
                        } else {
                            nicCalcMethod?.invoke(nic)
                            nicApplyMethod?.invoke(nic)
                        }
                        nic.invalidate()
                    }
                }
                val sics = synchronized(trackedStatusContainers) { trackedStatusContainers.toList() }
                for (sic in sics) {
                    if (!sic.isAttachedToWindow) continue
                    runCatching {
                        sicUpdateStatesMethod?.invoke(sic)
                        sic.invalidate()
                    }
                }
            }

            val syncRunnable70 = Runnable { refreshTrackedStatusBarContainers() }
            val syncRunnable230 = Runnable { refreshTrackedStatusBarContainers() }

            // 1. Fix HiddenIconDispatcherImpl.handHiddenChange hardcoded Boolean.FALSE -> restore dynamic shouldScale
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.seeding.HiddenIconDispatcherImpl",
                loader
            )?.let { dispClass ->
                val ctxField = findFieldInHierarchy(dispClass, "context")
                val scaleDisallowedField = findFieldInHierarchy(dispClass, "isStatusBarIconScaleDisallowed")
                val hiddenAreasMapField = findFieldInHierarchy(dispClass, "hiddenAreasMap")
                val shouldScaleMapField = findFieldInHierarchy(dispClass, "shouldScaleMap")
                val receiversMapField = findFieldInHierarchy(dispClass, "receiversMap")

                val receiverInterface = Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher\$HiddenReceiver",
                    loader
                )
                val onHiddenChangedMethod = runCatching {
                    receiverInterface?.getMethod(
                        "onHiddenChanged",
                        java.util.ArrayList::class.java,
                        Boolean::class.javaPrimitiveType,
                    )?.apply { isAccessible = true }
                }.getOrNull()

                dispClass.declaredMethods.firstOrNull {
                    it.name == "handHiddenChange" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-fluid-cloud-scale-dispatch", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject ?: return@Hooker chain.proceed()
                        val location = chain.getArg(0) ?: return@Hooker chain.proceed()
                        if (hiddenAreasMapField == null || shouldScaleMapField == null || receiversMapField == null || onHiddenChangedMethod == null) {
                            return@Hooker chain.proceed()
                        }
                        val locKey = (location as? Enum<*>)?.name ?: location.toString()
                        val rawCollection = (hiddenAreasMapField.get(self) as? Map<*, *>)?.get(location) as? Collection<*>
                        val areasCopy = java.util.ArrayList<Rect>()
                        val validRects = java.util.ArrayList<Rect>()
                        rawCollection?.forEach { item ->
                            val r = item as? Rect ?: return@forEach
                            areasCopy.add(Rect(r))
                            if (r.width() > 0 && r.right > r.left) {
                                validRects.add(Rect(r))
                            }
                        }
                        activeFluidCloudRects[locKey] = validRects

                        val ctx = ctxField?.get(self) as? Context
                        val isPortrait = ctx?.resources?.configuration?.orientation != Configuration.ORIENTATION_LANDSCAPE
                        val scaleDisallowed = runCatching { scaleDisallowedField?.getBoolean(self) == true }.getOrDefault(false)
                        val density = ctx?.resources?.displayMetrics?.density ?: 4f
                        val maxCapsuleWidthPx = validRects.maxOfOrNull { it.width() } ?: 0
                        // Compact/shrunk circular Fluid Cloud (~40-52dp) leaves ample space on both sides;
                        // only scale status bar icons when Fluid Cloud expands beyond 68dp.
                        val compactThresholdPx = (density * 68f).roundToInt()
                        val shouldScale = maxCapsuleWidthPx > compactThresholdPx && isPortrait && !scaleDisallowed

                        @Suppress("UNCHECKED_CAST")
                        (shouldScaleMapField.get(self) as? MutableMap<Any, Any>)?.put(location, shouldScale)

                        val recMap = (receiversMapField.get(self) as? Map<*, *>)?.get(location) as? Map<*, *>
                        recMap?.values?.toList()?.forEach { receiver ->
                            if (receiver != null) {
                                runCatching { onHiddenChangedMethod.invoke(receiver, areasCopy, shouldScale) }
                            }
                        }

                        refreshTrackedStatusBarContainers()
                        mainHandler.removeCallbacks(syncRunnable70)
                        mainHandler.removeCallbacks(syncRunnable230)
                        mainHandler.postDelayed(syncRunnable70, 70L)
                        mainHandler.postDelayed(syncRunnable230, 230L)
                        null
                    })
                }
            }

            // 2. Left side: dynamically clamp NotificationIconContainer.getRightBound() before Fluid Cloud -> overflow dot (•)
            if (notifContainerClass != null) {
                notifContainerClass.declaredMethods.firstOrNull {
                    it.name == "calculateIconXTranslations" && it.parameterCount == 0
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-nic-track", method, XposedInterface.Hooker { chain ->
                        val view = chain.thisObject as? View
                        if (view != null && classifyNotifContainer(view) != 0) {
                            trackedNotifContainers.add(view)
                        }
                        chain.proceed()
                    })
                }

                notifContainerClass.declaredMethods.firstOrNull {
                    it.name == "getRightBound" && it.parameterCount == 0
                }?.let { method ->
                    val tmpLeftViewLoc = IntArray(2)
                    val tmpLeftAncLoc = IntArray(2)
                    var cachedStartScaledField: Field? = null
                    var startScaledFieldSearched = false
                    ModuleRuntime.hookFast("panels:cos17-nic-fluid-cloud-bound", method, XposedInterface.Hooker { chain ->
                        val origRight = (chain.proceed() as? Number)?.toFloat() ?: return@Hooker 0f
                        val view = chain.thisObject as? View ?: return@Hooker origRight
                        if (!view.isAttachedToWindow || view.width <= 0) return@Hooker origRight
                        val kind = classifyNotifContainer(view)
                        if (kind == 0) return@Hooker origRight
                        trackedNotifContainers.add(view)

                        val locKey = if (kind == 2) "KEYGUARD" else "HOME"
                        val rects = activeFluidCloudRects[locKey]
                        if (rects.isNullOrEmpty()) return@Hooker origRight

                        val isRtl = view.layoutDirection == View.LAYOUT_DIRECTION_RTL
                        if (isRtl) return@Hooker origRight

                        var minCapsuleLeft = Int.MAX_VALUE
                        for (i in 0 until rects.size) {
                            val l = rects[i].left
                            if (l < minCapsuleLeft) minCapsuleLeft = l
                        }
                        if (minCapsuleLeft <= 0 || minCapsuleLeft == Int.MAX_VALUE) return@Hooker origRight

                        view.getLocationOnScreen(tmpLeftViewLoc)

                        var startAncestor: View? = null
                        var p = view.parent
                        while (p is View) {
                            if (p.javaClass.name.endsWith("StartSideExceptHeadsUpLayout")) {
                                startAncestor = p
                                break
                            }
                            p = p.parent
                        }

                        val targetScreenLeft: Float
                        val effScale: Float
                        if (startAncestor != null) {
                            startAncestor.getLocationOnScreen(tmpLeftAncLoc)
                            val curScale = startAncestor.scaleX.coerceIn(0.5f, 1.5f)
                            if (!startScaledFieldSearched) {
                                cachedStartScaledField = findFieldInHierarchy(startAncestor.javaClass, "scaled")
                                startScaledFieldSearched = true
                            }
                            val wantScaled = runCatching {
                                cachedStartScaledField?.getBoolean(startAncestor) == true
                            }.getOrDefault(true)
                            val targetScale = if (wantScaled) 0.85f else 1.0f
                            val ancLeft = tmpLeftAncLoc[0].toFloat()
                            val unscaledOffset = (tmpLeftViewLoc[0].toFloat() - ancLeft) / curScale
                            targetScreenLeft = ancLeft + unscaledOffset * targetScale
                            effScale = targetScale
                        } else {
                            targetScreenLeft = tmpLeftViewLoc[0].toFloat()
                            effScale = view.scaleX.coerceIn(0.5f, 1.5f)
                        }

                        val guardPx = dp(view, 16f).toFloat()
                        val maxLocalRight = (((minCapsuleLeft.toFloat() - guardPx) - targetScreenLeft) / effScale)
                            .coerceAtLeast(0f)
                        minOf(origRight, maxLocalRight)
                    })
                }
            }

            // 3. Right side: clean 0.85x-projected Fluid Cloud avoidance without orphaning Wi-Fi + Compose resize re-pack
            if (statusContainerClass != null) {
                generateSequence<Class<*>>(statusContainerClass) { it.superclass }
                    .mapNotNull { c ->
                        runCatching {
                            c.getDeclaredMethod(
                                "onLayout",
                                Boolean::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                                Int::class.javaPrimitiveType,
                            )
                        }.getOrNull()
                    }.firstOrNull()?.let { layoutMethod ->
                        ModuleRuntime.hookFast("panels:cos17-sic-repack-on-resize", layoutMethod, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val sic = chain.thisObject as? ViewGroup ?: return@Hooker res
                            trackedStatusContainers.add(sic)
                            var hash = 1
                            for (i in 0 until sic.childCount) {
                                val c = sic.getChildAt(i) ?: continue
                                hash = hash * 31 + ((c.visibility shl 16) xor c.width)
                            }
                            val prev = lastChildWidthsHash.put(sic, hash)
                            if (prev != null && prev != hash) {
                                runCatching { sicUpdateStatesMethod?.invoke(sic) }
                            }
                            res
                        })
                    }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.seeding.OplusSeedlingCardController",
                loader
            )?.let { seedCtrlClass ->
                val dispField = findFieldInHierarchy(seedCtrlClass, "hiddenIconDispatcher")
                var resolvedStateTagId = 0
                var stateVisibleField: Field? = null
                var stateAllowAlphaField: Field? = null
                var stateGetXMethod: Method? = null
                var stateSetAlphaMethod: Method? = null
                var statesScratch = arrayOfNulls<Any>(16)
                val tmpRightLoc = IntArray(2)
                val tmpRightAncLoc = IntArray(2)
                var cachedEndScaledField: Field? = null
                var endScaledFieldSearched = false

                seedCtrlClass.declaredMethods.firstOrNull {
                    it.name == "calculateIconTranslations" && it.parameterCount == 3
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-seedling-right-icons", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject ?: return@Hooker chain.proceed()
                        val location = chain.getArg(0) ?: return@Hooker chain.proceed()
                        val container = chain.getArg(1) as? ViewGroup ?: return@Hooker chain.proceed()
                        val animate = chain.getArg(2) as? Boolean ?: false
                        trackedStatusContainers.add(container)

                        if (resolvedStateTagId == 0) {
                            resolvedStateTagId = container.resources
                                .getIdentifier("status_bar_view_state_tag", "id", "com.android.systemui")
                                .takeIf { it != 0 } ?: 2131365378
                        }

                        val locKey = (location as? Enum<*>)?.name ?: location.toString()
                        val rects = activeFluidCloudRects[locKey] ?: run {
                            val disp = dispField?.get(self)
                            val raw = if (disp != null) {
                                cachedPublicMethod(disp.javaClass, "getHiddenAreas", 1)?.invoke(disp, location) as? Collection<*>
                            } else null
                            raw?.mapNotNull { it as? Rect }?.filter { it.width() > 0 && it.right > it.left } ?: emptyList()
                        }

                        val childCount = container.childCount
                        if (childCount > statesScratch.size) {
                            statesScratch = arrayOfNulls(childCount)
                        }
                        val states = statesScratch
                        for (i in 0 until childCount) {
                            val child = container.getChildAt(i)
                            val st = child?.getTag(resolvedStateTagId)
                            states[i] = st
                            if (st == null) continue
                            if (stateVisibleField == null) {
                                stateVisibleField = findFieldInHierarchy(st.javaClass, "visibleState")
                                stateAllowAlphaField = findFieldInHierarchy(st.javaClass, "allowIndependentAlphaAnimation")
                                stateGetXMethod = cachedPublicMethod(st.javaClass, "getXTranslation", 0)
                                stateSetAlphaMethod = cachedPublicMethod(st.javaClass, "setAlpha", 2)
                            }
                            runCatching { stateAllowAlphaField?.setBoolean(st, false) }
                        }

                        if (rects.isEmpty() || childCount == 0) return@Hooker null
                        val visField = stateVisibleField ?: return@Hooker chain.proceed()
                        val getX = stateGetXMethod ?: return@Hooker chain.proceed()

                        var minLeftInt = Int.MAX_VALUE
                        var maxRightInt = Int.MIN_VALUE
                        for (i in 0 until rects.size) {
                            val rr = rects[i]
                            if (rr.left < minLeftInt) minLeftInt = rr.left
                            if (rr.right > maxRightInt) maxRightInt = rr.right
                        }
                        val minCapsuleLeft = minLeftInt.toFloat()
                        val maxCapsuleRight = maxRightInt.toFloat()
                        val guardPx = dp(container, 4f).toFloat()

                        container.getLocationOnScreen(tmpRightLoc)
                        var endAncestor: View? = null
                        var p = container.parent
                        while (p is View) {
                            if (p.javaClass.name.endsWith("EndSideContentLayout")) {
                                endAncestor = p
                                break
                            }
                            p = p.parent
                        }

                        val isRtl = container.layoutDirection == View.LAYOUT_DIRECTION_RTL
                        val targetContainerLeft: Float
                        val effScale: Float
                        if (endAncestor != null && !isRtl) {
                            endAncestor.getLocationOnScreen(tmpRightAncLoc)
                            val curScale = endAncestor.scaleX.coerceIn(0.5f, 1.5f)
                            if (!endScaledFieldSearched) {
                                cachedEndScaledField = findFieldInHierarchy(endAncestor.javaClass, "scaled")
                                endScaledFieldSearched = true
                            }
                            val wantScaled = runCatching {
                                cachedEndScaledField?.getBoolean(endAncestor) == true
                            }.getOrDefault(true)
                            val targetScale = if (wantScaled) 0.85f else 1.0f
                            // EndSideContentLayout pivots at its right edge (width), so screenRight is invariant
                            val screenRight = tmpRightAncLoc[0].toFloat() + endAncestor.width * curScale
                            val unscaledFromRight = (screenRight - tmpRightLoc[0].toFloat()) / curScale
                            targetContainerLeft = screenRight - unscaledFromRight * targetScale
                            effScale = targetScale
                        } else {
                            targetContainerLeft = tmpRightLoc[0].toFloat()
                            effScale = (endAncestor?.scaleX ?: container.scaleX).coerceIn(0.5f, 1.5f)
                        }

                        var lastCollidingLtrIdx = -1
                        for (i in 0 until childCount) {
                            val child = container.getChildAt(i) ?: continue
                            val st = states[i] ?: continue
                            if (visField.getInt(st) != 0) continue
                            val xTrans = (getX.invoke(st) as? Number)?.toFloat() ?: continue
                            val childLeft = targetContainerLeft + xTrans * effScale
                            val childRight = childLeft + child.width * effScale
                            val overlaps = childLeft < (maxCapsuleRight + guardPx) && childRight > (minCapsuleLeft - guardPx)
                            if (overlaps) {
                                if (isRtl) {
                                    visField.setInt(st, 2)
                                    if (animate) {
                                        runCatching {
                                            stateAllowAlphaField?.setBoolean(st, true)
                                            stateSetAlphaMethod?.invoke(st, 0f, "seedling")
                                        }
                                    }
                                } else {
                                    lastCollidingLtrIdx = i
                                }
                            }
                        }

                        if (!isRtl && lastCollidingLtrIdx >= 0) {
                            // Contiguous left-to-right hiding: never strand an icon to the left of a hidden icon
                            for (i in 0..lastCollidingLtrIdx) {
                                val st = states[i] ?: continue
                                if (visField.getInt(st) == 0) {
                                    visField.setInt(st, 2)
                                    if (animate) {
                                        runCatching {
                                            stateAllowAlphaField?.setBoolean(st, true)
                                            stateSetAlphaMethod?.invoke(st, 0f, "seedling")
                                        }
                                    }
                                }
                            }
                        }
                        null
                    })
                }
            }

            // 4. Keep StatBatteryMeterView at forceShowStyle = 0 when AOSP Status Battery is active
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "setForceShowStyle" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-battery-keep-icon-style", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isStatusBarBatteryEnabled() && chain.getArg(0) != 0) {
                        chain.proceed(ZERO_INT_ONE_ARG)
                    } else {
                        chain.proceed()
                    }
                })
            }

            HookLog.i(TAG, "Installed Fluid Cloud status bar scale + left overflow-dot + right avoidance & battery lock")
        }.onFailure {
            HookLog.w(TAG, "Fluid Cloud status bar avoidance hook skipped", it)
        }
    }

    /**
     * Native Lockscreen Media Card + EvoX Waveform Seekbar:
     * 1. Suppresses ColorOS Fluid Cloud lockscreen media capsule (`MediaSeedlingControlExImpl`) when AOSP Media is enabled.
     * 2. Attaches & preserves `KeyguardMediaController`'s native Compose media card in `singlePaneContainer` with 28dp corners.
     * 3. Honors `PrefKeys.AOSP_MEDIA_WAVEFORM` on `SquigglyProgress` and Compose `MediaKt` seekbar tracks.
     */
    private fun installNativeLockscreenMediaAndWaveformFix(loader: ClassLoader) {
        runCatching {
            // 1. Suppress ColorOS black Lockscreen media player (com.oplus.media.MediaSeedlingControlExImpl + OplusCustomRowControllerManager + MediaSeedling UMS lockscreen)
            listOf(
                "com.oplus.media.MediaSeedlingControlExImpl",
                "com.oplus.systemui.media.seedling.MediaSeedlingControlExImpl",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.let { seedlingExClass ->
                    seedlingExClass.declaredMethods.filter {
                        (it.name == "isSupportMediaSeedlingOnNotification" || it.name == "hasVisibleOplusSeedlingCard") &&
                            it.returnType == Boolean::class.javaPrimitiveType
                    }.forEach { method ->
                        deoptimizeSafe(method)
                        ModuleRuntime.hookFast("panels:cos17-suppress-media-seedling:${method.name}", method, XposedInterface.Hooker { chain ->
                            if (AospPanelsBridge.isPanelFeatureEnabled("media")) false else chain.proceed()
                        })
                    }
                    seedlingExClass.declaredMethods.firstOrNull {
                        it.name == "setMediaSeedlingItemRowVisibility" && it.parameterCount == 1
                    }?.let { method ->
                        deoptimizeSafe(method)
                        ModuleRuntime.hookFast("panels:cos17-suppress-media-seedling-vis", method, XposedInterface.Hooker { chain ->
                            if (AospPanelsBridge.isPanelFeatureEnabled("media") && chain.getArg(0) != false) {
                                chain.proceed(FALSE_ONE_ARG)
                            } else {
                                chain.proceed()
                            }
                        })
                    }
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "setMediaControllerVisibility" && it.parameterCount == 1
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-suppress-custom-media-row", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isPanelFeatureEnabled("media") && chain.getArg(0) != false) {
                        chain.proceed(FALSE_ONE_ARG)
                    } else {
                        chain.proceed()
                    }
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.media.seedling.MediaSeedling",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "setUmsSeedlingShowOnLockScreen" && it.parameterCount == 1
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-suppress-ums-ls-media", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isPanelFeatureEnabled("media") && chain.getArg(0) != false) {
                        chain.proceed(FALSE_ONE_ARG)
                    } else {
                        chain.proceed()
                    }
                })
            }

            // 2. Mount KeyguardMediaController's dedicated Android 17 ComposeView (Media$Location.LOCKSCREEN) into singlePaneContainer
            Reflect.findClassIfExists(
                "com.android.systemui.media.controls.ui.controller.KeyguardMediaController",
                loader
            )?.let { kgMediaClass ->
                val lastZeroHeightDiagAt = Collections.synchronizedMap(WeakHashMap<Any, Long>())
                val lastMediaVmRef = java.util.concurrent.atomic.AtomicReference<java.lang.ref.WeakReference<Any>?>(null)
                val mediaRepoCls = Reflect.findClassIfExists(
                    "com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl",
                    loader
                )
                mediaRepoCls?.declaredMethods?.firstOrNull {
                    it.name == "getAllowMediaOnLockscreen" && it.parameterCount == 0
                }?.let { allowLsMethod ->
                    deoptimizeSafe(allowLsMethod)
                    ModuleRuntime.hookFast("panels:cos17-media-repo-allow-ls", allowLsMethod, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isPanelFeatureEnabled("media")) return@Hooker chain.proceed()
                        val res = chain.proceed()
                        if (res == false) {
                            val ctx = AospPanelsBridge.hostApplicationContext()
                            val explicitOff = ctx != null && runCatching {
                                android.provider.Settings.Secure.getInt(ctx.contentResolver, "media_controls_lock_screen", 1) == 0
                            }.getOrDefault(false)
                            if (!explicitOff) return@Hooker true
                        }
                        res
                    })
                }
                Reflect.findClassIfExists(
                    "com.android.systemui.media.remedia.ui.compose.MediaKt",
                    loader
                )?.declaredMethods?.filter { it.name == "CardCarousel" || it.name == "Media" }?.forEach { m ->
                    deoptimizeSafe(m)
                }
                Reflect.findClassIfExists(
                    "com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel",
                    loader
                )?.let { mediaVmCls ->
                    val interactorField = findFieldInHierarchy(mediaVmCls, "interactor")
                    mediaVmCls.declaredMethods.firstOrNull {
                        it.name == "isCarouselVisible" && it.parameterCount == 0
                    }?.let { isVisMethod ->
                        deoptimizeSafe(isVisMethod)
                        ModuleRuntime.hookFast("panels:cos17-media-vm-carousel-vis", isVisMethod, XposedInterface.Hooker { chain ->
                            val vm = chain.thisObject
                            if (vm != null) {
                                lastMediaVmRef.set(java.lang.ref.WeakReference(vm))
                            }
                            if (!AospPanelsBridge.isPanelFeatureEnabled("media")) return@Hooker chain.proceed()
                            val res = chain.proceed()
                            if (res == false) {
                                val interactor = runCatching { if (vm != null) interactorField?.get(vm) else null }.getOrNull()
                                val hasAny = runCatching {
                                    interactor?.let { cachedPublicMethod(it.javaClass, "getHasAnyMedia", 0)?.invoke(it) as? Boolean }
                                }.getOrNull() ?: false
                                if (hasAny) {
                                    val ctx = AospPanelsBridge.hostApplicationContext()
                                    val explicitOff = ctx != null && runCatching {
                                        android.provider.Settings.Secure.getInt(ctx.contentResolver, "media_controls_lock_screen", 1) == 0
                                    }.getOrDefault(false)
                                    if (!explicitOff) return@Hooker true
                                }
                            }
                            res
                        })
                    }
                }
                val trackedControllers = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<Any, Boolean>()))
                val layoutWatchedComposeViews = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
                val lastRecomposeRecoveryAt = Collections.synchronizedMap(WeakHashMap<View, Long>())
                val refreshPosMethod = kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "refreshMediaPosition" && it.parameterCount == 1
                }?.apply { isAccessible = true }
                val setVisibleMethod = kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "setVisible" && it.parameterCount == 1
                }?.apply { isAccessible = true }
                val setVisibility2Method = kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "setVisibility" && it.parameterCount == 2
                }?.apply { isAccessible = true }
                val getFullShadeProgressMethod = kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "getFullShadeTransitionProgress" && it.parameterCount == 0
                }?.apply { isAccessible = true }
                val setFullShadeProgressMethod = kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "setFullShadeTransitionProgress" && it.parameterCount == 1
                }?.apply { isAccessible = true }
                val setComposeContentMethod = kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "setComposeContent" && it.parameterCount == 1
                }?.apply { isAccessible = true }
                val setCompositionStrategyMethod = Reflect.findClassIfExists(
                    "androidx.compose.ui.platform.AbstractComposeView",
                    loader
                )?.declaredMethods?.firstOrNull {
                    it.name == "setViewCompositionStrategy" && it.parameterCount == 1
                }?.apply { isAccessible = true }
                val disposeOnTreeDestroyedInstance = runCatching {
                    Reflect.findClassIfExists(
                        "androidx.compose.ui.platform.ViewCompositionStrategy\$DisposeOnViewTreeLifecycleDestroyed",
                        loader
                    )?.getField("INSTANCE")?.get(null)
                }.getOrNull()

                fun notifyLockscreenNotificationListUpdated() {
                    runCatching {
                        val depExCls = Reflect.findClassIfExists("com.android.systemui.DependencyEx", loader)
                        val sDep = depExCls?.getField("sDependency")?.get(null)
                        val lsDispCls = Reflect.findClassIfExists("com.android.systemui.statusbar.LockScreenNotificationDispatcher", loader)
                        if (sDep != null && lsDispCls != null) {
                            val disp = cachedPublicMethod(sDep.javaClass, "getDependency", 1)?.invoke(sDep, lsDispCls)
                            disp?.let { cachedPublicMethod(it.javaClass, "updateNotificationListOnKg", 0)?.invoke(it) }
                        }
                    }
                }

                fun syncMediaContainerMeasuredHeight(container: ViewGroup, targetH: Int) {
                    if (targetH <= 0 || container.visibility != View.VISIBLE) return
                    runCatching {
                        val curActual = (cachedPublicMethod(container.javaClass, "getActualHeight", 0)?.invoke(container) as? Number)?.toInt() ?: -1
                        if (curActual != targetH) {
                            val setActual2 = cachedPublicMethod(container.javaClass, "setActualHeight", 2)
                            if (setActual2 != null) {
                                setActual2.invoke(container, targetH, true)
                            } else {
                                cachedPublicMethod(container.javaClass, "setActualHeight", 1)?.invoke(container, targetH)
                            }
                            cachedPublicMethod(container.javaClass, "setClipHeight", 1)?.invoke(container, targetH)
                        }
                        if (container.height != targetH) {
                            container.post {
                                if (container.visibility == View.VISIBLE && container.height != targetH) {
                                    container.requestLayout()
                                    (container.parent as? View)?.requestLayout()
                                    notifyLockscreenNotificationListUpdated()
                                }
                            }
                        }
                    }
                }

                AospPanelsBridge.setLockscreenMediaRefreshCallback {
                    val snapshot = synchronized(trackedControllers) { trackedControllers.toList() }
                    snapshot.forEach { ctrl ->
                        runCatching { refreshPosMethod?.invoke(ctrl, "bridge-sync") }
                    }
                }

                val applyRounded28 = { v: View ->
                    val r = dp(v, 28f).toFloat()
                    v.clipToOutline = true
                    v.outlineProvider = object : ViewOutlineProvider() {
                        override fun getOutline(view: View, outline: Outline) {
                            outline.setRoundRect(0, 0, view.width.coerceAtLeast(1), view.height.coerceAtLeast(1), r)
                        }
                    }
                }

                fun ensureComposeMediaMounted(ctrl: Any) {
                    AospPanelsBridge.ensureMediaBridgeStarted()
                    val useSplit = (findFieldInHierarchy(ctrl.javaClass, "useSplitShade")?.getBoolean(ctrl)) ?: false
                    val singlePane = getObjectFieldInHierarchy(ctrl, "singlePaneContainer") as? ViewGroup
                    val splitPane = getObjectFieldInHierarchy(ctrl, "splitShadeContainer") as? ViewGroup
                    val targetContainer = if (useSplit) splitPane else singlePane
                    val inactiveContainer = if (useSplit) singlePane else splitPane
                    val composeView = getObjectFieldInHierarchy(ctrl, "composeView") as? View ?: return
                    if (layoutWatchedComposeViews.add(composeView)) {
                        if (disposeOnTreeDestroyedInstance != null) {
                            runCatching { setCompositionStrategyMethod?.invoke(composeView, disposeOnTreeDestroyedInstance) }
                        }
                        composeView.addOnLayoutChangeListener { v, _, top, _, bottom, _, oldTop, _, oldBottom ->
                            val newH = bottom - top
                            val oldH = oldBottom - oldTop
                            if (newH > 0 && newH != oldH) {
                                (v.parent as? ViewGroup)?.let { parentContainer ->
                                    syncMediaContainerMeasuredHeight(parentContainer, newH)
                                }
                            }
                        }
                    }
                    if (inactiveContainer != null && inactiveContainer.childCount > 0) {
                        inactiveContainer.removeAllViews()
                    }
                    if (targetContainer != null) {
                        val prevParent = composeView.parent as? ViewGroup
                        val reparentedFromOldContainer = prevParent != null && prevParent !== targetContainer
                        if (composeView.parent !== targetContainer || targetContainer.childCount != 1) {
                            prevParent?.removeView(composeView)
                            targetContainer.removeAllViews()
                            targetContainer.addView(
                                composeView,
                                ViewGroup.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                ),
                            )
                            if (reparentedFromOldContainer) {
                                // Re-bind Compose content after MediaContainerView replacement so transient detach
                                // never leaves AndroidComposeView stuck at 0px height.
                                composeView.post {
                                    runCatching {
                                        setComposeContentMethod?.invoke(ctrl, composeView)
                                        composeView.requestLayout()
                                        targetContainer.requestLayout()
                                        notifyLockscreenNotificationListUpdated()
                                    }
                                }
                            }
                        }
                        applyRounded28(composeView)
                        cachedPublicMethod(targetContainer.javaClass, "setCornerRadius", 1)?.invoke(
                            targetContainer,
                            dp(composeView, 28f).toFloat(),
                        )
                        if (composeView.visibility != View.VISIBLE) {
                            composeView.visibility = View.VISIBLE
                        }
                        val measuredComposeH = composeView.measuredHeight.coerceAtLeast(composeView.height)
                        if (measuredComposeH > 0 && targetContainer.visibility == View.VISIBLE) {
                            syncMediaContainerMeasuredHeight(targetContainer, measuredComposeH)
                        }
                    }
                }

                kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "reattachHostView" && it.parameterCount == 0
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-kg-media-reattach", method, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject ?: return@Hooker chain.proceed()
                        trackedControllers.add(ctrl)
                        if (AospPanelsBridge.isPanelFeatureEnabled("media")) {
                            runCatching { ensureComposeMediaMounted(ctrl) }
                            null
                        } else {
                            chain.proceed()
                        }
                    })
                }

                val zeroFArg = arrayOf<Any?>(0f)
                setFullShadeProgressMethod?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-kg-media-fullshade-prog", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isPanelFeatureEnabled("media")) {
                            val ctrl = chain.thisObject
                            val reqProg = (chain.getArg(0) as? Number)?.toFloat() ?: 0f
                            if (ctrl != null && reqProg > 0.001f && AospPanelsBridge.currentQsExpansionFraction() <= 0.01f) {
                                val sbCtrl = getObjectFieldInHierarchy(ctrl, "statusBarStateController")
                                val sbState = (sbCtrl?.let { cachedPublicMethod(it.javaClass, "getState", 0)?.invoke(it) as? Number })?.toInt() ?: 0
                                if (sbState == 2 || (sbState == 1 && !latestLsAnimatingToExpand && !latestLsCenterActive)) {
                                    return@Hooker chain.proceed(zeroFArg)
                                }
                            }
                        }
                        chain.proceed()
                    })
                }

                kgMediaClass.declaredMethods.filter {
                    it.name == "attachSinglePaneContainer" ||
                        it.name == "attachSplitShadeContainer" ||
                        it.name == "setUseSplitShade" ||
                        it.name == "refreshMediaPosition"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    val isRefresh = method.name == "refreshMediaPosition"
                    ModuleRuntime.hookFast("panels:cos17-kg-media:${method.name}", method, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject
                        if (ctrl != null) {
                            trackedControllers.add(ctrl)
                            if (AospPanelsBridge.isPanelFeatureEnabled("media")) {
                                AospPanelsBridge.ensureMediaBridgeStarted()
                            }
                        }
                        if (isRefresh && ctrl != null && AospPanelsBridge.isPanelFeatureEnabled("media")) {
                            runCatching {
                                ensureComposeMediaMounted(ctrl)
                                val sbCtrl = getObjectFieldInHierarchy(ctrl, "statusBarStateController")
                                val sbState = (sbCtrl?.let { cachedPublicMethod(it.javaClass, "getState", 0)?.invoke(it) as? Number })?.toInt() ?: 0
                                val isDozing = (sbCtrl?.let { cachedPublicMethod(it.javaClass, "isDozing", 0)?.invoke(it) as? Boolean }) ?: false
                                val bypassCtrl = getObjectFieldInHierarchy(ctrl, "bypassController")
                                val bypass = (bypassCtrl?.let { cachedPublicMethod(it.javaClass, "getBypassEnabled", 0)?.invoke(it) as? Boolean }) ?: false
                                val ctx = AospPanelsBridge.hostApplicationContext()
                                val explicitOff = ctx != null && runCatching {
                                    android.provider.Settings.Secure.getInt(ctx.contentResolver, "media_controls_lock_screen", 1) == 0
                                }.getOrDefault(false)
                                val allowLs = !explicitOff
                                val useSplit = (findFieldInHierarchy(ctrl.javaClass, "useSplitShade")?.getBoolean(ctrl)) ?: false
                                val onKgState = (sbState == 1 || sbState == 2) && (!useSplit || !isDozing) && !bypass && allowLs
                                val qsCollapsed = AospPanelsBridge.currentQsExpansionFraction() <= 0.01f
                                if (qsCollapsed && (sbState == 2 || (sbState == 1 && !latestLsAnimatingToExpand && !latestLsCenterActive))) {
                                    val staleProg = (runCatching { getFullShadeProgressMethod?.invoke(ctrl) }.getOrNull() as? Number)?.toFloat() ?: 0f
                                    if (staleProg > 0.001f) {
                                        runCatching { setFullShadeProgressMethod?.invoke(ctrl, 0f) }
                                    }
                                }
                                val hostVis = (getObjectFieldInHierarchy(ctrl, "mediaHost")?.let {
                                    cachedPublicMethod(it.javaClass, "getVisible", 0)?.invoke(it) as? Boolean
                                }) ?: false
                                val hasMedia = AospPanelsBridge.hasActiveBridgedMedia() || hostVis
                                val shouldShow = onKgState && hasMedia
                                val curVis = (cachedPublicMethod(ctrl.javaClass, "getVisible", 0)?.invoke(ctrl) as? Boolean) ?: false
                                val singlePane = getObjectFieldInHierarchy(ctrl, "singlePaneContainer") as? ViewGroup
                                val splitPane = getObjectFieldInHierarchy(ctrl, "splitShadeContainer") as? ViewGroup
                                val activePane = if (useSplit) splitPane else singlePane
                                val inactivePane = if (useSplit) singlePane else splitPane
                                // Hide OPlus seedling row so it never competes with AOSP Compose media card
                                runCatching {
                                    val seedling = getObjectFieldInHierarchy(ctrl, "mediaSeedlingControlEx")
                                    if (seedling != null) {
                                        cachedPublicMethod(seedling.javaClass, "setMediaSeedlingItemRowVisibility", 1)?.invoke(seedling, false)
                                    }
                                }
                                var visChanged = false
                                if (curVis != shouldShow) {
                                    setVisibleMethod?.invoke(ctrl, shouldShow)
                                    visChanged = true
                                }
                                if (shouldShow) {
                                    if (activePane?.visibility != View.VISIBLE) {
                                        setVisibility2Method?.invoke(ctrl, View.VISIBLE, activePane)
                                        if (activePane != null && activePane.visibility != View.VISIBLE) {
                                            activePane.visibility = View.VISIBLE
                                        }
                                        visChanged = true
                                    }
                                    if (inactivePane != null && inactivePane.visibility != View.GONE) {
                                        setVisibility2Method?.invoke(ctrl, View.GONE, inactivePane)
                                        visChanged = true
                                    }
                                    if (activePane != null && activePane.alpha < 1f && !isDozing) {
                                        activePane.alpha = 1f
                                    }
                                    val cv = getObjectFieldInHierarchy(ctrl, "composeView") as? View
                                    if (cv != null && !isDozing && cv.alpha < 1f) cv.alpha = 1f
                                    if (activePane != null && (activePane.height <= 0 || (cv != null && cv.height <= 0))) {
                                        val cvGroup = cv as? ViewGroup
                                        val cvKids = cvGroup?.childCount ?: 0
                                        val nowDiag = android.os.SystemClock.uptimeMillis()
                                        val prevDiag = lastZeroHeightDiagAt[ctrl] ?: 0L
                                        if (nowDiag - prevDiag >= 2000L) {
                                            lastZeroHeightDiagAt[ctrl] = nowDiag
                                            val cvChild0 = cvGroup?.getChildAt(0)
                                            val vm = lastMediaVmRef.get()?.get()
                                            val vmVis = runCatching { vm?.let { cachedPublicMethod(it.javaClass, "isCarouselVisible", 0)?.invoke(it) } }.getOrNull()
                                            val vmCards = runCatching { (vm?.let { cachedPublicMethod(it.javaClass, "getCards", 0)?.invoke(it) } as? Collection<*>)?.size ?: -1 }.getOrDefault(-1)
                                            val interactor = runCatching { vm?.let { getObjectFieldInHierarchy(it, "interactor") } }.getOrNull()
                                            val hasAny = runCatching { interactor?.let { cachedPublicMethod(it.javaClass, "getHasAnyMedia", 0)?.invoke(it) } }.getOrNull()
                                            val hasAct = runCatching { interactor?.let { cachedPublicMethod(it.javaClass, "getHasActiveMedia", 0)?.invoke(it) } }.getOrNull()
                                            HookLog.i(
                                                TAG,
                                                "KgMedia 0px diag: paneH=${activePane.height} paneMeasH=${activePane.measuredHeight} paneW=${activePane.width} " +
                                                    "cvAttached=${cv?.isAttachedToWindow} cvH=${cv?.height}/${cv?.measuredHeight} cvKids=$cvKids " +
                                                    "kid0=${cvChild0?.javaClass?.simpleName}:${cvChild0?.height}/${cvChild0?.measuredHeight} " +
                                                    "vmVis=$vmVis vmCards=$vmCards hasAny=$hasAny hasAct=$hasAct bridged=${AospPanelsBridge.hasActiveBridgedMedia()} hostVis=$hostVis"
                                            )
                                        }
                                        if (cv != null && cv.isAttachedToWindow) {
                                            val now = android.os.SystemClock.uptimeMillis()
                                            val prevAt = lastRecomposeRecoveryAt[cv] ?: 0L
                                            if (now - prevAt >= 1500L) {
                                                lastRecomposeRecoveryAt[cv] = now
                                                cv.post {
                                                    runCatching {
                                                        if (cvKids == 0) {
                                                            setComposeContentMethod?.invoke(ctrl, cv)
                                                        } else if (activePane.width > 0) {
                                                            cv.measure(
                                                                View.MeasureSpec.makeMeasureSpec(activePane.width, View.MeasureSpec.EXACTLY),
                                                                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
                                                            )
                                                            if (cv.measuredHeight > 0) {
                                                                syncMediaContainerMeasuredHeight(activePane, cv.measuredHeight)
                                                            }
                                                        }
                                                        cv.requestLayout()
                                                        activePane.requestLayout()
                                                        notifyLockscreenNotificationListUpdated()
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (splitPane != null && splitPane.visibility != View.GONE) {
                                        setVisibility2Method?.invoke(ctrl, View.GONE, splitPane)
                                        visChanged = true
                                    }
                                    if (singlePane != null && singlePane.visibility != View.GONE) {
                                        setVisibility2Method?.invoke(ctrl, View.GONE, singlePane)
                                        visChanged = true
                                    }
                                }
                                runCatching {
                                    findFieldInHierarchy(ctrl.javaClass, "lastUsedStatusBarState")?.setInt(ctrl, sbState)
                                }
                                if (visChanged) {
                                    notifyLockscreenNotificationListUpdated()
                                }
                            }
                            return@Hooker null
                        }
                        val res = chain.proceed()
                        if (ctrl != null && AospPanelsBridge.isPanelFeatureEnabled("media")) {
                            runCatching { ensureComposeMediaMounted(ctrl) }
                        }
                        res
                    })
                }

                kgMediaClass.declaredMethods.firstOrNull {
                    it.name == "isWithinMediaViewBounds" && it.parameterCount == 2
                }?.let { method ->
                    deoptimizeSafe(method)
                    val tmpMediaLoc = IntArray(2)
                    val getVisMethod = cachedPublicMethod(kgMediaClass, "getVisible", 0)
                    val useSplitField = findFieldInHierarchy(kgMediaClass, "useSplitShade")
                    val splitContainerField = findFieldInHierarchy(kgMediaClass, "splitShadeContainer")
                    val singleContainerField = findFieldInHierarchy(kgMediaClass, "singlePaneContainer")
                    ModuleRuntime.hookFast("panels:cos17-kg-media-bounds", method, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject ?: return@Hooker chain.proceed()
                        if (!AospPanelsBridge.isPanelFeatureEnabled("media")) return@Hooker chain.proceed()
                        val vis = (runCatching { getVisMethod?.invoke(ctrl) as? Boolean }.getOrNull()) ?: false
                        if (!vis) return@Hooker false
                        val useSplit = (runCatching { useSplitField?.getBoolean(ctrl) }.getOrNull()) ?: false
                        val container = (runCatching {
                            if (useSplit) splitContainerField?.get(ctrl) else singleContainerField?.get(ctrl)
                        }.getOrNull()) as? View
                            ?: return@Hooker chain.proceed()
                        if (!container.isAttachedToWindow || container.visibility != View.VISIBLE || container.width <= 0 || container.height <= 0) {
                            return@Hooker false
                        }
                        val x = (chain.getArg(0) as? Number)?.toInt() ?: return@Hooker false
                        val y = (chain.getArg(1) as? Number)?.toInt() ?: return@Hooker false
                        container.getLocationOnScreen(tmpMediaLoc)
                        x >= tmpMediaLoc[0] && x <= tmpMediaLoc[0] + container.width && y >= tmpMediaLoc[1] && y <= tmpMediaLoc[1] + container.height
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.media.controls.ui.drawable.SquigglyProgress",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "setAnimate" && it.parameterCount == 1
            }?.let { method ->
                val falseArg = arrayOf<Any?>(false)
                ModuleRuntime.hookFast("panels:cos17-media-squiggly-toggle", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isMediaWaveformEnabled() && chain.getArg(0) != false) {
                        chain.proceed(falseArg)
                    } else {
                        chain.proceed()
                    }
                })
            }

            val composeModifierClass = Reflect.findClassIfExists("androidx.compose.ui.Modifier", loader)
            val composeSizeKtClass = Reflect.findClassIfExists("androidx.compose.foundation.layout.SizeKt", loader)
            val composeRequiredHeightMethod = runCatching {
                if (composeModifierClass != null && composeSizeKtClass != null) {
                    (composeSizeKtClass.declaredMethods.firstOrNull {
                        it.name.startsWith("requiredHeight-") &&
                            it.parameterCount == 2 &&
                            it.parameterTypes[0] == composeModifierClass &&
                            it.parameterTypes[1] == Float::class.javaPrimitiveType
                    } ?: composeSizeKtClass.declaredMethods.firstOrNull {
                        it.name.startsWith("height-") &&
                            it.parameterCount == 2 &&
                            it.parameterTypes[0] == composeModifierClass &&
                            it.parameterTypes[1] == Float::class.javaPrimitiveType
                    })?.apply { isAccessible = true }
                } else null
            }.getOrNull()

            Reflect.findClassIfExists(
                "com.android.systemui.media.remedia.ui.compose.MediaKt",
                loader
            )?.declaredMethods?.filter {
                it.name.contains("SeekBarTrack", ignoreCase = true) || it.name.contains("Squiggly", ignoreCase = true)
            }?.forEach { method ->
                val boolIdx = method.parameterTypes.indexOfFirst { it == Boolean::class.javaPrimitiveType }
                val modIdx = if (composeModifierClass != null) method.parameterTypes.indexOfFirst { it == composeModifierClass } else -1
                if (boolIdx >= 0) {
                    ModuleRuntime.hookFast("panels:cos17-media-compose-wave:${method.name}", method, XposedInterface.Hooker { chain ->
                        val rawArgs = chain.args
                        if (!AospPanelsBridge.isMediaWaveformEnabled()) {
                            if (rawArgs.getOrNull(boolIdx) == false) return@Hooker chain.proceed()
                            val args = rawArgs.toTypedArray()
                            args[boolIdx] = false
                            chain.proceed(args)
                        } else {
                            val needForceWave = (rawArgs.getOrNull(boolIdx) as? Boolean) != true && AospPanelsBridge.isAnyMediaCurrentlyPlaying()
                            val tallerMod = if (modIdx >= 0 && composeRequiredHeightMethod != null) {
                                rawArgs.getOrNull(modIdx)?.let { origMod ->
                                    runCatching { composeRequiredHeightMethod.invoke(null, origMod, 36.0f) }.getOrNull()
                                }
                            } else null
                            if (needForceWave || tallerMod != null) {
                                val args = rawArgs.toTypedArray()
                                if (needForceWave) args[boolIdx] = true
                                if (tallerMod != null) args[modIdx] = tallerMod
                                chain.proceed(args)
                            } else {
                                chain.proceed()
                            }
                        }
                    })
                }
            }

            // P0-2 / P0-3 single-owner convergence: removed duplicate updateBackgroundForGroupState
            // hook (owned by panels:cos17-enr-group-bg-state) and duplicate OplusCustomRow.dispatchDraw
            // clip hook (owned by FluidCardClip).

            // Item 16: Evolution X (marble) WaveformSeekBar filled wave crest + 16dp circular thumb on Compose MediaKt
            runCatching {
                val installEvoXWaveformAndCustomRowFixes = true
                val mediaKtClass = Reflect.findClassIfExists(
                    "com.android.systemui.media.remedia.ui.compose.MediaKt",
                    loader
                )
                val sliderColorsClass = Reflect.findClassIfExists("androidx.compose.material3.SliderColors", loader)
                val sliderStateClass = Reflect.findClassIfExists("androidx.compose.material3.SliderState", loader)
                val colorKtClass = Reflect.findClassIfExists("androidx.compose.ui.graphics.ColorKt", loader)
                val toArgbMethod = colorKtClass?.declaredMethods?.firstOrNull {
                    it.name.startsWith("toArgb") && it.parameterCount == 1 && it.parameterTypes[0] == Long::class.javaPrimitiveType
                }?.apply { isAccessible = true }
                val thumbColorField = runCatching {
                    sliderColorsClass?.getDeclaredField("thumbColor")?.apply { isAccessible = true }
                }.getOrNull()
                val activeTrackField = runCatching {
                    sliderColorsClass?.getDeclaredField("activeTrackColor")?.apply { isAccessible = true }
                }.getOrNull()
                val inactiveTrackField = runCatching {
                    sliderColorsClass?.getDeclaredField("inactiveTrackColor")?.apply { isAccessible = true }
                }.getOrNull()

                // Capture MediaColorScheme.primary (matching Play/Pause pill background 1:1 on marble!)
                val latestMediaPrimaryArgb = java.util.concurrent.atomic.AtomicInteger(0)
                Reflect.findClassIfExists(
                    "com.android.systemui.media.remedia.shared.model.MediaColorScheme",
                    loader
                )?.let { schemeCls ->
                    val primaryField = schemeCls.declaredFields.firstOrNull {
                        it.name.contains("primary", ignoreCase = true) && !it.name.contains("onPrimary", ignoreCase = true) &&
                            it.type == Long::class.javaPrimitiveType
                    }?.apply { isAccessible = true }
                    if (primaryField != null && toArgbMethod != null) {
                        schemeCls.declaredConstructors.forEachIndexed { cIdx, ctor ->
                            ModuleRuntime.hookFast("panels:cos17-media-scheme-ctor:$cIdx", ctor, XposedInterface.Hooker { chain ->
                                val res = chain.proceed()
                                val self = chain.thisObject
                                if (self != null) {
                                    runCatching {
                                        val argb = toArgbMethod.invoke(null, primaryField.getLong(self)) as? Int
                                        if (argb != null && Color.alpha(argb) > 40) {
                                            latestMediaPrimaryArgb.set(argb)
                                        }
                                    }
                                }
                                res
                            })
                        }
                        schemeCls.declaredMethods.firstOrNull {
                            it.name.startsWith("getPrimary") && it.parameterCount == 0 && it.returnType == Long::class.javaPrimitiveType
                        }?.let { gm ->
                            ModuleRuntime.hookFast("panels:cos17-media-scheme-get-primary", gm, XposedInterface.Hooker { chain ->
                                val res = chain.proceed()
                                val packed = res as? Long
                                if (packed != null) {
                                    runCatching {
                                        val argb = toArgbMethod.invoke(null, packed) as? Int
                                        if (argb != null && Color.alpha(argb) > 40) {
                                            latestMediaPrimaryArgb.set(argb)
                                        }
                                    }
                                }
                                res
                            })
                        }
                    }
                }

                // Hide default 4dp x 16dp vertical stick thumb when EvoX waveform is active
                val transparentThumbCache = ConcurrentHashMap<Any, Any>()
                mediaKtClass?.declaredMethods?.filter {
                    it.name.startsWith("SeekBarThumb") && sliderColorsClass != null && it.parameterTypes.contains(sliderColorsClass)
                }?.forEach { m ->
                    val colorsIdx = m.parameterTypes.indexOfFirst { it == sliderColorsClass }
                    ModuleRuntime.hookFast("panels:cos17-evox-hide-stick-thumb:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isMediaWaveformEnabled() || colorsIdx < 0 || thumbColorField == null) {
                            return@Hooker chain.proceed()
                        }
                        val origColors = chain.getArg(colorsIdx) ?: return@Hooker chain.proceed()
                        val clonedColors = transparentThumbCache.getOrPut(origColors) {
                            runCatching {
                                val unsafeCls = Class.forName("sun.misc.Unsafe")
                                val unsafe = unsafeCls.getDeclaredField("theUnsafe").apply { isAccessible = true }.get(null)
                                val dst = unsafeCls.getMethod("allocateInstance", Class::class.java).invoke(unsafe, origColors.javaClass)
                                for (f in origColors.javaClass.declaredFields) {
                                    if (Modifier.isStatic(f.modifiers)) continue
                                    f.isAccessible = true
                                    f.set(dst, f.get(origColors))
                                }
                                thumbColorField.setLong(dst, 0L)
                                dst
                            }.getOrDefault(origColors)
                        }
                        val args = chain.args.toTypedArray()
                        args[colorsIdx] = clonedColors
                        chain.proceed(args)
                    })
                }

                // MediaKt waveform DrawBehind lambda is invoked via Function1.invoke interface dispatch — never deoptimize Compose CanvasKt.Canvas globally.

                if (sliderStateClass != null && sliderColorsClass != null && toArgbMethod != null) {
                    val composeStateGetValue = Reflect.findClassIfExists("androidx.compose.runtime.State", loader)
                        ?.declaredMethods?.firstOrNull { it.name == "getValue" && it.parameterCount == 0 }
                        ?.apply { isAccessible = true }
                    val dpFloatFields = ConcurrentHashMap<Class<*>, Field>()
                    val getSizeMethods = ConcurrentHashMap<Class<*>, Method>()
                    fun resolveGetSizeMethod(cls: Class<*>): Method? {
                        val existing = getSizeMethods[cls]
                        if (existing != null) return if (existing === NO_METHOD_SENTINEL) null else existing
                        val found = runCatching {
                            cls.methods.firstOrNull { it.name.startsWith("getSize") && it.parameterCount == 0 }
                                ?.apply { isAccessible = true }
                        }.getOrNull()
                        getSizeMethods[cls] = found ?: NO_METHOD_SENTINEL
                        return found
                    }
                    val sliderGetValueMethod = cachedPublicMethod(sliderStateClass, "getValue", 0)
                    val sliderGetRangeMethod = cachedPublicMethod(sliderStateClass, "getValueRange", 0)

                    val wavePath = Path()
                    val trackRect = RectF()
                    val bgTrackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
                    val waveFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
                    val thumbShadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        style = Paint.Style.FILL
                        color = 0x3C000000
                    }
                    val thumbPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        style = Paint.Style.FILL
                        color = Color.WHITE
                    }
                    var lastThumbShadowDensity = -1f
                    val xsBuf = FloatArray(512)
                    val ysBuf = FloatArray(512)

                    for (idx in 0..90) {
                        val lamCls = Reflect.findClassIfExists(
                            "com.android.systemui.media.remedia.ui.compose.MediaKt\$\$ExternalSyntheticLambda$idx",
                            loader
                        ) ?: continue
                        val stateF = lamCls.declaredFields.firstOrNull { sliderStateClass.isAssignableFrom(it.type) }?.apply { isAccessible = true } ?: continue
                        val colorsF = lamCls.declaredFields.firstOrNull { sliderColorsClass.isAssignableFrom(it.type) }?.apply { isAccessible = true } ?: continue
                        val snapshotFields = lamCls.declaredFields
                            .filter { it != stateF && it != colorsF }
                            .onEach { it.isAccessible = true }
                            .toTypedArray()
                        val invokeM = lamCls.declaredMethods.firstOrNull { it.name == "invoke" && it.parameterCount == 1 } ?: continue
                        ModuleRuntime.hookFast("panels:cos17-evox-waveform-draw:$idx", invokeM, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isMediaWaveformEnabled()) return@Hooker chain.proceed()
                            val self = chain.thisObject ?: return@Hooker chain.proceed()
                            val drawScope = chain.getArg(0) ?: return@Hooker chain.proceed()
                            val drew = runCatching {
                                // Read captured Animatable & State<Dp> values so Compose registers snapshot reads while playing
                                var ampDp = -1f
                                for (f in snapshotFields) {
                                    val fv = f.get(self) ?: continue
                                    val fName = fv.javaClass.name
                                    if (fName.contains("Animatable")) {
                                        runCatching { cachedPublicMethod(fv.javaClass, "getValue", 0)?.invoke(fv) }
                                    } else if (composeStateGetValue != null && composeStateGetValue.declaringClass.isInstance(fv)) {
                                        val gv = runCatching { composeStateGetValue.invoke(fv) }.getOrNull()
                                        if (gv != null && cachedSimpleName(gv.javaClass) == "Dp") {
                                            val dpField = dpFloatFields.getOrPut(gv.javaClass) {
                                                gv.javaClass.declaredFields.first { it.type == Float::class.javaPrimitiveType }
                                                    .apply { isAccessible = true }
                                            }
                                            ampDp = dpField.getFloat(gv)
                                        } else if (gv is Number) {
                                            ampDp = gv.toFloat()
                                        }
                                    }
                                }
                                val playingNow = AospPanelsBridge.isAnyMediaCurrentlyPlaying()
                                if (ampDp <= 0.05f && playingNow) {
                                    ampDp = 3.0f
                                } else if (ampDp < 0f) {
                                    ampDp = 0f
                                }
                                val dsCls = drawScope.javaClass
                                val density = (cachedPublicMethod(dsCls, "getDensity", 0)?.invoke(drawScope) as? Number)?.toFloat()
                                    ?: (AospPanelsBridge.hostApplicationContext()?.resources?.displayMetrics?.density ?: 4f)
                                val drawCtx = cachedPublicMethod(dsCls, "getDrawContext", 0)?.invoke(drawScope) ?: return@runCatching false
                                val dcCls = drawCtx.javaClass
                                val composeCanvas = cachedPublicMethod(dcCls, "getCanvas", 0)?.invoke(drawCtx) ?: return@runCatching false
                                val nativeCanvas = (findFieldInHierarchy(composeCanvas.javaClass, "internalCanvas")?.get(composeCanvas) as? Canvas)
                                    ?: (cachedPublicMethod(composeCanvas.javaClass, "getNativeCanvas", 0)?.invoke(composeCanvas) as? Canvas)
                                    ?: return@runCatching false
                                val sizePacked = (resolveGetSizeMethod(dsCls)?.invoke(drawScope) as? Long)
                                    ?: (resolveGetSizeMethod(dcCls)?.invoke(drawCtx) as? Long)
                                val w = (sizePacked?.let { java.lang.Float.intBitsToFloat((it ushr 32).toInt()) }?.takeIf { it > 10f })
                                    ?: nativeCanvas.clipBounds.width().toFloat()
                                // In MediaKt.SeekBarTrack, Canvas height is 0.0f and AOSP draws centered around y = 0.0f (rawH * 0.5f)!
                                val h = sizePacked?.let { java.lang.Float.intBitsToFloat((it and 0xFFFFFFFFL).toInt()) }?.takeIf { it in 0f..240f } ?: 0f
                                if (w <= 4f) return@runCatching false

                                val sliderState = stateF.get(self) ?: return@runCatching false
                                val rawVal = ((sliderGetValueMethod ?: cachedPublicMethod(sliderState.javaClass, "getValue", 0))?.invoke(sliderState) as? Number)?.toFloat() ?: 0f
                                val rangeObj = (sliderGetRangeMethod ?: cachedPublicMethod(sliderState.javaClass, "getValueRange", 0))?.invoke(sliderState)
                                val minVal = (if (rangeObj != null) cachedPublicMethod(rangeObj.javaClass, "getStart", 0)?.invoke(rangeObj) as? Number else null)?.toFloat() ?: 0f
                                val maxVal = (if (rangeObj != null) cachedPublicMethod(rangeObj.javaClass, "getEndInclusive", 0)?.invoke(rangeObj) as? Number else null)?.toFloat() ?: 1f
                                val frac = if (maxVal > minVal) ((rawVal - minVal) / (maxVal - minVal)).coerceIn(0f, 1f) else 0f

                                val wavePrimaryColor = latestMediaPrimaryArgb.get().takeIf { Color.alpha(it) > 40 } ?: (
                                    AospPanelsBridge.hostApplicationContext()?.let { ctx ->
                                        runCatching { ctx.getColor(android.R.color.system_accent1_100) }.getOrNull()
                                    } ?: 0xFFD9E4F0.toInt()
                                )

                                // Exact 1:1 marble WaveformSeekBar geometry & colors:
                                // progressPaint = mediaColorScheme.primary (same as Play/Pause pill), backgroundPaint = primary @ alpha 77,
                                // thumbPaint = Color.WHITE (#FFFFFFFF) 8dp radius (16dp diameter) with 4dp shadow
                                val trackH = 6f * density
                                val cornerR = 8f * density
                                val thumbR = 8f * density
                                val waveH = 12f * density
                                val waveLen = 80f * density
                                val centerY = h * 0.5f
                                val f5 = centerY - trackH * 0.5f
                                val f6 = centerY + trackH * 0.5f
                                val progress = (w * frac).coerceIn(0f, w)

                                bgTrackPaint.color = Color.argb(77, Color.red(wavePrimaryColor), Color.green(wavePrimaryColor), Color.blue(wavePrimaryColor))
                                trackRect.set(0f, f5, w, f6)
                                nativeCanvas.drawRoundRect(trackRect, cornerR, cornerR, bgTrackPaint)

                                waveFillPaint.color = Color.argb(255, Color.red(wavePrimaryColor), Color.green(wavePrimaryColor), Color.blue(wavePrimaryColor))
                                val waveAmpMul = if (playingNow) maxOf((ampDp / 3f).coerceIn(0f, 1f), 1f) else (ampDp / 3f).coerceIn(0f, 1f)
                                val wavePhase = ((android.os.SystemClock.uptimeMillis() % 3500L).toFloat() / 3500f) * 6.2831855f

                                fun calcMarbleWaveY(px: Float, startX: Float, endX: Float, topY: Float, scale: Float): Float {
                                    val span = endX - startX
                                    if (span <= 0f) return topY
                                    val dx = px - startX
                                    val fSin = (kotlin.math.sin(((dx / waveLen) * 6.2831855f + wavePhase).toDouble()).toFloat() + 1f) * 0.5f
                                    val rem = endX - px
                                    val edge = waveLen * 0.4f
                                    val env = if (span < edge * 2f) {
                                        val t = dx / span
                                        (1f - t) * 4f * t
                                    } else if (dx < edge) {
                                        val t = dx / edge
                                        t * t * (3f - 2f * t)
                                    } else if (rem < edge) {
                                        val t = rem / edge
                                        t * t * (3f - 2f * t)
                                    } else {
                                        1f
                                    }
                                    return topY - (fSin * waveH * env.coerceIn(0f, 1f) * waveAmpMul * scale)
                                }

                                if (progress > 0.5f) {
                                    if (waveAmpMul > 0.01f) {
                                        wavePath.reset()
                                        val fCoerce = ((kotlin.math.sqrt((progress / (waveLen * 0.8f)).coerceIn(0f, 1f).toDouble()).toFloat() * 0.7f) + 0.3f).coerceIn(0.3f, 1f)
                                        val f10 = minOf(trackH * 0.5f, cornerR)
                                        val startArcX = f10
                                        wavePath.moveTo(startArcX, f6)
                                        trackRect.set(0f, f5, f10 * 2f, f6)
                                        wavePath.arcTo(trackRect, 90f, 90f, false)
                                        wavePath.quadTo(0f, f5, startArcX, calcMarbleWaveY(startArcX, startArcX, progress, f5, fCoerce))
                                        if (progress > startArcX) {
                                            val step = (2f * density).coerceAtLeast((progress - startArcX) / 240f)
                                            var count = 0
                                            var curX = startArcX
                                            while (curX <= progress && count < xsBuf.size - 1) {
                                                xsBuf[count] = curX
                                                ysBuf[count] = calcMarbleWaveY(curX, startArcX, progress, f5, fCoerce)
                                                count++
                                                curX += step
                                            }
                                            if (count == 0 || xsBuf[count - 1] < progress) {
                                                xsBuf[count] = progress
                                                ysBuf[count] = calcMarbleWaveY(progress, startArcX, progress, f5, fCoerce)
                                                count++
                                            }
                                            if (count < 2) {
                                                wavePath.lineTo(progress, f5)
                                            } else {
                                                for (i in 0 until count - 1) {
                                                    val p0x = xsBuf[if (i > 0) i - 1 else i]
                                                    val p0y = ysBuf[if (i > 0) i - 1 else i]
                                                    val p1x = xsBuf[i]
                                                    val p1y = ysBuf[i]
                                                    val p2x = xsBuf[i + 1]
                                                    val p2y = ysBuf[i + 1]
                                                    val i3 = if (i + 2 < count) i + 2 else i + 1
                                                    val p3x = xsBuf[i3]
                                                    val p3y = ysBuf[i3]
                                                    val c1x = p1x + ((p2x - p0x) * 0.5f) / 3f
                                                    val c1y = p1y + ((p2y - p0y) * 0.5f) / 3f
                                                    val c2x = p2x - ((p3x - p1x) * 0.5f) / 3f
                                                    val c2y = p2y - ((p3y - p1y) * 0.5f) / 3f
                                                    wavePath.cubicTo(c1x, c1y, c2x, c2y, p2x, p2y)
                                                }
                                            }
                                        }
                                        wavePath.lineTo(progress, f5)
                                        wavePath.lineTo(progress, f6)
                                        wavePath.close()
                                        nativeCanvas.drawPath(wavePath, waveFillPaint)
                                    } else {
                                        trackRect.set(0f, f5, progress, f6)
                                        nativeCanvas.drawRoundRect(trackRect, cornerR, cornerR, waveFillPaint)
                                    }
                                }

                                // Pure white 16dp circular thumb with drop shadow matching marble WaveformSeekBar lines 268-269
                                val thumbCx = progress
                                nativeCanvas.drawCircle(thumbCx, centerY + 2.0f * density, thumbR, thumbShadowPaint)
                                if (density != lastThumbShadowDensity) {
                                    lastThumbShadowDensity = density
                                    thumbPaint.setShadowLayer(4.0f * density, 0f, 2.0f * density, 0x50000000)
                                }
                                nativeCanvas.drawCircle(thumbCx, centerY, thumbR, thumbPaint)
                                true
                            }.getOrDefault(false)
                            if (drew) Unit else chain.proceed()
                        })
                    }
                }
            }

            HookLog.i(TAG, "Installed native Lockscreen Media Card & EvoX Waveform Seekbar hooks")
        }.onFailure {
            HookLog.w(TAG, "Native Lockscreen Media / Waveform hook skipped", it)
        }
    }

    /**
     * Fixes ColorOS 17 Lockscreen notification group expansion, card corner join continuity,
     * Y-axis spring convulsion, upward stack jump over the Lockscreen clock, and collapse bleed:
     * 1. Unifies `OplusStackStateAnimatorExImpl` & `ExtStateAnimSinkingParams$LevelParam` to a
     *    zero-delay critically-damped `OplusPhysicsInterpolator(0.0, 0.28, null)` and disables
     *    `OplusMergedAnimator` (`initMergedAnimator`), eliminating per-card index accordion tearing
     *    (`180-220px` gaps) and the `currProgress -> 0.0f` mid-flight Y snap-back reversal.
     * 2. Unblocks `OplusExpandableNotificationRowExImpl.shouldSkipExpandBtnOnClick()` on Lockscreen
     *    (where `isCapsuleState` or `disablePullStatusBar` previously ate `[3 v]` / `[v]` clicks) and
     *    routes collapsed `GroupSummary` body taps on Keyguard (and intent-null summaries anywhere)
     *    directly to `mExpandClickListener`.
     * 3. Forces `StackAlgorithmManager.canStayInPlaceOnExpand -> false` so expanding a card or group on
     *    Lockscreen never shifts the stack `+280px` up over the `16:13` clock on unblurred Keyguard, and
     *    preserves `GroupExpansionManager` / `isUserExpanded` across `animateLockscreenNotificationCenter(true)`
     *    while tracking `rawFraction` 1:1 for clean `KEYGUARD <-> SHADE_LOCKED` shelf & overflow transitions.
     */
    private fun installLockscreenGroupExpandAndMotionFix(loader: ClassLoader) {
        runCatching {
            val physInterpClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.OplusPhysicsInterpolator",
                loader
            )
            val physInterpCtor = physInterpClass?.declaredConstructors?.firstOrNull { ctor ->
                ctor.parameterCount == 3 &&
                    ctor.parameterTypes[0] == Double::class.javaPrimitiveType &&
                    ctor.parameterTypes[1] == Double::class.javaPrimitiveType
            }?.apply { isAccessible = true }

            fun newCohesiveInterpolator(): Any? =
                runCatching { physInterpCtor?.newInstance(0.0, 0.28, null) }.getOrNull()

            val animPropsClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.AnimationProperties",
                loader
            )
            val animDelayField = animPropsClass?.let { findFieldInHierarchy(it, "delay") }
            val setCustomInterpMethod = animPropsClass?.declaredMethods?.firstOrNull {
                it.name == "setCustomInterpolator" && it.parameterCount == 2
            }?.apply { isAccessible = true }

            val expViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableView",
                loader
            )
            val heightAndroidProperty: android.util.Property<*, *>? = runCatching {
                val hpObj = expViewClass?.getDeclaredField("HEIGHT_PROPERTY")?.apply { isAccessible = true }?.get(null)
                if (hpObj is android.util.Property<*, *>) {
                    hpObj
                } else if (hpObj != null) {
                    cachedPublicMethod(hpObj.javaClass, "getProperty", 0)?.invoke(hpObj) as? android.util.Property<*, *>
                } else null
            }.getOrNull()

            // 1. Cohesive zero-bounce stack motion without OplusMergedAnimator mid-flight reset or per-index stagger
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimSinkingParams\$LevelParam",
                loader
            )?.declaredMethods?.filter {
                it.name == "getSpringLevelInterpolator"
            }?.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-cohesive-level-spring:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    newCohesiveInterpolator() ?: chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.NotificationGroupSplitExImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "initGroupChildCustomDelay" || it.name == "getExpandGroupMaxDelay"
            }?.forEach { method ->
                val returnsLong = method.returnType == Long::class.javaPrimitiveType
                ModuleRuntime.hookFast("panels:cos17-no-group-stagger:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    if (returnsLong) 0L else null
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "updateGroupChildStateEx"
            }?.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-no-oplus-group-child-shrink-fade:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) null else chain.proceed()
                })
            }

            val oneFloatArgs = arrayOf<Any?>(1.0f)
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl",
                loader
            )?.let { evsExClass ->
                evsExClass.declaredMethods.firstOrNull {
                    it.name == "getGroupExpandContentAlpha" && it.parameterCount == 0
                }?.let { getter ->
                    ModuleRuntime.hookFast("panels:cos17-keep-group-content-alpha-get", getter, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) 1.0f else chain.proceed()
                    })
                }
                evsExClass.declaredMethods.firstOrNull {
                    it.name == "setGroupExpandContentAlpha" && it.parameterCount == 1
                }?.let { setter ->
                    ModuleRuntime.hookFast("panels:cos17-keep-group-content-alpha-set", setter, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) chain.proceed(oneFloatArgs) else chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer",
                loader
            )?.declaredMethods?.filter {
                it.name == "startAnimationToState" && it.parameterCount >= 1
            }?.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-cohesive-ncc-interp:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        val props = chain.getArg(0)
                        val interp = newCohesiveInterpolator()
                        if (props != null && interp != null && setCustomInterpMethod != null) {
                            runCatching { animDelayField?.setLong(props, 0L) }
                            runCatching { setCustomInterpMethod.invoke(props, View.TRANSLATION_Y, interp) }
                            if (heightAndroidProperty != null) {
                                runCatching { setCustomInterpMethod.invoke(props, heightAndroidProperty, interp) }
                            }
                        }
                    }
                    chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.OplusStackStateAnimatorExImpl",
                loader
            )?.let { ssaExClass ->
                ssaExClass.declaredMethods.filter {
                    it.name == "initMergedAnimator"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-disable-merged-animator:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) null else chain.proceed()
                    })
                }

                ssaExClass.declaredMethods.filter {
                    it.name == "calculateChildAnimationDelayEx" || it.name == "calculateChildAnimationDelayForStacked"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-stack-stagger:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) 0L else chain.proceed()
                    })
                }

                ssaExClass.declaredMethods.filter {
                    it.name == "initAnimationCustomInterpolator" && it.parameterCount == 4
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-cohesive-stack-interp", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            val props = chain.getArg(1)
                            val interp = newCohesiveInterpolator()
                            if (props != null && interp != null && setCustomInterpMethod != null) {
                                runCatching { animDelayField?.setLong(props, 0L) }
                                runCatching { setCustomInterpMethod.invoke(props, View.TRANSLATION_Y, interp) }
                                if (heightAndroidProperty != null) {
                                    runCatching { setCustomInterpMethod.invoke(props, heightAndroidProperty, interp) }
                                }
                            }
                        }
                        res
                    })
                }
            }

            // 2. Unblock [3 v] / [v] expand clicks & collapsed GroupSummary body taps on Lockscreen
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            )
            val isSummaryField = rowClass?.let { findFieldInHierarchy(it, "mIsSummaryWithChildren") }
            val isBundleField = rowClass?.let { findFieldInHierarchy(it, "mIsBundle") }
            val childrenExpandedField = rowClass?.let { findFieldInHierarchy(it, "mChildrenExpanded") }
            val expandClickListenerField = rowClass?.let { findFieldInHierarchy(it, "mExpandClickListener") }
            val onKeyguardField = rowClass?.let { findFieldInHierarchy(it, "mOnKeyguard") }
            val userExpandedField = rowClass?.let { findFieldInHierarchy(it, "mUserExpanded") }
            val setUserExpanded1Method = rowClass?.let { cachedPublicMethod(it, "setUserExpanded", 1) }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl",
                loader
            )?.let { rowExClass ->
                val getViewMethod = generateSequence<Class<*>>(rowExClass) { it.superclass }
                    .mapNotNull { c -> c.declaredMethods.firstOrNull { it.name == "getView" && it.parameterCount == 0 } }
                    .firstOrNull()?.apply { isAccessible = true }

                rowExClass.declaredMethods.filter {
                    it.name == "shouldSkipExpandBtnOnClick" && it.parameterCount == 0
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-unblock-expand-btn", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject ?: return@Hooker false
                        val row = runCatching { getViewMethod?.invoke(self) as? View }.getOrNull() ?: return@Hooker false
                        val isSummary = runCatching { isSummaryField?.getBoolean(row) == true }.getOrDefault(false)
                        if (isSummary) {
                            val children = runCatching {
                                cachedPublicMethod(row.javaClass, "getAttachedChildren", 0)?.invoke(row) as? Collection<*>
                            }.getOrNull()
                            if (children != null && children.size == 1) {
                                return@Hooker true
                            }
                        }
                        false
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.NotificationClicker",
                loader
            )?.let { clickerClass ->
                val isMenuVisMethod = clickerClass.declaredMethods.firstOrNull {
                    it.name == "isMenuVisible" && it.parameterCount == 1
                }?.apply { isAccessible = true }

                clickerClass.declaredMethods.filter {
                    it.name == "onClick" && it.parameterCount == 1
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-collapsed-group-body-expand", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val view = chain.getArg(0) as? View ?: return@Hooker chain.proceed()
                        if (rowClass == null || !rowClass.isInstance(view)) return@Hooker chain.proceed()
                        val isSummary = runCatching { isSummaryField?.getBoolean(view) == true }.getOrDefault(false)
                        val isBundle = runCatching { isBundleField?.getBoolean(view) == true }.getOrDefault(false)
                        val isExpanded = runCatching { childrenExpandedField?.getBoolean(view) == true }.getOrDefault(false)
                        if ((isSummary || isBundle) && !isExpanded) {
                            val menuVis = runCatching {
                                if (isMenuVisMethod != null && Modifier.isStatic(isMenuVisMethod.modifiers)) {
                                    isMenuVisMethod.invoke(null, view) as? Boolean
                                } else {
                                    val prov = cachedPublicMethod(view.javaClass, "getProvider", 0)?.invoke(view)
                                    if (prov != null) cachedPublicMethod(prov.javaClass, "isMenuVisible", 0)?.invoke(prov) as? Boolean else false
                                }
                            }.getOrNull() ?: false
                            val gutsVis = runCatching {
                                cachedPublicMethod(view.javaClass, "areGutsExposed", 0)?.invoke(view) as? Boolean
                            }.getOrNull() ?: false
                            if (!menuVis && !gutsVis) {
                                val rowOnKg = AospPanelsBridge.isRowOnKeyguard(view) ||
                                    runCatching { onKeyguardField?.getBoolean(view) == true }.getOrDefault(false) ||
                                    latestLsCenterActive
                                val sbn = extractNotificationSbn(view)
                                val notif = sbn?.notification
                                val hasLaunchIntent = notif != null && (notif.contentIntent != null || notif.fullScreenIntent != null)
                                if (rowOnKg || isBundle || !hasLaunchIntent) {
                                    val expandListener = runCatching {
                                        expandClickListenerField?.get(view) as? View.OnClickListener
                                    }.getOrNull()
                                    if (expandListener != null) {
                                        expandListener.onClick(view)
                                        return@Hooker null
                                    }
                                }
                            }
                        }
                        chain.proceed()
                    })
                }
            }

            // 3. Never stay in-place on Keyguard (shifting +280px over the 16:13 clock); always enter Locked Shade,
            //    force mMaxDisplayedNotifications = -1 on Frame 0 of Locked Shade expansion (so NotificationShelf
            //    does not hide row >= 2 until setState(2)), clamp updateViewWithShelf to the real bottom shelf
            //    when mStatusBarState == 1, and preserve the user's expanded group across animateLockscreenNotificationCenter(true)!
            val negOneArg = arrayOf<Any?>(-1)
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout",
                loader
            )?.declaredMethods?.filter {
                it.name == "setMaxDisplayedNotifications" && it.parameterCount == 1
            }?.forEach { method ->
                ModuleRuntime.hookFast("panels:cos17-ls-expand-unlimited-notifs", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        val cur = (chain.getArg(0) as? Number)?.toInt() ?: -1
                        if (cur != -1) {
                            return@Hooker chain.proceed(negOneArg)
                        }
                    }
                    chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm",
                loader
            )?.declaredMethods?.filter {
                it.name == "updateViewWithShelf" && it.parameterCount == 3
            }?.forEach { method ->
                val algoHostField = runCatching {
                    findFieldInHierarchy(method.declaringClass, "mHostView")
                }.getOrNull()
                var hostSbStateField: java.lang.reflect.Field? = null
                var hostSbStateResolved = false
                ModuleRuntime.hookFast("panels:cos17-no-ls-expand-shelf-clamp", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    if (latestLsAnimatingToCollapse) {
                        return@Hooker null
                    }
                    val self = chain.thisObject
                    val host = runCatching { if (self != null) algoHostField?.get(self) as? View else null }.getOrNull()
                    if (host != null) {
                        if (!hostSbStateResolved) {
                            hostSbStateResolved = true
                            hostSbStateField = runCatching { findFieldInHierarchy(host.javaClass, "mStatusBarState") }.getOrNull()
                        }
                        val sbState = runCatching { hostSbStateField?.getInt(host) }.getOrNull()
                        val shelfStart = (chain.getArg(2) as? Number)?.toFloat() ?: Float.MAX_VALUE
                        val hd = host.resources.displayMetrics.density
                        val minRealShelf = (host.height - (96f * hd).toInt()).coerceAtLeast((240f * hd).toInt()).toFloat()
                        if ((latestLsAnimatingToExpand || sbState == 1) && shelfStart < minRealShelf) {
                            if (latestLsAnimatingToExpand && host.height > (200f * hd).toInt()) {
                                val args = chain.args.toTypedArray()
                                args[2] = (host.height - (64f * hd).toInt()).toFloat()
                                return@Hooker chain.proceed(args)
                            }
                            return@Hooker null
                        }
                    }
                    chain.proceed()
                })
            }

            // Allow native StackAlgorithmManager.canStayInPlaceOnExpand() so Lockscreen group expand
            // unfolds smoothly in-place below the clock (like AOSP Android 17) instead of snapping 337px into SHADE_LOCKED.

            listOf(
                "com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl",
                "com.android.systemui.statusbar.phone.NotificationGroupManagerLegacy",
            ).forEach { gemFqcn ->
                Reflect.findClassIfExists(gemFqcn, loader)?.declaredMethods?.filter {
                    it.name == "collapseGroups" && it.parameterCount == 0
                }?.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-preserve-ls-group-expand:${method.declaringClass.simpleName}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && preservingExpandOnLsEnter.get() == true) {
                            null
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl",
                loader
            )?.let { capCtrlClass ->
                capCtrlClass.declaredMethods.filter {
                    it.name == "setCapsuleState" || it.name == "updateCapsuleVisibility" || it.name == "isCapsuleState"
                }.forEach { m ->
                    val isCapsuleStateM = m.name == "isCapsuleState"
                    val isSetCapsuleM = m.name == "setCapsuleState" && m.parameterCount >= 1
                    val isUpdateVisM = m.name == "updateCapsuleVisibility"
                    ModuleRuntime.hookFast("panels:cos17-track-ls-capsule:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (isCapsuleStateM) {
                            latestLsCapsuleActive = (res as? Boolean) == true
                        } else if (isSetCapsuleM) {
                            latestLsCapsuleActive = (chain.getArg(0) as? Boolean) == true
                        }
                        if (latestLsCapsuleActive || isUpdateVisM) {
                            AospPanelsBridge.pruneHiddenSurfaceBlurs()
                        }
                        res
                    })
                }
            }

            val fpHelperClass = Reflect.findClassIfExists(
                "com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper",
                loader
            )
            val fpStatusBarStateField = fpHelperClass?.let { findFieldInHierarchy(it, "statusBarState") }
            val fpNotifyHideMethod = fpHelperClass?.let { cachedPublicMethod(it, "notifyHideFp", 0) }
            val fpNotifyShowMethod = fpHelperClass?.let { cachedPublicMethod(it, "notifyShowFp", 0) }
            val fpUpdateListeningMethod = fpHelperClass?.let { cachedPublicMethod(it, "updateFingerprintListeningState", 0) }
            fpHelperClass?.declaredConstructors?.forEachIndexed { idx, ctor ->
                ModuleRuntime.hookFast("panels:cos17-fp-helper-ctor:$idx", ctor, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    chain.thisObject?.let { latestFpUnlockHelperRef = WeakReference(it) }
                    res
                })
            }
            fpHelperClass?.declaredMethods?.filter {
                it.name == "checkFeatureAndInit" || it.name == "shouldListenForFingerprint"
            }?.forEach { m ->
                ModuleRuntime.hookFast("panels:cos17-fp-helper-cap:${m.name}", m, XposedInterface.Hooker { chain ->
                    chain.thisObject?.let {
                        if (latestFpUnlockHelperRef?.get() !== it) latestFpUnlockHelperRef = WeakReference(it)
                    }
                    chain.proceed()
                })
            }

            // OnScreenFingerprintIcon & OnScreenFingerprintPressedIcon live on OpticalUIUpdateThread (tid != UI thread);
            // intercept setVisibility(VISIBLE -> INVISIBLE) while in/entering Locked Shade and post cross-thread hide on Frame 0
            // (Pixel AOD hooks after OnScreenFingerprintIcon#setVisibility and automatically hides its dimmed overlay too!).
            listOf(
                "com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintIcon" to true,
                "com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintPressedIcon" to false,
            ).forEach { (fqcn, isPrimary) ->
                val iconCls = Reflect.findClassIfExists(fqcn, loader) ?: return@forEach
                iconCls.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-udfps-icon-ctor:$isPrimary:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { v ->
                            if (isPrimary) latestUdfpsIconViewRef = WeakReference(v) else latestUdfpsPressedIconViewRef = WeakReference(v)
                        }
                        res
                    })
                }
                iconCls.declaredMethods.filter {
                    it.name == "setVisibility" && it.parameterCount == 1
                }.forEach { m ->
                    val invisibleArg = arrayOf<Any?>(View.INVISIBLE)
                    ModuleRuntime.hookFast("panels:cos17-udfps-icon-vis:$isPrimary", m, XposedInterface.Hooker { chain ->
                        val v = chain.thisObject as? View
                        if (v != null) {
                            if (isPrimary) {
                                if (latestUdfpsIconViewRef?.get() !== v) latestUdfpsIconViewRef = WeakReference(v)
                            } else {
                                if (latestUdfpsPressedIconViewRef?.get() !== v) latestUdfpsPressedIconViewRef = WeakReference(v)
                            }
                        }
                        val reqVis = (chain.getArg(0) as? Number)?.toInt() ?: View.VISIBLE
                        val suppressInLockedShade = AospPanelsBridge.isNotificationCardsEnabled() &&
                            (AospPanelsBridge.isLockedQsUdfpsSuppressed() || latestLsAnimatingToExpand || (latestLsCenterActive && !latestLsAnimatingToCollapse))
                        if (suppressInLockedShade && reqVis == View.VISIBLE) {
                            chain.proceed(invisibleArg)
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            fun syncUdfpsForLockedShade(inLockedShade: Boolean) {
                val fp = latestFpUnlockHelperRef?.get()
                runCatching {
                    if (inLockedShade) {
                        if (fp != null) {
                            if (fpStatusBarStateField?.getInt(fp) != 2) {
                                fpStatusBarStateField?.setInt(fp, 2)
                            }
                            fpNotifyHideMethod?.invoke(fp)
                            fpUpdateListeningMethod?.invoke(fp)
                        }
                        listOfNotNull(latestUdfpsIconViewRef?.get(), latestUdfpsPressedIconViewRef?.get()).forEach { iconView ->
                            iconView.post {
                                if (AospPanelsBridge.isLockedQsUdfpsSuppressed() || latestLsAnimatingToExpand || (latestLsCenterActive && !latestLsAnimatingToCollapse)) {
                                    if (iconView.visibility == View.VISIBLE) {
                                        iconView.visibility = View.INVISIBLE
                                    }
                                }
                            }
                        }
                    } else {
                        if (fp != null) {
                            if (fpStatusBarStateField?.getInt(fp) == 2) {
                                fpStatusBarStateField.setInt(fp, 1)
                            }
                            fpNotifyShowMethod?.invoke(fp)
                            fpUpdateListeningMethod?.invoke(fp)
                        }
                        latestUdfpsIconViewRef?.get()?.let { iconView ->
                            iconView.post {
                                if (!AospPanelsBridge.isLockedQsUdfpsSuppressed() && !latestLsAnimatingToExpand && !latestLsCenterActive && fp != null) {
                                    runCatching { fpNotifyShowMethod?.invoke(fp) }
                                }
                            }
                        }
                    }
                }
            }

            AospPanelsBridge.onLockedQsUdfpsSuppressChanged = { suppressed ->
                if (suppressed) {
                    listOfNotNull(latestUdfpsIconViewRef?.get(), latestUdfpsPressedIconViewRef?.get()).forEach { iconView ->
                        iconView.post {
                            if (AospPanelsBridge.isLockedQsUdfpsSuppressed() && iconView.visibility == View.VISIBLE) {
                                iconView.visibility = View.INVISIBLE
                            }
                        }
                    }
                } else if (AospPanelsBridge.isInteractiveNow() && !latestLsAnimatingToExpand && !latestLsCenterActive) {
                    val fp = latestFpUnlockHelperRef?.get()
                    latestUdfpsIconViewRef?.get()?.let { iconView ->
                        iconView.post {
                            if (!AospPanelsBridge.isLockedQsUdfpsSuppressed() && !latestLsAnimatingToExpand && !latestLsCenterActive && fp != null) {
                                runCatching { fpNotifyShowMethod?.invoke(fp) }
                            }
                        }
                    }
                }
            }

            val physAnimClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator",
                loader
            )
            val physAbortMethod = physAnimClass?.declaredMethods?.firstOrNull {
                it.name == "abortAnimation" && it.parameterCount == 2
            }?.apply { isAccessible = true }
            val rowAnimExtClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.base.RowAnimatorExtImpl",
                loader
            )
            val animTypeTags: IntArray? = runCatching {
                rowAnimExtClass?.getDeclaredField("ANIMATOR_TYPE_TAGS")?.apply { isAccessible = true }?.get(null) as? IntArray
            }.getOrNull()
            val viewStateClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.ViewState",
                loader
            )
            val vsCancelAnimsMethod = viewStateClass?.declaredMethods?.firstOrNull {
                it.name == "cancelAnimations" && it.parameterCount == 1
            }?.apply { isAccessible = true }

            fun abortSingleViewAllAnimations(v: View?) {
                if (v == null) return
                if (physAbortMethod != null && animTypeTags != null) {
                    for (tag in animTypeTags) {
                        runCatching { physAbortMethod.invoke(null, v, tag) }
                    }
                }
                runCatching {
                    val vs = cachedPublicMethod(v.javaClass, "getViewState", 0)?.invoke(v)
                    if (vs != null && vsCancelAnimsMethod != null) {
                        vsCancelAnimsMethod.invoke(vs, v)
                    }
                }
            }

            fun abortAllOplusRowAnimations(nsslView: ViewGroup?) {
                if (nsslView == null) return
                for (i in 0 until nsslView.childCount) {
                    val child = nsslView.getChildAt(i) ?: continue
                    abortSingleViewAllAnimations(child)
                    if (rowClass != null && rowClass.isInstance(child)) {
                        val attached = runCatching {
                            cachedPublicMethod(child.javaClass, "getAttachedChildren", 0)?.invoke(child) as? Iterable<*>
                        }.getOrNull()
                        attached?.forEach { gc -> abortSingleViewAllAnimations(gc as? View) }
                    }
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl",
                loader
            )?.let { lsCtrlClass ->
                val nsslCtrlField = findFieldInHierarchy(lsCtrlClass, "nsslController")
                val pendingGotoLsField = findFieldInHierarchy(lsCtrlClass, "pendingGotoLockscreen")

                lsCtrlClass.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-oplus-lstc-ctor:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        chain.thisObject?.let { latestOplusLsShadeCtrlRef = WeakReference(it) }
                        res
                    })
                }

                val getKgTopPadMethod = lsCtrlClass.methods.firstOrNull {
                    it.name == "getNtfTopPaddingInLockscreen" && it.parameterCount == 0
                }

                fun resetNsslScrollImmediate(nsslView: ViewGroup): Int {
                    val ownScrollField = findFieldInHierarchy(nsslView.javaClass, "mOwnScrollY")
                    val prevScroll = runCatching { ownScrollField?.getInt(nsslView) ?: 0 }.getOrDefault(0)
                    runCatching {
                        (findFieldInHierarchy(nsslView.javaClass, "mScroller")?.get(nsslView) as? android.widget.OverScroller)?.abortAnimation()
                        val nsslExt = findFieldInHierarchy(nsslView.javaClass, "mExt")?.get(nsslView)
                        if (nsslExt != null) {
                            cachedPublicMethod(nsslExt.javaClass, "cancelScrollAnimator", 0)?.invoke(nsslExt)
                            cachedPublicMethod(nsslExt.javaClass, "setFlingState", 1)?.invoke(nsslExt, false)
                        }
                        findFieldInHierarchy(nsslView.javaClass, "mOnScrollToTop")?.setBoolean(nsslView, false)
                        findFieldInHierarchy(nsslView.javaClass, "mFinishScrollingCallback")?.set(nsslView, null)
                        val resetScroll = cachedPublicMethod(nsslView.javaClass, "resetScrollPosition", 0)
                        if (resetScroll != null) {
                            resetScroll.invoke(nsslView)
                        } else {
                            val setOwnScroll = cachedPublicMethod(nsslView.javaClass, "setOwnScrollY", 1)
                            if (setOwnScroll != null) setOwnScroll.invoke(nsslView, 0) else ownScrollField?.setInt(nsslView, 0)
                        }
                        val amb = findFieldInHierarchy(nsslView.javaClass, "mAmbientState")?.get(nsslView)
                        if (amb != null) {
                            cachedPublicMethod(amb.javaClass, "setScrollY", 1)?.invoke(amb, 0)
                        }
                    }
                    return prevScroll
                }

                lsCtrlClass.declaredMethods.filter {
                    it.name == "tryGotoLockscreenState" && it.parameterCount == 0
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-try-goto-kg-clean", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject
                        if (self != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching { pendingGotoLsField?.setBoolean(self, false) }
                            val nsslView = runCatching {
                                val nc = nsslCtrlField?.get(self)
                                if (nc != null) (findFieldInHierarchy(nc.javaClass, "mView")?.get(nc) as? ViewGroup) else null
                            }.getOrNull()
                            if (nsslView != null) {
                                lastPreCollapseScrollYPx = resetNsslScrollImmediate(nsslView)
                            }
                        }
                        chain.proceed()
                    })
                }

                fun snapResetStackForKeyguardReturn(ctrl: Any?, nsslView: ViewGroup?, instantSnap: Boolean) {
                    if (nsslView == null) return
                    runCatching {
                        AospPanelsBridge.clearAllCollapsingGroups()
                        val nc = if (ctrl != null) nsslCtrlField?.get(ctrl) else null
                        val animEnabledField = findFieldInHierarchy(nsslView.javaClass, "mAnimationsEnabled")
                        val animNextTopField = findFieldInHierarchy(nsslView.javaClass, "mAnimateNextTopPaddingChange")
                        val needsAnimField = findFieldInHierarchy(nsslView.javaClass, "mNeedsAnimation")
                        val animEventsField = findFieldInHierarchy(nsslView.javaClass, "mAnimationEvents")
                        val prevAnim = animEnabledField?.getBoolean(nsslView) ?: true
                        val scrollBefore = resetNsslScrollImmediate(nsslView)
                        val effectivePreScroll = maxOf(scrollBefore, lastPreCollapseScrollYPx)
                        lastPreCollapseScrollYPx = 0
                        abortAllOplusRowAnimations(nsslView)

                        // Collapse any expanded groups synchronously without an 880px box before gliding/snapping to Keyguard
                        animEnabledField?.setBoolean(nsslView, false)
                        animNextTopField?.setBoolean(nsslView, false)
                        try {
                            if (nc != null) {
                                val gem = findFieldInHierarchy(nc.javaClass, "mGroupExpansionManager")?.get(nc)
                                if (gem != null) {
                                    cachedPublicMethod(gem.javaClass, "collapseGroups", 0)?.invoke(gem)
                                }
                            }
                            if (rowClass != null) {
                                for (idx in 0 until nsslView.childCount) {
                                    val c = nsslView.getChildAt(idx) ?: continue
                                    if (!rowClass.isInstance(c)) continue
                                    val isSum = runCatching { isSummaryField?.getBoolean(c) == true }.getOrDefault(false)
                                    val cExp = runCatching { childrenExpandedField?.getBoolean(c) == true }.getOrDefault(false)
                                    if (isSum && !cExp) {
                                        invalidateRowResetPassCache(c)
                                        val cont = getObjectFieldInHierarchy(c, "mChildrenContainer") as? View
                                        if (cont != null) {
                                            groupCollapseSurfaceFinalizer?.invoke(cont)
                                        }
                                        val intrH = (runCatching {
                                            cachedPublicMethod(c.javaClass, "getIntrinsicHeight", 0)?.invoke(c) as? Number
                                        }.getOrNull())?.toInt() ?: 0
                                        val actH = (runCatching {
                                            cachedPublicMethod(c.javaClass, "getActualHeight", 0)?.invoke(c) as? Number
                                        }.getOrNull())?.toInt() ?: 0
                                        if (intrH > 0 && actH != intrH) {
                                            runCatching {
                                                cachedPublicMethod(c.javaClass, "setActualHeight", 2)?.invoke(c, intrH, false)
                                            }
                                        }
                                    } else if (!isSum) {
                                        val priv = getObjectFieldInHierarchy(c, "mPrivateLayout") as? View
                                        if (priv != null) {
                                            runCatching {
                                                val animStartF = findFieldInHierarchy(priv.javaClass, "mAnimationStartVisibleType")
                                                val transStartF = findFieldInHierarchy(priv.javaClass, "mTransformationStartVisibleType")
                                                val animStart = animStartF?.getInt(priv) ?: -1
                                                val transStart = transStartF?.getInt(priv) ?: -1
                                                if (animStart != -1 || transStart != -1) {
                                                    animStartF?.setInt(priv, -1)
                                                    transStartF?.setInt(priv, -1)
                                                    findFieldInHierarchy(priv.javaClass, "mForceSelectNextLayout")?.setBoolean(priv, true)
                                                    cachedPublicMethod(priv.javaClass, "selectLayout", 2)?.invoke(priv, false, true)
                                                }
                                            }
                                        }
                                        if (instantSnap) {
                                            val intrH = (runCatching {
                                                cachedPublicMethod(c.javaClass, "getIntrinsicHeight", 0)?.invoke(c) as? Number
                                            }.getOrNull())?.toInt() ?: 0
                                            val actH = (runCatching {
                                                cachedPublicMethod(c.javaClass, "getActualHeight", 0)?.invoke(c) as? Number
                                            }.getOrNull())?.toInt() ?: 0
                                            if (intrH > 0 && actH != intrH) {
                                                runCatching {
                                                    cachedPublicMethod(c.javaClass, "setActualHeight", 2)?.invoke(c, intrH, false)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            runCatching {
                                cachedPublicMethod(nsslView.javaClass, "setMaxDisplayedNotifications", 1)?.invoke(nsslView, -1)
                            }
                            val kgTopPad = (if (ctrl != null) getKgTopPadMethod?.invoke(ctrl) as? Number else null)?.toInt() ?: 0
                            val updTopPad = cachedPublicMethod(nsslView.javaClass, "updateTopPadding", 2)
                            val updateChildrenNow = cachedPublicMethod(nsslView.javaClass, "updateChildren", 0)
                                ?: nsslView.javaClass.declaredMethods.firstOrNull {
                                    it.name.startsWith("updateChildren") && it.parameterCount == 0
                                }?.apply { isAccessible = true }
                            if (instantSnap) {
                                if (kgTopPad > 0) {
                                    updTopPad?.invoke(nsslView, kgTopPad.toFloat(), false)
                                }
                                (animEventsField?.get(nsslView) as? MutableCollection<*>)?.clear()
                                needsAnimField?.setBoolean(nsslView, false)
                                abortAllOplusRowAnimations(nsslView)
                                updateChildrenNow?.invoke(nsslView)
                            } else {
                                // If Card #1 was scrolled above the Locked Shade top margin (into negative Y / clock area),
                                // baseline it cleanly at shade topPadding before starting the cohesive 384 -> 893 downward glide!
                                if (effectivePreScroll > dp(nsslView, 40f)) {
                                    (animEventsField?.get(nsslView) as? MutableCollection<*>)?.clear()
                                    needsAnimField?.setBoolean(nsslView, false)
                                    updateChildrenNow?.invoke(nsslView)
                                    abortAllOplusRowAnimations(nsslView)
                                }
                                animEnabledField?.setBoolean(nsslView, true)
                                if (kgTopPad > 0) {
                                    animNextTopField?.setBoolean(nsslView, true)
                                    updTopPad?.invoke(nsslView, kgTopPad.toFloat(), true)
                                }
                            }
                        } finally {
                            animEnabledField?.setBoolean(nsslView, prevAnim)
                        }
                        syncNsslFooter(nsslView)
                        invokeRequestChildrenUpdate(nsslView)
                        AospPanelsBridge.driveCardsImmediateNow(nsslView)
                    }
                }

                lsCtrlClass.declaredMethods.filter {
                    it.name == "setRawFraction" && it.parameterCount == 1
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-raw-fraction", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject
                        if (self != null && latestOplusLsShadeCtrlRef?.get() !== self) latestOplusLsShadeCtrlRef = WeakReference(self)
                        val frac = ((chain.getArg(0) as? Number)?.toFloat() ?: 0f).coerceIn(0f, 1f)
                        latestLsCenterFraction = frac
                        val res = chain.proceed()
                        AospPanelsBridge.updateLockscreenCenterFraction(frac)
                        syncFooterForLockscreenTransition(latestFooterViewRef?.get())
                        res
                    })
                }

                lsCtrlClass.declaredMethods.filter {
                    it.name == "animateLockscreenNotificationCenter" && it.parameterCount == 1
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-animate-ntf-center", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject
                        if (self != null && latestOplusLsShadeCtrlRef?.get() !== self) latestOplusLsShadeCtrlRef = WeakReference(self)
                        val expand = (chain.getArg(0) as? Boolean) == true
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) {
                            return@Hooker chain.proceed()
                        }
                        val nsslView = runCatching {
                            val nc = if (self != null) nsslCtrlField?.get(self) else null
                            if (nc != null) (findFieldInHierarchy(nc.javaClass, "mView")?.get(nc) as? ViewGroup) else null
                        }.getOrNull()

                        if (expand) {
                            setLockscreenCenterState(active = true, expanding = true, collapsing = false)
                            syncUdfpsForLockedShade(true)
                            syncNsslFooter(nsslView)
                            if (nsslView != null) {
                                runCatching {
                                    cachedPublicMethod(nsslView.javaClass, "setMaxDisplayedNotifications", 1)?.invoke(nsslView, -1)
                                    // Bypass mKeyguardBypassEnabled == true skipping generateTopPaddingEvent() without forcing instant 1.0f snap!
                                    findFieldInHierarchy(nsslView.javaClass, "mAnimateNextTopPaddingChange")?.setBoolean(nsslView, true)
                                }
                            }
                            val preExpandedRows = ArrayList<View>(4)
                            if (nsslView != null && rowClass != null && userExpandedField != null) {
                                for (i in 0 until nsslView.childCount) {
                                    val c = nsslView.getChildAt(i) ?: continue
                                    if (rowClass.isInstance(c)) {
                                        val isSummary = runCatching { isSummaryField?.getBoolean(c) == true }.getOrDefault(false)
                                        val uExp = runCatching { userExpandedField.getBoolean(c) }.getOrDefault(false)
                                        if (!isSummary && uExp) preExpandedRows.add(c)
                                    }
                                }
                            }
                            preservingExpandOnLsEnter.set(true)
                            try {
                                val res = chain.proceed()
                                for (r in preExpandedRows) {
                                    runCatching { setUserExpanded1Method?.invoke(r, true) }
                                }
                                if (nsslView != null && rowClass != null) {
                                    for (i in 0 until nsslView.childCount) {
                                        val c = nsslView.getChildAt(i) ?: continue
                                        if (!rowClass.isInstance(c)) continue
                                        val isSum = runCatching { isSummaryField?.getBoolean(c) == true }.getOrDefault(false)
                                        val cExp = runCatching { childrenExpandedField?.getBoolean(c) == true }.getOrDefault(false)
                                        if (isSum && cExp) {
                                            val cont = getObjectFieldInHierarchy(c, "mChildrenContainer") as? View
                                            val grpHdr = if (cont != null) getObjectFieldInHierarchy(cont, "mGroupHeader") as? View else null
                                            if (grpHdr != null) {
                                                // Upgrade any pre-transition Keyguard blur header surface to immediate opaque Shade surface on Frame 0!
                                                val outerR = dp(grpHdr, 24f).toFloat()
                                                val innerR = dp(grpHdr, 4f).toFloat()
                                                val jf = AospPanelsBridge.getGroupSummaryJoinFlags(c)
                                                val topR = if ((jf and AospPanelsBridge.GROUP_JOIN_TOP) != 0) innerR else outerR
                                                val hdrCard = AospPanelsBridge.obtainExpandedGroupHeaderSurface(grpHdr, c, topR, innerR)
                                                val setHdrBg = cachedPublicMethod(grpHdr.javaClass, "setHeaderBackgroundDrawable", 1)
                                                if (setHdrBg != null) runCatching { setHdrBg.invoke(grpHdr, hdrCard) } else grpHdr.background = hdrCard
                                                grpHdr.invalidate()
                                            }
                                        }
                                    }
                                    AospPanelsBridge.driveCardsImmediateNow(nsslView)
                                }
                                return@Hooker res
                            } finally {
                                preservingExpandOnLsEnter.set(false)
                            }
                        } else {
                            setLockscreenCenterState(active = false, expanding = false, collapsing = true)
                            syncNsslFooter(nsslView)
                            val sbStateNow = runCatching {
                                val sbCtrl = if (self != null) findFieldInHierarchy(self.javaClass, "statusBarStateController")?.get(self) else null
                                (if (sbCtrl != null) cachedPublicMethod(sbCtrl.javaClass, "getState", 0)?.invoke(sbCtrl) as? Number else null)?.toInt()
                            }.getOrNull()
                            val stackVisAlpha = if (nsslView != null) (nsslView.alpha * nsslView.transitionAlpha) else 1f
                            val instantSnap = (sbStateNow == 1) || (stackVisAlpha <= 0.18f)
                            val res = chain.proceed()
                            snapResetStackForKeyguardReturn(self, nsslView, instantSnap)
                            if (instantSnap) {
                                syncUdfpsForLockedShade(false)
                            }
                            return@Hooker res
                        }
                    })
                }

                Reflect.findClassIfExists(
                    "com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl\$rawFractionAnimation\$1\$2",
                    loader
                )?.declaredMethods?.filter {
                    it.name == "onAnimationEnd"
                }?.forEach { method ->
                    val hasValArg = method.parameterCount >= 3
                    ModuleRuntime.hookFast("panels:cos17-ls-raw-anim-end", method, XposedInterface.Hooker { chain ->
                        val endVal = if (hasValArg) (chain.getArg(2) as? Number)?.toFloat() else null
                        val res = chain.proceed()
                        if (endVal != null) {
                            if (endVal >= 0.99f) {
                                setLockscreenCenterState(active = true, expanding = false, collapsing = false, fraction = 1f)
                                syncUdfpsForLockedShade(true)
                                syncFooterForLockscreenTransition(latestFooterViewRef?.get())
                            } else if (endVal <= 0.01f) {
                                setLockscreenCenterState(active = false, expanding = false, collapsing = false, fraction = 0f)
                                syncUdfpsForLockedShade(false)
                                val ctrlObj = latestOplusLsShadeCtrlRef?.get()
                                val nsslV = runCatching {
                                    val nc = if (ctrlObj != null) nsslCtrlField?.get(ctrlObj) else null
                                    if (nc != null) (findFieldInHierarchy(nc.javaClass, "mView")?.get(nc) as? ViewGroup) else null
                                }.getOrNull()
                                snapResetStackForKeyguardReturn(ctrlObj, nsslV, instantSnap = true)
                            }
                        }
                        res
                    })
                }

                Reflect.findClassIfExists(
                    "com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl\$2",
                    loader
                )?.declaredMethods?.filter {
                    it.name == "onStateChanged" && it.parameterCount == 1
                }?.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-ls-sb-state-sync", method, XposedInterface.Hooker { chain ->
                        val newState = (chain.getArg(0) as? Number)?.toInt() ?: 0
                        if (newState == 2) {
                            preservingExpandOnLsEnter.set(true)
                        }
                        try {
                            val res = chain.proceed()
                            when (newState) {
                                2 -> {
                                    if (latestLsAnimatingToExpand) {
                                        setLockscreenCenterState(active = true, expanding = true, collapsing = false)
                                    } else {
                                        setLockscreenCenterState(active = true, expanding = false, collapsing = false, fraction = 1f)
                                    }
                                    syncUdfpsForLockedShade(true)
                                    syncFooterForLockscreenTransition(latestFooterViewRef?.get())
                                }
                                1, 0 -> {
                                    setLockscreenCenterState(active = false, expanding = false, collapsing = false, fraction = 0f)
                                    syncFooterForLockscreenTransition(latestFooterViewRef?.get())
                                    if (newState == 1) {
                                        syncUdfpsForLockedShade(false)
                                        val ctrlObj = latestOplusLsShadeCtrlRef?.get()
                                        val nsslV = runCatching {
                                            val nc = if (ctrlObj != null) nsslCtrlField?.get(ctrlObj) else null
                                            if (nc != null) (findFieldInHierarchy(nc.javaClass, "mView")?.get(nc) as? ViewGroup) else null
                                        }.getOrNull()
                                        snapResetStackForKeyguardReturn(ctrlObj, nsslV, instantSnap = true)
                                    }
                                }
                            }
                            return@Hooker res
                        } finally {
                            preservingExpandOnLsEnter.set(false)
                        }
                    })
                }
            }

            HookLog.i(TAG, "Installed ColorOS 17 Lockscreen group expand, cohesive zero-bounce motion & collapse transition fix")
        }.onFailure {
            HookLog.w(TAG, "Lockscreen group expand & motion fix skipped", it)
        }
    }
}
