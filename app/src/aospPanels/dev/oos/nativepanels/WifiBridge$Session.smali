.class final Ldev/oos/nativepanels/WifiBridge$Session;
.super Ljava/lang/Object;
.source "WifiBridge.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/WifiBridge;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "Session"
.end annotation


# instance fields
.field accessPointController:Ljava/lang/Object;

.field closed:Z

.field final controller:Ljava/lang/Object;

.field lastCount:I

.field lifecycle:Ljava/lang/Object;

.field owner:Ljava/lang/Object;

.field final publish:Ljava/lang/Runnable;

.field final synthetic this$0:Ldev/oos/nativepanels/WifiBridge;

.field tracker:Ljava/lang/Object;

.field worker:Landroid/os/Handler;


# direct methods
.method public static synthetic $r8$lambda$6aYfXxmQEk8pFXT0e1KNiJ7YVZE(Ldev/oos/nativepanels/WifiBridge$Session;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/WifiBridge$Session;->lambda$start$2(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$XKhV0-STXXmaROxJALR2gHu8rPs(Ldev/oos/nativepanels/WifiBridge$Session;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/WifiBridge$Session;->lambda$start$1(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$_bW7x8YeR_cG_DNbpz5DU5kbDnM(Ldev/oos/nativepanels/WifiBridge$Session;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/WifiBridge$Session;->lambda$new$0()V

    return-void
.end method

.method constructor <init>(Ldev/oos/nativepanels/WifiBridge;Ljava/lang/Object;)V
    .locals 0

    .line 200
    iput-object p1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, -0x1

    .line 190
    iput p1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lastCount:I

    .line 191
    new-instance p1, Ldev/oos/nativepanels/WifiBridge$Session$$ExternalSyntheticLambda2;

    invoke-direct {p1, p0}, Ldev/oos/nativepanels/WifiBridge$Session$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/WifiBridge$Session;)V

    iput-object p1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->publish:Ljava/lang/Runnable;

    .line 201
    iput-object p2, p0, Ldev/oos/nativepanels/WifiBridge$Session;->controller:Ljava/lang/Object;

    return-void
.end method

.method private synthetic lambda$new$0()V
    .locals 2

    .line 194
    :try_start_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/WifiBridge$Session;->publish()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 196
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {p0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    const-string v1, "internet"

    invoke-virtual {p0, v1, v0}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private synthetic lambda$start$1(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 211
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getLifecycle"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lifecycle:Ljava/lang/Object;

    return-object p0

    .line 212
    :cond_0
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p0

    const-string v0, "hashCode"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 213
    :cond_1
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p0

    const-string p2, "equals"

    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    const/4 p0, 0x0

    aget-object p2, p3, p0

    if-ne p1, p2, :cond_2

    const/4 p0, 0x1

    :cond_2
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 214
    :cond_3
    const-string p0, "OOSNativeInternetLifecycle"

    return-object p0
.end method

.method private synthetic lambda$start$2(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 228
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p2

    .line 229
    const-string v0, "hashCode"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 230
    :cond_0
    const-string v0, "equals"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 p0, 0x0

    aget-object p2, p3, p0

    if-ne p1, p2, :cond_1

    const/4 p0, 0x1

    :cond_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 231
    :cond_2
    const-string p1, "toString"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    const-string p0, "OOSNativeInternetWifiCallback"

    return-object p0

    .line 232
    :cond_3
    const-string p1, "onWifiEntriesChanged"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    const-string p1, "onWifiStateChanged"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 233
    :cond_4
    invoke-virtual {p0}, Ldev/oos/nativepanels/WifiBridge$Session;->schedulePublish()V

    :cond_5
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method close()V
    .locals 5

    const/4 v0, 0x1

    .line 301
    iput-boolean v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->closed:Z

    .line 302
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->publish:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 304
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lifecycle:Ljava/lang/Object;

    if-eqz v0, :cond_0

    const-string v0, "DESTROYED"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/WifiBridge$Session;->state(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 306
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v1}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v1

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v2, "OOSNativePanels"

    const-string v3, "Wi-Fi lifecycle cleanup"

    const/4 v4, 0x5

    invoke-virtual {v1, v4, v2, v3, v0}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 310
    :cond_0
    :goto_0
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->worker:Landroid/os/Handler;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-eq v0, v1, :cond_1

    .line 311
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->worker:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->quitSafely()V

    .line 312
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {p0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    sget v0, Ldev/oos/nativepanels/R$string;->wifi_stop:I

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void
.end method

.method publish()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 276
    iget-boolean v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->closed:Z

    if-nez v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->tracker:Ljava/lang/Object;

    if-eqz v0, :cond_2

    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetsessions(Ldev/oos/nativepanels/WifiBridge;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->controller:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, p0, :cond_0

    goto/16 :goto_0

    .line 277
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->tracker:Ljava/lang/Object;

    const-string v1, "getWifiEntries"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 278
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 279
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->tracker:Ljava/lang/Object;

    const-string v2, "getConnectedWifiEntry"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 281
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 282
    invoke-virtual {v1, v2, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 284
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetdelivering(Ldev/oos/nativepanels/WifiBridge;)Ljava/lang/ThreadLocal;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    .line 285
    iget-object v3, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v3}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetdelivering(Ldev/oos/nativepanels/WifiBridge;)Ljava/lang/ThreadLocal;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/WifiBridge$Session;->controller:Ljava/lang/Object;

    invoke-virtual {v3, v4}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 287
    :try_start_0
    iget-object v3, p0, Ldev/oos/nativepanels/WifiBridge$Session;->controller:Ljava/lang/Object;

    .line 288
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "onAccessPointsChanged"

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Class;

    const-class v6, Ljava/util/List;

    aput-object v6, v5, v2

    invoke-static {v3, v4, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/WifiBridge$Session;->controller:Ljava/lang/Object;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v4

    .line 287
    invoke-static {v2, v3, v4}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 292
    iget-object v2, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v2}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetdelivering(Ldev/oos/nativepanels/WifiBridge;)Ljava/lang/ThreadLocal;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 294
    iget v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lastCount:I

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-eq v0, v2, :cond_2

    .line 295
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    iput v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lastCount:I

    .line 296
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    sget v1, Ldev/oos/nativepanels/R$string;->wifi_count:I

    iget p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lastCount:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v1

    .line 292
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {p0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetdelivering(Ldev/oos/nativepanels/WifiBridge;)Ljava/lang/ThreadLocal;

    move-result-object p0

    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 293
    throw v1

    :cond_2
    :goto_0
    return-void
.end method

.method schedulePublish()V
    .locals 2

    .line 269
    iget-boolean v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->closed:Z

    if-nez v0, :cond_0

    .line 270
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->publish:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 271
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->publish:Ljava/lang/Runnable;

    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method start()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 205
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    const-string v1, "androidx.lifecycle.LifecycleOwner"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 206
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v1}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v1

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    new-instance v5, Ldev/oos/nativepanels/WifiBridge$Session$$ExternalSyntheticLambda0;

    invoke-direct {v5, p0}, Ldev/oos/nativepanels/WifiBridge$Session$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/WifiBridge$Session;)V

    .line 207
    invoke-static {v1, v3, v5}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->owner:Ljava/lang/Object;

    .line 216
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v1}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v1

    const-string v3, "androidx.lifecycle.LifecycleRegistry"

    .line 217
    invoke-virtual {v1, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    new-array v3, v2, [Ljava/lang/Class;

    aput-object v0, v3, v4

    .line 218
    invoke-virtual {v1, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->owner:Ljava/lang/Object;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    .line 219
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lifecycle:Ljava/lang/Object;

    .line 220
    const-string v0, "CREATED"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/WifiBridge$Session;->state(Ljava/lang/String;)V

    .line 221
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    const-string v1, "com.android.wifitrackerlib.WifiPickerTracker$WifiPickerTrackerCallback"

    .line 222
    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 223
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v1}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v1

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    new-array v3, v2, [Ljava/lang/Class;

    aput-object v0, v3, v4

    new-instance v5, Ldev/oos/nativepanels/WifiBridge$Session$$ExternalSyntheticLambda1;

    invoke-direct {v5, p0}, Ldev/oos/nativepanels/WifiBridge$Session$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/WifiBridge$Session;)V

    .line 224
    invoke-static {v1, v3, v5}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v1

    .line 236
    iget-object v3, p0, Ldev/oos/nativepanels/WifiBridge$Session;->controller:Ljava/lang/Object;

    const-string v5, "mAccessPointController"

    invoke-static {v3, v5}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    .line 237
    iput-object v3, p0, Ldev/oos/nativepanels/WifiBridge$Session;->accessPointController:Ljava/lang/Object;

    .line 238
    const-string v5, "mWifiPickerTrackerFactory"

    invoke-static {v3, v5}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    .line 239
    iget-object v5, p0, Ldev/oos/nativepanels/WifiBridge$Session;->controller:Ljava/lang/Object;

    const-string v6, "mContext"

    invoke-static {v5, v6}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/content/Context;

    .line 243
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    const/4 v7, 0x4

    new-array v7, v7, [Ljava/lang/Class;

    const-class v8, Landroid/content/Context;

    aput-object v8, v7, v4

    iget-object v8, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v8}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v8

    const-string v9, "androidx.lifecycle.Lifecycle"

    .line 246
    invoke-virtual {v8, v9}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    aput-object v8, v7, v2

    const/4 v2, 0x2

    aput-object v0, v7, v2

    const/4 v0, 0x3

    const-class v2, Ljava/lang/String;

    aput-object v2, v7, v0

    .line 242
    const-string v0, "create"

    invoke-static {v6, v0, v7}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lifecycle:Ljava/lang/Object;

    const-string v6, "OOSNativePanels"

    filled-new-array {v5, v2, v1, v6}, [Ljava/lang/Object;

    move-result-object v1

    .line 241
    invoke-static {v0, v3, v1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->tracker:Ljava/lang/Object;

    if-eqz v0, :cond_0

    .line 255
    const-string v1, "mWorkerHandler"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    iput-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->worker:Landroid/os/Handler;

    .line 256
    const-string v0, "RESUMED"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/WifiBridge$Session;->state(Ljava/lang/String;)V

    .line 257
    invoke-virtual {p0}, Ldev/oos/nativepanels/WifiBridge$Session;->schedulePublish()V

    .line 258
    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {p0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    sget v0, Ldev/oos/nativepanels/R$string;->wifi_start:I

    new-array v1, v4, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->note(I[Ljava/lang/Object;)V

    return-void

    .line 254
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {p0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object p0

    sget v1, Ldev/oos/nativepanels/R$string;->wifi_create_error:I

    new-array v2, v4, [Ljava/lang/Object;

    invoke-virtual {p0, v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method state(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 262
    iget-object v0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->this$0:Ldev/oos/nativepanels/WifiBridge;

    invoke-static {v0}, Ldev/oos/nativepanels/WifiBridge;->-$$Nest$fgetr(Ldev/oos/nativepanels/WifiBridge;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v0

    const-string v1, "androidx.lifecycle.Lifecycle$State"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 263
    invoke-virtual {v0, p1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 264
    iget-object v1, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lifecycle:Ljava/lang/Object;

    .line 265
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Class;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const-string v0, "setCurrentState"

    invoke-static {v1, v0, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/WifiBridge$Session;->lifecycle:Ljava/lang/Object;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 264
    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
