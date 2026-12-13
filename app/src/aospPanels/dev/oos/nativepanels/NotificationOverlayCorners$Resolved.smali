.class final Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;
.super Lcom/android/tools/r8/RecordTag;
.source "NotificationOverlayCorners.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationOverlayCorners;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Resolved"
.end annotation


# instance fields
.field private final config:Ljava/lang/Object;

.field private final fallback:Landroid/graphics/drawable/GradientDrawable;

.field private final proxy:Ljava/lang/Object;

.field private final stroke:Ljava/lang/Object;

.field private final wrapper:Landroid/graphics/drawable/Drawable;


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->wrapper:Landroid/graphics/drawable/Drawable;

    iget-object v1, p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->wrapper:Landroid/graphics/drawable/Drawable;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->fallback:Landroid/graphics/drawable/GradientDrawable;

    iget-object v1, p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->fallback:Landroid/graphics/drawable/GradientDrawable;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->proxy:Ljava/lang/Object;

    iget-object v1, p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->proxy:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->config:Ljava/lang/Object;

    iget-object v1, p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->config:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->stroke:Ljava/lang/Object;

    iget-object p1, p1, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->stroke:Ljava/lang/Object;

    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private synthetic $record$getFieldsAsObjects()[Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->wrapper:Landroid/graphics/drawable/Drawable;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->fallback:Landroid/graphics/drawable/GradientDrawable;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->proxy:Ljava/lang/Object;

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->config:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->stroke:Ljava/lang/Object;

    filled-new-array {v0, v1, v2, v3, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetconfig(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->config:Ljava/lang/Object;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetfallback(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/GradientDrawable;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->fallback:Landroid/graphics/drawable/GradientDrawable;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetproxy(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->proxy:Ljava/lang/Object;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetstroke(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->stroke:Ljava/lang/Object;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetwrapper(Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;)Landroid/graphics/drawable/Drawable;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->wrapper:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method private constructor <init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/GradientDrawable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "wrapper",
            "fallback",
            "proxy",
            "config",
            "stroke"
        }
    .end annotation

    .line 137
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->wrapper:Landroid/graphics/drawable/Drawable;

    iput-object p2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->fallback:Landroid/graphics/drawable/GradientDrawable;

    iput-object p3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->proxy:Ljava/lang/Object;

    iput-object p4, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->config:Ljava/lang/Object;

    iput-object p5, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->stroke:Ljava/lang/Object;

    return-void
.end method

.method synthetic constructor <init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/GradientDrawable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/NotificationOverlayCorners-IA;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;-><init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/GradientDrawable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public config()Ljava/lang/Object;
    .locals 0

    .line 137
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->config:Ljava/lang/Object;

    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 137
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public fallback()Landroid/graphics/drawable/GradientDrawable;
    .locals 0

    .line 137
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->fallback:Landroid/graphics/drawable/GradientDrawable;

    return-object p0
.end method

.method public final hashCode()I
    .locals 4

    .line 137
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->wrapper:Landroid/graphics/drawable/Drawable;

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->fallback:Landroid/graphics/drawable/GradientDrawable;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->proxy:Ljava/lang/Object;

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->config:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->stroke:Ljava/lang/Object;

    invoke-static {v0, v1, v2, v3, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public proxy()Ljava/lang/Object;
    .locals 0

    .line 137
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->proxy:Ljava/lang/Object;

    return-object p0
.end method

.method public stroke()Ljava/lang/Object;
    .locals 0

    .line 137
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->stroke:Ljava/lang/Object;

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 137
    invoke-direct {p0}, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;

    const-string v1, "wrapper;fallback;proxy;config;stroke"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public wrapper()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 137
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationOverlayCorners$Resolved;->wrapper:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method
