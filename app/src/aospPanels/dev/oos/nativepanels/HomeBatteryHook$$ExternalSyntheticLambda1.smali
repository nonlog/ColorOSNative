.class public final synthetic Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/HomeBatteryHook;

.field public final synthetic f$1:Z


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/HomeBatteryHook;Z)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda1;->f$0:Ldev/oos/nativepanels/HomeBatteryHook;

    iput-boolean p2, p0, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda1;->f$1:Z

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda1;->f$0:Ldev/oos/nativepanels/HomeBatteryHook;

    iget-boolean p0, p0, Ldev/oos/nativepanels/HomeBatteryHook$$ExternalSyntheticLambda1;->f$1:Z

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/HomeBatteryHook;->$r8$lambda$_n_PgljCUbzeCvPG2mct4Tdoqf0(Ldev/oos/nativepanels/HomeBatteryHook;ZLio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
