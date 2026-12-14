.class final Ldev/oos/nativepanels/ShadeLayout;
.super Ljava/lang/Object;
.source "ShadeLayout.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/ShadeLayout$TileColorReader;
    }
.end annotation


# instance fields
.field final brightness:Ldev/oos/nativepanels/CombinedBrightness;

.field private final brightnessBox:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ldev/oos/nativepanels/ShadeDecor;",
            ">;"
        }
    .end annotation
.end field

.field final cards:Ldev/oos/nativepanels/NotificationCards;

.field private consume:Ljava/lang/reflect/Method;

.field private decor:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ldev/oos/nativepanels/ShadeDecor;",
            ">;"
        }
    .end annotation
.end field

.field private editing:Ljava/lang/reflect/Method;

.field private final headerBox:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ldev/oos/nativepanels/ShadeDecor;",
            ">;"
        }
    .end annotation
.end field

.field private headerController:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private headerSize:Ljava/lang/Object;

.field private headerSlotInstalled:Z

.field private headerTranslation:F

.field private localView:Ljava/lang/Object;

.field private lockMotion:Ldev/oos/nativepanels/LockscreenQsMotion;

.field private lockedShade:Z

.field private measuringExpanded:Z

.field private measuringStackedGrid:Z

.field final media:Ldev/oos/nativepanels/CombinedMedia;

.field private model:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

.field private open:Z

.field private qsExpansion:F

.field private readHeaderSize:Ljava/lang/reflect/Method;

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field private selected:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field shadeExpansion:F

.field final touch:Ldev/oos/nativepanels/CombinedTouch;

.field private viewAlpha:Ljava/lang/reflect/Method;

.field private viewMotion:Ljava/lang/reflect/Method;

.field private warning:Ljava/lang/String;

.field private writeHeaderSize:Ljava/lang/reflect/Method;


