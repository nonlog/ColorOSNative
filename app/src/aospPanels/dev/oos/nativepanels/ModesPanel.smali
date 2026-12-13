.class final Ldev/oos/nativepanels/ModesPanel;
.super Ljava/lang/Object;
.source "ModesPanel.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/ModesPanel$Result;
    }
.end annotation


# static fields
.field static final DELEGATE:Ljava/lang/String; = "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate"


# instance fields
.field private delegate:Ljava/lang/Object;

.field private ownedDialog:Landroid/app/Dialog;

.field private final r:Ldev/oos/nativepanels/PanelRuntime;


# direct methods
.method public static synthetic $r8$lambda$-cLn7ENnYq0brTRJSHlTjIwtDe8(Ldev/oos/nativepanels/ModesPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ModesPanel;->lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$FVdfK5aQ2H-GLccOUFIEkLhls-s(Ldev/oos/nativepanels/ModesPanel;Ljava/lang/Object;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ModesPanel$Result;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p6}, Ldev/oos/nativepanels/ModesPanel;->lambda$completion$9(Ljava/lang/Object;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ModesPanel$Result;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$N3r8LkyYHuZe6_Pg6XuPWoM5emE(Ldev/oos/nativepanels/ModesPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ModesPanel;->lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$TvP-s03MSZXjwiGJbeQuMTlU7lI(Ldev/oos/nativepanels/ModesPanel;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/ModesPanel;->lambda$install$2()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Vu3O9w3qjcEIQqZdbzDiEcHfeFQ(Ldev/oos/nativepanels/ModesPanel;Ljava/lang/reflect/Method;[Ljava/lang/Object;Ldev/oos/nativepanels/ModesPanel$Result;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/ModesPanel;->lambda$completion$8(Ljava/lang/reflect/Method;[Ljava/lang/Object;Ldev/oos/nativepanels/ModesPanel$Result;)V

    return-void
.end method

.method public static synthetic $r8$lambda$fsBBK2AwH5nbQ_1k59ihflaHtXQ(Ldev/oos/nativepanels/ModesPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ModesPanel;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$h9p6V9lReNJd7xaOmanplS4fzC4(Ldev/oos/nativepanels/ModesPanel;Landroid/os/UserHandle;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    invoke-direct/range {p0 .. p6}, Ldev/oos/nativepanels/ModesPanel;->lambda$toggleFromGrid$7(Landroid/os/UserHandle;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic $r8$lambda$kh_MCS3T7odySUDTTpUhnFBMyL0(Ldev/oos/nativepanels/ModesPanel;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ModesPanel;->lambda$install$4(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$qFUNMYZN1YaWoUNjZ7VnX8gBKrk(Ldev/oos/nativepanels/ModesPanel;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/ModesPanel;->lambda$install$0()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    iput-object p1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private completion(Ljava/lang/Class;Ljava/lang/Object;Ldev/oos/nativepanels/ModesPanel$Result;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            "Ldev/oos/nativepanels/ModesPanel$Result;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 113
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "kotlin.ResultKt"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/Class;

    const-class v3, Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const-string v3, "throwOnFailure"

    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 114
    iget-object v2, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    new-array v1, v1, [Ljava/lang/Class;

    aput-object p1, v1, v4

    new-instance p1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda0;

    invoke-direct {p1, p0, p2, v0, p3}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/ModesPanel;Ljava/lang/Object;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ModesPanel$Result;)V

    invoke-static {v2, v1, p1}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$completion$8(Ljava/lang/reflect/Method;[Ljava/lang/Object;Ldev/oos/nativepanels/ModesPanel$Result;)V
    .locals 3

    const/4 v0, 0x0

    .line 118
    :try_start_0
    aget-object v1, p2, v0

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {p1, v2, v1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    aget-object p1, p2, v0

    invoke-interface {p3, p1}, Ldev/oos/nativepanels/ModesPanel$Result;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 119
    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string p2, "modes"

    invoke-virtual {p0, p2, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private synthetic lambda$completion$9(Ljava/lang/Object;Ljava/lang/reflect/Method;Ldev/oos/nativepanels/ModesPanel$Result;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 114
    invoke-virtual {p5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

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
    const-string v1, "getContext"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1
    const-string v1, "hashCode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_2
    const-string v1, "resumeWith"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_3
    const-string v1, "equals"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    move v4, v2

    goto :goto_0

    :sswitch_4
    const-string v1, "toString"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    move v4, v3

    :goto_0
    packed-switch v4, :pswitch_data_0

    .line 127
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual {p5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_0
    return-object p1

    .line 124
    :pswitch_1
    invoke-static {p4}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 117
    :pswitch_2
    new-instance p1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda5;

    invoke-direct {p1, p0, p2, p6, p3}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/ModesPanel;Ljava/lang/reflect/Method;[Ljava/lang/Object;Ldev/oos/nativepanels/ModesPanel$Result;)V

    .line 121
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p2

    iget-object p3, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p3, p3, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    invoke-virtual {p3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object p3

    if-ne p2, p3, :cond_5

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    goto :goto_1

    :cond_5
    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_1
    const/4 p0, 0x0

    return-object p0

    .line 125
    :pswitch_3
    aget-object p0, p6, v3

    if-ne p4, p0, :cond_6

    goto :goto_2

    :cond_6
    move v2, v3

    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 126
    :pswitch_4
    const-string p0, "ModesTile continuation"

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x69e9ad94 -> :sswitch_4
        -0x4d378041 -> :sswitch_3
        -0x2132f16d -> :sswitch_2
        0x8cdac1b -> :sswitch_1
        0x76847179 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private synthetic lambda$install$0()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 43
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    const-string v1, "dialogEventLogger"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "logDialogSettings"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    invoke-direct {p0}, Ldev/oos/nativepanels/ModesPanel;->openSettings()V

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 37
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ModesPanel;->owns(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 38
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/ModesPanel;)V

    const-string p0, "modes"

    const/4 v2, 0x0

    invoke-virtual {v0, p1, p0, v2, v1}, Ldev/oos/nativepanels/PanelRuntime;->redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 63
    invoke-direct {p0}, Ldev/oos/nativepanels/ModesPanel;->openSettings()V

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 54
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ModesPanel;->owns(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Intent;

    invoke-static {v0}, Ldev/oos/nativepanels/OosModesSettings;->handles(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 56
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/ModesPanel;)V

    const-string p0, "modes"

    const/4 v2, 0x0

    invoke-virtual {v0, p1, p0, v2, v1}, Ldev/oos/nativepanels/PanelRuntime;->redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 55
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$4(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 84
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ModesPanel;->show(Ljava/lang/Object;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 77
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "modes"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 78
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    .line 79
    iget-object v2, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v3, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda6;

    invoke-direct {v3, p0, v0}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/ModesPanel;Ljava/lang/Object;)V

    const/4 p0, 0x0

    invoke-virtual {v2, p1, v1, p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 77
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$toggleFromGrid$6(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    return-void
.end method

.method private synthetic lambda$toggleFromGrid$7(Landroid/os/UserHandle;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 103
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/UserHandle;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 104
    new-instance p1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda2;

    invoke-direct {p1}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda2;-><init>()V

    invoke-direct {p0, p4, p5, p1}, Ldev/oos/nativepanels/ModesPanel;->completion(Ljava/lang/Class;Ljava/lang/Object;Ldev/oos/nativepanels/ModesPanel$Result;)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {p6, p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p2, p3, p0}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method private openSettings()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 152
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    const-string v1, "getContext"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    .line 153
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 154
    invoke-static {}, Ldev/oos/nativepanels/OosModesSettings;->main()Landroid/content/Intent;

    move-result-object v1

    const/high16 v2, 0x10000

    .line 155
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    .line 156
    invoke-static {}, Ldev/oos/nativepanels/OosModesSettings;->explicitMain()Landroid/content/Intent;

    move-result-object v1

    .line 157
    invoke-virtual {v0, v1, v3}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v1, Ldev/oos/nativepanels/R$string;->modes_error:I

    new-array v2, v3, [Ljava/lang/Object;

    invoke-virtual {p0, v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 160
    :cond_1
    :goto_0
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    .line 162
    const-string v2, "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v4, 0x2

    new-array v4, v4, [Ljava/lang/Class;

    iget-object v5, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v5, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    aput-object v2, v4, v3

    const/4 v2, 0x1

    const-class v5, Landroid/content/Intent;

    aput-object v5, v4, v2

    .line 161
    const-string v2, "access$actualLaunchFromDialog"

    invoke-static {v0, v2, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 163
    iget-object v2, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    filled-new-array {v2, v1}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v2, v1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v0, Ldev/oos/nativepanels/R$string;->modes_settings:I

    new-array v1, v3, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void
.end method

.method private owns(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 146
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    if-ne p1, v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->ownedDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    const-string v0, "getCurrentDialog"

    .line 148
    invoke-static {p1, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->ownedDialog:Landroid/app/Dialog;

    if-ne p1, p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method dismiss()V
    .locals 1

    .line 168
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->ownedDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    :cond_0
    const/4 v0, 0x0

    .line 169
    iput-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->ownedDialog:Landroid/app/Dialog;

    return-void
.end method

.method install()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 26
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 27
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    iget-object v4, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "com.android.systemui.statusbar.phone.SystemUIDialog"

    .line 32
    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 29
    const-string v4, "openSettings"

    invoke-static {v0, v4, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 28
    invoke-virtual {v1, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v3, "native-panels:modes-settings"

    .line 33
    invoke-interface {v1, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    sget-object v3, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 34
    invoke-interface {v1, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v3, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda7;

    invoke-direct {v3, p0}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/ModesPanel;)V

    .line 35
    invoke-interface {v1, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 48
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Intent;

    aput-object v4, v3, v5

    .line 49
    const-string v4, "launchFromDialog"

    invoke-static {v0, v4, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:modes-rule-settings"

    .line 50
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 51
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda8;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda8;-><init>(Ldev/oos/nativepanels/ModesPanel;)V

    .line 52
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 67
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.oplus.systemui.qs.tiles.OplusDndTile"

    .line 70
    invoke-virtual {v1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    new-array v3, v2, [Ljava/lang/Class;

    iget-object v4, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "com.android.systemui.animation.Expandable"

    .line 72
    invoke-virtual {v4, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    aput-object v4, v3, v5

    .line 69
    const-string v4, "handleSecondaryClick"

    invoke-static {v1, v4, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:modes-tile"

    .line 73
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 74
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda9;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda9;-><init>(Ldev/oos/nativepanels/ModesPanel;)V

    .line 75
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 88
    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iput-boolean v2, p0, Ldev/oos/nativepanels/PanelRuntime;->modesHook:Z

    return-void
.end method

.method show(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 132
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_3

    .line 134
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "modesDialogDelegateProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    .line 135
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    const-string v1, "getCurrentDialog"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Dialog;

    if-eqz v0, :cond_1

    .line 136
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    if-eqz v0, :cond_2

    goto :goto_0

    .line 139
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    const-string v1, "createDialog"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Dialog;

    .line 140
    :goto_0
    iput-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->ownedDialog:Landroid/app/Dialog;

    .line 141
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->motion:Ldev/oos/nativepanels/PanelMotion;

    iget-object v3, p0, Ldev/oos/nativepanels/ModesPanel;->delegate:Ljava/lang/Object;

    const-string v4, "configure_priority_modes"

    invoke-virtual {v1, v0, p1, v3, v4}, Ldev/oos/nativepanels/PanelMotion;->showFromTile(Landroid/app/Dialog;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget p1, Ldev/oos/nativepanels/R$string;->modes_open:I

    new-array v0, v2, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void

    .line 133
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    iget-object p0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    sget v0, Ldev/oos/nativepanels/R$string;->modes_thread:I

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method toggleFromGrid()V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 93
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v3

    .line 94
    iget-object v0, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "modesTileDataInteractorProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 95
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "modesTileUserActionInteractorProvider"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    .line 96
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "kotlin.coroutines.Continuation"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 97
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 98
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const/4 v4, 0x1

    new-array v7, v4, [Ljava/lang/Class;

    const/4 v8, 0x0

    aput-object v6, v7, v8

    const-string v9, "getCurrentTileModel"

    invoke-static {v2, v9, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 99
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const/4 v7, 0x2

    new-array v7, v7, [Ljava/lang/Class;

    aput-object v1, v7, v8

    aput-object v6, v7, v4

    const-string v1, "handleToggleClick"

    invoke-static {v2, v1, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 100
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "kotlin.coroutines.intrinsics.CoroutineSingletons"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "COROUTINE_SUSPENDED"

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    .line 101
    iget-object v1, p0, Ldev/oos/nativepanels/ModesPanel;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "kotlinx.coroutines.Dispatchers"

    invoke-virtual {v1, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v7, "getMain"

    new-array v11, v8, [Ljava/lang/Class;

    invoke-static {v1, v7, v11}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v7, v8, [Ljava/lang/Object;

    invoke-static {v1, v2, v7}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 102
    new-instance v1, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda4;

    move-object v2, p0

    invoke-direct/range {v1 .. v7}, Ldev/oos/nativepanels/ModesPanel$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/ModesPanel;Landroid/os/UserHandle;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 106
    invoke-direct {v2, v6, v7, v1}, Ldev/oos/nativepanels/ModesPanel;->completion(Ljava/lang/Class;Ljava/lang/Object;Ldev/oos/nativepanels/ModesPanel$Result;)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {v9, v0, p0}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eq p0, v10, :cond_0

    .line 107
    invoke-interface {v1, p0}, Ldev/oos/nativepanels/ModesPanel$Result;->accept(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
