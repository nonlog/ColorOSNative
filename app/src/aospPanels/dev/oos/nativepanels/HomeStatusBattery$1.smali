.class Ldev/oos/nativepanels/HomeStatusBattery$1;
.super Landroid/content/BroadcastReceiver;
.source "HomeStatusBattery.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/HomeStatusBattery;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/HomeStatusBattery;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/HomeStatusBattery;)V
    .locals 0

    .line 50
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$1;->this$0:Ldev/oos/nativepanels/HomeStatusBattery;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 51
    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery$1;->this$0:Ldev/oos/nativepanels/HomeStatusBattery;

    invoke-static {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->-$$Nest$mobserveUser(Ldev/oos/nativepanels/HomeStatusBattery;)V

    return-void
.end method
