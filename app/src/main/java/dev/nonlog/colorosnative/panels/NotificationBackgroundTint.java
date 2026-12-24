package dev.nonlog.colorosnative.panels;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

final class NotificationBackgroundTint {
    private static final ThreadLocal<Boolean> DRAWING = new ThreadLocal<>();
    private final Paint paint = new Paint();
    private final RectF bounds = new RectF();
    private boolean hasColor;
    private int lastColor;

    interface Draw {
        Object run() throws Throwable;
    }

    NotificationBackgroundTint() {
    }

    void setColor(int i) {
        if (this.hasColor && this.lastColor == i) {
            return;
        }
        this.hasColor = true;
        this.lastColor = i;
        this.paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    Object draw(Canvas canvas, View view, int i, int i2, Draw draw) throws Throwable {
        this.bounds.set(0.0f, 0.0f, Math.max(view.getWidth(), i), Math.max(view.getHeight(), i2));
        view.getMatrix().mapRect(this.bounds);
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        this.bounds.offset(view.getLeft() - (view2 == null ? 0 : view2.getScrollX()), view.getTop() - (view2 != null ? view2.getScrollY() : 0));
        return drawLayer(canvas, draw);
    }

    Object draw(Canvas canvas, Rect rect, Draw draw) throws Throwable {
        this.bounds.set(rect);
        return drawLayer(canvas, draw);
    }

    private Object drawLayer(Canvas canvas, Draw draw) throws Throwable {
        Boolean bool = Boolean.TRUE;
        ThreadLocal<Boolean> threadLocal = DRAWING;
        if (!bool.equals(threadLocal.get()) && !this.bounds.isEmpty()) {
            try {
                int iSaveLayer = canvas.saveLayer(this.bounds, this.paint);
                threadLocal.set(true);
                try {
                    return draw.run();
                } finally {
                    DRAWING.remove();
                    canvas.restoreToCount(iSaveLayer);
                }
            } catch (RuntimeException unused) {
                return draw.run();
            }
        }
        return draw.run();
    }
}
