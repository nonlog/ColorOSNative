.class public final synthetic Ldev/oos/nativepanels/ModuleEntry$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ldev/oos/nativepanels/ModuleEntry$Install;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/CombinedSettingsLaunch;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/CombinedSettingsLaunch;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ModuleEntry$$ExternalSyntheticLambda3;->f$0:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/ModuleEntry$$ExternalSyntheticLambda3;->f$0:Ldev/oos/nativepanels/CombinedSettingsLaunch;

    invoke-virtual {p0}, Ldev/oos/nativepanels/CombinedSettingsLaunch;->installMediaDismiss()V

    return-void
.end method
