.class final Ldev/oos/nativepanels/CombinedBrightness;
.super Ljava/lang/Object;
.source "CombinedBrightness.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/CombinedBrightness$Allocator;,
        Ldev/oos/nativepanels/CombinedBrightness$DragType;,
        Ldev/oos/nativepanels/CombinedBrightness$Curve;
    }
.end annotation


# static fields
.field private static final MAX:I = 0xffff

.field private static final VM:Ljava/lang/String; = "com.android.systemui.brightness.ui.viewmodel."


# instance fields
.field private final currentSlider:Ljava/util/function/Supplier;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Supplier<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private volatile curve:Ldev/oos/nativepanels/CombinedBrightness$Curve;

.field private volatile feature:Ljava/lang/String;

.field private volatile installation:Ljava/lang/String;

.field private volatile lastDisplayNative:I

.field private volatile lastDisplayUi:I

.field private volatile lastDragNative:I

.field private volatile lastDragUi:I

.field private types:[Ldev/oos/nativepanels/CombinedBrightness$DragType;


# direct methods
.method public static synthetic $r8$lambda$J2Ix26HG91naUjqPGvxu5B6E09Y(Ldev/oos/nativepanels/CombinedBrightness;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedBrightness;->lambda$install$1(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$_LothTZjExhxQx495Lzqbp7S0S8(Ldev/oos/nativepanels/CombinedBrightness;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedBrightness;->lambda$install$2(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ljava/util/function/Supplier;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Supplier<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 50
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    const-string v0, "not started"

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->installation:Ljava/lang/String;

    const-string v0, "unknown"

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->feature:Ljava/lang/String;

    const/4 v0, -0x1

    .line 17
    iput v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDisplayNative:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDisplayUi:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDragUi:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDragNative:I

    .line 50
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->currentSlider:Ljava/util/function/Supplier;

    return-void
.end method

.method private activate(Ldev/oos/nativepanels/CombinedBrightness$Curve;[Ldev/oos/nativepanels/CombinedBrightness$DragType;)V
    .locals 0

    .line 64
    iput-object p2, p0, Ldev/oos/nativepanels/CombinedBrightness;->types:[Ldev/oos/nativepanels/CombinedBrightness$DragType;

    .line 65
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->curve:Ldev/oos/nativepanels/CombinedBrightness$Curve;

    .line 66
    const-string p1, "ready"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->installation:Ljava/lang/String;

    return-void
.end method

.method static allocator(Lio/github/libxposed/api/XposedInterface;)Ldev/oos/nativepanels/CombinedBrightness$Allocator;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 53
    const-class v0, Ljava/lang/Object;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    invoke-interface {p0, v0}, Lio/github/libxposed/api/XposedInterface;->getInvoker(Ljava/lang/reflect/Constructor;)Lio/github/libxposed/api/XposedInterface$CtorInvoker;

    move-result-object p0

    sget-object v0, Lio/github/libxposed/api/XposedInterface$Invoker$Type;->ORIGIN:Lio/github/libxposed/api/XposedInterface$Invoker$Type$Origin;

    .line 54
    invoke-interface {p0, v0}, Lio/github/libxposed/api/XposedInterface$CtorInvoker;->setType(Lio/github/libxposed/api/XposedInterface$Invoker$Type;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object p0

    check-cast p0, Lio/github/libxposed/api/XposedInterface$CtorInvoker;

    .line 55
    new-instance v0, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda2;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda2;-><init>(Lio/github/libxposed/api/XposedInterface$CtorInvoker;)V

    return-object v0
.end method

.method private static compatible(Ljava/lang/Object;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)Z
    .locals 1

    const/4 v0, 0x0

    .line 132
    :try_start_0
    invoke-virtual {p1, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p2, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const p1, 0xffff

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :catch_0
    :cond_0
    return v0
.end method

.method private static deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 127
    :try_start_0
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, p1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method static synthetic lambda$allocator$0(Lio/github/libxposed/api/XposedInterface$CtorInvoker;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 55
    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {p0, p1, v0}, Lio/github/libxposed/api/XposedInterface$CtorInvoker;->newInstanceSpecial(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$1(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 100
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 101
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p3

    .line 102
    invoke-direct {p0, p3}, Ldev/oos/nativepanels/CombinedBrightness;->owns(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p3, p1, p2}, Ldev/oos/nativepanels/CombinedBrightness;->compatible(Ljava/lang/Object;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, p3, v0}, Ldev/oos/nativepanels/CombinedBrightness;->display(Ljava/lang/Object;I)I

    move-result v0

    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 106
    invoke-interface {p3, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    .line 107
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    .line 108
    invoke-direct {p0, v1}, Ldev/oos/nativepanels/CombinedBrightness;->owns(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v1, p1, p2}, Ldev/oos/nativepanels/CombinedBrightness;->compatible(Ljava/lang/Object;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, v1, v0}, Ldev/oos/nativepanels/CombinedBrightness;->drag(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    :cond_0
    move-object p0, v0

    :goto_0
    if-ne p0, v0, :cond_1

    .line 111
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p1, 0x1

    invoke-interface {p3, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    filled-new-array {p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p3, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private owns(Ljava/lang/Object;)Z
    .locals 0

    if-eqz p1, :cond_0

    .line 136
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness;->currentSlider:Ljava/util/function/Supplier;

    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method configure(Ldev/oos/nativepanels/CombinedBrightness$Curve;Ldev/oos/nativepanels/CombinedBrightness$Allocator;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/CombinedBrightness$Curve;",
            "Ldev/oos/nativepanels/CombinedBrightness$Allocator;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const/4 v0, 0x2

    .line 60
    new-array v0, v0, [Ldev/oos/nativepanels/CombinedBrightness$DragType;

    const/4 v1, 0x0

    invoke-static {p3, p2}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->read(Ljava/lang/Class;Ldev/oos/nativepanels/CombinedBrightness$Allocator;)Ldev/oos/nativepanels/CombinedBrightness$DragType;

    move-result-object p3

    aput-object p3, v0, v1

    const/4 p3, 0x1

    invoke-static {p4, p2}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->read(Ljava/lang/Class;Ldev/oos/nativepanels/CombinedBrightness$Allocator;)Ldev/oos/nativepanels/CombinedBrightness$DragType;

    move-result-object p2

    aput-object p2, v0, p3

    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/CombinedBrightness;->activate(Ldev/oos/nativepanels/CombinedBrightness$Curve;[Ldev/oos/nativepanels/CombinedBrightness$DragType;)V

    return-void
.end method

.method display(Ljava/lang/Object;I)I
    .locals 1

    .line 150
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->curve:Ldev/oos/nativepanels/CombinedBrightness$Curve;

    if-eqz v0, :cond_2

    .line 151
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedBrightness;->owns(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    if-ltz p2, :cond_2

    const p1, 0xffff

    if-le p2, p1, :cond_0

    goto :goto_0

    .line 153
    :cond_0
    :try_start_0
    invoke-interface {v0, p2}, Ldev/oos/nativepanels/CombinedBrightness$Curve;->linear(I)F

    move-result p1

    .line 154
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    cmpg-float v0, p1, v0

    if-ltz v0, :cond_2

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v0, p1, v0

    if-lez v0, :cond_1

    goto :goto_0

    :cond_1
    const v0, 0x477fff00    # 65535.0f

    mul-float/2addr p1, v0

    .line 155
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    .line 156
    iput p2, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDisplayNative:I

    .line 157
    iput p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDisplayUi:I
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    :cond_2
    :goto_0
    return p2
.end method

.method drag(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 163
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->curve:Ldev/oos/nativepanels/CombinedBrightness$Curve;

    if-eqz v0, :cond_5

    .line 164
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedBrightness;->owns(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    if-nez p2, :cond_0

    goto :goto_1

    .line 165
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->types:[Ldev/oos/nativepanels/CombinedBrightness$DragType;

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_5

    aget-object v3, p1, v2

    .line 166
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type()Ljava/lang/Class;

    move-result-object v5

    if-eq v4, v5, :cond_1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 168
    :cond_1
    :try_start_0
    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness()Ljava/lang/reflect/Field;

    move-result-object p1

    invoke-virtual {p1, p2}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_5

    const v1, 0xffff

    if-le p1, v1, :cond_2

    goto :goto_1

    :cond_2
    int-to-float v2, p1

    const v4, 0x477fff00    # 65535.0f

    div-float/2addr v2, v4

    .line 170
    invoke-interface {v0, v2}, Ldev/oos/nativepanels/CombinedBrightness$Curve;->gamma(F)I

    move-result v0

    if-ltz v0, :cond_5

    if-le v0, v1, :cond_3

    goto :goto_1

    .line 172
    :cond_3
    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->allocator()Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    move-result-object v1

    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type()Ljava/lang/Class;

    move-result-object v2

    invoke-interface {v1, v2}, Ldev/oos/nativepanels/CombinedBrightness$Allocator;->create(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 173
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type()Ljava/lang/Class;

    move-result-object v4

    if-ne v2, v4, :cond_5

    if-ne v1, p2, :cond_4

    goto :goto_1

    .line 174
    :cond_4
    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness()Ljava/lang/reflect/Field;

    move-result-object v2

    invoke-virtual {v2, v1, v0}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V

    .line 175
    iput p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDragUi:I

    .line 176
    iput v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDragNative:I
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    :cond_5
    :goto_1
    return-object p2
.end method

.method failed(Ljava/lang/Throwable;)V
    .locals 2

    const/4 v0, 0x0

    .line 139
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness;->curve:Ldev/oos/nativepanels/CombinedBrightness$Curve;

    .line 140
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->installation:Ljava/lang/String;

    return-void
.end method

.method install(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 70
    const-string v0, "com.oplus.content.OplusFeatureConfigManager"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    .line 71
    new-array v2, v1, [Ljava/lang/Class;

    const-string v3, "getInstance"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v3, 0x0

    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 72
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v4, 0x1

    new-array v5, v4, [Ljava/lang/Class;

    const-class v6, Ljava/lang/String;

    aput-object v6, v5, v1

    const-string v6, "hasFeature"

    invoke-virtual {v0, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const-string v5, "oplus.software.display.multibits_dimming_support"

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    .line 73
    invoke-virtual {v0, v2, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 72
    invoke-virtual {v3, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    .line 74
    invoke-static {v0}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedBrightness;->feature:Ljava/lang/String;

    if-nez v0, :cond_0

    .line 75
    const-string p1, "feature disabled"

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness;->installation:Ljava/lang/String;

    return-void

    .line 77
    :cond_0
    const-string v0, "com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 78
    const-string v2, "getCurrentBrightness-EFqf-m4"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v3, 0x2

    .line 79
    new-array v5, v3, [Ljava/lang/Class;

    const-string v6, "com.android.systemui.brightness.ui.viewmodel.Drag"

    invoke-virtual {p1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    aput-object v6, v5, v1

    const-string v6, "kotlin.coroutines.Continuation"

    .line 80
    invoke-virtual {p1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    aput-object v6, v5, v4

    .line 79
    const-string v6, "onDrag"

    invoke-virtual {v0, v6, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 81
    const-string v6, "minBrightness"

    invoke-static {v0, v6}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    const-string v7, "maxBrightness"

    invoke-static {v0, v7}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    .line 82
    const-string v7, "com.android.systemui.brightness.ui.viewmodel.Drag$Dragging"

    invoke-virtual {p1, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const-string v8, "com.android.systemui.brightness.ui.viewmodel.Drag$Stopped"

    invoke-virtual {p1, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    .line 83
    iget-object v9, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-static {v9}, Ldev/oos/nativepanels/CombinedBrightness;->allocator(Lio/github/libxposed/api/XposedInterface;)Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    move-result-object v9

    .line 84
    new-array v10, v3, [Ldev/oos/nativepanels/CombinedBrightness$DragType;

    invoke-static {v7, v9}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->read(Ljava/lang/Class;Ldev/oos/nativepanels/CombinedBrightness$Allocator;)Ldev/oos/nativepanels/CombinedBrightness$DragType;

    move-result-object v7

    aput-object v7, v10, v1

    invoke-static {v8, v9}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->read(Ljava/lang/Class;Ldev/oos/nativepanels/CombinedBrightness$Allocator;)Ldev/oos/nativepanels/CombinedBrightness$DragType;

    move-result-object v7

    aput-object v7, v10, v4

    .line 85
    const-string v7, "com.android.settingslib.display.BrightnessUtils"

    invoke-virtual {p1, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const/4 v8, 0x3

    .line 86
    new-array v9, v8, [Ljava/lang/Class;

    sget-object v11, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v11, v9, v1

    sget-object v11, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v11, v9, v4

    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v11, v9, v3

    const-string v11, "convertGammaToLinearFloat"

    invoke-virtual {v7, v11, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 87
    new-array v8, v8, [Ljava/lang/Class;

    sget-object v11, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v11, v8, v1

    sget-object v11, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v11, v8, v4

    sget-object v11, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v11, v8, v3

    const-string v11, "convertLinearToGammaFloat"

    invoke-virtual {v7, v11, v8}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 88
    const-string v8, "com.android.systemui.brightness.ui.compose.BrightnessSliderKt"

    invoke-virtual {p1, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    .line 89
    new-instance v11, Ldev/oos/nativepanels/CombinedBrightness$1;

    invoke-direct {v11, p0, v9, v7}, Ldev/oos/nativepanels/CombinedBrightness$1;-><init>(Ldev/oos/nativepanels/CombinedBrightness;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    .line 98
    iget-object v7, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    const-string v9, "native-panels:brightness-progress"

    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    sget-object v9, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 99
    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    new-instance v9, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda0;

    invoke-direct {v9, p0, v6, v0}, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedBrightness;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V

    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 104
    iget-object v7, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v5}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    const-string v9, "native-panels:brightness-input"

    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    sget-object v9, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 105
    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    new-instance v9, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda1;

    invoke-direct {v9, p0, v6, v0}, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/CombinedBrightness;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V

    invoke-interface {v7, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 113
    invoke-direct {p0, v11, v10}, Ldev/oos/nativepanels/CombinedBrightness;->activate(Ldev/oos/nativepanels/CombinedBrightness$Curve;[Ldev/oos/nativepanels/CombinedBrightness$DragType;)V

    .line 114
    invoke-static {p1, v2}, Ldev/oos/nativepanels/CombinedBrightness;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    .line 115
    invoke-static {p1, v5}, Ldev/oos/nativepanels/CombinedBrightness;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    .line 116
    invoke-virtual {v8}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object p0

    array-length v0, p0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_2

    aget-object v5, p0, v2

    .line 117
    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "BrightnessSliderContainer"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-static {p1, v5}, Ldev/oos/nativepanels/CombinedBrightness;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 119
    :cond_2
    new-array p0, v3, [Ljava/lang/String;

    const-string v0, "$BrightnessSliderContainer$4$5$1$1"

    aput-object v0, p0, v1

    const-string v0, "$BrightnessSliderContainer$4$6$1$1"

    aput-object v0, p0, v4

    move v0, v1

    :goto_1
    if-ge v0, v3, :cond_3

    aget-object v2, p0, v0

    .line 121
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v5, "invokeSuspend"

    new-array v6, v4, [Ljava/lang/Class;

    const-class v7, Ljava/lang/Object;

    aput-object v7, v6, v1

    invoke-virtual {v2, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-static {p1, v2}, Ldev/oos/nativepanels/CombinedBrightness;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method report()Ljava/lang/String;
    .locals 3

    .line 144
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "QS brightness: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedBrightness;->installation:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " multibits="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedBrightness;->feature:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " owner="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedBrightness;->currentSlider:Ljava/util/function/Supplier;

    invoke-interface {v1}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " read(native/ui)="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDisplayNative:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDisplayUi:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " drag(ui/native)="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDragUi:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget p0, p0, Ldev/oos/nativepanels/CombinedBrightness;->lastDragNative:I

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
