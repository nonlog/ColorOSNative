package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;

final class CombinedQsSettings {
    static final String ABOUT_PHONE = "about_phone_m3e";
    static final String AUTHORITY = "dev.nonlog.colorosnative.combinedqs";
    static final String BLUETOOTH_DETAILS = "native_bluetooth_details";
    static final String HOME_BATTERY = "native_status_icons";
    static final String LAUNCHER_ICONS = "launcher_monet_icons";
    static final String PERMISSION_DIALOG = "native_permission_dialog";
    static final String QUERY = "combined_qs_enabled";
    static final Uri URI = Uri.parse("content://dev.nonlog.colorosnative.panels.combinedqs");
    static final Uri LAUNCHER_URI = Uri.parse("content://dev.nonlog.colorosnative.panels.launchericons");

    static boolean standalone(String str) {
        return HOME_BATTERY.equals(str) || PERMISSION_DIALOG.equals(str) || BLUETOOTH_DETAILS.equals(str) || ABOUT_PHONE.equals(str) || LAUNCHER_ICONS.equals(str);
    }

    private static SharedPreferences settings(Context context) {
        return context.createDeviceProtectedStorageContext().getSharedPreferences("shade", 0);
    }

    static boolean enabled(Context context) {
        return enabled(context, QUERY);
    }

    static boolean enabled(Context context, String str) {
        return settings(context).getBoolean(str, false);
    }

    static boolean setEnabled(Context context, String str, boolean z) {
        boolean zCommit = settings(context).edit().putBoolean(str, z).commit();
        if (zCommit && LAUNCHER_ICONS.equals(str)) {
            context.getContentResolver().notifyChange(LAUNCHER_URI, null);
        }
        return zCommit;
    }

    private CombinedQsSettings() {
    }
}
