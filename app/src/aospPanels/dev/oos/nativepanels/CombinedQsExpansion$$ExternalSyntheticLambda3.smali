.class public final synthetic Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/LockscreenQsMotion$DirectDrag;


# instance fields
.field public final synthetic f$0:Ljava/lang/reflect/Field;

.field public final synthetic f$1:Ljava/lang/reflect/Field;

.field public final synthetic f$2:Ldev/oos/nativepanels/PanelRuntime;

.field public final synthetic f$3:Ljava/lang/reflect/Field;

.field public final synthetic f$4:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$0:Ljava/lang/reflect/Field;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$1:Ljava/lang/reflect/Field;

    iput-object p3, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$2:Ldev/oos/nativepanels/PanelRuntime;

    iput-object p4, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$3:Ljava/lang/reflect/Field;

    iput-object p5, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$4:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method public final active(Ljava/lang/Object;)Z
    .locals 6

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$0:Ljava/lang/reflect/Field;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$1:Ljava/lang/reflect/Field;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$2:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$3:Ljava/lang/reflect/Field;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedQsExpansion$$ExternalSyntheticLambda3;->f$4:Ljava/lang/reflect/Method;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Ldev/oos/nativepanels/CombinedQsExpansion;->lambda$installLockedDrag$3(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method
