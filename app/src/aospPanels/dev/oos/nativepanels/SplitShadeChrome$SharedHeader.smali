.class final Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;
.super Ljava/lang/Object;
.source "SplitShadeChrome.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/SplitShadeChrome;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "SharedHeader"
.end annotation


# instance fields
.field height:I

.field private final margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

.field private panel:Landroid/widget/FrameLayout;

.field reserve:I


# direct methods
.method constructor <init>()V
    .locals 1

    .line 116
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 118
    new-instance v0, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    invoke-direct {v0}, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    return-void
.end method


# virtual methods
.method place(Landroid/view/View;Landroid/view/View;Landroid/widget/FrameLayout;I)V
    .locals 5

    .line 123
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    if-nez v0, :cond_7

    if-eqz p3, :cond_6

    .line 124
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eq v0, p3, :cond_0

    goto/16 :goto_2

    .line 125
    :cond_0
    invoke-static {}, Ldev/oos/nativepanels/SplitShadeChrome;->-$$Nest$sfgetpanelId()I

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v2, "id"

    const-string v3, "com.android.systemui"

    const-string v4, "notification_panel"

    invoke-virtual {v0, v4, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ldev/oos/nativepanels/SplitShadeChrome;->-$$Nest$sfputpanelId(I)V

    :cond_1
    move-object v0, p1

    .line 126
    :goto_0
    invoke-static {}, Ldev/oos/nativepanels/SplitShadeChrome;->-$$Nest$sfgetpanelId()I

    move-result v2

    if-eqz v2, :cond_4

    if-eqz v0, :cond_4

    .line 127
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {}, Ldev/oos/nativepanels/SplitShadeChrome;->-$$Nest$sfgetpanelId()I

    move-result v3

    if-ne v2, v3, :cond_2

    instance-of v2, v0, Landroid/widget/FrameLayout;

    if-eqz v2, :cond_2

    move-object v2, v0

    check-cast v2, Landroid/widget/FrameLayout;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->getWidth()I

    move-result v3

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-static {v3, v4}, Ldev/oos/nativepanels/SplitShadeChrome;->narrow(II)Z

    move-result v3

    if-nez v3, :cond_2

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->getWidth()I

    move-result v3

    if-lez v3, :cond_2

    .line 128
    iput-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    goto :goto_1

    .line 126
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v2, v0, Landroid/view/View;

    if-eqz v2, :cond_3

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    goto :goto_0

    .line 132
    :cond_4
    :goto_1
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    if-nez v0, :cond_5

    goto :goto_2

    .line 133
    :cond_5
    invoke-virtual {p3, p2}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 134
    iget-object p3, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    const/16 v3, 0x30

    invoke-direct {v0, v2, v1, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {p3, p2, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_3

    :cond_6
    :goto_2
    return-void

    .line 136
    :cond_7
    :goto_3
    invoke-virtual {p1}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object p3

    .line 137
    invoke-static {p1, p3}, Ldev/oos/nativepanels/SplitShadeChrome;->barHeight(Landroid/view/View;Landroid/view/WindowInsets;)I

    move-result v0

    iput v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->height:I

    .line 138
    invoke-static {p3}, Ldev/oos/nativepanels/SplitShadeChrome;->safeInsets(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    .line 140
    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    const/4 v3, 0x1

    invoke-static {v2, v3}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result v2

    .line 141
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v3

    sub-int/2addr v3, v2

    iget-object v4, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    invoke-virtual {v4}, Landroid/widget/FrameLayout;->getWidth()I

    move-result v4

    sub-int/2addr v3, v4

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 142
    iget v4, v0, Landroid/graphics/Insets;->left:I

    sub-int/2addr v4, v2

    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->getPaddingLeft()I

    move-result v2

    sub-int/2addr v4, v2

    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v2, p4

    .line 143
    iget v0, v0, Landroid/graphics/Insets;->right:I

    sub-int/2addr v0, v3

    iget-object v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    invoke-virtual {v3}, Landroid/widget/FrameLayout;->getPaddingRight()I

    move-result v3

    sub-int/2addr v0, v3

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    add-int/2addr v0, p4

    .line 144
    invoke-virtual {p2}, Landroid/view/View;->getPaddingLeft()I

    move-result p4

    if-ne p4, v2, :cond_8

    invoke-virtual {p2}, Landroid/view/View;->getPaddingRight()I

    move-result p4

    if-ne p4, v0, :cond_8

    invoke-virtual {p2}, Landroid/view/View;->getPaddingTop()I

    move-result p4

    if-eqz p4, :cond_9

    .line 145
    :cond_8
    invoke-virtual {p2, v2, v1, v0, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 146
    :cond_9
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p4

    check-cast p4, Landroid/widget/FrameLayout$LayoutParams;

    .line 147
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    invoke-static {v0, v1}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result v0

    iget-object v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->getPaddingTop()I

    move-result v2

    add-int/2addr v0, v2

    .line 148
    iget v2, p4, Landroid/widget/FrameLayout$LayoutParams;->height:I

    iget v3, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->height:I

    if-ne v2, v3, :cond_a

    iget v2, p4, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    neg-int v3, v0

    if-eq v2, v3, :cond_b

    .line 149
    :cond_a
    iget v2, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->height:I

    iput v2, p4, Landroid/widget/FrameLayout$LayoutParams;->height:I

    neg-int v0, v0

    .line 150
    iput v0, p4, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 151
    invoke-virtual {p2, p4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 153
    :cond_b
    invoke-static {p1}, Ldev/oos/nativepanels/SplitShadeChrome;->qsSlot(Landroid/view/View;)Landroid/view/View;

    move-result-object p2

    .line 154
    invoke-static {}, Ldev/oos/nativepanels/SplitShadeChrome;->-$$Nest$sfgetqsId()I

    move-result p4

    if-eqz p4, :cond_c

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p4

    invoke-static {}, Ldev/oos/nativepanels/SplitShadeChrome;->-$$Nest$sfgetqsId()I

    move-result v0

    if-ne p4, v0, :cond_c

    iget-object p4, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    iget v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->height:I

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-static {p3}, Ldev/oos/nativepanels/SplitShadeChrome;->bottomInset(Landroid/view/WindowInsets;)I

    move-result p3

    sub-int/2addr v2, p3

    invoke-virtual {p4, p2, v0, v2}, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->fit(Landroid/view/View;II)V

    .line 155
    :cond_c
    iget p2, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->height:I

    invoke-static {p1, v1}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result p3

    sub-int/2addr p2, p3

    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    move-result p1

    sub-int/2addr p2, p1

    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->reserve:I

    return-void
.end method

.method placed()Z
    .locals 0

    .line 120
    iget-object p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method restore(Landroid/view/View;Landroid/widget/FrameLayout;)V
    .locals 3

    .line 159
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    if-nez v0, :cond_0

    goto :goto_0

    .line 160
    :cond_0
    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 161
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->margins:Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;->restore()V

    const/4 v0, 0x0

    .line 162
    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->panel:Landroid/widget/FrameLayout;

    const/4 v0, 0x0

    .line 163
    iput v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->reserve:I

    iput v0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->height:I

    const/high16 p0, 0x3f800000    # 1.0f

    .line 164
    invoke-virtual {p1, p0}, Landroid/view/View;->setAlpha(F)V

    .line 165
    new-instance p0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v0, -0x2

    const/16 v1, 0x30

    const/4 v2, -0x1

    invoke-direct {p0, v2, v0, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {p1, p0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p2, :cond_1

    .line 166
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    if-nez p0, :cond_1

    invoke-virtual {p2, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    :cond_1
    :goto_0
    return-void
.end method
