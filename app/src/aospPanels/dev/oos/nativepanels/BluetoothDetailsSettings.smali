.class final Ldev/oos/nativepanels/BluetoothDetailsSettings;
.super Ljava/lang/Object;
.source "BluetoothDetailsSettings.java"


# static fields
.field static final AUTHORITY:Ljava/lang/String; = "dev.oos.nativepanels.bluetoothsettings"

.field static final QUERY:Ljava/lang/String; = "native_bluetooth_details"

.field static final SETTINGS_PACKAGE:Ljava/lang/String; = "com.android.settings"

.field static final URI:Landroid/net/Uri;

.field static final WIRELESS_PACKAGE:Ljava/lang/String; = "com.oplus.wirelesssettings"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 12
    const-string v0, "content://dev.oos.nativepanels.bluetoothsettings"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    sput-object v0, Ldev/oos/nativepanels/BluetoothDetailsSettings;->URI:Landroid/net/Uri;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static readEnabled(Landroid/content/Context;)Z
    .locals 4

    .line 17
    const-string v0, "native_bluetooth_details"

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    sget-object v2, Ldev/oos/nativepanels/BluetoothDetailsSettings;->URI:Landroid/net/Uri;

    const/4 v3, 0x0

    invoke-virtual {p0, v2, v0, v3, v3}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 18
    invoke-virtual {p0, v0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :catch_0
    :cond_0
    return v1
.end method
