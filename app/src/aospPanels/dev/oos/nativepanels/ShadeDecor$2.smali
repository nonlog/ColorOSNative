.class Ldev/oos/nativepanels/ShadeDecor$2;
.super Landroid/content/BroadcastReceiver;
.source "ShadeDecor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/ShadeDecor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/ShadeDecor;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/ShadeDecor;)V
    .locals 0

    .line 109
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 111
    const-string p1, "android.intent.action.BATTERY_CHANGED"

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p0, p2}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$mupdateBattery(Ldev/oos/nativepanels/ShadeDecor;Landroid/content/Intent;)V

    return-void

    .line 112
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 113
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    iget-object p1, p1, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {p1}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 114
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetstatusIcons(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/CombinedStatusIcons;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetstatusIcons(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/CombinedStatusIcons;

    move-result-object p1

    invoke-virtual {p1}, Ldev/oos/nativepanels/CombinedStatusIcons;->bindUser()V

    .line 115
    :cond_1
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetlayout(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/ShadeLayout;

    move-result-object p1

    iget-object p1, p1, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    invoke-virtual {p1}, Ldev/oos/nativepanels/CombinedMedia;->stop()V

    .line 116
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetopen(Ldev/oos/nativepanels/ShadeDecor;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetlockedShade(Ldev/oos/nativepanels/ShadeDecor;)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetlayout(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/ShadeLayout;

    move-result-object p1

    iget-object p1, p1, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    iget-object p2, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p2}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetcontext(Ldev/oos/nativepanels/ShadeDecor;)Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Ldev/oos/nativepanels/CombinedMedia;->start(Landroid/content/Context;)V

    .line 117
    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor$2;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p0}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$mbindBrightness(Ldev/oos/nativepanels/ShadeDecor;)V

    :cond_3
    return-void
.end method
