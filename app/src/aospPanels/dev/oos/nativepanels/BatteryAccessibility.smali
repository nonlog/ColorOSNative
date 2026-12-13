.class final Ldev/oos/nativepanels/BatteryAccessibility;
.super Ljava/lang/Object;
.source "BatteryAccessibility.java"


# instance fields
.field private final description:Ljava/util/function/UnaryOperator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/UnaryOperator<",
            "Ljava/lang/CharSequence;",
            ">;"
        }
    .end annotation
.end field

.field private final host:Landroid/view/View;

.field private installed:Landroid/view/View$AccessibilityDelegate;

.field private original:Landroid/view/View$AccessibilityDelegate;


# direct methods
.method static bridge synthetic -$$Nest$fgetdescription(Ldev/oos/nativepanels/BatteryAccessibility;)Ljava/util/function/UnaryOperator;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->description:Ljava/util/function/UnaryOperator;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgethost(Ldev/oos/nativepanels/BatteryAccessibility;)Landroid/view/View;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->host:Landroid/view/View;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetinstalled(Ldev/oos/nativepanels/BatteryAccessibility;)Landroid/view/View$AccessibilityDelegate;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->installed:Landroid/view/View$AccessibilityDelegate;

    return-object p0
.end method

.method constructor <init>(Landroid/view/View;Ljava/util/function/UnaryOperator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/function/UnaryOperator<",
            "Ljava/lang/CharSequence;",
            ">;)V"
        }
    .end annotation

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p1, p0, Ldev/oos/nativepanels/BatteryAccessibility;->host:Landroid/view/View;

    .line 20
    iput-object p2, p0, Ldev/oos/nativepanels/BatteryAccessibility;->description:Ljava/util/function/UnaryOperator;

    return-void
.end method


# virtual methods
.method attach()V
    .locals 2

    .line 24
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->installed:Landroid/view/View$AccessibilityDelegate;

    if-eqz v0, :cond_0

    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->host:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getAccessibilityDelegate()Landroid/view/View$AccessibilityDelegate;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->original:Landroid/view/View$AccessibilityDelegate;

    if-nez v0, :cond_1

    .line 26
    new-instance v0, Landroid/view/View$AccessibilityDelegate;

    invoke-direct {v0}, Landroid/view/View$AccessibilityDelegate;-><init>()V

    .line 27
    :cond_1
    new-instance v1, Ldev/oos/nativepanels/BatteryAccessibility$1;

    invoke-direct {v1, p0, v0}, Ldev/oos/nativepanels/BatteryAccessibility$1;-><init>(Ldev/oos/nativepanels/BatteryAccessibility;Landroid/view/View$AccessibilityDelegate;)V

    iput-object v1, p0, Ldev/oos/nativepanels/BatteryAccessibility;->installed:Landroid/view/View$AccessibilityDelegate;

    .line 72
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->host:Landroid/view/View;

    invoke-virtual {p0, v1}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    return-void
.end method

.method detach()V
    .locals 2

    .line 77
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->installed:Landroid/view/View$AccessibilityDelegate;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->host:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getAccessibilityDelegate()Landroid/view/View$AccessibilityDelegate;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/BatteryAccessibility;->installed:Landroid/view/View$AccessibilityDelegate;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->host:Landroid/view/View;

    iget-object v1, p0, Ldev/oos/nativepanels/BatteryAccessibility;->original:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {v0, v1}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    :cond_0
    const/4 v0, 0x0

    .line 78
    iput-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->original:Landroid/view/View$AccessibilityDelegate;

    .line 79
    iput-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility;->installed:Landroid/view/View$AccessibilityDelegate;

    return-void
.end method
