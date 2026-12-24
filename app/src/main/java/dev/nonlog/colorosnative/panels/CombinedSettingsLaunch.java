package dev.nonlog.colorosnative.panels;

import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

final class CombinedSettingsLaunch {
    private boolean enteringCollapse;
    private Object exitController;
    private float exitTranslation;
    private int frames;
    private Method height;
    private float lastHeight;
    private int launches;
    private Object panel;
    private volatile Request pending;
    private int presses;
    private int programmaticCloses;
    private final PanelRuntime r;
    private float startHeight;
    private int startY;
    private Method updateExpansion;
    private long watchUntil;
    private final int[] position = new int[2];
    private final ThreadLocal<Boolean> activityCollapse = new ThreadLocal<>();
    private final ThreadLocal<Request> dispatch = new ThreadLocal<>();
    private WeakReference<View> frame = new WeakReference<>(null);
    private WeakReference<View> hidden = new WeakReference<>(null);
    private float exitScene = Float.NaN;

    static boolean fullyExpanded(float f) {
        return f >= 0.999f && f <= 1.0f;
    }

    private static final class Request {
        private final long expires;
        private final WeakReference<Object> source;
        private final WeakReference<Object> tile;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return this.expires == request.expires && Objects.equals(this.source, request.source) && Objects.equals(this.tile, request.tile);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.source, this.tile, Long.valueOf(this.expires)};
        }

        private Request(WeakReference<Object> source, WeakReference<Object> tile, long expires) {
            this.source = source;
            this.tile = tile;
            this.expires = expires;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public long expires() {
            return this.expires;
        }

        public final int hashCode() {
            return RecordSupport.m(this.expires, this.source, this.tile);
        }

        public WeakReference<Object> source() {
            return this.source;
        }

        public WeakReference<Object> tile() {
            return this.tile;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Request.class, "source;tile;expires");
        }

        boolean fresh() {
            return SystemClock.uptimeMillis() <= this.expires;
        }
    }

    CombinedSettingsLaunch(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    static float closingExpansion(float f, float f2) {
        return (!Float.isFinite(f2) || f2 < 0.0f || f2 > 1.0f || !Float.isFinite(f)) ? f : Math.min(f, f2);
    }

    static float remainingTravel(float f, float f2, int i, int i2) {
        if (!Float.isFinite(f) || !Float.isFinite(f2) || f <= 0.0f || f2 >= f) {
            return 0.0f;
        }
        return Math.min(0.0f, (Math.max(0.0f, f2) - f) - (i2 - i));
    }

    void reset() {
        this.pending = null;
        revealFrame();
        stopWatching();
    }

    private void revealFrame() {
        View view = this.hidden.get();
        if (view != null) {
            this.hidden.clear();
            view.invalidate();
        }
    }

    void interruptForTouch() {
        Object obj = this.exitController;
        reset();
        refreshScene(obj);
    }

    private void refreshScene(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            this.updateExpansion.invoke(obj, Reflect.EMPTY_ARGS);
        } catch (Exception e) {
            this.r.combinedQs.layout.warn(e);
        }
    }

    private void stopWatching() {
        View view = this.frame.get();
        this.frame.clear();
        this.panel = null;
        this.exitController = null;
        this.exitScene = Float.NaN;
        AospPanelsBridge.setFullQsExitActive(false);
        if (view != null) {
            view.invalidate();
        }
    }

    boolean isTracking(View view) {
        return this.panel != null && this.frame.get() == view;
    }

    float sceneDuringExit(float f, float f2) {
        return (Float.isNaN(this.exitScene) || f2 <= 0.0f) ? f : this.exitScene;
    }

    float translationDuringExit(float f) {
        return Float.isNaN(this.exitScene) ? f : this.exitTranslation;
    }

    void panelState(boolean z, boolean z2, boolean z3) {
        if (z2 || z3) {
            revealFrame();
        }
        if (z) {
            if (!z2 || z3) {
                if (!z2 && !z3 && !Float.isNaN(this.exitScene)) {
                    View f = this.frame.get();
                    if (this.hidden.get() != f) {
                        this.hidden = new WeakReference<>(f);
                    }
                }
                this.pending = null;
                stopWatching();
            }
        }
    }

    String report() {
        return "QS launch: longPress=" + this.presses + " immediate=" + this.launches + " expandedDismiss=" + this.programmaticCloses + " movingFrames=" + this.frames;
    }

    private void watch() throws Throwable {
        ShadeDecor shadeDecor = this.r.combinedQs.layout.touchOwner();
        if (shadeDecor == null) {
            return;
        }
        watch(shadeDecor, Reflect.call(this.r.provider("shadeControllerImplProvider"), "getNpvc"));
    }

    private boolean watch(ShadeDecor shadeDecor, Object obj) throws ReflectiveOperationException {
        float fFloatValue = ((Float) this.height.invoke(obj, Reflect.EMPTY_ARGS)).floatValue();
        if (!Float.isFinite(fFloatValue) || fFloatValue <= 0.0f) {
            return false;
        }
        stopWatching();
        shadeDecor.frame.getLocationInWindow(this.position);
        if (this.frame.get() != shadeDecor.frame) {
            this.frame = new WeakReference<>(shadeDecor.frame);
        }
        this.startY = this.position[1];
        this.lastHeight = fFloatValue;
        this.startHeight = fFloatValue;
        this.frames = 0;
        this.panel = obj;
        this.watchUntil = SystemClock.uptimeMillis() + 2500;
        return true;
    }

    void install() throws Exception {
        Class<?> clsType = this.r.type("com.android.systemui.animation.Expandable");
        Class<?> clsType2 = this.r.type("com.android.systemui.qs.panels.ui.viewmodel.TileViewModel");
        final Field field = Reflect.field(clsType2, "tile");
        this.r.module.hook(clsType2.getMethod("settingsClick", clsType)).setId("native-panels:qs-settings-source").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(field, chain);
            }
        });
        this.r.module.hook(clsType2.getMethod("mainClick", clsType)).setId("native-panels:qs-settings-clear").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(chain);
            }
        });
        Method method = this.r.type("com.android.systemui.qs.tileimpl.QSTileImpl").getMethod("handleLongClick", clsType);
        this.r.module.hook(method).setId("native-panels:qs-settings-dispatch").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(chain);
            }
        });
        Class<?> clsType3 = this.r.type("com.oplus.systemui.qs.anim.OplusQSActivityStarter");
        final Field field2 = Reflect.field(clsType3, "activityStarter");
        final Method method2 = this.r.type("com.android.systemui.plugins.ActivityStarter").getMethod("startActivity", Intent.class, Boolean.TYPE);
        final Method method3 = this.r.type("com.android.systemui.plugins.ActivityStarter").getMethod("postStartActivityDismissingKeyguard", Intent.class, Integer.TYPE);
        final Method method4 = this.r.type("com.android.systemui.shade.ShadeController").getMethod("animateCollapseShade", Float.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
        this.r.module.hook(clsType3.getMethod("postStartActivityDismissingKeyguard", clsType, Intent.class, Boolean.TYPE)).setId("native-panels:qs-settings-launch").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$4(field2, method3, method4, method2, chain);
            }
        });
        this.r.module.deoptimize(method);
        this.r.module.deoptimize(this.r.type("com.oplus.systemui.qs.tileex.QSTileExImpl").getMethod("postStartActivityDismissingKeyguard", clsType, Intent.class, Boolean.TYPE));
        Class<?> clsType4 = this.r.type("com.android.systemui.shade.ShadeControllerImpl");
        Method method5 = clsType4.getMethod("collapseShadeForActivityStart", new Class[0]);
        this.r.module.hook(method5).setId("native-panels:qs-settings-activity").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$5(chain);
            }
        });
        this.r.module.hook(clsType4.getMethod("animateCollapseShade", Float.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE)).setId("native-panels:qs-settings-delay").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$6(chain);
            }
        });
        this.r.module.deoptimize(method5);
        this.r.module.deoptimize(this.r.type("com.android.systemui.shade.ShadeController").getMethod("animateCollapseShadeForcedDelayed", new Class[0]));
    }

    public /* synthetic */ Object lambda$install$0(Field field, XposedInterface.Chain chain) throws Throwable {
        if (this.r.combinedQs.layout.active() && !this.r.locked()) {
            if (this.r.combinedQs.layout.sceneFraction() >= 0.80f) {
                AospPanelsBridge.setFullQsExitActive(true);
            }
            AospPanelsBridge.notifyQsDialogActivityLaunch();
            this.presses++;
            this.pending = new Request(new WeakReference(chain.getArg(0)), new WeakReference(field.get(chain.getThisObject())), SystemClock.uptimeMillis() + 2500);
            try {
                watch();
            } catch (Throwable th) {
                this.r.combinedQs.layout.warn(th);
            }
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        if (this.pending != null || this.panel != null) {
            reset();
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$2(XposedInterface.Chain chain) throws Throwable {
        Request request = this.pending;
        if (request == null || !request.fresh() || request.tile.get() != chain.getThisObject()) {
            return chain.proceed();
        }
        this.dispatch.set(request);
        try {
            return chain.proceed();
        } finally {
            this.dispatch.remove();
        }
    }

    public /* synthetic */ Object lambda$install$4(Field field, final Method method, final Method method2, final Method method3, XposedInterface.Chain chain) throws Throwable {
        Request request = this.pending;
        if (request == null || !request.fresh() || chain.getArg(1) == null || this.r.locked()) {
            return chain.proceed();
        }
        if (this.dispatch.get() != request && (chain.getArg(0) == null || chain.getArg(0) != request.source.get())) {
            return chain.proceed();
        }
        this.pending = null;
        final Object obj = field.get(chain.getThisObject());
        final Intent intent = (Intent) chain.getArg(1);
        return this.r.redirect(chain, "combined", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$3(method, obj, intent, method2, method3); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$3(Method method, Object obj, Intent intent, Method method2, Method method3) throws Throwable {
        if (this.r.locked() || !this.r.combinedQs.layout.active()) {
            Reflect.invoke(method, obj, intent, 0);
            return null;
        }
        if (this.r.combinedQs.layout.sceneFraction() >= 0.80f) {
            AospPanelsBridge.setFullQsExitActive(true);
        }
        AospPanelsBridge.notifyQsDialogActivityLaunch();
        Reflect.invoke(method2, this.r.provider("shadeControllerImplProvider"), Float.valueOf(1.0f), 2, true, false);
        Reflect.invoke(method3, obj, intent, false);
        this.launches++;
        return null;
    }

    public /* synthetic */ Object lambda$install$5(XposedInterface.Chain chain) throws Throwable {
        Request request = this.pending;
        if (request == null || !request.fresh() || this.panel == null || this.r.locked()) {
            return chain.proceed();
        }
        Boolean bool = this.activityCollapse.get();
        this.activityCollapse.set(true);
        try {
            return chain.proceed();
        } finally {
            ThreadLocal<Boolean> threadLocal = this.activityCollapse;
            if (bool == null) {
                threadLocal.remove();
            } else {
                threadLocal.set(bool);
            }
        }
    }

    public /* synthetic */ Object lambda$install$6(XposedInterface.Chain chain) throws Throwable {
        if (!Boolean.TRUE.equals(this.activityCollapse.get()) || !Boolean.TRUE.equals(chain.getArg(3))) {
            return chain.proceed();
        }
        this.pending = null;
        this.launches++;
        return chain.proceed(new Object[]{chain.getArg(0), chain.getArg(1), chain.getArg(2), false});
    }

    void installDismiss() throws Exception {
        Class<?> clsType = this.r.type("com.android.systemui.shade.NotificationPanelViewController");
        final Field field = Reflect.field(clsType, "mQsController");
        final Field field2 = Reflect.field(field.getType(), "mQs");
        Method declaredMethod = field.getType().getDeclaredMethod("updateExpansion", new Class[0]);
        this.updateExpansion = declaredMethod;
        declaredMethod.setAccessible(true);
        final Method method = clsType.getMethod("canBeCollapsed$1", new Class[0]);
        final Method method2 = clsType.getMethod("isClosing", new Class[0]);
        this.r.module.hook(clsType.getMethod("collapse", Boolean.TYPE, Float.TYPE, String.class)).setId("native-panels:qs-expanded-dismiss").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installDismiss$7(field, field2, method, method2, chain);
            }
        });
        this.r.module.hook(clsType.getMethod("setClosing", Boolean.TYPE)).setId("native-panels:qs-dismiss-finish").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installDismiss$8(chain);
            }
        });
        this.r.module.deoptimize(clsType.getMethod("collapse", Float.TYPE, Boolean.TYPE, Boolean.TYPE));
        this.r.module.deoptimize(this.r.type("com.android.systemui.shade.ShadeControllerImpl").getMethod("collapseWithDuration", Integer.TYPE));
    }

    public /* synthetic */ Object lambda$installDismiss$7(Field field, Field field2, Method method, Method method2, XposedInterface.Chain chain) throws Throwable {
        if (AospPanelsBridge.shouldBlockShadeCollapseFromQsDialog()) {
            return null;
        }
        ShadeLayout shadeLayout = this.r.combinedQs.layout;
        Object thisObject = chain.getThisObject();
        float fSceneFraction = shadeLayout.sceneFraction();
        if (this.height == null || !fullyExpanded(fSceneFraction) || !Float.isNaN(this.exitScene)) {
            return chain.proceed();
        }
        ShadeDecor shadeDecor = shadeLayout.touchOwner();
        Object obj = field.get(thisObject);
        if (shadeDecor == null || obj == null || !shadeLayout.isSelected(field2.get(obj)) || this.r.locked() || !((Boolean) method.invoke(thisObject, Reflect.EMPTY_ARGS)).booleanValue()) {
            return chain.proceed();
        }
        if (!watch(shadeDecor, thisObject)) {
            return chain.proceed();
        }
        this.exitController = obj;
        this.exitScene = fSceneFraction;
        this.exitTranslation = shadeLayout.contentOffset();
        AospPanelsBridge.setFullQsExitActive(true);
        this.programmaticCloses++;
        this.enteringCollapse = true;
        try {
            Object objProceed = chain.proceed();
            this.enteringCollapse = false;
            if (this.panel == thisObject) {
                Object objInvoke = method2.invoke(thisObject, Reflect.EMPTY_ARGS);
            }
            return objProceed;
        } finally {
            this.enteringCollapse = false;
            if (this.panel == thisObject && !((Boolean) method2.invoke(thisObject, Reflect.EMPTY_ARGS)).booleanValue()) {
                finishOrCancel(thisObject);
            }
        }
    }

    public /* synthetic */ Object lambda$installDismiss$8(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        if (!this.enteringCollapse && this.panel == chain.getThisObject() && !Float.isNaN(this.exitScene) && !((Boolean) chain.getArg(0)).booleanValue()) {
            finishOrCancel(this.panel);
        }
        return objProceed;
    }

    private void finishOrCancel(Object obj) throws ReflectiveOperationException {
        boolean z = ((Float) this.height.invoke(obj, Reflect.EMPTY_ARGS)).floatValue() <= 0.0f;
        Object obj2 = this.exitController;
        if (z) {
            View f = this.frame.get();
            if (this.hidden.get() != f) {
                this.hidden = new WeakReference<>(f);
            }
        }
        stopWatching();
        if (z) {
            return;
        }
        refreshScene(obj2);
    }

    void installMediaDismiss() throws Exception {
        Class<?> clsType = this.r.type("com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl");
        Class<?> clsType2 = this.r.type("com.android.systemui.animation.Expandable");
        Class<?> clsType3 = this.r.type("com.android.systemui.animation.ActivityTransitionAnimator$Controller");
        Method method = clsType.getMethod("startClickIntent", clsType2, PendingIntent.class);
        final ThreadLocal threadLocal = new ThreadLocal();
        this.r.module.hook(method).setId("native-panels:qs-media-click").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installMediaDismiss$9(threadLocal, chain);
            }
        });
        this.r.module.hook(this.r.type("com.android.systemui.statusbar.phone.ActivityStarterImpl").getMethod("postStartActivityDismissingKeyguard", PendingIntent.class, clsType3)).setId("native-panels:qs-media-shade-exit").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedSettingsLaunch.lambda$installMediaDismiss$10(threadLocal, chain);
            }
        });
        this.r.module.deoptimize(method);
        this.r.module.deoptimize(this.r.type("com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0").getDeclaredMethod("invoke", Object.class));
    }

    public /* synthetic */ Object lambda$installMediaDismiss$9(ThreadLocal threadLocal, XposedInterface.Chain chain) throws Throwable {
        PendingIntent pendingIntent = (PendingIntent) chain.getArg(1);
        ShadeLayout shadeLayout = this.r.combinedQs.layout;
        if (pendingIntent == null || !pendingIntent.isActivity() || !fullyExpanded(shadeLayout.sceneFraction()) || !shadeLayout.active() || this.r.locked()) {
            return chain.proceed();
        }
        PendingIntent pendingIntent2 = (PendingIntent) threadLocal.get();
        threadLocal.set(pendingIntent);
        try {
            return chain.proceed();
        } finally {
            if (pendingIntent2 == null) {
                threadLocal.remove();
            } else {
                threadLocal.set(pendingIntent2);
            }
        }
    }

    static /* synthetic */ Object lambda$installMediaDismiss$10(ThreadLocal threadLocal, XposedInterface.Chain chain) throws Throwable {
        PendingIntent pendingIntent = (PendingIntent) threadLocal.get();
        return (pendingIntent == null || pendingIntent != chain.getArg(0) || chain.getArg(1) == null) ? chain.proceed() : chain.proceed(new Object[]{pendingIntent, null});
    }

    void installTravel() throws Exception {
        Class<?> clsType = this.r.type("com.android.systemui.shade.NotificationPanelViewController");
        this.height = clsType.getMethod("getExpandedHeight", new Class[0]);
        this.r.module.hook(Reflect.method(clsType, "setExpandedHeightInternal", Float.TYPE, Boolean.class)).setId("native-panels:qs-settings-height").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installTravel$11(chain);
            }
        });
        this.r.module.hook(this.r.type("com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough").getDeclaredMethod("dispatchDraw", Canvas.class)).setId("native-panels:qs-settings-travel").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installTravel$13(chain);
            }
        });
    }

    public /* synthetic */ Object lambda$installTravel$11(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        if (this.panel == chain.getThisObject()) {
            View view = this.frame.get();
            if (view == null || !view.isAttachedToWindow() || (Float.isNaN(this.exitScene) && SystemClock.uptimeMillis() > this.watchUntil)) {
                stopWatching();
            } else {
                view.invalidate();
                return objProceed;
            }
        }
        return objProceed;
    }

    public /* synthetic */ Object lambda$installTravel$13(XposedInterface.Chain chain) throws Throwable {
        if (chain.getThisObject() == this.hidden.get()) {
            return null;
        }
        final View view = this.frame.get();
        if (this.panel == null || view != chain.getThisObject()) {
            return chain.proceed();
        }
        float fFloatValue = ((Float) this.height.invoke(this.panel, Reflect.EMPTY_ARGS)).floatValue();
        if (!Float.isNaN(this.exitScene) && fFloatValue > this.lastHeight + 1.0f) {
            final Object obj = this.exitController;
            stopWatching();
            view.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$installTravel$12(view, obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
            return chain.proceed();
        }
        if (Float.isNaN(this.exitScene) && (SystemClock.uptimeMillis() > this.watchUntil || fFloatValue > this.lastHeight + 1.0f)) {
            stopWatching();
            return chain.proceed();
        }
        this.lastHeight = fFloatValue;
        view.getLocationInWindow(this.position);
        float fRemainingTravel = remainingTravel(this.startHeight, fFloatValue, this.startY, this.position[1]);
        if (fRemainingTravel == 0.0f) {
            return chain.proceed();
        }
        this.frames++;
        Canvas canvas = (Canvas) chain.getArg(0);
        int iSave = canvas.save();
        try {
            canvas.translate(0.0f, fRemainingTravel);
            return chain.proceed();
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public /* synthetic */ void lambda$installTravel$12(View view, Object obj) throws Throwable {
        if (this.panel == null && view.isAttachedToWindow()) {
            refreshScene(obj);
        }
    }
}
