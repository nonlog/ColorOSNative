.class final Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;
.super Lcom/android/tools/r8/RecordTag;
.source "CombinedEditorTiles.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedEditorTiles;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Catalog"
.end annotation


# instance fields
.field private final aliases:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private final available:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final presentation:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;",
            ">;"
        }
    .end annotation
.end field

.field private final selected:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->available:Ljava/util/Set;

    iget-object v1, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->available:Ljava/util/Set;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->selected:Ljava/util/Set;

    iget-object v1, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->selected:Ljava/util/Set;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->presentation:Ljava/util/Map;

    iget-object v1, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->presentation:Ljava/util/Map;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->aliases:Ljava/util/Map;

    iget-object p1, p1, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->aliases:Ljava/util/Map;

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
    .locals 3

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->available:Ljava/util/Set;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->selected:Ljava/util/Set;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->presentation:Ljava/util/Map;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->aliases:Ljava/util/Map;

    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetaliases(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Map;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->aliases:Ljava/util/Map;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetavailable(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Set;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->available:Ljava/util/Set;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetpresentation(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Map;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->presentation:Ljava/util/Map;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetselected(Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;)Ljava/util/Set;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->selected:Ljava/util/Set;

    return-object p0
.end method

.method constructor <init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;",
            ">;)V"
        }
    .end annotation

    .line 362
    invoke-static {}, Ljava/util/Map;->of()Ljava/util/Map;

    move-result-object v0

    invoke-direct {p0, p1, p2, p3, v0}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;)V

    return-void
.end method

.method constructor <init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "available",
            "selected",
            "presentation",
            "aliases"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 359
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->available:Ljava/util/Set;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->selected:Ljava/util/Set;

    iput-object p3, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->presentation:Ljava/util/Map;

    iput-object p4, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->aliases:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public aliases()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 359
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->aliases:Ljava/util/Map;

    return-object p0
.end method

.method public available()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 359
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->available:Ljava/util/Set;

    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 359
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 359
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->available:Ljava/util/Set;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->selected:Ljava/util/Set;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->presentation:Ljava/util/Map;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->aliases:Ljava/util/Map;

    invoke-static {v0, v1, v2, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public presentation()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ldev/oos/nativepanels/CombinedEditorTiles$Presentation;",
            ">;"
        }
    .end annotation

    .line 359
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->presentation:Ljava/util/Map;

    return-object p0
.end method

.method public selected()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 359
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->selected:Ljava/util/Set;

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 359
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/CombinedEditorTiles$Catalog;

    const-string v1, "available;selected;presentation;aliases"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
