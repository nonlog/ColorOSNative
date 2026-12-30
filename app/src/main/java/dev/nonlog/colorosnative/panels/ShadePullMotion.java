package dev.nonlog.colorosnative.panels;

import android.view.View;
import android.view.ViewGroup;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

final class ShadePullMotion {
    private Field bar;
    private Field bouncer;
    private Field dozing;
    private Field fragment;
    private Field fromHeadsUp;
    private Method headsUp;
    private Field headsUpAway;
    private Boolean lastStackAlpha;
    private Field listController;
    private Field listExtension;
    private Method listView;
    private Method ownScrollY;
    private Method setOwnScrollYMethod;
    private Field ownScrollYField;
    private Field scrollerField;
    private Method scrollerAbort;
    private Field onScrollToTopField;
    private Field finishScrollingCallbackField;
    private Field ambientStateField;
    private Method ambientSetScrollY;
    private Method extCancelScrollAnimator;
    private Method extSetFlingState;
    private Method resetScrollMethod;
    private int openingScrollAfter;
    private Field panel;
    private Field panelQs;
    private Field pinned;
    private Field policy;
    private boolean rowsReady;
    private final PanelRuntime runtime;
    private Method shouldAnimateStackAlpha;
    private Field split;
    private Field transition;
    private Pane rowPass = Pane.STOCK;
    private int openingScrollBefore = -1;
    private View normalizedView;
    private Object cachedPaneController;
    private Object cachedPaneArg;
    private Pane cachedPane = Pane.STOCK;
    private long paneCacheNs;
    private View paneCacheView;

    enum Pane {
        STOCK,
        PORTRAIT,
        SPLIT
    }

    ShadePullMotion(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
    }

