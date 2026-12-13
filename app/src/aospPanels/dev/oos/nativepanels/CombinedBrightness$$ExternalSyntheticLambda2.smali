.class public final synthetic Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/CombinedBrightness$Allocator;


# instance fields
.field public final synthetic f$0:Lio/github/libxposed/api/XposedInterface$CtorInvoker;


# direct methods
.method public synthetic constructor <init>(Lio/github/libxposed/api/XposedInterface$CtorInvoker;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda2;->f$0:Lio/github/libxposed/api/XposedInterface$CtorInvoker;

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$$ExternalSyntheticLambda2;->f$0:Lio/github/libxposed/api/XposedInterface$CtorInvoker;

    invoke-static {p0, p1}, Ldev/oos/nativepanels/CombinedBrightness;->lambda$allocator$0(Lio/github/libxposed/api/XposedInterface$CtorInvoker;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
