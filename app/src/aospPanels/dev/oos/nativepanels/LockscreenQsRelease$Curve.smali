.class final Ldev/oos/nativepanels/LockscreenQsRelease$Curve;
.super Ljava/lang/Object;
.source "LockscreenQsRelease.java"

# interfaces
.implements Landroid/animation/TimeInterpolator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/LockscreenQsRelease;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Curve"
.end annotation


# static fields
.field private static final STEP_MS:I = 0x4


# instance fields
.field final millis:I

.field private final progress:[F


# direct methods
.method private constructor <init>([FI)V
    .locals 0

    .line 68
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->progress:[F

    iput p2, p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->millis:I

    return-void
.end method

.method static sample(FFJLdev/oos/nativepanels/LockscreenQsRelease$Position;)Ldev/oos/nativepanels/LockscreenQsRelease$Curve;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    cmpg-float v0, p0, p1

    const/4 v1, 0x0

    if-lez v0, :cond_5

    const-wide/16 v2, 0x0

    cmp-long v0, p2, v2

    if-gtz v0, :cond_0

    goto :goto_2

    :cond_0
    const/16 v0, 0x40

    .line 72
    new-array v0, v0, [F

    const/4 v2, 0x1

    move v3, v2

    :goto_0
    const/16 v4, 0x1f4

    if-gt v3, v4, :cond_5

    mul-int/lit8 v4, v3, 0x4

    int-to-long v4, v4

    const-wide/32 v6, 0xf4240

    mul-long/2addr v4, v6

    .line 76
    invoke-static {v4, v5, p2, p3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v4

    .line 77
    invoke-interface {p4, v4, v5}, Ldev/oos/nativepanels/LockscreenQsRelease$Position;->at(J)F

    move-result v8

    sub-float v8, p0, v8

    sub-float v9, p0, p1

    div-float/2addr v8, v9

    .line 78
    invoke-static {v8}, Ljava/lang/Float;->isFinite(F)Z

    move-result v9

    if-nez v9, :cond_1

    return-object v1

    .line 79
    :cond_1
    array-length v9, v0

    if-ne v3, v9, :cond_2

    array-length v9, v0

    mul-int/lit8 v9, v9, 0x2

    invoke-static {v0, v9}, Ljava/util/Arrays;->copyOf([FI)[F

    move-result-object v0

    :cond_2
    const/high16 v9, 0x3f800000    # 1.0f

    cmpl-float v10, v8, v9

    if-gez v10, :cond_4

    cmp-long v10, v4, p2

    if-nez v10, :cond_3

    goto :goto_1

    :cond_3
    const/4 v4, 0x0

    .line 84
    invoke-static {v4, v8}, Ljava/lang/Math;->max(FF)F

    move-result v4

    aput v4, v0, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 81
    :cond_4
    :goto_1
    aput v9, v0, v3

    .line 82
    new-instance p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;

    add-int/2addr v3, v2

    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([FI)[F

    move-result-object p1

    const-wide/32 p2, 0xf423f

    add-long/2addr v4, p2

    div-long/2addr v4, v6

    long-to-int p2, v4

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;-><init>([FI)V

    return-object p0

    :cond_5
    :goto_2
    return-object v1
.end method


# virtual methods
.method apply(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 100
    invoke-virtual {p1, p0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 101
    iget p0, p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->millis:I

    int-to-long v0, p0

    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    return-void
.end method

.method public getInterpolation(F)F
    .locals 4

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-gtz v1, :cond_0

    return v0

    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v1, p1, v0

    if-ltz v1, :cond_1

    return v0

    .line 92
    :cond_1
    iget v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->millis:I

    int-to-float v0, v0

    mul-float/2addr p1, v0

    .line 93
    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->progress:[F

    array-length v0, v0

    const/high16 v1, 0x40800000    # 4.0f

    div-float v1, p1, v1

    float-to-int v1, v1

    add-int/lit8 v0, v0, -0x2

    .line 94
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 95
    iget v1, p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->millis:I

    mul-int/lit8 v2, v0, 0x4

    sub-int/2addr v1, v2

    const/4 v3, 0x4

    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 96
    iget-object p0, p0, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->progress:[F

    aget v3, p0, v0

    add-int/lit8 v0, v0, 0x1

    aget p0, p0, v0

    sub-float/2addr p0, v3

    int-to-float v0, v2

    sub-float/2addr p1, v0

    int-to-float v0, v1

    div-float/2addr p1, v0

    mul-float/2addr p0, p1

    add-float/2addr v3, p0

    return v3
.end method
