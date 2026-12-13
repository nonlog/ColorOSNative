.class Ldev/oos/nativepanels/PanelRuntime$1;
.super Landroid/content/BroadcastReceiver;
.source "PanelRuntime.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/PanelRuntime;->attach(Landroid/app/Application;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/PanelRuntime;


# direct methods
.method public static synthetic $r8$lambda$nWBk5kq6sip0kSfoSH4Ip78lNxY(Ldev/oos/nativepanels/PanelRuntime$1;Landroid/content/Intent;)Ldev/oos/nativepanels/RuntimeReply;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PanelRuntime$1;->lambda$onReceive$0(Landroid/content/Intent;)Ldev/oos/nativepanels/RuntimeReply;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    .line 122
    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime$1;->this$0:Ldev/oos/nativepanels/PanelRuntime;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method private synthetic lambda$onReceive$0(Landroid/content/Intent;)Ldev/oos/nativepanels/RuntimeReply;
    .locals 0

    .line 125
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime$1;->this$0:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->handleCommand(Landroid/content/Intent;)Ldev/oos/nativepanels/RuntimeReply;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    .line 125
    new-instance p1, Ldev/oos/nativepanels/PanelRuntime$1$$ExternalSyntheticLambda0;

    invoke-direct {p1, p0, p2}, Ldev/oos/nativepanels/PanelRuntime$1$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/PanelRuntime$1;Landroid/content/Intent;)V

    invoke-static {p1}, Ldev/oos/nativepanels/RuntimeReply;->capture(Ljava/util/function/Supplier;)Ldev/oos/nativepanels/RuntimeReply;

    move-result-object p1

    .line 126
    invoke-virtual {p1}, Ldev/oos/nativepanels/RuntimeReply;->failure()Ljava/lang/RuntimeException;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 127
    iget-object p2, p0, Ldev/oos/nativepanels/PanelRuntime$1;->this$0:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p2, p2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v0, "Could not prepare complete SystemUI response"

    invoke-virtual {p1}, Ldev/oos/nativepanels/RuntimeReply;->failure()Ljava/lang/RuntimeException;

    move-result-object v1

    const/4 v2, 0x6

    const-string v3, "OOSNativePanels"

    invoke-virtual {p2, v2, v3, v0, v1}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 128
    :cond_0
    invoke-virtual {p1}, Ldev/oos/nativepanels/RuntimeReply;->code()I

    move-result p2

    invoke-virtual {p0, p2}, Ldev/oos/nativepanels/PanelRuntime$1;->setResultCode(I)V

    .line 129
    invoke-virtual {p1}, Ldev/oos/nativepanels/RuntimeReply;->report()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Ldev/oos/nativepanels/PanelRuntime$1;->setResultData(Ljava/lang/String;)V

    .line 130
    invoke-virtual {p1}, Ldev/oos/nativepanels/RuntimeReply;->values()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/PanelRuntime$1;->setResultExtras(Landroid/os/Bundle;)V

    return-void
.end method
