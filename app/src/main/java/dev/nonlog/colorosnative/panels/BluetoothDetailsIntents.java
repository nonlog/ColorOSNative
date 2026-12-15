package dev.nonlog.colorosnative.panels;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;

final class BluetoothDetailsIntents {
    static final String ACTION = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    static final String ACTIVITY = "com.android.settings.Settings$BluetoothDeviceDetailActivity";
    static final String ADDRESS = "device_address";
    static final String ARGUMENTS = ":settings:show_fragment_args";
    static final String FRAGMENT = ":settings:show_fragment";
    static final String PROFILE_FRAGMENT = "com.oplus.wirelesssettings.bluetooth.B";
    static final String SETTINGS = "com.android.settings";
    static final String SUB_SETTINGS = "com.oplus.wirelesssettings.SubSettingsExt";
    static final String WIRELESS = "com.oplus.wirelesssettings";

    static boolean isNativeDetails(Intent intent) {
        if (intent == null || !ACTION.equals(intent.getAction())) {
            return false;
        }
        ComponentName component = intent.getComponent();
        return (intent.getPackage() == null || SETTINGS.equals(intent.getPackage())) && (component == null || new ComponentName(SETTINGS, ACTIVITY).equals(component));
    }

    static String selectedNativeAddress(Intent intent) {
        if (!isNativeDetails(intent)) {
            return null;
        }
        try {
            Bundle bundleExtra = intent.getBundleExtra(ARGUMENTS);
            String string = bundleExtra == null ? null : bundleExtra.getString(ADDRESS);
            if (BluetoothAdapter.checkBluetoothAddress(string)) {
                return string;
            }
            return null;
        } catch (RuntimeException unused) {
        }
        return null;
    }

    static boolean isWirelessDetails(Intent intent) {
        if (intent == null) {
            return false;
        }
        if (!new ComponentName(WIRELESS, SUB_SETTINGS).equals(intent.getComponent())) {
            return false;
        }
        if (intent.getPackage() != null && !WIRELESS.equals(intent.getPackage())) {
            return false;
        }
        try {
            return (!PROFILE_FRAGMENT.equals(intent.getStringExtra(FRAGMENT)) || intent.hasExtra(":settings:fragment_args_key") || intent.hasExtra("highlight_args_key")) ? false : true;
        } catch (RuntimeException unused) {
        }
        return false;
    }

    static Intent fromNative(Context context, Intent intent, boolean z) {
        return z ? target(context, intent, selectedNativeAddress(intent)) : intent;
    }

    static Intent fromWireless(Context context, Intent intent, boolean z) {
        if (z && isWirelessDetails(intent)) {
            try {
                Bundle bundleExtra = intent.getBundleExtra(ARGUMENTS);
                Object obj = bundleExtra == null ? null : bundleExtra.get("device");
                if (obj instanceof BluetoothDevice) {
                    return target(context, intent, ((BluetoothDevice) obj).getAddress());
                }
            } catch (RuntimeException unused) {
            }
        }
        return intent;
    }

    private static Intent target(Context context, Intent intent, String str) {
        Intent intentPutExtra;
        if (context != null && BluetoothAdapter.checkBluetoothAddress(str)) {
            Bundle bundle = new Bundle();
            bundle.putString(ADDRESS, str);
            if (isNativeDetails(intent)) {
                intentPutExtra = new Intent(intent).setClassName(SETTINGS, ACTIVITY);
            } else {
                intentPutExtra = new Intent(ACTION).setClassName(SETTINGS, ACTIVITY).setFlags(intent.getFlags()).putExtra(ARGUMENTS, bundle);
                intentPutExtra.setSourceBounds(intent.getSourceBounds());
            }
            try {
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intentPutExtra, 65536);
                ActivityInfo activityInfo = resolveInfoResolveActivity == null ? null : resolveInfoResolveActivity.activityInfo;
                if (activityInfo != null && activityInfo.enabled && activityInfo.exported && activityInfo.applicationInfo != null && activityInfo.applicationInfo.enabled && SETTINGS.equals(activityInfo.packageName) && ACTIVITY.equals(activityInfo.name)) {
                    return intentPutExtra;
                }
            } catch (RuntimeException unused) {
            }
        }
        return intent;
    }

    private BluetoothDetailsIntents() {
    }
}