    void install(Class<?> cls) throws ReflectiveOperationException {
        Class<?> clsType = this.runtime.type("com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout");
        try {
            Method method = Reflect.method(clsType, "getAppearEndPosition", new Class[0]);
            Method method2 = Reflect.method(clsType, "setExpandedHeight", Float.TYPE);
            if (method.getReturnType() == Float.TYPE) {
                this.runtime.module.hook(method).setId("native-panels:unbound-stack-appear-end").intercept(appearEndHook(clsType));
                this.runtime.module.deoptimize(method2);
            }
        } catch (Exception e) {
            this.runtime.combinedQs.layout.warn(e);
        }
        Class<?> clsType2 = this.runtime.type("com.android.systemui.shade.NotificationPanelViewController");
        this.fragment = Reflect.field(cls, "mQs");
        this.bar = Reflect.field(cls, "mBarState");
        this.dozing = Reflect.field(cls, "mDozing");
        this.transition = Reflect.field(cls, "mTransitioningToFullShadeProgress");
        this.policy = Reflect.field(cls, "mExpansionEnabledPolicy");
        this.split = Reflect.field(cls, "mSplitShadeEnabled");
        Field field = Reflect.field(cls, "mNotificationStackScrollLayoutController");
        this.listController = field;
        this.listView = field.getType().getMethod("getView", new Class[0]);
        this.panel = Reflect.field(clsType, "mNotificationPanelController");
        this.panelQs = Reflect.field(clsType2, "mQsController");
        this.fromHeadsUp = Reflect.field(clsType2, "mExpandingFromHeadsUp");
        this.bouncer = Reflect.field(clsType2, "mBouncerShowing");
        this.pinned = Reflect.field(clsType, "mInHeadsUpPinnedMode");
        this.headsUpAway = Reflect.field(clsType, "mHeadsUpAnimatingAway");
        this.headsUp = clsType.getDeclaredMethod("isHeadsUpTransition", new Class[0]);
        this.ownScrollY = Reflect.optionalMethod(clsType, "getOwnScrollY");
        this.setOwnScrollYMethod = Reflect.optionalMethod(clsType, "setOwnScrollY", Integer.TYPE);
        this.resetScrollMethod = Reflect.optionalMethod(clsType, "resetScrollPosition");
        this.ownScrollYField = Reflect.optionalField(clsType, "mOwnScrollY");
        this.scrollerField = Reflect.optionalField(clsType, "mScroller");
        if (this.scrollerField != null) {
            this.scrollerAbort = Reflect.optionalMethod(this.scrollerField.getType(), "abortAnimation");
        }
        this.onScrollToTopField = Reflect.optionalField(clsType, "mOnScrollToTop");
        this.finishScrollingCallbackField = Reflect.optionalField(clsType, "mFinishScrollingCallback");
        this.ambientStateField = Reflect.optionalField(clsType, "mAmbientState");
        if (this.ambientStateField != null) {
            this.ambientSetScrollY = Reflect.optionalMethod(this.ambientStateField.getType(), "setScrollY", Integer.TYPE);
        }
        Method declaredMethod = cls.getDeclaredMethod("getHeaderTranslation", new Class[0]);
        Method declaredMethod2 = cls.getDeclaredMethod("getEdgePosition", new Class[0]);
        final Field field2 = Reflect.field(cls, "mShadeExpandedFraction");
        final Field field3 = Reflect.field(cls, "mMinExpansionHeight");
        final Method method3 = Reflect.method(cls, "computeExpansionFraction", new Class[0]);
        this.runtime.module.hook(declaredMethod).setId("native-panels:pull-header-position").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(field2, chain);
            }
        });
        this.runtime.module.hook(declaredMethod2).setId("native-panels:compact-pull-edge").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(method3, field3, field2, chain);
            }
        });
        this.runtime.module.deoptimize(cls.getDeclaredMethod("setClippingBounds", new Class[0]));
        this.runtime.module.deoptimize(cls.getDeclaredMethod("calculateBottomPosition", Float.TYPE));
        try {
            this.runtime.module.hook(Reflect.method(clsType, "setIsExpanded", Boolean.TYPE)).setId("native-panels:compact-shade-opening-scroll").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(openingScrollHook(clsType));
            this.runtime.module.deoptimize(Reflect.method(clsType, "setExpandedHeight", Float.TYPE));
        } catch (Exception e2) {
            this.runtime.combinedQs.layout.warn(e2);
        }
        installRows(clsType);
    }

    private int currentStackScrollY(Object qsController) {
        try {
            Object stackCtrl = this.listController == null ? null : this.listController.get(qsController);
            Object viewObj = stackCtrl == null ? null : this.listView.invoke(stackCtrl, Reflect.EMPTY_ARGS);
            if (viewObj instanceof View) {
                if (this.ownScrollY != null) {
                    Object val = this.ownScrollY.invoke(viewObj, Reflect.EMPTY_ARGS);
                    if (val instanceof Number) {
                        return Math.max(0, ((Number) val).intValue());
                    }
                }
                if (this.ownScrollYField != null) {
                    return Math.max(0, this.ownScrollYField.getInt(viewObj));
                }
                return Math.max(0, ((View) viewObj).getScrollY());
            }
        } catch (Throwable ignored) {
        }
        return 0;
    }

    private void resetStackScrollImmediate(View nsslView) {
        try {
            if (this.scrollerField != null && this.scrollerAbort != null) {
                Object scroller = this.scrollerField.get(nsslView);
                if (scroller != null) {
                    this.scrollerAbort.invoke(scroller, Reflect.EMPTY_ARGS);
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            if (this.listExtension != null) {
                Object ext = this.listExtension.get(nsslView);
                if (ext != null) {
                    if (this.extCancelScrollAnimator == null) {
                        this.extCancelScrollAnimator = Reflect.optionalMethod(ext.getClass(), "cancelScrollAnimator");
                    }
                    if (this.extSetFlingState == null) {
                        this.extSetFlingState = Reflect.optionalMethod(ext.getClass(), "setFlingState", Boolean.TYPE);
                    }
                    if (this.extCancelScrollAnimator != null) {
                        this.extCancelScrollAnimator.invoke(ext, Reflect.EMPTY_ARGS);
                    }
                    if (this.extSetFlingState != null) {
                        this.extSetFlingState.invoke(ext, Boolean.FALSE);
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            if (this.onScrollToTopField != null) {
                this.onScrollToTopField.setBoolean(nsslView, false);
            }
            if (this.finishScrollingCallbackField != null) {
                this.finishScrollingCallbackField.set(nsslView, null);
            }
        } catch (Throwable ignored) {
        }
        try {
            if (this.resetScrollMethod != null) {
                this.resetScrollMethod.invoke(nsslView, Reflect.EMPTY_ARGS);
            }
            int remaining = this.ownScrollY != null ? ((Integer) this.ownScrollY.invoke(nsslView, Reflect.EMPTY_ARGS)).intValue() : nsslView.getScrollY();
            if (remaining != 0) {
                if (this.setOwnScrollYMethod != null) {
                    this.setOwnScrollYMethod.invoke(nsslView, 0);
                } else if (this.ownScrollYField != null) {
                    this.ownScrollYField.setInt(nsslView, 0);
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            if (this.ambientStateField != null && this.ambientSetScrollY != null) {
                Object amb = this.ambientStateField.get(nsslView);
                if (amb != null) {
                    this.ambientSetScrollY.invoke(amb, 0);
                }
            }
        } catch (Throwable ignored) {
        }
    }

    public /* synthetic */ Object lambda$install$0(Field field, XposedInterface.Chain chain) throws Throwable {
        float fFloatValue = ((Float) chain.proceed()).floatValue();
        if (fFloatValue < 0.0f && field.getFloat(chain.getThisObject()) > 0.0f) {
            Pane pane = pane(chain.getThisObject());
            if (pane != Pane.STOCK) {
                fFloatValue = 0.0f;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    public /* synthetic */ Object lambda$install$1(Method method, Field field, Field field2, XposedInterface.Chain chain) throws Throwable {
        float fFloatValue = ((Float) chain.proceed()).floatValue();
        Object thisObject = chain.getThisObject();
        if (pane(thisObject) != Pane.PORTRAIT || ((Float) method.invoke(thisObject, Reflect.EMPTY_ARGS)).floatValue() > 0.0f) {
            return Float.valueOf(fFloatValue);
        }
        return Float.valueOf(revealEdge(fFloatValue, field.getInt(thisObject), field2.getFloat(thisObject)));
    }

    Pane pane(Object obj) throws ReflectiveOperationException {
        return pane(obj, null);
    }

    private Pane pane(Object obj, Object obj2) throws ReflectiveOperationException {
        long now = System.nanoTime();
        // Coalesce identical per-frame pane queries from isInPanelAnimation / getNotificationAlpha / view-alpha hooks
        // within the same frame pass; pane decisions still re-read every frame and for every new view.
        if (obj != null && obj == this.cachedPaneController && now - this.paneCacheNs < 2000000L
                && obj2 == this.cachedPaneArg) {
            return this.cachedPane;
        }
        Pane result = computePane(obj, obj2);
        this.cachedPaneController = obj;
        this.paneCacheView = obj2 instanceof View ? (View) obj2 : null;
        this.cachedPane = result;
        this.paneCacheNs = now;
        return result;
    }

    private Pane computePane(Object obj, Object obj2) throws ReflectiveOperationException {
        if (this.headsUp == null || obj == null) {
            return Pane.STOCK;
        }
        // Order cheap direct field reads before fragment lookup + isCustomizing reflection in acceptsPullMotion.
        if (this.bar.getInt(obj) != 0 || this.dozing.getBoolean(obj)
                || !this.policy.getBoolean(obj) || this.transition.getFloat(obj) > 0.0f) {
            return Pane.STOCK;
        }
        Object obj3 = this.listController.get(obj);
        if (obj3 == null) {
            return Pane.STOCK;
        }
        Object objInvoke = this.listView.invoke(obj3, Reflect.EMPTY_ARGS);
        if (obj2 != null && obj2 != objInvoke) {
            return Pane.STOCK;
        }
        Object obj4 = objInvoke == null ? null : this.panel.get(objInvoke);
        if (obj4 == null || this.bouncer.getBoolean(obj4) || this.fromHeadsUp.getBoolean(obj4)
                || this.pinned.getBoolean(objInvoke) || this.headsUpAway.getBoolean(objInvoke)
                || ((Boolean) this.headsUp.invoke(objInvoke, Reflect.EMPTY_ARGS)).booleanValue()) {
            return Pane.STOCK;
        }
        if (!this.runtime.combinedQs.layout.acceptsPullMotion(this.fragment.get(obj))) {
            return Pane.STOCK;
        }
        return this.split.getBoolean(obj) ? Pane.SPLIT : Pane.PORTRAIT;
    }

    XposedInterface.Hooker openingScrollHook(Class<?> cls) throws ReflectiveOperationException {
        final Field field = Reflect.field(cls, "mIsExpanded");
        final Field field2 = Reflect.field(cls, "mIsBeingDragged");
        final Field field3 = Reflect.field(cls, "mForcedScroll");
        final Field field4 = Reflect.field(cls, "mLaunchingNotification");
        final Field field5 = Reflect.field(cls, "mScroller");
        final Method method = Reflect.method(field5.getType(), "isFinished", new Class[0]);
        final Method method2 = Reflect.method(cls, "getOwnScrollY", new Class[0]);
        final Method method3 = Reflect.method(cls, "resetScrollPosition", new Class[0]);
        return new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$openingScrollHook$2(field, field2, field4, field3, field5, method2, method, method3, chain);
            }
        };
    }

    public /* synthetic */ Object lambda$openingScrollHook$2(Field field, Field field2, Field field3, Field field4, Field field5, Method method, Method method2, Method method3, XposedInterface.Chain chain) throws Throwable {
        View view = (View) chain.getThisObject();
        boolean expanding = ((Boolean) chain.getArg(0)).booleanValue();
        boolean wasExpanded = field.getBoolean(view);
        boolean z = expanding && !wasExpanded;
        boolean closing = !expanding && wasExpanded;
        Object objProceed = chain.proceed();
        if (closing && !field.getBoolean(view)) {
            Object obj = this.panel.get(view);
            Object qsCtrl = obj == null ? null : this.panelQs.get(obj);
            if (qsCtrl != null && this.bar.getInt(qsCtrl) == 0) {
                int beforeClose = ((Integer) method.invoke(view, Reflect.EMPTY_ARGS)).intValue();
                Object scroller = field5.get(view);
                if (beforeClose > 0 || (scroller != null && !((Boolean) method2.invoke(scroller, Reflect.EMPTY_ARGS)).booleanValue())) {
                    resetStackScrollImmediate(view);
                }
            }
            return objProceed;
        }
        if (z && field.getBoolean(view) && !field3.getBoolean(view) && field4.get(view) == null) {
            Object obj = this.panel.get(view);
            Object obj2 = field5.get(view);
            Object qsCtrl = obj == null ? null : this.panelQs.get(obj);
            if (qsCtrl != null && obj2 != null && this.bar.getInt(qsCtrl) == 0 && !this.dozing.getBoolean(qsCtrl)) {
                int iIntValue = ((Integer) method.invoke(view, Reflect.EMPTY_ARGS)).intValue();
                this.openingScrollBefore = iIntValue;
                if (iIntValue > 0 || !((Boolean) method2.invoke(obj2, Reflect.EMPTY_ARGS)).booleanValue()) {
                    resetStackScrollImmediate(view);
                }
                this.openingScrollAfter = ((Integer) method.invoke(view, Reflect.EMPTY_ARGS)).intValue();
            }
        }
        return objProceed;
    }

    String notificationPullReport() {
        String str;
        Boolean bool = this.lastStackAlpha;
        if (bool == null) {
            str = "unknown";
        } else {
            str = bool.booleanValue() ? "stack" : "rows";
        }
        return " portraitNotifAlpha=" + str + (this.openingScrollBefore < 0 ? "" : " openingListScroll(before/after)=" + this.openingScrollBefore + "/" + this.openingScrollAfter);
    }

    void bindRowAnimation(Class<?> cls, Class<?> cls2) throws NoSuchFieldException {
        this.listExtension = Reflect.field(cls, "mExt");
        try {
            Method method = Reflect.method(cls2, "getShouldNsslAlphaAnimation", new Class[0]);
            if (method.getReturnType() != Boolean.TYPE) {
                method = null;
            }
            this.shouldAnimateStackAlpha = method;
        } catch (LinkageError | NoSuchMethodException | SecurityException unused) {
            this.shouldAnimateStackAlpha = null;
        }
    }

    private Boolean systemAnimatesStackAlpha(View view) {
        if (this.shouldAnimateStackAlpha == null) {
            return null;
        }
        try {
            Object obj = this.listExtension.get(view);
            if (this.shouldAnimateStackAlpha.getDeclaringClass().isInstance(obj)) {
                return (Boolean) this.shouldAnimateStackAlpha.invoke(obj, Reflect.EMPTY_ARGS);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    Pane listPane(View view) throws ReflectiveOperationException {
        Object obj = this.panel.get(view);
        Pane pane = obj == null ? Pane.STOCK : pane(this.panelQs.get(obj), view);
        if (pane != Pane.PORTRAIT || view.getResources().getConfiguration().orientation != 1) {
            return pane;
        }
        this.lastStackAlpha = systemAnimatesStackAlpha(view);
        return Boolean.FALSE.equals(this.lastStackAlpha) ? Pane.PORTRAIT : Pane.STOCK;
    }

    static float revealEdge(float f, int i, float f2) {
        return (!Float.isFinite(f2) || i <= 0 || f2 >= 1.0f) ? f : Math.min(f, Math.max(f, i) * Math.max(0.0f, f2));
    }

    static float splitContentAlpha(float f) {
        if (Float.isFinite(f)) {
            return Math.max(0.0f, Math.min(1.0f, (f - 0.39f) / 0.27000004f));
        }
        return 0.0f;
    }

    static XposedInterface.Hooker appearEndHook(Class<?> cls) throws ReflectiveOperationException {
        final Field field = Reflect.field(cls, "mEmptyShadeView");
        final Field field2 = Reflect.field(cls, "mShelf");
        final Method method = Reflect.method(cls, "getMinExpansionHeight", new Class[0]);
        if (method.getReturnType() != Integer.TYPE) {
            throw new NoSuchMethodException(method.toString());
        }
        return new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return ShadePullMotion.lambda$appearEndHook$3(field2, field, method, chain);
            }
        };
    }

    static /* synthetic */ Object lambda$appearEndHook$3(Field field, Field field2, Method method, XposedInterface.Chain chain) throws Throwable {
        Object thisObject = chain.getThisObject();
        if (field.get(thisObject) == null) {
            return Float.valueOf(0.0f);
        }
        return field2.get(thisObject) == null ? Float.valueOf(((Integer) method.invoke(thisObject, Reflect.EMPTY_ARGS)).floatValue()) : chain.proceed();
    }

    private void installRows(Class<?> cls) throws ReflectiveOperationException {
        Class<?> clsType = this.runtime.type("com.oplus.systemui.panelanimation.notification.OplusNotificationRowShowAnimationExImpl");
        Class<?> clsType2 = this.runtime.type("com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl");
        bindRowAnimation(cls, clsType2);
        final Field field = Reflect.field(clsType2, "appearAnimationManager");
        final Method method = field.getType().getMethod("isAnimationRunning", View.class);
        final Method method2 = field.getType().getMethod("cancelViewAnimation", View.class, String.class);
        final Field field2 = Reflect.field(cls, "mController");
        final Method method3 = Reflect.method(field2.getType(), "updateAlpha$2", new Class[0]);
        final Method declaredMethod = clsType2.getDeclaredMethod("getView", new Class[0]);
        Method declaredMethod2 = cls.getDeclaredMethod("updateChildren$1", new Class[0]);
        Method declaredMethod3 = clsType.getDeclaredMethod("getNotificationAlpha", Float.TYPE, Float.TYPE);
        Method declaredMethod4 = this.runtime.type("com.oplus.systemui.panelanimation.LevelPositionAlgorithmImpl").getDeclaredMethod("isInPanelAnimation", new Class[0]);
        this.runtime.module.hook(declaredMethod2).setId("native-panels:classic-stack-rows").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installRows$4(field2, field, method, method2, method3, chain);
            }
        });
        this.runtime.module.hook(declaredMethod4).setId("native-panels:classic-row-positions").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installRows$5(chain);
            }
        });
        this.runtime.module.hook(declaredMethod3).setId("native-panels:classic-row-alpha").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installRows$6(chain);
            }
        });
        Method[] methodArr = {clsType2.getDeclaredMethod("ensureNsslHiddenWhenElementNotShowing", new Class[0]), clsType2.getDeclaredMethod("access$updateViewScale", clsType2)};
        for (int i = 0; i < 2; i++) {
            Method method4 = methodArr[i];
            final boolean zIsStatic = Modifier.isStatic(method4.getModifiers());
            final boolean isEnsureHidden = "ensureNsslHiddenWhenElementNotShowing".equals(method4.getName());
            this.runtime.module.hook(method4).setId("native-panels:classic-stack-" + method4.getName()).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$installRows$7(declaredMethod, zIsStatic, isEnsureHidden, chain);
                }
            });
        }
        Class<?> clsType3 = this.runtime.type(clsType2.getName() + "$elementShowStateChangeListener$1");
        this.runtime.module.deoptimize(clsType3.getDeclaredMethod("onElementShowingChanged", new Class[0]));
        this.runtime.module.deoptimize(clsType3.getDeclaredMethod("onShadeShowingChanged", Integer.TYPE, Boolean.TYPE));
        this.runtime.module.deoptimize(clsType.getDeclaredMethod("onResetViewStates", this.runtime.type("com.android.systemui.statusbar.notification.stack.AmbientState"), ViewGroup.class));
        this.rowsReady = true;
    }

    public /* synthetic */ Object lambda$installRows$4(Field field, Field field2, Method method, Method method2, Method method3, XposedInterface.Chain chain) throws Throwable {
        if (!this.rowsReady) {
            return chain.proceed();
        }
        View view = (View) chain.getThisObject();
        Pane paneListPane = listPane(view);
        if (paneListPane == Pane.STOCK) {
            if (this.normalizedView == view) {
                this.normalizedView = null;
            }
            return chain.proceed();
        }
        Pane pane = this.rowPass;
        this.rowPass = paneListPane;
        try {
            if (this.normalizedView != view && field.get(view) != null) {
                Object ext = this.listExtension.get(view);
                if (ext != null) {
                    Object obj = field2.get(ext);
                    if (obj != null) {
                        try {
                            if (((Boolean) method.invoke(obj, view)).booleanValue()) {
                                method2.invoke(obj, view, "Combined shade pull");
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                if (view.getScaleX() != 1.0f) {
                    view.setScaleX(1.0f);
                }
                if (view.getScaleY() != 1.0f) {
                    view.setScaleY(1.0f);
                }
                method3.invoke(field.get(view), Reflect.EMPTY_ARGS);
                this.normalizedView = view;
            }
            return chain.proceed();
        } finally {
            this.rowPass = pane;
        }
    }

    public /* synthetic */ Object lambda$installRows$5(XposedInterface.Chain chain) throws Throwable {
        if (this.rowPass != Pane.STOCK) {
            return false;
        }
        return chain.proceed();
    }

    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane;

        static {
            int[] iArr = new int[Pane.values().length];
            $SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane = iArr;
            try {
                iArr[Pane.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane[Pane.SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public /* synthetic */ Object lambda$installRows$6(XposedInterface.Chain chain) throws Throwable {
        int i = AnonymousClass1.$SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane[this.rowPass.ordinal()];
        if (i == 1) {
            return chain.getArg(0);
        }
        if (i == 2) {
            return Float.valueOf(splitContentAlpha(((Float) chain.getArg(1)).floatValue()));
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$installRows$7(Method method, boolean z, boolean isEnsureHidden, XposedInterface.Chain chain) throws Throwable {
        if (!this.rowsReady) {
            return chain.proceed();
        }
        View view = (View) method.invoke(z ? chain.getArg(0) : chain.getThisObject(), Reflect.EMPTY_ARGS);
        Pane pane = view == null ? Pane.STOCK : listPane(view);
        if (view == null || pane == Pane.STOCK) {
            return chain.proceed();
        }
        // In portrait combined QS, let OEM hide NSSL cleanly once full QS / editor covers notifications;
        // keep split-pane bypass intact.
        if (isEnsureHidden && pane == Pane.PORTRAIT && AospPanelsBridge.isFullQsOrEditorCoveringNotifications()) {
            return chain.proceed();
        }
        return null;
    }
}
