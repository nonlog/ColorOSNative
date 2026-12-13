.class public final synthetic Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/MediaCarouselCorners;

.field public final synthetic f$1:Ldev/oos/nativepanels/ShadeLayout;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/MediaCarouselCorners;Ldev/oos/nativepanels/ShadeLayout;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/MediaCarouselCorners;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda2;->f$1:Ldev/oos/nativepanels/ShadeLayout;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/MediaCarouselCorners;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda2;->f$1:Ldev/oos/nativepanels/ShadeLayout;

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/MediaCarouselCorners;->$r8$lambda$9PLDF1L_RcpzRhtwzFvCaiNEAuY(Ldev/oos/nativepanels/MediaCarouselCorners;Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
