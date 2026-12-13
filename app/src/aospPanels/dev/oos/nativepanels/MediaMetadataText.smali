.class final Ldev/oos/nativepanels/MediaMetadataText;
.super Ljava/lang/Object;
.source "MediaMetadataText.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/MediaMetadataText$Conversion;
    }
.end annotation


# instance fields
.field private final converting:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/Object;",
            ">;"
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
.method public static synthetic $r8$lambda$MrMlw23L7HhizJThPHB9lL1nXF0(Ldev/oos/nativepanels/MediaMetadataText;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/MediaMetadataText;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$gf7JBFbFFbTW7vf-AxJhuLWar8Q(Ldev/oos/nativepanels/MediaMetadataText;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/MediaMetadataText;->lambda$install$0(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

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

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    .line 17
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/function/Supplier;

    iput-object p1, p0, Ldev/oos/nativepanels/MediaMetadataText;->repository:Ljava/util/function/Supplier;

    return-void
.end method

.method private synthetic lambda$install$0(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 31
    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p3}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Ldev/oos/nativepanels/MediaMetadataText$$ExternalSyntheticLambda0;

    invoke-direct {v0, p3}, Ldev/oos/nativepanels/MediaMetadataText$$ExternalSyntheticLambda0;-><init>(Lio/github/libxposed/api/XposedInterface$Chain;)V

    invoke-virtual {p0, p1, p2, v0}, Ldev/oos/nativepanels/MediaMetadataText;->convert(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaMetadataText$Conversion;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 35
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Ldev/oos/nativepanels/MediaMetadataText;->value(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method convert(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaMetadataText$Conversion;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 44
    iget-object v0, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    .line 45
    iget-object v1, p0, Ldev/oos/nativepanels/MediaMetadataText;->repository:Ljava/util/function/Supplier;

    invoke-interface {v1}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    if-ne v1, p1, :cond_0

    if-eqz p2, :cond_0

    .line 46
    iget-object p1, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {p1, p2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    goto :goto_0

    .line 47
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    .line 48
    :goto_0
    :try_start_0
    invoke-interface {p3}, Ldev/oos/nativepanels/MediaMetadataText$Conversion;->run()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1

    .line 52
    iget-object p0, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    .line 53
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    if-nez v0, :cond_2

    .line 52
    iget-object p0, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_1

    .line 53
    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 54
    :goto_1
    throw p1
.end method

.method install(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 22
    const-string v0, "com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$toDataModel$2"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 23
    const-string v1, "$this_toDataModel"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    .line 24
    const-string v2, "this$0"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    .line 25
    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    const-string v5, "invokeSuspend"

    invoke-static {v0, v5, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 26
    const-string v4, "com.android.systemui.media.controls.shared.model.MediaData"

    invoke-virtual {p1, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v5, 0x3

    .line 27
    new-array v7, v5, [Ljava/lang/reflect/Method;

    const-string v8, "getApp"

    new-array v9, v6, [Ljava/lang/Class;

    invoke-virtual {v4, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    aput-object v8, v7, v6

    const-string v8, "getSong"

    new-array v9, v6, [Ljava/lang/Class;

    invoke-virtual {v4, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    aput-object v8, v7, v3

    const-string v3, "getArtist"

    new-array v8, v6, [Ljava/lang/Class;

    invoke-virtual {v4, v3, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    const/4 v4, 0x2

    aput-object v3, v7, v4

    .line 29
    iget-object v3, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v4, "native-panels:media-text-conversion"

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    sget-object v4, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 30
    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v4, Ldev/oos/nativepanels/MediaMetadataText$$ExternalSyntheticLambda1;

    invoke-direct {v4, p0, v2, v1}, Ldev/oos/nativepanels/MediaMetadataText$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/MediaMetadataText;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    :goto_0
    if-ge v6, v5, :cond_0

    .line 32
    aget-object v1, v7, v6

    .line 33
    iget-object v2, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "native-panels:media-text-"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 34
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/MediaMetadataText$$ExternalSyntheticLambda2;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/MediaMetadataText$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/MediaMetadataText;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 39
    :cond_0
    :try_start_0
    iget-object p0, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method value(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    if-nez p2, :cond_0

    if-eqz p1, :cond_0

    .line 59
    iget-object p0, p0, Ldev/oos/nativepanels/MediaMetadataText;->converting:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p1, :cond_0

    const-string p0, ""

    return-object p0

    :cond_0
    return-object p2
.end method
