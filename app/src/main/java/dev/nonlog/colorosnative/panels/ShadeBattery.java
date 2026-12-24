package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

final class ShadeBattery {
    private static final String PIPELINE = "com.android.systemui.statusbar.pipeline.battery.";
    private final Method attribution;
    private final Method batteryHeight;
    private final BatteryChargeState chargeState;
    private final Object chargedState;
    private final Object chargingGlyph;
    private final Object colorSource;
    private final Object companion;
    private final Method consume;
    private final Method contentDescription;
    private final Context context;
    private final Object create;
    private final Method dark;
    private final Method description;
    private final Method full;
    private final Object fullSource;
    private final Method get;
    private final Object glyphSource;
    private final Method glyphs;
    private final Method height;
    private final Object interactor;
    private final Method layout;
    private final Method level;
    private final Object levelSource;
    private final Method light;
    private final Object localDensity;
    private Object model;
    private final Constructor<?> modelConstructor;
    private final Object modifier;
    private final Object normalDark;
    private final Object normalLight;
    private final Method pack;
    private final Object percentState;
    private final Method profile;
    private final PanelRuntime r;
    private final Method remember;
    private final Method set;
    private final Map<Class<?>, Object> themedPalettes = new HashMap();
    private final Object tintState;
    private final Method toArgb;
    private final Method toDp;
    private final Object unit;
    final View view;

    interface Block {
        Object invoke(Object[] objArr) throws Throwable;
    }

    static boolean completedCharging(boolean z, Object obj, Object obj2) {
        return z && obj != null && obj == obj2;
    }

