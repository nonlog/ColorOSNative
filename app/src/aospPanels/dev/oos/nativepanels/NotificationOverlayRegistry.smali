.class final Ldev/oos/nativepanels/NotificationOverlayRegistry;
.super Ljava/lang/Object;
.source "NotificationOverlayRegistry.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;
    }
.end annotation


# instance fields
.field private final entries:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static synthetic $r8$lambda$wn0M2sbnGeNlDjjlnh_UBEVR3Wo(Ldev/oos/nativepanels/NotificationOverlayRegistry;Landroid/view/View;Landroid/view/View;Landroid/view/View;)Z
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->lambda$targetsForOwner$0(Landroid/view/View;Landroid/view/View;Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method constructor <init>()V
    .locals 1

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    return-void
.end method

.method private synthetic lambda$targetsForOwner$0(Landroid/view/View;Landroid/view/View;Landroid/view/View;)Z
    .locals 0

    .line 61
    invoke-virtual {p3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p3

    invoke-virtual {p0, p3, p1}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->ownerOf(Landroid/graphics/drawable/Drawable;Landroid/view/View;)Landroid/view/View;

    move-result-object p0

    if-eq p0, p2, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private ownerOf(Landroid/graphics/drawable/Drawable;Landroid/view/View;Z)Landroid/view/View;
    .locals 10

    .line 66
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->prune()V

    .line 70
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    move-object v3, v1

    move-object v4, v3

    move-object v5, v4

    move v6, v2

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    .line 71
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 72
    iget-object v8, v7, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->drawable:Ljava/lang/ref/WeakReference;

    invoke-virtual {v8}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v8

    if-eq v8, p1, :cond_1

    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {v7}, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->matchesDefault()Z

    move-result v8

    if-nez v8, :cond_2

    .line 75
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 76
    iget-object v7, v7, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v7}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/view/View;

    if-eqz v7, :cond_0

    .line 77
    invoke-virtual {v7}, Landroid/view/View;->invalidate()V

    goto :goto_0

    .line 80
    :cond_2
    iget-object v3, v7, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v4, :cond_3

    if-eq v4, v3, :cond_3

    return-object v1

    .line 85
    :cond_3
    iget-object v4, v7, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Landroid/view/View;

    .line 86
    iget-object v4, v7, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->background:Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/drawable/Drawable;

    if-eqz v4, :cond_5

    .line 87
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v8

    if-ne v8, v3, :cond_5

    iget-object v7, v7, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->getter:Ljava/lang/reflect/Method;

    if-eqz v7, :cond_4

    .line 88
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v7

    if-ne v7, v4, :cond_5

    :cond_4
    move v7, v2

    goto :goto_1

    :cond_5
    const/4 v7, 0x0

    :goto_1
    and-int/2addr v6, v7

    move-object v9, v4

    move-object v4, v3

    move-object v3, v9

    goto :goto_0

    :cond_6
    if-eqz v3, :cond_8

    .line 91
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 92
    iget-object v0, p1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->background:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_7

    iget-object p1, p1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v4, :cond_7

    return-object v1

    :cond_8
    if-eqz v4, :cond_a

    if-eqz v5, :cond_a

    .line 94
    invoke-virtual {v4}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    if-ne p0, v3, :cond_a

    if-eqz v6, :cond_a

    if-eqz p3, :cond_9

    .line 95
    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    if-ne p0, p2, :cond_a

    invoke-virtual {v5}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    if-ne p0, p2, :cond_a

    :cond_9
    return-object v5

    :cond_a
    return-object v1
.end method

.method private prune()V
    .locals 4

    .line 122
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 123
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 124
    iget-object v1, v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 125
    iget-object v2, v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->drawable:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 126
    iget-object v3, v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->background:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_1

    if-eqz v2, :cond_1

    if-eqz v3, :cond_1

    .line 127
    iget-object v0, v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eq v0, v3, :cond_0

    .line 128
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    if-eqz v1, :cond_0

    .line 129
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    goto :goto_0

    :cond_2
    return-void
.end method


# virtual methods
.method clear()V
    .locals 0

    .line 99
    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->invalidateAll()V

    .line 100
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method invalidateAll()V
    .locals 1

    .line 104
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->prune()V

    .line 105
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 106
    iget-object v0, v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    .line 107
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method invalidateOwner(Landroid/view/View;)V
    .locals 2

    .line 112
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->prune()V

    if-nez p1, :cond_0

    goto :goto_1

    .line 114
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 115
    iget-object v1, v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, p1, :cond_2

    goto :goto_0

    .line 116
    :cond_2
    iget-object v0, v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_1

    .line 117
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    goto :goto_0

    :cond_3
    :goto_1
    return-void
.end method

.method ownerOf(Landroid/graphics/drawable/Drawable;)Landroid/view/View;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 43
    invoke-direct {p0, p1, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->ownerOf(Landroid/graphics/drawable/Drawable;Landroid/view/View;Z)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method ownerOf(Landroid/graphics/drawable/Drawable;Landroid/view/View;)Landroid/view/View;
    .locals 1

    if-nez p2, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const/4 v0, 0x1

    .line 47
    invoke-direct {p0, p1, p2, v0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->ownerOf(Landroid/graphics/drawable/Drawable;Landroid/view/View;Z)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method register(Landroid/graphics/drawable/Drawable;Landroid/view/View;Landroid/view/View;)V
    .locals 6

    .line 17
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->prune()V

    .line 18
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 20
    iget-object v1, v1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, p2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    if-eqz p3, :cond_2

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-ne v0, p1, :cond_2

    .line 23
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    new-instance v0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    const/4 v5, 0x0

    move-object v2, p1

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;-><init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/view/View;Landroid/view/View;Ljava/lang/reflect/Method;)V

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    move-object v3, p2

    :goto_1
    if-eqz v3, :cond_3

    .line 25
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    :cond_3
    return-void
.end method

.method registerDefault(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/view/View;Landroid/view/View;Ljava/lang/reflect/Method;)V
    .locals 7

    .line 29
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->prune()V

    .line 30
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 32
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p3, :cond_0

    iget-object v1, v1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->getter:Ljava/lang/reflect/Method;

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    if-eq p1, p2, :cond_2

    if-eqz p3, :cond_2

    if-eqz p4, :cond_2

    if-eqz p5, :cond_2

    .line 35
    invoke-virtual {p3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-ne v0, p2, :cond_2

    .line 36
    new-instance v1, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;-><init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/view/View;Landroid/view/View;Ljava/lang/reflect/Method;)V

    .line 37
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->matchesDefault()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    move-object v4, p3

    :cond_3
    :goto_1
    if-eqz v4, :cond_4

    .line 39
    invoke-virtual {v4}, Landroid/view/View;->invalidate()V

    :cond_4
    return-void
.end method

.method targetsForOwner(Landroid/view/View;Landroid/view/View;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Landroid/view/View;",
            ")",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 51
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->prune()V

    .line 52
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    if-eqz p1, :cond_3

    if-nez p2, :cond_0

    goto :goto_1

    .line 53
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 54
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry;->entries:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;

    .line 55
    iget-object v3, v2, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->getter:Ljava/lang/reflect/Method;

    if-nez v3, :cond_1

    iget-object v3, v2, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->owner:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, p1, :cond_1

    .line 56
    iget-object v2, v2, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_1

    .line 57
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 61
    :cond_2
    new-instance v1, Ldev/oos/nativepanels/NotificationOverlayRegistry$$ExternalSyntheticLambda0;

    invoke-direct {v1, p0, p2, p1}, Ldev/oos/nativepanels/NotificationOverlayRegistry$$ExternalSyntheticLambda0;-><init>(Ldev/oos/nativepanels/NotificationOverlayRegistry;Landroid/view/View;Landroid/view/View;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->removeIf(Ljava/util/function/Predicate;)Z

    return-object v0

    .line 52
    :cond_3
    :goto_1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method
