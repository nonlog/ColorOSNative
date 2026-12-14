.class final Ldev/oos/nativepanels/CombinedTouch;
.super Ljava/lang/Object;
.source "CombinedTouch.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;
    }
.end annotation


# instance fields
.field private all:Ljava/lang/reflect/Method;

.field private atControl:Z

.field private bottom:Ljava/lang/reflect/Field;

.field private bounds:Ljava/lang/reflect/Method;

.field private canScrollQs:Ljava/lang/reflect/Field;

.field private cancelled:I

.field private claims:I

.field private click:Ljava/lang/Object;

.field private clipPasses:I

.field private clipPath:Ljava/lang/reflect/Field;

.field private final collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

.field private committed:Z

.field private composeView:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private config:Ljava/lang/reflect/Method;

.field private contains:Ljava/lang/reflect/Method;

.field private delivered:I

.field private disallowed:Z

.field private downX:F

.field private downY:F

.field private downs:I

.field private edgePasses:I

.field private frameDown:J

.field private frameX:F

.field private frameY:F

.field private gesture:J

.field private getProperty:Ljava/lang/reflect/Method;

.field private host:Landroid/view/View;

.field private inDown:Z

.field private initialMax:F

.field private initialScroll:F

.field private invokeValue:Ljava/lang/reflect/Method;

.field private last:Ljava/lang/String;

.field private lastComposeAction:I

.field private lastComposeHandled:Z

.field private lastSplit:Ljava/lang/String;

.field private left:Ljava/lang/reflect/Field;

.field private owner:Ldev/oos/nativepanels/ShadeDecor;

.field private pager:Ljava/lang/Object;

.field private parentDowns:I

.field private parentPasses:I

