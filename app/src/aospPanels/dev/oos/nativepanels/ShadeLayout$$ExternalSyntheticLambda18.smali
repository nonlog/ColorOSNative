.class public final synthetic Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/ShadeLayout;

.field public final synthetic f$1:Ljava/lang/Class;

.field public final synthetic f$2:Ljava/lang/reflect/Method;

.field public final synthetic f$3:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$0:Ldev/oos/nativepanels/ShadeLayout;

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$1:Ljava/lang/Class;

    iput-object p3, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$2:Ljava/lang/reflect/Method;

    iput-object p4, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$3:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$0:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$1:Ljava/lang/Class;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$2:Ljava/lang/reflect/Method;

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;->f$3:Ljava/lang/Object;

    invoke-static {v0, v1, v2, p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->$r8$lambda$aQXX9iqu6XPPHn9IkhFlEuTMCi0(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
