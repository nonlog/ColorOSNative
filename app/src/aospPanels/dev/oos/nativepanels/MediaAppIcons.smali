.class final Ldev/oos/nativepanels/MediaAppIcons;
.super Ljava/lang/Object;
.source "MediaAppIcons.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;
    }
.end annotation


# static fields
.field private static final MEDIA:Ljava/lang/String; = "com.android.systemui.media.remedia."


# instance fields
.field private final collected:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final fullColor:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;",
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private final repository:Ljava/util/function/Supplier;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Supplier<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$dIS63YqY0vhvjzjF4rPmgaKiisw(Ldev/oos/nativepanels/MediaAppIcons;Ljava/lang/reflect/Field;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/MediaAppIcons;->lambda$install$0(Ljava/lang/reflect/Field;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$fqivTQ0n6UHsyMgfrUQtBIPoVMw(Ldev/oos/nativepanels/MediaAppIcons;Ldev/oos/nativepanels/ShadeLayout;JLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/MediaAppIcons;->lambda$install$1(Ldev/oos/nativepanels/ShadeLayout;JLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ljava/util/function/Supplier;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Supplier<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    new-instance v0, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v0}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaAppIcons;->collected:Ljava/lang/ref/ReferenceQueue;

    .line 18
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaAppIcons;->fullColor:Ljava/util/Map;

    .line 20
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/function/Supplier;

    iput-object p1, p0, Ldev/oos/nativepanels/MediaAppIcons;->repository:Ljava/util/function/Supplier;

    return-void
.end method

.method private static deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 87
    :try_start_0
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, p1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method private drain()V
    .locals 2

    .line 83
    :goto_0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaAppIcons;->collected:Ljava/lang/ref/ReferenceQueue;

    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;

    if-eqz v0, :cond_0

    iget-object v1, p0, Ldev/oos/nativepanels/MediaAppIcons;->fullColor:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-void
.end method

.method private synthetic lambda$install$0(Ljava/lang/reflect/Field;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 38
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 41
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p0, p1, v0, p2}, Ldev/oos/nativepanels/MediaAppIcons;->remember(Ljava/lang/Object;Ljava/lang/Object;Z)V

    return-object v0
.end method

.method private synthetic lambda$install$1(Ldev/oos/nativepanels/ShadeLayout;JLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x0

    .line 46
    invoke-interface {p4, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/MediaAppIcons;->isFullColor(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x3

    invoke-interface {p4, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p1, p0}, Ldev/oos/nativepanels/ShadeLayout;->compositionOwner(Ljava/lang/Object;)Ldev/oos/nativepanels/ShadeDecor;

    move-result-object p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 48
    :cond_0
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->getArgs()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0, p2, p3}, Ldev/oos/nativepanels/MediaAppIcons;->withoutTint([Ljava/lang/Object;J)[Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p4, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 47
    :cond_1
    :goto_0
    invoke-interface {p4}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static withoutTint([Ljava/lang/Object;J)[Ljava/lang/Object;
    .locals 1

    .line 72
    invoke-virtual {p0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/Object;

    const/4 v0, 0x2

    .line 73
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    aput-object p1, p0, v0

    const/4 p1, 0x4

    .line 76
    aget-object p2, p0, p1

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit16 p2, p2, -0x1c1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, p0, p1

    const/4 p1, 0x5

    .line 77
    aget-object p2, p0, p1

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, -0x5

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, p0, p1

    return-object p0
.end method


# virtual methods
.method install(Ldev/oos/nativepanels/PanelRuntime;Ldev/oos/nativepanels/ShadeLayout;Ljava/lang/Class;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ldev/oos/nativepanels/ShadeLayout;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 23
    const-string v2, "com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getAltIcon$2"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 24
    const-string v3, "this$0"

    invoke-static {v2, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v4, 0x1

    .line 25
    new-array v5, v4, [Ljava/lang/Class;

    const-class v6, Ljava/lang/Object;

    const/4 v7, 0x0

    aput-object v6, v5, v7

    const-string v6, "invokeSuspend"

    invoke-virtual {v2, v6, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 26
    const-string v6, "com.android.systemui.common.shared.model.Icon"

    invoke-virtual {v1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 27
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "$Loaded"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    .line 28
    const-string v9, "com.android.systemui.common.ui.compose.IconKt"

    invoke-virtual {v1, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const/4 v10, 0x6

    new-array v10, v10, [Ljava/lang/Class;

    aput-object v6, v10, v7

    const-string v6, "androidx.compose.ui.Modifier"

    .line 29
    invoke-virtual {v1, v6}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    aput-object v6, v10, v4

    sget-object v6, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const/4 v11, 0x2

    aput-object v6, v10, v11

    const/4 v6, 0x3

    aput-object p3, v10, v6

    const/4 v12, 0x4

    sget-object v13, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v13, v10, v12

    const/4 v12, 0x5

    sget-object v13, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v13, v10, v12

    .line 28
    const-string v12, "Icon-FNF3uiM"

    invoke-virtual {v9, v12, v10}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 31
    const-string v10, "androidx.compose.ui.graphics.Color"

    invoke-virtual {v1, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v10

    const-string v12, "Companion"

    invoke-virtual {v10, v12}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v10

    const/4 v12, 0x0

    invoke-virtual {v10, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    .line 32
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v12

    const-string v13, "getUnspecified-0d7_KjU"

    new-array v14, v7, [Ljava/lang/Class;

    invoke-virtual {v12, v13, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    new-array v13, v7, [Ljava/lang/Object;

    invoke-virtual {v12, v10, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    .line 33
    const-string v10, "com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda5"

    invoke-virtual {v1, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v10

    new-array v6, v6, [Ljava/lang/Class;

    const-class v14, Ljava/lang/Object;

    aput-object v14, v6, v7

    const-class v14, Ljava/lang/Object;

    aput-object v14, v6, v4

    const-class v14, Ljava/lang/Object;

    aput-object v14, v6, v11

    .line 34
    const-string v14, "invoke"

    invoke-virtual {v10, v14, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    .line 36
    iget-object v10, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v10, v5}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v10

    const-string v15, "native-panels:media-app-icon-source"

    invoke-interface {v10, v15}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v10

    sget-object v15, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 37
    invoke-interface {v10, v15}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v10

    new-instance v15, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;

    invoke-direct {v15, v0, v3, v8}, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/MediaAppIcons;Ljava/lang/reflect/Field;Ljava/lang/Class;)V

    invoke-interface {v10, v15}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 44
    iget-object v3, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v9}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v8, "native-panels:media-app-icon-colors"

    invoke-interface {v3, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    sget-object v8, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 45
    invoke-interface {v3, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v8, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;

    move-object/from16 v9, p2

    invoke-direct {v8, v0, v9, v12, v13}, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/MediaAppIcons;Ldev/oos/nativepanels/ShadeLayout;J)V

    invoke-interface {v3, v8}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 52
    invoke-static {v1, v6}, Ldev/oos/nativepanels/MediaAppIcons;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    .line 53
    invoke-static {v1, v5}, Ldev/oos/nativepanels/MediaAppIcons;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    .line 54
    new-array v0, v11, [Ljava/lang/Class;

    const-class v3, Ljava/lang/Object;

    aput-object v3, v0, v7

    const-class v3, Ljava/lang/Object;

    aput-object v3, v0, v4

    invoke-virtual {v2, v14, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-static {v1, v0}, Ldev/oos/nativepanels/MediaAppIcons;->deoptimize(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    return-void
.end method

.method declared-synchronized isFullColor(Ljava/lang/Object;)Z
    .locals 5

    monitor-enter p0

    .line 64
    :try_start_0
    invoke-direct {p0}, Ldev/oos/nativepanels/MediaAppIcons;->drain()V

    .line 65
    iget-object v0, p0, Ldev/oos/nativepanels/MediaAppIcons;->repository:Ljava/util/function/Supplier;

    invoke-interface {v0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    if-nez p1, :cond_0

    goto :goto_0

    .line 67
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/MediaAppIcons;->fullColor:Ljava/util/Map;

    new-instance v3, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;

    const/4 v4, 0x0

    invoke-direct {v3, p1, v4}, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/ref/WeakReference;

    if-eqz p1, :cond_1

    .line 68
    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    monitor-exit p0

    return v1

    .line 66
    :cond_2
    :goto_0
    monitor-exit p0

    return v1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method declared-synchronized remember(Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 2

    monitor-enter p0

    .line 58
    :try_start_0
    invoke-direct {p0}, Ldev/oos/nativepanels/MediaAppIcons;->drain()V

    if-eqz p3, :cond_1

    if-eqz p2, :cond_1

    if-eqz p1, :cond_1

    .line 59
    iget-object p3, p0, Ldev/oos/nativepanels/MediaAppIcons;->repository:Ljava/util/function/Supplier;

    invoke-interface {p3}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object p3

    if-eq p1, p3, :cond_0

    goto :goto_0

    .line 60
    :cond_0
    iget-object p3, p0, Ldev/oos/nativepanels/MediaAppIcons;->fullColor:Ljava/util/Map;

    new-instance v0, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;

    iget-object v1, p0, Ldev/oos/nativepanels/MediaAppIcons;->collected:Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v0, p2, v1}, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-interface {p3, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    monitor-exit p0

    return-void

    .line 59
    :cond_1
    :goto_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
