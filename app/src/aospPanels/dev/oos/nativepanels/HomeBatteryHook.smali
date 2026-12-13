.class final Ldev/oos/nativepanels/HomeBatteryHook;
.super Ljava/lang/Object;
.source "HomeBatteryHook.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/HomeBatteryHook$Binding;
    }
.end annotation


# instance fields
.field private final batteryHosts:Ljava/util/IdentityHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/IdentityHashMap<",
            "Landroid/view/ViewGroup;",
            "Ldev/oos/nativepanels/HomeStatusBattery;",
            ">;"
        }
    .end annotation
.end field

.field private containerType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private displayedState:Ljava/lang/reflect/Method;

.field private volatile enabled:Ljava/lang/Boolean;

.field private getSlot:Ljava/lang/reflect/Method;

.field private homeMeter:Ldev/oos/nativepanels/HomeStatusBattery;

.field private volatile keyguardStatus:Ljava/lang/String;

.field private lockMeter:Ldev/oos/nativepanels/HomeStatusBattery;

.field private mobileType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private neighbourHookInstalled:Z

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;

.field private stateTag:I

.field private volatile status:Ljava/lang/String;

.field private visibleState:Ljava/lang/reflect/Field;

.field private final warnings:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$_n_PgljCUbzeCvPG2mct4Tdoqf0(Ldev/oos/nativepanels/HomeBatteryHook;ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/HomeBatteryHook;->lambda$hookBar$1(ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$uNM12n5YfKqbBJjCokKyATRSZqc(Ldev/oos/nativepanels/HomeBatteryHook;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/HomeBatteryHook;->lambda$observeNeighbour$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetruntime(Ldev/oos/nativepanels/HomeBatteryHook;)Ldev/oos/nativepanels/PanelRuntime;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fputkeyguardStatus(Ldev/oos/nativepanels/HomeBatteryHook;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->keyguardStatus:Ljava/lang/String;

    return-void
.end method

.method static bridge synthetic -$$Nest$fputstatus(Ldev/oos/nativepanels/HomeBatteryHook;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->status:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 1

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->warnings:Ljava/util/Set;

    .line 22
    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->batteryHosts:Ljava/util/IdentityHashMap;

    .line 29
    const-string v0, "unbound"

    iput-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->status:Ljava/lang/String;

    .line 31
    iput-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->keyguardStatus:Ljava/lang/String;

    .line 33
    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private enabled(Landroid/content/Context;)Z
    .locals 1

    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isStatusBarBatteryEnabled()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->enabled:Ljava/lang/Boolean;

    return v0
.end method


.method private findIcons(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;
    .locals 5

    .line 93
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "id"

    const-string v2, "com.android.systemui"

    const-string v3, "statusIcons"

    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    :goto_0
    const/4 v1, 0x0

    if-eq p1, p2, :cond_4

    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_4

    check-cast v2, Landroid/view/ViewGroup;

    .line 95
    invoke-virtual {v2, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    :goto_1
    if-ltz p1, :cond_3

    .line 96
    invoke-virtual {v2, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    .line 97
    iget-object v4, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    invoke-virtual {v4, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    check-cast v3, Landroid/view/ViewGroup;

    return-object v3

    :cond_0
    if-nez v0, :cond_1

    move-object v3, v1

    goto :goto_2

    .line 98
    :cond_1
    invoke-virtual {v3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    .line 99
    :goto_2
    iget-object v4, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    invoke-virtual {v4, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    check-cast v3, Landroid/view/ViewGroup;

    return-object v3

    :cond_2
    add-int/lit8 p1, p1, -0x1

    goto :goto_1

    :cond_3
    move-object p1, v2

    goto :goto_0

    :cond_4
    if-nez v0, :cond_5

    move-object p1, v1

    goto :goto_3

    .line 102
    :cond_5
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    .line 103
    :goto_3
    iget-object p0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    invoke-virtual {p0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_6

    check-cast p1, Landroid/view/ViewGroup;

    return-object p1

    :cond_6
    return-object v1
.end method

.method private hookBar(Ljava/lang/String;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 145
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "com.android.systemui.statusbar.phone."

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    .line 146
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    const-string v2, "onAttachedToWindow"

    invoke-virtual {p1, v2, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    if-eqz p2, :cond_0

    .line 147
    const-string v0, "native-panels:keyguard-battery"

    goto :goto_0

    :cond_0
    const-string v0, "native-panels:home-battery"

    :goto_0
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    sget-object v0, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 148
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance v0, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda1;

    invoke-direct {v0, p0, p2}, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/HomeBatteryHook;Z)V

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method private synthetic lambda$hookBar$1(ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 149
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 150
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    .line 151
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/HomeBatteryHook;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ldev/oos/nativepanels/HomeBatteryHook$Binding;

    invoke-direct {v1, p0, p2, p1}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;-><init>(Ldev/oos/nativepanels/HomeBatteryHook;Landroid/view/View;Z)V

    invoke-virtual {v1}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->start()V

    :cond_0
    return-object v0
.end method

.method private synthetic lambda$observeNeighbour$0(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 77
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 78
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    .line 79
    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->batteryHosts:Ljava/util/IdentityHashMap;

    invoke-virtual {v1, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/HomeStatusBattery;

    if-eqz v1, :cond_0

    .line 80
    invoke-virtual {p0, p1, v1}, Ldev/oos/nativepanels/HomeBatteryHook;->updateNeighbour(Landroid/view/ViewGroup;Ldev/oos/nativepanels/HomeStatusBattery;)V

    :cond_0
    return-object v0
.end method

.method static mobileSlot(Ljava/lang/String;)Z
    .locals 1

    .line 135
    const-string v0, "mobile"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "stacked_mobile"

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


# virtual methods
.method forgetNeighbour(Ldev/oos/nativepanels/HomeStatusBattery;)V
    .locals 2

    .line 107
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->batteryHosts:Ljava/util/IdentityHashMap;

    invoke-virtual {v0}, Ljava/util/IdentityHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 108
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->homeMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    const/4 v1, 0x0

    if-ne v0, p1, :cond_0

    iput-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->homeMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    .line 109
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->lockMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    if-ne v0, p1, :cond_1

    iput-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->lockMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    :cond_1
    return-void
.end method

.method install()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 139
    const-string v0, "PhoneStatusBarView"

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/HomeBatteryHook;->hookBar(Ljava/lang/String;Z)V

    .line 140
    :try_start_0
    const-string v0, "KeyguardStatusBarView"

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/HomeBatteryHook;->hookBar(Ljava/lang/String;Z)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 141
    const-string v1, "keyguard hook"

    invoke-virtual {p0, v1, v0}, Ldev/oos/nativepanels/HomeBatteryHook;->warning(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method observeNeighbour(Ldev/oos/nativepanels/HomeStatusBattery;Landroid/view/View;Z)V
    .locals 4

    if-eqz p3, :cond_0

    .line 58
    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->lockMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    goto :goto_0

    :cond_0
    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->homeMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    .line 60
    :goto_0
    :try_start_0
    iget-object p3, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    if-nez p3, :cond_1

    .line 61
    iget-object p3, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v0, "com.android.systemui.statusbar.phone.StatusIconContainer"

    invoke-virtual {p3, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p3

    iput-object p3, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    .line 63
    :cond_1
    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/HomeBatteryHook;->findIcons(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    move-result-object p3

    if-nez p3, :cond_2

    goto/16 :goto_1

    .line 65
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.statusbar.StatusIconDisplayable"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 66
    const-string v1, "getSlot"

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->getSlot:Ljava/lang/reflect/Method;

    .line 67
    const-string v1, "getVisibleState"

    new-array v3, v2, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->displayedState:Ljava/lang/reflect/Method;

    .line 68
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->mobileType:Ljava/lang/Class;

    .line 69
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const-string v0, "status_bar_view_state_tag"

    const-string v1, "id"

    const-string v3, "com.android.systemui"

    invoke-virtual {p2, v0, v1, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->stateTag:I

    .line 70
    iget-object p2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "$StatusIconState"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p2

    const-string v0, "visibleState"

    invoke-static {p2, v0}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->visibleState:Ljava/lang/reflect/Field;

    .line 71
    iget-object p2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->batteryHosts:Ljava/util/IdentityHashMap;

    invoke-virtual {p2, p3, p1}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    invoke-virtual {p1, p3}, Ldev/oos/nativepanels/HomeStatusBattery;->watchIcons(Landroid/view/ViewGroup;)V

    .line 73
    iget-boolean p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->neighbourHookInstalled:Z

    if-nez p1, :cond_3

    .line 74
    iget-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object p2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    const-string p3, "updateStates"

    new-array v0, v2, [Ljava/lang/Class;

    invoke-virtual {p2, p3, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    const-string p2, "native-panels:battery-neighbour"

    .line 75
    invoke-interface {p1, p2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    sget-object p2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 76
    invoke-interface {p1, p2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p1

    new-instance p2, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda0;

    invoke-direct {p2, p0}, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/HomeBatteryHook;)V

    invoke-interface {p1, p2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    const/4 p1, 0x1

    .line 83
    iput-boolean p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->neighbourHookInstalled:Z

    .line 84
    iget-object p2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p2, p2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object p3, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    const-string v0, "onLayout"

    const/4 v1, 0x5

    new-array v1, v1, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v3, v1, v2

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v3, v1, p1

    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v3, 0x2

    aput-object p1, v1, v3

    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v3, 0x3

    aput-object p1, v1, v3

    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v3, 0x4

    aput-object p1, v1, v3

    invoke-virtual {p3, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    invoke-virtual {p2, p1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 86
    iget-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object p2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->containerType:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    const-string v0, "$$ExternalSyntheticLambda0"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p2

    const-string p3, "run"

    new-array v0, v2, [Ljava/lang/Class;

    .line 87
    invoke-virtual {p2, p3, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p2

    .line 86
    invoke-virtual {p1, p2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 89
    const-string p2, "adjacent icon"

    invoke-virtual {p0, p2, p1}, Ldev/oos/nativepanels/HomeBatteryHook;->warning(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    :goto_1
    return-void
.end method

.method report()Ljava/lang/String;
    .locals 4

    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "AOSP status bar battery: enabled="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->enabled:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " home="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " keyguard="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->keyguardStatus:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "\nbattery spacing: home="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 37
    iget-object v2, p0, Ldev/oos/nativepanels/HomeBatteryHook;->homeMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    const-string v3, "unbound"

    if-nez v2, :cond_0

    move-object v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ldev/oos/nativepanels/HomeStatusBattery;->spacingReport()Ljava/lang/String;

    move-result-object v2

    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 38
    iget-object p0, p0, Ldev/oos/nativepanels/HomeBatteryHook;->lockMeter:Ldev/oos/nativepanels/HomeStatusBattery;

    if-nez p0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Ldev/oos/nativepanels/HomeStatusBattery;->spacingReport()Ljava/lang/String;

    move-result-object v3

    :goto_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method updateNeighbour(Landroid/view/ViewGroup;Ldev/oos/nativepanels/HomeStatusBattery;)V
    .locals 7

    .line 113
    const-string v0, "none"

    const/4 v1, 0x0

    .line 116
    :try_start_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getVisibility()I

    move-result v2

    if-nez v2, :cond_7

    .line 117
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    :goto_0
    if-ltz v2, :cond_7

    .line 118
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    .line 119
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    move-result v5

    if-nez v5, :cond_6

    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v5

    if-lez v5, :cond_6

    iget-object v5, p0, Ldev/oos/nativepanels/HomeBatteryHook;->getSlot:Ljava/lang/reflect/Method;

    .line 120
    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    goto :goto_4

    .line 121
    :cond_0
    iget v5, p0, Ldev/oos/nativepanels/HomeBatteryHook;->stateTag:I

    if-nez v5, :cond_1

    const/4 v5, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v4, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v5

    .line 122
    :goto_1
    iget-object v6, p0, Ldev/oos/nativepanels/HomeBatteryHook;->visibleState:Ljava/lang/reflect/Field;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    .line 123
    iget-object v6, p0, Ldev/oos/nativepanels/HomeBatteryHook;->visibleState:Ljava/lang/reflect/Field;

    invoke-virtual {v6, v5}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v5

    goto :goto_2

    :cond_2
    iget-object v5, p0, Ldev/oos/nativepanels/HomeBatteryHook;->displayedState:Ljava/lang/reflect/Method;

    new-array v6, v1, [Ljava/lang/Object;

    invoke-virtual {v5, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_2
    const/4 v6, 0x2

    if-ne v5, v6, :cond_3

    goto :goto_4

    :cond_3
    if-nez v5, :cond_4

    .line 125
    iget-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->getSlot:Ljava/lang/reflect/Method;

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {p1, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    goto :goto_3

    :cond_4
    const-string p1, "dot"

    :goto_3
    move-object v0, p1

    if-nez v5, :cond_7

    .line 126
    invoke-static {v0}, Ldev/oos/nativepanels/HomeBatteryHook;->mobileSlot(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_5

    iget-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->mobileType:Ljava/lang/Class;

    invoke-virtual {p1, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p0, :cond_7

    :cond_5
    move v1, v3

    goto :goto_5

    :cond_6
    :goto_4
    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 130
    const-string v2, "adjacent icon"

    invoke-virtual {p0, v2, p1}, Ldev/oos/nativepanels/HomeBatteryHook;->warning(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    :cond_7
    :goto_5
    invoke-virtual {p2, v0, v1}, Ldev/oos/nativepanels/HomeStatusBattery;->neighbour(Ljava/lang/String;Z)V

    return-void
.end method

.method declared-synchronized warning(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    const-string v0, "Status bar battery "

    monitor-enter p0

    .line 42
    :try_start_0
    const-string v1, "keyguard "

    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "keyguard "

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->keyguardStatus:Ljava/lang/String;

    goto :goto_0

    .line 43
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->status:Ljava/lang/String;

    .line 44
    :goto_0
    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->warnings:Ljava/util/Set;

    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const-string v2, "OOSNativePanels"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x5

    invoke-virtual {v1, v0, v2, p1, p2}, Lio/github/libxposed/api/XposedModule;->log(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    :cond_1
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
