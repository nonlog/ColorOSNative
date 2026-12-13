.class Ldev/oos/nativepanels/HomeStatusBattery$2;
.super Landroid/database/ContentObserver;
.source "HomeStatusBattery.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/HomeStatusBattery;-><init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/HomeStatusBattery;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/HomeStatusBattery;Landroid/os/Handler;)V
    .locals 0

    .line 106
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$2;->this$0:Ldev/oos/nativepanels/HomeStatusBattery;

    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public onChange(Z)V
    .locals 0

    .line 107
    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery$2;->this$0:Ldev/oos/nativepanels/HomeStatusBattery;

    invoke-static {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->-$$Nest$mreadStyle(Ldev/oos/nativepanels/HomeStatusBattery;)V

    return-void
.end method
