package dev.nonlog.colorosnative.panels;

import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.function.Supplier;

final class ShadeLayout {
    private Method consume;
    private Method editing;
    private Object headerSize;
    private boolean headerSlotInstalled;
    private float headerTranslation;
    private Object localView;
    private LockscreenQsMotion lockMotion;
    private boolean lockedShade;
    private boolean measuringExpanded;
    private boolean measuringStackedGrid;
    final CombinedMedia media;
    private boolean open;
    private float qsExpansion;
    private Method readHeaderSize;
    private final PanelRuntime runtime;
    float shadeExpansion;
    final CombinedTouch touch;
    private Method viewAlpha;
    private Method viewMotion;
    private Method writeHeaderSize;
    final NotificationCards cards = new NotificationCards();
    final NotificationStackScrim notificationScrim = new NotificationStackScrim();
    private WeakReference<Object> headerController = new WeakReference<>(null);
    private WeakReference<Fragment> selected = new WeakReference<>(null);
    private WeakReference<ShadeDecor> decor = new WeakReference<>(null);
    private WeakReference<Object> model = new WeakReference<>(null);
    private final ThreadLocal<ShadeDecor> brightnessBox = new ThreadLocal<>();
    private final ThreadLocal<ShadeDecor> headerBox = new ThreadLocal<>();
    private String warning = "";
    final CombinedBrightness brightness = new CombinedBrightness(new Supplier() {
        @Override // java.util.function.Supplier
        public final Object get() {
            try { return lambda$new$0(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
        }
    });

    interface TileColorReader {
        ShadeDecor.ButtonColors read(Object obj) throws ReflectiveOperationException;
    }

    ShadeLayout(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
        this.touch = new CombinedTouch(panelRuntime);
        this.media = new CombinedMedia(panelRuntime, this);
    }

    public /* synthetic */ Object lambda$new$0() throws Throwable {
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor == null) {
            return null;
        }
        return shadeDecor.slider;
    }

    void select(Fragment fragment) {
        if (this.selected.get() != fragment) {
            this.selected = new WeakReference<>(fragment);
        }
    }

    void clear() {
        this.runtime.settingsLaunch.reset();
        this.media.bind(null);
        this.touch.reset();
        this.headerController.clear();
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor != null) {
            shadeDecor.dispose();
        }
        this.selected.clear();
        this.decor.clear();
        this.model.clear();
        this.open = false;
        this.lockedShade = false;
        if (!AospPanelsBridge.isLockscreenNotificationCardsEnabled()) {
            this.cards.clear();
        }
        this.notificationScrim.release();
        this.shadeExpansion = 0.0f;
        this.qsExpansion = 0.0f;
        AospPanelsBridge.updateCurrentQsExpansion(0.0f);
        this.headerTranslation = 0.0f;
        this.warning = "";
    }

    void warn(Throwable th) {
        String string = th.toString();
        if (string.equals(this.warning)) {
            return;
        }
        this.warning = string;
        this.runtime.module.log(5, "ColorOSNative-Panels", "Combined shade layout", th);
    }

