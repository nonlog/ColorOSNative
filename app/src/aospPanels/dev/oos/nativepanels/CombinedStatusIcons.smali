.class final Ldev/oos/nativepanels/CombinedStatusIcons;
.super Ljava/lang/Object;
.source "CombinedStatusIcons.java"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field private addGroup:Ljava/lang/reflect/Method;

.field private battery:Ldev/oos/nativepanels/ShadeBattery;

.field private batteryHost:Landroid/view/View;

.field private chip:Landroid/view/View;

.field private controller:Ljava/lang/Object;

.field private getSlot:Ljava/lang/reflect/Method;

.field private icons:Landroid/view/ViewGroup;

.field private lastMobile:Ljava/lang/String;

.field private listening:Z

.field private manager:Ljava/lang/Object;

.field private final percentFallback:Landroid/view/View;

.field private final percentObserver:Landroid/database/ContentObserver;

.field private privacy:Ljava/lang/Object;

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field private registered:Z

.field private removeGroup:Ljava/lang/reflect/Method;

.field private final row:Landroid/widget/LinearLayout;

.field private settings:Landroid/content/ContentResolver;


# direct methods
.method static bridge synthetic -$$Nest$mupdatePercent(Ldev/oos/nativepanels/CombinedStatusIcons;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->updatePercent()V

    return-void
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;)V
    .locals 1

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    const-string v0, "unseen"

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->lastMobile:Ljava/lang/String;

    .line 27
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    .line 28
    iput-object p2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    .line 29
    iput-object p3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentFallback:Landroid/view/View;

    .line 30
    new-instance p2, Ldev/oos/nativepanels/CombinedStatusIcons$1;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    invoke-direct {p2, p0, p1}, Ldev/oos/nativepanels/CombinedStatusIcons$1;-><init>(Ldev/oos/nativepanels/CombinedStatusIcons;Landroid/os/Handler;)V

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentObserver:Landroid/database/ContentObserver;

    return-void
.end method

.method private attached(Z)V
    .locals 3

    if-nez p1, :cond_0

    .line 138
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->releasePercent()V

    .line 139
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->registered:Z

    if-ne p1, v1, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p1, :cond_2

    .line 141
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->addGroup:Ljava/lang/reflect/Method;

    goto :goto_0

    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->removeGroup:Ljava/lang/reflect/Method;

    :goto_0
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->controller:Ljava/lang/Object;

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->registered:Z

    if-eqz p1, :cond_3

    .line 143
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->bindUser()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 144
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_3
    :goto_1
    return-void
.end method

