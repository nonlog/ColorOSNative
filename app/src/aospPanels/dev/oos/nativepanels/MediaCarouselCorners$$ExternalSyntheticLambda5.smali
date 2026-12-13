.class public final synthetic Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda5;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/MediaCarouselCorners$Original;


# instance fields
.field public final synthetic f$0:Lio/github/libxposed/api/XposedInterface$Chain;


# direct methods
.method public synthetic constructor <init>(Lio/github/libxposed/api/XposedInterface$Chain;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda5;->f$0:Lio/github/libxposed/api/XposedInterface$Chain;

    return-void
.end method


# virtual methods
.method public final run()Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda5;->f$0:Lio/github/libxposed/api/XposedInterface$Chain;

    invoke-interface {p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
