.class public final synthetic Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/ShadeDecor;

.field public final synthetic f$1:Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

.field public final synthetic f$2:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/ShadeDecor;Ldev/oos/nativepanels/ShadeDecor$ButtonColors;Ljava/lang/Object;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/ShadeDecor;

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;->f$1:Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    iput-object p3, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;->f$2:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;->f$0:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;->f$1:Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;->f$2:Ljava/lang/Object;

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v5}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installInlineButton$17(Ldev/oos/nativepanels/ShadeDecor;Ldev/oos/nativepanels/ShadeDecor$ButtonColors;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
