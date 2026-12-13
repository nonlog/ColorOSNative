.class final Ldev/oos/nativepanels/ShadeBackdrop;
.super Ljava/lang/Object;
.source "ShadeBackdrop.java"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field private affectsAlpha:Ljava/lang/reflect/Field;

.field private behind:Landroid/view/View;

.field private behindAlpha:Ljava/lang/reflect/Field;

.field private behindTint:Ljava/lang/reflect/Field;

.field private blank:Ljava/lang/reflect/Field;

.field private blurRequest:Ljava/lang/reflect/Method;

.field private blurSupported:Ljava/lang/reflect/Method;

.field private bouncerTransition:Ljava/lang/reflect/Field;

.field private clearBlur:Ljava/lang/reflect/Method;

.field private color:Ljava/lang/reflect/Method;

.field private final controllers:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Landroid/view/View;",
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private depth:Ljava/lang/Object;

.field private expansion:Ljava/lang/reflect/Field;

.field private lastVendorAmount:F

.field private layer:Ljava/lang/reflect/Field;

.field private occluding:Ljava/lang/reflect/Field;

.field private onBlurApplied:Ljava/lang/reflect/Method;

.field private paintedColor:I

.field private paletteConfig:Landroid/content/res/Configuration;

.field private paletteHasBlur:Z

.field private panelColor:I

.field private ready:Z

.field private releasing:Z

.field private repository:Ljava/lang/reflect/Field;

.field private root:Ljava/lang/reflect/Field;

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field private scaleRequest:Ljava/lang/reflect/Method;

.field private schedule:Ljava/lang/reflect/Method;

.field private scrim:Ljava/lang/Object;

.field private setAmount:Ljava/lang/reflect/Method;

.field private setValue:Ljava/lang/reflect/Method;

.field private state:Ljava/lang/reflect/Field;

.field private transparent:Ljava/lang/reflect/Field;

.field private unlocking:Ljava/lang/reflect/Field;

.field private updateSpring:Ljava/lang/reflect/Method;

.field private vendor:Ljava/lang/reflect/Field;

.field private vendorAmount:Ljava/lang/reflect/Field;

.field private viewExt:Ljava/lang/reflect/Field;

.field private viewExtension:Ljava/lang/Object;

.field private windowBlur:Ljava/lang/reflect/Field;

.field private windowSupported:Ljava/lang/reflect/Field;


