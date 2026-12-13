.class public final synthetic Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda5;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/CombinedTouch;

.field public final synthetic f$1:Lio/github/libxposed/api/XposedInterface$Invoker;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Invoker;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda5;->f$0:Ldev/oos/nativepanels/CombinedTouch;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda5;->f$1:Lio/github/libxposed/api/XposedInterface$Invoker;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda5;->f$0:Ldev/oos/nativepanels/CombinedTouch;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda5;->f$1:Lio/github/libxposed/api/XposedInterface$Invoker;

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->$r8$lambda$6EIydjNu57UnjiNMV5T3nYa2F2w(Ldev/oos/nativepanels/CombinedTouch;Lio/github/libxposed/api/XposedInterface$Invoker;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
