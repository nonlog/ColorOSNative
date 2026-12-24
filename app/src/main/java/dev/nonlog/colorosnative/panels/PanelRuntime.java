package dev.nonlog.colorosnative.panels;

import android.app.Application;
import android.app.Dialog;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import io.github.libxposed.api.XposedModule;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

final class PanelRuntime {
    private Application app;
    Object bluetoothModel;
    volatile boolean carrierHook;
    boolean channelsHook;
    volatile boolean detailsHook;
    boolean flashlightHook;
    volatile Object graph;
    private ImeMenuStyle imeMenu;
    Object internetManager;
    final ClassLoader loader;
    volatile boolean mediaHook;
    private Object mediaManager;
    volatile boolean modesHook;
    final XposedModule module;
    volatile boolean navigationHook;
    private SharedPreferences prefs;
    boolean privacyHook;
    private boolean registered;
    private volatile Resources strings;
    volatile boolean wifiHook;
    final Handler main = new Handler(Looper.getMainLooper());
    final HomeBatteryHook homeBattery = new HomeBatteryHook(this);
    final CombinedSettingsLaunch settingsLaunch = new CombinedSettingsLaunch(this);
    final DiagnosticSnapshot snapshots = new DiagnosticSnapshot(this);
    private Event last = new Event(PanelIds.string.not_tested, Reflect.EMPTY_ARGS);
    private final ArrayDeque<Event> history = new ArrayDeque<>();
    private final Set<String> failedInGrid = ConcurrentHashMap.newKeySet();
    final CombinedQs combinedQs = new CombinedQs(this);
    final WifiBridge wifi = new WifiBridge(this);
    final PanelMotion motion = new PanelMotion(this);
    final UserSwitcherPanel users = new UserSwitcherPanel(this);
    final ModesPanel modes = new ModesPanel(this);
    final ChannelPanel channels = new ChannelPanel(this);
    final PrivacyPanel privacy = new PrivacyPanel(this);
    final FlashlightPanel flashlight = new FlashlightPanel(this);

    interface Work {
        Object run() throws Throwable;
    }

    private boolean saved(String str) {
        return AospPanelsBridge.isPanelFeatureEnabled(str);
    }

    synchronized void attach(Application application) {
        if (this.registered) {
            return;
        }
        this.app = application;
        this.strings = application.getResources();
        this.graph = AospPanelsBridge.resolveSysUiGraph(application, this.loader);
        this.registered = true;
        ShadeLayout shadeLayout = this.combinedQs.layout;
        AospPanelsBridge.onRuntimeAttached(this, shadeLayout, shadeLayout.cards, application);
        AospPanelsBridge.setMediaBridgeStarter(new Runnable() {
            @Override
            public void run() {
                if (!AospPanelsBridge.isPanelFeatureEnabled("media") || PanelRuntime.this.combinedQs.layout.media.isListening()) {
                    return;
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    PanelRuntime.this.scheduleMediaBridgeStart(application, 0);
                } else {
                    PanelRuntime.this.main.post(new Runnable() {
                        @Override
                        public void run() {
                            PanelRuntime.this.scheduleMediaBridgeStart(application, 0);
                        }
                    });
                }
            }
        });
        this.main.post(new Runnable() {
            @Override
            public void run() {
                if (AospPanelsBridge.isPanelFeatureEnabled("media")) {
                    PanelRuntime.this.scheduleMediaBridgeStart(application, 0);
                }
                PanelRuntime.this.combinedQs.editor.scheduleWarm(1800L);
            }
        });
    }

    private static final long[] MEDIA_BRIDGE_RETRY_DELAYS_MS = {0L, 250L, 800L, 2000L, 4500L, 9000L};

