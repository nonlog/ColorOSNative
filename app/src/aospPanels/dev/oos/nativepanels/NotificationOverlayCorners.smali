.class final Ldev/oos/nativepanels/NotificationOverlayCorners;
.super Ljava/lang/Object;
.source "NotificationOverlayCorners.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/NotificationOverlayCorners$State;,
        Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;,
        Ldev/oos/nativepanels/NotificationOverlayCorners$Background;,
        Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;,
        Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;
    }
.end annotation


# instance fields
.field private final methods:Ljava/util/Map;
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

.field private final states:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ldev/oos/nativepanels/NotificationOverlayCorners$State;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static bridge synthetic -$$Nest$mcall(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$mmethod(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/NotificationOverlayCorners;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->property(Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$smhasRadii([FFF)Z
    .locals 0

    invoke-static {p0, p1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->hasRadii([FFF)Z

    move-result p0

    return p0
.end method

.method static bridge synthetic -$$Nest$smsame(FF)Z
    .locals 0

    invoke-static {p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->same(FF)Z

    move-result p0

    return p0
.end method

.method constructor <init>()V
    .locals 1

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    .line 18
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->methods:Ljava/util/Map;

    return-void
.end method

.method private call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    .line 118
    invoke-direct {p0, p1, p2, v0}, Ldev/oos/nativepanels/NotificationOverlayCorners;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object p0

    new-array p2, v0, [Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 117
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "missing "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private find(Landroid/view/View;)Ldev/oos/nativepanels/NotificationOverlayCorners$State;
    .locals 3

    .line 90
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v0, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 91
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;

    .line 92
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-nez v2, :cond_1

    .line 94
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->restore()V

    .line 95
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    if-ne v2, p1, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method private static hasRadii([FFF)Z
    .locals 3

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    .line 311
    array-length v1, p0

    const/16 v2, 0x8

    if-ne v1, v2, :cond_0

    aget v1, p0, v0

    cmpl-float v1, v1, p1

    if-nez v1, :cond_0

    const/4 v1, 0x1

    aget v2, p0, v1

    cmpl-float v2, v2, p1

    if-nez v2, :cond_0

    const/4 v2, 0x2

    aget v2, p0, v2

    cmpl-float v2, v2, p1

    if-nez v2, :cond_0

    const/4 v2, 0x3

    aget v2, p0, v2

    cmpl-float p1, v2, p1

    if-nez p1, :cond_0

    const/4 p1, 0x4

    aget p1, p0, p1

    cmpl-float p1, p1, p2

    if-nez p1, :cond_0

    const/4 p1, 0x5

    aget p1, p0, p1

    cmpl-float p1, p1, p2

    if-nez p1, :cond_0

    const/4 p1, 0x6

    aget p1, p0, p1

    cmpl-float p1, p1, p2

    if-nez p1, :cond_0

    const/4 p1, 0x7

    aget p0, p0, p1

    cmpl-float p0, p0, p2

    if-nez p0, :cond_0

    return v1

    :cond_0
    return v0
.end method

.method static synthetic lambda$method$0(Ljava/lang/Class;)Ljava/util/Map;
    .locals 0

    .line 123
    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    return-object p0
.end method

.method private method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    if-eqz p1, :cond_3

    .line 123
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->methods:Ljava/util/Map;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/NotificationOverlayCorners$$ExternalSyntheticLambda0;

    invoke-direct {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$$ExternalSyntheticLambda0;-><init>()V

    invoke-interface {p0, v0, v1}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    if-eqz p3, :cond_0

    .line 124
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "(float)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p2

    .line 125
    :goto_0
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Method;

    if-nez v1, :cond_2

    .line 127
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const/4 v1, 0x0

    if-eqz p3, :cond_1

    const/4 p3, 0x1

    new-array p3, p3, [Ljava/lang/Class;

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v2, p3, v1

    goto :goto_1

    :cond_1
    new-array p3, v1, [Ljava/lang/Class;

    :goto_1
    invoke-virtual {p1, p2, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    .line 128
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1

    :cond_2
    return-object v1

    .line 122
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "missing "

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private property(Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 134
    new-instance v0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "get"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {p0, p1, v1, v2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "set"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 v2, 0x1

    invoke-direct {p0, p1, p2, v2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->method(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object p0

    invoke-direct {v0, p1, v1, p0}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;-><init>(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    return-object v0
.end method

.method private static radius(F)Z
    .locals 1

    .line 308
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float p0, p0, v0

    if-ltz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private resolve(Landroid/view/View;)Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 102
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 103
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v0

    if-ne v0, p1, :cond_5

    .line 104
    const-string p1, "getDefaultDrawable"

    invoke-direct {p0, v1, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    .line 105
    instance-of v0, p1, Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Landroid/graphics/drawable/Drawable;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz p1, :cond_2

    .line 106
    instance-of p1, v0, Landroid/graphics/drawable/GradientDrawable;

    if-eqz p1, :cond_1

    goto :goto_1

    .line 107
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "unsupported overlay fallback shape"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    :goto_1
    if-eqz v0, :cond_4

    .line 108
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_2

    .line 109
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "unowned overlay fallback"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 110
    :cond_4
    :goto_2
    const-string p1, "getViewBlurProxy"

    invoke-direct {p0, v1, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    .line 111
    const-string p1, "getBlurConfig"

    invoke-direct {p0, v3, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 112
    const-string p1, "getGradientStrokeCornerParam"

    invoke-direct {p0, v4, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    move-object p0, v0

    .line 113
    new-instance v0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;

    move-object v2, p0

    check-cast v2, Landroid/graphics/drawable/GradientDrawable;

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;-><init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/GradientDrawable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/NotificationOverlayCorners-IA;)V

    return-object v0

    .line 103
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "unowned overlay background"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static same(FF)Z
    .locals 0

    .line 305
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
.method apply(Landroid/view/View;FF)Z
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_8

    .line 45
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->radius(F)Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-static {p3}, Ldev/oos/nativepanels/NotificationOverlayCorners;->radius(F)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_2

    .line 46
    :cond_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->find(Landroid/view/View;)Ldev/oos/nativepanels/NotificationOverlayCorners$State;

    move-result-object v1

    .line 48
    :try_start_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->resolve(Landroid/view/View;)Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;

    move-result-object v2

    if-nez v1, :cond_1

    .line 50
    new-instance v3, Ldev/oos/nativepanels/NotificationOverlayCorners$State;

    invoke-direct {v3, p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$State;-><init>(Ldev/oos/nativepanels/NotificationOverlayCorners;Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 51
    :try_start_1
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v1, v3

    goto :goto_0

    :catch_0
    move-object v1, v3

    goto :goto_1

    .line 53
    :cond_1
    :goto_0
    :try_start_2
    iget-object v3, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    if-eqz v3, :cond_2

    iget-object v3, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    invoke-virtual {v3, v2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->matches(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Z

    move-result v3

    if-nez v3, :cond_4

    .line 54
    :cond_2
    iget-object v3, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    if-eqz v3, :cond_3

    iget-object v3, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    invoke-virtual {v3}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->restore()Z

    .line 55
    :cond_3
    new-instance v3, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    invoke-direct {v3, p0, v2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;-><init>(Ldev/oos/nativepanels/NotificationOverlayCorners;Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)V

    iput-object v3, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    .line 57
    :cond_4
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->top:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v2, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->apply(F)Z

    move-result v2

    iget-object v3, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->bottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v3, p3}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->apply(F)Z

    move-result v3

    or-int/2addr v2, v3

    .line 58
    iget-object v3, v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    invoke-virtual {v3, p2, p3}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->apply(FF)Z

    move-result p2

    if-eqz v2, :cond_5

    .line 59
    invoke-virtual {p1}, Landroid/view/View;->invalidateOutline()V

    :cond_5
    if-nez v2, :cond_6

    if-eqz p2, :cond_7

    .line 60
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    :cond_7
    const/4 p0, 0x1

    return p0

    :catch_1
    :goto_1
    if-eqz v1, :cond_8

    .line 65
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->restore()V

    .line 66
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_8
    :goto_2
    return v0
.end method

.method clear()V
    .locals 2

    .line 84
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationOverlayCorners$State;

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->restore()V

    goto :goto_0

    .line 85
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method nativeFallbackSource(Landroid/view/View;FFFF)V
    .locals 4

    if-eqz p1, :cond_4

    .line 22
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->radius(F)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p3}, Ldev/oos/nativepanels/NotificationOverlayCorners;->radius(F)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p4}, Ldev/oos/nativepanels/NotificationOverlayCorners;->radius(F)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p5}, Ldev/oos/nativepanels/NotificationOverlayCorners;->radius(F)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_2

    .line 23
    :cond_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->find(Landroid/view/View;)Ldev/oos/nativepanels/NotificationOverlayCorners$State;

    move-result-object v0

    .line 25
    :try_start_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->resolve(Landroid/view/View;)Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;

    move-result-object v1

    .line 26
    invoke-static {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetfallback(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    if-eqz v2, :cond_4

    if-eqz v0, :cond_1

    iget-object v2, v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    if-eqz v2, :cond_1

    iget-object v2, v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    iget-object v2, v2, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->fallback:Ljava/lang/ref/WeakReference;

    .line 27
    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetfallback(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    if-ne v2, v3, :cond_1

    goto :goto_2

    :cond_1
    if-nez v0, :cond_2

    .line 29
    new-instance v2, Ldev/oos/nativepanels/NotificationOverlayCorners$State;

    invoke-direct {v2, p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$State;-><init>(Ldev/oos/nativepanels/NotificationOverlayCorners;Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 30
    :try_start_1
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v0, v2

    goto :goto_0

    :catch_0
    move-object v0, v2

    goto :goto_1

    .line 32
    :cond_2
    :goto_0
    :try_start_2
    iget-object p1, v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    if-eqz p1, :cond_3

    iget-object p1, v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    invoke-virtual {p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->restore()Z

    .line 33
    :cond_3
    new-instance p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    invoke-direct {p1, p0, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;-><init>(Ldev/oos/nativepanels/NotificationOverlayCorners;Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)V

    iput-object p1, v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    .line 34
    iget-object p1, v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    iget-object p1, p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->gradient:Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;

    invoke-virtual {p1, p2, p3, p4, p5}, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->nativeSource(FFFF)V
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    return-void

    :catch_1
    :goto_1
    if-eqz v0, :cond_4

    .line 37
    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->restore()V

    .line 38
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_4
    :goto_2
    return-void
.end method

.method restore(Landroid/view/View;)V
    .locals 2

    .line 73
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners;->states:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 74
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;

    .line 75
    iget-object v1, v0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_1

    if-ne v1, p1, :cond_0

    .line 77
    :cond_1
    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->restore()V

    .line 78
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_2
    return-void
.end method
