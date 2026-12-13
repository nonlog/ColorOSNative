.class final Ldev/oos/nativepanels/MediaEntryBridge$Supplied;
.super Lcom/android/tools/r8/RecordTag;
.source "MediaEntryBridge.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/MediaEntryBridge;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Supplied"
.end annotation


# instance fields
.field private final source:Ljava/lang/Object;

.field private final stored:Ljava/lang/Object;


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;

    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored:Ljava/lang/Object;

    iget-object v1, p1, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->source:Ljava/lang/Object;

    iget-object p1, p1, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->source:Ljava/lang/Object;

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
    .locals 1

    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->source:Ljava/lang/Object;

    filled-new-array {v0, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "stored",
            "source"
        }
    .end annotation

    .line 13
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored:Ljava/lang/Object;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->source:Ljava/lang/Object;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ldev/oos/nativepanels/MediaEntryBridge-IA;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 13
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 13
    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->source:Ljava/lang/Object;

    invoke-static {v0, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public source()Ljava/lang/Object;
    .locals 0

    .line 13
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->source:Ljava/lang/Object;

    return-object p0
.end method

.method public stored()Ljava/lang/Object;
    .locals 0

    .line 13
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->stored:Ljava/lang/Object;

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 13
    invoke-direct {p0}, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/MediaEntryBridge$Supplied;

    const-string v1, "stored;source"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