    void scheduleMediaBridgeStart(final Application application, final int attempt) {
        if (!AospPanelsBridge.isPanelFeatureEnabled("media") || this.combinedQs.layout.media.isListening()) {
            return;
        }
        if (ensureGraph() != null) {
            this.combinedQs.layout.media.start(application);
            if (this.combinedQs.layout.media.isListening()) {
                return;
            }
        }
        final int nextAttempt = attempt + 1;
        if (nextAttempt >= MEDIA_BRIDGE_RETRY_DELAYS_MS.length) {
            return;
        }
        this.main.postDelayed(new Runnable() {
            @Override
            public void run() {
                PanelRuntime.this.scheduleMediaBridgeStart(application, nextAttempt);
            }
        }, MEDIA_BRIDGE_RETRY_DELAYS_MS[nextAttempt]);
    }

    Object ensureGraph() {
        Object obj = this.graph;
        if (obj == null && this.app != null) {
            obj = AospPanelsBridge.resolveSysUiGraph(this.app, this.loader);
            this.graph = obj;
        }
        return obj;
    }

    void failure(final String str, Throwable th) {
        if ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        AospPanelsBridge.onPanelWarning(str, th);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try { lambda$failure$5(str); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
        } else {
            this.main.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$failure$5(str); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        }
    }

    void message(int i) {
    }

    public String text(int i, Object... objArr) {
        return "ColorOSNative-Panels";
    }

    PanelRuntime(XposedModule xposedModule, ClassLoader classLoader) {
        this.module = xposedModule;
        this.loader = classLoader;
    }

    Class<?> type(String str) throws ClassNotFoundException {
        return Class.forName(str, false, this.loader);
    }

    boolean enabled(String str) {
        return (this.combinedQs.layout.hasCombinedGrid() && Protocol.oosPanel(str)) ? !this.failedInGrid.contains(str) : saved(str);
    }

    private volatile KeyguardManager cachedKeyguardManager;

    boolean locked() {
        Application application = this.app;
        if (application == null) {
            return true;
        }
        KeyguardManager keyguardManager = this.cachedKeyguardManager;
        if (keyguardManager == null) {
            keyguardManager = (KeyguardManager) application.getSystemService(KeyguardManager.class);
            this.cachedKeyguardManager = keyguardManager;
        }
        return keyguardManager != null && keyguardManager.isKeyguardLocked();
    }

    class AnonymousClass1 extends BroadcastReceiver {
        AnonymousClass1() {
        }

