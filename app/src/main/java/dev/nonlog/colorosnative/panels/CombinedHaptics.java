package dev.nonlog.colorosnative.panels;

import android.os.SystemClock;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class CombinedHaptics {
    private static final String BRIGHTNESS = "com.android.systemui.brightness.ui.compose.BrightnessSliderKt";
    private static final String GRID = "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt";
    private static final String SLIDER = "com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel";
    private static final String TILE = "com.android.systemui.haptics.msdl.qs.TileHapticsViewModel";

    static int sliderEffect(int i, int i2, long j) {
        if (i2 < 0 || i2 == i) {
            return -1;
        }
        if (i2 == 0 || i2 == 21) {
            return 23;
        }
        return (i < 0 || j >= 45) ? 26 : -1;
    }

    CombinedHaptics() {
    }

    static int band(float f) {
        if (!Float.isFinite(f)) {
            return -1;
        }
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= 1.0f) {
            return 21;
        }
        return Math.min(19, (int) (f * 20.0f)) + 1;
    }

    static void install(PanelRuntime panelRuntime) throws Exception {
        final ShadeLayout shadeLayout = panelRuntime.combinedQs.layout;
        final Class<?> clsType = panelRuntime.type(TILE);
        final Class<?> clsType2 = panelRuntime.type(SLIDER);
        Class<?> clsType3 = panelRuntime.type("com.android.systemui.haptics.slider.SliderHapticFeedbackProvider");
        final Field field = Reflect.field(clsType2, "sliderHapticFeedbackProvider");
        final Class<?> clsType4 = panelRuntime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderKt$$ExternalSyntheticLambda9");
        panelRuntime.module.hook(panelRuntime.type("com.android.systemui.lifecycle.SysUiViewModelKt").getDeclaredMethod("rememberViewModel", String.class, Object.class, panelRuntime.type("kotlin.coroutines.CoroutineContext"), panelRuntime.type("kotlin.jvm.functions.Function0"), panelRuntime.type("androidx.compose.runtime.Composer"), Integer.TYPE, Integer.TYPE)).setId("native-panels:qs-haptic-models").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedHaptics.lambda$install$0(clsType4, shadeLayout, clsType, clsType2, field, chain);
            }
        });
        final Field field2 = Reflect.field(clsType, "tileViewModel");
        final Method method = panelRuntime.type("com.android.systemui.qs.panels.ui.viewmodel.TileViewModel").getMethod("getCurrentState", new Class[0]);
        Class<?> clsType5 = panelRuntime.type("com.android.systemui.plugins.qs.QSTile$State");
        final Field field3 = clsType5.getField("state");
        final Field field4 = clsType5.getField("disabledByPolicy");
        panelRuntime.module.hook(clsType.getMethod("setTileInteractionState", panelRuntime.type("com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileInteractionState"))).setId("native-panels:qs-tile-haptic").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedHaptics.lambda$install$1(shadeLayout, method, field2, field3, field4, chain);
            }
        });
        final Method method2 = clsType2.getMethod("normalize", Float.TYPE);
        String[] strArr = {"onProgress", "onLowerBookend", "onUpperBookend"};
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            panelRuntime.module.hook(str.equals("onProgress") ? clsType3.getMethod(str, Float.TYPE) : clsType3.getMethod(str, new Class[0])).setId("native-panels:qs-haptic-" + str).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return CombinedHaptics.lambda$install$2(shadeLayout, chain);
                }
            });
        }
        panelRuntime.module.hook(clsType2.getMethod("onValueChange", Float.TYPE)).setId("native-panels:qs-slider-tick").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedHaptics.lambda$install$3(shadeLayout, method2, chain);
            }
        });
        panelRuntime.module.hook(clsType2.getMethod("onValueChangeEnded", new Class[0])).setId("native-panels:qs-slider-finished").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedHaptics.lambda$install$4(shadeLayout, chain);
            }
        });
        try {
            Class<?> clsType6 = panelRuntime.type("com.android.systemui.haptics.slider.SliderStateTracker");
            panelRuntime.module.deoptimize(clsType6.getDeclaredMethod("executeOnBookend", new Class[0]));
            panelRuntime.module.deoptimize(clsType6.getDeclaredMethod("executeOnState", panelRuntime.type("com.android.systemui.haptics.slider.SliderState")));
        } catch (Exception unused) {
        }
        String[] strArr2 = {GRID, BRIGHTNESS};
        for (int i2 = 0; i2 < 2; i2++) {
            for (Method method3 : panelRuntime.type(strArr2[i2]).getDeclaredMethods()) {
                if (method3.getName().equals("Tile") || method3.getName().equals("BrightnessSlider")) {
                    panelRuntime.module.deoptimize(method3);
                }
            }
        }
        int[] iArr = {13, 14};
        for (int i3 = 0; i3 < 2; i3++) {
            int i4 = iArr[i3];
            try {
                Class<?> clsType7 = panelRuntime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderKt$$ExternalSyntheticLambda" + i4);
                panelRuntime.module.deoptimize(i4 == 13 ? clsType7.getDeclaredMethod("invoke", Object.class) : clsType7.getDeclaredMethod("invoke", new Class[0]));
            } catch (Exception unused2) {
            }
        }
    }

    static /* synthetic */ Object lambda$install$0(Class cls, ShadeLayout shadeLayout, Class cls2, Class cls3, Field field, XposedInterface.Chain chain) throws Throwable {
        boolean z = false;
        boolean zEquals = "TileHapticsViewModel".equals(chain.getArg(0));
        if ("SliderHapticsViewModel".equals(chain.getArg(0)) && cls.isInstance(chain.getArg(3))) {
            z = true;
        }
        if (!zEquals && !z) {
            return chain.proceed();
        }
        ShadeDecor shadeDecorCompositionOwner = shadeLayout.compositionOwner(chain.getArg(4));
        Object objProceed = chain.proceed();
        if (shadeDecorCompositionOwner != null && zEquals && cls2.isInstance(objProceed)) {
            shadeDecorCompositionOwner.hapticTiles.put(objProceed, true);
        }
        if (shadeDecorCompositionOwner != null && z && cls3.isInstance(objProceed)) {
            shadeDecorCompositionOwner.brightnessHaptics = objProceed;
            shadeDecorCompositionOwner.brightnessHapticProvider = field.get(objProceed);
        }
        return objProceed;
    }

    static /* synthetic */ Object lambda$install$1(ShadeLayout shadeLayout, Method method, Field field, Field field2, Field field3, XposedInterface.Chain chain) throws Throwable {
        Object thisObject = chain.getThisObject();
        ShadeDecor shadeDecorHapticOwner = shadeLayout.hapticOwner();
        if (shadeDecorHapticOwner == null || !shadeDecorHapticOwner.hapticTiles.containsKey(thisObject)) {
            return chain.proceed();
        }
        String strName = ((Enum) chain.getArg(0)).name();
        boolean zEquals = "LONG_CLICKED".equals(strName);
        if (!zEquals && !"CLICKED".equals(strName)) {
            return chain.proceed();
        }
        Object objInvoke = method.invoke(field.get(thisObject), Reflect.EMPTY_ARGS);
        if (field2.getInt(objInvoke) == 0 || field3.getBoolean(objInvoke)) {
            return null;
        }
        shadeDecorHapticOwner.feedback(zEquals ? 0 : 6);
        return null;
    }

    static /* synthetic */ Object lambda$install$2(ShadeLayout shadeLayout, XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecorHapticOwner = shadeLayout.hapticOwner();
        if (shadeDecorHapticOwner == null || chain.getThisObject() != shadeDecorHapticOwner.brightnessHapticProvider) {
            return chain.proceed();
        }
        return null;
    }

    static /* synthetic */ Object lambda$install$3(ShadeLayout shadeLayout, Method method, XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecorHapticOwner = shadeLayout.hapticOwner();
        if (shadeDecorHapticOwner != null && chain.getThisObject() == shadeDecorHapticOwner.brightnessHaptics) {
            int iBand = band(((Float) method.invoke(chain.getThisObject(), chain.getArg(0))).floatValue());
            long jUptimeMillis = SystemClock.uptimeMillis();
            int iSliderEffect = sliderEffect(shadeDecorHapticOwner.brightnessBand, iBand, jUptimeMillis - shadeDecorHapticOwner.lastTick);
            if (iSliderEffect >= 0) {
                shadeDecorHapticOwner.brightnessBand = iBand;
                shadeDecorHapticOwner.lastTick = jUptimeMillis;
                shadeDecorHapticOwner.feedback(iSliderEffect);
            }
        }
        return chain.proceed();
    }

    static /* synthetic */ Object lambda$install$4(ShadeLayout shadeLayout, XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecorHapticOwner = shadeLayout.hapticOwner();
        if (shadeDecorHapticOwner != null && chain.getThisObject() == shadeDecorHapticOwner.brightnessHaptics) {
            shadeDecorHapticOwner.brightnessBand = -1;
        }
        return chain.proceed();
    }
}
