.class Ldev/oos/nativepanels/BatteryChargeState$1;
.super Landroid/content/BroadcastReceiver;
.source "BatteryChargeState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/BatteryChargeState;->onViewAttachedToWindow(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/BatteryChargeState;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/BatteryChargeState;)V
    .locals 0

    .line 39
    iput-object p1, p0, Ldev/oos/nativepanels/BatteryChargeState$1;->this$0:Ldev/oos/nativepanels/BatteryChargeState;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 41
    iget-object p1, p0, Ldev/oos/nativepanels/BatteryChargeState$1;->this$0:Ldev/oos/nativepanels/BatteryChargeState;

    invoke-static {p1}, Ldev/oos/nativepanels/BatteryChargeState;->-$$Nest$fgetreceiver(Ldev/oos/nativepanels/BatteryChargeState;)Landroid/content/BroadcastReceiver;

    move-result-object p1

    if-ne p1, p0, :cond_0

    if-eqz p2, :cond_0

    const-string p1, "android.intent.action.BATTERY_CHANGED"

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 42
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryChargeState$1;->this$0:Ldev/oos/nativepanels/BatteryChargeState;

    invoke-static {p2}, Ldev/oos/nativepanels/BatteryChargeState;->isFullyCharged(Landroid/content/Intent;)Z

    move-result p1

    invoke-static {p0, p1}, Ldev/oos/nativepanels/BatteryChargeState;->-$$Nest$mpublish(Ldev/oos/nativepanels/BatteryChargeState;Z)V

    :cond_0
    return-void
.end method
