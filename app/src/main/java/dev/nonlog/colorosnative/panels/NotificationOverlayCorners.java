package dev.nonlog.colorosnative.panels;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

final class NotificationOverlayCorners {
    private final ArrayList<State> states = new ArrayList<>();
    private final Map<Class<?>, Map<String, Method>> methods0 = new HashMap<>();
    private final Map<Class<?>, Map<String, Method>> methodsFloat = new HashMap<>();

    NotificationOverlayCorners() {
    }

    void nativeFallbackSource(View view, float f, float f2, float f3, float f4) {
        if (view != null && radius(f) && radius(f2) && radius(f3) && radius(f4)) {
            State stateFind = find(view);
            try {
                Resolved resolvedResolve = resolve(view);
                if (resolvedResolve.fallback != null) {
                    if (stateFind == null || stateFind.background == null || stateFind.background.fallback.get() != resolvedResolve.fallback) {
                        if (stateFind == null) {
                            State state = new State(view);
                            try {
                                this.states.add(state);
                                stateFind = state;
                            } catch (Exception unused) {
                                stateFind = state;
                            }
                        }
                        if (stateFind.background != null) {
                            stateFind.background.restore();
                        }
                        stateFind.background = new Background(resolvedResolve);
                        stateFind.background.gradient.nativeSource(f, f2, f3, f4);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused2) {
            }
            if (stateFind != null) {
                stateFind.restore();
                this.states.remove(stateFind);
            }
        }
    }

    boolean apply(View view, float f, float f2) {
        if (view != null && radius(f) && radius(f2)) {
            State stateFind = find(view);
            try {
                Resolved resolvedResolve = resolve(view);
                if (stateFind == null) {
                    State state = new State(view);
                    try {
                        this.states.add(state);
                        stateFind = state;
                    } catch (Exception unused) {
                        stateFind = state;
                    }
                }
                if (stateFind.background == null || !stateFind.background.matches(resolvedResolve)) {
                    if (stateFind.background != null) {
                        stateFind.background.restore();
                    }
                    stateFind.background = new Background(resolvedResolve);
                }
                boolean zApply = stateFind.top.apply(f) | stateFind.bottom.apply(f2);
                boolean zApply2 = stateFind.background.apply(f, f2);
                if (zApply) {
                    view.invalidateOutline();
                }
                if (!zApply && !zApply2) {
                    return true;
                }
                view.invalidate();
                return true;
            } catch (Exception unused2) {
            }
            if (stateFind != null) {
                stateFind.restore();
                this.states.remove(stateFind);
            }
        }
        return false;
    }

    void restore(View view) {
        Iterator<State> it = this.states.iterator();
        while (it.hasNext()) {
            State next = it.next();
            View view2 = next.target.get();
            if (view2 == null || view2 == view) {
                next.restore();
                it.remove();
            }
        }
    }

    void clear() {
        Iterator<State> it = this.states.iterator();
        while (it.hasNext()) {
            it.next().restore();
        }
        this.states.clear();
    }

    private State find(View view) {
        Iterator<State> it = this.states.iterator();
        State state = null;
        while (it.hasNext()) {
            State next = it.next();
            View view2 = next.target.get();
            if (view2 == null) {
                next.restore();
                it.remove();
            } else if (view2 == view) {
                state = next;
            }
        }
        return state;
    }

    private Resolved resolve(View view) throws ReflectiveOperationException {
        Drawable background = view.getBackground();
        if (background == null || background.getCallback() != view) {
            throw new IllegalStateException("unowned overlay background");
        }
        Object objCall = call(background, "getDefaultDrawable");
        Drawable drawable = objCall instanceof Drawable ? (Drawable) objCall : null;
        if (objCall != null && !(drawable instanceof GradientDrawable)) {
            throw new IllegalStateException("unsupported overlay fallback shape");
        }
        if (drawable != null && drawable.getCallback() != background) {
            throw new IllegalStateException("unowned overlay fallback");
        }
        Object objCall2 = call(background, "getViewBlurProxy");
        Object objCall3 = call(objCall2, "getBlurConfig");
        return new Resolved(background, (GradientDrawable) drawable, objCall2, objCall3, call(objCall3, "getGradientStrokeCornerParam"));
    }

    public Object call(Object obj, String str) throws ReflectiveOperationException {
        if (obj == null) {
            throw new IllegalStateException("missing " + str);
        }
        return method(obj, str, false).invoke(obj, Reflect.EMPTY_ARGS);
    }

    public Method method(Object obj, String str, boolean z) throws ReflectiveOperationException {
        if (obj == null) {
            throw new IllegalStateException("missing " + str);
        }
        Class<?> cls = obj.getClass();
        Map<Class<?>, Map<String, Method>> table = z ? this.methodsFloat : this.methods0;
        Map<String, Method> bucket = table.get(cls);
        if (bucket == null) {
            bucket = new HashMap<>();
            table.put(cls, bucket);
        }
        Method method = bucket.get(str);
        if (method != null) {
            return method;
        }
        Method method2 = cls.getMethod(str, z ? new Class[]{Float.TYPE} : new Class[0]);
        bucket.put(str, method2);
        return method2;
    }

    public FloatProperty property(Object obj, String str) throws ReflectiveOperationException {
        return new FloatProperty(obj, method(obj, "get" + str, false), method(obj, "set" + str, true));
    }

    private static final class Resolved {
        private final Object config;
        private final GradientDrawable fallback;
        private final Object proxy;
        private final Object stroke;
        private final Drawable wrapper;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Resolved)) {
                return false;
            }
            Resolved resolved = (Resolved) obj;
            return Objects.equals(this.wrapper, resolved.wrapper) && Objects.equals(this.fallback, resolved.fallback) && Objects.equals(this.proxy, resolved.proxy) && Objects.equals(this.config, resolved.config) && Objects.equals(this.stroke, resolved.stroke);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.wrapper, this.fallback, this.proxy, this.config, this.stroke};
        }

        private Resolved(Drawable wrapper, GradientDrawable fallback, Object proxy, Object config, Object stroke) {
            this.wrapper = wrapper;
            this.fallback = fallback;
            this.proxy = proxy;
            this.config = config;
            this.stroke = stroke;
        }

        public Object config() {
            return this.config;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public GradientDrawable fallback() {
            return this.fallback;
        }

        public final int hashCode() {
            return RecordSupport.m(this.wrapper, this.fallback, this.proxy, this.config, this.stroke);
        }

        public Object proxy() {
            return this.proxy;
        }

        public Object stroke() {
            return this.stroke;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Resolved.class, "wrapper;fallback;proxy;config;stroke");
        }

        public Drawable wrapper() {
            return this.wrapper;
        }
    }

    private final class State {
        Background background;
        final FloatProperty bottom;
        final WeakReference<View> target;
        final FloatProperty top;

        State(View view) throws ReflectiveOperationException {
            this.target = new WeakReference<>(view);
            this.top = NotificationOverlayCorners.this.property(view, "TopCornerRadius");
            this.bottom = NotificationOverlayCorners.this.property(view, "BottomCornerRadius");
        }

        void restore() {
            boolean zRestore = this.top.restore() | this.bottom.restore();
            Background background = this.background;
            boolean z = background != null && background.restore();
            View view = this.target.get();
            if (view != null) {
                if (zRestore) {
                    view.invalidateOutline();
                }
                if (zRestore || z) {
                    view.invalidate();
                }
            }
        }
    }

    private final class Background {
        final WeakReference<Object> config;
        final WeakReference<GradientDrawable> fallback;
        final GradientShape gradient;
        final FloatProperty leftBottom;
        final FloatProperty leftTop;
        final WeakReference<Object> proxy;
        final FloatProperty rightBottom;
        final FloatProperty rightTop;
        final WeakReference<Object> stroke;
        final FloatProperty strokeRadius;
        final WeakReference<Drawable> wrapper;

        Background(Resolved resolved) throws ReflectiveOperationException {
            this.wrapper = new WeakReference<>(resolved.wrapper);
            this.proxy = new WeakReference<>(resolved.proxy);
            this.config = new WeakReference<>(resolved.config);
            this.stroke = new WeakReference<>(resolved.stroke);
            this.fallback = new WeakReference<>(resolved.fallback);
            this.leftTop = NotificationOverlayCorners.this.property(resolved.config, "LeftTopCornerRadius");
            this.rightTop = NotificationOverlayCorners.this.property(resolved.config, "RightTopCornerRadius");
            this.leftBottom = NotificationOverlayCorners.this.property(resolved.config, "LeftBottomCornerRadius");
            this.rightBottom = NotificationOverlayCorners.this.property(resolved.config, "RightBottomCornerRadius");
            this.strokeRadius = NotificationOverlayCorners.this.property(resolved.stroke, "Radius");
            NotificationOverlayCorners.this.method(resolved.proxy, "applyBlurConfig", false);
            this.gradient = resolved.fallback == null ? null : new GradientShape(resolved.fallback);
        }

        boolean matches(Resolved resolved) {
            return this.wrapper.get() == resolved.wrapper && this.fallback.get() == resolved.fallback && this.proxy.get() == resolved.proxy && this.config.get() == resolved.config && this.stroke.get() == resolved.stroke;
        }

        boolean apply(float f, float f2) throws ReflectiveOperationException {
            boolean zApply = this.leftTop.apply(f) | this.rightTop.apply(f) | this.leftBottom.apply(f2) | this.rightBottom.apply(f2) | this.strokeRadius.apply(f);
            if (zApply) {
                applyConfig();
            }
            GradientShape gradientShape = this.gradient;
            return (gradientShape != null && gradientShape.apply(f, f2)) || zApply;
        }

        boolean restore() {
            boolean zRestore = this.leftTop.restore() | this.rightTop.restore() | this.leftBottom.restore() | this.rightBottom.restore() | this.strokeRadius.restore();
            if (zRestore) {
                try {
                    applyConfig();
                } catch (Exception unused) {
                }
            }
            GradientShape gradientShape = this.gradient;
            return (gradientShape != null && gradientShape.restore()) || zRestore;
        }

        private void applyConfig() throws ReflectiveOperationException {
            Object obj = this.proxy.get();
            Object obj2 = this.config.get();
            if (obj == null || obj2 == null || NotificationOverlayCorners.this.call(obj, "getBlurConfig") != obj2) {
                return;
            }
            NotificationOverlayCorners.this.call(obj, "applyBlurConfig");
        }
    }

    private static final class FloatProperty {
        final Method getter;
        float original;
        boolean owned;
        final WeakReference<Object> receiver;
        final Method setter;
        float written;

        FloatProperty(Object obj, Method method, Method method2) {
            this.receiver = new WeakReference<>(obj);
            this.getter = method;
            this.setter = method2;
        }

        boolean apply(float f) throws ReflectiveOperationException {
            Object obj = this.receiver.get();
            if (obj == null) {
                return false;
            }
            float fFloatValue = ((Number) this.getter.invoke(obj, Reflect.EMPTY_ARGS)).floatValue();
            if (!this.owned || !NotificationOverlayCorners.same(fFloatValue, this.written)) {
                this.original = fFloatValue;
            }
            this.written = f;
            this.owned = true;
            if (!NotificationOverlayCorners.same(fFloatValue, f)) {
                this.setter.invoke(obj, Float.valueOf(f));
            }
            return !NotificationOverlayCorners.same(fFloatValue, f);
        }

        boolean restore() {
            if (!this.owned) {
                return false;
            }
            this.owned = false;
            Object obj = this.receiver.get();
            if (obj == null) {
                return false;
            }
            try {
                float fFloatValue = ((Number) this.getter.invoke(obj, Reflect.EMPTY_ARGS)).floatValue();
                if (NotificationOverlayCorners.same(fFloatValue, this.written) && !NotificationOverlayCorners.same(fFloatValue, this.original)) {
                    this.setter.invoke(obj, Float.valueOf(this.original));
                    return true;
                }
            } catch (Exception unused) {
            }
            return false;
        }
    }

    private static final class GradientShape {
        final WeakReference<GradientDrawable> drawable;
        float[] original;
        float originalRadius;
        boolean owned;
        float[] written;

        GradientShape(GradientDrawable gradientDrawable) {
            this.drawable = new WeakReference<>(gradientDrawable);
        }

        void nativeSource(float f, float f2, float f3, float f4) {
            GradientDrawable gradientDrawable = this.drawable.get();
            if (this.owned || gradientDrawable == null) {
                return;
            }
            float[] cornerRadii = gradientDrawable.getCornerRadii();
            if (NotificationOverlayCorners.hasRadii(cornerRadii, f, f2)) {
                this.original = new float[]{f3, f3, f3, f3, f4, f4, f4, f4};
                this.written = (float[]) cornerRadii.clone();
                this.owned = true;
            }
        }

        boolean apply(float f, float f2) {
            GradientDrawable gradientDrawable = this.drawable.get();
            if (gradientDrawable == null) {
                return false;
            }
            float[] cornerRadii = gradientDrawable.getCornerRadii();
            if (!this.owned || !Arrays.equals(cornerRadii, this.written)) {
                this.original = cornerRadii == null ? null : (float[]) cornerRadii.clone();
                this.originalRadius = gradientDrawable.getCornerRadius();
            }
            if (NotificationOverlayCorners.hasRadii(cornerRadii, f, f2)) {
                this.written = cornerRadii;
                this.owned = true;
                return false;
            }
            float[] fArr = this.written;
            if (fArr == null || fArr.length != 8 || fArr == this.original || fArr == cornerRadii) {
                fArr = new float[8];
                this.written = fArr;
            }
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = f2;
            fArr[7] = f2;
            this.owned = true;
            gradientDrawable.setCornerRadii(fArr);
            return true;
        }

        boolean restore() {
            if (!this.owned) {
                return false;
            }
            this.owned = false;
            GradientDrawable gradientDrawable = this.drawable.get();
            if (gradientDrawable != null && Arrays.equals(gradientDrawable.getCornerRadii(), this.written)) {
                float[] fArr = this.original;
                if (fArr == null) {
                    gradientDrawable.setCornerRadius(this.originalRadius);
                    return true;
                }
                if (!Arrays.equals(fArr, this.written)) {
                    gradientDrawable.setCornerRadii(this.original);
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean same(float f, float f2) {
        return Float.floatToIntBits(f) == Float.floatToIntBits(f2);
    }

    private static boolean radius(float f) {
        return Float.isFinite(f) && f >= 0.0f;
    }

    public static boolean hasRadii(float[] fArr, float f, float f2) {
        return fArr != null && fArr.length == 8 && fArr[0] == f && fArr[1] == f && fArr[2] == f && fArr[3] == f && fArr[4] == f2 && fArr[5] == f2 && fArr[6] == f2 && fArr[7] == f2;
    }
}
