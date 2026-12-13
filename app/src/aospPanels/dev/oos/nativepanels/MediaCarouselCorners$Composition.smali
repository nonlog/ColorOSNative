.class final Ldev/oos/nativepanels/MediaCarouselCorners$Composition;
.super Lcom/android/tools/r8/RecordTag;
.source "MediaCarouselCorners.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/MediaCarouselCorners;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Composition"
.end annotation


# instance fields
.field private final behavior:Ljava/lang/Object;

.field private final model:Ljava/lang/Object;

.field private final owner:Ljava/lang/Object;


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;

    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->owner:Ljava/lang/Object;

    iget-object v1, p1, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->owner:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->model:Ljava/lang/Object;

    iget-object v1, p1, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->model:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->behavior:Ljava/lang/Object;

    iget-object p1, p1, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->behavior:Ljava/lang/Object;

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
    .locals 2

    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->owner:Ljava/lang/Object;

    iget-object v1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->model:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->behavior:Ljava/lang/Object;

    filled-new-array {v0, v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetbehavior(Ldev/oos/nativepanels/MediaCarouselCorners$Composition;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->behavior:Ljava/lang/Object;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetmodel(Ldev/oos/nativepanels/MediaCarouselCorners$Composition;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->model:Ljava/lang/Object;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetowner(Ldev/oos/nativepanels/MediaCarouselCorners$Composition;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->owner:Ljava/lang/Object;

    return-object p0
.end method

.method private constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "owner",
            "model",
            "behavior"
        }
    .end annotation

    .line 18
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->owner:Ljava/lang/Object;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->model:Ljava/lang/Object;

    iput-object p3, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->behavior:Ljava/lang/Object;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaCarouselCorners-IA;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public behavior()Ljava/lang/Object;
    .locals 0

    .line 18
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->behavior:Ljava/lang/Object;

    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 18
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 18
    iget-object v0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->owner:Ljava/lang/Object;

    iget-object v1, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->model:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->behavior:Ljava/lang/Object;

    invoke-static {v0, v1, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public model()Ljava/lang/Object;
    .locals 0

    .line 18
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->model:Ljava/lang/Object;

    return-object p0
.end method

.method public owner()Ljava/lang/Object;
    .locals 0

    .line 18
    iget-object p0, p0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->owner:Ljava/lang/Object;

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 18
    invoke-direct {p0}, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/MediaCarouselCorners$Composition;

    const-string v1, "owner;model;behavior"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
