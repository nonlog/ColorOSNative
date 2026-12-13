.class final Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;
.super Ljava/lang/Object;
.source "NotificationOverlayCorners.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationOverlayCorners;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "GradientShape"
.end annotation


# instance fields
.field final drawable:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/graphics/drawable/GradientDrawable;",
            ">;"
        }
    .end annotation
.end field

.field original:[F

.field originalRadius:F

.field owned:Z

.field written:[F


# direct methods
.method constructor <init>(Landroid/graphics/drawable/GradientDrawable;)V
    .locals 1

    .line 260
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->drawable:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method apply(FF)Z
    .locals 5

    .line 274
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->drawable:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/GradientDrawable;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 276
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/GradientDrawable;->getCornerRadii()[F

    move-result-object v2

    .line 277
    iget-boolean v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->owned:Z

    if-eqz v3, :cond_1

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->written:[F

    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([F[F)Z

    move-result v3

    if-nez v3, :cond_3

    :cond_1
    if-nez v2, :cond_2

    const/4 v3, 0x0

    goto :goto_0

    .line 278
    :cond_2
    invoke-virtual {v2}, [F->clone()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [F

    :goto_0
    iput-object v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->original:[F

    .line 279
    invoke-virtual {v0}, Landroid/graphics/drawable/GradientDrawable;->getCornerRadius()F

    move-result v3

    iput v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->originalRadius:F

    .line 281
    :cond_3
    invoke-static {v2, p1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$smhasRadii([FFF)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_4

    .line 282
    iput-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->written:[F

    .line 283
    iput-boolean v4, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->owned:Z

    return v1

    :cond_4
    const/16 v2, 0x8

    .line 286
    new-array v2, v2, [F

    aput p1, v2, v1

    aput p1, v2, v4

    const/4 v1, 0x2

    aput p1, v2, v1

    const/4 v1, 0x3

    aput p1, v2, v1

    const/4 p1, 0x4

    aput p2, v2, p1

    const/4 p1, 0x5

    aput p2, v2, p1

    const/4 p1, 0x6

    aput p2, v2, p1

    const/4 p1, 0x7

    aput p2, v2, p1

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->written:[F

    .line 287
    iput-boolean v4, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->owned:Z

    .line 288
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    return v4
.end method

.method nativeSource(FFFF)V
    .locals 2

    .line 263
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->drawable:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/GradientDrawable;

    .line 264
    iget-boolean v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->owned:Z

    if-nez v1, :cond_2

    if-nez v0, :cond_0

    goto :goto_0

    .line 265
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/GradientDrawable;->getCornerRadii()[F

    move-result-object v0

    .line 266
    invoke-static {v0, p1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$smhasRadii([FFF)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const/16 p1, 0x8

    .line 267
    new-array p1, p1, [F

    const/4 p2, 0x0

    aput p3, p1, p2

    const/4 p2, 0x1

    aput p3, p1, p2

    const/4 v1, 0x2

    aput p3, p1, v1

    const/4 v1, 0x3

    aput p3, p1, v1

    const/4 p3, 0x4

    aput p4, p1, p3

    const/4 p3, 0x5

    aput p4, p1, p3

    const/4 p3, 0x6

    aput p4, p1, p3

    const/4 p3, 0x7

    aput p4, p1, p3

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->original:[F

    .line 269
    invoke-virtual {v0}, [F->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [F

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->written:[F

    .line 270
    iput-boolean p2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->owned:Z

    :cond_2
    :goto_0
    return-void
.end method

.method restore()Z
    .locals 4

    .line 293
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->owned:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 294
    :cond_0
    iput-boolean v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->owned:Z

    .line 295
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->drawable:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/GradientDrawable;

    if-eqz v0, :cond_3

    .line 296
    invoke-virtual {v0}, Landroid/graphics/drawable/GradientDrawable;->getCornerRadii()[F

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->written:[F

    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([F[F)Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    .line 297
    :cond_1
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->original:[F

    if-nez v2, :cond_2

    iget p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->originalRadius:F

    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    goto :goto_0

    .line 298
    :cond_2
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->written:[F

    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([F[F)Z

    move-result v2

    if-nez v2, :cond_3

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->original:[F

    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_3
    :goto_1
    return v1
.end method
