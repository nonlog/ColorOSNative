.class final Ldev/oos/nativepanels/CombinedSettingsLaunch;
.super Ljava/lang/Object;
.source "CombinedSettingsLaunch.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;
    }
.end annotation


# instance fields
.field private final activityCollapse:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final dispatch:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;",
            ">;"
        }
    .end annotation
.end field

.field private enteringCollapse:Z

.field private exitController:Ljava/lang/Object;

.field private exitScene:F

.field private exitTranslation:F

.field private frame:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private frames:I

.field private height:Ljava/lang/reflect/Method;

.field private hidden:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private lastHeight:F

.field private launches:I

.field private panel:Ljava/lang/Object;

.field private volatile pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

.field private final position:[I

.field private presses:I

.field private programmaticCloses:I

.field private final r:Ldev/oos/nativepanels/PanelRuntime;

.field private startHeight:F

.field private startY:I

.field private updateExpansion:Ljava/lang/reflect/Method;

.field private watchUntil:J


# direct methods
.method public static synthetic $r8$lambda$26LB3TwVY9CFFU-Wuai820CeTDY(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$install$0(Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$2IDdWRWWu0a0ZRMETDLa3ojZ8ow(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Method;Ljava/lang/Object;Landroid/content/Intent;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$install$3(Ljava/lang/reflect/Method;Ljava/lang/Object;Landroid/content/Intent;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$4XNUNPzsS6ab7ySljvpKcVExWY0(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$install$4(Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$5CwGQ0BE182pDs3a6G_9gR_U08A(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/ThreadLocal;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$installMediaDismiss$9(Ljava/lang/ThreadLocal;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$5f8UPHeZscwRzYbkY5zKG4KzydY(Ldev/oos/nativepanels/CombinedSettingsLaunch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$7YDp1mzbc4ob3cuRz9pOaKQkPxE(Ldev/oos/nativepanels/CombinedSettingsLaunch;Landroid/view/View;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$installTravel$12(Landroid/view/View;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic $r8$lambda$KsilhBwjVs1O8UJNqTDjlOREYFo(Ldev/oos/nativepanels/CombinedSettingsLaunch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$L6v_F1m4_iRDWy7IKLUlwiAAds8(Ldev/oos/nativepanels/CombinedSettingsLaunch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$installTravel$11(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$PU81S789kWPBUHDMxHHGvI9MYTA(Ldev/oos/nativepanels/CombinedSettingsLaunch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$install$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$SALIbWEnhTp2WW5Z7h88wCI5JCc(Ldev/oos/nativepanels/CombinedSettingsLaunch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$installTravel$13(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$T3XoRb0MIQODiWsSf3s4I7YN3TQ(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$installDismiss$7(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$iFWWuIawRcy32gdFDZ3a7k6hA5s(Ldev/oos/nativepanels/CombinedSettingsLaunch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$keZifp7tLx4Lmi6r8rrXzwEI06Y(Ldev/oos/nativepanels/CombinedSettingsLaunch;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lambda$installDismiss$8(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 2

    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x2

    .line 15
    new-array v0, v0, [I

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->position:[I

    .line 17
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->activityCollapse:Ljava/lang/ThreadLocal;

    .line 18
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->dispatch:Ljava/lang/ThreadLocal;

    .line 19
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    .line 20
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->hidden:Ljava/lang/ref/WeakReference;

    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 23
    iput v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    .line 35
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method static closingExpansion(FF)F
    .locals 1

    .line 38
    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    cmpg-float v0, p1, v0

    if-ltz v0, :cond_1

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v0, p1, v0

    if-gtz v0, :cond_1

    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 39
    :cond_0
    invoke-static {p0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p0

    :cond_1
    :goto_0
    return p0
.end method

.method private finishOrCancel(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 252
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->height:Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    const/4 v0, 0x0

    cmpg-float p1, p1, v0

    if-gtz p1, :cond_0

    const/4 v1, 0x1

    .line 253
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitController:Ljava/lang/Object;

    if-eqz v1, :cond_1

    .line 254
    new-instance v0, Ljava/lang/ref/WeakReference;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-direct {v0, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->hidden:Ljava/lang/ref/WeakReference;

    .line 255
    :cond_1
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->stopWatching()V

    if-nez v1, :cond_2

    .line 256
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->refreshScene(Ljava/lang/Object;)V

    :cond_2
    return-void
.end method

.method static fullyExpanded(F)Z
    .locals 1

    const v0, 0x3f7fbe77    # 0.999f

    cmpl-float v0, p0, v0

    if-ltz v0, :cond_0

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float p0, p0, v0

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private synthetic lambda$install$0(Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 133
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->active()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-nez v0, :cond_0

    .line 134
    iget v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->presses:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->presses:I

    .line 135
    new-instance v1, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    new-instance v2, Ljava/lang/ref/WeakReference;

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    new-instance v3, Ljava/lang/ref/WeakReference;

    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v3, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 136
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v4

    const-wide/16 v6, 0x9c4

    add-long/2addr v4, v6

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;JLdev/oos/nativepanels/CombinedSettingsLaunch-IA;)V

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    .line 137
    :try_start_0
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->watch()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    .line 139
    :cond_0
    :goto_0
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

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

    .line 142
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->reset()V

    .line 143
    :cond_1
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

    .line 148
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    if-eqz v0, :cond_1

    .line 149
    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->fresh()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->-$$Nest$fgettile(Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;)Ljava/lang/ref/WeakReference;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    if-eq v1, v2, :cond_0

    goto :goto_0

    .line 150
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->dispatch:Ljava/lang/ThreadLocal;

    invoke-virtual {v1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 151
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->dispatch:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    :catchall_0
    move-exception p1

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->dispatch:Ljava/lang/ThreadLocal;

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    throw p1

    .line 149
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$3(Ljava/lang/reflect/Method;Ljava/lang/Object;Landroid/content/Intent;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 170
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 175
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    if-nez v0, :cond_1

    .line 170
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->active()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 175
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v0, "shadeControllerImplProvider"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v4, 0x1

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    filled-new-array {v0, v2, v5, v3}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {p4, p1, v0}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    filled-new-array {p3, v3}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p5, p2, p1}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    iget p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->launches:I

    add-int/2addr p1, v4

    iput p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->launches:I

    return-object v1

    .line 171
    :cond_1
    :goto_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {p3, p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p1, p2, p0}, Ldev/oos/nativepanels/Reflect;->invoke(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method private synthetic lambda$install$4(Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 163
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    if-eqz v0, :cond_3

    .line 164
    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->fresh()Z

    move-result v1

    if-eqz v1, :cond_3

    const/4 v1, 0x1

    invoke-interface {p5, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v2}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 165
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->dispatch:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v0, :cond_2

    const/4 v2, 0x0

    invoke-interface {p5, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-interface {p5, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->-$$Nest$fgetsource(Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eq v2, v0, :cond_2

    :cond_1
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_2
    const/4 v0, 0x0

    .line 166
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    .line 167
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 168
    invoke-interface {p5, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    move-object v7, p1

    check-cast v7, Landroid/content/Intent;

    .line 169
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    new-instance v3, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda4;

    move-object v4, p0

    move-object v5, p2

    move-object v8, p3

    move-object v9, p4

    invoke-direct/range {v3 .. v9}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Method;Ljava/lang/Object;Landroid/content/Intent;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    const-string p0, "combined"

    invoke-virtual {p1, p5, p0, v0, v3}, Ldev/oos/nativepanels/PanelRuntime;->redirect(Lio/github/libxposed/api/XposedInterface$Chain;Ljava/lang/String;Ljava/lang/Object;Ldev/oos/nativepanels/PanelRuntime$Work;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 164
    :cond_3
    :goto_0
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$5(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 189
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    if-eqz v0, :cond_3

    .line 190
    invoke-virtual {v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->fresh()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    if-eqz v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    .line 191
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->activityCollapse:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    .line 192
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->activityCollapse:Ljava/lang/ThreadLocal;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 193
    :try_start_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 194
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->activityCollapse:Ljava/lang/ThreadLocal;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    return-object p1

    :cond_1
    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->activityCollapse:Ljava/lang/ThreadLocal;

    if-nez v0, :cond_2

    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_0

    :cond_2
    invoke-virtual {p0, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 195
    :goto_0
    throw p1

    .line 190
    :cond_3
    :goto_1
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$6(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 199
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->activityCollapse:Ljava/lang/ThreadLocal;

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v1, 0x3

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 200
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    .line 201
    iget v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->launches:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->launches:I

    const/4 p0, 0x0

    .line 202
    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x2

    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 199
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installDismiss$7(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 221
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    .line 222
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    .line 223
    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->sceneFraction()F

    move-result v2

    .line 224
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->height:Ljava/lang/reflect/Method;

    if-eqz v3, :cond_6

    invoke-static {v2}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->fullyExpanded(F)Z

    move-result v3

    if-eqz v3, :cond_6

    iget v3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_0

    goto/16 :goto_1

    .line 225
    :cond_0
    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->touchOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v3

    .line 226
    invoke-virtual {p1, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz v3, :cond_5

    if-eqz p1, :cond_5

    .line 227
    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {v0, p2}, Ldev/oos/nativepanels/ShadeLayout;->isSelected(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_5

    iget-object p2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    .line 228
    invoke-virtual {p2}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result p2

    if-nez p2, :cond_5

    const/4 p2, 0x0

    new-array v4, p2, [Ljava/lang/Object;

    invoke-virtual {p3, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-nez p3, :cond_1

    goto :goto_0

    .line 229
    :cond_1
    invoke-direct {p0, v3, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->watch(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_2

    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 230
    :cond_2
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitController:Ljava/lang/Object;

    .line 231
    iput v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    .line 232
    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->contentOffset()F

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitTranslation:F

    .line 233
    iget p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->programmaticCloses:I

    const/4 p3, 0x1

    add-int/2addr p1, p3

    iput p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->programmaticCloses:I

    .line 234
    iput-boolean p3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->enteringCollapse:Z

    .line 235
    :try_start_0
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 237
    iput-boolean p2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->enteringCollapse:Z

    .line 238
    iget-object p3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    if-ne p3, v1, :cond_3

    new-array p2, p2, [Ljava/lang/Object;

    invoke-virtual {p4, v1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_3

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->finishOrCancel(Ljava/lang/Object;)V

    :cond_3
    return-object p1

    :catchall_0
    move-exception p1

    .line 237
    iput-boolean p2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->enteringCollapse:Z

    .line 238
    iget-object p3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    if-ne p3, v1, :cond_4

    new-array p2, p2, [Ljava/lang/Object;

    invoke-virtual {p4, v1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_4

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->finishOrCancel(Ljava/lang/Object;)V

    .line 239
    :cond_4
    throw p1

    .line 228
    :cond_5
    :goto_0
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 224
    :cond_6
    :goto_1
    invoke-interface {p5}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installDismiss$8(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 242
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 243
    iget-boolean v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->enteringCollapse:Z

    if-nez v1, :cond_0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v2

    if-ne v1, v2, :cond_0

    iget v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x0

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_0

    .line 244
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->finishOrCancel(Ljava/lang/Object;)V

    :cond_0
    return-object v0
.end method

.method static synthetic lambda$installMediaDismiss$10(Ljava/lang/ThreadLocal;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 280
    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/PendingIntent;

    if-eqz p0, :cond_0

    const/4 v0, 0x0

    .line 281
    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    if-ne p0, v0, :cond_0

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    filled-new-array {p0, v0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 282
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installMediaDismiss$9(Ljava/lang/ThreadLocal;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    const/4 v0, 0x1

    .line 266
    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/PendingIntent;

    .line 267
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    if-eqz v0, :cond_3

    .line 268
    invoke-virtual {v0}, Landroid/app/PendingIntent;->isActivity()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeLayout;->sceneFraction()F

    move-result v2

    invoke-static {v2}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->fullyExpanded(F)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 269
    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadeLayout;->active()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {p0}, Ldev/oos/nativepanels/PanelRuntime;->locked()Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_1

    .line 270
    :cond_0
    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/PendingIntent;

    .line 271
    invoke-virtual {p1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 272
    :try_start_0
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p0, :cond_1

    .line 273
    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    return-object p2

    :cond_1
    invoke-virtual {p1, p0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object p2

    :catchall_0
    move-exception p2

    if-nez p0, :cond_2

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    goto :goto_0

    :cond_2
    invoke-virtual {p1, p0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :goto_0
    throw p2

    .line 269
    :cond_3
    :goto_1
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installTravel$11(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 294
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 295
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    if-ne v1, p1, :cond_2

    .line 296
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    if-eqz p1, :cond_1

    .line 297
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_1

    iget v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    iget-wide v3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->watchUntil:J

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    goto :goto_0

    .line 298
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    return-object v0

    .line 297
    :cond_1
    :goto_0
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->stopWatching()V

    :cond_2
    return-object v0
.end method

.method private synthetic lambda$installTravel$12(Landroid/view/View;Ljava/lang/Object;)V
    .locals 1

    .line 312
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-direct {p0, p2}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->refreshScene(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method private synthetic lambda$installTravel$13(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 304
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->hidden:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 305
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 306
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    if-eqz v1, :cond_6

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v1

    if-eq v0, v1, :cond_1

    goto/16 :goto_0

    .line 307
    :cond_1
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->height:Ljava/lang/reflect/Method;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    .line 308
    iget v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    const/high16 v4, 0x3f800000    # 1.0f

    if-nez v2, :cond_2

    iget v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lastHeight:F

    add-float/2addr v2, v4

    cmpl-float v2, v1, v2

    if-lez v2, :cond_2

    .line 310
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitController:Ljava/lang/Object;

    .line 311
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->stopWatching()V

    .line 312
    new-instance v2, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda10;

    invoke-direct {v2, p0, v0, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda10;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;Landroid/view/View;Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 313
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 315
    :cond_2
    iget v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v5

    iget-wide v7, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->watchUntil:J

    cmp-long v2, v5, v7

    if-gtz v2, :cond_3

    iget v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lastHeight:F

    add-float/2addr v2, v4

    cmpl-float v2, v1, v2

    if-lez v2, :cond_4

    .line 316
    :cond_3
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->stopWatching()V

    .line 317
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 319
    :cond_4
    iput v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lastHeight:F

    .line 320
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->position:[I

    invoke-virtual {v0, v2}, Landroid/view/View;->getLocationInWindow([I)V

    .line 321
    iget v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->startHeight:F

    iget v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->startY:I

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->position:[I

    const/4 v5, 0x1

    aget v4, v4, v5

    invoke-static {v0, v1, v2, v4}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->remainingTravel(FFII)F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v2, v0, v1

    if-nez v2, :cond_5

    .line 322
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 323
    :cond_5
    iget v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frames:I

    add-int/2addr v2, v5

    iput v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frames:I

    .line 324
    invoke-interface {p1, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/graphics/Canvas;

    .line 325
    invoke-virtual {p0}, Landroid/graphics/Canvas;->save()I

    move-result v2

    .line 327
    :try_start_0
    invoke-virtual {p0, v1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 328
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 329
    invoke-virtual {p0, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-object p1

    :catchall_0
    move-exception p1

    invoke-virtual {p0, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    throw p1

    .line 306
    :cond_6
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private refreshScene(Ljava/lang/Object;)V
    .locals 2

    if-nez p1, :cond_0

    goto :goto_0

    .line 69
    :cond_0
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->updateExpansion:Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 70
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/ShadeLayout;->warn(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method static remainingTravel(FFII)F
    .locals 2

    .line 43
    invoke-static {p0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {p1}, Ljava/lang/Float;->isFinite(F)Z

    move-result v0

    if-eqz v0, :cond_1

    cmpg-float v0, p0, v1

    if-lez v0, :cond_1

    cmpl-float v0, p1, p0

    if-ltz v0, :cond_0

    goto :goto_0

    .line 44
    :cond_0
    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    sub-float/2addr p1, p0

    sub-int/2addr p3, p2

    int-to-float p0, p3

    sub-float/2addr p1, p0

    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    move-result p0

    return p0

    :cond_1
    :goto_0
    return v1
.end method

.method private revealFrame()V
    .locals 1

    .line 54
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->hidden:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    .line 56
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->hidden:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->clear()V

    .line 57
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method private stopWatching()V
    .locals 2

    .line 74
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 75
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->clear()V

    const/4 v1, 0x0

    .line 76
    iput-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    .line 77
    iput-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitController:Ljava/lang/Object;

    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 78
    iput v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    if-eqz v0, :cond_0

    .line 79
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method private watch()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 108
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->combinedQs:Ldev/oos/nativepanels/CombinedQs;

    iget-object v0, v0, Ldev/oos/nativepanels/CombinedQs;->layout:Ldev/oos/nativepanels/ShadeLayout;

    invoke-virtual {v0}, Ldev/oos/nativepanels/ShadeLayout;->touchOwner()Ldev/oos/nativepanels/ShadeDecor;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 110
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "shadeControllerImplProvider"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->provider(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "getNpvc"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->call(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    .line 111
    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->watch(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;)Z

    return-void
.end method

.method private watch(Ldev/oos/nativepanels/ShadeDecor;Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 115
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->height:Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    .line 116
    invoke-static {v0}, Ljava/lang/Float;->isFinite(F)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    cmpg-float v2, v0, v2

    if-gtz v2, :cond_0

    goto :goto_0

    .line 117
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->stopWatching()V

    .line 118
    iget-object v2, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->position:[I

    invoke-virtual {v2, v3}, Landroid/widget/FrameLayout;->getLocationInWindow([I)V

    .line 119
    new-instance v2, Ljava/lang/ref/WeakReference;

    iget-object p1, p1, Ldev/oos/nativepanels/ShadeDecor;->frame:Landroid/widget/FrameLayout;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    .line 120
    iget-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->position:[I

    const/4 v2, 0x1

    aget p1, p1, v2

    iput p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->startY:I

    .line 121
    iput v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->lastHeight:F

    iput v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->startHeight:F

    .line 122
    iput v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frames:I

    .line 123
    iput-object p2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    .line 124
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide p1

    const-wide/16 v0, 0x9c4

    add-long/2addr p1, v0

    iput-wide p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->watchUntil:J

    return v2

    :cond_1
    :goto_0
    return v1
.end method


# virtual methods
.method install()V
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v1, p0

    .line 129
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.animation.Expandable"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    .line 130
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.panels.ui.viewmodel.TileViewModel"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 131
    const-string v2, "tile"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    .line 132
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    const/4 v7, 0x1

    new-array v4, v7, [Ljava/lang/Class;

    const/4 v8, 0x0

    aput-object v6, v4, v8

    const-string v5, "settingsClick"

    invoke-virtual {v0, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v3, v4}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v4, "native-panels:qs-settings-source"

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v4, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda0;

    invoke-direct {v4, v1, v2}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;)V

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 141
    iget-object v2, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v3, v7, [Ljava/lang/Class;

    aput-object v6, v3, v8

    const-string v4, "mainClick"

    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:qs-settings-clear"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda5;

    invoke-direct {v2, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 146
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.tileimpl.QSTileImpl"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    new-array v2, v7, [Ljava/lang/Class;

    aput-object v6, v2, v8

    const-string v3, "handleLongClick"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 147
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v9}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:qs-settings-dispatch"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda6;

    invoke-direct {v2, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 154
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.oplus.systemui.qs.anim.OplusQSActivityStarter"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 155
    const-string v2, "activityStarter"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    .line 156
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v4, "com.android.systemui.plugins.ActivityStarter"

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v10, 0x2

    new-array v5, v10, [Ljava/lang/Class;

    const-class v11, Landroid/content/Intent;

    aput-object v11, v5, v8

    sget-object v11, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v11, v5, v7

    const-string v11, "startActivity"

    invoke-virtual {v3, v11, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 157
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v3, v4}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    new-array v4, v10, [Ljava/lang/Class;

    const-class v11, Landroid/content/Intent;

    aput-object v11, v4, v8

    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v11, v4, v7

    const-string v11, "postStartActivityDismissingKeyguard"

    invoke-virtual {v3, v11, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 159
    iget-object v4, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v12, "com.android.systemui.shade.ShadeController"

    invoke-virtual {v4, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v13, 0x4

    new-array v14, v13, [Ljava/lang/Class;

    sget-object v15, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v15, v14, v8

    sget-object v15, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v15, v14, v7

    sget-object v15, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v15, v14, v10

    sget-object v15, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    move/from16 v16, v7

    const/4 v7, 0x3

    aput-object v15, v14, v7

    const-string v15, "animateCollapseShade"

    invoke-virtual {v4, v15, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 161
    iget-object v14, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v14, v14, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    move/from16 v17, v10

    new-array v10, v7, [Ljava/lang/Class;

    aput-object v6, v10, v8

    const-class v18, Landroid/content/Intent;

    aput-object v18, v10, v16

    sget-object v18, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v18, v10, v17

    invoke-virtual {v0, v11, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v14, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v10, "native-panels:qs-settings-launch"

    .line 162
    invoke-interface {v0, v10}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v10

    new-instance v0, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda7;

    invoke-direct/range {v0 .. v5}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    invoke-interface {v10, v0}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 181
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v9}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 182
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v2, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.oplus.systemui.qs.tileex.QSTileExImpl"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    new-array v3, v7, [Ljava/lang/Class;

    aput-object v6, v3, v8

    const-class v4, Landroid/content/Intent;

    aput-object v4, v3, v16

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v3, v17

    invoke-virtual {v2, v11, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 186
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.shade.ShadeControllerImpl"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 187
    const-string v2, "collapseShadeForActivityStart"

    new-array v3, v8, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 188
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    const-string v4, "native-panels:qs-settings-activity"

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v3

    new-instance v4, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda8;

    invoke-direct {v4, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda8;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V

    invoke-interface {v3, v4}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 197
    iget-object v3, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v4, v13, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v5, v4, v8

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v5, v4, v16

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v4, v17

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v4, v7

    invoke-virtual {v0, v15, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v3, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v3, "native-panels:qs-settings-delay"

    .line 198
    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v3, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda9;

    invoke-direct {v3, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda9;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V

    invoke-interface {v0, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 204
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, v2}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 205
    iget-object v0, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v1, v1, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1, v12}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "animateCollapseShadeForcedDelayed"

    new-array v3, v8, [Ljava/lang/Class;

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method installDismiss()V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 212
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.shade.NotificationPanelViewController"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 213
    const-string v1, "mQsController"

    invoke-static {v0, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    .line 214
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "mQs"

    invoke-static {v1, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    .line 215
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v1

    const/4 v8, 0x0

    new-array v2, v8, [Ljava/lang/Class;

    const-string v3, "updateExpansion"

    invoke-virtual {v1, v3, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->updateExpansion:Ljava/lang/reflect/Method;

    const/4 v9, 0x1

    .line 216
    invoke-virtual {v1, v9}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    .line 217
    const-string v1, "canBeCollapsed$1"

    new-array v2, v8, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    .line 218
    const-string v1, "isClosing"

    new-array v2, v8, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    const/4 v1, 0x3

    .line 219
    new-array v2, v1, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v8

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v9

    const-class v3, Ljava/lang/String;

    const/4 v10, 0x2

    aput-object v3, v2, v10

    const-string v11, "collapse"

    invoke-virtual {v0, v11, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 220
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    const-string v3, "native-panels:qs-expanded-dismiss"

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v12

    new-instance v2, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda2;

    move-object v3, p0

    invoke-direct/range {v2 .. v7}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    invoke-interface {v12, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 241
    iget-object p0, v3, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v2, v9, [Ljava/lang/Class;

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v4, v2, v8

    const-string v4, "setClosing"

    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {p0, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p0

    const-string v2, "native-panels:qs-dismiss-finish"

    invoke-interface {p0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object p0

    new-instance v2, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda3;

    invoke-direct {v2, v3}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda3;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V

    invoke-interface {p0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 247
    iget-object p0, v3, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v1, v1, [Ljava/lang/Class;

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v2, v1, v8

    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v2, v1, v9

    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v2, v1, v10

    invoke-virtual {v0, v11, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {p0, v0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 248
    iget-object p0, v3, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v0, v3, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.shade.ShadeControllerImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    new-array v1, v9, [Ljava/lang/Class;

    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v2, v1, v8

    const-string v2, "collapseWithDuration"

    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {p0, v0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method installMediaDismiss()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 260
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 261
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.animation.Expandable"

    invoke-virtual {v1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 262
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v3, "com.android.systemui.animation.ActivityTransitionAnimator$Controller"

    invoke-virtual {v2, v3}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const/4 v3, 0x2

    .line 263
    new-array v4, v3, [Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v1, v4, v5

    const-class v1, Landroid/app/PendingIntent;

    const/4 v6, 0x1

    aput-object v1, v4, v6

    const-string v1, "startClickIntent"

    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 264
    new-instance v1, Ljava/lang/ThreadLocal;

    invoke-direct {v1}, Ljava/lang/ThreadLocal;-><init>()V

    .line 265
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v4, v4, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v4, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    const-string v7, "native-panels:qs-media-click"

    invoke-interface {v4, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v4

    new-instance v7, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda11;

    invoke-direct {v7, p0, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda11;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/ThreadLocal;)V

    invoke-interface {v4, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 277
    iget-object v4, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v7, "com.android.systemui.statusbar.phone.ActivityStarterImpl"

    invoke-virtual {v4, v7}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    new-array v3, v3, [Ljava/lang/Class;

    const-class v7, Landroid/app/PendingIntent;

    aput-object v7, v3, v5

    aput-object v2, v3, v6

    .line 278
    const-string v2, "postStartActivityDismissingKeyguard"

    invoke-virtual {v4, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 279
    iget-object v3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v3, v3, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v3, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    const-string v3, "native-panels:qs-media-shade-exit"

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    new-instance v3, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda12;

    invoke-direct {v3, v1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda12;-><init>(Ljava/lang/ThreadLocal;)V

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 284
    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    .line 285
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0"

    invoke-virtual {p0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    new-array v1, v6, [Ljava/lang/Class;

    const-class v2, Ljava/lang/Object;

    aput-object v2, v1, v5

    .line 286
    const-string v2, "invoke"

    invoke-virtual {p0, v2, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    .line 285
    invoke-virtual {v0, p0}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z

    return-void
.end method

.method installTravel()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 290
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v1, "com.android.systemui.shade.NotificationPanelViewController"

    invoke-virtual {v0, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    .line 291
    new-array v2, v1, [Ljava/lang/Class;

    const-string v3, "getExpandedHeight"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->height:Ljava/lang/reflect/Method;

    const/4 v2, 0x2

    .line 292
    new-array v2, v2, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v3, v2, v1

    const-class v3, Ljava/lang/Boolean;

    const/4 v4, 0x1

    aput-object v3, v2, v4

    const-string v3, "setExpandedHeightInternal"

    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 293
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:qs-settings-height"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda13;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda13;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 302
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    const-string v2, "com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough"

    invoke-virtual {v0, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 303
    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->r:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    new-array v3, v4, [Ljava/lang/Class;

    const-class v4, Landroid/graphics/Canvas;

    aput-object v4, v3, v1

    const-string v1, "dispatchDraw"

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:qs-settings-travel"

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    return-void
.end method

.method interruptForTouch()V
    .locals 1

    .line 62
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitController:Ljava/lang/Object;

    .line 63
    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->reset()V

    .line 64
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->refreshScene(Ljava/lang/Object;)V

    return-void
.end method

.method isTracking(Landroid/view/View;)Z
    .locals 1

    .line 82
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->panel:Ljava/lang/Object;

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method panelState(ZZZ)V
    .locals 0

    if-nez p2, :cond_0

    if-eqz p3, :cond_1

    .line 97
    :cond_0
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->revealFrame()V

    :cond_1
    if-eqz p1, :cond_4

    if-eqz p2, :cond_2

    if-nez p3, :cond_2

    goto :goto_0

    :cond_2
    if-nez p2, :cond_3

    if-nez p3, :cond_3

    .line 100
    iget p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_3

    new-instance p1, Ljava/lang/ref/WeakReference;

    iget-object p2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frame:Ljava/lang/ref/WeakReference;

    invoke-virtual {p2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->hidden:Ljava/lang/ref/WeakReference;

    :cond_3
    const/4 p1, 0x0

    .line 101
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    .line 102
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->stopWatching()V

    :cond_4
    :goto_0
    return-void
.end method

.method report()Ljava/lang/String;
    .locals 2

    .line 105
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "QS launch: longPress="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->presses:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " immediate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->launches:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " expandedDismiss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->programmaticCloses:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " movingFrames="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->frames:I

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method reset()V
    .locals 1

    const/4 v0, 0x0

    .line 48
    iput-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->pending:Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    .line 49
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->revealFrame()V

    .line 50
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->stopWatching()V

    return-void
.end method

.method sceneDuringExit(FF)F
    .locals 1

    .line 89
    iget v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    cmpl-float p2, p2, v0

    if-lez p2, :cond_0

    iget p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    return p0

    :cond_0
    return p1
.end method

.method translationDuringExit(F)F
    .locals 1

    .line 93
    iget v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitScene:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    return p1

    :cond_0
    iget p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch;->exitTranslation:F

    return p0
.end method
