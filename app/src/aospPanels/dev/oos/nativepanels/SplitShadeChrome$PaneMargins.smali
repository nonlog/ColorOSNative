.class final Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;
.super Ljava/lang/Object;
.source "SplitShadeChrome.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/SplitShadeChrome;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "PaneMargins"
.end annotation


# instance fields
.field private adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

.field private appliedBottom:I

.field private appliedTop:I

.field private baseBottom:I

.field private baseTop:I

.field private child:Landroid/view/View;


# direct methods
.method constructor <init>()V
    .locals 0

    .line 78
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method fit(Landroid/view/View;II)V
    .locals 6

    .line 83
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->child:Landroid/view/View;

    if-eq v0, p1, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->restore()V

    .line 84
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_6

    check-cast v0, Landroid/view/ViewGroup;

    .line 85
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v2, :cond_6

    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 86
    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    if-ne v2, v1, :cond_1

    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedTop:I

    if-eq v2, v3, :cond_2

    :cond_1
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->baseTop:I

    .line 87
    :cond_2
    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    if-ne v2, v1, :cond_3

    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedBottom:I

    if-eq v2, v3, :cond_4

    :cond_3
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iput v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->baseBottom:I

    .line 88
    :cond_4
    iput-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    .line 89
    iput-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->child:Landroid/view/View;

    const/4 v2, 0x0

    .line 90
    invoke-static {v0, v2}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result v3

    .line 91
    iget v4, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->baseTop:I

    sub-int/2addr p2, v3

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getPaddingTop()I

    move-result v5

    sub-int/2addr p2, v5

    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {v4, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedTop:I

    .line 92
    iget p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->baseBottom:I

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getHeight()I

    move-result v4

    add-int/2addr v3, v4

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result v0

    sub-int/2addr v3, v0

    sub-int/2addr v3, p3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result p3

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedBottom:I

    .line 93
    iget p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedTop:I

    iget p3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-ne p2, p3, :cond_5

    iget p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedBottom:I

    iget p3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    if-eq p2, p3, :cond_6

    .line 94
    :cond_5
    iget p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedTop:I

    iput p2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 95
    iget p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedBottom:I

    iput p0, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 96
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_6
    return-void
.end method

.method restore()V
    .locals 3

    .line 100
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->child:Landroid/view/View;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    if-ne v0, v1, :cond_3

    .line 101
    iget v0, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedTop:I

    if-ne v0, v1, :cond_0

    iget v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->baseTop:I

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 102
    :goto_0
    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->appliedBottom:I

    if-ne v1, v2, :cond_1

    iget v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->baseBottom:I

    goto :goto_1

    :cond_1
    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 103
    :goto_1
    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-ne v0, v2, :cond_2

    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    if-eq v1, v2, :cond_3

    .line 104
    :cond_2
    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    iput v0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 105
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 106
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->child:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_3
    const/4 v0, 0x0

    .line 109
    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->child:Landroid/view/View;

    .line 110
    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->adjusted:Landroid/view/ViewGroup$MarginLayoutParams;

    return-void
.end method
