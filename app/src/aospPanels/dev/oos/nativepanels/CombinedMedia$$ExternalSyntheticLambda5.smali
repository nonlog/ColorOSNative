.class public final synthetic Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic f$0:Ljava/lang/reflect/Method;

.field public final synthetic f$1:F

.field public final synthetic f$2:F

.field public final synthetic f$3:Ljava/lang/reflect/Method;

.field public final synthetic f$4:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/Object;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$0:Ljava/lang/reflect/Method;

    iput p2, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$1:F

    iput p3, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$2:F

    iput-object p4, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$3:Ljava/lang/reflect/Method;

    iput-object p5, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$4:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$0:Ljava/lang/reflect/Method;

    iget v1, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$1:F

    iget v2, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$2:F

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$3:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;->f$4:Ljava/lang/Object;

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    invoke-static/range {v0 .. v7}, Ldev/oos/nativepanels/CombinedMedia;->lambda$install$0(Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
