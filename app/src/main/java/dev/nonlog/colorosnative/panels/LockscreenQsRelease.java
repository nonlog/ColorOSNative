package dev.nonlog.colorosnative.panels;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;

final class LockscreenQsRelease {
    private final Object converter;
    private Object decaySpec;
    private final Method density;
    private float displayDensity;
    private final Method duration;
    private Object floatDecay;
    private final Method generateDecay;
    private final Method makeDecay;
    private final Method makeSpring;
    private final Method preferDecay;
    private final Constructor<?> spline;
    private final Object springSpec;
    private final Method target;
    private final Method value;

    interface Position {
        float at(long j) throws ReflectiveOperationException;
    }

    LockscreenQsRelease(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("androidx.compose.animation.core.AnimationKt");
        Class<?> clsType2 = panelRuntime.type("androidx.compose.animation.core.AnimationSpec");
        Class<?> clsType3 = panelRuntime.type("androidx.compose.animation.core.FloatDecayAnimationSpec");
        Class<?> clsType4 = panelRuntime.type("androidx.compose.animation.core.DecayAnimationSpec");
        Class<?> clsType5 = panelRuntime.type("androidx.compose.animation.core.TwoWayConverter");
        Class<?> clsType6 = panelRuntime.type("androidx.compose.ui.unit.Density");
        this.density = Reflect.method(panelRuntime.type("androidx.compose.ui.unit.DensityKt"), "Density", Float.TYPE, Float.TYPE);
        this.spline = panelRuntime.type("androidx.compose.animation.SplineBasedFloatDecayAnimationSpec").getConstructor(clsType6);
        this.generateDecay = Reflect.method(panelRuntime.type("androidx.compose.animation.core.DecayAnimationSpecKt"), "generateDecayAnimationSpec", clsType3);
        this.makeDecay = Reflect.method(clsType, "DecayAnimation", clsType3, Float.TYPE, Float.TYPE);
        this.makeSpring = Reflect.method(clsType, "TargetBasedAnimation", clsType2, clsType5, Object.class, Object.class, Object.class);
        this.preferDecay = Reflect.method(panelRuntime.type("com.android.compose.gesture.ScrollOffsetTargetAnimationKt"), "willDecayFasterThanAnimating", clsType2, clsType4, Float.TYPE, Float.TYPE, Float.TYPE);
        Class<?> clsType7 = panelRuntime.type("androidx.compose.animation.core.Animation");
        this.duration = clsType7.getMethod("getDurationNanos", new Class[0]);
        this.value = clsType7.getMethod("getValueFromNanos", Long.TYPE);
        this.target = clsType7.getMethod("getTargetValue", new Class[0]);
        Class<?> clsType8 = panelRuntime.type("kotlin.jvm.internal.FloatCompanionObject");
        this.converter = Reflect.method(panelRuntime.type("androidx.compose.animation.core.VectorConvertersKt"), "getVectorConverter", clsType8).invoke(null, clsType8.getField("INSTANCE").get(null));
        this.springSpec = panelRuntime.type("androidx.compose.material3.MotionScheme").getMethod("defaultSpatialSpec", new Class[0]).invoke(Reflect.field(panelRuntime.type("com.android.compose.theme.PlatformThemeKt"), "ExpressiveMotionScheme").get(null), Reflect.EMPTY_ARGS);
    }

    Curve closing(float f, float f2, float f3, float f4) throws ReflectiveOperationException {
        if (!Float.isFinite(f) || !Float.isFinite(f2) || f <= f2 || !Float.isFinite(f3) || f3 > 0.0f || !Float.isFinite(f4) || f4 <= 0.0f) {
            return null;
        }
        if (this.floatDecay == null || this.displayDensity != f4) {
            Object objNewInstance = this.spline.newInstance(this.density.invoke(null, Float.valueOf(f4), Float.valueOf(1.0f)));
            this.decaySpec = this.generateDecay.invoke(null, objNewInstance);
            this.floatDecay = objNewInstance;
            this.displayDensity = f4;
        }
        Object candidateAnim = this.makeDecay.invoke(null, this.floatDecay, Float.valueOf(f), Float.valueOf(f3));
        if (((Float) this.target.invoke(candidateAnim, Reflect.EMPTY_ARGS)).floatValue() > f2 || !((Boolean) this.preferDecay.invoke(null, this.springSpec, this.decaySpec, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3))).booleanValue()) {
            candidateAnim = this.makeSpring.invoke(null, this.springSpec, this.converter, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
        }
        final Object objInvoke = candidateAnim;
        return Curve.sample(f, f2, ((Long) this.duration.invoke(objInvoke, Reflect.EMPTY_ARGS)).longValue(), new Position() {
            @Override // dev.nonlog.colorosnative.panels.LockscreenQsRelease.Position
            public final float at(long j) {
                try { return lambda$closing$0(objInvoke, j); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ float lambda$closing$0(Object obj, long j) throws Throwable {
        return ((Float) this.value.invoke(obj, Long.valueOf(j))).floatValue();
    }

    static final class Curve implements TimeInterpolator {
        private static final int STEP_MS = 4;
        final int millis;
        private final float[] progress;

        private Curve(float[] fArr, int i) {
            this.progress = fArr;
            this.millis = i;
        }

        static Curve sample(float f, float f2, long j, Position position) throws ReflectiveOperationException {
            if (f > f2 && j > 0) {
                float[] fArrCopyOf = new float[64];
                for (int i = 1; i <= 500; i++) {
                    long jMin = Math.min(((long) (i * STEP_MS)) * 1000000, j);
                    float fAt = (f - position.at(jMin)) / (f - f2);
                    if (!Float.isFinite(fAt)) {
                        return null;
                    }
                    if (i == fArrCopyOf.length) {
                        fArrCopyOf = Arrays.copyOf(fArrCopyOf, fArrCopyOf.length * 2);
                    }
                    if (fAt >= 1.0f || jMin == j) {
                        fArrCopyOf[i] = 1.0f;
                        return new Curve(Arrays.copyOf(fArrCopyOf, i + 1), (int) ((jMin + 999999) / 1000000));
                    }
                    fArrCopyOf[i] = Math.max(0.0f, fAt);
                }
            }
            return null;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            if (f <= 0.0f) {
                return 0.0f;
            }
            if (f >= 1.0f) {
                return 1.0f;
            }
            float f2 = f * this.millis;
            int iMin = Math.min((int) (f2 / 4.0f), this.progress.length - 2);
            int i = this.millis;
            int i2 = iMin * STEP_MS;
            int iMin2 = Math.min(STEP_MS, i - i2);
            float[] fArr = this.progress;
            float f3 = fArr[iMin];
            return f3 + ((fArr[iMin + 1] - f3) * ((f2 - i2) / iMin2));
        }

        void apply(ValueAnimator valueAnimator) {
            valueAnimator.setInterpolator(this);
            valueAnimator.setDuration(this.millis);
        }
    }
}
