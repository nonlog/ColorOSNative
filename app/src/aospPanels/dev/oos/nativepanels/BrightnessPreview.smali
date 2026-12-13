.class final Ldev/oos/nativepanels/BrightnessPreview;
.super Ljava/lang/Object;
.source "BrightnessPreview.java"


# instance fields
.field private depth:Ljava/lang/Object;

.field private down:J

.field private final faded:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private final layout:Ldev/oos/nativepanels/ShadeLayout;

.field private mirrorState:Ljava/lang/Object;

.field private final owner:Ldev/oos/nativepanels/ShadeDecor;

.field private readState:Ljava/lang/reflect/Method;

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field shown:I

.field private visible:Z

.field private writeState:Ljava/lang/reflect/Method;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/ShadeDecor;Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 2

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->faded:Ljava/util/Map;

    const-wide/16 v0, -0x1

    .line 15
    iput-wide v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->down:J

    .line 23
    iput-object p1, p0, Ldev/oos/nativepanels/BrightnessPreview;->owner:Ldev/oos/nativepanels/ShadeDecor;

    .line 24
    iput-object p2, p0, Ldev/oos/nativepanels/BrightnessPreview;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 25
    iput-object p3, p0, Ldev/oos/nativepanels/BrightnessPreview;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method


# virtual methods
.method attachState(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 39
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->mirrorState:Ljava/lang/Object;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 40
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/BrightnessPreview;->mirrorState:Ljava/lang/Object;

    .line 41
    iput-object p2, p0, Ldev/oos/nativepanels/BrightnessPreview;->readState:Ljava/lang/reflect/Method;

    .line 42
    iput-object p3, p0, Ldev/oos/nativepanels/BrightnessPreview;->writeState:Ljava/lang/reflect/Method;

    return-void
.end method

.method down(Landroid/view/MotionEvent;)V
    .locals 2

    .line 29
    invoke-virtual {p0}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 30
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v0

    iput-wide v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->down:J

    return-void
.end method

.method fade(Landroid/view/View;)V
    .locals 1

    if-eqz p1, :cond_1

    .line 74
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->faded:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 75
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/BrightnessPreview;->faded:Ljava/util/Map;

    invoke-virtual {p1}, Landroid/view/View;->getTransitionAlpha()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p0, 0x0

    .line 76
    invoke-virtual {p1, p0}, Landroid/view/View;->setTransitionAlpha(F)V

    :cond_1
    :goto_0
    return-void
.end method

.method finish(Landroid/view/MotionEvent;)V
    .locals 4

    .line 35
    iget-wide v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->down:J

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v2

    cmp-long p1, v0, v2

    if-nez p1, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    :cond_0
    return-void
.end method

.method requested()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 46
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->mirrorState:Ljava/lang/Object;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v2, p0, Ldev/oos/nativepanels/BrightnessPreview;->readState:Ljava/lang/reflect/Method;

    iget-object p0, p0, Ldev/oos/nativepanels/BrightnessPreview;->mirrorState:Ljava/lang/Object;

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {v2, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    return v1
.end method

.method reset()V
    .locals 6

    const-wide/16 v0, -0x1

    .line 80
    iput-wide v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->down:J

    .line 81
    iget-boolean v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->visible:Z

    const/4 v1, 0x0

    .line 83
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v0, :cond_0

    .line 82
    iput-boolean v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->visible:Z

    .line 83
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->writeState:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/BrightnessPreview;->mirrorState:Ljava/lang/Object;

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 84
    iget-object v3, p0, Ldev/oos/nativepanels/BrightnessPreview;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 86
    :cond_0
    :goto_0
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->faded:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 87
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getTransitionAlpha()F

    move-result v4

    const/4 v5, 0x0

    cmpl-float v4, v4, v5

    if-nez v4, :cond_1

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    invoke-virtual {v4, v3}, Landroid/view/View;->setTransitionAlpha(F)V

    goto :goto_1

    .line 88
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->faded:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 89
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->depth:Ljava/lang/Object;

    if-eqz v0, :cond_3

    .line 90
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v3, "setBrightnessMirrorVisible"

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v4, v1

    invoke-static {v0, v3, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->depth:Ljava/lang/Object;

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v0

    .line 91
    iget-object v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :goto_2
    const/4 v0, 0x0

    .line 92
    iput-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->depth:Ljava/lang/Object;

    :cond_3
    return-void
.end method

.method start()V
    .locals 10

    .line 50
    const-string v0, "id"

    iget-wide v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->down:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-ltz v1, :cond_3

    iget-boolean v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->visible:Z

    if-nez v1, :cond_3

    iget-object v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->mirrorState:Ljava/lang/Object;

    if-eqz v1, :cond_3

    iget-object v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_2

    .line 52
    :cond_0
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->owner:Ldev/oos/nativepanels/ShadeDecor;

    iget-object v1, v1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getRootView()Landroid/view/View;

    move-result-object v1

    .line 53
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const-string v3, "legacy_window_root"

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v0, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_3

    .line 54
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_3

    check-cast v1, Landroid/view/ViewGroup;

    .line 55
    iget-object v2, p0, Ldev/oos/nativepanels/BrightnessPreview;->writeState:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/BrightnessPreview;->mirrorState:Ljava/lang/Object;

    const/4 v4, 0x1

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    iput-boolean v4, p0, Ldev/oos/nativepanels/BrightnessPreview;->visible:Z

    const/4 v2, 0x4

    .line 57
    new-array v3, v2, [Ljava/lang/String;

    const-string v5, "panel_view_pager"

    const/4 v6, 0x0

    aput-object v5, v3, v6

    const-string v5, "scrim_behind"

    aput-object v5, v3, v4

    const-string v5, "scrim_notifications"

    const/4 v7, 0x2

    aput-object v5, v3, v7

    const-string v5, "oplus_background_mask"

    const/4 v7, 0x3

    aput-object v5, v3, v7

    move v5, v6

    :goto_0
    if-ge v5, v2, :cond_1

    aget-object v7, v3, v5

    .line 58
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v7, v0, v9}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v7

    .line 59
    invoke-virtual {v1, v7}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v7

    .line 60
    invoke-virtual {p0, v7}, Ldev/oos/nativepanels/BrightnessPreview;->fade(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 63
    :cond_1
    :try_start_1
    iget-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "notificationShadeDepthControllerProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 64
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v2, "getBrightnessMirrorVisible"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 65
    iput-object v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->depth:Ljava/lang/Object;

    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "setBrightnessMirrorVisible"

    new-array v3, v4, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v3, v6

    invoke-static {v1, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 68
    :try_start_2
    iget-object v1, p0, Ldev/oos/nativepanels/BrightnessPreview;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 69
    :cond_2
    :goto_1
    iget v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->shown:I

    add-int/2addr v0, v4

    iput v0, p0, Ldev/oos/nativepanels/BrightnessPreview;->shown:I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 70
    invoke-virtual {p0}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    iget-object p0, p0, Ldev/oos/nativepanels/BrightnessPreview;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_3
    :goto_2
    return-void
.end method

.method visible()Z
    .locals 0

    .line 96
    iget-boolean p0, p0, Ldev/oos/nativepanels/BrightnessPreview;->visible:Z

    return p0
.end method
