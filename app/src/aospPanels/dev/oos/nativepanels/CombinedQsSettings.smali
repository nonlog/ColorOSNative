.class final Ldev/oos/nativepanels/CombinedQsSettings;
.super Ljava/lang/Object;
.source "CombinedQsSettings.java"


# static fields
.field static final ABOUT_PHONE:Ljava/lang/String; = "about_phone_m3e"

.field static final AUTHORITY:Ljava/lang/String; = "dev.oos.nativepanels.combinedqs"

.field static final BLUETOOTH_DETAILS:Ljava/lang/String; = "native_bluetooth_details"

.field static final HOME_BATTERY:Ljava/lang/String; = "native_status_icons"

.field static final LAUNCHER_ICONS:Ljava/lang/String; = "launcher_monet_icons"

.field static final LAUNCHER_URI:Landroid/net/Uri;

.field static final PERMISSION_DIALOG:Ljava/lang/String; = "native_permission_dialog"

.field static final QUERY:Ljava/lang/String; = "combined_qs_enabled"

.field static final URI:Landroid/net/Uri;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 21
    const-string v0, "content://dev.oos.nativepanels.combinedqs"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    sput-object v0, Ldev/oos/nativepanels/CombinedQsSettings;->URI:Landroid/net/Uri;

    .line 22
    const-string v0, "content://dev.oos.nativepanels.launchericons"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    sput-object v0, Ldev/oos/nativepanels/CombinedQsSettings;->LAUNCHER_URI:Landroid/net/Uri;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static enabled(Landroid/content/Context;)Z
    .locals 1

    .line 30
    const-string v0, "combined_qs_enabled"

    invoke-static {p0, v0}, Ldev/oos/nativepanels/CombinedQsSettings;->enabled(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method static enabled(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 1

    .line 34
    invoke-static {p0}, Ldev/oos/nativepanels/CombinedQsSettings;->settings(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const/4 v0, 0x0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method static setEnabled(Landroid/content/Context;Ljava/lang/String;Z)Z
    .locals 1

    .line 39
    invoke-static {p0}, Ldev/oos/nativepanels/CombinedQsSettings;->settings(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 40
    const-string v0, "launcher_monet_icons"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 41
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    sget-object p1, Ldev/oos/nativepanels/CombinedQsSettings;->LAUNCHER_URI:Landroid/net/Uri;

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Landroid/content/ContentResolver;->notifyChange(Landroid/net/Uri;Landroid/database/ContentObserver;)V

    :cond_0
    return p2
.end method

.method private static settings(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 2

    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->createDeviceProtectedStorageContext()Landroid/content/Context;

    move-result-object p0

    const-string v0, "shade"

    const/4 v1, 0x0

    .line 26
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method static standalone(Ljava/lang/String;)Z
    .locals 1

    .line 17
    const-string v0, "native_status_icons"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "native_permission_dialog"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "native_bluetooth_details"

    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "about_phone_m3e"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "launcher_monet_icons"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method
