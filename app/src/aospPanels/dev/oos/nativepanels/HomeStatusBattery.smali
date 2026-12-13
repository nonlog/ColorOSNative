.class final Ldev/oos/nativepanels/HomeStatusBattery;
.super Landroid/widget/FrameLayout;
.source "HomeStatusBattery.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;,
        Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;
    }
.end annotation


# instance fields
.field private final accessibility:Ldev/oos/nativepanels/BatteryAccessibility;

.field private adjacentSlot:Ljava/lang/String;

.field private final applyGap:Ljava/lang/Runnable;

.field private final attributionSpace:Landroid/widget/Space;

.field private final bar:Landroid/view/View;

.field private final battery:Ldev/oos/nativepanels/ShadeBattery;

.field private final bounds:Landroid/graphics/RectF;

.field private final chargingIndicator:Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;

.field private final checkIcons:Ljava/lang/Runnable;

.field private final contentOffset:Ljava/lang/reflect/Method;

.field private final currentIcon:Ljava/lang/reflect/Method;

.field private endPadding:Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

.field private extraWidth:I

.field private failed:Z

.field private final frameSize:Ldev/oos/nativepanels/BatteryFrameSize;

.field private final icon:Landroid/view/View;

.field private final iconLayout:Landroid/view/View$OnLayoutChangeListener;

.field private icons:Landroid/view/ViewGroup;

.field private final keyguard:Z

.field private lastForeground:I

.field private mobileAdjacent:Z

.field private final observer:Landroid/database/ContentObserver;

.field private final oldStyle:Landroid/view/View;

.field private final original:Landroid/widget/LinearLayout;

.field private pendingGap:Z

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field private ready:Z

.field private receiverRegistered:Z

.field private requiredExtraWidth:I

.field private settings:Landroid/content/ContentResolver;

.field private statusTint:Ldev/oos/nativepanels/StatusBarBatteryTint;

.field private final tintColor:Ljava/lang/reflect/Method;

.field private final users:Landroid/content/BroadcastReceiver;


