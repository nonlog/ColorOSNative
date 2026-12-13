.class Ldev/oos/nativepanels/ShadeDecor$3;
.super Landroid/widget/LinearLayout;
.source "ShadeDecor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/ShadeDecor;-><init>(Landroid/widget/FrameLayout;Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/PanelRuntime;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/ShadeDecor;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/ShadeDecor;Landroid/content/Context;)V
    .locals 0

    .line 140
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$3;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-direct {p0, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method protected onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 142
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 143
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$3;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$mcheckOrientation(Ldev/oos/nativepanels/ShadeDecor;)V

    .line 144
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$3;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetstatusIcons(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/CombinedStatusIcons;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor$3;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p0}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetstatusIcons(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/CombinedStatusIcons;

    move-result-object p0

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->updateSpacing()V

    :cond_0
    return-void
.end method
