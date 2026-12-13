.class final Ldev/oos/nativepanels/BatteryFrameSize;
.super Lcom/android/tools/r8/RecordTag;
.source "BatteryFrameSize.java"


# instance fields
.field private final bodyHeight:F

.field private final bodyWidth:F

.field private final capWidth:F


# direct methods
.method private synthetic $record$equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ldev/oos/nativepanels/BatteryFrameSize;

    if-eqz v0, :cond_0

    check-cast p1, Ldev/oos/nativepanels/BatteryFrameSize;

    iget v0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyWidth:F

    iget v1, p1, Ldev/oos/nativepanels/BatteryFrameSize;->bodyWidth:F

    cmpl-float v0, v0, v1

    if-nez v0, :cond_0

    iget v0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyHeight:F

    iget v1, p1, Ldev/oos/nativepanels/BatteryFrameSize;->bodyHeight:F

    cmpl-float v0, v0, v1

    if-nez v0, :cond_0

    iget p0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->capWidth:F

    iget p1, p1, Ldev/oos/nativepanels/BatteryFrameSize;->capWidth:F

    cmpl-float p0, p0, p1

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private synthetic $record$getFieldsAsObjects()[Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyWidth:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iget v1, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyHeight:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    iget p0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->capWidth:F

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    filled-new-array {v0, v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(FFF)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "bodyWidth",
            "bodyHeight",
            "capWidth"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Lcom/android/tools/r8/RecordTag;-><init>()V

    iput p1, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyWidth:F

    iput p2, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyHeight:F

    iput p3, p0, Ldev/oos/nativepanels/BatteryFrameSize;->capWidth:F

    return-void
.end method

.method static fitScale(FFFF)F
    .locals 2

    const/4 v0, 0x0

    cmpg-float v1, p0, v0

    if-lez v1, :cond_1

    cmpg-float v1, p1, v0

    if-lez v1, :cond_1

    cmpg-float v1, p2, v0

    if-lez v1, :cond_1

    cmpg-float v1, p3, v0

    if-gtz v1, :cond_0

    goto :goto_0

    :cond_0
    div-float/2addr p2, p0

    div-float/2addr p3, p1

    .line 18
    invoke-static {p2, p3}, Ljava/lang/Math;->min(FF)F

    move-result p0

    const p1, 0x3f4ccccd    # 0.8f

    mul-float/2addr p0, p1

    return p0

    :cond_1
    :goto_0
    return v0
.end method

.method static read(Ldev/oos/nativepanels/PanelRuntime;)Ldev/oos/nativepanels/BatteryFrameSize;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 6
    const-string v0, "com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryFrame"

    invoke-virtual {p0, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string v0, "INSTANCE"

    invoke-virtual {p0, v0}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Class;

    const-string v3, "getBodyPathSpec"

    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "getCapPathSpec"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-static {v2, v3, v4}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v2, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "viewportWidth"

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v1

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "viewportHeight"

    invoke-virtual {v3, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result v0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    invoke-virtual {v2, p0}, Ljava/lang/reflect/Field;->getFloat(Ljava/lang/Object;)F

    move-result p0

    .line 12
    new-instance v2, Ldev/oos/nativepanels/BatteryFrameSize;

    invoke-direct {v2, v1, v0, p0}, Ldev/oos/nativepanels/BatteryFrameSize;-><init>(FFF)V

    return-object v2
.end method


# virtual methods
.method public bodyHeight()F
    .locals 0

    .line 4
    iget p0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyHeight:F

    return p0
.end method

.method public bodyWidth()F
    .locals 0

    .line 4
    iget p0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyWidth:F

    return p0
.end method

.method public capWidth()F
    .locals 0

    .line 4
    iget p0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->capWidth:F

    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/BatteryFrameSize;->$record$equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 4
    iget v0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyWidth:F

    iget v1, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyHeight:F

    iget p0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->capWidth:F

    invoke-static {v0, v1, p0}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m(FFF)I

    move-result p0

    return p0
.end method

.method normalWidth(I)I
    .locals 2

    if-lez p1, :cond_1

    .line 24
    iget v0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyHeight:F

    const/4 v1, 0x0

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_0

    goto :goto_0

    :cond_0
    int-to-float p1, p1

    div-float/2addr p1, v0

    .line 26
    iget v0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->bodyWidth:F

    mul-float/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    iget p0, p0, Ldev/oos/nativepanels/BatteryFrameSize;->capWidth:F

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    add-int/2addr v0, p0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p0

    add-int/2addr v0, p0

    return v0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 4
    invoke-direct {p0}, Ldev/oos/nativepanels/BatteryFrameSize;->$record$getFieldsAsObjects()[Ljava/lang/Object;

    move-result-object p0

    const-class v0, Ldev/oos/nativepanels/BatteryFrameSize;

    const-string v1, "bodyWidth;bodyHeight;capWidth"

    invoke-static {p0, v0, v1}, Ldev/oos/nativepanels/RuntimeReply$$ExternalSyntheticRecord0;->m([Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
