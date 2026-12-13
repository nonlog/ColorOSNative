.class public final synthetic Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda7;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/ShadePullMotion;

.field public final synthetic f$1:Ljava/lang/reflect/Method;

.field public final synthetic f$2:Z


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/ShadePullMotion;Ljava/lang/reflect/Method;Z)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda7;->f$0:Ldev/oos/nativepanels/ShadePullMotion;

    iput-object p2, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda7;->f$1:Ljava/lang/reflect/Method;

    iput-boolean p3, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda7;->f$2:Z

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda7;->f$0:Ldev/oos/nativepanels/ShadePullMotion;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda7;->f$1:Ljava/lang/reflect/Method;

    iget-boolean p0, p0, Ldev/oos/nativepanels/ShadePullMotion$$ExternalSyntheticLambda7;->f$2:Z

    invoke-static {v0, v1, p0, p1}, Ldev/oos/nativepanels/ShadePullMotion;->$r8$lambda$pRG7U5wUpLrLjSH9HmjnpXkICx4(Ldev/oos/nativepanels/ShadePullMotion;Ljava/lang/reflect/Method;ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
