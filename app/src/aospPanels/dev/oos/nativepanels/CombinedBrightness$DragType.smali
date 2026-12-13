.class final Ldev/oos/nativepanels/CombinedBrightness$DragType;
.super Lcom/android/tools/r8/RecordTag;
.source "CombinedBrightness.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedBrightness;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "DragType"
.end annotation


# instance fields
.field private final allocator:Ldev/oos/nativepanels/CombinedBrightness$Allocator;

.field private final brightness:Ljava/lang/reflect/Field;

.field private final type:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/CombinedBrightness$DragType;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/CombinedBrightness$DragType;

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type:Ljava/lang/Class;

    iget-object v1, p1, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type:Ljava/lang/Class;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->allocator:Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    iget-object v1, p1, Ldev/oos/nativepanels/CombinedBrightness$DragType;->allocator:Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness:Ljava/lang/reflect/Field;

    iget-object p1, p1, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness:Ljava/lang/reflect/Field;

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

    iget-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type:Ljava/lang/Class;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->allocator:Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness:Ljava/lang/reflect/Field;

    filled-new-array {v0, v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private constructor <init>(Ljava/lang/Class;Ldev/oos/nativepanels/CombinedBrightness$Allocator;Ljava/lang/reflect/Field;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "type",
            "allocator",
            "brightness"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ldev/oos/nativepanels/CombinedBrightness$Allocator;",
            "Ljava/lang/reflect/Field;",
            ")V"
        }
    .end annotation

    .line 26
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type:Ljava/lang/Class;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->allocator:Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    iput-object p3, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness:Ljava/lang/reflect/Field;

    return-void
.end method

.method static read(Ljava/lang/Class;Ldev/oos/nativepanels/CombinedBrightness$Allocator;)Ldev/oos/nativepanels/CombinedBrightness$DragType;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ldev/oos/nativepanels/CombinedBrightness$Allocator;",
            ")",
            "Ldev/oos/nativepanels/CombinedBrightness$DragType;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 30
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Ljava/lang/Object;

    if-ne v0, v1, :cond_6

    .line 32
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    .line 33
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v5

    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    if-nez v2, :cond_1

    .line 34
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v5, "brightness"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v2

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    if-ne v2, v5, :cond_1

    move-object v2, v4

    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 35
    :cond_1
    new-instance p1, Ljava/lang/NoSuchFieldException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ".brightness-only event"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/NoSuchFieldException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 38
    :cond_2
    const-string v0, ".brightness"

    if-eqz v2, :cond_5

    const/4 v1, 0x1

    .line 39
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 42
    invoke-interface {p1, p0}, Ldev/oos/nativepanels/CombinedBrightness$Allocator;->create(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 43
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    if-ne v4, p0, :cond_4

    .line 44
    invoke-virtual {v2, v3, v1}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V

    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v3

    if-ne v3, v1, :cond_3

    .line 46
    new-instance v0, Ldev/oos/nativepanels/CombinedBrightness$DragType;

    invoke-direct {v0, p0, p1, v2}, Ldev/oos/nativepanels/CombinedBrightness$DragType;-><init>(Ljava/lang/Class;Ldev/oos/nativepanels/CombinedBrightness$Allocator;Ljava/lang/reflect/Field;)V

    return-object v0

    .line 45
    :cond_3
    new-instance p1, Ljava/lang/IllegalAccessException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalAccessException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 43
    :cond_4
    new-instance p1, Ljava/lang/InstantiationException;

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/InstantiationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 38
    :cond_5
    new-instance p1, Ljava/lang/NoSuchFieldException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/NoSuchFieldException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 30
    :cond_6
    new-instance p1, Ljava/lang/NoSuchFieldException;

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/NoSuchFieldException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public allocator()Ldev/oos/nativepanels/CombinedBrightness$Allocator;
    .locals 0

    .line 26
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->allocator:Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    return-object p0
.end method

.method public brightness()Ljava/lang/reflect/Field;
    .locals 0

    .line 26
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 26
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 26
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type:Ljava/lang/Class;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->allocator:Ldev/oos/nativepanels/CombinedBrightness$Allocator;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->brightness:Ljava/lang/reflect/Field;

    invoke-static {v0, v1, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 26
    invoke-direct {p0}, Ldev/oos/nativepanels/CombinedBrightness$DragType;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/CombinedBrightness$DragType;

    const-string v1, "type;allocator;brightness"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public type()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 26
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedBrightness$DragType;->type:Ljava/lang/Class;

    return-object p0
.end method
