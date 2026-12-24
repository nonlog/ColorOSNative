package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

final class LockscreenQsMotion {
    static final int CLOCK_DP = 48;
    static final int GRID_DP = 172;
    static final int HEADER_DP = 72;
    private final Method any;
    private final Object base;
    private final Method forceQs;
    private final ShadeLayout layout;
    private final Object matchesSliderLayer;
    private final Method overscroll;
    private final Method panel;
    private final Object sliderLayer;
    private final Method split;
    private final Method stackOverscroll;
    private final Method then;

    interface DirectDrag {
        boolean active(Object obj) throws ReflectiveOperationException;
    }

    interface Invoke {
        Object apply(Object obj) throws ReflectiveOperationException;
    }

    static float offset(float f, float f2, float f3) {
        return ((f - 1.0f) * f2) - f3;
    }

    LockscreenQsMotion(PanelRuntime panelRuntime, final ShadeLayout shadeLayout, Class<?> cls) throws ReflectiveOperationException {
        this.layout = shadeLayout;
        this.forceQs = Reflect.method(cls, "getForceQs", new Class[0]);
        this.split = Reflect.method(cls, "isInSplitShade", new Class[0]);
        this.overscroll = Reflect.method(cls, "getOverScrollAmount", new Class[0]);
        this.stackOverscroll = Reflect.method(cls, "isStackScrollerOverscrolling", new Class[0]);
        this.panel = Reflect.method(cls, "getPanelExpansionFraction", new Class[0]);
        Class<?> clsType = panelRuntime.type("androidx.compose.ui.Modifier");
        Class<?> clsType2 = panelRuntime.type("kotlin.jvm.functions.Function1");
        Object obj = clsType.getField("Companion").get(null);
        this.base = obj;
        this.then = clsType.getMethod("then", clsType);
        this.any = clsType.getMethod("any", clsType2);
        Method method = Reflect.method(panelRuntime.type("androidx.compose.ui.graphics.GraphicsLayerModifierKt"), "graphicsLayer", clsType, clsType2);
        final Method method2 = panelRuntime.type("androidx.compose.ui.graphics.GraphicsLayerScope").getMethod("setAlpha", Float.TYPE);
        final Object obj2 = panelRuntime.type("kotlin.Unit").getField("INSTANCE").get(null);
        this.sliderLayer = method.invoke(null, obj, function(clsType2, new Invoke() {
            @Override // dev.nonlog.colorosnative.panels.LockscreenQsMotion.Invoke
            public final Object apply(Object obj3) {
                try { return lambda$new$0(method2, shadeLayout, obj2, obj3); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        }));
        this.matchesSliderLayer = function(clsType2, new Invoke() {
            @Override // dev.nonlog.colorosnative.panels.LockscreenQsMotion.Invoke
            public final Object apply(Object obj3) {
                try { return lambda$new$1(obj3); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        Method method3 = Reflect.method(cls, "getQsScrollTranslationY", new Class[0]);
        final Method method4 = Reflect.method(cls, "getViewTranslationY", new Class[0]);
        panelRuntime.module.hook(method3).setId("native-panels:locked-qs-content-travel").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$new$2(shadeLayout, method4, chain);
            }
        });
    }

    public /* synthetic */ Object lambda$new$0(Method method, ShadeLayout shadeLayout, Object obj, Object obj2) throws Throwable {
        try {
            method.invoke(obj2, Float.valueOf(chromeAlpha(progress(shadeLayout.selectedModel()))));
            return obj;
        } catch (Exception e) {
            shadeLayout.warn(e);
            return obj;
        }
    }

    public /* synthetic */ Object lambda$new$1(Object obj) throws Throwable {
        return Boolean.valueOf(obj == this.sliderLayer);
    }

    public /* synthetic */ Object lambda$new$2(ShadeLayout shadeLayout, Method method, XposedInterface.Chain chain) throws Throwable {
        float fFloatValue = ((Float) chain.proceed()).floatValue();
        Object thisObject = chain.getThisObject();
        if (thisObject != shadeLayout.selectedModel()) {
            return Float.valueOf(fFloatValue);
        }
        float fProgress = progress(thisObject);
        ShadeDecor shadeDecorHapticOwner = shadeLayout.hapticOwner();
        if (!Float.isFinite(fProgress) || shadeDecorHapticOwner == null) {
            return Float.valueOf(fFloatValue);
        }
        return Float.valueOf(offset(fProgress, shadeDecorHapticOwner.frame.getResources().getDisplayMetrics().density * 172.0f, ((Float) method.invoke(thisObject, Reflect.EMPTY_ARGS)).floatValue()));
    }

    float progress(Object obj) throws ReflectiveOperationException {
        if (obj != null && ((Boolean) this.forceQs.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue() && !((Boolean) this.split.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue() && !((Boolean) this.stackOverscroll.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue() && ((Integer) this.overscroll.invoke(obj, Reflect.EMPTY_ARGS)).intValue() == 0) {
            float fFloatValue = ((Float) this.panel.invoke(obj, Reflect.EMPTY_ARGS)).floatValue();
            if (Float.isFinite(fFloatValue)) {
                return Math.max(0.0f, Math.min(1.0f, fFloatValue));
            }
        }
        return Float.NaN;
    }

    static XposedInterface.Hooker dragHook(Class<?> cls, final Class<?> cls2, Class<?> cls3, final DirectDrag directDrag) throws ReflectiveOperationException {
        final Field field = Reflect.field(cls2, "f$0");
        if (field.getType() != cls3) {
            throw new NoSuchFieldException("Unexpected QS drag callback owner");
        }
        final Method method = Reflect.method(cls3, "isTracking", new Class[0]);
        final Field field2 = Reflect.field(cls3, "mAnimating");
        final Method method2 = Reflect.method(cls3, "setExpansionHeight", Float.TYPE);
        final Method method3 = Reflect.method(cls3, "getExpansionHeight", new Class[0]);
        final Method method4 = Reflect.method(cls, "getMblock", new Class[0]);
        final Method method5 = Reflect.method(cls, "setMblock", method4.getReturnType());
        final Method method6 = Reflect.method(cls, "getKeyguardHAnimation", new Class[0]);
        final Method method7 = Reflect.method(method6.getReturnType(), "isRunning", new Class[0]);
        final Method method8 = Reflect.method(method6.getReturnType(), "cancel", new Class[0]);
        final Method method9 = Reflect.method(method6.getReturnType(), "setStartValue", Float.TYPE);
        return new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return LockscreenQsMotion.lambda$dragHook$3(method4, cls2, field, field2, method, directDrag, method6, method7, method8, method5, method2, method9, method3, chain);
            }
        };
    }

    static /* synthetic */ Object lambda$dragHook$3(Method method, Class cls, Field field, Field field2, Method method2, DirectDrag directDrag, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, XposedInterface.Chain chain) throws Throwable {
        Object thisObject = chain.getThisObject();
        Object objInvoke = method.invoke(thisObject, Reflect.EMPTY_ARGS);
        if (!cls.isInstance(objInvoke)) {
            return chain.proceed();
        }
        Object obj = field.get(objInvoke);
        float fFloatValue = ((Float) chain.getArg(0)).floatValue();
        if (obj == null || !Float.isFinite(fFloatValue) || field2.getBoolean(obj) || !((Boolean) method2.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue() || !directDrag.active(obj)) {
            return chain.proceed();
        }
        Object objInvoke2 = method3.invoke(thisObject, Reflect.EMPTY_ARGS);
        if (objInvoke2 != null && ((Boolean) method4.invoke(objInvoke2, Reflect.EMPTY_ARGS)).booleanValue()) {
            method5.invoke(objInvoke2, Reflect.EMPTY_ARGS);
        }
        method6.invoke(thisObject, Reflect.NULL_ONE_ARG);
        method7.invoke(obj, Float.valueOf(fFloatValue));
        if (objInvoke2 != null) {
            method8.invoke(objInvoke2, method9.invoke(obj, Reflect.EMPTY_ARGS));
        }
        return null;
    }

    static float chromeAlpha(float f) {
        if (!Float.isFinite(f)) {
            return 1.0f;
        }
        if (f <= 0.58f) {
            return 0.0f;
        }
        return Math.min(1.0f, ((f - 0.58f) / 0.42000002f) / f);
    }

    Object sliderModifier(Object obj) throws ReflectiveOperationException {
        if (obj == null) {
            obj = this.base;
        }
        return ((Boolean) this.any.invoke(obj, this.matchesSliderLayer)).booleanValue() ? obj : this.then.invoke(obj, this.sliderLayer);
    }

    private static Object function(Class<?> cls, final Invoke invoke) {
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                return LockscreenQsMotion.lambda$function$4(invoke, obj, method, objArr);
            }
        });
    }

    static /* synthetic */ Object lambda$function$4(Invoke invoke, Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "Lockscreen QS brightness";
            case "equals":
                return Boolean.valueOf(obj == objArr[0]);
            case "invoke":
                return invoke.apply(objArr[0]);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj));
            default:
                throw new UnsupportedOperationException(method.getName());
        }
    }
}
