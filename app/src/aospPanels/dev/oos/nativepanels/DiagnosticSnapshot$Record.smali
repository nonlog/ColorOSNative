.class final Ldev/oos/nativepanels/DiagnosticSnapshot$Record;
.super Lcom/android/tools/r8/RecordTag;
.source "DiagnosticSnapshot.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/DiagnosticSnapshot;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Record"
.end annotation


# instance fields
.field private final text:Ljava/lang/String;

.field private final time:J


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 4

    instance-of v0, p1, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;

    iget-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->time:J

    iget-wide v2, p1, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->time:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->text:Ljava/lang/String;

    iget-object p1, p1, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->text:Ljava/lang/String;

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

    iget-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->time:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->text:Ljava/lang/String;

    filled-new-array {v0, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(JLjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "time",
            "text"
        }
    .end annotation

    .line 11
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-wide p1, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->time:J

    iput-object p3, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->text:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 11
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 11
    iget-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->time:J

    iget-object p0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->text:Ljava/lang/String;

    invoke-static {v0, v1, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(JLjava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public text()Ljava/lang/String;
    .locals 0

    .line 11
    iget-object p0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->text:Ljava/lang/String;

    return-object p0
.end method

.method public time()J
    .locals 2

    .line 11
    iget-wide v0, p0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->time:J

    return-wide v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 11
    invoke-direct {p0}, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/DiagnosticSnapshot$Record;

    const-string v1, "time;text"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