# direct methods
.method public static synthetic $r8$lambda$3bLARX3QUn7nPApVyRjFlYtZ184(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/ShadeLayout;->lambda$install$3(Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$5dSOJ-N5tyL4SN_vzpYdp64a49M(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$7BR2NDxfOk60Lr_5QJAPM8ij3DU(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installSlider$14(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$EEACsG3kLdh7uxdPJ5pIwIx95nQ(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$QgQfGV4hl-LVczYekZqVqMA3_C0(Ldev/oos/nativepanels/ShadeLayout;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeLayout;->lambda$new$0()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$W3dxMWe-DsSA_7-j6dYxuHAqKwM(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installHeaderSlot$9(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$aQXX9iqu6XPPHn9IkhFlEuTMCi0(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installHeaderSlot$11(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$bMBzCJJFoVScga5rB8N2z_OTTdM(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installSlider$12(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$cdGP98DFUbO1dYwsffAVWG4-Vug(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installStackedMediaSpacing$8(Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$gvNRupKNOpu6HgyqWfUxSxL8LHM(Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/BrightnessTrackPadding;Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout$TileColorReader;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p7}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installInlineButton$18(Ldev/oos/nativepanels/BrightnessTrackPadding;Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout$TileColorReader;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$qXNwNzuLmXJnyFLRUYTM_xXgJQE(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installStackedMediaSpacing$7(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$q_5ezrRd0pQwJP5j1rzshbDKJew(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$qrEMt4qMIYxKImptJbDX8rEefUY(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$installSlider$13(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$rNLjXA-3MAtPdRwjCxKf8YjaF9Q(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$rrMUcGAc6SVhn5jP5KprRx245dY(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->lambda$install$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 2

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance v0, Ldev/oos/nativepanels/NotificationCards;

    invoke-direct {v0}, Ldev/oos/nativepanels/NotificationCards;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    .line 20
    new-instance v0, Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-direct {v0}, Ldev/oos/nativepanels/NotificationStackScrim;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    .line 24
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerController:Ljava/lang/ref/WeakReference;

    .line 25
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    .line 26
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    .line 27
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    .line 30
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    .line 32
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    .line 41
    const-string v0, ""

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->warning:Ljava/lang/String;

    .line 44
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    .line 45
    new-instance v0, Ldev/oos/nativepanels/CombinedTouch;

    invoke-direct {v0, p1}, Ldev/oos/nativepanels/CombinedTouch;-><init>(Ldev/oos/nativepanels/PanelRuntime;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->touch:Ldev/oos/nativepanels/CombinedTouch;

    .line 46
    new-instance v0, Ldev/oos/nativepanels/CombinedMedia;

    invoke-direct {v0, p1, p0}, Ldev/oos/nativepanels/CombinedMedia;-><init>(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    .line 47
    new-instance p1, Ldev/oos/nativepanels/CombinedBrightness;

    new-instance v0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda15;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda15;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-direct {p1, v0}, Ldev/oos/nativepanels/CombinedBrightness;-><init>(Ljava/util/function/Supplier;)V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->brightness:Ldev/oos/nativepanels/CombinedBrightness;

    return-void
.end method

.method private installHeaderSlot(Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 16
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

    move-object/from16 v0, p0

    .line 242
    iget-object v1, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "androidx.compose.ui.Modifier"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 243
    iget-object v2, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "kotlin.jvm.functions.Function1"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 244
    iget-object v3, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "androidx.compose.ui.viewinterop.AndroidView_androidKt"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x6

    new-array v5, v4, [Ljava/lang/Class;

    const/4 v6, 0x0

    aput-object v2, v5, v6

    const/4 v7, 0x1

    aput-object v1, v5, v7

    const/4 v8, 0x2

    aput-object v2, v5, v8

    const/4 v9, 0x3

    aput-object p2, v5, v9

    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v11, 0x4

    aput-object v10, v5, v11

    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v12, 0x5

    aput-object v10, v5, v12

    .line 245
    const-string v10, "AndroidView"

    invoke-virtual {v3, v10, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 246
    const-string v5, "Companion"

    invoke-virtual {v1, v5}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const/4 v10, 0x0

    invoke-virtual {v5, v10}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 247
    iget-object v13, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "androidx.compose.foundation.layout.SizeKt"

    invoke-virtual {v13, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v13

    new-array v14, v8, [Ljava/lang/Class;

    aput-object v1, v14, v6

    sget-object v15, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v15, v14, v7

    .line 248
    const-string v15, "fillMaxWidth"

    invoke-virtual {v13, v15, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v13

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v14

    filled-new-array {v5, v14}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v13, v10, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 249
    iget-object v10, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v13, "com.android.compose.animation.scene.SceneTransitionLayoutKt"

    invoke-virtual {v10, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v10

    const/16 v13, 0xc

    new-array v13, v13, [Ljava/lang/Class;

    iget-object v14, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v15, "com.android.compose.animation.scene.SceneTransitionLayoutState"

    .line 250
    invoke-virtual {v14, v15}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v14

    aput-object v14, v13, v6

    aput-object v1, v13, v7

    iget-object v1, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "com.android.compose.animation.scene.SceneTransitions"

    invoke-virtual {v1, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    aput-object v1, v13, v8

    iget-object v1, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v14, "com.android.compose.animation.scene.SwipeSourceDetector"

    .line 251
    invoke-virtual {v1, v14}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    aput-object v1, v13, v9

    iget-object v1, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.compose.animation.scene.SwipeDetector"

    invoke-virtual {v1, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    aput-object v1, v13, v11

    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v1, v13, v12

    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v1, v13, v4

    const/4 v1, 0x7

    const-class v4, Ljava/lang/String;

    aput-object v4, v13, v1

    const/16 v1, 0x8

    aput-object v2, v13, v1

    const/16 v1, 0x9

    aput-object p2, v13, v1

    const/16 v1, 0xa

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v13, v1

    const/16 v1, 0xb

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v13, v1

    .line 249
    const-string v1, "SceneTransitionLayout"

    invoke-virtual {v10, v1, v13}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 253
    new-array v4, v8, [Ljava/lang/Class;

    aput-object p2, v4, v6

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v4, v7

    const-string v6, "CollapsableQuickSettingsSTL"

    move-object/from16 v8, p1

    invoke-virtual {v8, v6, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 254
    iget-object v6, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v6, v6, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v6, v4}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    const-string v8, "native-panels:qs-header-container"

    invoke-interface {v6, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    new-instance v8, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda17;

    invoke-direct {v8, v0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda17;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v6, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 260
    iget-object v6, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v6, v6, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v6, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v6, "native-panels:qs-content-header"

    invoke-interface {v1, v6}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v6, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;

    invoke-direct {v6, v0, v2, v3, v5}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda18;-><init>(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    invoke-interface {v1, v6}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 287
    iget-object v1, v0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v1, v4}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 288
    iput-boolean v7, v0, Ldev/oos/nativepanels/ShadeLayout;->headerSlotInstalled:Z

    return-void
.end method

.method private installInlineButton(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v2, p3

    .line 414
    iget-object v3, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "kotlin.jvm.functions.Function1"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 415
    iget-object v4, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "androidx.compose.ui.Alignment"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 416
    const-string v5, "Companion"

    invoke-virtual {v0, v5}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    const/4 v7, 0x0

    invoke-virtual {v6, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 417
    invoke-virtual {v4, v5}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    invoke-virtual {v5, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 418
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    const/4 v9, 0x0

    new-array v10, v9, [Ljava/lang/Class;

    const-string v11, "getCenterEnd"

    invoke-virtual {v8, v11, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    new-array v10, v9, [Ljava/lang/Object;

    invoke-virtual {v8, v5, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 419
    iget-object v8, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v10, "androidx.compose.foundation.layout.BoxScopeInstance"

    invoke-virtual {v8, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const/4 v10, 0x2

    .line 420
    new-array v11, v10, [Ljava/lang/Class;

    aput-object v0, v11, v9

    const/4 v12, 0x1

    aput-object v4, v11, v12

    const-string v4, "align"

    invoke-virtual {v8, v4, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    const-string v11, "INSTANCE"

    invoke-virtual {v8, v11}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    invoke-virtual {v8, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    filled-new-array {v6, v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v8, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 421
    iget-object v5, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "androidx.compose.foundation.layout.SizeKt"

    invoke-virtual {v5, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    new-array v8, v10, [Ljava/lang/Class;

    aput-object v0, v8, v9

    sget-object v13, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v13, v8, v12

    .line 422
    const-string v13, "size-3ABfNKs"

    invoke-virtual {v5, v13, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    const/high16 v8, 0x42400000    # 48.0f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    filled-new-array {v4, v8}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v7, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 423
    iget-object v5, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "androidx.compose.foundation.layout.PaddingKt"

    invoke-virtual {v5, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const/4 v8, 0x5

    new-array v13, v8, [Ljava/lang/Class;

    aput-object v0, v13, v9

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v14, v13, v12

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v14, v13, v10

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v15, 0x3

    aput-object v14, v13, v15

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/16 v16, 0x4

    aput-object v14, v13, v16

    .line 424
    const-string v14, "padding-qDBjuR0"

    invoke-virtual {v5, v14, v13}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    const/4 v13, 0x0

    .line 425
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    const/high16 v14, 0x42600000    # 56.0f

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v14

    filled-new-array {v6, v13, v13, v14, v13}, [Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v5, v7, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 426
    new-instance v13, Ldev/oos/nativepanels/BrightnessTrackPadding;

    invoke-direct {v13, v0, v3, v6, v5}, Ldev/oos/nativepanels/BrightnessTrackPadding;-><init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 427
    iget-object v5, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "androidx.compose.ui.viewinterop.AndroidView_androidKt"

    invoke-virtual {v5, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const/4 v6, 0x6

    new-array v14, v6, [Ljava/lang/Class;

    aput-object v3, v14, v9

    aput-object v0, v14, v12

    aput-object v3, v14, v10

    aput-object v2, v14, v15

    sget-object v17, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v17, v14, v16

    sget-object v17, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v17, v14, v8

    move/from16 v17, v6

    .line 428
    const-string v6, "AndroidView"

    invoke-virtual {v5, v6, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    move-object v5, v4

    .line 429
    invoke-direct {v1, v2}, Ldev/oos/nativepanels/ShadeLayout;->tileColorReader(Ljava/lang/Class;)Ldev/oos/nativepanels/ShadeLayout$TileColorReader;

    move-result-object v4

    .line 430
    iget-object v14, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    move/from16 v18, v8

    const-string v8, "kotlin.Unit"

    invoke-virtual {v14, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v8, v11}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    invoke-virtual {v8, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    const/16 v8, 0x12

    .line 431
    new-array v8, v8, [Ljava/lang/Class;

    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v11, v8, v9

    iget-object v9, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v11, "kotlin.ranges.IntRange"

    invoke-virtual {v9, v11}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v8, v12

    aput-object v3, v8, v10

    iget-object v9, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v10, "kotlin.jvm.functions.Function3"

    .line 432
    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v8, v15

    iget-object v9, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v10, "com.android.systemui.util.policy.PolicyRestriction"

    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v8, v16

    aput-object v3, v8, v18

    aput-object v3, v8, v17

    const/4 v9, 0x7

    aput-object v3, v8, v9

    const/16 v9, 0x8

    sget-object v10, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v10, v8, v9

    const/16 v9, 0x9

    aput-object v0, v8, v9

    const/16 v0, 0xa

    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v0

    iget-object v0, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "kotlin.jvm.functions.Function0"

    .line 433
    invoke-virtual {v0, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/16 v9, 0xb

    aput-object v0, v8, v9

    iget-object v0, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$Factory"

    .line 434
    invoke-virtual {v0, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/16 v9, 0xc

    aput-object v0, v8, v9

    iget-object v0, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions"

    .line 435
    invoke-virtual {v0, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/16 v9, 0xd

    aput-object v0, v8, v9

    const/16 v0, 0xe

    aput-object v2, v8, v0

    const/16 v0, 0xf

    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v2, v8, v0

    const/16 v0, 0x10

    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v2, v8, v0

    const/16 v0, 0x11

    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v2, v8, v0

    .line 431
    const-string v0, "BrightnessSlider"

    move-object/from16 v2, p1

    invoke-virtual {v2, v0, v8}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 437
    iget-object v2, v1, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:brightness-box-controls"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v8

    new-instance v0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;

    move-object v2, v7

    move-object v7, v5

    move-object v5, v2

    move-object v2, v13

    invoke-direct/range {v0 .. v7}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;-><init>(Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/BrightnessTrackPadding;Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout$TileColorReader;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    invoke-interface {v8, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method private installSlider(Ljava/lang/Class;)V
    .locals 11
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

    .line 301
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "androidx.compose.ui.Modifier"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 303
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 305
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->brightness:Ldev/oos/nativepanels/CombinedBrightness;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/CombinedBrightness;->install(Ldev/oos/nativepanels/PanelRuntime;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    .line 307
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->brightness:Ldev/oos/nativepanels/CombinedBrightness;

    invoke-virtual {v3, v2}, Ldev/oos/nativepanels/CombinedBrightness;->failed(Ljava/lang/Throwable;)V

    .line 308
    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 310
    :goto_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.brightness.ui.compose.BrightnessSliderKt"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const/4 v4, 0x7

    new-array v4, v4, [Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v1, v4, v5

    const/4 v6, 0x1

    aput-object v0, v4, v6

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "com.android.systemui.brightness.ui.compose.ContainerColors"

    .line 312
    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const/4 v8, 0x2

    aput-object v7, v4, v8

    iget-object v7, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions"

    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const/4 v8, 0x3

    aput-object v7, v4, v8

    const/4 v7, 0x4

    aput-object p1, v4, v7

    const/4 v7, 0x5

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v8, v4, v7

    const/4 v7, 0x6

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v8, v4, v7

    .line 310
    const-string v7, "BrightnessSliderContainer"

    invoke-virtual {v2, v7, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 313
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "androidx.compose.runtime.SnapshotStateKt"

    invoke-virtual {v4, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    new-array v7, v6, [Ljava/lang/Class;

    const-class v8, Ljava/lang/Object;

    aput-object v8, v7, v5

    const-string v8, "mutableStateOf$default"

    invoke-virtual {v4, v8, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 314
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "androidx.compose.runtime.State"

    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const-string v8, "getValue"

    new-array v9, v5, [Ljava/lang/Class;

    invoke-virtual {v7, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 315
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "androidx.compose.runtime.MutableState"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    new-array v9, v6, [Ljava/lang/Class;

    const-class v10, Ljava/lang/Object;

    aput-object v10, v9, v5

    const-string v10, "setValue"

    invoke-virtual {v8, v10, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 316
    iget-object v9, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v9, v9, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v9, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v9

    const-string v10, "native-panels:shade-brightness"

    invoke-interface {v9, v10}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v9

    new-instance v10, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda0;

    invoke-direct {v10, p0, v4, v7, v8}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    invoke-interface {v9, v10}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 343
    :try_start_1
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v4, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    invoke-direct {p0, v3, v0, p1}, Ldev/oos/nativepanels/ShadeLayout;->installInlineButton(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p1

    .line 344
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 348
    :goto_1
    new-array p1, v6, [Ljava/lang/Class;

    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v0, p1, v5

    const-string v0, "setIsDragging"

    invoke-virtual {v1, v0, p1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    .line 349
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, p1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    const-string v0, "native-panels:qs-brightness-inline"

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda10;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda10;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 368
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v0, "getShowMirror"

    new-array v3, v5, [Ljava/lang/Class;

    invoke-virtual {v1, v0, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    const-string v0, "native-panels:systemui-brightness-overlay"

    .line 369
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda11;

    invoke-direct {v0, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda11;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 374
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p1, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 376
    :try_start_2
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v0, "com.android.systemui.brightness.ui.compose.BrightnessSliderKt$$ExternalSyntheticLambda4"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string v0, "invoke"

    new-array v1, v6, [Ljava/lang/Class;

    const-class v2, Ljava/lang/Object;

    aput-object v2, v1, v5

    .line 377
    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    .line 376
    invoke-virtual {p1, p0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    return-void
.end method

.method private installStackedMediaSpacing(Ljava/lang/Class;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 215
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "kotlin.jvm.functions.Function2"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 216
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.composefragment.QSFragmentComposeKt"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x6

    new-array v2, v2, [Ljava/lang/Class;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v4, 0x1

    aput-object v0, v2, v4

    const/4 v5, 0x2

    aput-object v0, v2, v5

    const/4 v0, 0x3

    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v6, v2, v0

    const/4 v0, 0x4

    aput-object p1, v2, v0

    const/4 v0, 0x5

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v2, v0

    .line 217
    const-string v0, "QuickSettingsLayout"

    invoke-virtual {v1, v0, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 218
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.ui.composable.QuickSettingsShade$Dimensions"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    new-array v2, v5, [Ljava/lang/Class;

    aput-object p1, v2, v3

    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object p1, v2, v4

    .line 219
    const-string p1, "getVerticalPadding"

    invoke-virtual {v1, p1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    .line 220
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "getQsMediaVisible"

    new-array v3, v3, [Ljava/lang/Class;

    .line 221
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 222
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    const-string v3, "native-panels:expanded-stacked-grid"

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    new-instance v3, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda13;

    invoke-direct {v3, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda13;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 227
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, p1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    const-string v2, "native-panels:stacked-media-spacing"

    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v2, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda14;

    invoke-direct {v2, p0, v1}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda14;-><init>(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;)V

    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 237
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 89
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 90
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget v1, v1, Ldev/oos/nativepanels/CombinedQs;->status:I

    sget v2, Ldev/oos/nativepanels/R$string;->combined_selected:I

    if-ne v1, v2, :cond_5

    instance-of v1, v0, Landroid/widget/FrameLayout;

    if-eqz v1, :cond_5

    move-object v1, v0

    check-cast v1, Landroid/widget/FrameLayout;

    .line 92
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/ShadeDecor;

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    .line 93
    invoke-virtual {v2, v1}, Ldev/oos/nativepanels/ShadeDecor;->orientationChangedTo(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    if-eqz v2, :cond_1

    .line 94
    invoke-virtual {v2}, Ldev/oos/nativepanels/ShadeDecor;->dispose()V

    .line 95
    :cond_1
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Fragment;

    .line 96
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->select(Landroid/app/Fragment;)V

    .line 97
    new-instance v2, Ljava/lang/ref/WeakReference;

    const-string v5, "viewModel"

    invoke-static {p1, v5}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    .line 98
    new-instance p1, Ldev/oos/nativepanels/ShadeDecor;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-direct {p1, v1, p0, v2}, Ldev/oos/nativepanels/ShadeDecor;-><init>(Landroid/widget/FrameLayout;Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/PanelRuntime;)V

    .line 99
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    :try_start_1
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    const-string v5, "getContainerViewModel"

    invoke-static {v2, v5}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    .line 102
    const-string v5, "getBrightnessSliderViewModel"

    invoke-static {v2, v5}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, p1, Ldev/oos/nativepanels/ShadeDecor;->slider:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    :catchall_0
    :try_start_2
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v5}, Ldev/oos/nativepanels/CombinedMedia;->bind(Ljava/lang/Object;)V

    if-eqz v4, :cond_2

    .line 105
    invoke-virtual {p0, p1, v3}, Ldev/oos/nativepanels/ShadeLayout;->resetGeometry(Ldev/oos/nativepanels/ShadeDecor;Z)V

    .line 106
    :cond_2
    invoke-virtual {p1}, Ldev/oos/nativepanels/ShadeDecor;->install()V

    .line 107
    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeLayout;->headerSlotInstalled:Z

    if-nez v2, :cond_3

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/ShadeDecor;->createHeaderHost(Landroid/content/Context;)Landroid/widget/FrameLayout;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 108
    :cond_3
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeLayout;->open:Z

    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeLayout;->lockedShade:Z

    invoke-virtual {p1, v1, v2}, Ldev/oos/nativepanels/ShadeDecor;->setOpen(ZZ)V

    .line 109
    iget v1, p0, Ldev/oos/nativepanels/ShadeLayout;->qsExpansion:F

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/ShadeDecor;->expansion(F)V

    .line 110
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeLayout;->open:Z

    if-eqz v1, :cond_4

    iget v1, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    goto :goto_1

    :cond_4
    const/4 v1, 0x0

    :goto_1
    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/ShadeDecor;->headerTranslation(F)V

    .line 111
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->headerController:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->headerController:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/ShadeDecor;->bindHeader(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    .line 112
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_5
    :goto_2
    return-object v0
.end method

.method private synthetic lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 120
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringExpanded:Z

    .line 121
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-boolean v1, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringExpanded:Z

    .line 122
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringExpanded:Z

    return-object p1

    :catchall_0
    move-exception p1

    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringExpanded:Z

    throw p1
.end method

.method private synthetic lambda$install$3(Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 131
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    .line 132
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p2

    .line 133
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq p2, v1, :cond_0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v1, 0x0

    .line 134
    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p1, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    .line 135
    iget-boolean p2, p0, Ldev/oos/nativepanels/ShadeLayout;->lockedShade:Z

    if-eqz p2, :cond_1

    invoke-static {v0, p1}, Ldev/oos/nativepanels/CombinedQsExpansion;->lockedProgress(FF)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    .line 136
    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result p2

    if-eqz p2, :cond_6

    const/high16 p2, 0x3f800000    # 1.0f

    cmpl-float v1, p1, p2

    if-ltz v1, :cond_2

    goto :goto_1

    .line 137
    :cond_2
    sget-object v1, Ldev/oos/nativepanels/ShadeLayout$1;->$SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane:[I

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedQsExpansion;->pane()Ldev/oos/nativepanels/ShadePullMotion$Pane;

    move-result-object p0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadePullMotion$Pane;->ordinal()I

    move-result p0

    aget p0, v1, p0

    const/4 v1, 0x1

    if-eq p0, v1, :cond_4

    const/4 p2, 0x2

    if-eq p0, p2, :cond_3

    .line 140
    invoke-static {v0, p1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->resolveStockPaneQsPullAlpha(FF)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    .line 139
    :cond_3
    invoke-static {p1}, Ldev/oos/nativepanels/ShadePullMotion;->splitContentAlpha(F)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    :cond_4
    invoke-static {p1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->portraitQsPullAlpha(F)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    .line 136
    :cond_6
    :goto_1
    invoke-static {v0, p1}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->resolveFullShadeQsAlpha(FF)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 155
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 156
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v1, :cond_3

    .line 157
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-ne p1, v2, :cond_3

    .line 159
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->headerSize:Ljava/lang/Object;

    if-eqz p1, :cond_0

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->readHeaderSize:Ljava/lang/reflect/Method;

    if-eqz v2, :cond_0

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v2, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    :cond_0
    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result p1

    .line 161
    iget-boolean p0, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringExpanded:Z

    if-eqz p0, :cond_1

    invoke-virtual {v1, p1}, Ldev/oos/nativepanels/ShadeDecor;->expandedGridHeaderHeight(Z)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    if-eqz p1, :cond_2

    .line 162
    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeDecor;->gridHeaderHeight()I

    move-result p0

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeDecor;->headerHeight()I

    move-result p0

    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 164
    :cond_3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 168
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_2

    const/4 v0, 0x0

    .line 169
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    const/4 v1, 0x1

    .line 170
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    .line 171
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v2, v2, Ldev/oos/nativepanels/CombinedQs;->expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

    invoke-virtual {v2, v1}, Ldev/oos/nativepanels/CombinedQsExpansion;->panelFraction(F)F

    move-result v2

    .line 172
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v3, v3, Ldev/oos/nativepanels/CombinedQs;->expansion:Ldev/oos/nativepanels/CombinedQsExpansion;

    invoke-virtual {v3, v0, v1}, Ldev/oos/nativepanels/CombinedQsExpansion;->gridFraction(FF)F

    move-result v3

    .line 173
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-virtual {v4, v3, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->sceneDuringExit(FF)F

    move-result v3

    iput v3, p0, Ldev/oos/nativepanels/ShadeLayout;->qsExpansion:F

    .line 174
    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ldev/oos/nativepanels/ShadeDecor;

    const/4 v4, 0x2

    .line 175
    invoke-interface {p1, v4}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Float;

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    .line 176
    iget-object v5, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v5, v5, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-virtual {v5, v4}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->translationDuringExit(F)F

    move-result v5

    iput v5, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    if-eqz v3, :cond_0

    .line 178
    iget v5, p0, Ldev/oos/nativepanels/ShadeLayout;->qsExpansion:F

    invoke-virtual {v3, v5}, Ldev/oos/nativepanels/ShadeDecor;->expansion(F)V

    .line 179
    iget v5, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    invoke-virtual {v3, v5}, Ldev/oos/nativepanels/ShadeDecor;->headerTranslation(F)V

    .line 181
    :cond_0
    iget v3, p0, Ldev/oos/nativepanels/ShadeLayout;->qsExpansion:F

    cmpl-float v0, v0, v3

    if-nez v0, :cond_1

    iget v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    cmpl-float v0, v0, v4

    if-nez v0, :cond_1

    cmpl-float v0, v2, v1

    if-eqz v0, :cond_2

    .line 182
    :cond_1
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    iget p0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    const/4 v2, 0x3

    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    filled-new-array {v0, v1, p0, v2}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 184
    :cond_2
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 195
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    .line 197
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 198
    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringExpanded:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    if-eqz v1, :cond_0

    iget v2, v0, Ldev/oos/nativepanels/ShadeDecor;->panelPaddingTop:I

    if-ne v1, v2, :cond_0

    invoke-interface {p1, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    invoke-direct {p0, v0, v2}, Ldev/oos/nativepanels/ShadeLayout;->ownsComposition(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 p0, 0x0

    .line 201
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    .line 203
    :cond_0
    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/ShadeDecor;->isTileGap(I)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/ShadeLayout;->ownsComposition(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/high16 p0, 0x41000000    # 8.0f

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    .line 205
    :cond_1
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$installHeaderSlot$10(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 275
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

    .line 280
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 278
    :pswitch_0
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 276
    :pswitch_1
    aget-object p1, p3, v3

    check-cast p1, Landroid/content/Context;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->createHeaderHost(Landroid/content/Context;)Landroid/widget/FrameLayout;

    move-result-object p0

    return-object p0

    .line 277
    :pswitch_2
    aget-object p0, p3, v3

    if-ne p1, p0, :cond_4

    goto :goto_1

    :cond_4
    move v2, v3

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 279
    :pswitch_3
    const-string p0, "QS header"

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

.method private synthetic lambda$installHeaderSlot$11(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x7

    .line 261
    invoke-interface {p4, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "QuickSettings"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    const/16 v0, 0x9

    .line 262
    invoke-interface {p4, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v4

    .line 263
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Ldev/oos/nativepanels/ShadeDecor;

    if-nez v7, :cond_1

    .line 264
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 267
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->remove()V

    .line 269
    :try_start_0
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p4

    .line 273
    iget-object v0, v7, Ldev/oos/nativepanels/ShadeDecor;->headerFactory:Ljava/lang/Object;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    .line 274
    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Class;

    aput-object p1, v2, v1

    new-instance p1, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda16;

    invoke-direct {p1, v7}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda16;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    invoke-static {v0, v2, p1}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, v7, Ldev/oos/nativepanels/ShadeDecor;->headerFactory:Ljava/lang/Object;

    :cond_2
    move p1, v1

    .line 283
    iget-object v1, v7, Ldev/oos/nativepanels/ShadeDecor;->headerFactory:Ljava/lang/Object;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 p1, 0x4

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v3, 0x0

    move-object v2, p3

    filled-new-array/range {v1 .. v6}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 285
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v7}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p4

    :catchall_0
    move-exception v0

    move-object p1, v0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v7}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    throw p1
.end method

.method private synthetic lambda$installHeaderSlot$9(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 255
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    .line 256
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/ShadeDecor;

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 257
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 258
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    :cond_1
    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerBox:Ljava/lang/ThreadLocal;

    if-nez v0, :cond_2

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_1

    :cond_2
    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :goto_1
    throw p1
.end method

.method static synthetic lambda$installInlineButton$16(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 447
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

    .line 452
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 450
    :pswitch_0
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 448
    :pswitch_1
    aget-object p1, p3, v3

    check-cast p1, Landroid/content/Context;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeDecor;->createBrightnessButton(Landroid/content/Context;)Landroid/widget/ImageButton;

    move-result-object p0

    return-object p0

    .line 449
    :pswitch_2
    aget-object p0, p3, v3

    if-ne p1, p0, :cond_4

    goto :goto_1

    :cond_4
    move v2, v3

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 451
    :pswitch_3
    const-string p0, "QS automatic brightness"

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

.method static synthetic lambda$installInlineButton$17(Ldev/oos/nativepanels/ShadeDecor;Ldev/oos/nativepanels/ShadeDecor$ButtonColors;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 463
    invoke-virtual {p4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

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

    .line 471
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-virtual {p4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 469
    :pswitch_0
    invoke-static {p3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 465
    :pswitch_1
    aget-object p3, p5, v3

    check-cast p3, Landroid/widget/ImageButton;

    invoke-virtual {p0, p3, p1}, Ldev/oos/nativepanels/ShadeDecor;->setButtonColors(Landroid/widget/ImageButton;Ldev/oos/nativepanels/ShadeDecor$ButtonColors;)V

    return-object p2

    .line 468
    :pswitch_2
    aget-object p0, p5, v3

    if-ne p3, p0, :cond_4

    goto :goto_1

    :cond_4
    move v2, v3

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 470
    :pswitch_3
    const-string p0, "QS tile colors"

    return-object p0

    nop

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

.method private synthetic lambda$installInlineButton$18(Ldev/oos/nativepanels/BrightnessTrackPadding;Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout$TileColorReader;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    move-object/from16 v0, p3

    .line 438
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v1, :cond_5

    .line 439
    iget-boolean v2, v1, Ldev/oos/nativepanels/ShadeDecor;->hasAutomaticBrightness:Z

    if-nez v2, :cond_0

    goto/16 :goto_1

    .line 440
    :cond_0
    invoke-interface/range {p7 .. p7}, Lio/github/libxposed/api/XposedInterface$Chain;->getArgs()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object v2

    .line 441
    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/BrightnessTrackPadding;->reserve([Ljava/lang/Object;)Z

    move-result v3

    .line 442
    iget-object v4, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->remove()V

    if-nez v3, :cond_1

    .line 444
    :try_start_0
    invoke-interface/range {p7 .. p7}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 477
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object v0

    .line 445
    :cond_1
    :try_start_1
    iget-object v3, v1, Ldev/oos/nativepanels/ShadeDecor;->buttonFactory:Ljava/lang/Object;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v3, :cond_2

    .line 446
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    new-array v6, v4, [Ljava/lang/Class;

    aput-object p2, v6, v5

    new-instance v7, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda1;

    invoke-direct {v7, v1}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/ShadeDecor;)V

    invoke-static {v3, v6, v7}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v1, Ldev/oos/nativepanels/ShadeDecor;->buttonFactory:Ljava/lang/Object;

    :cond_2
    move-object/from16 v3, p7

    .line 455
    invoke-interface {v3, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/16 v6, 0xe

    const/4 v7, 0x0

    if-eqz v0, :cond_3

    .line 461
    :try_start_2
    aget-object v8, v2, v6

    invoke-interface {v0, v8}, Ldev/oos/nativepanels/ShadeLayout$TileColorReader;->read(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    move-result-object v0

    .line 462
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v8

    new-array v4, v4, [Ljava/lang/Class;

    aput-object p2, v4, v5

    new-instance v9, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;

    move-object/from16 v10, p4

    invoke-direct {v9, v1, v0, v10}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/ShadeDecor;Ldev/oos/nativepanels/ShadeDecor$ButtonColors;Ljava/lang/Object;)V

    invoke-static {v8, v4, v9}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v10, v0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 473
    :try_start_3
    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_3
    move-object v10, v7

    .line 475
    :goto_0
    iget-object v8, v1, Ldev/oos/nativepanels/ShadeDecor;->buttonFactory:Ljava/lang/Object;

    aget-object v11, v2, v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    if-nez v10, :cond_4

    const/4 v5, 0x4

    :cond_4
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    move-object/from16 v9, p6

    filled-new-array/range {v8 .. v13}, [Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v2, p5

    invoke-virtual {v2, v7, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 477
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object v3

    :catchall_0
    move-exception v0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    throw v0

    :cond_5
    :goto_1
    move-object/from16 v3, p7

    .line 439
    invoke-interface {v3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installSlider$12(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 317
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    const/4 v1, 0x4

    .line 318
    invoke-interface {p4, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v1

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    .line 320
    invoke-interface {p4, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v1, Ldev/oos/nativepanels/ShadeDecor;->slider:Ljava/lang/Object;

    .line 321
    iget-object v2, v1, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v2, p1, p2, p3}, Ldev/oos/nativepanels/BrightnessPreview;->attachState(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    .line 323
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p1, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    if-eqz v1, :cond_4

    .line 325
    :try_start_0
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->lockMotion:Ldev/oos/nativepanels/LockscreenQsMotion;

    if-eqz p1, :cond_4

    .line 326
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->getArgs()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x6

    .line 327
    aget-object p3, p1, p2

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 328
    :try_start_1
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->lockMotion:Ldev/oos/nativepanels/LockscreenQsMotion;

    and-int/lit8 v2, p3, 0x2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    goto :goto_0

    :cond_1
    aget-object v2, p1, v3

    :goto_0
    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/LockscreenQsMotion;->sliderModifier(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    aput-object v1, p1, v3
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v1, 0x5

    .line 333
    :try_start_2
    aget-object v2, p1, v1

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, -0x71

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, p1, v1

    and-int/lit8 p3, p3, -0x3

    .line 334
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    aput-object p3, p1, p2

    .line 335
    invoke-interface {p4, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v0, :cond_2

    .line 339
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    .line 340
    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p1

    :catch_0
    move-exception p1

    .line 330
    :try_start_3
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 331
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v0, :cond_3

    .line 339
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_1

    .line 340
    :cond_3
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :goto_1
    return-object p1

    .line 337
    :cond_4
    :try_start_4
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-nez v0, :cond_5

    .line 339
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    .line 340
    :cond_5
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    if-nez v0, :cond_6

    .line 339
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_2

    .line 340
    :cond_6
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 341
    :goto_2
    throw p1
.end method

.method private synthetic lambda$installSlider$13(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 350
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz p0, :cond_5

    .line 351
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->slider:Ljava/lang/Object;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 352
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 353
    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeDecor;->dragging:Z

    if-nez v2, :cond_1

    .line 354
    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->dragStarts:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, Ldev/oos/nativepanels/ShadeDecor;->dragStarts:I

    .line 355
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v2}, Ldev/oos/nativepanels/BrightnessPreview;->start()V

    :cond_1
    if-nez v1, :cond_3

    .line 358
    iget-boolean v2, p0, Ldev/oos/nativepanels/ShadeDecor;->dragging:Z

    if-eqz v2, :cond_2

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {v2}, Ldev/oos/nativepanels/BrightnessPreview;->reset()V

    .line 359
    :cond_2
    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor;->mirrorClears:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, Ldev/oos/nativepanels/ShadeDecor;->mirrorClears:I

    const/4 v2, -0x1

    .line 360
    iput v2, p0, Ldev/oos/nativepanels/ShadeDecor;->brightnessBand:I

    .line 362
    :cond_3
    iput-boolean v1, p0, Ldev/oos/nativepanels/ShadeDecor;->dragging:Z

    if-eqz v1, :cond_4

    .line 363
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_4
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 351
    :cond_5
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installSlider$14(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 370
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightnessBox:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz p0, :cond_0

    .line 371
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->slider:Ljava/lang/Object;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    invoke-virtual {p0}, Ldev/oos/nativepanels/BrightnessPreview;->requested()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 372
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installStackedMediaSpacing$7(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 223
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringStackedGrid:Z

    const/4 v1, 0x3

    .line 224
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    iput-boolean v1, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringStackedGrid:Z

    .line 225
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringStackedGrid:Z

    return-object p1

    :catchall_0
    move-exception p1

    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringStackedGrid:Z

    throw p1
.end method

.method private synthetic lambda$installStackedMediaSpacing$8(Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 228
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    .line 229
    iget-boolean v1, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringStackedGrid:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v1, 0x0

    .line 231
    iput-boolean v1, p0, Ldev/oos/nativepanels/ShadeLayout;->measuringStackedGrid:Z

    .line 232
    invoke-interface {p2, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p2}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p2

    .line 233
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    if-eqz p2, :cond_1

    .line 234
    invoke-virtual {p2}, Ldev/oos/nativepanels/ShadeDecor;->splitLayout()Z

    move-result p2

    if-nez p2, :cond_1

    if-eqz p0, :cond_1

    new-array p2, v1, [Ljava/lang/Object;

    invoke-virtual {p1, p0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_1

    const/high16 p0, 0x41000000    # 8.0f

    .line 235
    invoke-static {v0, p0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    .line 234
    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$new$0()Ljava/lang/Object;
    .locals 0

    .line 48
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 49
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor;->slider:Ljava/lang/Object;

    return-object p0
.end method

.method static synthetic lambda$tileColorReader$15(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor$ButtonColors;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 397
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {p6, v1}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 398
    filled-new-array {p6, v1}, [Ljava/lang/Object;

    move-result-object p6

    invoke-virtual {p2, p1, p6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 399
    new-instance p2, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    new-array p6, v0, [Ljava/lang/Object;

    .line 400
    invoke-virtual {p4, p0, p6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p6

    filled-new-array {p6}, [Ljava/lang/Object;

    move-result-object p6

    const/4 v1, 0x0

    invoke-virtual {p3, v1, p6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Ljava/lang/Integer;

    invoke-virtual {p6}, Ljava/lang/Integer;->intValue()I

    move-result p6

    new-array v2, v0, [Ljava/lang/Object;

    invoke-virtual {p5, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p3, v1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    new-array v2, v0, [Ljava/lang/Object;

    .line 401
    invoke-virtual {p4, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    filled-new-array {p4}, [Ljava/lang/Object;

    move-result-object p4

    invoke-virtual {p3, v1, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Integer;

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p5, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p3, v1, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-direct {p2, p6, p0, p4, p1}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;-><init>(IIII)V

    return-object p2
.end method

.method private ownsComposition(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;)Z
    .locals 2

    .line 293
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->consume:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->localView:Ljava/lang/Object;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    :goto_0
    if-eqz p2, :cond_2

    .line 295
    iget-object v0, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    if-ne p2, v0, :cond_0

    const/4 p0, 0x1

    return p0

    .line 294
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    instance-of v0, p2, Landroid/view/View;

    if-eqz v0, :cond_1

    check-cast p2, Landroid/view/View;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 296
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method private tileColorReader(Ljava/lang/Class;)Ldev/oos/nativepanels/ShadeLayout$TileColorReader;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ldev/oos/nativepanels/ShadeLayout$TileColorReader;"
        }
    .end annotation

    const/4 v1, 0x0

    .line 388
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 389
    const-string v2, "INSTANCE"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 390
    const-string v2, "activeTileColors"

    const/4 v3, 0x2

    new-array v4, v3, [Ljava/lang/Class;

    const/4 v6, 0x0

    aput-object p1, v4, v6

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v8, 0x1

    aput-object v7, v4, v8

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 391
    const-string v2, "inactiveTileColors"

    new-array v3, v3, [Ljava/lang/Class;

    aput-object p1, v3, v6

    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object p1, v3, v8

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    .line 392
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    .line 393
    const-string v2, "getBackground-0d7_KjU"

    new-array v3, v6, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 394
    const-string v3, "getIcon-0d7_KjU"

    new-array v7, v6, [Ljava/lang/Class;

    invoke-virtual {v0, v3, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 395
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "androidx.compose.ui.graphics.ColorKt"

    invoke-virtual {v0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v3, "toArgb-8_81llA"

    new-array v7, v8, [Ljava/lang/Class;

    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v6

    invoke-virtual {v0, v3, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 396
    new-instance v3, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;

    move-object v6, p1

    move-object v8, v2

    invoke-direct/range {v3 .. v9}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda3;-><init>(Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v3

    :catch_0
    move-exception v0

    move-object p1, v0

    .line 404
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    return-object v1
.end method


# virtual methods
.method acceptsPullMotion(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 533
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    .line 534
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    if-eqz v0, :cond_0

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->editing:Ljava/lang/reflect/Method;

    if-eqz p1, :cond_0

    iget-object p1, v0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, v0, Ldev/oos/nativepanels/ShadeDecor;->preview:Ldev/oos/nativepanels/BrightnessPreview;

    .line 535
    invoke-virtual {p1}, Ldev/oos/nativepanels/BrightnessPreview;->visible()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    iget-object v0, v0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->isTracking(Landroid/view/View;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->isEditing()Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method active()Z
    .locals 1

    .line 558
    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->lockedShade:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->gridVisible()Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method bindHeader(Landroid/app/Fragment;Ljava/lang/Object;)V
    .locals 1

    .line 565
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p1, :cond_2

    if-nez p2, :cond_0

    goto :goto_0

    .line 566
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->headerController:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    if-eq p1, p2, :cond_1

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->headerController:Ljava/lang/ref/WeakReference;

    .line 567
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz p0, :cond_2

    .line 568
    invoke-virtual {p0, p2}, Ldev/oos/nativepanels/ShadeDecor;->bindHeader(Ljava/lang/Object;)V

    :cond_2
    :goto_0
    return-void
.end method

.method clear()V
    .locals 2

    .line 55
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->reset()V

    .line 56
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/CombinedMedia;->bind(Ljava/lang/Object;)V

    .line 57
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->touch:Ldev/oos/nativepanels/CombinedTouch;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedTouch;->reset()V

    .line 58
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerController:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    .line 59
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v0, :cond_0

    .line 60
    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeDecor;->dispose()V

    .line 61
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    .line 62
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    .line 63
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    const/4 v0, 0x0

    .line 64
    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->open:Z

    .line 65
    iput-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->lockedShade:Z

    .line 66
    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isLockscreenNotificationCardsEnabled()Z

    move-result v0

    if-nez v0, :cond_keep_ls_cards

    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards;->clear()V

    :cond_keep_ls_cards

    .line 67
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationStackScrim;->release()V

    const/4 v0, 0x0

    .line 68
    iput v0, p0, Ldev/oos/nativepanels/ShadeLayout;->shadeExpansion:F

    .line 69
    iput v0, p0, Ldev/oos/nativepanels/ShadeLayout;->qsExpansion:F

    .line 70
    iput v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    .line 71
    const-string v0, ""

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->warning:Ljava/lang/String;

    return-void
.end method

.method compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;
    .locals 1

    .line 539
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz v0, :cond_0

    .line 540
    invoke-direct {p0, v0, p1}, Ldev/oos/nativepanels/ShadeLayout;->ownsComposition(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    return-object v0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method contentOffset()F
    .locals 0

    .line 556
    iget p0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    return p0
.end method

.method contentTranslation()F
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 515
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 516
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->viewMotion:Ljava/lang/reflect/Method;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    return p0

    :cond_1
    :goto_0
    const/high16 p0, 0x7fc00000    # Float.NaN

    return p0
.end method

.method directLockProgress()F
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 522
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->lockMotion:Ldev/oos/nativepanels/LockscreenQsMotion;

    if-nez v0, :cond_0

    const/high16 p0, 0x7fc00000    # Float.NaN

    return p0

    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, p0}, Ldev/oos/nativepanels/LockscreenQsMotion;->progress(Ljava/lang/Object;)F

    move-result p0

    return p0
.end method

.method gridVisible()Z
    .locals 1

    .line 551
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    .line 552
    iget-boolean p0, p0, Ldev/oos/nativepanels/ShadeLayout;->open:Z

    if-eqz p0, :cond_0

    if-eqz v0, :cond_0

    iget-object p0, v0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result p0

    if-eqz p0, :cond_0

    iget-object p0, v0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->isShown()Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method hapticOwner()Ldev/oos/nativepanels/ShadeDecor;
    .locals 1

    .line 544
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz p0, :cond_0

    .line 545
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method hasCombinedGrid()Z
    .locals 1

    .line 548
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method install(Ljava/lang/Class;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 82
    const-string v0, "androidx.compose.runtime.Composer"

    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/NotificationCards;->install(Ldev/oos/nativepanels/PanelRuntime;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 83
    :goto_0
    :try_start_1
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/NotificationStackScrim;->install(Ldev/oos/nativepanels/PanelRuntime;)V
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v1

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :goto_1
    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x3

    const/4 v4, 0x1

    const/4 v5, 0x0

    .line 85
    :try_start_2
    const-string v6, "isCustomizing"

    new-array v7, v5, [Ljava/lang/Class;

    invoke-virtual {p1, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeLayout;->editing:Ljava/lang/reflect/Method;

    .line 86
    const-string v6, "onCreateView"

    new-array v7, v3, [Ljava/lang/Class;

    const-class v8, Landroid/view/LayoutInflater;

    aput-object v8, v7, v5

    const-class v8, Landroid/view/ViewGroup;

    aput-object v8, v7, v4

    const-class v8, Landroid/os/Bundle;

    aput-object v8, v7, v2

    invoke-virtual {p1, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    .line 87
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v6}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    const-string v7, "native-panels:shade-header"

    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    sget-object v7, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 88
    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    new-instance v7, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda4;

    invoke-direct {v7, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 116
    const-string v6, "QuickSettingsElement"

    const/4 v7, 0x4

    new-array v8, v7, [Ljava/lang/Class;

    iget-object v9, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v10, "com.android.compose.animation.scene.ContentScope"

    .line 117
    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v8, v5

    iget-object v9, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v10, "androidx.compose.ui.Modifier"

    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v8, v4

    iget-object v9, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    .line 118
    invoke-virtual {v9, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    aput-object v9, v8, v2

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v3

    .line 116
    invoke-virtual {p1, v6, v8}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    .line 119
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v8, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v6}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v8

    const-string v9, "native-panels:expanded-header-space"

    invoke-interface {v8, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v8

    new-instance v9, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda5;

    invoke-direct {v9, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v8, v9}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 124
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v8, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v6}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 125
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel"

    invoke-virtual {v6, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    .line 127
    :try_start_3
    const-string v8, "getViewTranslationY"

    new-array v9, v5, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->viewMotion:Ljava/lang/reflect/Method;

    .line 128
    const-string v8, "getViewAlpha"

    new-array v9, v5, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->viewAlpha:Ljava/lang/reflect/Method;

    .line 129
    const-string v8, "getPanelExpansionFraction"

    new-array v9, v5, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 130
    iget-object v9, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v9, v9, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v10, p0, Ldev/oos/nativepanels/ShadeLayout;->viewAlpha:Ljava/lang/reflect/Method;

    invoke-virtual {v9, v10}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v9

    const-string v10, "native-panels:qs-pull-alpha"

    invoke-interface {v9, v10}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v9

    new-instance v10, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda6;

    invoke-direct {v10, p0, v8}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/reflect/Method;)V

    invoke-interface {v9, v10}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 143
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v8, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v9, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, "$$ExternalSyntheticLambda5"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const-string v10, "invoke"

    new-array v11, v4, [Ljava/lang/Class;

    const-class v12, Ljava/lang/Object;

    aput-object v12, v11, v5

    .line 144
    invoke-virtual {v9, v10, v11}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 143
    invoke-virtual {v8, v9}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 146
    new-instance v8, Ldev/oos/nativepanels/LockscreenQsMotion;

    iget-object v9, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-direct {v8, v9, p0, v6}, Ldev/oos/nativepanels/LockscreenQsMotion;-><init>(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;)V

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->lockMotion:Ldev/oos/nativepanels/LockscreenQsMotion;
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    goto :goto_2

    :catch_2
    move-exception v8

    .line 147
    :try_start_4
    invoke-virtual {p0, v8}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 149
    :goto_2
    :try_start_5
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "androidx.compose.runtime.SnapshotStateKt"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const-string v9, "mutableStateOf$default"

    new-array v10, v4, [Ljava/lang/Class;

    const-class v11, Ljava/lang/Object;

    aput-object v11, v10, v5

    invoke-virtual {v8, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    const-wide/16 v9, 0x0

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v8, v1, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->headerSize:Ljava/lang/Object;

    .line 150
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "androidx.compose.runtime.State"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const-string v9, "getValue"

    new-array v10, v5, [Ljava/lang/Class;

    invoke-virtual {v8, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->readHeaderSize:Ljava/lang/reflect/Method;

    .line 151
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "androidx.compose.runtime.MutableState"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const-string v9, "setValue"

    new-array v10, v4, [Ljava/lang/Class;

    const-class v11, Ljava/lang/Object;

    aput-object v11, v10, v5

    invoke-virtual {v8, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->writeHeaderSize:Ljava/lang/reflect/Method;
    :try_end_5
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_3

    :catch_3
    move-exception v8

    .line 152
    :try_start_6
    invoke-virtual {p0, v8}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 153
    :goto_3
    const-string v8, "getQqsHeaderHeight"

    new-array v9, v5, [Ljava/lang/Class;

    invoke-virtual {v6, v8, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    .line 154
    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v8, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v6}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    const-string v8, "native-panels:shade-header-space"

    invoke-interface {v6, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    new-instance v8, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda7;

    invoke-direct {v8, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v6, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 166
    const-string v6, "setQsExpansion"

    new-array v7, v7, [Ljava/lang/Class;

    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v5

    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v4

    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v2

    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v3

    invoke-virtual {p1, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    .line 167
    iget-object v7, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v6}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    const-string v7, "native-panels:slider-expansion"

    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    new-instance v7, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda8;

    invoke-direct {v7, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda8;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4

    goto :goto_4

    :catch_4
    move-exception v6

    .line 186
    invoke-virtual {p0, v6}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 188
    :goto_4
    :try_start_7
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v6, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 189
    const-string v6, "consume"

    new-array v7, v4, [Ljava/lang/Class;

    iget-object v8, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "androidx.compose.runtime.CompositionLocal"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    aput-object v8, v7, v5

    invoke-virtual {v0, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, p0, Ldev/oos/nativepanels/ShadeLayout;->consume:Ljava/lang/reflect/Method;

    .line 190
    iget-object v6, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "androidx.compose.ui.platform.AndroidCompositionLocals_androidKt"

    invoke-virtual {v6, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const-string v7, "getLocalView"

    new-array v8, v5, [Ljava/lang/Class;

    .line 191
    invoke-virtual {v6, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    new-array v7, v5, [Ljava/lang/Object;

    invoke-virtual {v6, v1, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->localView:Ljava/lang/Object;

    .line 192
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v6, "androidx.compose.ui.res.PrimitiveResources_androidKt"

    invoke-virtual {v1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v6, "dimensionResource"

    new-array v3, v3, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v3, v5

    aput-object v0, v3, v4

    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v4, v3, v2

    .line 193
    invoke-virtual {v1, v6, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 194
    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:shade-tile-dimensions"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda9;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda9;-><init>(Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_8

    .line 207
    :try_start_8
    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/ShadeLayout;->installHeaderSlot(Ljava/lang/Class;Ljava/lang/Class;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    goto :goto_5

    :catch_5
    move-exception p1

    :try_start_9
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_8

    .line 208
    :goto_5
    :try_start_a
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/CombinedMedia;->install(Ljava/lang/Class;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_6

    goto :goto_6

    :catch_6
    move-exception p1

    :try_start_b
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_8

    .line 209
    :goto_6
    :try_start_c
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->installStackedMediaSpacing(Ljava/lang/Class;)V
    :try_end_c
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_c .. :try_end_c} :catch_7
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_8

    goto :goto_7

    :catch_7
    move-exception p1

    :try_start_d
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 210
    :goto_7
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/ShadeLayout;->installSlider(Ljava/lang/Class;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_8

    goto :goto_8

    :catch_8
    move-exception p1

    .line 211
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :goto_8
    return-void
.end method

.method isEditing()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 578
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Fragment;

    if-eqz v0, :cond_1

    .line 579
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->editing:Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    return v1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method isSelected(Ljava/lang/Object;)Z
    .locals 0

    if-eqz p1, :cond_0

    .line 530
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    if-ne p1, p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method measuredHeader(II)V
    .locals 4

    .line 491
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerSize:Ljava/lang/Object;

    if-eqz v0, :cond_0

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->writeHeaderSize:Ljava/lang/reflect/Method;

    if-eqz v1, :cond_0

    int-to-long v2, p1

    const/16 p1, 0x20

    shl-long/2addr v2, p1

    int-to-long p1, p2

    or-long/2addr p1, v2

    .line 492
    :try_start_0
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 493
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method qsAlpha()F
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 526
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 527
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->viewAlpha:Ljava/lang/reflect/Method;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return p0
.end method

.method report()Ljava/lang/String;
    .locals 5

    .line 572
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/ShadeDecor;

    .line 573
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "\n"

    if-nez v0, :cond_0

    const-string v0, "QS layout: no frame"

    goto/16 :goto_1

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeDecor;->report()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " qsExpansion="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v3, p0, Ldev/oos/nativepanels/ShadeLayout;->qsExpansion:F

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->touch:Ldev/oos/nativepanels/CombinedTouch;

    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedTouch;->report()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->media:Ldev/oos/nativepanels/CombinedMedia;

    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedMedia;->report()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, "\nQS notification scrim: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-virtual {v3}, Ldev/oos/nativepanels/NotificationStackScrim;->report()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, "\nQS notification cards: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->cards:Ldev/oos/nativepanels/NotificationCards;

    invoke-virtual {v3}, Ldev/oos/nativepanels/NotificationCards;->report()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-virtual {v3}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->report()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout;->warning:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    const-string v3, ""

    goto :goto_0

    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "\nQS layout warning: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeLayout;->warning:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_1
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->brightness:Ldev/oos/nativepanels/CombinedBrightness;

    .line 574
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedBrightness;->report()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method resetGeometry(Ldev/oos/nativepanels/ShadeDecor;Z)V
    .locals 5

    .line 497
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eq p1, v0, :cond_0

    goto/16 :goto_1

    :cond_0
    const/4 v0, 0x0

    .line 498
    iput v0, p0, Ldev/oos/nativepanels/ShadeLayout;->headerTranslation:F

    .line 499
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->touch:Ldev/oos/nativepanels/CombinedTouch;

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedTouch;->cancelGestures()V

    if-eqz p2, :cond_3

    .line 501
    iget-object p2, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p2, p2, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    iget-object p1, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-virtual {p2, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->isTracking(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-virtual {p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->interruptForTouch()V

    .line 504
    :cond_1
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Fragment;

    if-eqz p1, :cond_2

    .line 506
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    const-string v0, "scrollState"

    invoke-static {p2, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 507
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    const-string v0, "getValue"

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Class;

    invoke-static {p2, v0, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p2

    new-array v0, v1, [Ljava/lang/Object;

    invoke-virtual {p2, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    if-eqz p2, :cond_2

    .line 508
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v2, "dispatchRawDelta"

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Class;

    sget-object v4, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v4, v3, v1

    invoke-static {v0, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    neg-int p2, p2

    int-to-float p2, p2

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 509
    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 510
    :cond_2
    :goto_0
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->notificationScrim:Ldev/oos/nativepanels/NotificationStackScrim;

    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationStackScrim;->endPull()V

    :cond_3
    :goto_1
    return-void
.end method

.method sceneFraction()F
    .locals 0

    .line 555
    iget p0, p0, Ldev/oos/nativepanels/ShadeLayout;->qsExpansion:F

    return p0
.end method

.method select(Landroid/app/Fragment;)V
    .locals 1

    .line 52
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method selectedModel()Ljava/lang/Object;
    .locals 0

    .line 519
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method setOpen(Landroid/app/Fragment;ZZ)V
    .locals 1

    .line 482
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->selected:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eq p1, v0, :cond_0

    goto :goto_0

    .line 483
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->settingsLaunch:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    iget-boolean v0, p0, Ldev/oos/nativepanels/ShadeLayout;->open:Z

    invoke-virtual {p1, v0, p2, p3}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panelState(ZZZ)V

    .line 484
    iput-boolean p2, p0, Ldev/oos/nativepanels/ShadeLayout;->open:Z

    .line 485
    iput-boolean p3, p0, Ldev/oos/nativepanels/ShadeLayout;->lockedShade:Z

    .line 486
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    if-eqz p0, :cond_1

    .line 487
    invoke-virtual {p0, p2, p3}, Ldev/oos/nativepanels/ShadeDecor;->setOpen(ZZ)V

    :cond_1
    :goto_0
    return-void
.end method

.method touchOwner()Ldev/oos/nativepanels/ShadeDecor;
    .locals 1

    .line 560
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->active()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method visibleDecor()Ldev/oos/nativepanels/ShadeDecor;
    .locals 1

    .line 562
    invoke-virtual {p0}, Ldev/oos/nativepanels/ShadeLayout;->gridVisible()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->decor:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadeDecor;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method warn(Ljava/lang/Throwable;)V
    .locals 3

    .line 75
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    .line 76
    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout;->warning:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    .line 77
    :cond_0
    iput-object v0, p0, Ldev/oos/nativepanels/ShadeLayout;->warning:Ljava/lang/String;

    .line 78
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeLayout;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v0, "OOSNativePanels"

    const-string v1, "Combined shade layout"

    const/4 v2, 0x5

    invoke-virtual {p0, v2, v0, v1, p1}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
