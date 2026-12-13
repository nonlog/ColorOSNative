.class final Ldev/oos/nativepanels/Protocol;
.super Ljava/lang/Object;
.source "Protocol.java"


# static fields
.field static final ACTION:Ljava/lang/String; = "dev.oos.nativepanels.COMMAND.9f858ebf3066fe363b8904e8b7749056dcb75862d2f878aeabc7469844735259"

.field static final AVAILABLE:Ljava/lang/String; = "availableFeatures"

.field static final KEYS:[Ljava/lang/String;

.field static final PERMISSION:Ljava/lang/String; = "dev.oos.nativepanels.permission.CONTROL"

.field static final REVISION:Ljava/lang/String; = "systemUiRevision"

.field static final TARGET:Ljava/lang/String; = "com.android.systemui"

.field static final UNAVAILABLE:I = -0x2


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0xa

    .line 10
    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "internet"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "modes"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "bluetooth"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "media"

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "channels"

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "flashlight"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "ime"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "privacy"

    aput-object v2, v0, v1

    const/16 v1, 0x8

    const-string v2, "users"

    aput-object v2, v0, v1

    const/16 v1, 0x9

    const-string v2, "notification_cards"

    aput-object v2, v0, v1

    sput-object v0, Ldev/oos/nativepanels/Protocol;->KEYS:[Ljava/lang/String;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static hasLiveState(Landroid/os/Bundle;)Z
    .locals 7

    const/4 v0, 0x0

    if-eqz p0, :cond_5

    .line 17
    const-string v1, "systemUiRevision"

    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "9f858ebf3066fe363b8904e8b7749056dcb75862d2f878aeabc7469844735259"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const-string v1, "ready"

    .line 18
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_2

    .line 19
    :cond_0
    const-string v1, "availableFeatures"

    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v1

    if-nez v1, :cond_1

    return v0

    .line 21
    :cond_1
    sget-object v2, Ldev/oos/nativepanels/Protocol;->KEYS:[Ljava/lang/String;

    array-length v3, v2

    move v4, v0

    :goto_0
    if-ge v4, v3, :cond_4

    aget-object v5, v2, v4

    .line 22
    invoke-virtual {p0, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v1, v5}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    return v0

    :cond_4
    const/4 p0, 0x1

    return p0

    :cond_5
    :goto_2
    return v0
.end method

.method static isFeature(Ljava/lang/String;)Z
    .locals 5

    .line 35
    sget-object v0, Ldev/oos/nativepanels/Protocol;->KEYS:[Ljava/lang/String;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, v0, v3

    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return v2
.end method

.method static oosPanel(Ljava/lang/String;)Z
    .locals 4

    .line 28
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, -0x1

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "bluetooth"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x6

    goto :goto_0

    :sswitch_1
    const-string v0, "internet"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v3, 0x5

    goto :goto_0

    :sswitch_2
    const-string v0, "users"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_3
    const-string v0, "modes"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_4
    const-string v0, "media"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_5
    const-string v0, "privacy"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto :goto_0

    :cond_5
    move v3, v1

    goto :goto_0

    :sswitch_6
    const-string v0, "flashlight"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto :goto_0

    :cond_6
    move v3, v2

    :goto_0
    packed-switch v3, :pswitch_data_0

    return v2

    :pswitch_0
    return v1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x468444da -> :sswitch_6
        -0x12bedc78 -> :sswitch_5
        0x62f6fe4 -> :sswitch_4
        0x633fb30 -> :sswitch_3
        0x6a68e08 -> :sswitch_2
        0x21ffc741 -> :sswitch_1
        0x755ac2ae -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
