.class public final synthetic Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/CombinedQs;

.field public final synthetic f$1:Lio/github/libxposed/api/XposedInterface$Invoker;

.field public final synthetic f$2:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/CombinedQs;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Class;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/CombinedQs;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;->f$1:Lio/github/libxposed/api/XposedInterface$Invoker;

    iput-object p3, p0, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;->f$2:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/CombinedQs;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;->f$1:Lio/github/libxposed/api/XposedInterface$Invoker;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs$$ExternalSyntheticLambda0;->f$2:Ljava/lang/Class;

    invoke-static {v0, v1, p0, p1}, Ldev/oos/nativepanels/CombinedQs;->$r8$lambda$Iz3PZ6s3nCpOStF5OWzHqBUxWDo(Ldev/oos/nativepanels/CombinedQs;Lio/github/libxposed/api/XposedInterface$Invoker;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
