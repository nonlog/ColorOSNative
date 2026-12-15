package dev.nonlog.colorosnative.panels;

import android.content.Intent;
import android.os.Bundle;

final class OosSettingsIntents {
    static final String DETAILS_ACTION = "android.settings.WIFI_DETAILS_SETTINGS";
    static final String ENTRY_KEY = "key_chosen_wifientry_key";
    static final String FRAGMENT_ARGS = ":settings:show_fragment_args";
    static final String NETWORK_ACTION = "android.settings.NETWORK_PROVIDER_SETTINGS";
    static final String PACKAGE = "com.oplus.wirelesssettings";
    static final String SHOW_DETAILS = "wifi.details.extra.config";
    static final String WIFI_EDITOR = "com.oplus.wirelesssettings.wifi.detail.WifiEditor";

    private OosSettingsIntents() {
    }

    static Intent redirect(Intent intent) {
        if (intent == null) {
            return null;
        }
        if (NETWORK_ACTION.equals(intent.getAction())) {
            return wifiList(intent.getFlags());
        }
        if (!DETAILS_ACTION.equals(intent.getAction())) {
            return intent;
        }
        Bundle bundleExtra = intent.getBundleExtra(FRAGMENT_ARGS);
        String string = bundleExtra != null ? bundleExtra.getString(ENTRY_KEY) : null;
        if (string == null || string.isEmpty()) {
            return wifiList(intent.getFlags());
        }
        return new Intent("wireless.settings.WIFI_EDITOR").setClassName(PACKAGE, WIFI_EDITOR).addFlags(intent.getFlags() | 268435456).putExtra(ENTRY_KEY, string).putExtra(SHOW_DETAILS, true);
    }

    private static Intent wifiList(int i) {
        return new Intent("android.settings.WIFI_SETTINGS").setPackage(PACKAGE).addFlags(i | 268435456);
    }
}
