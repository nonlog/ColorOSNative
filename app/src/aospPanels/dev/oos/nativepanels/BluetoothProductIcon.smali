.class final Ldev/oos/nativepanels/BluetoothProductIcon;
.super Landroid/graphics/drawable/Drawable;
.source "BluetoothProductIcon.java"


# instance fields
.field private final frame:Landroid/graphics/Path;

.field private final image:Landroid/graphics/RectF;

.field private final inset:I

.field private final mask:Landroid/graphics/Path;

.field private final outline:Landroid/graphics/Paint;

.field private final outlineAlpha:I

.field private final photo:Landroid/graphics/Bitmap;

.field private final surface:Landroid/graphics/Paint;


# direct methods
.method constructor <init>(Landroid/graphics/Bitmap;Landroid/graphics/Path;Landroid/graphics/Paint;I)V
    .locals 2

    .line 26
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 19
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->surface:Landroid/graphics/Paint;

    .line 23
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->frame:Landroid/graphics/Path;

    .line 24
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->image:Landroid/graphics/RectF;

    .line 27
    iput-object p1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->photo:Landroid/graphics/Bitmap;

    .line 28
    iput-object p2, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->mask:Landroid/graphics/Path;

    .line 29
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, p3}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    iput-object p1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->outline:Landroid/graphics/Paint;

    .line 30
    invoke-virtual {p3}, Landroid/graphics/Paint;->getAlpha()I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->outlineAlpha:I

    .line 31
    iput p4, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->inset:I

    const/4 p0, -0x1

    .line 32
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 56
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->image:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 57
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->frame:Landroid/graphics/Path;

    iget-object v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->surface:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 59
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->photo:Landroid/graphics/Bitmap;

    iget-object v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->image:Landroid/graphics/RectF;

    iget-object v2, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->surface:Landroid/graphics/Paint;

    const/4 v3, 0x0

    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 60
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->frame:Landroid/graphics/Path;

    iget-object p0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->outline:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, p0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method public getAlpha()I
    .locals 0

    .line 69
    iget-object p0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->surface:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/graphics/Paint;->getAlpha()I

    move-result p0

    return p0
.end method

.method public getOpacity()I
    .locals 0

    const/4 p0, -0x3

    return p0
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 9

    .line 36
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    int-to-float v0, v0

    .line 37
    iget-object v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->outline:Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v1

    sub-float v1, v0, v1

    .line 38
    iget-object v2, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->frame:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->rewind()V

    .line 39
    iget-object v2, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->image:Landroid/graphics/RectF;

    invoke-virtual {v2}, Landroid/graphics/RectF;->setEmpty()V

    const/4 v2, 0x0

    cmpg-float v2, v1, v2

    if-gtz v2, :cond_0

    return-void

    .line 41
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Rect;->exactCenterX()F

    move-result v2

    invoke-virtual {p1}, Landroid/graphics/Rect;->exactCenterY()F

    move-result p1

    .line 43
    new-instance v3, Landroid/graphics/Matrix;

    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    const/high16 v4, 0x42c80000    # 100.0f

    div-float v4, v1, v4

    .line 44
    invoke-virtual {v3, v4, v4}, Landroid/graphics/Matrix;->setScale(FF)V

    const/high16 v4, 0x40000000    # 2.0f

    div-float v5, v1, v4

    sub-float v6, v2, v5

    sub-float v5, p1, v5

    .line 45
    invoke-virtual {v3, v6, v5}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 46
    iget-object v5, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->mask:Landroid/graphics/Path;

    iget-object v6, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->frame:Landroid/graphics/Path;

    invoke-virtual {v5, v3, v6}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 49
    iget v3, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->inset:I

    int-to-float v3, v3

    const/high16 v5, 0x40800000    # 4.0f

    div-float v5, v0, v5

    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    move-result v3

    mul-float/2addr v3, v4

    sub-float/2addr v0, v3

    float-to-double v5, v1

    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v7

    div-double/2addr v5, v7

    double-to-float v1, v5

    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    move-result v0

    .line 50
    iget-object v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->photo:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    iget-object v3, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->photo:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    .line 51
    iget-object v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->photo:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    int-to-float v1, v1

    mul-float/2addr v1, v0

    div-float/2addr v1, v4

    iget-object v3, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->photo:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v3, v0

    div-float/2addr v3, v4

    .line 52
    iget-object p0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->image:Landroid/graphics/RectF;

    sub-float v0, v2, v1

    sub-float v4, p1, v3

    add-float/2addr v2, v1

    add-float/2addr p1, v3

    invoke-virtual {p0, v0, v4, v2, p1}, Landroid/graphics/RectF;->set(FFFF)V

    return-void
.end method

.method public setAlpha(I)V
    .locals 2

    .line 64
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->surface:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 65
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->outline:Landroid/graphics/Paint;

    iget v1, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->outlineAlpha:I

    mul-int/2addr v1, p1

    div-int/lit16 v1, v1, 0xff

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 66
    invoke-virtual {p0}, Ldev/oos/nativepanels/BluetoothProductIcon;->invalidateSelf()V

    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 72
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->surface:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 73
    iget-object v0, p0, Ldev/oos/nativepanels/BluetoothProductIcon;->outline:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 74
    invoke-virtual {p0}, Ldev/oos/nativepanels/BluetoothProductIcon;->invalidateSelf()V

    return-void
.end method
