.class final Ldev/oos/nativepanels/RuntimeReply;
.super Lcom/android/tools/r8/RecordTag;
.source "RuntimeReply.java"


# instance fields
.field private final code:I

.field private final failure:Ljava/lang/RuntimeException;

.field private final report:Ljava/lang/String;

.field private final values:Landroid/os/Bundle;


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/RuntimeReply;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/RuntimeReply;

    iget v0, p0, Ldev/oos/nativepanels/RuntimeReply;->code:I

    iget v1, p1, Ldev/oos/nativepanels/RuntimeReply;->code:I

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/RuntimeReply;->report:Ljava/lang/String;

    iget-object v1, p1, Ldev/oos/nativepanels/RuntimeReply;->report:Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/RuntimeReply;->values:Landroid/os/Bundle;

    iget-object v1, p1, Ldev/oos/nativepanels/RuntimeReply;->values:Landroid/os/Bundle;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/RuntimeReply;->failure:Ljava/lang/RuntimeException;

    iget-object p1, p1, Ldev/oos/nativepanels/RuntimeReply;->failure:Ljava/lang/RuntimeException;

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

    iget v0, p0, Ldev/oos/nativepanels/RuntimeReply;->code:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/RuntimeReply;->report:Ljava/lang/String;

    iget-object v2, p0, Ldev/oos/nativepanels/RuntimeReply;->values:Landroid/os/Bundle;

    iget-object p0, p0, Ldev/oos/nativepanels/RuntimeReply;->failure:Ljava/lang/RuntimeException;

    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(ILjava/lang/String;Landroid/os/Bundle;Ljava/lang/RuntimeException;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "code",
            "report",
            "values",
            "failure"
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput p1, p0, Ldev/oos/nativepanels/RuntimeReply;->code:I

    iput-object p2, p0, Ldev/oos/nativepanels/RuntimeReply;->report:Ljava/lang/String;

    iput-object p3, p0, Ldev/oos/nativepanels/RuntimeReply;->values:Landroid/os/Bundle;

    iput-object p4, p0, Ldev/oos/nativepanels/RuntimeReply;->failure:Ljava/lang/RuntimeException;

    return-void
.end method

.method static capture(Ljava/util/function/Supplier;)Ldev/oos/nativepanels/RuntimeReply;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Supplier<",
            "Ldev/oos/nativepanels/RuntimeReply;",
            ">;)",
            "Ldev/oos/nativepanels/RuntimeReply;"
        }
    .end annotation

    .line 11
    :try_start_0
    invoke-interface {p0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/RuntimeReply;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 13
    new-instance v0, Ldev/oos/nativepanels/RuntimeReply;

    invoke-static {p0}, Ldev/oos/nativepanels/RuntimeReply;->fallback(Ljava/lang/RuntimeException;)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    const/4 v3, -0x1

    invoke-direct {v0, v3, v1, v2, p0}, Ldev/oos/nativepanels/RuntimeReply;-><init>(ILjava/lang/String;Landroid/os/Bundle;Ljava/lang/RuntimeException;)V

    return-object v0
.end method

.method private static fallback(Ljava/lang/RuntimeException;)Ljava/lang/String;
    .locals 2

    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "AOSP Panels 0.6.85\nSystemUI diagnostics unavailable: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static varargs text(Landroid/content/res/Resources;I[Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 33
    :try_start_0
    invoke-virtual {p0, p1, p2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    .line 36
    :catch_0
    const-string p0, "AOSP Panels"

    return-object p0
.end method

.method static withReport(ILandroid/os/Bundle;Ljava/util/function/Supplier;)Ldev/oos/nativepanels/RuntimeReply;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroid/os/Bundle;",
            "Ljava/util/function/Supplier<",
            "Ljava/lang/String;",
            ">;)",
            "Ldev/oos/nativepanels/RuntimeReply;"
        }
    .end annotation

    .line 19
    :try_start_0
    new-instance v0, Ldev/oos/nativepanels/RuntimeReply;

    invoke-interface {p2}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p2, p1, v1}, Ldev/oos/nativepanels/RuntimeReply;-><init>(ILjava/lang/String;Landroid/os/Bundle;Ljava/lang/RuntimeException;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p2

    .line 22
    new-instance v0, Ldev/oos/nativepanels/RuntimeReply;

    invoke-static {p2}, Ldev/oos/nativepanels/RuntimeReply;->fallback(Ljava/lang/RuntimeException;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, v1, p1, p2}, Ldev/oos/nativepanels/RuntimeReply;-><init>(ILjava/lang/String;Landroid/os/Bundle;Ljava/lang/RuntimeException;)V

    return-object v0
.end method


# virtual methods
.method public code()I
    .locals 0

    .line 8
    iget p0, p0, Ldev/oos/nativepanels/RuntimeReply;->code:I

    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/RuntimeReply;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public failure()Ljava/lang/RuntimeException;
    .locals 0

    .line 8
    iget-object p0, p0, Ldev/oos/nativepanels/RuntimeReply;->failure:Ljava/lang/RuntimeException;

    return-object p0
.end method

.method public final hashCode()I
    .locals 3

    .line 8
    iget v0, p0, Ldev/oos/nativepanels/RuntimeReply;->code:I

    iget-object v1, p0, Ldev/oos/nativepanels/RuntimeReply;->report:Ljava/lang/String;

    iget-object v2, p0, Ldev/oos/nativepanels/RuntimeReply;->values:Landroid/os/Bundle;

    iget-object p0, p0, Ldev/oos/nativepanels/RuntimeReply;->failure:Ljava/lang/RuntimeException;

    invoke-static {v0, v1, v2, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public report()Ljava/lang/String;
    .locals 0

    .line 8
    iget-object p0, p0, Ldev/oos/nativepanels/RuntimeReply;->report:Ljava/lang/String;

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 8
    invoke-direct {p0}, Ldev/oos/nativepanels/RuntimeReply;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/RuntimeReply;

    const-string v1, "code;report;values;failure"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public values()Landroid/os/Bundle;
    .locals 0

    .line 8
    iget-object p0, p0, Ldev/oos/nativepanels/RuntimeReply;->values:Landroid/os/Bundle;

    return-object p0
.end method
