package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.view.View
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Executable
import java.lang.reflect.InvocationHandler
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy
import kotlin.math.min

/**
 * Replaces Android 17 `remedia` `HorizontalCenteredHeroCarousel` (which rendered a 48dp peeking right
 * capsule on multi-session playback) with `marble` (Evolution X 12.4 Android 17)'s full-width `28dp`
 * rounded card `HorizontalPager` + `<` / `>` page-switch arrows + bottom-center `• ◦` page indicator dots
 * across BOTH Unlocked Shade/QS and Lockscreen.
 */
internal object MediaFullCardPagerHooker {
    private const val TAG = "ColorOSNative-MediaPager"

    private data class PagerContext(
        val carouselState: Any,
        val userScrollEnabled: Boolean,
        val uiBehavior: Any,
        val viewModel: Any,
        val presentationStyle: Any,
        val roundedShape: Any,
        val onDismissOrClick0: Any?,
        val onDismissOrClick1: Any?,
    )

    private val activePagerCtx = ThreadLocal<PagerContext?>()
    private val multiCardInsetActive = ThreadLocal<Boolean>()

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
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
            val paddingKtClass = Reflect.findClassIfExists(
                "androidx.compose.foundation.layout.PaddingKt",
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
            val fn1Class = Reflect.findClassIfExists("kotlin.jvm.functions.Function1", loader) ?: return
            val fn4Class = Reflect.findClassIfExists("kotlin.jvm.functions.Function4", loader) ?: return
            val unitInstance = Reflect.findClassIfExists("kotlin.Unit", loader)?.getField("INSTANCE")?.get(null) ?: return
            val continuationClass = Reflect.findClassIfExists("kotlin.coroutines.Continuation", loader)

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
            val requestScrollToPageMethod = pagerStateClass.methods.firstOrNull {
                it.name.startsWith("requestScrollToPage") && it.parameterCount >= 1
            }
            val animateScrollToItemMethod = carouselStateClass.methods.firstOrNull {
                it.name == "animateScrollToItem" && it.parameterCount == 3
            }
            val animSpecKtClass = Reflect.findClassIfExists("androidx.compose.animation.core.AnimationSpecKt", loader)
            val springDefaultMethod = animSpecKtClass?.declaredMethods?.firstOrNull {
                it.name == "spring\$default" && it.parameterCount == 5
            }?.apply { isAccessible = true }
            val getApplyCoroutineCtxMethod = composerClass.methods.firstOrNull {
                it.name == "getApplyCoroutineContext" && it.parameterCount == 0
            }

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

            val paddingDefaultMethod = paddingKtClass.declaredMethods.firstOrNull {
                it.name.startsWith("padding-qDBjuR0\$default") && it.parameterCount == 7
            }?.apply { isAccessible = true }

            val fillWidthMod = fillMaxWidthMethod.invoke(null, modifierCompanion, 0.0f, 1, null) ?: return
            val clippedCardBaseMod = run {
                val clipped = clipMethod.invoke(null, fillWidthMod, rounded28) ?: fillWidthMod
                if (sysuiResTagMethod != null) {
                    runCatching { sysuiResTagMethod.invoke(null, clipped, "qs_media_controls") }.getOrNull() ?: clipped
                } else clipped
            }
            val leftChevronMod = sizeVpMethod.invoke(
                null,
                boxAlignMethod.invoke(boxScopeInstance, modifierCompanion, centerStart),
                44.0f,
                48.0f,
            ) ?: return
            val rightChevronMod = sizeVpMethod.invoke(
                null,
                boxAlignMethod.invoke(boxScopeInstance, modifierCompanion, centerEnd),
                44.0f,
                48.0f,
            ) ?: return
            val dotsMod = sizeVpMethod.invoke(
                null,
                boxAlignMethod.invoke(boxScopeInstance, modifierCompanion, bottomCenter),
                120.0f,
                16.0f,
            ) ?: return

            var getCardsMethodCache: Method? = null
            fun resolveCardCount(vm: Any?): Int {
                if (vm == null) return 0
                val m = getCardsMethodCache ?: vm.javaClass.methods.firstOrNull {
                    it.name == "getCards" && it.parameterCount == 0
                }?.also { getCardsMethodCache = it }
                return ((runCatching { m?.invoke(vm) }.getOrNull()) as? List<*>)?.size ?: 0
            }

            val contInterfaces = continuationClass?.let { arrayOf(it) }
            val fn1Interfaces = arrayOf(fn1Class)
            val fn4Interfaces = arrayOf(fn4Class)
            val cachedSpring = runCatching { springDefaultMethod?.invoke(null, 0.0f, 420.0f, null, 5, null) }.getOrNull()

            fun scrollPagerTo(carouselState: Any, pagerState: Any, targetPage: Int, applyCoroutineCtx: Any?) {
                val animated = runCatching {
                    if (animateScrollToItemMethod != null && contInterfaces != null && applyCoroutineCtx != null && cachedSpring != null) {
                        val cont = Proxy.newProxyInstance(
                            loader,
                            contInterfaces,
                            InvocationHandler { proxy, m, args ->
                                when (m.name) {
                                    "getContext" -> applyCoroutineCtx
                                    "resumeWith" -> null
                                    "toString" -> "MediaPagerScrollContinuation"
                                    "hashCode" -> System.identityHashCode(proxy)
                                    "equals" -> proxy === args?.getOrNull(0)
                                    else -> null
                                }
                            },
                        )
                        animateScrollToItemMethod.invoke(carouselState, targetPage, cachedSpring, cont)
                        true
                    } else false
                }.getOrDefault(false)
                if (!animated && requestScrollToPageMethod != null) {
                    runCatching {
                        if (requestScrollToPageMethod.parameterCount == 2) {
                            requestScrollToPageMethod.invoke(pagerState, targetPage, 0.0f)
                        } else {
                            requestScrollToPageMethod.invoke(pagerState, targetPage)
                        }
                    }
                }
            }

            fun fn1Proxy(tag: String, block: (Any?) -> Any?): Any =
                Proxy.newProxyInstance(
                    loader,
                    fn1Interfaces,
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

            val leftFactory = fn1Proxy("MediaLeftChevronFactory") { ctx -> ChevronButtonView(ctx as Context, isRight = false) }
            val rightFactory = fn1Proxy("MediaRightChevronFactory") { ctx -> ChevronButtonView(ctx as Context, isRight = true) }
            val dotsFactory = fn1Proxy("MediaDotsFactory") { ctx -> PageDotsView(ctx as Context) }

            deoptimizeSafe(pagerContentMethod)
            deoptimizeSafe(heroCarouselMethod)

            ModuleRuntime.hookFast("panels:media-full-pager-ctx", pagerContentMethod, XposedInterface.Hooker { chain ->
                if (!AospPanelsBridge.isPanelFeatureEnabled("media")) return@Hooker chain.proceed()
                val cs = chain.getArg(0) ?: return@Hooker chain.proceed()
                val scrollEnabled = (chain.getArg(1) as? Boolean) ?: true
                val behavior = chain.getArg(2) ?: return@Hooker chain.proceed()
                val vm = chain.getArg(3) ?: return@Hooker chain.proceed()
                val style = chain.getArg(4) ?: return@Hooker chain.proceed()
                val shape = chain.getArg(5) ?: rounded28
                val f0 = chain.getArg(6)
                val f1 = chain.getArg(7)
                val prev = activePagerCtx.get()
                activePagerCtx.set(PagerContext(cs, scrollEnabled, behavior, vm, style, shape, f0, f1))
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
                val cardCount = resolveCardCount(pCtx.viewModel)
                val curPage = ((getCurrentPageMethod.invoke(pagerState) as? Number)?.toInt() ?: 0)
                    .coerceIn(0, (cardCount - 1).coerceAtLeast(0))
                val applyCoroutineCtx = runCatching { getApplyCoroutineCtxMethod?.invoke(composer) }.getOrNull()

                val pageContentFn4 = Proxy.newProxyInstance(
                    loader,
                    fn4Interfaces,
                    InvocationHandler { proxy, m, args ->
                        when (m.name) {
                            "invoke" -> {
                                val pageIdx = (args?.getOrNull(1) as? Number)?.toInt() ?: 0
                                val pageComposer = args?.getOrNull(2)
                                val liveCount = resolveCardCount(pCtx.viewModel)
                                if (pageComposer != null && pageIdx in 0 until liveCount) {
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
                )
                val pageLambda = rememberLambdaMethod.invoke(null, 0x2F4D4544, true, pageContentFn4, composer, 54)

                // Default mask 16092 = 4|8|16|64|128|512|1024|2048|4096|8192 (supplies Fill PageSize, native flingBehavior, SnapPosition.Start, OverscrollEffect)
                horizontalPagerMethod.invoke(
                    null,
                    pagerState,
                    fillWidthMod,
                    null,
                    null,
                    0,
                    16.0f,
                    null,
                    null,
                    pCtx.userScrollEnabled && cardCount > 1,
                    false,
                    null,
                    null,
                    null,
                    null,
                    pageLambda,
                    composer,
                    196656,
                    24576,
                    16092,
                )

                if (cardCount > 1) {
                    val navCallback: (Int) -> Unit = { target ->
                        val clamped = target.coerceIn(0, (resolveCardCount(pCtx.viewModel) - 1).coerceAtLeast(0))
                        scrollPagerTo(pCtx.carouselState, pagerState, clamped, applyCoroutineCtx)
                    }
                    val leftUpdate = fn1Proxy("MediaLeftChevronUpdate") { v ->
                        (v as? ChevronButtonView)?.bindState(curPage > 0, (curPage - 1).coerceAtLeast(0), navCallback)
                        unitInstance
                    }
                    val rightUpdate = fn1Proxy("MediaRightChevronUpdate") { v ->
                        val maxIdx = (cardCount - 1).coerceAtLeast(0)
                        (v as? ChevronButtonView)?.bindState(curPage < maxIdx, min(maxIdx, curPage + 1), navCallback)
                        unitInstance
                    }
                    val dotsUpdate = fn1Proxy("MediaDotsUpdate") { v ->
                        (v as? PageDotsView)?.bind(cardCount, curPage)
                        unitInstance
                    }
                    androidViewMethod.invoke(null, leftFactory, leftChevronMod, leftUpdate, composer, 0, 0)
                    androidViewMethod.invoke(null, rightFactory, rightChevronMod, rightUpdate, composer, 0, 0)
                    androidViewMethod.invoke(null, dotsFactory, dotsMod, dotsUpdate, composer, 0, 0)
                }
                null
            })

            // Shift middle-row Title/Artist (+28dp start) and Play/Pause (+28dp end) inward ONLY when cardCount > 1
            // so left `<` and right `>` arrows never overlap text or the Play/Pause button (matching marble 1:1).
            if (paddingDefaultMethod != null) {
                mediaKtClass.declaredMethods.firstOrNull {
                    it.name == "CardForegroundContent" && it.parameterCount >= 8
                }?.let { fgContentMethod ->
                    val vmIdx = fgContentMethod.parameterTypes.indexOfFirst { it.simpleName == "MediaViewModel" }
                    if (vmIdx >= 0) {
                        deoptimizeSafe(fgContentMethod)
                        ModuleRuntime.hookFast("panels:media-fg-multi-track", fgContentMethod, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isPanelFeatureEnabled("media")) return@Hooker chain.proceed()
                            val vm = chain.getArg(vmIdx)
                            val multi = resolveCardCount(vm) > 1
                            val prev = multiCardInsetActive.get()
                            multiCardInsetActive.set(multi)
                            try {
                                chain.proceed()
                            } finally {
                                multiCardInsetActive.set(prev)
                            }
                        })
                    }
                }

                mediaKtClass.declaredMethods.firstOrNull {
                    it.name.startsWith("Metadata-") && it.parameterTypes.contains(modifierClass)
                }?.let { metaMethod ->
                    val modIdx = metaMethod.parameterTypes.indexOfFirst { it == modifierClass }
                    if (modIdx >= 0) {
                        deoptimizeSafe(metaMethod)
                        ModuleRuntime.hookFast("panels:media-meta-multi-inset", metaMethod, XposedInterface.Hooker { chain ->
                            if (multiCardInsetActive.get() == true && AospPanelsBridge.isPanelFeatureEnabled("media")) {
                                val origMod = chain.getArg(modIdx)
                                if (origMod != null) {
                                    val padded = runCatching {
                                        paddingDefaultMethod.invoke(null, origMod, 28.0f, 0.0f, 0.0f, 0.0f, 14, null)
                                    }.getOrNull()
                                    if (padded != null) {
                                        val args = chain.args.toTypedArray()
                                        args[modIdx] = padded
                                        val chgIdx = args.lastIndex
                                        if (chgIdx > modIdx && args[chgIdx] is Int) {
                                            args[chgIdx] = (args[chgIdx] as Int) and -458753
                                        }
                                        return@Hooker chain.proceed(args)
                                    }
                                }
                            }
                            chain.proceed()
                        })
                    }
                }

                mediaKtClass.declaredMethods.firstOrNull {
                    it.name.startsWith("PlayPauseAction-") && it.parameterTypes.contains(modifierClass)
                }?.let { ppMethod ->
                    val modIdx = ppMethod.parameterTypes.indexOfFirst { it == modifierClass }
                    if (modIdx >= 0) {
                        deoptimizeSafe(ppMethod)
                        ModuleRuntime.hookFast("panels:media-playpause-multi-inset", ppMethod, XposedInterface.Hooker { chain ->
                            if (multiCardInsetActive.get() == true && AospPanelsBridge.isPanelFeatureEnabled("media")) {
                                val origMod = chain.getArg(modIdx) ?: modifierCompanion
                                val padded = runCatching {
                                    paddingDefaultMethod.invoke(null, origMod, 0.0f, 0.0f, 28.0f, 0.0f, 11, null)
                                }.getOrNull()
                                if (padded != null) {
                                    val args = chain.args.toTypedArray()
                                    args[modIdx] = padded
                                    val chgIdx = args.lastIndex
                                    if (chgIdx > modIdx && args[chgIdx] is Int) {
                                        args[chgIdx] = (args[chgIdx] as Int) and -458753
                                    }
                                    return@Hooker chain.proceed(args)
                                }
                            }
                            chain.proceed()
                        })
                    }
                }
            }

            HookLog.i(TAG, "Installed marble full-width 28dp Media HorizontalPager + < / > arrows + page indicator dots")
        }.onFailure {
            HookLog.w(TAG, "MediaFullCardPagerHooker skipped", it)
        }
    }
}
