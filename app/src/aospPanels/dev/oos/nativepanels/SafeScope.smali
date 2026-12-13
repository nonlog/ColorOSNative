.class final Ldev/oos/nativepanels/SafeScope;
.super Ljava/lang/Object;
.source "SafeScope.java"


# static fields
.field private static final FIELDS:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x10

    .line 7
    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "deviceItemInteractor"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "deviceItemActionInteractor"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "bluetoothStateInteractor"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "bluetoothAutoOnInteractor"

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "audioSharingInteractor"

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "audioModeInteractor"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "audioSharingButtonViewModelFactory"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "bluetoothDeviceMetadataInteractor"

    aput-object v2, v0, v1

    const/16 v1, 0x8

    const-string v2, "dialogTransitionAnimator"

    aput-object v2, v0, v1

    const/16 v1, 0x9

    const-string v2, "logger"

    aput-object v2, v0, v1

    const/16 v1, 0xa

    const-string v2, "coroutineScope"

    aput-object v2, v0, v1

    const/16 v1, 0xb

    const-string v2, "mainDispatcher"

    aput-object v2, v0, v1

    const/16 v1, 0xc

    const-string v2, "backgroundDispatcher"

    aput-object v2, v0, v1

    const/16 v1, 0xd

    const-string v2, "sharedPreferences"

    aput-object v2, v0, v1

    const/16 v1, 0xe

    const-string v2, "bluetoothDialogDelegateFactory"

    aput-object v2, v0, v1

    const/16 v1, 0xf

    const-string v2, "bluetoothDetailsContentManagerFactory"

    aput-object v2, v0, v1

    sput-object v0, Ldev/oos/nativepanels/SafeScope;->FIELDS:[Ljava/lang/String;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static copyBluetoothModel(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 27
    sget-object v0, Ldev/oos/nativepanels/SafeScope;->FIELDS:[Ljava/lang/String;

    array-length v0, v0

    new-array v1, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_0

    .line 28
    sget-object v4, Ldev/oos/nativepanels/SafeScope;->FIELDS:[Ljava/lang/String;

    aget-object v4, v4, v3

    invoke-static {p1, v4}, Ldev/oos/nativepanels/Reflect;->get(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    aput-object v4, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    const/16 v3, 0xa

    .line 29
    aget-object v4, v1, v3

    invoke-static {p0, v4}, Ldev/oos/nativepanels/SafeScope;->isolated(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    aput-object v4, v1, v3

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object p1

    array-length v3, p1

    move v4, v2

    :goto_1
    if-ge v4, v3, :cond_5

    aget-object v5, p1, v4

    .line 31
    invoke-virtual {v5}, Ljava/lang/reflect/Constructor;->getParameterCount()I

    move-result v6

    if-eq v6, v0, :cond_1

    goto :goto_3

    .line 32
    :cond_1
    invoke-virtual {v5}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v6

    const/4 v7, 0x1

    move v8, v2

    move v9, v7

    :goto_2
    if-ge v8, v0, :cond_3

    .line 35
    aget-object v10, v1, v8

    if-eqz v10, :cond_2

    aget-object v11, v6, v8

    invoke-virtual {v11, v10}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    move v9, v2

    :cond_2
    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_3
    if-nez v9, :cond_4

    :goto_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 37
    :cond_4
    invoke-virtual {v5, v7}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    .line 39
    :try_start_0
    invoke-virtual {v5, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    throw p0

    .line 44
    :cond_5
    new-instance p1, Ljava/lang/NoSuchMethodException;

    sget v0, Ldev/oos/nativepanels/R$string;->bt_model_error:I

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->text(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private static isolated(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 48
    const-string v0, "kotlin.coroutines.CoroutineContext"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 49
    const-string v1, "kotlin.coroutines.CoroutineContext$Element"

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 50
    const-string v2, "kotlin.coroutines.CoroutineContext$Key"

    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 51
    const-string v3, "kotlinx.coroutines.CoroutineExceptionHandler"

    invoke-virtual {p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 52
    const-string v4, "Key"

    invoke-virtual {v3, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 53
    const-string v7, "kotlin.coroutines.CoroutineContext$Element$DefaultImpls"

    invoke-virtual {p0, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    .line 54
    iget-object v8, p0, Ldev/oos/nativepanels/PanelRuntime;->loader:Ljava/lang/ClassLoader;

    const/4 v9, 0x1

    new-array v10, v9, [Ljava/lang/Class;

    const/4 v11, 0x0

    aput-object v3, v10, v11

    new-instance v3, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0, v5, v1, v7}, Ldev/oos/nativepanels/SafeScope$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 55
    invoke-static {v8, v10, v3}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v1

    .line 77
    const-string v3, "getCoroutineContext"

    invoke-static {p1, v3}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    .line 78
    const-string v3, "kotlinx.coroutines.Job"

    invoke-virtual {p0, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    invoke-virtual {v4, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 80
    new-array v5, v9, [Ljava/lang/Class;

    aput-object v2, v5, v11

    const-string v2, "minusKey"

    invoke-static {v0, v2, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2, p1, v4}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 81
    const-string v2, "kotlinx.coroutines.SupervisorKt"

    .line 83
    invoke-virtual {p0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    new-array v4, v9, [Ljava/lang/Class;

    aput-object v3, v4, v11

    const-string v3, "SupervisorJob"

    invoke-static {v2, v3, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v3

    .line 82
    invoke-static {v2, v6, v3}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 86
    new-array v3, v9, [Ljava/lang/Class;

    aput-object v0, v3, v11

    const-string v4, "plus"

    invoke-static {v0, v4, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 87
    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3, p1, v2}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 88
    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3, p1, v1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 89
    const-string v1, "kotlinx.coroutines.CoroutineScopeKt"

    .line 90
    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    new-array v1, v9, [Ljava/lang/Class;

    aput-object v0, v1, v11

    const-string v0, "CoroutineScope"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 89
    invoke-static {p0, v6, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$isolated$0(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 59
    invoke-virtual {p5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    .line 60
    const-string v1, "handleException"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    .line 61
    aget-object p1, p6, v3

    check-cast p1, Ljava/lang/Throwable;

    const-string p2, "bluetooth"

    invoke-virtual {p0, p2, p1}, Ldev/oos/nativepanels/PanelRuntime;->failure(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v2

    .line 64
    :cond_0
    const-string p0, "getKey"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    return-object p1

    .line 65
    :cond_1
    const-string p0, "toString"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    const-string p0, "OOSNativePanelsBluetoothExceptionHandler"

    return-object p0

    .line 66
    :cond_2
    const-string p0, "hashCode"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    invoke-static {p4}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 67
    :cond_3
    const-string p0, "equals"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    const/4 p1, 0x0

    if-eqz p0, :cond_5

    aget-object p0, p6, p1

    if-ne p4, p0, :cond_4

    goto :goto_0

    :cond_4
    move v3, p1

    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 68
    :cond_5
    invoke-virtual {p5}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object p0

    .line 69
    array-length p5, p0

    add-int/2addr p5, v3

    new-array p5, p5, [Ljava/lang/Class;

    .line 70
    aput-object p2, p5, p1

    .line 71
    array-length p2, p0

    invoke-static {p0, p1, p5, v3, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 72
    array-length p0, p0

    add-int/2addr p0, v3

    new-array p0, p0, [Ljava/lang/Object;

    .line 73
    aput-object p4, p0, p1

    if-eqz p6, :cond_6

    .line 74
    array-length p2, p6

    invoke-static {p6, p1, p0, v3, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 75
    :cond_6
    invoke-static {p3, v0, p5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    invoke-static {p1, v2, p0}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
