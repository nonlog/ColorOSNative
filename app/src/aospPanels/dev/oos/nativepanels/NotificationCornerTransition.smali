.class final Ldev/oos/nativepanels/NotificationCornerTransition;
.super Ljava/lang/Object;
.source "NotificationCornerTransition.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/NotificationCornerTransition$Edge;
    }
.end annotation


# static fields
.field static final BOTTOM:I = 0x2

.field static final DURATION_MILLIS:J = 0xb4L

.field private static final FOLLOW_END:D

.field static final TOP:I = 0x1


# instance fields
.field private final bottom:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

.field private final top:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;


# direct methods
.method static bridge synthetic -$$Nest$sfgetFOLLOW_END()D
    .locals 2

    sget-wide v0, Ldev/oos/nativepanels/NotificationCornerTransition;->FOLLOW_END:D

    return-wide v0
.end method

.method static bridge synthetic -$$Nest$smease(F)F
    .locals 0

    invoke-static {p0}, Ldev/oos/nativepanels/NotificationCornerTransition;->ease(F)F

    move-result p0

    return p0
.end method

.method static constructor <clinit>()V
    .locals 2

    const-wide/high16 v0, -0x3fe0000000000000L    # -8.0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->expm1(D)D

    move-result-wide v0

    neg-double v0, v0

    sput-wide v0, Ldev/oos/nativepanels/NotificationCornerTransition;->FOLLOW_END:D

    return-void
.end method

.method constructor <init>()V
    .locals 2

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;-><init>(Ldev/oos/nativepanels/NotificationCornerTransition-IA;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->top:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    .line 10
    new-instance v0, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    invoke-direct {v0, v1}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;-><init>(Ldev/oos/nativepanels/NotificationCornerTransition-IA;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->bottom:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    return-void
.end method

.method private static ease(F)F
    .locals 8

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    move v3, v1

    :goto_0
    const/16 v4, 0x10

    const/high16 v5, 0x40400000    # 3.0f

    const/high16 v6, 0x3f000000    # 0.5f

    if-ge v2, v4, :cond_1

    add-float v4, v0, v3

    mul-float/2addr v4, v6

    sub-float v6, v1, v4

    mul-float/2addr v5, v6

    mul-float/2addr v6, v5

    mul-float/2addr v6, v4

    const v7, 0x3ecccccd    # 0.4f

    mul-float/2addr v6, v7

    mul-float/2addr v5, v4

    mul-float/2addr v5, v4

    const v7, 0x3e4ccccd    # 0.2f

    mul-float/2addr v5, v7

    add-float/2addr v6, v5

    mul-float v5, v4, v4

    mul-float/2addr v5, v4

    add-float/2addr v6, v5

    cmpg-float v5, v6, p0

    if-gez v5, :cond_0

    move v0, v4

    goto :goto_1

    :cond_0
    move v3, v4

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    add-float/2addr v0, v3

    mul-float/2addr v0, v6

    mul-float p0, v0, v0

    const/high16 v1, 0x40000000    # 2.0f

    mul-float/2addr v0, v1

    sub-float/2addr v5, v0

    mul-float/2addr p0, v5

    return p0
.end method


# virtual methods
.method bottom(J)F
    .locals 0

    .line 24
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->bottom:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->value(J)F

    move-result p0

    return p0
.end method

.method isRunning(J)Z
    .locals 1

    .line 26
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->top:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    invoke-virtual {v0, p1, p2}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->isRunning(J)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->bottom:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->isRunning(J)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method target(FFJZ)V
    .locals 6

    .line 19
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->top:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    const/4 v5, 0x1

    move v1, p1

    move-wide v2, p3

    move v4, p5

    invoke-virtual/range {v0 .. v5}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->target(FJZZ)V

    move p4, v4

    .line 20
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->bottom:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    const/4 p5, 0x1

    move p1, p2

    move-wide p2, v2

    invoke-virtual/range {p0 .. p5}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->target(FJZZ)V

    return-void
.end method

.method target(IJZ)V
    .locals 14

    .line 13
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->top:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    and-int/lit8 v1, p1, 0x1

    const/high16 v6, 0x3f800000    # 1.0f

    const/4 v7, 0x0

    if-eqz v1, :cond_0

    move v1, v6

    goto :goto_0

    :cond_0
    move v1, v7

    :goto_0
    const/4 v5, 0x0

    move-wide/from16 v2, p2

    move/from16 v4, p4

    invoke-virtual/range {v0 .. v5}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->target(FJZZ)V

    .line 14
    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->bottom:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    and-int/lit8 p0, p1, 0x2

    if-eqz p0, :cond_1

    move v9, v6

    goto :goto_1

    :cond_1
    move v9, v7

    :goto_1
    const/4 v13, 0x0

    move-wide/from16 v10, p2

    move/from16 v12, p4

    invoke-virtual/range {v8 .. v13}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->target(FJZZ)V

    return-void
.end method

.method top(J)F
    .locals 0

    .line 23
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCornerTransition;->top:Ldev/oos/nativepanels/NotificationCornerTransition$Edge;

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCornerTransition$Edge;->value(J)F

    move-result p0

    return p0
.end method