# direct methods
.method public static synthetic $r8$lambda$3NDdYRufrN4VcYJGJHIX_4gG1Uo(Ldev/oos/nativepanels/ShadeBackdrop;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeBackdrop;->lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$5gu6Jo3RlM4_h-f2fl1jACJrHJ8(Ldev/oos/nativepanels/ShadeBackdrop;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeBackdrop;->lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$BPBVN6jcYfPtSK0YjDZ1tGL9Bjw(Ldev/oos/nativepanels/ShadeBackdrop;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeBackdrop;->lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Y5gpA2Rntn5SfQe9uAMQ7b-b2Qw(Ldev/oos/nativepanels/ShadeBackdrop;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeBackdrop;->lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$iNJ0WvkSpEos7NgTxeJAo7XPB4M(Ldev/oos/nativepanels/ShadeBackdrop;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/ShadeBackdrop;->lambda$install$1(Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$m1VdUmgyh_slCmcKxEuRox8RXHU(Ldev/oos/nativepanels/ShadeBackdrop;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeBackdrop;->lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 1

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->controllers:Ljava/util/WeakHashMap;

    .line 29
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private applyTint()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 160
    iget v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->panelColor:I

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->expansion:Ljava/lang/reflect/Field;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v1

    invoke-static {v0, v1}, Ldev/oos/nativepanels/ShadeBackdrop;->tintAtExpansion(IF)I

    move-result v0

    .line 161
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behindTint:Ljava/lang/reflect/Field;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    iget v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->panelColor:I

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V

    .line 162
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behindAlpha:Ljava/lang/reflect/Field;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    ushr-int/lit8 v3, v0, 0x18

    int-to-float v3, v3

    const/high16 v4, 0x437f0000    # 255.0f

    div-float/2addr v3, v4

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Field;->setFloat(Ljava/lang/Object;F)V

    .line 163
    iget v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paintedColor:I

    if-eq v0, v1, :cond_0

    .line 164
    iput v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paintedColor:I

    .line 165
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method private synthetic lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 76
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 77
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    invoke-direct {p0, v1, p1}, Ldev/oos/nativepanels/ShadeBackdrop;->remember(Ljava/lang/Object;Landroid/view/View;)V

    return-object v0
.end method

.method private synthetic lambda$install$1(Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 81
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 82
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->root:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/ShadeBackdrop;->remember(Ljava/lang/Object;Landroid/view/View;)V

    :cond_0
    if-eqz p1, :cond_1

    .line 83
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    if-ne p1, p0, :cond_1

    const/4 p0, 0x0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 86
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    .line 87
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1

    .line 88
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->ready:Z

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->releasing:Z

    if-nez v1, :cond_0

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeBackdrop;->update(Ljava/lang/Object;)V

    :cond_0
    return-object p1
.end method

.method private synthetic lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 92
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 93
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    if-eqz v1, :cond_0

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->vendor:Ljava/lang/reflect/Field;

    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    if-ne v1, p1, :cond_0

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeBackdrop;->applyTint()V

    :cond_0
    return-object v0
.end method

.method private synthetic lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 97
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExtension:Ljava/lang/Object;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-eq v0, v1, :cond_0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    .line 98
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->lastVendorAmount:F

    const/4 p0, 0x0

    return-object p0
.end method

.method private synthetic lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 102
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-eq v0, v1, :cond_0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 103
    :cond_0
    iget v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paintedColor:I

    ushr-int/lit8 v0, v0, 0x18

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Canvas;

    iget p0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paintedColor:I

    invoke-virtual {p1, p0}, Landroid/graphics/Canvas;->drawColor(I)V

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private remember(Ljava/lang/Object;Landroid/view/View;)V
    .locals 1

    if-nez p2, :cond_0

    goto :goto_0

    .line 114
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p2

    .line 115
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->controllers:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p2}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_2

    .line 116
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eq v0, p1, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    return-void

    :cond_2
    :goto_1
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->controllers:Ljava/util/WeakHashMap;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p0, p2, v0}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method static tintAtExpansion(IF)I
    .locals 2

    .line 170
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    :cond_0
    ushr-int/lit8 p1, p0, 0x18

    int-to-float p1, p1

    mul-float/2addr p1, v1

    .line 171
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    shl-int/lit8 p1, p1, 0x18

    const v0, 0xffffff

    and-int/2addr p0, v0

    or-int/2addr p0, p1

    return p0
.end method

.method private update(Ljava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 120
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->layer:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v2, v1

    goto :goto_0

    .line 121
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->controllers:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/ref/WeakReference;

    :goto_0
    if-nez v2, :cond_1

    move-object v2, v1

    goto :goto_1

    .line 122
    :cond_1
    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    :goto_1
    if-nez v2, :cond_2

    move-object v3, v1

    goto :goto_2

    .line 123
    :cond_2
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->root:Ljava/lang/reflect/Field;

    invoke-virtual {v3, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    .line 124
    :goto_2
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v4, v4, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v4}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v4

    if-eqz v3, :cond_9

    if-eqz v4, :cond_9

    .line 125
    iget-object v5, v4, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v5}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v5

    if-nez v5, :cond_9

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v5

    if-eqz v5, :cond_9

    iget-object v4, v4, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    .line 126
    invoke-virtual {v4}, Landroid/widget/FrameLayout;->getRootView()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v5

    if-ne v4, v5, :cond_9

    invoke-virtual {v3}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    if-ne v3, v4, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->state:Ljava/lang/reflect/Field;

    .line 127
    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Enum;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v3

    const-string v4, "UNLOCKED"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->transparent:Ljava/lang/reflect/Field;

    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->blank:Ljava/lang/reflect/Field;

    .line 128
    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->affectsAlpha:Ljava/lang/reflect/Field;

    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->occluding:Ljava/lang/reflect/Field;

    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->unlocking:Ljava/lang/reflect/Field;

    .line 129
    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->bouncerTransition:Ljava/lang/reflect/Field;

    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->windowSupported:Ljava/lang/reflect/Field;

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->windowBlur:Ljava/lang/reflect/Field;

    .line 130
    invoke-virtual {v4, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3, v4}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->ensureWindowBlurSupported(Ljava/lang/reflect/Field;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto/16 :goto_3

    .line 134
    :cond_3
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    const/4 v4, 0x0

    if-ne v0, v3, :cond_4

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    if-eq v2, v3, :cond_6

    .line 135
    :cond_4
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeBackdrop;->release()V

    .line 136
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExt:Ljava/lang/reflect/Field;

    invoke-virtual {v3, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 137
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setAmount:Ljava/lang/reflect/Method;

    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    goto/16 :goto_4

    .line 138
    :cond_5
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->vendorAmount:Ljava/lang/reflect/Field;

    invoke-virtual {v5, v3}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v5

    .line 139
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setAmount:Ljava/lang/reflect/Method;

    const/4 v7, 0x0

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    const-string v9, "Android shade background"

    filled-new-array {v8, v9}, [Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v6, v3, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    iput-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    .line 141
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExtension:Ljava/lang/Object;

    .line 142
    iput v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->lastVendorAmount:F

    .line 143
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    .line 144
    iput-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    .line 145
    invoke-virtual {v0, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 146
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->updateSpring:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->expansion:Ljava/lang/reflect/Field;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    invoke-virtual {v3, v5}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    filled-new-array {v2, v3, v5, v6}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->schedule:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    new-array v2, v4, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    :cond_6
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->blurSupported:Ljava/lang/reflect/Method;

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    new-array v2, v4, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    .line 150
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    .line 151
    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paletteHasBlur:Z

    if-ne v2, p1, :cond_7

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paletteConfig:Landroid/content/res/Configuration;

    invoke-virtual {v0, v2}, Landroid/content/res/Configuration;->equals(Landroid/content/res/Configuration;)Z

    move-result v2

    if-nez v2, :cond_8

    .line 152
    :cond_7
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->color:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    const/4 v5, 0x1

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    filled-new-array {v3, v4, v5}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->panelColor:I

    .line 153
    new-instance v1, Landroid/content/res/Configuration;

    invoke-direct {v1, v0}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    iput-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paletteConfig:Landroid/content/res/Configuration;

    .line 154
    iput-boolean p1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paletteHasBlur:Z

    .line 156
    :cond_8
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeBackdrop;->applyTint()V

    return-void

    .line 131
    :cond_9
    :goto_3
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    if-ne p1, v0, :cond_a

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeBackdrop;->release()V

    :cond_a
    :goto_4
    return-void
.end method


# virtual methods
.method install()V
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 32
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.statusbar.NotificationShadeDepthController"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 33
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.oplus.systemui.statusbar.NotificationShadeDepthControllerExImp"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 34
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.statusbar.phone.ScrimController"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 35
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.oplus.systemui.statusbar.phone.ScrimControllerExImp"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 36
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "com.android.systemui.scrim.ScrimView"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 37
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "com.oplus.systemui.scrim.ScrimViewExImp"

    invoke-virtual {v5, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 38
    const-string v6, "root"

    invoke-static {v0, v6}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->root:Ljava/lang/reflect/Field;

    .line 39
    const-string v6, "windowRootViewBlurInteractor"

    invoke-static {v0, v6}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->windowBlur:Ljava/lang/reflect/Field;

    .line 40
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v6

    .line 41
    const-string v7, "isBlurredWallpaperOnShadeSupported"

    invoke-static {v6, v7}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    iput-object v7, p0, Ldev/oos/nativepanels/ShadeBackdrop;->windowSupported:Ljava/lang/reflect/Field;

    .line 42
    const-string v7, "repository"

    invoke-static {v6, v7}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    iput-object v7, p0, Ldev/oos/nativepanels/ShadeBackdrop;->repository:Ljava/lang/reflect/Field;

    const/4 v7, 0x2

    .line 43
    new-array v8, v7, [Ljava/lang/Class;

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v10, 0x0

    aput-object v9, v8, v10

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v11, 0x1

    aput-object v9, v8, v11

    const-string v9, "requestBlurForShade"

    invoke-static {v6, v9, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->clearBlur:Ljava/lang/reflect/Method;

    .line 44
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->repository:Ljava/lang/reflect/Field;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v6

    const-string v8, "getBlurRequestedByShade"

    new-array v9, v10, [Ljava/lang/Class;

    invoke-static {v6, v8, v9}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->blurRequest:Ljava/lang/reflect/Method;

    .line 45
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->repository:Ljava/lang/reflect/Field;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v6

    const-string v8, "getScaleRequestedByShade"

    new-array v9, v10, [Ljava/lang/Class;

    invoke-static {v6, v8, v9}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scaleRequest:Ljava/lang/reflect/Method;

    .line 46
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->blurRequest:Ljava/lang/reflect/Method;

    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v6

    new-array v8, v11, [Ljava/lang/Class;

    const-class v9, Ljava/lang/Object;

    aput-object v9, v8, v10

    const-string v9, "setValue"

    invoke-static {v6, v9, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setValue:Ljava/lang/reflect/Method;

    .line 47
    const-string v6, "controller"

    invoke-static {v1, v6}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    .line 48
    const-string v8, "mState"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->state:Ljava/lang/reflect/Field;

    .line 49
    const-string v8, "mScrimBehind"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->layer:Ljava/lang/reflect/Field;

    .line 50
    const-string v8, "mExt"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    iput-object v9, p0, Ldev/oos/nativepanels/ShadeBackdrop;->vendor:Ljava/lang/reflect/Field;

    .line 51
    invoke-static {v4, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExt:Ljava/lang/reflect/Field;

    .line 52
    const-string v8, "mPanelExpansionFraction"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->expansion:Ljava/lang/reflect/Field;

    .line 53
    const-string v8, "mTransparentScrimBackground"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->transparent:Ljava/lang/reflect/Field;

    .line 54
    const-string v8, "mBlankScreen"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->blank:Ljava/lang/reflect/Field;

    .line 55
    const-string v8, "mExpansionAffectsAlpha"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->affectsAlpha:Ljava/lang/reflect/Field;

    .line 56
    const-string v8, "mOccludeAnimationPlaying"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->occluding:Ljava/lang/reflect/Field;

    .line 57
    const-string v8, "mAnimatingPanelExpansionOnUnlock"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->unlocking:Ljava/lang/reflect/Field;

    .line 58
    const-string v8, "mIsBouncerToGoneTransitionRunning"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->bouncerTransition:Ljava/lang/reflect/Field;

    .line 59
    const-string v8, "mBehindTint"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behindTint:Ljava/lang/reflect/Field;

    .line 60
    const-string v8, "mBehindAlpha"

    invoke-static {v2, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behindAlpha:Ljava/lang/reflect/Field;

    .line 61
    const-string v8, "blurAmount"

    invoke-static {v5, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->vendorAmount:Ljava/lang/reflect/Field;

    .line 62
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.shade.ui.ShadeColors"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const/4 v9, 0x3

    new-array v12, v9, [Ljava/lang/Class;

    const-class v13, Landroid/content/Context;

    aput-object v13, v12, v10

    sget-object v13, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v11

    sget-object v13, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v7

    const-string v13, "shadePanel"

    invoke-static {v8, v13, v12}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->color:Ljava/lang/reflect/Method;

    .line 64
    const-string v8, "isBlurCurrentlySupported"

    new-array v12, v10, [Ljava/lang/Class;

    invoke-static {v2, v8, v12}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->blurSupported:Ljava/lang/reflect/Method;

    .line 65
    new-array v8, v7, [Ljava/lang/Class;

    sget-object v12, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v12, v8, v10

    const-class v12, Ljava/lang/String;

    aput-object v12, v8, v11

    const-string v12, "setBlurAmount"

    invoke-static {v5, v12, v8}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setAmount:Ljava/lang/reflect/Method;

    .line 66
    const-string v8, "scheduleUpdate"

    new-array v12, v10, [Ljava/lang/Class;

    invoke-static {v0, v8, v12}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeBackdrop;->schedule:Ljava/lang/reflect/Method;

    const/4 v8, 0x4

    .line 67
    new-array v12, v8, [Ljava/lang/Class;

    sget-object v13, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v10

    sget-object v13, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v11

    sget-object v13, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v7

    sget-object v13, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v9

    const-string v13, "updateShadeAnimationBlur"

    invoke-static {v0, v13, v12}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    iput-object v12, p0, Ldev/oos/nativepanels/ShadeBackdrop;->updateSpring:Ljava/lang/reflect/Method;

    .line 68
    new-array v12, v9, [Ljava/lang/Class;

    aput-object v0, v12, v10

    sget-object v13, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v11

    sget-object v13, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v13, v12, v7

    const-string v13, "access$onBlurApplied"

    invoke-static {v0, v13, v12}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    iput-object v12, p0, Ldev/oos/nativepanels/ShadeBackdrop;->onBlurApplied:Ljava/lang/reflect/Method;

    .line 69
    const-string v12, "applyState$1"

    new-array v13, v10, [Ljava/lang/Class;

    invoke-static {v2, v12, v13}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    .line 70
    const-string v13, "setExtraScrimState"

    new-array v14, v10, [Ljava/lang/Class;

    invoke-static {v3, v13, v14}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 71
    const-string v13, "isOplusLogic"

    new-array v14, v10, [Ljava/lang/Class;

    invoke-static {v1, v13, v14}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 72
    new-array v13, v11, [Ljava/lang/Class;

    const-class v14, Landroid/graphics/Canvas;

    aput-object v14, v13, v10

    const-string v14, "onDraw"

    invoke-static {v4, v14, v13}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 73
    new-array v13, v11, [Ljava/lang/Class;

    const-class v14, Landroid/view/View;

    aput-object v14, v13, v10

    const-string v14, "setRoot"

    invoke-static {v0, v14, v13}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 74
    const-string v13, "applyAndDispatchState"

    new-array v14, v10, [Ljava/lang/Class;

    invoke-static {v2, v13, v14}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 75
    iget-object v13, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v13, v13, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v13, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v13, "native-panels:shade-depth-window"

    invoke-interface {v0, v13}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v13, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda0;

    invoke-direct {v13, p0}, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/ShadeBackdrop;)V

    invoke-interface {v0, v13}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 80
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:shade-native-depth"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0, v6}, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/ShadeBackdrop;Ljava/lang/reflect/Field;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 85
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v12}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:shade-backdrop-state"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/ShadeBackdrop;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 91
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:shade-backdrop-alpha"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/ShadeBackdrop;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 96
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setAmount:Ljava/lang/reflect/Method;

    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:shade-single-blur"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda4;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/ShadeBackdrop;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 101
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v4}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:shade-material-tint"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda5;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ShadeBackdrop$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/ShadeBackdrop;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    const/4 v0, 0x5

    .line 106
    new-array v1, v0, [Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->schedule:Ljava/lang/reflect/Method;

    aput-object v3, v1, v10

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->updateSpring:Ljava/lang/reflect/Method;

    aput-object v3, v1, v11

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->onBlurApplied:Ljava/lang/reflect/Method;

    aput-object v3, v1, v7

    aput-object v2, v1, v9

    new-array v2, v7, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v10

    const-class v3, Ljava/lang/String;

    aput-object v3, v2, v11

    .line 107
    const-string v3, "setBlurAndScaleAmount"

    invoke-static {v5, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    aput-object v2, v1, v8

    :goto_0
    if-ge v10, v0, :cond_0

    .line 106
    aget-object v2, v1, v10

    .line 108
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_0

    .line 109
    :cond_0
    iput-boolean v11, p0, Ldev/oos/nativepanels/ShadeBackdrop;->ready:Z

    return-void
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 204
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeBackdrop;->release()V

    :cond_0
    return-void
.end method

.method release()V
    .locals 12

    .line 175
    const-string v0, "Restore shade background"

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    if-eqz v1, :cond_2

    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->releasing:Z

    if-eqz v2, :cond_0

    goto/16 :goto_4

    :cond_0
    const/4 v2, 0x1

    .line 176
    iput-boolean v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->releasing:Z

    .line 178
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExtension:Ljava/lang/Object;

    const/4 v3, 0x0

    const/4 v4, 0x0

    .line 180
    :try_start_0
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->updateSpring:Ljava/lang/reflect/Method;

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v8, 0x0

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    filled-new-array {v7, v9, v10, v11}, [Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->windowBlur:Ljava/lang/reflect/Field;

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 184
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->clearBlur:Ljava/lang/reflect/Method;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v9, v10}, [Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v6, v5, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-nez v6, :cond_1

    .line 185
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->repository:Ljava/lang/reflect/Field;

    invoke-virtual {v6, v5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 186
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setValue:Ljava/lang/reflect/Method;

    iget-object v9, p0, Ldev/oos/nativepanels/ShadeBackdrop;->blurRequest:Ljava/lang/reflect/Method;

    new-array v10, v4, [Ljava/lang/Object;

    invoke-virtual {v9, v5, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v6, v9, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setValue:Ljava/lang/reflect/Method;

    iget-object v9, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scaleRequest:Ljava/lang/reflect/Method;

    new-array v10, v4, [Ljava/lang/Object;

    invoke-virtual {v9, v5, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v6, v5, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    :cond_1
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->onBlurApplied:Ljava/lang/reflect/Method;

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    filled-new-array {v6, v7, v8}, [Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 192
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    .line 193
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExtension:Ljava/lang/Object;

    .line 194
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paletteConfig:Landroid/content/res/Configuration;

    .line 195
    iput v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paintedColor:I

    .line 196
    invoke-virtual {v1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 197
    :try_start_1
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setAmount:Ljava/lang/reflect/Method;

    iget v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->lastVendorAmount:F

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :catchall_0
    move-exception v5

    goto :goto_2

    :catch_1
    move-exception v5

    .line 190
    :try_start_2
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v6, v6, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v6, v6, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v6, v5}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 192
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    .line 193
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExtension:Ljava/lang/Object;

    .line 194
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paletteConfig:Landroid/content/res/Configuration;

    .line 195
    iput v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paintedColor:I

    .line 196
    invoke-virtual {v1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 197
    :try_start_3
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setAmount:Ljava/lang/reflect/Method;

    iget v5, p0, Ldev/oos/nativepanels/ShadeBackdrop;->lastVendorAmount:F

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_1

    :catch_2
    move-exception v0

    .line 198
    :goto_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 199
    :goto_1
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 200
    iput-boolean v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->releasing:Z

    goto :goto_4

    .line 192
    :goto_2
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->behind:Landroid/view/View;

    .line 193
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->depth:Ljava/lang/Object;

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->scrim:Ljava/lang/Object;

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->viewExtension:Ljava/lang/Object;

    .line 194
    iput-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paletteConfig:Landroid/content/res/Configuration;

    .line 195
    iput v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->paintedColor:I

    .line 196
    invoke-virtual {v1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 197
    :try_start_4
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeBackdrop;->setAmount:Ljava/lang/reflect/Method;

    iget v6, p0, Ldev/oos/nativepanels/ShadeBackdrop;->lastVendorAmount:F

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    filled-new-array {v6, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_3

    :catch_3
    move-exception v0

    .line 198
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeBackdrop;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 199
    :goto_3
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 200
    iput-boolean v4, p0, Ldev/oos/nativepanels/ShadeBackdrop;->releasing:Z

    .line 201
    throw v5

    :cond_2
    :goto_4
    return-void
.end method
