.class final Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;
.super Ljava/lang/Object;
.source "CombinedTouch.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedTouch;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "CollapseDrag"
.end annotation


# instance fields
.field private downTime:J

.field private frame:Landroid/view/ViewGroup;

.field private lastY:F

.field private slop:I

.field private vertical:Z

.field private x:F

.field private y:F


# direct methods
.method static bridge synthetic -$$Nest$fgetframe(Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;)Landroid/view/ViewGroup;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->frame:Landroid/view/ViewGroup;

    return-object p0
.end method

.method constructor <init>()V
    .locals 0

    .line 387
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method begin(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V
    .locals 2

    .line 395
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->frame:Landroid/view/ViewGroup;

    .line 396
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->slop:I

    .line 397
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v0

    iput-wide v0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->downTime:J

    .line 398
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->x:F

    .line 399
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->y:F

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->lastY:F

    const/4 p1, 0x0

    .line 400
    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->vertical:Z

    return-void
.end method

.method clear()V
    .locals 1

    const/4 v0, 0x0

    .line 423
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->frame:Landroid/view/ViewGroup;

    return-void
.end method

.method handBack()V
    .locals 2

    .line 418
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->frame:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 419
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->frame:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->frame:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 420
    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->clear()V

    return-void
.end method

.method upwards(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 404
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->frame:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v2

    iget-wide v4, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->downTime:J

    cmp-long v0, v2, v4

    if-nez v0, :cond_4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_0

    goto :goto_1

    .line 405
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iget v3, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->x:F

    sub-float/2addr v0, v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v3

    iget v4, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->y:F

    sub-float/2addr v3, v4

    .line 406
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v4

    iget v5, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->lastY:F

    cmpg-float v4, v4, v5

    if-gez v4, :cond_1

    move v4, v2

    goto :goto_0

    :cond_1
    move v4, v1

    .line 407
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->lastY:F

    .line 408
    iget-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->vertical:Z

    if-nez p1, :cond_3

    .line 409
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget v5, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->slop:I

    int-to-float v5, v5

    cmpl-float p1, p1, v5

    if-lez p1, :cond_2

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v5

    cmpl-float p1, p1, v5

    if-ltz p1, :cond_2

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->clear()V

    return v1

    .line 410
    :cond_2
    iget p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->slop:I

    invoke-static {v0, v3, p1}, Ldev/oos/nativepanels/CombinedTouch;->verticalDrag(FFI)Z

    move-result p1

    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->vertical:Z

    .line 412
    :cond_3
    iget-boolean p1, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->vertical:Z

    if-eqz p1, :cond_4

    iget p0, p0, Ldev/oos/nativepanels/CombinedTouch$CollapseDrag;->slop:I

    neg-int p0, p0

    int-to-float p0, p0

    cmpg-float p0, v3, p0

    if-gez p0, :cond_4

    if-eqz v4, :cond_4

    return v2

    :cond_4
    :goto_1
    return v1
.end method
