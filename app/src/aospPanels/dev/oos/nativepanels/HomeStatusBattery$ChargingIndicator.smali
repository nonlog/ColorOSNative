.class final Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;
.super Ljava/lang/Object;
.source "HomeStatusBattery.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/HomeStatusBattery;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "ChargingIndicator"
.end annotation


# instance fields
.field private savedClip:Landroid/graphics/Rect;

.field private savedLayout:Landroid/widget/LinearLayout$LayoutParams;

.field private final view:Landroid/view/View;


# direct methods
.method constructor <init>(Landroid/view/View;)V
    .locals 0

    .line 271
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->view:Landroid/view/View;

    return-void
.end method


# virtual methods
.method setHidden(Z)Z
    .locals 4

    .line 274
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->view:Landroid/view/View;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    iget-object v2, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->savedLayout:Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    if-ne p1, v2, :cond_1

    goto :goto_2

    :cond_1
    if-eqz p1, :cond_3

    .line 276
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    instance-of v0, p1, Landroid/widget/LinearLayout$LayoutParams;

    if-eqz v0, :cond_2

    check-cast p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 277
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->savedLayout:Landroid/widget/LinearLayout$LayoutParams;

    .line 278
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->view:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getClipBounds()Landroid/graphics/Rect;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->savedClip:Landroid/graphics/Rect;

    .line 279
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/widget/LinearLayout$LayoutParams;)V

    .line 280
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->width:I

    const/4 p1, 0x0

    .line 281
    iput p1, v0, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 282
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 283
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout$LayoutParams;->setMarginStart(I)V

    .line 284
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout$LayoutParams;->setMarginEnd(I)V

    .line 285
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->view:Landroid/view/View;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p1, v1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 286
    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->view:Landroid/view/View;

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_2
    return v1

    .line 288
    :cond_3
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->savedClip:Landroid/graphics/Rect;

    invoke-virtual {v0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 289
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->view:Landroid/view/View;

    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->savedLayout:Landroid/widget/LinearLayout$LayoutParams;

    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x0

    .line 290
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->savedLayout:Landroid/widget/LinearLayout$LayoutParams;

    .line 291
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$ChargingIndicator;->savedClip:Landroid/graphics/Rect;

    :goto_1
    return v3

    :cond_4
    :goto_2
    return v1
.end method
