.class final Ldev/oos/nativepanels/CombinedMedia;
.super Ljava/lang/Object;
.source "CombinedMedia.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/CombinedMedia$Feed;,
        Ldev/oos/nativepanels/CombinedMedia$Scenes;
    }
.end annotation


# static fields
.field private static final MEDIA:Ljava/lang/String; = "com.android.systemui.media."


# instance fields
.field private add:Ljava/lang/reflect/Method;

.field private addListener:Ljava/lang/reflect/Method;

.field private final entries:Ldev/oos/nativepanels/MediaEntryBridge;

.field private filter:Ljava/lang/Object;

.field private getEntries:Ljava/lang/reflect/Method;

.field private getId:Ljava/lang/reflect/Method;

.field private getState:Ljava/lang/reflect/Method;

.field private getToken:Ljava/lang/reflect/Method;

.field private getValue:Ljava/lang/reflect/Method;

.field private hasActive:Ljava/lang/reflect/Method;

.field private hasAny:Ljava/lang/reflect/Method;

.field private installed:Z

.field private isPlaying:Ljava/lang/reflect/Method;

.field private isSwipedAway:Ljava/lang/reflect/Method;

.field private final layout:Ldev/oos/nativepanels/ShadeLayout;

.field private listener:Ljava/lang/Object;

.field private listenerType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private listening:Z

.field private final main:Landroid/os/Handler;

.field private model:Ljava/lang/Object;

.field private playerEvents:Ldev/oos/nativepanels/MediaPlayerEvents;

.field private published:Ljava/lang/Object;

.field private final refresh:Ljava/lang/Runnable;

.field private remove:Ljava/lang/reflect/Method;

.field private removeListener:Ljava/lang/reflect/Method;

.field private rendered:Z

.field private volatile repository:Ljava/lang/Object;

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field private setState:Ljava/lang/reflect/Method;

.field private final store:Ldev/oos/nativepanels/MediaEntryBridge$Store;

.field private userEntries:Ljava/lang/reflect/Field;


