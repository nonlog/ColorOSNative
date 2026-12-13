.class final Ldev/oos/nativepanels/OosSettingsIntents;
.super Ljava/lang/Object;
.source "OosSettingsIntents.java"


# static fields
.field static final DETAILS_ACTION:Ljava/lang/String; = "android.settings.WIFI_DETAILS_SETTINGS"

.field static final ENTRY_KEY:Ljava/lang/String; = "key_chosen_wifientry_key"

.field static final FRAGMENT_ARGS:Ljava/lang/String; = ":settings:show_fragment_args"

.field static final NETWORK_ACTION:Ljava/lang/String; = "android.settings.NETWORK_PROVIDER_SETTINGS"

.field static final PACKAGE:Ljava/lang/String; = "com.oplus.wirelesssettings"

.field static final SHOW_DETAILS:Ljava/lang/String; = "wifi.details.extra.config"

.field static final WIFI_EDITOR:Ljava/lang/String; = "com.oplus.wirelesssettings.wifi.detail.WifiEditor"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static redirect(Landroid/content/Intent;)Landroid/content/Intent;
    .locals 5

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    .line 21
    :cond_0
    const-string v1, "android.settings.NETWORK_PROVIDER_SETTINGS"

    invoke-virtual {p0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Landroid/content/Intent;->getFlags()I

    move-result p0

    invoke-static {p0}, Ldev/oos/nativepanels/OosSettingsIntents;->wifiList(I)Landroid/content/Intent;

    move-result-object p0

    return-object p0

    .line 22
    :cond_1
    const-string v1, "android.settings.WIFI_DETAILS_SETTINGS"

    invoke-virtual {p0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return-object p0

    .line 24
    :cond_2
    const-string v1, ":settings:show_fragment_args"

    invoke-virtual {p0, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v1

    .line 25
    const-string v2, "key_chosen_wifientry_key"

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_5

    .line 27
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    .line 32
    :cond_4
    new-instance v1, Landroid/content/Intent;

    const-string v3, "wireless.settings.WIFI_EDITOR"

    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "com.oplus.wirelesssettings"

    const-string v4, "com.oplus.wirelesssettings.wifi.detail.WifiEditor"

    .line 33
    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    .line 34
    invoke-virtual {p0}, Landroid/content/Intent;->getFlags()I

    move-result p0

    const/high16 v3, 0x10000000

    or-int/2addr p0, v3

    invoke-virtual {v1, p0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object p0

    .line 35
    invoke-virtual {p0, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    const-string v0, "wifi.details.extra.config"

    const/4 v1, 0x1

    .line 36
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object p0

    return-object p0

    .line 27
    :cond_5
    :goto_1
    invoke-virtual {p0}, Landroid/content/Intent;->getFlags()I

    move-result p0

    invoke-static {p0}, Ldev/oos/nativepanels/OosSettingsIntents;->wifiList(I)Landroid/content/Intent;

    move-result-object p0

    return-object p0
.end method

.method private static wifiList(I)Landroid/content/Intent;
    .locals 2

    .line 42
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.WIFI_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "com.oplus.wirelesssettings"

    .line 43
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const/high16 v1, 0x10000000

    or-int/2addr p0, v1

    .line 44
    invoke-virtual {v0, p0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object p0

    return-object p0
.end method
