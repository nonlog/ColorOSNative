.class final Ldev/oos/nativepanels/ShadeDecor;
.super Ljava/lang/Object;
.source "ShadeDecor.java"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/ShadeDecor$ButtonColors;
    }
.end annotation


# instance fields
.field private addedMotion:F

.field private appliedMotion:F

.field private automatic:Z

.field private final battery:Landroid/widget/TextView;

.field brightnessBand:I

.field brightnessHapticProvider:Ljava/lang/Object;

.field brightnessHaptics:Ljava/lang/Object;

.field private brightnessWritable:Z

.field buttonFactory:Ljava/lang/Object;

.field private final buttons:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/widget/ImageButton;",
            "Ldev/oos/nativepanels/ShadeDecor$ButtonColors;",
            ">;"
        }
    .end annotation
.end field

.field private final changes:Landroid/content/BroadcastReceiver;

.field private final clock:Landroid/widget/TextClock;

.field private final clockBounds:Landroid/graphics/Rect;

.field private clockGraph:Ljava/lang/Object;

.field private clockScale:F

.field private final context:Landroid/content/Context;

.field private final date:Landroid/widget/TextClock;

.field private disposed:Z

.field dragStarts:I

.field dragging:Z

.field private final expandedClock:Landroid/widget/TextClock;

.field private fallbackColors:Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

.field private foreground:I

.field private fraction:F

.field final frame:Landroid/widget/FrameLayout;

.field hapticAccepted:I

.field hapticRequests:I

.field final hapticTiles:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final hasAutomaticBrightness:Z

.field private final header:Landroid/widget/LinearLayout;

.field private headerBound:Z

.field headerFactory:Ljava/lang/Object;

.field private headerHost:Landroid/widget/FrameLayout;

.field private headerTranslation:F

.field private final horizontal:I

