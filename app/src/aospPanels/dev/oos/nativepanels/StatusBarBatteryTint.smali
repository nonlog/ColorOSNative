.class final Ldev/oos/nativepanels/StatusBarBatteryTint;
.super Ljava/lang/Object;
.source "StatusBarBatteryTint.java"


# instance fields
.field private final add:Ljava/lang/reflect/Method;

.field private areas:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "*>;"
        }
    .end annotation
.end field

.field private final dispatcher:Ljava/lang/Object;

.field private final getTint:Ljava/lang/reflect/Method;

.field private final host:Landroid/view/View;

.field private final receiver:Ljava/lang/Object;

.field private final remove:Ljava/lang/reflect/Method;

.field private tint:I


# direct methods
.method public static synthetic $r8$lambda$4Xwwf2kqFTeU-RHjt6W5Bm6WdyI(Ldev/oos/nativepanels/StatusBarBatteryTint;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/StatusBarBatteryTint;->lambda$new$0(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/view/View;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p2, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->host:Landroid/view/View;

    .line 18
    const-string v0, "provideDisplayComponentRepositoryProvider"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 19
    const-string v1, "com.android.app.displaylib.PerDisplayRepository"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const-string v4, "get"

    invoke-virtual {v1, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 20
    invoke-virtual {p2}, Landroid/view/View;->getDisplay()Landroid/view/Display;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/Display;->getDisplayId()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {v1, v0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 21
    const-string v0, "com.android.systemui.display.dagger.SystemUIDisplaySubcomponent"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getDarkIconDispatcher"

    new-array v3, v5, [Ljava/lang/Class;

    .line 22
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v5, [Ljava/lang/Object;

    invoke-virtual {v0, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->dispatcher:Ljava/lang/Object;

    .line 23
    const-string p2, "com.android.systemui.plugins.DarkIconDispatcher"

    invoke-virtual {p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p2

    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "$DarkReceiver"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x3

    .line 25
    new-array v1, v1, [Ljava/lang/Class;

    const-class v3, Ljava/util/Collection;

    aput-object v3, v1, v5

    const-class v3, Landroid/view/View;

    aput-object v3, v1, v2

    const/4 v3, 0x2

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v1, v3

    const-string v3, "getTint"

    invoke-virtual {p2, v3, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->getTint:Ljava/lang/reflect/Method;

    .line 26
    new-array v1, v2, [Ljava/lang/Class;

    aput-object v0, v1, v5

    const-string v3, "addDarkReceiver"

    invoke-virtual {p2, v3, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->add:Ljava/lang/reflect/Method;

    .line 27
    new-array v1, v2, [Ljava/lang/Class;

    aput-object v0, v1, v5

    const-string v3, "removeDarkReceiver"

    invoke-virtual {p2, v3, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->remove:Ljava/lang/reflect/Method;

    .line 28
    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    new-array p2, v2, [Ljava/lang/Class;

    aput-object v0, p2, v5

    new-instance v0, Ldev/oos/nativepanels/StatusBarBatteryTint$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/StatusBarBatteryTint$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/StatusBarBatteryTint;)V

    invoke-static {p1, p2, v0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->receiver:Ljava/lang/Object;

    return-void
.end method

.method private synthetic lambda$new$0(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 29
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "hashCode"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1
    const-string v0, "onDarkChanged"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_2
    const-string v0, "onDarkChangedWithContrast"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    move v4, v1

    goto :goto_0

    :sswitch_3
    const-string v0, "equals"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    goto :goto_0

    :cond_3
    move v4, v2

    goto :goto_0

    :sswitch_4
    const-string v0, "toString"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_4

    goto :goto_0

    :cond_4
    move v4, v3

    :goto_0
    packed-switch v4, :pswitch_data_0

    goto :goto_1

    .line 33
    :pswitch_0
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 30
    :pswitch_1
    aget-object p1, p3, v3

    aget-object p2, p3, v1

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/StatusBarBatteryTint;->update(Ljava/lang/Object;I)V

    goto :goto_1

    .line 31
    :pswitch_2
    aget-object p1, p3, v3

    aget-object p2, p3, v2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/StatusBarBatteryTint;->update(Ljava/lang/Object;I)V

    :goto_1
    const/4 p0, 0x0

    return-object p0

    .line 32
    :pswitch_3
    aget-object p0, p3, v3

    if-ne p1, p0, :cond_5

    goto :goto_2

    :cond_5
    move v2, v3

    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 34
    :pswitch_4
    const-string p0, "AOSP status bar battery tint"

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x69e9ad94 -> :sswitch_4
        -0x4d378041 -> :sswitch_3
        -0x329bcd79 -> :sswitch_2
        -0x296c9d01 -> :sswitch_1
        0x8cdac1b -> :sswitch_0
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

.method private update(Ljava/lang/Object;I)V
    .locals 0

    .line 41
    check-cast p1, Ljava/util/Collection;

    iput-object p1, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->areas:Ljava/util/Collection;

    .line 42
    iput p2, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->tint:I

    .line 43
    iget-object p0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->host:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method


# virtual methods
.method attach()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 46
    iget-object v0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->add:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->dispatcher:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->receiver:Ljava/lang/Object;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method color(Landroid/view/View;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 50
    iget-object v0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->areas:Ljava/util/Collection;

    if-nez v0, :cond_0

    return p2

    .line 51
    :cond_0
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_1

    iget p0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->tint:I

    return p0

    .line 52
    :cond_1
    iget-object p2, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->getTint:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->areas:Ljava/util/Collection;

    iget p0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->tint:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {v0, p1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const/4 p1, 0x0

    invoke-virtual {p2, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method

.method detach()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 47
    iget-object v0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->remove:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->dispatcher:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/StatusBarBatteryTint;->receiver:Ljava/lang/Object;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
