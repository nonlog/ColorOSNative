package dev.nonlog.colorosnative.panels;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class BluetoothSettingsNavigation {
    static final String DEVICE = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    static final String LIST = "com.android.settings.PREVIOUSLY_CONNECTED_DEVICE";
    static final String PROFILES = "wireless.settings.DEVICE_PROFILES_SETTINGS";
    private final PanelRuntime runtime;

    BluetoothSettingsNavigation(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
    }

    void install() throws Exception {
        Class<?> clsType = this.runtime.type("com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager");
        Class<?> clsType2 = this.runtime.type("com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel");
        final Field field = Reflect.field(clsType2, "contentManager");
        this.runtime.module.hook(clsType.getDeclaredMethod("startSettingsActivity", Intent.class, View.class)).setId("native-panels:bluetooth-settings").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(field, chain);
            }
        });
        this.runtime.module.deoptimize(clsType.getDeclaredMethod("onSeeAllClicked", View.class));
        this.runtime.module.deoptimize(this.runtime.type(clsType.getName() + "$bind$1").getDeclaredMethod("onClick", View.class));
        for (Method method : this.runtime.type(clsType2.getName() + "$updateDetailsUIState$2$8$$ExternalSyntheticLambda0").getDeclaredMethods()) {
            if (method.getName().equals("invoke")) {
                this.runtime.module.deoptimize(method);
            }
        }
    }

    public /* synthetic */ Object lambda$install$0(Field field, XposedInterface.Chain chain) throws Throwable {
        if ((this.runtime.bluetoothModel == null || field.get(this.runtime.bluetoothModel) != chain.getThisObject()) && !this.runtime.combinedQs.layout.gridVisible()) {
            return chain.proceed();
        }
        Intent intent = (Intent) chain.getArg(0);
        View view = (View) chain.getArg(1);
        if (view == null) {
            return chain.proceed();
        }
        Intent intentRedirect = redirect(view.getContext(), intent);
        if (intentRedirect == intent) {
            return chain.proceed();
        }
        return chain.proceed(new Object[]{intentRedirect, view});
    }

    void installTile() throws Exception {
        final Class<?> clsType = this.runtime.type("com.android.systemui.qs.tiles.BluetoothTile");
        final Field field = clsType.getField("mContext");
        this.runtime.module.hook(clsType.getMethod("getLongClickIntent", new Class[0])).setId("native-panels:bluetooth-tile-settings").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installTile$1(clsType, field, chain);
            }
        });
        this.runtime.module.deoptimize(this.runtime.type("com.android.systemui.qs.tileimpl.QSTileImpl").getDeclaredMethod("handleLongClick", this.runtime.type("com.android.systemui.animation.Expandable")));
    }

    public /* synthetic */ Object lambda$installTile$1(Class cls, Field field, XposedInterface.Chain chain) throws Throwable {
        Intent intent = (Intent) chain.proceed();
        Object thisObject = chain.getThisObject();
        return (cls.isInstance(thisObject) && this.runtime.combinedQs.layout.gridVisible() && intent != null && "android.settings.BLUETOOTH_SETTINGS".equals(intent.getAction())) ? redirect((Context) field.get(thisObject), intent) : intent;
    }

    static Intent redirect(Context context, Intent intent) {
        if (intent == null) {
            return null;
        }
        return redirect(context, intent, BluetoothDetailsIntents.isNativeDetails(intent) && BluetoothDetailsSettings.readEnabled(context));
    }

    static Intent redirect(Context context, Intent intent, boolean z) {
        Bundle bundleExtra;
        String string;
        BluetoothAdapter adapter = null;
        Intent intentPutExtra;
        if (intent == null) {
            return null;
        }
        String action = intent.getAction();
        if ((LIST.equals(action) || DEVICE.equals(action) || "android.settings.BLUETOOTH_SETTINGS".equals(action)) && (!DEVICE.equals(action) || BluetoothDetailsIntents.isNativeDetails(intent))) {
            Intent flags = new Intent("android.settings.BLUETOOTH_SETTINGS").setPackage("com.oplus.wirelesssettings").setFlags(intent.getFlags());
            if (DEVICE.equals(action)) {
                if (z) {
                    Intent intentFromNative = BluetoothDetailsIntents.fromNative(context, intent, true);
                    if (intentFromNative != intent) {
                        return intentFromNative;
                    }
                    if (BluetoothDetailsIntents.selectedNativeAddress(intent) != null) {
                        bundleExtra = intent.getBundleExtra(":settings:show_fragment_args");
                        if (bundleExtra == null) {
                            string = null;
                        } else {
                            string = bundleExtra.getString("device_address");
                        }
                        if (BluetoothAdapter.checkBluetoothAddress(string)) {
                            BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(BluetoothManager.class);
                            if (bluetoothManager != null) {
                            }
                            if (adapter != null) {
                                Bundle bundle = new Bundle();
                                bundle.putParcelable("device", adapter.getRemoteDevice(string));
                                intentPutExtra = new Intent(PROFILES).setPackage("com.oplus.wirelesssettings").setFlags(intent.getFlags()).putExtra(":settings:show_fragment_args", bundle);
                                if (intentPutExtra.resolveActivity(context.getPackageManager()) != null) {
                                    return intentPutExtra;
                                }
                            }
                        }
                        if (!z) {
                            if (flags.resolveActivity(context.getPackageManager()) != null) {
                                return flags;
                            }
                        }
                    }
                } else {
                    bundleExtra = intent.getBundleExtra(":settings:show_fragment_args");
                    if (bundleExtra == null) {
                        string = null;
                    } else {
                        string = bundleExtra.getString("device_address");
                    }
                    if (BluetoothAdapter.checkBluetoothAddress(string)) {
                        BluetoothManager bluetoothManager2 = (BluetoothManager) context.getSystemService(BluetoothManager.class);
                        adapter = bluetoothManager2 != null ? bluetoothManager2.getAdapter() : null;
                        if (adapter != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putParcelable("device", adapter.getRemoteDevice(string));
                            intentPutExtra = new Intent(PROFILES).setPackage("com.oplus.wirelesssettings").setFlags(intent.getFlags()).putExtra(":settings:show_fragment_args", bundle2);
                            if (intentPutExtra.resolveActivity(context.getPackageManager()) != null) {
                                return intentPutExtra;
                            }
                        }
                    }
                    if (!z) {
                        if (flags.resolveActivity(context.getPackageManager()) != null) {
                            return flags;
                        }
                    }
                }
            } else if (flags.resolveActivity(context.getPackageManager()) != null) {
                return flags;
            }
        }
        return intent;
    }
}
