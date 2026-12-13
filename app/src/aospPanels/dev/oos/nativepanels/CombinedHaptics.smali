.class final Ldev/oos/nativepanels/CombinedHaptics;
.super Ljava/lang/Object;
.source "CombinedHaptics.java"


# static fields
.field private static final BRIGHTNESS:Ljava/lang/String; = "com.android.systemui.brightness.ui.compose.BrightnessSliderKt"

.field private static final GRID:Ljava/lang/String; = "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt"

.field private static final SLIDER:Ljava/lang/String; = "com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel"

.field private static final TILE:Ljava/lang/String; = "com.android.systemui.haptics.msdl.qs.TileHapticsViewModel"


# direct methods
.method constructor <init>()V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static band(F)I
    .locals 1

    .line 17
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    const/4 v0, 0x0

    cmpg-float v0, p0, v0

    if-gtz v0, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v0, p0, v0

    if-ltz v0, :cond_2

    const/16 p0, 0x15

    return p0

    :cond_2
    const/high16 v0, 0x41a00000    # 20.0f

    mul-float/2addr p0, v0

    float-to-int p0, p0

    const/16 v0, 0x13

    .line 20
    invoke-static {v0, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    add-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static install(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v0, p0

    .line 31
    iget-object v1, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v3, v1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 32
    const-string v1, "com.android.systemui.haptics.msdl.qs.TileHapticsViewModel"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 33
    const-string v1, "com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 34
    const-string v1, "com.android.systemui.haptics.slider.SliderHapticFeedbackProvider"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 35
    const-string v2, "sliderHapticFeedbackProvider"

    invoke-static {v6, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 36
    const-string v2, "com.android.systemui.brightness.ui.compose.BrightnessSliderKt$$ExternalSyntheticLambda9"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 37
    const-string v4, "com.android.systemui.lifecycle.SysUiViewModelKt"

    invoke-virtual {v0, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v8, 0x7

    new-array v8, v8, [Ljava/lang/Class;

    const-class v9, Ljava/lang/String;

    const/4 v10, 0x0

    aput-object v9, v8, v10

    const-class v9, Ljava/lang/Object;

    const/4 v11, 0x1

    aput-object v9, v8, v11

    const-string v9, "kotlin.coroutines.CoroutineContext"

    .line 38
    invoke-virtual {v0, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const/4 v12, 0x2

    aput-object v9, v8, v12

    const-string v9, "kotlin.jvm.functions.Function0"

    invoke-virtual {v0, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const/4 v13, 0x3

    aput-object v9, v8, v13

    const-string v9, "androidx.compose.runtime.Composer"

    .line 39
    invoke-virtual {v0, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const/4 v14, 0x4

    aput-object v9, v8, v14

    const/4 v9, 0x5

    sget-object v14, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v14, v8, v9

    const/4 v9, 0x6

    sget-object v14, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v14, v8, v9

    .line 37
    const-string v9, "rememberViewModel"

    invoke-virtual {v4, v9, v8}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 42
    iget-object v8, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v4}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    const-string v8, "native-panels:qs-haptic-models"

    invoke-interface {v4, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v8

    move-object v4, v3

    move-object v3, v2

    new-instance v2, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda0;

    invoke-direct/range {v2 .. v7}, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda0;-><init>(Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Field;)V

    move-object v9, v6

    invoke-interface {v8, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 55
    const-string v2, "tileViewModel"

    invoke-static {v5, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    .line 56
    const-string v3, "com.android.systemui.qs.panels.ui.viewmodel.TileViewModel"

    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const-string v6, "getCurrentState"

    new-array v7, v10, [Ljava/lang/Class;

    invoke-virtual {v3, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 57
    const-string v6, "com.android.systemui.plugins.qs.QSTile$State"

    invoke-virtual {v0, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 58
    const-string v7, "state"

    invoke-virtual {v6, v7}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    const-string v8, "disabledByPolicy"

    invoke-virtual {v6, v8}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    .line 59
    new-array v8, v11, [Ljava/lang/Class;

    const-string v14, "com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileInteractionState"

    invoke-virtual {v0, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v14

    aput-object v14, v8, v10

    const-string v14, "setTileInteractionState"

    invoke-virtual {v5, v14, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 60
    iget-object v8, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v5}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v5

    const-string v8, "native-panels:qs-tile-haptic"

    invoke-interface {v5, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v8

    move-object v5, v2

    new-instance v2, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda1;

    move-object/from16 v16, v4

    move-object v4, v3

    move-object/from16 v3, v16

    move-object/from16 v16, v7

    move-object v7, v6

    move-object/from16 v6, v16

    invoke-direct/range {v2 .. v7}, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V

    move-object v4, v3

    invoke-interface {v8, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 75
    new-array v2, v11, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v10

    const-string v3, "normalize"

    invoke-virtual {v9, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 76
    new-array v3, v13, [Ljava/lang/String;

    const-string v5, "onProgress"

    aput-object v5, v3, v10

    const-string v6, "onLowerBookend"

    aput-object v6, v3, v11

    const-string v6, "onUpperBookend"

    aput-object v6, v3, v12

    move v6, v10

    :goto_0
    if-ge v6, v13, :cond_1

    aget-object v7, v3, v6

    .line 77
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    new-array v8, v11, [Ljava/lang/Class;

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v14, v8, v10

    invoke-virtual {v1, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    goto :goto_1

    :cond_0
    new-array v8, v10, [Ljava/lang/Class;

    invoke-virtual {v1, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 78
    :goto_1
    iget-object v14, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v14, v8}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v8

    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "native-panels:qs-haptic-"

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v8, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v7

    new-instance v8, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda2;

    invoke-direct {v8, v4}, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v7, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 84
    :cond_1
    iget-object v1, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v3, v11, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v5, v3, v10

    const-string v5, "onValueChange"

    invoke-virtual {v9, v5, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v1, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v3, "native-panels:qs-slider-tick"

    invoke-interface {v1, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v3, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda3;

    invoke-direct {v3, v4, v2}, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;)V

    invoke-interface {v1, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 98
    iget-object v1, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v2, "onValueChangeEnded"

    new-array v3, v10, [Ljava/lang/Class;

    invoke-virtual {v9, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v1, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:qs-slider-finished"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda4;

    invoke-direct {v2, v4}, Ldev/oos/nativepanels/CombinedHaptics$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 104
    :try_start_0
    const-string v1, "com.android.systemui.haptics.slider.SliderStateTracker"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 105
    iget-object v2, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v3, "executeOnBookend"

    new-array v4, v10, [Ljava/lang/Class;

    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 106
    iget-object v2, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v3, "executeOnState"

    new-array v4, v11, [Ljava/lang/Class;

    const-string v5, "com.android.systemui.haptics.slider.SliderState"

    invoke-virtual {v0, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    aput-object v5, v4, v10

    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    :catch_0
    new-array v1, v12, [Ljava/lang/String;

    const-string v2, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt"

    aput-object v2, v1, v10

    const-string v2, "com.android.systemui.brightness.ui.compose.BrightnessSliderKt"

    aput-object v2, v1, v11

    move v2, v10

    :goto_2
    if-ge v2, v12, :cond_5

    aget-object v3, v1, v2

    .line 109
    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v3

    array-length v4, v3

    move v5, v10

    :goto_3
    if-ge v5, v4, :cond_4

    aget-object v6, v3, v5

    .line 110
    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v7

    const-string v8, "Tile"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2

    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v7

    const-string v8, "BrightnessSlider"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    :cond_2
    iget-object v7, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v6}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    const/16 v1, 0xe

    const/16 v2, 0xd

    .line 113
    filled-new-array {v2, v1}, [I

    move-result-object v1

    move v3, v10

    :goto_4
    if-ge v3, v12, :cond_7

    aget v4, v1, v3

    .line 115
    :try_start_1
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "com.android.systemui.brightness.ui.compose.BrightnessSliderKt$$ExternalSyntheticLambda"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 116
    iget-object v6, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    const-string v7, "invoke"

    if-ne v4, v2, :cond_6

    :try_start_2
    new-array v4, v11, [Ljava/lang/Class;

    const-class v8, Ljava/lang/Object;

    aput-object v8, v4, v10

    invoke-virtual {v5, v7, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    goto :goto_5

    :cond_6
    new-array v4, v10, [Ljava/lang/Class;

    invoke-virtual {v5, v7, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    :goto_5
    invoke-virtual {v6, v4}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_7
    return-void
.end method

.method static synthetic lambda$install$0(Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 43
    invoke-interface {p5, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "TileHapticsViewModel"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    .line 44
    const-string v2, "SliderHapticsViewModel"

    invoke-interface {p5, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    const/4 v2, 0x3

    invoke-interface {p5, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p0, v2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    move v0, v3

    :cond_0
    if-nez v1, :cond_1

    if-nez v0, :cond_1

    .line 45
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x4

    .line 46
    invoke-interface {p5, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p1, p0}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    .line 47
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1

    if-eqz p0, :cond_2

    if-eqz v1, :cond_2

    .line 48
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    iget-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticTiles:Ljava/util/WeakHashMap;

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p5

    invoke-virtual {p2, p1, p5}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    if-eqz p0, :cond_3

    if-eqz v0, :cond_3

    .line 49
    invoke-virtual {p3, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 50
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessHaptics:Ljava/lang/Object;

    .line 51
    invoke-virtual {p4, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessHapticProvider:Ljava/lang/Object;

    :cond_3
    return-object p1
.end method

.method static synthetic lambda$install$1(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 61
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    .line 62
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    if-eqz p0, :cond_4

    .line 63
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->hapticTiles:Ljava/util/WeakHashMap;

    invoke-virtual {v1, v0}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    .line 64
    invoke-interface {p5, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Enum;

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    .line 65
    const-string v3, "LONG_CLICKED"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 66
    const-string v4, "CLICKED"

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 67
    :cond_1
    invoke-virtual {p2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    new-array p5, v1, [Ljava/lang/Object;

    invoke-virtual {p1, p2, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 68
    invoke-virtual {p3, p1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p4, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    if-eqz v3, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x6

    .line 69
    :goto_0
    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/ShadeDecor;->feedback(I)V

    :cond_3
    const/4 p0, 0x0

    return-object p0

    .line 63
    :cond_4
    :goto_1
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$install$2(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 79
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 80
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessHapticProvider:Ljava/lang/Object;

    if-ne v0, p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 81
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$install$3(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 85
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 86
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessHaptics:Ljava/lang/Object;

    if-ne v0, v1, :cond_0

    .line 87
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p2, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-static {p1}, Ldev/oos/nativepanels/CombinedHaptics;->band(F)I

    move-result p1

    .line 88
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    .line 89
    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessBand:I

    iget-wide v3, p0, Ldev/oos/nativepanels/ShadeDecor;->lastTick:J

    sub-long v3, v0, v3

    invoke-static {v2, p1, v3, v4}, Ldev/oos/nativepanels/CombinedHaptics;->sliderEffect(IIJ)I

    move-result v2

    if-ltz v2, :cond_0

    .line 91
    iput p1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessBand:I

    .line 92
    iput-wide v0, p0, Ldev/oos/nativepanels/ShadeDecor;->lastTick:J

    .line 93
    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/ShadeDecor;->feedback(I)V

    .line 96
    :cond_0
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$install$4(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 99
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 100
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessHaptics:Ljava/lang/Object;

    if-ne v0, v1, :cond_0

    const/4 v0, -0x1

    iput v0, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessBand:I

    .line 101
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static sliderEffect(IIJ)I
    .locals 2

    const/4 v0, -0x1

    if-ltz p1, :cond_4

    if-ne p1, p0, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_3

    const/16 v1, 0x15

    if-ne p1, v1, :cond_1

    goto :goto_0

    :cond_1
    if-ltz p0, :cond_2

    const-wide/16 p0, 0x2d

    cmp-long p0, p2, p0

    if-gez p0, :cond_2

    return v0

    :cond_2
    const/16 p0, 0x1a

    return p0

    :cond_3
    :goto_0
    const/16 p0, 0x17

    return p0

    :cond_4
    :goto_1
    return v0
.end method