        public /* synthetic */ RuntimeReply lambda$onReceive$0(Intent intent) throws Throwable {
            return PanelRuntime.this.handleCommand(intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            RuntimeReply runtimeReplyCapture = RuntimeReply.capture(new Supplier() {
                @Override // java.util.function.Supplier
                public final Object get() {
                    try { return lambda$onReceive$0(intent); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
            if (runtimeReplyCapture.failure() != null) {
                PanelRuntime.this.module.log(6, "ColorOSNative-Panels", "Could not prepare complete SystemUI response", runtimeReplyCapture.failure());
            }
            setResultCode(runtimeReplyCapture.code());
            setResultData(runtimeReplyCapture.report());
            setResultExtras(runtimeReplyCapture.values());
        }
    }

    RuntimeReply handleCommand(Intent intent) {
        int i = 1;
        boolean z = false;
        Bundle bundle;
        Bundle bundle2;
        boolean zSaved;
        boolean zAvailable;
        refreshCommandResources(this.app, intent.getStringExtra("locales"));
        String stringExtra = intent.getStringExtra("command");
        String stringExtra2 = intent.getStringExtra("feature");
        String str = null;
        try {
            try {
                if ("set".equals(stringExtra)) {
                    if (!Protocol.isFeature(stringExtra2)) {
                        throw new IllegalArgumentException(text(PanelIds.string.unknown_panel, Reflect.EMPTY_ARGS));
                    }
                    boolean booleanExtra = intent.getBooleanExtra("enabled", false);
                    if (booleanExtra && !available(stringExtra2)) {
                        i = -2;
                    } else if ("ime".equals(stringExtra2)) {
                        if (locked()) {
                            throw new IllegalStateException(text(PanelIds.string.unlock, Reflect.EMPTY_ARGS));
                        }
                        this.imeMenu.setEnabled(booleanExtra);
                        note(booleanExtra ? PanelIds.string.ime_on : PanelIds.string.ime_off, Reflect.EMPTY_ARGS);
                    } else {
                        this.prefs.edit().putBoolean(stringExtra2, booleanExtra).apply();
                        note(PanelIds.string.hook_state, featureName(stringExtra2), Boolean.valueOf(booleanExtra));
                    }
                    str = this.imeMenu.read();
                    z = true;
                    bundle = new Bundle();
                    bundle2 = new Bundle();
                    bundle.putString("systemUiRevision", PanelBuildInfo.SYSTEM_UI_REVISION);
                    bundle.putBoolean("ready", this.graph != null);
                    for (String str2 : Protocol.KEYS) {
                        if ("ime".equals(str2)) {
                            zSaved = "1".equals(str);
                        } else {
                            zSaved = saved(str2);
                        }
                        bundle.putBoolean(str2, zSaved);
                        if ("ime".equals(str2)) {
                            zAvailable = z;
                        } else {
                            zAvailable = available(str2);
                        }
                        bundle2.putBoolean(str2, zAvailable);
                    }
                    bundle.putBundle("availableFeatures", bundle2);
                    final boolean zFirst = z;
                    final String strFirst = str;
                    return RuntimeReply.withReport(i, bundle, () -> formatCommandStatus(zFirst, strFirst));
                }
                if ("test".equals(stringExtra)) {
                    if (locked()) {
                        throw new IllegalStateException(text(PanelIds.string.unlock, Reflect.EMPTY_ARGS));
                    }
                    if ("internet".equals(stringExtra2)) {
                        showInternet(null);
                    } else if ("bluetooth".equals(stringExtra2)) {
                        showBluetooth(null);
                    } else if ("media".equals(stringExtra2)) {
                        testMedia();
                    } else if ("modes".equals(stringExtra2)) {
                        this.modes.show(null);
                    } else if ("flashlight".equals(stringExtra2)) {
                        this.flashlight.test();
                    } else if ("users".equals(stringExtra2)) {
                        this.users.preview();
                    } else {
                        if (!"privacy".equals(stringExtra2)) {
                            throw new IllegalArgumentException(text(PanelIds.string.unknown_panel, Reflect.EMPTY_ARGS));
                        }
                        this.privacy.show(null, true);
                    }
                } else if (!"status".equals(stringExtra)) {
                    throw new IllegalArgumentException(text(PanelIds.string.unknown_command, Reflect.EMPTY_ARGS));
                }
                str = this.imeMenu.read();
                z = true;
            } catch (RuntimeException e) {
                note(PanelIds.string.ime_read_error, e.getClass().getSimpleName());
                z = false;
            }
            i = 1;
        } catch (Throwable th) {
            if ("ime".equals(stringExtra2)) {
                note(PanelIds.string.ime_problem, th.toString());
            } else if ("set".equals(stringExtra)) {
                recordFailure(stringExtra2, th);
            } else {
                failure(stringExtra2, th);
            }
            i = -1;
        }
        bundle = new Bundle();
        bundle2 = new Bundle();
        bundle.putString("systemUiRevision", PanelBuildInfo.SYSTEM_UI_REVISION);
        bundle.putBoolean("ready", this.graph != null);
        for (String str2 : Protocol.KEYS) {
            zSaved = "ime".equals(str2) ? "1".equals(str) : saved(str2);
            bundle.putBoolean(str2, zSaved);
            zAvailable = "ime".equals(str2) ? z : available(str2);
            bundle2.putBoolean(str2, zAvailable);
        }
        bundle.putBundle("availableFeatures", bundle2);
        final boolean zFinal = z;
        final String strFinal = str;
        return RuntimeReply.withReport(i, bundle, () -> formatCommandStatus(zFinal, strFinal));
    }

    public /* synthetic */ String formatCommandStatus(boolean z, String str) {
        return status() + "\n" + text(PanelIds.string.ime_status, z ? String.valueOf(str) : text(PanelIds.string.unreadable, Reflect.EMPTY_ARGS));
    }

    private void refreshCommandResources(Application application, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            this.strings = PanelLanguages.withLocales(application.createPackageContext(PanelBuildInfo.APPLICATION_ID, 0), PanelLanguages.resolve(LocaleList.forLanguageTags(str), application.getResources().getConfiguration().getLocales())).getResources();
        } catch (PackageManager.NameNotFoundException | RuntimeException e) {
            this.module.log(5, "ColorOSNative-Panels", "Could not refresh module strings", e);
        }
    }

    private boolean available(String str) {
        Object readyGraph = ensureGraph();
        str.hashCode();
        switch (str) {
            case "notification_cards":
                return this.combinedQs.layout.cards.isReady() && this.combinedQs.status == PanelIds.string.combined_selected;
            case "flashlight":
                return readyGraph != null && this.flashlightHook;
            case "privacy":
                return readyGraph != null && this.privacyHook;
            case "ime":
                return this.imeMenu != null;
            case "media":
                return readyGraph != null && this.mediaHook;
            case "modes":
                return readyGraph != null && this.modesHook;
            case "users":
                return readyGraph != null && this.detailsHook && this.users.ready;
            case "internet":
                return readyGraph != null && (this.wifiHook || this.detailsHook);
            case "channels":
                return readyGraph != null && this.channelsHook;
            case "bluetooth":
                return readyGraph != null && this.detailsHook;
            default:
                return false;
        }
    }

    Object provider(String str) throws ReflectiveOperationException {
        Object obj = ensureGraph();
        if (obj == null) {
            throw new IllegalStateException(text(PanelIds.string.graph_missing, Reflect.EMPTY_ARGS));
        }
        return Reflect.call(Reflect.get(obj, str), "get");
    }

    void showInternet(Object obj) throws Exception {
        Object objProvider = provider("provideAccessPointControllerImplProvider");
        boolean zBooleanValue = ((Boolean) Reflect.call(objProvider, "canConfigMobileData")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) Reflect.call(objProvider, "canConfigWifi")).booleanValue();
        Object objProvider2 = provider("internetDialogManagerProvider");
        this.internetManager = objProvider2;
        Reflect.invoke(Reflect.method(objProvider2.getClass(), "create", Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, type("com.android.systemui.animation.Expandable")), objProvider2, Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), true, obj);
        note(PanelIds.string.internet_open, Reflect.EMPTY_ARGS);
    }

    void showBluetooth(Object obj) throws Throwable {
        if (!((Boolean) Reflect.call(provider("bluetoothControllerImplProvider"), "canConfigBluetooth")).booleanValue()) {
            throw new IllegalStateException(text(PanelIds.string.bt_denied, Reflect.EMPTY_ARGS));
        }
        if (this.bluetoothModel == null) {
            this.bluetoothModel = SafeScope.copyBluetoothModel(this, provider("bluetoothDetailsContentViewModelProvider"));
        }
        Reflect.invoke(Reflect.method(this.bluetoothModel.getClass(), "showDialog", type("com.android.systemui.animation.Expandable")), this.bluetoothModel, obj);
        note(PanelIds.string.bt_open, Reflect.EMPTY_ARGS);
    }

    UserHandle currentUser() throws Throwable {
        return (UserHandle) Reflect.call(provider("provideUserTrackerProvider"), "getUserHandle");
    }

    void testMedia() throws Throwable {
        MediaController mediaController = null;
        for (MediaController mediaController2 : (List<MediaController>) Reflect.invoke(Reflect.method(MediaSessionManager.class, "getActiveSessionsForUser", ComponentName.class, UserHandle.class), (MediaSessionManager) this.app.getSystemService(MediaSessionManager.class), null, currentUser())) {
            if (mediaController == null) {
                mediaController = mediaController2;
            }
            PlaybackState playbackState = mediaController2.getPlaybackState();
            if (playbackState != null && playbackState.getState() == 3) {
                mediaController = mediaController2;
                break;
            }
        }
        showMedia(provider("mediaOutputDialogManagerProvider"), mediaController == null ? null : mediaController.getPackageName(), mediaController != null ? mediaController.getSessionToken() : null, true, null);
    }

    void showMedia(Object obj, String str, MediaSession.Token token, boolean z, View view) throws Throwable {
        this.mediaManager = obj;
        Class<?> clsType = type("com.android.systemui.media.dialog.MediaSwitchingType");
        Reflect.invoke(Reflect.method(obj.getClass(), "createAndShow", UserHandle.class, String.class, Boolean.TYPE, type("com.android.systemui.animation.DialogTransitionAnimator$Controller"), Boolean.TYPE, MediaSession.Token.class, clsType, Boolean.TYPE), obj, currentUser(), str, Boolean.valueOf(z), this.motion.mediaController(view), false, token, clsType.getField("OUTPUT").get(null), false);
        note(PanelIds.string.media_open, Reflect.EMPTY_ARGS);
    }

    Object redirect(XposedInterface.Chain chain, final String str, Object obj, final Work work) throws Throwable {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                return work.run();
            } catch (Throwable th) {
                failure(str, th);
                return chain.proceed();
            }
        }
        Method method = (Method) chain.getExecutable();
        final Object thisObject = chain.getThisObject();
        final Object[] array = chain.getArgs().toArray();
        final Handler handler = Looper.myLooper() == null ? this.main : new Handler(Looper.myLooper());
        final XposedInterface.Invoker type = this.module.getInvoker(method).setType(XposedInterface.Invoker.Type.ORIGIN);
        this.main.post(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$redirect$3(work, str, handler, type, thisObject, array); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        return obj;
    }

