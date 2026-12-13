.class final Ldev/oos/nativepanels/NotificationOverlayCorners$State;
.super Ljava/lang/Object;
.source "NotificationOverlayCorners.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationOverlayCorners;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "State"
.end annotation


# instance fields
.field background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

.field final bottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

.field final target:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Ldev/oos/nativepanels/NotificationOverlayCorners;

.field final top:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/NotificationOverlayCorners;Landroid/view/View;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 144
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->this$0:Ldev/oos/nativepanels/NotificationOverlayCorners;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 145
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->target:Ljava/lang/ref/WeakReference;

    .line 146
    const-string v0, "TopCornerRadius"

    invoke-static {p1, p2, v0}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->top:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 147
    const-string v0, "BottomCornerRadius"

    invoke-static {p1, p2, v0}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->bottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    return-void
.end method


# virtual methods
.method restore()V
    .locals 2

    .line 151
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->top:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->restore()Z

    move-result v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->bottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->restore()Z

    move-result v1

    or-int/2addr v0, v1

    .line 152
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->background:Ldev/oos/nativepanels/NotificationOverlayCorners$Background;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->restore()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 153
    :goto_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$State;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    if-eqz p0, :cond_3

    if-eqz v0, :cond_1

    .line 155
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    :cond_1
    if-nez v0, :cond_2

    if-eqz v1, :cond_3

    .line 156
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_3
    return-void
.end method
