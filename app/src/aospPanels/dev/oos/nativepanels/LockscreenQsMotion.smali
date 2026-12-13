.class final Ldev/oos/nativepanels/LockscreenQsMotion;
.super Ljava/lang/Object;
.source "LockscreenQsMotion.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;,
        Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;
    }
.end annotation


# static fields
.field static final CLOCK_DP:I = 0x30

.field static final GRID_DP:I = 0xac

.field static final HEADER_DP:I = 0x48


# instance fields
.field private final any:Ljava/lang/reflect/Method;

.field private final base:Ljava/lang/Object;

.field private final forceQs:Ljava/lang/reflect/Method;

.field private final layout:Ldev/oos/nativepanels/ShadeLayout;

.field private final matchesSliderLayer:Ljava/lang/Object;

.field private final overscroll:Ljava/lang/reflect/Method;

.field private final panel:Ljava/lang/reflect/Method;

.field private final sliderLayer:Ljava/lang/Object;

.field private final split:Ljava/lang/reflect/Method;

.field private final stackOverscroll:Ljava/lang/reflect/Method;

.field private final then:Ljava/lang/reflect/Method;


# direct methods
.method public static synthetic $r8$lambda$2R-8GbNJ6PI1LNFhRjnwahIijJA(Ldev/oos/nativepanels/LockscreenQsMotion;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/LockscreenQsMotion;->lambda$new$2(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$3vn51zGo7nWs6Mi6CPVR_6mH8mo(Ldev/oos/nativepanels/LockscreenQsMotion;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/LockscreenQsMotion;->lambda$new$0(Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$vCcCQ6q6ACvtZfLnT3WpjUv7aTM(Ldev/oos/nativepanels/LockscreenQsMotion;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/LockscreenQsMotion;->lambda$new$1(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ldev/oos/nativepanels/ShadeLayout;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p2, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->layout:Ldev/oos/nativepanels/ShadeLayout;

    const/4 v0, 0x0

    .line 20
    new-array v1, v0, [Ljava/lang/Class;

    const-string v2, "getForceQs"

    invoke-static {p3, v2, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->forceQs:Ljava/lang/reflect/Method;

    .line 21
    const-string v1, "isInSplitShade"

    new-array v2, v0, [Ljava/lang/Class;

    invoke-static {p3, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->split:Ljava/lang/reflect/Method;

    .line 22
    const-string v1, "getOverScrollAmount"

    new-array v2, v0, [Ljava/lang/Class;

    invoke-static {p3, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->overscroll:Ljava/lang/reflect/Method;

    .line 23
    const-string v1, "isStackScrollerOverscrolling"

    new-array v2, v0, [Ljava/lang/Class;

    invoke-static {p3, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->stackOverscroll:Ljava/lang/reflect/Method;

    .line 24
    const-string v1, "getPanelExpansionFraction"

    new-array v2, v0, [Ljava/lang/Class;

    invoke-static {p3, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->panel:Ljava/lang/reflect/Method;

    .line 25
    const-string v1, "androidx.compose.ui.Modifier"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 26
    const-string v2, "kotlin.jvm.functions.Function1"

    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 27
    const-string v3, "Companion"

    invoke-virtual {v1, v3}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->base:Ljava/lang/Object;

    const/4 v5, 0x1

    .line 28
    new-array v6, v5, [Ljava/lang/Class;

    aput-object v1, v6, v0

    const-string v7, "then"

    invoke-virtual {v1, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->then:Ljava/lang/reflect/Method;

    .line 29
    new-array v6, v5, [Ljava/lang/Class;

    aput-object v2, v6, v0

    const-string v7, "any"

    invoke-virtual {v1, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->any:Ljava/lang/reflect/Method;

    .line 30
    const-string v6, "androidx.compose.ui.graphics.GraphicsLayerModifierKt"

    invoke-virtual {p1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v7, 0x2

    new-array v7, v7, [Ljava/lang/Class;

    aput-object v1, v7, v0

    aput-object v2, v7, v5

    const-string v1, "graphicsLayer"

    invoke-static {v6, v1, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 32
    const-string v6, "androidx.compose.ui.graphics.GraphicsLayerScope"

    invoke-virtual {p1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    new-array v5, v5, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v7, v5, v0

    const-string v7, "setAlpha"

    invoke-virtual {v6, v7, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 33
    const-string v6, "kotlin.Unit"

    invoke-virtual {p1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const-string v7, "INSTANCE"

    invoke-virtual {v6, v7}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    invoke-virtual {v6, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 34
    new-instance v7, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda1;

    invoke-direct {v7, p0, v5, p2, v6}, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/LockscreenQsMotion;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Object;)V

    invoke-static {v2, v7}, Ldev/oos/nativepanels/LockscreenQsMotion;->function(Ljava/lang/Class;Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;)Ljava/lang/Object;

    move-result-object v5

    filled-new-array {v3, v5}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->sliderLayer:Ljava/lang/Object;

    .line 40
    new-instance v1, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/LockscreenQsMotion;)V

    invoke-static {v2, v1}, Ldev/oos/nativepanels/LockscreenQsMotion;->function(Ljava/lang/Class;Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->matchesSliderLayer:Ljava/lang/Object;

    .line 42
    const-string v1, "getQsScrollTranslationY"

    new-array v2, v0, [Ljava/lang/Class;

    invoke-static {p3, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 43
    const-string v2, "getViewTranslationY"

    new-array v0, v0, [Ljava/lang/Class;

    invoke-static {p3, v2, v0}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p3

    .line 44
    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p1, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    const-string v0, "native-panels:locked-qs-content-travel"

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    sget-object v0, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 45
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;

    invoke-direct {v0, p0, p2, p3}, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/LockscreenQsMotion;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;)V

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method static chromeAlpha(F)F
    .locals 3

    .line 107
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    if-nez v0, :cond_0

    return v1

    :cond_0
    const v0, 0x3f147ae1    # 0.58f

    cmpg-float v2, p0, v0

    if-gtz v2, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    sub-float v0, p0, v0

    const v2, 0x3ed70a3e    # 0.42000002f

    div-float/2addr v0, v2

    div-float/2addr v0, p0

    .line 111
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result p0

    return p0
.end method

.method static dragHook(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;)Lio/github/libxposed/api/XposedInterface$Hooker;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;",
            ")",
            "Lio/github/libxposed/api/XposedInterface$Hooker;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    .line 73
    const-string v2, "f$0"

    move-object/from16 v5, p1

    invoke-static {v5, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    .line 74
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v2

    if-ne v2, v1, :cond_0

    .line 75
    const-string v2, "isTracking"

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Class;

    invoke-static {v1, v2, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 76
    const-string v2, "mAnimating"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    const/4 v2, 0x1

    .line 77
    new-array v4, v2, [Ljava/lang/Class;

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v9, v4, v3

    const-string v9, "setExpansionHeight"

    invoke-static {v1, v9, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v14

    .line 78
    const-string v4, "getExpansionHeight"

    new-array v9, v3, [Ljava/lang/Class;

    invoke-static {v1, v4, v9}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v16

    .line 79
    const-string v1, "getMblock"

    new-array v4, v3, [Ljava/lang/Class;

    invoke-static {v0, v1, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 80
    new-array v1, v2, [Ljava/lang/Class;

    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v1, v3

    const-string v9, "setMblock"

    invoke-static {v0, v9, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v13

    .line 81
    const-string v1, "getKeyguardHAnimation"

    new-array v9, v3, [Ljava/lang/Class;

    invoke-static {v0, v1, v9}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 82
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "isRunning"

    new-array v9, v3, [Ljava/lang/Class;

    invoke-static {v0, v1, v9}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v11

    .line 83
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "cancel"

    new-array v9, v3, [Ljava/lang/Class;

    invoke-static {v0, v1, v9}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    .line 84
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Class;

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v2, v1, v3

    const-string v2, "setStartValue"

    invoke-static {v0, v2, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v15

    .line 85
    new-instance v3, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda4;

    move-object/from16 v9, p3

    invoke-direct/range {v3 .. v16}, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda4;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    return-object v3

    .line 74
    :cond_0
    new-instance v0, Ljava/lang/NoSuchFieldException;

    const-string v1, "Unexpected QS drag callback owner"

    invoke-direct {v0, v1}, Ljava/lang/NoSuchFieldException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static function(Ljava/lang/Class;Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 122
    invoke-virtual {p0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Class;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    new-instance p0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda0;

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;)V

    invoke-static {v0, v1, p0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$dragHook$3(Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 86
    invoke-interface/range {p13 .. p13}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    .line 87
    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 88
    invoke-virtual {p1, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-interface/range {p13 .. p13}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 89
    :cond_0
    invoke-virtual {p2, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    move-object/from16 p1, p13

    .line 90
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    if-eqz p0, :cond_3

    .line 91
    invoke-static {p2}, Ljava/lang/Float;->isFinite(F)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p3, p0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_3

    new-array p3, v1, [Ljava/lang/Object;

    .line 92
    invoke-virtual {p4, p0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_3

    invoke-interface {p5, p0}, Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;->active(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_1

    goto :goto_0

    .line 97
    :cond_1
    new-array p1, v1, [Ljava/lang/Object;

    invoke-virtual {p6, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 98
    new-array p3, v1, [Ljava/lang/Object;

    invoke-virtual {p7, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_2

    new-array p3, v1, [Ljava/lang/Object;

    invoke-virtual {p8, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    const/4 p3, 0x0

    .line 99
    filled-new-array {p3}, [Ljava/lang/Object;

    move-result-object p4

    invoke-virtual {p9, v0, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p10, p0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    new-array p2, v1, [Ljava/lang/Object;

    invoke-virtual {p12, p0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p11, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-object p3

    .line 92
    :cond_3
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$function$4(Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 122
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "hashCode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1
    const-string v1, "invoke"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_2
    const-string v1, "equals"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    move v4, v2

    goto :goto_0

    :sswitch_3
    const-string v1, "toString"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    move v4, v3

    :goto_0
    packed-switch v4, :pswitch_data_0

    .line 127
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 125
    :pswitch_0
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 123
    :pswitch_1
    aget-object p1, p3, v3

    invoke-interface {p0, p1}, Ldev/oos/nativepanels/LockscreenQsMotion$Invoke;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 124
    :pswitch_2
    aget-object p0, p3, v3

    if-ne p1, p0, :cond_4

    goto :goto_1

    :cond_4
    move v2, v3

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 126
    :pswitch_3
    const-string p0, "Lockscreen QS brightness"

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x69e9ad94 -> :sswitch_3
        -0x4d378041 -> :sswitch_2
        -0x468dbb88 -> :sswitch_1
        0x8cdac1b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private synthetic lambda$new$0(Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 36
    :try_start_0
    invoke-virtual {p2}, Ldev/oos/nativepanels/ShadeLayout;->selectedModel()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/LockscreenQsMotion;->progress(Ljava/lang/Object;)F

    move-result p0

    invoke-static {p0}, Ldev/oos/nativepanels/LockscreenQsMotion;->chromeAlpha(F)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p1, p4, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p3

    :catch_0
    move-exception p0

    .line 37
    invoke-virtual {p2, p0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    return-object p3
.end method

.method private synthetic lambda$new$1(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 40
    iget-object p0, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->sliderLayer:Ljava/lang/Object;

    if-ne p1, p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$new$2(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 46
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    .line 47
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p3

    .line 48
    invoke-virtual {p1}, Ldev/oos/nativepanels/ShadeLayout;->selectedModel()Ljava/lang/Object;

    move-result-object v1

    if-eq p3, v1, :cond_0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    .line 49
    :cond_0
    invoke-virtual {p0, p3}, Ldev/oos/nativepanels/LockscreenQsMotion;->progress(Ljava/lang/Object;)F

    move-result p0

    .line 50
    invoke-virtual {p1}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p1

    .line 51
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v1

    if-eqz v1, :cond_2

    if-nez p1, :cond_1

    goto :goto_0

    .line 52
    :cond_1
    iget-object p1, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x432c0000    # 172.0f

    mul-float/2addr p1, v0

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p2, p3, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    invoke-static {p0, p1, p2}, Ldev/oos/nativepanels/LockscreenQsMotion;->offset(FFF)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    .line 51
    :cond_2
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0
.end method

.method static offset(FFF)F
    .locals 1

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float/2addr p0, v0

    mul-float/2addr p0, p1

    sub-float/2addr p0, p2

    return p0
.end method


# virtual methods
.method progress(Ljava/lang/Object;)F
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const/high16 v0, 0x7fc00000    # Float.NaN

    if-eqz p1, :cond_1

    .line 59
    iget-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->forceQs:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->split:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->stackOverscroll:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    .line 60
    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->overscroll:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 61
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->panel:Ljava/lang/reflect/Method;

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    const/4 p1, 0x0

    cmpl-float p1, p0, p1

    if-ltz p1, :cond_1

    const/high16 p1, 0x3f800000    # 1.0f

    cmpg-float p1, p0, p1

    if-gtz p1, :cond_1

    return p0

    :cond_1
    :goto_0
    return v0
.end method

.method sliderModifier(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    if-nez p1, :cond_0

    .line 115
    iget-object p1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->base:Ljava/lang/Object;

    .line 117
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->any:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->matchesSliderLayer:Ljava/lang/Object;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p1

    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->then:Ljava/lang/reflect/Method;

    iget-object p0, p0, Ldev/oos/nativepanels/LockscreenQsMotion;->sliderLayer:Ljava/lang/Object;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
