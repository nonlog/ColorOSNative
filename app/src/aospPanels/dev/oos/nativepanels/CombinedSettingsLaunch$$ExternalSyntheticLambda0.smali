.class public final synthetic Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/CombinedSettingsLaunch;

.field public final synthetic f$1:Ljava/lang/reflect/Field;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Field;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedSettingsLaunch$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Field;

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->$r8$lambda$26LB3TwVY9CFFU-Wuai820CeTDY(Ldev/oos/nativepanels/CombinedSettingsLaunch;Ljava/lang/reflect/Field;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
