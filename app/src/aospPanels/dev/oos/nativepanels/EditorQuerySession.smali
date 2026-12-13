.class final Ldev/oos/nativepanels/EditorQuerySession;
.super Ljava/lang/Object;
.source "EditorQuerySession.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private cancelled:Z

.field private final cleanup:Ljava/lang/Runnable;

.field private drained:Z

.field private final fallback:Ljava/lang/Runnable;

.field private finished:Z

.field private final isCurrent:Ljava/util/function/BooleanSupplier;

.field private final ready:Ljava/util/function/Consumer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Consumer<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/util/function/BooleanSupplier;Ljava/util/function/Consumer;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/BooleanSupplier;",
            "Ljava/util/function/Consumer<",
            "TT;>;",
            "Ljava/lang/Runnable;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/function/BooleanSupplier;

    iput-object p1, p0, Ldev/oos/nativepanels/EditorQuerySession;->isCurrent:Ljava/util/function/BooleanSupplier;

    .line 18
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/function/Consumer;

    iput-object p1, p0, Ldev/oos/nativepanels/EditorQuerySession;->ready:Ljava/util/function/Consumer;

    .line 19
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Runnable;

    iput-object p1, p0, Ldev/oos/nativepanels/EditorQuerySession;->fallback:Ljava/lang/Runnable;

    .line 20
    invoke-static {p4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Runnable;

    iput-object p1, p0, Ldev/oos/nativepanels/EditorQuerySession;->cleanup:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method cancel()V
    .locals 1

    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->cancelled:Z

    .line 37
    iput-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->finished:Z

    return-void
.end method

.method complete(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 24
    iget-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->finished:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->finished:Z

    .line 26
    iget-object v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->isCurrent:Ljava/util/function/BooleanSupplier;

    invoke-interface {v0}, Ljava/util/function/BooleanSupplier;->getAsBoolean()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->cancelled:Z

    if-nez v0, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/EditorQuerySession;->ready:Ljava/util/function/Consumer;

    invoke-interface {p0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    :cond_1
    :goto_0
    return-void
.end method

.method drained()V
    .locals 1

    .line 45
    iget-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->drained:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 46
    iput-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->drained:Z

    .line 49
    :try_start_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/EditorQuerySession;->timeout()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    iget-object p0, p0, Ldev/oos/nativepanels/EditorQuerySession;->cleanup:Ljava/lang/Runnable;

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    return-void

    :catchall_0
    move-exception v0

    iget-object p0, p0, Ldev/oos/nativepanels/EditorQuerySession;->cleanup:Ljava/lang/Runnable;

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 54
    throw v0
.end method

.method pending()Z
    .locals 0

    .line 41
    iget-boolean p0, p0, Ldev/oos/nativepanels/EditorQuerySession;->finished:Z

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method timeout()V
    .locals 1

    .line 30
    iget-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->finished:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    .line 31
    iput-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->finished:Z

    .line 32
    iget-object v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->isCurrent:Ljava/util/function/BooleanSupplier;

    invoke-interface {v0}, Ljava/util/function/BooleanSupplier;->getAsBoolean()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Ldev/oos/nativepanels/EditorQuerySession;->cancelled:Z

    if-nez v0, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/EditorQuerySession;->fallback:Ljava/lang/Runnable;

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    :cond_1
    :goto_0
    return-void
.end method
