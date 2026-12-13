.class final Ldev/oos/nativepanels/SplitShadeChrome;
.super Ljava/lang/Object;
.source "SplitShadeChrome.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/SplitShadeChrome$Surface;,
        Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;,
        Ldev/oos/nativepanels/SplitShadeChrome$PaneMargins;
    }
.end annotation


# static fields
.field private static panelId:I

.field private static qsId:I

.field private static statusHeightId:I


# instance fields
.field private battery:Landroid/view/View;

.field private header:Landroid/view/View;

.field private hidBattery:Z

.field private hidIcons:Z

.field private hidPrivacyGroup:Z

.field private icons:Landroid/view/View;

.field private retryAfter:J

.field private stockPrivacyGroup:Landroid/view/View;


# direct methods
.method static bridge synthetic -$$Nest$sfgetpanelId()I
    .locals 1

    sget v0, Ldev/oos/nativepanels/SplitShadeChrome;->panelId:I

    return v0
.end method

.method static bridge synthetic -$$Nest$sfgetqsId()I
    .locals 1

    sget v0, Ldev/oos/nativepanels/SplitShadeChrome;->qsId:I

    return v0
.end method

.method static bridge synthetic -$$Nest$sfputpanelId(I)V
    .locals 0

    sput p0, Ldev/oos/nativepanels/SplitShadeChrome;->panelId:I

    return-void
.end method

.method constructor <init>()V
    .locals 0

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static barHeight(Landroid/view/View;Landroid/view/WindowInsets;)I
    .locals 4

    .line 59
    sget v0, Ldev/oos/nativepanels/SplitShadeChrome;->statusHeightId:I

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "dimen"

    const-string v2, "android"

    const-string v3, "status_bar_height"

    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    sput v0, Ldev/oos/nativepanels/SplitShadeChrome;->statusHeightId:I

    .line 60
    :cond_0
    sget v0, Ldev/oos/nativepanels/SplitShadeChrome;->statusHeightId:I

    const/4 v1, 0x0

    if-nez v0, :cond_1

    move p0, v1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Ldev/oos/nativepanels/SplitShadeChrome;->statusHeightId:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p0

    :goto_0
    if-nez p1, :cond_2

    return p0

    .line 62
    :cond_2
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object v0

    iget v0, v0, Landroid/graphics/Insets;->top:I

    invoke-static {p0, v0}, Ljava/lang/Math;->max(II)I

    move-result p0

    .line 63
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getDisplayCutout()Landroid/view/DisplayCutout;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_1

    .line 65
    :cond_3
    invoke-virtual {p1}, Landroid/view/DisplayCutout;->getSafeInsetTop()I

    move-result v0

    if-nez v0, :cond_4

    :goto_1
    return p0

    .line 66
    :cond_4
    invoke-virtual {p1}, Landroid/view/DisplayCutout;->getBoundingRectTop()Landroid/graphics/Rect;

    move-result-object v0

    .line 67
    invoke-virtual {p1}, Landroid/view/DisplayCutout;->getSafeInsetTop()I

    move-result p1

    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_2

    :cond_5
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    iget v0, v0, Landroid/graphics/Rect;->top:I

    add-int/2addr v1, v0

    :goto_2
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method static bottomInset(Landroid/view/WindowInsets;)I
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    .line 72
    :cond_0
    invoke-static {}, Landroid/view/WindowInsets$Type;->navigationBars()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    move-result-object v0

    iget v0, v0, Landroid/graphics/Insets;->bottom:I

    .line 73
    invoke-virtual {p0}, Landroid/view/WindowInsets;->getDisplayCutout()Landroid/view/DisplayCutout;

    move-result-object v1

    if-nez v1, :cond_1

    return v0

    :cond_1
    invoke-virtual {p0}, Landroid/view/WindowInsets;->getDisplayCutout()Landroid/view/DisplayCutout;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/DisplayCutout;->getSafeInsetBottom()I

    move-result p0

    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method static landscape(Landroid/view/View;)Z
    .locals 1

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    iget p0, p0, Landroid/content/res/Configuration;->orientation:I

    const/4 v0, 0x2

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method static layoutCoordinate(Landroid/view/View;Z)I
    .locals 3

    const/4 v0, 0x0

    .line 47
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/View;

    if-eqz v2, :cond_1

    check-cast v1, Landroid/view/View;

    if-eqz p1, :cond_0

    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    move-result p0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result p0

    :goto_1
    add-int/2addr v0, p0

    move-object p0, v1

    goto :goto_0

    :cond_1
    return v0
