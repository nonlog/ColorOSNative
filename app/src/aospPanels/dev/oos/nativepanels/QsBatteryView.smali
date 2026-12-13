.class final Ldev/oos/nativepanels/QsBatteryView;
.super Landroid/widget/FrameLayout;
.source "QsBatteryView.java"


# instance fields
.field private final artwork:Landroid/view/View;

.field private final frame:Ldev/oos/nativepanels/BatteryFrameSize;

.field private final icon:Landroid/view/View;

.field private final oldStyle:Landroid/view/View;

.field private slotHeight:I

.field private final slotLayout:Landroid/view/View$OnLayoutChangeListener;

.field private slotWidth:I


# direct methods
.method public static synthetic $r8$lambda$Gz_3eu964PSr3k7LAiQfqnSauwE(Ldev/oos/nativepanels/QsBatteryView;Landroid/view/View;IIIIIIII)V
    .locals 0

    invoke-direct/range {p0 .. p9}, Ldev/oos/nativepanels/QsBatteryView;->lambda$new$0(Landroid/view/View;IIIIIIII)V

    return-void
.end method

.method constructor <init>(Landroid/view/View;Landroid/view/View;Landroid/view/View;Ldev/oos/nativepanels/BatteryFrameSize;)V
    .locals 1

    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 13
    new-instance v0, Ldev/oos/nativepanels/QsBatteryView$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/QsBatteryView$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/QsBatteryView;)V

    iput-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->slotLayout:Landroid/view/View$OnLayoutChangeListener;

    .line 39
    iput-object p1, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    .line 40
    iput-object p2, p0, Ldev/oos/nativepanels/QsBatteryView;->icon:Landroid/view/View;

    .line 41
    iput-object p3, p0, Ldev/oos/nativepanels/QsBatteryView;->oldStyle:Landroid/view/View;

    .line 42
    iput-object p4, p0, Ldev/oos/nativepanels/QsBatteryView;->frame:Ldev/oos/nativepanels/BatteryFrameSize;

    const/4 p2, 0x0

    .line 43
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotX(F)V

    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotY(F)V

    .line 45
    new-instance p2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 p3, -0x2

    invoke-direct {p2, p3, p3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/QsBatteryView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method static forHeader(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;Landroid/view/View;)Landroid/view/View;
    .locals 2

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "header"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Landroid/view/View;

    if-eqz v0, :cond_0

    check-cast p1, Landroid/view/View;

    .line 18
    const-string v0, "batteryRemainingIcon"

    invoke-static {p1, v0}, Ldev/oos/nativepanels/QsBatteryView;->namedChild(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 20
    const-string v0, "battery_icon_view"

    invoke-static {p1, v0}, Ldev/oos/nativepanels/QsBatteryView;->namedChild(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    .line 21
    const-string v1, "battery_content"

    invoke-static {p1, v1}, Ldev/oos/nativepanels/QsBatteryView;->namedChild(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    .line 23
    new-instance v1, Ldev/oos/nativepanels/QsBatteryView;

    invoke-static {p0}, Ldev/oos/nativepanels/BatteryFrameSize;->read(Ldev/oos/nativepanels/PanelRuntime;)Ldev/oos/nativepanels/BatteryFrameSize;

    move-result-object p0

    invoke-direct {v1, p2, v0, p1, p0}, Ldev/oos/nativepanels/QsBatteryView;-><init>(Landroid/view/View;Landroid/view/View;Landroid/view/View;Ldev/oos/nativepanels/BatteryFrameSize;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    :cond_0
    return-object p2
.end method

.method private synthetic lambda$new$0(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 13
    invoke-virtual {p0}, Ldev/oos/nativepanels/QsBatteryView;->refreshSlot()V

    return-void
.end method

.method private static namedChild(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;
    .locals 3

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "id"

    const-string v2, "com.android.systemui"

    invoke-virtual {v0, p1, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 34
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method private readSlot()Z
    .locals 5

    .line 71
    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->icon:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->icon:Landroid/view/View;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->oldStyle:Landroid/view/View;

    .line 72
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    .line 74
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_3

    if-eqz v1, :cond_3

    .line 76
    iget v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    if-lez v2, :cond_1

    iget v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v2

    .line 77
    :goto_1
    iget v4, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-lez v4, :cond_2

    iget v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    goto :goto_2

    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    goto :goto_2

    :cond_3
    move v0, v3

    move v2, v0

    .line 79
    :goto_2
    iget v1, p0, Ldev/oos/nativepanels/QsBatteryView;->slotWidth:I

    if-ne v2, v1, :cond_4

    iget v1, p0, Ldev/oos/nativepanels/QsBatteryView;->slotHeight:I

    if-eq v0, v1, :cond_5

    :cond_4
    const/4 v3, 0x1

    .line 80
    :cond_5
    iput v2, p0, Ldev/oos/nativepanels/QsBatteryView;->slotWidth:I

    .line 81
    iput v0, p0, Ldev/oos/nativepanels/QsBatteryView;->slotHeight:I

    return v3
.end method


# virtual methods
.method protected onAttachedToWindow()V
    .locals 2

    .line 49
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 50
    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->icon:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->slotLayout:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 51
    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->oldStyle:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->slotLayout:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 52
    invoke-virtual {p0}, Ldev/oos/nativepanels/QsBatteryView;->refreshSlot()V

    return-void
.end method

.method protected onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 62
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 63
    invoke-virtual {p0}, Ldev/oos/nativepanels/QsBatteryView;->requestLayout()V

    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 2

    .line 56
    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->icon:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->slotLayout:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 57
    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->oldStyle:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->slotLayout:Landroid/view/View$OnLayoutChangeListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 58
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .line 103
    iget-object p1, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result p2

    iget-object p0, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p0

    const/4 p3, 0x0

    invoke-virtual {p1, p3, p3, p2, p0}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 6

    .line 86
    invoke-direct {p0}, Ldev/oos/nativepanels/QsBatteryView;->readSlot()Z

    const/4 v0, 0x0

    .line 87
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    .line 88
    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    invoke-virtual {v1, v0, v0}, Landroid/view/View;->measure(II)V

    .line 89
    iget-object v0, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    .line 90
    iget-object v2, p0, Ldev/oos/nativepanels/QsBatteryView;->frame:Ldev/oos/nativepanels/BatteryFrameSize;

    invoke-virtual {v2, v1}, Ldev/oos/nativepanels/BatteryFrameSize;->normalWidth(I)I

    move-result v2

    int-to-float v2, v2

    int-to-float v3, v1

    iget v4, p0, Ldev/oos/nativepanels/QsBatteryView;->slotWidth:I

    int-to-float v4, v4

    iget v5, p0, Ldev/oos/nativepanels/QsBatteryView;->slotHeight:I

    int-to-float v5, v5

    invoke-static {v2, v3, v4, v5}, Ldev/oos/nativepanels/BatteryFrameSize;->fitScale(FFFF)F

    move-result v2

    const/4 v4, 0x0

    cmpg-float v4, v2, v4

    if-gtz v4, :cond_0

    const/high16 v2, 0x3f800000    # 1.0f

    :cond_0
    if-lez v0, :cond_1

    .line 92
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v4

    if-eqz v4, :cond_1

    .line 93
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v4

    int-to-float v4, v4

    int-to-float v5, v0

    div-float/2addr v4, v5

    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    move-result v2

    :cond_1
    if-lez v1, :cond_2

    .line 94
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v1

    if-eqz v1, :cond_2

    .line 95
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v3

    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    move-result v2

    .line 96
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 97
    iget-object v1, p0, Ldev/oos/nativepanels/QsBatteryView;->artwork:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleY(F)V

    int-to-float v0, v0

    mul-float/2addr v0, v2

    float-to-double v0, v0

    .line 98
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int v0, v0

    invoke-static {v0, p1}, Ldev/oos/nativepanels/QsBatteryView;->resolveSize(II)I

    move-result p1

    mul-float/2addr v3, v2

    float-to-double v0, v3

    .line 99
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int v0, v0

    invoke-static {v0, p2}, Ldev/oos/nativepanels/QsBatteryView;->resolveSize(II)I

    move-result p2

    .line 98
    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/QsBatteryView;->setMeasuredDimension(II)V

    return-void
.end method

.method refreshSlot()V
    .locals 1

    .line 67
    invoke-direct {p0}, Ldev/oos/nativepanels/QsBatteryView;->readSlot()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/QsBatteryView;->requestLayout()V

    :cond_0
    return-void
.end method
