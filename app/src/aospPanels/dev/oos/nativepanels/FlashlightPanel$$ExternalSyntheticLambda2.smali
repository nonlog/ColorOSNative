.class public final synthetic Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/FlashlightPanel;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/FlashlightPanel;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/FlashlightPanel;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/FlashlightPanel$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/FlashlightPanel;

    invoke-static {p0, p1}, Ldev/oos/nativepanels/FlashlightPanel;->$r8$lambda$EOCqxkulW_p04cTp8B092SP6cOM(Ldev/oos/nativepanels/FlashlightPanel;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
