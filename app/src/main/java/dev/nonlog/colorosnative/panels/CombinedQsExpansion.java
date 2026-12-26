package dev.nonlog.colorosnative.panels;

import android.animation.ValueAnimator;
import android.app.Fragment;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class CombinedQsExpansion {
    static final int KEYGUARD = 1;
    static final int SHADE = 0;
    static final int SHADE_LOCKED = 2;
    private long appliedCloseMs;
    private ShadeBackdrop backdrop;
    private boolean closingUpdate;
    private ShadePullMotion motion;
    private LockscreenQsRelease releaseMotion;
    private boolean releaseMotionMissing;
    private Object releasingTouch;
    private Object scrollingPanel;
    private WeakReference<Fragment> current = new WeakReference<>(null);
    private float keyguardDrag = Float.NaN;
    private long previousCloseMs = -1;
    private WeakReference<Object> controllerRef = new WeakReference<>(null);
    private String bridgeError = "";

    CombinedQsExpansion() {
    }

    ShadePullMotion.Pane pane() throws ReflectiveOperationException {
        ShadePullMotion shadePullMotion = this.motion;
        return shadePullMotion == null ? ShadePullMotion.Pane.STOCK : shadePullMotion.pane(this.controllerRef.get());
    }

    float gridFraction(float f, float f2) {
        return this.closingUpdate ? CombinedSettingsLaunch.closingExpansion(f, f2) : f;
    }

    float panelFraction(float f) {
        return Float.isFinite(this.keyguardDrag) ? Math.max(0.0f, Math.min(1.0f, this.keyguardDrag)) : f;
    }

    void reset() {
        this.current.clear();
        this.controllerRef.clear();
        ShadeBackdrop shadeBackdrop = this.backdrop;
        if (shadeBackdrop != null) {
            shadeBackdrop.release();
        }
        this.bridgeError = "";
    }

    void install(final PanelRuntime panelRuntime, final Class<?> cls) throws Exception {
        Class<?> clsType = panelRuntime.type("com.android.systemui.shade.QuickSettingsControllerImpl");
        final Field fieldOptionalField = Reflect.optionalField(clsType, "mShadeHeaderController");
        final Field field = Reflect.field(clsType, "mQs");
        final Field field2 = Reflect.field(clsType, "mShadeExpandedFraction");
        ShadeBackdrop shadeBackdrop = new ShadeBackdrop(panelRuntime);
        this.backdrop = shadeBackdrop;
        try {
            shadeBackdrop.install();
        } catch (Exception e) {
            panelRuntime.combinedQs.layout.warn(e);
        }
        ShadePullMotion shadePullMotion = new ShadePullMotion(panelRuntime);
        this.motion = shadePullMotion;
        try {
            shadePullMotion.install(clsType);
        } catch (Exception e2) {
            panelRuntime.combinedQs.layout.warn(e2);
        }
        final Field fieldOptionalField2 = Reflect.optionalField(clsType, "mSplitShadeEnabled");
        final Field field3 = Reflect.field(clsType, "mBarState");
        final Field field4 = Reflect.field(clsType, "mDozing");
        final Method methodOptionalMethod = optionalMethod(clsType, "getLockscreenShadeDragProgress");
        final Method methodOptionalMethod2 = optionalMethod(clsType, "isQsVisible");
        final Method methodOptionalMethod3 = optionalMethod(clsType, "isExpansionEnabled");
        final Field fieldOptionalField3 = Reflect.optionalField(clsType, "mPanelViewControllerLazy");
        final Method method = panelRuntime.type("dagger.Lazy").getMethod("get", new Class[0]);
        final Method methodOptionalMethod4 = optionalMethod(panelRuntime.type("com.android.systemui.shade.NotificationPanelViewController"), "isClosing");
        final Method declaredMethod = cls.getDeclaredMethod("setPanelExpanded", Boolean.TYPE);
        panelRuntime.module.hook(clsType.getDeclaredMethod("updateExpansion", new Class[0])).setId("native-panels:combined-qs-expansion").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(panelRuntime, field, field3, fieldOptionalField3, methodOptionalMethod4, method, field4, methodOptionalMethod, cls, fieldOptionalField2, field2, methodOptionalMethod2, methodOptionalMethod3, declaredMethod, fieldOptionalField, chain);
            }
        });
        if (fieldOptionalField2 == null || methodOptionalMethod3 == null) {
            return;
        }
        try {
            installLockedRelease(panelRuntime, clsType, field, fieldOptionalField2, field3, field4, methodOptionalMethod3);
        } catch (Exception e3) {
            panelRuntime.combinedQs.layout.warn(e3);
        }
        try {
            installLockedDrag(panelRuntime, clsType, field, field3, field4, methodOptionalMethod3);
        } catch (Exception e4) {
            panelRuntime.combinedQs.layout.warn(e4);
        }
        try {
            installLockedClipping(panelRuntime, cls, clsType, field, field3, field4, methodOptionalMethod3);
        } catch (Exception e5) {
            panelRuntime.combinedQs.layout.warn(e5);
        }
        try {
            installScrollCallback(panelRuntime, clsType, field, fieldOptionalField2, field3, field4, method);
        } catch (Exception e6) {
            panelRuntime.combinedQs.layout.warn(e6);
        }
    }

    public /* synthetic */ Object lambda$install$0(PanelRuntime panelRuntime, Field field, Field field2, Field field3, Method method, Method method2, Field field4, Method method3, Class cls, Field field5, Field field6, Method method4, Method method5, Method method6, Field field7, XposedInterface.Chain chain) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = this.closingUpdate;
        float f = this.keyguardDrag;
        Object thisObject = chain.getThisObject();
        boolean zIsSelected = panelRuntime.combinedQs.layout.isSelected(field.get(thisObject));
        if (zIsSelected && this.controllerRef.get() != thisObject) {
            this.controllerRef = new WeakReference<>(thisObject);
        }
        boolean z6 = zIsSelected && field2.getInt(thisObject) == 0;
        this.closingUpdate = false;
        this.keyguardDrag = Float.NaN;
        if (field3 == null || method == null || !z6) {
            z = zIsSelected;
        } else {
            z = zIsSelected;
            try {
                this.closingUpdate = ((Boolean) method.invoke(method2.invoke(field3.get(chain.getThisObject()), Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).booleanValue();
            } catch (Throwable th) {
                panelRuntime.combinedQs.layout.warn(th);
            }
        }
        if (z) {
            try {
                if (field2.getInt(thisObject) == 1 && !field4.getBoolean(thisObject) && method3 != null) {
                    try {
                        this.keyguardDrag = ((Float) method3.invoke(thisObject, Reflect.EMPTY_ARGS)).floatValue();
                    } catch (Exception e) {
                        panelRuntime.combinedQs.layout.warn(e);
                    }
                }
            } catch (Throwable th3) {
                this.closingUpdate = z5;
                this.keyguardDrag = f;
                throw th3;
            }
        }
        Object objProceed;
        try {
            objProceed = chain.proceed();
        } finally {
            this.closingUpdate = z5;
            this.keyguardDrag = f;
        }
        if (panelRuntime.combinedQs.status == PanelIds.string.combined_selected) {
            try {
                Object thisObject2 = chain.getThisObject();
                Object obj = field.get(thisObject2);
                if (cls.isInstance(obj) && panelRuntime.combinedQs.layout.isSelected(obj)) {
                    Fragment fragment = (Fragment) obj;
                    if (this.current.get() != fragment) {
                        this.bridgeError = "";
                        this.current = new WeakReference<>(fragment);
                    }
                    panelRuntime.combinedQs.layout.notificationScrim.bind(thisObject2, field5 != null && field5.getBoolean(thisObject2));
                    float fFloatValue = field6.getFloat(thisObject2);
                    panelRuntime.combinedQs.layout.shadeExpansion = fFloatValue;
                    dev.nonlog.colorosnative.nativeui.AospPanelsBridge.reportShadeExpansionFraction(fFloatValue);
                    int i = field2.getInt(thisObject2);
                    boolean z7 = true;
                    boolean z8 = i == 1 || i == 2;
                    boolean z9 = field4.getBoolean(thisObject2);
                    if (!z8 || z9) {
                        z2 = false;
                        z3 = false;
                        z4 = false;
                    } else {
                        if (i == 1) {
                            fFloatValue = method3 == null ? 0.0f : ((Float) method3.invoke(thisObject2, Reflect.EMPTY_ARGS)).floatValue();
                        }
                        z2 = false;
                        z3 = method4 != null && ((Boolean) method4.invoke(thisObject2, Reflect.EMPTY_ARGS)).booleanValue();
                        z4 = method5 != null && ((Boolean) method5.invoke(thisObject2, Reflect.EMPTY_ARGS)).booleanValue();
                    }
                    boolean zIsOpen = isOpen(fFloatValue, i, z9, z3, z4);
                    method6.invoke(fragment, Boolean.valueOf(zIsOpen));
                    if (zIsOpen && field7 != null) {
                        panelRuntime.combinedQs.layout.bindHeader(fragment, field7.get(thisObject2));
                    }
                    ShadeLayout shadeLayout = panelRuntime.combinedQs.layout;
                    if (!z8 && !z9) {
                        z7 = z2;
                    }
                    shadeLayout.setOpen(fragment, zIsOpen, z7);
                }
            } catch (Throwable th4) {
                if (this.bridgeError.isEmpty()) {
                    this.bridgeError = Log.getStackTraceString(th4);
                }
            }
        }
        return objProceed;
    }

    private void installLockedRelease(final PanelRuntime panelRuntime, Class<?> cls, final Field field, final Field field2, final Field field3, final Field field4, final Method method) throws ReflectiveOperationException {
        Method method2 = Reflect.method(cls, "handleTouch", MotionEvent.class, Boolean.TYPE, Boolean.TYPE);
        Method method3 = Reflect.method(cls, "flingQs", Float.TYPE, Integer.TYPE, Runnable.class, Boolean.TYPE);
        final Field field5 = Reflect.field(cls, "mExpansionAnimator");
        final Field field6 = Reflect.field(cls, "mStackScrollerOverscrolling");
        final Field field7 = Reflect.field(cls, "mTransitioningToFullShadeProgress");
        final Method method4 = Reflect.method(cls, "getExpansionHeight", new Class[0]);
        final Method method5 = Reflect.method(cls, "getMinExpansionHeight", new Class[0]);
        panelRuntime.module.hook(method2).setId("native-panels:locked-qs-touch-release").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installLockedRelease$1(chain);
            }
        });
        panelRuntime.module.hook(method3).setId("native-panels:locked-qs-close-motion").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installLockedRelease$2(field3, field2, field4, field6, field7, method, field, panelRuntime, method4, method5, field5, chain);
            }
        });
    }

    public /* synthetic */ Object lambda$installLockedRelease$1(XposedInterface.Chain chain) throws Throwable {
        if (((MotionEvent) chain.getArg(0)).getActionMasked() != 1) {
            return chain.proceed();
        }
        Object obj = this.releasingTouch;
        this.releasingTouch = chain.getThisObject();
        try {
            return chain.proceed();
        } finally {
            this.releasingTouch = obj;
        }
    }

    public /* synthetic */ Object lambda$installLockedRelease$2(Field field, Field field2, Field field3, Field field4, Field field5, Method method, Field field6, PanelRuntime panelRuntime, Method method2, Method method3, Field field7, XposedInterface.Chain chain) throws Throwable {
        LockscreenQsRelease.Curve curveClosing;
        ValueAnimator valueAnimator;
        Object thisObject = chain.getThisObject();
        if (thisObject != this.releasingTouch || ((Integer) chain.getArg(1)).intValue() != 1 || ((Boolean) chain.getArg(3)).booleanValue() || this.releaseMotionMissing || field.getInt(thisObject) != 1 || field2.getBoolean(thisObject) || field3.getBoolean(thisObject) || field4.getBoolean(thisObject) || field5.getFloat(thisObject) != 0.0f || !((Boolean) method.invoke(thisObject, Reflect.EMPTY_ARGS)).booleanValue() || !ValueAnimator.areAnimatorsEnabled()) {
            return chain.proceed();
        }
        Fragment fragment = (Fragment) field6.get(thisObject);
        if (!panelRuntime.combinedQs.layout.acceptsPullMotion(fragment) || fragment.getView() == null) {
            return chain.proceed();
        }
        float fFloatValue = ((Float) chain.getArg(0)).floatValue();
        float fFloatValue2 = ((Float) method2.invoke(thisObject, Reflect.EMPTY_ARGS)).floatValue();
        float fIntValue = ((Integer) method3.invoke(thisObject, Reflect.EMPTY_ARGS)).intValue();
        if (!Float.isFinite(fFloatValue) || fFloatValue > 0.0f || !Float.isFinite(fFloatValue2) || fFloatValue2 <= fIntValue) {
            return chain.proceed();
        }
        try {
            if (this.releaseMotion == null) {
                this.releaseMotion = new LockscreenQsRelease(panelRuntime);
            }
            curveClosing = this.releaseMotion.closing(fFloatValue2, fIntValue, fFloatValue, fragment.getResources().getDisplayMetrics().density);
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            if (this.releaseMotion == null) {
                this.releaseMotionMissing = true;
            }
            panelRuntime.combinedQs.layout.warn(e);
            curveClosing = null;
        }
        Object obj = field7.get(thisObject);
        Object objProceed = chain.proceed();
        if (curveClosing != null) {
            Object obj2 = field7.get(thisObject);
            if ((obj2 instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) obj2) != obj && valueAnimator.isStarted()) {
                this.previousCloseMs = valueAnimator.getDuration();
                curveClosing.apply(valueAnimator);
                this.appliedCloseMs = curveClosing.millis;
            }
        }
        return objProceed;
    }

    private void installLockedDrag(final PanelRuntime panelRuntime, Class<?> cls, final Field field, final Field field2, final Field field3, final Method method) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl");
        Class<?> clsType2 = panelRuntime.type(clsType.getName() + "$PanelTranslationYValue");
        Class<?> clsType3 = findLockedDragCallback(panelRuntime, cls);
        Method method2 = Reflect.method(clsType2, "updateKeyguardQs", Float.TYPE);
        Method method3 = Reflect.method(clsType, "onTouchMoveForKeyguardQs", Float.TYPE, panelRuntime.type("kotlin.jvm.functions.Function2"));
        panelRuntime.module.hook(method2).setId("native-panels:locked-qs-touch-height").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(LockscreenQsMotion.dragHook(clsType2, clsType3, cls, new LockscreenQsMotion.DirectDrag() {
            @Override // dev.nonlog.colorosnative.panels.LockscreenQsMotion.DirectDrag
            public final boolean active(Object obj) {
                try { return CombinedQsExpansion.lambda$installLockedDrag$3(field2, field3, panelRuntime, field, method, obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        }));
        panelRuntime.module.deoptimize(method3);
    }

    private static Class<?> findLockedDragCallback(PanelRuntime panelRuntime, Class<?> controllerClass) throws ClassNotFoundException {
        Class<?> function2 = panelRuntime.type("kotlin.jvm.functions.Function2");
        String prefix = controllerClass.getName() + "$$ExternalSyntheticLambda";
        for (int i = 0; i < 64; i++) {
            try {
                Class<?> candidate = Class.forName(prefix + i, false, panelRuntime.loader);
                if (!function2.isAssignableFrom(candidate)) {
                    continue;
                }
                Field f0 = candidate.getDeclaredField("f$0");
                if (f0.getType() == controllerClass) {
                    return candidate;
                }
            } catch (ClassNotFoundException | NoSuchFieldException ignored) {
            }
        }
        throw new ClassNotFoundException("No Function2 synthetic drag callback for " + controllerClass.getName());
    }

    static /* synthetic */ boolean lambda$installLockedDrag$3(Field field, Field field2, PanelRuntime panelRuntime, Field field3, Method method, Object obj) throws Throwable {
        return field.getInt(obj) == 1 && !field2.getBoolean(obj) && panelRuntime.combinedQs.layout.isSelected(field3.get(obj)) && ((Boolean) method.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue() && Float.isFinite(panelRuntime.combinedQs.layout.directLockProgress());
    }

    private void installLockedClipping(final PanelRuntime panelRuntime, Class<?> cls, Class<?> cls2, final Field field, final Field field2, final Field field3, final Method method) throws ReflectiveOperationException {
        final Field field4 = Reflect.field(cls2, "mStackScrollerOverscrolling");
        final Field field5 = Reflect.field(cls, "viewModel");
        final Method method2 = Reflect.method(field5.getType(), "getExpansionState", new Class[0]);
        final Method method3 = Reflect.method(method2.getReturnType(), "getProgress", new Class[0]);
        final Method method4 = Reflect.method(field5.getType(), "getPanelExpansionFraction", new Class[0]);
        Method declaredMethod = cls2.getDeclaredMethod("applyClippingImmediately", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
        panelRuntime.module.hook(cls.getDeclaredMethod("setFancyClipping", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE)).setId("native-panels:locked-qs-clipping").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installLockedClipping$4(panelRuntime, field, field2, field3, field4, field5, method, method3, method2, method4, chain);
            }
        });
        panelRuntime.module.deoptimize(declaredMethod);
    }

    public /* synthetic */ Object lambda$installLockedClipping$4(PanelRuntime panelRuntime, Field field, Field field2, Field field3, Field field4, Field field5, Method method, Method method2, Method method3, Method method4, XposedInterface.Chain chain) throws Throwable {
        Fragment fragment = (Fragment) chain.getThisObject();
        if (!((Boolean) chain.getArg(5)).booleanValue() || !panelRuntime.combinedQs.layout.isSelected(fragment)) {
            return chain.proceed();
        }
        Object obj = this.controllerRef.get();
        if (obj == null || field.get(obj) != fragment) {
            return chain.proceed();
        }
        int i = field2.getInt(obj);
        if ((i != 1 && i != 2) || field3.getBoolean(obj) || field4.getBoolean(obj)) {
            return chain.proceed();
        }
        View view = fragment.getView();
        Object obj2 = field5.get(fragment);
        if (view == null || view.getHeight() <= 0 || view.getRootWindowInsets() == null || obj2 == null || !((Boolean) method.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue()) {
            return chain.proceed();
        }
        float fLockedClipProgress = lockedClipProgress(((Float) method2.invoke(method3.invoke(obj2, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).floatValue(), ((Float) method4.invoke(obj2, Reflect.EMPTY_ARGS)).floatValue(), panelRuntime.combinedQs.layout.directLockProgress());
        int iIntValue = ((Integer) chain.getArg(1)).intValue();
        int iIntValue2 = ((Integer) chain.getArg(3)).intValue();
        int iLockedClipTop = lockedClipTop(iIntValue, iIntValue2, fLockedClipProgress);
        if (iLockedClipTop == iIntValue) {
            return chain.proceed();
        }
        Object[] array = chain.getArgs().toArray();
        array[1] = Integer.valueOf(iLockedClipTop);
        array[5] = Boolean.valueOf(iLockedClipTop < iIntValue2);
        return chain.proceed(array);
    }

    static int lockedClipTop(int i, int i2, float f) {
        return (i >= i2 || i2 <= 0 || !Float.isFinite(f) || f <= 0.0f || f > 1.0f) ? i : Math.max(i, Math.round(i2 * f));
    }

    static float lockedProgress(float f, float f2) {
        return (!Float.isFinite(f2) || f2 < 0.0f || f2 > 1.0f) ? f : Math.min(f, f2);
    }

    static float lockedClipProgress(float f, float f2, float f3) {
        return (!Float.isFinite(f3) || f3 <= 0.0f || f3 > 1.0f) ? lockedProgress(f, f2) : f;
    }

    private void installScrollCallback(final PanelRuntime panelRuntime, Class<?> cls, final Field field, final Field field2, final Field field3, final Field field4, final Method method) throws ReflectiveOperationException {
        Class<?> type = Reflect.field(cls, "mQsScrollListener").getType();
        final Field field5 = Reflect.field(type, "f$0");
        final Field field6 = Reflect.field(cls, "mPanelViewControllerLazy");
        final Field field7 = Reflect.field(cls, "mFullyExpanded");
        Method method2 = Reflect.method(type, "onQsPanelScrollChanged", Integer.TYPE);
        Method declaredMethod = panelRuntime.type("com.android.systemui.shade.NotificationPanelViewController").getDeclaredMethod("expandToQs", new Class[0]);
        panelRuntime.module.hook(method2).setId("native-panels:combined-scroll-callback").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installScrollCallback$5(field5, field7, field2, field3, field4, panelRuntime, field, method, field6, chain);
            }
        });
        panelRuntime.module.hook(declaredMethod).setId("native-panels:combined-scroll-reopen").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installScrollCallback$6(chain);
            }
        });
        panelRuntime.module.deoptimize(panelRuntime.type("com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$$ExternalSyntheticLambda0").getDeclaredMethod("invoke", new Class[0]));
    }

    public /* synthetic */ Object lambda$installScrollCallback$5(Field field, Field field2, Field field3, Field field4, Field field5, PanelRuntime panelRuntime, Field field6, Method method, Field field7, XposedInterface.Chain chain) throws Throwable {
        Object obj = this.scrollingPanel;
        try {
            Object obj2 = field.get(chain.getThisObject());
            this.scrollingPanel = (((Integer) chain.getArg(0)).intValue() <= 0 || field2.getBoolean(obj2) || field3.getBoolean(obj2) || field4.getInt(obj2) != 0 || field5.getBoolean(obj2) || !panelRuntime.combinedQs.layout.isSelected(field6.get(obj2)) || panelRuntime.combinedQs.layout.isEditing()) ? null : method.invoke(field7.get(obj2), Reflect.EMPTY_ARGS);
            return chain.proceed();
        } finally {
            this.scrollingPanel = obj;
        }
    }

    public /* synthetic */ Object lambda$installScrollCallback$6(XposedInterface.Chain chain) throws Throwable {
        Object obj = this.scrollingPanel;
        if (obj == null || obj != chain.getThisObject()) {
            return chain.proceed();
        }
        return null;
    }

    private static Method optionalMethod(Class<?> cls, String str) {
        try {
            return Reflect.method(cls, str, new Class[0]);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    static boolean isOpen(float f, int i, boolean z, boolean z2, boolean z3) {
        if (z || !Float.isFinite(f) || f <= 0.0f) {
            return false;
        }
        return i == 0 || (i == 2 && z3) || (i == 1 && z2 && z3);
    }

    String report() {
        Fragment fragment = this.current.get();
        String strDescribe = fragment == null ? "no controller update" : describe(fragment);
        String str = this.previousCloseMs < 0 ? "" : " lockedCloseMs(ROM/scene)=" + this.previousCloseMs + "/" + this.appliedCloseMs;
        ShadePullMotion shadePullMotion = this.motion;
        return "QS now: " + strDescribe + str + (shadePullMotion == null ? "" : shadePullMotion.notificationPullReport()) + "\n" + (this.bridgeError.isEmpty() ? "" : this.bridgeError + "\n");
    }

    private static String describe(Fragment fragment) {
        View view = fragment.getView();
        if (!(view instanceof ViewGroup)) {
            return "no root view";
        }
        ViewGroup viewGroup = (ViewGroup) view;
        View childAt = viewGroup.getChildCount() == 0 ? null : viewGroup.getChildAt(0);
        String str = "root=" + viewGroup.getWidth() + "x" + viewGroup.getHeight() + " attached=" + viewGroup.isAttachedToWindow() + " shown=" + viewGroup.isShown();
        try {
            Object obj = Reflect.get(fragment, "viewModel");
            return str + " composition=" + (childAt == null ? "—" : Reflect.call(childAt, "getHasComposition")) + " frameVisible=" + Reflect.call(viewGroup, "getQsVisible") + " placed=" + Reflect.call(obj, "isQsVisibleAndAnyShadeExpanded") + " qsEnabled=" + Reflect.call(obj, "isQsEnabled") + " shade=" + Reflect.call(obj, "getPanelExpansionFraction") + " alpha=" + Reflect.call(obj, "getViewAlpha") + " qqsHeight=" + Reflect.call(obj, "getQqsHeight");
        } catch (Throwable th) {
            return str + " (" + th + ")";
        }
    }
}
