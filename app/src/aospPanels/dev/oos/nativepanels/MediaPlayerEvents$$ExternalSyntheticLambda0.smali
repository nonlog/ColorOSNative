.class public final synthetic Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/MediaPlayerEvents$Cache;


# instance fields
.field public final synthetic f$0:Ljava/lang/reflect/Method;

.field public final synthetic f$1:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda0;->f$0:Ljava/lang/reflect/Method;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda0;->f$1:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final read()Ljava/util/List;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda0;->f$0:Ljava/lang/reflect/Method;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda0;->f$1:Ljava/lang/Object;

    invoke-static {v0, p0}, Ldev/oos/nativepanels/MediaPlayerEvents;->lambda$install$0(Ljava/lang/reflect/Method;Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method
