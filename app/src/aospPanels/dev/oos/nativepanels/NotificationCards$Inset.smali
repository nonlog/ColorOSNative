.class final Ldev/oos/nativepanels/NotificationCards$Inset;
.super Ljava/lang/Object;
.source "NotificationCards.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationCards;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Inset"
.end annotation


# instance fields
.field final density:I

.field final from:I

.field owned:Z

.field final padding:Z

.field previous:I

.field final to:I

.field final view:Landroid/view/View;


# direct methods
.method constructor <init>(Landroid/view/View;ZII)V
    .locals 0

    .line 1227
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1228
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    iput-boolean p2, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->padding:Z

    iput p3, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->from:I

    iput p4, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->to:I

    .line 1229
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->densityDpi:I

    iput p1, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->density:I

    return-void
.end method


# virtual methods
.method apply()V
    .locals 4

    .line 1239
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 1240
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/NotificationCards$Inset;->get(Landroid/view/ViewGroup$MarginLayoutParams;)I

    move-result v1

    .line 1241
    iget v2, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->to:I

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    .line 1242
    iput-boolean v3, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->owned:Z

    .line 1243
    iget v3, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->from:I

    if-ne v1, v3, :cond_1

    .line 1245
    iput v1, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->previous:I

    .line 1246
    invoke-virtual {p0, v0, v2}, Ldev/oos/nativepanels/NotificationCards$Inset;->set(Landroid/view/ViewGroup$MarginLayoutParams;I)V

    const/4 v0, 0x1

    .line 1247
    iput-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->owned:Z

    :cond_1
    :goto_0
    return-void
.end method

.method get(Landroid/view/ViewGroup$MarginLayoutParams;)I
    .locals 1

    .line 1232
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->padding:Z

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    move-result p0

    return p0

    :cond_0
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    move-result p0

    return p0
.end method

.method restore()V
    .locals 3

    .line 1251
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->owned:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/NotificationCards$Inset;->get(Landroid/view/ViewGroup$MarginLayoutParams;)I

    move-result v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->to:I

    if-ne v1, v2, :cond_0

    iget v1, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->previous:I

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/NotificationCards$Inset;->set(Landroid/view/ViewGroup$MarginLayoutParams;I)V

    :cond_0
    return-void
.end method

.method set(Landroid/view/ViewGroup$MarginLayoutParams;I)V
    .locals 2

    .line 1235
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->padding:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    move-result v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    move-result v1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result p0

    invoke-virtual {p1, v0, v1, p2, p0}, Landroid/view/View;->setPaddingRelative(IIII)V

    return-void

    .line 1236
    :cond_0
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Inset;->view:Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method
