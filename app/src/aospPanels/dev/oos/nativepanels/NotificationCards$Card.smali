.class final Ldev/oos/nativepanels/NotificationCards$Card;
.super Ljava/lang/Object;
.source "NotificationCards.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationCards;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "Card"
.end annotation


# instance fields
.field final alignmentTolerance:I

.field appliedBottom:F

.field appliedTop:F

.field applyingNativeCorners:Z

.field final art:Landroid/graphics/drawable/LayerDrawable;

.field final base:Landroid/graphics/drawable/GradientDrawable;

.field final bg:Landroid/view/View;

.field bottomClip:I

.field final callback:Landroid/graphics/drawable/Drawable$Callback;

.field final cornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

.field final innerRadius:I

.field final insets:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ldev/oos/nativepanels/NotificationCards$Inset;",
            ">;"
        }
    .end annotation
.end field

.field final joinGap:I

.field joined:I

.field keepNativeFill:Z

.field large:Landroid/view/View;

.field nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

.field nativeClipOwned:[Ljava/lang/Object;

.field nativeClipOwner:Ljava/lang/Object;

.field nativeClipSource:[Ljava/lang/Object;

.field final nativeCornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

.field nativeCornersOwned:Z

.field final nativeTint:Ldev/oos/nativepanels/NotificationBackgroundTint;

.field nextJoined:I

.field originalBottom:F

.field originalTop:F

.field final outerRadius:I

.field present:Z

.field final radii:[F

.field final ripple:Landroid/graphics/drawable/RippleDrawable;

.field final row:Landroid/view/View;

.field shapePrepared:Z

.field final shapedOverlays:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field small:Landroid/view/View;

.field stackBottom:F

.field stackTop:F

.field stackX:F

.field final synthetic this$0:Ldev/oos/nativepanels/NotificationCards;

.field tint:I

.field topClip:I


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;Landroid/view/View;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 862
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 843
    new-instance v0, Ldev/oos/nativepanels/NotificationBackgroundTint;

    invoke-direct {v0}, Ldev/oos/nativepanels/NotificationBackgroundTint;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeTint:Ldev/oos/nativepanels/NotificationBackgroundTint;

    .line 844
    new-instance v0, Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-direct {v0}, Ldev/oos/nativepanels/NotificationCornerTransition;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->cornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    .line 845
    new-instance v0, Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-direct {v0}, Ldev/oos/nativepanels/NotificationCornerTransition;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    .line 846
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapedOverlays:Ljava/util/Set;

    const/16 v0, 0x8

    .line 848
    new-array v1, v0, [F

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    .line 849
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    .line 863
    iput-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    iput-object p3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    .line 864
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    .line 865
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "notification_material_bg"

    const-string v5, "drawable"

    invoke-virtual {v2, v4, v5, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    move-object v3, v4

    goto :goto_0

    .line 866
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    :goto_0
    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v3, :cond_1

    .line 867
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    instance-of v7, v3, Landroid/graphics/drawable/LayerDrawable;

    if-eqz v7, :cond_1

    check-cast v3, Landroid/graphics/drawable/LayerDrawable;

    invoke-virtual {v3}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    move-result v7

    if-lez v7, :cond_1

    .line 868
    invoke-virtual {v3, v5}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    instance-of v8, v7, Landroid/graphics/drawable/GradientDrawable;

    if-eqz v8, :cond_1

    check-cast v7, Landroid/graphics/drawable/GradientDrawable;

    .line 869
    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->art:Landroid/graphics/drawable/LayerDrawable;

    .line 870
    iput-object v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->base:Landroid/graphics/drawable/GradientDrawable;

    goto :goto_1

    .line 873
    :cond_1
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->base:Landroid/graphics/drawable/GradientDrawable;

    .line 874
    new-instance v7, Landroid/graphics/drawable/LayerDrawable;

    new-array v8, v6, [Landroid/graphics/drawable/Drawable;

    aput-object v3, v8, v5

    invoke-direct {v7, v8}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    iput-object v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->art:Landroid/graphics/drawable/LayerDrawable;

    .line 876
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const-string v7, "notification_ripple_untinted_color"

    const-string v8, "color"

    invoke-virtual {v2, v7, v8, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :cond_2

    .line 877
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v7, v3}, Landroid/content/Context;->getColor(I)I

    move-result v3

    goto :goto_2

    :cond_2
    const/high16 v3, 0x20000000

    .line 878
    :goto_2
    new-instance v7, Landroid/graphics/drawable/RippleDrawable;

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->art:Landroid/graphics/drawable/LayerDrawable;

    invoke-direct {v7, v3, v8, v4}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iput-object v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    .line 879
    new-instance v3, Ldev/oos/nativepanels/NotificationCards$Card$1;

    invoke-direct {v3, p0, p1, p2, p3}, Ldev/oos/nativepanels/NotificationCards$Card$1;-><init>(Ldev/oos/nativepanels/NotificationCards$Card;Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;Landroid/view/View;)V

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->callback:Landroid/graphics/drawable/Drawable$Callback;

    .line 886
    invoke-virtual {v7, v3}, Landroid/graphics/drawable/RippleDrawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 887
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "notification_corner_radius_small"

    const-string v7, "dimen"

    invoke-virtual {v2, v4, v7, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    const/4 v4, 0x4

    if-nez v3, :cond_3

    .line 888
    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v3

    goto :goto_3

    :cond_3
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    :goto_3
    iput v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->innerRadius:I

    .line 889
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const-string v8, "notification_divider_height"

    invoke-virtual {v2, v8, v7, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-nez v3, :cond_4

    .line 890
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v0

    goto :goto_4

    :cond_4
    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v8

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v0

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v8, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    :goto_4
    iput v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->joinGap:I

    .line 891
    invoke-virtual {p0, v6}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v0

    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->alignmentTolerance:I

    .line 892
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p2

    const-string v0, "notification_corner_radius"

    invoke-virtual {v2, v0, v7, p2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    if-nez p2, :cond_5

    const/16 p2, 0x10

    .line 893
    invoke-virtual {p0, p2}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result p2

    goto :goto_5

    :cond_5
    invoke-virtual {v2, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    :goto_5
    iput p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->outerRadius:I

    const/high16 p2, -0x40800000    # -1.0f

    .line 894
    invoke-static {v1, p2}, Ljava/util/Arrays;->fill([FF)V

    .line 895
    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetcorners(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object p1

    invoke-virtual {p1, p3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [F

    .line 896
    aget p2, p1, v5

    aget p1, p1, v4

    invoke-virtual {p0, p2, p1}, Ldev/oos/nativepanels/NotificationCards$Card;->captureNativeCorners(FF)V

    return-void
.end method


# virtual methods
.method add(Landroid/view/View;IZII)V
    .locals 0

    if-eqz p2, :cond_1

    if-ne p4, p5, :cond_0

    goto :goto_0

    .line 1204
    :cond_0
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 1205
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    instance-of p2, p2, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz p2, :cond_1

    .line 1206
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    new-instance p2, Ldev/oos/nativepanels/NotificationCards$Inset;

    invoke-direct {p2, p1, p3, p4, p5}, Ldev/oos/nativepanels/NotificationCards$Inset;-><init>(Landroid/view/View;ZII)V

    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_0
    return-void
.end method

.method applyNativeCorners()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 1093
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeSetRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 1094
    :cond_0
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    const/4 v1, 0x4

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    aget v4, v3, v2

    cmpl-float v0, v0, v4

    if-nez v0, :cond_1

    iget v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    aget v3, v3, v1

    cmpl-float v0, v0, v3

    if-nez v0, :cond_1

    :goto_0
    return-void

    .line 1095
    :cond_1
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->prepareNativeBlur()V

    .line 1096
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    aget v3, v0, v2

    iput v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    .line 1097
    aget v0, v0, v1

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    const/4 v0, 0x1

    .line 1098
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    .line 1099
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    .line 1101
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeSetRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    iget v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    iget v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    filled-new-array {v4, v5, v6}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1102
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->written()Z

    .line 1103
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomRounded(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomRounded(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    iget v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalBottom:F

    const/4 v5, 0x0

    cmpl-float v4, v4, v5

    if-eqz v4, :cond_3

    goto :goto_1

    :cond_3
    move v0, v2

    :goto_1
    invoke-virtual {v1, v3, v0}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1104
    :cond_4
    iput-boolean v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    return-void

    :catchall_0
    move-exception v0

    iput-boolean v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    throw v0
.end method

.method applyOverlayCorners()V
    .locals 6

    .line 1108
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetoverlayBackgrounds(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayRegistry;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetshadeRoot(Ldev/oos/nativepanels/NotificationCards;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->targetsForOwner(Landroid/view/View;Landroid/view/View;)Ljava/util/List;

    move-result-object v0

    .line 1109
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapedOverlays:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 1110
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    .line 1111
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    .line 1112
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetoverlayCorners(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayCorners;

    move-result-object v3

    invoke-virtual {v3, v2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->restore(Landroid/view/View;)V

    .line 1113
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    .line 1116
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 1117
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetoverlayCorners(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayCorners;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    const/4 v4, 0x0

    aget v4, v3, v4

    const/4 v5, 0x4

    aget v3, v3, v5

    invoke-virtual {v2, v1, v4, v3}, Ldev/oos/nativepanels/NotificationOverlayCorners;->apply(Landroid/view/View;FF)Z

    .line 1118
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapedOverlays:Ljava/util/Set;

    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    return-void
.end method

.method captureNativeCorners(FF)V
    .locals 0

    .line 1024
    iput p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalTop:F

    .line 1025
    iput p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalBottom:F

    .line 1026
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->nativeRadius(FF)V

    :cond_0
    return-void
.end method

.method clearNativeClipOwnership()V
    .locals 1

    const/4 v0, 0x0

    .line 1140
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwner:Ljava/lang/Object;

    .line 1141
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    return-void
.end method

.method dp(I)I
    .locals 0

    int-to-float p1, p1

    .line 899
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method drawInRow(Landroid/graphics/Canvas;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 902
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->keepNativeFill:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    .line 903
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetgroupChild(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    .line 904
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-nez v3, :cond_1

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getAlpha()F

    move-result v3

    cmpg-float v3, v3, v2

    if-lez v3, :cond_1

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetdrawableAlpha(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v3

    if-gtz v3, :cond_2

    .line 905
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    const-string p1, "group background hidden"

    invoke-static {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fputlastPaint(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/String;)V

    return v1

    .line 908
    :cond_2
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetgroupSummary(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v5, v1, [Ljava/lang/Object;

    invoke-virtual {v3, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 909
    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v4}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetchildrenContainer(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v4

    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v6, v1, [Ljava/lang/Object;

    invoke-virtual {v4, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    goto :goto_0

    :cond_3
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_4

    .line 910
    invoke-virtual {v4}, Landroid/view/View;->isShown()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    move-result v5

    cmpg-float v5, v5, v2

    if-gtz v5, :cond_5

    .line 911
    :cond_4
    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v4}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetprivateLayout(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v4

    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v6, v1, [Ljava/lang/Object;

    invoke-virtual {v4, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    :cond_5
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-static {v5, v4}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->resolveVisibleCardContentLayout(Landroid/view/View;Landroid/view/View;)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_15

    .line 912
    invoke-virtual {v4}, Landroid/view/View;->isShown()Z

    move-result v5

    if-eqz v5, :cond_15

    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    move-result v5

    cmpg-float v2, v5, v2

    if-gtz v2, :cond_6

    goto/16 :goto_8

    .line 913
    :cond_6
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetactualHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v2

    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v6, v1, [Ljava/lang/Object;

    invoke-virtual {v2, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 914
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v5}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbgWidth(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v5

    iget-object v6, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    new-array v7, v1, [Ljava/lang/Object;

    invoke-virtual {v5, v6, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    iget-object v6, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v6}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbgHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v6

    iget-object v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    new-array v8, v1, [Ljava/lang/Object;

    invoke-virtual {v6, v7, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    .line 915
    iget-object v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v7

    if-lez v7, :cond_7

    iget-object v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    move-result v7

    if-nez v7, :cond_7

    iget-object v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    goto :goto_1

    :cond_7
    move-object v7, v4

    :goto_1
    if-eq v7, v4, :cond_8

    if-gtz v5, :cond_9

    .line 916
    :cond_8
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v5

    :cond_9
    if-eq v7, v4, :cond_a

    if-gtz v6, :cond_b

    :cond_a
    move v6, v2

    .line 918
    :cond_b
    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v4}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetclipTop(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v4

    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v9, v1, [Ljava/lang/Object;

    invoke-virtual {v4, v8, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v8}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetclipBottom(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v8

    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v10, v1, [Ljava/lang/Object;

    invoke-virtual {v8, v9, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    .line 919
    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    if-ne v7, v9, :cond_c

    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v9}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgettopOverlap(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v9

    if-eqz v9, :cond_c

    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v9}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgettopOverlap(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v9

    iget-object v10, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v9, v10}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v9

    invoke-static {v1, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    goto :goto_2

    :cond_c
    move v9, v1

    .line 920
    :goto_2
    iget-object v10, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    if-ne v7, v10, :cond_d

    iget-object v10, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v10}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomOverlap(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v10

    if-eqz v10, :cond_d

    iget-object v10, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v10}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomOverlap(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v10

    iget-object v11, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v10, v11}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v10

    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    goto :goto_3

    :cond_d
    move v10, v1

    :goto_3
    if-eqz v3, :cond_e

    .line 922
    invoke-virtual {v7}, Landroid/view/View;->getY()F

    move-result v6

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    .line 923
    invoke-static {v2, v6, v10}, Ldev/oos/nativepanels/NotificationCards;->summaryHeight(III)I

    move-result v11

    sub-int/2addr v4, v6

    .line 924
    invoke-static {v9, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    sub-int/2addr v8, v10

    .line 925
    invoke-static {v1, v8}, Ljava/lang/Math;->max(II)I

    move-result v6

    move v8, v6

    move v6, v11

    goto :goto_4

    .line 927
    :cond_e
    invoke-static {v4, v9}, Ljava/lang/Math;->max(II)I

    move-result v4

    .line 928
    invoke-static {v8, v10}, Ljava/lang/Math;->max(II)I

    move-result v8

    :goto_4
    if-eqz v3, :cond_f

    move v2, v6

    goto :goto_5

    .line 930
    :cond_f
    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    move-result v2

    :goto_5
    invoke-static {v1, v8}, Ljava/lang/Math;->max(II)I

    move-result v9

    sub-int/2addr v2, v9

    if-lez v5, :cond_14

    if-lez v6, :cond_14

    .line 931
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v9

    if-gt v2, v9, :cond_10

    goto/16 :goto_7

    :cond_10
    if-nez v3, :cond_11

    if-lez v8, :cond_11

    .line 932
    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v8}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomClips(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v8

    if-eqz v8, :cond_11

    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v8}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomRounded(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v8

    if-eqz v8, :cond_11

    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v8}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomClips(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v8

    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    .line 933
    invoke-virtual {v8, v9}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_11

    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v8}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomRounded(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v8

    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v8, v9}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_11

    move v6, v2

    .line 934
    :cond_11
    iget-object v8, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v8}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetalignRight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v8

    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    new-array v10, v1, [Ljava/lang/Object;

    invoke-virtual {v8, v9, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_12

    .line 935
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v8

    sub-int/2addr v8, v5

    goto :goto_6

    :cond_12
    move v8, v1

    .line 936
    :goto_6
    invoke-virtual {p0, v3, v0}, Ldev/oos/nativepanels/NotificationCards$Card;->prepare(ZZ)V

    .line 937
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result v0

    .line 939
    :try_start_0
    iget-object v9, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-static {v9, v7}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->resolveCardCanvasLeft(Landroid/view/View;Landroid/view/View;)F

    move-result v3

    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    move-result v9

    int-to-float v9, v9

    invoke-virtual {p1, v3, v9}, Landroid/graphics/Canvas;->translate(FF)V

    .line 940
    invoke-virtual {v7}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 941
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    add-int/2addr v5, v8

    invoke-virtual {p1, v8, v3, v5, v2}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    move-result v2

    if-nez v2, :cond_13

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    const-string v2, "canvas clipped"

    invoke-static {p0, v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fputlastPaint(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 945
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return v1

    .line 942
    :cond_13
    :try_start_1
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {v2, v8, v1, v5, v6}, Landroid/graphics/drawable/RippleDrawable;->setBounds(IIII)V

    .line 943
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {p0, p1}, Landroid/graphics/drawable/RippleDrawable;->draw(Landroid/graphics/Canvas;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 945
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    const/4 p0, 0x1

    return p0

    :catchall_0
    move-exception p0

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    throw p0

    .line 931
    :cond_14
    :goto_7
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    const-string p1, "empty bounds"

    invoke-static {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fputlastPaint(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/String;)V

    return v1

    .line 912
    :cond_15
    :goto_8
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    const-string p1, "no visible content"

    invoke-static {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fputlastPaint(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/String;)V

    return v1
.end method

.method hasVisibleGroupBackground()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 1000
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetgroupHidesBackground(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    .line 1001
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    move-result v0

    cmpl-float v0, v0, v2

    if-lez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetdrawableAlpha(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v0, v3}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v0

    if-lez v0, :cond_0

    return v1

    .line 1003
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetoverlayBackgrounds(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayRegistry;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetshadeRoot(Ldev/oos/nativepanels/NotificationCards;)Landroid/view/View;

    move-result-object p0

    invoke-virtual {v0, v3, p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->targetsForOwner(Landroid/view/View;Landroid/view/View;)Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 1004
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    move-result v0

    cmpl-float v0, v0, v2

    if-lez v0, :cond_1

    return v1

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method measureStackPosition()Z
    .locals 1

    const/4 v0, 0x0

    .line 949
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/NotificationCards$Card;->measureStackPosition(Z)Z

    move-result p0

    return p0
.end method

.method measureStackPosition(Z)Z
    .locals 7

    const/4 v0, 0x0

    if-nez p1, :cond_0

    .line 956
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetgroupChild(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v3, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    return v0

    :cond_0
    if-eqz p1, :cond_1

    .line 959
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-static {v1, v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$mcanTintBackground(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_1
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-static {v1, v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$mrestricted(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;)Z

    move-result v1

    if-eqz v1, :cond_2

    :goto_0
    return v0

    .line 960
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetinShelf(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    if-eqz v1, :cond_3

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetinShelf(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :cond_3
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetremoving(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetremoving(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :cond_4
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetappearing(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetappearing(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    .line 961
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :cond_5
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetgutsExposed(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v3, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_d

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetlaunchRunning(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v3, v0, [Ljava/lang/Object;

    .line 962
    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_d

    if-nez p1, :cond_6

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetuserExpanding(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object p1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    .line 963
    invoke-virtual {p1, v1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_d

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetuserLocked(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object p1

    if-eqz p1, :cond_6

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetuserLocked(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object p1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v2, v0, [Ljava/lang/Object;

    .line 964
    invoke-virtual {p1, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_6

    goto/16 :goto_3

    .line 965
    :cond_6
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetrowTranslation(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object p1

    if-nez p1, :cond_7

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    move-result p1

    goto :goto_1

    :cond_7
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetrowTranslation(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object p1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v2, v0, [Ljava/lang/Object;

    invoke-virtual {p1, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    .line 966
    :goto_1
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->alignmentTolerance:I

    int-to-float v1, v1

    cmpl-float p1, p1, v1

    if-lez p1, :cond_8

    return v0

    .line 967
    :cond_8
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-static {p1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->shouldForceSwipedOuterCorners(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_8_not_swiped

    return v0

    :cond_8_not_swiped
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetactualHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object p1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v2, v0, [Ljava/lang/Object;

    invoke-virtual {p1, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    .line 968
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetclipTop(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v3, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->topClip:I

    .line 969
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetclipBottom(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v3, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bottomClip:I

    .line 970
    iget v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->topClip:I

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bottomClip:I

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v1, v2

    if-gt p1, v1, :cond_9

    return v0

    .line 971
    :cond_9
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getY()F

    move-result v1

    iput v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->stackTop:F

    .line 972
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetrowViewState(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz v1, :cond_c

    .line 974
    :try_start_1
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetrowViewState(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v3, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_c

    .line 976
    iget v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->stackTop:F

    .line 978
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetanimatingY(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x0

    invoke-virtual {v3, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_a

    .line 979
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetstateTranslationY(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v3

    new-array v4, v0, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    .line 980
    invoke-static {v3}, Ljava/lang/Float;->isFinite(F)Z

    move-result v4

    if-eqz v4, :cond_a

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    move-result v2

    int-to-float v2, v2

    add-float/2addr v2, v3

    .line 982
    :cond_a
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetanimatingHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    iget-object v6, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v6}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetheightProperty(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/Object;

    move-result-object v6

    filled-new-array {v4, v6}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_b

    .line 983
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetstateHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v1

    if-lez v1, :cond_b

    goto :goto_2

    :cond_b
    move v1, p1

    .line 988
    :goto_2
    iput v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->stackTop:F
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    move p1, v1

    .line 993
    :catch_0
    :cond_c
    :try_start_2
    iget v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->stackTop:F

    int-to-float v2, p1

    add-float/2addr v1, v2

    iput v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->stackBottom:F

    .line 994
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getX()F

    move-result v1

    iput v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->stackX:F

    .line 995
    iget v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->topClip:I

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bottomClip:I

    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    move-result p0
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_1

    add-int/2addr v1, p0

    if-le p1, v1, :cond_d

    const/4 v0, 0x1

    :catch_1
    :cond_d
    :goto_3
    return v0
.end method

.method nativeClipArguments(Ljava/lang/Object;FIIFII)[Ljava/lang/Object;
    .locals 2

    .line 1123
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwner:Ljava/lang/Object;

    .line 1124
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    if-nez p1, :cond_0

    const/4 p1, 0x6

    .line 1125
    new-array v0, p1, [Ljava/lang/Object;

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    .line 1126
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    .line 1128
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    const/4 v0, 0x0

    aput-object p2, p1, v0

    .line 1129
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    const/4 v1, 0x1

    aput-object p3, p2, v1

    aput-object p3, p1, v1

    .line 1130
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    const/4 p4, 0x2

    aput-object p3, p2, p4

    aput-object p3, p1, p4

    .line 1131
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    invoke-static {p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    const/4 p3, 0x3

    aput-object p2, p1, p3

    .line 1132
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    const/4 p5, 0x4

    aput-object p4, p2, p5

    aput-object p4, p1, p5

    .line 1133
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    invoke-static {p7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    const/4 p6, 0x5

    aput-object p4, p2, p6

    aput-object p4, p1, p6

    .line 1134
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    aget p2, p2, v0

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    aput-object p2, p1, v0

    .line 1135
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    aget p2, p2, p5

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    aput-object p2, p1, p3

    .line 1136
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwned:[Ljava/lang/Object;

    return-object p0
.end method

.method prepare(ZZ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 1009
    iget-boolean p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapePrepared:Z

    if-nez p1, :cond_0

    .line 1010
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    .line 1011
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->cornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->joined:I

    const/4 v3, 0x0

    invoke-virtual {p1, v2, v0, v1, v3}, Ldev/oos/nativepanels/NotificationCornerTransition;->target(IJZ)V

    .line 1012
    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/NotificationCards$Card;->resolveCorners(J)V

    .line 1014
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetdrawableAlpha(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object p1

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p1

    if-eqz p2, :cond_1

    int-to-float p1, p1

    .line 1016
    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getAlpha()F

    move-result p2

    mul-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    goto :goto_0

    :cond_1
    if-lez p1, :cond_2

    .line 1017
    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    move-result p2

    if-eqz p2, :cond_3

    :cond_2
    const/16 p1, 0xff

    .line 1018
    :cond_3
    :goto_0
    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {p2}, Landroid/graphics/drawable/RippleDrawable;->getAlpha()I

    move-result p2

    if-eq p2, p1, :cond_4

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/RippleDrawable;->setAlpha(I)V

    .line 1019
    :cond_4
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getDrawableState()[I

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/graphics/drawable/RippleDrawable;->setState([I)Z

    .line 1020
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result p0

    invoke-virtual {p1, p0}, Landroid/graphics/drawable/RippleDrawable;->setLayoutDirection(I)Z

    return-void
.end method

.method prepareNativeBlur()V
    .locals 3

    .line 1030
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeBackgroundExtension(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeBlurProxy(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 1032
    :cond_0
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeBackgroundExtension(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 1033
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeBlurProxy(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    .line 1034
    :cond_1
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeBlurProxy(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 1035
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz v1, :cond_2

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->matches(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 1036
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->restore()Z

    const/4 v1, 0x0

    .line 1037
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    .line 1039
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-nez v1, :cond_3

    if-eqz v0, :cond_3

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->capture(Ljava/lang/Object;)Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    .line 1040
    :cond_3
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz p0, :cond_4

    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->beforeWrite()Z
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_4
    :goto_0
    return-void
.end method

.method releaseCorners()V
    .locals 7

    .line 1145
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapedOverlays:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetoverlayCorners(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayCorners;

    move-result-object v2

    invoke-virtual {v2, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->restore(Landroid/view/View;)V

    goto :goto_0

    .line 1146
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapedOverlays:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 1147
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    const/4 v1, 0x0

    if-nez v0, :cond_2

    .line 1148
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->clearNativeClipOwnership()V

    .line 1149
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->restore()Z

    .line 1150
    :cond_1
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    return-void

    :cond_2
    const/4 v0, 0x0

    .line 1153
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    const/4 v2, 0x1

    .line 1154
    iput-boolean v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    .line 1156
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetcorners(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [F

    .line 1157
    aget v3, v2, v0

    iget v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    cmpl-float v3, v3, v4

    if-nez v3, :cond_5

    const/4 v3, 0x4

    aget v2, v2, v3

    iget v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    cmpl-float v2, v2, v3

    if-nez v2, :cond_5

    .line 1158
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeSetRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeSetRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    iget v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalTop:F

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    iget v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalBottom:F

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    filled-new-array {v4, v5, v6}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1159
    :cond_3
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeSyncClip(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v2

    if-eqz v2, :cond_5

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwner:Ljava/lang/Object;

    if-eqz v2, :cond_5

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    if-eqz v2, :cond_5

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeClipBackground(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeClipBackground(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwner:Ljava/lang/Object;

    new-array v4, v0, [Ljava/lang/Object;

    .line 1160
    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    if-ne v2, v3, :cond_5

    .line 1161
    :cond_4
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetnativeSyncClip(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipOwner:Ljava/lang/Object;

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipSource:[Ljava/lang/Object;

    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1166
    :cond_5
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->restore()Z

    .line 1167
    :cond_6
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    .line 1168
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->clearNativeClipOwnership()V

    .line 1169
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    return-void

    :catchall_0
    move-exception v2

    goto :goto_1

    :catch_0
    move-exception v2

    .line 1164
    :try_start_1
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v2}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fputproblem(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1166
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->restore()Z

    .line 1167
    :cond_7
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    .line 1168
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->clearNativeClipOwnership()V

    .line 1169
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    return-void

    .line 1166
    :goto_1
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->restore()Z

    .line 1167
    :cond_8
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    .line 1168
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->clearNativeClipOwnership()V

    .line 1169
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    .line 1170
    throw v2
.end method

.method resolveCorners(J)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 1045
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetgroupSummary(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 1046
    iget v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalTop:F

    const/4 v3, 0x0

    cmpl-float v4, v1, v3

    const/4 v5, 0x1

    if-gtz v4, :cond_1

    iget v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalBottom:F

    cmpl-float v3, v4, v3

    if-lez v3, :cond_0

    goto :goto_0

    :cond_0
    move v3, v2

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v5

    :goto_1
    if-eqz v3, :cond_2

    goto :goto_2

    .line 1047
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgettopRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    :goto_2
    if-eqz v3, :cond_3

    .line 1048
    iget v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->originalBottom:F

    goto :goto_3

    :cond_3
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v3}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbottomRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    :goto_3
    const/16 v4, 0x1c

    if-eqz v0, :cond_4

    .line 1049
    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v1

    int-to-float v1, v1

    goto :goto_4

    :cond_4
    iget v6, p0, Ldev/oos/nativepanels/NotificationCards$Card;->innerRadius:I

    int-to-float v6, v6

    iget v7, p0, Ldev/oos/nativepanels/NotificationCards$Card;->outerRadius:I

    int-to-float v7, v7

    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v8

    int-to-float v8, v8

    invoke-static {v1, v6, v7, v8}, Ldev/oos/nativepanels/NotificationCards;->scaleRadius(FFFF)F

    move-result v1

    :goto_4
    move v7, v1

    if-eqz v0, :cond_5

    .line 1050
    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v0

    int-to-float v0, v0

    goto :goto_5

    :cond_5
    iget v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->innerRadius:I

    int-to-float v0, v0

    iget v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->outerRadius:I

    int-to-float v1, v1

    invoke-virtual {p0, v4}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v4

    int-to-float v4, v4

    invoke-static {v3, v0, v1, v4}, Ldev/oos/nativepanels/NotificationCards;->scaleRadius(FFFF)F

    move-result v0

    :goto_5
    move v8, v0

    .line 1053
    iget-object v6, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-static {}, Landroid/animation/ValueAnimator;->areAnimatorsEnabled()Z

    move-result v11

    move-wide v9, p1

    invoke-virtual/range {v6 .. v11}, Ldev/oos/nativepanels/NotificationCornerTransition;->target(FFJZ)V

    .line 1054
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-virtual {p1, v9, v10}, Ldev/oos/nativepanels/NotificationCornerTransition;->top(J)F

    move-result p1

    .line 1055
    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-virtual {p2, v9, v10}, Ldev/oos/nativepanels/NotificationCornerTransition;->bottom(J)F

    move-result p2

    .line 1056
    iget v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->innerRadius:I

    int-to-float v0, v0

    sub-float/2addr v0, p1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->cornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-virtual {v1, v9, v10}, Ldev/oos/nativepanels/NotificationCornerTransition;->top(J)F

    move-result v1

    mul-float/2addr v0, v1

    add-float/2addr p1, v0

    .line 1057
    iget v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->innerRadius:I

    int-to-float v0, v0

    sub-float/2addr v0, p2

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->cornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-virtual {v1, v9, v10}, Ldev/oos/nativepanels/NotificationCornerTransition;->bottom(J)F

    move-result v1

    mul-float/2addr v0, v1

    add-float/2addr p2, v0

    .line 1058
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapePrepared:Z

    xor-int/2addr v0, v5

    move v1, v2

    .line 1059
    :goto_6
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    array-length v4, v3

    if-ge v1, v4, :cond_8

    const/4 v4, 0x4

    if-ge v1, v4, :cond_6

    move v4, p1

    goto :goto_7

    :cond_6
    move v4, p2

    .line 1061
    :goto_7
    aget v6, v3, v1

    cmpl-float v6, v6, v4

    if-eqz v6, :cond_7

    aput v4, v3, v1

    move v0, v5

    :cond_7
    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    .line 1063
    :cond_8
    iput-boolean v5, p0, Ldev/oos/nativepanels/NotificationCards$Card;->shapePrepared:Z

    if-eqz v0, :cond_b

    .line 1065
    :goto_8
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->art:Landroid/graphics/drawable/LayerDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    move-result p1

    if-ge v2, p1, :cond_a

    .line 1066
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->art:Landroid/graphics/drawable/LayerDrawable;

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    instance-of p2, p1, Landroid/graphics/drawable/GradientDrawable;

    if-eqz p2, :cond_9

    check-cast p1, Landroid/graphics/drawable/GradientDrawable;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    invoke-virtual {p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    :cond_9
    add-int/lit8 v2, v2, 0x1

    goto :goto_8

    .line 1067
    :cond_a
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_b
    return-void
.end method

.method restore()V
    .locals 2

    .line 1211
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationCards$Inset;

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationCards$Inset;->restore()V

    goto :goto_0

    .line 1212
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v0, 0x0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->large:Landroid/view/View;

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->small:Landroid/view/View;

    return-void
.end method

.method update(Ldev/oos/nativepanels/NotificationCards$Surface;Landroid/view/View;Landroid/view/View;I)V
    .locals 9

    .line 1175
    sget-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->CALL:Ldev/oos/nativepanels/NotificationCards$Surface;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne p1, v0, :cond_0

    move p1, v1

    goto :goto_0

    :cond_0
    move p1, v2

    .line 1176
    :goto_0
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->keepNativeFill:Z

    if-ne v0, p1, :cond_1

    if-nez p1, :cond_3

    iget v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->tint:I

    if-eq v0, p4, :cond_3

    .line 1177
    :cond_1
    iput-boolean p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->keepNativeFill:Z

    if-nez p1, :cond_2

    .line 1179
    iput p4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->tint:I

    .line 1180
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->base:Landroid/graphics/drawable/GradientDrawable;

    invoke-virtual {p1, p4}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 1181
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeTint:Ldev/oos/nativepanels/NotificationBackgroundTint;

    invoke-virtual {p1, p4}, Ldev/oos/nativepanels/NotificationBackgroundTint;->setColor(I)V

    .line 1183
    :cond_2
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 1184
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetoverlayBackgrounds(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayRegistry;

    move-result-object p1

    iget-object p4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p1, p4}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->invalidateOwner(Landroid/view/View;)V

    .line 1186
    :cond_3
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->small:Landroid/view/View;

    if-ne p1, p2, :cond_4

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->large:Landroid/view/View;

    if-ne p1, p3, :cond_4

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    .line 1187
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_8

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ldev/oos/nativepanels/NotificationCards$Inset;

    iget p1, p1, Ldev/oos/nativepanels/NotificationCards$Inset;->density:I

    iget-object p4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    invoke-virtual {p4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p4

    iget p4, p4, Landroid/util/DisplayMetrics;->densityDpi:I

    if-eq p1, p4, :cond_8

    .line 1188
    :cond_4
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->restore()V

    .line 1189
    iput-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->small:Landroid/view/View;

    iput-object p3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->large:Landroid/view/View;

    .line 1190
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetouterMargin(Ldev/oos/nativepanels/NotificationCards;)I

    move-result p1

    if-nez p1, :cond_5

    goto/16 :goto_5

    .line 1191
    :cond_5
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p2}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetouterMargin(Ldev/oos/nativepanels/NotificationCards;)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v7

    .line 1193
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->large:Landroid/view/View;

    if-eqz p1, :cond_8

    .line 1194
    const-string p2, "bigText"

    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetbigTextLayout(Ldev/oos/nativepanels/NotificationCards;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->large:Landroid/view/View;

    const p3, 0x1020018

    invoke-virtual {p2, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    goto :goto_1

    :cond_6
    move v6, v2

    goto :goto_2

    :cond_7
    :goto_1
    move v6, v1

    .line 1195
    :goto_2
    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->large:Landroid/view/View;

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetcolumnId(Ldev/oos/nativepanels/NotificationCards;)I

    move-result v5

    const/16 p1, 0x10

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v8

    move-object v3, p0

    invoke-virtual/range {v3 .. v8}, Ldev/oos/nativepanels/NotificationCards$Card;->add(Landroid/view/View;IZII)V

    .line 1196
    iget-object v4, v3, Ldev/oos/nativepanels/NotificationCards$Card;->large:Landroid/view/View;

    iget-object p0, v3, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetsmartReplyId(Ldev/oos/nativepanels/NotificationCards;)I

    move-result v5

    const/4 v6, 0x0

    invoke-virtual {v3, p1}, Ldev/oos/nativepanels/NotificationCards$Card;->dp(I)I

    move-result v8

    invoke-virtual/range {v3 .. v8}, Ldev/oos/nativepanels/NotificationCards$Card;->add(Landroid/view/View;IZII)V

    goto :goto_3

    :cond_8
    move-object v3, p0

    .line 1199
    :goto_3
    iget-object p0, v3, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ldev/oos/nativepanels/NotificationCards$Inset;

    invoke-virtual {p1}, Ldev/oos/nativepanels/NotificationCards$Inset;->apply()V

    goto :goto_4

    :cond_9
    :goto_5
    return-void
.end method

.method updateCorners(J)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 1072
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {v0}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetcorners(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [F

    .line 1073
    iget-boolean v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    const/4 v2, 0x4

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    aget v1, v0, v3

    iget v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    cmpl-float v1, v1, v4

    if-nez v1, :cond_0

    aget v1, v0, v2

    iget v4, p0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    cmpl-float v1, v1, v4

    if-eqz v1, :cond_1

    .line 1075
    :cond_0
    aget v1, v0, v3

    aget v0, v0, v2

    invoke-virtual {p0, v1, v0}, Ldev/oos/nativepanels/NotificationCards$Card;->captureNativeCorners(FF)V

    .line 1076
    iput-boolean v3, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    .line 1077
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->clearNativeClipOwnership()V

    .line 1079
    :cond_1
    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCards$Card;->resolveCorners(J)V

    .line 1080
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-static {v0, v1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$mcanTintBackground(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_2

    .line 1081
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->releaseCorners()V

    return-void

    .line 1084
    :cond_2
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->applyNativeCorners()V

    .line 1085
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationCards$Card;->applyOverlayCorners()V

    .line 1086
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->cornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-virtual {v0, p1, p2}, Ldev/oos/nativepanels/NotificationCornerTransition;->isRunning(J)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    invoke-virtual {v0, p1, p2}, Ldev/oos/nativepanels/NotificationCornerTransition;->isRunning(J)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    return-void

    .line 1087
    :cond_4
    :goto_0
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 1088
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Card;->this$0:Ldev/oos/nativepanels/NotificationCards;

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationCards;->-$$Nest$fgetoverlayBackgrounds(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayRegistry;

    move-result-object p1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p1, p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->invalidateOwner(Landroid/view/View;)V

    return-void
.end method