# direct methods
.method public static synthetic $r8$lambda$AtsRKiMRkD5zovG8E-sEYlu8k9E(Ldev/oos/nativepanels/HomeStatusBattery;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/HomeStatusBattery;->lambda$new$1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$NpDz8XxXzNPAxEDJFIqiG3HTUIo(Ldev/oos/nativepanels/HomeStatusBattery;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->refreshIcons()V

    return-void
.end method

.method public static synthetic $r8$lambda$eTfm1jWrovLHeDFSeS8BPMGoVOo(Ldev/oos/nativepanels/HomeStatusBattery;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->applyPostedGap()V

    return-void
.end method

.method public static synthetic $r8$lambda$w8Cat9hOcxmP2A_N-Oa_MVyosP0(Ldev/oos/nativepanels/HomeStatusBattery;Landroid/view/View;IIIIIIII)V
    .locals 0

    invoke-direct/range {p0 .. p9}, Ldev/oos/nativepanels/HomeStatusBattery;->lambda$new$0(Landroid/view/View;IIIIIIII)V

    return-void
.end method

.method static bridge synthetic -$$Nest$mobserveUser(Ldev/oos/nativepanels/HomeStatusBattery;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->observeUser()V

    return-void
.end method

.method static bridge synthetic -$$Nest$mreadStyle(Ldev/oos/nativepanels/HomeStatusBattery;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->readStyle()V

    return-void
.end method

.method private constructor <init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 79
    invoke-virtual {p2}, Landroid/widget/LinearLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 22
    const-string v0, "unknown"

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->adjacentSlot:Ljava/lang/String;

    .line 25
    new-instance v0, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/HomeStatusBattery;)V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->applyGap:Ljava/lang/Runnable;

    .line 31
    new-instance v0, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda1;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/HomeStatusBattery;)V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->checkIcons:Ljava/lang/Runnable;

    .line 32
    new-instance v0, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda2;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/HomeStatusBattery;)V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->iconLayout:Landroid/view/View$OnLayoutChangeListener;

    .line 43
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    .line 50
    new-instance v0, Ldev/oos/nativepanels/HomeStatusBattery$1;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/HomeStatusBattery$1;-><init>(Ldev/oos/nativepanels/HomeStatusBattery;)V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->users:Landroid/content/BroadcastReceiver;

    .line 80
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->r:Ldev/oos/nativepanels/PanelRuntime;

    .line 81
    iput-object p3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bar:Landroid/view/View;

    .line 82
    iput-object p2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    .line 83
    iput-boolean p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->keyguard:Z

    .line 84
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getContext()Landroid/content/Context;

    move-result-object p3

    .line 85
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    const-string v0, "battery_icon_view"

    const-string v1, "id"

    const-string v2, "com.android.systemui"

    invoke-virtual {p4, v0, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p2, p4}, Landroid/widget/LinearLayout;->requireViewById(I)Landroid/view/View;

    move-result-object p4

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icon:Landroid/view/View;

    .line 86
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    const-string v0, "battery_content"

    invoke-virtual {p4, v0, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p2, p4}, Landroid/widget/LinearLayout;->requireViewById(I)Landroid/view/View;

    move-result-object p4

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->oldStyle:Landroid/view/View;

    .line 87
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    const-string v0, "battery_charge_icon"

    invoke-virtual {p4, v0, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p4

    .line 88
    new-instance v0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;

    const/4 v1, 0x0

    if-nez p4, :cond_0

    move-object p4, v1

    goto :goto_0

    :cond_0
    invoke-virtual {p2, p4}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object p4

    :goto_0
    invoke-direct {v0, p4}, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;-><init>(Landroid/view/View;)V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->chargingIndicator:Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;

    .line 89
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p4

    const-string v0, "getBatteryIcon"

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    invoke-static {p4, v0, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p4

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->currentIcon:Ljava/lang/reflect/Method;

    .line 90
    invoke-virtual {p4}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object p4

    const-string v0, "getTintColor"

    new-array v3, v2, [Ljava/lang/Class;

    invoke-static {p4, v0, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p4

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->tintColor:Ljava/lang/reflect/Method;

    .line 91
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p4

    const-string v0, "getTransXForCoord"

    new-array v3, v2, [Ljava/lang/Class;

    invoke-static {p4, v0, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p4

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->contentOffset:Ljava/lang/reflect/Method;

    .line 92
    invoke-static {p1}, Ldev/oos/nativepanels/BatteryFrameSize;->read(Ldev/oos/nativepanels/PanelRuntime;)Ldev/oos/nativepanels/BatteryFrameSize;

    move-result-object p4

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->frameSize:Ldev/oos/nativepanels/BatteryFrameSize;

    .line 93
    new-instance p4, Landroid/widget/Space;

    invoke-direct {p4, p3}, Landroid/widget/Space;-><init>(Landroid/content/Context;)V

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->attributionSpace:Landroid/widget/Space;

    const/4 v0, 0x2

    .line 94
    invoke-virtual {p4, v0}, Landroid/widget/Space;->setImportantForAccessibility(I)V

    .line 95
    new-instance p4, Ldev/oos/nativepanels/ShadeBattery;

    const/4 v3, -0x1

    invoke-direct {p4, p1, p3, v3}, Ldev/oos/nativepanels/ShadeBattery;-><init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/content/Context;I)V

    iput-object p4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    .line 96
    iget-object p3, p4, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    const/4 v3, 0x4

    invoke-virtual {p3, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 97
    new-instance p3, Ldev/oos/nativepanels/BatteryAccessibility;

    new-instance v3, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda3;

    invoke-direct {v3, p0}, Ldev/oos/nativepanels/HomeStatusBattery$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/HomeStatusBattery;)V

    invoke-direct {p3, p2, v3}, Ldev/oos/nativepanels/BatteryAccessibility;-><init>(Landroid/view/View;Ljava/util/function/UnaryOperator;)V

    iput-object p3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->accessibility:Ldev/oos/nativepanels/BatteryAccessibility;

    .line 99
    iget-object p2, p4, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, Landroid/view/View;->setPivotX(F)V

    .line 100
    iget-object p2, p4, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    invoke-virtual {p2, p3}, Landroid/view/View;->setPivotY(F)V

    .line 102
    iget-object p2, p4, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    invoke-virtual {p2, v0, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 103
    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/HomeStatusBattery;->setClipChildren(Z)V

    .line 104
    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/HomeStatusBattery;->setClipToPadding(Z)V

    .line 105
    iget-object p2, p4, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    new-instance p3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 p4, -0x2

    invoke-direct {p3, p4, p4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, p2, p3}, Ldev/oos/nativepanels/HomeStatusBattery;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    new-instance p2, Ldev/oos/nativepanels/HomeStatusBattery$2;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    invoke-direct {p2, p0, p1}, Ldev/oos/nativepanels/HomeStatusBattery$2;-><init>(Ldev/oos/nativepanels/HomeStatusBattery;Landroid/os/Handler;)V

    iput-object p2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->observer:Landroid/database/ContentObserver;

    return-void
.end method

.method private applyIconGap(Z)V
    .locals 2

    .line 323
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    if-nez v0, :cond_0

    return-void

    .line 324
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->endPadding:Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    const/4 v1, 0x1

    invoke-static {v1, p1, p0}, Ldev/oos/nativepanels/HomeStatusBattery;->cellInset(ZZF)I

    move-result p0

    invoke-virtual {v0, p0}, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->set(I)V

    return-void
.end method

.method private applyPostedGap()V
    .locals 2

    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->pendingGap:Z

    .line 29
    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->mobileAdjacent:Z

    if-eqz v1, :cond_0

    const/4 v0, 0x1

    :cond_0
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->applyIconGap(Z)V

    return-void
.end method

.method static artworkAlpha(IFF)F
    .locals 1

    .line 298
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    move-result p0

    int-to-float p0, p0

    const/high16 v0, 0x437f0000    # 255.0f

    div-float/2addr p0, v0

    mul-float/2addr p0, p1

    mul-float/2addr p0, p2

    return p0
.end method

.method static artworkLeft(FZZF)F
    .locals 0

    if-nez p1, :cond_0

    return p0

    :cond_0
    const/high16 p1, 0x40000000    # 2.0f

    mul-float/2addr p3, p1

    .line 366
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    move-result p1

    if-eqz p2, :cond_1

    goto :goto_0

    :cond_1
    neg-int p1, p1

    :goto_0
    int-to-float p1, p1

    add-float/2addr p0, p1

    return p0
.end method

.method static cellInset(ZZF)I
    .locals 0

    if-eqz p0, :cond_0

    if-eqz p1, :cond_0

    const/high16 p0, 0x40000000    # 2.0f

    mul-float/2addr p2, p0

    .line 357
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method static extraWidth(IIF)I
    .locals 1

    const/4 v0, 0x0

    sub-int/2addr p0, p1

    .line 193
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    int-to-float p0, p0

    mul-float/2addr p0, p2

    float-to-double p0, p0

    invoke-static {p0, p1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p0

    double-to-int p0, p0

    return p0
.end method

.method private fallback(Ljava/lang/Throwable;)V
    .locals 1

    const/4 v0, 0x1

    .line 184
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->failed:Z

    const/4 v0, 0x0

    .line 185
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    .line 186
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->scheduleGap()V

    .line 187
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->requestLayout()V

    .line 188
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->invalidate()V

    .line 189
    const-string v0, "display"

    invoke-direct {p0, v0, p1}, Ldev/oos/nativepanels/HomeStatusBattery;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method static hasOwners(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const/4 v0, 0x2

    .line 55
    new-array v1, v0, [Ljava/lang/String;

    const-string v2, "androidx.lifecycle.ViewTreeLifecycleOwner"

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const-string v2, "androidx.savedstate.ViewTreeSavedStateRegistryOwner"

    const/4 v4, 0x1

    aput-object v2, v1, v4

    move v2, v3

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v5, v1, v2

    .line 56
    invoke-virtual {p0, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    new-array v6, v4, [Ljava/lang/Class;

    const-class v7, Landroid/view/View;

    aput-object v7, v6, v3

    const-string v7, "get"

    invoke-virtual {v5, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    const/4 v6, 0x0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_0

    return v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v4
.end method

.method static install(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 62
    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/widget/LinearLayout;

    if-eqz v1, :cond_2

    check-cast v0, Landroid/widget/LinearLayout;

    .line 63
    new-instance v1, Ldev/oos/nativepanels/HomeStatusBattery;

    invoke-direct {v1, p0, p1, p2, p3}, Ldev/oos/nativepanels/HomeStatusBattery;-><init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;Z)V

    .line 64
    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->indexOfChild(Landroid/view/View;)I

    move-result p0

    .line 65
    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    .line 66
    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->removeViewAt(I)V

    .line 68
    :try_start_0
    new-instance p3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x2

    const/4 v3, -0x1

    invoke-direct {p3, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v2, p3}, Ldev/oos/nativepanels/HomeStatusBattery;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 69
    invoke-virtual {v0, v1, p0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p3

    .line 71
    invoke-virtual {v1}, Ldev/oos/nativepanels/HomeStatusBattery;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-ne v2, v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->removeView(Landroid/view/View;)V

    .line 72
    :cond_0
    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-ne v2, v1, :cond_1

    invoke-virtual {v1, p1}, Ldev/oos/nativepanels/HomeStatusBattery;->removeView(Landroid/view/View;)V

    .line 73
    :cond_1
    invoke-virtual {v0, p1, p0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 74
    throw p3

    .line 62
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Unexpected battery parent"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private synthetic lambda$new$0(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 32
    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->checkIcons:Ljava/lang/Runnable;

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method private synthetic lambda$new$1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 1

    .line 98
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeBattery;->completedDescription(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0

    :cond_0
    return-object p1
.end method

.method private observeUser()V
    .locals 6

    .line 165
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->settings:Landroid/content/ContentResolver;

    if-eqz v0, :cond_0

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->observer:Landroid/database/ContentObserver;

    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    const/4 v0, 0x0

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->settings:Landroid/content/ContentResolver;

    .line 167
    :cond_0
    :try_start_0
    const-class v0, Landroid/content/Context;

    const-string v1, "createContextAsUser"

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Class;

    const-class v3, Landroid/os/UserHandle;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x1

    aput-object v3, v2, v5

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 168
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v2}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v2, v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    .line 169
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    .line 170
    const-string v1, "display_power_percent"

    invoke-static {v1}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->observer:Landroid/database/ContentObserver;

    invoke-virtual {v0, v1, v4, v2}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 171
    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->settings:Landroid/content/ContentResolver;

    .line 172
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->readStyle()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 173
    const-string v1, "percentage"

    invoke-direct {p0, v1, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private readStyle()V
    .locals 3

    .line 177
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->settings:Landroid/content/ContentResolver;

    if-nez v0, :cond_0

    goto :goto_0

    .line 178
    :cond_0
    const-string v1, "display_power_percent"

    const/4 v2, -0x1

    invoke-static {v0, v1, v2}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v0

    .line 179
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->insidePercent(I)Z

    move-result v0

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeBattery;->showDigits(Z)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 180
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->fallback(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method private refreshIcons()V
    .locals 2

    .line 34
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->homeBattery:Ldev/oos/nativepanels/HomeBatteryHook;

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1, p0}, Ldev/oos/nativepanels/HomeBatteryHook;->updateNeighbour(Landroid/view/ViewGroup;Ldev/oos/nativepanels/HomeStatusBattery;)V

    :cond_0
    return-void
.end method

.method private releaseTint()V
    .locals 2

    .line 158
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->statusTint:Ldev/oos/nativepanels/StatusBarBatteryTint;

    if-nez v0, :cond_0

    return-void

    .line 159
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Ldev/oos/nativepanels/StatusBarBatteryTint;->detach()V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 160
    const-string v1, "tint detach"

    invoke-direct {p0, v1, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    const/4 v0, 0x0

    .line 161
    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->statusTint:Ldev/oos/nativepanels/StatusBarBatteryTint;

    return-void
.end method

.method private scheduleGap()V
    .locals 3

    .line 315
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->pendingGap:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 316
    :cond_0
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->mobileAdjacent:Z

    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/HomeStatusBattery;->cellInset(ZZF)I

    move-result v0

    .line 317
    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->endPadding:Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->needs(I)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    .line 318
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->pendingGap:Z

    .line 319
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->applyGap:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_0
    return-void
.end method

.method private setExtraWidth(I)Z
    .locals 5

    .line 197
    iget v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->extraWidth:I

    const/4 v1, 0x0

    if-ne p1, v0, :cond_0

    return v1

    .line 198
    :cond_0
    iput p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->extraWidth:I

    const/4 v0, 0x1

    if-nez p1, :cond_1

    .line 200
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->attributionSpace:Landroid/widget/Space;

    invoke-virtual {p1, p0}, Landroid/widget/LinearLayout;->removeView(Landroid/view/View;)V

    goto :goto_0

    .line 201
    :cond_1
    iget-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->attributionSpace:Landroid/widget/Space;

    invoke-virtual {v2}, Landroid/widget/Space;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-nez v2, :cond_2

    .line 203
    iget-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icon:Landroid/view/View;

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->indexOfChild(Landroid/view/View;)I

    move-result v2

    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->oldStyle:Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->indexOfChild(Landroid/view/View;)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v2, v0

    .line 204
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->attributionSpace:Landroid/widget/Space;

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v4, p1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, p0, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    goto :goto_0

    .line 206
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->attributionSpace:Landroid/widget/Space;

    invoke-virtual {v1}, Landroid/widget/Space;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    .line 207
    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 208
    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->attributionSpace:Landroid/widget/Space;

    invoke-virtual {p0, v1}, Landroid/widget/Space;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :goto_0
    return v0
.end method

.method static slotWidth(IF)I
    .locals 1

    const/high16 v0, 0x40000000    # 2.0f

    mul-float/2addr p1, v0

    .line 361
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    sub-int/2addr p0, p1

    const/4 p1, 0x0

    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method private updateBatteryArtwork()Z
    .locals 11

    .line 228
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->failed:Z

    const/4 v1, 0x0

    if-nez v0, :cond_b

    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_3

    .line 229
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icon:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icon:Landroid/view/View;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->oldStyle:Landroid/view/View;

    .line 230
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v2

    if-eqz v2, :cond_2

    return v1

    .line 232
    :cond_2
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->currentIcon:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_3

    return v1

    .line 234
    :cond_3
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->tintColor:Ljava/lang/reflect/Method;

    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 235
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->statusTint:Ldev/oos/nativepanels/StatusBarBatteryTint;

    if-eqz v3, :cond_4

    invoke-virtual {v3, v0, v2}, Ldev/oos/nativepanels/StatusBarBatteryTint;->color(Landroid/view/View;I)I

    move-result v2

    :cond_4
    const/high16 v3, -0x1000000

    or-int/2addr v3, v2

    .line 237
    iget v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->lastForeground:I

    if-eq v3, v4, :cond_5

    .line 238
    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    invoke-virtual {v4, v3}, Ldev/oos/nativepanels/ShadeBattery;->tint(I)V

    .line 239
    iput v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->lastForeground:I

    .line 241
    :cond_5
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v5

    int-to-float v5, v5

    const/4 v6, 0x0

    invoke-virtual {v3, v6, v6, v4, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 242
    invoke-virtual {v0}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v3, v4}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 243
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v4

    int-to-float v4, v4

    iget-object v5, p0, Ldev/oos/nativepanels/HomeStatusBattery;->contentOffset:Ljava/lang/reflect/Method;

    iget-object v7, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    new-array v8, v1, [Ljava/lang/Object;

    invoke-virtual {v5, v7, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Float;

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    add-float/2addr v4, v5

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v3, v4, v5}, Landroid/graphics/RectF;->offset(FF)V

    .line 244
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {v3}, Landroid/widget/LinearLayout;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v3, v4}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 245
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {v4}, Landroid/widget/LinearLayout;->getLeft()I

    move-result v4

    int-to-float v4, v4

    iget-object v5, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getTop()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v3, v4, v5}, Landroid/graphics/RectF;->offset(FF)V

    .line 246
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    iget-object v3, v3, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    .line 247
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v4

    if-lez v4, :cond_a

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v4

    if-gtz v4, :cond_6

    goto/16 :goto_2

    .line 248
    :cond_6
    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->frameSize:Ldev/oos/nativepanels/BatteryFrameSize;

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v5

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/BatteryFrameSize;->normalWidth(I)I

    move-result v4

    int-to-float v5, v4

    .line 249
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v7

    int-to-float v7, v7

    iget-object v8, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v8}, Landroid/graphics/RectF;->width()F

    move-result v8

    iget-object v9, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v9}, Landroid/graphics/RectF;->height()F

    move-result v9

    invoke-static {v5, v7, v8, v9}, Ldev/oos/nativepanels/BatteryFrameSize;->fitScale(FFFF)F

    move-result v7

    cmpg-float v6, v7, v6

    if-gtz v6, :cond_7

    return v1

    .line 251
    :cond_7
    invoke-virtual {v3, v7}, Landroid/view/View;->setScaleX(F)V

    .line 252
    invoke-virtual {v3, v7}, Landroid/view/View;->setScaleY(F)V

    .line 253
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v6

    invoke-static {v6, v4, v7}, Ldev/oos/nativepanels/HomeStatusBattery;->extraWidth(IIF)I

    move-result v6

    iput v6, p0, Ldev/oos/nativepanels/HomeStatusBattery;->requiredExtraWidth:I

    .line 254
    iget-object v6, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v6}, Landroid/graphics/RectF;->centerX()F

    move-result v6

    mul-float/2addr v5, v7

    const/high16 v8, 0x40000000    # 2.0f

    div-float/2addr v5, v8

    sub-float/2addr v6, v5

    .line 255
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getLayoutDirection()I

    move-result v5

    const/4 v9, 0x1

    if-ne v5, v9, :cond_8

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v5

    sub-int/2addr v5, v4

    int-to-float v4, v5

    mul-float/2addr v4, v7

    sub-float/2addr v6, v4

    .line 256
    :cond_8
    iget-boolean v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->keyguard:Z

    .line 257
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getLayoutDirection()I

    move-result v5

    if-ne v5, v9, :cond_9

    move v5, v9

    goto :goto_1

    :cond_9
    move v5, v1

    :goto_1
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    invoke-virtual {v10}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v10

    iget v10, v10, Landroid/util/DisplayMetrics;->density:F

    .line 256
    invoke-static {v6, v4, v5, v10}, Ldev/oos/nativepanels/HomeStatusBattery;->artworkLeft(FZZF)F

    move-result v4

    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 258
    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v4}, Landroid/graphics/RectF;->centerY()F

    move-result v4

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v5

    int-to-float v5, v5

    mul-float/2addr v5, v7

    div-float/2addr v5, v8

    sub-float/2addr v4, v5

    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 259
    iget-object v4, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {v4}, Landroid/widget/LinearLayout;->getAlpha()F

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    move-result v0

    invoke-static {v2, v4, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->artworkAlpha(IFF)F

    move-result v0

    invoke-virtual {v3, v0}, Landroid/view/View;->setAlpha(F)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v9

    :cond_a
    :goto_2
    return v1

    :catch_0
    move-exception v0

    .line 261
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->fallback(Ljava/lang/Throwable;)V

    :cond_b
    :goto_3
    return v1
.end method

.method private warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    .line 154
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->homeBattery:Ldev/oos/nativepanels/HomeBatteryHook;

    iget-boolean p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->keyguard:Z

    if-eqz p0, :cond_0

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v1, "keyguard "

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_0
    invoke-virtual {v0, p1, p2}, Ldev/oos/nativepanels/HomeBatteryHook;->warning(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method protected drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 2

    .line 388
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    if-ne p2, v0, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0

    .line 389
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    if-eq p2, v0, :cond_2

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    move-result p0

    return p0

    .line 390
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result v0

    .line 392
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bounds:Landroid/graphics/RectF;

    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->clipOutRect(Landroid/graphics/RectF;)Z

    .line 393
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 394
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return p0

    :catchall_0
    move-exception p0

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    throw p0
.end method

.method neighbour(Ljava/lang/String;Z)V
    .locals 0

    .line 309
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->adjacentSlot:Ljava/lang/String;

    .line 310
    iput-boolean p2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->mobileAdjacent:Z

    .line 311
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->scheduleGap()V

    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 4

    .line 112
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 113
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->accessibility:Ldev/oos/nativepanels/BatteryAccessibility;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BatteryAccessibility;->attach()V

    .line 114
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->homeBattery:Ldev/oos/nativepanels/HomeBatteryHook;

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->bar:Landroid/view/View;

    iget-boolean v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->keyguard:Z

    invoke-virtual {v0, p0, v1, v2}, Ldev/oos/nativepanels/HomeBatteryHook;->observeNeighbour(Ldev/oos/nativepanels/HomeStatusBattery;Landroid/view/View;Z)V

    .line 115
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 117
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->keyguard:Z

    if-nez v0, :cond_0

    .line 119
    :try_start_0
    new-instance v0, Ldev/oos/nativepanels/StatusBarBatteryTint;

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-direct {v0, v1, p0}, Ldev/oos/nativepanels/StatusBarBatteryTint;-><init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/view/View;)V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->statusTint:Ldev/oos/nativepanels/StatusBarBatteryTint;

    .line 120
    invoke-virtual {v0}, Ldev/oos/nativepanels/StatusBarBatteryTint;->attach()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 121
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->releaseTint()V

    const-string v1, "tint"

    invoke-direct {p0, v1, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 124
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->users:Landroid/content/BroadcastReceiver;

    new-instance v2, Landroid/content/IntentFilter;

    const-string v3, "android.intent.action.USER_SWITCHED"

    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    const/4 v0, 0x1

    .line 125
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->receiverRegistered:Z

    .line 126
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->observeUser()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 127
    const-string v1, "user"

    invoke-direct {p0, v1, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 4

    .line 131
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->accessibility:Ldev/oos/nativepanels/BatteryAccessibility;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BatteryAccessibility;->detach()V

    .line 132
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->homeBattery:Ldev/oos/nativepanels/HomeBatteryHook;

    invoke-virtual {v0, p0}, Ldev/oos/nativepanels/HomeBatteryHook;->forgetNeighbour(Ldev/oos/nativepanels/HomeStatusBattery;)V

    .line 133
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->applyGap:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 134
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->checkIcons:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->removeCallbacks(Ljava/lang/Runnable;)Z

    const/4 v0, 0x0

    .line 135
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->pendingGap:Z

    .line 136
    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 137
    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->iconLayout:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 138
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->applyIconGap(Z)V

    .line 139
    iput-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    .line 140
    iput-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->endPadding:Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

    .line 142
    :cond_0
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->mobileAdjacent:Z

    .line 143
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    invoke-virtual {v1, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 144
    :cond_1
    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->receiverRegistered:Z

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->users:Landroid/content/BroadcastReceiver;

    invoke-virtual {v1, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->receiverRegistered:Z

    .line 145
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->settings:Landroid/content/ContentResolver;

    if-eqz v1, :cond_3

    iget-object v3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->observer:Landroid/database/ContentObserver;

    invoke-virtual {v1, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    iput-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->settings:Landroid/content/ContentResolver;

    .line 146
    :cond_3
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->releaseTint()V

    .line 147
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->setExtraWidth(I)Z

    .line 148
    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->chargingIndicator:Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->setHidden(Z)Z

    .line 149
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    .line 150
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .line 382
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getLayoutDirection()I

    move-result p1

    const/4 p3, 0x1

    const/4 p5, 0x0

    if-ne p1, p3, :cond_0

    move p4, p5

    goto :goto_0

    :cond_0
    sub-int/2addr p4, p2

    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getMeasuredWidth()I

    move-result p1

    sub-int/2addr p4, p1

    .line 383
    :goto_0
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getMeasuredWidth()I

    move-result p2

    add-int/2addr p2, p4

    iget-object p3, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {p3}, Landroid/widget/LinearLayout;->getMeasuredHeight()I

    move-result p3

    invoke-virtual {p1, p4, p5, p2, p3}, Landroid/widget/LinearLayout;->layout(IIII)V

    .line 384
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    iget-object p1, p1, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    iget-object p2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    iget-object p2, p2, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    move-result p2

    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p0

    invoke-virtual {p1, p5, p5, p2, p0}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 3

    .line 371
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    invoke-virtual {p0, v2, v2}, Ldev/oos/nativepanels/HomeStatusBattery;->setMeasuredDimension(II)V

    return-void

    .line 372
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1, p2}, Landroid/widget/LinearLayout;->measure(II)V

    .line 373
    invoke-static {v2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    .line 374
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->battery:Ldev/oos/nativepanels/ShadeBattery;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    invoke-virtual {v0, p2, p2}, Landroid/view/View;->measure(II)V

    .line 375
    iget-object p2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {p2}, Landroid/widget/LinearLayout;->getMeasuredWidth()I

    move-result p2

    .line 376
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->failed:Z

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    invoke-static {p2, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->slotWidth(IF)I

    move-result p2

    .line 377
    :goto_0
    invoke-static {p2, p1}, Ldev/oos/nativepanels/HomeStatusBattery;->resolveSize(II)I

    move-result p1

    iget-object p2, p0, Ldev/oos/nativepanels/HomeStatusBattery;->original:Landroid/widget/LinearLayout;

    invoke-virtual {p2}, Landroid/widget/LinearLayout;->getMeasuredHeight()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/HomeStatusBattery;->setMeasuredDimension(II)V

    return-void
.end method

.method public onPreDraw()Z
    .locals 2

    .line 214
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->updateBatteryArtwork()Z

    move-result v0

    .line 215
    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    if-eq v1, v0, :cond_0

    .line 216
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    .line 217
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->scheduleGap()V

    .line 220
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->chargingIndicator:Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;

    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->setHidden(Z)Z

    move-result v0

    .line 221
    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    if-eqz v1, :cond_1

    iget v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->requiredExtraWidth:I

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-direct {p0, v1}, Ldev/oos/nativepanels/HomeStatusBattery;->setExtraWidth(I)Z

    move-result p0

    or-int/2addr p0, v0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method spacingReport()Ljava/lang/String;
    .locals 2

    .line 351
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    if-nez v0, :cond_0

    const-string p0, "no icon container"

    return-object p0

    .line 352
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "slot="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->adjacentSlot:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " replacement="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-boolean v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->ready:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " base="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->endPadding:Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

    iget v1, v1, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->base:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "px extra="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->endPadding:Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

    iget v1, v1, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->extra:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "px actualEnd="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    .line 353
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingEnd()I

    move-result p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, "px"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method watchIcons(Landroid/view/ViewGroup;)V
    .locals 1

    .line 302
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->icons:Landroid/view/ViewGroup;

    .line 303
    new-instance v0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

    invoke-direct {v0, p1}, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;-><init>(Landroid/view/ViewGroup;)V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->endPadding:Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;

    .line 304
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery;->iconLayout:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 305
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery;->checkIcons:Ljava/lang/Runnable;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/HomeStatusBattery;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
