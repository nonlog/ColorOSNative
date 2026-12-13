.class public final synthetic Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/MediaPlayerEvents$Notification;


# instance fields
.field public final synthetic f$0:Ljava/lang/reflect/Method;

.field public final synthetic f$1:Ljava/lang/Object;

.field public final synthetic f$2:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda1;->f$0:Ljava/lang/reflect/Method;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda1;->f$1:Ljava/lang/Object;

    iput-object p3, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda1;->f$2:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method public final send()V
    .locals 2

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda1;->f$0:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda1;->f$1:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaPlayerEvents$$ExternalSyntheticLambda1;->f$2:Ljava/lang/reflect/Method;

    invoke-static {v0, v1, p0}, Ldev/oos/nativepanels/MediaPlayerEvents;->lambda$install$1(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;)V

    return-void
.end method
