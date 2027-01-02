package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.view.ViewParent
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Executable
import java.lang.reflect.InvocationHandler
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy
import java.util.WeakHashMap
import kotlin.math.abs

/**
 * Replaces Android 17 `remedia` `HorizontalCenteredHeroCarousel` (which rendered a 48dp peeking right
 * capsule on multi-session playback) with `marble` (Evolution X 12.4 Android 17)'s full-width `28dp`
 * rounded card `HorizontalPager` + `<` / `>` page-switch arrows + bottom-center `• ◦` page indicator dots
 * across BOTH Unlocked Shade/QS and Lockscreen.
 */
internal object MediaFullCardPagerHooker {
    private const val TAG = "ColorOSNative-MediaPager"
    private const val CHEVRON_SIZE_DP = 48f
    private const val ROW_INSET_DP = 32f // The native row already has 16dp on each side.
    // Default page size, fling and pageNestedScrollConnection (2048), explicit overscrollEffect (8192 clear).
    private const val PAGER_DEFAULTS = 7900

    private class PagerContext(
        val carouselState: Any,
        val userScrollEnabled: Boolean,
        val viewModel: Any,
        val presentationStyle: Any,
        val onDismissOrClick0: Any?,
        val onDismissOrClick1: Any?,
    )

    private class PageContent(val context: PagerContext, val block: Any) {
        fun matches(other: PagerContext) = context.viewModel === other.viewModel &&
            context.presentationStyle === other.presentationStyle &&
            context.onDismissOrClick0 === other.onDismissOrClick0 && context.onDismissOrClick1 === other.onDismissOrClick1
    }

    private val activePagerCtx = ThreadLocal<PagerContext?>()

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    // AndroidComposeView normally disallows interception only after a MOVE has been consumed.
    // Keep the first MOVE inside this pager, then hand vertical and multi-pointer drags back.
    private class PagerTouch(val host: View) {
        lateinit var modifier: Any
        var pageContent: PageContent? = null
        private val slop = ViewConfiguration.get(host.context).scaledTouchSlop
        private var parent: ViewParent? = null
        private var downX = 0f
        private var downY = 0f
        private var horizontal = false
        var enabled = false
            set(value) {
                field = value
                if (!value) release()
            }

