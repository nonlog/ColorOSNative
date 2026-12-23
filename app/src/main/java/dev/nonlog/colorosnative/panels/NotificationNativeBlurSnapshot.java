package dev.nonlog.colorosnative.panels;

import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

final class NotificationNativeBlurSnapshot {
    private final Method applyConfig;
    private final WeakReference<Object> config;
    private final Method getConfig;
    private final Method getStroke;
    private boolean owned;
    private final WeakReference<Object> proxy;
    private final WeakReference<Object> stroke;
    private static final Map<Class<?>, Map<String, Method>> METHODS = new HashMap();
    private static final String[] CORNERS = {"LeftTopCornerRadius", "RightTopCornerRadius", "LeftBottomCornerRadius", "RightBottomCornerRadius", "Radius"};
    private final Method[] getters = new Method[5];
    private final Method[] setters = new Method[5];
    private final float[] original = new float[5];
    private final float[] written = new float[5];
    private final float[] current = new float[5];

    static NotificationNativeBlurSnapshot capture(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return new NotificationNativeBlurSnapshot(obj);
        } catch (Exception unused) {
            return null;
        }
    }

    private NotificationNativeBlurSnapshot(Object obj) throws ReflectiveOperationException {
        this.proxy = new WeakReference<>(obj);
        Method method = method(obj, "getBlurConfig", false);
        this.getConfig = method;
        this.applyConfig = method(obj, "applyBlurConfig", false);
        Object objInvoke = method.invoke(obj, Reflect.EMPTY_ARGS);
        Method method2 = method(objInvoke, "getGradientStrokeCornerParam", false);
        this.getStroke = method2;
        Object objInvoke2 = method2.invoke(objInvoke, Reflect.EMPTY_ARGS);
        this.config = new WeakReference<>(objInvoke);
        this.stroke = new WeakReference<>(objInvoke2);
        int i = 0;
        while (true) {
            String[] strArr = CORNERS;
            if (i >= strArr.length) {
                return;
            }
            Object obj2 = i == 4 ? objInvoke2 : objInvoke;
            this.getters[i] = method(obj2, "get" + strArr[i], false);
            this.setters[i] = method(obj2, "set" + strArr[i], true);
            this.original[i] = ((Number) this.getters[i].invoke(obj2, Reflect.EMPTY_ARGS)).floatValue();
            i++;
        }
    }

    boolean matches(Object obj) {
        if (obj != null && this.proxy.get() == obj) {
            Object obj2 = this.config.get();
            Object obj3 = this.stroke.get();
            if (obj2 != null && obj3 != null) {
                try {
                    if (this.getConfig.invoke(obj, Reflect.EMPTY_ARGS) == obj2 && this.getStroke.invoke(obj2, Reflect.EMPTY_ARGS) == obj3) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    boolean beforeWrite() {
        float[] fArr = read();
        if (fArr == null) {
            return false;
        }
        for (int i = 0; i < fArr.length; i++) {
            if (!this.owned || !same(fArr[i], this.written[i])) {
                this.original[i] = fArr[i];
            }
        }
        return true;
    }

    boolean written() {
        float[] fArr = read();
        if (fArr == null) {
            return false;
        }
        System.arraycopy(fArr, 0, this.written, 0, fArr.length);
        this.owned = true;
        return true;
    }

    void nativeRadius(float f, float f2) {
        if (Float.isFinite(f) && Float.isFinite(f2)) {
            if (f == 0.0f && f2 == 0.0f) {
                return;
            }
            float[] fArr = this.original;
            fArr[4] = f;
            fArr[1] = f;
            fArr[0] = f;
            fArr[3] = f2;
            fArr[2] = f2;
        }
    }

    boolean restore() {
        if (!this.owned) {
            return false;
        }
        this.owned = false;
        float[] fArr = read();
        if (fArr == null) {
            return false;
        }
        for (int i = 0; i < fArr.length; i++) {
            if (!same(fArr[i], this.written[i])) {
                return false;
            }
        }
        Object obj = this.config.get();
        Object obj2 = this.stroke.get();
        int i2 = 0;
        boolean z = false;
        while (i2 < fArr.length) {
            if (!same(fArr[i2], this.original[i2])) {
                try {
                    this.setters[i2].invoke(i2 == 4 ? obj2 : obj, Float.valueOf(this.original[i2]));
                } catch (Exception unused) {
                }
                z = true;
            }
            i2++;
        }
        Object obj3 = this.proxy.get();
        if (z && matches(obj3)) {
            try {
                this.applyConfig.invoke(obj3, Reflect.EMPTY_ARGS);
            } catch (Exception unused2) {
            }
        }
        return z;
    }

    private float[] read() {
        if (!matches(this.proxy.get())) {
            return null;
        }
        Object obj = this.config.get();
        Object obj2 = this.stroke.get();
        int i = 0;
        while (true) {
            try {
                float[] fArr = this.current;
                if (i >= fArr.length) {
                    return fArr;
                }
                fArr[i] = ((Number) this.getters[i].invoke(i == 4 ? obj2 : obj, Reflect.EMPTY_ARGS)).floatValue();
                i++;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    static /* synthetic */ Map lambda$method$0(Class cls) throws Throwable {
        return new HashMap();
    }

    private static Method method(Object obj, String str, boolean z) throws ReflectiveOperationException {
        if (obj == null) {
            throw new IllegalStateException("missing " + str);
        }
        Map<String, Method> mapComputeIfAbsent = METHODS.computeIfAbsent(obj.getClass(), new Function() {
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                try { return NotificationNativeBlurSnapshot.lambda$method$0((Class) obj2); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        String str2 = z ? str + "(float)" : str;
        Method method = mapComputeIfAbsent.get(str2);
        if (method != null) {
            return method;
        }
        Method method2 = obj.getClass().getMethod(str, z ? new Class[]{Float.TYPE} : new Class[0]);
        mapComputeIfAbsent.put(str2, method2);
        return method2;
    }

    private static boolean same(float f, float f2) {
        return Float.floatToIntBits(f) == Float.floatToIntBits(f2);
    }
}
