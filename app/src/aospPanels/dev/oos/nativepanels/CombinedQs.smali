.class final Ldev/oos/nativepanels/CombinedQs;
.super Ljava/lang/Object;
.source "CombinedQs.java"


# instance fields
.field final editor:Ldev/oos/nativepanels/CombinedEditorTiles;

.field volatile error:Ljava/lang/String;

.field final expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

.field final layout:Ldev/oos/nativepanels/ShadeLayout;

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field volatile status:I


# direct methods
.method public static synthetic $r8$lambda$Iz3PZ6s3nCpOStF5OWzHqBUxWDo(Ldev/oos/nativepanels/CombinedQs;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedQs;->lambda$install$0(Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 1

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance v0, Ldev/oos/nativepanels/CombinedQsExpansion;

    invoke-direct {v0}, Ldev/oos/nativepanels/CombinedQsExpansion;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQs;->expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

    .line 15
    sget v0, Ldev/oos/nativepanels/R$string;->combined_unavailable:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedQs;->status:I

    .line 19
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    .line 20
    new-instance v0, Ldev/oos/nativepanels/ShadeLayout;

    invoke-direct {v0, p1}, Ldev/oos/nativepanels/ShadeLayout;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 21
    new-instance v0, Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-direct {v0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQs;->editor:Ldev/oos/nativepanels/CombinedEditorTiles;

    return-void
.end method

.method private synthetic lambda$install$0(Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const-string v1, "Unexpected QS fragment: "

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQs;->expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedQsExpansion;->reset()V

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->clear()V

    const/4 v0, 0x0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedQs;->error:Ljava/lang/String;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v2, 0x2

    invoke-interface {p3, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget p1, Ldev/oos/nativepanels/R$string;->combined_separate:I

    iput p1, p0, Ldev/oos/nativepanels/CombinedQs;->status:I

    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    :try_start_0
    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isCombinedQsEnabled()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    invoke-interface {p3, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    invoke-interface {p3, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    filled-new-array {v4, v3, v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p1, v0, v2}, Lio/github/libxposed/api/XposedInterface$Invoker;->invokeSpecial(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    move-object v0, p1

    check-cast v0, Landroid/app/Fragment;

    invoke-virtual {p2, v0}, Ldev/oos/nativepanels/ShadeLayout;->select(Landroid/app/Fragment;)V

    sget p2, Ldev/oos/nativepanels/R$string;->combined_selected:I

    iput p2, p0, Ldev/oos/nativepanels/CombinedQs;->status:I

    return-object p1

    :cond_1
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    sget p1, Ldev/oos/nativepanels/R$string;->combined_oos:I

    iput p1, p0, Ldev/oos/nativepanels/CombinedQs;->status:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    sget p2, Ldev/oos/nativepanels/R$string;->combined_fallback:I

    iput p2, p0, Ldev/oos/nativepanels/CombinedQs;->status:I

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedQs;->error:Ljava/lang/String;

    const-string p0, "CombinedQs"

    invoke-static {p0, p1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->onPanelWarning(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method



# virtual methods
.method install()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 25
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 26
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.composefragment.QSFragmentCompose"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x3

    .line 27
    new-array v2, v2, [Ljava/lang/Class;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.fragments.FragmentService"

    .line 28
    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x0

    aput-object v3, v2, v4

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.shade.NotificationShadeWindowView"

    .line 29
    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x1

    aput-object v3, v2, v4

    const/4 v3, 0x2

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v2, v3

    .line 31
    const-string v3, "createDefaultQSFragment"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 32
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 34
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 35
    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->getInvoker(Ljava/lang/reflect/Method;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v0

    sget-object v2, Lio/github/libxposed/api/XposedInterface$Invoker$Type;->ORIGIN:Lio/github/libxposed/api/XposedInterface$Invoker$Type$Origin;

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$Invoker;->setType(Lio/github/libxposed/api/XposedInterface$Invoker$Type;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v0

    .line 36
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v1}, Ldev/oos/nativepanels/ShadeLayout;->install(Ljava/lang/Class;)V

    .line 37
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedQs;->expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v2, v4, v1}, Ldev/oos/nativepanels/CombinedQsExpansion;->install(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;)V

    .line 38
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedQs;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    const-string v3, "native-panels:combined-qs"

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    sget-object v3, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 39
    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    new-instance v3, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0, v0, v1}, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedQs;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Class;)V

    .line 40
    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 70
    sget v0, Ldev/oos/nativepanels/R$string;->combined_waiting:I

    iput v0, p0, Ldev/oos/nativepanels/CombinedQs;->status:I

    return-void
.end method
