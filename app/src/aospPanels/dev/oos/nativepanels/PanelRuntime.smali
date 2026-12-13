.class final Ldev/oos/nativepanels/PanelRuntime;
.super Ljava/lang/Object;
.source "PanelRuntime.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/PanelRuntime$Event;,
        Ldev/oos/nativepanels/PanelRuntime$Work;
    }
.end annotation


# instance fields
.field private app:Landroid/app/Application;

.field bluetoothModel:Ljava/lang/Object;

.field volatile carrierHook:Z

.field final channels:Ldev/oos/nativepanels/ChannelPanel;

.field channelsHook:Z

.field final combinedQs:Ldev/oos/nativepanels/CombinedQs;

.field volatile detailsHook:Z

.field private final failedInGrid:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final flashlight:Ldev/oos/nativepanels/FlashlightPanel;

.field flashlightHook:Z

.field volatile graph:Ljava/lang/Object;

.field private final history:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Ldev/oos/nativepanels/PanelRuntime$Event;",
            ">;"
        }
    .end annotation
.end field

.field final homeBattery:Ldev/oos/nativepanels/HomeBatteryHook;

.field private imeMenu:Ldev/oos/nativepanels/ImeMenuStyle;

.field internetManager:Ljava/lang/Object;

.field private last:Ldev/oos/nativepanels/PanelRuntime$Event;

.field final loader:Ljava/lang/ClassLoader;

.field final main:Landroid/os/Handler;

.field volatile mediaHook:Z

.field private mediaManager:Ljava/lang/Object;

.field final modes:Ldev/oos/nativepanels/ModesPanel;

.field volatile modesHook:Z

.field final module:Lio/github/libxposed/api/XposedModule;

.field final motion:Ldev/oos/nativepanels/PanelMotion;

.field volatile navigationHook:Z

.field private prefs:Landroid/content/SharedPreferences;

.field final privacy:Ldev/oos/nativepanels/PrivacyPanel;

.field privacyHook:Z

.field private registered:Z

.field final settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

.field final snapshots:Ldev/oos/nativepanels/DiagnosticSnapshot;

.field private volatile strings:Landroid/content/res/Resources;

.field final users:Ldev/oos/nativepanels/UserSwitcherPanel;

.field final wifi:Ldev/oos/nativepanels/WifiBridge;

.field volatile wifiHook:Z


