.class Ldev/oos/nativepanels/ShadeDecor$4;
.super Landroid/view/View$AccessibilityDelegate;
.source "ShadeDecor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/oos/nativepanels/ShadeDecor;->createBrightnessButton(Landroid/content/Context;)Landroid/widget/ImageButton;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/ShadeDecor;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/ShadeDecor;)V
    .locals 0

    .line 195
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$4;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-direct {p0}, Landroid/view/View$AccessibilityDelegate;-><init>()V

    return-void
.end method


# virtual methods
.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 0

    .line 197
    invoke-super {p0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 198
    const-string p1, "android.widget.Switch"

    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    const/4 p1, 0x1

    .line 199
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 200
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor$4;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p0}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$fgetautomatic(Ldev/oos/nativepanels/ShadeDecor;)Z

    move-result p0

    invoke-virtual {p2, p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    return-void
.end method
