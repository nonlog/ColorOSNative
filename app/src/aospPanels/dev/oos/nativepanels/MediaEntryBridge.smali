.class final Ldev/oos/nativepanels/MediaEntryBridge;
.super Ljava/lang/Object;
.source "MediaEntryBridge.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/MediaEntryBridge$Entry;,
        Ldev/oos/nativepanels/MediaEntryBridge$Store;,
        Ldev/oos/nativepanels/MediaEntryBridge$Supplied;
    }
.end annotation


# instance fields
.field private final observed:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final reactivated:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final sources:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ldev/oos/nativepanels/MediaEntryBridge$Entry;",
            ">;"
        }
    .end annotation
.end field

.field private final supplied:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ldev/oos/nativepanels/MediaEntryBridge$Supplied;",
            ">;"
        }
    .end annotation
.end field

.field private final updated:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 1

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    .line 22
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    .line 23
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->updated:Ljava/util/Set;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->reactivated:Ljava/util/Set;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->observed:Ljava/util/Set;

    return-void
.end method


# virtual methods
.method clear(Ldev/oos/nativepanels/MediaEntryBridge$Store;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    if-eqz p1, :cond_5

    .line 86
    :try_start_0
    invoke-interface {p1}, Ldev/oos/nativepanels/MediaEntryBridge$Store;->entries()Ljava/util/Map;

    move-result-object v0

    .line 88
    iget-object v1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 89
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;

    invoke-virtual {v4}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored()Ljava/lang/Object;

    move-result-object v4

    .line 90
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eq v5, v4, :cond_1

    goto :goto_0

    .line 91
    :cond_1
    :try_start_1
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {p1, v3, v4}, Ldev/oos/nativepanels/MediaEntryBridge$Store;->remove(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-exception v3

    if-nez v2, :cond_2

    move-object v2, v3

    goto :goto_0

    :cond_2
    if-eq v2, v3, :cond_0

    .line 94
    :try_start_2
    invoke-virtual {v2, v3}, Ljava/lang/Exception;->addSuppressed(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_3
    if-nez v2, :cond_4

    goto :goto_1

    .line 97
    :cond_4
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_0
    move-exception p1

    .line 100
    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 101
    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 102
    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->updated:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 103
    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->reactivated:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 104
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->observed:Ljava/util/Set;

    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 105
    throw p1

    .line 100
    :cond_5
    :goto_1
    iget-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 101
    iget-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 102
    iget-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->updated:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 103
    iget-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->reactivated:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 104
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->observed:Ljava/util/Set;

    invoke-interface {p0}, Ljava/util/Set;->clear()V

    return-void
.end method

.method loaded(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaEntryBridge$Entry;)V
    .locals 1

    if-eqz p2, :cond_0

    .line 26
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_0

    :cond_0
    iget-object p2, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    :goto_0
    check-cast p2, Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    .line 29
    invoke-virtual {p3}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {v0, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    iget-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->updated:Ljava/util/Set;

    invoke-virtual {p3}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    if-eqz p2, :cond_3

    .line 32
    invoke-virtual {p2}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p3}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 33
    invoke-virtual {p2}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing()Z

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {p3}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing()Z

    move-result p1

    if-eqz p1, :cond_3

    :cond_2
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->reactivated:Ljava/util/Set;

    invoke-virtual {p3}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_3
    return-void
.end method

.method refresh(Ldev/oos/nativepanels/MediaEntryBridge$Store;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 39
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 40
    iget-object v1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    invoke-virtual {v2}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 41
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->observed:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    .line 42
    invoke-interface {p1}, Ldev/oos/nativepanels/MediaEntryBridge$Store;->entries()Ljava/util/Map;

    move-result-object v1

    .line 43
    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 44
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    .line 45
    iget-object v4, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;

    invoke-virtual {v4}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored()Ljava/lang/Object;

    move-result-object v4

    .line 46
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_2

    invoke-interface {p1, v3, v4}, Ldev/oos/nativepanels/MediaEntryBridge$Store;->remove(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    :cond_2
    iget-object v4, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {v4, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 50
    :cond_3
    invoke-interface {p1}, Ldev/oos/nativepanels/MediaEntryBridge$Store;->dismissed()Z

    move-result v2

    .line 51
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    .line 52
    invoke-virtual {v3}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->data()Ljava/lang/Object;

    move-result-object v3

    .line 53
    iget-object v5, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;

    const/4 v6, 0x0

    if-nez v5, :cond_4

    move-object v7, v6

    goto :goto_3

    .line 54
    :cond_4
    invoke-virtual {v5}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored()Ljava/lang/Object;

    move-result-object v7

    .line 55
    :goto_3
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    .line 56
    iget-object v9, p0, Ldev/oos/nativepanels/MediaEntryBridge;->observed:Ljava/util/Set;

    invoke-interface {v9, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v8, :cond_5

    .line 57
    iget-object v10, p0, Ldev/oos/nativepanels/MediaEntryBridge;->observed:Ljava/util/Set;

    invoke-interface {v10, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 60
    :cond_5
    invoke-static {v8, v7}, Ldev/oos/nativepanels/CombinedMedia;->canSupply(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_6

    goto :goto_2

    :cond_6
    if-eqz v2, :cond_7

    if-eqz v9, :cond_7

    .line 63
    iget-object v10, p0, Ldev/oos/nativepanels/MediaEntryBridge;->reactivated:Ljava/util/Set;

    invoke-interface {v10, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_7

    goto :goto_2

    :cond_7
    if-nez v8, :cond_8

    if-eqz v9, :cond_8

    .line 64
    iget-object v9, p0, Ldev/oos/nativepanels/MediaEntryBridge;->reactivated:Ljava/util/Set;

    invoke-interface {v9, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8

    goto :goto_2

    :cond_8
    if-eqz v5, :cond_9

    if-ne v8, v7, :cond_9

    .line 67
    invoke-virtual {v5}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->source()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v3, :cond_9

    iget-object v5, p0, Ldev/oos/nativepanels/MediaEntryBridge;->updated:Ljava/util/Set;

    .line 68
    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_2

    .line 69
    :cond_9
    invoke-interface {p1, v3}, Ldev/oos/nativepanels/MediaEntryBridge$Store;->add(Ljava/lang/Object;)V

    .line 73
    invoke-interface {p1}, Ldev/oos/nativepanels/MediaEntryBridge$Store;->entries()Ljava/util/Map;

    move-result-object v1

    .line 74
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eq v5, v3, :cond_b

    if-eqz v5, :cond_a

    if-ne v5, v7, :cond_a

    goto :goto_4

    :cond_a
    move-object v5, v3

    .line 76
    :cond_b
    :goto_4
    iget-object v7, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    new-instance v8, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;

    invoke-direct {v8, v5, v3, v6}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaEntryBridge-IA;)V

    invoke-interface {v7, v4, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    iget-object v3, p0, Ldev/oos/nativepanels/MediaEntryBridge;->observed:Ljava/util/Set;

    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto/16 :goto_2

    .line 79
    :cond_c
    iget-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge;->updated:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 80
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->reactivated:Ljava/util/Set;

    invoke-interface {p0}, Ljava/util/Set;->clear()V

    return-void
.end method

.method removed(Ljava/lang/Object;)V
    .locals 0

    .line 36
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->sources:Ljava/util/Map;

    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method size()I
    .locals 0

    .line 108
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge;->supplied:Ljava/util/Map;

    invoke-interface {p0}, Ljava/util/Map;->size()I

    move-result p0

    return p0
.end method
