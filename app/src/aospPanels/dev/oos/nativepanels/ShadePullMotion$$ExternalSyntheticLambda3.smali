.class public final synthetic Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/ShadePullMotion;

.field public final synthetic f$1:Ljava/lang/reflect/Method;

.field public final synthetic f$2:Ljava/lang/reflect/Field;

.field public final synthetic f$3:Ljava/lang/reflect/Field;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/ShadePullMotion;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$0:Ldev/oos/nativepanels/ShadePullMotion;

    iput-object p2, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$1:Ljava/lang/reflect/Method;

    iput-object p3, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$2:Ljava/lang/reflect/Field;

    iput-object p4, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$3:Ljava/lang/reflect/Field;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$0:Ldev/oos/nativepanels/ShadePullMotion;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$1:Ljava/lang/reflect/Method;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$2:Ljava/lang/reflect/Field;

    iget-object p0, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda3;->f$3:Ljava/lang/reflect/Field;

    invoke-static {v0, v1, v2, p0, p1}, Ldev/oos/nativepanels/ShadePullMotion;->$r8$lambda$i8IXF11zrDIbf3I_sDYehnJB2oo(Ldev/oos/nativepanels/ShadePullMotion;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
