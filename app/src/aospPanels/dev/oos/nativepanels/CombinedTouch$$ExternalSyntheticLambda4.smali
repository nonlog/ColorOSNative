.class public final synthetic Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda4;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/CombinedTouch;

.field public final synthetic f$1:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/CombinedTouch;Ljava/lang/Class;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/CombinedTouch;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda4;->f$1:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/CombinedTouch;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedTouch$$ExternalSyntheticLambda4;->f$1:Ljava/lang/Class;

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/CombinedTouch;->$r8$lambda$Gh6YT8ykvfvRbBq7_n9jP8cb36I(Ldev/oos/nativepanels/CombinedTouch;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
