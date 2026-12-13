.class final Ldev/oos/nativepanels/BatteryChargeState;
.super Ljava/lang/Object;
.source "BatteryChargeState.java"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field private final changed:Ljava/util/function/Consumer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Consumer<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final context:Landroid/content/Context;

.field private full:Z

.field private receiver:Landroid/content/BroadcastReceiver;


# direct methods
.method static bridge synthetic -$$Nest$fgetreceiver(Ldev/oos/nativepanels/BatteryChargeState;)Landroid/content/BroadcastReceiver;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/BatteryChargeState;->receiver:Landroid/content/BroadcastReceiver;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$mpublish(Ldev/oos/nativepanels/BatteryChargeState;Z)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/BatteryChargeState;->publish(Z)V

    return-void
.end method

.method constructor <init>(Landroid/view/View;Ljava/util/function/Consumer;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/function/Consumer<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/BatteryChargeState;->context:Landroid/content/Context;

    .line 20
    iput-object p2, p0, Ldev/oos/nativepanels/BatteryChargeState;->changed:Ljava/util/function/Consumer;

    .line 21
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 22
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/BatteryChargeState;->onViewAttachedToWindow(Landroid/view/View;)V

    :cond_0
    return-void
.end method

.method static isFullyCharged(Landroid/content/Intent;)Z
    .locals 2

    if-eqz p0, :cond_0

    .line 26
    const-string v0, "present"

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "status"

    .line 27
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p0

    const/4 v0, 0x5

    if-ne p0, v0, :cond_0

    return v1

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private publish(Z)V
    .locals 1

    .line 32
    iget-boolean v0, p0, Ldev/oos/nativepanels/BatteryChargeState;->full:Z

    if-ne v0, p1, :cond_0

    return-void

    .line 33
    :cond_0
    iput-boolean p1, p0, Ldev/oos/nativepanels/BatteryChargeState;->full:Z

    .line 34
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryChargeState;->changed:Ljava/util/function/Consumer;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 3

    .line 38
    iget-object p1, p0, Ldev/oos/nativepanels/BatteryChargeState;->receiver:Landroid/content/BroadcastReceiver;

    if-eqz p1, :cond_0

    goto :goto_0

    .line 39
    :cond_0
    new-instance p1, Ldev/oos/nativepanels/BatteryChargeState$1;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/BatteryChargeState$1;-><init>(Ldev/oos/nativepanels/BatteryChargeState;)V

    .line 45
    iput-object p1, p0, Ldev/oos/nativepanels/BatteryChargeState;->receiver:Landroid/content/BroadcastReceiver;

    .line 47
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryChargeState;->context:Landroid/content/Context;

    new-instance v1, Landroid/content/IntentFilter;

    const-string v2, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    move-result-object p1

    .line 49
    invoke-static {p1}, Ldev/oos/nativepanels/BatteryChargeState;->isFullyCharged(Landroid/content/Intent;)Z

    move-result p1

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/BatteryChargeState;->publish(Z)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const/4 p1, 0x0

    .line 51
    iput-object p1, p0, Ldev/oos/nativepanels/BatteryChargeState;->receiver:Landroid/content/BroadcastReceiver;

    const/4 p1, 0x0

    .line 52
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/BatteryChargeState;->publish(Z)V

    :goto_0
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 57
    iget-object p1, p0, Ldev/oos/nativepanels/BatteryChargeState;->receiver:Landroid/content/BroadcastReceiver;

    const/4 v0, 0x0

    .line 58
    iput-object v0, p0, Ldev/oos/nativepanels/BatteryChargeState;->receiver:Landroid/content/BroadcastReceiver;

    if-eqz p1, :cond_0

    .line 60
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryChargeState;->context:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    const/4 p1, 0x0

    .line 63
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/BatteryChargeState;->publish(Z)V

    return-void
.end method
