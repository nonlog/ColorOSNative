.class final Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;
.super Ljava/lang/Object;
.source "NotificationOverlayCorners.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationOverlayCorners;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "FloatProperty"
.end annotation


# instance fields
.field final getter:Ljava/lang/reflect/Method;

.field original:F

.field owned:Z

.field final receiver:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final setter:Ljava/lang/reflect/Method;

.field written:F


# direct methods
.method constructor <init>(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
    .locals 1

    .line 221
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 222
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->receiver:Ljava/lang/ref/WeakReference;

    .line 223
    iput-object p2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->getter:Ljava/lang/reflect/Method;

    .line 224
    iput-object p3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->setter:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method apply(F)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 228
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->receiver:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 230
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->getter:Ljava/lang/reflect/Method;

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    .line 231
    iget-boolean v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->owned:Z

    if-eqz v2, :cond_1

    iget v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->written:F

    invoke-static {v1, v2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$smsame(FF)Z

    move-result v2

    if-nez v2, :cond_2

    :cond_1
    iput v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->original:F

    .line 232
    :cond_2
    iput p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->written:F

    const/4 v2, 0x1

    .line 233
    iput-boolean v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->owned:Z

    .line 234
    invoke-static {v1, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$smsame(FF)Z

    move-result v3

    if-nez v3, :cond_3

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->setter:Ljava/lang/reflect/Method;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    :cond_3
    invoke-static {v1, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$smsame(FF)Z

    move-result p0

    xor-int/2addr p0, v2

    return p0
.end method

.method restore()Z
    .locals 4

    .line 239
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->owned:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 240
    :cond_0
    iput-boolean v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->owned:Z

    .line 241
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->receiver:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    return v1

    .line 244
    :cond_1
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->getter:Ljava/lang/reflect/Method;

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    .line 245
    iget v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->written:F

    invoke-static {v2, v3}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$smsame(FF)Z

    move-result v3

    if-eqz v3, :cond_3

    iget v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->original:F

    invoke-static {v2, v3}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$smsame(FF)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    .line 246
    :cond_2
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->setter:Ljava/lang/reflect/Method;

    iget p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->original:F

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v2, v0, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x1

    return p0

    :catch_0
    :cond_3
    :goto_0
    return v1
.end method
