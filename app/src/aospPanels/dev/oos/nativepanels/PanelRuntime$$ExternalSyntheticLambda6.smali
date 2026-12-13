.class public final synthetic Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda6;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/IntFunction;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/PanelRuntime;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda6;->f$0:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method


# virtual methods
.method public final apply(I)Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime$$ExternalSyntheticLambda6;->f$0:Ldev/oos/nativepanels/PanelRuntime;

    invoke-static {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->lambda$attach$0(Ldev/oos/nativepanels/PanelRuntime;I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
