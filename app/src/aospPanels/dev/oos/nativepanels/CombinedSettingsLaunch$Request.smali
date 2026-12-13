.class final Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;
.super Lcom/android/tools/r8/RecordTag;
.source "CombinedSettingsLaunch.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedSettingsLaunch;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Request"
.end annotation


# instance fields
.field private final expires:J

.field private final source:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final tile:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 4

    instance-of v0, p1, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    iget-wide v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->expires:J

    iget-wide v2, p1, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->expires:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->source:Ljava/lang/ref/WeakReference;

    iget-object v1, p1, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->source:Ljava/lang/ref/WeakReference;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->tile:Ljava/lang/ref/WeakReference;

    iget-object p1, p1, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->tile:Ljava/lang/ref/WeakReference;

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

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->source:Ljava/lang/ref/WeakReference;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->tile:Ljava/lang/ref/WeakReference;

    iget-wide v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->expires:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    filled-new-array {v0, v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetsource(Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;)Ljava/lang/ref/WeakReference;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->source:Ljava/lang/ref/WeakReference;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgettile(Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;)Ljava/lang/ref/WeakReference;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->tile:Ljava/lang/ref/WeakReference;

    return-object p0
.end method

.method private constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;J)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "source",
            "tile",
            "expires"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;J)V"
        }
    .end annotation

    .line 31
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->source:Ljava/lang/ref/WeakReference;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->tile:Ljava/lang/ref/WeakReference;

    iput-wide p3, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->expires:J

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;JLdev/oos/nativepanels/CombinedSettingsLaunch-IA;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;J)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 31
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public expires()J
    .locals 2

    .line 31
    iget-wide v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->expires:J

    return-wide v0
.end method

.method fresh()Z
    .locals 4

    .line 32
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->expires:J

    cmp-long p0, v0, v2

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 31
    iget-wide v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->expires:J

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->source:Ljava/lang/ref/WeakReference;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->tile:Ljava/lang/ref/WeakReference;

    invoke-static {v0, v1, v2, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(JLjava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public source()Ljava/lang/ref/WeakReference;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 31
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->source:Ljava/lang/ref/WeakReference;

    return-object p0
.end method

.method public tile()Ljava/lang/ref/WeakReference;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 31
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->tile:Ljava/lang/ref/WeakReference;

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 31
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/CombinedSettingsLaunch$Request;

    const-string v1, "source;tile;expires"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
