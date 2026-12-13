.class final Ldev/oos/nativepanels/CombinedTileClicks;
.super Ljava/lang/Object;
.source "CombinedTileClicks.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/CombinedTileClicks$Action;
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static action(ZLjava/lang/String;IZZ)Ldev/oos/nativepanels/CombinedTileClicks$Action;
    .locals 0

    if-eqz p2, :cond_4

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    if-nez p4, :cond_1

    if-nez p0, :cond_1

    .line 62
    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->PANEL:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0

    .line 63
    :cond_1
    invoke-static {p1}, Ldev/oos/nativepanels/CombinedTileClicks;->oplusTogglePanel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0

    :cond_2
    if-eqz p0, :cond_3

    .line 64
    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->TOGGLE_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0

    :cond_3
    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->DETAIL_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0

    .line 61
    :cond_4
    :goto_0
    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0
.end method

.method private static available(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/String;)Z
    .locals 1

    .line 31
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/PanelRuntime;->enabled(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "flashlight"

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->flashlight:Ldev/oos/nativepanels/FlashlightPanel;

    invoke-virtual {p0}, Ldev/oos/nativepanels/FlashlightPanel;->supportsGridPanel()Z

    move-result p0

    if-eqz p0, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method static install(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v1, p0

    .line 101
    const-string v0, "com.android.systemui.qs.panels.ui.viewmodel.TileViewModel"

    invoke-virtual {v1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 102
    const-string v2, "com.android.systemui.animation.Expandable"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 103
    const-string v3, "com.android.systemui.plugins.qs.QSTile$State"

    invoke-virtual {v1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    .line 104
    const-string v3, "com.android.systemui.plugins.qs.QSTile"

    invoke-virtual {v1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v10, 0x1

    new-array v4, v10, [Ljava/lang/Class;

    const/4 v11, 0x0

    aput-object v2, v4, v11

    const-string v5, "click"

    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 105
    invoke-virtual {v8}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v3

    new-array v4, v10, [Ljava/lang/Class;

    aput-object v2, v4, v11

    const-string v5, "secondaryClick"

    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 106
    const-string v3, "getCurrentState"

    new-array v4, v11, [Ljava/lang/Class;

    invoke-virtual {v0, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 107
    const-string v4, "state"

    invoke-virtual {v9, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    .line 108
    const-string v4, "disabledByPolicy"

    invoke-virtual {v9, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    .line 109
    const-string v6, "dualTarget"

    invoke-static {v9, v6}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    const/16 v12, 0x12

    const/16 v13, 0x13

    .line 111
    filled-new-array {v10, v12, v13}, [I

    move-result-object v12

    move v13, v11

    :goto_0
    const-string v14, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt"

    const/4 v15, 0x3

    if-ge v13, v15, :cond_0

    aget v15, v12, v13

    .line 112
    :try_start_0
    iget-object v10, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v14, "$$ExternalSyntheticLambda"

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v1, v11}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    const-string v14, "invoke"
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v18, v2

    const/4 v15, 0x0

    :try_start_1
    new-array v2, v15, [Ljava/lang/Class;

    invoke-virtual {v11, v14, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v10, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_0
    move-object/from16 v18, v2

    :catch_1
    :goto_1
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v2, v18

    const/4 v10, 0x1

    const/4 v11, 0x0

    goto :goto_0

    :cond_0
    move-object/from16 v18, v2

    const/4 v10, 0x2

    .line 115
    new-array v11, v10, [Ljava/lang/reflect/Method;

    const/4 v2, 0x1

    new-array v12, v2, [Ljava/lang/Class;

    const/4 v15, 0x0

    aput-object v18, v12, v15

    const-string v13, "mainClick"

    invoke-virtual {v0, v13, v12}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    aput-object v12, v11, v15

    const-string v12, "toggleClick"

    new-array v13, v15, [Ljava/lang/Class;

    invoke-virtual {v0, v12, v13}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    aput-object v0, v11, v2

    const/4 v12, 0x0

    :goto_2
    if-ge v12, v10, :cond_2

    aget-object v0, v11, v12

    .line 116
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getParameterCount()I

    move-result v2

    if-nez v2, :cond_1

    move-object v2, v3

    move-object v3, v5

    const/4 v5, 0x1

    goto :goto_3

    :cond_1
    move-object v2, v3

    move-object v3, v5

    const/4 v5, 0x0

    .line 117
    :goto_3
    iget-object v13, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v13, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v13

    new-instance v15, Ljava/lang/StringBuilder;

    const-string v10, "native-panels:combined-"

    invoke-direct {v15, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v13, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v10

    new-instance v0, Ldev/oos/nativepanels/CombinedTileClicks$$ExternalSyntheticLambda1;

    invoke-direct/range {v0 .. v8}, Ldev/oos/nativepanels/CombinedTileClicks$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;ZLjava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    invoke-interface {v10, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    add-int/lit8 v12, v12, 0x1

    move-object v5, v3

    const/4 v10, 0x2

    move-object v3, v2

    goto :goto_2

    :cond_2
    move-object v3, v5

    .line 155
    const-string v0, "spec"

    invoke-virtual {v9, v0}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    .line 156
    const-string v2, "handlesSecondaryClick"

    invoke-virtual {v9, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    .line 157
    const-string v5, "copy"

    const/4 v15, 0x0

    new-array v7, v15, [Ljava/lang/Class;

    invoke-virtual {v9, v5, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 158
    const-string v5, "com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt"

    invoke-virtual {v1, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const/4 v8, 0x2

    .line 159
    new-array v10, v8, [Ljava/lang/Class;

    aput-object v9, v10, v15

    const-class v8, Landroid/content/res/Resources;

    const/16 v16, 0x1

    aput-object v8, v10, v16

    const-string v8, "toUiState"

    invoke-virtual {v5, v8, v10}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 160
    iget-object v8, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v5}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v5

    const-string v8, "native-panels:combined-tile-targets"

    invoke-interface {v5, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v8

    move-object v5, v3

    move-object v3, v0

    new-instance v0, Ldev/oos/nativepanels/CombinedTileClicks$$ExternalSyntheticLambda2;

    move-object/from16 v19, v6

    move-object v6, v4

    move-object/from16 v4, v19

    invoke-direct/range {v0 .. v7}, Ldev/oos/nativepanels/CombinedTileClicks$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V

    invoke-interface {v8, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 174
    invoke-virtual {v1, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v0

    array-length v2, v0

    const/4 v15, 0x0

    :goto_4
    if-ge v15, v2, :cond_4

    aget-object v3, v0, v15

    .line 175
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v4

    const-string v5, "Tile"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    iget-object v4, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v4, v3}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    :cond_3
    add-int/lit8 v15, v15, 0x1

    goto :goto_4

    .line 178
    :cond_4
    :try_start_2
    iget-object v0, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "$Tile$3$uiState$2$1$1"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v3, "emit"

    const/4 v8, 0x2

    new-array v4, v8, [Ljava/lang/Class;

    const-class v5, Ljava/lang/Object;

    const/16 v17, 0x0

    aput-object v5, v4, v17

    const-string v5, "kotlin.coroutines.Continuation"

    .line 179
    invoke-virtual {v1, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/16 v16, 0x1

    aput-object v1, v4, v16

    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 178
    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    return-void
.end method

.method static installRotation(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 72
    const-string v0, "com.android.systemui.plugins.qs.QSTile$State"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 73
    const-string v1, "spec"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const-string v1, "state"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const-string v1, "icon"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    const/4 v1, 0x0

    .line 74
    new-array v2, v1, [Ljava/lang/Class;

    const-string v4, "copy"

    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 75
    const-string v2, "com.android.systemui.qs.tileimpl.QSTileImpl"

    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const/4 v9, 0x2

    new-array v4, v9, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v4, v1

    const-class v6, Landroid/content/Context;

    const/4 v10, 0x1

    aput-object v6, v4, v10

    const-string v6, "maybeLoadResourceIcon"

    invoke-virtual {v2, v6, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    .line 77
    const-string v2, "com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt"

    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    new-array v4, v10, [Ljava/lang/Class;

    aput-object v0, v4, v1

    const-string v0, "toIconProvider"

    invoke-virtual {v2, v0, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 78
    iget-object v2, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:rotation-icon"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/CombinedTileClicks$$ExternalSyntheticLambda0;

    move-object v4, p0

    invoke-direct/range {v2 .. v8}, Ldev/oos/nativepanels/CombinedTileClicks$$ExternalSyntheticLambda0;-><init>(Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 92
    const-string p0, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt"

    invoke-virtual {v4, p0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    .line 93
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v0

    array-length v2, v0

    move v3, v1

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v5, v0, v3

    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "Tile"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    iget-object v6, v4, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v6, v5}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 95
    :cond_1
    :try_start_0
    iget-object v0, v4, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v2, "$Tile$3$icon$2$1$1"

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v4, p0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string v2, "emit"

    new-array v3, v9, [Ljava/lang/Class;

    const-class v5, Ljava/lang/Object;

    aput-object v5, v3, v1

    const-string v1, "kotlin.coroutines.Continuation"

    .line 96
    invoke-virtual {v4, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    aput-object v1, v3, v10

    .line 95
    invoke-virtual {p0, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method static synthetic lambda$install$1(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;ZLjava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    move/from16 v0, p4

    move-object/from16 v1, p5

    .line 118
    iget-object v2, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 119
    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->gridVisible()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface/range {p8 .. p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 120
    :cond_0
    invoke-interface/range {p8 .. p8}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v3

    .line 121
    const-string v4, "tile"

    invoke-static {v3, v4}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 122
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v5

    .line 123
    const-string v6, "getSpec"

    invoke-static {v3, v6}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    .line 124
    invoke-static {v7, v6}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 125
    invoke-static {v6, v5}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderBackend(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    .line 126
    invoke-static {v6, v5}, Ldev/oos/nativepanels/CombinedTileClicks;->panelFor(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v7, :cond_1

    .line 127
    invoke-static {p0, v6}, Ldev/oos/nativepanels/CombinedTileClicks;->available(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_1

    invoke-interface/range {p8 .. p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 v8, 0x0

    .line 128
    new-array v9, v8, [Ljava/lang/Object;

    invoke-virtual {p1, v3, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 129
    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->active()Z

    move-result v9

    const/4 v10, 0x1

    if-eqz v9, :cond_3

    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v9

    if-eqz v9, :cond_2

    goto :goto_0

    :cond_2
    move v11, v8

    goto :goto_1

    :cond_3
    :goto_0
    move v11, v10

    .line 130
    :goto_1
    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v9

    move-object/from16 v12, p3

    .line 131
    invoke-virtual {v12, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v7, :cond_5

    if-eqz v1, :cond_4

    .line 133
    invoke-virtual {v1, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    move v10, v8

    :goto_2
    invoke-static {v0, v10, v9, v12}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderAction(ZZIZ)Ldev/oos/nativepanels/CombinedTileClicks$Action;

    move-result-object p1

    goto :goto_3

    .line 134
    :cond_5
    invoke-static {v0, v5, v9, v12, v11}, Ldev/oos/nativepanels/CombinedTileClicks;->action(ZLjava/lang/String;IZZ)Ldev/oos/nativepanels/CombinedTileClicks$Action;

    move-result-object p1

    .line 135
    :goto_3
    sget-object v1, Ldev/oos/nativepanels/CombinedTileClicks$Action;->SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    if-ne p1, v1, :cond_6

    invoke-interface/range {p8 .. p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_6
    const/4 v1, 0x0

    if-eqz v0, :cond_7

    move-object v0, v1

    goto :goto_4

    :cond_7
    move-object/from16 v0, p8

    .line 136
    invoke-interface {v0, v8}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    :goto_4
    if-nez v0, :cond_8

    .line 137
    const-string v0, "getExpandable"

    invoke-static {v3, v0}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 140
    :cond_8
    :try_start_0
    sget-object v3, Ldev/oos/nativepanels/CombinedTileClicks$Action;->DETAIL_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    if-ne p1, v3, :cond_9

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object p1

    move-object/from16 v0, p6

    invoke-static {v0, v4, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    .line 141
    :cond_9
    sget-object v3, Ldev/oos/nativepanels/CombinedTileClicks$Action;->TOGGLE_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v5, "modes"

    if-ne p1, v3, :cond_a

    if-nez v11, :cond_a

    :try_start_1
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->modes:Ldev/oos/nativepanels/ModesPanel;

    invoke-virtual {p1}, Ldev/oos/nativepanels/ModesPanel;->toggleFromGrid()V

    goto :goto_5

    .line 142
    :cond_a
    sget-object v3, Ldev/oos/nativepanels/CombinedTileClicks$Action;->TOGGLE_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    if-ne p1, v3, :cond_b

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object p1

    move-object/from16 v0, p7

    invoke-static {v0, v4, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    .line 143
    :cond_b
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->modes:Ldev/oos/nativepanels/ModesPanel;

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/ModesPanel;->show(Ljava/lang/Object;)V

    goto :goto_5

    .line 144
    :cond_c
    const-string p1, "flashlight"

    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_d

    iget-object p1, p0, Ldev/oos/nativepanels/PanelRuntime;->flashlight:Ldev/oos/nativepanels/FlashlightPanel;

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/FlashlightPanel;->showFromGrid(Ljava/lang/Object;)V

    goto :goto_5

    .line 145
    :cond_d
    const-string p1, "internet"

    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_e

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->showInternet(Ljava/lang/Object;)V

    goto :goto_5

    .line 146
    :cond_e
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->showBluetooth(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    move-object p1, v0

    if-eqz v7, :cond_f

    .line 148
    invoke-virtual {v2, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    goto :goto_5

    .line 149
    :cond_f
    invoke-virtual {p0, v6, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_5
    return-object v1
.end method

.method static synthetic lambda$install$2(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 161
    invoke-interface {p7, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    .line 162
    iget-object v2, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeLayout;->hasCombinedGrid()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {p1, v1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    .line 163
    :cond_0
    invoke-virtual {p2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 164
    invoke-static {p2}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderSpec(Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-eqz p3, :cond_1

    .line 166
    invoke-virtual {p3, v1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    move p0, v3

    goto :goto_0

    :cond_1
    move p0, v0

    .line 167
    :goto_0
    invoke-virtual {p4, v1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p2

    invoke-virtual {p5, v1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p3

    .line 166
    invoke-static {v0, p0, p2, p3}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderAction(ZZIZ)Ldev/oos/nativepanels/CombinedTileClicks$Action;

    move-result-object p0

    sget-object p2, Ldev/oos/nativepanels/CombinedTileClicks$Action;->SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    if-ne p0, p2, :cond_3

    .line 167
    invoke-interface {p7}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 168
    :cond_2
    const-string p3, ""

    invoke-static {p2, p3}, Ldev/oos/nativepanels/CombinedTileClicks;->panelFor(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p0, p2}, Ldev/oos/nativepanels/CombinedTileClicks;->available(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_3

    invoke-interface {p7}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 170
    :cond_3
    new-array p0, v0, [Ljava/lang/Object;

    invoke-virtual {p6, v1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 171
    invoke-virtual {p1, p0, v3}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V

    .line 172
    invoke-interface {p7, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    filled-new-array {p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p7, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 162
    :cond_4
    :goto_1
    invoke-interface {p7}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$installRotation$0(Ljava/lang/reflect/Field;Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 79
    invoke-interface {p6, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    .line 80
    const-string v2, "rotation"

    invoke-virtual {p0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    invoke-interface {p6}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 81
    :cond_0
    iget-object p0, p1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->hapticOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    if-nez p0, :cond_1

    .line 82
    invoke-interface {p6}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 83
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p0

    .line 84
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p2, v1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p2

    invoke-static {p2}, Ldev/oos/nativepanels/CombinedTileClicks;->rotationDrawable(I)Ljava/lang/String;

    move-result-object p2

    const-string v2, "drawable"

    const-string v3, "com.android.systemui"

    invoke-virtual {p1, p2, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_2

    .line 85
    invoke-interface {p6}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 86
    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const/4 p1, 0x0

    invoke-virtual {p3, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_3

    .line 87
    invoke-interface {p6}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 88
    :cond_3
    new-array p1, v0, [Ljava/lang/Object;

    invoke-virtual {p4, v1, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 89
    invoke-virtual {p5, p1, p0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p6, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static oplusTogglePanel(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, -0x1

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "com.oplus.systemui.qs.tiles.OplusBluetoothTile"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x4

    goto :goto_0

    :sswitch_1
    const-string v0, "com.oplus.systemui.qs.tiles.OplusWifiTile"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x3

    goto :goto_0

    :sswitch_2
    const-string v0, "com.oplus.systemui.qs.tiles.OplusDndTile"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x2

    goto :goto_0

    :sswitch_3
    const-string v0, "com.oplus.systemui.qs.tiles.OplusFlashlightTile"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    const/4 v1, 0x1

    goto :goto_0

    :sswitch_4
    const-string v0, "com.oplus.systemui.qs.tiles.OplusCellularTile"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    const/4 v1, 0x0

    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 16
    const-string p0, ""

    return-object p0

    .line 13
    :pswitch_0
    const-string p0, "bluetooth"

    return-object p0

    .line 14
    :pswitch_1
    const-string p0, "modes"

    return-object p0

    .line 15
    :pswitch_2
    const-string p0, "flashlight"

    return-object p0

    .line 12
    :pswitch_3
    const-string p0, "internet"

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x768742fb -> :sswitch_4
        -0x54d9de7f -> :sswitch_3
        -0x4fe15f05 -> :sswitch_2
        0x574b3b0 -> :sswitch_1
        0x76fda4f -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_3
        :pswitch_0
    .end packed-switch
.end method

.method static panelFor(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    if-nez p0, :cond_0

    .line 21
    const-string v0, ""

    goto :goto_0

    :cond_0
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const-string v2, "bluetooth"

    const-string v3, "internet"

    const-string v4, "modes"

    const-string v5, "flashlight"

    const/4 v6, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const/16 v6, 0x8

    goto :goto_1

    :sswitch_1
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v6, 0x7

    goto :goto_1

    :sswitch_2
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v6, 0x6

    goto :goto_1

    :sswitch_3
    const-string v1, "wifi"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    const/4 v6, 0x5

    goto :goto_1

    :sswitch_4
    const-string v1, "cell"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_1

    :cond_5
    const/4 v6, 0x4

    goto :goto_1

    :sswitch_5
    const-string v1, "dnd"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_1

    :cond_6
    const/4 v6, 0x3

    goto :goto_1

    :sswitch_6
    const-string v1, "bt"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_1

    :cond_7
    const/4 v6, 0x2

    goto :goto_1

    :sswitch_7
    const-string v1, "cellular"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_1

    :cond_8
    const/4 v6, 0x1

    goto :goto_1

    :sswitch_8
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_1

    :cond_9
    const/4 v6, 0x0

    :goto_1
    packed-switch v6, :pswitch_data_0

    .line 26
    invoke-static {p1}, Ldev/oos/nativepanels/CombinedTileClicks;->oplusTogglePanel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_0
    return-object v2

    :pswitch_1
    return-object v3

    .line 24
    :pswitch_2
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 25
    invoke-virtual {v5, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_a

    return-object v5

    :cond_a
    return-object v4

    :cond_b
    invoke-static {p1}, Ldev/oos/nativepanels/CombinedTileClicks;->oplusTogglePanel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x468444da -> :sswitch_8
        -0x36a22696 -> :sswitch_7
        0xc52 -> :sswitch_6
        0x1851a -> :sswitch_5
        0x2e8962 -> :sswitch_4
        0x37af15 -> :sswitch_3
        0x633fb30 -> :sswitch_2
        0x21ffc741 -> :sswitch_1
        0x755ac2ae -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static recorderAction(ZZIZ)Ldev/oos/nativepanels/CombinedTileClicks$Action;
    .locals 0

    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p0, :cond_1

    .line 57
    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->TOGGLE_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0

    :cond_1
    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->DETAIL_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0

    .line 56
    :cond_2
    :goto_0
    sget-object p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0
.end method

.method static recorderBackend(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 50
    invoke-static {p0}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderSpec(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "screenrecord"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const-string p0, "com.oplus.systemui.qs.tiles.ScreenRecorderTile"

    .line 51
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    goto :goto_0

    :cond_0
    const-string p0, "com.android.systemui.qs.external.CustomTile"

    .line 52
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method static recorderSpec(Ljava/lang/String;)Z
    .locals 4

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    .line 39
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "custom(com.oplus.screenrecorder/.floatwindow.services.QuickPanelService)"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_1
    const-string v1, "custom(com.coloros.screenrecorder/com.coloros.screenrecorder.services.QuickPanelService)"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_2
    const-string v1, "custom(com.oplus.screenrecorder/com.oplus.screenrecorder.floatwindow.services.QuickPanelService)"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_3
    const-string v1, "screenrecord"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    move v3, v2

    goto :goto_0

    :sswitch_4
    const-string v1, "custom(com.coloros.screenrecorder/.services.QuickPanelService)"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto :goto_0

    :cond_5
    move v3, v0

    :goto_0
    packed-switch v3, :pswitch_data_0

    return v0

    :pswitch_0
    return v2

    :sswitch_data_0
    .sparse-switch
        -0x5ea494b9 -> :sswitch_4
        -0x3002d443 -> :sswitch_3
        -0x23c9f3dd -> :sswitch_2
        0x36163a45 -> :sswitch_1
        0x47af52a7 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method static rotationDrawable(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x2

    if-ne p0, v0, :cond_0

    .line 68
    const-string p0, "qs_auto_rotate_icon_on"

    return-object p0

    :cond_0
    const-string p0, "qs_auto_rotate_icon_off"

    return-object p0
.end method
