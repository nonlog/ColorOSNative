.class final Ldev/oos/nativepanels/SettingsNavigation;
.super Ljava/lang/Object;
.source "SettingsNavigation.java"


# instance fields
.field private final r:Ldev/oos/nativepanels/PanelRuntime;


# direct methods
.method public static synthetic $r8$lambda$e9LGQ9l89tfGvY62Oy6-B9WPLQM(Ldev/oos/nativepanels/SettingsNavigation;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/SettingsNavigation;->lambda$install$0(Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private synthetic lambda$install$0(Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 27
    iget-object v0, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->internetManager:Ljava/lang/Object;

    if-nez v0, :cond_0

    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 28
    :cond_0
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "mCallback"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "mInternetDialogManager"

    .line 30
    invoke-static {v0, p1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->internetManager:Ljava/lang/Object;

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    .line 33
    invoke-interface {p2, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Intent;

    .line 34
    invoke-static {v0}, Ldev/oos/nativepanels/OosSettingsIntents;->redirect(Landroid/content/Intent;)Landroid/content/Intent;

    move-result-object v1

    if-ne v1, v0, :cond_2

    .line 35
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 36
    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    if-nez v0, :cond_3

    sget v0, Ldev/oos/nativepanels/R$string;->wifi_settings:I

    goto :goto_0

    :cond_3
    sget v0, Ldev/oos/nativepanels/R$string;->network_settings:I

    :goto_0
    new-array p1, p1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, p1}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    const/4 p0, 0x1

    .line 39
    invoke-interface {p2, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p2, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 31
    :cond_4
    :goto_1
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method install()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 17
    iget-object v0, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.qs.tiles.dialog.InternetDetailsContentController"

    .line 18
    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 19
    iget-object v1, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x2

    .line 20
    new-array v2, v2, [Ljava/lang/Class;

    const/4 v3, 0x0

    const-class v4, Landroid/content/Intent;

    aput-object v4, v2, v3

    const-class v3, Landroid/view/View;

    const/4 v4, 0x1

    aput-object v3, v2, v4

    const-string v3, "startActivity"

    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 21
    iget-object v2, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 22
    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:oos-settings"

    .line 23
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 24
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/SettingsNavigation$$ExternalSyntheticLambda0;

    invoke-direct {v2, p0, v1}, Ldev/oos/nativepanels/SettingsNavigation$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/SettingsNavigation;Ljava/lang/Class;)V

    .line 25
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 41
    iget-object p0, p0, Ldev/oos/nativepanels/SettingsNavigation;->r:Ldev/oos/nativepanels/PanelRuntime;

    iput-boolean v4, p0, Ldev/oos/nativepanels/PanelRuntime;->navigationHook:Z

    return-void
.end method