    private Object function(final Class<?> cls, final Block block) {
        return Proxy.newProxyInstance(this.r.loader, new Class[]{cls}, new InvocationHandler() {
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                return ShadeBattery.lambda$function$0(block, cls, obj, method, objArr);
            }
        });
    }

    static /* synthetic */ Object lambda$function$0(Block block, Class cls, Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "QS battery " + cls.getSimpleName();
            case "equals":
                return Boolean.valueOf(obj == objArr[0]);
            case "invoke":
                return block.invoke(objArr);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj));
            default:
                throw new UnsupportedOperationException(method.getName());
        }
    }

    ShadeBattery(PanelRuntime panelRuntime, final Context context, int i) throws Throwable {
        this.r = panelRuntime;
        this.context = context;
        Class<?> clsType = panelRuntime.type("kotlin.jvm.functions.Function0");
        Class<?> clsType2 = panelRuntime.type("kotlin.jvm.functions.Function2");
        Class<?> clsType3 = panelRuntime.type("androidx.compose.runtime.Composer");
        Class<?> clsType4 = panelRuntime.type("androidx.compose.ui.Modifier");
        this.modifier = clsType4.getField("Companion").get(null);
        this.unit = panelRuntime.type("kotlin.Unit").getField("INSTANCE").get(null);
        Class<?> clsType5 = panelRuntime.type("androidx.compose.ui.platform.ComposeView");
        View view = (View) clsType5.getConstructor(Context.class).newInstance(context);
        this.view = view;
        Method method = panelRuntime.type("androidx.compose.runtime.SnapshotStateKt").getMethod("mutableStateOf$default", Object.class);
        this.get = panelRuntime.type("androidx.compose.runtime.State").getMethod("getValue", new Class[0]);
        this.set = panelRuntime.type("androidx.compose.runtime.MutableState").getMethod("setValue", Object.class);
        this.tintState = method.invoke(null, Integer.valueOf(i));
        this.percentState = method.invoke(null, true);
        this.chargedState = method.invoke(null, false);
        this.chargeState = new BatteryChargeState(view, new Consumer() {
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                try { lambda$new$1((Boolean) obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        Class<?> clsType6 = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel");
        Class<?> clsType7 = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor");
        this.interactor = panelRuntime.provider("batteryInteractorProvider");
        this.modelConstructor = panelRuntime.type(clsType6.getName() + "$AlwaysShowPercent").getConstructor(clsType7, Context.class);
        this.remember = panelRuntime.type("com.android.systemui.lifecycle.SysUiViewModelKt").getMethod("rememberViewModel", String.class, Object.class, panelRuntime.type("kotlin.coroutines.CoroutineContext"), clsType, clsType3, Integer.TYPE, Integer.TYPE);
        this.create = function(clsType, new Block() {
            @Override // dev.nonlog.colorosnative.panels.ShadeBattery.Block
            public final Object invoke(Object[] objArr) {
                try { return lambda$new$2(context, objArr); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        this.level = clsType6.getMethod("getLevel", new Class[0]);
        this.full = clsType6.getMethod("isFull", new Class[0]);
        this.glyphs = clsType6.getMethod("getGlyphList", new Class[0]);
        Method method2 = clsType6.getMethod("getAttribution", new Class[0]);
        this.attribution = method2;
        Method method3 = clsType6.getMethod("getColorProfile", new Class[0]);
        this.profile = method3;
        Method method4 = clsType6.getMethod("getContentDescription", new Class[0]);
        this.contentDescription = method4;
        Class<?> returnType = method3.getReturnType();
        this.dark = returnType.getMethod("getDark", new Class[0]);
        this.light = returnType.getMethod("getLight", new Class[0]);
        Object obj = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors$DarkTheme$Default").getField("INSTANCE").get(null);
        this.normalDark = obj;
        Object obj2 = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors$LightTheme$Default").getField("INSTANCE").get(null);
        this.normalLight = obj2;
        this.chargingGlyph = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph$Bolt").getField("INSTANCE").get(null);
        Class<?> clsType8 = panelRuntime.type("androidx.compose.ui.graphics.ColorKt");
        this.pack = clsType8.getMethod("Color", Integer.TYPE);
        this.toArgb = clsType8.getMethod("toArgb-8_81llA", Long.TYPE);
        Class<?> clsType9 = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors");
        makePalette(clsType9, obj);
        makePalette(clsType9, obj2);
        this.levelSource = function(clsType, new Block() {
            @Override // dev.nonlog.colorosnative.panels.ShadeBattery.Block
            public final Object invoke(Object[] objArr) {
                try { return lambda$new$3(objArr); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        this.fullSource = function(clsType, new Block() {
            @Override // dev.nonlog.colorosnative.panels.ShadeBattery.Block
            public final Object invoke(Object[] objArr) {
                try { return lambda$new$4(objArr); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        this.glyphSource = function(clsType, new Block() {
            @Override // dev.nonlog.colorosnative.panels.ShadeBattery.Block
            public final Object invoke(Object[] objArr) {
                try { return lambda$new$5(objArr); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        this.colorSource = function(clsType, new Block() {
            @Override // dev.nonlog.colorosnative.panels.ShadeBattery.Block
            public final Object invoke(Object[] objArr) {
                try { return lambda$new$6(objArr); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        Object obj3 = clsType6.getField("Companion").get(null);
        this.companion = obj3;
        this.batteryHeight = obj3.getClass().getMethod("getStatusBarBatteryHeight-kPz2Gy4", Context.class);
        this.localDensity = panelRuntime.type("androidx.compose.ui.platform.CompositionLocalsKt").getMethod("getLocalDensity", new Class[0]).invoke(null, Reflect.EMPTY_ARGS);
        this.consume = clsType3.getMethod("consume", panelRuntime.type("androidx.compose.runtime.CompositionLocal"));
        this.toDp = panelRuntime.type("androidx.compose.ui.unit.FontScaling").getMethod("toDp-GaN1DYA", Long.TYPE);
        this.height = panelRuntime.type("androidx.compose.foundation.layout.SizeKt").getMethod("height-3ABfNKs", clsType4, Float.TYPE);
        this.description = panelRuntime.type("com.android.systemui.common.ui.compose.ContentDescriptionKt").getMethod("load", method4.getReturnType(), clsType3, Integer.TYPE);
        this.layout = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.ui.composable.UnifiedBatteryKt").getMethod("BatteryLayout", method2.getReturnType(), clsType, clsType, clsType, clsType, clsType4, String.class, clsType3, Integer.TYPE, Integer.TYPE);
        clsType5.getMethod("setContent", clsType2).invoke(view, function(clsType2, new Block() {
            @Override // dev.nonlog.colorosnative.panels.ShadeBattery.Block
            public final Object invoke(Object[] objArr) {
                try { return lambda$new$7(objArr); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        }));
    }

    public /* synthetic */ void lambda$new$1(Boolean bool) throws Throwable {
        try {
            this.set.invoke(this.chargedState, bool);
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ Object lambda$new$2(Context context, Object[] objArr) throws Throwable {
        return this.modelConstructor.newInstance(this.interactor, context);
    }

    public /* synthetic */ Object lambda$new$3(Object[] objArr) throws Throwable {
        return this.level.invoke(this.model, Reflect.EMPTY_ARGS);
    }

    public /* synthetic */ Object lambda$new$4(Object[] objArr) throws Throwable {
        return this.full.invoke(this.model, Reflect.EMPTY_ARGS);
    }

    public /* synthetic */ Object lambda$new$5(Object[] objArr) throws Throwable {
        return ((Boolean) this.get.invoke(this.percentState, Reflect.EMPTY_ARGS)).booleanValue() ? this.glyphs.invoke(this.model, Reflect.EMPTY_ARGS) : Collections.emptyList();
    }

    public /* synthetic */ Object lambda$new$6(Object[] objArr) throws Throwable {
        Object objInvoke;
        boolean z = CombinedStatusIcons.darkIntensity(((Integer) this.get.invoke(this.tintState, Reflect.EMPTY_ARGS)).intValue()) == 0.0f;
        if (completedCharging()) {
            objInvoke = z ? this.normalDark : this.normalLight;
        } else {
            objInvoke = (z ? this.dark : this.light).invoke(this.profile.invoke(this.model, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS);
        }
        return this.themedPalettes.getOrDefault(objInvoke.getClass(), objInvoke);
    }

    public /* synthetic */ Object lambda$new$7(Object[] objArr) throws Throwable {
        render(objArr[0]);
        return this.unit;
    }

    private void render(Object obj) throws Throwable {
        this.model = Reflect.invoke(this.remember, null, "BatteryWithEstimate", null, null, this.create, obj, 0, 6);
        Object objInvoke = this.height.invoke(null, this.modifier, Float.valueOf(((Float) this.toDp.invoke(this.consume.invoke(obj, this.localDensity), this.batteryHeight.invoke(this.companion, this.context))).floatValue()));
        String strCompletedDescription = (String) this.description.invoke(null, this.contentDescription.invoke(this.model, Reflect.EMPTY_ARGS), obj, 0);
        boolean zCompletedCharging = completedCharging();
        if (zCompletedCharging) {
            strCompletedDescription = completedDescription(this.context, (Integer) this.level.invoke(this.model, Reflect.EMPTY_ARGS), strCompletedDescription);
        }
        Method method = this.layout;
        Object objInvoke2 = zCompletedCharging ? null : this.attribution.invoke(this.model, Reflect.EMPTY_ARGS);
        Object obj2 = this.levelSource;
        String str = strCompletedDescription;
        Object obj3 = this.fullSource;
        Object obj4 = objInvoke2;
        Object obj5 = this.glyphSource;
        Object obj6 = this.colorSource;
        if (str == null) {
            str = "";
        }
        Reflect.invoke(method, null, obj4, obj2, obj3, obj5, obj6, objInvoke, str, obj, 0, 0);
    }

    private boolean completedCharging() throws ReflectiveOperationException {
        return completedCharging(((Boolean) this.get.invoke(this.chargedState, Reflect.EMPTY_ARGS)).booleanValue(), this.attribution.invoke(this.model, Reflect.EMPTY_ARGS), this.chargingGlyph);
    }

    CharSequence completedDescription(CharSequence charSequence) {
        if (this.model != null) {
            try {
                if (completedCharging()) {
                    return completedDescription(this.context, (Integer) this.level.invoke(this.model, Reflect.EMPTY_ARGS), charSequence == null ? null : charSequence.toString());
                }
            } catch (Exception unused) {
            }
        }
        return charSequence;
    }

    private static volatile int cachedChargeFullId = -1;
    private static volatile int cachedBatteryLevelId = -1;

    static String completedDescription(Context context, Integer num, String str) {
        Resources resources = context.getResources();
        int identifier = cachedChargeFullId;
        if (identifier < 0) {
            identifier = resources.getIdentifier("keyguard_charge_full", "string", "com.android.systemui");
            cachedChargeFullId = identifier;
        }
        int identifier2 = cachedBatteryLevelId;
        if (identifier2 < 0) {
            identifier2 = resources.getIdentifier("accessibility_battery_level", "string", "com.android.systemui");
            cachedBatteryLevelId = identifier2;
        }
        String string = "";
        String string2 = identifier == 0 ? "" : resources.getString(identifier);
        if (identifier2 != 0 && num != null) {
            string = resources.getString(identifier2, num);
        }
        if (!string.isEmpty() && !string2.isEmpty()) {
            return string + " " + string2;
        }
        if (string.isEmpty()) {
            return !string2.isEmpty() ? string2 : str;
        }
        return string;
    }

    public /* synthetic */ Object lambda$makePalette$8(Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "QS battery colors";
            case "getBackgroundOnly-0d7_KjU":
            case "getAttribution-0d7_KjU":
            case "getFill-0d7_KjU":
            case "getBackgroundWithGlyph-0d7_KjU":
                return this.pack.invoke(null, Integer.valueOf(tone(((Integer) this.get.invoke(this.tintState, Reflect.EMPTY_ARGS)).intValue(), ((Integer) this.toArgb.invoke(null, method.invoke(obj, Reflect.EMPTY_ARGS))).intValue())));
            case "equals":
                return Boolean.valueOf(obj2 == objArr[0]);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj2));
            case "getGlyph-0d7_KjU":
                return method.invoke(obj, Reflect.EMPTY_ARGS);
            default:
                return method.invoke(obj, objArr);
        }
    }

    private void makePalette(Class<?> cls, final Object obj) {
        this.themedPalettes.put(obj.getClass(), Proxy.newProxyInstance(this.r.loader, new Class[]{cls}, new InvocationHandler() {
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                return lambda$makePalette$8(obj, obj2, method, objArr);
            }
        }));
    }

    static int tone(int i, int i2) {
        return (i & 16777215) | ((((Color.alpha(i2) * Color.alpha(i)) + 127) / 255) << 24);
    }

    void tint(int i) throws ReflectiveOperationException {
        this.set.invoke(this.tintState, Integer.valueOf(i));
    }

    void showDigits(boolean z) throws ReflectiveOperationException {
        this.set.invoke(this.percentState, Boolean.valueOf(z));
    }
}
