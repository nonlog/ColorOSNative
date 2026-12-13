.class final Ldev/oos/nativepanels/DiagnosticSnapshot;
.super Ljava/lang/Object;
.source "DiagnosticSnapshot.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/DiagnosticSnapshot$Record;
    }
.end annotation


# static fields
.field static final SAVE:Ljava/lang/String; = "save_diagnostics"


# instance fields
.field private failureCount:J

.field private nextWrite:J

.field private pending:Z

.field private final runtime:Ldev/oos/nativepanels/PanelRuntime;


# direct methods
.method public static synthetic $r8$lambda$36wrhrWk4IzCsvtkS9M1ns6yEAI(Ldev/oos/nativepanels/DiagnosticSnapshot;Landroid/content/Context;Landroid/os/Bundle;J)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/DiagnosticSnapshot;->lambda$flush$2(Landroid/content/Context;Landroid/os/Bundle;J)V

    return-void
.end method

.method public static synthetic $r8$lambda$XTWz1PeZIJoqlcmD4m8U7KoBFdo(Ldev/oos/nativepanels/DiagnosticSnapshot;JLandroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/DiagnosticSnapshot;->lambda$flush$1(JLandroid/content/Context;)V

    return-void
.end method

.method public static synthetic $r8$lambda$lot7LI8XURV8NXPD4HeJGp5AxME(Ldev/oos/nativepanels/DiagnosticSnapshot;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot;->lambda$schedule$0(Landroid/content/Context;)V

    return-void
.end method

.method constructor <init>(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 0

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    return-void
.end method

.method private static file(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 2

    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->createDeviceProtectedStorageContext()Landroid/content/Context;

    move-result-object p0

    const-string v0, "last_diagnostics"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method private flush(Landroid/content/Context;)V
    .locals 7

    .line 50
    iget-wide v4, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->failureCount:J

    .line 51
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    const-wide/32 v2, 0xea60

    add-long/2addr v0, v2

    iput-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->nextWrite:J

    .line 53
    :try_start_0
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 54
    const-string v0, "report"

    iget-object v1, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    invoke-virtual {v1}, Ldev/oos/nativepanels/PanelRuntime;->status()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    new-instance v6, Ljava/lang/Thread;

    new-instance v0, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda2;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    move-object v1, p0

    move-object v2, p1

    :try_start_1
    invoke-direct/range {v0 .. v5}, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/DiagnosticSnapshot;Landroid/content/Context;Landroid/os/Bundle;J)V

    const-string p0, "QS failure report"

    invoke-direct {v6, v0, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 64
    invoke-virtual {v6}, Ljava/lang/Thread;->start()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    move-object v1, p0

    :goto_0
    move-object p0, v0

    const/4 p1, 0x0

    .line 66
    iput-boolean p1, v1, Ldev/oos/nativepanels/DiagnosticSnapshot;->pending:Z

    .line 67
    const-string p1, "OOSNativePanels"

    const-string v0, "Capture failure report"

    invoke-static {p1, v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method private synthetic lambda$flush$1(JLandroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    .line 60
    iput-boolean v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->pending:Z

    .line 61
    iget-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->failureCount:J

    cmp-long p1, p1, v0

    if-eqz p1, :cond_0

    invoke-direct {p0, p3}, Ldev/oos/nativepanels/DiagnosticSnapshot;->schedule(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method private synthetic lambda$flush$2(Landroid/content/Context;Landroid/os/Bundle;J)V
    .locals 4

    .line 56
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    sget-object v1, Ldev/oos/nativepanels/CombinedQsSettings;->URI:Landroid/net/Uri;

    const-string v2, "save_diagnostics"

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3, p2}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    iget-object p2, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p2, p2, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance v0, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda1;

    invoke-direct {v0, p0, p3, p4, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/DiagnosticSnapshot;JLandroid/content/Context;)V

    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception p2

    goto :goto_0

    :catch_0
    move-exception p2

    .line 57
    :try_start_1
    const-string v0, "OOSNativePanels"

    const-string v1, "Save failure report"

    invoke-static {v0, v1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    iget-object p2, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object p2, p2, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance v0, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda1;

    invoke-direct {v0, p0, p3, p4, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/DiagnosticSnapshot;JLandroid/content/Context;)V

    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :goto_0
    iget-object v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v0, v0, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance v1, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0, p3, p4, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/DiagnosticSnapshot;JLandroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 63
    throw p2
.end method

.method private synthetic lambda$schedule$0(Landroid/content/Context;)V
    .locals 0

    .line 46
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot;->flush(Landroid/content/Context;)V

    return-void
.end method

.method static read(Landroid/content/Context;)Ldev/oos/nativepanels/DiagnosticSnapshot$Record;
    .locals 5

    .line 24
    invoke-static {p0}, Ldev/oos/nativepanels/DiagnosticSnapshot;->file(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 25
    const-string v0, "text"

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    return-object v1

    .line 26
    :cond_0
    new-instance v1, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;

    const-string v2, "time"

    const-wide/16 v3, 0x0

    invoke-interface {p0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    invoke-direct {v1, v2, v3, v0}, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;-><init>(JLjava/lang/String;)V

    return-object v1
.end method

.method static remember(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    if-eqz p1, :cond_1

    .line 17
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p0}, Ldev/oos/nativepanels/DiagnosticSnapshot;->file(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x5dc0

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    .line 20
    const-string v1, "text"

    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 21
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "time"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {p0, v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_1
    :goto_0
    return-void
.end method

.method private schedule(Landroid/content/Context;)V
    .locals 6

    .line 43
    iget-boolean v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->pending:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 44
    iput-boolean v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->pending:Z

    .line 45
    iget-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->nextWrite:J

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const-wide/16 v4, 0x190

    add-long/2addr v2, v4

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    .line 46
    iget-object v2, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->runtime:Ldev/oos/nativepanels/PanelRuntime;

    iget-object v2, v2, Ldev/oos/nativepanels/PanelRuntime;->main:Landroid/os/Handler;

    new-instance v3, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda0;

    invoke-direct {v3, p0, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/DiagnosticSnapshot;Landroid/content/Context;)V

    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;J)Z

    return-void
.end method


# virtual methods
.method failure(Landroid/content/Context;)V
    .locals 4

    .line 38
    iget-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->failureCount:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot;->failureCount:J

    .line 39
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot;->schedule(Landroid/content/Context;)V

    return-void
.end method
