.class public final synthetic Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/NotificationCards;

.field public final synthetic f$1:Ldev/oos/nativepanels/PanelRuntime;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/NotificationCards;Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/NotificationCards;

    iput-object p2, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda2;->f$1:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/NotificationCards;

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda2;->f$1:Ldev/oos/nativepanels/PanelRuntime;

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/NotificationCards;->$r8$lambda$_6wotzjVDsR7DuJVHt0gxxK4Xlk(Ldev/oos/nativepanels/NotificationCards;Ldev/oos/nativepanels/PanelRuntime;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
