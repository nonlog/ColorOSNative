.class final enum Ldev/oos/nativepanels/CombinedMedia$Scenes;
.super Ljava/lang/Enum;
.source "CombinedMedia.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedMedia;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "Scenes"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ldev/oos/nativepanels/CombinedMedia$Scenes;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ldev/oos/nativepanels/CombinedMedia$Scenes;

.field public static final enum EMPTY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

.field public static final enum EXPANDED_ONLY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

.field public static final enum LEGACY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

.field public static final enum SHARED:Ldev/oos/nativepanels/CombinedMedia$Scenes;


# direct methods
.method private static synthetic $values()[Ldev/oos/nativepanels/CombinedMedia$Scenes;
    .locals 4

    .line 32
    sget-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->LEGACY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    sget-object v1, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EMPTY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    sget-object v2, Ldev/oos/nativepanels/CombinedMedia$Scenes;->SHARED:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    sget-object v3, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EXPANDED_ONLY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    filled-new-array {v0, v1, v2, v3}, [Ldev/oos/nativepanels/CombinedMedia$Scenes;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 33
    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;

    const-string v1, "LEGACY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedMedia$Scenes;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->LEGACY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;

    const-string v1, "EMPTY"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedMedia$Scenes;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EMPTY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;

    const-string v1, "SHARED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedMedia$Scenes;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->SHARED:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    new-instance v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;

    const-string v1, "EXPANDED_ONLY"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedMedia$Scenes;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EXPANDED_ONLY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    .line 32
    invoke-static {}, Ldev/oos/nativepanels/CombinedMedia$Scenes;->$values()[Ldev/oos/nativepanels/CombinedMedia$Scenes;

    move-result-object v0

    sput-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->$VALUES:[Ldev/oos/nativepanels/CombinedMedia$Scenes;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 32
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method static fromCards(ZZZ)Ldev/oos/nativepanels/CombinedMedia$Scenes;
    .locals 0

    if-nez p0, :cond_0

    .line 36
    sget-object p0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EMPTY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    return-object p0

    :cond_0
    if-eqz p1, :cond_1

    if-nez p2, :cond_1

    .line 37
    sget-object p0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->SHARED:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    return-object p0

    :cond_1
    sget-object p0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EXPANDED_ONLY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Ldev/oos/nativepanels/CombinedMedia$Scenes;
    .locals 1

    .line 32
    const-class v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/CombinedMedia$Scenes;

    return-object p0
.end method

.method public static values()[Ldev/oos/nativepanels/CombinedMedia$Scenes;
    .locals 1

    .line 32
    sget-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->$VALUES:[Ldev/oos/nativepanels/CombinedMedia$Scenes;

    invoke-virtual {v0}, [Ldev/oos/nativepanels/CombinedMedia$Scenes;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ldev/oos/nativepanels/CombinedMedia$Scenes;

    return-object v0
.end method


# virtual methods
.method visible(Z)Z
    .locals 1

    .line 41
    sget-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->SHARED:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    if-eq p0, v0, :cond_1

    sget-object v0, Ldev/oos/nativepanels/CombinedMedia$Scenes;->EXPANDED_ONLY:Ldev/oos/nativepanels/CombinedMedia$Scenes;

    if-ne p0, v0, :cond_0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method
