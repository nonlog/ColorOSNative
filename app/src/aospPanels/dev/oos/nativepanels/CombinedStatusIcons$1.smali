.class Ldev/oos/nativepanels/CombinedStatusIcons$1;
.super Landroid/database/ContentObserver;
.source "CombinedStatusIcons.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/CombinedStatusIcons;-><init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/CombinedStatusIcons;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/CombinedStatusIcons;Landroid/os/Handler;)V
    .locals 0

    .line 30
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons$1;->this$0:Ldev/oos/nativepanels/CombinedStatusIcons;

    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public onChange(Z)V
    .locals 0

    .line 31
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons$1;->this$0:Ldev/oos/nativepanels/CombinedStatusIcons;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->-$$Nest$mupdatePercent(Ldev/oos/nativepanels/CombinedStatusIcons;)V

    return-void
.end method