.field private final position:[I

.field private progress:Ljava/lang/Object;

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field private reversed:Z

.field private right:Ljava/lang/reflect/Field;

.field private rowAt:Ljava/lang/reflect/Method;

.field private scrollAxis:Ljava/lang/Object;

.field private scrollForward:Ljava/lang/reflect/Method;

.field private scrollGesture:J

.field private scrollHost:Landroid/view/View;

.field private scrollMax:Ljava/lang/reflect/Method;

.field private scrollReverse:Ljava/lang/reflect/Method;

.field private scrollValue:Ljava/lang/reflect/Method;

.field private scrollX:F

.field private scrollY:F

.field private scroller:Ljava/lang/reflect/Field;

.field private semantics:Ljava/lang/reflect/Method;

.field private stackPasses:I

.field private startX:F

.field private startY:F

.field private top:Ljava/lang/reflect/Field;

.field private vertical:Z

.field private final visible:Landroid/graphics/Rect;


# direct methods
.method public static synthetic $r8$lambda$6EIydjNu57UnjiNMV5T3nYa2F2w(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Invoker;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/CombinedTouch;->lambda$install$3(Lio/github/libxposed/api/XposedInterface$Invoker;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$80qMnPA96TMZ4Mj_Ri4b8iR4qxw(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$A-8e6rvqoIK5yRB-LlEGpfM4LEM(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Gh6YT8ykvfvRbBq7_n9jP8cb36I(Ldev/oos/nativepanels/CombinedTouch;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/CombinedTouch;->lambda$install$2(Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$NRvnDNh8xnzw40w5v6hLuKzPA7E(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$l9ZCiTgRPufV6SFfLjxkZ6NBjWg(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->lambda$installParent$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$nnT7uFSkho77owcSL5YsPu_-2Rg(Ldev/oos/nativepanels/CombinedTouch;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedTouch;->lambda$installParent$7(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$wb9i7SNVmvi4KCDLIQ9XF32yMPQ(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 4

    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 23
    iput-wide v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollGesture:J

    .line 27
    const-string v2, "none"

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->lastSplit:Ljava/lang/String;

    .line 30
    new-instance v3, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    invoke-direct {v3}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;-><init>()V

    iput-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    .line 33
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iput-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->visible:Landroid/graphics/Rect;

    const/4 v3, 0x2

    .line 34
    new-array v3, v3, [I

    iput-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    .line 36
    iput-wide v0, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    iput-wide v0, p0, Ldev/oos/nativepanels/CombinedTouch;->frameDown:J

    const/4 v0, -0x1

    .line 41
    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->lastComposeAction:I

    .line 43
    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    .line 49
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private belongs(Landroid/view/View;Landroid/view/View;)Z
    .locals 0

    :goto_0
    if-eqz p1, :cond_2

    if-ne p1, p2, :cond_0

    const/4 p0, 0x1

    return p0

    .line 438
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    instance-of p1, p0, Landroid/view/View;

    if-eqz p1, :cond_1

    check-cast p0, Landroid/view/View;

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    :goto_1
    move-object p1, p0

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method static canScroll(FFFZ)Z
    .locals 3

    const/4 v0, 0x0

    cmpl-float v1, p1, v0

    const/4 v2, 0x0

    if-lez v1, :cond_4

    .line 330
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v1

    if-eqz v1, :cond_4

    cmpl-float v1, p2, v0

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    cmpg-float p2, p2, v0

    const/4 v1, 0x1

    if-gez p2, :cond_1

    move p2, v1

    goto :goto_0

    :cond_1
    move p2, v2

    :goto_0
    if-eq p2, p3, :cond_3

    cmpg-float p0, p0, p1

    if-gez p0, :cond_2

    return v1

    :cond_2
    return v2

    :cond_3
    cmpl-float p0, p0, v0

    if-lez p0, :cond_4

    return v1

    :cond_4
    :goto_1
    return v2
.end method

.method private decideSplitDirection(FFI)V
    .locals 1

    .line 317
    invoke-static {p1, p2, p3}, Ldev/oos/nativepanels/CombinedTouch;->verticalDrag(FFI)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    .line 318
    :cond_0
    iget p1, p0, Ldev/oos/nativepanels/CombinedTouch;->initialScroll:F

    iget p3, p0, Ldev/oos/nativepanels/CombinedTouch;->initialMax:F

    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->reversed:Z

    invoke-static {p1, p3, p2, v0}, Ldev/oos/nativepanels/CombinedTouch;->canScroll(FFFZ)Z

    move-result p1

    const/4 p2, 0x1

    if-eqz p1, :cond_1

    .line 319
    iput-boolean p2, p0, Ldev/oos/nativepanels/CombinedTouch;->committed:Z

    .line 320
    iget p1, p0, Ldev/oos/nativepanels/CombinedTouch;->claims:I

    add-int/2addr p1, p2

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->claims:I

    .line 321
    const-string p1, "scrolled"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->lastSplit:Ljava/lang/String;

    return-void

    .line 323
    :cond_1
    iget p1, p0, Ldev/oos/nativepanels/CombinedTouch;->edgePasses:I

    add-int/2addr p1, p2

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->edgePasses:I

    .line 324
    const-string p1, "edge"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->lastSplit:Ljava/lang/String;

    .line 325
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelSplitGesture()V

    return-void
.end method

.method static excludes(Landroid/graphics/Path;FF)Z
    .locals 3

    .line 427
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    const/4 v1, 0x1

    .line 428
    invoke-virtual {p0, v0, v1}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 429
    invoke-virtual {v0, p1, p2}, Landroid/graphics/RectF;->contains(FF)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 p0, 0x0

    return p0

    .line 430
    :cond_0
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 431
    invoke-virtual {v0, v1}, Landroid/graphics/RectF;->roundOut(Landroid/graphics/Rect;)V

    .line 432
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    .line 433
    new-instance v2, Landroid/graphics/Region;

    invoke-direct {v2, v1}, Landroid/graphics/Region;-><init>(Landroid/graphics/Rect;)V

    invoke-virtual {v0, p0, v2}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    float-to-double p0, p1

    .line 434
    invoke-static {p0, p1}, Ljava/lang/Math;->floor(D)D

    move-result-wide p0

    double-to-int p0, p0

    float-to-double p1, p2

    invoke-static {p1, p2}, Ljava/lang/Math;->floor(D)D

    move-result-wide p1

    double-to-int p1, p1

    invoke-virtual {v0, p0, p1}, Landroid/graphics/Region;->contains(II)Z

    move-result p0

    return p0
.end method

.method private findHost(Landroid/view/View;)Landroid/view/View;
    .locals 2

    .line 444
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->composeView:Ljava/lang/Class;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    .line 445
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    check-cast p1, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 446
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_2

    .line 447
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/CombinedTouch;->findHost(Landroid/view/View;)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method private hitControl(Ldev/oos/nativepanels/ShadeDecor;FF)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 454
    iget-object v0, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isShown()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    iget-object v0, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_1

    .line 455
    :cond_0
    invoke-virtual {p1, p2, p3}, Ldev/oos/nativepanels/ShadeDecor;->hitClock(FF)Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    return v2

    .line 457
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->touchOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v0

    if-eq p1, v0, :cond_2

    return v1

    .line 458
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    iget-object v3, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-direct {p0, v0, v3}, Ldev/oos/nativepanels/CombinedTouch;->belongs(Landroid/view/View;Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    iget-object v0, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedTouch;->findHost(Landroid/view/View;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    .line 459
    :cond_4
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    if-nez v0, :cond_5

    return v1

    .line 460
    :cond_5
    invoke-virtual {p1, p2, p3}, Ldev/oos/nativepanels/ShadeDecor;->hitControl(FF)Z

    move-result p1

    if-eqz p1, :cond_6

    return v2

    .line 462
    :cond_6
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->semantics:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 463
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->all:Ljava/lang/reflect/Method;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    filled-new-array {p1, v3, v4}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 464
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->bounds:Ljava/lang/reflect/Method;

    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 465
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->left:Ljava/lang/reflect/Field;

    invoke-virtual {v4, v3}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v4

    cmpg-float v4, p2, v4

    if-ltz v4, :cond_7

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->top:Ljava/lang/reflect/Field;

    invoke-virtual {v4, v3}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v4

    cmpg-float v4, p3, v4

    if-ltz v4, :cond_7

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->right:Ljava/lang/reflect/Field;

    invoke-virtual {v4, v3}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v4

    cmpl-float v4, p2, v4

    if-gez v4, :cond_7

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->bottom:Ljava/lang/reflect/Field;

    invoke-virtual {v4, v3}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v3

    cmpl-float v3, p3, v3

    if-ltz v3, :cond_8

    goto :goto_0

    .line 466
    :cond_8
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->config:Ljava/lang/reflect/Method;

    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 467
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->contains:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->click:Ljava/lang/Object;

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->contains:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->progress:Ljava/lang/Object;

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->contains:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->pager:Ljava/lang/Object;

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_9
    return v2

    :cond_a
    :goto_1
    return v1
.end method

.method private synthetic lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 89
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/MotionEvent;

    .line 90
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v2

    if-eqz v2, :cond_d

    .line 91
    iget-object v3, v2, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v3}, Landroid/widget/FrameLayout;->getRootView()Landroid/view/View;

    move-result-object v3

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    if-eq v3, v4, :cond_0

    goto/16 :goto_2

    .line 92
    :cond_0
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    if-nez v3, :cond_1

    .line 94
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-virtual {v4}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->interruptForTouch()V

    .line 95
    iget-object v4, v2, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v4, v1}, Ldev/oos/nativepanels/BrightnessPreview;->down(Landroid/view/MotionEvent;)V

    .line 96
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelGestures()V

    .line 97
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    invoke-direct {p0, v2, v4, v1}, Ldev/oos/nativepanels/CombinedTouch;->prepareSplit(Ldev/oos/nativepanels/ShadeDecor;Landroid/view/View;Landroid/view/MotionEvent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_1

    :catch_0
    move-exception v4

    .line 98
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v5, v5, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v5, v4}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    goto/16 :goto_1

    .line 99
    :cond_1
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v4

    const/4 v5, 0x5

    if-ne v4, v5, :cond_2

    .line 100
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelGestures()V

    goto/16 :goto_1

    .line 101
    :cond_2
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v4

    const/4 v5, 0x2

    if-ne v4, v5, :cond_3

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v4

    if-eqz v4, :cond_3

    iget-boolean v4, p0, Ldev/oos/nativepanels/CombinedTouch;->committed:Z

    if-nez v4, :cond_3

    .line 102
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v4

    iget v5, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollX:F

    sub-float/2addr v4, v5

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v5

    iget v6, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollY:F

    sub-float/2addr v5, v6

    iget-object v6, v2, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    .line 103
    invoke-virtual {v6}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v6

    .line 102
    invoke-direct {p0, v4, v5, v6}, Ldev/oos/nativepanels/CombinedTouch;->decideSplitDirection(FFI)V

    goto :goto_1

    :cond_3
    if-ne v3, v5, :cond_6

    .line 104
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    invoke-virtual {v4, v1}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->upwards(Landroid/view/MotionEvent;)Z

    move-result v4

    if-eqz v4, :cond_6

    .line 106
    :try_start_1
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v4, v4, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v4}, Ldev/oos/nativepanels/ShadeLayout;->touchOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v4

    if-ne v2, v4, :cond_5

    iget-object v4, v2, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    invoke-static {v5}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->-$$Nest$fgetframe(Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;)Landroid/view/ViewGroup;

    move-result-object v5

    if-eq v4, v5, :cond_4

    goto :goto_0

    .line 107
    :cond_4
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollForward:Ljava/lang/reflect/Method;

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->canScrollQs:Ljava/lang/reflect/Field;

    iget-object v6, v2, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    new-array v6, v0, [Ljava/lang/Object;

    invoke-virtual {v4, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_6

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    invoke-virtual {v4}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->handBack()V

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelSplitGesture()V

    goto :goto_1

    .line 106
    :cond_5
    :goto_0
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    invoke-virtual {v4}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->clear()V
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v4

    .line 108
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    invoke-virtual {v5}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->clear()V

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v5, v5, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v5, v4}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_6
    :goto_1
    const/4 v4, 0x3

    const/4 v5, 0x1

    .line 110
    :try_start_2
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v3, :cond_7

    .line 112
    iget-object v6, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    if-eqz v6, :cond_7

    iget-boolean v6, p0, Ldev/oos/nativepanels/CombinedTouch;->disallowed:Z

    if-nez v6, :cond_7

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelSplitGesture()V

    :cond_7
    if-eq v3, v5, :cond_8

    if-ne v3, v4, :cond_9

    .line 114
    :cond_8
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelGestures()V

    .line 115
    iget-object p0, v2, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/BrightnessPreview;->finish(Landroid/view/MotionEvent;)V

    .line 116
    iput-boolean v0, v2, Ldev/oos/nativepanels/ShadeDecor;->dragging:Z

    :cond_9
    return-object p1

    :catchall_0
    move-exception p1

    if-nez v3, :cond_a

    .line 112
    iget-object v6, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    if-eqz v6, :cond_a

    iget-boolean v6, p0, Ldev/oos/nativepanels/CombinedTouch;->disallowed:Z

    if-nez v6, :cond_a

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelSplitGesture()V

    :cond_a
    if-eq v3, v5, :cond_b

    if-ne v3, v4, :cond_c

    .line 114
    :cond_b
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelGestures()V

    .line 115
    iget-object p0, v2, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/BrightnessPreview;->finish(Landroid/view/MotionEvent;)V

    .line 116
    iput-boolean v0, v2, Ldev/oos/nativepanels/ShadeDecor;->dragging:Z

    .line 118
    :cond_c
    throw p1

    .line 91
    :cond_d
    :goto_2
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 127
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/MotionEvent;

    .line 128
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 129
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->visibleDecor()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v2

    if-eqz v2, :cond_5

    .line 130
    iget-object v3, v2, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    invoke-direct {p0, v3, v4}, Ldev/oos/nativepanels/CombinedTouch;->belongs(Landroid/view/View;Landroid/view/View;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_3

    .line 132
    :cond_1
    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    .line 133
    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->downs:I

    const/4 v3, 0x1

    add-int/2addr v2, v3

    iput v2, p0, Ldev/oos/nativepanels/CombinedTouch;->downs:I

    .line 134
    iput-boolean v3, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    .line 136
    :try_start_0
    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    .line 137
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    .line 138
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    invoke-virtual {v2, v4}, Landroid/view/View;->getLocationInWindow([I)V

    .line 139
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget v2, v2, v0

    int-to-float v2, v2

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    move-result v4

    add-float/2addr v2, v4

    iput v2, p0, Ldev/oos/nativepanels/CombinedTouch;->downX:F

    .line 140
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget v2, v2, v3

    int-to-float v2, v2

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    add-float/2addr v2, v4

    iput v2, p0, Ldev/oos/nativepanels/CombinedTouch;->downY:F

    .line 141
    invoke-direct {p0, v1}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->downX:F

    iget v4, p0, Ldev/oos/nativepanels/CombinedTouch;->downY:F

    invoke-direct {p0, v1, v2, v4}, Ldev/oos/nativepanels/CombinedTouch;->hitControl(Ldev/oos/nativepanels/ShadeDecor;FF)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    move v3, v0

    :cond_3
    :goto_0
    iput-boolean v3, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    if-eqz v3, :cond_4

    .line 142
    const-string v1, "QS target"

    goto :goto_1

    :cond_4
    const-string v1, "outside QS controls"

    :goto_1
    iput-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v1

    .line 143
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :goto_2
    const/4 v1, 0x0

    .line 144
    :try_start_1
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 146
    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    return-object p1

    :catchall_1
    move-exception p1

    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    .line 147
    throw p1

    .line 131
    :cond_5
    :goto_3
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 156
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 151
    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/MotionEvent;

    .line 152
    iget-boolean v2, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    if-eqz v2, :cond_4

    iget-boolean v2, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    if-eqz v2, :cond_4

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-nez v2, :cond_4

    .line 153
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    .line 154
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v3, :cond_0

    iget-object v3, v3, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v3}, Landroid/widget/FrameLayout;->getRootView()Landroid/view/View;

    move-result-object v3

    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    if-ne v3, v4, :cond_0

    .line 155
    iget p1, p0, Ldev/oos/nativepanels/CombinedTouch;->stackPasses:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->stackPasses:I

    return-object v1

    .line 158
    :cond_0
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v4, v3, Landroid/view/View;

    if-eqz v4, :cond_1

    check-cast v3, Landroid/view/View;

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_4

    .line 159
    invoke-virtual {p1, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->scroller:Ljava/lang/reflect/Field;

    invoke-virtual {p1, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_4

    .line 160
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->rowAt:Ljava/lang/reflect/Method;

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawX()F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawY()F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    filled-new-array {v3, v4}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    if-eqz p1, :cond_3

    .line 162
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    move-result v2

    const/4 v3, 0x0

    cmpg-float v2, v2, v3

    if-lez v2, :cond_3

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->visible:Landroid/graphics/Rect;

    invoke-virtual {p1, v2}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->visible:Landroid/graphics/Rect;

    .line 163
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawX()F

    move-result v2

    float-to-int v2, v2

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p1, v2, v0}, Landroid/graphics/Rect;->contains(II)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_1

    .line 168
    :cond_2
    const-string p1, "notification owns point"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    goto :goto_2

    .line 164
    :cond_3
    :goto_1
    iget p1, p0, Ldev/oos/nativepanels/CombinedTouch;->stackPasses:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->stackPasses:I

    .line 165
    const-string p1, "stack yielded"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    return-object v1

    .line 171
    :cond_4
    :goto_2
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$3(Lio/github/libxposed/api/XposedInterface$Invoker;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 178
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    .line 179
    iget-boolean v1, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    if-eqz v1, :cond_5

    iget-boolean v1, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    if-eqz v1, :cond_5

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v1, :cond_5

    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v2, v2, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-eq v1, v2, :cond_0

    goto/16 :goto_1

    :cond_0
    const/4 v0, 0x2

    .line 180
    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 181
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v1, v1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getChildCount()I

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v1, v1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-ne v0, v1, :cond_4

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    .line 182
    :cond_1
    invoke-interface {p2, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    const/4 v3, 0x1

    invoke-interface {p2, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Float;

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    .line 183
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->clipPath:Ljava/lang/reflect/Field;

    iget-object v6, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v6, v6, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/Path;

    .line 184
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedTouch;->ownsCurrentDown()Z

    move-result v6

    if-nez v6, :cond_2

    if-eqz v5, :cond_2

    iget-object v6, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v6, v6, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v6}, Landroid/widget/FrameLayout;->getTranslationY()F

    move-result v6

    add-float/2addr v6, v4

    invoke-static {v5, v1, v6}, Ldev/oos/nativepanels/CombinedTouch;->excludes(Landroid/graphics/Path;FF)Z

    move-result v5

    if-eqz v5, :cond_2

    const-string p1, "drawn clip"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 186
    :cond_2
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v2, v2, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    const/4 v5, 0x3

    invoke-interface {p2, v5}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p2

    filled-new-array {v1, v4, v0, p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, v2, p2}, Lio/github/libxposed/api/XposedInterface$Invoker;->invokeSpecial(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 187
    iget p2, p0, Ldev/oos/nativepanels/CombinedTouch;->clipPasses:I

    add-int/2addr p2, v3

    iput p2, p0, Ldev/oos/nativepanels/CombinedTouch;->clipPasses:I

    const-string p2, "visible QS outside drawn clip"

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    .line 188
    :cond_3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 181
    :cond_4
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 179
    :cond_5
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 191
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    .line 192
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/MotionEvent;

    .line 193
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_1

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v3, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 194
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v3, v3, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3}, Ldev/oos/nativepanels/ShadeLayout;->touchOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v3

    .line 195
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    if-eqz v3, :cond_1

    .line 196
    iget-object v3, v3, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-direct {p0, v5, v3}, Ldev/oos/nativepanels/CombinedTouch;->belongs(Landroid/view/View;Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v3, v3, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 197
    :cond_0
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    if-eqz v3, :cond_1

    .line 198
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    invoke-interface {v3, v4}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 199
    invoke-direct {p0, v2}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v2

    if-eqz v2, :cond_1

    iput-boolean v4, p0, Ldev/oos/nativepanels/CombinedTouch;->disallowed:Z

    .line 202
    :cond_1
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    if-eqz v2, :cond_5

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    if-ne v2, v3, :cond_5

    .line 203
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/MotionEvent;

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-nez v2, :cond_2

    .line 204
    iget v3, p0, Ldev/oos/nativepanels/CombinedTouch;->delivered:I

    add-int/2addr v3, v4

    iput v3, p0, Ldev/oos/nativepanels/CombinedTouch;->delivered:I

    :cond_2
    const/4 v3, 0x3

    if-ne v2, v3, :cond_3

    .line 206
    iget v5, p0, Ldev/oos/nativepanels/CombinedTouch;->cancelled:I

    add-int/2addr v5, v4

    iput v5, p0, Ldev/oos/nativepanels/CombinedTouch;->cancelled:I

    .line 207
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v5, v5, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v5}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v5

    if-eqz v5, :cond_3

    .line 208
    iget-object v6, v5, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/MotionEvent;

    invoke-virtual {v6, p1}, Ldev/oos/nativepanels/BrightnessPreview;->finish(Landroid/view/MotionEvent;)V

    iput-boolean v1, v5, Ldev/oos/nativepanels/ShadeDecor;->dragging:Z

    :cond_3
    if-eqz v2, :cond_4

    if-eq v2, v4, :cond_4

    if-ne v2, v3, :cond_5

    .line 211
    :cond_4
    iput v2, p0, Ldev/oos/nativepanels/CombinedTouch;->lastComposeAction:I

    .line 212
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p1

    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch;->lastComposeHandled:Z

    :cond_5
    return-object v0
.end method

.method private synthetic lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 227
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 219
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/MotionEvent;

    .line 220
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_0

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollForward:Ljava/lang/reflect/Method;

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v2

    if-ne v2, v3, :cond_0

    .line 221
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 222
    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->touchOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 223
    iget-object v5, v4, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v6

    if-ne v5, v6, :cond_0

    invoke-virtual {v4}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v5

    if-nez v5, :cond_0

    .line 224
    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->sceneFraction()F

    move-result v5

    invoke-static {v5}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->fullyExpanded(F)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result v2

    if-nez v2, :cond_0

    .line 225
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    iget-object v4, v4, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v2, v4, v0}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->begin(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V

    .line 227
    :cond_0
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v2

    const/4 v4, 0x2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-ne v2, v4, :cond_1

    return-object v1

    .line 228
    :cond_1
    iget-boolean v2, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    if-eqz v2, :cond_2

    iget-boolean v2, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    if-eqz v2, :cond_2

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v2, :cond_2

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v5, v5, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-ne v2, v5, :cond_2

    .line 229
    const-string v2, "QS frame received down"

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    .line 230
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v5

    iput-wide v5, p0, Ldev/oos/nativepanels/CombinedTouch;->frameDown:J

    .line 231
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    iput v2, p0, Ldev/oos/nativepanels/CombinedTouch;->frameX:F

    .line 232
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    iput v2, p0, Ldev/oos/nativepanels/CombinedTouch;->frameY:F

    .line 234
    :cond_2
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-ne v2, v4, :cond_4

    iget-wide v4, p0, Ldev/oos/nativepanels/CombinedTouch;->frameDown:J

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v6

    cmp-long v2, v4, v6

    if-nez v2, :cond_4

    .line 235
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    .line 236
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v4, v4, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v4}, Ldev/oos/nativepanels/ShadeLayout;->visibleDecor()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v4

    .line 237
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v5

    .line 238
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v6

    if-ne v6, v3, :cond_3

    if-eqz v4, :cond_3

    iget-object v3, v4, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-ne v3, v2, :cond_3

    .line 239
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    iget v3, p0, Ldev/oos/nativepanels/CombinedTouch;->frameX:F

    sub-float/2addr v2, v3

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iget v3, p0, Ldev/oos/nativepanels/CombinedTouch;->frameY:F

    sub-float/2addr v0, v3

    invoke-static {v2, v0, v5}, Ldev/oos/nativepanels/CombinedTouch;->verticalDrag(FFI)Z

    move-result v0

    if-nez v0, :cond_3

    return-object v1

    :cond_3
    const-wide/16 v0, -0x1

    .line 240
    iput-wide v0, p0, Ldev/oos/nativepanels/CombinedTouch;->frameDown:J

    .line 242
    :cond_4
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installParent$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 261
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 260
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/MotionEvent;

    .line 261
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const/4 v3, 0x2

    if-ne v2, v3, :cond_0

    return-object v1

    .line 262
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1

    .line 263
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p0

    if-nez p0, :cond_1

    return-object v1

    :cond_1
    return-object p1
.end method

.method private synthetic lambda$installParent$7(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 293
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 267
    invoke-interface {p3, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/MotionEvent;

    .line 268
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    const-wide/16 v4, 0x0

    const-wide/16 v6, -0x1

    const/4 v8, 0x1

    if-nez v3, :cond_7

    .line 270
    iput-wide v6, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    .line 271
    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->vertical:Z

    .line 272
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v3, v3, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3}, Ldev/oos/nativepanels/ShadeLayout;->visibleDecor()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v3

    if-eqz v3, :cond_6

    .line 273
    iget-object v9, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v9, v9, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v9, v9, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {p1, v10}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v9, p1}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto/16 :goto_2

    .line 274
    :cond_0
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 275
    iget-object p2, v3, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-direct {p0, p2, p1}, Ldev/oos/nativepanels/CombinedTouch;->belongs(Landroid/view/View;Landroid/view/View;)Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p2

    if-eq p2, v8, :cond_1

    goto :goto_1

    .line 276
    :cond_1
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    invoke-virtual {p1, p2}, Landroid/view/View;->getLocationInWindow([I)V

    .line 277
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget p1, p1, v0

    int-to-float p1, p1

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getX()F

    move-result p2

    add-float/2addr p1, p2

    iget-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget p2, p2, v8

    int-to-float p2, p2

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    add-float/2addr p2, v0

    .line 278
    iget v0, p0, Ldev/oos/nativepanels/CombinedTouch;->parentDowns:I

    add-int/2addr v0, v8

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->parentDowns:I

    .line 280
    :try_start_0
    invoke-direct {p0, v2}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-direct {p0, v3, p1, p2}, Ldev/oos/nativepanels/CombinedTouch;->hitControl(Ldev/oos/nativepanels/ShadeDecor;FF)Z

    move-result p1

    if-nez p1, :cond_2

    iput-wide v6, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    goto :goto_0

    .line 281
    :cond_2
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide p1

    iput-wide p1, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 286
    :goto_0
    iget-wide p1, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    cmp-long p1, p1, v4

    if-gez p1, :cond_3

    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 287
    :cond_3
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->startX:F

    .line 288
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->startY:F

    .line 289
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 290
    iget p1, p0, Ldev/oos/nativepanels/CombinedTouch;->parentPasses:I

    add-int/2addr p1, v8

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->parentPasses:I

    :cond_4
    return-object v1

    :catch_0
    move-exception p1

    .line 283
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 284
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 275
    :cond_5
    :goto_1
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 273
    :cond_6
    :goto_2
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 293
    :cond_7
    invoke-direct {p0, v2}, Ldev/oos/nativepanels/CombinedTouch;->owns(Landroid/view/MotionEvent;)Z

    move-result p1

    const/4 v0, 0x2

    if-eqz p1, :cond_8

    if-ne v3, v0, :cond_8

    return-object v1

    .line 294
    :cond_8
    iget-wide v9, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    cmp-long p1, v9, v4

    if-ltz p1, :cond_d

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v4

    iget-wide v9, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    cmp-long p1, v4, v9

    if-eqz p1, :cond_9

    goto :goto_4

    :cond_9
    const/4 p1, 0x5

    if-eq v3, p1, :cond_c

    const/4 p1, 0x3

    if-eq v3, p1, :cond_c

    if-ne v3, v8, :cond_a

    goto :goto_3

    :cond_a
    if-ne v3, v0, :cond_b

    .line 300
    iget-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch;->vertical:Z

    if-nez p1, :cond_b

    .line 301
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 302
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    .line 303
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getX()F

    move-result p2

    iget v0, p0, Ldev/oos/nativepanels/CombinedTouch;->startX:F

    sub-float/2addr p2, v0

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->startY:F

    sub-float/2addr v0, v2

    invoke-static {p2, v0, p1}, Ldev/oos/nativepanels/CombinedTouch;->verticalDrag(FFI)Z

    move-result p1

    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch;->vertical:Z

    if-nez p1, :cond_b

    .line 304
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->gridVisible()Z

    move-result p0

    if-eqz p0, :cond_b

    return-object v1

    .line 306
    :cond_b
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 297
    :cond_c
    :goto_3
    iput-wide v6, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    .line 298
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 294
    :cond_d
    :goto_4
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private owns(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 313
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    if-eqz v0, :cond_0

    iget-wide v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollGesture:J

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide p0

    cmp-long p0, v0, p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private ownsCurrentDown()Z
    .locals 1

    .line 310
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private prepareSplit(Ldev/oos/nativepanels/ShadeDecor;Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 337
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollAxis:Ljava/lang/Object;

    if-eqz v0, :cond_d

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->touchOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v0

    if-ne p1, v0, :cond_d

    invoke-virtual {p1}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 338
    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result v0

    if-nez v0, :cond_d

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    goto/16 :goto_3

    .line 339
    :cond_0
    const-string v0, "outside pane"

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->lastSplit:Ljava/lang/String;

    .line 340
    iget-object v0, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-static {v0}, Ldev/oos/nativepanels/SplitShadeChrome;->qsSlot(Landroid/view/View;)Landroid/view/View;

    move-result-object v0

    .line 341
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    invoke-virtual {p2, v2}, Landroid/view/View;->getLocationInWindow([I)V

    .line 342
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    int-to-float v2, v2

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getX()F

    move-result v4

    add-float/2addr v2, v4

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget v4, v4, v1

    int-to-float v4, v4

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getY()F

    move-result v5

    add-float/2addr v4, v5

    .line 343
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    invoke-virtual {v0, v5}, Landroid/view/View;->getLocationInWindow([I)V

    .line 344
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget v5, v5, v3

    int-to-float v6, v5

    cmpg-float v6, v2, v6

    if-ltz v6, :cond_d

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v6

    add-int/2addr v5, v6

    int-to-float v5, v5

    cmpl-float v5, v2, v5

    if-gez v5, :cond_d

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget v5, v5, v1

    int-to-float v6, v5

    cmpg-float v6, v4, v6

    if-ltz v6, :cond_d

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v6

    add-int/2addr v5, v6

    int-to-float v5, v5

    cmpl-float v5, v4, v5

    if-ltz v5, :cond_1

    goto/16 :goto_3

    .line 345
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v5

    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result v6

    invoke-static {v5, v6}, Ldev/oos/nativepanels/SplitShadeChrome;->narrow(II)Z

    move-result v5

    if-nez v5, :cond_4

    .line 346
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result p2

    int-to-float p2, p2

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr p2, v5

    cmpg-float p2, v2, p2

    if-gez p2, :cond_2

    move p2, v1

    goto :goto_0

    :cond_2
    move p2, v3

    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v0

    if-ne v0, v1, :cond_3

    move v0, v1

    goto :goto_1

    :cond_3
    move v0, v3

    :goto_1
    if-ne p2, v0, :cond_4

    goto/16 :goto_3

    .line 347
    :cond_4
    iget-object p2, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    invoke-virtual {p2, v0}, Landroid/widget/FrameLayout;->getLocationInWindow([I)V

    .line 348
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->position:[I

    aget p2, p2, v1

    iget-object v0, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getPaddingTop()I

    move-result v0

    add-int/2addr p2, v0

    invoke-virtual {p1}, Ldev/oos/nativepanels/ShadeDecor;->gridHeaderHeight()I

    move-result v0

    add-int/2addr p2, v0

    int-to-float p2, p2

    cmpg-float p2, v4, p2

    if-gez p2, :cond_5

    goto/16 :goto_3

    .line 349
    :cond_5
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p2

    if-eqz p2, :cond_6

    iget-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    iget-object v0, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-direct {p0, p2, v0}, Ldev/oos/nativepanels/CombinedTouch;->belongs(Landroid/view/View;Landroid/view/View;)Z

    move-result p2

    if-nez p2, :cond_7

    :cond_6
    iget-object p1, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->findHost(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    .line 350
    :cond_7
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    if-nez p1, :cond_8

    goto/16 :goto_3

    .line 351
    :cond_8
    const-string p2, "no scroll range at point"

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->lastSplit:Ljava/lang/String;

    .line 352
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->all:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->semantics:Ljava/lang/reflect/Method;

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p2, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_9
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    .line 353
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->config:Ljava/lang/reflect/Method;

    new-array v1, v3, [Ljava/lang/Object;

    invoke-virtual {v0, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 354
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->contains:Ljava/lang/reflect/Method;

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollAxis:Ljava/lang/Object;

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v1, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_2

    .line 355
    :cond_a
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->bounds:Ljava/lang/reflect/Method;

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v1, p2, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 356
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->left:Ljava/lang/reflect/Field;

    invoke-virtual {v1, p2}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v1

    cmpg-float v1, v2, v1

    if-ltz v1, :cond_9

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->right:Ljava/lang/reflect/Field;

    invoke-virtual {v1, p2}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v1

    cmpl-float v1, v2, v1

    if-gez v1, :cond_9

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->top:Ljava/lang/reflect/Field;

    invoke-virtual {v1, p2}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v1

    cmpg-float v1, v4, v1

    if-ltz v1, :cond_9

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->bottom:Ljava/lang/reflect/Field;

    invoke-virtual {v1, p2}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result p2

    cmpl-float p2, v4, p2

    if-ltz p2, :cond_b

    goto :goto_2

    .line 357
    :cond_b
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedTouch;->getProperty:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollAxis:Ljava/lang/Object;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 358
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->invokeValue:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollMax:Ljava/lang/reflect/Method;

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v1, p2, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-gtz v1, :cond_c

    goto :goto_2

    .line 360
    :cond_c
    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->initialMax:F

    .line 361
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->invokeValue:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollValue:Ljava/lang/reflect/Method;

    new-array v1, v3, [Ljava/lang/Object;

    invoke-virtual {v0, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    new-array v1, v3, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->initialScroll:F

    .line 362
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollReverse:Ljava/lang/reflect/Method;

    new-array v0, v3, [Ljava/lang/Object;

    invoke-virtual {p1, p2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch;->reversed:Z

    .line 363
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawX()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollX:F

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollY:F

    .line 364
    const-string p1, "inside scroll region"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->lastSplit:Ljava/lang/String;

    .line 365
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide p1

    iput-wide p1, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollGesture:J

    :cond_d
    :goto_3
    return-void
.end method

.method static verticalDrag(FFI)Z
    .locals 1

    .line 382
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    int-to-float p2, p2

    cmpl-float p2, v0, p2

    if-lez p2, :cond_0

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    move-result p0

    cmpl-float p0, p1, p0

    if-lez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method cancelGestures()V
    .locals 1

    .line 371
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->collapseDrag:Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->clear()V

    .line 372
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelSplitGesture()V

    return-void
.end method

.method cancelSplitGesture()V
    .locals 4

    .line 376
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->disallowed:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 377
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_0
    const-wide/16 v2, -0x1

    .line 378
    iput-wide v2, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollGesture:J

    const/4 v0, 0x0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollHost:Landroid/view/View;

    iput-boolean v1, p0, Ldev/oos/nativepanels/CombinedTouch;->disallowed:Z

    iput-boolean v1, p0, Ldev/oos/nativepanels/CombinedTouch;->committed:Z

    return-void
.end method

.method install()V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 52
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "androidx.compose.ui.platform.AndroidComposeView"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->composeView:Ljava/lang/Class;

    const/4 v1, 0x0

    .line 53
    new-array v2, v1, [Ljava/lang/Class;

    const-string v3, "getSemanticsOwner"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->semantics:Ljava/lang/reflect/Method;

    .line 55
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "androidx.compose.ui.semantics.SemanticsOwner"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 56
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "androidx.compose.ui.semantics.SemanticsOwnerKt"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const/4 v3, 0x3

    new-array v4, v3, [Ljava/lang/Class;

    aput-object v0, v4, v1

    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x1

    aput-object v0, v4, v5

    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v6, 0x2

    aput-object v0, v4, v6

    const-string v0, "getAllSemanticsNodes"

    invoke-virtual {v2, v0, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->all:Ljava/lang/reflect/Method;

    .line 57
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "androidx.compose.ui.semantics.SemanticsNode"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 58
    const-string v2, "getUnmergedConfig$ui"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->config:Ljava/lang/reflect/Method;

    .line 59
    const-string v2, "getBoundsInWindow"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->bounds:Ljava/lang/reflect/Method;

    .line 60
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "androidx.compose.ui.semantics.SemanticsConfiguration"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    new-array v4, v5, [Ljava/lang/Class;

    iget-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "androidx.compose.ui.semantics.SemanticsPropertyKey"

    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    aput-object v7, v4, v1

    const-string v7, "contains"

    invoke-virtual {v0, v7, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->contains:Ljava/lang/reflect/Method;

    .line 61
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "androidx.compose.ui.semantics.SemanticsActions"

    invoke-virtual {v0, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 62
    const-string v4, "INSTANCE"

    invoke-virtual {v0, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    const/4 v9, 0x0

    invoke-virtual {v7, v9}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 63
    const-string v10, "getOnClick"

    new-array v11, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v10, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    new-array v11, v1, [Ljava/lang/Object;

    invoke-virtual {v10, v7, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    iput-object v10, p0, Ldev/oos/nativepanels/CombinedTouch;->click:Ljava/lang/Object;

    .line 64
    const-string v10, "getSetProgress"

    new-array v11, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v10, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v10, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v7, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->progress:Ljava/lang/Object;

    .line 65
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "androidx.compose.ui.semantics.SemanticsProperties"

    invoke-virtual {v0, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 66
    const-string v7, "getHorizontalScrollAxisRange"

    new-array v10, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v7, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    invoke-virtual {v0, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v10

    invoke-virtual {v10, v9}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    new-array v11, v1, [Ljava/lang/Object;

    invoke-virtual {v7, v10, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->pager:Ljava/lang/Object;

    .line 68
    :try_start_0
    const-string v7, "getVerticalScrollAxisRange"

    new-array v10, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v7, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    invoke-virtual {v0, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v7, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollAxis:Ljava/lang/Object;

    .line 69
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v2, "get"

    new-array v4, v5, [Ljava/lang/Class;

    iget-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    aput-object v7, v4, v1

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->getProperty:Ljava/lang/reflect/Method;

    .line 70
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "androidx.compose.ui.semantics.ScrollAxisRange"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 71
    const-string v2, "getValue"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollValue:Ljava/lang/reflect/Method;

    .line 72
    const-string v2, "getMaxValue"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollMax:Ljava/lang/reflect/Method;

    .line 73
    const-string v2, "getReverseScrolling"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollReverse:Ljava/lang/reflect/Method;

    .line 74
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "kotlin.jvm.functions.Function0"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v2, "invoke"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->invokeValue:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 75
    iput-object v9, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollAxis:Ljava/lang/Object;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 76
    :goto_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "androidx.compose.ui.geometry.Rect"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 77
    const-string v2, "left"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->left:Ljava/lang/reflect/Field;

    .line 78
    const-string v2, "top"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->top:Ljava/lang/reflect/Field;

    .line 79
    const-string v2, "right"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->right:Ljava/lang/reflect/Field;

    .line 80
    const-string v2, "bottom"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->bottom:Ljava/lang/reflect/Field;

    .line 81
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.shade.NotificationShadeWindowView"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 82
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough"

    invoke-virtual {v2, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 84
    :try_start_1
    const-string v4, "canScrollQs"

    invoke-static {v2, v4}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    iput-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->canScrollQs:Ljava/lang/reflect/Field;

    .line 85
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1"

    invoke-virtual {v4, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const-string v7, "forward"

    new-array v8, v1, [Ljava/lang/Class;

    invoke-static {v4, v7, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->scrollForward:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v4

    .line 86
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v7, v7, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v7, v4}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 87
    :goto_1
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v7, v5, [Ljava/lang/Class;

    const-class v8, Landroid/view/MotionEvent;

    aput-object v8, v7, v1

    const-string v8, "dispatchTouchEvent"

    invoke-virtual {v0, v8, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v4, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v4, "native-panels:preview-gesture"

    .line 88
    invoke-interface {v0, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v4, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda2;

    invoke-direct {v4, p0}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/CombinedTouch;)V

    invoke-interface {v0, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 120
    const-string v0, "currentClippingPath"

    invoke-static {v2, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->clipPath:Ljava/lang/reflect/Field;

    .line 121
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.shade.NotificationsQuickSettingsContainer"

    invoke-virtual {v0, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 122
    const-string v4, "mStackScroller"

    invoke-static {v0, v4}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    iput-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->scroller:Ljava/lang/reflect/Field;

    .line 123
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout"

    invoke-virtual {v4, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 124
    new-array v7, v6, [Ljava/lang/Class;

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v9, v7, v1

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v9, v7, v5

    const-string v9, "getChildAtRawPosition"

    invoke-virtual {v4, v9, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    iput-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->rowAt:Ljava/lang/reflect/Method;

    .line 126
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v9, v5, [Ljava/lang/Class;

    const-class v10, Landroid/view/MotionEvent;

    aput-object v10, v9, v1

    invoke-virtual {v0, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    invoke-virtual {v7, v9}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    const-string v9, "native-panels:qs-gesture"

    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    new-instance v9, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda3;

    invoke-direct {v9, p0}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/CombinedTouch;)V

    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 150
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v9, v5, [Ljava/lang/Class;

    const-class v10, Landroid/view/MotionEvent;

    aput-object v10, v9, v1

    invoke-virtual {v4, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v7, v4}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    const-string v7, "native-panels:qs-stack-down"

    invoke-interface {v4, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    new-instance v7, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda4;

    invoke-direct {v7, p0, v0}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/CombinedTouch;Ljava/lang/Class;)V

    invoke-interface {v4, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 174
    const-class v0, Landroid/view/ViewGroup;

    const/4 v4, 0x4

    new-array v7, v4, [Ljava/lang/Class;

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v9, v7, v1

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v9, v7, v5

    const-class v9, Landroid/view/View;

    aput-object v9, v7, v6

    const-class v9, Landroid/graphics/PointF;

    aput-object v9, v7, v3

    const-string v9, "isTransformedTouchPointInView"

    invoke-static {v0, v9, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 175
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v0}, Lio/github/libxposed/api/XposedModule;->getInvoker(Ljava/lang/reflect/Method;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v0

    sget-object v7, Lio/github/libxposed/api/XposedInterface$Invoker$Type;->ORIGIN:Lio/github/libxposed/api/XposedInterface$Invoker$Type$Origin;

    invoke-interface {v0, v7}, Lio/github/libxposed/api/XposedInterface$Invoker;->setType(Lio/github/libxposed/api/XposedInterface$Invoker$Type;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v0

    .line 176
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v4, v4, [Ljava/lang/Class;

    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v10, v4, v1

    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v10, v4, v5

    const-class v10, Landroid/view/View;

    aput-object v10, v4, v6

    const-class v6, Landroid/graphics/PointF;

    aput-object v6, v4, v3

    invoke-virtual {v2, v9, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v7, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v4, "native-panels:qs-clip-hit"

    .line 177
    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v4, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda5;

    invoke-direct {v4, p0, v0}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Invoker;)V

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 190
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->composeView:Ljava/lang/Class;

    new-array v4, v5, [Ljava/lang/Class;

    const-class v6, Landroid/view/MotionEvent;

    aput-object v6, v4, v1

    invoke-virtual {v3, v8, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v0, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v3, "native-panels:qs-compose-input"

    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v3, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda6;

    invoke-direct {v3, p0}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/CombinedTouch;)V

    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 218
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v3, v5, [Ljava/lang/Class;

    const-class v4, Landroid/view/MotionEvent;

    aput-object v4, v3, v1

    const-string v1, "onInterceptTouchEvent"

    invoke-virtual {v2, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:qs-frame-input"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda7;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/CombinedTouch;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method installParent()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 250
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.shade.QuickSettingsControllerImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 251
    const-string v1, "mPanelView"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    .line 252
    const-string v2, "mQs"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    .line 253
    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Landroid/view/MotionEvent;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    const-string v5, "onIntercept"

    invoke-virtual {v0, v5, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 256
    :try_start_0
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "com.android.systemui.shade.NotificationPanelViewController$TouchHandler"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const-string v5, "onInterceptTouchEvent"

    new-array v3, v3, [Ljava/lang/Class;

    const-class v7, Landroid/view/MotionEvent;

    aput-object v7, v3, v6

    .line 257
    invoke-virtual {v4, v5, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 258
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v4, v3}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 259
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v4, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v4, "native-panels:split-scroll-owner"

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v4, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda0;

    invoke-direct {v4, p0}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedTouch;)V

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 266
    :catch_0
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedTouch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v3, "native-panels:qs-parent-input"

    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v3, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda1;

    invoke-direct {v3, p0, v2, v1}, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/CombinedTouch;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V

    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method report()Ljava/lang/String;
    .locals 4

    .line 473
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "QS touch: splitScroll="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Ldev/oos/nativepanels/CombinedTouch;->claims:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " splitEdgePass="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedTouch;->edgePasses:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " splitLast="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->lastSplit:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " range="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedTouch;->initialScroll:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->initialMax:F

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " parentDown="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->parentDowns:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " parentPass="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->parentPasses:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " downs="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->downs:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " stackPass="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->stackPasses:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " clipPass="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->clipPasses:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " last="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " composeDown="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->delivered:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " cancel="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->cancelled:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " composeLast="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedTouch;->lastComposeAction:I

    if-gez v2, :cond_0

    const-string p0, "none"

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget v3, p0, Ldev/oos/nativepanels/CombinedTouch;->lastComposeAction:I

    invoke-static {v3}, Landroid/view/MotionEvent;->actionToString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-boolean p0, p0, Ldev/oos/nativepanels/CombinedTouch;->lastComposeHandled:Z

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method reset()V
    .locals 3

    .line 472
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch;->cancelGestures()V

    const/4 v0, 0x0

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->edgePasses:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->claims:I

    const-wide/16 v1, -0x1

    iput-wide v1, p0, Ldev/oos/nativepanels/CombinedTouch;->frameDown:J

    iput-wide v1, p0, Ldev/oos/nativepanels/CombinedTouch;->gesture:J

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->parentPasses:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->parentDowns:I

    const/4 v1, 0x0

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->host:Landroid/view/View;

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedTouch;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->atControl:Z

    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedTouch;->inDown:Z

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->cancelled:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->delivered:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->clipPasses:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->stackPasses:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->downs:I

    const-string v0, "none"

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch;->last:Ljava/lang/String;

    const/4 v0, -0x1

    iput v0, p0, Ldev/oos/nativepanels/CombinedTouch;->lastComposeAction:I

    return-void
.end method
