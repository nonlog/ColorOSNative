.class public final synthetic Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/MediaAppIcons;

.field public final synthetic f$1:Ldev/oos/nativepanels/ShadeLayout;

.field public final synthetic f$2:J


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/MediaAppIcons;Ldev/oos/nativepanels/ShadeLayout;J)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;->f$0:Ldev/oos/nativepanels/MediaAppIcons;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;->f$1:Ldev/oos/nativepanels/ShadeLayout;

    iput-wide p3, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;->f$2:J

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;->f$0:Ldev/oos/nativepanels/MediaAppIcons;

    iget-object v1, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;->f$1:Ldev/oos/nativepanels/ShadeLayout;

    iget-wide v2, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;->f$2:J

    invoke-static {v0, v1, v2, v3, p1}, Ldev/oos/nativepanels/MediaAppIcons;->$r8$lambda$fqivTQ0n6UHsyMgfrUQtBIPoVMw(Ldev/oos/nativepanels/MediaAppIcons;Ldev/oos/nativepanels/ShadeLayout;JLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
