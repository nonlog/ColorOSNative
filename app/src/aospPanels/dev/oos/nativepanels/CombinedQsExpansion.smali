.class final Ldev/oos/nativepanels/CombinedQsExpansion;
.super Ljava/lang/Object;
.source "CombinedQsExpansion.java"


# static fields
.field static final KEYGUARD:I = 0x1

.field static final SHADE:I = 0x0

.field static final SHADE_LOCKED:I = 0x2


# instance fields
.field private appliedCloseMs:J

.field private backdrop:Ldev/oos/nativepanels/ShadeBackdrop;

.field private bridgeError:Ljava/lang/String;

.field private closingUpdate:Z

.field private controllerRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private current:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private keyguardDrag:F

.field private motion:Ldev/oos/nativepanels/ShadePullMotion;

.field private previousCloseMs:J

.field private releaseMotion:Ldev/oos/nativepanels/LockscreenQsRelease;

.field private releaseMotionMissing:Z

.field private releasingTouch:Ljava/lang/Object;

.field private scrollingPanel:Ljava/lang/Object;


# direct methods
.method public static synthetic $r8$lambda$0_1mAv6o-G7THeDk7vxydHHuR68(Ldev/oos/nativepanels/CombinedQsExpansion;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedQsExpansion;->lambda$installLockedRelease$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$9IszUx2DafZMH6fUgtT9jKvcOMk(Ldev/oos/nativepanels/CombinedQsExpansion;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p16}, Ldev/oos/nativepanels/CombinedQsExpansion;->lambda$install$0(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Ke8xR5ASwt2Qb6CXfD82uC1XIJI(Ldev/oos/nativepanels/CombinedQsExpansion;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p12}, Ldev/oos/nativepanels/CombinedQsExpansion;->lambda$installLockedRelease$2(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$NdeKOLrBfQ-e9IYOEPc6YrO_8RA(Ldev/oos/nativepanels/CombinedQsExpansion;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedQsExpansion;->lambda$installScrollCallback$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$PBzRuR5hbdVvCzaXrgS7-lA_0NM(Ldev/oos/nativepanels/CombinedQsExpansion;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p11}, Ldev/oos/nativepanels/CombinedQsExpansion;->lambda$installLockedClipping$4(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$rjKIvjgMgFJ2Sqb9bG9RZYMon88(Ldev/oos/nativepanels/CombinedQsExpansion;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p10}, Ldev/oos/nativepanels/CombinedQsExpansion;->lambda$installScrollCallback$5(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>()V
    .locals 4

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->current:Ljava/lang/ref/WeakReference;

    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 19
    iput v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F

    const-wide/16 v2, -0x1

    .line 26
    iput-wide v2, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->previousCloseMs:J

    .line 27
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->controllerRef:Ljava/lang/ref/WeakReference;

    .line 41
    const-string v0, ""

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->bridgeError:Ljava/lang/String;

    return-void
.end method

.method private static describe(Landroid/app/Fragment;)Ljava/lang/String;
    .locals 5

    .line 323
    invoke-virtual {p0}, Landroid/app/Fragment;->getView()Landroid/view/View;

    move-result-object v0

    .line 324
    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_2

    check-cast v0, Landroid/view/ViewGroup;

    .line 325
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 326
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "root="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getWidth()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "x"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getHeight()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " attached="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 327
    invoke-virtual {v0}, Landroid/view/ViewGroup;->isAttachedToWindow()Z

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " shown="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, Landroid/view/ViewGroup;->isShown()Z

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 329
    :try_start_0
    const-string v3, "viewModel"

    invoke-static {p0, v3}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    .line 330
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " composition="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    if-nez v1, :cond_1

    const-string v1, "\u2014"

    goto :goto_1

    :cond_1
    const-string v4, "getHasComposition"

    invoke-static {v1, v4}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    :goto_1
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, " frameVisible="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "getQsVisible"

    .line 331
    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " placed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "isQsVisibleAndAnyShadeExpanded"

    .line 332
    invoke-static {p0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " qsEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "isQsEnabled"

    .line 333
    invoke-static {p0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " shade="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "getPanelExpansionFraction"

    .line 334
    invoke-static {p0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " alpha="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "getViewAlpha"

    .line 335
    invoke-static {p0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " qqsHeight="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "getQqsHeight"

    .line 336
    invoke-static {p0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 338
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 324
    :cond_2
    const-string p0, "no root view"

    return-object p0
.end method

.method private installLockedClipping(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Method;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    move-object/from16 v1, p3

    .line 219
    const-string v3, "mStackScrollerOverscrolling"

    invoke-static {v1, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    .line 220
    const-string v3, "viewModel"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 221
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/Class;

    const-string v8, "getExpansionState"

    invoke-static {v3, v8, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 222
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v3

    const-string v5, "getProgress"

    new-array v8, v4, [Ljava/lang/Class;

    invoke-static {v3, v5, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 223
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v3

    const-string v5, "getPanelExpansionFraction"

    new-array v8, v4, [Ljava/lang/Class;

    invoke-static {v3, v5, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v11

    const/4 v3, 0x5

    .line 224
    new-array v5, v3, [Ljava/lang/Class;

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v8, v5, v4

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v12, 0x1

    aput-object v8, v5, v12

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v13, 0x2

    aput-object v8, v5, v13

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v14, 0x3

    aput-object v8, v5, v14

    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v15, 0x4

    aput-object v8, v5, v15

    const-string v8, "applyClippingImmediately"

    invoke-virtual {v1, v8, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v5, 0x7

    .line 226
    new-array v5, v5, [Ljava/lang/Class;

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v8, v5, v4

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v5, v12

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v5, v13

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v5, v14

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v5, v15

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v5, v3

    const/4 v3, 0x6

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v5, v3

    const-string v3, "setFancyClipping"

    invoke-virtual {v0, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 228
    iget-object v3, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v3, "native-panels:locked-qs-clipping"

    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v3, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 229
    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v12

    new-instance v0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda0;

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v8, p7

    move-object v13, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v11}, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedQsExpansion;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    invoke-interface {v12, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 255
    iget-object v0, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v13}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method private installLockedDrag(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Method;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 202
    const-string p0, "com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl"

    invoke-virtual {p1, p0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    .line 203
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "$PanelTranslationYValue"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 204
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "$$ExternalSyntheticLambda10"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x1

    .line 205
    new-array v3, v2, [Ljava/lang/Class;

    sget-object v4, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const-string v4, "updateKeyguardQs"

    invoke-static {v0, v4, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    const/4 v4, 0x2

    .line 206
    new-array v4, v4, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v6, v4, v5

    const-string v5, "kotlin.jvm.functions.Function2"

    .line 207
    invoke-virtual {p1, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    aput-object v5, v4, v2

    .line 206
    const-string v2, "onTouchMoveForKeyguardQs"

    invoke-static {p0, v2, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    .line 208
    new-instance v4, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;

    move-object v7, p1

    move-object v8, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v9, p6

    invoke-direct/range {v4 .. v9}, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;-><init>(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V

    invoke-static {v0, v1, p2, v4}, Ldev/oos/nativepanels/LockscreenQsMotion;->dragHook(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;)Lio/github/libxposed/api/XposedInterface$Hooker;

    move-result-object p2

    .line 212
    iget-object p3, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p3, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p3

    const-string p4, "native-panels:locked-qs-touch-height"

    invoke-interface {p3, p4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p3

    sget-object p4, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 213
    invoke-interface {p3, p4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p3

    invoke-interface {p3, p2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 214
    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p1, p0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method private installLockedRelease(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Method;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v9, p1

    move-object/from16 v0, p2

    const/4 v1, 0x3

    .line 152
    new-array v2, v1, [Ljava/lang/Class;

    const-class v3, Landroid/view/MotionEvent;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x1

    aput-object v3, v2, v5

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v6, 0x2

    aput-object v3, v2, v6

    const-string v3, "handleTouch"

    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v13

    const/4 v2, 0x4

    .line 153
    new-array v2, v2, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v4

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v5

    const-class v3, Ljava/lang/Runnable;

    aput-object v3, v2, v6

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v1

    const-string v1, "flingQs"

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 154
    const-string v2, "mExpansionAnimator"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v12

    .line 155
    const-string v2, "mStackScrollerOverscrolling"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    .line 156
    const-string v2, "mTransitioningToFullShadeProgress"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    .line 157
    const-string v2, "getExpansionHeight"

    new-array v3, v4, [Ljava/lang/Class;

    invoke-static {v0, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 158
    const-string v2, "getMinExpansionHeight"

    new-array v3, v4, [Ljava/lang/Class;

    invoke-static {v0, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v11

    .line 159
    iget-object v0, v9, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v13}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:locked-qs-touch-release"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 160
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda5;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/CombinedQsExpansion;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 166
    iget-object v0, v9, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:locked-qs-close-motion"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 167
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v14

    new-instance v0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda6;

    move-object v1, p0

    move-object/from16 v8, p3

    move-object/from16 v3, p4

    move-object/from16 v2, p5

    move-object/from16 v4, p6

    move-object/from16 v7, p7

    invoke-direct/range {v0 .. v12}, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/CombinedQsExpansion;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;)V

    invoke-interface {v14, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 197
    iget-object p0, v9, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v13}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method private installScrollCallback(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Field;",
            "Ljava/lang/reflect/Method;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v7, p1

    move-object/from16 v0, p2

    .line 275
    const-string v1, "mQsScrollListener"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v1

    .line 276
    const-string v2, "f$0"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    .line 277
    const-string v3, "mPanelViewControllerLazy"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v10

    .line 278
    const-string v3, "mFullyExpanded"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v0, 0x1

    .line 279
    new-array v0, v0, [Ljava/lang/Class;

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v11, 0x0

    aput-object v4, v0, v11

    const-string v4, "onQsPanelScrollChanged"

    invoke-static {v1, v4, v0}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    .line 280
    const-string v0, "com.android.systemui.shade.NotificationPanelViewController"

    invoke-virtual {v7, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "expandToQs"

    new-array v4, v11, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v13

    .line 284
    iget-object v0, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v12}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:combined-scroll-callback"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v14

    new-instance v0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda1;

    move-object v1, p0

    move-object/from16 v8, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v9, p7

    invoke-direct/range {v0 .. v10}, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/CombinedQsExpansion;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;)V

    invoke-interface {v14, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 295
    iget-object v0, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v13}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:combined-scroll-reopen"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda2;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/CombinedQsExpansion;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 297
    iget-object p0, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v12}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 299
    iget-object p0, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v0, "com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$$ExternalSyntheticLambda0"

    invoke-virtual {v7, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "invoke"

    new-array v2, v11, [Ljava/lang/Class;

    .line 300
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 299
    invoke-virtual {p0, v0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method static isOpen(FIZZZ)Z
    .locals 1

    const/4 v0, 0x0

    if-nez p2, :cond_4

    .line 309
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result p2

    if-eqz p2, :cond_4

    const/4 p2, 0x0

    cmpg-float p0, p0, p2

    if-gtz p0, :cond_0

    goto :goto_1

    :cond_0
    const/4 p0, 0x1

    if-eqz p1, :cond_3

    if-eq p1, p0, :cond_1

    const/4 p2, 0x2

    if-ne p1, p2, :cond_2

    :cond_1
    if-eqz p3, :cond_2

    if-eqz p4, :cond_2

    goto :goto_0

    :cond_2
    return v0

    :cond_3
    :goto_0
    return p0

    :cond_4
    :goto_1
    return v0
.end method

.method private synthetic lambda$install$0(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v0, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p10

    move-object/from16 v9, p12

    move-object/from16 v10, p13

    .line 77
    iget-boolean v12, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->closingUpdate:Z

    .line 78
    iget v13, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F

    .line 79
    invoke-interface/range {p16 .. p16}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v14

    .line 80
    iget-object v15, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v15, v15, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3, v14}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v15, v11}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_0

    .line 81
    iget-object v15, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->controllerRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {v15}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v15

    if-eq v15, v14, :cond_0

    new-instance v15, Ljava/lang/ref/WeakReference;

    invoke-direct {v15, v14}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v15, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->controllerRef:Ljava/lang/ref/WeakReference;

    :cond_0
    const/4 v15, 0x0

    if-eqz v11, :cond_1

    .line 82
    invoke-virtual {v4, v14}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v16

    if-nez v16, :cond_1

    const/16 v16, 0x1

    goto :goto_0

    :cond_1
    move/from16 v16, v15

    .line 83
    :goto_0
    iput-boolean v15, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->closingUpdate:Z

    const/high16 v15, 0x7fc00000    # Float.NaN

    .line 84
    iput v15, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F

    if-eqz v0, :cond_2

    if-eqz v5, :cond_2

    if-eqz v16, :cond_2

    .line 86
    :try_start_0
    invoke-interface/range {p16 .. p16}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v15

    invoke-virtual {v0, v15}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move/from16 v16, v11

    const/4 v15, 0x0

    :try_start_1
    new-array v11, v15, [Ljava/lang/Object;

    move-object/from16 v15, p6

    invoke-virtual {v15, v0, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v15, 0x0

    new-array v11, v15, [Ljava/lang/Object;

    invoke-virtual {v5, v0, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->closingUpdate:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_1

    :catchall_1
    move-exception v0

    move/from16 v16, v11

    .line 87
    :goto_1
    iget-object v5, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v5, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_2
    move/from16 v16, v11

    :goto_2
    if-eqz v16, :cond_3

    .line 91
    :try_start_2
    invoke-virtual {v4, v14}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v0

    const/4 v5, 0x1

    if-ne v0, v5, :cond_3

    invoke-virtual {v6, v14}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-nez v0, :cond_3

    if-eqz v7, :cond_3

    const/4 v15, 0x0

    .line 93
    :try_start_3
    new-array v0, v15, [Ljava/lang/Object;

    invoke-virtual {v7, v14, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_3

    :catch_0
    move-exception v0

    .line 94
    :try_start_4
    iget-object v5, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v5, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 96
    :cond_3
    :goto_3
    invoke-interface/range {p16 .. p16}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 98
    iput-boolean v12, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->closingUpdate:Z

    .line 99
    iput v13, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F

    .line 101
    iget-object v0, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget v0, v0, Ldev/oos/nativepanels/CombinedQs;->status:I

    sget v11, Ldev/oos/nativepanels/R$string;->combined_selected:I

    if-eq v0, v11, :cond_4

    goto/16 :goto_b

    .line 103
    :cond_4
    :try_start_5
    invoke-interface/range {p16 .. p16}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    .line 104
    invoke-virtual {v3, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v11, p9

    .line 105
    invoke-virtual {v11, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_12

    iget-object v11, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v11, v11, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v11, v3}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_12

    .line 106
    check-cast v3, Landroid/app/Fragment;

    .line 107
    iget-object v11, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->current:Ljava/lang/ref/WeakReference;

    invoke-virtual {v11}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v11

    if-eq v11, v3, :cond_5

    .line 108
    const-string v11, ""

    iput-object v11, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->bridgeError:Ljava/lang/String;

    .line 109
    new-instance v11, Ljava/lang/ref/WeakReference;

    invoke-direct {v11, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v11, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->current:Ljava/lang/ref/WeakReference;

    .line 111
    :cond_5
    iget-object v11, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v11, v11, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v11, v11, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    if-eqz v8, :cond_6

    invoke-virtual {v8, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    const/4 v8, 0x1

    goto :goto_4

    :cond_6
    const/4 v8, 0x0

    :goto_4
    invoke-virtual {v11, v0, v8}, Ldev/oos/nativepanels/NotificationStackScrim;->bind(Ljava/lang/Object;Z)V

    move-object/from16 v8, p11

    .line 112
    invoke-virtual {v8, v0}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v8

    .line 113
    iget-object v11, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v11, v11, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iput v8, v11, Ldev/oos/nativepanels/ShadeLayout;->shadeExpansion:F

    .line 114
    invoke-virtual {v4, v0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v4

    const/4 v15, 0x1

    if-eq v4, v15, :cond_8

    const/4 v11, 0x2

    if-ne v4, v11, :cond_7

    goto :goto_5

    :cond_7
    const/4 v11, 0x0

    goto :goto_6

    :cond_8
    :goto_5
    move v11, v15

    .line 116
    :goto_6
    invoke-virtual {v6, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v11, :cond_e

    if-nez v6, :cond_e

    if-ne v4, v15, :cond_a

    if-nez v7, :cond_9

    const/4 v7, 0x0

    goto :goto_7

    :cond_9
    const/4 v8, 0x0

    .line 122
    new-array v12, v8, [Ljava/lang/Object;

    invoke-virtual {v7, v0, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Float;

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    :goto_7
    move v8, v7

    :cond_a
    if-eqz v9, :cond_b

    const/4 v7, 0x0

    .line 123
    new-array v12, v7, [Ljava/lang/Object;

    invoke-virtual {v9, v0, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-eqz v7, :cond_b

    move v7, v15

    goto :goto_8

    :cond_b
    const/4 v7, 0x0

    :goto_8
    if-eqz v10, :cond_c

    const/4 v9, 0x0

    .line 124
    new-array v12, v9, [Ljava/lang/Object;

    invoke-virtual {v10, v0, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_d

    move v10, v15

    goto :goto_9

    :cond_c
    const/4 v9, 0x0

    :cond_d
    move v10, v9

    goto :goto_9

    :cond_e
    const/4 v9, 0x0

    move v7, v9

    move v10, v7

    .line 126
    :goto_9
    invoke-static {v8, v4, v6, v7, v10}, Ldev/oos/nativepanels/CombinedQsExpansion;->isOpen(FIZZZ)Z

    move-result v4

    .line 129
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v8, p14

    invoke-virtual {v8, v3, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v4, :cond_f

    if-eqz p15, :cond_f

    .line 130
    iget-object v7, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v7, v7, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    move-object/from16 v8, p15

    invoke-virtual {v8, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v7, v3, v0}, Ldev/oos/nativepanels/ShadeLayout;->bindHeader(Landroid/app/Fragment;Ljava/lang/Object;)V

    .line 131
    :cond_f
    iget-object v0, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-nez v11, :cond_11

    if-eqz v6, :cond_10

    goto :goto_a

    :cond_10
    move v15, v9

    :cond_11
    :goto_a
    invoke-virtual {v0, v3, v4, v15}, Ldev/oos/nativepanels/ShadeLayout;->setOpen(Landroid/app/Fragment;ZZ)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_b

    :catchall_2
    move-exception v0

    .line 134
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->bridgeError:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_12

    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->bridgeError:Ljava/lang/String;

    :cond_12
    :goto_b
    return-object v5

    :catchall_3
    move-exception v0

    .line 98
    iput-boolean v12, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->closingUpdate:Z

    .line 99
    iput v13, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F

    .line 100
    throw v0
.end method

.method private synthetic lambda$installLockedClipping$4(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 231
    invoke-interface {p11}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Fragment;

    const/4 v1, 0x5

    .line 232
    invoke-interface {p11, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_a

    iget-object v2, p1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_4

    .line 233
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->controllerRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_9

    .line 234
    invoke-virtual {p2, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-eq p2, v0, :cond_1

    goto/16 :goto_3

    .line 235
    :cond_1
    invoke-virtual {p3, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p2

    const/4 p3, 0x1

    if-eq p2, p3, :cond_2

    const/4 v2, 0x2

    if-ne p2, v2, :cond_8

    .line 236
    :cond_2
    invoke-virtual {p4, p0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_8

    .line 237
    invoke-virtual {p5, p0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    goto/16 :goto_2

    .line 238
    :cond_3
    invoke-virtual {v0}, Landroid/app/Fragment;->getView()Landroid/view/View;

    move-result-object p2

    .line 239
    invoke-virtual {p6, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    if-eqz p2, :cond_7

    .line 240
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    move-result p5

    if-lez p5, :cond_7

    invoke-virtual {p2}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object p2

    if-eqz p2, :cond_7

    if-eqz p4, :cond_7

    const/4 p2, 0x0

    new-array p5, p2, [Ljava/lang/Object;

    .line 241
    invoke-virtual {p7, p0, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_1

    .line 244
    :cond_4
    new-array p0, p2, [Ljava/lang/Object;

    invoke-virtual {p9, p4, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    new-array p5, p2, [Ljava/lang/Object;

    invoke-virtual {p8, p0, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    .line 245
    new-array p5, p2, [Ljava/lang/Object;

    invoke-virtual {p10, p4, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Float;

    invoke-virtual {p4}, Ljava/lang/Float;->floatValue()F

    move-result p4

    .line 246
    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p1, p1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p1}, Ldev/oos/nativepanels/ShadeLayout;->directLockProgress()F

    move-result p1

    invoke-static {p0, p4, p1}, Ldev/oos/nativepanels/CombinedQsExpansion;->lockedClipProgress(FFF)F

    move-result p0

    .line 247
    invoke-interface {p11, p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/4 p4, 0x3

    invoke-interface {p11, p4}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Integer;

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    .line 248
    invoke-static {p1, p4, p0}, Ldev/oos/nativepanels/CombinedQsExpansion;->lockedClipTop(IIF)I

    move-result p0

    if-ne p0, p1, :cond_5

    .line 249
    invoke-interface {p11}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 250
    :cond_5
    invoke-interface {p11}, Lio/github/libxposed/api/XposedInterface$Chain;->getArgs()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object p1

    .line 251
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p5

    aput-object p5, p1, p3

    if-ge p0, p4, :cond_6

    goto :goto_0

    :cond_6
    move p3, p2

    .line 252
    :goto_0
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    aput-object p0, p1, v1

    .line 253
    invoke-interface {p11, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 241
    :cond_7
    :goto_1
    invoke-interface {p11}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 237
    :cond_8
    :goto_2
    invoke-interface {p11}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 234
    :cond_9
    :goto_3
    invoke-interface {p11}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 232
    :cond_a
    :goto_4
    invoke-interface {p11}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$installLockedDrag$3(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 209
    invoke-virtual {p0, p5}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p0

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne p0, v1, :cond_0

    invoke-virtual {p1, p5}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    iget-object p0, p2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 210
    invoke-virtual {p3, p5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    new-array p0, v0, [Ljava/lang/Object;

    invoke-virtual {p4, p5, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_0

    iget-object p0, p2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 211
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->directLockProgress()F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result p0

    if-eqz p0, :cond_0

    return v1

    :cond_0
    return v0
.end method

.method private synthetic lambda$installLockedRelease$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 161
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/MotionEvent;

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 162
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releasingTouch:Ljava/lang/Object;

    .line 163
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releasingTouch:Ljava/lang/Object;

    .line 164
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releasingTouch:Ljava/lang/Object;

    return-object p1

    :catchall_0
    move-exception p1

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releasingTouch:Ljava/lang/Object;

    throw p1
.end method

.method private synthetic lambda$installLockedRelease$2(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    invoke-interface {p12}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    .line 168
    invoke-interface {p12}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    .line 169
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releasingTouch:Ljava/lang/Object;

    if-ne v0, v1, :cond_8

    const/4 v1, 0x1

    invoke-interface {p12, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v1, :cond_8

    const/4 v2, 0x3

    invoke-interface {p12, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_8

    iget-boolean v2, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releaseMotionMissing:Z

    if-nez v2, :cond_8

    .line 170
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p1

    if-lez p1, :cond_8

    const/4 v2, 0x2

    if-gt p1, v2, :cond_8

    invoke-virtual {p2, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    invoke-virtual {p3, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    .line 171
    invoke-virtual {p4, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    invoke-virtual {p5, v0}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result p1

    const/4 p2, 0x0

    cmpl-float p1, p1, p2

    if-nez p1, :cond_8

    const/4 p1, 0x0

    new-array p3, p1, [Ljava/lang/Object;

    invoke-virtual {p6, v0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_8

    .line 172
    invoke-static {}, Landroid/animation/ValueAnimator;->areAnimatorsEnabled()Z

    move-result p3

    if-nez p3, :cond_0

    goto/16 :goto_3

    .line 173
    :cond_0
    invoke-virtual {p7, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/app/Fragment;

    .line 174
    iget-object p4, p8, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p4, p4, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p4, p3}, Ldev/oos/nativepanels/ShadeLayout;->acceptsPullMotion(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_7

    invoke-virtual {p3}, Landroid/app/Fragment;->getView()Landroid/view/View;

    move-result-object p4

    if-nez p4, :cond_1

    goto/16 :goto_2

    .line 175
    :cond_1
    invoke-interface {p12, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Float;

    invoke-virtual {p4}, Ljava/lang/Float;->floatValue()F

    move-result p4

    .line 176
    new-array p5, p1, [Ljava/lang/Object;

    invoke-virtual {p9, v0, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/lang/Float;

    invoke-virtual {p5}, Ljava/lang/Float;->floatValue()F

    move-result p5

    new-array p1, p1, [Ljava/lang/Object;

    invoke-virtual {p10, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    int-to-float p1, p1

    .line 177
    invoke-static {p4}, Ljava/lang/Float;->isFinite(F)Z

    move-result p6

    if-eqz p6, :cond_6

    cmpl-float p2, p4, p2

    if-gtz p2, :cond_6

    invoke-static {p5}, Ljava/lang/Float;->isFinite(F)Z

    move-result p2

    if-eqz p2, :cond_6

    cmpg-float p2, p5, p1

    if-gtz p2, :cond_2

    goto :goto_1

    .line 180
    :cond_2
    :try_start_0
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releaseMotion:Ldev/oos/nativepanels/LockscreenQsRelease;

    if-nez p2, :cond_3

    new-instance p2, Ldev/oos/nativepanels/LockscreenQsRelease;

    invoke-direct {p2, p8}, Ldev/oos/nativepanels/LockscreenQsRelease;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releaseMotion:Ldev/oos/nativepanels/LockscreenQsRelease;

    .line 181
    :cond_3
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releaseMotion:Ldev/oos/nativepanels/LockscreenQsRelease;

    invoke-virtual {p3}, Landroid/app/Fragment;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    invoke-virtual {p2, p5, p1, p4, p3}, Ldev/oos/nativepanels/LockscreenQsRelease;->closing(FFFF)Ldev/oos/nativepanels/LockscreenQsRelease$Curve;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 183
    iget-object p2, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releaseMotion:Ldev/oos/nativepanels/LockscreenQsRelease;

    if-nez p2, :cond_4

    iput-boolean v1, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->releaseMotionMissing:Z

    .line 184
    :cond_4
    iget-object p2, p8, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p2, p2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p2, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    .line 186
    :goto_0
    invoke-virtual {p11, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 187
    invoke-interface {p12}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p3

    if-eqz p1, :cond_5

    .line 190
    invoke-virtual {p11, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    instance-of p5, p4, Landroid/animation/ValueAnimator;

    if-eqz p5, :cond_5

    check-cast p4, Landroid/animation/ValueAnimator;

    if-eq p4, p2, :cond_5

    invoke-virtual {p4}, Landroid/animation/ValueAnimator;->isStarted()Z

    move-result p2

    if-eqz p2, :cond_5

    .line 191
    invoke-virtual {p4}, Landroid/animation/ValueAnimator;->getDuration()J

    move-result-wide p5

    iput-wide p5, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->previousCloseMs:J

    .line 192
    invoke-virtual {p1, p4}, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->apply(Landroid/animation/ValueAnimator;)V

    .line 193
    iget p1, p1, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->millis:I

    int-to-long p1, p1

    iput-wide p1, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->appliedCloseMs:J

    :cond_5
    return-object p3

    .line 177
    :cond_6
    :goto_1
    invoke-interface {p12}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 174
    :cond_7
    :goto_2
    invoke-interface {p12}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 172
    :cond_8
    :goto_3
    invoke-interface {p12}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installScrollCallback$5(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 285
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->scrollingPanel:Ljava/lang/Object;

    .line 287
    :try_start_0
    invoke-interface {p10}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 v1, 0x0

    .line 288
    invoke-interface {p10, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-lez v2, :cond_0

    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    .line 289
    invoke-virtual {p3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    invoke-virtual {p4, p1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p2

    if-nez p2, :cond_0

    invoke-virtual {p5, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    iget-object p2, p6, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p2, p2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 290
    invoke-virtual {p7, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p2, p3}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p6, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p2, p2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p2}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result p2

    if-nez p2, :cond_0

    .line 291
    invoke-virtual {p9, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    new-array p2, v1, [Ljava/lang/Object;

    invoke-virtual {p8, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->scrollingPanel:Ljava/lang/Object;

    .line 292
    invoke-interface {p10}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 293
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->scrollingPanel:Ljava/lang/Object;

    return-object p1

    :catchall_0
    move-exception p1

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->scrollingPanel:Ljava/lang/Object;

    throw p1
.end method

.method private synthetic lambda$installScrollCallback$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 296
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->scrollingPanel:Ljava/lang/Object;

    if-eqz p0, :cond_0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    if-ne p0, v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static lockedClipProgress(FFF)F
    .locals 1

    const/4 v0, 0x0

    cmpl-float v0, p2, v0

    if-lez v0, :cond_0

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float p2, p2, v0

    if-gtz p2, :cond_0

    return p0

    .line 270
    :cond_0
    invoke-static {p0, p1}, Ldev/oos/nativepanels/CombinedQsExpansion;->lockedProgress(FF)F

    move-result p0

    return p0
.end method

.method static lockedClipTop(IIF)I
    .locals 1

    if-ge p0, p1, :cond_1

    if-lez p1, :cond_1

    .line 259
    invoke-static {p2}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    cmpg-float v0, p2, v0

    if-lez v0, :cond_1

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v0, p2, v0

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    int-to-float p1, p1

    mul-float/2addr p1, p2

    .line 260
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    move-result p0

    :cond_1
    :goto_0
    return p0
.end method

.method static lockedProgress(FF)F
    .locals 1

    .line 264
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v0, p1, v0

    if-gtz v0, :cond_0

    invoke-static {p0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p0

    :cond_0
    return p0
.end method

.method private static optionalMethod(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 304
    :try_start_0
    new-array v0, v0, [Ljava/lang/Class;

    invoke-static {p0, p1, v0}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method gridFraction(FF)F
    .locals 0

    .line 34
    iget-boolean p0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->closingUpdate:Z

    if-eqz p0, :cond_0

    invoke-static {p1, p2}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->closingExpansion(FF)F

    move-result p0

    return p0

    :cond_0
    return p1
.end method

.method install(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 51
    const-string v0, "com.android.systemui.shade.QuickSettingsControllerImpl"

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 54
    const-string v0, "mShadeHeaderController"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v16

    .line 55
    const-string v0, "mQs"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    .line 56
    const-string v0, "mShadeExpandedFraction"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v12

    .line 57
    new-instance v0, Ldev/oos/nativepanels/ShadeBackdrop;

    invoke-direct {v0, v2}, Ldev/oos/nativepanels/ShadeBackdrop;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->backdrop:Ldev/oos/nativepanels/ShadeBackdrop;

    .line 58
    :try_start_0
    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeBackdrop;->install()V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 59
    iget-object v5, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v5, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 60
    :goto_0
    new-instance v0, Ldev/oos/nativepanels/ShadePullMotion;

    invoke-direct {v0, v2}, Ldev/oos/nativepanels/ShadePullMotion;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedQsExpansion;->motion:Ldev/oos/nativepanels/ShadePullMotion;

    .line 61
    :try_start_1
    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/ShadePullMotion;->install(Ljava/lang/Class;)V
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    .line 62
    iget-object v5, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v5, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 63
    :goto_1
    const-string v0, "mSplitShadeEnabled"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    .line 64
    const-string v0, "mBarState"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    .line 65
    const-string v0, "mDozing"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 66
    const-string v0, "getLockscreenShadeDragProgress"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/CombinedQsExpansion;->optionalMethod(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 67
    const-string v0, "isQsVisible"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/CombinedQsExpansion;->optionalMethod(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v13

    .line 68
    const-string v0, "isExpansionEnabled"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/CombinedQsExpansion;->optionalMethod(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 69
    const-string v0, "mPanelViewControllerLazy"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    .line 70
    const-string v10, "dagger.Lazy"

    invoke-virtual {v2, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v10

    const-string v11, "get"

    const/4 v14, 0x0

    new-array v15, v14, [Ljava/lang/Class;

    invoke-virtual {v10, v11, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 71
    const-string v11, "com.android.systemui.shade.NotificationPanelViewController"

    invoke-virtual {v2, v11}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    const-string v15, "isClosing"

    invoke-static {v11, v15}, Ldev/oos/nativepanels/CombinedQsExpansion;->optionalMethod(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v11

    const/4 v15, 0x1

    .line 72
    new-array v15, v15, [Ljava/lang/Class;

    sget-object v17, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v17, v15, v14

    const-string v14, "setPanelExpanded"

    move-object/from16 v1, p2

    invoke-virtual {v1, v14, v15}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v15

    .line 73
    iget-object v14, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    move-object/from16 v18, v0

    const-string v0, "updateExpansion"

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    invoke-virtual {v3, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v14, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:combined-qs-expansion"

    .line 74
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 75
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    move-object v1, v0

    new-instance v0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda4;

    move-object/from16 v19, v1

    move-object/from16 v17, v3

    move-object v3, v4

    move-object v4, v6

    move-object v14, v8

    move-object v6, v11

    move-object/from16 v1, p0

    move-object v11, v5

    move-object v8, v7

    move-object v7, v10

    move-object/from16 v5, v18

    move-object/from16 v10, p2

    invoke-direct/range {v0 .. v16}, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/CombinedQsExpansion;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;)V

    move-object v6, v4

    move-object v9, v7

    move-object v7, v8

    move-object v5, v11

    move-object v8, v14

    move-object/from16 v1, v19

    move-object v4, v3

    .line 76
    invoke-interface {v1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    if-eqz v5, :cond_1

    if-nez v8, :cond_0

    goto/16 :goto_8

    :cond_0
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, v17

    .line 140
    :try_start_2
    invoke-direct/range {v1 .. v8}, Ldev/oos/nativepanels/CombinedQsExpansion;->installLockedRelease(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_2

    move-object v11, v5

    :goto_2
    move-object/from16 v1, p0

    move-object v5, v6

    move-object v6, v7

    move-object v7, v8

    goto :goto_3

    :catch_2
    move-exception v0

    move-object v11, v5

    .line 141
    iget-object v1, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 142
    :goto_3
    :try_start_3
    invoke-direct/range {v1 .. v7}, Ldev/oos/nativepanels/CombinedQsExpansion;->installLockedDrag(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_3

    move-object v8, v7

    move-object v7, v6

    move-object v6, v5

    :goto_4
    move-object/from16 v1, p0

    move-object v5, v4

    move-object v4, v3

    move-object/from16 v3, p2

    goto :goto_5

    :catch_3
    move-exception v0

    move-object v8, v7

    move-object v7, v6

    move-object v6, v5

    .line 143
    iget-object v1, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    goto :goto_4

    .line 144
    :goto_5
    :try_start_4
    invoke-direct/range {v1 .. v8}, Ldev/oos/nativepanels/CombinedQsExpansion;->installLockedClipping(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    :try_end_4
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_4 .. :try_end_4} :catch_4

    move-object v3, v4

    move-object v4, v5

    :goto_6
    move-object/from16 v1, p0

    move-object v8, v9

    move-object v5, v11

    goto :goto_7

    :catch_4
    move-exception v0

    move-object v3, v4

    move-object v4, v5

    .line 145
    iget-object v1, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    goto :goto_6

    .line 146
    :goto_7
    :try_start_5
    invoke-direct/range {v1 .. v8}, Ldev/oos/nativepanels/CombinedQsExpansion;->installScrollCallback(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    :try_end_5
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_8

    :catch_5
    move-exception v0

    .line 147
    iget-object v1, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_1
    :goto_8
    return-void
.end method

.method pane()Ldev/oos/nativepanels/ShadePullMotion$Pane;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 30
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->motion:Ldev/oos/nativepanels/ShadePullMotion;

    if-nez v0, :cond_0

    sget-object p0, Ldev/oos/nativepanels/ShadePullMotion$Pane;->STOCK:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    return-object p0

    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->controllerRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, p0}, Ldev/oos/nativepanels/ShadePullMotion;->pane(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadePullMotion$Pane;

    move-result-object p0

    return-object p0
.end method

.method panelFraction(F)F
    .locals 1

    .line 39
    iget v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F

    invoke-static {v0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/high16 p1, 0x3f800000    # 1.0f

    iget p0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->keyguardDrag:F

    invoke-static {p1, p0}, Ljava/lang/Math;->min(FF)F

    move-result p0

    const/4 p1, 0x0

    invoke-static {p1, p0}, Ljava/lang/Math;->max(FF)F

    move-result p0

    return p0

    :cond_0
    return p1
.end method

.method report()Ljava/lang/String;
    .locals 6

    .line 314
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->current:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Fragment;

    if-nez v0, :cond_0

    .line 315
    const-string v0, "no controller update"

    goto :goto_0

    :cond_0
    invoke-static {v0}, Ldev/oos/nativepanels/CombinedQsExpansion;->describe(Landroid/app/Fragment;)Ljava/lang/String;

    move-result-object v0

    .line 317
    :goto_0
    iget-wide v1, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->previousCloseMs:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    const-string v2, ""

    if-gez v1, :cond_1

    move-object v1, v2

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, " lockedCloseMs(ROM/scene)="

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v3, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->previousCloseMs:J

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "/"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-wide v3, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->appliedCloseMs:J

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 318
    :goto_1
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->motion:Ldev/oos/nativepanels/ShadePullMotion;

    if-nez v3, :cond_2

    move-object v3, v2

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ldev/oos/nativepanels/ShadePullMotion;->notificationPullReport()Ljava/lang/String;

    move-result-object v3

    .line 319
    :goto_2
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "QS now: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->bridgeError:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_3

    :cond_3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->bridgeError:Ljava/lang/String;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_3
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method reset()V
    .locals 1

    .line 44
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->current:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    .line 45
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->controllerRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    .line 46
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->backdrop:Ldev/oos/nativepanels/ShadeBackdrop;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeBackdrop;->release()V

    .line 47
    :cond_0
    const-string v0, ""

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion;->bridgeError:Ljava/lang/String;

    return-void
.end method
