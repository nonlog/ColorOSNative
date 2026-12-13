.class public final synthetic Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/RecorderPanelMotion;

.field public final synthetic f$1:Ljava/lang/reflect/Field;

.field public final synthetic f$2:Ldev/oos/nativepanels/PanelRuntime;

.field public final synthetic f$3:Ljava/lang/reflect/Method;

.field public final synthetic f$4:Ljava/lang/reflect/Field;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/RecorderPanelMotion;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/RecorderPanelMotion;

    iput-object p2, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Field;

    iput-object p3, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$2:Ldev/oos/nativepanels/PanelRuntime;

    iput-object p4, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$3:Ljava/lang/reflect/Method;

    iput-object p5, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$4:Ljava/lang/reflect/Field;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/RecorderPanelMotion;

    iget-object v1, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Field;

    iget-object v2, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$2:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$3:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/RecorderPanelMotion$$ExternalSyntheticLambda0;->f$4:Ljava/lang/reflect/Field;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Ldev/oos/nativepanels/RecorderPanelMotion;->$r8$lambda$8HnsIPbSssQOFtvhwMW6Hn0LDDY(Ldev/oos/nativepanels/RecorderPanelMotion;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
