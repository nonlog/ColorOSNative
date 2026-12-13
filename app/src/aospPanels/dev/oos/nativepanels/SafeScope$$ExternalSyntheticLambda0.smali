.class public final synthetic Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/PanelRuntime;

.field public final synthetic f$1:Ljava/lang/Object;

.field public final synthetic f$2:Ljava/lang/Class;

.field public final synthetic f$3:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/PanelRuntime;

    iput-object p2, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$1:Ljava/lang/Object;

    iput-object p3, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$2:Ljava/lang/Class;

    iput-object p4, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$3:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$1:Ljava/lang/Object;

    iget-object v2, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$2:Ljava/lang/Class;

    iget-object v3, p0, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;->f$3:Ljava/lang/Class;

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    invoke-static/range {v0 .. v6}, Ldev/oos/nativepanels/SafeScope;->lambda$isolated$0(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
