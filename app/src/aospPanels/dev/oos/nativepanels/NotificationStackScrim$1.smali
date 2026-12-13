.class Ldev/oos/nativepanels/NotificationStackScrim$1;
.super Landroid/view/View;
.source "NotificationStackScrim.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/NotificationStackScrim;->attachLayer(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/NotificationStackScrim;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/NotificationStackScrim;Landroid/content/Context;)V
    .locals 0

    .line 121
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim$1;->this$0:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-direct {p0, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 123
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim$1;->this$0:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationStackScrim;->-$$Nest$fgetdrawHost(Ldev/oos/nativepanels/NotificationStackScrim;)Landroid/view/View;

    move-result-object v0

    if-ne p0, v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim$1;->this$0:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-static {p0, p1}, Ldev/oos/nativepanels/NotificationStackScrim;->-$$Nest$mdrawSurface(Ldev/oos/nativepanels/NotificationStackScrim;Landroid/graphics/Canvas;)V

    :cond_0
    return-void
.end method
