package dev.nonlog.colorosnative.panels;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

final class CombinedTouch {
    private Method all;
    private boolean atControl;
    private Field bottom;
    private Method bounds;
    private Field canScrollQs;
    private int cancelled;
    private int claims;
    private Object click;
    private int clipPasses;
    private Field clipPath;
    private boolean committed;
    private Class<?> composeView;
    private Method config;
    private Method contains;
    private int delivered;
    private boolean disallowed;
    private float downX;
    private float downY;
    private int downs;
    private int edgePasses;
    private float frameX;
    private float frameY;
    private Method getProperty;
    private View host;
    private boolean inDown;
    private float initialMax;
    private float initialScroll;
    private Method invokeValue;
    private boolean lastComposeHandled;
    private Field left;
    private ShadeDecor owner;
    private Object pager;
    private int parentDowns;
    private int parentPasses;
    private Object progress;
    private final PanelRuntime r;
    private boolean reversed;
    private Field right;
    private Method rowAt;
    private Object scrollAxis;
    private Method scrollForward;
    private View scrollHost;
    private Method scrollMax;
    private Method scrollReverse;
    private Method scrollValue;
    private float scrollX;
    private float scrollY;
    private Field scroller;
    private Method semantics;
    private int stackPasses;
    private float startX;
    private float startY;
    private Field top;
    private boolean vertical;
    private long scrollGesture = -1;
    private String lastSplit = "none";
    private final CollapseDrag collapseDrag = new CollapseDrag();
    private final Rect visible = new Rect();
    private final int[] position = new int[2];
    private long gesture = -1;
    private long frameDown = -1;
    private int lastComposeAction = -1;
    private String last = "none";

