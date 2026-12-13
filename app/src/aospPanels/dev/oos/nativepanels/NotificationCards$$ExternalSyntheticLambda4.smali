.class public final synthetic Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/NotificationCards$Card;

.field public final synthetic f$1:Lio/github/libxposed/api/XposedInterface$Chain;

.field public final synthetic f$2:I

.field public final synthetic f$3:I


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/NotificationCards$Card;Lio/github/libxposed/api/XposedInterface$Chain;II)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/NotificationCards$Card;

    iput-object p2, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$1:Lio/github/libxposed/api/XposedInterface$Chain;

    iput p3, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$2:I

    iput p4, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$3:I

    return-void
.end method


# virtual methods
.method public final run()Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/NotificationCards$Card;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$1:Lio/github/libxposed/api/XposedInterface$Chain;

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$2:I

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;->f$3:I

    invoke-static {v0, v1, v2, p0}, Ldev/oos/nativepanels/NotificationCards;->lambda$install$0(Ldev/oos/nativepanels/NotificationCards$Card;Lio/github/libxposed/api/XposedInterface$Chain;II)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
