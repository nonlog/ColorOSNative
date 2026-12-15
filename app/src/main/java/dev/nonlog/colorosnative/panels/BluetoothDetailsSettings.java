package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.net.Uri;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;

final class BluetoothDetailsSettings {
    static final String AUTHORITY = "dev.nonlog.colorosnative.bluetoothsettings";
    static final String QUERY = "native_bluetooth_details";
    static final String SETTINGS_PACKAGE = "com.android.settings";
    static final Uri URI = Uri.parse("content://dev.nonlog.colorosnative.panels.bluetoothsettings");
    static final String WIRELESS_PACKAGE = "com.oplus.wirelesssettings";

    static boolean readEnabled(Context context) {
        return AospPanelsBridge.isNativeSettingsThemeEnabled();
    }

    private BluetoothDetailsSettings() {
    }
}
