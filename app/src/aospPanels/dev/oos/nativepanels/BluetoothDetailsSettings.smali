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
    .locals 0

    invoke-static {}, Ldev/nonlog/colorosnative/nativeui/AospPanelsBridge;->isNativeSettingsThemeEnabled()Z

    move-result p0

    return p0
.end method