    public /* synthetic */ void lambda$redirect$3(Work work, final String str, Handler handler, final XposedInterface.Invoker invoker, final Object obj, final Object[] objArr) throws Throwable {
        try {
            work.run();
        } catch (Throwable th) {
            failure(str, th);
            handler.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$redirect$2(invoker, obj, objArr, str); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        }
    }

    public /* synthetic */ void lambda$redirect$2(XposedInterface.Invoker invoker, Object obj, Object[] objArr, String str) throws Throwable {
        try {
            invoker.invoke(obj, objArr);
        } catch (Throwable th) {
            failure(str, th);
        }
    }

    private static final class Event {
        final Object[] args;
        final int id;
        String trace;

        Event(int i, Object... objArr) {
            this.id = i;
            this.args = objArr;
        }

        String format(Resources resources) {
            Object[] objArr = (Object[]) this.args.clone();
            for (int i = 0; i < objArr.length; i++) {
                Object obj = objArr[i];
                if (obj instanceof Boolean) {
                    objArr[i] = PanelIds.format(((Boolean) obj).booleanValue() ? PanelIds.string.enabled_label : PanelIds.string.disabled_label);
                } else if (obj instanceof Event) {
                    objArr[i] = ((Event) obj).format(resources);
                }
            }
            return resources != null ? PanelIds.format(this.id, objArr) : PanelIds.format(this.id, objArr);
        }
    }

