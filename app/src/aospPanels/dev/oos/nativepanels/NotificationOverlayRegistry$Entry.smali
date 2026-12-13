.class final Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;
.super Ljava/lang/Object;
.source "NotificationOverlayRegistry.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationOverlayRegistry;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Entry"
.end annotation


# instance fields
.field final background:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field

.field final drawable:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field

.field final getter:Ljava/lang/reflect/Method;

.field final owner:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field final target:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/view/View;Landroid/view/View;Ljava/lang/reflect/Method;)V
    .locals 1

    .line 138
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 139
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->drawable:Ljava/lang/ref/WeakReference;

    .line 140
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->background:Ljava/lang/ref/WeakReference;

    .line 141
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->target:Ljava/lang/ref/WeakReference;

    .line 142
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->owner:Ljava/lang/ref/WeakReference;

    .line 143
    iput-object p5, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->getter:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method matchesDefault()Z
    .locals 5

    .line 146
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->getter:Ljava/lang/reflect/Method;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    .line 147
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->background:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->drawable:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/drawable/Drawable;

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    if-nez v2, :cond_1

    goto :goto_0

    .line 149
    :cond_1
    :try_start_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayRegistry$Entry;->getter:Ljava/lang/reflect/Method;

    new-array v4, v3, [Ljava/lang/Object;

    invoke-virtual {p0, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    if-ne p0, v2, :cond_2

    return v1

    :catch_0
    :cond_2
    :goto_0
    return v3
.end method
