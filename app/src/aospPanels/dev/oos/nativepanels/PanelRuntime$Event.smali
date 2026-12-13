.class final Ldev/oos/nativepanels/PanelRuntime$Event;
.super Ljava/lang/Object;
.source "PanelRuntime.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/PanelRuntime;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Event"
.end annotation


# instance fields
.field final args:[Ljava/lang/Object;

.field final id:I

.field trace:Ljava/lang/String;


# direct methods
.method varargs constructor <init>(I[Ljava/lang/Object;)V
    .locals 0

    .line 392
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 393
    iput p1, p0, Ldev/oos/nativepanels/PanelRuntime$Event;->id:I

    .line 394
    iput-object p2, p0, Ldev/oos/nativepanels/PanelRuntime$Event;->args:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method format(Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 4

    .line 398
    iget-object v0, p0, Ldev/oos/nativepanels/PanelRuntime$Event;->args:[Ljava/lang/Object;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    .line 399
    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_3

    .line 400
    aget-object v2, v0, v1

    instance-of v3, v2, Ljava/lang/Boolean;

    if-eqz v3, :cond_1

    check-cast v2, Ljava/lang/Boolean;

    .line 401
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    sget v2, Ldev/oos/nativepanels/R$string;->enabled_label:I

    goto :goto_1

    :cond_0
    sget v2, Ldev/oos/nativepanels/R$string;->disabled_label:I

    :goto_1
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    goto :goto_2

    .line 402
    :cond_1
    instance-of v3, v2, Ldev/oos/nativepanels/PanelRuntime$Event;

    if-eqz v3, :cond_2

    check-cast v2, Ldev/oos/nativepanels/PanelRuntime$Event;

    .line 403
    invoke-virtual {v2, p1}, Ldev/oos/nativepanels/PanelRuntime$Event;->format(Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    :cond_2
    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 406
    :cond_3
    iget p0, p0, Ldev/oos/nativepanels/PanelRuntime$Event;->id:I

    invoke-virtual {p1, p0, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
