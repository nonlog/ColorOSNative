.class synthetic Ldev/oos/nativepanels/ShadePullMotion$1;
.super Ljava/lang/Object;
.source "ShadePullMotion.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/ShadePullMotion;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 235
    invoke-static {}, Ldev/oos/nativepanels/ShadePullMotion$Pane;->values()[Ldev/oos/nativepanels/ShadePullMotion$Pane;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Ldev/oos/nativepanels/ShadePullMotion$1;->$SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane:[I

    :try_start_0
    sget-object v1, Ldev/oos/nativepanels/ShadePullMotion$Pane;->PORTRAIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadePullMotion$Pane;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, Ldev/oos/nativepanels/ShadePullMotion$1;->$SwitchMap$dev$oos$nativepanels$ShadePullMotion$Pane:[I

    sget-object v1, Ldev/oos/nativepanels/ShadePullMotion$Pane;->SPLIT:Ldev/oos/nativepanels/ShadePullMotion$Pane;

    invoke-virtual {v1}, Ldev/oos/nativepanels/ShadePullMotion$Pane;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    return-void
.end method
