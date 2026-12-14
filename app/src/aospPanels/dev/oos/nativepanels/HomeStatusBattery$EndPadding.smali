.class final Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;
.super Ljava/lang/Object;
.source "HomeStatusBattery.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/HomeStatusBattery;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "EndPadding"
.end annotation


# instance fields
.field base:I

.field extra:I

.field final group:Landroid/view/ViewGroup;

.field last:I


# direct methods
.method constructor <init>(Landroid/view/ViewGroup;)V
    .locals 0

    .line 331
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 332
    iput-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->group:Landroid/view/ViewGroup;

    .line 333
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getPaddingEnd()I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->last:I

    iput p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->base:I

    return-void
.end method


# virtual methods
.method needs(I)Z
    .locals 1

    .line 337
    iget v0, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->extra:I

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->group:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getPaddingEnd()I

    move-result p1

    iget p0, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->last:I

    if-eq p1, p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method set(I)V
    .locals 3

    .line 341
    iget-object v0, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->group:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getPaddingEnd()I

    move-result v0

    .line 342
    iget v1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->last:I

    if-eq v0, v1, :cond_0

    iput v0, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->base:I

    .line 343
    :cond_0
    iput p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->extra:I

    .line 344
    if-ltz p1, :cond_restore_base

    move v1, p1

    goto :goto_store_last

    :cond_restore_base
    iget v1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->base:I

    :goto_store_last
    iput v1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->last:I

    if-eq v0, v1, :cond_1

    .line 345
    iget-object p1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->group:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getPaddingStart()I

    move-result v0

    iget-object v1, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->group:Landroid/view/ViewGroup;

    .line 346
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getPaddingTop()I

    move-result v1

    iget v2, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->last:I

    iget-object p0, p0, Ldev/oos/nativepanels/HomeStatusBattery$EndPadding;->group:Landroid/view/ViewGroup;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result p0

    .line 345
    invoke-virtual {p1, v0, v1, v2, p0}, Landroid/view/ViewGroup;->setPaddingRelative(IIII)V

    :cond_1
    return-void
.end method
