.class final Ldev/oos/nativepanels/RecorderPanelMotion;
.super Ljava/lang/Object;
.source "RecorderPanelMotion.java"


# instance fields
.field private final combinedAtOpen:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$8HnsIPbSssQOFtvhwMW6Hn0LDDY(Ldev/oos/nativepanels/RecorderPanelMotion;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Ldev/oos/nativepanels/RecorderPanelMotion;->lambda$install$2(Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>()V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/RecorderPanelMotion;->combinedAtOpen:Ljava/util/WeakHashMap;

    return-void
.end method

.method static synthetic lambda$install$1(Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 30
    invoke-virtual {p1, p2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    move-object v0, p1

    .line 28
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object p2, p2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p2, p2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p2}, Ldev/oos/nativepanels/ShadeLayout;->hasCombinedGrid()Z

    move-result p2

    move-object v1, p4

    new-instance p4, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;

    invoke-direct {p4, p3, v1, p1}, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;-><init>(Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Object;)V

    .line 30
    invoke-static {p5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object p3, p5

    new-instance p5, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda2;

    invoke-direct {p5, p3}, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda2;-><init>(Lio/github/libxposed/api/XposedInterface$Chain;)V

    move p3, p2

    move-object p2, v0

    .line 29
    invoke-virtual/range {p0 .. p5}, Ldev/oos/nativepanels/RecorderPanelMotion;->origin(Ljava/lang/Object;Ljava/lang/String;ZLdev/oos/nativepanels/PanelRuntime$Work;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$origin$0(ZLjava/lang/Object;)Ljava/lang/Boolean;
    .locals 0

    .line 14
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method install(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 22
    const-string v0, "com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder"

    .line 23
    const-string v1, "com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 24
    const-string v2, "viewTag"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const-string v2, "adapter"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    .line 25
    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v2

    const/4 v9, 0x0

    new-array v3, v9, [Ljava/lang/Class;

    const-string v4, "getExpandableView"

    invoke-virtual {v2, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 26
    iget-object v2, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v3, "getOriginView"

    new-array v4, v9, [Ljava/lang/Class;

    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:recorder-motion"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v3, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;

    move-object v4, p0

    move-object v6, p1

    invoke-direct/range {v3 .. v8}, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/RecorderPanelMotion;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;)V

    .line 27
    invoke-interface {v1, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    const/4 p0, 0x2

    .line 33
    new-array p1, p0, [Ljava/lang/String;

    const-string v1, "$collectViewLifecycle$2"

    aput-object v1, p1, v9

    const/4 v1, 0x1

    const-string v2, "$collectDismissDialogEvent$2"

    aput-object v2, p1, v1

    move v1, v9

    :goto_0
    if-ge v1, p0, :cond_3

    aget-object v2, p1, v1

    .line 35
    :try_start_0
    const-string v3, "$collectViewLifecycle"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    const-string v3, "invokeSuspend"

    goto :goto_1

    :cond_0
    const-string v3, "emit"

    .line 36
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v6, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v2

    array-length v4, v2

    move v5, v9

    :goto_2
    if-ge v5, v4, :cond_2

    aget-object v7, v2, v5

    .line 37
    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    iget-object v8, v6, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v7}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :catch_0
    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method origin(Ljava/lang/Object;Ljava/lang/String;ZLdev/oos/nativepanels/PanelRuntime$Work;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 13
    invoke-static {p2}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderSpec(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/RecorderPanelMotion;->combinedAtOpen:Ljava/util/WeakHashMap;

    new-instance p2, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda3;

    invoke-direct {p2, p3}, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda3;-><init>(Z)V

    .line 14
    invoke-virtual {p0, p1, p2}, Ljava/util/WeakHashMap;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p4}, Ldev/oos/nativepanels/PanelRuntime$Work;->run()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 14
    :cond_1
    :goto_0
    invoke-interface {p5}, Ldev/oos/nativepanels/PanelRuntime$Work;->run()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