# direct methods
.method public static synthetic $r8$lambda$3nwZ3YyxYxMNTJpjpFrWEZ-SetE(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->lambda$install$5()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$BiUeyjylZOH5Tnsz5FvSb36VdNM(Ldev/oos/nativepanels/CombinedMedia;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p18}, Ldev/oos/nativepanels/CombinedMedia;->lambda$install$2(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Dvk7OoA4jaEwv1CEcoM99c4uTOI(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->lambda$install$4()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Jn8sEoC-96P9GfS-GqevRHGbQkI(Ldev/oos/nativepanels/CombinedMedia;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedMedia;->lambda$start$8(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic $r8$lambda$Yi7HzVsB5XwTzlmdEeRG31VBPPs(Ldev/oos/nativepanels/CombinedMedia;Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Constructor;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p8}, Ldev/oos/nativepanels/CombinedMedia;->lambda$installTransportGlyph$7(Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Constructor;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$buzI3fWOdxKcgCs58KCDx8J7T4U(Ldev/oos/nativepanels/CombinedMedia;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedMedia;->lambda$start$9(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$hopUe2N5KW1tIT96WBFiJwunQvo(Ldev/oos/nativepanels/CombinedMedia;ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/CombinedMedia;->lambda$install$3(ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$pAwce3UWTxX4QXVZ9zHorqLvuYg(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->playerEventOwner()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$vDATKyaGl2dP9Bv8khBWKABaMsw(Ldev/oos/nativepanels/CombinedMedia;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->refresh()V

    return-void
.end method

.method static bridge synthetic -$$Nest$fgetadd(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->add:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetgetEntries(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->getEntries:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetgetValue(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->getValue:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetisSwipedAway(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->isSwipedAway:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetremove(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->remove:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetrepository(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->repository:Ljava/lang/Object;

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;)V
    .locals 2

    .line 53
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->main:Landroid/os/Handler;

    .line 21
    new-instance v0, Ldev/oos/nativepanels/MediaEntryBridge;

    invoke-direct {v0}, Ldev/oos/nativepanels/MediaEntryBridge;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->entries:Ldev/oos/nativepanels/MediaEntryBridge;

    .line 45
    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda9;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda9;-><init>(Ldev/oos/nativepanels/CombinedMedia;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->refresh:Ljava/lang/Runnable;

    .line 46
    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$1;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/CombinedMedia$1;-><init>(Ldev/oos/nativepanels/CombinedMedia;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->store:Ldev/oos/nativepanels/MediaEntryBridge$Store;

    .line 53
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    return-void
.end method

.method static canSupply(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    if-eqz p0, :cond_1

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method private installTransportGlyph(Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v1, p0

    .line 207
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.media.controls.shared.model.MediaAction"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 208
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.media.remedia.domain.model.MediaActionModel$Action"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 209
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.common.shared.model.Icon"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 210
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.common.shared.model.ContentDescription"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 211
    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel"

    invoke-virtual {v4, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 212
    iget-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "com.android.systemui.media.remedia.shared.model.MediaSessionState"

    invoke-virtual {v6, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 213
    iget-object v7, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "kotlin.jvm.functions.Function0"

    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    .line 214
    iget-object v8, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const/4 v9, 0x2

    new-array v10, v9, [Ljava/lang/Class;

    const/4 v11, 0x0

    aput-object v0, v10, v11

    const-class v12, Ljava/lang/Integer;

    const/4 v13, 0x1

    aput-object v12, v10, v13

    .line 215
    const-string v12, "getMediaActionModel"

    invoke-virtual {v8, v12, v10}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 216
    const-string v10, "getMediaActionEx"

    new-array v12, v11, [Ljava/lang/Class;

    invoke-virtual {v0, v10, v12}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 217
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v10

    new-array v12, v11, [Ljava/lang/Class;

    const-string v14, "getIcon"

    invoke-virtual {v10, v14, v12}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 218
    new-array v12, v11, [Ljava/lang/Class;

    invoke-virtual {v5, v14, v12}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    const/16 v15, 0x8

    .line 219
    new-array v15, v15, [Ljava/lang/Class;

    move/from16 v16, v13

    iget-object v13, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    move/from16 v17, v9

    const-string v9, "com.android.compose.animation.scene.ContentScope"

    .line 220
    invoke-virtual {v13, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v15, v11

    aput-object v4, v15, v16

    sget-object v9, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v9, v15, v17

    sget-object v9, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const/4 v13, 0x3

    aput-object v9, v15, v13

    iget-object v9, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v13, "kotlin.jvm.functions.Function1"

    .line 221
    invoke-virtual {v9, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const/4 v13, 0x4

    aput-object v9, v15, v13

    iget-object v9, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v13, "androidx.compose.ui.Modifier"

    invoke-virtual {v9, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const/4 v13, 0x5

    aput-object v9, v15, v13

    const/4 v9, 0x6

    aput-object p2, v15, v9

    const/4 v9, 0x7

    sget-object v13, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v13, v15, v9

    .line 219
    const-string v9, "PlayPauseAction-Y0xEhic"

    move-object/from16 v13, p1

    invoke-virtual {v13, v9, v15}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v13

    .line 222
    new-array v9, v11, [Ljava/lang/Class;

    invoke-virtual {v4, v14, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v14

    const-string v9, "getState"

    new-array v15, v11, [Ljava/lang/Class;

    invoke-virtual {v4, v9, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v15

    .line 223
    const-string v9, "getOnClick"

    move-object/from16 v18, v0

    new-array v0, v11, [Ljava/lang/Class;

    invoke-virtual {v4, v9, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const-string v9, "getContentDescription"

    move-object/from16 p1, v0

    new-array v0, v11, [Ljava/lang/Class;

    invoke-virtual {v2, v9, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v9, 0x3

    .line 224
    new-array v9, v9, [Ljava/lang/Class;

    aput-object v6, v9, v11

    aput-object v2, v9, v16

    aput-object v7, v9, v17

    const-string v2, "copy"

    invoke-virtual {v4, v2, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 225
    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "com.android.systemui.common.shared.model.Icon$Resource"

    invoke-virtual {v4, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    move/from16 v6, v17

    new-array v6, v6, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v6, v11

    aput-object v3, v6, v16

    .line 226
    invoke-virtual {v4, v6}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    .line 227
    new-instance v4, Ljava/util/WeakHashMap;

    invoke-direct {v4}, Ljava/util/WeakHashMap;-><init>()V

    invoke-static {v4}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v4

    .line 228
    iget-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v6, v6, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v6, v8}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    const-string v7, "native-panels:media-action-source"

    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v11

    move-object v8, v4

    new-instance v4, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;

    move-object v7, v10

    move-object v9, v12

    move-object/from16 v6, v18

    invoke-direct/range {v4 .. v9}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;-><init>(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Method;)V

    invoke-interface {v11, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 238
    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v4, v13}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    const-string v5, "native-panels:qs-transport-glyph"

    invoke-interface {v4, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v9

    move-object v5, v0

    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda4;

    move-object v6, v2

    move-object v4, v3

    move-object v3, v8

    move-object v2, v14

    move-object v7, v15

    move-object/from16 v8, p1

    invoke-direct/range {v0 .. v8}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/CombinedMedia;Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Constructor;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    invoke-interface {v9, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method static isOosTransportContainer(Ljava/lang/String;)Z
    .locals 1

    .line 265
    const-string v0, "qs_media_container_action_play"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "qs_media_container_action_pause"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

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

.method static synthetic lambda$install$0(Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 135
    invoke-virtual {p6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "hashCode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1
    const-string v1, "invoke"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_2
    const-string v1, "equals"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    move v4, v2

    goto :goto_0

    :sswitch_3
    const-string v1, "toString"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    move v4, v3

    :goto_0
    packed-switch v4, :pswitch_data_0

    .line 140
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual {p6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 138
    :pswitch_0
    invoke-static {p5}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 136
    :pswitch_1
    aget-object p5, p7, v3

    new-array p6, v3, [Ljava/lang/Object;

    invoke-virtual {p3, p4, p6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Float;

    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    move-result p3

    invoke-static {p1, p2, p3}, Ldev/oos/nativepanels/CombinedMedia;->mediaHeight(FFF)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p5, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 137
    :pswitch_2
    aget-object p0, p7, v3

    if-ne p5, p0, :cond_4

    goto :goto_1

    :cond_4
    move v2, v3

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 139
    :pswitch_3
    const-string p0, "QS compressed media height"

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x69e9ad94 -> :sswitch_3
        -0x4d378041 -> :sswitch_2
        -0x468dbb88 -> :sswitch_1
        0x8cdac1b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static synthetic lambda$install$1(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 148
    invoke-virtual/range {p11 .. p11}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "hashCode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1
    const-string v1, "invoke"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_2
    const-string v1, "equals"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    move v4, v2

    goto :goto_0

    :sswitch_3
    const-string v1, "toString"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    move v4, v3

    :goto_0
    packed-switch v4, :pswitch_data_0

    .line 157
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual/range {p11 .. p11}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 155
    :pswitch_0
    invoke-static/range {p10 .. p10}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 150
    :pswitch_1
    aget-object v9, p12, v2

    .line 151
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/16 v0, 0x40

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    const/4 v6, 0x0

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    filled-new-array/range {v0 .. v11}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x0

    .line 150
    invoke-virtual {p0, p2, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-object p9

    .line 154
    :pswitch_2
    aget-object p0, p12, v3

    move-object/from16 p1, p10

    if-ne p1, p0, :cond_4

    goto :goto_1

    :cond_4
    move v2, v3

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 156
    :pswitch_3
    const-string p0, "SystemUI media carousel"

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x69e9ad94 -> :sswitch_3
        -0x4d378041 -> :sswitch_2
        -0x468dbb88 -> :sswitch_1
        0x8cdac1b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private synthetic lambda$install$2(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 24
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p17

    move-object/from16 v2, p18

    const/16 v3, 0xa

    .line 112
    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    .line 113
    iget-object v4, v0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v4, v3}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v4

    if-nez v4, :cond_0

    invoke-interface {v2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    .line 114
    :cond_0
    invoke-direct {v0}, Ldev/oos/nativepanels/CombinedMedia;->scenes()Ldev/oos/nativepanels/CombinedMedia$Scenes;

    move-result-object v4

    .line 115
    sget-object v5, Ldev/oos/nativepanels/CombinedMedia$Scenes;->LEGACY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    if-ne v4, v5, :cond_1

    invoke-interface {v2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_1
    const/16 v5, 0x8

    .line 116
    invoke-interface {v2, v5}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v14

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object/from16 v7, p1

    if-ne v14, v7, :cond_2

    move v7, v5

    goto :goto_0

    :cond_2
    move v7, v6

    :goto_0
    const v8, 0x14c1d74

    .line 119
    invoke-virtual {v4}, Ldev/oos/nativepanels/CombinedMedia$Scenes;->ordinal()I

    move-result v9

    add-int/2addr v9, v8

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v9, p2

    invoke-virtual {v9, v3, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    :try_start_0
    invoke-virtual {v4, v7}, Ldev/oos/nativepanels/CombinedMedia$Scenes;->visible(Z)Z

    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    const/4 v8, 0x0

    if-nez v7, :cond_3

    .line 162
    new-array v0, v6, [Ljava/lang/Object;

    invoke-virtual {v1, v3, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-object v8

    :cond_3
    const/4 v7, 0x2

    .line 122
    :try_start_1
    invoke-interface {v2, v7}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_4

    move-object/from16 v7, p3

    goto :goto_1

    :cond_4
    invoke-interface {v2, v7}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v7

    :goto_1
    const/4 v9, 0x3

    .line 123
    invoke-interface {v2, v9}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v9

    const/4 v10, 0x4

    invoke-interface {v2, v10}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v10

    const/4 v11, 0x5

    invoke-interface {v2, v11}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v11

    const/4 v12, 0x6

    invoke-interface {v2, v12}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v12

    const/4 v13, 0x7

    .line 124
    invoke-interface {v2, v13}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v13

    const/16 v15, 0x9

    invoke-interface {v2, v15}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v15

    .line 125
    iput-boolean v5, v0, Ldev/oos/nativepanels/CombinedMedia;->rendered:Z

    .line 126
    sget-object v5, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EXPANDED_ONLY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    if-ne v4, v5, :cond_5

    .line 130
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v2, 0x40

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    const/4 v4, 0x0

    move-object/from16 p15, v0

    move-object/from16 p16, v2

    move-object/from16 p14, v3

    move-object/from16 p11, v4

    move-object/from16 p9, v7

    move-object/from16 p5, v9

    move-object/from16 p6, v10

    move-object/from16 p8, v11

    move-object/from16 p7, v12

    move-object/from16 p10, v13

    move-object/from16 p12, v14

    move-object/from16 p13, v15

    :try_start_2
    filled-new-array/range {p5 .. p16}, [Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object/from16 v7, p4

    .line 129
    :try_start_3
    invoke-virtual {v7, v8, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 162
    new-array v0, v6, [Ljava/lang/Object;

    invoke-virtual {v1, v3, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-object v8

    :catchall_0
    move-exception v0

    move-object/from16 v3, p14

    goto/16 :goto_4

    :cond_5
    move-object/from16 v5, p5

    move-object v4, v7

    move-object/from16 v7, p4

    if-ne v10, v5, :cond_6

    .line 134
    :try_start_4
    iget-object v5, v0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v5, v5, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move/from16 v23, v6

    const/4 v6, 0x1

    :try_start_5
    new-array v8, v6, [Ljava/lang/Class;

    aput-object p6, v8, v23

    new-instance v16, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;

    move-object/from16 v17, p7

    move/from16 v18, p8

    move/from16 v19, p9

    move-object/from16 v20, p10

    move-object/from16 v21, v15

    invoke-direct/range {v16 .. v21}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda5;-><init>(Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/Object;)V

    move-object/from16 v6, v16

    move-object/from16 v15, v21

    invoke-static {v5, v8, v6}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v5

    .line 142
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v5, p11

    const/4 v6, 0x0

    invoke-virtual {v5, v6, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    goto :goto_2

    :catchall_1
    move-exception v0

    move/from16 v23, v6

    goto/16 :goto_3

    :cond_6
    move/from16 v23, v6

    move-object v6, v8

    .line 147
    :goto_2
    iget-object v0, v0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    const/4 v5, 0x1

    new-array v8, v5, [Ljava/lang/Class;

    aput-object p12, v8, v23

    move-object v5, v6

    new-instance v6, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda6;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    move-object/from16 v16, p13

    move-object v1, v5

    move-object v5, v8

    move-object v8, v9

    move-object v9, v10

    move-object v10, v12

    move-object/from16 v12, p3

    :try_start_6
    invoke-direct/range {v6 .. v16}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda6;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v5, v6}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v0

    const v5, 0x14c1d76

    .line 159
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v22, 0x1

    invoke-static/range {v22 .. v22}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    const/16 v7, 0x36

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array {v5, v6, v0, v3, v7}, [Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v5, p14

    invoke-virtual {v5, v1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    const/4 v5, 0x0

    .line 160
    :try_start_7
    invoke-interface {v2, v5}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v7, p16

    filled-new-array {v7, v4, v0, v3, v6}, [Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v4, p15

    invoke-virtual {v4, v2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 162
    new-array v0, v5, [Ljava/lang/Object;

    move-object/from16 v2, p17

    invoke-virtual {v2, v3, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :catchall_2
    move-exception v0

    move-object/from16 v2, p17

    goto :goto_5

    :catchall_3
    move-exception v0

    move-object/from16 v2, p17

    const/4 v5, 0x0

    goto :goto_5

    :catchall_4
    move-exception v0

    :goto_3
    move-object v2, v1

    move/from16 v5, v23

    goto :goto_5

    :catchall_5
    move-exception v0

    :goto_4
    move-object v2, v1

    move v5, v6

    :goto_5
    new-array v1, v5, [Ljava/lang/Object;

    invoke-virtual {v2, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    throw v0
.end method

.method private synthetic lambda$install$3(ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 167
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->model:Ljava/lang/Object;

    if-eq v0, v1, :cond_0

    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 168
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->scenes()Ldev/oos/nativepanels/CombinedMedia$Scenes;

    move-result-object p0

    .line 169
    sget-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->LEGACY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    if-ne p0, v0, :cond_1

    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 170
    :cond_1
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/CombinedMedia$Scenes;->visible(Z)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$4()Ljava/lang/Object;
    .locals 0

    .line 183
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->repository:Ljava/lang/Object;

    return-object p0
.end method

.method private synthetic lambda$install$5()Ljava/lang/Object;
    .locals 0

    .line 185
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->repository:Ljava/lang/Object;

    return-object p0
.end method

.method static synthetic lambda$installTransportGlyph$6(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 229
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 230
    invoke-virtual {p0, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x0

    .line 231
    invoke-interface {p5, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p5

    new-array v1, p0, [Ljava/lang/Object;

    invoke-virtual {p1, p5, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 232
    :cond_0
    new-array p5, p0, [Ljava/lang/Object;

    invoke-virtual {p2, p1, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/drawable/Icon;

    :goto_0
    if-eqz p1, :cond_1

    .line 233
    invoke-virtual {p1}, Landroid/graphics/drawable/Icon;->getType()I

    move-result p2

    const/4 p5, 0x2

    if-ne p2, p5, :cond_1

    .line 234
    new-array p0, p0, [Ljava/lang/Object;

    invoke-virtual {p4, v0, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p3, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object v0
.end method

.method private synthetic lambda$installTransportGlyph$7(Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Constructor;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x1

    .line 239
    invoke-interface {p8, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {p1, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 240
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/graphics/drawable/Icon;

    if-nez p2, :cond_0

    .line 241
    invoke-interface {p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 242
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    const/4 v3, 0x6

    invoke-interface {p8, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v3}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    if-nez p0, :cond_1

    .line 243
    invoke-interface {p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 244
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p0

    .line 245
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    .line 246
    invoke-virtual {p2}, Landroid/graphics/drawable/Icon;->getResPackage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-interface {p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 247
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    .line 249
    :try_start_0
    invoke-virtual {p2}, Landroid/graphics/drawable/Icon;->getResId()I

    move-result p2

    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object p2
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 251
    invoke-static {p2}, Ldev/oos/nativepanels/CombinedMedia;->isOosTransportContainer(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_3

    invoke-interface {p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 254
    :cond_3
    const-string p2, "ic_media_play_button"

    const-string v4, "drawable"

    invoke-virtual {p0, p2, v4, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    if-nez p0, :cond_4

    .line 255
    invoke-interface {p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 256
    :cond_4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    new-array p2, v2, [Ljava/lang/Object;

    invoke-virtual {p4, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    filled-new-array {p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p3, p0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 257
    invoke-interface {p8}, Lio/github/libxposed/api/XposedInterface$Chain;->getArgs()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object p1

    .line 258
    new-array p2, v2, [Ljava/lang/Object;

    invoke-virtual {p6, v1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    new-array p3, v2, [Ljava/lang/Object;

    invoke-virtual {p7, v1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    filled-new-array {p2, p0, p3}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p5, v1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    aput-object p0, p1, v0

    const/4 p0, 0x7

    .line 259
    aget-object p2, p1, p0

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, -0x39

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, p1, p0

    .line 260
    invoke-interface {p8, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 250
    :catch_0
    invoke-interface {p8}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$start$8(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)V
    .locals 0

    .line 311
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedMedia;->sourceChanged(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method private synthetic lambda$start$9(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 304
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "onMediaDataLoaded"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1
    const-string v1, "onMediaDataRemoved"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_2
    const-string v1, "hashCode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_3
    const-string v1, "equals"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    move v4, v2

    goto :goto_0

    :sswitch_4
    const-string v1, "toString"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    move v4, v3

    :goto_0
    const/4 v0, 0x0

    packed-switch v4, :pswitch_data_0

    return-object v0

    .line 309
    :pswitch_0
    invoke-virtual {p3}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [Ljava/lang/Object;

    .line 310
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->main:Landroid/os/Handler;

    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v2

    if-ne v1, v2, :cond_5

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedMedia;->sourceChanged(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_1

    .line 311
    :cond_5
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->main:Landroid/os/Handler;

    new-instance v2, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda7;

    invoke-direct {v2, p0, p1, p2, p3}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/CombinedMedia;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_1
    return-object v0

    .line 306
    :pswitch_1
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 305
    :pswitch_2
    aget-object p0, p3, v3

    if-ne p1, p0, :cond_6

    goto :goto_2

    :cond_6
    move v2, v3

    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 307
    :pswitch_3
    const-string p0, "Native panels media listener"

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x69e9ad94 -> :sswitch_4
        -0x4d378041 -> :sswitch_3
        0x8cdac1b -> :sswitch_2
        0x759382d1 -> :sswitch_1
        0x7e363374 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private mediaEntry(Ljava/lang/Object;)Ldev/oos/nativepanels/MediaEntryBridge$Entry;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 338
    new-instance v0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->getId:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedMedia;->getToken:Ljava/lang/reflect/Method;

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v3, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->isPlaying:Ljava/lang/reflect/Method;

    new-array v2, v2, [Ljava/lang/Object;

    .line 339
    invoke-virtual {p0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v4, p0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p0

    invoke-direct {v0, p1, v1, v3, p0}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    return-object v0
.end method

.method static mediaHeight(FFF)F
    .locals 2

    .line 269
    invoke-static {p2}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    move-result p2

    invoke-static {v1, p2}, Ljava/lang/Math;->max(FF)F

    move-result v1

    :cond_0
    sub-float/2addr p1, p0

    mul-float/2addr p1, v1

    add-float/2addr p0, p1

    return p0
.end method

.method private playerEventOwner()Ljava/lang/Object;
    .locals 4

    .line 332
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->installed:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->playerEvents:Ldev/oos/nativepanels/MediaPlayerEvents;

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget v0, v0, Ldev/oos/nativepanels/CombinedQs;->status:I

    sget v2, Ldev/oos/nativepanels/R$string;->combined_selected:I

    if-eq v0, v2, :cond_0

    goto :goto_0

    .line 333
    :cond_0
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->playerEvents:Ldev/oos/nativepanels/MediaPlayerEvents;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "providesMediaDataManagerProvider"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/MediaPlayerEvents;->playerManager(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception v0

    .line 334
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-object v1
.end method

.method private refresh()V
    .locals 2

    .line 324
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->listening:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->filter:Ljava/lang/Object;

    if-nez v0, :cond_0

    goto :goto_0

    .line 325
    :cond_0
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->entries:Ldev/oos/nativepanels/MediaEntryBridge;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->store:Ldev/oos/nativepanels/MediaEntryBridge$Store;

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/MediaEntryBridge;->refresh(Ldev/oos/nativepanels/MediaEntryBridge$Store;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 326
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private scenes()Ldev/oos/nativepanels/CombinedMedia$Scenes;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 274
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->getState:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->published:Ljava/lang/Object;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/CombinedMedia$Feed;

    if-nez v0, :cond_0

    .line 275
    sget-object p0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->LEGACY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    return-object p0

    .line 276
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->hasAny:Ljava/lang/reflect/Method;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedMedia$Feed;->-$$Nest$fgetinteractor(Ldev/oos/nativepanels/CombinedMedia$Feed;)Ljava/lang/Object;

    move-result-object v3

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    .line 277
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedMedia;->isSwipedAway:Ljava/lang/reflect/Method;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedMedia$Feed;->-$$Nest$fgetrepository(Ldev/oos/nativepanels/CombinedMedia$Feed;)Ljava/lang/Object;

    move-result-object v5

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_1

    move v4, v3

    goto :goto_0

    :cond_1
    move v4, v2

    :goto_0
    if-eqz v1, :cond_2

    if-nez v4, :cond_2

    .line 278
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->hasActive:Ljava/lang/reflect/Method;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedMedia$Feed;->-$$Nest$fgetinteractor(Ldev/oos/nativepanels/CombinedMedia$Feed;)Ljava/lang/Object;

    move-result-object v0

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_2

    move v2, v3

    .line 279
    :cond_2
    invoke-static {v1, v2, v4}, Ldev/oos/nativepanels/CombinedMedia$Scenes;->fromCards(ZZZ)Ldev/oos/nativepanels/CombinedMedia$Scenes;

    move-result-object p0

    return-object p0
.end method

.method private sourceChanged(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 2

    .line 343
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->listening:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->listener:Ljava/lang/Object;

    if-eq v0, p1, :cond_0

    goto :goto_1

    .line 345
    :cond_0
    :try_start_0
    const-string p1, "onMediaDataLoaded"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 p2, 0x0

    if-eqz p1, :cond_1

    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->entries:Ldev/oos/nativepanels/MediaEntryBridge;

    aget-object p2, p3, p2

    const/4 v0, 0x1

    aget-object v0, p3, v0

    const/4 v1, 0x2

    aget-object p3, p3, v1

    invoke-direct {p0, p3}, Ldev/oos/nativepanels/CombinedMedia;->mediaEntry(Ljava/lang/Object;)Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    move-result-object p3

    invoke-virtual {p1, p2, v0, p3}, Ldev/oos/nativepanels/MediaEntryBridge;->loaded(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaEntryBridge$Entry;)V

    goto :goto_0

    .line 346
    :cond_1
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->entries:Ldev/oos/nativepanels/MediaEntryBridge;

    aget-object p2, p3, p2

    invoke-virtual {p1, p2}, Ldev/oos/nativepanels/MediaEntryBridge;->removed(Ljava/lang/Object;)V

    .line 347
    :goto_0
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->main:Landroid/os/Handler;

    iget-object p2, p0, Ldev/oos/nativepanels/CombinedMedia;->refresh:Ljava/lang/Runnable;

    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 348
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->main:Landroid/os/Handler;

    iget-object p2, p0, Ldev/oos/nativepanels/CombinedMedia;->refresh:Ljava/lang/Runnable;

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 349
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    return-void
.end method


# virtual methods
.method bind(Ljava/lang/Object;)V
    .locals 0

    .line 282
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedMedia;->stop()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->model:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-boolean p1, p0, Ldev/oos/nativepanels/CombinedMedia;->rendered:Z

    return-void
.end method

.method install(Ljava/lang/Class;)V
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 56
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel"

    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 57
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.qs.composefragment.QSFragmentComposeKt"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 58
    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "androidx.compose.ui.Modifier"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 59
    iget-object v5, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "kotlin.jvm.functions.Function0"

    invoke-virtual {v5, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 60
    iget-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "com.android.systemui.media.remedia.ui.compose.MediaKt"

    invoke-virtual {v6, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 61
    iget-object v7, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$Factory"

    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    .line 62
    iget-object v8, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    .line 63
    iget-object v9, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v10, "com.android.systemui.media.remedia.ui.compose.MediaUiBehavior"

    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    .line 64
    iget-object v10, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v11, "com.android.systemui.media.remedia.ui.compose.Media$Location"

    invoke-virtual {v10, v11}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v10

    const/16 v11, 0xc

    .line 65
    new-array v12, v11, [Ljava/lang/Class;

    const/4 v13, 0x0

    aput-object v7, v12, v13

    const/4 v14, 0x1

    aput-object v8, v12, v14

    const/4 v15, 0x2

    aput-object v9, v12, v15

    const/16 v16, 0x3

    aput-object v5, v12, v16

    const/16 v17, 0x4

    aput-object v4, v12, v17

    move/from16 v18, v11

    const/4 v11, 0x5

    aput-object v5, v12, v11

    const/16 v19, 0x6

    aput-object v5, v12, v19

    const/16 v20, 0x7

    aput-object v10, v12, v20

    const/16 v21, 0x8

    aput-object v5, v12, v21

    const/16 v22, 0x9

    aput-object v2, v12, v22

    sget-object v23, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v24, 0xa

    aput-object v23, v12, v24

    sget-object v23, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v25, 0xb

    aput-object v23, v12, v25

    move/from16 v23, v11

    const-string v11, "Media"

    invoke-virtual {v6, v11, v12}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v11

    const/16 v12, 0xd

    .line 67
    new-array v12, v12, [Ljava/lang/Class;

    move/from16 v26, v15

    iget-object v15, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    move/from16 v27, v13

    const-string v13, "com.android.compose.animation.scene.ContentScope"

    invoke-virtual {v15, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v15

    aput-object v15, v12, v27

    iget-object v15, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    move/from16 v28, v14

    const-string v14, "com.android.systemui.media.controls.ui.view.MediaHost"

    .line 68
    invoke-virtual {v15, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v14

    aput-object v14, v12, v28

    aput-object v4, v12, v26

    aput-object v7, v12, v16

    aput-object v8, v12, v17

    aput-object v5, v12, v23

    aput-object v9, v12, v19

    aput-object v5, v12, v20

    aput-object v10, v12, v21

    aput-object v5, v12, v22

    aput-object v2, v12, v24

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v12, v25

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v12, v18

    .line 67
    const-string v7, "MediaObject"

    invoke-virtual {v3, v7, v12}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 70
    const-string v7, "Companion"

    invoke-virtual {v4, v7}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    const/4 v9, 0x0

    invoke-virtual {v7, v9}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 71
    iget-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "androidx.compose.runtime.SnapshotStateKt"

    invoke-virtual {v12, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    move/from16 v14, v28

    new-array v15, v14, [Ljava/lang/Class;

    const-class v14, Ljava/lang/Object;

    aput-object v14, v15, v27

    const-string v14, "mutableStateOf$default"

    invoke-virtual {v12, v14, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    .line 72
    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v12, v9, v14}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->published:Ljava/lang/Object;

    .line 73
    iget-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "androidx.compose.runtime.State"

    invoke-virtual {v12, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    move/from16 v14, v27

    new-array v15, v14, [Ljava/lang/Class;

    const-string v9, "getValue"

    invoke-virtual {v12, v9, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    iput-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->getState:Ljava/lang/reflect/Method;

    .line 74
    iget-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v15, "androidx.compose.runtime.MutableState"

    invoke-virtual {v12, v15}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    const/4 v15, 0x1

    new-array v14, v15, [Ljava/lang/Class;

    const-class v15, Ljava/lang/Object;

    aput-object v15, v14, v27

    const-string v15, "setValue"

    invoke-virtual {v12, v15, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    iput-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->setState:Ljava/lang/reflect/Method;

    .line 75
    iget-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "kotlinx.coroutines.flow.StateFlow"

    invoke-virtual {v12, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    move/from16 v14, v27

    new-array v15, v14, [Ljava/lang/Class;

    invoke-virtual {v12, v9, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    iput-object v9, v1, Ldev/oos/nativepanels/CombinedMedia;->getValue:Ljava/lang/reflect/Method;

    .line 76
    iget-object v9, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v12, "com.android.systemui.media.controls.shared.model.MediaData"

    invoke-virtual {v9, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    .line 77
    iget-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl"

    invoke-virtual {v12, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    .line 78
    iget-object v14, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v15, "com.android.internal.logging.InstanceId"

    invoke-virtual {v14, v15}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v14

    .line 79
    const-string v15, "isSwipedAway"

    move-object/from16 v20, v0

    move-object/from16 v19, v4

    const/4 v4, 0x0

    new-array v0, v4, [Ljava/lang/Class;

    invoke-virtual {v12, v15, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->isSwipedAway:Ljava/lang/reflect/Method;

    .line 80
    const-string v0, "getCurrentUserEntries"

    new-array v15, v4, [Ljava/lang/Class;

    invoke-virtual {v12, v0, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->getEntries:Ljava/lang/reflect/Method;

    .line 81
    const-string v0, "getInstanceId"

    new-array v15, v4, [Ljava/lang/Class;

    invoke-virtual {v9, v0, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->getId:Ljava/lang/reflect/Method;

    .line 82
    const-string v0, "getToken"

    new-array v15, v4, [Ljava/lang/Class;

    invoke-virtual {v9, v0, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->getToken:Ljava/lang/reflect/Method;

    .line 83
    const-string v0, "isPlaying"

    new-array v15, v4, [Ljava/lang/Class;

    invoke-virtual {v9, v0, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->isPlaying:Ljava/lang/reflect/Method;

    .line 84
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v15, "com.android.systemui.media.remedia.domain.interactor.MediaInteractor"

    invoke-virtual {v0, v15}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 85
    const-string v15, "getHasActiveMedia"

    move-object/from16 v21, v6

    new-array v6, v4, [Ljava/lang/Class;

    invoke-virtual {v0, v15, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->hasActive:Ljava/lang/reflect/Method;

    .line 86
    const-string v6, "getHasAnyMedia"

    new-array v15, v4, [Ljava/lang/Class;

    invoke-virtual {v0, v6, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->hasAny:Ljava/lang/reflect/Method;

    const/4 v15, 0x1

    .line 87
    new-array v0, v15, [Ljava/lang/Class;

    aput-object v9, v0, v4

    const-string v6, "addCurrentUserMediaEntry"

    invoke-virtual {v12, v6, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->add:Ljava/lang/reflect/Method;

    move/from16 v0, v26

    .line 88
    new-array v6, v0, [Ljava/lang/Class;

    aput-object v14, v6, v4

    aput-object v9, v6, v15

    const-string v0, "removeCurrentUserMediaEntry"

    invoke-virtual {v12, v0, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->remove:Ljava/lang/reflect/Method;

    .line 89
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 90
    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "com.android.compose.animation.scene.ElementKey"

    invoke-virtual {v4, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 91
    iget-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "kotlin.jvm.functions.Function3"

    invoke-virtual {v6, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v13

    .line 92
    iget-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "kotlin.jvm.functions.Function1"

    invoke-virtual {v6, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 93
    iget-object v9, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v12, "com.android.systemui.media.remedia.ui.compose.Media$Elements"

    invoke-virtual {v9, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    .line 94
    const-string v12, "getMediaCarousel"

    const/4 v14, 0x0

    new-array v15, v14, [Ljava/lang/Class;

    invoke-virtual {v9, v12, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    const-string v15, "INSTANCE"

    invoke-virtual {v9, v15}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    move-object/from16 v22, v4

    const/4 v4, 0x0

    invoke-virtual {v9, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    new-array v4, v14, [Ljava/lang/Object;

    invoke-virtual {v12, v9, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move/from16 v9, v23

    .line 95
    new-array v12, v9, [Ljava/lang/Class;

    aput-object v22, v12, v14

    const/16 v28, 0x1

    aput-object v19, v12, v28

    const/16 v26, 0x2

    aput-object v13, v12, v26

    aput-object v2, v12, v16

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v9, v12, v17

    const-string v9, "Element"

    invoke-virtual {v0, v9, v12}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 96
    const-string v9, "SHADE"

    invoke-virtual {v10, v9}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    const/4 v10, 0x0

    invoke-virtual {v9, v10}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    .line 97
    iget-object v10, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v12, "androidx.compose.runtime.internal.ComposableLambdaKt"

    invoke-virtual {v10, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v10

    const/4 v12, 0x5

    new-array v12, v12, [Ljava/lang/Class;

    sget-object v14, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v27, 0x0

    aput-object v14, v12, v27

    sget-object v14, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/16 v28, 0x1

    aput-object v14, v12, v28

    const-class v14, Ljava/lang/Object;

    const/16 v26, 0x2

    aput-object v14, v12, v26

    aput-object v2, v12, v16

    sget-object v14, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v14, v12, v17

    .line 98
    const-string v14, "rememberComposableLambda"

    invoke-virtual {v10, v14, v12}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 99
    iget-object v12, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "kotlin.Unit"

    invoke-virtual {v12, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    invoke-virtual {v12, v15}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v12

    const/4 v14, 0x0

    invoke-virtual {v12, v14}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    .line 100
    iget-object v14, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v15, "com.android.compose.modifiers.SizeKt"

    invoke-virtual {v14, v15}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v14

    move-object/from16 v16, v0

    const/4 v15, 0x2

    new-array v0, v15, [Ljava/lang/Class;

    const/4 v15, 0x0

    aput-object v19, v0, v15

    move/from16 v27, v15

    const/4 v15, 0x1

    aput-object v6, v0, v15

    const-string v15, "height"

    invoke-virtual {v14, v15, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 101
    iget-object v14, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v15, "androidx.compose.ui.unit.Density"

    invoke-virtual {v14, v15}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v14

    move-object/from16 v17, v0

    const/4 v15, 0x1

    new-array v0, v15, [Ljava/lang/Class;

    sget-object v15, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v15, v0, v27

    const-string v15, "roundToPx-0680j_4"

    invoke-virtual {v14, v15, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    move/from16 v14, v27

    .line 102
    new-array v15, v14, [Ljava/lang/Class;

    const-string v14, "invoke"

    invoke-virtual {v5, v14, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 103
    iget-object v15, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    move-object/from16 v19, v0

    const-string v0, "com.android.systemui.media.remedia.ui.compose.Media"

    invoke-virtual {v15, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 104
    const-string v15, "COMPRESSED_HEIGHT"

    invoke-virtual {v0, v15}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v15

    move-object/from16 v22, v4

    const/4 v4, 0x0

    invoke-virtual {v15, v4}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v15

    move-object/from16 v18, v5

    .line 105
    const-string v5, "DEFAULT_HEIGHT"

    invoke-virtual {v0, v5}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v0

    .line 106
    const-string v5, "Compressed"

    invoke-virtual {v8, v5}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x1

    .line 107
    new-array v8, v5, [Ljava/lang/Class;

    sget-object v23, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v23, v8, v5

    const-string v5, "startReplaceGroup"

    invoke-virtual {v2, v5, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 108
    const-string v8, "endReplaceGroup"

    move/from16 v24, v0

    move-object/from16 v23, v4

    const/4 v4, 0x0

    new-array v0, v4, [Ljava/lang/Class;

    invoke-virtual {v2, v8, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 111
    iget-object v8, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v8, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v3}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v8, "native-panels:systemui-media"

    invoke-interface {v3, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    move-object v8, v3

    move-object v3, v5

    move-object v5, v11

    move-object/from16 v11, v18

    move-object/from16 v18, v0

    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda10;

    move-object v4, v7

    move-object/from16 v31, v8

    move-object v2, v9

    move-object/from16 v32, v14

    move v9, v15

    move-object/from16 v8, v19

    move-object/from16 v29, v20

    move-object/from16 v30, v21

    move-object v7, v6

    move-object v15, v10

    move-object v14, v12

    move-object/from16 v12, v17

    move-object/from16 v17, v22

    move-object/from16 v6, v23

    move/from16 v10, v24

    invoke-direct/range {v0 .. v18}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda10;-><init>(Ldev/oos/nativepanels/CombinedMedia;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Method;FFLjava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;)V

    move-object/from16 v8, v31

    invoke-interface {v8, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    const/4 v15, 0x2

    .line 164
    new-array v0, v15, [Ljava/lang/String;

    const-string v2, "getQqsMediaVisible"

    const/4 v14, 0x0

    aput-object v2, v0, v14

    const-string v3, "getQsMediaVisible"

    const/4 v5, 0x1

    aput-object v3, v0, v5

    move v13, v14

    :goto_0
    if-ge v13, v15, :cond_0

    aget-object v3, v0, v13

    .line 165
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    .line 166
    iget-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v6, v6, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v7, v14, [Ljava/lang/Class;

    move-object/from16 v8, v29

    invoke-virtual {v8, v3, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    invoke-virtual {v6, v7}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v9, "native-panels:"

    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v6, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v6, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda11;

    invoke-direct {v6, v1, v4}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda11;-><init>(Ldev/oos/nativepanels/CombinedMedia;Z)V

    invoke-interface {v3, v6}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    add-int/lit8 v13, v13, 0x1

    goto :goto_0

    .line 173
    :cond_0
    :try_start_0
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda13"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    new-array v3, v15, [Ljava/lang/Class;

    const-class v4, Ljava/lang/Object;

    aput-object v4, v3, v14

    const-class v4, Ljava/lang/Object;

    aput-object v4, v3, v5
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v4, v32

    .line 174
    :try_start_1
    invoke-virtual {v2, v4, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 173
    invoke-virtual {v0, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_0
    move-object/from16 v4, v32

    .line 177
    :catch_1
    :goto_1
    :try_start_2
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$$ExternalSyntheticLambda0"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    new-array v3, v14, [Ljava/lang/Class;

    .line 178
    invoke-virtual {v2, v4, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 177
    invoke-virtual {v0, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v0

    .line 178
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :goto_2
    move-object/from16 v2, p1

    move-object/from16 v3, v30

    .line 179
    :try_start_3
    invoke-direct {v1, v3, v2}, Ldev/oos/nativepanels/CombinedMedia;->installTransportGlyph(Ljava/lang/Class;Ljava/lang/Class;)V
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    move-exception v0

    .line 180
    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v4, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 181
    :goto_3
    :try_start_4
    new-instance v0, Ldev/oos/nativepanels/MediaCarouselCorners;

    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda12;

    invoke-direct {v6, v4}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda12;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-direct {v0, v6}, Ldev/oos/nativepanels/MediaCarouselCorners;-><init>(Ljava/util/function/Supplier;)V

    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v6, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0, v4, v6, v3, v2}, Ldev/oos/nativepanels/MediaCarouselCorners;->install(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/Class;)V
    :try_end_4
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_4

    :catch_4
    move-exception v0

    .line 182
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 183
    :goto_4
    :try_start_5
    new-instance v0, Ldev/oos/nativepanels/MediaMetadataText;

    new-instance v3, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda1;

    invoke-direct {v3, v1}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/CombinedMedia;)V

    invoke-direct {v0, v3}, Ldev/oos/nativepanels/MediaMetadataText;-><init>(Ljava/util/function/Supplier;)V

    iget-object v3, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/MediaMetadataText;->install(Ldev/oos/nativepanels/PanelRuntime;)V
    :try_end_5
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_5

    :catch_5
    move-exception v0

    .line 184
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v3, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 185
    :goto_5
    :try_start_6
    new-instance v0, Ldev/oos/nativepanels/MediaAppIcons;

    new-instance v3, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda2;

    invoke-direct {v3, v1}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/CombinedMedia;)V

    invoke-direct {v0, v3}, Ldev/oos/nativepanels/MediaAppIcons;-><init>(Ljava/util/function/Supplier;)V

    iget-object v3, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0, v3, v4, v2}, Ldev/oos/nativepanels/MediaAppIcons;->install(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;)V
    :try_end_6
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_6

    :catch_6
    move-exception v0

    .line 186
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 188
    :goto_6
    :try_start_7
    new-instance v0, Ldev/oos/nativepanels/MediaPlayerEvents;

    new-instance v2, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda3;

    invoke-direct {v2, v1}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/CombinedMedia;)V

    invoke-direct {v0, v2}, Ldev/oos/nativepanels/MediaPlayerEvents;-><init>(Ljava/util/function/Supplier;)V

    .line 189
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/MediaPlayerEvents;->install(Ldev/oos/nativepanels/PanelRuntime;)V

    .line 190
    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->playerEvents:Ldev/oos/nativepanels/MediaPlayerEvents;
    :try_end_7
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_7 .. :try_end_7} :catch_7

    goto :goto_7

    :catch_7
    move-exception v0

    .line 191
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 195
    :goto_7
    :try_start_8
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataFilterImpl"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 196
    const-string v2, "userEntries"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->userEntries:Ljava/lang/reflect/Field;

    .line 197
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.media.controls.domain.pipeline.MediaDataManager$Listener"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    iput-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->listenerType:Ljava/lang/Class;

    .line 198
    const-string v3, "addListener"

    new-array v4, v5, [Ljava/lang/Class;

    aput-object v2, v4, v14

    invoke-virtual {v0, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->addListener:Ljava/lang/reflect/Method;

    .line 199
    const-string v2, "removeListener"

    new-array v3, v5, [Ljava/lang/Class;

    iget-object v4, v1, Ldev/oos/nativepanels/CombinedMedia;->listenerType:Ljava/lang/Class;

    aput-object v4, v3, v14

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/CombinedMedia;->removeListener:Ljava/lang/reflect/Method;
    :try_end_8
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_8 .. :try_end_8} :catch_8

    goto :goto_8

    :catch_8
    move-exception v0

    .line 200
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 201
    :goto_8
    iput-boolean v5, v1, Ldev/oos/nativepanels/CombinedMedia;->installed:Z

    return-void
.end method

.method onShadeLocked()V
    .locals 1

    .line 357
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->listening:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedMedia;->stop()V

    :cond_0
    return-void
.end method

.method report()Ljava/lang/String;
    .locals 3

    .line 381
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->installed:Z

    if-eqz v0, :cond_0

    .line 382
    :try_start_0
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->scenes()Ldev/oos/nativepanels/CombinedMedia$Scenes;

    move-result-object v0

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedMedia$Scenes;->name()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 384
    :catch_0
    :cond_0
    const-string v0, "unavailable"

    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "QS media: listening="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v2, p0, Ldev/oos/nativepanels/CombinedMedia;->listening:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " bridged="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->entries:Ldev/oos/nativepanels/MediaEntryBridge;

    invoke-virtual {v2}, Ldev/oos/nativepanels/MediaEntryBridge;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " nativeRendered="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-boolean p0, p0, Ldev/oos/nativepanels/CombinedMedia;->rendered:Z

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v1, " scenes="

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method start(Landroid/content/Context;)V
    .locals 6

    .line 285
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->installed:Z

    if-eqz v0, :cond_6

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->model:Ljava/lang/Object;

    if-eqz v0, :cond_6

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_1

    .line 286
    :cond_0
    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->listening:Z

    if-eqz v0, :cond_1

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->refresh()V

    return-void

    .line 288
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    const-string v0, "qs_media_controls"

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    move-result p1

    if-gtz p1, :cond_2

    goto/16 :goto_1

    .line 289
    :cond_2
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v0, "providesMediaRepositoryProvider"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->repository:Ljava/lang/Object;

    .line 290
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v0, "providesMediaDataManagerProvider"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    .line 291
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v2, "mediaDataFilter"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 292
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->userEntries:Ljava/lang/reflect/Field;

    if-eqz v2, :cond_3

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->addListener:Ljava/lang/reflect/Method;

    if-eqz v2, :cond_3

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->removeListener:Ljava/lang/reflect/Method;

    if-eqz v2, :cond_3

    .line 293
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 294
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->userEntries:Ljava/lang/reflect/Field;

    invoke-virtual {v0}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->filter:Ljava/lang/Object;

    .line 296
    :cond_3
    iput-boolean v1, p0, Ldev/oos/nativepanels/CombinedMedia;->listening:Z

    .line 297
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->filter:Ljava/lang/Object;

    const/4 v0, 0x0

    if-eqz p1, :cond_5

    .line 300
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->userEntries:Ljava/lang/reflect/Field;

    invoke-virtual {v2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 301
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedMedia;->entries:Ldev/oos/nativepanels/MediaEntryBridge;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/CombinedMedia;->mediaEntry(Ljava/lang/Object;)Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    move-result-object v2

    invoke-virtual {v3, v4, v0, v2}, Ldev/oos/nativepanels/MediaEntryBridge;->loaded(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaEntryBridge$Entry;)V

    goto :goto_0

    .line 303
    :cond_4
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    new-array v1, v1, [Ljava/lang/Class;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->listenerType:Ljava/lang/Class;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    new-instance v2, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda8;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda8;-><init>(Ldev/oos/nativepanels/CombinedMedia;)V

    invoke-static {p1, v1, v2}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->listener:Ljava/lang/Object;

    .line 316
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->addListener:Ljava/lang/reflect/Method;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->filter:Ljava/lang/Object;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    :cond_5
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedMedia;->refresh()V

    .line 319
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedMedia;->setState:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->published:Ljava/lang/Object;

    new-instance v2, Ldev/oos/nativepanels/CombinedMedia$Feed;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedMedia;->repository:Ljava/lang/Object;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedMedia;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "providesMediaInteractorProvider"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-direct {v2, v3, v4, v0}, Ldev/oos/nativepanels/CombinedMedia$Feed;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/CombinedMedia-IA;)V

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 320
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedMedia;->stop()V

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_6
    :goto_1
    return-void
.end method

.method stop()V
    .locals 4

    .line 361
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->main:Landroid/os/Handler;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->refresh:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const/4 v0, 0x0

    .line 362
    iput-boolean v0, p0, Ldev/oos/nativepanels/CombinedMedia;->listening:Z

    .line 363
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->listener:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 364
    iput-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->listener:Ljava/lang/Object;

    if-eqz v0, :cond_0

    .line 365
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->filter:Ljava/lang/Object;

    if-eqz v2, :cond_0

    .line 366
    :try_start_0
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedMedia;->removeListener:Ljava/lang/reflect/Method;

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 367
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 369
    :cond_0
    :goto_0
    iput-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->filter:Ljava/lang/Object;

    .line 370
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->published:Ljava/lang/Object;

    if-eqz v0, :cond_1

    .line 371
    :try_start_1
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->setState:Ljava/lang/reflect/Method;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    .line 372
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 374
    :cond_1
    :goto_1
    :try_start_2
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia;->entries:Ldev/oos/nativepanels/MediaEntryBridge;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->repository:Ljava/lang/Object;

    if-nez v2, :cond_2

    move-object v2, v1

    goto :goto_2

    :cond_2
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->store:Ldev/oos/nativepanels/MediaEntryBridge$Store;

    :goto_2
    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/MediaEntryBridge;->clear(Ldev/oos/nativepanels/MediaEntryBridge$Store;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_3

    :catch_2
    move-exception v0

    .line 375
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 376
    :goto_3
    iput-object v1, p0, Ldev/oos/nativepanels/CombinedMedia;->repository:Ljava/lang/Object;

    return-void
.end method
