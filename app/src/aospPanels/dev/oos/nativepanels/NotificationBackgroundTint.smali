.class final Ldev/oos/nativepanels/NotificationBackgroundTint;
.super Ljava/lang/Object;
.source "NotificationBackgroundTint.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;
    }
.end annotation


# static fields
.field private static final DRAWING:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final bounds:Landroid/graphics/RectF;

.field private final paint:Landroid/graphics/Paint;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 17
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Ldev/oos/nativepanels/NotificationBackgroundTint;->DRAWING:Ljava/lang/ThreadLocal;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->paint:Landroid/graphics/Paint;

    .line 16
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->bounds:Landroid/graphics/RectF;

    return-void
.end method

.method private drawLayer(Landroid/graphics/Canvas;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 42
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v1, Ldev/oos/nativepanels/NotificationBackgroundTint;->DRAWING:Ljava/lang/ThreadLocal;

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2}, Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;->run()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 43
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;->run()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 45
    :cond_1
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->bounds:Landroid/graphics/RectF;

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, p0}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    move-result p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    .line 47
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 48
    :try_start_1
    invoke-interface {p2}, Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;->run()Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->remove()V

    .line 51
    invoke-virtual {p1, p0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-object p2

    :catchall_0
    move-exception p2

    .line 50
    sget-object v0, Ldev/oos/nativepanels/NotificationBackgroundTint;->DRAWING:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->remove()V

    .line 51
    invoke-virtual {p1, p0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 52
    throw p2

    .line 46
    :catch_0
    invoke-interface {p2}, Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;->run()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method draw(Landroid/graphics/Canvas;Landroid/graphics/Rect;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 36
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->bounds:Landroid/graphics/RectF;

    invoke-virtual {v0, p2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 37
    invoke-direct {p0, p1, p3}, Ldev/oos/nativepanels/NotificationBackgroundTint;->drawLayer(Landroid/graphics/Canvas;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method draw(Landroid/graphics/Canvas;Landroid/view/View;IILdev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 26
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->bounds:Landroid/graphics/RectF;

    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-static {v1, p3}, Ljava/lang/Math;->max(II)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-static {v1, p4}, Ljava/lang/Math;->max(II)I

    move-result p4

    int-to-float p4, p4

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 27
    invoke-virtual {p2}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object p3

    iget-object p4, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->bounds:Landroid/graphics/RectF;

    invoke-virtual {p3, p4}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 28
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p3

    instance-of p4, p3, Landroid/view/View;

    if-eqz p4, :cond_0

    check-cast p3, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    .line 29
    :goto_0
    iget-object p4, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->bounds:Landroid/graphics/RectF;

    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    move-result v0

    const/4 v1, 0x0

    if-nez p3, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    invoke-virtual {p3}, Landroid/view/View;->getScrollX()I

    move-result v2

    :goto_1
    sub-int/2addr v0, v2

    int-to-float v0, v0

    .line 30
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    move-result p2

    if-nez p3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p3}, Landroid/view/View;->getScrollY()I

    move-result v1

    :goto_2
    sub-int/2addr p2, v1

    int-to-float p2, p2

    .line 29
    invoke-virtual {p4, v0, p2}, Landroid/graphics/RectF;->offset(FF)V

    .line 31
    invoke-direct {p0, p1, p5}, Ldev/oos/nativepanels/NotificationBackgroundTint;->drawLayer(Landroid/graphics/Canvas;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method setColor(I)V
    .locals 2

    .line 20
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationBackgroundTint;->paint:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v0, p1, v1}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p0, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    return-void
.end method
