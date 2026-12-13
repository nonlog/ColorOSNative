.class public final synthetic Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/PanelRuntime$Work;


# instance fields
.field public final synthetic f$0:Ljava/lang/reflect/Method;

.field public final synthetic f$1:Ljava/lang/reflect/Field;

.field public final synthetic f$2:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Object;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;->f$0:Ljava/lang/reflect/Method;

    iput-object p2, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;->f$1:Ljava/lang/reflect/Field;

    iput-object p3, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;->f$2:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;->f$0:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;->f$1:Ljava/lang/reflect/Field;

    iget-object p0, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda1;->f$2:Ljava/lang/Object;

    invoke-static {v0, v1, p0}, Ldev/oos/nativepanels/RecorderPanelMotion;->lambda$install$1(Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
