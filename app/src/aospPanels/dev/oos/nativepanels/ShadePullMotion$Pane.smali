.class final enum Ldev/oos/nativepanels/ShadePullMotion$Pane;
.super Ljava/lang/Enum;
.source "ShadePullMotion.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/ShadePullMotion;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "Pane"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ldev/oos/nativepanels/ShadePullMotion$Pane;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ldev/oos/nativepanels/ShadePullMotion$Pane;

.field public static final enum PORTRAIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

.field public static final enum SPLIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

.field public static final enum STOCK:Ldev/oos/nativepanels/ShadePullMotion$Pane;


# direct methods
.method private static synthetic $values()[Ldev/oos/nativepanels/ShadePullMotion$Pane;
    .locals 3

    .line 12
    sget-object v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;->STOCK:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    sget-object v1, Ldev/oos/nativepanels/ShadePullMotion$Pane;->PORTRAIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    sget-object v2, Ldev/oos/nativepanels/ShadePullMotion$Pane;->SPLIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    filled-new-array {v0, v1, v2}, [Ldev/oos/nativepanels/ShadePullMotion$Pane;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 12
    new-instance v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;

    const-string v1, "STOCK"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/ShadePullMotion$Pane;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;->STOCK:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    new-instance v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;

    const-string v1, "PORTRAIT"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/ShadePullMotion$Pane;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;->PORTRAIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    new-instance v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;

    const-string v1, "SPLIT"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Ldev/oos/nativepanels/ShadePullMotion$Pane;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;->SPLIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    invoke-static {}, Ldev/oos/nativepanels/ShadePullMotion$Pane;->$values()[Ldev/oos/nativepanels/ShadePullMotion$Pane;

    move-result-object v0

    sput-object v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;->$VALUES:[Ldev/oos/nativepanels/ShadePullMotion$Pane;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 12
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ldev/oos/nativepanels/ShadePullMotion$Pane;
    .locals 1

    .line 12
    const-class v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ldev/oos/nativepanels/ShadePullMotion$Pane;

    return-object p0
.end method

.method public static values()[Ldev/oos/nativepanels/ShadePullMotion$Pane;
    .locals 1

    .line 12
    sget-object v0, Ldev/oos/nativepanels/ShadePullMotion$Pane;->$VALUES:[Ldev/oos/nativepanels/ShadePullMotion$Pane;

    invoke-virtual {v0}, [Ldev/oos/nativepanels/ShadePullMotion$Pane;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ldev/oos/nativepanels/ShadePullMotion$Pane;

    return-object v0
.end method
