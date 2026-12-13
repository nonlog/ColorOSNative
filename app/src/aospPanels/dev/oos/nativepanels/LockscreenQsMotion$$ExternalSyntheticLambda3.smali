.class public final synthetic Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/LockscreenQsMotion;

.field public final synthetic f$1:Ldev/oos/nativepanels/ShadeLayout;

.field public final synthetic f$2:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/LockscreenQsMotion;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;->f$0:Ldev/oos/nativepanels/LockscreenQsMotion;

    iput-object p2, p0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;->f$1:Ldev/oos/nativepanels/ShadeLayout;

    iput-object p3, p0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;->f$2:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;->f$0:Ldev/oos/nativepanels/LockscreenQsMotion;

    iget-object v1, p0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;->f$1:Ldev/oos/nativepanels/ShadeLayout;

    iget-object p0, p0, Ldev/oos/nativepanels/LockscreenQsMotion$$ExternalSyntheticLambda3;->f$2:Ljava/lang/reflect/Method;

    invoke-static {v0, v1, p0, p1}, Ldev/oos/nativepanels/LockscreenQsMotion;->$r8$lambda$2R-8GbNJ6PI1LNFhRjnwahIijJA(Ldev/oos/nativepanels/LockscreenQsMotion;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
