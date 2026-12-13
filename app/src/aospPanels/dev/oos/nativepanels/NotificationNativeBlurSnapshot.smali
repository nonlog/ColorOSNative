.class final Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;
.super Ljava/lang/Object;
.source "NotificationNativeBlurSnapshot.java"


# static fields
.field private static final CORNERS:[Ljava/lang/String;

.field private static final METHODS:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field private final applyConfig:Ljava/lang/reflect/Method;

.field private final config:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final current:[F

.field private final getConfig:Ljava/lang/reflect/Method;

.field private final getStroke:Ljava/lang/reflect/Method;

.field private final getters:[Ljava/lang/reflect/Method;

.field private final original:[F

.field private owned:Z

.field private final proxy:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final setters:[Ljava/lang/reflect/Method;

.field private final stroke:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final written:[F


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 10
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->METHODS:Ljava/util/Map;

    const/4 v0, 0x5

    .line 11
    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "LeftTopCornerRadius"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "RightTopCornerRadius"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "LeftBottomCornerRadius"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "RightBottomCornerRadius"

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "Radius"

    aput-object v2, v0, v1

    sput-object v0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->CORNERS:[Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x5

    .line 15
    new-array v1, v0, [Ljava/lang/reflect/Method;

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getters:[Ljava/lang/reflect/Method;

    new-array v1, v0, [Ljava/lang/reflect/Method;

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->setters:[Ljava/lang/reflect/Method;

    .line 16
    new-array v1, v0, [F

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->original:[F

    new-array v1, v0, [F

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->written:[F

    new-array v0, v0, [F

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->current:[F

    .line 26
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->proxy:Ljava/lang/ref/WeakReference;

    .line 27
    const-string v0, "getBlurConfig"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getConfig:Ljava/lang/reflect/Method;

    .line 28
    const-string v2, "applyBlurConfig"

    invoke-static {p1, v2, v1}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->applyConfig:Ljava/lang/reflect/Method;

    .line 29
    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 30
    const-string v0, "getGradientStrokeCornerParam"

    invoke-static {p1, v0, v1}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getStroke:Ljava/lang/reflect/Method;

    .line 31
    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 32
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->config:Ljava/lang/ref/WeakReference;

    .line 33
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->stroke:Ljava/lang/ref/WeakReference;

    move v2, v1

    .line 34
    :goto_0
    sget-object v3, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->CORNERS:[Ljava/lang/String;

    array-length v4, v3

    if-ge v2, v4, :cond_1

    const/4 v4, 0x4

    if-ne v2, v4, :cond_0

    move-object v4, v0

    goto :goto_1

    :cond_0
    move-object v4, p1

    .line 36
    :goto_1
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getters:[Ljava/lang/reflect/Method;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "get"

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    aget-object v7, v3, v2

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6, v1}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v6

    aput-object v6, v5, v2

    .line 37
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->setters:[Ljava/lang/reflect/Method;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "set"

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    aget-object v3, v3, v2

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v6, 0x1

    invoke-static {v4, v3, v6}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v3

    aput-object v3, v5, v2

    .line 38
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->original:[F

    iget-object v5, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getters:[Ljava/lang/reflect/Method;

    aget-object v5, v5, v2

    new-array v6, v1, [Ljava/lang/Object;

    invoke-virtual {v5, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    aput v4, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method static capture(Ljava/lang/Object;)Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;
    .locals 2

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    .line 21
    :cond_0
    :try_start_0
    new-instance v1, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;-><init>(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    return-object v0
.end method

.method static synthetic lambda$method$0(Ljava/lang/Class;)Ljava/util/Map;
    .locals 0

    .line 114
    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    return-object p0
.end method

.method private static method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    if-eqz p0, :cond_3

    .line 114
    sget-object v0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->METHODS:Ljava/util/Map;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot$$ExternalSyntheticLambda0;

    invoke-direct {v2}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot$$ExternalSyntheticLambda0;-><init>()V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-eqz p2, :cond_0

    .line 115
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "(float)"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, p1

    .line 116
    :goto_0
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/reflect/Method;

    if-nez v2, :cond_2

    .line 118
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    const/4 v2, 0x0

    if-eqz p2, :cond_1

    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v3, p2, v2

    goto :goto_1

    :cond_1
    new-array p2, v2, [Ljava/lang/Class;

    :goto_1
    invoke-virtual {p0, p1, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    .line 119
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p0

    :cond_2
    return-object v2

    .line 113
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "missing "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private read()[F
    .locals 9

    .line 103
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->proxy:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->matches(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 104
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->config:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->stroke:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    .line 106
    :goto_0
    :try_start_0
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->current:[F

    array-length v6, v5

    if-ge v4, v6, :cond_2

    .line 107
    iget-object v6, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getters:[Ljava/lang/reflect/Method;

    aget-object v6, v6, v4

    const/4 v7, 0x4

    if-ne v4, v7, :cond_1

    move-object v7, v2

    goto :goto_1

    :cond_1
    move-object v7, v0

    :goto_1
    new-array v8, v3, [Ljava/lang/Object;

    invoke-virtual {v6, v7, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    aput v6, v5, v4
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    return-object v5

    :catch_0
    return-object v1
.end method

.method private static same(FF)Z
    .locals 0

    .line 125
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result p0

    invoke-static {p1}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result p1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method beforeWrite()Z
    .locals 4

    .line 53
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->read()[F

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 55
    :cond_0
    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_3

    .line 56
    iget-boolean v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->owned:Z

    if-eqz v2, :cond_1

    aget v2, v0, v1

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->written:[F

    aget v3, v3, v1

    invoke-static {v2, v3}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->same(FF)Z

    move-result v2

    if-nez v2, :cond_2

    :cond_1
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->original:[F

    aget v3, v0, v1

    aput v3, v2, v1

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    const/4 p0, 0x1

    return p0
.end method

.method matches(Ljava/lang/Object;)Z
    .locals 5

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 43
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->proxy:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, p1, :cond_0

    goto :goto_0

    .line 44
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->config:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->stroke:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v1, :cond_1

    if-eqz v2, :cond_1

    .line 46
    :try_start_0
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getConfig:Ljava/lang/reflect/Method;

    new-array v4, v0, [Ljava/lang/Object;

    .line 47
    invoke-virtual {v3, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->getStroke:Ljava/lang/reflect/Method;

    new-array p1, v0, [Ljava/lang/Object;

    invoke-virtual {p0, v1, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    if-ne p0, v2, :cond_1

    const/4 p0, 0x1

    return p0

    :catch_0
    :cond_1
    :goto_0
    return v0
.end method

.method nativeRadius(FF)V
    .locals 2

    .line 72
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p2}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    cmpl-float v1, p1, v0

    if-nez v1, :cond_0

    cmpl-float v0, p2, v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 73
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->original:[F

    const/4 v0, 0x4

    aput p1, p0, v0

    const/4 v0, 0x1

    aput p1, p0, v0

    const/4 v0, 0x0

    aput p1, p0, v0

    const/4 p1, 0x3

    .line 74
    aput p2, p0, p1

    const/4 p1, 0x2

    aput p2, p0, p1

    :cond_1
    :goto_0
    return-void
.end method

.method restore()Z
    .locals 8

    .line 79
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->owned:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 80
    :cond_0
    iput-boolean v1, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->owned:Z

    .line 81
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->read()[F

    move-result-object v0

    if-nez v0, :cond_1

    return v1

    :cond_1
    move v2, v1

    .line 83
    :goto_0
    array-length v3, v0

    if-ge v2, v3, :cond_3

    aget v3, v0, v2

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->written:[F

    aget v4, v4, v2

    invoke-static {v3, v4}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->same(FF)Z

    move-result v3

    if-nez v3, :cond_2

    return v1

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 84
    :cond_3
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->config:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->stroke:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    move v4, v1

    move v5, v4

    .line 86
    :goto_1
    array-length v6, v0

    if-ge v4, v6, :cond_6

    .line 87
    aget v6, v0, v4

    iget-object v7, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->original:[F

    aget v7, v7, v4

    invoke-static {v6, v7}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->same(FF)Z

    move-result v6

    if-eqz v6, :cond_4

    goto :goto_3

    .line 91
    :cond_4
    :try_start_0
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->setters:[Ljava/lang/reflect/Method;

    aget-object v5, v5, v4

    const/4 v6, 0x4

    if-ne v4, v6, :cond_5

    move-object v6, v3

    goto :goto_2

    :cond_5
    move-object v6, v2

    :goto_2
    iget-object v7, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->original:[F

    aget v7, v7, v4

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v5, 0x1

    :goto_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 94
    :cond_6
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->proxy:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v5, :cond_7

    .line 95
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->matches(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 96
    :try_start_1
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->applyConfig:Ljava/lang/reflect/Method;

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_7
    return v5
.end method

.method written()Z
    .locals 4

    .line 63
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->read()[F

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 65
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->written:[F

    array-length v3, v0

    invoke-static {v0, v1, v2, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 v0, 0x1

    .line 66
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->owned:Z

    return v0
.end method