    private Event featureName(String str) {
        int i;
        str.hashCode();
        switch (str) {
            case "notification_cards":
                i = PanelIds.string.notification_cards;
                break;
            case "flashlight":
                i = PanelIds.string.flashlight;
                break;
            case "privacy":
                i = PanelIds.string.privacy;
                break;
            case "ime":
                i = PanelIds.string.ime;
                break;
            case "media":
                i = PanelIds.string.media;
                break;
            case "modes":
                i = PanelIds.string.modes;
                break;
            case "users":
                i = PanelIds.string.users;
                break;
            case "internet":
                i = PanelIds.string.internet;
                break;
            case "channels":
                i = PanelIds.string.channels;
                break;
            case "bluetooth":
                i = PanelIds.string.bluetooth;
                break;
            default:
                i = PanelIds.string.unknown_panel;
                break;
        }
        return new Event(i, Reflect.EMPTY_ARGS);
    }

    public /* synthetic */ void lambda$message$4(int i) throws Throwable {
        Toast.makeText(this.app, text(i, Reflect.EMPTY_ARGS), 0).show();
    }

    private synchronized void record(Event event) {
        this.last = event;
        if (this.history.size() == 100) {
            this.history.removeFirst();
        }
        this.history.addLast(event);
    }

    void note(int i, Object... objArr) {
        record(new Event(i, objArr));
    }