        fun observe(event: MotionEvent) {
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    if (!enabled) return
                    downX = event.rawX
                    downY = event.rawY
                    horizontal = false
                    parent = host.parent
                    parent?.requestDisallowInterceptTouchEvent(true)
                }
                MotionEvent.ACTION_MOVE -> {
                    if (parent == null || horizontal) return
                    val dx = abs(event.rawX - downX)
                    val dy = abs(event.rawY - downY)
                    if (dx <= slop && dy <= slop) return
                    if (dx > dy) horizontal = true else release()
                }
                MotionEvent.ACTION_POINTER_DOWN, MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> release()
            }
        }

        fun release() {
            parent?.requestDisallowInterceptTouchEvent(false)
            parent = null
        }
    }

    // PlayPauseAction in this ROM always passes Modifier.Companion to Element, even when its
    // modifier argument is replaced. Decorate only the media foreground's own ContentScope.
    // AnimatedVisibility may recompose the play button after CardForegroundContent has returned.
    private class RowInsets(
        private val loader: ClassLoader,
        modifierType: Class<*>,
        private val pageCount: Method,
    ) {
        private val scopeType = Reflect.findClass("com.android.compose.animation.scene.ContentScope", loader)
        private val interfaces = arrayOf(scopeType)
        private val then = modifierType.getMethod("then", modifierType)
        private val metadata: Any
        private val playPause: Any
        private val start: Any
        private val end: Any
        private val pagers = WeakHashMap<Any, WeakReference<Any>>()
        private val scopes = WeakHashMap<Any, WeakReference<Foreground>>()

        init {
            val elements = Reflect.findClass("com.android.systemui.media.remedia.ui.compose.Media\$Elements", loader)
            val keys = elements.getField("INSTANCE").get(null)
            metadata = elements.getMethod("getMetadata").invoke(keys)
            playPause = elements.getMethod("getPlayPauseButton").invoke(keys)
            val dp = Float::class.javaPrimitiveType
            val padding = Reflect.findClass("androidx.compose.foundation.layout.PaddingKt", loader)
                .getMethod("padding-qDBjuR0", modifierType, dp, dp, dp, dp)
            val base = modifierType.getField("Companion").get(null)
            start = padding.invoke(null, base, ROW_INSET_DP, 0f, 0f, 0f)
            end = padding.invoke(null, base, 0f, 0f, ROW_INSET_DP, 0f)
        }

        fun bind(viewModel: Any, pager: Any) {
            if (pagers[viewModel]?.get() !== pager) pagers[viewModel] = WeakReference(pager)
        }

        private inner class Foreground(val delegate: Any, val pager: Any) : InvocationHandler {
            val proxy: Any = Proxy.newProxyInstance(loader, interfaces, this)

            override fun invoke(proxy: Any, method: Method, args: Array<out Any?>?): Any? {
                try {
                    if (method.name == "Element" && args != null && args.size == 5) {
                        val inset = when (args[0]) {
                            metadata -> start
                            playPause -> end
                            else -> null
                        }
                        var modifier = args[1]
                        var changed = args[4] as Int
                        if (inset != null) {
                            // Read the live page count in each element's restart scope, including 2 -> 1.
                            if (AospPanelsBridge.isPanelFeatureEnabled("media") && (pageCount.invoke(pager) as Int) > 1) {
                                modifier = then.invoke(modifier, inset)
                            }
                            changed = changed and 0x70.inv() // Re-evaluate Element's second argument.
                        }
                        return method.invoke(delegate, args[0], modifier, args[2], args[3], changed)
                    }
                    return when (method.name) {
                        "equals" -> proxy === args?.get(0)
                        "hashCode" -> System.identityHashCode(proxy)
                        "toString" -> "MediaForegroundScope($delegate)"
                        else -> if (args == null) method.invoke(delegate) else method.invoke(delegate, *args)
                    }
                } catch (e: InvocationTargetException) {
                    throw e.targetException
                }
            }
        }

        fun install(mediaKt: Class<*>, viewModelType: Class<*>) {
            val foreground = mediaKt.declaredMethods.first {
                it.name == "CardForegroundContent" && it.parameterTypes.contains(scopeType)
            }
            val scopeIndex = foreground.parameterTypes.indexOf(scopeType)
            val modelIndex = foreground.parameterTypes.indexOf(viewModelType)
            require(modelIndex >= 0)
            mediaKt.declaredMethods.firstOrNull { it.name == "CardForeground" }?.let(::deoptimizeSafe)
            deoptimizeSafe(foreground)
            ModuleRuntime.hookFast("panels:media-foreground-insets", foreground, XposedInterface.Hooker { chain ->
                if (!AospPanelsBridge.isPanelFeatureEnabled("media")) return@Hooker chain.proceed()
                val pager = pagers[chain.getArg(modelIndex)]?.get() ?: return@Hooker chain.proceed()
                val scope = chain.getArg(scopeIndex) ?: return@Hooker chain.proceed()
                val cached = scopes[scope]?.get()
                val bound = if (cached != null && cached.pager === pager) cached else {
                    val created = Foreground(cached?.delegate ?: scope, pager)
                    val ref = WeakReference(created)
                    scopes[created.delegate] = ref
                    scopes[created.proxy] = ref // A restart passes the decorated scope back to us.
                    created
                }
                if (scope === bound.proxy) return@Hooker chain.proceed()
                val args = chain.args.toTypedArray()
                args[scopeIndex] = bound.proxy
                chain.proceed(args)
            })
        }
    }

    private class ChevronButtonView(
        context: Context,
        private val isRight: Boolean,
    ) : View(context) {
        private val density = context.resources.displayMetrics.density
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 2.0f * density
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            color = Color.WHITE
            setShadowLayer(2.5f * density, 0f, 1.0f * density, 0x77000000)
        }
        private val path = Path()
        var targetPage: Int = 0
        var onNavigate: ((Int) -> Unit)? = null

        init {
            isClickable = true
            isFocusable = true
            val mask = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.WHITE)
            }
            background = RippleDrawable(ColorStateList.valueOf(0x33FFFFFF), null, mask)
            setOnClickListener {
                if (isEnabled) {
                    onNavigate?.invoke(targetPage)
                }
            }
        }

        fun bindState(canScroll: Boolean, nextTargetPage: Int, nav: (Int) -> Unit) {
            isEnabled = canScroll
            isClickable = canScroll
            alpha = if (canScroll) 0.92f else 0.34f
            targetPage = nextTargetPage
            onNavigate = nav
            contentDescription = if (isRight) "Next media player" else "Previous media player"
            invalidate()
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val cx = width * 0.5f
            val cy = height * 0.5f
            val halfW = 3.2f * density
            val halfH = 6.0f * density
            path.rewind()
            val drawRight = if (layoutDirection == LAYOUT_DIRECTION_RTL) !isRight else isRight
            if (drawRight) {
                path.moveTo(cx - halfW, cy - halfH)
                path.lineTo(cx + halfW, cy)
                path.lineTo(cx - halfW, cy + halfH)
            } else {
                path.moveTo(cx + halfW, cy - halfH)
                path.lineTo(cx - halfW, cy)
                path.lineTo(cx + halfW, cy + halfH)
            }
            canvas.drawPath(path, paint)
        }
    }

    private class PageDotsView(context: Context) : View(context) {
        private val density = context.resources.displayMetrics.density
        private val activePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.WHITE
            setShadowLayer(2.0f * density, 0f, 0.75f * density, 0x77000000)
        }
        private val inactivePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = 0x80FFFFFF.toInt()
            setShadowLayer(1.5f * density, 0f, 0.5f * density, 0x55000000)
        }
        private var count: Int = 0
        private var current: Int = 0

        init {
            isClickable = false
            isFocusable = false
            importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO
        }

        fun bind(total: Int, activeIdx: Int) {
            val clampedTotal = total.coerceAtMost(10)
            val mappedIdx = if (total > clampedTotal && total > 1) {
                ((activeIdx.coerceIn(0, total - 1).toFloat() / (total - 1).toFloat()) * (clampedTotal - 1)).toInt()
            } else {
                activeIdx.coerceIn(0, (clampedTotal - 1).coerceAtLeast(0))
            }
            if (count != clampedTotal || current != mappedIdx) {
                count = clampedTotal
                current = mappedIdx
                invalidate()
            }
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            if (count <= 1) return
            val radius = 2.75f * density
            val step = 11.5f * density
            val totalW = (count - 1) * step
            val startX = (width * 0.5f) - (totalW * 0.5f)
            val cy = height - (6.5f * density)
            val isRtl = layoutDirection == LAYOUT_DIRECTION_RTL
            val drawActive = if (isRtl) (count - 1 - current) else current
            for (i in 0 until count) {
                val cx = startX + i * step
                canvas.drawCircle(cx, cy, radius, if (i == drawActive) activePaint else inactivePaint)
            }
        }
    }

    fun install(loader: ClassLoader) {
        runCatching {
            val mediaKtClass = Reflect.findClassIfExists(
                "com.android.systemui.media.remedia.ui.compose.MediaKt",
                loader
            ) ?: return
            val carouselKtClass = Reflect.findClassIfExists(
                "androidx.compose.material3.carousel.CarouselKt",
                loader
            ) ?: return
            val carouselStateClass = Reflect.findClassIfExists(
                "androidx.compose.material3.carousel.CarouselState",
                loader
            ) ?: return
            val pagerKtClass = Reflect.findClassIfExists(
                "androidx.compose.foundation.pager.PagerKt",
                loader
            ) ?: return
            val pagerStateClass = Reflect.findClassIfExists(
                "androidx.compose.foundation.pager.PagerState",
                loader
            ) ?: return
            val composerClass = Reflect.findClassIfExists(
                "androidx.compose.runtime.Composer",
                loader
            ) ?: return
            val modifierClass = Reflect.findClassIfExists(
                "androidx.compose.ui.Modifier",
                loader
            ) ?: return
            val sizeKtClass = Reflect.findClassIfExists(
                "androidx.compose.foundation.layout.SizeKt",
                loader
            ) ?: return
            val clipKtClass = Reflect.findClassIfExists(
                "androidx.compose.ui.draw.ClipKt",
                loader
            ) ?: return
            val roundedShapeKtClass = Reflect.findClassIfExists(
                "androidx.compose.foundation.shape.RoundedCornerShapeKt",
                loader
            ) ?: return
            val shapeClass = Reflect.findClassIfExists(
                "androidx.compose.ui.graphics.Shape",
                loader
            ) ?: return
            val boxScopeInstClass = Reflect.findClassIfExists(
                "androidx.compose.foundation.layout.BoxScopeInstance",
                loader
            ) ?: return
            val alignmentClass = Reflect.findClassIfExists(
                "androidx.compose.ui.Alignment",
                loader
            ) ?: return
            val composableLambdaKtClass = Reflect.findClassIfExists(
                "androidx.compose.runtime.internal.ComposableLambdaKt",
                loader
            ) ?: return
            val androidViewKtClass = Reflect.findClassIfExists(
                "androidx.compose.ui.viewinterop.AndroidView_androidKt",
                loader
            ) ?: return
            val fn0Class = Reflect.findClass("kotlin.jvm.functions.Function0", loader)
            val fn1Class = Reflect.findClassIfExists("kotlin.jvm.functions.Function1", loader) ?: return
            val fn4Class = Reflect.findClassIfExists("kotlin.jvm.functions.Function4", loader) ?: return
            val unitInstance = Reflect.findClassIfExists("kotlin.Unit", loader)?.getField("INSTANCE")?.get(null) ?: return

            val pagerContentMethod = mediaKtClass.declaredMethods.firstOrNull {
                it.name == "CardCarouselContent\$lambda\$31\$PagerContent" && it.parameterCount == 9
            }?.apply { isAccessible = true } ?: return
            val heroCarouselMethod = carouselKtClass.declaredMethods.firstOrNull {
                it.name.startsWith("HorizontalCenteredHeroCarousel-") && it.parameterCount == 13
            }?.apply { isAccessible = true } ?: return
            val horizontalPagerMethod = pagerKtClass.declaredMethods.firstOrNull {
                it.name.startsWith("HorizontalPager-") && it.parameterCount == 19
            }?.apply { isAccessible = true } ?: return
            val cardMethod = mediaKtClass.declaredMethods.firstOrNull {
                it.name == "Card" && it.parameterCount == 9
            }?.apply { isAccessible = true } ?: return

            val getPagerStateMethod = carouselStateClass.declaredMethods.firstOrNull {
                it.name.startsWith("getPagerState") && it.parameterCount == 0
            }?.apply { isAccessible = true } ?: return
            val getCurrentPageMethod = pagerStateClass.methods.firstOrNull {
                it.name == "getCurrentPage" && it.parameterCount == 0
            } ?: return
            val getPageCount = pagerStateClass.getMethod("getPageCount")
            val viewModelClass = cardMethod.parameterTypes[0]
            val getCards = viewModelClass.getMethod("getCards")
            val onCardSelected = viewModelClass.getMethod("onCardSelected", Int::class.javaPrimitiveType)
            val falsingSystem = Reflect.findField(viewModelClass, "falsingSystem")
            val runIfNotFalseTap = falsingSystem.type.getMethod("runIfNotFalseTap", Int::class.javaPrimitiveType, fn0Class)
            val rowInsets = RowInsets(loader, modifierClass, getPageCount)

            val localView = Reflect.findClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt", loader)
                .getMethod("getLocalView").invoke(null)
            val consume = composerClass.getMethod("consume", Reflect.findClass("androidx.compose.runtime.CompositionLocal", loader))
            val startGroup = composerClass.getMethod("startReplaceGroup", Int::class.javaPrimitiveType)
            val endGroup = composerClass.getMethod("endReplaceGroup")
            val rememberedValue = composerClass.getMethod("rememberedValue")
            val updateRememberedValue = composerClass.getMethod("updateRememberedValue", Any::class.java)
            val motionEventSpy = Reflect.findClass("androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt", loader)
                .getMethod("motionEventSpy", modifierClass, fn1Class)

            val modifierCompanion = modifierClass.getField("Companion").get(null) ?: return
            val fillMaxWidthMethod = sizeKtClass.declaredMethods.firstOrNull {
                it.name == "fillMaxWidth\$default" && it.parameterCount == 4
            }?.apply { isAccessible = true } ?: return
            val sizeVpMethod = sizeKtClass.declaredMethods.firstOrNull {
                it.name.startsWith("size-VpY3zN4") && it.parameterCount == 3 && it.parameterTypes[0] == modifierClass
            }?.apply { isAccessible = true } ?: return
            val clipMethod = clipKtClass.declaredMethods.firstOrNull {
                it.name == "clip" && it.parameterCount == 2 && it.parameterTypes[0] == modifierClass && it.parameterTypes[1] == shapeClass
            }?.apply { isAccessible = true } ?: return
            val roundedCornerMethod = roundedShapeKtClass.declaredMethods.firstOrNull {
                it.name.startsWith("RoundedCornerShape-0680j_4") && it.parameterCount == 1
            }?.apply { isAccessible = true } ?: return
            val rounded28 = roundedCornerMethod.invoke(null, 28.0f) ?: return

            val boxScopeInstance = boxScopeInstClass.getField("INSTANCE").get(null) ?: return
            val boxAlignMethod = boxScopeInstClass.methods.firstOrNull {
                it.name == "align" && it.parameterCount == 2
            } ?: return
            val alignCompanion = alignmentClass.getField("Companion").get(null) ?: return
            val centerStart = alignCompanion.javaClass.getMethod("getCenterStart").invoke(alignCompanion) ?: return
            val centerEnd = alignCompanion.javaClass.getMethod("getCenterEnd").invoke(alignCompanion) ?: return
            val bottomCenter = alignCompanion.javaClass.getMethod("getBottomCenter").invoke(alignCompanion) ?: return

            val rememberLambdaMethod = composableLambdaKtClass.declaredMethods.firstOrNull {
                it.name == "rememberComposableLambda" && it.parameterCount == 5
            }?.apply { isAccessible = true } ?: return
            val androidViewMethod = androidViewKtClass.declaredMethods.firstOrNull {
                it.name == "AndroidView" && it.parameterCount == 6
            }?.apply { isAccessible = true } ?: return

            val sysuiTestTagKt = Reflect.findClassIfExists("com.android.systemui.compose.modifiers.SysuiTestTagKt", loader)
            val sysuiResTagMethod = sysuiTestTagKt?.declaredMethods?.firstOrNull {
                it.name == "sysuiResTag" && it.parameterCount == 2
            }?.apply { isAccessible = true }

            val fillWidthMod = fillMaxWidthMethod.invoke(null, modifierCompanion, 0.0f, 1, null) ?: return
            val pagerBaseMod = sysuiResTagMethod?.invoke(null, fillWidthMod, "media_carousel") ?: fillWidthMod
            val clippedCardBaseMod = run {
                val clipped = clipMethod.invoke(null, fillWidthMod, rounded28) ?: fillWidthMod
                if (sysuiResTagMethod != null) {
                    runCatching { sysuiResTagMethod.invoke(null, clipped, "qs_media_controls") }.getOrNull() ?: clipped
                } else clipped
            }
            val leftChevronMod = sizeVpMethod.invoke(
                null,
                boxAlignMethod.invoke(boxScopeInstance, modifierCompanion, centerStart),
                CHEVRON_SIZE_DP,
                CHEVRON_SIZE_DP,
            ) ?: return
            val rightChevronMod = sizeVpMethod.invoke(
                null,
                boxAlignMethod.invoke(boxScopeInstance, modifierCompanion, centerEnd),
                CHEVRON_SIZE_DP,
                CHEVRON_SIZE_DP,
            ) ?: return
            val dotsMod = sizeVpMethod.invoke(
                null,
                boxAlignMethod.invoke(boxScopeInstance, modifierCompanion, bottomCenter),
                120.0f,
                16.0f,
            ) ?: return

            val fn0Interfaces = arrayOf(fn0Class)
            val fn1Interfaces = arrayOf(fn1Class)
            val fn4Interfaces = arrayOf(fn4Class)

            fun fnProxy(tag: String, interfaces: Array<Class<*>> = fn1Interfaces, block: (Any?) -> Any?): Any =
                Proxy.newProxyInstance(
                    loader,
                    interfaces,
                    InvocationHandler { proxy, m, args ->
                        when (m.name) {
                            "invoke" -> block(args?.getOrNull(0))
                            "toString" -> tag
                            "hashCode" -> System.identityHashCode(proxy)
                            "equals" -> proxy === args?.getOrNull(0)
                            else -> null
                        }
                    },
                )

            fun pagerTouch(composer: Any, enabled: Boolean): PagerTouch {
                startGroup.invoke(composer, 0x2F4D4753)
                try {
                    val host = consume.invoke(composer, localView) as View
                    val remembered = rememberedValue.invoke(composer) as? PagerTouch
                    val touch = if (remembered != null && remembered.host === host) remembered else {
                        remembered?.release()
                        val guard = PagerTouch(host)
                        val watcher = fnProxy("MediaPagerMotionSpy") { event ->
                            guard.observe(event as MotionEvent)
                            unitInstance
                        }
                        guard.modifier = motionEventSpy.invoke(null, pagerBaseMod, watcher)
                        updateRememberedValue.invoke(composer, guard)
                        guard
                    }
                    touch.enabled = enabled
                    return touch
                } finally {
                    endGroup.invoke(composer)
                }
            }

            val leftFactory = fnProxy("MediaLeftChevronFactory") { ctx -> ChevronButtonView(ctx as Context, isRight = false) }
            val rightFactory = fnProxy("MediaRightChevronFactory") { ctx -> ChevronButtonView(ctx as Context, isRight = true) }
            val dotsFactory = fnProxy("MediaDotsFactory") { ctx -> PageDotsView(ctx as Context) }

            // SwipeToReveal supplies its foreground OffsetOverscrollEffect to this lambda. The
            // optimized PagerContent call drops that argument. Dismissible hosts have no effect.
            val foregroundEffect = ThreadLocal<Any?>()
            val effectType = horizontalPagerMethod.parameterTypes[13]
            Reflect.findClassIfExists("${mediaKtClass.name}\$\$ExternalSyntheticLambda65", loader)
                ?.declaredMethods?.firstOrNull { it.name == "invoke" && it.parameterCount == 3 }
                ?.let { foreground ->
                    deoptimizeSafe(foreground)
                    ModuleRuntime.hookFast("panels:media-reveal-effect", foreground, XposedInterface.Hooker { chain ->
                        val effect = chain.getArg(0)
                        if (!effectType.isInstance(effect)) return@Hooker chain.proceed()
                        val previous = foregroundEffect.get()
                        foregroundEffect.set(effect)
                        try {
                            chain.proceed()
                        } finally {
                            foregroundEffect.set(previous)
                        }
                    })
                }
            rowInsets.install(mediaKtClass, viewModelClass)
            deoptimizeSafe(pagerContentMethod)
            deoptimizeSafe(heroCarouselMethod)

            ModuleRuntime.hookFast("panels:media-full-pager-ctx", pagerContentMethod, XposedInterface.Hooker { chain ->
                if (!AospPanelsBridge.isPanelFeatureEnabled("media")) return@Hooker chain.proceed()
                val cs = chain.getArg(0) ?: return@Hooker chain.proceed()
                // CardCarouselContent rechecks falsing on each Initial down and includes it here.
                val scrollEnabled = chain.getArg(1) as Boolean
                val vm = chain.getArg(3) ?: return@Hooker chain.proceed()
                val style = chain.getArg(4) ?: return@Hooker chain.proceed()
                val f0 = chain.getArg(6)
                val f1 = chain.getArg(7)
                val prev = activePagerCtx.get()
                activePagerCtx.set(PagerContext(cs, scrollEnabled, vm, style, f0, f1))
                try {
                    chain.proceed()
                } finally {
                    activePagerCtx.set(prev)
                }
            })

            ModuleRuntime.hookFast("panels:media-full-horizontal-pager", heroCarouselMethod, XposedInterface.Hooker { chain ->
                val pCtx = activePagerCtx.get()
                if (pCtx == null || !AospPanelsBridge.isPanelFeatureEnabled("media")) {
                    return@Hooker chain.proceed()
                }
                val composer = chain.getArg(10) ?: return@Hooker chain.proceed()
                val pagerState = getPagerStateMethod.invoke(pCtx.carouselState) ?: return@Hooker chain.proceed()
                rowInsets.bind(pCtx.viewModel, pagerState)
                val cardCount = getPageCount.invoke(pagerState) as Int
                val curPage = (getCurrentPageMethod.invoke(pagerState) as Int)
                    .coerceIn(0, (cardCount - 1).coerceAtLeast(0))
                val touch = pagerTouch(composer, pCtx.userScrollEnabled)
                val previousContent = touch.pageContent
                val pageContentFn4 = if (previousContent != null && previousContent.matches(pCtx)) {
                    previousContent.block
                } else Proxy.newProxyInstance(
                    loader,
                    fn4Interfaces,
                    InvocationHandler { proxy, m, args ->
                        when (m.name) {
                            "invoke" -> {
                                val pageIdx = (args?.getOrNull(1) as? Number)?.toInt() ?: 0
                                val pageComposer = args?.getOrNull(2)
                                if (pageComposer != null && pageIdx in (getCards.invoke(pCtx.viewModel) as List<*>).indices) {
                                    cardMethod.invoke(
                                        null,
                                        pCtx.viewModel,
                                        pageIdx,
                                        pCtx.presentationStyle,
                                        pCtx.presentationStyle,
                                        clippedCardBaseMod,
                                        pCtx.onDismissOrClick0,
                                        pCtx.onDismissOrClick1,
                                        pageComposer,
                                        0,
                                    )
                                }
                                unitInstance
                            }
                            "toString" -> "MediaFullCardPageContent"
                            "hashCode" -> System.identityHashCode(proxy)
                            "equals" -> proxy === args?.getOrNull(0)
                            else -> null
                        }
                    },
                ).also { touch.pageContent = PageContent(pCtx, it) }
                val pageLambda = rememberLambdaMethod.invoke(null, 0x2F4D4544, true, pageContentFn4, composer, 54)

                // Even a single page must dispatch unconsumed drag/fling to the outer native
                // NestedDraggable (SwipeToReveal in QS, OverscrollToDismiss on dismissible hosts).
                horizontalPagerMethod.invoke(
                    null,
                    pagerState,
                    touch.modifier,
                    null,
                    null,
                    0,
                    16.0f,
                    null,
                    null,
                    pCtx.userScrollEnabled,
                    false,
                    null,
                    null,
                    null,
                    foregroundEffect.get(),
                    pageLambda,
                    composer,
                    196608,
                    24576,
                    PAGER_DEFAULTS,
                )

                if (cardCount > 1) {
                    // The native current-index effect animates CarouselState and synchronizes the
                    // other media hosts. Use the same tap protection as the transport controls.
                    val navCallback: (Int) -> Unit = { target ->
                        val vm = pCtx.viewModel
                        val select = fnProxy("MediaSelectCard", fn0Interfaces) {
                            if (target in (getCards.invoke(vm) as List<*>).indices) onCardSelected.invoke(vm, target)
                            unitInstance
                        }
                        runIfNotFalseTap.invoke(falsingSystem.get(vm), 2, select)
                    }
                    val leftUpdate = fnProxy("MediaLeftChevronUpdate") { v ->
                        (v as? ChevronButtonView)?.bindState(pCtx.userScrollEnabled && curPage > 0, curPage - 1, navCallback)
                        unitInstance
                    }
                    val rightUpdate = fnProxy("MediaRightChevronUpdate") { v ->
                        (v as? ChevronButtonView)?.bindState(pCtx.userScrollEnabled && curPage + 1 < cardCount, curPage + 1, navCallback)
                        unitInstance
                    }
                    val dotsUpdate = fnProxy("MediaDotsUpdate") { v ->
                        (v as? PageDotsView)?.bind(cardCount, curPage)
                        unitInstance
                    }
                    androidViewMethod.invoke(null, leftFactory, leftChevronMod, leftUpdate, composer, 0, 0)
                    androidViewMethod.invoke(null, rightFactory, rightChevronMod, rightUpdate, composer, 0, 0)
                    androidViewMethod.invoke(null, dotsFactory, dotsMod, dotsUpdate, composer, 0, 0)
                }
                null
            })

            HookLog.i(TAG, "Installed marble full-width 28dp Media HorizontalPager + < / > arrows + page indicator dots")
        }.onFailure {
            HookLog.w(TAG, "MediaFullCardPagerHooker skipped", it)
        }
    }
}
