.class public final synthetic Ldev/oos/nativepanels/BluetoothDialogIcons$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ljava/lang/ThreadLocal;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/ThreadLocal;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/BluetoothDialogIcons$$ExternalSyntheticLambda0;->f$0:Ljava/lang/ThreadLocal;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/BluetoothDialogIcons$$ExternalSyntheticLambda0;->f$0:Ljava/lang/ThreadLocal;

    invoke-static {p0, p1}, Ldev/oos/nativepanels/BluetoothDialogIcons;->lambda$install$0(Ljava/lang/ThreadLocal;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
