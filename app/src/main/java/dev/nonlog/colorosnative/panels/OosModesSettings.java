package dev.nonlog.colorosnative.panels;

import android.content.ComponentName;
import android.content.Intent;

final class OosModesSettings {
    static final String ACTION = "android.settings.ZEN_MODE_SETTINGS";
    static final String PACKAGE = "com.oplus.notificationmanager";
    static final String RULE_ACTION = "android.settings.AUTOMATIC_ZEN_RULE_SETTINGS";

    OosModesSettings() {
    }

    static boolean handles(Intent intent) {
        if (intent != null) {
            return ACTION.equals(intent.getAction()) || RULE_ACTION.equals(intent.getAction());
        }
        return false;
    }

    static Intent main() {
        return new Intent(ACTION).setPackage(PACKAGE);
    }

    static Intent explicitMain() {
        return new Intent("android.intent.action.MAIN").setComponent(new ComponentName(PACKAGE, "com.oplus.zenmode.zenmodesettings.ZenModeSettingsActivity")).addFlags(67108864);
    }
}
