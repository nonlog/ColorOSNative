.class Ldev/oos/nativepanels/ShadeDecor$1;
.super Landroid/database/ContentObserver;
.source "ShadeDecor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/ShadeDecor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/ShadeDecor;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/ShadeDecor;Landroid/os/Handler;)V
    .locals 0

    .line 106
    iput-object p1, p0, Ldev/oos/nativepanels/ShadeDecor$1;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public onChange(Z)V
    .locals 0

    .line 107
    iget-object p0, p0, Ldev/oos/nativepanels/ShadeDecor$1;->this$0:Ldev/oos/nativepanels/ShadeDecor;

    invoke-static {p0}, Ldev/oos/nativepanels/ShadeDecor;->-$$Nest$mreadMode(Ldev/oos/nativepanels/ShadeDecor;)V

    return-void
.end method
