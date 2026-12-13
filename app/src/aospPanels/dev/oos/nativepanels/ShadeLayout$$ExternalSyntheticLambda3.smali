.class public final synthetic Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/ShadeLayout$TileColorReader;


# instance fields
.field public final synthetic f$0:Ljava/lang/reflect/Method;

.field public final synthetic f$1:Ljava/lang/Object;

.field public final synthetic f$2:Ljava/lang/reflect/Method;

.field public final synthetic f$3:Ljava/lang/reflect/Method;

.field public final synthetic f$4:Ljava/lang/reflect/Method;

.field public final synthetic f$5:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$0:Ljava/lang/reflect/Method;

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$1:Ljava/lang/Object;

    iput-object p3, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$2:Ljava/lang/reflect/Method;

    iput-object p4, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$3:Ljava/lang/reflect/Method;

    iput-object p5, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$4:Ljava/lang/reflect/Method;

    iput-object p6, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$5:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method public final read(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor$ButtonColors;
    .locals 7

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$0:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$1:Ljava/lang/Object;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$2:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$3:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$4:Ljava/lang/reflect/Method;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;->f$5:Ljava/lang/reflect/Method;

    move-object v6, p1

    invoke-static/range {v0 .. v6}, Ldev/oos/nativepanels/ShadeLayout;->lambda$tileColorReader$15(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    move-result-object p0

    return-object p0
.end method
