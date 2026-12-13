.class public final synthetic Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda5;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Landroid/view/View;

.field public final synthetic f$1:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda5;->f$0:Landroid/view/View;

    iput-object p2, p0, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda5;->f$1:Landroid/view/ViewGroup;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda5;->f$0:Landroid/view/View;

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationStackScrim$$ExternalSyntheticLambda5;->f$1:Landroid/view/ViewGroup;

    invoke-static {v0, p0}, Ldev/oos/nativepanels/NotificationStackScrim;->lambda$releaseColumn$5(Landroid/view/View;Landroid/view/ViewGroup;)V

    return-void
.end method
