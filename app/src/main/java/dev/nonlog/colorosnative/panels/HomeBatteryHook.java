package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Set;

final class HomeBatteryHook {
    private Class<?> containerType;
    private Method displayedState;
    private volatile Boolean enabled;
    private Method getSlot;
    private HomeStatusBattery homeMeter;
    private HomeStatusBattery lockMeter;
    private Class<?> mobileType;
    private boolean neighbourHookInstalled;
    private final PanelRuntime runtime;
    private int stateTag;
    private Field visibleState;
    private final Set<String> warnings = new HashSet();
    private final IdentityHashMap<ViewGroup, HomeStatusBattery> batteryHosts = new IdentityHashMap<>();
    private volatile String status = "unbound";
    private volatile String keyguardStatus = "unbound";

    private boolean enabled(Context context) {
        boolean zIsStatusBarBatteryEnabled = AospPanelsBridge.isStatusBarBatteryEnabled();
        this.enabled = Boolean.valueOf(zIsStatusBarBatteryEnabled);
        return zIsStatusBarBatteryEnabled;
    }

    HomeBatteryHook(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
    }

    String report() {
        StringBuilder sbAppend = new StringBuilder("AOSP status bar battery: enabled=").append(this.enabled).append(" home=").append(this.status).append(" keyguard=").append(this.keyguardStatus).append("\nbattery spacing: home=");
        HomeStatusBattery homeStatusBattery = this.homeMeter;
        StringBuilder sbAppend2 = sbAppend.append(homeStatusBattery == null ? "unbound" : homeStatusBattery.spacingReport()).append(" keyguard=");
        HomeStatusBattery homeStatusBattery2 = this.lockMeter;
        return sbAppend2.append(homeStatusBattery2 != null ? homeStatusBattery2.spacingReport() : "unbound").toString();
    }

    synchronized void warning(String str, Throwable th) {
        if (str.startsWith("keyguard ")) {
            this.keyguardStatus = str.substring("keyguard ".length()) + ": " + th;
        } else {
            this.status = str + ": " + th;
        }
        if (this.warnings.add(str)) {
            this.runtime.module.log(5, "ColorOSNative-Panels", "Status bar battery " + str, th);
        }
    }

