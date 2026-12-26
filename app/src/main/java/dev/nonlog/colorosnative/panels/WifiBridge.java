package dev.nonlog.colorosnative.panels;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

final class WifiBridge {
    private final PanelRuntime r;
    private final Map<Object, Session> sessions = Collections.synchronizedMap(new IdentityHashMap());
    private final ThreadLocal<Object> delivering = new ThreadLocal<>();
    private final ThreadLocal<Session> carrierLookup = new ThreadLocal<>();

    WifiBridge(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void installCarrierRouting() throws Throwable {
        Class<?> clsType = this.r.type("com.android.systemui.qs.tiles.dialog.InternetDetailsContentController");
        String[] strArr = {"connectCarrierNetwork", "isCarrierNetworkActive", "getCarrierNetworkLevel"};
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            this.r.module.hook(Reflect.method(clsType, str, new Class[0])).setId("native-panels:carrier-" + str).setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$installCarrierRouting$0(chain);
                }
            });
        }
        this.r.module.hook(Reflect.method(this.r.type("com.android.systemui.statusbar.connectivity.AccessPointControllerImpl"), "getMergedCarrierEntry", new Class[0])).setId("native-panels:carrier-entry").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installCarrierRouting$1(chain);
            }
        });
        this.r.module.hook(Reflect.method(this.r.type("android.net.wifi.WifiManager"), "startRestrictingAutoJoinToSubscriptionId", Integer.TYPE)).setId("native-panels:carrier-request").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installCarrierRouting$2(chain);
            }
        });
        this.r.carrierHook = true;
    }

    public /* synthetic */ Object lambda$installCarrierRouting$0(XposedInterface.Chain chain) throws Throwable {
        Session session = this.sessions.get(chain.getThisObject());
        if (session == null || session.closed || session.tracker == null) {
            return chain.proceed();
        }
        Session session2 = this.carrierLookup.get();
        this.carrierLookup.set(session);
        try {
            return chain.proceed();
        } finally {
            if (session2 == null) {
                this.carrierLookup.remove();
            } else {
                this.carrierLookup.set(session2);
            }
        }
    }

    public /* synthetic */ Object lambda$installCarrierRouting$1(XposedInterface.Chain chain) throws Throwable {
        Session session = this.carrierLookup.get();
        if (session == null || session.accessPointController != chain.getThisObject()) {
            return chain.proceed();
        }
        return Reflect.call(session.tracker, "getMergedCarrierEntry");
    }

    public /* synthetic */ Object lambda$installCarrierRouting$2(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        if (this.carrierLookup.get() != null) {
            this.r.note(PanelIds.string.wifi_pause, Reflect.EMPTY_ARGS);
        }
        return objProceed;
    }

    void install() throws Throwable {
        Class<?> clsType = this.r.type("com.android.systemui.qs.tiles.dialog.InternetDetailsContentController");
        this.r.module.hook(Reflect.method(clsType, "onStart", this.r.type("com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$InternetDialogCallback"), Boolean.TYPE, this.r.type("kotlinx.coroutines.CoroutineScope"))).setId("native-panels:wifi-start").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(chain);
            }
        });
        this.r.module.hook(Reflect.method(clsType, "onAccessPointsChanged", List.class)).setId("native-panels:wifi-results").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$4(chain);
            }
        });
        this.r.module.hook(Reflect.method(clsType, "scanWifiAccessPoints", new Class[0])).setId("native-panels:wifi-refresh").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$5(chain);
            }
        });
        this.r.module.hook(Reflect.method(this.r.type("com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy"), "onStop", Dialog.class)).setId("native-panels:wifi-stop").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$6(chain);
            }
        });
        installDarkSignalTintFix(clsType);
    }

    private void installDarkSignalTintFix(Class<?> clsType) {
        try {
            final Field contextField = Reflect.optionalField(clsType, "mContext");
            final Method activeCellularMethod = Reflect.optionalMethod(clsType, "activeNetworkIsCellular");
            final Method carrierActiveMethod = Reflect.optionalMethod(clsType, "isCarrierNetworkActive");
            if (contextField == null) {
                return;
            }
            for (Method m : clsType.getDeclaredMethods()) {
                Class<?>[] p = m.getParameterTypes();
                if (m.getName().startsWith("getSignalStrengthDrawable")
                        && p.length == 1 && p[0] == Integer.TYPE
                        && Drawable.class.isAssignableFrom(m.getReturnType())) {
                    this.r.module.hook(m).setId("native-panels:internet-signal-dark-tint").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                        public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                            Object res = chain.proceed();
                            if (res instanceof Drawable) {
                                try {
                                    Object self = chain.getThisObject();
                                    Context ctx = (Context) contextField.get(self);
                                    if (ctx != null) {
                                        boolean isNight = (ctx.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
                                        if (isNight) {
                                            boolean activeCell = activeCellularMethod != null && Boolean.TRUE.equals(activeCellularMethod.invoke(self, Reflect.EMPTY_ARGS));
                                            boolean carrierActive = carrierActiveMethod != null && Boolean.TRUE.equals(carrierActiveMethod.invoke(self, Reflect.EMPTY_ARGS));
                                            if (!activeCell && !carrierActive) {
                                                int tint = 0xFFBFC8CA;
                                                try {
                                                    tint = ctx.getColor(android.R.color.system_neutral2_200);
                                                } catch (Throwable ignored) {
                                                }
                                                ((Drawable) res).setTint(tint);
                                            }
                                        }
                                    }
                                } catch (Throwable ignored) {
                                }
                            }
                            return res;
                        }
                    });
                    break;
                }
            }
        } catch (Throwable ignored) {
        }
    }

    public /* synthetic */ Object lambda$install$3(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        Object arg = chain.getArg(0);
        if (((Boolean) chain.getArg(1)).booleanValue() && Reflect.get(arg, "mInternetDialogManager") == this.r.internetManager && this.r.internetManager != null) {
            try {
                start(chain.getThisObject());
                return objProceed;
            } catch (Throwable th) {
                this.r.failure("internet", th);
            }
        }
        return objProceed;
    }

    public /* synthetic */ Object lambda$install$4(XposedInterface.Chain chain) throws Throwable {
        if (!this.sessions.containsKey(chain.getThisObject()) || this.delivering.get() == chain.getThisObject()) {
            return chain.proceed();
        }
        return null;
    }

    public /* synthetic */ Object lambda$install$5(XposedInterface.Chain chain) throws Throwable {
        Session session = this.sessions.get(chain.getThisObject());
        if (session == null) {
            return chain.proceed();
        }
        session.schedulePublish();
        return null;
    }

    public /* synthetic */ Object lambda$install$6(XposedInterface.Chain chain) throws Throwable {
        Object obj = Reflect.get(chain.getThisObject(), "mInternetDetailsContentController");
        try {
            return chain.proceed();
        } finally {
            stop(obj);
        }
    }

    private void start(final Object obj) throws Throwable {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.r.main.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$start$7(obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
            return;
        }
        stop(obj);
        Session session = new Session(obj);
        this.sessions.put(obj, session);
        try {
            session.start();
        } catch (Throwable th) {
            stop(obj);
            throw th;
        }
    }

    public /* synthetic */ void lambda$start$7(Object obj) throws Throwable {
        try {
            start(obj);
        } catch (Throwable th) {
            this.r.failure("internet", th);
        }
    }

    private void stop(Object obj) {
        Session sessionRemove = this.sessions.remove(obj);
        if (sessionRemove != null) {
            sessionRemove.close();
        }
    }

    final class Session {
        Object accessPointController;
        boolean closed;
        final Object controller;
        Object lifecycle;
        Object owner;
        Object tracker;
        Handler worker;
        int lastCount = -1;
        final Runnable publish = new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$new$0(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        };

        public /* synthetic */ void lambda$new$0() throws Throwable {
            try {
                publish();
            } catch (Throwable th) {
                WifiBridge.this.r.failure("internet", th);
            }
        }

        Session(Object obj) {
            this.controller = obj;
        }

        void start() throws Exception {
            Class<?> clsType = WifiBridge.this.r.type("androidx.lifecycle.LifecycleOwner");
            this.owner = Proxy.newProxyInstance(WifiBridge.this.r.loader, new Class[]{clsType}, new InvocationHandler() {
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    return lambda$start$1(obj, method, objArr);
                }
            });
            this.lifecycle = WifiBridge.this.r.type("androidx.lifecycle.LifecycleRegistry").getConstructor(clsType).newInstance(this.owner);
            try { state("CREATED"); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            Class<?> clsType2 = WifiBridge.this.r.type("com.android.wifitrackerlib.WifiPickerTracker$WifiPickerTrackerCallback");
            Object objNewProxyInstance = Proxy.newProxyInstance(WifiBridge.this.r.loader, new Class[]{clsType2}, new InvocationHandler() {
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    return lambda$start$2(obj, method, objArr);
                }
            });
            Object obj = Reflect.get(this.controller, "mAccessPointController");
            this.accessPointController = obj;
            Object obj2 = Reflect.get(obj, "mWifiPickerTrackerFactory");
            Object objInvoke = Reflect.invoke(Reflect.method(obj2.getClass(), "create", Context.class, WifiBridge.this.r.type("androidx.lifecycle.Lifecycle"), clsType2, String.class), obj2, (Context) Reflect.get(this.controller, "mContext"), this.lifecycle, objNewProxyInstance, "ColorOSNative-Panels");
            this.tracker = objInvoke;
            if (objInvoke == null) {
                throw new IllegalStateException(WifiBridge.this.r.text(PanelIds.string.wifi_create_error, Reflect.EMPTY_ARGS));
            }
            this.worker = (Handler) Reflect.get(objInvoke, "mWorkerHandler");
            try { state("RESUMED"); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            schedulePublish();
            WifiBridge.this.r.note(PanelIds.string.wifi_start, Reflect.EMPTY_ARGS);
        }

        public /* synthetic */ Object lambda$start$1(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getName().equals("getLifecycle")) {
                return this.lifecycle;
            }
            if (method.getName().equals("hashCode")) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if (method.getName().equals("equals")) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            return "OOSNativeInternetLifecycle";
        }

        public /* synthetic */ Object lambda$start$2(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            if (name.equals("hashCode")) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if (name.equals("equals")) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (name.equals("toString")) {
                return "OOSNativeInternetWifiCallback";
            }
            if (!name.equals("onWifiEntriesChanged") && !name.equals("onWifiStateChanged")) {
                return null;
            }
            schedulePublish();
            return null;
        }

        void state(String str) throws Throwable {
            Class<?> clsType = WifiBridge.this.r.type("androidx.lifecycle.Lifecycle$State");
            Reflect.invoke(Reflect.method(this.lifecycle.getClass(), "setCurrentState", clsType), this.lifecycle, clsType.getField(str).get(null));
        }

        void schedulePublish() {
            if (this.closed) {
                return;
            }
            WifiBridge.this.r.main.removeCallbacks(this.publish);
            WifiBridge.this.r.main.post(this.publish);
        }

        void publish() throws Throwable {
            if (this.closed || this.tracker == null || WifiBridge.this.sessions.get(this.controller) != this) {
                return;
            }
            ArrayList arrayList = new ArrayList((List) Reflect.call(this.tracker, "getWifiEntries"));
            Object objCall = Reflect.call(this.tracker, "getConnectedWifiEntry");
            if (objCall != null) {
                arrayList.remove(objCall);
                arrayList.add(0, objCall);
            }
            Object obj = WifiBridge.this.delivering.get();
            WifiBridge.this.delivering.set(this.controller);
            try {
                Reflect.invoke(Reflect.method(this.controller.getClass(), "onAccessPointsChanged", List.class), this.controller, arrayList);
                WifiBridge.this.delivering.set(obj);
                if (this.lastCount != arrayList.size()) {
                    this.lastCount = arrayList.size();
                    WifiBridge.this.r.note(PanelIds.string.wifi_count, Integer.valueOf(this.lastCount));
                }
            } catch (Throwable th) {
                WifiBridge.this.delivering.set(obj);
                throw th;
            }
        }

        void close() {
            this.closed = true;
            WifiBridge.this.r.main.removeCallbacks(this.publish);
            try {
                if (this.lifecycle != null) {
                    state("DESTROYED");
                }
            } catch (Throwable th) {
                WifiBridge.this.r.module.log(5, "ColorOSNative-Panels", "Wi-Fi lifecycle cleanup", th);
            }
            Handler handler = this.worker;
            if (handler != null && handler.getLooper() != Looper.getMainLooper()) {
                this.worker.getLooper().quitSafely();
            }
            WifiBridge.this.r.note(PanelIds.string.wifi_stop, Reflect.EMPTY_ARGS);
        }
    }
}
