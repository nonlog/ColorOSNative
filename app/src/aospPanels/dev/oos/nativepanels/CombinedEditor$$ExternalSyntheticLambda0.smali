.class public final synthetic Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/PanelRuntime;

.field public final synthetic f$1:Ljava/lang/reflect/Method;

.field public final synthetic f$2:Ljava/lang/reflect/Method;

.field public final synthetic f$3:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/PanelRuntime;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Method;

    iput-object p3, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$2:Ljava/lang/reflect/Method;

    iput-object p4, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$3:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Method;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$2:Ljava/lang/reflect/Method;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditor$$ExternalSyntheticLambda0;->f$3:Ljava/lang/reflect/Method;

    invoke-static {v0, v1, v2, p0, p1}, Ldev/oos/nativepanels/CombinedEditor;->lambda$install$0(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
