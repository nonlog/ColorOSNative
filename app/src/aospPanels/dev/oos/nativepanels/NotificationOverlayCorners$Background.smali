.class final Ldev/oos/nativepanels/NotificationOverlayCorners$Background;
.super Ljava/lang/Object;
.source "NotificationOverlayCorners.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationOverlayCorners;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "Background"
.end annotation


# instance fields
.field final config:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final fallback:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/graphics/drawable/GradientDrawable;",
            ">;"
        }
    .end annotation
.end field

.field final gradient:Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;

.field final leftBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

.field final leftTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

.field final proxy:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final rightBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

.field final rightTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

.field final stroke:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final strokeRadius:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

.field final synthetic this$0:Ldev/oos/nativepanels/NotificationOverlayCorners;

.field final wrapper:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/NotificationOverlayCorners;Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 168
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->this$0:Ldev/oos/nativepanels/NotificationOverlayCorners;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 169
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetwrapper(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->wrapper:Ljava/lang/ref/WeakReference;

    .line 170
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetproxy(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->proxy:Ljava/lang/ref/WeakReference;

    .line 171
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetconfig(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->config:Ljava/lang/ref/WeakReference;

    .line 172
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetstroke(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->stroke:Ljava/lang/ref/WeakReference;

    .line 173
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetfallback(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->fallback:Ljava/lang/ref/WeakReference;

    .line 174
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetconfig(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "LeftTopCornerRadius"

    invoke-static {p1, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->leftTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 175
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetconfig(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "RightTopCornerRadius"

    invoke-static {p1, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->rightTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 176
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetconfig(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "LeftBottomCornerRadius"

    invoke-static {p1, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->leftBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 177
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetconfig(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "RightBottomCornerRadius"

    invoke-static {p1, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->rightBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 178
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetstroke(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Radius"

    invoke-static {p1, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mproperty(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->strokeRadius:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 180
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetproxy(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "applyBlurConfig"

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mmethod(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    .line 181
    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetfallback(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance p1, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;

    invoke-static {p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetfallback(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p2

    invoke-direct {p1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;-><init>(Landroid/graphics/drawable/GradientDrawable;)V

    :goto_0
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->gradient:Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;

    return-void
.end method

.method private applyConfig()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 207
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->proxy:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->config:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    .line 209
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->this$0:Ldev/oos/nativepanels/NotificationOverlayCorners;

    const-string v3, "getBlurConfig"

    invoke-static {v2, v0, v3}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mcall(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_0

    .line 210
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->this$0:Ldev/oos/nativepanels/NotificationOverlayCorners;

    const-string v1, "applyBlurConfig"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayCorners;->-$$Nest$mcall(Ldev/oos/nativepanels/NotificationOverlayCorners;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_0
    return-void
.end method


# virtual methods
.method apply(FF)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 190
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->leftTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->apply(F)Z

    move-result v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->rightTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v1, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->apply(F)Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->leftBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 191
    invoke-virtual {v1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->apply(F)Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->rightBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->apply(F)Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->strokeRadius:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v1, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->apply(F)Z

    move-result v1

    or-int/2addr v0, v1

    if-eqz v0, :cond_0

    .line 192
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->applyConfig()V

    .line 193
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->gradient:Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;

    if-eqz p0, :cond_1

    invoke-virtual {p0, p1, p2}, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->apply(FF)Z

    move-result p0

    if-nez p0, :cond_2

    :cond_1
    if-eqz v0, :cond_3

    :cond_2
    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method matches(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Z
    .locals 2

    .line 185
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->wrapper:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetwrapper(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->fallback:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetfallback(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->proxy:Ljava/lang/ref/WeakReference;

    .line 186
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetproxy(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->config:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetconfig(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->stroke:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    invoke-static {p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->-$$Nest$fgetstroke(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method restore()Z
    .locals 2

    .line 197
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->leftTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->restore()Z

    move-result v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->rightTop:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->restore()Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->leftBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    .line 198
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->restore()Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->rightBottom:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->restore()Z

    move-result v1

    or-int/2addr v0, v1

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->strokeRadius:Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;

    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationOverlayCorners$FloatProperty;->restore()Z

    move-result v1

    or-int/2addr v0, v1

    if-eqz v0, :cond_0

    .line 200
    :try_start_0
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->applyConfig()V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 203
    :catch_0
    :cond_0
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Background;->gradient:Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ldev/oos/nativepanels/NotificationOverlayCorners$GradientShape;->restore()Z

    move-result p0

    if-nez p0, :cond_2

    :cond_1
    if-eqz v0, :cond_3

    :cond_2
    const/4 p0, 0x1

    goto :goto_0

    :cond_3
    const/4 p0, 0x0

    :goto_0
    return p0
.end method
