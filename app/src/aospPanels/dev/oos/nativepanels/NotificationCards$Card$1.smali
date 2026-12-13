.class Ldev/oos/nativepanels/NotificationCards$Card$1;
.super Ljava/lang/Object;
.source "NotificationCards.java"

# interfaces
.implements Landroid/graphics/drawable/Drawable$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/NotificationCards$Card;-><init>(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Ldev/oos/nativepanels/NotificationCards$Card;

.field final synthetic val$bg:Landroid/view/View;

.field final synthetic val$row:Landroid/view/View;

.field final synthetic val$this$0:Ldev/oos/nativepanels/NotificationCards;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/NotificationCards$Card;Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 879
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->this$1:Ldev/oos/nativepanels/NotificationCards$Card;

    iput-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->val$this$0:Ldev/oos/nativepanels/NotificationCards;

    iput-object p3, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->val$row:Landroid/view/View;

    iput-object p4, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->val$bg:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 880
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->val$row:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V
    .locals 1

    .line 882
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->val$bg:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->val$bg:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object p0

    invoke-virtual {p0, p2, p1, p3, p4}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    :cond_0
    return-void
.end method

.method public unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V
    .locals 0

    .line 884
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card$1;->val$bg:Landroid/view/View;

    invoke-virtual {p0, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    return-void
.end method
