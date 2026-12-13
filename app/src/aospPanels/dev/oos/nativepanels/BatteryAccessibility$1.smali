.class Ldev/oos/nativepanels/BatteryAccessibility$1;
.super Landroid/view/View$AccessibilityDelegate;
.source "BatteryAccessibility.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/BatteryAccessibility;->attach()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/BatteryAccessibility;

.field final synthetic val$delegate:Landroid/view/View$AccessibilityDelegate;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/BatteryAccessibility;Landroid/view/View$AccessibilityDelegate;)V
    .locals 0

    .line 27
    iput-object p1, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->this$0:Ldev/oos/nativepanels/BatteryAccessibility;

    iput-object p2, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-direct {p0}, Landroid/view/View$AccessibilityDelegate;-><init>()V

    return-void
.end method

.method private describe(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 1

    .line 49
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->this$0:Ldev/oos/nativepanels/BatteryAccessibility;

    invoke-static {v0}, Ldev/oos/nativepanels/BatteryAccessibility;->-$$Nest$fgetinstalled(Ldev/oos/nativepanels/BatteryAccessibility;)Landroid/view/View$AccessibilityDelegate;

    move-result-object v0

    if-ne v0, p0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->this$0:Ldev/oos/nativepanels/BatteryAccessibility;

    invoke-static {v0}, Ldev/oos/nativepanels/BatteryAccessibility;->-$$Nest$fgethost(Ldev/oos/nativepanels/BatteryAccessibility;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getAccessibilityDelegate()Landroid/view/View$AccessibilityDelegate;

    move-result-object v0

    if-ne v0, p0, :cond_0

    .line 50
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->this$0:Ldev/oos/nativepanels/BatteryAccessibility;

    invoke-static {p0}, Ldev/oos/nativepanels/BatteryAccessibility;->-$$Nest$fgetdescription(Ldev/oos/nativepanels/BatteryAccessibility;)Ljava/util/function/UnaryOperator;

    move-result-object p0

    invoke-interface {p0, p1}, Ljava/util/function/UnaryOperator;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/CharSequence;

    return-object p0

    :cond_0
    return-object p1
.end method

.method private describe(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 46
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-direct {p0, v0}, Ldev/oos/nativepanels/BatteryAccessibility$1;->describe(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityEvent;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method


# virtual methods
.method public addExtraDataToAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 57
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/view/View$AccessibilityDelegate;->addExtraDataToAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

.method public dispatchPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    .line 41
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {v0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->dispatchPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    move-result p1

    .line 42
    invoke-direct {p0, p2}, Ldev/oos/nativepanels/BatteryAccessibility$1;->describe(Landroid/view/accessibility/AccessibilityEvent;)V

    return p1
.end method

.method public getAccessibilityNodeProvider(Landroid/view/View;)Landroid/view/accessibility/AccessibilityNodeProvider;
    .locals 0

    .line 53
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {p0, p1}, Landroid/view/View$AccessibilityDelegate;->getAccessibilityNodeProvider(Landroid/view/View;)Landroid/view/accessibility/AccessibilityNodeProvider;

    move-result-object p0

    return-object p0
.end method

.method public onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 33
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {v0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 34
    invoke-direct {p0, p2}, Ldev/oos/nativepanels/BatteryAccessibility$1;->describe(Landroid/view/accessibility/AccessibilityEvent;)V

    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    .line 29
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {v0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 30
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/BatteryAccessibility$1;->describe(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p2, p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 37
    iget-object v0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {v0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 38
    invoke-direct {p0, p2}, Ldev/oos/nativepanels/BatteryAccessibility$1;->describe(Landroid/view/accessibility/AccessibilityEvent;)V

    return-void
.end method

.method public onRequestSendAccessibilityEvent(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 0

    .line 60
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {p0, p1, p2, p3}, Landroid/view/View$AccessibilityDelegate;->onRequestSendAccessibilityEvent(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    move-result p0

    return p0
.end method

.method public performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 0

    .line 63
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {p0, p1, p2, p3}, Landroid/view/View$AccessibilityDelegate;->performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p0

    return p0
.end method

.method public sendAccessibilityEvent(Landroid/view/View;I)V
    .locals 0

    .line 66
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {p0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->sendAccessibilityEvent(Landroid/view/View;I)V

    return-void
.end method

.method public sendAccessibilityEventUnchecked(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 0

    .line 69
    iget-object p0, p0, Ldev/oos/nativepanels/BatteryAccessibility$1;->val$delegate:Landroid/view/View$AccessibilityDelegate;

    invoke-virtual {p0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->sendAccessibilityEventUnchecked(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    return-void
.end method
