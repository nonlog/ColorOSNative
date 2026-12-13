.class final Ldev/oos/nativepanels/WifiBridge;
.super Ljava/lang/Object;
.source "WifiBridge.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/WifiBridge$Session;
    }
.end annotation


# instance fields
.field private final carrierLookup:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ldev/oos/nativepanels/WifiBridge$Session;",
            ">;"
        }
    .end annotation
.end field

.field private final delivering:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field private final sessions:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ldev/oos/nativepanels/WifiBridge$Session;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$7vhkPIeyLeMGU3b4S17sMW1sDjk(Ldev/oos/nativepanels/WifiBridge;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$8Sg88o0SZAVOvdh1xgRPUUVwyeE(Ldev/oos/nativepanels/WifiBridge;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$FfUfCElhUyd8fB1UVpZYEkvHkhM(Ldev/oos/nativepanels/WifiBridge;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$start$7(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic $r8$lambda$NFcms16fJlffp-bA4OTJdkg439Q(Ldev/oos/nativepanels/WifiBridge;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$installCarrierRouting$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$PAcJvLQ4g_vgcTX9G5uesNI8lZ0(Ldev/oos/nativepanels/WifiBridge;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$install$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$hoExhnnKrAGFQRXw0VYRbBAPbqw(Ldev/oos/nativepanels/WifiBridge;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$installCarrierRouting$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$orM1XtA_OPsBifSXcIrXxYW0IpY(Ldev/oos/nativepanels/WifiBridge;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$xCZCPY770WFL6hd0uYFit-Effas(Ldev/oos/nativepanels/WifiBridge;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->lambda$installCarrierRouting$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetdelivering(Ldev/oos/nativepanels/WifiBridge;)Ljava/lang/ThreadLocal;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->delivering:Ljava/lang/ThreadLocal;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetsessions(Ldev/oos/nativepanels/WifiBridge;)Ljava/util/Map;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->sessions:Ljava/util/Map;

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 1

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    .line 14
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->sessions:Ljava/util/Map;

    .line 15
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->delivering:Ljava/lang/ThreadLocal;

    .line 16
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    .line 19
    iput-object p1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private synthetic lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 100
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    .line 101
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    .line 102
    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v2, "mInternetDialogManager"

    .line 103
    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->internetManager:Ljava/lang/Object;

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->internetManager:Ljava/lang/Object;

    if-eqz v1, :cond_0

    .line 105
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    .line 107
    :try_start_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->start(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception p1

    .line 109
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "internet"

    invoke-virtual {p0, v1, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-object v0
.end method

.method private synthetic lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 124
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->sessions:Ljava/util/Map;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->delivering:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    if-eq p0, v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 126
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 135
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->sessions:Ljava/util/Map;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/WifiBridge$Session;

    if-nez p0, :cond_0

    .line 136
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 137
    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/WifiBridge$Session;->schedulePublish()V

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$install$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 148
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "mInternetDetailsContentController"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 150
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 152
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/WifiBridge;->stop(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/WifiBridge;->stop(Ljava/lang/Object;)V

    .line 153
    throw p1
.end method

.method private synthetic lambda$installCarrierRouting$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 35
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->sessions:Ljava/util/Map;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/WifiBridge$Session;

    if-eqz v0, :cond_3

    .line 36
    iget-boolean v1, v0, Ldev/oos/nativepanels/WifiBridge$Session;->closed:Z

    if-nez v1, :cond_3

    iget-object v1, v0, Ldev/oos/nativepanels/WifiBridge$Session;->tracker:Ljava/lang/Object;

    if-nez v1, :cond_0

    goto :goto_1

    .line 38
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/WifiBridge$Session;

    .line 39
    iget-object v2, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {v2, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 42
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_1

    .line 44
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    .line 45
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    if-nez v1, :cond_2

    .line 44
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_0

    .line 45
    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 46
    :goto_0
    throw p1

    .line 37
    :cond_3
    :goto_1
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installCarrierRouting$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 56
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/WifiBridge$Session;

    if-eqz p0, :cond_1

    .line 57
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->accessPointController:Ljava/lang/Object;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 62
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->tracker:Ljava/lang/Object;

    const-string p1, "getMergedCarrierEntry"

    invoke-static {p0, p1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 58
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installCarrierRouting$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 74
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1

    .line 75
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->carrierLookup:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v0, Ldev/oos/nativepanels/R$string;->wifi_pause:I

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    :cond_0
    return-object p1
.end method

.method private synthetic lambda$start$7(Ljava/lang/Object;)V
    .locals 1

    .line 162
    :try_start_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->start(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 164
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v0, "internet"

    invoke-virtual {p0, v0, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private start(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 158
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-eq v0, v1, :cond_0

    .line 159
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance v1, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda7;

    invoke-direct {v1, p0, p1}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/WifiBridge;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 169
    :cond_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->stop(Ljava/lang/Object;)V

    .line 170
    new-instance v0, Ldev/oos/nativepanels/WifiBridge$Session;

    invoke-direct {v0, p0, p1}, Ldev/oos/nativepanels/WifiBridge$Session;-><init>(Ldev/oos/nativepanels/WifiBridge;Ljava/lang/Object;)V

    .line 171
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->sessions:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    :try_start_0
    invoke-virtual {v0}, Ldev/oos/nativepanels/WifiBridge$Session;->start()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 175
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/WifiBridge;->stop(Ljava/lang/Object;)V

    .line 176
    throw v0
.end method

.method private stop(Ljava/lang/Object;)V
    .locals 0

    .line 181
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->sessions:Ljava/util/Map;

    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/WifiBridge$Session;

    if-eqz p0, :cond_0

    .line 182
    invoke-virtual {p0}, Ldev/oos/nativepanels/WifiBridge$Session;->close()V

    :cond_0
    return-void
.end method


# virtual methods
.method install()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 82
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.qs.tiles.dialog.InternetDetailsContentController"

    .line 83
    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 84
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$InternetDialogCallback"

    .line 85
    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x3

    .line 87
    new-array v2, v2, [Ljava/lang/Class;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v4, 0x1

    aput-object v1, v2, v4

    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "kotlinx.coroutines.CoroutineScope"

    .line 93
    invoke-virtual {v1, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v5, 0x2

    aput-object v1, v2, v5

    .line 88
    const-string v1, "onStart"

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 94
    iget-object v2, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 95
    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:wifi-start"

    .line 96
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 97
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda0;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/WifiBridge;)V

    .line 98
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 114
    new-array v1, v4, [Ljava/lang/Class;

    const-class v2, Ljava/util/List;

    aput-object v2, v1, v3

    const-string v2, "onAccessPointsChanged"

    invoke-static {v0, v2, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 115
    iget-object v2, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 116
    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:wifi-results"

    .line 117
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 118
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda1;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/WifiBridge;)V

    .line 119
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 128
    const-string v1, "scanWifiAccessPoints"

    new-array v2, v3, [Ljava/lang/Class;

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 129
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 130
    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:wifi-refresh"

    .line 131
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 132
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/WifiBridge;)V

    .line 133
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 140
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 141
    new-array v1, v4, [Ljava/lang/Class;

    const-class v2, Landroid/app/Dialog;

    aput-object v2, v1, v3

    const-string v2, "onStop"

    invoke-static {v0, v2, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 142
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 143
    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:wifi-stop"

    .line 144
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 145
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/WifiBridge;)V

    .line 146
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method installCarrierRouting()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 23
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.qs.tiles.dialog.InternetDetailsContentController"

    .line 24
    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x3

    .line 26
    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "connectCarrierNetwork"

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const-string v3, "isCarrierNetworkActive"

    const/4 v5, 0x1

    aput-object v3, v2, v5

    const/4 v3, 0x2

    const-string v6, "getCarrierNetworkLevel"

    aput-object v6, v2, v3

    move v3, v4

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v6, v2, v3

    .line 29
    iget-object v7, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v8, v4, [Ljava/lang/Class;

    .line 30
    invoke-static {v0, v6, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    invoke-virtual {v7, v8}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "native-panels:carrier-"

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 31
    invoke-interface {v7, v6}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    sget-object v7, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 32
    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    new-instance v7, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda4;

    invoke-direct {v7, p0}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/WifiBridge;)V

    .line 33
    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.statusbar.connectivity.AccessPointControllerImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 50
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v2, "getMergedCarrierEntry"

    new-array v3, v4, [Ljava/lang/Class;

    .line 51
    invoke-static {v0, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:carrier-entry"

    .line 52
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 53
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda5;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/WifiBridge;)V

    .line 54
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 64
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "android.net.wifi.WifiManager"

    .line 67
    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    new-array v2, v5, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v4

    .line 66
    const-string v3, "startRestrictingAutoJoinToSubscriptionId"

    invoke-static {v1, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:carrier-request"

    .line 70
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 71
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda6;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/WifiBridge$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/WifiBridge;)V

    .line 72
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 78
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge;->r:Ldev/oos/nativepanels/PanelRuntime;

    iput-boolean v5, p0, Ldev/oos/nativepanels/PanelRuntime;->carrierHook:Z

    return-void
.end method
