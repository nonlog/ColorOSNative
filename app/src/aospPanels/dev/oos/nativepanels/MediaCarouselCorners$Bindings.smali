.class final Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;
.super Ljava/lang/Object;
.source "MediaCarouselCorners.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/MediaCarouselCorners;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Bindings"
.end annotation


# instance fields
.field private final values:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ldev/oos/nativepanels/MediaCarouselCorners$Bound;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 129
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 130
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    return-void
.end method

.method synthetic constructor <init>(Ldev/oos/nativepanels/MediaCarouselCorners-IA;)V
    .locals 0

    invoke-direct {p0}, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;-><init>()V

    return-void
.end method


# virtual methods
.method declared-synchronized bind(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    monitor-enter p0

    .line 134
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    new-instance v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings$$ExternalSyntheticLambda0;

    invoke-direct {v1}, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings$$ExternalSyntheticLambda0;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->removeIf(Ljava/util/function/Predicate;)Z

    const/4 v0, 0x0

    .line 135
    :goto_0
    iget-object v1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    .line 136
    iget-object v1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;

    .line 137
    iget-object v2, v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->shape:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eq v2, p1, :cond_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 138
    :cond_0
    iget-object v2, v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p2, :cond_1

    iget-object v2, v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->model:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p3, :cond_1

    iget-object v1, v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->behavior:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v1, p4, :cond_1

    monitor-exit p0

    return-void

    .line 139
    :cond_1
    :try_start_1
    iget-object v1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_2
    if-eqz p1, :cond_3

    if-eqz p2, :cond_3

    if-eqz p3, :cond_3

    if-eqz p4, :cond_3

    .line 143
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    new-instance v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;

    invoke-direct {v1, p1, p2, p3, p4}, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 145
    :cond_3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method declared-synchronized find(Ljava/lang/Object;Ljava/lang/Object;)Ldev/oos/nativepanels/MediaCarouselCorners$Bound;
    .locals 4

    monitor-enter p0

    .line 147
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    new-instance v1, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings$$ExternalSyntheticLambda0;

    invoke-direct {v1}, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings$$ExternalSyntheticLambda0;-><init>()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->removeIf(Ljava/util/function/Predicate;)Z

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    if-nez p2, :cond_0

    goto :goto_0

    .line 149
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Bindings;->values:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;

    .line 150
    iget-object v3, v2, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->shape:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, p1, :cond_1

    iget-object v3, v2, Ldev/oos/nativepanels/MediaCarouselCorners$Bound;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v3, p2, :cond_1

    monitor-exit p0

    return-object v2

    .line 152
    :cond_2
    monitor-exit p0

    return-object v0

    .line 148
    :cond_3
    :goto_0
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
