package dev.nonlog.colorosnative.panels;

import android.app.Application;
import android.app.Instrumentation;
import android.media.session.MediaSession;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import io.github.libxposed.api.XposedInterface;
import io.github.libxposed.api.XposedModule;
import java.lang.reflect.Executable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class ModuleEntry {
    private final Set<String> installed = new HashSet();
    private PanelRuntime runtime;
    private final XposedModule xposed;

    interface Install {
        void run() throws Throwable;
    }

    public ModuleEntry(XposedModule xposedModule) {
        this.xposed = xposedModule;
    }

    public XposedInterface.HookBuilder hook(Executable executable) {
        return this.xposed.hook(executable);
    }

    public Object installSystemUi(ClassLoader classLoader) {
        install(classLoader);
        return this.runtime;
    }

    public void log(int i, String str, String str2, Throwable th) {
        this.xposed.log(i, str, str2, th);
    }

    private synchronized void install(final ClassLoader classLoader) {
        if (classLoader == null) {
            return;
        }
        String processName = Application.getProcessName();
        if (processName == null || "com.android.systemui".equals(processName)) {
            if (this.runtime == null) {
                this.runtime = new PanelRuntime(this.xposed, classLoader);
            }
            installPart("application", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$1();
                }
            });
            installPart("oplus-application", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$3();
                }
            });
            final BluetoothSettingsNavigation bluetoothSettingsNavigation = new BluetoothSettingsNavigation(this.runtime);
            Objects.requireNonNull(bluetoothSettingsNavigation);
            installPart("bluetooth-settings", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    bluetoothSettingsNavigation.install();
                }
            });
            Objects.requireNonNull(bluetoothSettingsNavigation);
            installPart("bluetooth-tile-settings", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    bluetoothSettingsNavigation.installTile();
                }
            });
            installPart("bluetooth-dialog-icons", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$4();
                }
            });
            final HomeBatteryHook homeBatteryHook = this.runtime.homeBattery;
            Objects.requireNonNull(homeBatteryHook);
            installPart("home-battery", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    homeBatteryHook.install();
                }
            });
            installPart("combined-qs", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$5();
                }
            });
            installPart("combined-tile-clicks", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$6();
                }
            });
            installPart("recorder-panel-motion", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$7();
                }
            });
            installPart("recorder-tile-dialog", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$8();
                }
            });
            installPart("calculator-vendor", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$9();
                }
            });
            installPart("calculator-service", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$10();
                }
            });
            installPart("combined-disclosure", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$11();
                }
            });
            installPart("combined-users", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$12();
                }
            });
            installPart("combined-rotation", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$13();
                }
            });
            final CombinedSettingsLaunch combinedSettingsLaunch = this.runtime.settingsLaunch;
            Objects.requireNonNull(combinedSettingsLaunch);
            installPart("combined-shade-travel", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    combinedSettingsLaunch.installTravel();
                }
            });
            final CombinedSettingsLaunch combinedSettingsLaunch2 = this.runtime.settingsLaunch;
            Objects.requireNonNull(combinedSettingsLaunch2);
            installPart("combined-shade-dismiss", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    combinedSettingsLaunch2.installDismiss();
                }
            });
            final CombinedSettingsLaunch combinedSettingsLaunch3 = this.runtime.settingsLaunch;
            Objects.requireNonNull(combinedSettingsLaunch3);
            installPart("combined-media-dismiss", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    combinedSettingsLaunch3.installMediaDismiss();
                }
            });
            final CombinedSettingsLaunch combinedSettingsLaunch4 = this.runtime.settingsLaunch;
            Objects.requireNonNull(combinedSettingsLaunch4);
            installPart("combined-settings-launch", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    combinedSettingsLaunch4.install();
                }
            });
            installPart("combined-edit", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$14();
                }
            });
            installPart("combined-haptics", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$15();
                }
            });
            installPart("combined-touch", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$16();
                }
            });
            installPart("internet-data", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$17();
                }
            });
            installPart("carrier-data", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$18();
                }
            });
            installPart("dialog-motion", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$19();
                }
            });
            installPart("oos-settings", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$20();
                }
            });
            installPart("privacy", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$21();
                }
            });
            installPart("channels", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$22();
                }
            });
            installPart("flashlight", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$23();
                }
            });
            installPart("modes", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$24();
                }
            });
            String[] strArr = {"OplusBluetoothTile", "OplusCellularTile"};
            for (int i = 0; i < 2; i++) {
                final String str = strArr[i];
                installPart("source-" + str, new Install() {
                    @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                    public final void run() throws Throwable {
                        lambda$install$26(str);
                    }
                });
            }
            installPart("wifi", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$29(classLoader);
                }
            });
            installPart("details", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$32(classLoader);
                }
            });
            installPart("media", new Install() {
                @Override // dev.nonlog.colorosnative.panels.ModuleEntry.Install
                public final void run() throws Throwable {
                    lambda$install$34();
                }
            });
        }
    }

    public /* synthetic */ void lambda$install$1() throws Throwable {
        hook(Instrumentation.class.getMethod("callApplicationOnCreate", Application.class)).setId("native-panels:application").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(chain);
            }
        });
    }

    public /* synthetic */ Object lambda$install$0(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        attachSystemUi(chain.getArg(0));
        return objProceed;
    }

    public /* synthetic */ void lambda$install$3() throws Throwable {
        hook(Reflect.method(this.runtime.type("com.android.systemui.application.impl.SystemUIApplicationImpl"), "onCreate", new Class[0])).setId("native-panels:oplus-application").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(chain);
            }
        });
    }

    public /* synthetic */ Object lambda$install$2(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        attachSystemUi(chain.getThisObject());
        return objProceed;
    }

    public /* synthetic */ void lambda$install$4() throws Throwable {
        BluetoothDialogIcons.install(this.runtime);
    }

    public /* synthetic */ void lambda$install$5() throws Throwable {
        this.runtime.combinedQs.install();
    }

    public /* synthetic */ void lambda$install$6() throws Throwable {
        CombinedTileClicks.install(this.runtime);
    }

    public /* synthetic */ void lambda$install$7() throws Throwable {
        new RecorderPanelMotion().install(this.runtime);
    }

    public /* synthetic */ void lambda$install$8() throws Throwable {
        new RecorderTileDialog(this.runtime).install();
    }

    public /* synthetic */ void lambda$install$9() throws Throwable {
        CalculatorLaunch.install(this.runtime, true);
    }

    public /* synthetic */ void lambda$install$10() throws Throwable {
        CalculatorLaunch.install(this.runtime, false);
    }

    public /* synthetic */ void lambda$install$11() throws Throwable {
        CombinedFooter.installDisclosure(this.runtime);
    }

    public /* synthetic */ void lambda$install$12() throws Throwable {
        this.runtime.users.install();
    }

    public /* synthetic */ void lambda$install$13() throws Throwable {
        CombinedTileClicks.installRotation(this.runtime);
    }

    public /* synthetic */ void lambda$install$14() throws Throwable {
        CombinedEditor.install(this.runtime);
    }

    public /* synthetic */ void lambda$install$15() throws Throwable {
        CombinedHaptics.install(this.runtime);
    }

    public /* synthetic */ void lambda$install$16() throws Throwable {
        this.runtime.combinedQs.layout.touch.install();
        this.runtime.combinedQs.layout.touch.installParent();
    }

    public /* synthetic */ void lambda$install$17() throws Throwable {
        this.runtime.wifi.install();
    }

    public /* synthetic */ void lambda$install$18() throws Throwable {
        this.runtime.wifi.installCarrierRouting();
    }

    public /* synthetic */ void lambda$install$19() throws Throwable {
        this.runtime.motion.install();
    }

    public /* synthetic */ void lambda$install$20() throws Throwable {
        new SettingsNavigation(this.runtime).install();
    }

    public /* synthetic */ void lambda$install$21() throws Throwable {
        this.runtime.privacy.install();
    }

    public /* synthetic */ void lambda$install$22() throws Throwable {
        this.runtime.channels.install();
    }

    public /* synthetic */ void lambda$install$23() throws Throwable {
        this.runtime.flashlight.install();
    }

    public /* synthetic */ void lambda$install$24() throws Throwable {
        this.runtime.modes.install();
    }

    public /* synthetic */ void lambda$install$26(String str) throws Throwable {
        hook(Reflect.method(this.runtime.type("com.oplus.systemui.qs.tiles." + str), "handleSecondaryClick", this.runtime.type("com.android.systemui.animation.Expandable"))).setId("native-panels:source").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$25(chain);
            }
        });
    }

    public /* synthetic */ Object lambda$install$25(XposedInterface.Chain chain) throws Throwable {
        Object obj = this.runtime.motion.source.get();
        this.runtime.motion.source.set(chain.getArg(0));
        try {
            return chain.proceed();
        } finally {
            this.runtime.motion.source.set(obj);
        }
    }

    public /* synthetic */ void lambda$install$29(ClassLoader classLoader) throws Throwable {
        hook(Reflect.method(Class.forName("com.oplus.systemui.qs.tiles.OplusWifiTile", false, classLoader), "showOplusQSDetailDialogProvider", this.runtime.type("com.android.systemui.animation.Expandable"))).setId("native-panels:wifi").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$28(chain);
            }
        });
        this.runtime.wifiHook = true;
    }

    public /* synthetic */ Object lambda$install$28(XposedInterface.Chain chain) throws Throwable {
        boolean zLocked = this.runtime.locked();
        if (!this.runtime.enabled("internet") || (zLocked && !this.runtime.combinedQs.layout.gridVisible())) {
            return chain.proceed();
        }
        final Object arg = chain.getArg(0);
        return this.runtime.redirect(chain, "internet", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$27(arg); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$27(Object obj) throws Throwable {
        this.runtime.showInternet(obj);
        return null;
    }

    public /* synthetic */ void lambda$install$32(ClassLoader classLoader) throws Throwable {
        hook(Reflect.method(Class.forName("com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor", false, classLoader), "show", View.class)).setId("native-panels:details").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$31(chain);
            }
        });
        this.runtime.detailsHook = true;
    }

    public /* synthetic */ Object lambda$install$31(XposedInterface.Chain chain) throws Throwable {
        final String str;
        String name = Reflect.get(chain.getThisObject(), "adapter").getClass().getName();
        if (name.equals("com.oplus.systemui.qs.tiles.OplusBluetoothTile$ColorBluetoothDetailAdapter")) {
            str = "bluetooth";
        } else if (name.equals("com.oplus.systemui.qs.user.OplusUserDetailAdapter")) {
            str = "users";
        } else if (name.startsWith("com.oplus.systemui.qs.tiles.OplusCellularTile$")) {
            str = "internet";
        } else {
            return chain.proceed();
        }
        boolean zLocked = this.runtime.locked();
        if (!this.runtime.enabled(str) || (zLocked && (str.equals("users") || !this.runtime.combinedQs.layout.gridVisible()))) {
            return chain.proceed();
        }
        final Object objFromSourceOrView = this.runtime.motion.fromSourceOrView((View) chain.getArg(0));
        return this.runtime.redirect(chain, str, Boolean.TRUE, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$30(str, objFromSourceOrView); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$30(String str, Object obj) throws Throwable {
        if (str.equals("bluetooth")) {
            this.runtime.showBluetooth(obj);
        } else if (str.equals("users")) {
            this.runtime.users.show(obj);
        } else {
            this.runtime.showInternet(obj);
        }
        return Boolean.TRUE;
    }

    public /* synthetic */ void lambda$install$34() throws Throwable {
        hook(Reflect.method(this.runtime.type("com.android.systemui.media.dialog.MediaOutputDialogManager"), "create", String.class, Boolean.TYPE, View.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, MediaSession.Token.class, Boolean.TYPE)).setId("native-panels:media").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$33(chain);
            }
        });
        this.runtime.mediaHook = true;
    }

    public /* synthetic */ Object lambda$install$33(XposedInterface.Chain chain) throws Throwable {
        if (!this.runtime.enabled("media") || this.runtime.locked() || Looper.myLooper() != Looper.getMainLooper()) {
            return chain.proceed();
        }
        try {
            this.runtime.showMedia(chain.getThisObject(), (String) chain.getArg(0), (MediaSession.Token) chain.getArg(6), ((Boolean) chain.getArg(1)).booleanValue(), (View) chain.getArg(2));
            return null;
        } catch (Throwable th) {
            this.runtime.failure("media", th);
            return chain.proceed();
        }
    }

    private void attachSystemUi(Object obj) {
        if (obj instanceof Application) {
            Application application = (Application) obj;
            if ("com.android.systemui".equals(application.getPackageName())) {
                this.runtime.attach(application);
            }
        }
    }

    void installPart(String str, Install install) {
        if (this.installed.contains(str)) {
            return;
        }
        try {
            install.run();
            this.installed.add(str);
        } catch (Throwable th) {
            if ("combined-qs".equals(str)) {
                this.runtime.combinedQs.error = Log.getStackTraceString(th);
            }
            log(6, "ColorOSNative-Panels", "Failed to install hook: " + str, th);
        }
    }
}