.method static darkIntensity(I)F
    .locals 1

    .line 125
    invoke-static {p0}, Landroid/graphics/Color;->luminance(I)F

    move-result p0

    const/high16 v0, 0x3f000000    # 0.5f

    cmpg-float p0, p0, v0

    if-gez p0, :cond_0

    const/high16 p0, 0x3f800000    # 1.0f

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method static insidePercent(I)Z
    .locals 1

    if-eqz p0, :cond_0

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private params(I)Landroid/widget/LinearLayout$LayoutParams;
    .locals 1

    .line 104
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    if-gez p1, :cond_0

    goto :goto_0

    :cond_0
    int-to-float p1, p1

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    :goto_0
    const/4 p0, -0x2

    invoke-direct {v0, p0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 p0, 0x10

    .line 105
    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    return-object v0
.end method

.method private releasePercent()V
    .locals 2

    .line 148
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->settings:Landroid/content/ContentResolver;

    if-eqz v0, :cond_0

    .line 149
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentObserver:Landroid/database/ContentObserver;

    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    const/4 v0, 0x0

    .line 150
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->settings:Landroid/content/ContentResolver;

    :cond_0
    return-void
.end method

.method private updatePercent()V
    .locals 3

    .line 171
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->settings:Landroid/content/ContentResolver;

    if-eqz v0, :cond_2

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->battery:Ldev/oos/nativepanels/ShadeBattery;

    if-nez v1, :cond_0

    goto :goto_1

    .line 173
    :cond_0
    :try_start_0
    const-string v1, "display_power_percent"

    const/4 v2, -0x1

    invoke-static {v0, v1, v2}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result v0

    .line 174
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->battery:Ldev/oos/nativepanels/ShadeBattery;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->insidePercent(I)Z

    move-result v2

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/ShadeBattery;->showDigits(Z)V

    .line 175
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentFallback:Landroid/view/View;

    const/4 v2, 0x2

    if-ne v0, v2, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    const/16 v0, 0x8

    :goto_0
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 176
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    return-void
.end method


# virtual methods
.method active(Z)V
    .locals 2

    .line 180
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_3

    .line 183
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->batteryHost:Landroid/view/View;

    instance-of v1, v0, Ldev/oos/nativepanels/QsBatteryView;

    if-eqz v1, :cond_1

    check-cast v0, Ldev/oos/nativepanels/QsBatteryView;

    invoke-virtual {v0}, Ldev/oos/nativepanels/QsBatteryView;->refreshSlot()V

    .line 184
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->attached(Z)V

    .line 185
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->requestLayout()V

    .line 186
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    new-instance v1, Ldev/oos/nativepanels/CombinedStatusIcons$$ExternalSyntheticLambda0;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/CombinedStatusIcons$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedStatusIcons;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 188
    :cond_3
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->privacy:Ljava/lang/Object;

    if-eqz v0, :cond_5

    iget-boolean v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->listening:Z

    if-eq p1, v1, :cond_5

    if-eqz p1, :cond_4

    .line 190
    const-string v1, "onParentVisible"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 191
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->privacy:Ljava/lang/Object;

    const-string v1, "startListening"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_0

    .line 193
    :cond_4
    const-string v1, "stopListening"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 194
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->privacy:Ljava/lang/Object;

    const-string v1, "onParentInvisible"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 196
    :goto_0
    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->listening:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 198
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_5
    :goto_1
    return-void
.end method

.method bind(Ljava/lang/Object;I)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 36
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    if-eqz v0, :cond_0

    return-void

    .line 37
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 38
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.statusbar.phone.StatusIconContainer"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 39
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.statusbar.phone.StatusBarLocation"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 40
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.statusbar.StatusIconDisplayable"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const-string v4, "getSlot"

    const/4 v5, 0x0

    new-array v6, v5, [Ljava/lang/Class;

    invoke-virtual {v3, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iput-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->getSlot:Ljava/lang/reflect/Method;

    .line 41
    const-string v3, "tintedIconManagerFactory"

    invoke-static {p1, v3}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    .line 42
    const-string v4, "statusBarIconController"

    invoke-static {p1, v4}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    const/4 v6, 0x1

    .line 43
    new-array v7, v6, [Ljava/lang/Class;

    const-class v8, Landroid/content/Context;

    aput-object v8, v7, v5

    invoke-virtual {v1, v7}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v7

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/view/ViewGroup;

    iput-object v7, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    .line 44
    new-array v7, v6, [Ljava/lang/Class;

    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v5

    const-string v8, "setShouldRestrictIcons"

    invoke-static {v1, v8, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    iget-object v8, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v7, v8, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    new-array v7, v6, [Ljava/lang/Class;

    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v5

    const-string v8, "setEnableAnimation"

    invoke-static {v1, v8, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    iget-object v8, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v7, v8, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    const/4 v8, 0x2

    new-array v9, v8, [Ljava/lang/Class;

    const-class v10, Landroid/view/ViewGroup;

    aput-object v10, v9, v5

    aput-object v2, v9, v6

    const-string v10, "create"

    invoke-static {v7, v10, v9}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    iget-object v9, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    const-string v10, "QS"

    .line 49
    invoke-virtual {v2, v10}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v10, 0x0

    invoke-virtual {v2, v10}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    filled-new-array {v9, v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v7, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 51
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    iget-object v7, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    iget-object v9, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentFallback:Landroid/view/View;

    invoke-virtual {v3, v9}, Landroid/widget/LinearLayout;->indexOfChild(Landroid/view/View;)I

    move-result v9

    const/16 v11, 0x18

    invoke-direct {p0, v11}, Ldev/oos/nativepanels/CombinedStatusIcons;->params(I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    invoke-virtual {v3, v7, v9, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 52
    iput-object v2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    const/16 v2, 0x8

    .line 54
    :try_start_0
    new-instance v3, Ldev/oos/nativepanels/ShadeBattery;

    iget-object v7, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-direct {v3, v7, v0, p2}, Ldev/oos/nativepanels/ShadeBattery;-><init>(Ldev/oos/nativepanels/PanelRuntime;Landroid/content/Context;I)V

    iput-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->battery:Ldev/oos/nativepanels/ShadeBattery;

    .line 55
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/ShadeBattery;->view:Landroid/view/View;

    invoke-static {v7, p1, v3}, Ldev/oos/nativepanels/QsBatteryView;->forHeader(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->batteryHost:Landroid/view/View;

    .line 56
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    iget-object v7, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentFallback:Landroid/view/View;

    invoke-virtual {v3, v7}, Landroid/widget/LinearLayout;->indexOfChild(Landroid/view/View;)I

    move-result v7

    const/4 v9, -0x2

    invoke-direct {p0, v9}, Ldev/oos/nativepanels/CombinedStatusIcons;->params(I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    invoke-virtual {v3, p1, v7, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 57
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentFallback:Landroid/view/View;

    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 58
    iput-object v10, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->battery:Ldev/oos/nativepanels/ShadeBattery;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v3, v3, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 60
    :goto_0
    :try_start_1
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.privacy.OngoingPrivacyChip"

    invoke-virtual {p1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    .line 61
    new-array v3, v6, [Ljava/lang/Class;

    const-class v7, Landroid/content/Context;

    aput-object v7, v3, v5

    invoke-virtual {p1, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->chip:Landroid/view/View;

    .line 62
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 63
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "headerPrivacyIconsControllerFactoryProvider"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "createHeaderPrivacyIconsController"

    new-array v7, v8, [Ljava/lang/Class;

    aput-object p1, v7, v5

    aput-object v1, v7, v6

    invoke-static {v2, v3, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->chip:Landroid/view/View;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    .line 65
    invoke-virtual {p1, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->privacy:Ljava/lang/Object;

    .line 66
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->chip:Landroid/view/View;

    const/16 v1, 0x1c

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/CombinedStatusIcons;->params(I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    .line 67
    iput-object v10, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->privacy:Ljava/lang/Object;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 68
    :goto_1
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->updateSpacing()V

    .line 69
    invoke-virtual {p0, p2}, Ldev/oos/nativepanels/CombinedStatusIcons;->tint(I)V

    .line 70
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string p2, "com.android.systemui.statusbar.phone.ui.IconManager"

    invoke-virtual {p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p0, v4, p1}, Ldev/oos/nativepanels/CombinedStatusIcons;->observeGroup(Ljava/lang/Object;Ljava/lang/Class;)V

    return-void
.end method

.method bindUser()V
    .locals 6

    .line 155
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->releasePercent()V

    .line 156
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->battery:Ldev/oos/nativepanels/ShadeBattery;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->registered:Z

    if-nez v0, :cond_0

    goto :goto_0

    .line 158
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

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    .line 159
    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v2}, Ldev/oos/nativepanels/PanelRuntime;->currentUser()Landroid/os/UserHandle;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v2, v3}, [Ljava/lang/Object;

    move-result-object v2

    .line 158
    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    .line 160
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    .line 161
    const-string v1, "display_power_percent"

    invoke-static {v1}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->percentObserver:Landroid/database/ContentObserver;

    invoke-virtual {v0, v1, v4, v2}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 162
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->settings:Landroid/content/ContentResolver;

    .line 163
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->updatePercent()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 164
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method chipVisible()Z
    .locals 1

    .line 83
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->listening:Z

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->chip:Landroid/view/View;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method dispose()V
    .locals 1

    .line 133
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_0
    const/4 v0, 0x0

    .line 134
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->attached(Z)V

    return-void
.end method

.method observeGroup(Ljava/lang/Object;Ljava/lang/Class;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 74
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->controller:Ljava/lang/Object;

    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const/4 v0, 0x1

    new-array v1, v0, [Ljava/lang/Class;

    const/4 v2, 0x0

    aput-object p2, v1, v2

    const-string v3, "addIconGroup"

    invoke-static {p1, v3, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->addGroup:Ljava/lang/reflect/Method;

    .line 76
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->controller:Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    new-array v1, v0, [Ljava/lang/Class;

    aput-object p2, v1, v2

    const-string p2, "removeIconGroup"

    invoke-static {p1, p2, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->removeGroup:Ljava/lang/reflect/Method;

    .line 77
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 78
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->attached(Z)V

    :cond_0
    return-void
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    const/4 p1, 0x1

    .line 129
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedStatusIcons;->attached(Z)V

    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 2

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-static {p0, v0, v1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->scheduleDeferredStatusIconsDetach(Ljava/lang/Object;Landroid/os/Handler;Landroid/view/View;)V

    return-void
.end method

.method public completeDeferredDetach()V
    .locals 1

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/ViewGroup;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedStatusIcons;->attached(Z)V

    :cond_1
    return-void
.end method


.method sample()V
    .locals 7

    .line 202
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/view/ViewGroup;->isShown()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getWidth()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_3

    .line 203
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    move v2, v1

    .line 204
    :goto_0
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    if-ge v2, v3, :cond_3

    .line 205
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    .line 207
    :try_start_0
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->getSlot:Ljava/lang/reflect/Method;

    new-array v5, v1, [Ljava/lang/Object;

    invoke-virtual {v4, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 209
    invoke-static {v4}, Ldev/oos/nativepanels/HomeBatteryHook;->mobileSlot(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_1

    .line 210
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v5

    if-lez v5, :cond_2

    const/16 v5, 0x2c

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 211
    :cond_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const/16 v5, 0x3d

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const/16 v5, 0x2f

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getAlpha()F

    move-result v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    :catch_0
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 213
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    if-nez v1, :cond_4

    const-string v0, "no holder"

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_2
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->lastMobile:Ljava/lang/String;

    :cond_5
    :goto_3
    return-void
.end method

.method status()Ljava/lang/String;
    .locals 2

    .line 217
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedStatusIcons;->sample()V

    .line 218
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    if-nez v0, :cond_1

    const-string p0, "unbound"

    return-object p0

    .line 219
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->icons:Landroid/view/ViewGroup;

    .line 218
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " mobile(last)="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->lastMobile:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " battery="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 219
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->battery:Ldev/oos/nativepanels/ShadeBattery;

    if-nez p0, :cond_2

    const-string p0, "percent"

    goto :goto_0

    :cond_2
    const-string p0, "shade-compose"

    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method tint(I)V
    .locals 6

    .line 110
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    if-nez v0, :cond_0

    goto :goto_1

    .line 113
    :cond_0
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    const v1, 0x1010039

    filled-new-array {v1}, [I

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v1, 0x0

    .line 115
    :try_start_1
    invoke-virtual {v0, v1, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 116
    invoke-static {v2}, Ldev/oos/nativepanels/CombinedStatusIcons;->darkIntensity(I)F

    move-result v0

    invoke-static {p1}, Ldev/oos/nativepanels/CombinedStatusIcons;->darkIntensity(I)F

    move-result v3

    cmpl-float v0, v0, v3

    if-nez v0, :cond_2

    .line 117
    invoke-static {p1}, Ldev/oos/nativepanels/CombinedStatusIcons;->darkIntensity(I)F

    move-result v0

    const/4 v2, 0x0

    cmpl-float v0, v0, v2

    if-nez v0, :cond_1

    const/high16 v0, -0x1000000

    goto :goto_0

    :cond_1
    const/4 v0, -0x1

    :goto_0
    move v2, v0

    .line 119
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v3, "setTint"

    const/4 v4, 0x2

    new-array v4, v4, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v5, v4, v1

    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x1

    aput-object v1, v4, v5

    invoke-static {v0, v3, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->manager:Ljava/lang/Object;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v3, v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->battery:Ldev/oos/nativepanels/ShadeBattery;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/ShadeBattery;->tint(I)V

    return-void

    :catchall_0
    move-exception p1

    .line 115
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    .line 121
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_3
    :goto_1
    return-void
.end method

.method updateSpacing()V
    .locals 5

    .line 86
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->batteryHost:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, Landroid/widget/LinearLayout$LayoutParams;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 87
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v2, 0x40000000    # 2.0f

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    .line 88
    invoke-virtual {v0}, Landroid/widget/LinearLayout$LayoutParams;->getMarginStart()I

    move-result v2

    if-eq v1, v2, :cond_0

    .line 89
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout$LayoutParams;->setMarginStart(I)V

    .line 90
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->batteryHost:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 93
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->chip:Landroid/view/View;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, Landroid/widget/LinearLayout$LayoutParams;

    if-eqz v1, :cond_2

    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 94
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->row:Landroid/widget/LinearLayout;

    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    .line 95
    const-string v2, "dimen"

    const-string v3, "com.android.systemui"

    const-string v4, "qs_privacy_to_header_view_margin"

    invoke-virtual {v1, v4, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-nez v2, :cond_1

    .line 96
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v2, 0x40800000    # 4.0f

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    goto :goto_0

    :cond_1
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    .line 97
    :goto_0
    invoke-virtual {v0}, Landroid/widget/LinearLayout$LayoutParams;->getMarginStart()I

    move-result v2

    if-eq v1, v2, :cond_2

    .line 98
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout$LayoutParams;->setMarginStart(I)V

    .line 99
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedStatusIcons;->chip:Landroid/view/View;

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_2
    return-void
.end method
