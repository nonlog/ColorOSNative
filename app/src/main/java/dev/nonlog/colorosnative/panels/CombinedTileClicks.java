package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.content.res.Resources;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;

final class CombinedTileClicks {

    enum Action {
        SYSTEM,
        TOGGLE_OPLUS,
        DETAIL_OPLUS,
        PANEL
    }

    CombinedTileClicks() {
    }

    private static String oplusTogglePanel(String str) {
        str.hashCode();
        switch (str) {
            case "com.oplus.systemui.qs.tiles.OplusCellularTile":
            case "com.oplus.systemui.qs.tiles.OplusWifiTile":
                return "internet";
            case "com.oplus.systemui.qs.tiles.OplusFlashlightTile":
                return "flashlight";
            case "com.oplus.systemui.qs.tiles.OplusDndTile":
                return "modes";
            case "com.oplus.systemui.qs.tiles.OplusBluetoothTile":
                return "bluetooth";
            default:
                return "";
        }
    }

    static String panelFor(String str, String str2) {
        String lowerCase = str == null ? "" : str.toLowerCase(Locale.ROOT);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "flashlight":
            case "torch":
                return "flashlight";
            case "dnd":
            case "modes":
                if (str2.isEmpty()) {
                    return "modes";
                }
                return oplusTogglePanel(str2);
            case "cellular":
            case "cell":
            case "wifi":
            case "internet":
                return "internet";
            case "bt":
            case "bluetooth":
                return "bluetooth";
            default:
                return oplusTogglePanel(str2);
        }
    }

    private static boolean available(PanelRuntime panelRuntime, String str) {
        if (str.isEmpty() || !panelRuntime.enabled(str)) {
            return false;
        }
        return !str.equals("flashlight") || panelRuntime.flashlight.supportsGridPanel();
    }

    static boolean recorderSpec(String str) {
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
            case "custom(com.coloros.screenrecorder/.services.QuickPanelService)":
            case "screenrecord":
            case "custom(com.oplus.screenrecorder/com.oplus.screenrecorder.floatwindow.services.QuickPanelService)":
            case "custom(com.coloros.screenrecorder/com.coloros.screenrecorder.services.QuickPanelService)":
            case "custom(com.oplus.screenrecorder/.floatwindow.services.QuickPanelService)":
                return true;
            default:
                return false;
        }
    }

    static boolean recorderBackend(String str, String str2) {
        if (!recorderSpec(str)) {
            return false;
        }
        if ("screenrecord".equals(str)) {
            return "com.oplus.systemui.qs.tiles.ScreenRecorderTile".equals(str2);
        }
        return "com.android.systemui.qs.external.CustomTile".equals(str2);
    }

    static Action recorderAction(boolean z, boolean z2, int i, boolean z3) {
        if (!z2 || i == 0 || z3) {
            return Action.SYSTEM;
        }
        return z ? Action.TOGGLE_OPLUS : Action.DETAIL_OPLUS;
    }

    static Action action(boolean z, String str, int i, boolean z2, boolean z3) {
        if (i == 0 || z2) {
            return Action.SYSTEM;
        }
        if (!z3 && !z) {
            return Action.PANEL;
        }
        if (oplusTogglePanel(str).isEmpty()) {
            return Action.SYSTEM;
        }
        return z ? Action.TOGGLE_OPLUS : Action.DETAIL_OPLUS;
    }

    static String rotationDrawable(int i) {
        return i == 2 ? "qs_auto_rotate_icon_on" : "qs_auto_rotate_icon_off";
    }

    static void installRotation(final PanelRuntime panelRuntime) throws Exception {
        Class<?> clsType = panelRuntime.type("com.android.systemui.plugins.qs.QSTile$State");
        final Field field = clsType.getField("spec");
        final Field field2 = clsType.getField("state");
        final Field field3 = clsType.getField("icon");
        final Method method = clsType.getMethod("copy", new Class[0]);
        final Method declaredMethod = panelRuntime.type("com.android.systemui.qs.tileimpl.QSTileImpl").getDeclaredMethod("maybeLoadResourceIcon", Integer.TYPE, Context.class);
        panelRuntime.module.hook(panelRuntime.type("com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt").getMethod("toIconProvider", clsType)).setId("native-panels:rotation-icon").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedTileClicks.lambda$installRotation$0(field, panelRuntime, field2, declaredMethod, method, field3, chain);
            }
        });
        try {
            panelRuntime.module.deoptimize(panelRuntime.type(panelRuntime.type("com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt").getName() + "$Tile$3$icon$2$1$1").getDeclaredMethod("emit", Object.class, panelRuntime.type("kotlin.coroutines.Continuation")));
        } catch (Exception unused) {
        }
    }

    private static final java.util.concurrent.ConcurrentHashMap<String, Integer> rotationDrawableIdCache = new java.util.concurrent.ConcurrentHashMap<>();

    static /* synthetic */ Object lambda$installRotation$0(Field field, PanelRuntime panelRuntime, Field field2, Method method, Method method2, Field field3, XposedInterface.Chain chain) throws Throwable {
        Object arg = chain.getArg(0);
        if (!"rotation".equals(field.get(arg))) {
            return chain.proceed();
        }
        ShadeDecor shadeDecorHapticOwner = panelRuntime.combinedQs.layout.hapticOwner();
        if (shadeDecorHapticOwner == null) {
            return chain.proceed();
        }
        Context context = shadeDecorHapticOwner.frame.getContext();
        String drawableName = rotationDrawable(field2.getInt(arg));
        Integer cachedId = rotationDrawableIdCache.get(drawableName);
        int identifier;
        if (cachedId != null) {
            identifier = cachedId.intValue();
        } else {
            identifier = context.getResources().getIdentifier(drawableName, "drawable", "com.android.systemui");
            rotationDrawableIdCache.put(drawableName, Integer.valueOf(identifier));
        }
        if (identifier == 0) {
            return chain.proceed();
        }
        Object objInvoke = method.invoke(null, Integer.valueOf(identifier), context);
        if (objInvoke == null) {
            return chain.proceed();
        }
        Object objInvoke2 = method2.invoke(arg, Reflect.EMPTY_ARGS);
        field3.set(objInvoke2, objInvoke);
        return chain.proceed(new Object[]{objInvoke2});
    }

    static void install(final PanelRuntime panelRuntime) throws Exception {
        Class<?> cls;
        Class<?> clsType = panelRuntime.type("com.android.systemui.qs.panels.ui.viewmodel.TileViewModel");
        Class<?> clsType2 = panelRuntime.type("com.android.systemui.animation.Expandable");
        Class<?> clsType3 = panelRuntime.type("com.android.systemui.plugins.qs.QSTile$State");
        final Method method = panelRuntime.type("com.android.systemui.plugins.qs.QSTile").getMethod("click", clsType2);
        final Method method2 = method.getDeclaringClass().getMethod("secondaryClick", clsType2);
        final Method method3 = clsType.getMethod("getCurrentState", new Class[0]);
        final Field field = clsType3.getField("state");
        final Field field2 = clsType3.getField("disabledByPolicy");
        final Field fieldOptionalField = Reflect.optionalField(clsType3, "dualTarget");
        int[] iArr = {1, 18, 19};
        int i = 0;
        while (i < 3) {
            try {
                cls = clsType2;
                try {
                    panelRuntime.module.deoptimize(panelRuntime.type("com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$$ExternalSyntheticLambda" + iArr[i]).getDeclaredMethod("invoke", new Class[0]));
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                cls = clsType2;
            }
            i++;
            clsType2 = cls;
        }
        int i2 = 2;
        Method[] methodArr = {clsType.getMethod("mainClick", clsType2), clsType.getMethod("toggleClick", new Class[0])};
        int i3 = 0;
        while (i3 < i2) {
            Method method4 = methodArr[i3];
            final boolean z = method4.getParameterCount() == 0;
            panelRuntime.module.hook(method4).setId("native-panels:combined-" + method4.getName()).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return CombinedTileClicks.lambda$install$1(panelRuntime, method3, field, field2, z, fieldOptionalField, method2, method, chain);
                }
            });
            i3++;
            i2 = 2;
        }
        final Field field3 = field;
        final Field field4 = clsType3.getField("spec");
        final Field field5 = clsType3.getField("handlesSecondaryClick");
        final Method method5 = clsType3.getMethod("copy", new Class[0]);
        panelRuntime.module.hook(panelRuntime.type("com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt").getDeclaredMethod("toUiState", clsType3, Resources.class)).setId("native-panels:combined-tile-targets").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedTileClicks.lambda$install$2(panelRuntime, field5, field4, fieldOptionalField, field3, field2, method5, chain);
            }
        });
        try {
            panelRuntime.module.deoptimize(panelRuntime.type("com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$Tile$3$uiState$2$1$1").getDeclaredMethod("emit", Object.class, panelRuntime.type("kotlin.coroutines.Continuation")));
        } catch (Exception unused3) {
        }
    }

    static /* synthetic */ Object lambda$install$1(PanelRuntime panelRuntime, Method method, Field field, Field field2, boolean z, Field field3, Method method2, Method method3, XposedInterface.Chain chain) throws Throwable {
        Action action;
        ShadeLayout shadeLayout = panelRuntime.combinedQs.layout;
        if (!shadeLayout.gridVisible()) {
            return chain.proceed();
        }
        Object thisObject = chain.getThisObject();
        Object obj = Reflect.get(thisObject, "tile");
        String name = obj.getClass().getName();
        String str = (String) Reflect.call(Reflect.call(thisObject, "getSpec"), "getSpec");
        boolean zRecorderBackend = recorderBackend(str, name);
        String strPanelFor = panelFor(str, name);
        if (!zRecorderBackend && !available(panelRuntime, strPanelFor)) {
            return chain.proceed();
        }
        Object objInvoke = method.invoke(thisObject, Reflect.EMPTY_ARGS);
        boolean z2 = !shadeLayout.active() || panelRuntime.locked();
        int i = field.getInt(objInvoke);
        boolean z3 = field2.getBoolean(objInvoke);
        if (zRecorderBackend) {
            action = recorderAction(z, field3 != null && field3.getBoolean(objInvoke), i, z3);
            if (action != Action.DETAIL_OPLUS) {
                dev.nonlog.colorosnative.nativeui.AospPanelsBridge.notifyQsDialogActivityLaunch();
            }
        } else {
            action = action(z, name, i, z3, z2);
        }
        if (action == Action.SYSTEM) {
            return chain.proceed();
        }
        Object arg = z ? null : chain.getArg(0);
        if (arg == null) {
            arg = Reflect.call(thisObject, "getExpandable");
        }
        try {
            if (action == Action.DETAIL_OPLUS) {
                Reflect.invoke(method2, obj, arg);
            } else if (action == Action.TOGGLE_OPLUS && !z2 && strPanelFor.equals("modes")) {
                panelRuntime.modes.toggleFromGrid();
            } else if (action == Action.TOGGLE_OPLUS) {
                Reflect.invoke(method3, obj, arg);
            } else if (strPanelFor.equals("modes")) {
                panelRuntime.modes.show(arg);
            } else if (strPanelFor.equals("flashlight")) {
                panelRuntime.flashlight.showFromGrid(arg);
            } else if (strPanelFor.equals("internet")) {
                panelRuntime.showInternet(arg);
            } else {
                panelRuntime.showBluetooth(arg);
            }
        } catch (Throwable th) {
            if (zRecorderBackend) {
                shadeLayout.warn(th);
            } else {
                panelRuntime.failure(strPanelFor, th);
            }
        }
        return null;
    }

    static /* synthetic */ Object lambda$install$2(PanelRuntime panelRuntime, Field field, Field field2, Field field3, Field field4, Field field5, Method method, XposedInterface.Chain chain) throws Throwable {
        Object arg = chain.getArg(0);
        if (!panelRuntime.combinedQs.layout.hasCombinedGrid() || field.getBoolean(arg)) {
            return chain.proceed();
        }
        String str = (String) field2.get(arg);
        if (recorderSpec(str)) {
            if (recorderAction(false, field3 != null && field3.getBoolean(arg), field4.getInt(arg), field5.getBoolean(arg)) == Action.SYSTEM) {
                return chain.proceed();
            }
        } else if (!available(panelRuntime, panelFor(str, ""))) {
            return chain.proceed();
        }
        Object objInvoke = method.invoke(arg, Reflect.EMPTY_ARGS);
        field.setBoolean(objInvoke, true);
        return chain.proceed(new Object[]{objInvoke, chain.getArg(1)});
    }
}
