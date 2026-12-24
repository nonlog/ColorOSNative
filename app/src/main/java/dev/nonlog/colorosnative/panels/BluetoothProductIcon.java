package dev.nonlog.colorosnative.panels;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

final class BluetoothProductIcon extends Drawable {
    private final Path frame;
    private final RectF image;
    private final int inset;
    private final Path mask;
    private final Paint outline;
    private final int outlineAlpha;
    private final Bitmap photo;
    private static final float SQRT2_INV = 0.70710678f;
    private final Matrix transformMatrix = new Matrix();
    private final Paint surface;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    BluetoothProductIcon(Bitmap bitmap, Path path, Paint paint, int i) {
        Paint paint2 = new Paint(3);
        this.surface = paint2;
        this.frame = new Path();
        this.image = new RectF();
        this.photo = bitmap;
        this.mask = path;
        this.outline = new Paint(paint);
        this.outlineAlpha = paint.getAlpha();
        this.inset = i;
        paint2.setColor(-1);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        float fMin = Math.min(rect.width(), rect.height());
        float strokeWidth = fMin - this.outline.getStrokeWidth();
        this.frame.rewind();
        this.image.setEmpty();
        if (strokeWidth <= 0.0f) {
            return;
        }
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        Matrix matrix = this.transformMatrix;
        float f = strokeWidth / 100.0f;
        matrix.setScale(f, f);
        float f2 = strokeWidth / 2.0f;
        matrix.postTranslate(fExactCenterX - f2, fExactCenterY - f2);
        this.mask.transform(matrix, this.frame);
        float fMin2 = Math.min(fMin - (Math.min(this.inset, fMin / 4.0f) * 2.0f), strokeWidth * SQRT2_INV) / Math.max(this.photo.getWidth(), this.photo.getHeight());
        float width = (this.photo.getWidth() * fMin2) / 2.0f;
        float height = (this.photo.getHeight() * fMin2) / 2.0f;
        this.image.set(fExactCenterX - width, fExactCenterY - height, fExactCenterX + width, fExactCenterY + height);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.image.isEmpty()) {
            return;
        }
        canvas.drawPath(this.frame, this.surface);
        canvas.drawBitmap(this.photo, (Rect) null, this.image, this.surface);
        canvas.drawPath(this.frame, this.outline);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.surface.setAlpha(i);
        this.outline.setAlpha((this.outlineAlpha * i) / 255);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.surface.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.surface.setColorFilter(colorFilter);
        this.outline.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