.end method

.method private static named(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;
    .locals 3

    .line 176
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "id"

    const-string v2, "com.android.systemui"

    invoke-virtual {v0, p1, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 177
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method static narrow(II)Z
    .locals 1

    if-lez p0, :cond_0

    int-to-float p0, p0

    int-to-float p1, p1

    const v0, 0x3f333333    # 0.7f

    mul-float/2addr p1, v0

    cmpg-float p0, p0, p1

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method static qsSlot(Landroid/view/View;)Landroid/view/View;
    .locals 4

    .line 25
    sget v0, Ldev/oos/nativepanels/SplitShadeChrome;->qsId:I

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "id"

    const-string v2, "com.android.systemui"

    const-string v3, "qs_frame"

    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    sput v0, Ldev/oos/nativepanels/SplitShadeChrome;->qsId:I

    .line 26
    :cond_0
    sget v0, Ldev/oos/nativepanels/SplitShadeChrome;->qsId:I

    move-object v1, p0

    :goto_0
    if-eqz v1, :cond_3

    if-eqz v0, :cond_1

    .line 28
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v2

    if-ne v2, v0, :cond_1

    return-object v1

    .line 27
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/View;

    if-eqz v2, :cond_2

    check-cast v1, Landroid/view/View;

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    goto :goto_0

    :cond_3
    return-object p0
.end method

.method static safeInsets(Landroid/view/WindowInsets;)Landroid/graphics/Insets;
    .locals 2

    if-nez p0, :cond_0

    .line 54
    sget-object p0, Landroid/graphics/Insets;->NONE:Landroid/graphics/Insets;

    return-object p0

    .line 55
    :cond_0
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    move-result v0

    invoke-static {}, Landroid/view/WindowInsets$Type;->navigationBars()I

    move-result v1

    or-int/2addr v0, v1

    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    move-result v1

    or-int/2addr v0, v1

    .line 54
    invoke-virtual {p0, v0}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object p0

    return-object p0
.end method

.method static split(Landroid/view/View;Z)Z
    .locals 4

    .line 33
    invoke-static {p0}, Ldev/oos/nativepanels/SplitShadeChrome;->landscape(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 34
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v3

    if-gt v2, v3, :cond_1

    return v1

    :cond_1
    if-nez p1, :cond_3

    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-static {p1, v2}, Ldev/oos/nativepanels/SplitShadeChrome;->narrow(II)Z

    move-result p1

    if-nez p1, :cond_3

    invoke-static {p0}, Ldev/oos/nativepanels/SplitShadeChrome;->qsSlot(Landroid/view/View;)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p0

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-static {p0, p1}, Ldev/oos/nativepanels/SplitShadeChrome;->narrow(II)Z

    move-result p0

    if-eqz p0, :cond_2

    goto :goto_0

    :cond_2
    return v1

    :cond_3
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method private static suppress(Landroid/view/View;Z)Z
    .locals 2

    if-eqz p0, :cond_2

    .line 198
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    goto :goto_0

    .line 199
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-eqz v0, :cond_1

    return p1

    :cond_1
    const/4 p1, 0x4

    .line 200
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method restore()V
    .locals 3

    .line 217
    iget-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidIcons:Z

    const/4 v1, 0x4

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->icons:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->icons:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 218
    :cond_0
    iget-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidBattery:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->battery:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->battery:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 219
    :cond_1
    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/SplitShadeChrome;->syncPrivacy(Z)V

    const/4 v0, 0x0

    .line 220
    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->battery:Landroid/view/View;

    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->icons:Landroid/view/View;

    iput-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->stockPrivacyGroup:Landroid/view/View;

    .line 221
    iput-boolean v2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidBattery:Z

    iput-boolean v2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidIcons:Z

    const-wide/16 v0, 0x0

    .line 222
    iput-wide v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->retryAfter:J

    return-void
.end method

.method showNativeHeader(Landroid/view/View;Z)V
    .locals 4

    if-eqz p2, :cond_0

    .line 181
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v1

    if-eq v0, v1, :cond_1

    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/SplitShadeChrome;->restore()V

    :cond_1
    if-nez p2, :cond_2

    goto :goto_0

    .line 183
    :cond_2
    iget-object p2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    if-eqz p2, :cond_3

    iget-object p2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->icons:Landroid/view/View;

    if-nez p2, :cond_7

    iget-object p2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->battery:Landroid/view/View;

    if-nez p2, :cond_7

    .line 184
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    .line 185
    iget-wide v2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->retryAfter:J

    cmp-long p2, v0, v2

    if-gez p2, :cond_4

    goto :goto_0

    :cond_4
    const-wide/16 v2, 0x15e

    add-long/2addr v0, v2

    .line 186
    iput-wide v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->retryAfter:J

    .line 187
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    const-string p2, "split_shade_status_bar"

    invoke-static {p1, p2}, Ldev/oos/nativepanels/SplitShadeChrome;->named(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    if-nez p1, :cond_5

    :goto_0
    return-void

    .line 189
    :cond_5
    const-string p2, "batteryRemainingIcon"

    invoke-static {p1, p2}, Ldev/oos/nativepanels/SplitShadeChrome;->named(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->battery:Landroid/view/View;

    if-nez p1, :cond_6

    .line 190
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    const-string p2, "shade_header_system_icons"

    invoke-static {p1, p2}, Ldev/oos/nativepanels/SplitShadeChrome;->named(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    goto :goto_1

    :cond_6
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->icons:Landroid/view/View;

    if-nez p1, :cond_7

    .line 191
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    const-string p2, "statusIcons"

    invoke-static {p1, p2}, Ldev/oos/nativepanels/SplitShadeChrome;->named(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->icons:Landroid/view/View;

    .line 193
    :cond_7
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->icons:Landroid/view/View;

    iget-boolean p2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidIcons:Z

    invoke-static {p1, p2}, Ldev/oos/nativepanels/SplitShadeChrome;->suppress(Landroid/view/View;Z)Z

    move-result p1

    iput-boolean p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidIcons:Z

    .line 194
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->battery:Landroid/view/View;

    iget-boolean p2, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidBattery:Z

    invoke-static {p1, p2}, Ldev/oos/nativepanels/SplitShadeChrome;->suppress(Landroid/view/View;Z)Z

    move-result p1

    iput-boolean p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidBattery:Z

    return-void
.end method

.method suppressed()Z
    .locals 1

    .line 225
    iget-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidIcons:Z

    if-nez v0, :cond_1

    iget-boolean p0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidBattery:Z

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method syncPrivacy(Z)V
    .locals 2

    if-eqz p1, :cond_1

    .line 206
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->header:Landroid/view/View;

    if-eqz p1, :cond_1

    .line 207
    iget-object v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->stockPrivacyGroup:Landroid/view/View;

    if-nez v0, :cond_0

    const-string v0, "icons"

    invoke-static {p1, v0}, Ldev/oos/nativepanels/SplitShadeChrome;->named(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->stockPrivacyGroup:Landroid/view/View;

    .line 208
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->stockPrivacyGroup:Landroid/view/View;

    iget-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidPrivacyGroup:Z

    invoke-static {p1, v0}, Ldev/oos/nativepanels/SplitShadeChrome;->suppress(Landroid/view/View;Z)Z

    move-result p1

    iput-boolean p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidPrivacyGroup:Z

    return-void

    .line 209
    :cond_1
    iget-boolean p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidPrivacyGroup:Z

    if-eqz p1, :cond_3

    .line 210
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->stockPrivacyGroup:Landroid/view/View;

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result p1

    const/4 v1, 0x4

    if-ne p1, v1, :cond_2

    .line 211
    iget-object p1, p0, Ldev/oos/nativepanels/SplitShadeChrome;->stockPrivacyGroup:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 212
    :cond_2
    iput-boolean v0, p0, Ldev/oos/nativepanels/SplitShadeChrome;->hidPrivacyGroup:Z

    :cond_3
    return-void
.end method
