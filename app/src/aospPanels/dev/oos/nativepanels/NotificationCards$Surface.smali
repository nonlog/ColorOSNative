.class final enum Ldev/oos/nativepanels/NotificationCards$Surface;
.super Ljava/lang/Enum;
.source "NotificationCards.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/NotificationCards;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "Surface"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ldev/oos/nativepanels/NotificationCards$Surface;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum BUNDLE:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum CALL:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum COLORIZED:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum MEDIA:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum OUTER_ONLY:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum STANDARD:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum SUMMARY:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum UNBOUND:Ldev/oos/nativepanels/NotificationCards$Surface;

.field public static final enum WAITING_FOR_TINT:Ldev/oos/nativepanels/NotificationCards$Surface;


# direct methods
.method private static synthetic $values()[Ldev/oos/nativepanels/NotificationCards$Surface;
    .locals 9

    .line 80
    sget-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->STANDARD:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v1, Ldev/oos/nativepanels/NotificationCards$Surface;->OUTER_ONLY:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v2, Ldev/oos/nativepanels/NotificationCards$Surface;->COLORIZED:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v3, Ldev/oos/nativepanels/NotificationCards$Surface;->UNBOUND:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v4, Ldev/oos/nativepanels/NotificationCards$Surface;->BUNDLE:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v5, Ldev/oos/nativepanels/NotificationCards$Surface;->SUMMARY:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v6, Ldev/oos/nativepanels/NotificationCards$Surface;->CALL:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v7, Ldev/oos/nativepanels/NotificationCards$Surface;->MEDIA:Ldev/oos/nativepanels/NotificationCards$Surface;

    sget-object v8, Ldev/oos/nativepanels/NotificationCards$Surface;->WAITING_FOR_TINT:Ldev/oos/nativepanels/NotificationCards$Surface;

    filled-new-array/range {v0 .. v8}, [Ldev/oos/nativepanels/NotificationCards$Surface;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 81
    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "STANDARD"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->STANDARD:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "OUTER_ONLY"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->OUTER_ONLY:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "COLORIZED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->COLORIZED:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "UNBOUND"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->UNBOUND:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "BUNDLE"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->BUNDLE:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "SUMMARY"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->SUMMARY:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "CALL"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->CALL:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "MEDIA"

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->MEDIA:Ldev/oos/nativepanels/NotificationCards$Surface;

    new-instance v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    const-string v1, "WAITING_FOR_TINT"

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/NotificationCards$Surface;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->WAITING_FOR_TINT:Ldev/oos/nativepanels/NotificationCards$Surface;

    .line 80
    invoke-static {}, Ldev/oos/nativepanels/NotificationCards$Surface;->$values()[Ldev/oos/nativepanels/NotificationCards$Surface;

    move-result-object v0

    sput-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->$VALUES:[Ldev/oos/nativepanels/NotificationCards$Surface;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 80
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ldev/oos/nativepanels/NotificationCards$Surface;
    .locals 1

    .line 80
    const-class v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0
.end method

.method public static values()[Ldev/oos/nativepanels/NotificationCards$Surface;
    .locals 1

    .line 80
    sget-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->$VALUES:[Ldev/oos/nativepanels/NotificationCards$Surface;

    invoke-virtual {v0}, [Ldev/oos/nativepanels/NotificationCards$Surface;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object v0
.end method


# virtual methods
.method usesShadeBackground()Z
    .locals 1

    .line 83
    sget-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->STANDARD:Ldev/oos/nativepanels/NotificationCards$Surface;

    if-eq p0, v0, :cond_1

    sget-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->OUTER_ONLY:Ldev/oos/nativepanels/NotificationCards$Surface;

    if-eq p0, v0, :cond_1

    sget-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->BUNDLE:Ldev/oos/nativepanels/NotificationCards$Surface;

    if-eq p0, v0, :cond_1

    sget-object v0, Ldev/oos/nativepanels/NotificationCards$Surface;->SUMMARY:Ldev/oos/nativepanels/NotificationCards$Surface;

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method
