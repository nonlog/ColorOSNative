.class final Ldev/oos/nativepanels/ShadeDecor$ButtonColors;
.super Lcom/android/tools/r8/RecordTag;
.source "ShadeDecor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/ShadeDecor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "ButtonColors"
.end annotation


# instance fields
.field private final activeBackground:I

.field private final activeIcon:I

.field private final inactiveBackground:I

.field private final inactiveIcon:I


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeBackground:I

    iget v1, p1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeBackground:I

    if-ne v0, v1, :cond_0

    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeIcon:I

    iget v1, p1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeIcon:I

    if-ne v0, v1, :cond_0

    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveBackground:I

    iget v1, p1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveBackground:I

    if-ne v0, v1, :cond_0

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveIcon:I

    iget p1, p1, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveIcon:I

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private synthetic $record$getFieldsAsObjects()[Ljava/lang/Object;
    .locals 3

    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeBackground:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeIcon:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveBackground:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveIcon:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(IIII)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "activeBackground",
            "activeIcon",
            "inactiveBackground",
            "inactiveIcon"
        }
    .end annotation

    .line 91
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput p1, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeBackground:I

    iput p2, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeIcon:I

    iput p3, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveBackground:I

    iput p4, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveIcon:I

    return-void
.end method


# virtual methods
.method public activeBackground()I
    .locals 0

    .line 91
    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeBackground:I

    return p0
.end method

.method public activeIcon()I
    .locals 0

    .line 91
    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeIcon:I

    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 91
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 91
    iget v0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeBackground:I

    iget v1, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->activeIcon:I

    iget v2, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveBackground:I

    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveIcon:I

    invoke-static {v0, v1, v2, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(IIII)I

    move-result p0

    return p0
.end method

.method public inactiveBackground()I
    .locals 0

    .line 91
    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveBackground:I

    return p0
.end method

.method public inactiveIcon()I
    .locals 0

    .line 91
    iget p0, p0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->inactiveIcon:I

    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 91
    invoke-direct {p0}, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/ShadeDecor$ButtonColors;

    const-string v1, "activeBackground;activeIcon;inactiveBackground;inactiveIcon"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
