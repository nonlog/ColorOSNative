.class final Ldev/oos/nativepanels/LockscreenQsRelease;
.super Ljava/lang/Object;
.source "LockscreenQsRelease.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/LockscreenQsRelease$Position;,
        Ldev/oos/nativepanels/LockscreenQsRelease$Curve;
    }
.end annotation


# instance fields
.field private final converter:Ljava/lang/Object;

.field private decaySpec:Ljava/lang/Object;

.field private final density:Ljava/lang/reflect/Method;

.field private displayDensity:F

.field private final duration:Ljava/lang/reflect/Method;

.field private floatDecay:Ljava/lang/Object;

.field private final generateDecay:Ljava/lang/reflect/Method;

.field private final makeDecay:Ljava/lang/reflect/Method;

.field private final makeSpring:Ljava/lang/reflect/Method;

.field private final preferDecay:Ljava/lang/reflect/Method;

.field private final spline:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private final springSpec:Ljava/lang/Object;

.field private final target:Ljava/lang/reflect/Method;

.field private final value:Ljava/lang/reflect/Method;


# direct methods
.method public static synthetic $r8$lambda$m-Wyz95YGxNuNoiYlwXinZOhWrI(Ldev/oos/nativepanels/LockscreenQsRelease;Ljava/lang/Object;J)F
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/LockscreenQsRelease;->lambda$closing$0(Ljava/lang/Object;J)F

    move-result p0

    return p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    const-string v0, "androidx.compose.animation.core.AnimationKt"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 21
    const-string v1, "androidx.compose.animation.core.AnimationSpec"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 22
    const-string v2, "androidx.compose.animation.core.FloatDecayAnimationSpec"

    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 23
    const-string v3, "androidx.compose.animation.core.DecayAnimationSpec"

    invoke-virtual {p1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 24
    const-string v4, "androidx.compose.animation.core.TwoWayConverter"

    invoke-virtual {p1, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 25
    const-string v5, "androidx.compose.ui.unit.Density"

    invoke-virtual {p1, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 26
    const-string v6, "androidx.compose.ui.unit.DensityKt"

    invoke-virtual {p1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v7, 0x2

    new-array v8, v7, [Ljava/lang/Class;

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v10, 0x0

    aput-object v9, v8, v10

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v11, 0x1

    aput-object v9, v8, v11

    const-string v9, "Density"

    invoke-static {v6, v9, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->density:Ljava/lang/reflect/Method;

    .line 27
    const-string v6, "androidx.compose.animation.SplineBasedFloatDecayAnimationSpec"

    invoke-virtual {p1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    new-array v8, v11, [Ljava/lang/Class;

    aput-object v5, v8, v10

    invoke-virtual {v6, v8}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v5

    iput-object v5, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->spline:Ljava/lang/reflect/Constructor;

    .line 28
    const-string v5, "androidx.compose.animation.core.DecayAnimationSpecKt"

    invoke-virtual {p1, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    new-array v6, v11, [Ljava/lang/Class;

    aput-object v2, v6, v10

    const-string v8, "generateDecayAnimationSpec"

    invoke-static {v5, v8, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    iput-object v5, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->generateDecay:Ljava/lang/reflect/Method;

    const/4 v5, 0x3

    .line 29
    new-array v6, v5, [Ljava/lang/Class;

    aput-object v2, v6, v10

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v2, v6, v11

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v2, v6, v7

    const-string v2, "DecayAnimation"

    invoke-static {v0, v2, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->makeDecay:Ljava/lang/reflect/Method;

    const/4 v2, 0x5

    .line 30
    new-array v6, v2, [Ljava/lang/Class;

    aput-object v1, v6, v10

    aput-object v4, v6, v11

    const-class v4, Ljava/lang/Object;

    aput-object v4, v6, v7

    const-class v4, Ljava/lang/Object;

    aput-object v4, v6, v5

    const-class v4, Ljava/lang/Object;

    const/4 v8, 0x4

    aput-object v4, v6, v8

    const-string v4, "TargetBasedAnimation"

    invoke-static {v0, v4, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->makeSpring:Ljava/lang/reflect/Method;

    .line 31
    const-string v0, "com.android.compose.gesture.ScrollOffsetTargetAnimationKt"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    new-array v2, v2, [Ljava/lang/Class;

    aput-object v1, v2, v10

    aput-object v3, v2, v11

    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v1, v2, v7

    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v1, v2, v5

    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v1, v2, v8

    const-string v1, "willDecayFasterThanAnimating"

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->preferDecay:Ljava/lang/reflect/Method;

    .line 33
    const-string v0, "androidx.compose.animation.core.Animation"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 34
    const-string v1, "getDurationNanos"

    new-array v2, v10, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->duration:Ljava/lang/reflect/Method;

    .line 35
    new-array v1, v11, [Ljava/lang/Class;

    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v2, v1, v10

    const-string v2, "getValueFromNanos"

    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->value:Ljava/lang/reflect/Method;

    .line 36
    const-string v1, "getTargetValue"

    new-array v2, v10, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->target:Ljava/lang/reflect/Method;

    .line 37
    const-string v0, "kotlin.jvm.internal.FloatCompanionObject"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 38
    const-string v1, "androidx.compose.animation.core.VectorConvertersKt"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    new-array v2, v11, [Ljava/lang/Class;

    aput-object v0, v2, v10

    const-string v3, "getVectorConverter"

    invoke-static {v1, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const-string v2, "INSTANCE"

    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->converter:Ljava/lang/Object;

    .line 40
    const-string v0, "com.android.compose.theme.PlatformThemeKt"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "ExpressiveMotionScheme"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 41
    const-string v1, "androidx.compose.material3.MotionScheme"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    const-string v1, "defaultSpatialSpec"

    new-array v2, v10, [Ljava/lang/Class;

    invoke-virtual {p1, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    new-array v1, v10, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->springSpec:Ljava/lang/Object;

    return-void
.end method

.method private synthetic lambda$closing$0(Ljava/lang/Object;J)F
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 57
    iget-object p0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->value:Ljava/lang/reflect/Method;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    return p0
.end method


# virtual methods
.method closing(FFFF)Ldev/oos/nativepanels/LockscreenQsRelease$Curve;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 45
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-static {p2}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_4

    cmpg-float v0, p1, p2

    if-lez v0, :cond_4

    invoke-static {p3}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v0, 0x0

    cmpl-float v2, p3, v0

    if-gtz v2, :cond_4

    .line 46
    invoke-static {p4}, Ljava/lang/Float;->isFinite(F)Z

    move-result v2

    if-eqz v2, :cond_4

    cmpg-float v0, p4, v0

    if-gtz v0, :cond_0

    goto/16 :goto_1

    .line 47
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->floatDecay:Ljava/lang/Object;

    if-eqz v0, :cond_1

    iget v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->displayDensity:F

    cmpl-float v0, v0, p4

    if-eqz v0, :cond_2

    .line 48
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->spline:Ljava/lang/reflect/Constructor;

    iget-object v2, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->density:Ljava/lang/reflect/Method;

    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    filled-new-array {v3, v4}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 49
    iget-object v2, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->generateDecay:Ljava/lang/reflect/Method;

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->decaySpec:Ljava/lang/Object;

    .line 50
    iput-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->floatDecay:Ljava/lang/Object;

    .line 51
    iput p4, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->displayDensity:F

    .line 53
    :cond_2
    iget-object p4, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->makeDecay:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->floatDecay:Ljava/lang/Object;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    filled-new-array {v0, v2, v3}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p4, v1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    .line 54
    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->target:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    cmpg-float v0, v0, p2

    if-gtz v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->preferDecay:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->springSpec:Ljava/lang/Object;

    iget-object v4, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->decaySpec:Ljava/lang/Object;

    .line 55
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    filled-new-array {v3, v4, v5, v6, v7}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_0

    .line 56
    :cond_3
    iget-object p4, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->makeSpring:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->springSpec:Ljava/lang/Object;

    iget-object v3, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->converter:Ljava/lang/Object;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    filled-new-array {v0, v3, v4, v5, p3}, [Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p4, v1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    .line 57
    :goto_0
    iget-object p3, p0, Ldev/oos/nativepanels/LockscreenQsRelease;->duration:Ljava/lang/reflect/Method;

    new-array v0, v2, [Ljava/lang/Object;

    invoke-virtual {p3, p4, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Long;

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    new-instance p3, Ldev/oos/nativepanels/LockscreenQsRelease$$ExternalSyntheticLambda0;

    invoke-direct {p3, p0, p4}, Ldev/oos/nativepanels/LockscreenQsRelease$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/LockscreenQsRelease;Ljava/lang/Object;)V

    invoke-static {p1, p2, v0, v1, p3}, Ldev/oos/nativepanels/LockscreenQsRelease$Curve;->sample(FFJLdev/oos/nativepanels/LockscreenQsRelease$Position;)Ldev/oos/nativepanels/LockscreenQsRelease$Curve;

    move-result-object p0

    return-object p0

    :cond_4
    :goto_1
    return-object v1
.end method
