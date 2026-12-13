.class final Ldev/oos/nativepanels/CombinedEditorTiles$Session;
.super Ljava/lang/Object;
.source "CombinedEditorTiles.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedEditorTiles;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "Session"
.end annotation


# instance fields
.field volatile catalog:Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

.field final configuration:Landroid/content/res/Configuration;

.field final context:Landroid/content/Context;

.field final gate:Ldev/oos/nativepanels/EditorQuerySession;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldev/oos/nativepanels/EditorQuerySession<",
            "Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;",
            ">;"
        }
    .end annotation
.end field

.field helper:Ljava/lang/Object;

.field opened:Z

.field final owner:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final source:Ljava/lang/Object;

.field final synthetic this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

.field final timeout:Ljava/lang/Runnable;

.field final user:I


# direct methods
.method public static synthetic $r8$lambda$SWochktr2Sk2lftcSAKhvvsFSq8(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->lambda$new$1()V

    return-void
.end method

.method public static synthetic $r8$lambda$kune3WNqq72fPUmC_-C7aquawFw(Ldev/oos/nativepanels/CombinedEditorTiles$Session;Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->lambda$new$0(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)V

    return-void
.end method

.method constructor <init>(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/Object;Ljava/lang/Object;Landroid/content/Context;ILjava/lang/Object;)V
    .locals 0

    .line 378
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 379
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->owner:Ljava/lang/ref/WeakReference;

    .line 380
    iput-object p3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->source:Ljava/lang/Object;

    .line 381
    iput-object p4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->context:Landroid/content/Context;

    .line 382
    new-instance p1, Landroid/content/res/Configuration;

    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->configuration:Landroid/content/res/Configuration;

    .line 383
    iput p5, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->user:I

    .line 384
    iput-object p6, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->helper:Ljava/lang/Object;

    .line 385
    new-instance p1, Ldev/oos/nativepanels/EditorQuerySession;

    new-instance p2, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda0;

    invoke-direct {p2, p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    new-instance p3, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda1;

    invoke-direct {p3, p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    new-instance p4, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda2;

    invoke-direct {p4, p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    new-instance p5, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda3;

    invoke-direct {p5, p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    invoke-direct {p1, p2, p3, p4, p5}, Ldev/oos/nativepanels/EditorQuerySession;-><init>(Ljava/util/function/BooleanSupplier;Ljava/util/function/Consumer;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->gate:Ldev/oos/nativepanels/EditorQuerySession;

    .line 394
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda4;

    invoke-direct {p2, p1}, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/EditorQuerySession;)V

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->timeout:Ljava/lang/Runnable;

    return-void
.end method

.method private synthetic lambda$new$0(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)V
    .locals 1

    .line 386
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->catalog:Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    .line 387
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p1}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetcompleted(Ldev/oos/nativepanels/CombinedEditorTiles;)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {p1, v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fputcompleted(Ldev/oos/nativepanels/CombinedEditorTiles;I)V

    .line 388
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    const-string v0, "ready"

    invoke-static {p1, v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fputstatus(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/String;)V

    .line 389
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->open()V

    return-void
.end method

.method private synthetic lambda$new$1()V
    .locals 2

    .line 391
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    const-string v1, "native query timed out"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fputstatus(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/String;)V

    .line 392
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->open()V

    return-void
.end method


# virtual methods
.method cleanup()V
    .locals 9

    .line 426
    const-string v0, "Destroy unfinished editor query tiles"

    const-string v1, "Clear editor query cache"

    const-string v2, "OOSNativePanels"

    iget-boolean v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->opened:Z

    const/4 v4, 0x0

    if-nez v3, :cond_0

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v3}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetsession(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    move-result-object v3

    if-ne v3, p0, :cond_0

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v3, v4}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fputsession(Ldev/oos/nativepanels/CombinedEditorTiles;Ldev/oos/nativepanels/CombinedEditorTiles$Session;)V

    .line 427
    :cond_0
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v3}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v3

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object v5, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->timeout:Ljava/lang/Runnable;

    invoke-virtual {v3, v5}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 428
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->helper:Ljava/lang/Object;

    .line 429
    iput-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->helper:Ljava/lang/Object;

    if-nez v3, :cond_1

    goto/16 :goto_2

    :cond_1
    const/4 v5, 0x0

    const/4 v6, 0x5

    .line 432
    :try_start_0
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v7}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetlisten(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v7

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v7, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 436
    :try_start_1
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-virtual {v4, v3}, Ldev/oos/nativepanels/CombinedEditorTiles;->destroyOrphanedTiles(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 440
    :try_start_2
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    goto/16 :goto_2

    :catch_0
    move-exception v0

    .line 442
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v6, v2, v1, v0}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v4

    .line 438
    :try_start_3
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v7}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v7

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v6, v2, v0, v4}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 440
    :try_start_4
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_2

    :goto_0
    :try_start_5
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v4}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v4

    new-array v5, v5, [Ljava/lang/Object;

    invoke-virtual {v4, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_2

    goto :goto_1

    :catch_2
    move-exception v3

    .line 442
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v6, v2, v1, v3}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 444
    :goto_1
    throw v0

    :catchall_1
    move-exception v4

    goto :goto_5

    :catch_3
    move-exception v4

    .line 434
    :try_start_6
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v7}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v7

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v8, "Detach editor query listener"

    invoke-virtual {v7, v6, v2, v8, v4}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 436
    :try_start_7
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-virtual {v4, v3}, Ldev/oos/nativepanels/CombinedEditorTiles;->destroyOrphanedTiles(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_7 .. :try_end_7} :catch_4
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 440
    :try_start_8
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_8
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_8 .. :try_end_8} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_8 .. :try_end_8} :catch_0

    goto :goto_2

    :catchall_2
    move-exception v0

    goto :goto_3

    :catch_4
    move-exception v4

    .line 438
    :try_start_9
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v7}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v7

    iget-object v7, v7, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v7, v6, v2, v0, v4}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 440
    :try_start_a
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_a
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_a .. :try_end_a} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_0

    :goto_2
    return-void

    :goto_3
    :try_start_b
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v4}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v4

    new-array v5, v5, [Ljava/lang/Object;

    invoke-virtual {v4, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_b
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_b .. :try_end_b} :catch_5
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_5

    goto :goto_4

    :catch_5
    move-exception v3

    .line 442
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v6, v2, v1, v3}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 444
    :goto_4
    throw v0

    .line 436
    :goto_5
    :try_start_c
    iget-object v7, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-virtual {v7, v3}, Ldev/oos/nativepanels/CombinedEditorTiles;->destroyOrphanedTiles(Ljava/lang/Object;)V
    :try_end_c
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_c .. :try_end_c} :catch_7
    .catch Ljava/lang/RuntimeException; {:try_start_c .. :try_end_c} :catch_7
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 440
    :try_start_d
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v5, v5, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_d
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_d .. :try_end_d} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_6

    goto :goto_6

    :catch_6
    move-exception v0

    .line 442
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v6, v2, v1, v0}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_6

    :catchall_3
    move-exception v0

    goto :goto_7

    :catch_7
    move-exception v7

    .line 438
    :try_start_e
    iget-object v8, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v8}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v8

    iget-object v8, v8, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v8, v6, v2, v0, v7}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 440
    :try_start_f
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v5, v5, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_f
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_f .. :try_end_f} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_f .. :try_end_f} :catch_6

    .line 445
    :goto_6
    throw v4

    .line 440
    :goto_7
    :try_start_10
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v4}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetclearQuery(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v4

    new-array v5, v5, [Ljava/lang/Object;

    invoke-virtual {v4, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_10
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_10 .. :try_end_10} :catch_8
    .catch Ljava/lang/RuntimeException; {:try_start_10 .. :try_end_10} :catch_8

    goto :goto_8

    :catch_8
    move-exception v3

    .line 442
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, v6, v2, v1, v3}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 444
    :goto_8
    throw v0
.end method

.method current()Z
    .locals 5

    .line 398
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetsession(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/CombinedEditorTiles$Session;

    move-result-object v0

    const/4 v1, 0x0

    if-ne v0, p0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->hasCombinedGrid()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->opened:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 399
    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->gridVisible()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->configuration:Landroid/content/res/Configuration;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->context:Landroid/content/Context;

    .line 400
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/content/res/Configuration;->equals(Landroid/content/res/Configuration;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    .line 401
    :cond_1
    :try_start_0
    iget v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->user:I

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v2}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetflowValue(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v3}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetcurrentUser(Ldev/oos/nativepanels/CombinedEditorTiles;)Ljava/lang/reflect/Method;

    move-result-object v3

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->source:Ljava/lang/Object;

    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v3, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {v2, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    if-ne v0, p0, :cond_2

    const/4 p0, 0x1

    return p0

    :catch_0
    :cond_2
    :goto_0
    return v1
.end method

.method drained()V
    .locals 4

    .line 418
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->gate:Ldev/oos/nativepanels/EditorQuerySession;

    invoke-virtual {v0}, Ldev/oos/nativepanels/EditorQuerySession;->drained()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 420
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "query cleanup failed: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fputstatus(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/String;)V

    .line 421
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v1, "OOSNativePanels"

    const-string v2, "Editor query cleanup"

    const/4 v3, 0x5

    invoke-virtual {p0, v3, v1, v2, v0}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method open()V
    .locals 4

    .line 406
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->timeout:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 407
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    .line 409
    iput-boolean v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->opened:Z

    .line 410
    :try_start_0
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {v1}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetstartOriginal(Ldev/oos/nativepanels/CombinedEditorTiles;)Lio/github/libxposed/api/XposedInterface$Invoker;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v1, v0, v2}, Lio/github/libxposed/api/XposedInterface$Invoker;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 412
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "could not open editor: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fputstatus(Ldev/oos/nativepanels/CombinedEditorTiles;Ljava/lang/String;)V

    .line 413
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session;->this$0:Ldev/oos/nativepanels/CombinedEditorTiles;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedEditorTiles;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/CombinedEditorTiles;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v1, "OOSNativePanels"

    const-string v2, "Native tile editor"

    const/4 v3, 0x5

    invoke-virtual {p0, v3, v1, v2, v0}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
