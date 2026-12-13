.class final enum Ldev/oos/nativepanels/CombinedTileClicks$Action;
.super Ljava/lang/Enum;
.source "CombinedTileClicks.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedTileClicks;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "Action"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ldev/oos/nativepanels/CombinedTileClicks$Action;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ldev/oos/nativepanels/CombinedTileClicks$Action;

.field public static final enum DETAIL_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

.field public static final enum PANEL:Ldev/oos/nativepanels/CombinedTileClicks$Action;

.field public static final enum SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

.field public static final enum TOGGLE_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;


# direct methods
.method private static synthetic $values()[Ldev/oos/nativepanels/CombinedTileClicks$Action;
    .locals 4

    .line 35
    sget-object v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    sget-object v1, Ldev/oos/nativepanels/CombinedTileClicks$Action;->TOGGLE_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    sget-object v2, Ldev/oos/nativepanels/CombinedTileClicks$Action;->DETAIL_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    sget-object v3, Ldev/oos/nativepanels/CombinedTileClicks$Action;->PANEL:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    filled-new-array {v0, v1, v2, v3}, [Ldev/oos/nativepanels/CombinedTileClicks$Action;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 35
    new-instance v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;

    const-string v1, "SYSTEM"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedTileClicks$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->SYSTEM:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    new-instance v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;

    const-string v1, "TOGGLE_OPLUS"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedTileClicks$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->TOGGLE_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    new-instance v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;

    const-string v1, "DETAIL_OPLUS"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedTileClicks$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->DETAIL_OPLUS:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    new-instance v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;

    const-string v1, "PANEL"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/CombinedTileClicks$Action;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->PANEL:Ldev/oos/nativepanels/CombinedTileClicks$Action;

    invoke-static {}, Ldev/oos/nativepanels/CombinedTileClicks$Action;->$values()[Ldev/oos/nativepanels/CombinedTileClicks$Action;

    move-result-object v0

    sput-object v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->$VALUES:[Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 35
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ldev/oos/nativepanels/CombinedTileClicks$Action;
    .locals 1

    .line 35
    const-class v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object p0
.end method

.method public static values()[Ldev/oos/nativepanels/CombinedTileClicks$Action;
    .locals 1

    .line 35
    sget-object v0, Ldev/oos/nativepanels/CombinedTileClicks$Action;->$VALUES:[Ldev/oos/nativepanels/CombinedTileClicks$Action;

    invoke-virtual {v0}, [Ldev/oos/nativepanels/CombinedTileClicks$Action;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ldev/oos/nativepanels/CombinedTileClicks$Action;

    return-object v0
.end method