    public /* synthetic */ void lambda$failure$6() throws Throwable {
        Toast.makeText(this.app, text(PanelIds.string.auto_disabled, Reflect.EMPTY_ARGS), 1).show();
    }

    private void recordFailure(String str, Throwable th) {
        Event event = new Event(PanelIds.string.failure_detail, featureName(String.valueOf(str)), th.getClass().getSimpleName(), String.valueOf(th.getMessage()));
        event.trace = Log.getStackTraceString(th);
        record(event);
        this.module.log(6, "ColorOSNative-Panels", String.valueOf(str), th);
        if (this.app != null) {
            this.main.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$recordFailure$7(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        }
    }

    public /* synthetic */ void lambda$recordFailure$7() throws Throwable {
        this.snapshots.failure(this.app);
    }

    public void lambda$failure$5(String str) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            if ("internet".equals(str) && (obj3 = this.internetManager) != null) {
                Object obj4 = Reflect.field(obj3.getClass(), "dialog").get(null);
                if (obj4 instanceof Dialog) {
                    ((Dialog) obj4).dismiss();
                }
                Reflect.call(this.internetManager, "destroyDialog");
                return;
            }
            if ("media".equals(str) && (obj2 = this.mediaManager) != null) {
                Reflect.call(obj2, "dismiss");
                return;
            }
            if ("bluetooth".equals(str) && (obj = this.bluetoothModel) != null) {
                Reflect.call(obj, "cancelJob");
            } else if ("modes".equals(str)) {
                this.modes.dismiss();
            }
        } catch (Throwable th) {
            this.module.log(5, "ColorOSNative-Panels", text(PanelIds.string.cleanup_error, Reflect.EMPTY_ARGS), th);
        }
    }

    synchronized String status() {
        Resources resources;
        StringBuilder sb;
        boolean z;
        StringBuilder sbAppend;
        int i;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        Boolean boolValueOf7;
        Boolean boolValueOf8;
        Boolean boolValueOf9;
        resources = this.strings;
        sb = new StringBuilder();
        Iterator<Event> it = this.history.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Event next = it.next();
            sb.append(next.format(resources)).append('\n');
            if (next.trace != null) {
                sb.append(next.trace).append('\n');
            }
            if (sb.length() > 20000) {
                sb.delete(0, sb.length() - 16000);
            }
        }
        sbAppend = new StringBuilder().append(resources.getString(PanelIds.string.app_name)).append(" ").append(PanelBuildInfo.VERSION_NAME).append("\n").append(resources.getString(PanelIds.string.status_header, resources.getString(this.graph == null ? PanelIds.string.missing : PanelIds.string.available))).append("\n");
        i = PanelIds.string.status_hooks;
        boolValueOf = Boolean.valueOf(this.wifiHook);
        boolValueOf2 = Boolean.valueOf(this.detailsHook);
        boolValueOf3 = Boolean.valueOf(this.mediaHook);
        boolValueOf4 = Boolean.valueOf(this.navigationHook);
        boolValueOf5 = Boolean.valueOf(this.carrierHook);
        boolValueOf6 = Boolean.valueOf(this.modesHook);
        boolValueOf7 = Boolean.valueOf(this.channelsHook);
        boolValueOf8 = Boolean.valueOf(this.flashlightHook);
        boolValueOf9 = Boolean.valueOf(this.privacyHook);
        if (this.detailsHook && this.users.ready) {
            z = true;
        }
        return sbAppend.append(new Event(i, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, boolValueOf9, Boolean.valueOf(z)).format(resources)).append("\n").append(resources.getString(PanelIds.string.combined_qs)).append(" · ").append(resources.getString(this.combinedQs.status)).append("\n").append(this.combinedQs.status == PanelIds.string.combined_selected ? this.combinedQs.expansion.report() + this.combinedQs.layout.report() + "\n" + this.combinedQs.editor.report() + "\n" : "").append(this.homeBattery.report()).append("\n").append(this.combinedQs.error == null ? "" : this.combinedQs.error + "\n").append(resources.getString(PanelIds.string.last_result, this.last.format(resources))).append("\n\n").append((Object) sb).toString();
    }
}
