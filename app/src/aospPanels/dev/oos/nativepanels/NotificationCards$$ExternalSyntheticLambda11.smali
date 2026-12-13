.class public final synthetic Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda11;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/NotificationCards;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/NotificationCards;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda11;->f$0:Ldev/oos/nativepanels/NotificationCards;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda11;->f$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->$r8$lambda$Q7xqccC2E8tK77PPQeLzxyVlvWw(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
