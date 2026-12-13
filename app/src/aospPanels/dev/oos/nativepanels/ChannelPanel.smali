.class final Ldev/oos/nativepanels/ChannelPanel;
.super Ljava/lang/Object;
.source "ChannelPanel.java"


# static fields
.field private static final MENU:Ljava/lang/String; = "com.oplus.systemui.notification.row.menupanel.OplusNotificationPopupMenuImpl"

.field private static final ROW:Ljava/lang/String; = "com.android.systemui.statusbar.notification.row."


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

.field private final r:Ldev/oos/nativepanels/PanelRuntime;


# direct methods
.method public static synthetic $r8$lambda$UvU1fWimDwt0p4eiQOEPZIkYEKA(Ldev/oos/nativepanels/ChannelPanel;Landroid/content/Context;ILjava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/String;Landroid/view/View;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p9}, Ldev/oos/nativepanels/ChannelPanel;->lambda$show$1(Landroid/content/Context;ILjava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/String;Landroid/view/View;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$jmdmfY5dQqIeBuS11glLo_M5wfA(Ldev/oos/nativepanels/ChannelPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ChannelPanel;->lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 2

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ChannelPanel;->active:Ljava/lang/ref/WeakReference;

    .line 28
    iput-object p1, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private synthetic lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x2

    .line 37
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "channels"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 40
    :try_start_0
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ChannelPanel;->show(Landroid/view/View;)Z

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p0, :cond_1

    .line 45
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x3

    .line 47
    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    const-string p1, "invoke"

    invoke-static {p0, p1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :catchall_0
    move-exception v0

    .line 42
    iget-object p0, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {p0, v1, v0}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 37
    :cond_2
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$show$1(Landroid/content/Context;ILjava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/String;Landroid/view/View;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 91
    invoke-virtual {p8}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "hashCode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1
    const-string v1, "equals"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_2
    const-string v1, "onClick"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    move v4, v2

    goto :goto_0

    :sswitch_3
    const-string v1, "toString"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    move v4, v3

    :goto_0
    packed-switch v4, :pswitch_data_0

    .line 105
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual {p8}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 102
    :pswitch_0
    invoke-static {p7}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 103
    :pswitch_1
    aget-object p0, p9, v3

    if-ne p7, p0, :cond_4

    goto :goto_1

    :cond_4
    move v2, v3

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 93
    :pswitch_2
    iget-object p7, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {p7}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result p7

    if-nez p7, :cond_5

    const-class p7, Landroid/app/KeyguardManager;

    invoke-virtual {p1, p7}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/KeyguardManager;

    invoke-virtual {p1}, Landroid/app/KeyguardManager;->isDeviceLocked()Z

    move-result p1

    if-nez p1, :cond_5

    aget-object p1, p9, v2

    check-cast p1, Ljava/lang/Integer;

    .line 94
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-ne p1, p2, :cond_5

    .line 96
    :try_start_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aget-object p2, p9, v3

    filled-new-array {p5, p1, p2, p6}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p3, p4, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 98
    iget-object p0, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string p2, "channels"

    invoke-virtual {p0, p2, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    :goto_2
    const/4 p0, 0x0

    return-object p0

    .line 104
    :pswitch_3
    const-string p0, "Notification channel settings"

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x69e9ad94 -> :sswitch_3
        -0x50946517 -> :sswitch_2
        -0x4d378041 -> :sswitch_1
        0x8cdac1b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private show(Landroid/view/View;)Z
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v7, p1

    .line 53
    invoke-virtual {v7}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    const/4 v8, 0x0

    if-eqz v0, :cond_a

    const-string v0, "mShowingPublic"

    invoke-static {v7, v0}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "isSummaryWithChildren"

    .line 54
    invoke-static {v7, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_4

    .line 55
    :cond_0
    const-string v0, "getEntry"

    invoke-static {v7, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 56
    const-string v2, "mBlockable"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_3

    .line 57
    :cond_1
    const-string v2, "getSbn"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/service/notification/StatusBarNotification;

    .line 58
    const-string v3, "getChannel"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Landroid/app/NotificationChannel;

    if-eqz v2, :cond_8

    if-nez v12, :cond_2

    goto/16 :goto_2

    .line 60
    :cond_2
    const-string v0, "getUid"

    invoke-static {v2, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v3

    .line 61
    invoke-virtual {v2}, Landroid/service/notification/StatusBarNotification;->getPackageName()Ljava/lang/String;

    move-result-object v6

    .line 62
    invoke-virtual {v2}, Landroid/service/notification/StatusBarNotification;->getUser()Landroid/os/UserHandle;

    move-result-object v0

    if-ltz v3, :cond_7

    .line 63
    invoke-static {v3}, Landroid/os/UserHandle;->getUserHandleForUid(I)Landroid/os/UserHandle;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/os/UserHandle;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    goto/16 :goto_1

    .line 64
    :cond_3
    const-class v2, Landroid/content/Context;

    const/4 v9, 0x2

    new-array v4, v9, [Ljava/lang/Class;

    const-class v5, Landroid/os/UserHandle;

    aput-object v5, v4, v8

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v15, 0x1

    aput-object v5, v4, v15

    .line 65
    const-string v5, "createContextAsUser"

    invoke-static {v2, v5, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 66
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v5}, [Ljava/lang/Object;

    move-result-object v0

    .line 64
    invoke-static {v2, v4, v0}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/content/Context;

    .line 67
    const-class v0, Landroid/app/KeyguardManager;

    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/KeyguardManager;

    invoke-virtual {v0}, Landroid/app/KeyguardManager;->isDeviceLocked()Z

    move-result v0

    if-eqz v0, :cond_4

    return v8

    .line 68
    :cond_4
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v10

    .line 71
    :try_start_0
    invoke-virtual {v10, v6, v8}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v11
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 75
    iget v0, v11, Landroid/content/pm/ApplicationInfo;->uid:I

    if-eq v0, v3, :cond_5

    return v8

    .line 76
    :cond_5
    iget-object v0, v1, Ldev/oos/nativepanels/ChannelPanel;->active:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Dialog;

    if-eqz v0, :cond_6

    .line 77
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_6

    return v15

    .line 79
    :cond_6
    iget-object v0, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "channelEditorDialogControllerProvider"

    invoke-virtual {v0, v4}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 80
    iget-object v4, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "com.android.systemui.statusbar.notification.row.ChannelEditorDialog$Builder"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 81
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const/4 v13, 0x3

    new-array v14, v13, [Ljava/lang/Class;

    move/from16 v16, v9

    iget-object v9, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    move/from16 v17, v13

    const-string v13, "com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor"

    .line 82
    invoke-virtual {v9, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v14, v8

    iget-object v9, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v13, "android.app.INotificationManager"

    .line 83
    invoke-virtual {v9, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v14, v15

    aput-object v4, v14, v16

    .line 81
    invoke-virtual {v5, v14}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v5

    const-string v9, "shadeDialogContextInteractor"

    .line 84
    invoke-static {v0, v9}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v9

    const-string v13, "noMan"

    invoke-static {v0, v13}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    new-array v13, v8, [Ljava/lang/Class;

    .line 85
    invoke-virtual {v4, v13}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    new-array v13, v8, [Ljava/lang/Object;

    invoke-virtual {v4, v13}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    filled-new-array {v9, v0, v4}, [Ljava/lang/Object;

    move-result-object v0

    .line 83
    invoke-virtual {v5, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    .line 86
    iget-object v0, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.statusbar.notification.row.NotificationInfo$OnSettingsClickListener"

    invoke-virtual {v0, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v13

    .line 87
    iget-object v0, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "notificationGutsManagerProvider"

    invoke-virtual {v0, v4}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    .line 88
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const/4 v14, 0x4

    new-array v4, v14, [Ljava/lang/Class;

    const-class v18, Ljava/lang/String;

    aput-object v18, v4, v8

    sget-object v18, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v18, v4, v15

    const-class v18, Landroid/app/NotificationChannel;

    aput-object v18, v4, v16

    move/from16 v18, v14

    iget-object v14, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    move/from16 v19, v8

    const-string v8, "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow"

    .line 89
    invoke-virtual {v14, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    aput-object v8, v4, v17

    .line 88
    const-string v8, "startAppNotificationSettingsActivity"

    invoke-static {v0, v8, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 90
    iget-object v0, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v8, v0, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    new-array v14, v15, [Ljava/lang/Class;

    aput-object v13, v14, v19

    new-instance v0, Ldev/oos/nativepanels/ChannelPanel$$ExternalSyntheticLambda1;

    invoke-direct/range {v0 .. v7}, Ldev/oos/nativepanels/ChannelPanel$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/ChannelPanel;Landroid/content/Context;ILjava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/String;Landroid/view/View;)V

    invoke-static {v8, v14, v0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v14

    .line 108
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const/4 v2, 0x6

    new-array v2, v2, [Ljava/lang/Class;

    const-class v4, Ljava/lang/String;

    aput-object v4, v2, v19

    const-class v4, Ljava/lang/String;

    aput-object v4, v2, v15

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v2, v16

    const-class v4, Landroid/app/NotificationChannel;

    aput-object v4, v2, v17

    const-class v4, Landroid/graphics/drawable/Drawable;

    aput-object v4, v2, v18

    const/4 v4, 0x5

    aput-object v13, v2, v4

    const-string v4, "prepareDialogForApp"

    invoke-static {v0, v4, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 110
    invoke-virtual {v11, v10}, Landroid/content/pm/ApplicationInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v11, v10}, Landroid/content/pm/ApplicationInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    move-result-object v13

    move-object v10, v9

    move-object v9, v2

    move-object v2, v10

    move-object v11, v3

    move-object v10, v6

    filled-new-array/range {v9 .. v14}, [Ljava/lang/Object;

    move-result-object v3

    .line 108
    invoke-static {v0, v2, v3}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    const-string v0, "dialog"

    invoke-static {v2, v0}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Dialog;

    .line 112
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 113
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, v1, Ldev/oos/nativepanels/ChannelPanel;->active:Ljava/lang/ref/WeakReference;

    move/from16 v2, v19

    .line 116
    :try_start_1
    invoke-virtual {v7, v2, v15}, Landroid/view/View;->performHapticFeedback(II)Z
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 119
    iget-object v2, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v3, Ldev/oos/nativepanels/R$string;->haptic_error:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    .line 121
    :goto_0
    iget-object v0, v1, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v1, Ldev/oos/nativepanels/R$string;->channels_open:I

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return v15

    :catch_1
    move v2, v8

    return v2

    :cond_7
    :goto_1
    move v2, v8

    return v2

    :cond_8
    :goto_2
    move v2, v8

    return v2

    :cond_9
    :goto_3
    move v2, v8

    return v2

    :cond_a
    :goto_4
    move v2, v8

    return v2
.end method


# virtual methods
.method install()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 32
    iget-object v0, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.oplus.systemui.notification.row.menupanel.OplusNotificationPopupMenuImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v2, 0x4

    new-array v2, v2, [Ljava/lang/Class;

    iget-object v3, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow"

    .line 33
    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x0

    aput-object v3, v2, v4

    iget-object v3, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    .line 34
    invoke-virtual {v3, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v3, 0x1

    aput-object v1, v2, v3

    const/4 v1, 0x2

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v2, v1

    iget-object v1, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.oplus.systemui.notification.row.menupanel.OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0"

    invoke-virtual {v1, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v4, 0x3

    aput-object v1, v2, v4

    .line 32
    const-string v1, "$r8$lambda$fNxQdPMIg70ELy1_UZZUEDoi9GI"

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 35
    iget-object v1, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:notification-channel"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 36
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ChannelPanel$$ExternalSyntheticLambda0;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ChannelPanel$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/ChannelPanel;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 49
    iget-object p0, p0, Ldev/oos/nativepanels/ChannelPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iput-boolean v3, p0, Ldev/oos/nativepanels/PanelRuntime;->channelsHook:Z

    return-void
.end method