    CombinedTouch(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws Exception {
        Class<?> clsType = this.r.type("androidx.compose.ui.platform.AndroidComposeView");
        this.composeView = clsType;
        this.semantics = clsType.getMethod("getSemanticsOwner", new Class[0]);
        this.all = this.r.type("androidx.compose.ui.semantics.SemanticsOwnerKt").getMethod("getAllSemanticsNodes", this.r.type("androidx.compose.ui.semantics.SemanticsOwner"), Boolean.TYPE, Boolean.TYPE);
        Class<?> clsType2 = this.r.type("androidx.compose.ui.semantics.SemanticsNode");
        this.config = clsType2.getMethod("getUnmergedConfig$ui", new Class[0]);
        this.bounds = clsType2.getMethod("getBoundsInWindow", new Class[0]);
        this.contains = this.r.type("androidx.compose.ui.semantics.SemanticsConfiguration").getMethod("contains", this.r.type("androidx.compose.ui.semantics.SemanticsPropertyKey"));
        Class<?> clsType3 = this.r.type("androidx.compose.ui.semantics.SemanticsActions");
        Object obj = clsType3.getField("INSTANCE").get(null);
        this.click = clsType3.getMethod("getOnClick", new Class[0]).invoke(obj, Reflect.EMPTY_ARGS);
        this.progress = clsType3.getMethod("getSetProgress", new Class[0]).invoke(obj, Reflect.EMPTY_ARGS);
        Class<?> clsType4 = this.r.type("androidx.compose.ui.semantics.SemanticsProperties");
        this.pager = clsType4.getMethod("getHorizontalScrollAxisRange", new Class[0]).invoke(clsType4.getField("INSTANCE").get(null), Reflect.EMPTY_ARGS);
        try {
            this.scrollAxis = clsType4.getMethod("getVerticalScrollAxisRange", new Class[0]).invoke(clsType4.getField("INSTANCE").get(null), Reflect.EMPTY_ARGS);
            this.getProperty = this.r.type("androidx.compose.ui.semantics.SemanticsConfiguration").getMethod("get", this.r.type("androidx.compose.ui.semantics.SemanticsPropertyKey"));
            Class<?> clsType5 = this.r.type("androidx.compose.ui.semantics.ScrollAxisRange");
            this.scrollValue = clsType5.getMethod("getValue", new Class[0]);
            this.scrollMax = clsType5.getMethod("getMaxValue", new Class[0]);
            this.scrollReverse = clsType5.getMethod("getReverseScrolling", new Class[0]);
            this.invokeValue = this.r.type("kotlin.jvm.functions.Function0").getMethod("invoke", new Class[0]);
        } catch (Exception e) {
            this.scrollAxis = null;
            this.r.combinedQs.layout.warn(e);
        }
        Class<?> clsType6 = this.r.type("androidx.compose.ui.geometry.Rect");
        this.left = clsType6.getField("left");
        this.top = clsType6.getField("top");
        this.right = clsType6.getField("right");
        this.bottom = clsType6.getField("bottom");
        Class<?> clsType7 = this.r.type("com.android.systemui.shade.NotificationShadeWindowView");
        Class<?> clsType8 = this.r.type("com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough");
        try {
            this.canScrollQs = Reflect.field(clsType8, "canScrollQs");
            this.scrollForward = Reflect.method(this.r.type("com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1"), "forward", new Class[0]);
        } catch (Exception e2) {
            this.r.combinedQs.layout.warn(e2);
        }
        this.r.module.hook(clsType7.getDeclaredMethod("dispatchTouchEvent", MotionEvent.class)).setId("native-panels:preview-gesture").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(chain);
            }
        });
        this.clipPath = Reflect.field(clsType8, "currentClippingPath");
        final Class<?> clsType9 = this.r.type("com.android.systemui.shade.NotificationsQuickSettingsContainer");
        this.scroller = Reflect.field(clsType9, "mStackScroller");
        Class<?> clsType10 = this.r.type("com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout");
        this.rowAt = clsType10.getMethod("getChildAtRawPosition", Float.TYPE, Float.TYPE);
        this.r.module.hook(clsType9.getMethod("dispatchTouchEvent", MotionEvent.class)).setId("native-panels:qs-gesture").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(chain);
            }
        });
        this.r.module.hook(clsType10.getMethod("dispatchTouchEvent", MotionEvent.class)).setId("native-panels:qs-stack-down").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(clsType9, chain);
            }
        });
        final XposedInterface.Invoker type = this.r.module.getInvoker(Reflect.method(ViewGroup.class, "isTransformedTouchPointInView", Float.TYPE, Float.TYPE, View.class, PointF.class)).setType(XposedInterface.Invoker.Type.ORIGIN);
        this.r.module.hook(clsType8.getDeclaredMethod("isTransformedTouchPointInView", Float.TYPE, Float.TYPE, View.class, PointF.class)).setId("native-panels:qs-clip-hit").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(type, chain);
            }
        });
        this.r.module.hook(this.composeView.getDeclaredMethod("dispatchTouchEvent", MotionEvent.class)).setId("native-panels:qs-compose-input").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$4(chain);
            }
        });
        this.r.module.hook(clsType8.getDeclaredMethod("onInterceptTouchEvent", MotionEvent.class)).setId("native-panels:qs-frame-input").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$5(chain);
            }
        });
    }

    public /* synthetic */ Object lambda$install$0(XposedInterface.Chain chain) throws Throwable {
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        ShadeDecor shadeDecorHapticOwner = this.r.combinedQs.layout.hapticOwner();
        if (shadeDecorHapticOwner == null || shadeDecorHapticOwner.frame.getRootView() != ((View) chain.getThisObject()).getRootView()) {
            return chain.proceed();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.r.settingsLaunch.interruptForTouch();
            shadeDecorHapticOwner.preview.down(motionEvent);
            cancelGestures();
            try {
                prepareSplit(shadeDecorHapticOwner, (View) chain.getThisObject(), motionEvent);
            } catch (Exception e) {
                this.r.combinedQs.layout.warn(e);
            }
        } else if (motionEvent.getActionMasked() == 5) {
            cancelGestures();
        } else if (motionEvent.getActionMasked() == 2 && owns(motionEvent) && !this.committed) {
            decideSplitDirection(motionEvent.getRawX() - this.scrollX, motionEvent.getRawY() - this.scrollY, ViewConfiguration.get(shadeDecorHapticOwner.frame.getContext()).getScaledTouchSlop());
        } else if (actionMasked == 2 && this.collapseDrag.upwards(motionEvent)) {
            try {
                if (shadeDecorHapticOwner != this.r.combinedQs.layout.touchOwner() || shadeDecorHapticOwner.frame != this.collapseDrag.frame) {
                    this.collapseDrag.clear();
                } else if (!((Boolean) this.scrollForward.invoke(this.canScrollQs.get(shadeDecorHapticOwner.frame), Reflect.EMPTY_ARGS)).booleanValue()) {
                    this.collapseDrag.handBack();
                    cancelSplitGesture();
                }
            } catch (Exception e2) {
                this.collapseDrag.clear();
                this.r.combinedQs.layout.warn(e2);
            }
        }
        try {
            return chain.proceed();
        } finally {
            if (actionMasked == 0 && this.scrollHost != null && !this.disallowed) {
                cancelSplitGesture();
            }
            if (actionMasked == 1 || actionMasked == 3) {
                cancelGestures();
                shadeDecorHapticOwner.preview.finish(motionEvent);
                shadeDecorHapticOwner.dragging = false;
            }
        }
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        if (motionEvent.getActionMasked() != 0) {
            return chain.proceed();
        }
        ShadeDecor shadeDecorVisibleDecor = this.r.combinedQs.layout.visibleDecor();
        if (shadeDecorVisibleDecor == null || !belongs(shadeDecorVisibleDecor.frame, (View) chain.getThisObject())) {
            return chain.proceed();
        }
        this.owner = shadeDecorVisibleDecor;
        boolean z = true;
        this.downs++;
        this.inDown = true;
        try {
            this.atControl = false;
            ((View) chain.getThisObject()).getLocationInWindow(this.position);
            this.downX = this.position[0] + motionEvent.getX();
            this.downY = this.position[1] + motionEvent.getY();
            if (!owns(motionEvent) && !hitControl(this.owner, this.downX, this.downY)) {
                z = false;
            }
            this.atControl = z;
            this.last = z ? "QS target" : "outside QS controls";
        } catch (Throwable th) {
            this.r.combinedQs.layout.warn(th);
        }
        try {
            return chain.proceed();
        } finally {
            this.inDown = false;
            this.atControl = false;
            this.owner = null;
        }
    }

    public /* synthetic */ Object lambda$install$2(Class cls, XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecor;
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        if (this.inDown && this.atControl && motionEvent.getActionMasked() == 0) {
            View view = (View) chain.getThisObject();
            if (owns(motionEvent) && (shadeDecor = this.owner) != null && shadeDecor.frame.getRootView() == view.getRootView()) {
                this.stackPasses++;
                return false;
            }
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null && cls.isInstance(view2) && this.scroller.get(view2) == view) {
                View view3 = (View) this.rowAt.invoke(view, Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
                if (view3 == null || !view3.isShown() || view3.getAlpha() <= 0.0f || !view3.getGlobalVisibleRect(this.visible) || !this.visible.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    this.stackPasses++;
                    this.last = "stack yielded";
                    return false;
                }
                this.last = "notification owns point";
            }
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$3(XposedInterface.Invoker invoker, XposedInterface.Chain chain) throws Throwable {
        boolean zBooleanValue = ((Boolean) chain.proceed()).booleanValue();
        if (zBooleanValue || !this.inDown || !this.atControl || this.owner == null || chain.getThisObject() != this.owner.frame) {
            return Boolean.valueOf(zBooleanValue);
        }
        View view = (View) chain.getArg(2);
        boolean isPrimaryChild = this.owner.frame.getChildCount() > 0 && view == this.owner.frame.getChildAt(0);
        boolean isHeaderChild = view != null && view == this.owner.headerHost();
        if ((!isPrimaryChild && !isHeaderChild) || !view.isShown()) {
            return false;
        }
        float fFloatValue = ((Float) chain.getArg(0)).floatValue();
        float fFloatValue2 = ((Float) chain.getArg(1)).floatValue();
        boolean atHeaderClockOrDate = this.owner.hitClock(this.downX, this.downY) || this.owner.hitDate(this.downX, this.downY);
        Path path = (Path) this.clipPath.get(this.owner.frame);
        if (!atHeaderClockOrDate && !ownsCurrentDown() && path != null && excludes(path, fFloatValue, this.owner.frame.getTranslationY() + fFloatValue2)) {
            this.last = "drawn clip";
            return false;
        }
        boolean zBooleanValue2 = ((Boolean) invoker.invokeSpecial(this.owner.frame, new Object[]{Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), view, chain.getArg(3)})).booleanValue();
        if (zBooleanValue2) {
            this.clipPasses++;
            this.last = "visible QS outside drawn clip";
        }
        return Boolean.valueOf(zBooleanValue2);
    }

    public /* synthetic */ Object lambda$install$4(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        if (motionEvent.getActionMasked() == 0 && Boolean.TRUE.equals(objProceed)) {
            ShadeDecor shadeDecor = this.r.combinedQs.layout.touchOwner();
            View view = (View) chain.getThisObject();
            if (shadeDecor != null && belongs(view, shadeDecor.frame) && ((owns(motionEvent) || this.r.combinedQs.layout.isEditing()) && view.getParent() != null)) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                if (owns(motionEvent)) {
                    this.disallowed = true;
                }
            }
        }
        if (this.host != null && chain.getThisObject() == this.host) {
            int actionMasked = ((MotionEvent) chain.getArg(0)).getActionMasked();
            if (actionMasked == 0) {
                this.delivered++;
            }
            if (actionMasked == 3) {
                this.cancelled++;
                ShadeDecor shadeDecorHapticOwner = this.r.combinedQs.layout.hapticOwner();
                if (shadeDecorHapticOwner != null) {
                    shadeDecorHapticOwner.preview.finish((MotionEvent) chain.getArg(0));
                    shadeDecorHapticOwner.dragging = false;
                }
            }
            if (actionMasked == 0 || actionMasked == 1 || actionMasked == 3) {
                this.lastComposeAction = actionMasked;
                this.lastComposeHandled = Boolean.TRUE.equals(objProceed);
            }
        }
        return objProceed;
    }

    public /* synthetic */ Object lambda$install$5(XposedInterface.Chain chain) throws Throwable {
        ShadeLayout shadeLayout;
        ShadeDecor shadeDecor;
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        if (motionEvent.getActionMasked() == 0 && this.scrollForward != null && motionEvent.getPointerCount() == 1 && (shadeDecor = (shadeLayout = this.r.combinedQs.layout).touchOwner()) != null && shadeDecor.frame == chain.getThisObject() && !shadeDecor.splitLayout() && CombinedSettingsLaunch.fullyExpanded(shadeLayout.sceneFraction()) && !shadeLayout.isEditing()) {
            this.collapseDrag.begin(shadeDecor.frame, motionEvent);
        }
        if (owns(motionEvent) && motionEvent.getActionMasked() == 2) {
            return false;
        }
        if (this.inDown && this.atControl && this.owner != null && chain.getThisObject() == this.owner.frame) {
            this.last = "QS frame received down";
            this.frameDown = motionEvent.getDownTime();
            this.frameX = motionEvent.getX();
            this.frameY = motionEvent.getY();
        }
        if (motionEvent.getActionMasked() == 2 && this.frameDown == motionEvent.getDownTime()) {
            View view = (View) chain.getThisObject();
            ShadeDecor shadeDecorVisibleDecor = this.r.combinedQs.layout.visibleDecor();
            int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            if (motionEvent.getPointerCount() == 1 && shadeDecorVisibleDecor != null && shadeDecorVisibleDecor.frame == view && !verticalDrag(motionEvent.getX() - this.frameX, motionEvent.getY() - this.frameY, scaledTouchSlop)) {
                return false;
            }
            this.frameDown = -1L;
        }
        return chain.proceed();
    }

    void installParent() throws Exception {
        Class<?> clsType = this.r.type("com.android.systemui.shade.QuickSettingsControllerImpl");
        final Field field = Reflect.field(clsType, "mPanelView");
        final Field field2 = Reflect.field(clsType, "mQs");
        Method declaredMethod = clsType.getDeclaredMethod("onIntercept", MotionEvent.class);
        try {
            Method declaredMethod2 = this.r.type("com.android.systemui.shade.NotificationPanelViewController$TouchHandler").getDeclaredMethod("onInterceptTouchEvent", MotionEvent.class);
            this.r.module.deoptimize(declaredMethod2);
            this.r.module.hook(declaredMethod2).setId("native-panels:split-scroll-owner").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$installParent$6(chain);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
        this.r.module.hook(declaredMethod).setId("native-panels:qs-parent-input").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installParent$7(field2, field, chain);
            }
        });
    }

    public /* synthetic */ Object lambda$installParent$6(XposedInterface.Chain chain) throws Throwable {
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        if (owns(motionEvent) && motionEvent.getActionMasked() == 2) {
            return false;
        }
        Object objProceed = chain.proceed();
        if (owns(motionEvent) && motionEvent.getActionMasked() == 0) {
            return false;
        }
        return objProceed;
    }

    public /* synthetic */ Object lambda$installParent$7(Field field, Field field2, XposedInterface.Chain chain) throws Throwable {
        MotionEvent motionEvent = (MotionEvent) chain.getArg(0);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.gesture = -1L;
            this.vertical = false;
            ShadeDecor shadeDecorVisibleDecor = this.r.combinedQs.layout.visibleDecor();
            if (shadeDecorVisibleDecor == null || !this.r.combinedQs.layout.isSelected(field.get(chain.getThisObject()))) {
                return chain.proceed();
            }
            View view = (View) field2.get(chain.getThisObject());
            if (!belongs(shadeDecorVisibleDecor.frame, view) || motionEvent.getPointerCount() != 1) {
                return chain.proceed();
            }
            view.getLocationInWindow(this.position);
            float x = this.position[0] + motionEvent.getX();
            float y = this.position[1] + motionEvent.getY();
            this.parentDowns++;
            try {
                if (owns(motionEvent) || hitControl(shadeDecorVisibleDecor, x, y)) {
                    this.gesture = motionEvent.getDownTime();
                } else {
                    this.gesture = -1L;
                }
                if (this.gesture < 0) {
                    return chain.proceed();
                }
                this.startX = motionEvent.getX();
                this.startY = motionEvent.getY();
                if (((Boolean) chain.proceed()).booleanValue()) {
                    this.parentPasses++;
                }
                return false;
            } catch (Exception e) {
                this.r.combinedQs.layout.warn(e);
                return chain.proceed();
            }
        }
        if (owns(motionEvent) && actionMasked == 2) {
            return false;
        }
        if (this.gesture < 0 || motionEvent.getDownTime() != this.gesture) {
            return chain.proceed();
        }
        if (actionMasked == 5 || actionMasked == 3 || actionMasked == 1) {
            this.gesture = -1L;
            return chain.proceed();
        }
        if (actionMasked == 2 && !this.vertical) {
            boolean zVerticalDrag = verticalDrag(motionEvent.getX() - this.startX, motionEvent.getY() - this.startY, ViewConfiguration.get(((View) field2.get(chain.getThisObject())).getContext()).getScaledTouchSlop());
            this.vertical = zVerticalDrag;
            if (!zVerticalDrag && this.r.combinedQs.layout.gridVisible()) {
                return false;
            }
        }
        return chain.proceed();
    }

    private boolean ownsCurrentDown() {
        return this.inDown && this.scrollHost != null;
    }

    private boolean owns(MotionEvent motionEvent) {
        return this.scrollHost != null && this.scrollGesture == motionEvent.getDownTime();
    }

    private void decideSplitDirection(float f, float f2, int i) {
        if (verticalDrag(f, f2, i)) {
            if (canScroll(this.initialScroll, this.initialMax, f2, this.reversed)) {
                this.committed = true;
                this.claims++;
                this.lastSplit = "scrolled";
            } else {
                this.edgePasses++;
                this.lastSplit = "edge";
                cancelSplitGesture();
            }
        }
    }

    static boolean canScroll(float f, float f2, float f3, boolean z) {
        if (f2 > 0.0f && Float.isFinite(f) && f3 != 0.0f) {
            if ((f3 < 0.0f) != z) {
                return f < f2;
            }
            if (f > 0.0f) {
                return true;
            }
        }
        return false;
    }

    private void prepareSplit(ShadeDecor shadeDecor, View view, MotionEvent motionEvent) throws Exception {
        if (this.scrollAxis != null && shadeDecor == this.r.combinedQs.layout.touchOwner() && shadeDecor.splitLayout() && !this.r.combinedQs.layout.isEditing() && motionEvent.getPointerCount() == 1) {
            this.lastSplit = "outside pane";
            View viewQsSlot = SplitShadeChrome.qsSlot(shadeDecor.frame);
            view.getLocationInWindow(this.position);
            float x = this.position[0] + motionEvent.getX();
            float y = this.position[1] + motionEvent.getY();
            viewQsSlot.getLocationInWindow(this.position);
            int i = this.position[0];
            if (x < i || x >= i + viewQsSlot.getWidth()) {
                return;
            }
            int i2 = this.position[1];
            if (y < i2 || y >= i2 + viewQsSlot.getHeight()) {
                return;
            }
            if (!SplitShadeChrome.narrow(viewQsSlot.getWidth(), view.getWidth())) {
                if ((x < ((float) view.getWidth()) / 2.0f) == (viewQsSlot.getLayoutDirection() == 1)) {
                    return;
                }
            }
            shadeDecor.frame.getLocationInWindow(this.position);
            if (y < this.position[1] + shadeDecor.frame.getPaddingTop() + shadeDecor.gridHeaderHeight()) {
                return;
            }
            View view2 = this.host;
            if (view2 == null || !view2.isAttachedToWindow() || !belongs(this.host, shadeDecor.frame)) {
                this.host = findHost(shadeDecor.frame);
            }
            View view3 = this.host;
            if (view3 == null) {
                return;
            }
            this.lastSplit = "no scroll range at point";
            for (Object obj : (List) this.all.invoke(null, this.semantics.invoke(view3, Reflect.EMPTY_ARGS), true, true)) {
                Object objInvoke = this.config.invoke(obj, Reflect.EMPTY_ARGS);
                if (((Boolean) this.contains.invoke(objInvoke, this.scrollAxis)).booleanValue()) {
                    Object objInvoke2 = this.bounds.invoke(obj, Reflect.EMPTY_ARGS);
                    if (x >= this.left.getFloat(objInvoke2) && x < this.right.getFloat(objInvoke2) && y >= this.top.getFloat(objInvoke2) && y < this.bottom.getFloat(objInvoke2)) {
                        Object objInvoke3 = this.getProperty.invoke(objInvoke, this.scrollAxis);
                        float fFloatValue = ((Number) this.invokeValue.invoke(this.scrollMax.invoke(objInvoke3, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).floatValue();
                        if (fFloatValue > 0.0f) {
                            this.initialMax = fFloatValue;
                            this.initialScroll = ((Number) this.invokeValue.invoke(this.scrollValue.invoke(objInvoke3, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).floatValue();
                            this.reversed = ((Boolean) this.scrollReverse.invoke(objInvoke3, Reflect.EMPTY_ARGS)).booleanValue();
                            this.scrollX = motionEvent.getRawX();
                            this.scrollY = motionEvent.getRawY();
                            this.lastSplit = "inside scroll region";
                            this.scrollHost = this.host;
                            this.scrollGesture = motionEvent.getDownTime();
                            return;
                        }
                    }
                }
            }
        }
    }

    void cancelGestures() {
        this.collapseDrag.clear();
        cancelSplitGesture();
    }

    void cancelSplitGesture() {
        View view;
        if (this.disallowed && (view = this.scrollHost) != null && view.getParent() != null) {
            this.scrollHost.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.scrollGesture = -1L;
        this.scrollHost = null;
        this.disallowed = false;
        this.committed = false;
    }

    static boolean verticalDrag(float f, float f2, int i) {
        return Math.abs(f2) > ((float) i) && Math.abs(f2) > Math.abs(f);
    }

    static final class CollapseDrag {
        private long downTime;
        private ViewGroup frame;
        private float lastY;
        private int slop;
        private boolean vertical;
        private float x;
        private float y;

        CollapseDrag() {
        }

        void begin(ViewGroup viewGroup, MotionEvent motionEvent) {
            this.frame = viewGroup;
            this.slop = ViewConfiguration.get(viewGroup.getContext()).getScaledTouchSlop();
            this.downTime = motionEvent.getDownTime();
            this.x = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            this.y = rawY;
            this.lastY = rawY;
            this.vertical = false;
        }

        boolean upwards(MotionEvent motionEvent) {
            if (this.frame != null && motionEvent.getDownTime() == this.downTime && motionEvent.getPointerCount() == 1) {
                float rawX = motionEvent.getRawX() - this.x;
                float rawY = motionEvent.getRawY() - this.y;
                boolean z = motionEvent.getRawY() < this.lastY;
                this.lastY = motionEvent.getRawY();
                if (!this.vertical) {
                    if (Math.abs(rawX) > this.slop && Math.abs(rawX) >= Math.abs(rawY)) {
                        clear();
                        return false;
                    }
                    this.vertical = CombinedTouch.verticalDrag(rawX, rawY, this.slop);
                }
                if (this.vertical && rawY < (-this.slop) && z) {
                    return true;
                }
            }
            return false;
        }

        void handBack() {
            ViewGroup viewGroup = this.frame;
            if (viewGroup == null) {
                return;
            }
            viewGroup.requestDisallowInterceptTouchEvent(false);
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        void clear() {
            this.frame = null;
        }
    }

    private static final RectF EXCLUDE_RECT_F = new RectF();
    private static final Rect EXCLUDE_RECT = new Rect();
    private static final Region EXCLUDE_REGION = new Region();
    private static final Region EXCLUDE_CLIP = new Region();

    static boolean excludes(Path path, float f, float f2) {
        EXCLUDE_RECT_F.setEmpty();
        path.computeBounds(EXCLUDE_RECT_F, true);
        if (!EXCLUDE_RECT_F.contains(f, f2)) {
            return false;
        }
        EXCLUDE_RECT_F.roundOut(EXCLUDE_RECT);
        EXCLUDE_CLIP.set(EXCLUDE_RECT);
        EXCLUDE_REGION.setEmpty();
        EXCLUDE_REGION.setPath(path, EXCLUDE_CLIP);
        return EXCLUDE_REGION.contains((int) Math.floor(f), (int) Math.floor(f2));
    }

    private boolean belongs(View view, View view2) {
        while (view != null) {
            if (view == view2) {
                return true;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    private View findHost(View view) {
        if (this.composeView.isInstance(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View viewFindHost = findHost(viewGroup.getChildAt(i));
            if (viewFindHost != null) {
                return viewFindHost;
            }
        }
        return null;
    }

    private boolean hitControl(ShadeDecor shadeDecor, float f, float f2) throws Exception {
        if (shadeDecor.frame.isShown() && shadeDecor.frame.isAttachedToWindow() && !this.r.combinedQs.layout.isEditing()) {
            if (shadeDecor.hitClock(f, f2) || shadeDecor.hitDate(f, f2)) {
                return true;
            }
            if (shadeDecor != this.r.combinedQs.layout.touchOwner()) {
                return false;
            }
            View view = this.host;
            if (view == null || !view.isAttachedToWindow() || !belongs(this.host, shadeDecor.frame)) {
                this.host = findHost(shadeDecor.frame);
            }
            if (this.host == null) {
                return false;
            }
            if (shadeDecor.hitControl(f, f2)) {
                return true;
            }
            for (Object obj : (List) this.all.invoke(null, this.semantics.invoke(this.host, Reflect.EMPTY_ARGS), true, true)) {
                Object objInvoke = this.bounds.invoke(obj, Reflect.EMPTY_ARGS);
                if (f >= this.left.getFloat(objInvoke) && f2 >= this.top.getFloat(objInvoke) && f < this.right.getFloat(objInvoke) && f2 < this.bottom.getFloat(objInvoke)) {
                    Object objInvoke2 = this.config.invoke(obj, Reflect.EMPTY_ARGS);
                    if (((Boolean) this.contains.invoke(objInvoke2, this.click)).booleanValue() || ((Boolean) this.contains.invoke(objInvoke2, this.progress)).booleanValue() || ((Boolean) this.contains.invoke(objInvoke2, this.pager)).booleanValue()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    void reset() {
        cancelGestures();
        this.edgePasses = 0;
        this.claims = 0;
        this.frameDown = -1L;
        this.gesture = -1L;
        this.parentPasses = 0;
        this.parentDowns = 0;
        this.host = null;
        this.owner = null;
        this.atControl = false;
        this.inDown = false;
        this.cancelled = 0;
        this.delivered = 0;
        this.clipPasses = 0;
        this.stackPasses = 0;
        this.downs = 0;
        this.last = "none";
        this.lastComposeAction = -1;
    }

    String report() {
        return "QS touch: splitScroll=" + this.claims + " splitEdgePass=" + this.edgePasses + " splitLast=" + this.lastSplit + " range=" + this.initialScroll + "/" + this.initialMax + " parentDown=" + this.parentDowns + " parentPass=" + this.parentPasses + " downs=" + this.downs + " stackPass=" + this.stackPasses + " clipPass=" + this.clipPasses + " last=" + this.last + " composeDown=" + this.delivered + " cancel=" + this.cancelled + " composeLast=" + (this.lastComposeAction < 0 ? "none" : MotionEvent.actionToString(this.lastComposeAction) + "/" + this.lastComposeHandled);
    }
}
