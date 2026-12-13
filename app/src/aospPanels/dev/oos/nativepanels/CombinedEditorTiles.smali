.class final Ldev/oos/nativepanels/CombinedEditorTiles;
.super Ljava/lang/Object;
.source "CombinedEditorTiles.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/CombinedEditorTiles$Session;,
        Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;,
        Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;
    }
.end annotation


# static fields
.field private static final QUERY_TIMEOUT_MS:J = 0xfa0L


# instance fields
.field private allTiles:Ljava/lang/reflect/Method;

.field private clearQuery:Ljava/lang/reflect/Method;

.field private completed:I

.field private currentSpecs:Ljava/lang/reflect/Method;

.field private currentTiles:Ljava/lang/reflect/Field;

.field private currentUser:Ljava/lang/reflect/Method;

.field private customFiltered:I

.field private customTile:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private dataAppIcon:Ljava/lang/reflect/Method;

.field private dataAppName:Ljava/lang/reflect/Method;

.field private dataCategory:Ljava/lang/reflect/Method;

.field private dataConstructor:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private dataIcon:Ljava/lang/reflect/Method;

.field private dataLabel:Ljava/lang/reflect/Method;

.field private dataSpec:Ljava/lang/reflect/Method;

.field private destroyTile:Ljava/lang/reflect/Method;

.field private editingState:Ljava/lang/reflect/Method;

.field private filtered:I

.field private flowValue:Ljava/lang/reflect/Method;

.field private iconDrawable:Ljava/lang/reflect/Method;

.field private iconProvider:Ljava/lang/reflect/Method;

.field private icons:I

.field private infoSpec:Ljava/lang/reflect/Method;

.field private infoState:Ljava/lang/reflect/Method;

.field private infoVisible:Ljava/lang/reflect/Method;

.field private labels:I

.field private listen:Ljava/lang/reflect/Method;

.field private listenerType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private loadedDescription:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private loadedIcon:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private loadedText:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private mappedSpecs:Ljava/lang/reflect/Method;

.field private mapperConstructor:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "*>;"
        }
    .end annotation
.end field

.field private providerIcon:Ljava/lang/reflect/Method;

.field private queries:I

.field private query:Ljava/lang/reflect/Method;

.field private queryCache:Ljava/lang/reflect/Field;

.field private queryHandler:Ljava/lang/reflect/Field;

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field private volatile session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

.field private specName:Ljava/lang/reflect/Method;

.field private startOriginal:Lio/github/libxposed/api/XposedInterface$Invoker;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/github/libxposed/api/XposedInterface$Invoker<",
            "*",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation
.end field

.field private stateLabel:Ljava/lang/reflect/Field;

.field private volatile status:Ljava/lang/String;

.field private tileDestroyed:Ljava/lang/reflect/Method;

.field private tileMappers:Ljava/lang/reflect/Method;

.field private userContext:Ljava/lang/reflect/Method;


