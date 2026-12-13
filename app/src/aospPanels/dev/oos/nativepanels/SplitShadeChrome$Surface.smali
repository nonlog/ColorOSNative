.class final Ldev/oos/nativepanels/SplitShadeChrome$Surface;
.super Landroid/view/View;
.source "SplitShadeChrome.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/SplitShadeChrome;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Surface"
.end annotation


# instance fields
.field private final bounds:Landroid/graphics/Rect;

.field private draws:I

.field private final gutterId:I

.field private gutterPx:I

.field private final list:Landroid/view/View;

.field private final listPath:Landroid/graphics/Path;

.field private final localClip:Landroid/graphics/Rect;

.field private final margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

.field private final origin:[I

.field private final paint:Landroid/graphics/Paint;

.field private final qsAt:[I

.field private radius:I

.field private final radiusId:I

.field private final readPadding:Ljava/lang/reflect/Method;

.field private final sharedId:I

.field private final stackAt:[I

.field private systemPadding:F

.field private targetPadding:I

.field private final updatePadding:Ljava/lang/reflect/Method;

.field private writingPadding:Z


# direct methods
.method constructor <init>(Landroid/view/ViewGroup;Landroid/view/View;)V
    .locals 10

    .line 244
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 229
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->paint:Landroid/graphics/Paint;

    .line 230
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    const/4 v0, 0x2

    .line 231
    new-array v2, v0, [I

    iput-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    new-array v2, v0, [I

    iput-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->stackAt:[I

    new-array v2, v0, [I

    iput-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->qsAt:[I

    .line 234
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    .line 235
    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->listPath:Landroid/graphics/Path;

    const/4 v2, -0x1

    .line 237
    iput v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    .line 240
    new-instance v3, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    invoke-direct {v3}, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;-><init>()V

    iput-object v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    .line 245
    iput-object p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    const/4 v3, 0x0

    .line 248
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-string v5, "getTopPadding"

    const/4 v6, 0x0

    new-array v7, v6, [Ljava/lang/Class;

    invoke-virtual {v4, v5, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 249
    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-string v7, "updateTopPadding"

    new-array v8, v0, [Ljava/lang/Class;

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v6

    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v6, v8, v1

    invoke-virtual {v5, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_0
    move-object v4, v3

    .line 251
    :catch_1
    :goto_0
    iput-object v4, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->readPadding:Ljava/lang/reflect/Method;

    .line 252
    iput-object v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->updatePadding:Ljava/lang/reflect/Method;

    .line 253
    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v3, "shared_notification_container"

    const-string v4, "id"

    const-string v5, "com.android.systemui"

    invoke-virtual {v1, v3, v4, v5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->sharedId:I

    .line 254
    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result v1

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->setId(I)V

    .line 255
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->setImportantForAccessibility(I)V

    const/4 v0, 0x4

    .line 256
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->setVisibility(I)V

    .line 257
    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "notification_side_paddings_split"

    const-string v3, "dimen"

    invoke-virtual {v0, v1, v3, v5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->gutterId:I

    .line 258
    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "notification_corner_radius"

    invoke-virtual {v0, v1, v3, v5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->radiusId:I

    .line 259
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result p2

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v0, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p1, p0, p2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private dimension(II)I
    .locals 0

    if-eqz p1, :cond_0

    .line 263
    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p0

    return p0

    :cond_0
    int-to-float p1, p2

    .line 264
    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private restoreList()V
    .locals 4

    .line 289
    iget v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    if-ltz v0, :cond_0

    const/4 v1, -0x1

    .line 291
    iput v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    .line 293
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->readPadding:Ljava/lang/reflect/Method;

    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v0, :cond_0

    iget v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->systemPadding:F

    float-to-int v2, v1

    if-eq v2, v0, :cond_0

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->writePadding(F)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 296
    :catch_0
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->restore()V

    return-void
.end method

.method private setRowTop(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 281
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->updatePadding:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_2

    iget v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    if-ne p1, v0, :cond_0

    goto :goto_0

    .line 282
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->readPadding:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 283
    iget v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    if-gez v1, :cond_1

    int-to-float v1, v0

    iput v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->systemPadding:F

    .line 284
    :cond_1
    iput p1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    if-eq v0, p1, :cond_2

    int-to-float p1, p1

    .line 285
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->writePadding(F)V

    :cond_2
    :goto_0
    return-void
.end method

.method private writePadding(F)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 275
    iput-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->writingPadding:Z

    const/4 v0, 0x0

    .line 276
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->updatePadding:Ljava/lang/reflect/Method;

    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    filled-new-array {p1, v3}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 277
    iput-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->writingPadding:Z

    return-void

    :catchall_0
    move-exception p1

    iput-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->writingPadding:Z

    throw p1
.end method


# virtual methods
.method clipRows(Landroid/graphics/Canvas;)V
    .locals 0

    .line 311
    iget-object p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->listPath:Landroid/graphics/Path;

    invoke-virtual {p1, p0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    return-void
.end method

.method containsTouch(FF)Z
    .locals 4

    .line 314
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v0

    int-to-float v0, v0

    add-float/2addr p1, v0

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v0

    int-to-float v0, v0

    add-float/2addr p2, v0

    .line 315
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->left:I

    int-to-float v0, v0

    cmpg-float v0, p1, v0

    const/4 v1, 0x0

    if-ltz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->right:I

    int-to-float v0, v0

    cmpl-float v0, p1, v0

    if-gez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    cmpg-float v0, p2, v0

    if-ltz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    int-to-float v0, v0

    cmpl-float v0, p2, v0

    if-ltz v0, :cond_0

    goto :goto_0

    .line 316
    :cond_0
    iget v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->radius:I

    int-to-float v0, v0

    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result v2

    iget-object v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    move-result v0

    .line 317
    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    int-to-float v2, v2

    add-float/2addr v2, v0

    iget-object v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->right:I

    int-to-float v3, v3

    sub-float/2addr v3, v0

    invoke-static {p1, v3}, Ljava/lang/Math;->min(FF)F

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v2

    sub-float/2addr p1, v2

    .line 318
    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->top:I

    int-to-float v2, v2

    add-float/2addr v2, v0

    iget-object p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    int-to-float p0, p0

    sub-float/2addr p0, v0

    invoke-static {p2, p0}, Ljava/lang/Math;->min(FF)F

    move-result p0

    invoke-static {v2, p0}, Ljava/lang/Math;->max(FF)F

    move-result p0

    sub-float/2addr p2, p0

    mul-float/2addr p1, p1

    mul-float/2addr p2, p2

    add-float/2addr p1, p2

    mul-float/2addr v0, v0

    cmpg-float p0, p1, v0

    if-gtz p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    :goto_0
    return v1
.end method

.method forList(Landroid/view/View;)Z
    .locals 1

    .line 309
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    if-ne v0, p1, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->isShown()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/graphics/Rect;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method hideColumn()V
    .locals 2

    .line 300
    invoke-direct {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->restoreList()V

    .line 301
    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getVisibility()I

    move-result v0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    .line 302
    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->setVisibility(I)V

    .line 303
    iget-object p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 9

    .line 380
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->left:I

    int-to-float v2, v0

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v3, v0

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->right:I

    int-to-float v4, v0

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    int-to-float v5, v0

    iget v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->radius:I

    int-to-float v6, v0

    int-to-float v7, v0

    iget-object v8, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->paint:Landroid/graphics/Paint;

    move-object v1, p1

    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 381
    iget p1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->draws:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->draws:I

    return-void
.end method

.method onSystemPadding(F)F
    .locals 1

    .line 269
    iget-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->writingPadding:Z

    if-nez v0, :cond_1

    iget v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    if-gez v0, :cond_0

    goto :goto_0

    .line 270
    :cond_0
    iput p1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->systemPadding:F

    int-to-float p0, v0

    return p0

    :cond_1
    :goto_0
    return p1
.end method

.method ownsList(Landroid/view/View;)Z
    .locals 0

    .line 307
    iget-object p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    if-ne p1, p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method place(Landroid/view/View;Landroid/view/View;II)Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 327
    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getWidth()I

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_f

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getHeight()I

    move-result v2

    if-eqz v2, :cond_f

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v2

    if-eqz v2, :cond_f

    invoke-virtual {v1}, Landroid/view/View;->isShown()Z

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_5

    .line 331
    :cond_0
    iget-object v2, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getLocationInWindow([I)V

    .line 332
    iget-object v2, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->stackAt:[I

    invoke-virtual {v1, v2}, Landroid/view/View;->getLocationInWindow([I)V

    .line 333
    invoke-static/range {p2 .. p2}, Ldev/oos/nativepanels/SplitShadeChrome;->qsSlot(Landroid/view/View;)Landroid/view/View;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    .line 334
    iget-object v5, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->qsAt:[I

    invoke-virtual {v2, v5}, Landroid/view/View;->getLocationInWindow([I)V

    .line 335
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v5

    iget-object v6, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->stackAt:[I

    aget v6, v6, v3

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 336
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getLayoutDirection()I

    move-result v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_1

    move v7, v8

    goto :goto_0

    :cond_1
    move v7, v3

    .line 337
    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v9

    invoke-static {v9, v5}, Ldev/oos/nativepanels/SplitShadeChrome;->narrow(II)Z

    move-result v9

    if-eqz v9, :cond_3

    .line 338
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    add-int/2addr v6, v2

    div-int/lit8 v2, v5, 0x2

    if-le v6, v2, :cond_2

    :goto_1
    move v2, v8

    goto :goto_2

    :cond_2
    move v2, v3

    goto :goto_2

    .line 339
    :cond_3
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v6

    invoke-static {v6, v5}, Ldev/oos/nativepanels/SplitShadeChrome;->narrow(II)Z

    move-result v6

    if-eqz v6, :cond_4

    iget-object v6, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->qsAt:[I

    aget v6, v6, v3

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    add-int/2addr v6, v2

    div-int/lit8 v2, v5, 0x2

    if-ge v6, v2, :cond_2

    goto :goto_1

    :cond_4
    if-nez v7, :cond_2

    goto :goto_1

    .line 340
    :goto_2
    div-int/lit8 v6, v5, 0x2

    .line 341
    iget v7, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->gutterId:I

    const/16 v9, 0x10

    invoke-direct {v0, v7, v9}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->dimension(II)I

    move-result v7

    .line 342
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v10

    .line 343
    invoke-static {v10}, Ldev/oos/nativepanels/SplitShadeChrome;->safeInsets(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v11

    if-eqz v2, :cond_5

    move v12, v6

    goto :goto_3

    .line 344
    :cond_5
    iget v12, v11, Landroid/graphics/Insets;->left:I

    :goto_3
    if-eqz v2, :cond_6

    .line 345
    iget v2, v11, Landroid/graphics/Insets;->right:I

    sub-int v6, v5, v2

    :cond_6
    move-object/from16 v2, p2

    .line 346
    invoke-static {v2, v10}, Ldev/oos/nativepanels/SplitShadeChrome;->barHeight(Landroid/view/View;Landroid/view/WindowInsets;)I

    move-result v2

    .line 347
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v4

    invoke-static {v10}, Ldev/oos/nativepanels/SplitShadeChrome;->bottomInset(Landroid/view/WindowInsets;)I

    move-result v5

    sub-int/2addr v4, v5

    if-lt v2, v4, :cond_7

    .line 348
    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->hideColumn()V

    return v3

    .line 349
    :cond_7
    iget v5, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->sharedId:I

    if-eqz v5, :cond_8

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    instance-of v10, v5, Landroid/view/View;

    if-eqz v10, :cond_8

    check-cast v5, Landroid/view/View;

    invoke-virtual {v5}, Landroid/view/View;->getId()I

    move-result v5

    iget v10, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->sharedId:I

    if-ne v5, v10, :cond_8

    .line 350
    iget-object v5, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    invoke-virtual {v5, v1, v2, v4}, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->fit(Landroid/view/View;II)V

    .line 353
    :cond_8
    invoke-static {v1, v3}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result v5

    .line 354
    invoke-static {v2, v5}, Ljava/lang/Math;->max(II)I

    move-result v10

    .line 355
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v11

    add-int/2addr v5, v11

    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    move-result v4

    .line 356
    iput v7, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->gutterPx:I

    add-int/2addr v2, v7

    .line 357
    invoke-static {v1, v3}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result v1

    sub-int/2addr v2, v1

    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-direct {v0, v1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->setRowTop(I)V

    .line 358
    iget-object v1, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    aget v1, v1, v3

    sub-int/2addr v12, v1

    invoke-static {v3, v12}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getWidth()I

    move-result v2

    iget-object v5, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    aget v5, v5, v3

    sub-int/2addr v6, v5

    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    move-result v2

    .line 359
    iget-object v5, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    aget v5, v5, v8

    sub-int/2addr v10, v5

    invoke-static {v3, v10}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getHeight()I

    move-result v6

    iget-object v7, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    aget v7, v7, v8

    sub-int/2addr v4, v7

    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    if-ge v1, v2, :cond_e

    if-lt v5, v4, :cond_9

    goto/16 :goto_4

    :cond_9
    const v6, 0xffffff

    and-int v6, p3, v6

    shl-int/lit8 v7, p4, 0x18

    or-int/2addr v6, v7

    .line 362
    iget v7, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->radiusId:I

    invoke-direct {v0, v7, v9}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->dimension(II)I

    move-result v7

    .line 363
    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    aget v9, v9, v3

    iget-object v10, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->stackAt:[I

    aget v10, v10, v3

    sub-int/2addr v9, v10

    iget-object v10, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-virtual {v10}, Landroid/view/View;->getScrollX()I

    move-result v10

    add-int/2addr v9, v10

    iget-object v10, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->origin:[I

    aget v10, v10, v8

    iget-object v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->stackAt:[I

    aget v11, v11, v8

    sub-int/2addr v10, v11

    iget-object v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-virtual {v11}, Landroid/view/View;->getScrollY()I

    move-result v11

    add-int/2addr v10, v11

    .line 364
    iget-object v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v11, v11, Landroid/graphics/Rect;->left:I

    add-int v12, v1, v9

    if-ne v11, v12, :cond_a

    iget-object v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v11, v11, Landroid/graphics/Rect;->top:I

    add-int v13, v5, v10

    if-ne v11, v13, :cond_a

    iget-object v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v11, v11, Landroid/graphics/Rect;->right:I

    add-int v13, v2, v9

    if-ne v11, v13, :cond_a

    iget-object v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v11, v11, Landroid/graphics/Rect;->bottom:I

    add-int v13, v4, v10

    if-ne v11, v13, :cond_a

    iget v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->radius:I

    if-ne v11, v7, :cond_a

    .line 365
    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getVisibility()I

    move-result v11

    if-eqz v11, :cond_b

    .line 366
    :cond_a
    iget-object v11, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    add-int v13, v5, v10

    add-int/2addr v9, v2

    add-int/2addr v10, v4

    invoke-virtual {v11, v12, v13, v9, v10}, Landroid/graphics/Rect;->set(IIII)V

    .line 367
    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->listPath:Landroid/graphics/Path;

    invoke-virtual {v9}, Landroid/graphics/Path;->rewind()V

    .line 368
    iget-object v10, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->listPath:Landroid/graphics/Path;

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->left:I

    int-to-float v11, v9

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->top:I

    int-to-float v12, v9

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->right:I

    int-to-float v13, v9

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->bottom:I

    int-to-float v14, v9

    int-to-float v15, v7

    sget-object v17, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    move/from16 v16, v15

    invoke-virtual/range {v10 .. v17}, Landroid/graphics/Path;->addRoundRect(FFFFFFLandroid/graphics/Path$Direction;)V

    .line 369
    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-virtual {v9}, Landroid/view/View;->invalidate()V

    .line 371
    :cond_b
    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->left:I

    if-ne v9, v1, :cond_c

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->right:I

    if-ne v9, v2, :cond_c

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->top:I

    if-ne v9, v5, :cond_c

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->bottom:I

    if-ne v9, v4, :cond_c

    iget v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->radius:I

    if-ne v9, v7, :cond_c

    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->paint:Landroid/graphics/Paint;

    .line 372
    invoke-virtual {v9}, Landroid/graphics/Paint;->getColor()I

    move-result v9

    if-eq v9, v6, :cond_d

    .line 373
    :cond_c
    iget-object v9, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    invoke-virtual {v9, v1, v5, v2, v4}, Landroid/graphics/Rect;->set(IIII)V

    iput v7, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->radius:I

    iget-object v1, v0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->paint:Landroid/graphics/Paint;

    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->invalidate()V

    .line 375
    :cond_d
    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->setVisibility(I)V

    return v8

    .line 360
    :cond_e
    :goto_4
    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->hideColumn()V

    return v3

    .line 328
    :cond_f
    :goto_5
    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->hideColumn()V

    return v3
.end method

.method scrollEnd(I)I
    .locals 2

    .line 323
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->localClip:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->list:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    move-result v1

    sub-int/2addr v0, v1

    iget p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->gutterPx:I

    const/4 v1, 0x0

    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    sub-int/2addr p0, p1

    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    sub-int/2addr v0, p0

    return v0
.end method

.method status()Ljava/lang/String;
    .locals 2

    .line 383
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->bounds:Landroid/graphics/Rect;

    invoke-virtual {v1}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " rowTopPadding="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->targetPadding:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " draws="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->draws:I

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
