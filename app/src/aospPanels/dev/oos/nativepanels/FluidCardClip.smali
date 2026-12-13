.class final Ldev/oos/nativepanels/FluidCardClip;
.super Ljava/lang/Object;
.source "FluidCardClip.java"


# instance fields
.field private final bounds:Landroid/graphics/Rect;

.field private final clipped:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private final mask:Landroid/graphics/Path;

.field private final outline:Landroid/graphics/Outline;

.field private rowType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$vNIUncu8yUEAysM2vPPUX3XuvHM(Ldev/oos/nativepanels/FluidCardClip;Ljava/util/function/Predicate;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p10}, Ldev/oos/nativepanels/FluidCardClip;->lambda$install$0(Ljava/util/function/Predicate;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>()V
    .locals 1

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/FluidCardClip;->mask:Landroid/graphics/Path;

    .line 20
    new-instance v0, Landroid/graphics/Outline;

    invoke-direct {v0}, Landroid/graphics/Outline;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/FluidCardClip;->outline:Landroid/graphics/Outline;

    .line 21
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/FluidCardClip;->bounds:Landroid/graphics/Rect;

    .line 22
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/FluidCardClip;->clipped:Ljava/util/Set;

    return-void
.end method

.method private synthetic lambda$install$0(Ljava/util/function/Predicate;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 37
    invoke-interface {p10}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 38
    invoke-interface {p1, v0}, Ljava/util/function/Predicate;->test(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p2, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    invoke-virtual {p3, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    const/4 p1, 0x0

    new-array p2, p1, [Ljava/lang/Object;

    .line 39
    invoke-virtual {p4, v0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    const/4 p3, 0x0

    cmpl-float p2, p2, p3

    if-eqz p2, :cond_0

    goto/16 :goto_1

    .line 40
    :cond_0
    new-array p2, p1, [Ljava/lang/Object;

    invoke-virtual {p5, v0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_3

    .line 41
    new-array p3, p1, [Ljava/lang/Object;

    invoke-virtual {p6, p2, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    instance-of p3, p2, Landroid/view/View;

    if-eqz p3, :cond_3

    check-cast p2, Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p3

    if-ne p3, v0, :cond_3

    .line 42
    invoke-virtual {p2}, Landroid/view/View;->isShown()Z

    move-result p3

    if-eqz p3, :cond_3

    invoke-virtual {p2}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object p3

    invoke-virtual {p3}, Landroid/graphics/Matrix;->isIdentity()Z

    move-result p3

    if-eqz p3, :cond_3

    new-array p3, p1, [Ljava/lang/Object;

    .line 43
    invoke-virtual {p8, v0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    new-array p4, p1, [Ljava/lang/Object;

    invoke-virtual {p7, p3, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_1

    goto :goto_0

    .line 44
    :cond_1
    new-array p3, p1, [Ljava/lang/Object;

    invoke-virtual {p9, v0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p0, p2, p3}, Ldev/oos/nativepanels/FluidCardClip;->pathFor(Landroid/view/View;I)Landroid/graphics/Path;

    move-result-object p2

    if-nez p2, :cond_2

    .line 45
    invoke-interface {p10}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 46
    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/FluidCardClip;->clipped:Ljava/util/Set;

    invoke-interface {p0, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 47
    invoke-interface {p10, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/graphics/Canvas;

    .line 48
    invoke-virtual {p0}, Landroid/graphics/Canvas;->save()I

    move-result p1

    .line 50
    :try_start_0
    invoke-virtual {p0, p2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 51
    invoke-interface {p10}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    invoke-virtual {p0, p1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-object p2

    :catchall_0
    move-exception p2

    invoke-virtual {p0, p1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    throw p2

    .line 43
    :cond_3
    :goto_0
    invoke-interface {p10}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 39
    :cond_4
    :goto_1
    invoke-interface {p10}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method clear()V
    .locals 2

    .line 80
    iget-object v0, p0, Ldev/oos/nativepanels/FluidCardClip;->clipped:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    goto :goto_0

    .line 81
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/FluidCardClip;->clipped:Ljava/util/Set;

    invoke-interface {p0}, Ljava/util/Set;->clear()V

    return-void
.end method

.method install(Ldev/oos/nativepanels/PanelRuntime;Ljava/util/function/Predicate;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ljava/util/function/Predicate<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v0, p1

    .line 25
    const-string v1, "com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x1

    .line 26
    new-array v2, v2, [Ljava/lang/Class;

    const-class v3, Landroid/graphics/Canvas;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const-string v3, "dispatchDraw"

    invoke-virtual {v1, v3, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 27
    const-string v3, "getEntry"

    new-array v5, v4, [Ljava/lang/Class;

    invoke-static {v1, v3, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    .line 28
    invoke-virtual {v12}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v3

    const-string v5, "getCustomView"

    new-array v6, v4, [Ljava/lang/Class;

    invoke-static {v3, v5, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v13

    .line 29
    const-string v3, "getActualHeight"

    new-array v5, v4, [Ljava/lang/Class;

    invoke-static {v1, v3, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v16

    .line 30
    const-string v3, "getTranslation"

    new-array v5, v4, [Ljava/lang/Class;

    invoke-static {v1, v3, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v11

    .line 31
    const-string v3, "getGuideTipsController"

    new-array v5, v4, [Ljava/lang/Class;

    invoke-static {v1, v3, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v15

    .line 32
    invoke-virtual {v15}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v3

    const-string v5, "isTipsViewVisible"

    new-array v4, v4, [Ljava/lang/Class;

    invoke-static {v3, v5, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v14

    .line 33
    const-string v3, "isLaunchAnimationRunning"

    invoke-static {v1, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    .line 34
    const-string v3, "_isExpandAnimationRunning"

    invoke-static {v1, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v10

    .line 35
    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:fluid-card-clip"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 36
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v6, Ldev/oos/nativepanels/FluidCardClip$$ExternalSyntheticLambda0;

    move-object/from16 v7, p0

    move-object/from16 v8, p2

    invoke-direct/range {v6 .. v16}, Ldev/oos/nativepanels/FluidCardClip$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/FluidCardClip;Ljava/util/function/Predicate;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    invoke-interface {v0, v6}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 54
    iput-object v1, v7, Ldev/oos/nativepanels/FluidCardClip;->rowType:Ljava/lang/Class;

    return-void
.end method

.method invalidateIfRow(Landroid/view/View;)V
    .locals 0

    .line 76
    iget-object p0, p0, Ldev/oos/nativepanels/FluidCardClip;->rowType:Ljava/lang/Class;

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method pathFor(Landroid/view/View;I)Landroid/graphics/Path;
    .locals 12

    .line 58
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result v2

    .line 59
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result v3

    invoke-static {v3, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    if-le v2, v0, :cond_2

    if-gt p2, v1, :cond_0

    goto/16 :goto_0

    .line 61
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v4, 0x41e00000    # 28.0f

    mul-float/2addr v3, v4

    .line 62
    invoke-virtual {p1}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 63
    iget-object v4, p0, Ldev/oos/nativepanels/FluidCardClip;->outline:Landroid/graphics/Outline;

    invoke-virtual {v4}, Landroid/graphics/Outline;->setEmpty()V

    .line 64
    invoke-virtual {p1}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    move-result-object v4

    iget-object v5, p0, Ldev/oos/nativepanels/FluidCardClip;->outline:Landroid/graphics/Outline;

    invoke-virtual {v4, p1, v5}, Landroid/view/ViewOutlineProvider;->getOutline(Landroid/view/View;Landroid/graphics/Outline;)V

    .line 65
    iget-object v4, p0, Ldev/oos/nativepanels/FluidCardClip;->outline:Landroid/graphics/Outline;

    iget-object v5, p0, Ldev/oos/nativepanels/FluidCardClip;->bounds:Landroid/graphics/Rect;

    invoke-virtual {v4, v5}, Landroid/graphics/Outline;->getRect(Landroid/graphics/Rect;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, p0, Ldev/oos/nativepanels/FluidCardClip;->bounds:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->left:I

    if-nez v4, :cond_1

    iget-object v4, p0, Ldev/oos/nativepanels/FluidCardClip;->bounds:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->top:I

    if-nez v4, :cond_1

    iget-object v4, p0, Ldev/oos/nativepanels/FluidCardClip;->bounds:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->right:I

    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v5

    if-ne v4, v5, :cond_1

    iget-object v4, p0, Ldev/oos/nativepanels/FluidCardClip;->bounds:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    if-ne v4, p1, :cond_1

    .line 67
    iget-object p1, p0, Ldev/oos/nativepanels/FluidCardClip;->outline:Landroid/graphics/Outline;

    invoke-virtual {p1}, Landroid/graphics/Outline;->getRadius()F

    move-result p1

    invoke-static {v3, p1}, Ljava/lang/Math;->max(FF)F

    move-result v3

    :cond_1
    sub-int p1, v2, v0

    sub-int v4, p2, v1

    .line 69
    invoke-static {p1, v4}, Ljava/lang/Math;->min(II)I

    move-result p1

    int-to-float p1, p1

    const/high16 v4, 0x40000000    # 2.0f

    div-float/2addr p1, v4

    invoke-static {v3, p1}, Ljava/lang/Math;->min(FF)F

    move-result v9

    .line 70
    iget-object p1, p0, Ldev/oos/nativepanels/FluidCardClip;->mask:Landroid/graphics/Path;

    invoke-virtual {p1}, Landroid/graphics/Path;->rewind()V

    .line 71
    iget-object v4, p0, Ldev/oos/nativepanels/FluidCardClip;->mask:Landroid/graphics/Path;

    int-to-float v5, v0

    int-to-float v6, v1

    int-to-float v7, v2

    int-to-float v8, p2

    sget-object v11, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    move v10, v9

    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Path;->addRoundRect(FFFFFFLandroid/graphics/Path$Direction;)V

    .line 72
    iget-object p0, p0, Ldev/oos/nativepanels/FluidCardClip;->mask:Landroid/graphics/Path;

    return-object p0

    :cond_2
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method
