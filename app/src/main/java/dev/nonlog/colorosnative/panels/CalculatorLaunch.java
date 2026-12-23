package dev.nonlog.colorosnative.panels;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.service.quicksettings.Tile;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class CalculatorLaunch {
    static final String GOOGLE = "com.google.android.calculator";
    static final String VENDOR_ACTION = "oplus.intent.action.CALCULATOR";

    CalculatorLaunch() {
    }

    static Intent launcher(PackageManager packageManager, boolean z) {
        if (z && new Intent(VENDOR_ACTION).resolveActivity(packageManager) != null) {
            return null;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(GOOGLE);
        ComponentName component = launchIntentForPackage == null ? null : launchIntentForPackage.getComponent();
        if (component == null || !GOOGLE.equals(component.getPackageName())) {
            return null;
        }
        return launchIntentForPackage;
    }

    static void install(final PanelRuntime panelRuntime, final boolean z) throws Exception {
        Class<?> clsType = panelRuntime.type(z ? "com.oplus.systemui.qs.tiles.CalculatorTile" : "com.android.systemui.qs.external.CustomTile");
        Class<?> clsType2 = panelRuntime.type("com.android.systemui.animation.Expandable");
        final Method method = panelRuntime.type("com.android.systemui.plugins.ActivityStarter").getMethod("postStartActivityDismissingKeyguard", Intent.class, Integer.TYPE, panelRuntime.type("com.android.systemui.animation.ActivityTransitionAnimator$Controller"), String.class, UserHandle.class);
        final Field field = Reflect.field(clsType, "mActivityStarter");
        final Field field2 = Reflect.field(clsType, "mHost");
        Field field3 = z ? null : Reflect.field(clsType, "mComponent");
        Field field4 = z ? null : Reflect.field(clsType, "mTile");
        Field field5 = z ? null : Reflect.field(clsType, "mShoulDisableTile");
        final Method method2 = z ? panelRuntime.type("com.android.systemui.qs.QSHost").getMethod("getUserContext", new Class[0]) : clsType.getMethod("getUserContext", new Class[0]);
        final Method method3 = Context.class.getMethod("getUser", new Class[0]);
        final Method method4 = clsType.getMethod("getState", new Class[0]);
        Class<?> clsType3 = panelRuntime.type("com.android.systemui.plugins.qs.QSTile$State");
        final Field field6 = clsType3.getField("state");
        final Field field7 = clsType3.getField("disabledByPolicy");
        if (z) {
            panelRuntime.module.hook(clsType.getDeclaredMethod("isAvailable", new Class[0])).setId("native-panels:calculator-available").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return CalculatorLaunch.lambda$install$0(method2, field2, chain);
                }
            });
        }
        final Field field8 = field3;
        final Field field9 = field4;
        final Field field10 = field5;
        panelRuntime.module.hook(clsType.getDeclaredMethod("handleClick", clsType2)).setId(z ? "native-panels:calculator-vendor" : "native-panels:calculator-service").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CalculatorLaunch.lambda$install$1(z, field8, field9, field10, method4, field7, field6, method2, field2, method, field, method3, panelRuntime, chain);
            }
        });
    }

    static /* synthetic */ Object lambda$install$0(Method method, Field field, XposedInterface.Chain chain) throws Throwable {
        boolean z = true;
        if (((Boolean) chain.proceed()).booleanValue()) {
            return true;
        }
        try {
            Context context = (Context) method.invoke(field.get(chain.getThisObject()), Reflect.EMPTY_ARGS);
            if (context == null || context.getPackageManager().getLaunchIntentForPackage(GOOGLE) == null) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Exception unused) {
            return false;
        }
    }

    static /* synthetic */ Object lambda$install$1(boolean z, Field field, Field field2, Field field3, Method method, Field field4, Field field5, Method method2, Field field6, Method method3, Field field7, Method method4, PanelRuntime panelRuntime, XposedInterface.Chain chain) throws Throwable {
        Object obj = null;
        Object thisObject = chain.getThisObject();
        if (!z) {
            ComponentName componentName = (ComponentName) field.get(thisObject);
            if (componentName == null || !GOOGLE.equals(componentName.getPackageName())) {
                return chain.proceed();
            }
            Tile tile = (Tile) field2.get(thisObject);
            if (tile == null || tile.getState() == 0 || field3.getBoolean(thisObject)) {
                return chain.proceed();
            }
        }
        Object objInvoke = method.invoke(thisObject, Reflect.EMPTY_ARGS);
        if (field4.getBoolean(objInvoke) || field5.getInt(objInvoke) == 0) {
            return chain.proceed();
        }
        if (z) {
            try {
                obj = field6.get(thisObject);
            } catch (Exception e) {
                panelRuntime.combinedQs.layout.warn(e);
            }
        } else {
            obj = thisObject;
        }
        Context context = (Context) method2.invoke(obj, Reflect.EMPTY_ARGS);
        Intent intentLauncher = launcher(context.getPackageManager(), z);
        if (intentLauncher != null) {
            method3.invoke(field7.get(thisObject), intentLauncher, 0, null, null, (UserHandle) method4.invoke(context, Reflect.EMPTY_ARGS));
            return null;
        }
        return chain.proceed();
    }
}