    void install(Class<?> cls) {
        try {
            this.cards.install(this.runtime);
        } catch (Exception e) {
            warn(e);
        }
        try {
            this.notificationScrim.install(this.runtime);
        } catch (Exception e2) {
            warn(e2);
        }
        try {
            this.editing = cls.getDeclaredMethod("isCustomizing", new Class[0]);
            this.runtime.module.hook(cls.getDeclaredMethod("onCreateView", LayoutInflater.class, ViewGroup.class, Bundle.class)).setId("native-panels:shade-header").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$1(chain);
                }
            });
            Method declaredMethod = cls.getDeclaredMethod("QuickSettingsElement", this.runtime.type("com.android.compose.animation.scene.ContentScope"), this.runtime.type("androidx.compose.ui.Modifier"), this.runtime.type("androidx.compose.runtime.Composer"), Integer.TYPE);
            this.runtime.module.hook(declaredMethod).setId("native-panels:expanded-header-space").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$2(chain);
                }
            });
            this.runtime.module.deoptimize(declaredMethod);
            Class<?> clsType = this.runtime.type("com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel");
            try {
                this.viewMotion = clsType.getMethod("getViewTranslationY", new Class[0]);
                this.viewAlpha = clsType.getMethod("getViewAlpha", new Class[0]);
                final Method method = clsType.getMethod("getPanelExpansionFraction", new Class[0]);
                this.runtime.module.hook(this.viewAlpha).setId("native-panels:qs-pull-alpha").intercept(new XposedInterface.Hooker() {
                    public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                        return lambda$install$3(method, chain);
                    }
                });
                this.runtime.module.deoptimize(this.runtime.type(cls.getName() + "$$ExternalSyntheticLambda5").getDeclaredMethod("invoke", Object.class));
                this.lockMotion = new LockscreenQsMotion(this.runtime, this, clsType);
            } catch (Exception e3) {
                warn(e3);
            }
            try {
                this.headerSize = this.runtime.type("androidx.compose.runtime.SnapshotStateKt").getMethod("mutableStateOf$default", Object.class).invoke(null, 0L);
                this.readHeaderSize = this.runtime.type("androidx.compose.runtime.State").getMethod("getValue", new Class[0]);
                this.writeHeaderSize = this.runtime.type("androidx.compose.runtime.MutableState").getMethod("setValue", Object.class);
            } catch (Exception e4) {
                warn(e4);
            }
            this.runtime.module.hook(clsType.getDeclaredMethod("getQqsHeaderHeight", new Class[0])).setId("native-panels:shade-header-space").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$4(chain);
                }
            });
            this.runtime.module.hook(cls.getDeclaredMethod("setQsExpansion", Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE)).setId("native-panels:slider-expansion").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$5(chain);
                }
            });
        } catch (Exception e5) {
            warn(e5);
        }
        try {
            Class<?> clsType2 = this.runtime.type("androidx.compose.runtime.Composer");
            this.consume = clsType2.getMethod("consume", this.runtime.type("androidx.compose.runtime.CompositionLocal"));
            this.localView = this.runtime.type("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalView", new Class[0]).invoke(null, Reflect.EMPTY_ARGS);
            this.runtime.module.hook(this.runtime.type("androidx.compose.ui.res.PrimitiveResources_androidKt").getMethod("dimensionResource", Integer.TYPE, clsType2, Integer.TYPE)).setId("native-panels:shade-tile-dimensions").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$6(chain);
                }
            });
            try {
                installHeaderSlot(cls, clsType2);
            } catch (Exception e6) {
                warn(e6);
            }
            try {
                this.media.install(clsType2);
            } catch (Exception e7) {
                warn(e7);
            }
            try {
                installStackedMediaSpacing(clsType2);
            } catch (Exception e8) {
                warn(e8);
            }
            installSlider(clsType2);
        } catch (Exception e9) {
            warn(e9);
        }
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        if (this.runtime.combinedQs.status == PanelIds.string.combined_selected && (objProceed instanceof FrameLayout)) {
            FrameLayout frameLayout = (FrameLayout) objProceed;
            try {
                ShadeDecor shadeDecor = this.decor.get();
                boolean z = shadeDecor != null && shadeDecor.orientationChangedTo(frameLayout);
                if (shadeDecor != null) {
                    shadeDecor.dispose();
                }
                Fragment fragment = (Fragment) chain.getThisObject();
                select(fragment);
                this.model = new WeakReference<>(Reflect.get(fragment, "viewModel"));
                ShadeDecor shadeDecor2 = new ShadeDecor(frameLayout, this, this.runtime);
                this.decor = new WeakReference<>(shadeDecor2);
                try {
                    shadeDecor2.slider = Reflect.call(Reflect.call(this.model.get(), "getContainerViewModel"), "getBrightnessSliderViewModel");
                } catch (Throwable unused) {
                }
                this.media.bind(this.model.get());
                if (z) {
                    resetGeometry(shadeDecor2, true);
                }
                shadeDecor2.install();
                if (!this.headerSlotInstalled) {
                    frameLayout.addView(shadeDecor2.createHeaderHost(frameLayout.getContext()));
                }
                shadeDecor2.setOpen(this.open, this.lockedShade);
                shadeDecor2.expansion(this.qsExpansion);
                shadeDecor2.headerTranslation(this.open ? this.headerTranslation : 0.0f);
                if (this.headerController.get() != null) {
                    shadeDecor2.bindHeader(this.headerController.get());
                }
            } catch (Exception e) {
                warn(e);
            }
        }
        return objProceed;
    }

    public /* synthetic */ Object lambda$install$2(XposedInterface.Chain chain) throws Throwable {
        boolean z = this.measuringExpanded;
        this.measuringExpanded = chain.getThisObject() == this.selected.get();
        try {
            return chain.proceed();
        } finally {
            this.measuringExpanded = z;
        }
    }

    public /* synthetic */ Object lambda$install$3(Method method, XposedInterface.Chain chain) throws Throwable {
        float fFloatValue = ((Float) chain.proceed()).floatValue();
        Object thisObject = chain.getThisObject();
        if (thisObject != this.model.get()) {
            return Float.valueOf(fFloatValue);
        }
        float fFloatValue2 = ((Float) method.invoke(thisObject, Reflect.EMPTY_ARGS)).floatValue();
        if (this.lockedShade) {
            return Float.valueOf(CombinedQsExpansion.lockedProgress(fFloatValue, fFloatValue2));
        }
        if (!Float.isFinite(fFloatValue2) || fFloatValue2 >= 1.0f) {
            return Float.valueOf(AospPanelsBridge.resolveFullShadeQsAlpha(fFloatValue, fFloatValue2));
        }
        int i = AnonymousClass1.$SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane[this.runtime.combinedQs.expansion.pane().ordinal()];
        if (i == 1) {
            return Float.valueOf(AospPanelsBridge.portraitQsPullAlpha(fFloatValue2));
        }
        if (i == 2) {
            return Float.valueOf(ShadePullMotion.splitContentAlpha(fFloatValue2));
        }
        return Float.valueOf(AospPanelsBridge.resolveStockPaneQsPullAlpha(fFloatValue, fFloatValue2));
    }

    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane;

        static {
            int[] iArr = new int[ShadePullMotion.Pane.values().length];
            $SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane = iArr;
            try {
                iArr[ShadePullMotion.Pane.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane[ShadePullMotion.Pane.SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public /* synthetic */ Object lambda$install$4(XposedInterface.Chain chain) throws Throwable {
        Method method;
        int iIntValue = ((Integer) chain.proceed()).intValue();
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor != null && chain.getThisObject() == this.model.get()) {
            Object obj = this.headerSize;
            if (obj != null && (method = this.readHeaderSize) != null) {
                method.invoke(obj, Reflect.EMPTY_ARGS);
            }
            boolean zSplitLayout = shadeDecor.splitLayout();
            if (this.measuringExpanded) {
                return Integer.valueOf(shadeDecor.expandedGridHeaderHeight(zSplitLayout));
            }
            return Integer.valueOf(zSplitLayout ? shadeDecor.gridHeaderHeight() : Math.max(iIntValue, shadeDecor.headerHeight()));
        }
        return Integer.valueOf(iIntValue);
    }

    public /* synthetic */ Object lambda$install$5(XposedInterface.Chain chain) throws Throwable {
        if (chain.getThisObject() == this.selected.get()) {
            float fFloatValue = ((Float) chain.getArg(0)).floatValue();
            float fFloatValue2 = ((Float) chain.getArg(1)).floatValue();
            float fPanelFraction = this.runtime.combinedQs.expansion.panelFraction(fFloatValue2);
            this.qsExpansion = this.runtime.settingsLaunch.sceneDuringExit(this.runtime.combinedQs.expansion.gridFraction(fFloatValue, fFloatValue2), fFloatValue2);
            ShadeDecor shadeDecor = this.decor.get();
            AospPanelsBridge.updateCurrentQsExpansion(this.qsExpansion, shadeDecor != null && shadeDecor.lockedShade);
            float fFloatValue3 = ((Float) chain.getArg(2)).floatValue();
            this.headerTranslation = this.runtime.settingsLaunch.translationDuringExit(fFloatValue3);
            if (shadeDecor != null) {
                shadeDecor.expansion(this.qsExpansion);
                shadeDecor.headerTranslation(this.headerTranslation);
            }
            float f = this.qsExpansion;
            float origSquish = ((Float) chain.getArg(3)).floatValue();
            float fSquish = 1.0f;
            if (fFloatValue != f || this.headerTranslation != fFloatValue3 || fPanelFraction != fFloatValue2 || origSquish != fSquish) {
                return chain.proceed(new Object[]{Float.valueOf(f), Float.valueOf(fPanelFraction), Float.valueOf(this.headerTranslation), Float.valueOf(fSquish)});
            }
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$6(XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor != null) {
            int iIntValue = ((Integer) chain.getArg(0)).intValue();
            if (iIntValue != 0) {
                if (this.measuringExpanded && iIntValue == shadeDecor.panelPaddingTop && ownsComposition(shadeDecor, chain.getArg(1))) {
                    return Float.valueOf(0.0f);
                }
                if (shadeDecor.isTileGap(iIntValue) && ownsComposition(shadeDecor, chain.getArg(1))) {
                    return Float.valueOf(8.0f);
                }
            }
        }
        return chain.proceed();
    }

    private void installStackedMediaSpacing(Class<?> cls) throws ReflectiveOperationException {
        Class<?> clsType = this.runtime.type("kotlin.jvm.functions.Function2");
        Method declaredMethod = this.runtime.type("com.android.systemui.qs.composefragment.QSFragmentComposeKt").getDeclaredMethod("QuickSettingsLayout", clsType, clsType, clsType, Boolean.TYPE, cls, Integer.TYPE);
        Method declaredMethod2 = this.runtime.type("com.android.systemui.qs.ui.composable.QuickSettingsShade$Dimensions").getDeclaredMethod("getVerticalPadding", cls, Integer.TYPE);
        final Method declaredMethod3 = this.runtime.type("com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel").getDeclaredMethod("getQsMediaVisible", new Class[0]);
        this.runtime.module.hook(declaredMethod).setId("native-panels:expanded-stacked-grid").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installStackedMediaSpacing$7(chain);
            }
        });
        this.runtime.module.hook(declaredMethod2).setId("native-panels:stacked-media-spacing").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installStackedMediaSpacing$8(declaredMethod3, chain);
            }
        });
        this.runtime.module.deoptimize(declaredMethod);
    }

    public /* synthetic */ Object lambda$installStackedMediaSpacing$7(XposedInterface.Chain chain) throws Throwable {
        boolean z = this.measuringStackedGrid;
        this.measuringStackedGrid = !((Boolean) chain.getArg(3)).booleanValue();
        try {
            return chain.proceed();
        } finally {
            this.measuringStackedGrid = z;
        }
    }

    public /* synthetic */ Object lambda$installStackedMediaSpacing$8(Method method, XposedInterface.Chain chain) throws Throwable {
        float fFloatValue = ((Float) chain.proceed()).floatValue();
        if (!this.measuringStackedGrid) {
            return Float.valueOf(fFloatValue);
        }
        this.measuringStackedGrid = false;
        ShadeDecor shadeDecorCompositionOwner = compositionOwner(chain.getArg(0));
        Object obj = this.model.get();
        if (shadeDecorCompositionOwner != null && !shadeDecorCompositionOwner.splitLayout() && obj != null && ((Boolean) method.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue()) {
            fFloatValue = Math.min(fFloatValue, 8.0f);
        }
        return Float.valueOf(fFloatValue);
    }

    private void installHeaderSlot(Class<?> cls, Class<?> cls2) throws Exception {
        Class<?> clsType = this.runtime.type("androidx.compose.ui.Modifier");
        final Class<?> clsType2 = this.runtime.type("kotlin.jvm.functions.Function1");
        final Method method = this.runtime.type("androidx.compose.ui.viewinterop.AndroidView_androidKt").getMethod("AndroidView", clsType2, clsType, clsType2, cls2, Integer.TYPE, Integer.TYPE);
        final Object objInvoke = this.runtime.type("androidx.compose.foundation.layout.SizeKt").getMethod("fillMaxWidth", clsType, Float.TYPE).invoke(null, clsType.getField("Companion").get(null), Float.valueOf(1.0f));
        Method declaredMethod = this.runtime.type("com.android.compose.animation.scene.SceneTransitionLayoutKt").getDeclaredMethod("SceneTransitionLayout", this.runtime.type("com.android.compose.animation.scene.SceneTransitionLayoutState"), clsType, this.runtime.type("com.android.compose.animation.scene.SceneTransitions"), this.runtime.type("com.android.compose.animation.scene.SwipeSourceDetector"), this.runtime.type("com.android.compose.animation.scene.SwipeDetector"), Float.TYPE, Boolean.TYPE, String.class, clsType2, cls2, Integer.TYPE, Integer.TYPE);
        Method declaredMethod2 = cls.getDeclaredMethod("CollapsableQuickSettingsSTL", cls2, Integer.TYPE);
        this.runtime.module.hook(declaredMethod2).setId("native-panels:qs-header-container").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installHeaderSlot$9(chain);
            }
        });
        this.runtime.module.hook(declaredMethod).setId("native-panels:qs-content-header").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installHeaderSlot$11(clsType2, method, objInvoke, chain);
            }
        });
        this.runtime.module.deoptimize(declaredMethod2);
        this.headerSlotInstalled = true;
    }

    public /* synthetic */ Object lambda$installHeaderSlot$9(XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecor = this.headerBox.get();
        this.headerBox.set(isSelected(chain.getThisObject()) ? this.decor.get() : null);
        try {
            return chain.proceed();
        } finally {
            ThreadLocal<ShadeDecor> threadLocal = this.headerBox;
            if (shadeDecor == null) {
                threadLocal.remove();
            } else {
                threadLocal.set(shadeDecor);
            }
        }
    }

    public /* synthetic */ Object lambda$installHeaderSlot$11(Class cls, Method method, Object obj, XposedInterface.Chain chain) throws Throwable {
        if (!"QuickSettings".equals(chain.getArg(7))) {
            return chain.proceed();
        }
        Object arg = chain.getArg(9);
        final ShadeDecor shadeDecor = this.headerBox.get();
        if (shadeDecor == null) {
            return chain.proceed();
        }
        this.headerBox.remove();
        try {
            Object objProceed = chain.proceed();
            if (shadeDecor.headerFactory == null) {
                shadeDecor.headerFactory = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj2, Method method2, Object[] objArr) throws Throwable {
                        return ShadeLayout.lambda$installHeaderSlot$10(shadeDecor, obj2, method2, objArr);
                    }
                });
            }
            method.invoke(null, shadeDecor.headerFactory, obj, null, arg, 0, 4);
            return objProceed;
        } finally {
            this.headerBox.set(shadeDecor);
        }
    }

    static /* synthetic */ Object lambda$installHeaderSlot$10(ShadeDecor shadeDecor, Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "QS header";
            case "equals":
                return Boolean.valueOf(obj == objArr[0]);
            case "invoke":
                return shadeDecor.createHeaderHost((Context) objArr[0]);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj));
            default:
                throw new UnsupportedOperationException(method.getName());
        }
    }

    private boolean ownsComposition(ShadeDecor shadeDecor, Object obj) {
        try {
            View view = (View) this.consume.invoke(obj, this.localView);
            while (view != null) {
                if (view == shadeDecor.frame) {
                    return true;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            return false;
        } catch (Exception e) {
            warn(e);
            return false;
        }
    }

    private void installSlider(Class<?> cls) throws Exception {
        Class<?> clsType = this.runtime.type("androidx.compose.ui.Modifier");
        Class<?> clsType2 = this.runtime.type("com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel");
        try {
            this.brightness.install(this.runtime);
        } catch (Exception e) {
            this.brightness.failed(e);
            warn(e);
        }
        Method declaredMethod = this.runtime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderKt").getDeclaredMethod("BrightnessSliderContainer", clsType2, clsType, this.runtime.type("com.android.systemui.brightness.ui.compose.ContainerColors"), this.runtime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions"), cls, Integer.TYPE, Integer.TYPE);
        final Method method = this.runtime.type("androidx.compose.runtime.SnapshotStateKt").getMethod("mutableStateOf$default", Object.class);
        final Method method2 = this.runtime.type("androidx.compose.runtime.State").getMethod("getValue", new Class[0]);
        final Method method3 = this.runtime.type("androidx.compose.runtime.MutableState").getMethod("setValue", Object.class);
        this.runtime.module.hook(declaredMethod).setId("native-panels:shade-brightness").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installSlider$12(method, method2, method3, chain);
            }
        });
        try {
            installInlineButton(this.runtime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderKt"), clsType, cls);
        } catch (Exception e2) {
            warn(e2);
        }
        this.runtime.module.hook(clsType2.getDeclaredMethod("setIsDragging", Boolean.TYPE)).setId("native-panels:qs-brightness-inline").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installSlider$13(chain);
            }
        });
        this.runtime.module.hook(clsType2.getDeclaredMethod("getShowMirror", new Class[0])).setId("native-panels:systemui-brightness-overlay").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installSlider$14(chain);
            }
        });
        this.runtime.module.deoptimize(declaredMethod);
        try {
            this.runtime.module.deoptimize(this.runtime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderKt$$ExternalSyntheticLambda4").getDeclaredMethod("invoke", Object.class));
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ Object lambda$installSlider$12(Method method, Method method2, Method method3, XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecor = this.brightnessBox.get();
        ShadeDecor shadeDecorCompositionOwner = compositionOwner(chain.getArg(4));
        if (shadeDecorCompositionOwner != null) {
            shadeDecorCompositionOwner.slider = chain.getArg(0);
            shadeDecorCompositionOwner.preview.attachState(method, method2, method3);
        }
        this.brightnessBox.set(shadeDecorCompositionOwner);
        if (shadeDecorCompositionOwner != null) {
            try {
                if (this.lockMotion != null) {
                    Object[] array = chain.getArgs().toArray();
                    int iIntValue = ((Integer) array[6]).intValue();
                    try {
                        array[1] = this.lockMotion.sliderModifier((iIntValue & 2) != 0 ? null : array[1]);
                        array[5] = Integer.valueOf(((Integer) array[5]).intValue() & (-113));
                        array[6] = Integer.valueOf(iIntValue & (-3));
                        Object objProceed = chain.proceed(array);
                        if (shadeDecor == null) {
                            this.brightnessBox.remove();
                            return objProceed;
                        }
                        this.brightnessBox.set(shadeDecor);
                        return objProceed;
                    } catch (Exception e) {
                        warn(e);
                        Object objProceed2 = chain.proceed();
                        if (shadeDecor == null) {
                            this.brightnessBox.remove();
                        } else {
                            this.brightnessBox.set(shadeDecor);
                        }
                        return objProceed2;
                    }
                }
            } catch (Throwable th) {
                if (shadeDecor == null) {
                    this.brightnessBox.remove();
                } else {
                    this.brightnessBox.set(shadeDecor);
                }
                throw th;
            }
        }
        Object objProceed3 = chain.proceed();
        if (shadeDecor == null) {
            this.brightnessBox.remove();
            return objProceed3;
        }
        this.brightnessBox.set(shadeDecor);
        return objProceed3;
    }

    public /* synthetic */ Object lambda$installSlider$13(XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor == null || shadeDecor.slider != chain.getThisObject()) {
            return chain.proceed();
        }
        boolean zBooleanValue = ((Boolean) chain.getArg(0)).booleanValue();
        if (zBooleanValue && !shadeDecor.dragging) {
            shadeDecor.dragStarts++;
            shadeDecor.preview.start();
        }
        if (!zBooleanValue) {
            if (shadeDecor.dragging) {
                shadeDecor.preview.reset();
            }
            shadeDecor.mirrorClears++;
            shadeDecor.brightnessBand = -1;
        }
        shadeDecor.dragging = zBooleanValue;
        return zBooleanValue ? chain.proceed(new Object[]{false}) : chain.proceed();
    }

    public /* synthetic */ Object lambda$installSlider$14(XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecor = this.brightnessBox.get();
        return (shadeDecor == null || shadeDecor.slider != chain.getThisObject()) ? chain.proceed() : Boolean.valueOf(shadeDecor.preview.requested());
    }

    private TileColorReader tileColorReader(Class<?> cls) {
        try {
            Class<?> clsType = this.runtime.type("com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults");
            final Object obj = clsType.getField("INSTANCE").get(null);
            final Method method = clsType.getMethod("activeTileColors", cls, Integer.TYPE);
            final Method method2 = clsType.getMethod("inactiveTileColors", cls, Integer.TYPE);
            Class<?> returnType = method.getReturnType();
            final Method method3 = returnType.getMethod("getBackground-0d7_KjU", new Class[0]);
            final Method method4 = returnType.getMethod("getIcon-0d7_KjU", new Class[0]);
            final Method method5 = this.runtime.type("androidx.compose.ui.graphics.ColorKt").getMethod("toArgb-8_81llA", Long.TYPE);
            return new TileColorReader() {
                @Override // dev.nonlog.colorosnative.panels.ShadeLayout.TileColorReader
                public final ShadeDecor.ButtonColors read(Object obj2) {
                    try { return ShadeLayout.lambda$tileColorReader$15(method, obj, method2, method5, method3, method4, obj2); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            };
        } catch (Exception e) {
            warn(e);
            return null;
        }
    }

    static /* synthetic */ ShadeDecor.ButtonColors lambda$tileColorReader$15(Method method, Object obj, Method method2, Method method3, Method method4, Method method5, Object obj2) throws Throwable {
        Object objInvoke = method.invoke(obj, obj2, 0);
        Object objInvoke2 = method2.invoke(obj, obj2, 0);
        return new ShadeDecor.ButtonColors(((Integer) method3.invoke(null, method4.invoke(objInvoke, Reflect.EMPTY_ARGS))).intValue(), ((Integer) method3.invoke(null, method5.invoke(objInvoke, Reflect.EMPTY_ARGS))).intValue(), ((Integer) method3.invoke(null, method4.invoke(objInvoke2, Reflect.EMPTY_ARGS))).intValue(), ((Integer) method3.invoke(null, method5.invoke(objInvoke2, Reflect.EMPTY_ARGS))).intValue());
    }

    private void installInlineButton(Class<?> cls, Class<?> cls2, Class<?> cls3) throws ReflectiveOperationException {
        final Class<?> clsType = this.runtime.type("kotlin.jvm.functions.Function1");
        Class<?> clsType2 = this.runtime.type("androidx.compose.ui.Alignment");
        Object obj = cls2.getField("Companion").get(null);
        Object obj2 = clsType2.getField("Companion").get(null);
        Object objInvoke = obj2.getClass().getMethod("getCenterEnd", new Class[0]).invoke(obj2, Reflect.EMPTY_ARGS);
        Class<?> clsType3 = this.runtime.type("androidx.compose.foundation.layout.BoxScopeInstance");
        final Object objInvoke2 = this.runtime.type("androidx.compose.foundation.layout.SizeKt").getMethod("size-3ABfNKs", cls2, Float.TYPE).invoke(null, clsType3.getMethod("align", cls2, clsType2).invoke(clsType3.getField("INSTANCE").get(null), obj, objInvoke), Float.valueOf(48.0f));
        Method method = this.runtime.type("androidx.compose.foundation.layout.PaddingKt").getMethod("padding-qDBjuR0", cls2, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE);
        Float fValueOf = Float.valueOf(0.0f);
        final BrightnessTrackPadding brightnessTrackPadding = new BrightnessTrackPadding(cls2, clsType, obj, method.invoke(null, obj, fValueOf, fValueOf, Float.valueOf(56.0f), fValueOf));
        final Method method2 = this.runtime.type("androidx.compose.ui.viewinterop.AndroidView_androidKt").getMethod("AndroidView", clsType, cls2, clsType, cls3, Integer.TYPE, Integer.TYPE);
        final TileColorReader tileColorReader = tileColorReader(cls3);
        final Object obj3 = this.runtime.type("kotlin.Unit").getField("INSTANCE").get(null);
        this.runtime.module.hook(cls.getDeclaredMethod("BrightnessSlider", Integer.TYPE, this.runtime.type("kotlin.ranges.IntRange"), clsType, this.runtime.type("kotlin.jvm.functions.Function3"), this.runtime.type("com.android.systemui.util.policy.PolicyRestriction"), clsType, clsType, clsType, Boolean.TYPE, cls2, Boolean.TYPE, this.runtime.type("kotlin.jvm.functions.Function0"), this.runtime.type("com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$Factory"), this.runtime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions"), cls3, Integer.TYPE, Integer.TYPE, Integer.TYPE)).setId("native-panels:brightness-box-controls").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installInlineButton$18(brightnessTrackPadding, clsType, tileColorReader, obj3, method2, objInvoke2, chain);
            }
        });
    }

    public /* synthetic */ Object lambda$installInlineButton$18(BrightnessTrackPadding brightnessTrackPadding, Class cls, TileColorReader tileColorReader, final Object obj, Method method, Object obj2, XposedInterface.Chain chain) throws Throwable {
        Object objNewProxyInstance;
        final ShadeDecor shadeDecor = this.brightnessBox.get();
        if (shadeDecor == null || !shadeDecor.hasAutomaticBrightness) {
            return chain.proceed();
        }
        Object[] array = chain.getArgs().toArray();
        boolean zReserve = brightnessTrackPadding.reserve(array);
        this.brightnessBox.remove();
        try {
            if (!zReserve) {
                Object objProceed = chain.proceed();
                this.brightnessBox.set(shadeDecor);
                return objProceed;
            }
            if (shadeDecor.buttonFactory == null) {
                shadeDecor.buttonFactory = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj3, Method method2, Object[] objArr) throws Throwable {
                        return ShadeLayout.lambda$installInlineButton$16(shadeDecor, obj3, method2, objArr);
                    }
                });
            }
            Object objProceed2 = chain.proceed(array);
            if (tileColorReader != null) {
                final ShadeDecor.ButtonColors buttonColors = tileColorReader.read(array[14]);
                objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj3, Method method2, Object[] objArr) throws Throwable {
                        return ShadeLayout.lambda$installInlineButton$17(shadeDecor, buttonColors, obj, obj3, method2, objArr);
                    }
                });
            } else {
                objNewProxyInstance = null;
            }
            method.invoke(null, shadeDecor.buttonFactory, obj2, objNewProxyInstance, array[14], 0, Integer.valueOf(objNewProxyInstance == null ? 4 : 0));
            return objProceed2;
        } catch (Exception e) {
            warn(e);
            objNewProxyInstance = null;
        } finally {
            this.brightnessBox.set(shadeDecor);
        }
        return null;
    }

    static /* synthetic */ Object lambda$installInlineButton$16(ShadeDecor shadeDecor, Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "QS automatic brightness";
            case "equals":
                return Boolean.valueOf(obj == objArr[0]);
            case "invoke":
                return shadeDecor.createBrightnessButton((Context) objArr[0]);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj));
            default:
                throw new UnsupportedOperationException(method.getName());
        }
    }

    static /* synthetic */ Object lambda$installInlineButton$17(ShadeDecor shadeDecor, ShadeDecor.ButtonColors buttonColors, Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "QS tile colors";
            case "equals":
                return Boolean.valueOf(obj2 == objArr[0]);
            case "invoke":
                shadeDecor.setButtonColors((ImageButton) objArr[0], buttonColors);
                return obj;
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj2));
            default:
                throw new UnsupportedOperationException(method.getName());
        }
    }

    void setOpen(Fragment fragment, boolean z, boolean z2) {
        if (fragment != this.selected.get()) {
            return;
        }
        this.runtime.settingsLaunch.panelState(this.open, z, z2);
        this.open = z;
        this.lockedShade = z2;
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor != null) {
            shadeDecor.setOpen(z, z2);
        }
    }

    void measuredHeader(int i, int i2) {
        Method method;
        Object obj = this.headerSize;
        if (obj == null || (method = this.writeHeaderSize) == null) {
            return;
        }
        try {
            method.invoke(obj, Long.valueOf(((long) i2) | (((long) i) << 32)));
        } catch (Exception e) {
            warn(e);
        }
    }

    void resetGeometry(ShadeDecor shadeDecor, boolean z) {
        if (shadeDecor != this.decor.get()) {
            return;
        }
        this.headerTranslation = 0.0f;
        this.touch.cancelGestures();
        if (z) {
            if (this.runtime.settingsLaunch.isTracking(shadeDecor.frame)) {
                this.runtime.settingsLaunch.interruptForTouch();
            }
            Fragment fragment = this.selected.get();
            if (fragment != null) {
                try {
                    Field ssf = this.cachedScrollStateField;
                    if (ssf == null) {
                        ssf = Reflect.field(fragment.getClass(), "scrollState");
                        this.cachedScrollStateField = ssf;
                    }
                    Object obj = ssf.get(fragment);
                    if (obj != null) {
                        Method sgv = this.cachedScrollGetValue;
                        if (sgv == null) {
                            sgv = Reflect.method(obj.getClass(), "getValue", new Class[0]);
                            this.cachedScrollGetValue = sgv;
                        }
                        int iIntValue = ((Integer) sgv.invoke(obj, EMPTY_ARGS)).intValue();
                        if (iIntValue != 0) {
                            Method sdd = this.cachedScrollDispatchDelta;
                            if (sdd == null) {
                                sdd = Reflect.method(obj.getClass(), "dispatchRawDelta", Float.TYPE);
                                this.cachedScrollDispatchDelta = sdd;
                            }
                            sdd.invoke(obj, Float.valueOf(-iIntValue));
                        }
                    }
                } catch (Exception e) {
                    warn(e);
                }
            }
            this.notificationScrim.endPull();
        }
    }

    private static final Object[] EMPTY_ARGS = Reflect.EMPTY_ARGS;
    private Field cachedScrollStateField;
    private Method cachedScrollGetValue;
    private Method cachedScrollDispatchDelta;

    int currentScrollValue() {
        Fragment fragment = this.selected.get();
        if (fragment == null) {
            return 0;
        }
        try {
            Field ssf = this.cachedScrollStateField;
            if (ssf == null) {
                ssf = Reflect.field(fragment.getClass(), "scrollState");
                this.cachedScrollStateField = ssf;
            }
            Object obj = ssf.get(fragment);
            if (obj == null) {
                return 0;
            }
            Method sgv = this.cachedScrollGetValue;
            if (sgv == null) {
                sgv = Reflect.method(obj.getClass(), "getValue", Reflect.EMPTY_TYPES);
                this.cachedScrollGetValue = sgv;
            }
            return Math.max(0, ((Integer) sgv.invoke(obj, EMPTY_ARGS)).intValue());
        } catch (Throwable unused) {
            return 0;
        }
    }

    float contentTranslation() throws ReflectiveOperationException {
        Method method;
        Object obj = this.model.get();
        if (obj == null || (method = this.viewMotion) == null) {
            return Float.NaN;
        }
        return ((Float) method.invoke(obj, EMPTY_ARGS)).floatValue();
    }

    Object selectedModel() {
        return this.model.get();
    }

    float directLockProgress() throws ReflectiveOperationException {
        LockscreenQsMotion lockscreenQsMotion = this.lockMotion;
        if (lockscreenQsMotion == null) {
            return Float.NaN;
        }
        return lockscreenQsMotion.progress(this.model.get());
    }

    float qsAlpha() throws Exception {
        Method method;
        Object obj = this.model.get();
        if (obj == null || (method = this.viewAlpha) == null) {
            return 0.0f;
        }
        return ((Float) method.invoke(obj, EMPTY_ARGS)).floatValue();
    }

    boolean isSelected(Object obj) {
        return obj != null && obj == this.selected.get();
    }

    boolean acceptsPullMotion(Object obj) throws ReflectiveOperationException {
        ShadeDecor shadeDecor = this.decor.get();
        return (!isSelected(obj) || shadeDecor == null || this.editing == null || !shadeDecor.frame.isAttachedToWindow() || shadeDecor.preview.visible() || this.runtime.settingsLaunch.isTracking(shadeDecor.frame) || isEditing()) ? false : true;
    }

    ShadeDecor compositionOwner(Object obj) {
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor == null || !ownsComposition(shadeDecor, obj)) {
            return null;
        }
        return shadeDecor;
    }

    ShadeDecor hapticOwner() {
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor == null || !shadeDecor.frame.isAttachedToWindow()) {
            return null;
        }
        return shadeDecor;
    }

    boolean hasCombinedGrid() {
        return (this.selected.get() == null || this.decor.get() == null) ? false : true;
    }

    boolean gridVisible() {
        ShadeDecor shadeDecor = this.decor.get();
        return this.open && shadeDecor != null && shadeDecor.frame.isAttachedToWindow() && shadeDecor.frame.isShown();
    }

    float sceneFraction() {
        return this.qsExpansion;
    }

    float contentOffset() {
        return this.headerTranslation;
    }

    boolean active() {
        return !this.lockedShade && gridVisible();
    }

    ShadeDecor touchOwner() {
        if (active()) {
            return this.decor.get();
        }
        return null;
    }

    ShadeDecor visibleDecor() {
        if (gridVisible()) {
            return this.decor.get();
        }
        return null;
    }

    void bindHeader(Fragment fragment, Object obj) {
        if (this.selected.get() != fragment || obj == null) {
            return;
        }
        if (this.headerController.get() != obj) {
            this.headerController = new WeakReference<>(obj);
        }
        ShadeDecor shadeDecor = this.decor.get();
        if (shadeDecor != null) {
            shadeDecor.bindHeader(obj);
        }
    }

    String report() {
        String str;
        ShadeDecor shadeDecor = this.decor.get();
        StringBuilder sb = new StringBuilder();
        if (shadeDecor == null) {
            str = "QS layout: no frame";
        } else {
            str = shadeDecor.report() + " qsExpansion=" + this.qsExpansion + "\n" + this.touch.report() + "\n" + this.media.report() + "\nQS notification scrim: " + this.notificationScrim.report() + "\nQS notification cards: " + this.cards.report() + "\n" + this.runtime.settingsLaunch.report() + (this.warning.isEmpty() ? "" : "\nQS layout warning: " + this.warning);
        }
        return sb.append(str).append("\n").append(this.brightness.report()).toString();
    }

    boolean isEditing() throws ReflectiveOperationException {
        Fragment fragment = this.selected.get();
        return fragment == null || ((Boolean) this.editing.invoke(fragment, EMPTY_ARGS)).booleanValue();
    }
}
