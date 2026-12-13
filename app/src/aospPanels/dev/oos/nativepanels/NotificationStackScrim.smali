.class final Ldev/oos/nativepanels/NotificationStackScrim;
.super Ljava/lang/Object;
.source "NotificationStackScrim.java"


# instance fields
.field private final bounds:Landroid/graphics/Rect;

.field private controller:Ljava/lang/Object;

.field private drawHost:Landroid/view/View;

.field private draws:I

.field private effectiveSplit:Z

.field private firstAlpha:I

.field private firstHost:Ljava/lang/String;

.field private firstShade:F

.field private firstTop:I

.field private final hostPos:[I

.field private installed:Z

.field private lastClip:Ljava/lang/reflect/Field;

.field private lastColumn:Ljava/lang/String;

.field private lastDrawAlpha:I

.field private layer:Landroid/view/View;

.field private maxTop:I

.field private minHeight:Ljava/lang/reflect/Field;

.field private minTop:I

.field private nativeScrim:Landroid/view/View;

.field private final paint:Landroid/graphics/Paint;

.field private paintedTop:I

.field private panel:Landroid/view/View;

.field private panelType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private problem:Ljava/lang/String;

.field private final radii:[F

.field private rawFirst:I

.field private rawMax:I

.field private rawMin:I

.field private rawTop:I

.field private screenCorner:Ljava/lang/reflect/Field;

.field private scrimId:I

.field private final scrimPos:[I

.field private shadeFraction:F

.field private final shape:Landroid/graphics/Path;

.field private splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

.field private splitShade:Z

.field private stack:Landroid/view/View;

.field private stackId:I

.field private surfaceColor:Ljava/lang/reflect/Method;

.field private tracking:Z

.field private visible:Z

.field private windowType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$CAEqcf7tdTSYCcG-yfYg9gsEeRU(Ldev/oos/nativepanels/NotificationStackScrim;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/NotificationStackScrim;->lambda$install$4(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$WlQjCYM3-1la2fndJZbYWIrLu9U(Ldev/oos/nativepanels/NotificationStackScrim;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationStackScrim;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$rTbc2IrFGVizCj9mDWsMA7ZxK3I(Ldev/oos/nativepanels/NotificationStackScrim;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationStackScrim;->lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$ulx0wpfkF6EvWCphgmoUZoFowSM(Ldev/oos/nativepanels/NotificationStackScrim;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationStackScrim;->lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$xPLeswks3eW1NMu4rt90BHYIJh0(Ldev/oos/nativepanels/NotificationStackScrim;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationStackScrim;->lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetdrawHost(Ldev/oos/nativepanels/NotificationStackScrim;)Landroid/view/View;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$mdrawSurface(Ldev/oos/nativepanels/NotificationStackScrim;Landroid/graphics/Canvas;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationStackScrim;->drawSurface(Landroid/graphics/Canvas;)V

    return-void
.end method

.method constructor <init>()V
    .locals 2

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->paint:Landroid/graphics/Paint;

    .line 21
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->shape:Landroid/graphics/Path;

    .line 22
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->bounds:Landroid/graphics/Rect;

    const/4 v0, 0x2

    .line 23
    new-array v1, v0, [I

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->hostPos:[I

    new-array v0, v0, [I

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->scrimPos:[I

    const/16 v0, 0x8

    .line 24
    new-array v0, v0, [F

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->radii:[F

    .line 35
    const-string v0, "none"

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->lastColumn:Ljava/lang/String;

    .line 40
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstHost:Ljava/lang/String;

    .line 42
    const-string v0, ""

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    return-void
.end method

.method static cornerAtTop(FFF)F
    .locals 2

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-gtz v1, :cond_0

    return v0

    :cond_0
    const/high16 v1, 0x3f800000    # 1.0f

    div-float/2addr p2, p1

    .line 289
    invoke-static {v1, p2}, Ljava/lang/Math;->min(FF)F

    move-result p2

    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    move-result p2

    sub-float/2addr p1, p0

    mul-float/2addr p1, p2

    add-float/2addr p0, p1

    return p0
.end method

.method private drawSurface(Landroid/graphics/Canvas;)V
    .locals 2

    .line 137
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->visible:Z

    if-nez v0, :cond_0

    return-void

    .line 138
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->shape:Landroid/graphics/Path;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 139
    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->draws:I

    const/4 v0, 0x1

    add-int/2addr p1, v0

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->draws:I

    .line 140
    iget-boolean p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->tracking:Z

    if-nez p1, :cond_2

    .line 141
    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawTop:I

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMax:I

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMin:I

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawFirst:I

    .line 142
    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->paintedTop:I

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->maxTop:I

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->minTop:I

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstTop:I

    .line 143
    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->shadeFraction:F

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstShade:F

    .line 144
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/graphics/Paint;->getAlpha()I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstAlpha:I

    .line 145
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    if-ne p1, v1, :cond_1

    const-string p1, "window"

    goto :goto_0

    :cond_1
    const-string p1, "panel"

    :goto_0
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstHost:Ljava/lang/String;

    .line 146
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->tracking:Z

    goto :goto_1

    .line 148
    :cond_2
    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMin:I

    iget v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawTop:I

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMin:I

    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMax:I

    iget v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawTop:I

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMax:I

    .line 149
    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->minTop:I

    iget v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->paintedTop:I

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->minTop:I

    iget p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->maxTop:I

    iget v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->paintedTop:I

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->maxTop:I

    .line 151
    :goto_1
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/graphics/Paint;->getAlpha()I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->lastDrawAlpha:I

    return-void
.end method

.method static fraction(FF)F
    .locals 2

    .line 308
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const v0, 0x3e99999a    # 0.3f

    div-float/2addr p0, v0

    const/high16 v0, 0x3f800000    # 1.0f

    .line 309
    invoke-static {v0, p0}, Ljava/lang/Math;->min(FF)F

    move-result p0

    invoke-static {v1, p0}, Ljava/lang/Math;->max(FF)F

    move-result p0

    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    sub-float/2addr v0, p1

    mul-float/2addr p0, v0

    return p0

    :cond_1
    :goto_0
    return v1
.end method

.method private synthetic lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 62
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Canvas;

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/NotificationStackScrim;->drawSurface(Landroid/graphics/Canvas;)V

    .line 63
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 69
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 70
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-eqz v1, :cond_1

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->forList(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 71
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Canvas;

    .line 72
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    move-result v1

    .line 74
    :try_start_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->clipRows(Landroid/graphics/Canvas;)V

    .line 75
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-object p0

    :catchall_0
    move-exception p0

    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    throw p0

    .line 70
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 80
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/MotionEvent;

    .line 81
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-eqz v2, :cond_0

    .line 82
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->forList(Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-virtual {p0, v2, v1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->containsTouch(FF)Z

    move-result p0

    if-nez p0, :cond_0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 83
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 88
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-eqz v0, :cond_2

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->ownsList(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 89
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    .line 90
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->onSystemPadding(F)F

    move-result p0

    cmpl-float v0, v0, p0

    if-nez v0, :cond_1

    .line 91
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    filled-new-array {p0, v0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 88
    :cond_2
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$4(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 99
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 100
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Landroid/view/View;

    .line 101
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-eqz v1, :cond_2

    invoke-virtual {v1, p4}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->forList(Landroid/view/View;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    .line 102
    :cond_0
    invoke-virtual {p1, p4}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p1

    invoke-virtual {p2, p4}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p2

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-nez p3, :cond_1

    const/4 p3, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {p3, p4}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p3

    :goto_0
    invoke-virtual {p0, p3}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->scrollEnd(I)I

    move-result p0

    invoke-static {v0, p1, p2, p0}, Ldev/oos/nativepanels/NotificationStackScrim;->scrollRange(IIII)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 101
    :cond_2
    :goto_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$release$6(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 1

    .line 336
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-ne v0, p1, :cond_0

    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    return-void
.end method

.method static synthetic lambda$releaseColumn$5(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 1

    .line 172
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-ne v0, p1, :cond_0

    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    return-void
.end method

.method private releaseColumn()V
    .locals 3

    .line 167
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-nez v0, :cond_0

    return-void

    .line 169
    :cond_0
    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->hideColumn()V

    .line 170
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_3

    check-cast v1, Landroid/view/ViewGroup;

    .line 171
    invoke-virtual {v1}, Landroid/view/ViewGroup;->isAttachedToWindow()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Landroid/view/ViewGroup;->isInLayout()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    .line 173
    :cond_1
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    goto :goto_1

    .line 172
    :cond_2
    :goto_0
    new-instance v2, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda5;

    invoke-direct {v2, v0, v1}, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda5;-><init>(Landroid/view/View;Landroid/view/ViewGroup;)V

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 175
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    return-void
.end method

.method private resolveColor(Landroid/content/Context;)I
    .locals 5

    .line 294
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-ne v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    .line 296
    :goto_0
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->surfaceColor:Ljava/lang/reflect/Method;

    if-eqz v1, :cond_1

    const/4 v4, 0x0

    .line 297
    :try_start_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    filled-new-array {p1, v2, v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    .line 298
    :catch_0
    iput-object v4, p0, Ldev/oos/nativepanels/NotificationStackScrim;->surfaceColor:Ljava/lang/reflect/Method;

    :cond_1
    if-eqz v0, :cond_2

    const p0, 0x1060041

    goto :goto_1

    :cond_2
    const p0, 0x106003a

    .line 300
    :goto_1
    invoke-virtual {p1, p0}, Landroid/content/Context;->getColor(I)I

    move-result p0

    return p0
.end method

.method static scrollRange(IIII)I
    .locals 0

    if-lez p3, :cond_1

    if-lt p3, p2, :cond_0

    goto :goto_0

    :cond_0
    add-int/2addr p2, p0

    sub-int/2addr p2, p3

    sub-int/2addr p1, p3

    .line 110
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    move-result p0

    :cond_1
    :goto_0
    return p0
.end method

.method static surfaceAlpha(FFZ)I
    .locals 0

    if-eqz p2, :cond_0

    .line 304
    invoke-static {p0}, Ldev/oos/nativepanels/ShadePullMotion;->splitContentAlpha(F)F

    move-result p0

    goto :goto_0

    :cond_0
    invoke-static {p0, p1}, Ldev/oos/nativepanels/NotificationStackScrim;->fraction(FF)F

    move-result p0

    :goto_0
    const/high16 p1, 0x43000000    # 128.0f

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private static topRadius(Landroid/view/WindowInsets;ZF)F
    .locals 2

    .line 280
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    if-eqz p0, :cond_0

    xor-int/lit8 p1, p1, 0x1

    .line 281
    invoke-virtual {p0, p1}, Landroid/view/WindowInsets;->getRoundedCorner(I)Landroid/view/RoundedCorner;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 282
    invoke-virtual {p0}, Landroid/view/RoundedCorner;->getRadius()I

    move-result p0

    int-to-float p0, p0

    return p0

    :cond_0
    return p2
.end method

.method private updateColumn(Landroid/view/View;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 179
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v1

    if-eq v0, v1, :cond_5

    :cond_0
    const/4 v0, 0x0

    .line 180
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    .line 182
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "mNotificationStackScrollLayoutController"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    move-object v1, v0

    goto :goto_0

    .line 183
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "getView"

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/Class;

    invoke-static {v2, v3, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v3, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 184
    :goto_0
    instance-of v2, v1, Landroid/view/View;

    if-eqz v2, :cond_2

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    if-ne v2, v3, :cond_2

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 186
    :catch_0
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    if-nez v1, :cond_5

    .line 187
    iget v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stackId:I

    if-nez v1, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "id"

    const-string v3, "com.android.systemui"

    const-string v4, "notification_stack_scroller"

    invoke-virtual {v1, v4, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stackId:I

    .line 188
    :cond_3
    iget v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stackId:I

    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stackId:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    :goto_1
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    .line 191
    :cond_5
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_9

    check-cast v0, Landroid/view/ViewGroup;

    .line 194
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-ne v1, v0, :cond_6

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->ownsList(Landroid/view/View;)Z

    move-result v1

    if-nez v1, :cond_7

    .line 195
    :cond_6
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationStackScrim;->releaseColumn()V

    .line 196
    new-instance v1, Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    invoke-direct {v1, v0, v2}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;-><init>(Landroid/view/ViewGroup;Landroid/view/View;)V

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    .line 198
    :cond_7
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/NotificationStackScrim;->resolveColor(Landroid/content/Context;)I

    move-result v2

    invoke-virtual {v0, v1, p1, v2, p2}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->place(Landroid/view/View;Landroid/view/View;II)Z

    move-result p1

    if-eqz p1, :cond_8

    .line 199
    const-string p1, ""

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    goto :goto_2

    .line 200
    :cond_8
    const-string p1, "waiting for column layout"

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    :goto_2
    return-void

    .line 192
    :cond_9
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    const-string p1, "waiting for live notification stack"

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method attachLayer(Landroid/view/View;)V
    .locals 3

    .line 114
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->windowType:Ljava/lang/Class;

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    if-eqz v0, :cond_0

    goto :goto_1

    .line 116
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_3

    check-cast v0, Landroid/view/ViewGroup;

    .line 117
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->windowType:Ljava/lang/Class;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 118
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result p1

    if-gez p1, :cond_1

    goto :goto_1

    .line 121
    :cond_1
    new-instance v1, Ldev/oos/nativepanels/NotificationStackScrim$1;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, p0, v2}, Ldev/oos/nativepanels/NotificationStackScrim$1;-><init>(Ldev/oos/nativepanels/NotificationStackScrim;Landroid/content/Context;)V

    const/4 v2, 0x2

    .line 126
    invoke-virtual {v1, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    const/4 v2, 0x4

    .line 127
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 128
    invoke-virtual {v0, v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 129
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    return-void

    :cond_2
    move-object p1, v0

    goto :goto_0

    :cond_3
    :goto_1
    return-void
.end method

.method bind(Ljava/lang/Object;Z)V
    .locals 1

    .line 155
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    if-ne p1, v0, :cond_0

    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitShade:Z

    if-eq p2, v0, :cond_1

    .line 156
    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    const/4 v0, 0x0

    .line 157
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    .line 159
    :cond_1
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    .line 160
    iput-boolean p2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitShade:Z

    return-void
.end method

.method endPull()V
    .locals 1

    .line 324
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    const/4 v0, 0x0

    .line 325
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->tracking:Z

    return-void
.end method

.method hide()V
    .locals 2

    .line 313
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-eqz v0, :cond_1

    .line 314
    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->status()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->lastColumn:Ljava/lang/String;

    .line 315
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->hideColumn()V

    .line 317
    :cond_1
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->visible:Z

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    .line 318
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->visible:Z

    .line 319
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    if-ne v0, v1, :cond_3

    if-eqz v1, :cond_3

    const/4 v0, 0x4

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 320
    :cond_3
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    if-eqz p0, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_4
    :goto_0
    return-void
.end method

.method install(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 45
    const-string v0, "com.android.systemui.shade.QuickSettingsControllerImpl"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 47
    const-string v1, "mLastClipBounds"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->lastClip:Ljava/lang/reflect/Field;

    .line 48
    const-string v1, "mScreenCornerRadius"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->screenCorner:Ljava/lang/reflect/Field;

    .line 49
    const-string v1, "mMinExpansionHeight"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->minHeight:Ljava/lang/reflect/Field;

    .line 50
    const-string v0, "com.android.systemui.shade.NotificationPanelView"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->panelType:Ljava/lang/Class;

    .line 51
    :try_start_0
    const-string v0, "com.android.systemui.shade.NotificationShadeWindowView"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->windowType:Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 54
    :try_start_1
    const-string v3, "com.android.systemui.shade.ui.ShadeColors"

    invoke-virtual {p1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const-string v4, "classicShadeNotificationScrimBg"

    const/4 v5, 0x3

    new-array v5, v5, [Ljava/lang/Class;

    const-class v6, Landroid/content/Context;

    aput-object v6, v5, v1

    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v2

    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v0

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationStackScrim;->surfaceColor:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    .line 59
    :catch_1
    iget-object v3, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationStackScrim;->panelType:Ljava/lang/Class;

    new-array v5, v2, [Ljava/lang/Class;

    const-class v6, Landroid/graphics/Canvas;

    aput-object v6, v5, v1

    const-string v6, "dispatchDraw"

    invoke-virtual {v4, v6, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v3, v4}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v4, "native-panels:notification-panel-scrim"

    .line 60
    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    sget-object v4, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 61
    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v4, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda0;

    invoke-direct {v4, p0}, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/NotificationStackScrim;)V

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 65
    const-string v3, "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout"

    invoke-virtual {p1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 66
    iget-object v4, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v5, v2, [Ljava/lang/Class;

    const-class v7, Landroid/graphics/Canvas;

    aput-object v7, v5, v1

    invoke-virtual {v3, v6, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v4, v5}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    const-string v5, "native-panels:split-notification-clip"

    .line 67
    invoke-interface {v4, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    sget-object v5, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 68
    invoke-interface {v4, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    new-instance v5, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda1;

    invoke-direct {v5, p0}, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/NotificationStackScrim;)V

    invoke-interface {v4, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 78
    iget-object v4, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v5, v2, [Ljava/lang/Class;

    const-class v6, Landroid/view/MotionEvent;

    aput-object v6, v5, v1

    const-string v6, "dispatchTouchEvent"

    invoke-virtual {v3, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v4, v5}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    const-string v5, "native-panels:split-list-hit"

    .line 79
    invoke-interface {v4, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    sget-object v5, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    invoke-interface {v4, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    new-instance v5, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda2;

    invoke-direct {v5, p0}, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/NotificationStackScrim;)V

    invoke-interface {v4, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 85
    iget-object v4, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v0, v0, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v5, v0, v1

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v0, v2

    const-string v5, "updateTopPadding"

    invoke-virtual {v3, v5, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v4, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v4, "native-panels:split-row-padding"

    .line 86
    invoke-interface {v0, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v4, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 87
    invoke-interface {v0, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v4, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda3;

    invoke-direct {v4, p0}, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/NotificationStackScrim;)V

    invoke-interface {v0, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 93
    const-string v0, "mBottomPadding"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    .line 94
    const-string v4, "mContentHeight"

    invoke-static {v3, v4}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    .line 95
    const-string v5, "mMaxLayoutHeight"

    invoke-static {v3, v5}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    if-eqz v4, :cond_0

    if-eqz v5, :cond_0

    .line 97
    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v6, "getScrollRange"

    new-array v1, v1, [Ljava/lang/Class;

    invoke-virtual {v3, v6, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {p1, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    const-string v1, "native-panels:split-scroll-bottom"

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 98
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v1, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda4;

    invoke-direct {v1, p0, v4, v5, v0}, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/NotificationStackScrim;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 105
    :cond_0
    iput-boolean v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->installed:Z

    return-void
.end method

.method isSplit()Z
    .locals 0

    .line 163
    iget-boolean p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->effectiveSplit:Z

    return p0
.end method

.method release()V
    .locals 3

    .line 329
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationStackScrim;->endPull()V

    .line 330
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    const/4 v1, 0x0

    .line 331
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->nativeScrim:Landroid/view/View;

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    .line 332
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationStackScrim;->releaseColumn()V

    const/4 v2, 0x0

    .line 333
    iput-boolean v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitShade:Z

    iput-boolean v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->effectiveSplit:Z

    .line 334
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    if-eqz v0, :cond_0

    .line 335
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    instance-of v1, p0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast p0, Landroid/view/ViewGroup;

    .line 336
    new-instance v1, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda6;

    invoke-direct {v1, v0, p0}, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda6;-><init>(Landroid/view/View;Landroid/view/ViewGroup;)V

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method report()Ljava/lang/String;
    .locals 4

    .line 340
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->installed:Z

    if-nez v0, :cond_0

    const-string p0, "unavailable"

    return-object p0

    .line 342
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "draws="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->draws:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " raw(first/min/max)="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawFirst:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMin:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->rawMax:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " painted(first/min/max)="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstTop:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->minTop:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->maxTop:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " firstShade="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstShade:F

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " splitColumn="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-nez v2, :cond_1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->lastColumn:Ljava/lang/String;

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Ldev/oos/nativepanels/SplitShadeChrome$Surface;->status()Ljava/lang/String;

    move-result-object v2

    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " firstHost="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstHost:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " firstAlpha="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->firstAlpha:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " radius="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationStackScrim;->radii:[F

    const/4 v3, 0x0

    aget v2, v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->radii:[F

    const/4 v2, 0x2

    aget v1, v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " lastDrawAlpha="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->lastDrawAlpha:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 343
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    const-string p0, ""

    goto :goto_1

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_1
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method splitFor(Landroid/view/View;)Z
    .locals 0

    .line 164
    iget-boolean p0, p0, Ldev/oos/nativepanels/NotificationStackScrim;->splitShade:Z

    invoke-static {p1, p0}, Ldev/oos/nativepanels/SplitShadeChrome;->split(Landroid/view/View;Z)Z

    move-result p0

    return p0
.end method

.method update(Landroid/view/View;FF)V
    .locals 17

    move-object/from16 v1, p0

    move/from16 v0, p2

    .line 204
    iget-boolean v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->installed:Z

    if-eqz v2, :cond_1c

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    if-nez v2, :cond_0

    goto/16 :goto_8

    .line 205
    :cond_0
    invoke-virtual/range {p0 .. p1}, Ldev/oos/nativepanels/NotificationStackScrim;->splitFor(Landroid/view/View;)Z

    move-result v2

    iput-boolean v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->effectiveSplit:Z

    move/from16 v3, p3

    .line 206
    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/NotificationStackScrim;->surfaceAlpha(FFZ)I

    move-result v2

    if-nez v2, :cond_2

    .line 207
    iget-boolean v3, v1, Ldev/oos/nativepanels/NotificationStackScrim;->effectiveSplit:Z

    if-eqz v3, :cond_1

    const/4 v3, 0x0

    cmpl-float v3, v0, v3

    if-gtz v3, :cond_2

    :cond_1
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    return-void

    .line 209
    :cond_2
    :try_start_0
    iget-boolean v3, v1, Ldev/oos/nativepanels/NotificationStackScrim;->effectiveSplit:Z

    if-eqz v3, :cond_4

    .line 210
    iget-boolean v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->visible:Z

    if-eqz v0, :cond_3

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    :cond_3
    move-object/from16 v3, p1

    .line 211
    invoke-direct {v1, v3, v2}, Ldev/oos/nativepanels/NotificationStackScrim;->updateColumn(Landroid/view/View;I)V

    return-void

    :cond_4
    move-object/from16 v3, p1

    .line 214
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->splitLayer:Ldev/oos/nativepanels/SplitShadeChrome$Surface;

    if-eqz v4, :cond_5

    invoke-direct {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->releaseColumn()V

    .line 215
    :cond_5
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    const/4 v5, 0x0

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v4

    if-eqz v4, :cond_6

    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v6

    if-eq v4, v6, :cond_a

    .line 216
    :cond_6
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_8

    .line 218
    iget-object v6, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panelType:Ljava/lang/Class;

    invoke-virtual {v6, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_8

    .line 219
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    instance-of v6, v4, Landroid/view/View;

    if-eqz v6, :cond_7

    check-cast v4, Landroid/view/View;

    goto :goto_0

    :cond_7
    move-object v4, v5

    goto :goto_0

    .line 220
    :cond_8
    iput-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    if-nez v4, :cond_9

    .line 221
    const-string v0, "no shade panel"

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    return-void

    .line 222
    :cond_9
    iput-object v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->stack:Landroid/view/View;

    iput-object v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->nativeScrim:Landroid/view/View;

    .line 225
    :cond_a
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    if-eqz v4, :cond_b

    .line 224
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v4

    if-eqz v4, :cond_b

    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    if-ne v4, v3, :cond_b

    iget-object v3, v1, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    .line 225
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v3

    if-lez v3, :cond_b

    iget-object v3, v1, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    if-lez v3, :cond_b

    iget-object v3, v1, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    goto :goto_1

    :cond_b
    iget-object v3, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    .line 226
    :goto_1
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    if-ne v3, v4, :cond_c

    invoke-virtual {v4}, Landroid/view/View;->isShown()Z

    move-result v4

    if-nez v4, :cond_c

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    return-void

    .line 227
    :cond_c
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    if-eq v4, v3, :cond_d

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    iput-object v3, v1, Ldev/oos/nativepanels/NotificationStackScrim;->drawHost:Landroid/view/View;

    .line 228
    :cond_d
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->nativeScrim:Landroid/view/View;

    if-eqz v4, :cond_e

    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v4

    if-nez v4, :cond_11

    .line 229
    :cond_e
    iget v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimId:I

    if-nez v4, :cond_f

    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const-string v6, "scrim_notifications"

    const-string v7, "id"

    iget-object v8, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v6, v7, v8}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    iput v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimId:I

    .line 230
    :cond_f
    iget v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimId:I

    if-nez v4, :cond_10

    goto :goto_2

    :cond_10
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    iget v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimId:I

    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    :goto_2
    iput-object v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->nativeScrim:Landroid/view/View;

    .line 232
    :cond_11
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->hostPos:[I

    invoke-virtual {v3, v4}, Landroid/view/View;->getLocationInWindow([I)V

    .line 233
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    .line 234
    iget-object v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->lastClip:Ljava/lang/reflect/Field;

    iget-object v6, v1, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/Rect;

    .line 235
    iget-object v6, v1, Ldev/oos/nativepanels/NotificationStackScrim;->minHeight:Ljava/lang/reflect/Field;

    const/4 v7, 0x0

    if-nez v6, :cond_12

    move v6, v7

    goto :goto_3

    :cond_12
    iget-object v8, v1, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    invoke-virtual {v6, v8}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v6

    :goto_3
    const/4 v8, 0x1

    if-eqz v5, :cond_13

    .line 237
    invoke-virtual {v5}, Landroid/graphics/Rect;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_13

    iget-object v9, v1, Ldev/oos/nativepanels/NotificationStackScrim;->nativeScrim:Landroid/view/View;

    if-eqz v9, :cond_13

    .line 238
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimPos:[I

    invoke-virtual {v9, v4}, Landroid/view/View;->getLocationInWindow([I)V

    .line 239
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimPos:[I

    aget v4, v4, v7

    iget-object v6, v1, Ldev/oos/nativepanels/NotificationStackScrim;->hostPos:[I

    aget v6, v6, v7

    sub-int/2addr v4, v6

    .line 240
    iget v6, v5, Landroid/graphics/Rect;->left:I

    add-int/2addr v6, v4

    iget v9, v5, Landroid/graphics/Rect;->right:I

    add-int/2addr v9, v4

    .line 241
    iget v4, v5, Landroid/graphics/Rect;->bottom:I

    iget-object v10, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimPos:[I

    aget v10, v10, v8

    add-int/2addr v4, v10

    iget-object v10, v1, Ldev/oos/nativepanels/NotificationStackScrim;->hostPos:[I

    aget v10, v10, v8

    sub-int/2addr v4, v10

    .line 242
    iget v5, v5, Landroid/graphics/Rect;->top:I

    iget-object v10, v1, Ldev/oos/nativepanels/NotificationStackScrim;->scrimPos:[I

    aget v10, v10, v8

    add-int/2addr v5, v10

    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    goto :goto_4

    :cond_13
    if-lez v6, :cond_1b

    .line 245
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v5

    if-lez v5, :cond_1b

    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v5

    if-gtz v5, :cond_14

    goto/16 :goto_7

    .line 248
    :cond_14
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v9

    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v4

    iget-object v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->hostPos:[I

    aget v5, v5, v8

    sub-int/2addr v4, v5

    int-to-float v5, v6

    invoke-static {v5, v6, v0}, Ldev/oos/nativepanels/ShadePullMotion;->revealEdge(FIF)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    move v6, v7

    .line 250
    :goto_4
    iput v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->rawTop:I

    .line 251
    iput v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->shadeFraction:F

    .line 253
    iput v5, v1, Ldev/oos/nativepanels/NotificationStackScrim;->paintedTop:I

    .line 254
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->hostPos:[I

    aget v0, v0, v8

    sub-int/2addr v5, v0

    if-ge v5, v4, :cond_1a

    if-lt v6, v9, :cond_15

    goto/16 :goto_6

    .line 256
    :cond_15
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 257
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    invoke-virtual {v10}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v10

    iget v10, v10, Landroid/util/DisplayMetrics;->density:F

    const/high16 v11, 0x42000000    # 32.0f

    mul-float/2addr v10, v11

    .line 258
    iget-object v11, v1, Ldev/oos/nativepanels/NotificationStackScrim;->screenCorner:Ljava/lang/reflect/Field;

    if-eqz v11, :cond_16

    iget-object v12, v1, Ldev/oos/nativepanels/NotificationStackScrim;->controller:Ljava/lang/Object;

    invoke-virtual {v11, v12}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v11

    int-to-float v11, v11

    goto :goto_5

    :cond_16
    move v11, v10

    .line 259
    :goto_5
    iget-object v12, v1, Ldev/oos/nativepanels/NotificationStackScrim;->panel:Landroid/view/View;

    invoke-virtual {v12}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v12

    .line 260
    invoke-static {v12, v8, v11}, Ldev/oos/nativepanels/NotificationStackScrim;->topRadius(Landroid/view/WindowInsets;ZF)F

    move-result v13

    iget v14, v1, Ldev/oos/nativepanels/NotificationStackScrim;->paintedTop:I

    int-to-float v14, v14

    invoke-static {v13, v10, v14}, Ldev/oos/nativepanels/NotificationStackScrim;->cornerAtTop(FFF)F

    move-result v13

    .line 261
    invoke-static {v12, v7, v11}, Ldev/oos/nativepanels/NotificationStackScrim;->topRadius(Landroid/view/WindowInsets;ZF)F

    move-result v11

    iget v12, v1, Ldev/oos/nativepanels/NotificationStackScrim;->paintedTop:I

    int-to-float v12, v12

    invoke-static {v11, v10, v12}, Ldev/oos/nativepanels/NotificationStackScrim;->cornerAtTop(FFF)F

    move-result v10

    .line 262
    invoke-direct {v1, v0}, Ldev/oos/nativepanels/NotificationStackScrim;->resolveColor(Landroid/content/Context;)I

    move-result v0

    const v11, 0xffffff

    and-int/2addr v0, v11

    shl-int/lit8 v2, v2, 0x18

    or-int/2addr v0, v2

    .line 263
    iget-boolean v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->visible:Z

    const/4 v11, 0x2

    if-eqz v2, :cond_17

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->bounds:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    if-ne v6, v2, :cond_17

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->bounds:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->top:I

    if-ne v5, v2, :cond_17

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->bounds:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->right:I

    if-ne v9, v2, :cond_17

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->bounds:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    if-ne v4, v2, :cond_17

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->radii:[F

    aget v12, v2, v7

    cmpl-float v12, v13, v12

    if-nez v12, :cond_17

    aget v2, v2, v11

    cmpl-float v2, v10, v2

    if-nez v2, :cond_17

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->paint:Landroid/graphics/Paint;

    .line 264
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    move-result v2

    if-eq v0, v2, :cond_19

    .line 265
    :cond_17
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->bounds:Landroid/graphics/Rect;

    invoke-virtual {v2, v6, v5, v9, v4}, Landroid/graphics/Rect;->set(IIII)V

    .line 266
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->radii:[F

    aput v13, v2, v8

    aput v13, v2, v7

    const/4 v12, 0x3

    .line 267
    aput v10, v2, v12

    aput v10, v2, v11

    .line 268
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->shape:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->rewind()V

    .line 269
    iget-object v10, v1, Ldev/oos/nativepanels/NotificationStackScrim;->shape:Landroid/graphics/Path;

    int-to-float v11, v6

    int-to-float v12, v5

    int-to-float v13, v9

    int-to-float v14, v4

    iget-object v15, v1, Ldev/oos/nativepanels/NotificationStackScrim;->radii:[F

    sget-object v16, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual/range {v10 .. v16}, Landroid/graphics/Path;->addRoundRect(FFFF[FLandroid/graphics/Path$Direction;)V

    .line 270
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationStackScrim;->paint:Landroid/graphics/Paint;

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 271
    iput-boolean v8, v1, Ldev/oos/nativepanels/NotificationStackScrim;->visible:Z

    .line 272
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    if-ne v3, v0, :cond_18

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-eqz v0, :cond_18

    iget-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->layer:Landroid/view/View;

    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 273
    :cond_18
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    .line 275
    :cond_19
    const-string v0, ""

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    return-void

    .line 255
    :cond_1a
    :goto_6
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    return-void

    .line 246
    :cond_1b
    :goto_7
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    const-string v0, "waiting for shade geometry"

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 276
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationStackScrim;->problem:Ljava/lang/String;

    :cond_1c
    :goto_8
    return-void
.end method
