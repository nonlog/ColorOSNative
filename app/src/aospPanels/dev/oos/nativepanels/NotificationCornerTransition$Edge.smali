.class final Ldev/oos/nativepanels/NotificationCornerTransition$Edge;
.super Ljava/lang/Object;
.source "NotificationCornerTransition.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationCornerTransition;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Edge"
.end annotation


# instance fields
.field private followsNative:Z

.field private from:F

.field private initialized:Z

.field private started:J

.field private to:F


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Ldev/oos/nativepanels/NotificationCornerTransition-IA;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;-><init>()V

    return-void
.end method


# virtual methods
.method isRunning(J)Z
    .locals 2

    .line 58
    iget v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->from:F

    iget v1, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->to:F

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_0

    iget-wide v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->started:J

    sub-long/2addr p1, v0

    const-wide/16 v0, 0xb4

    cmp-long p0, p1, v0

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method target(FJZZ)V
    .locals 1

    .line 35
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->initialized:Z

    if-eqz v0, :cond_2

    if-nez p4, :cond_0

    goto :goto_0

    .line 40
    :cond_0
    iget p4, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->to:F

    cmpl-float p4, p1, p4

    if-eqz p4, :cond_1

    .line 42
    invoke-virtual {p0, p2, p3}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->value(J)F

    move-result p4

    iput p4, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->from:F

    .line 43
    iput p1, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->to:F

    .line 44
    iput-wide p2, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->started:J

    .line 45
    iput-boolean p5, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->followsNative:Z

    :cond_1
    return-void

    :cond_2
    :goto_0
    const/4 p4, 0x1

    .line 36
    iput-boolean p4, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->initialized:Z

    .line 37
    iput p1, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->to:F

    iput p1, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->from:F

    .line 38
    iput-wide p2, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->started:J

    .line 39
    iput-boolean p5, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->followsNative:Z

    return-void
.end method

.method value(J)F
    .locals 8

    .line 50
    iget v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->from:F

    iget v1, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->to:F

    cmpl-float v2, v0, v1

    if-eqz v2, :cond_3

    iget-wide v2, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->started:J

    sub-long v4, p1, v2

    const-wide/16 v6, 0xb4

    cmp-long v4, v4, v6

    if-ltz v4, :cond_0

    goto :goto_1

    :cond_0
    cmp-long v1, p1, v2

    if-gtz v1, :cond_1

    return v0

    :cond_1
    sub-long/2addr p1, v2

    long-to-float p1, p1

    const/high16 p2, 0x43340000    # 180.0f

    div-float/2addr p1, p2

    .line 53
    iget-boolean p2, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->followsNative:Z

    if-eqz p2, :cond_2

    const-wide/high16 v0, -0x3fe0000000000000L    # -8.0

    float-to-double p1, p1

    mul-double/2addr p1, v0

    invoke-static {p1, p2}, Ljava/lang/Math;->expm1(D)D

    move-result-wide p1

    neg-double p1, p1

    invoke-static {}, Ldev/oos/nativepanels/NotificationCornerTransition;->-$$Nest$sfgetFOLLOW_END()D

    move-result-wide v0

    div-double/2addr p1, v0

    double-to-float p1, p1

    goto :goto_0

    :cond_2
    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCornerTransition;->-$$Nest$smease(F)F

    move-result p1

    .line 54
    :goto_0
    iget p2, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->from:F

    iget p0, p0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->to:F

    sub-float/2addr p0, p2

    mul-float/2addr p0, p1

    add-float/2addr p2, p0

    return p2

    :cond_3
    :goto_1
    return v1
.end method
