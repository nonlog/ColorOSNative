.class Ldev/oos/nativepanels/CombinedBrightness$1;
.super Ljava/lang/Object;
.source "CombinedBrightness.java"

# interfaces
.implements Ldev/oos/nativepanels/CombinedBrightness$Curve;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/CombinedBrightness;->install(Ldev/oos/nativepanels/PanelRuntime;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/CombinedBrightness;

.field final synthetic val$gamma:Ljava/lang/reflect/Method;

.field final synthetic val$linear:Ljava/lang/reflect/Method;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/CombinedBrightness;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 89
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness$1;->this$0:Ldev/oos/nativepanels/CombinedBrightness;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedBrightness$1;->val$linear:Ljava/lang/reflect/Method;

    iput-object p3, p0, Ldev/oos/nativepanels/CombinedBrightness$1;->val$gamma:Ljava/lang/reflect/Method;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public gamma(F)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 94
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$1;->val$gamma:Ljava/lang/reflect/Method;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method

.method public linear(I)F
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 91
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$1;->val$linear:Ljava/lang/reflect/Method;

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {v0, v1, p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    return p0
.end method
