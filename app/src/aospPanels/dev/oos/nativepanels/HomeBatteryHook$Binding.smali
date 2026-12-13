.class final Ldev/oos/nativepanels/HomeBatteryHook$Binding;
.super Ljava/lang/Object;
.source "HomeBatteryHook.java"

# interfaces
.implements Ljava/lang/Runnable;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/HomeBatteryHook;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "Binding"
.end annotation


# instance fields
.field final bar:Landroid/view/View;

.field final keyguard:Z

.field nextCheck:J

.field posted:Z

.field final synthetic this$0:Ldev/oos/nativepanels/HomeBatteryHook;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/HomeBatteryHook;Landroid/view/View;Z)V
    .locals 0

    .line 161
    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->this$0:Ldev/oos/nativepanels/HomeBatteryHook;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    iput-boolean p3, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->keyguard:Z

    return-void
.end method

.method private schedule()V
    .locals 1

    .line 170
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->posted:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 171
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->posted:Z

    .line 172
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private state(Ljava/lang/String;)V
    .locals 1

    .line 193
    iget-boolean v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->keyguard:Z

    iget-object p0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->this$0:Ldev/oos/nativepanels/HomeBatteryHook;

    if-eqz v0, :cond_0

    invoke-static {p0, p1}, Ldev/oos/nativepanels/HomeBatteryHook;->-$$Nest$fputkeyguardStatus(Ldev/oos/nativepanels/HomeBatteryHook;Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p0, p1}, Ldev/oos/nativepanels/HomeBatteryHook;->-$$Nest$fputstatus(Ldev/oos/nativepanels/HomeBatteryHook;Ljava/lang/String;)V

    return-void
.end method

.method private stop()V
    .locals 1

    .line 195
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 196
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 197
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public onPreDraw()Z
    .locals 4

    .line 200
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->nextCheck:J

    cmp-long v0, v0, v2

    if-ltz v0, :cond_0

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->schedule()V

    :cond_0
    const/4 p0, 0x1

    return p0
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 203
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->stop()V

    return-void
.end method

.method public run()V
    .locals 5

    const/4 v0, 0x0

    .line 176
    iput-boolean v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->posted:Z

    .line 177
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->stop()V

    return-void

    .line 179
    :cond_0
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "battery"

    const-string v2, "id"

    const-string v3, "com.android.systemui"

    invoke-virtual {v0, v1, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    .line 180
    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    instance-of v1, v0, Landroid/widget/LinearLayout;

    if-eqz v1, :cond_4

    check-cast v0, Landroid/widget/LinearLayout;

    .line 181
    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v1, v1, Ldev/oos/nativepanels/HomeStatusBattery;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v2, "bound"

    if-eqz v1, :cond_1

    :try_start_1
    invoke-direct {p0, v2}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->state(Ljava/lang/String;)V

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->stop()V

    return-void

    .line 182
    :cond_1
    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->this$0:Ldev/oos/nativepanels/HomeBatteryHook;

    invoke-static {v1}, Ldev/oos/nativepanels/HomeBatteryHook;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/HomeBatteryHook;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v1

    iget-object v1, v1, Ldev/oos/nativepanels/PanelRuntime;->graph:Ljava/lang/Object;

    if-eqz v1, :cond_3

    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->this$0:Ldev/oos/nativepanels/HomeBatteryHook;

    invoke-static {v1}, Ldev/oos/nativepanels/HomeBatteryHook;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/HomeBatteryHook;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v1

    invoke-static {v1, v0}, Ldev/oos/nativepanels/HomeStatusBattery;->hasOwners(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    .line 187
    :cond_2
    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->this$0:Ldev/oos/nativepanels/HomeBatteryHook;

    invoke-static {v1}, Ldev/oos/nativepanels/HomeBatteryHook;->-$$Nest$fgetruntime(Ldev/oos/nativepanels/HomeBatteryHook;)Ldev/oos/nativepanels/PanelRuntime;

    move-result-object v1

    iget-object v3, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    iget-boolean v4, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->keyguard:Z

    invoke-static {v1, v0, v3, v4}, Ldev/oos/nativepanels/HomeStatusBattery;->install(Ldev/oos/nativepanels/PanelRuntime;Landroid/widget/LinearLayout;Landroid/view/View;Z)V

    .line 188
    invoke-direct {p0, v2}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->state(Ljava/lang/String;)V

    goto :goto_2

    .line 183
    :cond_3
    :goto_0
    const-string v0, "waiting for window"

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->state(Ljava/lang/String;)V

    .line 184
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x1f4

    add-long/2addr v0, v2

    iput-wide v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->nextCheck:J

    return-void

    .line 180
    :cond_4
    const-string v0, "no meter"

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->state(Ljava/lang/String;)V

    invoke-direct {p0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->stop()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 189
    iget-object v1, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->this$0:Ldev/oos/nativepanels/HomeBatteryHook;

    iget-boolean v2, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->keyguard:Z

    if-eqz v2, :cond_5

    const-string v2, "keyguard attach"

    goto :goto_1

    :cond_5
    const-string v2, "attach"

    :goto_1
    invoke-virtual {v1, v2, v0}, Ldev/oos/nativepanels/HomeBatteryHook;->warning(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 190
    :goto_2
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->stop()V

    return-void
.end method

.method start()V
    .locals 1

    .line 164
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 165
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->bar:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 166
    invoke-direct {p0}, Ldev/oos/nativepanels/HomeBatteryHook$Binding;->schedule()V

    return-void
.end method