    void observeNeighbour(HomeStatusBattery homeStatusBattery, View view, boolean z) {
        if (z) {
            this.lockMeter = homeStatusBattery;
        } else {
            this.homeMeter = homeStatusBattery;
        }
        try {
            if (this.containerType == null) {
                this.containerType = this.runtime.type("com.android.systemui.statusbar.phone.StatusIconContainer");
            }
            ViewGroup viewGroupFindIcons = findIcons(homeStatusBattery, view);
            if (viewGroupFindIcons == null) {
                return;
            }
            Class<?> clsType = this.runtime.type("com.android.systemui.statusbar.StatusIconDisplayable");
            this.getSlot = clsType.getMethod("getSlot", new Class[0]);
            this.displayedState = clsType.getMethod("getVisibleState", new Class[0]);
            this.mobileType = this.runtime.type("com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView");
            this.stateTag = view.getResources().getIdentifier("status_bar_view_state_tag", "id", "com.android.systemui");
            this.visibleState = Reflect.field(this.runtime.type(this.containerType.getName() + "$StatusIconState"), "visibleState");
            this.batteryHosts.put(viewGroupFindIcons, homeStatusBattery);
            homeStatusBattery.watchIcons(viewGroupFindIcons);
            if (this.neighbourHookInstalled) {
                return;
            }
            this.runtime.module.hook(this.containerType.getDeclaredMethod("updateStates", new Class[0])).setId("native-panels:battery-neighbour").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$observeNeighbour$0(chain);
                }
            });
            this.neighbourHookInstalled = true;
            this.runtime.module.deoptimize(this.containerType.getDeclaredMethod("onLayout", Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE));
            this.runtime.module.deoptimize(this.runtime.type(this.containerType.getName() + "$$ExternalSyntheticLambda0").getDeclaredMethod("run", new Class[0]));
        } catch (Exception e) {
            warning("adjacent icon", e);
        }
    }

    public /* synthetic */ Object lambda$observeNeighbour$0(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        ViewGroup viewGroup = (ViewGroup) chain.getThisObject();
        HomeStatusBattery homeStatusBattery = this.batteryHosts.get(viewGroup);
        if (homeStatusBattery != null) {
            updateNeighbour(viewGroup, homeStatusBattery);
        }
        return objProceed;
    }

    private volatile int cachedStatusIconsId = -1;
    private volatile int cachedBatteryId = -1;

    private ViewGroup findIcons(View view, View view2) {
        int identifier = this.cachedStatusIconsId;
        if (identifier < 0) {
            identifier = view2.getResources().getIdentifier("statusIcons", "id", "com.android.systemui");
            this.cachedStatusIconsId = identifier;
        }
        View view3 = view;
        while (view3 != view2) {
            ViewParent parent = view3.getParent();
            if (!(parent instanceof ViewGroup)) {
                break;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int iIndexOfChild = viewGroup.indexOfChild(view3) - 1; iIndexOfChild >= 0; iIndexOfChild--) {
                View childAt = viewGroup.getChildAt(iIndexOfChild);
                if (this.containerType.isInstance(childAt)) {
                    return (ViewGroup) childAt;
                }
                View viewFindViewById = identifier == 0 ? null : childAt.findViewById(identifier);
                if (this.containerType.isInstance(viewFindViewById)) {
                    return (ViewGroup) viewFindViewById;
                }
            }
            view3 = viewGroup;
        }
        View viewFindViewById2 = identifier == 0 ? null : view2.findViewById(identifier);
        if (this.containerType.isInstance(viewFindViewById2)) {
            return (ViewGroup) viewFindViewById2;
        }
        return null;
    }

    void forgetNeighbour(HomeStatusBattery homeStatusBattery) {
        this.batteryHosts.values().remove(homeStatusBattery);
        if (this.homeMeter == homeStatusBattery) {
            this.homeMeter = null;
        }
        if (this.lockMeter == homeStatusBattery) {
            this.lockMeter = null;
        }
    }

    void updateNeighbour(ViewGroup viewGroup, HomeStatusBattery homeStatusBattery) {
        String str = "none";
        boolean z = false;
        try {
            if (viewGroup.getVisibility() == 0) {
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt.getVisibility() == 0 && childAt.getWidth() > 0 && this.getSlot.getDeclaringClass().isInstance(childAt)) {
                        int i = this.stateTag;
                        Object tag = i == 0 ? null : childAt.getTag(i);
                        int i2 = this.visibleState.getDeclaringClass().isInstance(tag) ? this.visibleState.getInt(tag) : ((Integer) this.displayedState.invoke(childAt, Reflect.EMPTY_ARGS)).intValue();
                        if (i2 != 2) {
                            str = i2 == 0 ? (String) this.getSlot.invoke(childAt, Reflect.EMPTY_ARGS) : "dot";
                            if (i2 != 0 || (!mobileSlot(str) && !this.mobileType.isInstance(childAt))) {
                                break;
                                
                            } else {
                                z = true;
                                break;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            warning("adjacent icon", e);
        }
        homeStatusBattery.neighbour(str, z);
    }

    static boolean mobileSlot(String str) {
        return "mobile".equals(str) || "stacked_mobile".equals(str);
    }

    void install() throws Exception {
        hookBar("PhoneStatusBarView", false);
        try {
            hookBar("KeyguardStatusBarView", true);
        } catch (Exception e) {
            warning("keyguard hook", e);
        }
    }

    private void hookBar(String str, final boolean z) throws ReflectiveOperationException {
        this.runtime.module.hook(this.runtime.type("com.android.systemui.statusbar.phone." + str).getDeclaredMethod("onAttachedToWindow", new Class[0])).setId(z ? "native-panels:keyguard-battery" : "native-panels:home-battery").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$hookBar$1(z, chain);
            }
        });
    }

    public /* synthetic */ Object lambda$hookBar$1(boolean z, XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        View view = (View) chain.getThisObject();
        if (enabled(view.getContext())) {
            new Binding(view, z).start();
        }
        return objProceed;
    }

    private final class Binding implements Runnable, View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
        final View bar;
        final boolean keyguard;
        long nextCheck;
        boolean posted;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        Binding(View view, boolean z) {
            this.bar = view;
            this.keyguard = z;
        }

        void start() {
            this.bar.addOnAttachStateChangeListener(this);
            this.bar.getViewTreeObserver().addOnPreDrawListener(this);
            schedule();
        }

        private void schedule() {
            if (this.posted) {
                return;
            }
            this.posted = true;
            this.bar.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.posted = false;
            if (!this.bar.isAttachedToWindow()) {
                stop();
                return;
            }
            try {
                int batId = HomeBatteryHook.this.cachedBatteryId;
                if (batId < 0) {
                    batId = this.bar.getResources().getIdentifier("battery", "id", "com.android.systemui");
                    HomeBatteryHook.this.cachedBatteryId = batId;
                }
                View viewFindViewById = batId == 0 ? null : this.bar.findViewById(batId);
                if (!(viewFindViewById instanceof LinearLayout)) {
                    state("no meter");
                    stop();
                    return;
                }
                LinearLayout linearLayout = (LinearLayout) viewFindViewById;
                if (linearLayout.getParent() instanceof HomeStatusBattery) {
                    state("bound");
                    stop();
                    return;
                }
                if (HomeBatteryHook.this.runtime.graph != null && HomeStatusBattery.hasOwners(HomeBatteryHook.this.runtime, linearLayout)) {
                    HomeStatusBattery.install(HomeBatteryHook.this.runtime, linearLayout, this.bar, this.keyguard);
                    state("bound");
                    stop();
                    return;
                }
                state("waiting for window");
                this.nextCheck = SystemClock.uptimeMillis() + 500;
            } catch (Throwable th) {
                HomeBatteryHook.this.warning(this.keyguard ? "keyguard attach" : "attach", th);
            }
        }

        private void state(String str) {
            boolean z = this.keyguard;
            HomeBatteryHook homeBatteryHook = HomeBatteryHook.this;
            if (z) {
                homeBatteryHook.keyguardStatus = str;
            } else {
                homeBatteryHook.status = str;
            }
        }

        private void stop() {
            this.bar.removeCallbacks(this);
            this.bar.removeOnAttachStateChangeListener(this);
            if (this.bar.getViewTreeObserver().isAlive()) {
                this.bar.getViewTreeObserver().removeOnPreDrawListener(this);
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (SystemClock.uptimeMillis() < this.nextCheck) {
                return true;
            }
            schedule();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            stop();
        }
    }
}
