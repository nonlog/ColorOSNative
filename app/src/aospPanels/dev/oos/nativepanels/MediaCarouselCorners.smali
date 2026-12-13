.class final Ldev/oos/nativepanels/MediaCarouselCorners;
.super Ljava/lang/Object;
.source "MediaCarouselCorners.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;,
        Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;,
        Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;,
        Ldev/oos/nativepanels/MediaCarouselCorners$Composition;,
        Ldev/oos/nativepanels/MediaCarouselCorners$Original;,
        Ldev/oos/nativepanels/MediaCarouselCorners$Bound;
    }
.end annotation


# static fields
.field private static final MEDIA:Ljava/lang/String; = "com.android.systemui.media.remedia.ui."


# instance fields
.field private final bindings:Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;

.field private final composing:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ldev/oos/nativepanels/MediaCarouselCorners$Composition;",
            ">;"
        }
    .end annotation
.end field

.field private final currentOwner:Ljava/util/function/Supplier;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Supplier<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$9PLDF1L_RcpzRhtwzFvCaiNEAuY(Ldev/oos/nativepanels/MediaCarouselCorners;Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/MediaCarouselCorners;->lambda$install$1(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$RggXFpPXIn-xd8BwQ8jqeqvl6_k(Ldev/oos/nativepanels/MediaCarouselCorners;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p7}, Ldev/oos/nativepanels/MediaCarouselCorners;->lambda$install$3(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$kvT9lt6kpEcbfmOo0rWnifyc6QA(Ljava/lang/reflect/Field;Ljava/lang/Object;)Z
    .locals 0

    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public static synthetic $r8$lambda$sC_DqRPtVWJkgysOPAspsi6E_wI(Ldev/oos/nativepanels/MediaCarouselCorners;Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/MediaCarouselCorners;->lambda$install$2(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ljava/util/function/Supplier;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Supplier<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;-><init>(Ldev/oos/nativepanels/MediaCarouselCorners-IA;)V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->bindings:Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;

    .line 16
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    .line 23
    iput-object p1, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->currentOwner:Ljava/util/function/Supplier;

    return-void
.end method

.method private static deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 88
    :try_start_0
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, p1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method static synthetic lambda$install$0(Ljava/lang/reflect/Method;Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 46
    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    return p0
.end method

.method private synthetic lambda$install$1(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x7

    .line 51
    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x2

    invoke-interface {p2, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda5;

    invoke-direct {v2, p2}, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda5;-><init>(Lio/github/libxposed/api/XposedInterface$Chain;)V

    invoke-virtual {p0, p1, v0, v1, v2}, Ldev/oos/nativepanels/MediaCarouselCorners;->compose(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaCarouselCorners$Original;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Ldev/oos/nativepanels/ShadeLayout;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x5

    .line 56
    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    const/16 v1, 0x8

    invoke-interface {p2, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p1

    const/4 v1, 0x3

    invoke-interface {p2, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x2

    invoke-interface {p2, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p0, v0, p1, v1, v2}, Ldev/oos/nativepanels/MediaCarouselCorners;->bind(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$3(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 61
    invoke-interface {p7}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 63
    :try_start_0
    invoke-interface {p7}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p1

    const/4 v1, 0x2

    if-ne p1, v1, :cond_0

    .line 64
    invoke-interface {p7}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1, p3, p4}, Ldev/oos/nativepanels/MediaCarouselCorners;->rectangular(Ljava/lang/Object;Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x0

    .line 67
    invoke-interface {p7, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {p6}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p5, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-object v0
.end method


# virtual methods
.method bind(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 104
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->bindings:Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;

    invoke-virtual {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->bind(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method compose(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaCarouselCorners$Original;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 93
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;

    if-nez p1, :cond_0

    .line 94
    iget-object p1, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_0

    .line 95
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    new-instance v2, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;

    const/4 v3, 0x0

    invoke-direct {v2, p1, p2, p3, v3}, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaCarouselCorners-IA;)V

    invoke-virtual {v1, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 96
    :goto_0
    :try_start_0
    invoke-interface {p4}, Ldev/oos/nativepanels/MediaCarouselCorners$Original;->run()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1

    .line 98
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    .line 99
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    if-nez v0, :cond_2

    .line 98
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_1

    .line 99
    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 100
    :goto_1
    throw p1
.end method

.method install(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ldev/oos/nativepanels/ShadeLayout;",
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

    move-object/from16 v8, p1

    move-object/from16 v0, p2

    move-object/from16 v2, p3

    .line 27
    const-string v3, "com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel"

    invoke-virtual {v8, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 28
    const-string v4, "com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle"

    invoke-virtual {v8, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 29
    const-string v5, "com.android.systemui.media.remedia.ui.compose.MediaUiBehavior"

    invoke-virtual {v8, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 30
    const-string v6, "kotlin.jvm.functions.Function0"

    invoke-virtual {v8, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 31
    const-string v7, "androidx.compose.foundation.shape.RoundedCornerShape"

    invoke-virtual {v8, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const/16 v9, 0x9

    .line 32
    new-array v10, v9, [Ljava/lang/Class;

    const/4 v11, 0x0

    aput-object v3, v10, v11

    const/4 v12, 0x1

    aput-object v4, v10, v12

    const/4 v13, 0x2

    aput-object v5, v10, v13

    const/4 v14, 0x3

    aput-object v6, v10, v14

    const-string v15, "androidx.compose.ui.Modifier"

    .line 33
    invoke-virtual {v8, v15}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v15

    const/16 v16, 0x4

    aput-object v15, v10, v16

    const/4 v15, 0x5

    aput-object v6, v10, v15

    const/16 v17, 0x6

    aput-object v6, v10, v17

    const/16 v18, 0x7

    aput-object p4, v10, v18

    sget-object v19, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v20, 0x8

    aput-object v19, v10, v20

    move/from16 v19, v13

    .line 32
    const-string v13, "CardCarouselContent"

    invoke-virtual {v2, v13, v10}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 34
    new-array v9, v9, [Ljava/lang/Class;

    const-string v13, "androidx.compose.material3.carousel.CarouselState"

    .line 35
    invoke-virtual {v8, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v13

    aput-object v13, v9, v11

    sget-object v13, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v13, v9, v12

    aput-object v5, v9, v19

    aput-object v3, v9, v14

    aput-object v4, v9, v16

    aput-object v7, v9, v15

    aput-object v6, v9, v17

    aput-object v6, v9, v18

    aput-object p4, v9, v20

    .line 34
    const-string v4, "CardCarouselContent$lambda$31$PagerContent"

    invoke-virtual {v2, v4, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 37
    const-string v2, "com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda45"

    invoke-virtual {v8, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 38
    const-string v4, "$r8$classId"

    invoke-static {v2, v4}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    const-string v6, "f$0"

    invoke-static {v2, v6}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    .line 39
    new-array v7, v12, [Ljava/lang/Class;

    const-class v13, Ljava/lang/Object;

    aput-object v13, v7, v11

    const-string v13, "invoke"

    invoke-virtual {v2, v13, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v15

    .line 40
    const-string v2, "getCards"

    new-array v7, v11, [Ljava/lang/Class;

    invoke-virtual {v3, v2, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 41
    const-string v3, "isCarouselScrollingEnabled"

    invoke-static {v5, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    .line 42
    const-string v5, "androidx.compose.ui.graphics.GraphicsLayerScope"

    invoke-virtual {v8, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    new-array v7, v12, [Ljava/lang/Class;

    move/from16 v16, v12

    const-string v12, "androidx.compose.ui.graphics.Shape"

    .line 43
    invoke-virtual {v8, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    aput-object v12, v7, v11

    const-string v12, "setShape"

    invoke-virtual {v5, v12, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 44
    const-string v7, "androidx.compose.ui.graphics.RectangleShapeKt"

    invoke-virtual {v8, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    const-string v12, "getRectangleShape"

    new-array v14, v11, [Ljava/lang/Class;

    .line 45
    invoke-virtual {v7, v12, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    const/4 v12, 0x0

    new-array v14, v11, [Ljava/lang/Object;

    invoke-virtual {v7, v12, v14}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object v12, v4

    .line 46
    new-instance v4, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda0;

    invoke-direct {v4, v2}, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda0;-><init>(Ljava/lang/reflect/Method;)V

    .line 47
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v6

    move-object v6, v5

    new-instance v5, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda1;

    invoke-direct {v5, v3}, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda1;-><init>(Ljava/lang/reflect/Field;)V

    .line 49
    iget-object v3, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v10}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v14, "native-panels:media-corner-composition"

    invoke-interface {v3, v14}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    sget-object v14, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 50
    invoke-interface {v3, v14}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v14, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda2;

    invoke-direct {v14, v1, v0}, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/MediaCarouselCorners;Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v3, v14}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 52
    iget-object v3, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v9}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v14, "native-panels:media-corner-owner"

    invoke-interface {v3, v14}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    sget-object v14, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 53
    invoke-interface {v3, v14}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v14, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda3;

    invoke-direct {v14, v1, v0}, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/MediaCarouselCorners;Ldev/oos/nativepanels/ShadeLayout;)V

    invoke-interface {v3, v14}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 59
    iget-object v0, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v15}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v3, "native-panels:media-carousel-clip"

    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v3, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 60
    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v14

    new-instance v0, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda4;

    move-object v3, v2

    move-object v2, v12

    invoke-direct/range {v0 .. v7}, Ldev/oos/nativepanels/MediaCarouselCorners$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/MediaCarouselCorners;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;Ljava/lang/reflect/Method;Ljava/lang/Object;)V

    invoke-interface {v14, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    const/4 v0, 0x3

    .line 76
    new-array v1, v0, [Ljava/lang/reflect/Method;

    aput-object v10, v1, v11

    aput-object v9, v1, v16

    aput-object v15, v1, v19

    move v2, v11

    :goto_0
    if-ge v2, v0, :cond_0

    aget-object v3, v1, v2

    invoke-static {v8, v3}, Ldev/oos/nativepanels/MediaCarouselCorners;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 77
    :cond_0
    new-array v1, v0, [Ljava/lang/String;

    const-string v2, "MediaKt$$ExternalSyntheticLambda61"

    aput-object v2, v1, v11

    const-string v2, "MediaKt$$ExternalSyntheticLambda65"

    aput-object v2, v1, v16

    const-string v2, "MediaKt$$ExternalSyntheticLambda67"

    aput-object v2, v1, v19

    move v2, v11

    :goto_1
    if-ge v2, v0, :cond_3

    aget-object v3, v1, v2

    .line 80
    :try_start_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "com.android.systemui.media.remedia.ui.compose."

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v3

    array-length v4, v3

    move v5, v11

    :goto_2
    if-ge v5, v4, :cond_2

    aget-object v6, v3, v5

    .line 81
    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-static {v8, v6}, Ldev/oos/nativepanels/MediaCarouselCorners;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :catch_0
    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method rectangular(Ljava/lang/Object;Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 108
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->composing:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;

    if-eqz v0, :cond_0

    .line 109
    invoke-static {v0}, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->-$$Nest$fgetowner(Ldev/oos/nativepanels/MediaCarouselCorners$Composition;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0}, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->-$$Nest$fgetmodel(Ldev/oos/nativepanels/MediaCarouselCorners$Composition;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0}, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->-$$Nest$fgetbehavior(Ldev/oos/nativepanels/MediaCarouselCorners$Composition;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, p1, v1, v2, v0}, Ldev/oos/nativepanels/MediaCarouselCorners;->bind(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->bindings:Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners;->currentOwner:Ljava/util/function/Supplier;

    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, p1, p0}, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->find(Ljava/lang/Object;Ljava/lang/Object;)Ldev/oos/nativepanels/MediaCarouselCorners$Bound;

    move-result-object p0

    const/4 p1, 0x0

    if-nez p0, :cond_1

    return p1

    .line 112
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->behavior:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    if-eqz v0, :cond_2

    if-eqz p0, :cond_2

    .line 115
    invoke-interface {p3, p0}, Ldev/oos/nativepanels/MediaCarouselCorners$Scrolling;->get(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    invoke-interface {p2, v0}, Ldev/oos/nativepanels/MediaCarouselCorners$CardCount;->get(Ljava/lang/Object;)I

    move-result p0

    const/4 p2, 0x1

    if-le p0, p2, :cond_2

    return p2

    :cond_2
    return p1
.end method