# direct methods
.method public static synthetic $r8$lambda$C0XgMqK1yFAoEyDC4dZJEf4Tttg(Ldev/oos/nativepanels/PanelRuntime;ZLjava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->lambda$handleCommand$1(ZLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$FwJEyCOu1C2dzBTzlKjS3rrW5gA(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/PanelRuntime$Work;Ljava/lang/String;Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 0

    invoke-direct/range {p0 .. p6}, Ldev/oos/nativepanels/PanelRuntime;->lambda$redirect$3(Ldev/oos/nativepanels/PanelRuntime$Work;Ljava/lang/String;Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic $r8$lambda$_wqY05GkmGJleTSCnLultoQb48U(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/PanelRuntime;->lambda$failure$6()V

    return-void
.end method

.method public static synthetic $r8$lambda$ak3tbknIS6eUOzXZM7-PQD2hyVE(Ldev/oos/nativepanels/PanelRuntime;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/PanelRuntime;->lambda$redirect$2(Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic $r8$lambda$cNJ-zWp4Fihw3H6XSoJLnggsFIw(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/PanelRuntime;->lambda$recordFailure$7()V

    return-void
.end method

.method public static synthetic $r8$lambda$qiVlwmF1m7thAjdkKTTPYw6AaQc(Ldev/oos/nativepanels/PanelRuntime;I)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->lambda$message$4(I)V

    return-void
.end method

.method public static synthetic $r8$lambda$uvQz6OWrpNaYQo0hBm8JMh5MuGE(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->lambda$failure$5(Ljava/lang/String;)V

    return-void
.end method

.method constructor <init>(Lio/github/libxposed/api/XposedModule;Ljava/lang/ClassLoader;)V
    .locals 3

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    .line 22
    new-instance v0, Ldev/oos/nativepanels/HomeBatteryHook;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/HomeBatteryHook;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->homeBattery:Ldev/oos/nativepanels/HomeBatteryHook;

    .line 23
    new-instance v0, Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    .line 24
    new-instance v0, Ldev/oos/nativepanels/DiagnosticSnapshot;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/DiagnosticSnapshot;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->snapshots:Ldev/oos/nativepanels/DiagnosticSnapshot;

    .line 42
    new-instance v0, Ldev/oos/nativepanels/PanelRuntime$Event;

    sget v1, Ldev/oos/nativepanels/R$string;->not_tested:I

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/PanelRuntime$Event;-><init>(I[Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->last:Ldev/oos/nativepanels/PanelRuntime$Event;

    .line 43
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->history:Ljava/util/ArrayDeque;

    .line 68
    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->failedInGrid:Ljava/util/Set;

    .line 47
    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 48
    iput-object p2, p0, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    .line 49
    new-instance p1, Ldev/oos/nativepanels/CombinedQs;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/CombinedQs;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    .line 50
    new-instance p1, Ldev/oos/nativepanels/WifiBridge;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/WifiBridge;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->wifi:Ldev/oos/nativepanels/WifiBridge;

    .line 51
    new-instance p1, Ldev/oos/nativepanels/PanelMotion;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/PanelMotion;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->motion:Ldev/oos/nativepanels/PanelMotion;

    .line 52
    new-instance p1, Ldev/oos/nativepanels/UserSwitcherPanel;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/UserSwitcherPanel;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->users:Ldev/oos/nativepanels/UserSwitcherPanel;

    .line 53
    new-instance p1, Ldev/oos/nativepanels/ModesPanel;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/ModesPanel;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->modes:Ldev/oos/nativepanels/ModesPanel;

    .line 54
    new-instance p1, Ldev/oos/nativepanels/ChannelPanel;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/ChannelPanel;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->channels:Ldev/oos/nativepanels/ChannelPanel;

    .line 55
    new-instance p1, Ldev/oos/nativepanels/PrivacyPanel;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/PrivacyPanel;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->privacy:Ldev/oos/nativepanels/PrivacyPanel;

    .line 56
    new-instance p1, Ldev/oos/nativepanels/FlashlightPanel;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/FlashlightPanel;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->flashlight:Ldev/oos/nativepanels/FlashlightPanel;

    return-void
.end method

.method private available(Ljava/lang/String;)Z
    .locals 4

    .line 212
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, -0x1

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "bluetooth"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v3, 0x9

    goto/16 :goto_0

    :sswitch_1
    const-string v0, "channels"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v3, 0x8

    goto/16 :goto_0

    :sswitch_2
    const-string v0, "internet"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x7

    goto :goto_0

    :sswitch_3
    const-string v0, "users"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v3, 0x6

    goto :goto_0

    :sswitch_4
    const-string v0, "modes"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :cond_4
    const/4 v3, 0x5

    goto :goto_0

    :sswitch_5
    const-string v0, "media"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_0

    :cond_5
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_6
    const-string v0, "ime"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_0

    :cond_6
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_7
    const-string v0, "privacy"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_0

    :cond_7
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_8
    const-string v0, "flashlight"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_0

    :cond_8
    move v3, v1

    goto :goto_0

    :sswitch_9
    const-string v0, "notification_cards"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_0

    :cond_9
    move v3, v2

    :goto_0
    packed-switch v3, :pswitch_data_0

    return v2

    .line 216
    :pswitch_0
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_a

    iget-boolean p0, p0, Ldev/oos/nativepanels/PanelRuntime;->detailsHook:Z

    if-eqz p0, :cond_a

    return v1

    :cond_a
    return v2

    .line 219
    :pswitch_1
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_b

    iget-boolean p0, p0, Ldev/oos/nativepanels/PanelRuntime;->channelsHook:Z

    if-eqz p0, :cond_b

    return v1

    :cond_b
    return v2

    .line 215
    :pswitch_2
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_d

    iget-boolean p1, p0, Ldev/oos/nativepanels/PanelRuntime;->wifiHook:Z

    if-nez p1, :cond_c

    iget-boolean p0, p0, Ldev/oos/nativepanels/PanelRuntime;->detailsHook:Z

    if-eqz p0, :cond_d

    :cond_c
    return v1

    :cond_d
    return v2

    .line 222
    :pswitch_3
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_e

    iget-boolean p1, p0, Ldev/oos/nativepanels/PanelRuntime;->detailsHook:Z

    if-eqz p1, :cond_e

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->users:Ldev/oos/nativepanels/UserSwitcherPanel;

    iget-boolean p0, p0, Ldev/oos/nativepanels/UserSwitcherPanel;->ready:Z

    if-eqz p0, :cond_e

    return v1

    :cond_e
    return v2

    .line 218
    :pswitch_4
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_f

    iget-boolean p0, p0, Ldev/oos/nativepanels/PanelRuntime;->modesHook:Z

    if-eqz p0, :cond_f

    return v1

    :cond_f
    return v2

    .line 217
    :pswitch_5
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_10

    iget-boolean p0, p0, Ldev/oos/nativepanels/PanelRuntime;->mediaHook:Z

    if-eqz p0, :cond_10

    return v1

    :cond_10
    return v2

    .line 214
    :pswitch_6
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->imeMenu:Ldev/oos/nativepanels/ImeMenuStyle;

    if-eqz p0, :cond_11

    return v1

    :cond_11
    return v2

    .line 221
    :pswitch_7
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_12

    iget-boolean p0, p0, Ldev/oos/nativepanels/PanelRuntime;->privacyHook:Z

    if-eqz p0, :cond_12

    return v1

    :cond_12
    return v2

    .line 220
    :pswitch_8
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz p1, :cond_13

    iget-boolean p0, p0, Ldev/oos/nativepanels/PanelRuntime;->flashlightHook:Z

    if-eqz p0, :cond_13

    return v1

    :cond_13
    return v2

    .line 213
    :pswitch_9
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p1, p1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object p1, p1, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {p1}, Ldev/oos/nativepanels/NotificationCards;->isReady()Z

    move-result p1

    if-eqz p1, :cond_14

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget p0, p0, Ldev/oos/nativepanels/CombinedQs;->status:I

    sget p1, Ldev/oos/nativepanels/R$string;->combined_selected:I

    if-ne p0, p1, :cond_14

    return v1

    :cond_14
    return v2

    :sswitch_data_0
    .sparse-switch
        -0x5975c8f1 -> :sswitch_9
        -0x468444da -> :sswitch_8
        -0x12bedc78 -> :sswitch_7
        0x197c1 -> :sswitch_6
        0x62f6fe4 -> :sswitch_5
        0x633fb30 -> :sswitch_4
        0x6a68e08 -> :sswitch_3
        0x21ffc741 -> :sswitch_2
        0x556423d0 -> :sswitch_1
        0x755ac2ae -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private cleanup(Ljava/lang/String;)V
    .locals 3

    .line 469
    :try_start_0
    const-string v0, "internet"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->internetManager:Ljava/lang/Object;

    if-eqz v0, :cond_1

    .line 470
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const-string v0, "dialog"

    invoke-static {p1, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 471
    instance-of v0, p1, Landroid/app/Dialog;

    if-eqz v0, :cond_0

    check-cast p1, Landroid/app/Dialog;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 472
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->internetManager:Ljava/lang/Object;

    const-string v0, "destroyDialog"

    invoke-static {p1, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void

    .line 473
    :cond_1
    const-string v0, "media"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->mediaManager:Ljava/lang/Object;

    if-eqz v0, :cond_2

    .line 474
    const-string p1, "dismiss"

    invoke-static {v0, p1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void

    .line 475
    :cond_2
    const-string v0, "bluetooth"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->bluetoothModel:Ljava/lang/Object;

    if-eqz v0, :cond_3

    .line 476
    const-string p1, "cancelJob"

    invoke-static {v0, p1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void

    .line 477
    :cond_3
    const-string v0, "modes"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->modes:Ldev/oos/nativepanels/ModesPanel;

    invoke-virtual {p1}, Ldev/oos/nativepanels/ModesPanel;->dismiss()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 479
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    sget v1, Ldev/oos/nativepanels/R$string;->cleanup_error:I

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {p0, v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x5

    const-string v2, "OOSNativePanels"

    invoke-virtual {v0, v1, v2, p0, p1}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    return-void
.end method

.method private featureName(Ljava/lang/String;)Ldev/oos/nativepanels/PanelRuntime$Event;
    .locals 3

    .line 411
    new-instance p0, Ldev/oos/nativepanels/PanelRuntime$Event;

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, -0x1

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "bluetooth"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v2, 0x9

    goto/16 :goto_0

    :sswitch_1
    const-string v0, "channels"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v2, 0x8

    goto/16 :goto_0

    :sswitch_2
    const-string v0, "internet"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x7

    goto :goto_0

    :sswitch_3
    const-string v0, "users"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v2, 0x6

    goto :goto_0

    :sswitch_4
    const-string v0, "modes"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :cond_4
    const/4 v2, 0x5

    goto :goto_0

    :sswitch_5
    const-string v0, "media"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_0

    :cond_5
    const/4 v2, 0x4

    goto :goto_0

    :sswitch_6
    const-string v0, "ime"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_0

    :cond_6
    const/4 v2, 0x3

    goto :goto_0

    :sswitch_7
    const-string v0, "privacy"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_0

    :cond_7
    const/4 v2, 0x2

    goto :goto_0

    :sswitch_8
    const-string v0, "flashlight"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_0

    :cond_8
    const/4 v2, 0x1

    goto :goto_0

    :sswitch_9
    const-string v0, "notification_cards"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_0

    :cond_9
    move v2, v1

    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 422
    sget p1, Ldev/oos/nativepanels/R$string;->unknown_panel:I

    goto :goto_1

    .line 414
    :pswitch_0
    sget p1, Ldev/oos/nativepanels/R$string;->bluetooth:I

    goto :goto_1

    .line 418
    :pswitch_1
    sget p1, Ldev/oos/nativepanels/R$string;->channels:I

    goto :goto_1

    .line 412
    :pswitch_2
    sget p1, Ldev/oos/nativepanels/R$string;->internet:I

    goto :goto_1

    .line 416
    :pswitch_3
    sget p1, Ldev/oos/nativepanels/R$string;->users:I

    goto :goto_1

    .line 413
    :pswitch_4
    sget p1, Ldev/oos/nativepanels/R$string;->modes:I

    goto :goto_1

    .line 415
    :pswitch_5
    sget p1, Ldev/oos/nativepanels/R$string;->media:I

    goto :goto_1

    .line 421
    :pswitch_6
    sget p1, Ldev/oos/nativepanels/R$string;->ime:I

    goto :goto_1

    .line 417
    :pswitch_7
    sget p1, Ldev/oos/nativepanels/R$string;->privacy:I

    goto :goto_1

    .line 420
    :pswitch_8
    sget p1, Ldev/oos/nativepanels/R$string;->flashlight:I

    goto :goto_1

    .line 419
    :pswitch_9
    sget p1, Ldev/oos/nativepanels/R$string;->notification_cards:I

    .line 422
    :goto_1
    new-array v0, v1, [Ljava/lang/Object;

    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/PanelRuntime$Event;-><init>(I[Ljava/lang/Object;)V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x5975c8f1 -> :sswitch_9
        -0x468444da -> :sswitch_8
        -0x12bedc78 -> :sswitch_7
        0x197c1 -> :sswitch_6
        0x62f6fe4 -> :sswitch_5
        0x633fb30 -> :sswitch_4
        0x6a68e08 -> :sswitch_3
        0x21ffc741 -> :sswitch_2
        0x556423d0 -> :sswitch_1
        0x755ac2ae -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static synthetic lambda$attach$0(Ldev/oos/nativepanels/PanelRuntime;I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 119
    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$failure$5(Ljava/lang/String;)V
    .locals 0

    .line 453
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->cleanup(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$failure$6()V
    .locals 3

    .line 455
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    sget v1, Ldev/oos/nativepanels/R$string;->auto_disabled:I

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {p0, v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x1

    invoke-static {v0, p0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method private synthetic lambda$handleCommand$1(ZLjava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 195
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->status()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    sget v1, Ldev/oos/nativepanels/R$string;->ime_status:I

    if-eqz p1, :cond_0

    .line 196
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget p1, Ldev/oos/nativepanels/R$string;->unreadable:I

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 195
    invoke-virtual {p0, v1, p1}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$message$4(I)V
    .locals 3

    .line 428
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v2}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method private synthetic lambda$recordFailure$7()V
    .locals 1

    .line 464
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->snapshots:Ldev/oos/nativepanels/DiagnosticSnapshot;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    invoke-virtual {v0, p0}, Ldev/oos/nativepanels/DiagnosticSnapshot;->failure(Landroid/content/Context;)V

    return-void
.end method

.method private synthetic lambda$redirect$2(Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 372
    :try_start_0
    invoke-interface {p1, p2, p3}, Lio/github/libxposed/api/XposedInterface$Invoker;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 374
    invoke-virtual {p0, p4, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private synthetic lambda$redirect$3(Ldev/oos/nativepanels/PanelRuntime$Work;Ljava/lang/String;Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 6

    .line 366
    :try_start_0
    invoke-interface {p1}, Ldev/oos/nativepanels/PanelRuntime$Work;->run()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    .line 368
    invoke-virtual {p0, p2, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 369
    new-instance v0, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda5;

    move-object v1, p0

    move-object v5, p2

    move-object v2, p4

    move-object v3, p5

    move-object v4, p6

    invoke-direct/range {v0 .. v5}, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/PanelRuntime;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private declared-synchronized record(Ldev/oos/nativepanels/PanelRuntime$Event;)V
    .locals 2

    monitor-enter p0

    .line 432
    :try_start_0
    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->last:Ldev/oos/nativepanels/PanelRuntime$Event;

    .line 433
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->history:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->size()I

    move-result v0

    const/16 v1, 0x64

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->history:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 434
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->history:Ljava/util/ArrayDeque;

    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 435
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method private recordFailure(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 5

    .line 459
    new-instance v0, Ldev/oos/nativepanels/PanelRuntime$Event;

    sget v1, Ldev/oos/nativepanels/R$string;->failure_detail:I

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/PanelRuntime;->featureName(Ljava/lang/String;)Ldev/oos/nativepanels/PanelRuntime$Event;

    move-result-object v2

    .line 460
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    filled-new-array {v2, v3, v4}, [Ljava/lang/Object;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/PanelRuntime$Event;-><init>(I[Ljava/lang/Object;)V

    .line 461
    invoke-static {p2}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Ldev/oos/nativepanels/PanelRuntime$Event;->trace:Ljava/lang/String;

    .line 462
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->record(Ldev/oos/nativepanels/PanelRuntime$Event;)V

    .line 463
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v1, "OOSNativePanels"

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const/4 v2, 0x6

    invoke-virtual {v0, v2, v1, p1, p2}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 464
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    if-eqz p1, :cond_0

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance p2, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda4;

    invoke-direct {p2, p0}, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method private refreshCommandResources(Landroid/app/Application;Ljava/lang/String;)V
    .locals 2

    if-eqz p2, :cond_1

    .line 200
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 203
    :cond_0
    :try_start_0
    const-string v0, "dev.oos.nativepanels"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/app/Application;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v0

    .line 205
    invoke-static {p2}, Landroid/os/LocaleList;->forLanguageTags(Ljava/lang/String;)Landroid/os/LocaleList;

    move-result-object p2

    invoke-virtual {p1}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object p1

    .line 204
    invoke-static {p2, p1}, Ldev/oos/nativepanels/PanelLanguages;->resolve(Landroid/os/LocaleList;Landroid/os/LocaleList;)Landroid/os/LocaleList;

    move-result-object p1

    invoke-static {v0, p1}, Ldev/oos/nativepanels/PanelLanguages;->withLocales(Landroid/content/Context;Landroid/os/LocaleList;)Landroid/content/Context;

    move-result-object p1

    .line 205
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->strings:Landroid/content/res/Resources;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 207
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string p2, "OOSNativePanels"

    const-string v0, "Could not refresh module strings"

    const/4 v1, 0x5

    invoke-virtual {p0, v1, p2, v0, p1}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private saved(Ljava/lang/String;)Z
    .locals 0

    invoke-static {p1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isPanelFeatureEnabled(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method



# virtual methods
.method declared-synchronized attach(Landroid/app/Application;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Ldev/oos/nativepanels/PanelRuntime;->registered:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    invoke-virtual {p1}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->strings:Landroid/content/res/Resources;

    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    invoke-static {p1, v0}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->resolveSysUiGraph(Landroid/app/Application;Ljava/lang/ClassLoader;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p0, Ldev/oos/nativepanels/PanelRuntime;->registered:Z

    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v1, v0, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p0, v0, v1, p1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->onRuntimeAttached(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroid/app/Application;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method


.method currentUser()Landroid/os/UserHandle;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 275
    const-string v0, "provideUserTrackerProvider"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    const-string v0, "getUserHandle"

    invoke-static {p0, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/os/UserHandle;

    return-object p0
.end method

.method enabled(Ljava/lang/String;)Z
    .locals 1

    .line 64
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->hasCombinedGrid()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Ldev/oos/nativepanels/Protocol;->oosPanel(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->failedInGrid:Ljava/util/Set;

    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0

    .line 65
    :cond_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->saved(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method failure(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    instance-of v0, p2, Ljava/lang/reflect/InvocationTargetException;

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    :cond_0
    invoke-static {p1, p2}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->onPanelWarning(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    if-ne p2, v0, :cond_1

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->cleanup(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object p2, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance v0, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda1;

    invoke-direct {v0, p0, p1}, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method


.method handleCommand(Landroid/content/Intent;)Ldev/oos/nativepanels/RuntimeReply;
    .locals 10

    .line 141
    const-string v0, "set"

    const-string v1, "ime"

    .line 142
    iget-object v2, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    const-string v3, "locales"

    invoke-virtual {p1, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->refreshCommandResources(Landroid/app/Application;Ljava/lang/String;)V

    .line 143
    const-string v2, "command"

    invoke-virtual {p1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 144
    const-string v3, "feature"

    invoke-virtual {p1, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    .line 146
    :try_start_0
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    .line 147
    invoke-static {v3}, Ldev/oos/nativepanels/Protocol;->isFeature(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_4

    .line 148
    const-string v7, "enabled"

    invoke-virtual {p1, v7, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 149
    invoke-direct {p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->available(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_0

    const/4 p1, -0x2

    goto/16 :goto_4

    .line 151
    :cond_0
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    .line 152
    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v7

    if-nez v7, :cond_2

    .line 153
    iget-object v7, p0, Ldev/oos/nativepanels/PanelRuntime;->imeMenu:Ldev/oos/nativepanels/ImeMenuStyle;

    invoke-virtual {v7, p1}, Ldev/oos/nativepanels/ImeMenuStyle;->setEnabled(Z)V

    if-eqz p1, :cond_1

    .line 154
    sget p1, Ldev/oos/nativepanels/R$string;->ime_on:I

    goto :goto_0

    :cond_1
    sget p1, Ldev/oos/nativepanels/R$string;->ime_off:I

    :goto_0
    new-array v7, v5, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v7}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    goto :goto_1

    .line 152
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    sget v7, Ldev/oos/nativepanels/R$string;->unlock:I

    new-array v8, v5, [Ljava/lang/Object;

    invoke-virtual {p0, v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {p1, v7}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 156
    :cond_3
    iget-object v7, p0, Ldev/oos/nativepanels/PanelRuntime;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    invoke-interface {v7, v3, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 157
    sget v7, Ldev/oos/nativepanels/R$string;->hook_state:I

    invoke-direct {p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->featureName(Ljava/lang/String;)Ldev/oos/nativepanels/PanelRuntime$Event;

    move-result-object v8

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    filled-new-array {v8, p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, v7, p1}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    :goto_1
    move p1, v6

    goto/16 :goto_4

    .line 147
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    sget v7, Ldev/oos/nativepanels/R$string;->unknown_panel:I

    new-array v8, v5, [Ljava/lang/Object;

    invoke-virtual {p0, v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 159
    :cond_5
    const-string p1, "test"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_e

    .line 160
    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result p1

    if-nez p1, :cond_d

    .line 161
    const-string p1, "internet"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/PanelRuntime;->showInternet(Ljava/lang/Object;)V

    goto/16 :goto_2

    .line 162
    :cond_6
    const-string p1, "bluetooth"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/PanelRuntime;->showBluetooth(Ljava/lang/Object;)V

    goto :goto_2

    .line 163
    :cond_7
    const-string p1, "media"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->testMedia()V

    goto :goto_2

    .line 164
    :cond_8
    const-string p1, "modes"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->modes:Ldev/oos/nativepanels/ModesPanel;

    invoke-virtual {p1, v4}, Ldev/oos/nativepanels/ModesPanel;->show(Ljava/lang/Object;)V

    goto :goto_2

    .line 165
    :cond_9
    const-string p1, "flashlight"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->flashlight:Ldev/oos/nativepanels/FlashlightPanel;

    invoke-virtual {p1}, Ldev/oos/nativepanels/FlashlightPanel;->test()V

    goto :goto_2

    .line 166
    :cond_a
    const-string p1, "users"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->users:Ldev/oos/nativepanels/UserSwitcherPanel;

    invoke-virtual {p1}, Ldev/oos/nativepanels/UserSwitcherPanel;->preview()V

    goto :goto_2

    .line 167
    :cond_b
    const-string p1, "privacy"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->privacy:Ldev/oos/nativepanels/PrivacyPanel;

    invoke-virtual {p1, v4, v6}, Ldev/oos/nativepanels/PrivacyPanel;->show(Landroid/view/View;Z)V

    goto :goto_2

    .line 168
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    sget v7, Ldev/oos/nativepanels/R$string;->unknown_panel:I

    new-array v8, v5, [Ljava/lang/Object;

    invoke-virtual {p0, v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 160
    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    sget v7, Ldev/oos/nativepanels/R$string;->unlock:I

    new-array v8, v5, [Ljava/lang/Object;

    invoke-virtual {p0, v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {p1, v7}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 169
    :cond_e
    const-string p1, "status"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_f

    :goto_2
    goto/16 :goto_1

    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    sget v7, Ldev/oos/nativepanels/R$string;->unknown_command:I

    new-array v8, v5, [Ljava/lang/Object;

    invoke-virtual {p0, v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception p1

    .line 171
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_10

    sget v0, Ldev/oos/nativepanels/R$string;->ime_problem:I

    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    goto :goto_3

    .line 172
    :cond_10
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-direct {p0, v3, p1}, Ldev/oos/nativepanels/PanelRuntime;->recordFailure(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    .line 173
    :cond_11
    invoke-virtual {p0, v3, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    const/4 p1, -0x1

    .line 179
    :goto_4
    :try_start_1
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->imeMenu:Ldev/oos/nativepanels/ImeMenuStyle;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ImeMenuStyle;->read()Ljava/lang/String;

    move-result-object v4
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    move v0, v6

    goto :goto_5

    :catch_0
    move-exception v0

    .line 182
    sget v2, Ldev/oos/nativepanels/R$string;->ime_read_error:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v2, v0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    move v0, v5

    .line 184
    :goto_5
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 185
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 186
    const-string v7, "systemUiRevision"

    const-string v8, "9f858ebf3066fe363b8904e8b7749056dcb75862d2f878aeabc7469844735259"

    invoke-virtual {v2, v7, v8}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    iget-object v7, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz v7, :cond_12

    goto :goto_6

    :cond_12
    move v6, v5

    :goto_6
    const-string v7, "ready"

    invoke-virtual {v2, v7, v6}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 188
    sget-object v6, Ldev/oos/nativepanels/Protocol;->KEYS:[Ljava/lang/String;

    array-length v7, v6

    :goto_7
    if-ge v5, v7, :cond_15

    aget-object v8, v6, v5

    .line 189
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_13

    const-string v9, "1"

    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    goto :goto_8

    :cond_13
    invoke-direct {p0, v8}, Ldev/oos/nativepanels/PanelRuntime;->saved(Ljava/lang/String;)Z

    move-result v9

    :goto_8
    invoke-virtual {v2, v8, v9}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 190
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_14

    move v9, v0

    goto :goto_9

    :cond_14
    invoke-direct {p0, v8}, Ldev/oos/nativepanels/PanelRuntime;->available(Ljava/lang/String;)Z

    move-result v9

    :goto_9
    invoke-virtual {v3, v8, v9}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_7

    .line 192
    :cond_15
    const-string v1, "availableFeatures"

    invoke-virtual {v2, v1, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 195
    new-instance v1, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0, v0, v4}, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/PanelRuntime;ZLjava/lang/String;)V

    invoke-static {p1, v2, v1}, Ldev/oos/nativepanels/RuntimeReply;->withReport(ILandroid/os/Bundle;Ljava/util/function/Supplier;)Ldev/oos/nativepanels/RuntimeReply;

    move-result-object p0

    return-object p0
.end method

.method locked()Z
    .locals 2

    .line 74
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    const/4 v0, 0x1

    if-nez p0, :cond_0

    return v0

    .line 75
    :cond_0
    const-class v1, Landroid/app/KeyguardManager;

    invoke-virtual {p0, v1}, Landroid/app/Application;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/KeyguardManager;

    if-eqz p0, :cond_1

    .line 76
    invoke-virtual {p0}, Landroid/app/KeyguardManager;->isKeyguardLocked()Z

    move-result p0

    if-eqz p0, :cond_1

    return v0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method message(I)V
    .locals 0

    return-void
.end method


.method varargs note(I[Ljava/lang/Object;)V
    .locals 1

    .line 438
    new-instance v0, Ldev/oos/nativepanels/PanelRuntime$Event;

    invoke-direct {v0, p1, p2}, Ldev/oos/nativepanels/PanelRuntime$Event;-><init>(I[Ljava/lang/Object;)V

    .line 439
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->record(Ldev/oos/nativepanels/PanelRuntime$Event;)V

    return-void
.end method

.method provider(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 228
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz v0, :cond_0

    .line 230
    invoke-static {v0, p1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    .line 231
    const-string p1, "get"

    invoke-static {p0, p1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 229
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    sget v0, Ldev/oos/nativepanels/R$string;->graph_missing:I

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 348
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 350
    :try_start_0
    invoke-interface {p4}, Ldev/oos/nativepanels/PanelRuntime$Work;->run()Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception v0

    move-object p3, v0

    .line 352
    invoke-virtual {p0, p2, p3}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 353
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 357
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getExecutable()Ljava/lang/reflect/Executable;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Method;

    .line 358
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v7

    .line 359
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArgs()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object v8

    .line 360
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    if-nez p1, :cond_1

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    goto :goto_0

    :cond_1
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {p1, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    :goto_0
    move-object v5, p1

    .line 361
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    .line 362
    invoke-virtual {p1, v0}, Lio/github/libxposed/api/XposedModule;->getInvoker(Ljava/lang/reflect/Method;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object p1

    sget-object v0, Lio/github/libxposed/api/XposedInterface$Invoker$Type;->ORIGIN:Lio/github/libxposed/api/XposedInterface$Invoker$Type$Origin;

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Invoker;->setType(Lio/github/libxposed/api/XposedInterface$Invoker$Type;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v6

    .line 363
    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance v1, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda7;

    move-object v2, p0

    move-object v4, p2

    move-object v3, p4

    invoke-direct/range {v1 .. v8}, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/PanelRuntime$Work;Ljava/lang/String;Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Object;[Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-object p3
.end method

.method showBluetooth(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 257
    const-string v0, "bluetoothControllerImplProvider"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 258
    const-string v1, "canConfigBluetooth"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 260
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->bluetoothModel:Ljava/lang/Object;

    if-nez v0, :cond_0

    .line 261
    const-string v0, "bluetoothDetailsContentViewModelProvider"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 262
    invoke-static {p0, v0}, Ldev/oos/nativepanels/SafeScope;->copyBluetoothModel(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->bluetoothModel:Ljava/lang/Object;

    .line 264
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->bluetoothModel:Ljava/lang/Object;

    .line 266
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Class;

    const-string v3, "com.android.systemui.animation.Expandable"

    .line 268
    invoke-virtual {p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    aput-object v3, v2, v1

    .line 265
    const-string v3, "showDialog"

    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/PanelRuntime;->bluetoothModel:Ljava/lang/Object;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 264
    invoke-static {v0, v2, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    sget p1, Ldev/oos/nativepanels/R$string;->bt_open:I

    new-array v0, v1, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void

    .line 259
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    sget v0, Ldev/oos/nativepanels/R$string;->bt_denied:I

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method showInternet(Ljava/lang/Object;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 235
    const-string v0, "provideAccessPointControllerImplProvider"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 236
    const-string v1, "canConfigMobileData"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 237
    const-string v2, "canConfigWifi"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 238
    const-string v2, "internetDialogManagerProvider"

    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    .line 239
    iput-object v2, p0, Ldev/oos/nativepanels/PanelRuntime;->internetManager:Ljava/lang/Object;

    .line 242
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x4

    new-array v4, v4, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v7, 0x1

    aput-object v5, v4, v7

    const/4 v5, 0x2

    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v8, v4, v5

    const-string v5, "com.android.systemui.animation.Expandable"

    .line 247
    invoke-virtual {p0, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const/4 v8, 0x3

    aput-object v5, v4, v8

    .line 241
    const-string v5, "create"

    invoke-static {v3, v5, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 249
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 250
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 251
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    filled-new-array {v1, v0, v4, p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 240
    invoke-static {v3, v2, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    sget p1, Ldev/oos/nativepanels/R$string;->internet_open:I

    new-array v0, v6, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void
.end method

.method showMedia(Ljava/lang/Object;Ljava/lang/String;Landroid/media/session/MediaSession$Token;ZLandroid/view/View;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 315
    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->mediaManager:Ljava/lang/Object;

    .line 316
    const-string v0, "com.android.systemui.media.dialog.MediaSwitchingType"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 317
    const-string v1, "OUTPUT"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    .line 320
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const/16 v2, 0x8

    new-array v2, v2, [Ljava/lang/Class;

    const-class v3, Landroid/os/UserHandle;

    const/4 v11, 0x0

    .line 335
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    .line 320
    aput-object v3, v2, v11

    const/4 v3, 0x1

    const-class v4, Ljava/lang/String;

    aput-object v4, v2, v3

    const/4 v3, 0x2

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v2, v3

    const-string v3, "com.android.systemui.animation.DialogTransitionAnimator$Controller"

    .line 325
    invoke-virtual {p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x3

    aput-object v3, v2, v4

    const/4 v3, 0x4

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v2, v3

    const/4 v3, 0x5

    const-class v4, Landroid/media/session/MediaSession$Token;

    aput-object v4, v2, v3

    const/4 v3, 0x6

    aput-object v0, v2, v3

    const/4 v0, 0x7

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v0

    .line 319
    const-string v0, "createAndShow"

    invoke-static {v1, v0, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 331
    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v3

    .line 333
    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    iget-object v1, p0, Ldev/oos/nativepanels/PanelRuntime;->motion:Ldev/oos/nativepanels/PanelMotion;

    move-object/from16 v2, p5

    .line 334
    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelMotion;->mediaController(Landroid/view/View;)Ljava/lang/Object;

    move-result-object v6

    move-object v10, v7

    move-object v4, p2

    move-object v8, p3

    .line 338
    filled-new-array/range {v3 .. v10}, [Ljava/lang/Object;

    move-result-object p2

    .line 318
    invoke-static {v0, p1, p2}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    sget p1, Ldev/oos/nativepanels/R$string;->media_open:I

    new-array p2, v11, [Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void
.end method

.method declared-synchronized status()Ljava/lang/String;
    .locals 18

    move-object/from16 v1, p0

    monitor-enter p0

    .line 484
    :try_start_0
    iget-object v0, v1, Ldev/oos/nativepanels/PanelRuntime;->strings:Landroid/content/res/Resources;

    .line 485
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 486
    iget-object v3, v1, Ldev/oos/nativepanels/PanelRuntime;->history:Ljava/util/ArrayDeque;

    invoke-virtual {v3}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ldev/oos/nativepanels/PanelRuntime$Event;

    .line 487
    invoke-virtual {v4, v0}, Ldev/oos/nativepanels/PanelRuntime$Event;->format(Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const/16 v7, 0xa

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 488
    iget-object v6, v4, Ldev/oos/nativepanels/PanelRuntime$Event;->trace:Ljava/lang/String;

    if-eqz v6, :cond_1

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime$Event;->trace:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 489
    :cond_1
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    const/16 v6, 0x4e20

    if-le v4, v6, :cond_0

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    add-int/lit16 v4, v4, -0x3e80

    invoke-virtual {v2, v5, v4}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 491
    :cond_2
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget v4, Ldev/oos/nativepanels/R$string;->app_name:I

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "0.6.85"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\n"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    sget v4, Ldev/oos/nativepanels/R$string;->status_header:I

    .line 492
    iget-object v6, v1, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-nez v6, :cond_3

    sget v6, Ldev/oos/nativepanels/R$string;->missing:I

    goto :goto_1

    :cond_3
    sget v6, Ldev/oos/nativepanels/R$string;->available:I

    :goto_1
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v0, v4, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\n"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    new-instance v4, Ldev/oos/nativepanels/PanelRuntime$Event;

    sget v6, Ldev/oos/nativepanels/R$string;->status_hooks:I

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->wifiHook:Z

    .line 493
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->detailsHook:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->mediaHook:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->navigationHook:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->carrierHook:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->modesHook:Z

    .line 494
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v13

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->channelsHook:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v14

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->flashlightHook:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->privacyHook:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v16

    iget-boolean v7, v1, Ldev/oos/nativepanels/PanelRuntime;->detailsHook:Z

    if-eqz v7, :cond_4

    iget-object v7, v1, Ldev/oos/nativepanels/PanelRuntime;->users:Ldev/oos/nativepanels/UserSwitcherPanel;

    iget-boolean v7, v7, Ldev/oos/nativepanels/UserSwitcherPanel;->ready:Z

    if-eqz v7, :cond_4

    const/4 v5, 0x1

    :cond_4
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v17

    filled-new-array/range {v8 .. v17}, [Ljava/lang/Object;

    move-result-object v5

    invoke-direct {v4, v6, v5}, Ldev/oos/nativepanels/PanelRuntime$Event;-><init>(I[Ljava/lang/Object;)V

    invoke-virtual {v4, v0}, Ldev/oos/nativepanels/PanelRuntime$Event;->format(Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\n"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    sget v4, Ldev/oos/nativepanels/R$string;->combined_qs:I

    .line 495
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " \u00b7 "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget v4, v4, Ldev/oos/nativepanels/CombinedQs;->status:I

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\n"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 496
    iget-object v4, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget v4, v4, Ldev/oos/nativepanels/CombinedQs;->status:I

    sget v5, Ldev/oos/nativepanels/R$string;->combined_selected:I

    if-ne v4, v5, :cond_5

    .line 497
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

    .line 496
    invoke-virtual {v5}, Ldev/oos/nativepanels/CombinedQsExpansion;->report()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 497
    invoke-virtual {v5}, Ldev/oos/nativepanels/ShadeLayout;->report()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "\n"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->editor:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-virtual {v5}, Ldev/oos/nativepanels/CombinedEditorTiles;->report()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "\n"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    :cond_5
    const-string v4, ""

    :goto_2
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, v1, Ldev/oos/nativepanels/PanelRuntime;->homeBattery:Ldev/oos/nativepanels/HomeBatteryHook;

    .line 498
    invoke-virtual {v4}, Ldev/oos/nativepanels/HomeBatteryHook;->report()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\n"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 499
    iget-object v4, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v4, v4, Ldev/oos/nativepanels/CombinedQs;->error:Ljava/lang/String;

    if-nez v4, :cond_6

    const-string v4, ""

    goto :goto_3

    :cond_6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v5, v5, Ldev/oos/nativepanels/CombinedQs;->error:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "\n"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_3
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    sget v4, Ldev/oos/nativepanels/R$string;->last_result:I

    iget-object v5, v1, Ldev/oos/nativepanels/PanelRuntime;->last:Ldev/oos/nativepanels/PanelRuntime$Event;

    .line 500
    invoke-virtual {v5, v0}, Ldev/oos/nativepanels/PanelRuntime$Event;->format(Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, "\n\n"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 491
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method testMedia()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 279
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime;->app:Landroid/app/Application;

    const-class v1, Landroid/media/session/MediaSessionManager;

    invoke-virtual {v0, v1}, Landroid/app/Application;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/session/MediaSessionManager;

    .line 282
    const-class v1, Landroid/media/session/MediaSessionManager;

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Class;

    const/4 v3, 0x0

    const-class v4, Landroid/content/ComponentName;

    aput-object v4, v2, v3

    const/4 v3, 0x1

    const-class v4, Landroid/os/UserHandle;

    aput-object v4, v2, v3

    .line 285
    const-string v3, "getActiveSessionsForUser"

    invoke-static {v1, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 292
    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v2

    const/4 v3, 0x0

    filled-new-array {v3, v2}, [Ljava/lang/Object;

    move-result-object v2

    .line 284
    invoke-static {v1, v0, v2}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 295
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v1, v3

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/media/session/MediaController;

    if-nez v1, :cond_1

    move-object v1, v2

    .line 297
    :cond_1
    invoke-virtual {v2}, Landroid/media/session/MediaController;->getPlaybackState()Landroid/media/session/PlaybackState;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 298
    invoke-virtual {v4}, Landroid/media/session/PlaybackState;->getState()I

    move-result v4

    const/4 v5, 0x3

    if-ne v4, v5, :cond_0

    move-object v1, v2

    .line 303
    :cond_2
    const-string v0, "mediaOutputDialogManagerProvider"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_3

    move-object v6, v3

    goto :goto_0

    .line 306
    :cond_3
    invoke-virtual {v1}, Landroid/media/session/MediaController;->getPackageName()Ljava/lang/String;

    move-result-object v0

    move-object v6, v0

    :goto_0
    if-nez v1, :cond_4

    goto :goto_1

    .line 307
    :cond_4
    invoke-virtual {v1}, Landroid/media/session/MediaController;->getSessionToken()Landroid/media/session/MediaSession$Token;

    move-result-object v3

    :goto_1
    move-object v7, v3

    const/4 v8, 0x1

    const/4 v9, 0x0

    move-object v4, p0

    .line 304
    invoke-virtual/range {v4 .. v9}, Ldev/oos/nativepanels/PanelRuntime;->showMedia(Ljava/lang/Object;Ljava/lang/String;Landroid/media/session/MediaSession$Token;ZLandroid/view/View;)V

    return-void
.end method

.method varargs text(I[Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    const-string p0, "ColorOSNative-Panels"

    return-object p0
.end method


.method type(Ljava/lang/String;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 60
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    invoke-static {p1, v0, p0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p0

    return-object p0
.end method
