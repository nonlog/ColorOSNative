.class final Ldev/oos/nativepanels/UserSwitcherPanel;
.super Ljava/lang/Object;
.source "UserSwitcherPanel.java"


# instance fields
.field private adapterConstructor:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private create:Ljava/lang/reflect/Method;

.field private delegateConstructor:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private enabled:Ljava/lang/reflect/Method;

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field ready:Z

.field private shadeContext:Ljava/lang/reflect/Method;

.field private volatile showing:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Dialog;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$7341PpsvVQY27EfhmrtOE6JMAdc(Ldev/oos/nativepanels/UserSwitcherPanel;Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/UserSwitcherPanel;->lambda$install$1(Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$BfdMyvVKaIwnr21j_99WzLuaAnU(Ldev/oos/nativepanels/UserSwitcherPanel;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/UserSwitcherPanel;->lambda$install$2(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$QO_Fer4no4urNVO9DCiK2KV0XzI(Ldev/oos/nativepanels/UserSwitcherPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/UserSwitcherPanel;->lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 2

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->showing:Ljava/lang/ref/WeakReference;

    .line 19
    iput-object p1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method static synthetic lambda$install$0(Landroid/app/Dialog;)V
    .locals 1

    .line 39
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    :cond_0
    return-void
.end method

.method private synthetic lambda$install$1(Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 38
    iget-object p0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->showing:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/Dialog;

    if-eqz p0, :cond_0

    .line 39
    new-instance v0, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda3;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda3;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 40
    :cond_0
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 48
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/UserSwitcherPanel;->show(Ljava/lang/Object;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 46
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->active()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "users"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 47
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    .line 48
    iget-object v2, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v3, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0, v0}, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/UserSwitcherPanel;Ljava/lang/Object;)V

    const/4 p0, 0x0

    invoke-virtual {v2, p1, v1, p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 46
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method install()V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 22
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.user.ui.dialog.UserSwitchDialogDelegate"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 23
    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.user.domain.interactor.UserSwitcherInteractor"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 24
    iget-object v2, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.qs.tiles.UserDetailView$Adapter"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 25
    iget-object v3, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.internal.logging.UiEventLogger"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 26
    iget-object v4, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "com.android.systemui.plugins.FalsingManager"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v5, 0x4

    .line 27
    new-array v6, v5, [Ljava/lang/Class;

    const-class v7, Landroid/content/Context;

    const/4 v8, 0x0

    aput-object v7, v6, v8

    iget-object v7, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.statusbar.policy.UserSwitcherController"

    .line 28
    invoke-virtual {v7, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const/4 v9, 0x1

    aput-object v7, v6, v9

    const/4 v7, 0x2

    aput-object v3, v6, v7

    const/4 v10, 0x3

    aput-object v4, v6, v10

    .line 27
    invoke-virtual {v2, v6}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->adapterConstructor:Ljava/lang/reflect/Constructor;

    const/4 v6, 0x7

    .line 29
    new-array v6, v6, [Ljava/lang/Class;

    aput-object v2, v6, v8

    aput-object v3, v6, v9

    aput-object v4, v6, v7

    iget-object v2, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.plugins.ActivityStarter"

    .line 30
    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    aput-object v2, v6, v10

    iget-object v2, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.animation.DialogTransitionAnimator"

    .line 31
    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    aput-object v2, v6, v5

    iget-object v2, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.statusbar.phone.SystemUIDialog$Factory"

    .line 32
    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const/4 v3, 0x5

    aput-object v2, v6, v3

    const/4 v2, 0x6

    const-class v3, Landroid/content/Context;

    aput-object v3, v6, v2

    .line 29
    invoke-virtual {v0, v6}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->delegateConstructor:Ljava/lang/reflect/Constructor;

    .line 33
    const-string v2, "createDialog"

    new-array v3, v8, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->create:Ljava/lang/reflect/Method;

    .line 34
    const-string v0, "isUserSwitcherEnabled"

    new-array v2, v8, [Ljava/lang/Class;

    invoke-virtual {v1, v0, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->enabled:Ljava/lang/reflect/Method;

    .line 35
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v2, "getContext"

    new-array v3, v8, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->shadeContext:Ljava/lang/reflect/Method;

    .line 36
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 37
    iget-object v2, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v3, "dismissDialog"

    new-array v4, v8, [Ljava/lang/Class;

    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:footer-users-dismiss"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda1;

    invoke-direct {v2, p0, v0}, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/UserSwitcherPanel;Landroid/os/Handler;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 42
    iput-boolean v9, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->ready:Z

    .line 43
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 44
    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v2, v9, [Ljava/lang/Class;

    iget-object v3, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.animation.Expandable"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    aput-object v3, v2, v8

    const-string v3, "showUserSwitcher"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:footer-users"

    .line 45
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/UserSwitcherPanel;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method preview()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 53
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->enabled:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "userSwitcherInteractorProvider"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    .line 54
    iget-object p0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v0, Ldev/oos/nativepanels/R$string;->users_disabled:I

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->message(I)V

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/UserSwitcherPanel;->show(Ljava/lang/Object;)V

    return-void
.end method

.method show(Ljava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 61
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 62
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->showing:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Dialog;

    if-eqz v0, :cond_1

    .line 63
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    return-void

    .line 64
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->shadeContext:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "provideShadeDialogContextInteractorProvider"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Landroid/content/Context;

    .line 65
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "qsEventLoggerImplProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 66
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "falsingManagerProxyProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    .line 67
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->adapterConstructor:Ljava/lang/reflect/Constructor;

    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "userSwitcherControllerProvider"

    invoke-virtual {v1, v3}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v9, v1, v4, v5}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 68
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "internetDialogManagerProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "systemUIDialogFactory"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    .line 69
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->delegateConstructor:Ljava/lang/reflect/Constructor;

    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "activityStarterImplProvider"

    .line 70
    invoke-virtual {v1, v6}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "provideDialogTransitionAnimatorProvider"

    invoke-virtual {v1, v7}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    filled-new-array/range {v3 .. v9}, [Ljava/lang/Object;

    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 71
    iget-object v1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->create:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/Dialog;

    .line 73
    :try_start_0
    iget-object v3, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->motion:Ldev/oos/nativepanels/PanelMotion;

    const-string v4, "user_switcher"

    invoke-virtual {v3, v1, p1, v0, v4}, Ldev/oos/nativepanels/PanelMotion;->showFromTile(Landroid/app/Dialog;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p1, v0

    .line 75
    invoke-virtual {v1}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 77
    :goto_1
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->showing:Ljava/lang/ref/WeakReference;

    .line 78
    iget-object p0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p1, Ldev/oos/nativepanels/R$string;->users_opened:I

    new-array v0, v2, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void

    .line 75
    :cond_2
    throw p1
.end method