.field private final hostOrigin:[I

.field private lastPortraitInset:I

.field private lastReserve:I

.field private lastSharedHeight:I

.field private lastSharedWidth:I

.field private lastSplitInset:I

.field lastTick:J

.field private final layout:Ldev/oos/nativepanels/ShadeLayout;

.field private listening:Z

.field private locale:Ljava/util/Locale;

.field private final location:[I

.field private lockedShade:Z

.field mirrorClears:I

.field private movingContent:Landroid/view/View;

.field private final observer:Landroid/database/ContentObserver;

.field private open:Z

.field private orientation:I

.field final panelPaddingTop:I

.field private final panelVerticalPadding:I

.field final preview:Ldev/oos/nativepanels/BrightnessPreview;

.field private refreshInsets:Z

.field private resolver:Landroid/content/ContentResolver;

.field private retryBrightnessAt:J

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field private final selectedRadius:I

.field private final sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

.field private sideLeft:I

.field private sideRight:I

.field slider:Ljava/lang/Object;

.field private final splitChrome:Ldev/oos/nativepanels/SplitShadeChrome;

.field private final statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

.field private styledNightMode:I

.field private top:I

.field private final unselectedRadius:I

.field private final vertical:I


# direct methods
.method public static synthetic $r8$lambda$ADHTi9yX9CUvE7D_mVBhgovLHtg(Landroid/widget/ImageButton;)Z
    .locals 0

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p0

    return p0
.end method

.method public static synthetic $r8$lambda$CrHl74y8uU-IoaAf8Z1yz1W4gcY(Ldev/oos/nativepanels/ShadeDecor;Landroid/view/View;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->toggleMode(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$EDCTKpouU537mWUAkb0mfI5PHRc(Ldev/oos/nativepanels/ShadeDecor;Landroid/widget/ImageButton;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->paintButton(Landroid/widget/ImageButton;)V

    return-void
.end method

.method public static synthetic $r8$lambda$jufWokjiSaSEZ4uBbktreVD3-bw(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/reflect/Method;Ljava/lang/Object;Landroid/view/View;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/ShadeDecor;->lambda$bindClockAction$0(Ljava/lang/reflect/Method;Ljava/lang/Object;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$z31HAI5LyhhtuwuxCPcj79hr1dI(Ldev/oos/nativepanels/ShadeDecor;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->lambda$onViewAttachedToWindow$1()V

    return-void
.end method

.method static bridge synthetic -$$Nest$fgetautomatic(Ldev/oos/nativepanels/ShadeDecor;)Z
    .locals 0

    iget-boolean p0, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetcontext(Ldev/oos/nativepanels/ShadeDecor;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetlayout(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/ShadeLayout;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetlockedShade(Ldev/oos/nativepanels/ShadeDecor;)Z
    .locals 0

    iget-boolean p0, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetopen(Ldev/oos/nativepanels/ShadeDecor;)Z
    .locals 0

    iget-boolean p0, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetruntime(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/PanelRuntime;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetstatusIcons(Ldev/oos/nativepanels/ShadeDecor;)Ldev/oos/nativepanels/CombinedStatusIcons;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$mbindBrightness(Ldev/oos/nativepanels/ShadeDecor;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->bindBrightness()V

    return-void
.end method

.method static bridge synthetic -$$Nest$mcheckOrientation(Ldev/oos/nativepanels/ShadeDecor;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->checkOrientation()V

    return-void
.end method

.method static bridge synthetic -$$Nest$mreadMode(Ldev/oos/nativepanels/ShadeDecor;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->readMode()V

    return-void
.end method

.method static bridge synthetic -$$Nest$mupdateBattery(Ldev/oos/nativepanels/ShadeDecor;Landroid/content/Intent;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->updateBattery(Landroid/content/Intent;)V

    return-void
.end method

.method constructor <init>(Landroid/widget/FrameLayout;Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 11

    .line 122
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    new-instance v0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-direct {v0}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    const/4 v0, -0x1

    .line 40
    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lastReserve:I

    const/4 v1, 0x1

    .line 43
    iput-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->refreshInsets:Z

    .line 44
    new-instance v2, Ldev/oos/nativepanels/SplitShadeChrome;

    invoke-direct {v2}, Ldev/oos/nativepanels/SplitShadeChrome;-><init>()V

    iput-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->splitChrome:Ldev/oos/nativepanels/SplitShadeChrome;

    .line 45
    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lastPortraitInset:I

    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lastSplitInset:I

    const/4 v2, 0x2

    .line 72
    new-array v3, v2, [I

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->hostOrigin:[I

    .line 76
    new-instance v3, Ljava/util/WeakHashMap;

    invoke-direct {v3}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticTiles:Ljava/util/WeakHashMap;

    .line 78
    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessBand:I

    .line 89
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->clockBounds:Landroid/graphics/Rect;

    .line 92
    new-instance v3, Ljava/util/WeakHashMap;

    invoke-direct {v3}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    const v3, 0x40247ae1    # 2.57f

    .line 97
    iput v3, p0, Ldev/oos/nativepanels/ShadeDecor;->clockScale:F

    .line 101
    new-array v3, v2, [I

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    .line 106
    new-instance v3, Ldev/oos/nativepanels/ShadeDecor$1;

    new-instance v4, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v5

    invoke-direct {v4, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-direct {v3, p0, v4}, Ldev/oos/nativepanels/ShadeDecor$1;-><init>(Ldev/oos/nativepanels/ShadeDecor;Landroid/os/Handler;)V

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->observer:Landroid/database/ContentObserver;

    .line 109
    new-instance v3, Ldev/oos/nativepanels/ShadeDecor$2;

    invoke-direct {v3, p0}, Ldev/oos/nativepanels/ShadeDecor$2;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->changes:Landroid/content/BroadcastReceiver;

    .line 421
    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->styledNightMode:I

    .line 123
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    .line 124
    new-instance v3, Ldev/oos/nativepanels/BrightnessPreview;

    invoke-direct {v3, p0, p2, p3}, Ldev/oos/nativepanels/BrightnessPreview;-><init>(Ldev/oos/nativepanels/ShadeDecor;Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    .line 125
    iput-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 126
    iput-object p3, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    .line 127
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    .line 128
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p2

    iget p2, p2, Landroid/content/res/Configuration;->orientation:I

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor;->orientation:I

    .line 129
    const-string p2, "qs_panel_padding_top"

    const-string v3, "dimen"

    invoke-direct {p0, p2, v3}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor;->panelPaddingTop:I

    .line 130
    const-string p2, "overlay_qs_layout_vertical_padding"

    invoke-direct {p0, p2, v3}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor;->panelVerticalPadding:I

    .line 131
    const-string p2, "common_tile_default_active_icon_corner_radius"

    const/16 v4, 0x10

    invoke-direct {p0, p2, v4}, Ldev/oos/nativepanels/ShadeDecor;->buttonRadius(Ljava/lang/String;I)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor;->selectedRadius:I

    .line 132
    const-string p2, "common_tile_default_inactive_icon_corner_radius"

    const/16 v5, 0x18

    invoke-direct {p0, p2, v5}, Ldev/oos/nativepanels/ShadeDecor;->buttonRadius(Ljava/lang/String;I)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor;->unselectedRadius:I

    .line 133
    const-string p2, "qs_tile_margin_horizontal"

    invoke-direct {p0, p2, v3}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor;->horizontal:I

    .line 134
    const-string p2, "qs_tile_margin_vertical"

    invoke-direct {p0, p2, v3}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor;->vertical:I

    .line 135
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const-string v5, "bool"

    const-string v6, "android"

    const-string v7, "config_automatic_brightness_available"

    invoke-virtual {p2, v7, v5, v6}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    .line 136
    const-class v5, Landroid/hardware/SensorManager;

    invoke-virtual {p1, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/hardware/SensorManager;

    .line 137
    const-string v6, "status_bar_qs_brightness_icon_auto"

    const-string v7, "drawable"

    invoke-direct {p0, v6, v7}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result v6

    const/4 v7, 0x0

    if-eqz v6, :cond_2

    if-eqz p2, :cond_0

    .line 138
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6, p2}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p2

    if-nez p2, :cond_1

    :cond_0
    if-eqz v5, :cond_2

    const/4 p2, 0x5

    .line 139
    invoke-virtual {v5, p2}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object p2

    if-eqz p2, :cond_2

    :cond_1
    move p2, v1

    goto :goto_0

    :cond_2
    move p2, v7

    :goto_0
    iput-boolean p2, p0, Ldev/oos/nativepanels/ShadeDecor;->hasAutomaticBrightness:Z

    .line 140
    new-instance p2, Ldev/oos/nativepanels/ShadeDecor$3;

    invoke-direct {p2, p0, p1}, Ldev/oos/nativepanels/ShadeDecor$3;-><init>(Ldev/oos/nativepanels/ShadeDecor;Landroid/content/Context;)V

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    .line 147
    invoke-virtual {p2, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 148
    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->headerClock(Landroid/content/Context;)Landroid/widget/TextClock;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    .line 149
    invoke-static {p1}, Ldev/oos/nativepanels/ShadeDecor;->headerClock(Landroid/content/Context;)Landroid/widget/TextClock;

    move-result-object v5

    iput-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    const v6, 0x800013

    .line 150
    invoke-virtual {v5, v6}, Landroid/widget/TextClock;->setGravity(I)V

    .line 151
    invoke-virtual {v5, v1}, Landroid/widget/TextClock;->setSingleLine(Z)V

    .line 152
    invoke-virtual {v5, v7}, Landroid/widget/TextClock;->setIncludeFontPadding(Z)V

    const/4 v6, 0x4

    .line 153
    invoke-virtual {v5, v6}, Landroid/widget/TextClock;->setVisibility(I)V

    .line 154
    const-string v8, "qqs_expand_clock_scale"

    invoke-direct {p0, v8, v3}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    const/high16 v8, 0x3f800000    # 1.0f

    if-eqz v3, :cond_3

    .line 156
    new-instance v9, Landroid/util/TypedValue;

    invoke-direct {v9}, Landroid/util/TypedValue;-><init>()V

    .line 157
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    invoke-virtual {v10, v3, v9, v1}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 158
    iget v3, v9, Landroid/util/TypedValue;->type:I

    if-ne v3, v6, :cond_3

    invoke-virtual {v9}, Landroid/util/TypedValue;->getFloat()F

    move-result v3

    cmpl-float v3, v3, v8

    if-ltz v3, :cond_3

    invoke-virtual {v9}, Landroid/util/TypedValue;->getFloat()F

    move-result v3

    iput v3, p0, Ldev/oos/nativepanels/ShadeDecor;->clockScale:F

    .line 160
    :cond_3
    iget v3, p0, Ldev/oos/nativepanels/ShadeDecor;->clockScale:F

    const/high16 v9, 0x41600000    # 14.0f

    mul-float/2addr v3, v9

    invoke-virtual {v5, v3}, Landroid/widget/TextClock;->setTextSize(F)V

    .line 161
    new-instance v3, Landroid/widget/TextClock;

    invoke-direct {v3, p1}, Landroid/widget/TextClock;-><init>(Landroid/content/Context;)V

    iput-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    .line 162
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->battery:Landroid/widget/TextView;

    const/4 p1, 0x3

    .line 163
    new-array v10, p1, [Landroid/widget/TextView;

    aput-object p2, v10, v7

    aput-object v3, v10, v1

    aput-object v5, v10, v2

    move p2, v7

    :goto_1
    if-ge p2, p1, :cond_4

    aget-object v2, v10, p2

    .line 164
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 165
    invoke-virtual {v2, v9}, Landroid/widget/TextView;->setTextSize(F)V

    .line 166
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setImportantForAccessibility(I)V

    .line 167
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 168
    invoke-virtual {v2, v7}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_1

    .line 170
    :cond_4
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    sget-object p2, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {p1, p2}, Landroid/widget/TextClock;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 171
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 172
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p1, v7, v2, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/high16 p2, 0x41200000    # 10.0f

    .line 173
    invoke-direct {p0, p2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout$LayoutParams;->setMarginStart(I)V

    const/high16 p2, 0x41000000    # 8.0f

    .line 174
    invoke-direct {p0, p2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout$LayoutParams;->setMarginEnd(I)V

    .line 175
    iget-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    invoke-virtual {p2, v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 176
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->battery:Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    if-nez p3, :cond_5

    const/4 p1, 0x0

    goto :goto_2

    .line 177
    :cond_5
    new-instance p1, Ldev/oos/nativepanels/CombinedStatusIcons;

    iget-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->battery:Landroid/widget/TextView;

    invoke-direct {p1, p3, p2, v0}, Ldev/oos/nativepanels/CombinedStatusIcons;-><init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;)V

    :goto_2
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    .line 178
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {p0, v6}, Landroid/widget/LinearLayout;->setVisibility(I)V

    return-void
.end method

.method private bindBrightness()V
    .locals 8

    .line 639
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x7d0

    add-long/2addr v0, v2

    iput-wide v0, p0, Ldev/oos/nativepanels/ShadeDecor;->retryBrightnessAt:J

    .line 640
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->unbindBrightness()V

    .line 641
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->hasAutomaticBrightness:Z

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 645
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "provideUserTrackerProvider"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    .line 646
    const-string v3, "getUserContext"

    invoke-static {v2, v3}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_1

    .line 648
    :catch_0
    :try_start_1
    const-class v2, Landroid/app/ActivityManager;

    const-string v3, "getCurrentUser"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-static {v2, v3, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v3, v1, [Ljava/lang/Object;

    const/4 v4, 0x0

    invoke-virtual {v2, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 649
    const-class v3, Landroid/os/UserHandle;

    const-string v5, "of"

    new-array v6, v0, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v6, v1

    invoke-static {v3, v5, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v3, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/UserHandle;

    .line 650
    const-class v3, Landroid/content/Context;

    const-string v4, "createContextAsUser"

    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Class;

    const-class v6, Landroid/os/UserHandle;

    aput-object v6, v5, v1

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v0

    invoke-static {v3, v4, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    .line 651
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v2, v5}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v3, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    .line 653
    :goto_0
    const-class v3, Landroid/os/UserManager;

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/os/UserManager;

    if-eqz v3, :cond_1

    .line 654
    const-string v4, "no_config_brightness"

    invoke-virtual {v3, v4}, Landroid/os/UserManager;->hasUserRestriction(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_2

    .line 655
    :cond_1
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    .line 656
    const-string v3, "screen_brightness_mode"

    invoke-static {v3}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->observer:Landroid/database/ContentObserver;

    invoke-virtual {v2, v3, v1, v4}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 657
    iput-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    .line 658
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->readMode()V

    .line 659
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->enableBrightness(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    .line 660
    :goto_1
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_2
    :goto_2
    return-void
.end method

.method private bindClockAction()V
    .locals 4

    .line 460
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->clockGraph:Ljava/lang/Object;

    if-eqz v0, :cond_0

    .line 464
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "clockInteractorProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 465
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "launchClockActivity"

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Class;

    invoke-static {v1, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 466
    new-instance v2, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda0;

    invoke-direct {v2, p0, v1, v0}, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/reflect/Method;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 471
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_0
    const/4 v2, 0x0

    .line 473
    :goto_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    invoke-virtual {v0, v2}, Landroid/widget/TextClock;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 474
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {p0, v2}, Landroid/widget/TextClock;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private buttonRadius(Ljava/lang/String;I)I
    .locals 1

    .line 221
    const-string v0, "dimen"

    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    const/high16 v0, 0x41c00000    # 24.0f

    .line 222
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v0

    if-nez p1, :cond_0

    int-to-float p1, p2

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result p0

    goto :goto_0

    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p0

    :goto_0
    invoke-static {v0, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    return p0
.end method

.method private checkOrientation()V
    .locals 2

    .line 53
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 54
    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->orientation:I

    if-ne v1, v0, :cond_0

    return-void

    .line 55
    :cond_0
    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->orientation:I

    const/4 v0, 0x1

    .line 56
    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->refreshInsets:Z

    .line 57
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->resetPlacement(Z)V

    .line 58
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->updateHostHeight()V

    .line 59
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->requestApplyInsets()V

    return-void
.end method

.method private static clockTarget(Landroid/widget/TextClock;Z)V
    .locals 1

    if-eqz p1, :cond_0

    .line 478
    invoke-virtual {p0}, Landroid/widget/TextClock;->hasOnClickListeners()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 479
    :goto_0
    invoke-virtual {p0}, Landroid/widget/TextClock;->isClickable()Z

    move-result v0

    if-eq v0, p1, :cond_1

    invoke-virtual {p0, p1}, Landroid/widget/TextClock;->setClickable(Z)V

    .line 480
    :cond_1
    invoke-virtual {p0}, Landroid/widget/TextClock;->isFocusable()Z

    move-result v0

    if-eq v0, p1, :cond_2

    invoke-virtual {p0, p1}, Landroid/widget/TextClock;->setFocusable(Z)V

    :cond_2
    return-void
.end method

.method private dp(F)I
    .locals 0

    .line 218
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private enableBrightness(Z)V
    .locals 2

    .line 623
    iput-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessWritable:Z

    .line 624
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    .line 625
    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    if-eqz p1, :cond_0

    const/high16 v1, 0x3f800000    # 1.0f

    goto :goto_1

    :cond_0
    const/high16 v1, 0x3f000000    # 0.5f

    .line 626
    :goto_1
    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setAlpha(F)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method static expandedSpacer(III)I
    .locals 0

    .line 242
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result p1

    sub-int/2addr p0, p1

    const/4 p1, 0x0

    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method private static headerClock(Landroid/content/Context;)Landroid/widget/TextClock;
    .locals 1

    .line 452
    new-instance v0, Ldev/oos/nativepanels/ShadeDecor$5;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/ShadeDecor$5;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method private id(Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .line 216
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p1, p2, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method private synthetic lambda$bindClockAction$0(Ljava/lang/reflect/Method;Ljava/lang/Object;Landroid/view/View;)V
    .locals 1

    .line 467
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->disposed:Z

    if-nez v0, :cond_1

    invoke-virtual {p3}, Landroid/view/View;->isShown()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p3}, Landroid/view/View;->isClickable()Z

    move-result p3

    if-eqz p3, :cond_1

    iget-object p3, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {p3}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    .line 468
    :try_start_0
    new-array p3, p3, [Ljava/lang/Object;

    invoke-static {p1, p2, p3}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 469
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private synthetic lambda$onViewAttachedToWindow$1()V
    .locals 2

    .line 554
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->disposed:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 555
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/NotificationStackScrim;->attachLayer(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 556
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method private listen(Z)V
    .locals 4

    .line 597
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->listening:Z

    if-ne v0, p1, :cond_0

    return-void

    .line 598
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-nez v1, :cond_1

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/CombinedMedia;->start(Landroid/content/Context;)V

    :cond_1
    if-eqz p1, :cond_4

    .line 600
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->style()V

    .line 601
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    const/4 v0, 0x1

    if-eqz p1, :cond_2

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->active(Z)V

    .line 602
    :cond_2
    new-instance p1, Landroid/content/IntentFilter;

    const-string v1, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {p1, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 603
    const-string v2, "android.intent.action.USER_SWITCHED"

    invoke-virtual {p1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 604
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->changes:Landroid/content/BroadcastReceiver;

    invoke-virtual {v2, v3, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    move-result-object p1

    .line 605
    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->listening:Z

    if-eqz p1, :cond_3

    .line 606
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->updateBattery(Landroid/content/Intent;)V

    .line 607
    :cond_3
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->bindBrightness()V

    return-void

    :cond_4
    const/4 p1, 0x0

    .line 609
    iput-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->listening:Z

    .line 610
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    if-eqz v0, :cond_5

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/CombinedStatusIcons;->active(Z)V

    .line 611
    :cond_5
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->changes:Landroid/content/BroadcastReceiver;

    invoke-virtual {p1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 612
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->unbindBrightness()V

    return-void
.end method

.method private paintButton(Landroid/widget/ImageButton;)V
    .locals 5

    .line 690
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 691
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    if-eqz v1, :cond_0

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->selectedRadius:I

    goto :goto_0

    :cond_0
    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->unselectedRadius:I

    :goto_0
    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 692
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    if-nez v1, :cond_1

    .line 693
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->fallbackColors:Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    .line 694
    :cond_1
    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeBackground()I

    move-result v2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveBackground()I

    move-result v2

    :goto_1
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 695
    new-instance v2, Landroid/graphics/drawable/RippleDrawable;

    const v3, 0x30888888

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v0, v4}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p1, v2}, Landroid/widget/ImageButton;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 696
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    invoke-virtual {p1, v0}, Landroid/widget/ImageButton;->setSelected(Z)V

    .line 697
    iget-boolean p0, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    if-eqz p0, :cond_3

    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeIcon()I

    move-result p0

    goto :goto_2

    :cond_3
    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveIcon()I

    move-result p0

    :goto_2
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    invoke-virtual {p1, p0}, Landroid/widget/ImageButton;->setImageTintList(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method private readMode()V
    .locals 3

    .line 664
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    if-nez v0, :cond_0

    return-void

    .line 665
    :cond_0
    const-string v1, "screen_brightness_mode"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    move v2, v1

    :cond_1
    iput-boolean v2, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    .line 667
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    invoke-interface {v0, v1}, Ljava/util/Set;->forEach(Ljava/util/function/Consumer;)V

    return-void
.end method

.method static remainingTranslation(FF)F
    .locals 2

    const/4 v0, 0x0

    cmpg-float v1, p0, v0

    if-gez v1, :cond_0

    .line 293
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    sub-float/2addr p0, p1

    invoke-static {v0, p0}, Ljava/lang/Math;->min(FF)F

    move-result p0

    return p0

    :cond_0
    cmpl-float v1, p0, v0

    if-lez v1, :cond_1

    .line 294
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    sub-float/2addr p0, p1

    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    move-result p0

    return p0

    :cond_1
    return v0
.end method

.method private resetContentMotion()V
    .locals 4

    .line 299
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->movingContent:Landroid/view/View;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->addedMotion:F

    cmpl-float v2, v2, v1

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    move-result v0

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->appliedMotion:F

    cmpl-float v0, v0, v2

    if-nez v0, :cond_0

    .line 300
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->movingContent:Landroid/view/View;

    iget v3, p0, Ldev/oos/nativepanels/ShadeDecor;->addedMotion:F

    sub-float/2addr v2, v3

    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    :cond_0
    const/4 v0, 0x0

    .line 301
    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->movingContent:Landroid/view/View;

    .line 302
    iput v1, p0, Ldev/oos/nativepanels/ShadeDecor;->appliedMotion:F

    iput v1, p0, Ldev/oos/nativepanels/ShadeDecor;->addedMotion:F

    return-void
.end method

.method private resetPlacement(Z)V
    .locals 2

    .line 63
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->resetContentMotion()V

    const/4 v0, 0x0

    .line 64
    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerTranslation:F

    .line 65
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    .line 66
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->restoreSharedHeader()V

    .line 67
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->splitChrome:Ldev/oos/nativepanels/SplitShadeChrome;

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome;->restore()V

    .line 68
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->resetGeometry(Ldev/oos/nativepanels/ShadeDecor;Z)V

    :cond_1
    return-void
.end method

.method private restoreSharedHeader()V
    .locals 5

    .line 246
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 247
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1, v2}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->restore(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 248
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->sideLeft:I

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v3

    add-int/2addr v1, v3

    const/4 v3, 0x0

    iget v4, p0, Ldev/oos/nativepanels/ShadeDecor;->sideRight:I

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v2

    add-int/2addr v4, v2

    const/high16 v2, 0x41000000    # 8.0f

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v2

    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 249
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v2

    const/16 v3, 0x30

    const/4 v4, -0x1

    invoke-direct {v1, v4, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v0, 0x1

    .line 250
    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->refreshInsets:Z

    .line 251
    iput v4, p0, Ldev/oos/nativepanels/ShadeDecor;->lastReserve:I

    .line 252
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->updateHostHeight()V

    .line 253
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v1

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedHeight()I

    move-result p0

    invoke-virtual {v0, v1, p0}, Ldev/oos/nativepanels/ShadeLayout;->measuredHeader(II)V

    return-void
.end method

.method private style()V
    .locals 5

    .line 424
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->locale:Ljava/util/Locale;

    .line 425
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    const-string v3, "hm"

    invoke-static {v0, v3}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/TextClock;->setFormat12Hour(Ljava/lang/CharSequence;)V

    .line 426
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->locale:Ljava/util/Locale;

    const-string v3, "Hm"

    invoke-static {v2, v3}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextClock;->setFormat24Hour(Ljava/lang/CharSequence;)V

    .line 427
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    invoke-virtual {v2}, Landroid/widget/TextClock;->getFormat12Hour()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextClock;->setFormat12Hour(Ljava/lang/CharSequence;)V

    .line 428
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    invoke-virtual {v2}, Landroid/widget/TextClock;->getFormat24Hour()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextClock;->setFormat24Hour(Ljava/lang/CharSequence;)V

    .line 429
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->locale:Ljava/util/Locale;

    const-string v2, "MMMEd"

    invoke-static {v0, v2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 430
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    invoke-virtual {v2, v0}, Landroid/widget/TextClock;->setFormat12Hour(Ljava/lang/CharSequence;)V

    .line 431
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    invoke-virtual {v2, v0}, Landroid/widget/TextClock;->setFormat24Hour(Ljava/lang/CharSequence;)V

    .line 432
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->styledNightMode:I

    const/16 v2, 0x20

    const/4 v3, 0x1

    if-ne v0, v2, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v1

    .line 434
    :goto_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    if-eqz v0, :cond_1

    const v4, 0x1060020

    goto :goto_1

    :cond_1
    const v4, 0x1060028

    :goto_1
    invoke-virtual {v2, v4}, Landroid/content/Context;->getColor(I)I

    move-result v2

    iput v2, p0, Ldev/oos/nativepanels/ShadeDecor;->foreground:I

    .line 435
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->systemButtonColors(Z)Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->fallbackColors:Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    const/4 v0, 0x3

    .line 436
    new-array v2, v0, [Landroid/widget/TextView;

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    aput-object v4, v2, v1

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    aput-object v4, v2, v3

    const/4 v3, 0x2

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->battery:Landroid/widget/TextView;

    aput-object v4, v2, v3

    :goto_2
    if-ge v1, v0, :cond_2

    aget-object v3, v2, v1

    iget v4, p0, Ldev/oos/nativepanels/ShadeDecor;->foreground:I

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextColor(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 437
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->foreground:I

    invoke-virtual {v0, v1}, Landroid/widget/TextClock;->setTextColor(I)V

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->battery:Landroid/widget/TextView;

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->locale:Ljava/util/Locale;

    invoke-static {v0, v1, v2, v3, v4}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->styleShadeHeaderViews(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextClock;Landroid/widget/TextView;Ljava/util/Locale;)V

    .line 438
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    invoke-interface {v0, v1}, Ljava/util/Set;->forEach(Ljava/util/function/Consumer;)V

    .line 439
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    if-eqz v0, :cond_3

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor;->foreground:I

    invoke-virtual {v0, p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->tint(I)V

    :cond_3
    return-void
.end method

.method private syncContentMotion()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 306
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 307
    :goto_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->movingContent:Landroid/view/View;

    if-eq v0, v2, :cond_1

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->resetContentMotion()V

    :cond_1
    if-eqz v0, :cond_c

    .line 308
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-eq v0, v2, :cond_c

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->isTracking(Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto/16 :goto_3

    .line 313
    :cond_2
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->contentTranslation()F

    move-result v2

    .line 314
    invoke-static {v2}, Ljava/lang/Float;->isFinite(F)Z

    move-result v3

    if-nez v3, :cond_3

    .line 315
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->resetContentMotion()V

    .line 316
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->syncHeaderTranslation()V

    return-void

    :cond_3
    const/4 v3, 0x0

    cmpl-float v4, v2, v3

    if-nez v4, :cond_4

    .line 320
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->resetContentMotion()V

    .line 321
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getTranslationY()F

    move-result v0

    cmpl-float v0, v0, v3

    if-eqz v0, :cond_b

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {p0, v3}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    return-void

    .line 324
    :cond_4
    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->movingContent:Landroid/view/View;

    .line 325
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    move-result v4

    .line 326
    iget v5, p0, Ldev/oos/nativepanels/ShadeDecor;->appliedMotion:F

    cmpl-float v5, v4, v5

    if-eqz v5, :cond_5

    iput v3, p0, Ldev/oos/nativepanels/ShadeDecor;->addedMotion:F

    .line 329
    :cond_5
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    const/4 v6, 0x1

    if-eqz v5, :cond_6

    invoke-virtual {v5}, Landroid/widget/FrameLayout;->isLaidOut()Z

    move-result v5

    if-eqz v5, :cond_6

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    .line 330
    invoke-virtual {v5}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    instance-of v5, v5, Landroid/view/View;

    if-eqz v5, :cond_6

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v5}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-eq v5, v7, :cond_6

    move v1, v6

    :cond_6
    if-eqz v1, :cond_7

    .line 331
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v5}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    goto :goto_1

    :cond_7
    move-object v5, v0

    .line 332
    :goto_1
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->hostOrigin:[I

    invoke-virtual {v5, v7}, Landroid/view/View;->getLocationInWindow([I)V

    .line 333
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    invoke-virtual {v5, v7}, Landroid/widget/FrameLayout;->getLocationInWindow([I)V

    .line 334
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->hostOrigin:[I

    aget v5, v5, v6

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    aget v6, v7, v6

    sub-int/2addr v5, v6

    int-to-float v5, v5

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v6}, Landroid/widget/FrameLayout;->getTranslationY()F

    move-result v6

    add-float/2addr v5, v6

    iget v6, p0, Ldev/oos/nativepanels/ShadeDecor;->addedMotion:F

    sub-float/2addr v5, v6

    .line 335
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v6}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v6

    instance-of v7, v6, Landroid/view/View;

    if-eqz v7, :cond_8

    check-cast v6, Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getTranslationY()F

    move-result v6

    add-float/2addr v5, v6

    .line 336
    :cond_8
    invoke-static {v2, v5}, Ldev/oos/nativepanels/ShadeDecor;->remainingTranslation(FF)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    int-to-float v5, v5

    .line 337
    iget v6, p0, Ldev/oos/nativepanels/ShadeDecor;->addedMotion:F

    sub-float v6, v4, v6

    add-float/2addr v6, v5

    iput v6, p0, Ldev/oos/nativepanels/ShadeDecor;->appliedMotion:F

    .line 338
    iput v5, p0, Ldev/oos/nativepanels/ShadeDecor;->addedMotion:F

    cmpl-float v4, v4, v6

    if-eqz v4, :cond_9

    .line 339
    invoke-virtual {v0, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 340
    :cond_9
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_b

    if-eqz v1, :cond_a

    goto :goto_2

    .line 341
    :cond_a
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getTranslationY()F

    move-result v0

    invoke-static {v2, v0}, Ldev/oos/nativepanels/ShadeDecor;->remainingTranslation(FF)F

    move-result v3

    .line 342
    :goto_2
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getTranslationY()F

    move-result v0

    cmpl-float v0, v0, v3

    if-eqz v0, :cond_b

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {p0, v3}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    :cond_b
    return-void

    .line 309
    :cond_c
    :goto_3
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->resetContentMotion()V

    .line 310
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->syncHeaderTranslation()V

    return-void
.end method

.method private syncHeaderTranslation()V
    .locals 3

    .line 347
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-nez v0, :cond_0

    return-void

    .line 349
    :cond_0
    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isLaidOut()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/View;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/view/View;

    .line 350
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->hostOrigin:[I

    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 351
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->getLocationInWindow([I)V

    .line 352
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->hostOrigin:[I

    const/4 v1, 0x1

    aget v0, v0, v1

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    aget v1, v2, v1

    sub-int/2addr v0, v1

    int-to-float v0, v0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getTranslationY()F

    move-result v1

    add-float/2addr v0, v1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 354
    :goto_0
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerTranslation:F

    invoke-static {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->remainingTranslation(FF)F

    move-result p0

    invoke-virtual {v1, p0}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    return-void
.end method

.method private systemButtonColors(Z)Ldev/oos/nativepanels/ShadeDecor$ButtonColors;
    .locals 5

    .line 671
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_4

    .line 672
    new-instance v0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    if-eqz p1, :cond_0

    const v2, 0x106008b

    goto :goto_0

    :cond_0
    const v2, 0x1060060

    .line 673
    :goto_0
    invoke-virtual {v1, v2}, Landroid/content/Context;->getColor(I)I

    move-result v1

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    if-eqz p1, :cond_1

    const v3, 0x106008c

    goto :goto_1

    :cond_1
    const v3, 0x1060061

    .line 674
    :goto_1
    invoke-virtual {v2, v3}, Landroid/content/Context;->getColor(I)I

    move-result v2

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    if-eqz p1, :cond_2

    const v4, 0x106009c

    goto :goto_2

    :cond_2
    const v4, 0x1060071

    .line 675
    :goto_2
    invoke-virtual {v3, v4}, Landroid/content/Context;->getColor(I)I

    move-result v3

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    if-eqz p1, :cond_3

    const p1, 0x1060098

    goto :goto_3

    :cond_3
    const p1, 0x106006d

    .line 676
    :goto_3
    invoke-virtual {p0, p1}, Landroid/content/Context;->getColor(I)I

    move-result p0

    invoke-direct {v0, v1, v2, v3, p0}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;-><init>(IIII)V

    return-object v0

    .line 678
    :cond_4
    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 679
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x1010435

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 680
    new-instance v1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    iget v0, v0, Landroid/util/TypedValue;->data:I

    if-eqz p1, :cond_5

    const/high16 v2, -0x1000000

    goto :goto_4

    :cond_5
    const/4 v2, -0x1

    :goto_4
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    if-eqz p1, :cond_6

    const p1, 0x106000e

    goto :goto_5

    :cond_6
    const p1, 0x106000f

    .line 681
    :goto_5
    invoke-virtual {v3, p1}, Landroid/content/Context;->getColor(I)I

    move-result p1

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor;->foreground:I

    invoke-direct {v1, v0, v2, p1, p0}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;-><init>(IIII)V

    return-object v1
.end method

.method private toggleMode(Landroid/view/View;)V
    .locals 8

    .line 701
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-nez v0, :cond_4

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_3

    .line 702
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->bindBrightness()V

    .line 703
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    if-nez v0, :cond_1

    goto :goto_3

    :cond_1
    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 708
    :try_start_0
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "autoBrightnessControllerProvider"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 709
    :try_start_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-string v5, "setAutoBrightnessOn"

    new-array v6, v2, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v7, v6, v1

    invoke-static {v4, v5, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-object v3, v0

    :catch_1
    :goto_0
    if-eqz v0, :cond_2

    .line 713
    :try_start_2
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    xor-int/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 714
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    const-string v1, "screen_brightness_mode"

    iget-boolean v3, p0, Ldev/oos/nativepanels/ShadeDecor;->automatic:Z

    xor-int/2addr v2, v3

    invoke-static {v0, v1, v2}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    :goto_1
    const/4 v0, 0x4

    .line 716
    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    .line 718
    :goto_2
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_4
    :goto_3
    return-void
.end method

.method private unbindBrightness()V
    .locals 2

    const/4 v0, 0x0

    .line 631
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->enableBrightness(Z)V

    .line 632
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    if-eqz v0, :cond_0

    .line 633
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->observer:Landroid/database/ContentObserver;

    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    const/4 v0, 0x0

    .line 634
    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    :cond_0
    return-void
.end method

.method private updateBattery(Landroid/content/Intent;)V
    .locals 6

    .line 617
    const-string v0, "level"

    const/4 v1, -0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    .line 618
    const-string v1, "scale"

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    .line 619
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->battery:Landroid/widget/TextView;

    if-ltz v0, :cond_1

    if-gtz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->locale:Ljava/util/Locale;

    invoke-static {p0}, Ljava/text/NumberFormat;->getPercentInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object p0

    int-to-double v2, v0

    int-to-double v4, p1

    div-double/2addr v2, v4

    invoke-virtual {p0, v2, v3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    :cond_1
    :goto_0
    const-string p0, ""

    :goto_1
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private updateHostHeight()V
    .locals 3

    .line 280
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-nez v0, :cond_0

    goto :goto_0

    .line 281
    :cond_0
    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    .line 282
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->visibleHeaderHeight()I

    move-result v1

    if-eqz v0, :cond_1

    .line 283
    iget v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-eq v2, v1, :cond_1

    .line 284
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 285
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private visibleHeaderHeight()I
    .locals 3

    .line 275
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    iget p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->reserve:I

    return p0

    .line 276
    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedHeight()I

    move-result v1

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v2

    sub-int/2addr v1, v2

    int-to-float v1, v1

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor;->fraction:F

    mul-float/2addr v1, p0

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method


# virtual methods
.method bindHeader(Ljava/lang/Object;)V
    .locals 2

    .line 443
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerBound:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    if-nez v0, :cond_0

    goto :goto_0

    .line 445
    :cond_0
    :try_start_0
    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->foreground:I

    invoke-virtual {v0, p1, v1}, Ldev/oos/nativepanels/CombinedStatusIcons;->bind(Ljava/lang/Object;I)V

    const/4 p1, 0x1

    .line 446
    iput-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerBound:Z

    .line 447
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->listening:Z

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->active(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 448
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method createBrightnessButton(Landroid/content/Context;)Landroid/widget/ImageButton;
    .locals 6

    .line 182
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->fallbackColors:Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    if-nez v0, :cond_0

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->style()V

    .line 183
    :cond_0
    new-instance v0, Landroid/widget/ImageButton;

    invoke-direct {v0, p1}, Landroid/widget/ImageButton;-><init>(Landroid/content/Context;)V

    .line 184
    const-string p1, "status_bar_qs_brightness_icon_auto"

    const-string v1, "drawable"

    invoke-direct {p0, p1, v1}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    .line 185
    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeDecor;->hasAutomaticBrightness:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    .line 186
    const-string v2, "status_bar_brightness_auto_mode_icon_alphabet"

    invoke-direct {p0, v2, v1}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_1

    .line 187
    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setImageResource(I)V

    goto :goto_0

    .line 188
    :cond_1
    new-instance v2, Landroid/graphics/drawable/LayerDrawable;

    const/4 v4, 0x2

    new-array v4, v4, [Landroid/graphics/drawable/Drawable;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    .line 189
    invoke-virtual {v5, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    aput-object p1, v4, v3

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {p1, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    const/4 v1, 0x1

    aput-object p1, v4, v1

    invoke-direct {v2, v4}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 188
    invoke-virtual {v0, v2}, Landroid/widget/ImageButton;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_2
    :goto_0
    const/high16 p1, 0x41400000    # 12.0f

    .line 191
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result p1

    .line 192
    invoke-virtual {v0, p1, p1, p1, p1}, Landroid/widget/ImageButton;->setPadding(IIII)V

    .line 193
    sget-object p1, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 194
    new-instance p1, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda1;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 195
    new-instance p1, Ldev/oos/nativepanels/ShadeDecor$4;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/ShadeDecor$4;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 203
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    :try_start_0
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    sget v1, Ldev/oos/nativepanels/R$string;->automatic_brightness:I

    new-array v2, v3, [Ljava/lang/Object;

    invoke-virtual {p1, v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setContentDescription(Ljava/lang/CharSequence;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 206
    :catch_0
    const-string p1, "state_button_brightness"

    const-string v1, "string"

    invoke-direct {p0, p1, v1}, Ldev/oos/nativepanels/ShadeDecor;->id(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_3

    .line 207
    const-string p1, "Automatic brightness"

    goto :goto_1

    :cond_3
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    :goto_1
    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 209
    :goto_2
    iget-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessWritable:Z

    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 210
    iget-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessWritable:Z

    if-eqz p1, :cond_4

    const/high16 p1, 0x3f800000    # 1.0f

    goto :goto_3

    :cond_4
    const/high16 p1, 0x3f000000    # 0.5f

    :goto_3
    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setAlpha(F)V

    .line 211
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->paintButton(Landroid/widget/ImageButton;)V

    return-object v0
.end method

.method createHeaderHost(Landroid/content/Context;)Landroid/widget/FrameLayout;
    .locals 4

    .line 403
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 404
    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 405
    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    const/4 p1, 0x2

    .line 406
    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setImportantForAccessibility(I)V

    .line 407
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->visibleHeaderHeight()I

    move-result v1

    const/16 v2, 0x30

    const/4 v3, -0x1

    invoke-direct {p1, v3, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 410
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-eqz p1, :cond_0

    .line 411
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 412
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 414
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {p1}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 415
    :cond_1
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 416
    iget-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result p1

    if-nez p1, :cond_2

    iget p1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerTranslation:F

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    .line 417
    iput-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method dispose()V
    .locals 3

    const/4 v0, 0x1

    .line 575
    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->disposed:Z

    .line 576
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->dispose()V

    .line 577
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->restoreSharedHeader()V

    .line 578
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 579
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->onViewDetachedFromWindow(Landroid/view/View;)V

    .line 580
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p0}, Landroid/widget/FrameLayout;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 581
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    .line 582
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 583
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 584
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-ne v0, v2, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v2, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 585
    :cond_2
    iput-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    .line 587
    :cond_3
    iput-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerFactory:Ljava/lang/Object;

    .line 588
    iput-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->buttonFactory:Ljava/lang/Object;

    .line 589
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 590
    iput-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->slider:Ljava/lang/Object;

    .line 591
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticTiles:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    .line 592
    iput-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessHaptics:Ljava/lang/Object;

    .line 593
    iput-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessHapticProvider:Ljava/lang/Object;

    return-void
.end method

.method expandedGridHeaderHeight(Z)I
    .locals 3

    if-eqz p1, :cond_0

    .line 234
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->gridHeaderHeight()I

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedHeight()I

    move-result v0

    .line 237
    :goto_0
    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->panelVerticalPadding:I

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->panelVerticalPadding:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    :goto_1
    if-eqz p1, :cond_2

    const/high16 p1, 0x40000000    # 2.0f

    goto :goto_2

    :cond_2
    const/high16 p1, 0x41000000    # 8.0f

    .line 238
    :goto_2
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result p0

    invoke-static {v0, v1, p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedSpacer(III)I

    move-result p0

    return p0
.end method

.method expandedHeight()I
    .locals 4

    .line 257
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result p0

    return p0

    .line 258
    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v0

    iget v3, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    add-int/2addr v0, v3

    const/high16 v1, 0x42300000    # 44.0f

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v1

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v2}, Landroid/widget/TextClock;->getLineHeight()I

    move-result v2

    const/high16 v3, 0x40c00000    # 6.0f

    invoke-direct {p0, v3}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result p0

    add-int/2addr v2, p0

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method expansion(F)V
    .locals 2

    .line 262
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    .line 263
    :cond_0
    iget p1, p0, Ldev/oos/nativepanels/ShadeDecor;->fraction:F

    cmpl-float p1, p1, v1

    if-nez p1, :cond_1

    return-void

    .line 264
    :cond_1
    iput v1, p0, Ldev/oos/nativepanels/ShadeDecor;->fraction:F

    .line 265
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->updateHostHeight()V

    .line 266
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->invalidate()V

    return-void
.end method

.method feedback(I)V
    .locals 1

    .line 502
    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticRequests:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticRequests:I

    .line 503
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->performHapticFeedback(I)Z

    move-result p1

    if-eqz p1, :cond_0

    iget p1, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticAccepted:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticAccepted:I

    :cond_0
    return-void
.end method

.method gridHeaderHeight()I
    .locals 1

    .line 231
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    iget p0, p0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->reserve:I

    return p0

    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result p0

    return p0
.end method

.method headerHeight()I
    .locals 4

    .line 228
    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    const/high16 v1, 0x42100000    # 36.0f

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    invoke-virtual {v2}, Landroid/widget/TextClock;->getLineHeight()I

    move-result v2

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->battery:Landroid/widget/TextView;

    invoke-virtual {v3}, Landroid/widget/TextView;->getLineHeight()I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    const/high16 v3, 0x41000000    # 8.0f

    invoke-direct {p0, v3}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v3

    add-int/2addr v2, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    add-int/2addr v0, v3

    return v0
.end method

.method headerTranslation(F)V
    .locals 1

    .line 270
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    if-eqz v0, :cond_1

    :cond_0
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    iput p1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerTranslation:F

    .line 271
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-nez p1, :cond_2

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->syncHeaderTranslation()V

    :cond_2
    return-void
.end method

.method hitClock(FF)Z
    .locals 3

    .line 484
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v0}, Landroid/widget/TextClock;->isClickable()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    .line 485
    :goto_0
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroid/widget/TextClock;->isClickable()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroid/widget/TextClock;->isShown()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->clockBounds:Landroid/graphics/Rect;

    invoke-virtual {v0, v1}, Landroid/widget/TextClock;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_1

    .line 486
    :cond_1
    invoke-virtual {v0}, Landroid/widget/TextClock;->getRootView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 487
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->clockBounds:Landroid/graphics/Rect;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    aget v1, v1, v2

    int-to-float v1, v1

    sub-float/2addr p1, v1

    float-to-double v1, p1

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-int p1, v1

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->location:[I

    const/4 v1, 0x1

    aget p0, p0, v1

    int-to-float p0, p0

    sub-float/2addr p2, p0

    float-to-double v1, p2

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-int p0, v1

    invoke-virtual {v0, p1, p0}, Landroid/graphics/Rect;->contains(II)Z

    move-result p0

    return p0

    :cond_2
    :goto_1
    return v2
.end method

.method hitControl(FF)Z
    .locals 6

    const/4 v0, 0x2

    .line 491
    new-array v0, v0, [I

    .line 492
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageButton;

    .line 493
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 494
    invoke-virtual {v1}, Landroid/widget/ImageButton;->isShown()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v1, v3}, Landroid/widget/ImageButton;->getLocalVisibleRect(Landroid/graphics/Rect;)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_0

    .line 495
    :cond_1
    invoke-virtual {v1, v0}, Landroid/widget/ImageButton;->getLocationInWindow([I)V

    .line 496
    aget v1, v0, v2

    int-to-float v1, v1

    sub-float v1, p1, v1

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-int v1, v1

    const/4 v2, 0x1

    aget v4, v0, v2

    int-to-float v4, v4

    sub-float v4, p2, v4

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-int v4, v4

    invoke-virtual {v3, v1, v4}, Landroid/graphics/Rect;->contains(II)Z

    move-result v1

    if-eqz v1, :cond_0

    :cond_2
    return v2
.end method

.method install()V
    .locals 6

    .line 389
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->style()V

    .line 391
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "dimen"

    const-string v2, "android"

    const-string v3, "status_bar_height"

    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    .line 392
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    :goto_0
    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    .line 393
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v3

    const/4 v1, 0x0

    const/high16 v4, 0x41000000    # 8.0f

    invoke-direct {p0, v4}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v4

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v5

    invoke-virtual {v0, v3, v1, v5, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 394
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v3

    const/16 v4, 0x30

    const/4 v5, -0x1

    invoke-direct {v1, v5, v3, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 395
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedHeight()I

    move-result v1

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v3

    sub-int/2addr v1, v3

    iget v3, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    sub-int/2addr v1, v3

    const v3, 0x800033

    const/4 v4, -0x2

    invoke-direct {v0, v4, v1, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 396
    invoke-direct {p0, v2}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout$LayoutParams;->setMarginStart(I)V

    .line 397
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v1, v0}, Landroid/widget/TextClock;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 398
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p0}, Landroid/widget/FrameLayout;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 399
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->onViewAttachedToWindow(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method isTileGap(I)Z
    .locals 1

    if-eqz p1, :cond_1

    .line 225
    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor;->horizontal:I

    if-eq p1, v0, :cond_0

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor;->vertical:I

    if-ne p1, p0, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public onPreDraw()Z
    .locals 10

    .line 722
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->hasWindowFocus()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 723
    :cond_1
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->disposed:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    return v1

    .line 724
    :cond_2
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->checkOrientation()V

    .line 725
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-static {v0}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->driveLockscreenCardsWhenShadeClosed(Landroid/view/View;)V

    return v1

    .line 726
    :cond_3
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->styledNightMode:I

    if-eq v0, v2, :cond_4

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->style()V

    :cond_4
    const/high16 v0, 0x41800000    # 16.0f

    const/4 v2, 0x0

    .line 728
    :try_start_0
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result v3

    .line 729
    iget-boolean v4, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-nez v4, :cond_5

    if-nez v3, :cond_5

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v4}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v4

    if-eqz v4, :cond_5

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v4}, Landroid/widget/FrameLayout;->isShown()Z

    move-result v4

    if-eqz v4, :cond_5

    move v4, v1

    goto :goto_0

    :cond_5
    move v4, v2

    :goto_0
    if-eqz v4, :cond_6

    .line 730
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget-object v8, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v9

    invoke-virtual {v5, v6, v7, v8, v9}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->place(Landroid/view/View;Landroid/view/View;Landroid/widget/FrameLayout;I)V

    goto :goto_1

    .line 731
    :cond_6
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->restoreSharedHeader()V

    .line 732
    :goto_1
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {v5}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v5

    if-eqz v5, :cond_7

    iget v5, p0, Ldev/oos/nativepanels/ShadeDecor;->lastReserve:I

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    iget v6, v6, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->reserve:I

    if-eq v5, v6, :cond_7

    .line 733
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    iget v5, v5, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->reserve:I

    iput v5, p0, Ldev/oos/nativepanels/ShadeDecor;->lastReserve:I

    .line 734
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->updateHostHeight()V

    .line 735
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget v6, p0, Ldev/oos/nativepanels/ShadeDecor;->lastReserve:I

    invoke-virtual {v5, v6, v6}, Ldev/oos/nativepanels/ShadeLayout;->measuredHeader(II)V

    .line 737
    :cond_7
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->splitChrome:Ldev/oos/nativepanels/SplitShadeChrome;

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-boolean v7, p0, Ldev/oos/nativepanels/ShadeDecor;->headerBound:Z

    if-eqz v7, :cond_8

    if-eqz v4, :cond_8

    move v4, v1

    goto :goto_2

    :cond_8
    move v4, v2

    :goto_2
    invoke-virtual {v5, v6, v4}, Ldev/oos/nativepanels/SplitShadeChrome;->showNativeHeader(Landroid/view/View;Z)V

    .line 738
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->splitChrome:Ldev/oos/nativepanels/SplitShadeChrome;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {v5}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v5

    if-eqz v5, :cond_9

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    if-eqz v5, :cond_9

    invoke-virtual {v5}, Ldev/oos/nativepanels/CombinedStatusIcons;->chipVisible()Z

    move-result v5

    if-eqz v5, :cond_9

    move v5, v1

    goto :goto_3

    :cond_9
    move v5, v2

    :goto_3
    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/SplitShadeChrome;->syncPrivacy(Z)V

    .line 739
    iget-boolean v4, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-nez v4, :cond_b

    if-nez v3, :cond_b

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v4}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v4

    if-eqz v4, :cond_a

    goto :goto_4

    .line 740
    :cond_a
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v4, v4, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget v6, v6, Ldev/oos/nativepanels/ShadeLayout;->shadeExpansion:F

    iget v7, p0, Ldev/oos/nativepanels/ShadeDecor;->fraction:F

    invoke-virtual {v4, v5, v6, v7}, Ldev/oos/nativepanels/NotificationStackScrim;->update(Landroid/view/View;FF)V

    goto :goto_5

    .line 739
    :cond_b
    :goto_4
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v4, v4, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-virtual {v4}, Ldev/oos/nativepanels/NotificationStackScrim;->hide()V

    .line 741
    :goto_5
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "notification_cards"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result v4

    .line 742
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v5, v5, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v5, v4}, Ldev/oos/nativepanels/NotificationCards;->setEnabled(Z)V

    .line 743
    iget-boolean v5, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-nez v5, :cond_check_ls_flag

    if-eqz v3, :cond_allow_ls_cards

    :cond_check_ls_flag
    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isLockscreenNotificationCardsEnabled()Z

    move-result v5

    if-eqz v5, :cond_d

    :cond_allow_ls_cards
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v5}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v5

    if-nez v5, :cond_d

    if-eqz v4, :cond_d

    .line 744
    :cond_c
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v4, v4, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/NotificationCards;->update(Landroid/view/View;)V

    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->notifyCardsDrivenByShadeDecor()V

    goto :goto_7

    .line 743
    :cond_d
    :goto_6
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v4, v4, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v4}, Ldev/oos/nativepanels/NotificationCards;->clear()V

    :goto_7
    if-eqz v3, :cond_e

    .line 746
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->resetContentMotion()V

    .line 747
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    const/4 v4, 0x4

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 748
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v3, v4}, Landroid/widget/TextClock;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v1

    :catch_0
    move-exception v3

    .line 751
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v4, v3}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 752
    :cond_e
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v3}, Landroid/widget/FrameLayout;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v3

    .line 753
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {v4}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v4

    if-nez v4, :cond_12

    if-eqz v3, :cond_12

    .line 754
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    move-result v4

    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    move-result v5

    or-int/2addr v4, v5

    invoke-virtual {v3, v4}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object v3

    .line 756
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-static {v4, v2}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result v4

    .line 757
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-static {v5, v1}, Ldev/oos/nativepanels/SplitShadeChrome;->layoutCoordinate(Landroid/view/View;Z)I

    move-result v5

    .line 758
    iget v6, v3, Landroid/graphics/Insets;->top:I

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    sub-int/2addr v6, v4

    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    move-result v4

    .line 759
    iget v6, v3, Landroid/graphics/Insets;->left:I

    sub-int/2addr v6, v5

    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    move-result v6

    .line 760
    iget v3, v3, Landroid/graphics/Insets;->right:I

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v7}, Landroid/widget/FrameLayout;->getRootView()Landroid/view/View;

    move-result-object v7

    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v7

    sub-int/2addr v7, v5

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v5}, Landroid/widget/FrameLayout;->getWidth()I

    move-result v5

    sub-int/2addr v7, v5

    sub-int/2addr v3, v7

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 761
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v5

    if-eqz v5, :cond_f

    iput v4, p0, Ldev/oos/nativepanels/ShadeDecor;->lastSplitInset:I

    goto :goto_8

    :cond_f
    iput v4, p0, Ldev/oos/nativepanels/ShadeDecor;->lastPortraitInset:I

    .line 762
    :goto_8
    iget-boolean v5, p0, Ldev/oos/nativepanels/ShadeDecor;->refreshInsets:Z

    if-nez v5, :cond_10

    iget v5, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    if-ne v4, v5, :cond_10

    iget v5, p0, Ldev/oos/nativepanels/ShadeDecor;->sideLeft:I

    if-ne v6, v5, :cond_10

    iget v5, p0, Ldev/oos/nativepanels/ShadeDecor;->sideRight:I

    if-eq v3, v5, :cond_12

    .line 763
    :cond_10
    iput-boolean v2, p0, Ldev/oos/nativepanels/ShadeDecor;->refreshInsets:Z

    .line 764
    iput v4, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    .line 765
    iput v6, p0, Ldev/oos/nativepanels/ShadeDecor;->sideLeft:I

    .line 766
    iput v3, p0, Ldev/oos/nativepanels/ShadeDecor;->sideRight:I

    .line 767
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v7

    add-int/2addr v7, v6

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v8

    add-int/2addr v8, v3

    const/high16 v4, 0x41000000    # 8.0f

    invoke-direct {p0, v4}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v4

    invoke-virtual {v5, v7, v2, v8, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 768
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v2}, Landroid/widget/LinearLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 769
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v4

    iput v4, v2, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 770
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v4, v2}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 771
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v2}, Landroid/widget/TextClock;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 772
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v0

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v4}, Landroid/widget/FrameLayout;->getLayoutDirection()I

    move-result v4

    if-ne v4, v1, :cond_11

    move v6, v3

    :cond_11
    add-int/2addr v0, v6

    invoke-virtual {v2, v0}, Landroid/widget/FrameLayout$LayoutParams;->setMarginStart(I)V

    .line 773
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedHeight()I

    move-result v0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v3

    sub-int/2addr v0, v3

    iget v3, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    sub-int/2addr v0, v3

    iput v0, v2, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 774
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v0, v2}, Landroid/widget/TextClock;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 775
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->updateHostHeight()V

    .line 776
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v2

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedHeight()I

    move-result v3

    invoke-virtual {v0, v2, v3}, Ldev/oos/nativepanels/ShadeLayout;->measuredHeader(II)V

    .line 780
    :cond_12
    :try_start_1
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_14

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v0

    if-eqz v0, :cond_13

    goto :goto_9

    .line 783
    :cond_13
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->syncContentMotion()V

    goto :goto_a

    .line 781
    :cond_14
    :goto_9
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->resetContentMotion()V

    .line 782
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getTranslationY()F

    move-result v0

    cmpl-float v0, v0, v2

    if-eqz v0, :cond_15

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    .line 784
    :cond_15
    :goto_a
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_16

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-ne v0, v3, :cond_16

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3}, Ldev/oos/nativepanels/ShadeLayout;->qsAlpha()F

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/FrameLayout;->setAlpha(F)V

    .line 785
    :cond_16
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {v0}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 786
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3}, Ldev/oos/nativepanels/ShadeLayout;->qsAlpha()F

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 787
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getWidth()I

    move-result v0

    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lastSharedWidth:I

    .line 788
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    iget v0, v0, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->height:I

    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lastSharedHeight:I

    .line 790
    :cond_17
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-eqz v0, :cond_18

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v0

    if-nez v0, :cond_18

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->directLockProgress()F

    move-result v0

    goto :goto_b

    :cond_18
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 791
    :goto_b
    invoke-static {v0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v3

    if-eqz v3, :cond_19

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->contentTranslation()F

    move-result v2

    .line 792
    :cond_19
    invoke-virtual {p0, v0, v2}, Ldev/oos/nativepanels/ShadeDecor;->positionHeader(FF)V

    .line 793
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-nez v0, :cond_1a

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1a

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    if-nez v0, :cond_1a

    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->listening:Z

    if-eqz v0, :cond_1a

    .line 794
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    iget-wide v4, p0, Ldev/oos/nativepanels/ShadeDecor;->retryBrightnessAt:J

    cmp-long v0, v2, v4

    if-ltz v0, :cond_1a

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->bindBrightness()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_c

    :catch_1
    move-exception v0

    .line 796
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_1a
    :goto_c
    return v1
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 552
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 553
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz p1, :cond_0

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    new-instance v0, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda4;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->post(Ljava/lang/Runnable;)Z

    .line 559
    :cond_0
    iget-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->listen(Z)V

    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    const/4 p1, 0x0

    .line 563
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->resetPlacement(Z)V

    .line 564
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_0

    .line 565
    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isLockscreenNotificationCardsEnabled()Z

    move-result v0

    if-nez v0, :cond_keep_ls_cards_detach

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards;->clear()V

    :cond_keep_ls_cards_detach

    .line 566
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationStackScrim;->release()V

    .line 567
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedMedia;->stop()V

    .line 569
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 570
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 571
    :cond_1
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->listen(Z)V

    return-void
.end method

.method orientationChangedTo(Landroid/view/View;)Z
    .locals 0

    .line 49
    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor;->orientation:I

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    if-eq p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method positionHeader(FF)V
    .locals 13

    .line 358
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 359
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    move v4, v2

    goto :goto_0

    .line 360
    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v4

    if-eqz v4, :cond_1

    move v4, v3

    goto :goto_0

    :cond_1
    iget v4, p0, Ldev/oos/nativepanels/ShadeDecor;->fraction:F

    .line 361
    :goto_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->expandedHeight()I

    move-result v5

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result v6

    sub-int/2addr v5, v6

    .line 362
    invoke-static {p1}, Ldev/oos/nativepanels/LockscreenQsMotion;->chromeAlpha(F)F

    move-result v6

    .line 363
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    if-eqz v7, :cond_2

    iget-object v8, p0, Ldev/oos/nativepanels/ShadeDecor;->clockGraph:Ljava/lang/Object;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eq v8, v7, :cond_2

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->bindClockAction()V

    .line 364
    :cond_2
    iget-boolean v7, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    const/4 v8, 0x1

    if-eqz v7, :cond_3

    cmpl-float v7, v6, v3

    if-lez v7, :cond_3

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v7}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v7

    if-nez v7, :cond_3

    move v7, v8

    goto :goto_1

    :cond_3
    move v7, v1

    .line 365
    :goto_1
    iget-object v9, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    const/high16 v10, 0x3f000000    # 0.5f

    if-eqz v7, :cond_4

    cmpg-float v11, v4, v10

    if-gez v11, :cond_4

    move v11, v8

    goto :goto_2

    :cond_4
    move v11, v1

    :goto_2
    invoke-static {v9, v11}, Ldev/oos/nativepanels/ShadeDecor;->clockTarget(Landroid/widget/TextClock;Z)V

    .line 366
    iget-object v9, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    if-eqz v7, :cond_5

    cmpl-float v7, v4, v10

    if-ltz v7, :cond_5

    move v7, v8

    goto :goto_3

    :cond_5
    move v7, v1

    :goto_3
    invoke-static {v9, v7}, Ldev/oos/nativepanels/ShadeDecor;->clockTarget(Landroid/widget/TextClock;Z)V

    .line 367
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->sharedHeader:Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;

    invoke-virtual {v7}, Ldev/oos/nativepanels/SplitShadeChrome$SharedHeader;->placed()Z

    move-result v7

    if-nez v7, :cond_6

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v7, v6}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 368
    :cond_6
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    int-to-float v5, v5

    mul-float/2addr v5, v4

    if-eqz v0, :cond_7

    const/high16 v9, 0x42900000    # 72.0f

    .line 369
    invoke-direct {p0, v9}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v9

    int-to-float v9, v9

    invoke-static {p1, v9, p2}, Ldev/oos/nativepanels/LockscreenQsMotion;->offset(FFF)F

    move-result v9

    goto :goto_4

    :cond_7
    move v9, v3

    :goto_4
    add-float/2addr v5, v9

    .line 368
    invoke-virtual {v7, v5}, Landroid/widget/LinearLayout;->setTranslationY(F)V

    .line 370
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    sub-float v7, v2, v4

    invoke-virtual {v5, v7}, Landroid/widget/TextClock;->setAlpha(F)V

    .line 371
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    cmpg-float v7, v4, v10

    const/4 v9, 0x2

    if-gez v7, :cond_8

    move v7, v8

    goto :goto_5

    :cond_8
    move v7, v9

    :goto_5
    invoke-virtual {v5, v7}, Landroid/widget/TextClock;->setImportantForAccessibility(I)V

    const v5, 0x3e0f5c29    # 0.14f

    cmpg-float v7, v4, v5

    if-gez v7, :cond_9

    div-float v5, v4, v5

    sub-float v5, v2, v5

    goto :goto_6

    :cond_9
    const v5, 0x3f147ae1    # 0.58f

    sub-float v5, v4, v5

    const v7, 0x3ed70a3d    # 0.42f

    div-float/2addr v5, v7

    .line 372
    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    move-result v5

    .line 373
    :goto_6
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    invoke-virtual {v7, v5}, Landroid/widget/TextClock;->setAlpha(F)V

    .line 374
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->date:Landroid/widget/TextClock;

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v7}, Landroid/widget/LinearLayout;->getLayoutDirection()I

    move-result v7

    if-ne v7, v8, :cond_a

    move v7, v8

    goto :goto_7

    :cond_a
    const/4 v7, -0x1

    :goto_7
    iget-object v11, p0, Ldev/oos/nativepanels/ShadeDecor;->clock:Landroid/widget/TextClock;

    .line 375
    invoke-virtual {v11}, Landroid/widget/TextClock;->getWidth()I

    move-result v11

    const/high16 v12, 0x41200000    # 10.0f

    invoke-direct {p0, v12}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result v12

    add-int/2addr v11, v12

    mul-int/2addr v7, v11

    int-to-float v7, v7

    mul-float/2addr v7, v4

    .line 374
    invoke-virtual {v5, v7}, Landroid/widget/TextClock;->setTranslationX(F)V

    .line 376
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    cmpl-float v7, v4, v3

    if-lez v7, :cond_b

    goto :goto_8

    :cond_b
    const/4 v1, 0x4

    :goto_8
    invoke-virtual {v5, v1}, Landroid/widget/TextClock;->setVisibility(I)V

    .line 377
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    cmpl-float v5, v4, v10

    if-ltz v5, :cond_c

    move v9, v8

    :cond_c
    invoke-virtual {v1, v9}, Landroid/widget/TextClock;->setImportantForAccessibility(I)V

    .line 378
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    mul-float/2addr v6, v4

    invoke-virtual {v1, v6}, Landroid/widget/TextClock;->setAlpha(F)V

    .line 379
    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->clockScale:F

    sub-float v5, v1, v2

    mul-float/2addr v5, v4

    add-float/2addr v5, v2

    div-float/2addr v5, v1

    .line 380
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->getLayoutDirection()I

    move-result v2

    if-ne v2, v8, :cond_d

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v2}, Landroid/widget/TextClock;->getWidth()I

    move-result v2

    int-to-float v2, v2

    goto :goto_9

    :cond_d
    move v2, v3

    :goto_9
    invoke-virtual {v1, v2}, Landroid/widget/TextClock;->setPivotX(F)V

    .line 381
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v1}, Landroid/widget/TextClock;->getHeight()I

    move-result v2

    int-to-float v2, v2

    const/high16 v4, 0x40000000    # 2.0f

    div-float/2addr v2, v4

    invoke-virtual {v1, v2}, Landroid/widget/TextClock;->setPivotY(F)V

    .line 382
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v1, v5}, Landroid/widget/TextClock;->setScaleX(F)V

    .line 383
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {v1, v5}, Landroid/widget/TextClock;->setScaleY(F)V

    .line 384
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->top:I

    int-to-float v2, v2

    if-eqz v0, :cond_e

    const/high16 v0, 0x42400000    # 48.0f

    .line 385
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->dp(F)I

    move-result p0

    int-to-float p0, p0

    invoke-static {p1, p0, p2}, Ldev/oos/nativepanels/LockscreenQsMotion;->offset(FFF)F

    move-result v3

    :cond_e
    add-float/2addr v2, v3

    .line 384
    invoke-virtual {v1, v2}, Landroid/widget/TextClock;->setTranslationY(F)V

    return-void
.end method

.method report()Ljava/lang/String;
    .locals 6

    .line 507
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "QS layout: headerInContent="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->headerHost:Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-eq v1, v4, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    move v1, v3

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " split="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " lastSplitHeader="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->lastSharedWidth:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "x"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->lastSharedHeight:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " oosIconsHidden="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->splitChrome:Ldev/oos/nativepanels/SplitShadeChrome;

    invoke-virtual {v1}, Ldev/oos/nativepanels/SplitShadeChrome;->suppressed()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " inset(portrait/split)="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor;->lastPortraitInset:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v4, p0, Ldev/oos/nativepanels/ShadeDecor;->lastSplitInset:I

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, " headerY="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v4, p0, Ldev/oos/nativepanels/ShadeDecor;->headerTranslation:F

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, " header="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    invoke-virtual {v4}, Landroid/widget/LinearLayout;->getHeight()I

    move-result v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, "px mode="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-boolean v4, p0, Ldev/oos/nativepanels/ShadeDecor;->hasAutomaticBrightness:Z

    if-eqz v4, :cond_1

    const-string v4, "supported"

    goto :goto_1

    :cond_1
    const-string v4, "unavailable"

    :goto_1
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, " iconGroup="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 508
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    if-nez v4, :cond_2

    const-string v4, "none"

    goto :goto_2

    :cond_2
    invoke-virtual {v4}, Ldev/oos/nativepanels/CombinedStatusIcons;->status()Ljava/lang/String;

    move-result-object v4

    :goto_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, " brightnessInSlider="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->stream()Ljava/util/stream/Stream;

    move-result-object v4

    new-instance v5, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda3;

    invoke-direct {v5}, Ldev/oos/nativepanels/ShadeDecor$$ExternalSyntheticLambda3;-><init>()V

    invoke-interface {v4, v5}, Ljava/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    move-result v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, " brightnessObserver="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->resolver:Landroid/content/ContentResolver;

    if-eqz v4, :cond_3

    goto :goto_3

    :cond_3
    move v2, v3

    :goto_3
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " inlineDragStarts="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->dragStarts:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " previews="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    iget v2, v2, Ldev/oos/nativepanels/BrightnessPreview;->shown:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " previewActive="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    .line 509
    invoke-virtual {v2}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " mirrorClears="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->mirrorClears:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " hapticsAccepted/requests="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticAccepted:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticRequests:I

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method setButtonColors(Landroid/widget/ImageButton;Ldev/oos/nativepanels/ShadeDecor$ButtonColors;)V
    .locals 1

    .line 685
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->buttons:Ljava/util/Map;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    return-void

    .line 686
    :cond_0
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->paintButton(Landroid/widget/ImageButton;)V

    return-void
.end method

.method setOpen(ZZ)V
    .locals 5

    .line 514
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    if-ne v0, p1, :cond_0

    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    if-ne v1, p2, :cond_0

    goto/16 :goto_4

    .line 515
    :cond_0
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v1, p2, :cond_1

    move v1, v2

    goto :goto_0

    :cond_1
    move v1, v3

    :goto_0
    if-eqz p1, :cond_2

    if-nez v0, :cond_2

    if-nez p2, :cond_2

    goto :goto_1

    :cond_2
    move v2, v3

    .line 517
    :goto_1
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v4, :cond_4

    if-eqz p1, :cond_4

    if-nez p2, :cond_4

    if-eqz v0, :cond_3

    if-eqz v1, :cond_4

    :cond_3
    iget-object v0, v4, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards;->beginPull()V

    .line 518
    :cond_4
    iput-boolean p2, p0, Ldev/oos/nativepanels/ShadeDecor;->lockedShade:Z

    .line 519
    iput-boolean p1, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    .line 520
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_6

    if-eqz p1, :cond_5

    if-eqz p2, :cond_6

    .line 521
    :cond_5
    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->touch:Ldev/oos/nativepanels/CombinedTouch;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedTouch;->cancelGestures()V

    .line 522
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationStackScrim;->endPull()V

    .line 523
    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isLockscreenNotificationCardsEnabled()Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards;->clear()V

    :cond_6
    if-eqz v1, :cond_8

    if-eqz p2, :cond_8

    .line 526
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 527
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_7

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedMedia;->onShadeLocked()V

    .line 528
    :cond_7
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->unbindBrightness()V

    goto :goto_2

    :cond_8
    if-eqz v1, :cond_a

    if-eqz p1, :cond_a

    .line 529
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->listening:Z

    if-eqz v0, :cond_a

    .line 530
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_9

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/CombinedMedia;->start(Landroid/content/Context;)V

    .line 531
    :cond_9
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->bindBrightness()V

    :cond_a
    :goto_2
    if-eqz v2, :cond_b

    .line 533
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_b

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v0}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 535
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    iget v2, v2, Ldev/oos/nativepanels/ShadeLayout;->shadeExpansion:F

    iget v4, p0, Ldev/oos/nativepanels/ShadeDecor;->fraction:F

    invoke-virtual {v0, v1, v2, v4}, Ldev/oos/nativepanels/NotificationStackScrim;->update(Landroid/view/View;FF)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    .line 536
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 538
    :cond_b
    :goto_3
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_c

    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeDecor;->open:Z

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeDecor;->listen(Z)V

    :cond_c
    if-eqz p1, :cond_d

    if-eqz p2, :cond_e

    .line 539
    :cond_d
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor;->restoreSharedHeader()V

    iget-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->splitChrome:Ldev/oos/nativepanels/SplitShadeChrome;

    invoke-virtual {p2}, Ldev/oos/nativepanels/SplitShadeChrome;->restore()V

    :cond_e
    if-nez p1, :cond_10

    .line 541
    invoke-direct {p0, v3}, Ldev/oos/nativepanels/ShadeDecor;->resetPlacement(Z)V

    .line 542
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->statusIcons:Ldev/oos/nativepanels/CombinedStatusIcons;

    if-eqz p1, :cond_f

    invoke-virtual {p1}, Ldev/oos/nativepanels/CombinedStatusIcons;->sample()V

    :cond_f
    const/4 p1, -0x1

    .line 543
    iput p1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessBand:I

    .line 544
    iput-boolean v3, p0, Ldev/oos/nativepanels/ShadeDecor;->dragging:Z

    .line 545
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {p1}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 546
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->header:Landroid/widget/LinearLayout;

    const/4 p2, 0x4

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 547
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->expandedClock:Landroid/widget/TextClock;

    invoke-virtual {p0, p2}, Landroid/widget/TextClock;->setVisibility(I)V

    :cond_10
    :goto_4
    return-void
.end method

.method splitLayout()Z
    .locals 1

    .line 46
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p0}, Ldev/oos/nativepanels/NotificationStackScrim;->splitFor(Landroid/view/View;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method
