.class final Ldev/oos/nativepanels/PrivacyPanel;
.super Ljava/lang/Object;
.source "PrivacyPanel.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/PrivacyPanel$Request;
    }
.end annotation


# static fields
.field private static final CHIP:Ljava/lang/String; = "com.android.systemui.privacy.AbstractOngoingPrivacyChip"

.field private static final CONTROLLER:Ljava/lang/String; = "com.android.systemui.privacy.PrivacyDialogControllerV2"

.field private static final OOS_DIALOG:Ljava/lang/String; = "com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController"


# instance fields
.field private chipType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field private showNative:Ljava/lang/reflect/Method;


# direct methods
.method public static synthetic $r8$lambda$9Ee04uvvBM6p8szfbjdYHBhPd70(Ldev/oos/nativepanels/PrivacyPanel;Ldev/oos/nativepanels/PrivacyPanel$Request;Ljava/lang/Throwable;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/PrivacyPanel;->lambda$hookWorker$2(Ldev/oos/nativepanels/PrivacyPanel$Request;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static synthetic $r8$lambda$J54Tmbmf0JgURDmd08SHiwTRkm8(Ldev/oos/nativepanels/PrivacyPanel;Ljava/lang/reflect/Field;ZLjava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/PrivacyPanel;->lambda$hookWorker$3(Ljava/lang/reflect/Field;ZLjava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$f_cdeA6D6hBUSHT_SAa7WWIfmQo(Ldev/oos/nativepanels/PrivacyPanel;Landroid/view/View;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PrivacyPanel;->lambda$hookIndicator$0(Landroid/view/View;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$jbajr904Acr2q7ISLXt_9N-CQeQ(Ldev/oos/nativepanels/PrivacyPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PrivacyPanel;->lambda$hookIndicator$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 36
    iput-object p1, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private findChip(Landroid/view/View;)Ljava/lang/Object;
    .locals 2

    :goto_0
    const/4 v0, 0x0

    if-eqz p1, :cond_2

    .line 121
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 122
    iget-object v1, p0, Ldev/oos/nativepanels/PrivacyPanel;->chipType:Ljava/lang/Class;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p1

    .line 123
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    .line 124
    instance-of v1, p1, Landroid/view/View;

    if-eqz v1, :cond_1

    check-cast p1, Landroid/view/View;

    goto :goto_0

    :cond_1
    move-object p1, v0

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method private hookIndicator(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 54
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v1, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1, p1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Class;

    const/4 v2, 0x0

    const-class v3, Landroid/view/View;

    aput-object v3, v1, v2

    const-string v2, "showDialog"

    invoke-static {p1, v2, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    const-string v0, "native-panels:privacy-indicator"

    .line 55
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    sget-object v0, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 56
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v0, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda2;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/PrivacyPanel;)V

    .line 57
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method private hookWorker(Ljava/lang/String;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 68
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    .line 69
    const-string v0, "$context"

    invoke-static {p1, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz p2, :cond_0

    .line 70
    const-string v1, "this$0"

    invoke-static {p1, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 71
    :goto_0
    iget-object v2, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Class;

    const-string v4, "run"

    invoke-static {p1, v4, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    invoke-virtual {v2, p1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    if-eqz p2, :cond_1

    .line 72
    const-string v2, "native-panels:privacy-ui"

    goto :goto_1

    :cond_1
    const-string v2, "native-panels:privacy-query"

    :goto_1
    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 73
    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v2, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda0;

    invoke-direct {v2, p0, v0, p2, v1}, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/PrivacyPanel;Ljava/lang/reflect/Field;ZLjava/lang/reflect/Field;)V

    .line 74
    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method private synthetic lambda$hookIndicator$0(Landroid/view/View;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 61
    invoke-virtual {p0, p1, v0}, Ldev/oos/nativepanels/PrivacyPanel;->show(Landroid/view/View;Z)V

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$hookIndicator$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 58
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "privacy"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 59
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 60
    iget-object v2, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v3, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda1;

    invoke-direct {v3, p0, v0}, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/PrivacyPanel;Landroid/view/View;)V

    const/4 p0, 0x0

    invoke-virtual {v2, p1, v1, p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 58
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$hookWorker$2(Ldev/oos/nativepanels/PrivacyPanel$Request;Ljava/lang/Throwable;)V
    .locals 1

    .line 93
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

    if-ne v0, p1, :cond_0

    const/4 p1, 0x0

    .line 94
    iput-object p1, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

    .line 95
    iget-object p0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string p1, "privacy"

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method private synthetic lambda$hookWorker$3(Ljava/lang/reflect/Field;ZLjava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 75
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v1, p1, Ldev/oos/nativepanels/PrivacyPanel$Request;

    if-eqz v1, :cond_5

    check-cast p1, Ldev/oos/nativepanels/PrivacyPanel$Request;

    const/4 v1, 0x0

    if-eqz p2, :cond_2

    .line 78
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

    if-ne v2, p1, :cond_0

    iget-object v2, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v2}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, p1, Ldev/oos/nativepanels/PrivacyPanel$Request;->user:Landroid/os/UserHandle;

    iget-object v3, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v3}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/os/UserHandle;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-boolean v2, p1, Ldev/oos/nativepanels/PrivacyPanel$Request;->preview:Z

    if-nez v2, :cond_2

    iget-object v2, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "privacy"

    .line 79
    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    .line 80
    :cond_0
    iget-object p2, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

    if-ne p2, p1, :cond_1

    iput-object v1, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

    :cond_1
    return-object v1

    .line 83
    :cond_2
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p4

    if-eqz p2, :cond_4

    .line 85
    invoke-virtual {p3, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    const-string p3, "dialog"

    invoke-static {p2, p3}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/app/Dialog;

    if-eqz p2, :cond_3

    .line 86
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p3, Ldev/oos/nativepanels/R$string;->privacy_opened:I

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p2, p3, v0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    goto :goto_0

    .line 87
    :cond_3
    iget-object p2, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p3, Ldev/oos/nativepanels/R$string;->privacy_empty:I

    invoke-virtual {p2, p3}, Ldev/oos/nativepanels/PanelRuntime;->message(I)V

    .line 88
    :goto_0
    iput-object v1, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    return-object p4

    :catchall_0
    move-exception p2

    .line 92
    iget-object p3, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p3, p3, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance p4, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda3;

    invoke-direct {p4, p0, p1, p2}, Ldev/oos/nativepanels/PrivacyPanel$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/PrivacyPanel;Ldev/oos/nativepanels/PrivacyPanel$Request;Ljava/lang/Throwable;)V

    invoke-virtual {p3, p4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-object v1

    .line 76
    :cond_5
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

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

    .line 40
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.privacy.AbstractOngoingPrivacyChip"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->chipType:Ljava/lang/Class;

    .line 41
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.privacy.PrivacyDialogControllerV2"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x2

    .line 42
    new-array v1, v1, [Ljava/lang/Class;

    const-class v2, Landroid/content/Context;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    iget-object v2, p0, Ldev/oos/nativepanels/PrivacyPanel;->chipType:Ljava/lang/Class;

    const/4 v4, 0x1

    aput-object v2, v1, v4

    const-string v2, "showDialog"

    invoke-static {v0, v2, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/PrivacyPanel;->showNative:Ljava/lang/reflect/Method;

    .line 43
    const-string v1, "dialog"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 44
    const-string v0, "com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1"

    invoke-direct {p0, v0, v3}, Ldev/oos/nativepanels/PrivacyPanel;->hookWorker(Ljava/lang/String;Z)V

    .line 45
    const-string v0, "com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1$1"

    invoke-direct {p0, v0, v4}, Ldev/oos/nativepanels/PrivacyPanel;->hookWorker(Ljava/lang/String;Z)V

    .line 48
    const-string v0, "com.oplus.systemui.separate.OplusSeparateQSPrivacyManager$QSPrivaryImpl"

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/PrivacyPanel;->hookIndicator(Ljava/lang/String;)V

    .line 49
    const-string v0, "com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController"

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/PrivacyPanel;->hookIndicator(Ljava/lang/String;)V

    .line 50
    iget-object p0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iput-boolean v4, p0, Ldev/oos/nativepanels/PanelRuntime;->privacyHook:Z

    return-void
.end method

.method show(Landroid/view/View;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 104
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 105
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "privacyDialogControllerV2Provider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 106
    iget-object v1, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "shadeDialogContextInteractorImplProvider"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "getContext"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    .line 107
    new-instance v2, Ldev/oos/nativepanels/PrivacyPanel$Request;

    iget-object v3, p0, Ldev/oos/nativepanels/PrivacyPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v3}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v3

    invoke-direct {v2, v1, v3, p2}, Ldev/oos/nativepanels/PrivacyPanel$Request;-><init>(Landroid/content/Context;Landroid/os/UserHandle;Z)V

    .line 108
    iput-object v2, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

    .line 109
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PrivacyPanel;->findChip(Landroid/view/View;)Ljava/lang/Object;

    move-result-object p1

    .line 111
    :try_start_0
    iget-object p2, p0, Ldev/oos/nativepanels/PrivacyPanel;->showNative:Ljava/lang/reflect/Method;

    filled-new-array {v2, p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, v0, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const/4 p2, 0x0

    .line 113
    iput-object p2, p0, Ldev/oos/nativepanels/PrivacyPanel;->pending:Ldev/oos/nativepanels/PrivacyPanel$Request;

    .line 114
    throw p1
.end method
