.class final Ldev/oos/nativepanels/RecorderTileDialog$Display;
.super Ljava/lang/Object;
.source "RecorderTileDialog.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/RecorderTileDialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Display"
.end annotation


# instance fields
.field final detail:Ljava/lang/Object;

.field final dialog:Landroid/app/AlertDialog;

.field private finished:Z

.field private selection:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Ljava/lang/Object;Landroid/app/AlertDialog;)V
    .locals 0

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    iput-object p1, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->detail:Ljava/lang/Object;

    .line 35
    iput-object p2, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->dialog:Landroid/app/AlertDialog;

    return-void
.end method


# virtual methods
.method finish()V
    .locals 2

    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->finished:Z

    .line 46
    iget-object v0, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->selection:Ljava/lang/Runnable;

    const/4 v1, 0x0

    .line 47
    iput-object v1, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->selection:Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    .line 48
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_0
    return-void
.end method

.method select(Ljava/lang/Runnable;)V
    .locals 1

    .line 39
    iget-boolean v0, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->finished:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->selection:Ljava/lang/Runnable;

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 40
    :cond_0
    iput-object p1, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->selection:Ljava/lang/Runnable;

    .line 41
    iget-object p0, p0, Ldev/oos/nativepanels/RecorderTileDialog$Display;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {p0}, Landroid/app/AlertDialog;->dismiss()V

    :cond_1
    :goto_0
    return-void
.end method
