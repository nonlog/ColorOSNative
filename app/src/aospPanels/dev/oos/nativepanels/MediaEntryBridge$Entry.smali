.class final Ldev/oos/nativepanels/MediaEntryBridge$Entry;
.super Lcom/android/tools/r8/RecordTag;
.source "MediaEntryBridge.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/MediaEntryBridge;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Entry"
.end annotation


# instance fields
.field private final data:Ljava/lang/Object;

.field private final id:Ljava/lang/Object;

.field private final playing:Z

.field private final token:Ljava/lang/Object;


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    iget-boolean v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing:Z

    iget-boolean v1, p1, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing:Z

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->data:Ljava/lang/Object;

    iget-object v1, p1, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->data:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id:Ljava/lang/Object;

    iget-object v1, p1, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token:Ljava/lang/Object;

    iget-object p1, p1, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token:Ljava/lang/Object;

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

    iget-object v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->data:Ljava/lang/Object;

    iget-object v1, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id:Ljava/lang/Object;

    iget-object v2, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token:Ljava/lang/Object;

    iget-boolean p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing:Z

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "data",
            "id",
            "token",
            "playing"
        }
    .end annotation

    .line 12
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->data:Ljava/lang/Object;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id:Ljava/lang/Object;

    iput-object p3, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token:Ljava/lang/Object;

    iput-boolean p4, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing:Z

    return-void
.end method


# virtual methods
.method public data()Ljava/lang/Object;
    .locals 0

    .line 12
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->data:Ljava/lang/Object;

    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 12
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 12
    iget-boolean v0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing:Z

    iget-object v1, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->data:Ljava/lang/Object;

    iget-object v2, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id:Ljava/lang/Object;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token:Ljava/lang/Object;

    invoke-static {v0, v1, v2, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public id()Ljava/lang/Object;
    .locals 0

    .line 12
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->id:Ljava/lang/Object;

    return-object p0
.end method

.method public playing()Z
    .locals 0

    .line 12
    iget-boolean p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->playing:Z

    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 12
    invoke-direct {p0}, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;

    const-string v1, "data;id;token;playing"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public token()Ljava/lang/Object;
    .locals 0

    .line 12
    iget-object p0, p0, Ldev/oos/nativepanels/MediaEntryBridge$Entry;->token:Ljava/lang/Object;

    return-object p0
.end method
