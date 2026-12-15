package dev.nonlog.colorosnative.panels;

import android.os.Bundle;

final class Protocol {
    static final String ACTION = "dev.nonlog.colorosnative.COMMAND.9f858ebf3066fe363b8904e8b7749056dcb75862d2f878aeabc7469844735259";
    static final String AVAILABLE = "availableFeatures";
    static final String[] KEYS = {"internet", "modes", "bluetooth", "media", "channels", "flashlight", "ime", "privacy", "users", "notification_cards"};
    static final String PERMISSION = "dev.nonlog.colorosnative.permission.CONTROL";
    static final String REVISION = "systemUiRevision";
    static final String TARGET = "com.android.systemui";
    static final int UNAVAILABLE = -2;

    Protocol() {
    }

    static boolean hasLiveState(Bundle bundle) {
        Bundle bundle2;
        if (bundle == null || !PanelBuildInfo.SYSTEM_UI_REVISION.equals(bundle.getString(REVISION)) || !bundle.containsKey("ready") || (bundle2 = bundle.getBundle(AVAILABLE)) == null) {
            return false;
        }
        for (String str : KEYS) {
            if (!bundle.containsKey(str) || !bundle2.containsKey(str)) {
                return false;
            }
        }
        return true;
    }

    static boolean oosPanel(String str) {
        str.hashCode();
        switch (str) {
            case "flashlight":
            case "privacy":
            case "media":
            case "modes":
            case "users":
            case "internet":
            case "bluetooth":
                return true;
            default:
                return false;
        }
    }

    static boolean isFeature(String str) {
        for (String str2 : KEYS) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
