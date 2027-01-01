package dev.nonlog.colorosnative.panels;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Predicate;

final class FluidCardClip {
    private Class<?> rowType;
    private final Path mask = new Path();
    private int lastLeft = Integer.MIN_VALUE;
    private int lastTop;
    private int lastRight;
    private int lastBottom;
    private float lastRadius = Float.NaN;
    private final Outline outline = new Outline();
    private final Rect bounds = new Rect();
    private final Set<View> clipped = Collections.newSetFromMap(new WeakHashMap());

    FluidCardClip() {
    }

    void install(PanelRuntime panelRuntime, final Predicate<View> predicate) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow");
        Method declaredMethod = clsType.getDeclaredMethod("dispatchDraw", Canvas.class);
        final Method method = Reflect.method(clsType, "getEntry", new Class[0]);
        final Method method2 = Reflect.method(method.getReturnType(), "getCustomView", new Class[0]);
        final Method method3 = Reflect.method(clsType, "getActualHeight", new Class[0]);
        final Method method4 = Reflect.method(clsType, "getTranslation", new Class[0]);
        final Method method5 = Reflect.method(clsType, "getGuideTipsController", new Class[0]);
        final Method method6 = Reflect.method(method5.getReturnType(), "isTipsViewVisible", new Class[0]);
        final Field field = Reflect.field(clsType, "isLaunchAnimationRunning");
        final Field field2 = Reflect.field(clsType, "_isExpandAnimationRunning");
        panelRuntime.module.hook(declaredMethod).setId("native-panels:fluid-card-clip").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(predicate, field, field2, method4, method, method2, method6, method5, method3, chain);
            }
        });
        this.rowType = clsType;
    }

    public /* synthetic */ Object lambda$install$0(Predicate predicate, Field field, Field field2, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, XposedInterface.Chain chain) throws Throwable {
        View view = (View) chain.getThisObject();
        if (!predicate.test(view) || field.getBoolean(view) || field2.getBoolean(view) || ((Float) method.invoke(view, Reflect.EMPTY_ARGS)).floatValue() != 0.0f) {
            return chain.proceed();
        }
        Object objInvoke = method2.invoke(view, Reflect.EMPTY_ARGS);
        if (objInvoke != null) {
            Object objInvoke2 = method3.invoke(objInvoke, Reflect.EMPTY_ARGS);
            if (objInvoke2 instanceof View) {
                View view2 = (View) objInvoke2;
                Object guide = method5.invoke(view, Reflect.EMPTY_ARGS);
                boolean tipsVisible = guide != null && Boolean.TRUE.equals(method4.invoke(guide, Reflect.EMPTY_ARGS));
                if (view2.getParent() == view && view2.isShown() && view2.getMatrix().isIdentity() && !tipsVisible) {
                    Path pathPathFor = pathFor(view2, ((Integer) method6.invoke(view, Reflect.EMPTY_ARGS)).intValue());
                    if (pathPathFor == null) {
                        return chain.proceed();
                    }
                    this.clipped.add(view);
                    Canvas canvas = (Canvas) chain.getArg(0);
                    int iSave = canvas.save();
                    try {
                        canvas.clipPath(pathPathFor);
                        return chain.proceed();
                    } finally {
                        canvas.restoreToCount(iSave);
                    }
                }
            }
        }
        return chain.proceed();
    }

    Path pathFor(View view, int i) {
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int iMin = Math.min(view.getBottom(), i);
        if (right <= left || iMin <= top) {
            return null;
        }
        float fMax = view.getResources().getDisplayMetrics().density * 24.0f;
        if (view.getOutlineProvider() != null) {
            this.outline.setEmpty();
            view.getOutlineProvider().getOutline(view, this.outline);
            if (this.outline.getRect(this.bounds) && this.bounds.left == 0 && this.bounds.top == 0 && this.bounds.right == view.getWidth() && this.bounds.bottom == view.getHeight()) {
                fMax = Math.max(fMax, this.outline.getRadius());
            }
        }
        float fMin = Math.min(fMax, Math.min(right - left, iMin - top) / 2.0f);
        if (left != this.lastLeft || top != this.lastTop || right != this.lastRight || iMin != this.lastBottom || fMin != this.lastRadius) {
            this.lastLeft = left;
            this.lastTop = top;
            this.lastRight = right;
            this.lastBottom = iMin;
            this.lastRadius = fMin;
            this.mask.rewind();
            this.mask.addRoundRect(left, top, right, iMin, fMin, fMin, Path.Direction.CW);
        }
        return this.mask;
    }

    void invalidateIfRow(View view) {
        Class<?> cls = this.rowType;
        if (cls == null || !cls.isInstance(view) || this.clipped.contains(view)) {
            return;
        }
        view.invalidate();
    }

    void clear() {
        Iterator<View> it = this.clipped.iterator();
        while (it.hasNext()) {
            it.next().invalidate();
        }
        this.clipped.clear();
    }
}