# direct methods
.method public static synthetic $r8$lambda$3DM0CUVcozumymUbi3cQoXdbdPM(Ldev/oos/nativepanels/CombinedEditorTiles;Ldev/oos/nativepanels/CombinedEditorTiles$Session;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/CombinedEditorTiles;->lambda$begin$4(Ldev/oos/nativepanels/CombinedEditorTiles$Session;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Ei7Yorg4XnCY_8gqP997CxH9wZ0(Ldev/oos/nativepanels/CombinedEditorTiles;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles;->lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$M2_SqWr7uk18GWqtLWZrOp2PBAs(Ldev/oos/nativepanels/CombinedEditorTiles;Landroid/os/Handler;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/CombinedEditorTiles;->lambda$begin$6(Landroid/os/Handler;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    return-void
.end method

.method public static synthetic $r8$lambda$_cxZDARrOeAWDg1kwsZtTnDlTeg(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Ldev/oos/nativepanels/CombinedEditorTiles;->lambda$installRecorderPreview$3(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$aNpzWjN7sJxxCPdNbFUHLtnl1_Q(Ldev/oos/nativepanels/CombinedEditorTiles;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$ehe1TOCzR6xkeXANMNmQSXpkHhA(Ldev/oos/nativepanels/CombinedEditorTiles;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles;->lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$sojt5j1ci3c2a_ygit_YU588WAs(Ldev/oos/nativepanels/CombinedEditorTiles;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles;->lambda$begin$5(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    return-void
.end method

.method static bridge synthetic -$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->clearQuery:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetcompleted(Ldev/oos/nativepanels/CombinedEditorTiles;)I
    .locals 0

    iget p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->completed:I

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetcurrentUser(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->currentUser:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetflowValue(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->flowValue:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetlisten(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->listen:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetsession(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/CombinedEditorTiles$Session;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetstartOriginal(Ldev/oos/nativepanels/CombinedEditorTiles;)Lio/github/libxposed/api/XposedInterface$Invoker;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->startOriginal:Lio/github/libxposed/api/XposedInterface$Invoker;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fputcompleted(Ldev/oos/nativepanels/CombinedEditorTiles;I)V
    .locals 0

    iput p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->completed:I

    return-void
.end method

.method static bridge synthetic -$$Nest$fputsession(Ldev/oos/nativepanels/CombinedEditorTiles;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V
    .locals 0

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    return-void
.end method

.method static bridge synthetic -$$Nest$fputstatus(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 1

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    const-string v0, "not installed"

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    .line 42
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private begin(Ljava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 175
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->currentTiles:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 176
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->flowValue:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->currentUser:Ljava/lang/reflect/Method;

    const/4 v8, 0x0

    new-array v2, v8, [Ljava/lang/Object;

    invoke-virtual {v1, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    new-array v2, v8, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v6

    .line 177
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->flowValue:Ljava/lang/reflect/Method;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->userContext:Ljava/lang/reflect/Method;

    new-array v2, v8, [Ljava/lang/Object;

    invoke-virtual {v1, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    new-array v2, v8, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Landroid/content/Context;

    .line 178
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz v0, :cond_0

    .line 180
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "oplusTileQueryHelperFactory"

    new-array v3, v8, [Ljava/lang/Class;

    invoke-static {v1, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v2, v8, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 181
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "create"

    new-array v3, v8, [Ljava/lang/Class;

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v2, v8, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 182
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->queryHandler:Ljava/lang/reflect/Field;

    invoke-virtual {v0, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Landroid/os/Handler;

    .line 183
    new-instance v1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v7}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/Object;Ljava/lang/Object;Landroid/content/Context;ILjava/lang/Object;)V

    .line 184
    iput-object v1, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    .line 185
    iget-object p0, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    const/4 p1, 0x1

    new-array v0, p1, [Ljava/lang/Class;

    iget-object v3, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->listenerType:Ljava/lang/Class;

    aput-object v3, v0, v8

    new-instance v3, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda4;

    invoke-direct {v3, v2, v1}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    invoke-static {p0, v0, v3}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p0

    .line 201
    :try_start_0
    iget-object v0, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->listen:Ljava/lang/reflect/Method;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, v7, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    iget p0, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->queries:I

    add-int/2addr p0, p1

    iput p0, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->queries:I

    .line 203
    const-string p0, "querying"

    iput-object p0, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    .line 204
    iget-object p0, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object p1, v1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->timeout:Ljava/lang/Runnable;

    const-wide/16 v3, 0xfa0

    invoke-virtual {p0, p1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 205
    iget-object p0, v2, Ldev/oos/nativepanels/CombinedEditorTiles;->query:Ljava/lang/reflect/Method;

    new-array p1, v8, [Ljava/lang/Object;

    invoke-virtual {p0, v7, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 210
    new-instance p0, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda5;

    invoke-direct {p0, v2, v9, v1}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;Landroid/os/Handler;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    invoke-virtual {v9, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception v0

    move-object p0, v0

    new-instance p1, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda5;

    invoke-direct {p1, v2, v9, v1}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;Landroid/os/Handler;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    invoke-virtual {v9, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 211
    throw p0

    .line 179
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "SystemUI graph is not ready"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private cancel()V
    .locals 2

    .line 336
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    const/4 v1, 0x0

    .line 337
    iput-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    if-eqz v0, :cond_0

    .line 339
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object v1, v0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->timeout:Ljava/lang/Runnable;

    invoke-virtual {p0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 340
    iget-object p0, v0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->gate:Ldev/oos/nativepanels/EditorQuerySession;

    invoke-virtual {p0}, Ldev/oos/nativepanels/EditorQuerySession;->cancel()V

    :cond_0
    return-void
.end method

.method private deoptimize(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 347
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object p1

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p1, v1

    .line 348
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catch_0
    :cond_1
    return-void
.end method

.method static independentIcon(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 1

    if-eqz p0, :cond_1

    .line 313
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 314
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method private installRecorderPreview(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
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

    .line 149
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "androidx.compose.ui.text.AnnotatedString"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 150
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const/16 v3, 0xa

    new-array v3, v3, [Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object p4, v3, v4

    const/4 v5, 0x1

    aput-object p5, v3, v5

    const/4 v5, 0x2

    aput-object v1, v3, v5

    const/4 v5, 0x3

    aput-object v1, v3, v5

    const/4 v5, 0x4

    aput-object v1, v3, v5

    const/4 v1, 0x5

    aput-object p5, v3, v1

    const/4 v1, 0x6

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v3, v1

    const/4 v1, 0x7

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v3, v1

    const/16 v1, 0x8

    const-class v5, Ljava/util/Set;

    aput-object v5, v3, v1

    const/16 v1, 0x9

    aput-object p6, v3, v1

    .line 151
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1

    .line 152
    const-string v2, "getCurrentQSTiles"

    new-array v3, v4, [Ljava/lang/Class;

    invoke-virtual {p1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 153
    const-string v3, "getTileSpec"

    new-array v5, v4, [Ljava/lang/Class;

    invoke-virtual {p2, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    const-string v5, "getState"

    new-array v4, v4, [Ljava/lang/Class;

    invoke-virtual {p2, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 154
    const-string v4, "dualTarget"

    invoke-virtual {p3, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    .line 155
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v5, v5, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v5, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v5, "native-panels:edit-recorder-targets"

    invoke-interface {v1, v5}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v5, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda6;

    move-object p2, p0

    move-object p6, v0

    move-object p3, v2

    move-object p4, v3

    move-object p5, v4

    move-object p1, v5

    invoke-direct/range {p1 .. p6}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)V

    move-object v0, p1

    invoke-interface {v1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 171
    const-string v0, "com.android.systemui.qs.panels.ui.viewmodel.UnloadedEditTileViewModel"

    const-string v1, "load"

    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/CombinedEditorTiles;->deoptimize(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static keepPlatform(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    if-eqz p0, :cond_1

    .line 265
    const-string v0, "custom("

    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-interface {p2, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method private synthetic lambda$begin$4(Ldev/oos/nativepanels/CombinedEditorTiles$Session;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 186
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "onStockTilesChanged"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 187
    iget-object v0, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->gate:Ldev/oos/nativepanels/EditorQuerySession;

    invoke-virtual {v0}, Ldev/oos/nativepanels/EditorQuerySession;->pending()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->current()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->helper:Ljava/lang/Object;

    if-nez v0, :cond_0

    goto :goto_0

    .line 189
    :cond_0
    :try_start_0
    iget-object v0, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->gate:Ldev/oos/nativepanels/EditorQuerySession;

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles;->snapshot(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    move-result-object v2

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/EditorQuerySession;->complete(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 191
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "metadata query failed: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    .line 192
    iget-object p0, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->gate:Ldev/oos/nativepanels/EditorQuerySession;

    invoke-virtual {p0}, Ldev/oos/nativepanels/EditorQuerySession;->timeout()V

    goto :goto_1

    :cond_1
    :goto_0
    return-object v1

    .line 195
    :cond_2
    :goto_1
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p0

    const-string p1, "hashCode"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    invoke-static {p2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 196
    :cond_3
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p0

    const-string p1, "equals"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_5

    const/4 p0, 0x0

    aget-object p1, p4, p0

    if-ne p2, p1, :cond_4

    const/4 p0, 0x1

    :cond_4
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 197
    :cond_5
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p0

    const-string p1, "toString"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_6

    const-string p0, "NativePanelsEditorQuery"

    return-object p0

    :cond_6
    return-object v1
.end method

.method private synthetic lambda$begin$5(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V
    .locals 1

    .line 210
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda7;

    invoke-direct {v0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private synthetic lambda$begin$6(Landroid/os/Handler;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V
    .locals 1

    .line 210
    new-instance v0, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0, p2}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private synthetic lambda$install$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 103
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->hasCombinedGrid()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 104
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    .line 106
    :try_start_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->flowValue:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->editingState:Ljava/lang/reflect/Method;

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 107
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_1

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->gate:Ldev/oos/nativepanels/EditorQuerySession;

    invoke-virtual {v1}, Ldev/oos/nativepanels/EditorQuerySession;->pending()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    invoke-virtual {v1}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->current()Z

    move-result v1

    if-eqz v1, :cond_1

    return-object v2

    .line 108
    :cond_1
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->cancel()V

    .line 109
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->begin(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    move-exception v0

    .line 113
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->cancel()V

    .line 114
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "query unavailable: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    .line 115
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v1, "OOSNativePanels"

    const-string v2, "Editor tile query"

    const/4 v3, 0x5

    invoke-virtual {p0, v3, v1, v2, v0}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 117
    :cond_2
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 120
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->cancel()V

    .line 121
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 124
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    if-eqz v0, :cond_2

    .line 125
    iget-object v1, v0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->catalog:Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->current()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    const/4 v1, 0x0

    .line 128
    :try_start_0
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    iget-object v2, v0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->catalog:Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    invoke-virtual {p0, v1, v2}, Ldev/oos/nativepanels/CombinedEditorTiles;->presentPlatform(Ljava/util/List;Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x1

    .line 129
    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->catalog:Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    invoke-virtual {p0, v2, v1, v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->presentCustom(Ljava/util/List;Ljava/util/List;Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/List;

    move-result-object v0

    .line 131
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "metadata unavailable: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    .line 136
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    goto :goto_1

    :cond_1
    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :goto_1
    return-object p0

    .line 125
    :cond_2
    :goto_2
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installRecorderPreview$3(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 156
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->session:Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    if-eqz v0, :cond_5

    const/4 v1, 0x6

    .line 157
    invoke-interface {p5, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_5

    const/4 v1, 0x7

    invoke-interface {p5, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    goto/16 :goto_1

    .line 158
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->specName:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    invoke-interface {p5, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {p0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    .line 159
    invoke-static {p0}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderSpec(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->current()Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_0

    .line 161
    :cond_1
    iget-object v0, v0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->source:Ljava/lang/Object;

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 162
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-static {p0, v3}, Ldev/oos/nativepanels/CombinedTileClicks;->recorderBackend(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    new-array v3, v2, [Ljava/lang/Object;

    .line 163
    invoke-virtual {p2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {p4, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 164
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->getArgs()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object p0

    const/4 p1, 0x1

    .line 165
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    aput-object p1, p0, v1

    .line 166
    invoke-interface {p5, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 169
    :cond_3
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 159
    :cond_4
    :goto_0
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 157
    :cond_5
    :goto_1
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private snapshot(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 215
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 216
    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 217
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->currentSpecs:Ljava/lang/reflect/Method;

    iget-object v4, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->source:Ljava/lang/Object;

    const/4 v5, 0x0

    new-array v6, v5, [Ljava/lang/Object;

    invoke-virtual {v3, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 218
    iget-object v6, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->specName:Ljava/lang/reflect/Method;

    new-array v7, v5, [Ljava/lang/Object;

    invoke-virtual {v6, v4, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 219
    :cond_0
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->allTiles:Ljava/lang/reflect/Method;

    iget-object v4, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->helper:Ljava/lang/Object;

    new-array v6, v5, [Ljava/lang/Object;

    invoke-virtual {v3, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const-string v6, "custom("

    if-eqz v4, :cond_9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 220
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->infoSpec:Ljava/lang/reflect/Method;

    new-array v8, v5, [Ljava/lang/Object;

    invoke-virtual {v7, v4, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    if-eqz v7, :cond_1

    .line 221
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_2

    goto :goto_1

    .line 222
    :cond_2
    iget-object v8, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->infoVisible:Ljava/lang/reflect/Method;

    new-array v9, v5, [Ljava/lang/Object;

    invoke-virtual {v8, v4, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-interface {v1, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 223
    :cond_3
    invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    goto :goto_1

    .line 224
    :cond_4
    iget-object v6, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->infoState:Ljava/lang/reflect/Method;

    new-array v8, v5, [Ljava/lang/Object;

    invoke-virtual {v6, v4, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const/4 v6, 0x0

    if-nez v4, :cond_5

    move-object v8, v6

    goto :goto_2

    .line 225
    :cond_5
    iget-object v8, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->stateLabel:Ljava/lang/reflect/Field;

    invoke-virtual {v8, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/CharSequence;

    :goto_2
    if-eqz v8, :cond_1

    .line 226
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    move-result v9

    if-nez v9, :cond_6

    goto :goto_1

    .line 227
    :cond_6
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    .line 230
    :try_start_0
    iget-object v9, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->providerIcon:Ljava/lang/reflect/Method;

    iget-object v10, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->iconProvider:Ljava/lang/reflect/Method;

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v10, v6, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    new-array v10, v5, [Ljava/lang/Object;

    invoke-virtual {v9, v4, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_7

    move-object v4, v6

    goto :goto_3

    .line 231
    :cond_7
    iget-object v9, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->iconDrawable:Ljava/lang/reflect/Method;

    iget-object v10, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->context:Landroid/content/Context;

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v9, v4, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/drawable/Drawable;

    .line 232
    :goto_3
    iget-object v9, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->context:Landroid/content/Context;

    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    invoke-static {v4, v9}, Ldev/oos/nativepanels/CombinedEditorTiles;->independentIcon(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_8

    .line 234
    iget-object v9, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->loadedIcon:Ljava/lang/reflect/Constructor;

    iget-object v10, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->loadedDescription:Ljava/lang/reflect/Constructor;

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    filled-new-array {v4, v10}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v9, v4}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 235
    iget v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->icons:I

    add-int/lit8 v4, v4, 0x1

    iput v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->icons:I
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 238
    :catch_0
    :cond_8
    new-instance v4, Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;

    iget-object v9, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->loadedText:Ljava/lang/reflect/Constructor;

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v9, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-direct {v4, v6, v8}, Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v7, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    iget v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->labels:I

    add-int/lit8 v4, v4, 0x1

    iput v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->labels:I

    goto/16 :goto_1

    .line 241
    :cond_9
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 243
    :try_start_1
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->mapperConstructor:Ljava/lang/reflect/Constructor;

    iget-object p1, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->context:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 244
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->tileMappers:Ljava/lang/reflect/Method;

    new-array v7, v5, [Ljava/lang/Object;

    invoke-virtual {v4, p1, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_a
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    .line 245
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Ljava/lang/String;

    if-eqz v8, :cond_a

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_b

    goto :goto_4

    .line 246
    :cond_b
    iget-object v8, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->mappedSpecs:Ljava/lang/reflect/Method;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    new-array v9, v5, [Ljava/lang/Object;

    invoke-virtual {v8, v4, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 249
    instance-of v8, v4, Ljava/util/List;

    if-eqz v8, :cond_a

    check-cast v4, Ljava/util/List;

    .line 250
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 251
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 252
    :cond_c
    invoke-static {v8}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v3, v7, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :catch_1
    move-exception p1

    .line 257
    invoke-interface {v3}, Ljava/util/Map;->clear()V

    .line 258
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v4, "OOSNativePanels"

    const-string v5, "Editor service aliases"

    const/4 v6, 0x5

    invoke-virtual {p0, v6, v4, v5, p1}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 260
    :cond_d
    new-instance p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v1

    .line 261
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    invoke-static {v3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v2

    invoke-direct {p0, p1, v1, v0, v2}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;)V

    return-object p0
.end method


# virtual methods
.method destroyOrphanedTiles(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 321
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->queryCache:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    .line 323
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 325
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->customTile:Ljava/lang/Class;

    invoke-virtual {v2, v1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->tileDestroyed:Ljava/lang/reflect/Method;

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    .line 326
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->destroyTile:Ljava/lang/reflect/Method;

    new-array v3, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    .line 331
    :cond_1
    instance-of p0, v0, Ljava/lang/ReflectiveOperationException;

    if-nez p0, :cond_3

    .line 332
    instance-of p0, v0, Ljava/lang/RuntimeException;

    if-nez p0, :cond_2

    return-void

    :cond_2
    check-cast v0, Ljava/lang/RuntimeException;

    throw v0

    .line 331
    :cond_3
    check-cast v0, Ljava/lang/ReflectiveOperationException;

    throw v0
.end method

.method install()V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    move-object/from16 v0, p0

    .line 45
    iget-object v1, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x0

    .line 46
    new-array v3, v2, [Ljava/lang/Class;

    const-string v4, "isEditing"

    invoke-virtual {v1, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iput-object v3, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->editingState:Ljava/lang/reflect/Method;

    .line 47
    const-string v3, "currentTilesInteractor"

    invoke-static {v1, v3}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    iput-object v3, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->currentTiles:Ljava/lang/reflect/Field;

    .line 48
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v3

    .line 49
    const-string v4, "getUserId"

    new-array v5, v2, [Ljava/lang/Class;

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->currentUser:Ljava/lang/reflect/Method;

    .line 50
    const-string v4, "getUserContext"

    new-array v5, v2, [Ljava/lang/Class;

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->userContext:Ljava/lang/reflect/Method;

    .line 51
    const-string v4, "getCurrentTilesSpecs"

    new-array v5, v2, [Ljava/lang/Class;

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->currentSpecs:Ljava/lang/reflect/Method;

    .line 52
    iget-object v4, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "kotlinx.coroutines.flow.StateFlow"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const-string v5, "getValue"

    new-array v6, v2, [Ljava/lang/Class;

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->flowValue:Ljava/lang/reflect/Method;

    .line 53
    iget-object v4, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v5, "com.android.systemui.qs.pipeline.shared.TileSpec"

    invoke-virtual {v4, v5}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 54
    new-array v5, v2, [Ljava/lang/Class;

    const-string v6, "getSpec"

    invoke-virtual {v4, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    iput-object v5, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->specName:Ljava/lang/reflect/Method;

    .line 56
    iget-object v5, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "com.oplus.systemui.qs.customize.OplusTileQueryHelper"

    invoke-virtual {v5, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 57
    iget-object v7, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "com.android.systemui.plugins.qs.QSTileQueryHelper$ColorTileStateListener"

    invoke-virtual {v7, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    iput-object v7, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->listenerType:Ljava/lang/Class;

    .line 58
    const-string v7, "queryTiles"

    new-array v8, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    iput-object v7, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->query:Ljava/lang/reflect/Method;

    .line 59
    const-string v7, "clearCacheTile"

    new-array v8, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    iput-object v7, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->clearQuery:Ljava/lang/reflect/Method;

    const/4 v7, 0x1

    .line 60
    new-array v8, v7, [Ljava/lang/Class;

    iget-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->listenerType:Ljava/lang/Class;

    aput-object v9, v8, v2

    const-string v9, "setColorTileStateListener"

    invoke-virtual {v5, v9, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->listen:Ljava/lang/reflect/Method;

    .line 61
    const-string v8, "getAllTiles"

    new-array v9, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->allTiles:Ljava/lang/reflect/Method;

    .line 62
    const-string v8, "mBgHandler"

    invoke-static {v5, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->queryHandler:Ljava/lang/reflect/Field;

    .line 63
    const-string v8, "mCacheTiles"

    invoke-static {v5, v8}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    iput-object v5, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->queryCache:Ljava/lang/reflect/Field;

    .line 64
    iget-object v5, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "com.android.systemui.plugins.qs.QSTile"

    invoke-virtual {v5, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 65
    const-string v8, "isDestroyed"

    new-array v9, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->tileDestroyed:Ljava/lang/reflect/Method;

    .line 66
    const-string v8, "destroy"

    new-array v9, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->destroyTile:Ljava/lang/reflect/Method;

    .line 67
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.qs.external.CustomTile"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->customTile:Ljava/lang/Class;

    .line 68
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    .line 69
    new-array v9, v7, [Ljava/lang/Class;

    const-class v10, Landroid/content/res/Resources;

    aput-object v10, v9, v2

    invoke-virtual {v8, v9}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->mapperConstructor:Ljava/lang/reflect/Constructor;

    .line 70
    const-string v9, "getTileMappers"

    new-array v10, v2, [Ljava/lang/Class;

    invoke-virtual {v8, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->tileMappers:Ljava/lang/reflect/Method;

    .line 71
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "javax.inject.Provider"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const-string v9, "get"

    new-array v10, v2, [Ljava/lang/Class;

    invoke-virtual {v8, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->mappedSpecs:Ljava/lang/reflect/Method;

    .line 72
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.plugins.qs.QSTileQueryHelper$OplusTileInfo"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    .line 73
    new-array v9, v2, [Ljava/lang/Class;

    invoke-virtual {v8, v6, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->infoSpec:Ljava/lang/reflect/Method;

    .line 74
    const-string v6, "getState"

    new-array v9, v2, [Ljava/lang/Class;

    invoke-virtual {v8, v6, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->infoState:Ljava/lang/reflect/Method;

    .line 75
    const-string v6, "getVisible"

    new-array v9, v2, [Ljava/lang/Class;

    invoke-virtual {v8, v6, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    iput-object v6, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->infoVisible:Ljava/lang/reflect/Method;

    .line 76
    iget-object v6, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v8, "com.android.systemui.plugins.qs.QSTile$State"

    invoke-virtual {v6, v8}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 77
    const-string v8, "label"

    invoke-virtual {v6, v8}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->stateLabel:Ljava/lang/reflect/Field;

    .line 78
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    new-array v9, v7, [Ljava/lang/Class;

    aput-object v6, v9, v2

    .line 79
    const-string v10, "toIconProvider"

    invoke-virtual {v8, v10, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->iconProvider:Ljava/lang/reflect/Method;

    .line 80
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.qs.panels.ui.viewmodel.IconProvider"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    new-array v9, v2, [Ljava/lang/Class;

    const-string v10, "getIcon"

    invoke-virtual {v8, v10, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->providerIcon:Ljava/lang/reflect/Method;

    .line 81
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.plugins.qs.QSTile$Icon"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    new-array v9, v7, [Ljava/lang/Class;

    const-class v11, Landroid/content/Context;

    aput-object v11, v9, v2

    const-string v11, "getDrawable"

    invoke-virtual {v8, v11, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    iput-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->iconDrawable:Ljava/lang/reflect/Method;

    .line 82
    iget-object v8, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v9, "com.android.systemui.common.shared.model.Icon"

    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    .line 83
    iget-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v11, "com.android.systemui.common.shared.model.Text"

    invoke-virtual {v9, v11}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    .line 84
    iget-object v11, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v12, "com.android.systemui.common.shared.model.ContentDescription"

    invoke-virtual {v11, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    .line 85
    iget-object v12, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    const-string v14, "$Loaded"

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    const/4 v13, 0x2

    new-array v15, v13, [Ljava/lang/Class;

    const-class v16, Landroid/graphics/drawable/Drawable;

    aput-object v16, v15, v2

    aput-object v11, v15, v7

    invoke-virtual {v12, v15}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v12

    iput-object v12, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->loadedIcon:Ljava/lang/reflect/Constructor;

    .line 86
    iget-object v12, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v16, v13

    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    new-array v13, v7, [Ljava/lang/Class;

    const-class v15, Ljava/lang/String;

    aput-object v15, v13, v2

    invoke-virtual {v12, v13}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v12

    iput-object v12, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->loadedText:Ljava/lang/reflect/Constructor;

    .line 87
    iget-object v12, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v12, v11}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    new-array v12, v7, [Ljava/lang/Class;

    const-class v13, Ljava/lang/String;

    aput-object v13, v12, v2

    invoke-virtual {v11, v12}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v11

    iput-object v11, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->loadedDescription:Ljava/lang/reflect/Constructor;

    .line 88
    iget-object v11, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v12, "com.android.systemui.qs.panels.shared.model.EditTileData"

    invoke-virtual {v11, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    .line 89
    iget-object v12, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v13, "com.android.systemui.qs.shared.model.TileCategory"

    invoke-virtual {v12, v13}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    const/4 v13, 0x6

    .line 90
    new-array v13, v13, [Ljava/lang/Class;

    aput-object v4, v13, v2

    aput-object v8, v13, v7

    aput-object v9, v13, v16

    const/4 v14, 0x3

    aput-object v9, v13, v14

    const/4 v9, 0x4

    aput-object v8, v13, v9

    const/4 v9, 0x5

    aput-object v12, v13, v9

    invoke-virtual {v11, v13}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataConstructor:Ljava/lang/reflect/Constructor;

    .line 91
    const-string v9, "getTileSpec"

    new-array v13, v2, [Ljava/lang/Class;

    invoke-virtual {v11, v9, v13}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataSpec:Ljava/lang/reflect/Method;

    .line 92
    new-array v9, v2, [Ljava/lang/Class;

    invoke-virtual {v11, v10, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataIcon:Ljava/lang/reflect/Method;

    .line 93
    const-string v9, "getLabel"

    new-array v10, v2, [Ljava/lang/Class;

    invoke-virtual {v11, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataLabel:Ljava/lang/reflect/Method;

    .line 94
    const-string v9, "getAppName"

    new-array v10, v2, [Ljava/lang/Class;

    invoke-virtual {v11, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataAppName:Ljava/lang/reflect/Method;

    .line 95
    const-string v9, "getAppIcon"

    new-array v10, v2, [Ljava/lang/Class;

    invoke-virtual {v11, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataAppIcon:Ljava/lang/reflect/Method;

    .line 96
    const-string v9, "getCategory"

    new-array v10, v2, [Ljava/lang/Class;

    invoke-virtual {v11, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    iput-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataCategory:Ljava/lang/reflect/Method;

    .line 97
    iget-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v10, "com.android.systemui.qs.panels.domain.model.EditTilesModel"

    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    move/from16 v10, v16

    new-array v10, v10, [Ljava/lang/Class;

    const-class v11, Ljava/util/List;

    aput-object v11, v10, v2

    const-class v11, Ljava/util/List;

    aput-object v11, v10, v7

    .line 98
    invoke-virtual {v9, v10}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v7

    .line 100
    const-string v9, "startEditing"

    new-array v10, v2, [Ljava/lang/Class;

    invoke-virtual {v1, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 101
    iget-object v10, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v10, v10, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v10, v9}, Lio/github/libxposed/api/XposedModule;->getInvoker(Ljava/lang/reflect/Method;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v10

    sget-object v11, Lio/github/libxposed/api/XposedInterface$Invoker$Type;->ORIGIN:Lio/github/libxposed/api/XposedInterface$Invoker$Type$Origin;

    invoke-interface {v10, v11}, Lio/github/libxposed/api/XposedInterface$Invoker;->setType(Lio/github/libxposed/api/XposedInterface$Invoker$Type;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v10

    iput-object v10, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->startOriginal:Lio/github/libxposed/api/XposedInterface$Invoker;

    .line 102
    iget-object v10, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v10, v10, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v10, v9}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v9

    const-string v10, "native-panels:edit-query"

    invoke-interface {v9, v10}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v9

    new-instance v10, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda1;

    invoke-direct {v10, v0}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;)V

    invoke-interface {v9, v10}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 119
    iget-object v9, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v9, v9, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v10, "stopEditing"

    new-array v2, v2, [Ljava/lang/Class;

    invoke-virtual {v1, v10, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v9, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:edit-query-cancel"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda2;

    invoke-direct {v2, v0}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 123
    iget-object v1, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v1, v7}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:edit-tile-metadata"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda3;

    invoke-direct {v2, v0}, Ldev/oos/nativepanels/CombinedEditorTiles$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 138
    const-string v1, "com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor"

    const-string v2, "getTilesToEdit"

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedEditorTiles;->deoptimize(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    const-string v1, "com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor$getTilesToEdit$1"

    const-string v2, "invokeSuspend"

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedEditorTiles;->deoptimize(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    const-string v1, "com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel"

    const-string v7, "onButtonClick"

    invoke-direct {v0, v1, v7}, Ldev/oos/nativepanels/CombinedEditorTiles;->deoptimize(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    const-string v1, "com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel$onButtonClick$1"

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedEditorTiles;->deoptimize(Ljava/lang/String;Ljava/lang/String;)V

    move-object v1, v3

    move-object v2, v5

    move-object v3, v6

    move-object v5, v8

    move-object v6, v12

    .line 142
    :try_start_0
    invoke-direct/range {v0 .. v6}, Ldev/oos/nativepanels/CombinedEditorTiles;->installRecorderPreview(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 144
    :catch_0
    const-string v1, "ready"

    iput-object v1, v0, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    return-void
.end method

.method presentCustom(Ljava/util/List;Ljava/util/List;Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "*>;",
            "Ljava/util/List<",
            "*>;",
            "Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;",
            ")",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 287
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-static {p3}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->-$$Nest$fgetselected(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 288
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->specName:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataSpec:Ljava/lang/reflect/Method;

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 289
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->specName:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataSpec:Ljava/lang/reflect/Method;

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 290
    :cond_1
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 291
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 292
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->specName:Ljava/lang/reflect/Method;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataSpec:Ljava/lang/reflect/Method;

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 293
    invoke-static {p3}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->-$$Nest$fgetaliases(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    const/4 v5, 0x1

    if-eqz v4, :cond_3

    .line 294
    invoke-static {p3}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->-$$Nest$fgetselected(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Set;

    move-result-object v6

    invoke-interface {v6, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3

    invoke-interface {v4, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_3

    :cond_2
    move v3, v2

    goto :goto_4

    :cond_3
    :goto_3
    move v3, v5

    :goto_4
    if-nez v3, :cond_5

    .line 296
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 297
    invoke-static {p3}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->-$$Nest$fgetavailable(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    move v3, v5

    :cond_5
    if-eqz v3, :cond_6

    .line 306
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 307
    :cond_6
    iget v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->customFiltered:I

    add-int/2addr v1, v5

    iput v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->customFiltered:I

    goto :goto_2

    :cond_7
    return-object p2
.end method

.method presentPlatform(Ljava/util/List;Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "*>;",
            "Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;",
            ")",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 269
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 270
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 271
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->specName:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataSpec:Ljava/lang/reflect/Method;

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 272
    invoke-static {p2}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->-$$Nest$fgetavailable(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Set;

    move-result-object v3

    invoke-static {p2}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->-$$Nest$fgetselected(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Set;

    move-result-object v5

    invoke-static {v2, v3, v5}, Ldev/oos/nativepanels/CombinedEditorTiles;->keepPlatform(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)Z

    move-result v3

    if-nez v3, :cond_0

    .line 273
    iget v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->filtered:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->filtered:I

    goto :goto_0

    .line 276
    :cond_0
    invoke-static {p2}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->-$$Nest$fgetpresentation(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;

    if-eqz v3, :cond_4

    .line 277
    const-string v5, "custom("

    invoke-virtual {v2, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_3

    .line 278
    :cond_1
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataConstructor:Ljava/lang/reflect/Constructor;

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataSpec:Ljava/lang/reflect/Method;

    new-array v6, v4, [Ljava/lang/Object;

    invoke-virtual {v5, v1, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 279
    invoke-static {v3}, Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;->-$$Nest$fgeticon(Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-static {v3}, Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;->-$$Nest$fgeticon(Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;)Ljava/lang/Object;

    move-result-object v5

    goto :goto_1

    :cond_2
    iget-object v5, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataIcon:Ljava/lang/reflect/Method;

    new-array v6, v4, [Ljava/lang/Object;

    invoke-virtual {v5, v1, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    :goto_1
    move-object v8, v5

    .line 280
    invoke-static {v3}, Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;->-$$Nest$fgetlabel(Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-static {v3}, Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;->-$$Nest$fgetlabel(Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;)Ljava/lang/Object;

    move-result-object v3

    goto :goto_2

    :cond_3
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataLabel:Ljava/lang/reflect/Method;

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    :goto_2
    move-object v9, v3

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataAppName:Ljava/lang/reflect/Method;

    new-array v5, v4, [Ljava/lang/Object;

    .line 281
    invoke-virtual {v3, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataAppIcon:Ljava/lang/reflect/Method;

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->dataCategory:Ljava/lang/reflect/Method;

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    filled-new-array/range {v7 .. v12}, [Ljava/lang/Object;

    move-result-object v1

    .line 278
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 277
    :cond_4
    :goto_3
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_5
    return-object v0
.end method

.method report()Ljava/lang/String;
    .locals 2

    .line 353
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "editor="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " queries="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->queries:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " completed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->completed:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " labels="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->labels:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " icons="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->icons:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " filtered="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->filtered:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " customAliases="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles;->customFiltered:I

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
