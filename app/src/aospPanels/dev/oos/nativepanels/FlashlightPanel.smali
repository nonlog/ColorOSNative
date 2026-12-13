.class final Ldev/oos/nativepanels/FlashlightPanel;
.super Ljava/lang/Object;
.source "FlashlightPanel.java"


# instance fields
.field private active:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Dialog;",
            ">;"
        }
    .end annotation
.end field

.field private volatile cachedLevels:I

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field private startedByModule:Ljava/lang/Object;

.field private startedRepo:Ljava/lang/Object;


# direct methods
.method public static synthetic $r8$lambda$8JZXY7tlwt-QqHI4DMPtb6D3qQM(Ldev/oos/nativepanels/FlashlightPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/FlashlightPanel;->lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$EOCqxkulW_p04cTp8B092SP6cOM(Ldev/oos/nativepanels/FlashlightPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/FlashlightPanel;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$kGBSlbqTNZg2fEH1HfTIpdICEkQ(Ldev/oos/nativepanels/FlashlightPanel;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/FlashlightPanel;->lambda$install$3(Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$pjHwid_rc5kK8_v2C1u3em_F5Ds(Ldev/oos/nativepanels/FlashlightPanel;Landroid/view/View;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/FlashlightPanel;->lambda$install$2(Landroid/view/View;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 2

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 13
    iput v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->cachedLevels:I

    .line 15
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->active:Ljava/lang/ref/WeakReference;

    .line 18
    iput-object p1, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private synthetic lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 25
    monitor-enter p0

    .line 26
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->startedByModule:Ljava/lang/Object;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    const/4 p1, 0x0

    monitor-exit p0

    return-object p1

    .line 27
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 28
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/FlashlightPanel;->startedRepo:Ljava/lang/Object;

    .line 29
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception p1

    .line 30
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 37
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->active:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Dialog;

    if-eqz v0, :cond_3

    .line 38
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v1

    if-eqz v1, :cond_3

    const/4 v1, 0x0

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    .line 39
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-direct {p0}, Ldev/oos/nativepanels/FlashlightPanel;->restricted()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    .line 44
    :cond_1
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 40
    :cond_2
    :goto_0
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 41
    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p1, Ldev/oos/nativepanels/R$string;->torch_limited:I

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->message(I)V

    const/4 p0, 0x0

    return-object p0

    .line 38
    :cond_3
    :goto_1
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Landroid/view/View;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 57
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->motion:Ldev/oos/nativepanels/PanelMotion;

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/PanelMotion;->fromSourceOrView(Landroid/view/View;)Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/FlashlightPanel;->show(Ljava/lang/Object;Z)V

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$install$3(Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 52
    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "flashlight"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {p1}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 54
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/FlashlightPanel;->restricted()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 55
    :cond_1
    const-string p1, "getExpandableView"

    invoke-static {v0, p1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 56
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v2, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda0;

    invoke-direct {v2, p0, p1}, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/FlashlightPanel;Landroid/view/View;)V

    const/4 p0, 0x0

    invoke-virtual {v0, p2, v1, p0, v2}, Ldev/oos/nativepanels/PanelRuntime;->redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 53
    :cond_2
    :goto_0
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private restricted()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 73
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "flashlightControllerImplProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 74
    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "superPowerSaveRepositoryImplProvider"

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    .line 75
    const-string v1, "mTorchLimited"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "getInSuperPowerSaveMode"

    .line 76
    invoke-static {p0, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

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

.method private show(Ljava/lang/Object;Z)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 94
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "flashlightRepositoryImplProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 95
    const-string v1, "cameraManager"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/hardware/camera2/CameraManager;

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/FlashlightPanel;->strengthLevels(Landroid/hardware/camera2/CameraManager;)I

    move-result v1

    const/4 v2, 0x1

    if-le v1, v2, :cond_3

    .line 98
    monitor-enter p0

    .line 99
    :try_start_0
    iget-object v3, p0, Ldev/oos/nativepanels/FlashlightPanel;->startedRepo:Ljava/lang/Object;

    if-eq v3, v0, :cond_0

    const-string v3, "getDeviceSupportsFlashlight"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_0

    .line 100
    const-string v3, "start"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 101
    iput-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->startedRepo:Ljava/lang/Object;

    .line 102
    iput-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->startedByModule:Ljava/lang/Object;

    .line 104
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 105
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "flashlightDialogDelegateProvider"

    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 106
    const-string v3, "currentDialog"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/Dialog;

    if-eqz v3, :cond_1

    .line 107
    invoke-virtual {v3}, Landroid/app/Dialog;->isShowing()Z

    move-result v3

    if-eqz v3, :cond_1

    return-void

    .line 108
    :cond_1
    const-string v3, "createDialog"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/Dialog;

    .line 109
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-string v5, "currentDialog"

    invoke-static {v4, v5}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    invoke-virtual {v4, v0, v3}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    new-instance v4, Ljava/lang/ref/WeakReference;

    invoke-direct {v4, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v4, p0, Ldev/oos/nativepanels/FlashlightPanel;->active:Ljava/lang/ref/WeakReference;

    if-eqz p2, :cond_2

    .line 113
    :try_start_1
    iget-object p2, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "flashlightInteractorProvider"

    invoke-virtual {p2, v4}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    .line 114
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-string v5, "setEnabled"

    new-array v6, v2, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v8, 0x0

    aput-object v7, v6, v8

    invoke-static {v4, v5, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, p2, v2}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    :cond_2
    iget-object p2, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p2, p2, Ldev/oos/nativepanels/PanelRuntime;->motion:Ldev/oos/nativepanels/PanelMotion;

    const-string v2, "flashlight"

    invoke-virtual {p2, v3, p1, v0, v2}, Ldev/oos/nativepanels/PanelMotion;->showFromTile(Landroid/app/Dialog;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p1, Ldev/oos/nativepanels/R$string;->torch_open:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p0

    .line 118
    invoke-virtual {v3}, Landroid/app/Dialog;->dismiss()V

    .line 119
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const-string p2, "currentDialog"

    invoke-static {p1, p2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, v0, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    throw p0

    :catchall_1
    move-exception p1

    .line 104
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    .line 97
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p2, Ldev/oos/nativepanels/R$string;->torch_unsupported:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, p2, v0}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private strengthLevels(Landroid/hardware/camera2/CameraManager;)I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 126
    iget v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->cachedLevels:I

    if-ltz v0, :cond_0

    iget p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->cachedLevels:I

    return p0

    .line 128
    :cond_0
    invoke-virtual {p1}, Landroid/hardware/camera2/CameraManager;->getCameraIdList()[Ljava/lang/String;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_4

    aget-object v4, v0, v3

    .line 129
    invoke-virtual {p1, v4}, Landroid/hardware/camera2/CameraManager;->getCameraCharacteristics(Ljava/lang/String;)Landroid/hardware/camera2/CameraCharacteristics;

    move-result-object v4

    .line 130
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v6, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_AVAILABLE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v4, v6}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/4 v5, 0x1

    .line 131
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    sget-object v7, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v4, v7}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    .line 132
    sget-object p1, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_STRENGTH_DEFAULT_LEVEL:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v4, p1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_1

    iput v5, p0, Ldev/oos/nativepanels/FlashlightPanel;->cachedLevels:I

    return v5

    .line 133
    :cond_1
    sget-object p1, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_STRENGTH_MAXIMUM_LEVEL:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v4, p1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-nez p1, :cond_2

    goto :goto_1

    .line 134
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_1
    iput v5, p0, Ldev/oos/nativepanels/FlashlightPanel;->cachedLevels:I

    return v5

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    return v2
.end method


# virtual methods
.method install()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 22
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 23
    iget-object v1, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    const-string v4, "start"

    invoke-static {v0, v4, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:torch-start"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 24
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/FlashlightPanel;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 32
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel"

    .line 33
    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v3, v1, v2

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v4, 0x1

    aput-object v3, v1, v4

    .line 32
    const-string v3, "setFlashlightLevel$1"

    invoke-static {v0, v3, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 35
    iget-object v1, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:flashlight-restrictions"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 36
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/FlashlightPanel;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 46
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 47
    iget-object v1, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor"

    .line 48
    invoke-virtual {v1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    new-array v3, v4, [Ljava/lang/Class;

    iget-object v5, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter"

    .line 49
    invoke-virtual {v5, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    aput-object v5, v3, v2

    .line 47
    const-string v2, "showDialog"

    invoke-static {v1, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 50
    iget-object v2, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:flashlight-detail"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 51
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda3;

    invoke-direct {v2, p0, v0}, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/FlashlightPanel;Ljava/lang/Class;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 61
    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iput-boolean v4, p0, Ldev/oos/nativepanels/PanelRuntime;->flashlightHook:Z

    return-void
.end method

.method showFromGrid(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 88
    invoke-static {}, Landroid/app/ActivityManager;->isUserAMonkey()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 89
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/FlashlightPanel;->restricted()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p1, Ldev/oos/nativepanels/R$string;->torch_limited:I

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->message(I)V

    return-void

    :cond_1
    const/4 v0, 0x1

    .line 90
    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/FlashlightPanel;->show(Ljava/lang/Object;Z)V

    return-void
.end method

.method supportsGridPanel()Z
    .locals 4

    .line 80
    iget v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->cachedLevels:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ltz v0, :cond_1

    iget p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->cachedLevels:I

    if-le p0, v2, :cond_0

    return v2

    :cond_0
    return v1

    .line 82
    :cond_1
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "flashlightRepositoryImplProvider"

    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 83
    const-string v3, "cameraManager"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/camera2/CameraManager;

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/FlashlightPanel;->strengthLevels(Landroid/hardware/camera2/CameraManager;)I

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-le p0, v2, :cond_2

    return v2

    :catchall_0
    :cond_2
    return v1
.end method

.method test()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 65
    invoke-direct {p0}, Ldev/oos/nativepanels/FlashlightPanel;->restricted()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 66
    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v0, Ldev/oos/nativepanels/R$string;->torch_retry:I

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->message(I)V

    return-void

    :cond_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 69
    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/FlashlightPanel;->show(Ljava/lang/Object;Z)V

    return-void
.end method
