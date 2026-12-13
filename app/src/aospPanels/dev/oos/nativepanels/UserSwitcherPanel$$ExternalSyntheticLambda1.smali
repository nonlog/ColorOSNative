.class public final synthetic Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/UserSwitcherPanel;

.field public final synthetic f$1:Landroid/os/Handler;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/UserSwitcherPanel;Landroid/os/Handler;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda1;->f$0:Ldev/oos/nativepanels/UserSwitcherPanel;

    iput-object p2, p0, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda1;->f$1:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda1;->f$0:Ldev/oos/nativepanels/UserSwitcherPanel;

    iget-object p0, p0, Ldev/oos/nativepanels/UserSwitcherPanel$$ExternalSyntheticLambda1;->f$1:Landroid/os/Handler;

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/UserSwitcherPanel;->$r8$lambda$7341PpsvVQY27EfhmrtOE6JMAdc(Ldev/oos/nativepanels/UserSwitcherPanel;Landroid/os/Handler;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
