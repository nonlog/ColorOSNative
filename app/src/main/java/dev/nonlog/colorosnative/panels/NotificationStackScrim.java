package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class NotificationStackScrim {
    private static final Object[] EMPTY_ARGS = new Object[0];
    private final java.util.concurrent.ConcurrentHashMap<Class<?>, Integer> stackChildKindCache = new java.util.concurrent.ConcurrentHashMap<>();
    private Object controller;
    private View drawHost;
    private int draws;
    private boolean effectiveSplit;
    private int firstAlpha;
    private float firstShade;
    private int firstTop;
    private boolean installed;
    private Field lastClip;
    private int lastDrawAlpha;
    private View layer;
    private int maxTop;
    private Field minHeight;
    private int minTop;
    private View nativeScrim;
    private int paintedTop;
    private View panel;
    private Class<?> panelType;
    private int rawFirst;
    private int rawMax;
    private int rawMin;
    private int rawTop;
    private Field screenCorner;
    private int scrimId = -1;
    private boolean nativeScrimSearched;
    private int lastStackScrollY;
    private float shadeFraction;
    private SplitShadeChrome.Surface splitLayer;
    private boolean splitShade;
    private View stack;
    private int stackId = -1;
    private Method surfaceColor;
    private Method ownScrollYMethod;
    private boolean ownScrollYResolved;
    private Field nsslTopPaddingField;
    private boolean nsslTopPaddingResolved;
    private Method clipTopAmountMethod;
    private boolean clipTopAmountResolved;
    private Field nsslPinnedField;
    private Field nsslHeadsUpAwayField;
    private Method nsslHeadsUpTransition;
    private boolean splitStackSuppressed;
    private boolean tracking;
    private boolean visible;
    private Class<?> windowType;
    private final Paint paint = new Paint(1);
    private final Path shape = new Path();
    private final Path nsslClipShape = new Path();
    private final Rect bounds = new Rect();
    private final int[] hostPos = new int[2];
    private final int[] scrimPos = new int[2];
    private final int[] nsslPos = new int[2];
    private final float[] radii = new float[8];
    private String lastColumn = "none";
    private String firstHost = "none";
    private String problem = "";

    private int resolveColor(Context context) {
        return AospPanelsBridge.resolveNotificationScrimColor(context);
    }

    NotificationStackScrim() {
    }

    void install(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.android.systemui.shade.QuickSettingsControllerImpl");
        this.lastClip = Reflect.field(clsType, "mLastClipBounds");
        this.screenCorner = Reflect.optionalField(clsType, "mScreenCornerRadius");
        this.minHeight = Reflect.optionalField(clsType, "mMinExpansionHeight");
        this.panelType = panelRuntime.type("com.android.systemui.shade.NotificationPanelView");
        try {
            this.windowType = panelRuntime.type("com.android.systemui.shade.NotificationShadeWindowView");
        } catch (ClassNotFoundException unused) {
        }
        try {
            this.surfaceColor = panelRuntime.type("com.android.systemui.shade.ui.ShadeColors").getMethod("classicShadeNotificationScrimBg", Context.class, Boolean.TYPE, Boolean.TYPE);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
        }
        panelRuntime.module.hook(this.panelType.getDeclaredMethod("dispatchDraw", Canvas.class)).setId("native-panels:notification-panel-scrim").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(chain);
            }
        });
        Class<?> clsType2 = panelRuntime.type("com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout");
        this.nsslPinnedField = Reflect.optionalField(clsType2, "mInHeadsUpPinnedMode");
        this.nsslHeadsUpAwayField = Reflect.optionalField(clsType2, "mHeadsUpAnimatingAway");
        this.nsslHeadsUpTransition = Reflect.optionalMethod(clsType2, "isHeadsUpTransition");
        panelRuntime.module.hook(clsType2.getDeclaredMethod("dispatchDraw", Canvas.class)).setId("native-panels:split-notification-clip").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(chain);
            }
        });
        panelRuntime.module.hook(clsType2.getMethod("dispatchTouchEvent", MotionEvent.class)).setId("native-panels:split-list-hit").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(chain);
            }
        });
        panelRuntime.module.hook(clsType2.getMethod("updateTopPadding", Float.TYPE, Boolean.TYPE)).setId("native-panels:split-row-padding").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(chain);
            }
        });
        final Field fieldOptionalField = Reflect.optionalField(clsType2, "mBottomPadding");
        final Field fieldOptionalField2 = Reflect.optionalField(clsType2, "mContentHeight");
        final Field fieldOptionalField3 = Reflect.optionalField(clsType2, "mMaxLayoutHeight");
        if (fieldOptionalField2 != null && fieldOptionalField3 != null) {
            panelRuntime.module.hook(clsType2.getMethod("getScrollRange", new Class[0])).setId("native-panels:split-scroll-bottom").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$4(fieldOptionalField2, fieldOptionalField3, fieldOptionalField, chain);
                }
            });
        }
        AospPanelsBridge.setNotificationScrimRefreshListener(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                View host = NotificationStackScrim.this.drawHost;
                if (host != null) {
                    host.postInvalidateOnAnimation();
                }
            }
        });
        this.installed = true;
    }

    public /* synthetic */ Object lambda$install$0(XposedInterface.Chain chain) throws Throwable {
        if (this.drawHost == chain.getThisObject()) {
            drawSurface((Canvas) chain.getArg(0));
        }
        return chain.proceed();
    }

    private boolean isHeadsUpActiveOnStack(View view) {
        if (view == null) {
            return false;
        }
        try {
            if (this.nsslPinnedField != null && this.nsslPinnedField.getBoolean(view)) {
                return true;
            }
            if (this.nsslHeadsUpAwayField != null && this.nsslHeadsUpAwayField.getBoolean(view)) {
                return true;
            }
            if (this.nsslHeadsUpTransition != null && Boolean.TRUE.equals(this.nsslHeadsUpTransition.invoke(view, Reflect.EMPTY_ARGS))) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        View view = (View) chain.getThisObject();
        if (this.effectiveSplit && !AospPanelsBridge.isRowOnKeyguard(view)) {
            if (ShadePullMotion.splitContentAlpha(AospPanelsBridge.currentShadeExpansionFraction()) <= 0.0f
                    && !isHeadsUpActiveOnStack(view)) {
                this.splitStackSuppressed = true;
                return null;
            }
        }
        SplitShadeChrome.Surface surface = this.splitLayer;
        if (surface != null && surface.forList(view)) {
            Canvas canvas = (Canvas) chain.getArg(0);
            int iSave = canvas.save();
            try {
                this.splitLayer.clipRows(canvas);
                return chain.proceed();
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        if (!this.effectiveSplit && AospPanelsBridge.isCombinedQsEnabled() && AospPanelsBridge.isShadeDecorOpen()) {
            // Keep NSSL.dispatchDraw in the pipeline so OEM alpha/visibility animation can
            // finish the transition. Returning null here hard-cuts every notification row.
            if (!AospPanelsBridge.isLockscreenCenterClosing() && (this.shadeFraction > 0.0f || this.lastStackScrollY > 0) && this.panel != null && view.getRootView() == this.panel.getRootView() && this.visible && !this.shape.isEmpty()) {
                Canvas canvas2 = (Canvas) chain.getArg(0);
                view.getLocationInWindow(this.nsslPos);
                int iSave2 = canvas2.save();
                try {
                    this.nsslClipShape.set(this.shape);
                    this.nsslClipShape.offset(this.hostPos[0] - this.nsslPos[0], this.hostPos[1] - this.nsslPos[1]);
                    canvas2.clipPath(this.nsslClipShape);
                    return chain.proceed();
                } finally {
                    canvas2.restoreToCount(iSave2);
                }
            }
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$2(XposedInterface.Chain chain) throws Throwable {
        SplitShadeChrome.Surface surface;
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        if (motionEvent.getActionMasked() != 0 || (surface = this.splitLayer) == null || !surface.forList((View) chain.getThisObject()) || this.splitLayer.containsTouch(motionEvent.getX(), motionEvent.getY())) {
            return chain.proceed();
        }
        return false;
    }

    public /* synthetic */ Object lambda$install$3(XposedInterface.Chain chain) throws Throwable {
        SplitShadeChrome.Surface surface = this.splitLayer;
        if (surface == null || !surface.ownsList((View) chain.getThisObject())) {
            return chain.proceed();
        }
        float fFloatValue = ((Float) chain.getArg(0)).floatValue();
        float fOnSystemPadding = this.splitLayer.onSystemPadding(fFloatValue);
        return fFloatValue == fOnSystemPadding ? chain.proceed() : chain.proceed(new Object[]{Float.valueOf(fOnSystemPadding), chain.getArg(1)});
    }

    public /* synthetic */ Object lambda$install$4(Field field, Field field2, Field field3, XposedInterface.Chain chain) throws Throwable {
        int iIntValue = ((Integer) chain.proceed()).intValue();
        View view = (View) chain.getThisObject();
        SplitShadeChrome.Surface surface = this.splitLayer;
        if (surface == null || !surface.forList(view)) {
            if (iIntValue > 0 && AospPanelsBridge.isNotificationCardsEnabled() && AospPanelsBridge.isShadeDecorOpen() && !AospPanelsBridge.isRowOnKeyguard(view)) {
                return Integer.valueOf(iIntValue + Math.round(view.getResources().getDisplayMetrics().density * 64.0f));
            }
            return Integer.valueOf(iIntValue);
        }
        int splitRange = scrollRange(iIntValue, field.getInt(view), field2.getInt(view), this.splitLayer.scrollEnd(field3 == null ? 0 : field3.getInt(view)));
        if (splitRange > 0 && AospPanelsBridge.isNotificationCardsEnabled() && !AospPanelsBridge.isRowOnKeyguard(view)) {
            splitRange += Math.round(view.getResources().getDisplayMetrics().density * 64.0f);
        }
        return Integer.valueOf(splitRange);
    }

    static int scrollRange(int i, int i2, int i3, int i4) {
        return (i4 <= 0 || i4 >= i3) ? i : Math.max(i, Math.min((i3 + i) - i4, i2 - i4));
    }

    void attachLayer(View view) {
        if (this.windowType == null || !view.isAttachedToWindow()) {
            return;
        }
        View view2 = view;
        if (this.layer != null) {
            return;
        }
        while (true) {
            ViewParent parent = view2.getParent();
            if (!(parent instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (this.windowType.isInstance(viewGroup)) {
                int iIndexOfChild = viewGroup.indexOfChild(view2);
                if (iIndexOfChild < 0) {
                    return;
                }
                View view3 = new View(viewGroup.getContext()) {
                    @Override // android.view.View
                    protected void onDraw(Canvas canvas) {
                        if (this == NotificationStackScrim.this.drawHost) {
                            NotificationStackScrim.this.drawSurface(canvas);
                        }
                    }
                };
                view3.setImportantForAccessibility(2);
                view3.setVisibility(4);
                viewGroup.addView(view3, iIndexOfChild);
                this.layer = view3;
                return;
            }
            view2 = viewGroup;
        }
    }

    public void drawSurface(Canvas canvas) {
        if (this.visible) {
            if (AospPanelsBridge.isLockscreenCenterClosing()) {
                return;
            }
            canvas.drawPath(this.shape, this.paint);
            this.draws++;
            if (!this.tracking) {
                int i = this.rawTop;
                this.rawMax = i;
                this.rawMin = i;
                this.rawFirst = i;
                int i2 = this.paintedTop;
                this.maxTop = i2;
                this.minTop = i2;
                this.firstTop = i2;
                this.firstShade = this.shadeFraction;
                this.firstAlpha = this.paint.getAlpha();
                this.firstHost = this.drawHost == this.layer ? "window" : "panel";
                this.tracking = true;
            } else {
                this.rawMin = Math.min(this.rawMin, this.rawTop);
                this.rawMax = Math.max(this.rawMax, this.rawTop);
                this.minTop = Math.min(this.minTop, this.paintedTop);
                this.maxTop = Math.max(this.maxTop, this.paintedTop);
            }
            this.lastDrawAlpha = this.paint.getAlpha();
        }
    }

    void bind(Object obj, boolean z) {
        if (obj != this.controller || z != this.splitShade) {
            hide();
            this.stack = null;
        }
        this.controller = obj;
        this.splitShade = z;
    }

    boolean isSplit() {
        return this.effectiveSplit;
    }

    boolean splitFor(View view) {
        return SplitShadeChrome.split(view, this.splitShade);
    }

    private void releaseColumn() {
        final SplitShadeChrome.Surface surface = this.splitLayer;
        if (surface == null) {
            return;
        }
        surface.hideColumn();
        ViewParent parent = surface.getParent();
        if (parent instanceof ViewGroup) {
            final ViewGroup viewGroup = (ViewGroup) parent;
            if (!viewGroup.isAttachedToWindow() || viewGroup.isInLayout()) {
                viewGroup.post(new Runnable() {
                    @Override // java.lang.Runnable
                    public final void run() {
                        try { NotificationStackScrim.lambda$releaseColumn$5(surface, viewGroup); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                    }
                });
            } else {
                viewGroup.removeView(surface);
            }
        }
        this.splitLayer = null;
        this.splitStackSuppressed = false;
    }

    static /* synthetic */ void lambda$releaseColumn$5(View view, ViewGroup viewGroup) throws Throwable {
        if (view.getParent() == viewGroup) {
            viewGroup.removeView(view);
        }
    }

    private void ensureStack(View view) {
        View view2 = this.stack;
        if (view2 == null || !view2.isAttachedToWindow() || this.stack.getRootView() != view.getRootView()) {
            this.stack = null;
            try {
                Object obj = Reflect.field(this.controller.getClass(), "mNotificationStackScrollLayoutController").get(this.controller);
                Object objInvoke = obj == null ? null : Reflect.method(obj.getClass(), "getView").invoke(obj, Reflect.EMPTY_ARGS);
                if (objInvoke instanceof View) {
                    View view3 = (View) objInvoke;
                    if (view3.getRootView() == view.getRootView()) {
                        this.stack = view3;
                    }
                }
            } catch (Exception unused) {
            }
            if (this.stack == null) {
                if (this.stackId < 0) {
                    this.stackId = view.getResources().getIdentifier("notification_stack_scroller", "id", "com.android.systemui");
                }
                this.stack = this.stackId != 0 ? view.getRootView().findViewById(this.stackId) : null;
            }
        }
    }

    private void updateColumn(View view, int i) throws ReflectiveOperationException {
        ensureStack(view);
        View view4 = this.stack;
        if (view4 != null && view4.isShown()) {
            ViewParent parent = this.stack.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                SplitShadeChrome.Surface surface = this.splitLayer;
                if (surface == null || surface.getParent() != viewGroup || !this.splitLayer.ownsList(this.stack)) {
                    releaseColumn();
                    this.splitLayer = new SplitShadeChrome.Surface(viewGroup, this.stack);
                }
                if (this.splitLayer.place(this.stack, view, resolveColor(view.getContext()), i)) {
                    this.problem = "";
                    return;
                } else {
                    this.problem = "waiting for column layout";
                    return;
                }
            }
        }
        hide();
        this.problem = "waiting for live notification stack";
    }

    void update(View view, float f, float f2) {
        int width;
        int height;
        int iRound;
        int i;
        View view2;
        View view3;
        if (!this.installed || this.controller == null) {
            return;
        }
        boolean zSplitFor = splitFor(view);
        this.effectiveSplit = zSplitFor;
        int iSurfaceAlpha = surfaceAlpha(f, f2, zSplitFor);
        if (iSurfaceAlpha == 0 && (!this.effectiveSplit || f <= 0.0f)) {
            hide();
            return;
        }
        try {
            if (this.effectiveSplit) {
                if (this.visible) {
                    hide();
                }
                updateColumn(view, iSurfaceAlpha);
                if (iSurfaceAlpha > 0 && this.splitStackSuppressed) {
                    this.splitStackSuppressed = false;
                    if (this.stack != null) {
                        this.stack.invalidate();
                    }
                }
                return;
            }
            if (this.splitLayer != null) {
                releaseColumn();
            }
            View view4 = this.panel;
            View viewFindViewById = null;
            if (view4 == null || !view4.isAttachedToWindow() || this.panel.getRootView() != view.getRootView()) {
                hide();
                View view5 = view;
                while (view5 != null && !this.panelType.isInstance(view5)) {
                    Object parent = view5.getParent();
                    view5 = parent instanceof View ? (View) parent : null;
                }
                this.panel = view5;
                if (view5 == null) {
                    this.problem = "no shade panel";
                    return;
                } else {
                    this.stack = null;
                    this.nativeScrim = null;
                    this.nativeScrimSearched = false;
                }
            }
            View view6 = this.layer;
            View view7 = (view6 == null || !view6.isAttachedToWindow() || this.layer.getRootView() != view.getRootView() || this.layer.getWidth() <= 0 || this.layer.getHeight() <= 0) ? this.panel : this.layer;
            View view8 = this.panel;
            if (view7 == view8 && !view8.isShown()) {
                hide();
                return;
            }
            if (this.drawHost != view7) {
                hide();
                this.drawHost = view7;
            }
            View view9 = this.nativeScrim;
            if ((view9 == null && !this.nativeScrimSearched) || (view9 != null && !view9.isAttachedToWindow())) {
                if (this.scrimId < 0) {
                    this.scrimId = this.panel.getResources().getIdentifier("scrim_notifications", "id", this.panel.getContext().getPackageName());
                }
                if (this.scrimId != 0) {
                    viewFindViewById = this.panel.getRootView().findViewById(this.scrimId);
                }
                this.nativeScrim = viewFindViewById;
                this.nativeScrimSearched = true;
            }
            view7.getLocationInWindow(this.hostPos);
            View rootView = this.panel.getRootView();
            Rect rect = (Rect) this.lastClip.get(this.controller);
            ensureStack(view);
            Field field = this.minHeight;
            int i2 = field == null ? 0 : field.getInt(this.controller);
            int stackScrollY = 0;
            if (this.stack != null) {
                try {
                    if (!this.ownScrollYResolved) {
                        this.ownScrollYResolved = true;
                        try {
                            this.ownScrollYMethod = this.stack.getClass().getMethod("getOwnScrollY", new Class[0]);
                        } catch (NoSuchMethodException ignored2) {
                            this.ownScrollYMethod = null;
                        }
                    }
                    Object scVal = this.ownScrollYMethod != null ? this.ownScrollYMethod.invoke(this.stack, EMPTY_ARGS) : Integer.valueOf(this.stack.getScrollY());
                    if (scVal instanceof Number) {
                        stackScrollY = Math.max(0, ((Number) scVal).intValue());
                    }
                } catch (Throwable ignored) {
                    stackScrollY = Math.max(0, this.stack.getScrollY());
                }
            }
            this.lastStackScrollY = stackScrollY;
            if (rect != null && !rect.isEmpty() && (view3 = this.nativeScrim) != null) {
                view3.getLocationInWindow(this.scrimPos);
                int i3 = this.scrimPos[0] - this.hostPos[0];
                i = rect.left + i3;
                width = rect.right + i3;
                height = Math.max((rect.bottom + this.scrimPos[1]) - this.hostPos[1], rootView != null ? rootView.getHeight() - this.hostPos[1] : 0);
                iRound = Math.max(0, rect.top + this.scrimPos[1]);
            } else if (i2 > 0 && view7.getWidth() > 0 && rootView.getHeight() > 0) {
                width = view7.getWidth();
                height = rootView.getHeight() - this.hostPos[1];
                iRound = Math.max(0, Math.round(ShadePullMotion.revealEdge(i2, i2, f)) - stackScrollY);
                i = 0;
            } else {
                hide();
                this.problem = "waiting for shade geometry";
                return;
            }
            this.rawTop = iRound;
            if (this.stack instanceof ViewGroup && f > 0.0f) {
                int clampedStackTop = resolveFirstStackItemScrimTop((ViewGroup) this.stack, iRound, stackScrollY);
                if (clampedStackTop > iRound) {
                    iRound = clampedStackTop;
                }
            }
            this.shadeFraction = f;
            this.paintedTop = iRound;
            int i4 = iRound - this.hostPos[1];
            if (i4 < height && i < width) {
                Context context = this.panel.getContext();
                float f3 = context.getResources().getDisplayMetrics().density * 32.0f;
                Field field2 = this.screenCorner;
                float f4 = field2 != null ? field2.getInt(this.controller) : f3;
                WindowInsets rootWindowInsets = this.panel.getRootWindowInsets();
                float fCornerAtTop = cornerAtTop(topRadius(rootWindowInsets, true, f4), f3, this.paintedTop);
                float fCornerAtTop2 = cornerAtTop(topRadius(rootWindowInsets, false, f4), f3, this.paintedTop);
                int iResolveColor = (resolveColor(context) & 16777215) | (iSurfaceAlpha << 24);
                if (this.visible && i == this.bounds.left && i4 == this.bounds.top && width == this.bounds.right && height == this.bounds.bottom) {
                    float[] fArr = this.radii;
                    boolean radiiChanged = fCornerAtTop != fArr[0] || fCornerAtTop2 != fArr[2];
                    if (radiiChanged || iResolveColor != this.paint.getColor()) {
                        if (radiiChanged) {
                            fArr[1] = fCornerAtTop;
                            fArr[0] = fCornerAtTop;
                            fArr[3] = fCornerAtTop2;
                            fArr[2] = fCornerAtTop2;
                            this.shape.rewind();
                            this.shape.addRoundRect(i, i4, width, height, fArr, Path.Direction.CW);
                        }
                        this.paint.setColor(iResolveColor);
                        this.visible = true;
                        view2 = this.layer;
                        if (view7 == view2 && view2.getVisibility() != 0) {
                            this.layer.setVisibility(0);
                        }
                        view7.invalidate();
                    }
                } else {
                    this.bounds.set(i, i4, width, height);
                    float[] fArr3 = this.radii;
                    fArr3[1] = fCornerAtTop;
                    fArr3[0] = fCornerAtTop;
                    fArr3[3] = fCornerAtTop2;
                    fArr3[2] = fCornerAtTop2;
                    this.shape.rewind();
                    this.shape.addRoundRect(i, i4, width, height, this.radii, Path.Direction.CW);
                    this.paint.setColor(iResolveColor);
                    this.visible = true;
                    view2 = this.layer;
                    if (view7 == view2 && view2.getVisibility() != 0) {
                        this.layer.setVisibility(0);
                    }
                    view7.invalidate();
                }
                this.problem = "";
                return;
            }
            hide();
        } catch (Exception e) {
            hide();
            this.problem = e.toString();
        }
    }

    private int resolveFirstStackItemScrimTop(ViewGroup stackGroup, int currentTop, int stackScrollY) {
        try {
            float density = stackGroup.getResources().getDisplayMetrics().density;
            stackGroup.getLocationInWindow(this.scrimPos);
            int stackWinTop = this.scrimPos[1];
            int nsslTopPad = 0;
            try {
                if (!this.nsslTopPaddingResolved) {
                    this.nsslTopPaddingResolved = true;
                    this.nsslTopPaddingField = Reflect.optionalField(stackGroup.getClass(), "mTopPadding");
                }
                if (this.nsslTopPaddingField != null) {
                    if (this.nsslTopPaddingField.getType() == Integer.TYPE) {
                        nsslTopPad = Math.max(0, this.nsslTopPaddingField.getInt(stackGroup));
                    } else {
                        Object pv = this.nsslTopPaddingField.get(stackGroup);
                        if (pv instanceof Number) {
                            nsslTopPad = Math.max(0, ((Number) pv).intValue());
                        }
                    }
                }
            } catch (Throwable ignoredPad) {
            }
            int minVisTop = Integer.MAX_VALUE;
            boolean firstIsHeader = false;
            int sCount = stackGroup.getChildCount();
            for (int idx = 0; idx < sCount; idx++) {
                View child = stackGroup.getChildAt(idx);
                if (child == null || child.getVisibility() != View.VISIBLE || child.getAlpha() <= 0.01f || child.getHeight() <= 0) {
                    continue;
                }
                Class<?> childCls = child.getClass();
                Integer cachedKind = this.stackChildKindCache.get(childCls);
                int kind;
                if (cachedKind != null) {
                    kind = cachedKind.intValue();
                } else {
                    String simple = childCls.getSimpleName();
                    if (simple.contains("SectionHeader")) {
                        kind = 2;
                    } else if (simple.endsWith("ExpandableNotificationRow")
                            || simple.endsWith("OplusCustomRow")
                            || simple.contains("CustomRow")
                            || simple.endsWith("MediaContainerView")) {
                        kind = 1;
                    } else {
                        kind = 0;
                    }
                    this.stackChildKindCache.put(childCls, Integer.valueOf(kind));
                }
                if (kind == 0) {
                    continue;
                }
                boolean isHeader = (kind == 2);
                int clipTop = 0;
                try {
                    if (!this.clipTopAmountResolved) {
                        Class<?> curCls = child.getClass();
                        while (curCls != null && curCls != View.class) {
                            try {
                                Method m = curCls.getDeclaredMethod("getClipTopAmount");
                                m.setAccessible(true);
                                this.clipTopAmountMethod = m;
                            } catch (NoSuchMethodException ignoredStep) {
                            }
                            curCls = curCls.getSuperclass();
                        }
                        if (this.clipTopAmountMethod == null) {
                            this.clipTopAmountMethod = child.getClass().getMethod("getClipTopAmount");
                        }
                        this.clipTopAmountResolved = true;
                    }
                    if (this.clipTopAmountMethod != null) {
                        Object cv = this.clipTopAmountMethod.invoke(child, Reflect.EMPTY_ARGS);
                        if (cv instanceof Number) {
                            clipTop = Math.max(0, ((Number) cv).intValue());
                        }
                    }
                } catch (Throwable ignoredClip) {
                }
                if (clipTop >= child.getHeight() - 4) {
                    continue;
                }
                int childScreenTop = stackWinTop + Math.round(child.getY());
                int visBottom = childScreenTop + child.getHeight();
                if (visBottom <= stackWinTop + 10) {
                    continue;
                }
                int visTop = childScreenTop + clipTop;
                if (visTop < minVisTop) {
                    minVisTop = visTop;
                    firstIsHeader = isHeader;
                }
            }
            int trayInsetPx = Math.round((firstIsHeader ? 8.0f : 16.0f) * density);
            int baseTrayTop = nsslTopPad > 0 ? Math.max(currentTop, stackWinTop + nsslTopPad) : currentTop;
            if (minVisTop != Integer.MAX_VALUE) {
                int symmetricTop = minVisTop - trayInsetPx;
                if (stackScrollY > 0) {
                    // Keep scrim top glued 1:1 to 16dp above the first visible card when returning from
                    // scrolled notification shade to QQS so it never jumps higher then drops back down.
                    if (symmetricTop > currentTop) {
                        return symmetricTop;
                    }
                    return currentTop;
                } else if (symmetricTop > baseTrayTop) {
                    return symmetricTop;
                }
            }
            if (stackScrollY <= 0 && baseTrayTop > currentTop) {
                return baseTrayTop;
            }
        } catch (Throwable ignored) {
        }
        return currentTop;
    }

    private static float topRadius(WindowInsets windowInsets, boolean z, float f) {
        RoundedCorner roundedCorner;
        return (Build.VERSION.SDK_INT < 31 || windowInsets == null || (roundedCorner = windowInsets.getRoundedCorner(!z ? 1 : 0)) == null) ? f : roundedCorner.getRadius();
    }

    static float cornerAtTop(float f, float f2, float f3) {
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        return f + ((f2 - f) * Math.max(0.0f, Math.min(1.0f, f3 / f2)));
    }

    static int surfaceAlpha(float f, float f2, boolean z) {
        return Math.round((z ? ShadePullMotion.splitContentAlpha(f) : fraction(f, f2)) * 128.0f);
    }

    static float fraction(float f, float f2) {
        if (Float.isFinite(f) && Float.isFinite(f2)) {
            float shadeVis = Math.max(0.0f, Math.min(1.0f, (f - 0.24f) / 0.46f));
            float qsRem = 1.0f - Math.max(0.0f, Math.min(1.0f, f2 / 0.42f));
            float qsFade = qsRem * qsRem;
            return shadeVis * qsFade;
        }
        return 0.0f;
    }

    void hide() {
        SplitShadeChrome.Surface surface = this.splitLayer;
        if (surface != null) {
            if (surface.getVisibility() == 0) {
                this.lastColumn = this.splitLayer.status();
            }
            this.splitLayer.hideColumn();
        }
        boolean wasActive = this.visible || this.paintedTop > 0 || !this.shape.isEmpty();
        this.visible = false;
        this.splitStackSuppressed = false;
        this.paintedTop = 0;
        this.rawTop = 0;
        this.lastStackScrollY = 0;
        this.shape.rewind();
        this.bounds.setEmpty();
        if (wasActive) {
            View view = this.drawHost;
            View view2 = this.layer;
            if (view == view2 && view2 != null) {
                view2.setVisibility(4);
            }
            View view3 = this.drawHost;
            if (view3 != null) {
                view3.invalidate();
            }
            View stackView = this.stack;
            if (stackView != null) {
                stackView.invalidate();
            }
        }
    }

    void endPull() {
        hide();
        this.tracking = false;
    }

    void release() {
        endPull();
        final View view = this.layer;
        this.stack = null;
        this.nativeScrim = null;
        this.panel = null;
        this.drawHost = null;
        this.layer = null;
        releaseColumn();
        this.splitShade = false;
        this.effectiveSplit = false;
        this.controller = null;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                final ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.post(new Runnable() {
                    @Override // java.lang.Runnable
                    public final void run() {
                        try { NotificationStackScrim.lambda$release$6(view, viewGroup); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                    }
                });
            }
        }
    }

    static /* synthetic */ void lambda$release$6(View view, ViewGroup viewGroup) throws Throwable {
        if (view.getParent() == viewGroup) {
            viewGroup.removeView(view);
        }
    }

    String report() {
        if (!this.installed) {
            return "unavailable";
        }
        StringBuilder sbAppend = new StringBuilder("draws=").append(this.draws).append(" raw(first/min/max)=").append(this.rawFirst).append("/").append(this.rawMin).append("/").append(this.rawMax).append(" painted(first/min/max)=").append(this.firstTop).append("/").append(this.minTop).append("/").append(this.maxTop).append(" firstShade=").append(this.firstShade).append(" splitColumn=");
        SplitShadeChrome.Surface surface = this.splitLayer;
        return sbAppend.append(surface == null ? this.lastColumn : surface.status()).append(" firstHost=").append(this.firstHost).append(" firstAlpha=").append(this.firstAlpha).append(" radius=").append(Math.round(this.radii[0])).append("/").append(Math.round(this.radii[2])).append(" lastDrawAlpha=").append(this.lastDrawAlpha).append(this.problem.isEmpty() ? "" : " " + this.problem).toString();
    }
}
