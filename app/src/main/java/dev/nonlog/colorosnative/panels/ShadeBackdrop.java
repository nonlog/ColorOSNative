package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public final class ShadeBackdrop implements View.OnAttachStateChangeListener {
    private static volatile ShadeBackdrop activeInstance;
    private float lastTintExpansion;
    private Field affectsAlpha;
    private View behind;
    private Field behindAlpha;
    private Field behindTint;
    private Field blank;
    private Method blurRequest;
    private Method blurSupported;
    private Field bouncerTransition;
    private Method clearBlur;
    private Method color;
    private final WeakHashMap<View, WeakReference<Object>> controllers = new WeakHashMap<>();
    private Object depth;
    private Field expansion;
    private float lastVendorAmount;
    private Field layer;
    private Field occluding;
    private Method onBlurApplied;
    private int paintedColor;
    private int paletteUiMode = -1;
    private int paletteMonetSeed = 0;
    private long lastMonetCheckMs = 0L;
    private int paletteDensityDpi = -1;
    private boolean paletteHasBlur;
    private int panelColor;
    private boolean ready;
    private boolean releasing;
    private Field repository;
    private Field root;
    private final PanelRuntime runtime;
    private Method scaleRequest;
    private Method schedule;
    private Object scrim;
    private Method setAmount;
    private Method setScaleAmount;
    private Method setValue;
    private Field state;
    private Field transparent;
    private Field unlocking;
    private Method updateSpring;
    private Field vendor;
    private Field vendorAmount;
    private Field viewExt;
    private Object viewExtension;
    private Field windowBlur;
    private Field windowSupported;
    private Field depthExt;
    private Field qsExpansion;
    private float activeExpansion;
    private Method setBlurAndScale;
    private WeakReference<Object> knownScrimRef;
    private WeakReference<Object> releasedScrimRef;
    private WeakReference<Object> releasedDepthRef;
    private WeakReference<Object> releasedViewExtRef;
    private WeakReference<View> releasedBehindViewRef;
    private final WeakHashMap<Object, WeakReference<Object>> extControllers = new WeakHashMap<>();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    ShadeBackdrop(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
    }

    void install() throws ReflectiveOperationException {
        Class<?> clsType = this.runtime.type("com.android.systemui.statusbar.NotificationShadeDepthController");
        Class<?> clsType2 = this.runtime.type("com.oplus.systemui.statusbar.NotificationShadeDepthControllerExImp");
        Class<?> clsType3 = this.runtime.type("com.android.systemui.statusbar.phone.ScrimController");
        Class<?> clsType4 = this.runtime.type("com.oplus.systemui.statusbar.phone.ScrimControllerExImp");
        Class<?> clsType5 = this.runtime.type("com.android.systemui.scrim.ScrimView");
        Class<?> clsType6 = this.runtime.type("com.oplus.systemui.scrim.ScrimViewExImp");
        this.root = Reflect.field(clsType, "root");
        Field field = Reflect.field(clsType, "windowRootViewBlurInteractor");
        this.windowBlur = field;
        Class<?> type = field.getType();
        this.windowSupported = Reflect.field(type, "isBlurredWallpaperOnShadeSupported");
        this.repository = Reflect.field(type, "repository");
        this.clearBlur = Reflect.method(type, "requestBlurForShade", Float.TYPE, Integer.TYPE);
        this.blurRequest = Reflect.method(this.repository.getType(), "getBlurRequestedByShade", new Class[0]);
        this.scaleRequest = Reflect.method(this.repository.getType(), "getScaleRequestedByShade", new Class[0]);
        this.setValue = Reflect.method(this.blurRequest.getReturnType(), "setValue", Object.class);
        final Field field2 = Reflect.optionalField(clsType2, "controller");
        this.depthExt = Reflect.optionalField(clsType, "ext");
        this.qsExpansion = Reflect.optionalField(clsType3, "mQsExpansion");
        this.state = Reflect.field(clsType3, "mState");
        this.layer = Reflect.field(clsType3, "mScrimBehind");
        this.vendor = Reflect.field(clsType3, "mExt");
        this.viewExt = Reflect.field(clsType5, "mExt");
        this.expansion = Reflect.field(clsType3, "mPanelExpansionFraction");
        this.transparent = Reflect.field(clsType3, "mTransparentScrimBackground");
        this.blank = Reflect.field(clsType3, "mBlankScreen");
        this.affectsAlpha = Reflect.field(clsType3, "mExpansionAffectsAlpha");
        this.occluding = Reflect.field(clsType3, "mOccludeAnimationPlaying");
        this.unlocking = Reflect.field(clsType3, "mAnimatingPanelExpansionOnUnlock");
        this.bouncerTransition = Reflect.field(clsType3, "mIsBouncerToGoneTransitionRunning");
        this.behindTint = Reflect.field(clsType3, "mBehindTint");
        this.behindAlpha = Reflect.field(clsType3, "mBehindAlpha");
        this.vendorAmount = Reflect.field(clsType6, "blurAmount");
        this.color = Reflect.method(this.runtime.type("com.android.systemui.shade.ui.ShadeColors"), "shadePanel", Context.class, Boolean.TYPE, Boolean.TYPE);
        this.blurSupported = Reflect.method(clsType3, "isBlurCurrentlySupported", new Class[0]);
        this.setAmount = Reflect.method(clsType6, "setBlurAmount", Float.TYPE, String.class);
        this.setBlurAndScale = Reflect.optionalMethod(clsType6, "setBlurAndScaleAmount", Float.TYPE, String.class);
        this.setScaleAmount = Reflect.optionalMethod(clsType6, "setScaleAmount", Float.TYPE, String.class);
        this.schedule = Reflect.method(clsType, "scheduleUpdate", new Class[0]);
        this.updateSpring = Reflect.method(clsType, "updateShadeAnimationBlur", Integer.TYPE, Float.TYPE, Float.TYPE, Boolean.TYPE);
        this.onBlurApplied = Reflect.method(clsType, "access$onBlurApplied", clsType, Integer.TYPE, Float.TYPE);
        Method method = Reflect.method(clsType3, "applyState$1", new Class[0]);
        Method method2 = Reflect.method(clsType4, "setExtraScrimState", new Class[0]);
        Method method3 = Reflect.method(clsType2, "isOplusLogic", new Class[0]);
        Method method4 = Reflect.method(clsType5, "onDraw", Canvas.class);
        Method method5 = Reflect.method(clsType, "setRoot", View.class);
        Method method6 = Reflect.method(clsType3, "applyAndDispatchState", new Class[0]);
        this.runtime.module.hook(method5).setId("native-panels:shade-depth-window").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return onHookInstall0(chain);
            }
        });
        this.runtime.module.hook(method3).setId("native-panels:shade-native-depth").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return onHookInstall1(field2, chain);
            }
        });
        this.runtime.module.hook(method).setId("native-panels:shade-backdrop-state").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return onHookInstall2(chain);
            }
        });
        this.runtime.module.hook(method2).setId("native-panels:shade-backdrop-alpha").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return onHookInstall3(chain);
            }
        });
        this.runtime.module.hook(this.setAmount).setId("native-panels:shade-single-blur").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return onHookBlurOrScale(chain, true);
            }
        });
        if (this.setBlurAndScale != null) {
            this.runtime.module.hook(this.setBlurAndScale).setId("native-panels:shade-single-blur-scale").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return onHookBlurOrScale(chain, true);
                }
            });
        }
        if (this.setScaleAmount != null) {
            this.runtime.module.hook(this.setScaleAmount).setId("native-panels:shade-single-scale").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return onHookBlurOrScale(chain, false);
                }
            });
        }
        this.runtime.module.hook(method4).setId("native-panels:shade-material-tint").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return onHookInstall5(chain);
            }
        });
        Method zoomAsScaleMethod = Reflect.optionalMethod(clsType, "zoomOutAsScale", Float.TYPE);
        if (zoomAsScaleMethod != null) {
            this.runtime.module.hook(zoomAsScaleMethod).setId("native-panels:shade-no-window-zoom").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    if (AospPanelsBridge.isCombinedQsEnabled()) {
                        return Float.valueOf(1.0f);
                    }
                    return chain.proceed();
                }
            });
        }
        Method onZoomOutChangedMethod = Reflect.optionalMethod(clsType, "onZoomOutChanged", Float.TYPE);
        final Object[] argZeroF = new Object[]{Float.valueOf(0.0f)};
        final Object[] argOneF = new Object[]{Float.valueOf(1.0f)};
        if (onZoomOutChangedMethod != null) {
            this.runtime.module.hook(onZoomOutChangedMethod).setId("native-panels:shade-no-keyguard-zoom").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    if (AospPanelsBridge.isCombinedQsEnabled() && ((Float) chain.getArg(0)).floatValue() != 0.0f) {
                        return chain.proceed(argZeroF);
                    }
                    return chain.proceed();
                }
            });
        }
        Method oplusScheduleMethod = Reflect.optionalMethod(clsType2, "scheduleUpdate", android.view.Choreographer.class);
        if (oplusScheduleMethod != null) {
            this.runtime.module.hook(oplusScheduleMethod).setId("native-panels:shade-no-oplus-schedule-zoom").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    if (AospPanelsBridge.isCombinedQsEnabled()) {
                        return null;
                    }
                    return chain.proceed();
                }
            });
        }
        Method oplusUpdateZoomMethod = Reflect.optionalMethod(clsType2, "access$updateWallpaperZoom", clsType2);
        if (oplusUpdateZoomMethod != null) {
            this.runtime.module.hook(oplusUpdateZoomMethod).setId("native-panels:shade-no-oplus-icon-zoom").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    if (AospPanelsBridge.isCombinedQsEnabled()) {
                        return null;
                    }
                    return chain.proceed();
                }
            });
        }
        if (this.clearBlur != null) {
            this.runtime.module.hook(this.clearBlur).setId("native-panels:shade-no-interactor-scale").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    if (AospPanelsBridge.isCombinedQsEnabled()) {
                        float scale = ((Float) chain.getArg(0)).floatValue();
                        int blurRadius = ((Integer) chain.getArg(1)).intValue();
                        boolean clampZeroBlur = blurRadius != 0 && ShadeBackdrop.this.lastTintExpansion <= 0.0f && !isBouncerStateActive();
                        if (scale != 1.0f || clampZeroBlur) {
                            return chain.proceed(new Object[]{Float.valueOf(1.0f), Integer.valueOf(clampZeroBlur ? 0 : blurRadius)});
                        }
                    }
                    return chain.proceed();
                }
            });
        }
        try {
            Class<?> mirrorHelperCls = this.runtime.type("com.oplusos.systemui.common.util.NotifiAndQsPlatformBlurExKt");
            Class<?> viewBlurProxyCls = this.runtime.type("com.oplusos.systemui.common.blurability.ViewBlurProxy");
            Method applyMirrorScaleMethod = Reflect.optionalMethod(mirrorHelperCls, "applyPanelMirrorScale", Boolean.TYPE, Float.TYPE, viewBlurProxyCls);
            if (applyMirrorScaleMethod != null) {
                this.runtime.module.hook(applyMirrorScaleMethod).setId("native-panels:shade-no-panel-mirror-scale").intercept(new XposedInterface.Hooker() {
                    public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                        if (AospPanelsBridge.isCombinedQsEnabled() && !isBouncerStateActive()) {
                            return chain.proceed(new Object[]{Boolean.FALSE, Float.valueOf(0.0f), chain.getArg(2)});
                        }
                        return chain.proceed();
                    }
                });
            }
        } catch (Throwable ignored) {
        }
        try {
            Class<?> qsResPoolCls = this.runtime.type("com.oplus.systemui.qs.base.res.BaseQSResPool");
            Method updateMirrorValMethod = Reflect.optionalMethod(qsResPoolCls, "updateMirrorScaleValue", Float.TYPE);
            if (updateMirrorValMethod != null) {
                this.runtime.module.hook(updateMirrorValMethod).setId("native-panels:shade-no-qsres-mirror-scale").intercept(new XposedInterface.Hooker() {
                    public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                        if (AospPanelsBridge.isCombinedQsEnabled() && !isBouncerStateActive() && ((Float) chain.getArg(0)).floatValue() != 1.0f) {
                            return chain.proceed(argOneF);
                        }
                        return chain.proceed();
                    }
                });
            }
        } catch (Throwable ignored) {
        }
        // CRITICAL: Never pass an already-hooked Method to module.deoptimize() (corrupts LSPlant hook trampoline).
        // Only deoptimize unhooked callers so their inner calls to setBlurAmount / setBlurAndScaleAmount dispatch cleanly.
        Method[] methodArr = {
            this.schedule,
            this.updateSpring,
            this.onBlurApplied,
            method6
        };
        for (int i = 0; i < methodArr.length; i++) {
            this.runtime.module.deoptimize(methodArr[i]);
        }
        this.ready = true;
        AospPanelsBridge.setShadeBackdropRefreshListener(new Runnable() {
            @Override
            public void run() {
                refreshForLockscreenTransition();
            }
        });
    }

    void refreshForLockscreenTransition() {
        if (!this.ready || this.releasing) {
            return;
        }
        Object target = this.scrim;
        if (target == null && this.knownScrimRef != null) {
            target = this.knownScrimRef.get();
        }
        if (target == null && this.releasedScrimRef != null) {
            target = this.releasedScrimRef.get();
        }
        if (target != null) {
            try {
                update(target);
            } catch (Throwable ignored) {
            }
        }
    }

    private boolean isUnlockedCollapsedTail(Object extTarget, Object depthTarget) {
        if (this.behind != null || this.releasing) {
            return false;
        }
        try {
            Object scrimObj = this.releasedScrimRef != null ? this.releasedScrimRef.get() : null;
            if (scrimObj == null) {
                return false;
            }
            if (extTarget != null && (this.releasedViewExtRef == null || this.releasedViewExtRef.get() != extTarget)) {
                return false;
            }
            if (depthTarget != null && (this.releasedDepthRef == null || this.releasedDepthRef.get() != depthTarget)) {
                return false;
            }
            String stateName = ((Enum<?>) this.state.get(scrimObj)).name();
            if (!"UNLOCKED".equals(stateName)) {
                return false;
            }
            if (this.bouncerTransition.getBoolean(scrimObj)
                    || this.occluding.getBoolean(scrimObj)
                    || this.unlocking.getBoolean(scrimObj)) {
                return false;
            }
            float panelExp = this.expansion.getFloat(scrimObj);
            float qsExp = this.qsExpansion != null ? this.qsExpansion.getFloat(scrimObj) : 0.0f;
            return panelExp <= 0.002f && qsExp <= 0.002f;
        } catch (Throwable ignored) {
            return false;
        }
    }

    Object onHookInstall0(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        remember(chain.getThisObject(), (View) chain.getArg(0));
        return objProceed;
    }

    Object onHookInstall1(Field field, XposedInterface.Chain chain) throws Throwable {
        Object extThis = chain.getThisObject();
        Object obj = field != null ? field.get(extThis) : null;
        if (obj == null && extThis != null) {
            WeakReference<Object> ref = this.extControllers.get(extThis);
            obj = ref != null ? ref.get() : this.depth;
        }
        if (obj != null && obj != this.depth) {
            remember(obj, (View) this.root.get(obj));
        }
        if (obj != null && (obj == this.depth || isUnlockedCollapsedTail(null, obj))) {
            return false;
        }
        return chain.proceed();
    }

    Object onHookInstall2(XposedInterface.Chain chain) throws Throwable {
        Object thisObject = chain.getThisObject();
        if (thisObject != null && (this.knownScrimRef == null || this.knownScrimRef.get() != thisObject)) {
            this.knownScrimRef = new WeakReference<>(thisObject);
        }
        Object objProceed = chain.proceed();
        if (this.ready && !this.releasing) {
            update(thisObject);
        }
        return objProceed;
    }

    Object onHookInstall3(XposedInterface.Chain chain) throws Throwable {
        Object extSelf = chain.getThisObject();
        if (this.scrim == null && (isUnlockedCollapsedTail(null, null) || (AospPanelsBridge.isCombinedQsEnabled() && !isBouncerStateActive()))) {
            Object releasedScrim = this.releasedScrimRef != null ? this.releasedScrimRef.get() : null;
            if (releasedScrim != null && this.vendor.get(releasedScrim) == extSelf) {
                this.behindAlpha.setFloat(releasedScrim, 0.0f);
                return null;
            }
        }
        Object objProceed = chain.proceed();
        Object obj = this.scrim;
        if (obj != null && this.vendor.get(obj) == extSelf) {
            applyTint();
        }
        return objProceed;
    }

    private boolean isBouncerStateActive() {
        try {
            Object scrimObj = this.scrim;
            if (scrimObj == null && this.releasedScrimRef != null) {
                scrimObj = this.releasedScrimRef.get();
            }
            if (scrimObj == null) {
                return false;
            }
            String stateName = ((Enum<?>) this.state.get(scrimObj)).name();
            if ("BOUNCER".equals(stateName) || "BOUNCER_SCRIMMED".equals(stateName)) {
                return true;
            }
            return this.bouncerTransition != null && this.bouncerTransition.getBoolean(scrimObj);
        } catch (Throwable ignored) {
            return false;
        }
    }

    private boolean isPostReleaseCollapseTail(Object extTarget) {
        if (this.behind != null || this.releasing) {
            return false;
        }
        try {
            if (extTarget == null || this.releasedViewExtRef == null || this.releasedViewExtRef.get() != extTarget) {
                return false;
            }
            return !isBouncerStateActive();
        } catch (Throwable ignored) {
            return false;
        }
    }

    Object onHookBlurOrScale(XposedInterface.Chain chain, boolean isBlurCall) throws Throwable {
        Object extThis = chain.getThisObject();
        float reqVal = ((Float) chain.getArg(0)).floatValue();
        if (this.viewExtension == extThis) {
            if (isBlurCall) {
                this.lastVendorAmount = reqVal;
            }
            return null;
        }
        if (reqVal > 0.001f && (isUnlockedCollapsedTail(extThis, null) || (AospPanelsBridge.isCombinedQsEnabled() && isPostReleaseCollapseTail(extThis)))) {
            return null;
        }
        if (AospPanelsBridge.isCombinedQsEnabled() && reqVal > 0.001f && !isBouncerStateActive()) {
            if (!isBlurCall) {
                return chain.proceed(new Object[]{Float.valueOf(0.0f), chain.getArg(1)});
            }
            if (this.behind == null) {
                return null;
            }
            if (this.setBlurAndScale != null && chain.getExecutable().equals(this.setBlurAndScale)) {
                if (this.setScaleAmount != null) {
                    this.setScaleAmount.invoke(extThis, Float.valueOf(0.0f), chain.getArg(1));
                }
                this.setAmount.invoke(extThis, Float.valueOf(reqVal), chain.getArg(1));
                return null;
            }
        }
        return chain.proceed();
    }

    Object onHookInstall5(XposedInterface.Chain chain) throws Throwable {
        View view = this.behind;
        if (view != chain.getThisObject()) {
            if (view == null && AospPanelsBridge.isCombinedQsEnabled() && !isBouncerStateActive()) {
                View releasedBehind = this.releasedBehindViewRef != null ? this.releasedBehindViewRef.get() : null;
                if (releasedBehind != null && releasedBehind == chain.getThisObject()) {
                    return null;
                }
            }
            return chain.proceed();
        }
        AospPanelsBridge.drawShadeBackdrop(view, (Canvas) chain.getArg(0), this.paintedColor, this.paletteHasBlur);
        return null;
    }

    private void remember(Object obj, View view) {
        if (view != null) {
            View rootView = view.getRootView();
            WeakReference<Object> weakReference = this.controllers.get(rootView);
            if (weakReference != null && weakReference.get() == obj) {
                return;
            }
            this.controllers.put(rootView, new WeakReference<>(obj));
        }
        if (obj != null && this.depthExt != null) {
            try {
                Object extVal = this.depthExt.get(obj);
                if (extVal != null) {
                    String extName = extVal.getClass().getName();
                    if ("dagger.Lazy".equals(extName) || extName.contains("Lazy")) {
                        try {
                            Method mGet = extVal.getClass().getMethod("get");
                            if (mGet.getParameterCount() == 0) {
                                extVal = mGet.invoke(extVal, Reflect.EMPTY_ARGS);
                            }
                        } catch (NoSuchMethodException ignored) {}
                    }
                    if (extVal != null) {
                        this.extControllers.put(extVal, new WeakReference<>(obj));
                    }
                }
            } catch (Throwable ignored) {}
        }
    }

    private void update(Object obj) throws ReflectiveOperationException {
        activeInstance = this;
        if (!AospPanelsBridge.isInteractiveNow() && !isBouncerStateActive()) {
            this.activeExpansion = 0.0f;
            this.lastTintExpansion = 0.0f;
            if (obj == this.scrim) {
                release();
            }
            return;
        }
        View view = (View) this.layer.get(obj);
        WeakReference<Object> weakReference = view == null ? null : this.controllers.get(view.getRootView());
        Object obj2 = weakReference == null ? null : weakReference.get();
        View view2 = obj2 == null ? null : (View) this.root.get(obj2);
        ShadeDecor shadeDecorHapticOwner = this.runtime.combinedQs.layout.hapticOwner();
        String stateName = ((Enum<?>) this.state.get(obj)).name();
        float panelExp = this.expansion.getFloat(obj);
        float qsExp = this.qsExpansion != null ? this.qsExpansion.getFloat(obj) : 0.0f;
        float lsCenterFrac = AospPanelsBridge.currentLockscreenCenterFraction();
        boolean lsCenterActive = AospPanelsBridge.isLockscreenCenterTransitionActive();
        boolean lsCenterClosing = AospPanelsBridge.isLockscreenCenterClosing();
        boolean stateAllowed = ("UNLOCKED".equals(stateName) && this.affectsAlpha.getBoolean(obj))
                || ("SHADE_LOCKED".equals(stateName) && (!lsCenterClosing || lsCenterFrac > 0.004f || qsExp > 0.02f))
                || ("KEYGUARD".equals(stateName) && (qsExp > 0.02f || (lsCenterActive && lsCenterFrac > 0.004f)));
        float prevExp = this.activeExpansion;
        if ("KEYGUARD".equals(stateName)) {
            this.activeExpansion = lsCenterActive ? 1.0f : qsExp;
        } else if ("SHADE_LOCKED".equals(stateName)) {
            this.activeExpansion = lsCenterClosing ? qsExp : Math.max(panelExp, qsExp);
        } else {
            this.activeExpansion = panelExp;
        }
        float tintExp = this.activeExpansion;
        if ("UNLOCKED".equals(stateName)) {
            if (AospPanelsBridge.isSplitShadeActive()) {
                tintExp = ShadePullMotion.splitContentAlpha(this.activeExpansion);
            } else {
                tintExp = Math.max(0.0f, Math.min(1.0f, (this.activeExpansion - 0.28f) / 0.38f));
            }
        } else if ("KEYGUARD".equals(stateName) && lsCenterActive && qsExp < 0.02f) {
            tintExp = Math.max(0.0f, Math.min(1.0f, lsCenterFrac));
        } else if ("KEYGUARD".equals(stateName) && qsExp >= 0.02f) {
            tintExp = Math.max(0.0f, Math.min(1.0f, (this.activeExpansion - 0.28f) / 0.38f));
        } else if ("SHADE_LOCKED".equals(stateName) && lsCenterClosing && qsExp < 0.02f) {
            tintExp = lsCenterFrac;
        }
        if ("UNLOCKED".equals(stateName) && (this.activeExpansion <= 0.002f || tintExp <= 0.0f)) {
            if (prevExp > 0.002f) {
                if (this.releasedScrimRef == null || this.releasedScrimRef.get() != obj) {
                    this.releasedScrimRef = new WeakReference<>(obj);
                }
                if (view != null && (this.releasedBehindViewRef == null || this.releasedBehindViewRef.get() != view)) {
                    this.releasedBehindViewRef = new WeakReference<>(view);
                }
                if (obj2 != null && (this.releasedDepthRef == null || this.releasedDepthRef.get() != obj2)) {
                    this.releasedDepthRef = new WeakReference<>(obj2);
                }
                if (this.viewExtension != null && (this.releasedViewExtRef == null || this.releasedViewExtRef.get() != this.viewExtension)) {
                    this.releasedViewExtRef = new WeakReference<>(this.viewExtension);
                }
            }
            this.lastTintExpansion = 0.0f;
            if (obj == this.scrim) {
                release();
            }
            return;
        }
        if (view2 == null || shadeDecorHapticOwner == null || shadeDecorHapticOwner.preview.visible() || !view.isAttachedToWindow() || shadeDecorHapticOwner.frame.getRootView() != view.getRootView() || view2.getRootView() != view.getRootView() || !stateAllowed || this.transparent.getBoolean(obj) || this.blank.getBoolean(obj) || this.occluding.getBoolean(obj) || this.unlocking.getBoolean(obj) || this.bouncerTransition.getBoolean(obj) || !AospPanelsBridge.ensureWindowBlurSupported(this.windowSupported, this.windowBlur.get(obj2))) {
            if (obj == this.scrim) {
                release();
                return;
            }
            return;
        }
        if (view != this.behind || obj2 != this.depth) {
            release();
            Object obj3 = this.viewExt.get(view);
            if (!this.setAmount.getDeclaringClass().isInstance(obj3)) {
                return;
            }
            float f = this.vendorAmount.getFloat(obj3);
            this.setAmount.invoke(obj3, Float.valueOf(0.0f), "Android shade background");
            this.behind = view;
            this.viewExtension = obj3;
            this.lastVendorAmount = f;
            this.scrim = obj;
            this.depth = obj2;
            view.addOnAttachStateChangeListener(this);
            this.lastTintExpansion = tintExp;
            this.updateSpring.invoke(this.depth, 0, Float.valueOf(tintExp), Float.valueOf(0.0f), false);
            this.schedule.invoke(this.depth, Reflect.EMPTY_ARGS);
        } else if ((lsCenterActive || lsCenterClosing) && Math.abs(this.activeExpansion - prevExp) > 0.002f) {
            this.lastTintExpansion = tintExp;
            this.updateSpring.invoke(this.depth, 0, Float.valueOf(tintExp), Float.valueOf(0.0f), false);
            this.schedule.invoke(this.depth, Reflect.EMPTY_ARGS);
        }
        boolean zBooleanValue = ((Boolean) this.blurSupported.invoke(this.scrim, Reflect.EMPTY_ARGS)).booleanValue();
        Configuration configuration = this.behind.getResources().getConfiguration();
        long nowMs = android.os.SystemClock.uptimeMillis();
        boolean seedCheckDue = nowMs - this.lastMonetCheckMs >= 1500L;
        int liveSeed = seedCheckDue ? this.behind.getContext().getColor(android.R.color.system_accent1_500) : this.paletteMonetSeed;
        if (seedCheckDue) {
            this.lastMonetCheckMs = nowMs;
        }
        if (this.paletteHasBlur != zBooleanValue || configuration.uiMode != this.paletteUiMode || configuration.densityDpi != this.paletteDensityDpi || liveSeed != this.paletteMonetSeed) {
            this.panelColor = AospPanelsBridge.resolveShadeBackdropColor(this.behind.getContext(), zBooleanValue);
            this.paletteUiMode = configuration.uiMode;
            this.paletteDensityDpi = configuration.densityDpi;
            this.paletteHasBlur = zBooleanValue;
            this.paletteMonetSeed = liveSeed;
        }
        this.lastTintExpansion = tintExp;
        applyTint(tintExp);
    }

    public static void releaseActiveForScreenOff() {
        ShadeBackdrop inst = activeInstance;
        if (inst != null) {
            inst.activeExpansion = 0.0f;
            inst.lastTintExpansion = 0.0f;
            inst.release();
        }
    }

    private void applyTint() throws ReflectiveOperationException {
        applyTint(this.lastTintExpansion);
    }

    private void applyTint(float tintExpansion) throws ReflectiveOperationException {
        int iTintAtExpansion = tintAtExpansion(this.panelColor, tintExpansion);
        int alphaByte = iTintAtExpansion >>> 24;
        this.behindTint.setInt(this.scrim, this.panelColor);
        this.behindAlpha.setFloat(this.scrim, alphaByte / 255.0f);
        if (alphaByte == 0 && this.behind != null) {
            AospPanelsBridge.releaseShadeBackdropBlur(this.behind);
        }
        if (iTintAtExpansion != this.paintedColor) {
            this.paintedColor = iTintAtExpansion;
            this.behind.invalidate();
        }
    }

    static int tintAtExpansion(int i, float f) {
        return (i & 16777215) | (Math.round((i >>> 24) * (Float.isFinite(f) ? Math.max(0.0f, Math.min(1.0f, f)) : 0.0f)) << 24);
    }

    void release() {
        View view = this.behind;
        if (view == null || this.releasing) {
            return;
        }
        this.releasing = true;
        Object obj = this.viewExtension;
        Object scrimRef = this.scrim;
        Object depthRef = this.depth;
        float restoreAmount = 0.0f;
        try {
            if (scrimRef != null) {
                String stName = ((Enum<?>) this.state.get(scrimRef)).name();
                if ("BOUNCER".equals(stName) || "BOUNCER_SCRIMMED".equals(stName)) {
                    restoreAmount = this.lastVendorAmount;
                } else {
                    if (this.releasedScrimRef == null || this.releasedScrimRef.get() != scrimRef) {
                        this.releasedScrimRef = new WeakReference<>(scrimRef);
                    }
                    if (this.releasedBehindViewRef == null || this.releasedBehindViewRef.get() != view) {
                        this.releasedBehindViewRef = new WeakReference<>(view);
                    }
                    if (depthRef == null) {
                        this.releasedDepthRef = null;
                    } else if (this.releasedDepthRef == null || this.releasedDepthRef.get() != depthRef) {
                        this.releasedDepthRef = new WeakReference<>(depthRef);
                    }
                    if (obj == null) {
                        this.releasedViewExtRef = null;
                    } else if (this.releasedViewExtRef == null || this.releasedViewExtRef.get() != obj) {
                        this.releasedViewExtRef = new WeakReference<>(obj);
                    }
                }
            }
        } catch (Throwable ignored) {}
        try {
            this.updateSpring.invoke(this.depth, 0, Float.valueOf(0.0f), Float.valueOf(0.0f), false);
            Object obj2 = this.windowBlur.get(this.depth);
            if (!((Boolean) this.clearBlur.invoke(obj2, Float.valueOf(1.0f), 0)).booleanValue()) {
                Object obj3 = this.repository.get(obj2);
                this.setValue.invoke(this.blurRequest.invoke(obj3, Reflect.EMPTY_ARGS), Float.valueOf(0.0f));
                this.setValue.invoke(this.scaleRequest.invoke(obj3, Reflect.EMPTY_ARGS), Float.valueOf(1.0f));
            }
            this.onBlurApplied.invoke(null, this.depth, 0, Float.valueOf(0.0f));
        } catch (Exception e2) {
            this.runtime.combinedQs.layout.warn(e2);
        } finally {
            this.behind = null;
            this.depth = null;
            this.scrim = null;
            this.viewExtension = null;
            this.lastVendorAmount = 0.0f;
            this.activeExpansion = 0.0f;
            this.lastTintExpansion = 0.0f;
            this.paletteUiMode = -1;
            this.paletteDensityDpi = -1;
            this.paintedColor = 0;
            view.removeOnAttachStateChangeListener(this);
            try {
                if (restoreAmount <= 0.001f && this.setScaleAmount != null) {
                    this.setScaleAmount.invoke(obj, Float.valueOf(0.0f), "Restore shade background");
                }
                this.setAmount.invoke(obj, Float.valueOf(restoreAmount), "Restore shade background");
            } catch (Exception e4) {
                this.runtime.combinedQs.layout.warn(e4);
            }
            AospPanelsBridge.releaseShadeBackdropBlur(view);
            if (restoreAmount <= 0.001f) {
                AospPanelsBridge.releaseAllTransientRowBlurs();
            }
            view.invalidate();
            this.releasing = false;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        if (view == this.behind) {
            release();
        }
    }
}
