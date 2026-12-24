package dev.nonlog.colorosnative.panels;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.function.UnaryOperator;

final class HomeStatusBattery extends FrameLayout implements ViewTreeObserver.OnPreDrawListener {
    private static final Rect EMPTY_CLIP_RECT = new Rect();
    private final BatteryAccessibility accessibility;
    private String adjacentSlot;
    private final Runnable applyGap;
    private final Space attributionSpace;
    private final View bar;
    private final ShadeBattery battery;
    private final RectF bounds;
    private final ChargingIndicator chargingIndicator;
    private final Runnable checkIcons;
    private final Method contentOffset;
    private final Method currentIcon;
    private EndPadding endPadding;
    private int extraWidth;
    private boolean failed;
    private final BatteryFrameSize frameSize;
    private final View icon;
    private final View.OnLayoutChangeListener iconLayout;
    private ViewGroup icons;
    private final boolean keyguard;
    private int lastForeground;
    private boolean mobileAdjacent;
    private final ContentObserver observer;
    private final View oldStyle;
    private final LinearLayout original;
    private boolean pendingGap;
    private final PanelRuntime r;
    private boolean ready;
    private boolean receiverRegistered;
    private int requiredExtraWidth;
    private ContentResolver settings;
    private StatusBarBatteryTint statusTint;
    private final Method tintColor;
    private final BroadcastReceiver users;

    static float artworkLeft(float f, boolean z, boolean z2, float f2) {
        return f;
    }

    static int cellInset(boolean z, boolean z2, float f) {
        return z ? 0 : -1;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        if (this.ready) {
            if (view == this.original) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        if (view == this.original) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    void neighbour(String str, boolean z) {
        boolean zEquals = Objects.equals(this.adjacentSlot, str);
        boolean z2 = this.mobileAdjacent;
        this.adjacentSlot = str;
        this.mobileAdjacent = z;
        scheduleGap();
        if (zEquals && z2 == z) {
            return;
        }
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.original.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.original.measure(i, i2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.battery.view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        setMeasuredDimension(resolveSize(AospPanelsBridge.measureStatusBatterySlotWidth(this, this.original, this.battery.view, this.adjacentSlot, this.mobileAdjacent, this.keyguard, this.failed), i), this.original.getMeasuredHeight());
    }

    public void applyPostedGap() {
        this.pendingGap = false;
        applyIconGap(this.ready);
    }

    public /* synthetic */ void lambda$new$0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws Throwable {
        this.checkIcons.run();
    }

    public void refreshIcons() {
        if (this.icons != null) {
            this.r.homeBattery.updateNeighbour(this.icons, this);
        }
    }

    static boolean hasOwners(PanelRuntime panelRuntime, LinearLayout linearLayout) throws ReflectiveOperationException {
        String[] strArr = {"androidx.lifecycle.ViewTreeLifecycleOwner", "androidx.savedstate.ViewTreeSavedStateRegistryOwner"};
        for (int i = 0; i < 2; i++) {
            if (panelRuntime.type(strArr[i]).getMethod("get", View.class).invoke(null, linearLayout) == null) {
                return false;
            }
        }
        return true;
    }

    static void install(PanelRuntime panelRuntime, LinearLayout linearLayout, View view, boolean z) throws Throwable {
        ViewParent parent = linearLayout.getParent();
        if (!(parent instanceof LinearLayout)) {
            throw new IllegalStateException("Unexpected battery parent");
        }
        LinearLayout linearLayout2 = (LinearLayout) parent;
        HomeStatusBattery homeStatusBattery = new HomeStatusBattery(panelRuntime, linearLayout, view, z);
        int iIndexOfChild = linearLayout2.indexOfChild(linearLayout);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        linearLayout2.removeViewAt(iIndexOfChild);
        try {
            homeStatusBattery.addView(linearLayout, 0, new FrameLayout.LayoutParams(-2, -1));
            linearLayout2.setClipChildren(false);
            linearLayout2.setClipToPadding(false);
            linearLayout2.addView(homeStatusBattery, iIndexOfChild, layoutParams);
        } catch (Throwable th) {
            if (homeStatusBattery.getParent() == linearLayout2) {
                linearLayout2.removeView(homeStatusBattery);
            }
            if (linearLayout.getParent() == homeStatusBattery) {
                homeStatusBattery.removeView(linearLayout);
            }
            linearLayout2.addView(linearLayout, iIndexOfChild, layoutParams);
            throw th;
        }
    }

    private HomeStatusBattery(PanelRuntime panelRuntime, LinearLayout linearLayout, View view, boolean z) throws Throwable {
        super(linearLayout.getContext());
        this.adjacentSlot = "unknown";
        this.applyGap = new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                applyPostedGap();
            }
        };
        this.checkIcons = new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                refreshIcons();
            }
        };
        this.iconLayout = new View.OnLayoutChangeListener() {
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                try { lambda$new$0(view2, i, i2, i3, i4, i5, i6, i7, i8); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        };
        this.bounds = new RectF();
        this.users = new BroadcastReceiver() {
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                HomeStatusBattery.this.observeUser();
            }
        };
        this.r = panelRuntime;
        this.bar = view;
        this.original = linearLayout;
        this.keyguard = z;
        Context context = getContext();
        this.icon = linearLayout.requireViewById(context.getResources().getIdentifier("battery_icon_view", "id", "com.android.systemui"));
        this.oldStyle = linearLayout.requireViewById(context.getResources().getIdentifier("battery_content", "id", "com.android.systemui"));
        int identifier = context.getResources().getIdentifier("battery_charge_icon", "id", "com.android.systemui");
        this.chargingIndicator = new ChargingIndicator(identifier == 0 ? null : linearLayout.findViewById(identifier));
        Method method = Reflect.method(linearLayout.getClass(), "getBatteryIcon", new Class[0]);
        this.currentIcon = method;
        this.tintColor = Reflect.method(method.getReturnType(), "getTintColor", new Class[0]);
        this.contentOffset = Reflect.method(linearLayout.getClass(), "getTransXForCoord", new Class[0]);
        this.frameSize = BatteryFrameSize.read(panelRuntime);
        Space space = new Space(context);
        this.attributionSpace = space;
        space.setImportantForAccessibility(2);
        ShadeBattery shadeBattery = new ShadeBattery(panelRuntime, context, -1);
        this.battery = shadeBattery;
        shadeBattery.view.setImportantForAccessibility(4);
        this.accessibility = new BatteryAccessibility(linearLayout, new UnaryOperator() {
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                try { return lambda$new$1((CharSequence) obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        shadeBattery.view.setPivotX(0.0f);
        shadeBattery.view.setPivotY(0.0f);
        shadeBattery.view.setLayerType(2, null);
        setClipChildren(false);
        setClipToPadding(false);
        addView(shadeBattery.view, new FrameLayout.LayoutParams(-2, -2));
        this.observer = new ContentObserver(panelRuntime.main) {
            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                HomeStatusBattery.this.readStyle();
            }
        };
    }

    public /* synthetic */ CharSequence lambda$new$1(CharSequence charSequence) throws Throwable {
        return this.ready ? this.battery.completedDescription(charSequence) : charSequence;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.accessibility.attach();
        this.r.homeBattery.observeNeighbour(this, this.bar, this.keyguard);
        getViewTreeObserver().addOnPreDrawListener(this);
        if (!this.keyguard) {
            try {
                StatusBarBatteryTint statusBarBatteryTint = new StatusBarBatteryTint(this.r, this);
                this.statusTint = statusBarBatteryTint;
                statusBarBatteryTint.attach();
            } catch (Throwable th) {
                releaseTint();
                warn("tint", th);
            }
        }
        try {
            getContext().registerReceiver(this.users, new IntentFilter("android.intent.action.USER_SWITCHED"));
            this.receiverRegistered = true;
            observeUser();
        } catch (RuntimeException e) {
            warn("user", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.accessibility.detach();
        this.r.homeBattery.forgetNeighbour(this);
        removeCallbacks(this.applyGap);
        removeCallbacks(this.checkIcons);
        this.pendingGap = false;
        ViewGroup viewGroup = this.icons;
        if (viewGroup != null) {
            viewGroup.removeOnLayoutChangeListener(this.iconLayout);
            applyIconGap(false);
            this.icons = null;
            this.endPadding = null;
        }
        this.mobileAdjacent = false;
        if (getViewTreeObserver().isAlive()) {
            getViewTreeObserver().removeOnPreDrawListener(this);
        }
        if (this.receiverRegistered) {
            getContext().unregisterReceiver(this.users);
            this.receiverRegistered = false;
        }
        ContentResolver contentResolver = this.settings;
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.observer);
            this.settings = null;
        }
        releaseTint();
        setExtraWidth(0);
        this.chargingIndicator.setHidden(false);
        this.ready = false;
        super.onDetachedFromWindow();
    }

    private void warn(String str, Throwable th) {
        HomeBatteryHook homeBatteryHook = this.r.homeBattery;
        if (this.keyguard) {
            str = "keyguard " + str;
        }
        homeBatteryHook.warning(str, th);
    }

    private void releaseTint() {
        StatusBarBatteryTint statusBarBatteryTint = this.statusTint;
        if (statusBarBatteryTint == null) {
            return;
        }
        try {
            statusBarBatteryTint.detach();
        } catch (Exception e) {
            warn("tint detach", e);
        }
        this.statusTint = null;
    }

    public void observeUser() {
        ContentResolver contentResolver = this.settings;
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.observer);
            this.settings = null;
        }
        try {
            ContentResolver contentResolver2 = ((Context) Reflect.method(Context.class, "createContextAsUser", UserHandle.class, Integer.TYPE).invoke(getContext(), this.r.currentUser(), 0)).getContentResolver();
            contentResolver2.registerContentObserver(Settings.System.getUriFor("display_power_percent"), false, this.observer);
            this.settings = contentResolver2;
            readStyle();
        } catch (Throwable th) {
            warn("percentage", th);
        }
    }

    public void readStyle() {
        ContentResolver contentResolver = this.settings;
        if (contentResolver == null) {
            return;
        }
        try {
            this.battery.showDigits(CombinedStatusIcons.insidePercent(Settings.System.getInt(contentResolver, "display_power_percent", -1)));
        } catch (Exception e) {
            fallback(e);
        }
    }

    private void fallback(Throwable th) {
        if (this.lastForeground == 0) {
            this.failed = true;
            this.ready = false;
            scheduleGap();
            requestLayout();
            invalidate();
        }
        warn("display", th);
    }

    static int extraWidth(int i, int i2, float f) {
        return (int) Math.ceil(Math.max(0, i - i2) * f);
    }

    private boolean setExtraWidth(int i) {
        if (i == this.extraWidth) {
            return false;
        }
        this.extraWidth = i;
        if (i == 0) {
            this.original.removeView(this.attributionSpace);
        } else if (this.attributionSpace.getParent() == null) {
            this.original.addView(this.attributionSpace, Math.max(this.original.indexOfChild(this.icon), this.original.indexOfChild(this.oldStyle)) + 1, new LinearLayout.LayoutParams(i, 0));
        } else {
            ViewGroup.LayoutParams layoutParams = this.attributionSpace.getLayoutParams();
            layoutParams.width = i;
            this.attributionSpace.setLayoutParams(layoutParams);
        }
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean zUpdateBatteryArtwork = updateBatteryArtwork();
        if (this.ready != zUpdateBatteryArtwork) {
            this.ready = zUpdateBatteryArtwork;
            scheduleGap();
        }
        return !(setExtraWidth(this.ready ? this.requiredExtraWidth : 0) | this.chargingIndicator.setHidden(this.ready));
    }

    private boolean updateBatteryArtwork() {
        int iIntValue;
        if (!this.failed && this.original.getVisibility() != 8) {
            View view = this.icon.getVisibility() == 0 ? this.icon : this.oldStyle;
            try {
                Object objInvoke = this.currentIcon.invoke(this.original, Reflect.EMPTY_ARGS);
                if (objInvoke == null) {
                    iIntValue = this.lastForeground;
                    if (iIntValue == 0) {
                        iIntValue = -1;
                    }
                } else {
                    iIntValue = ((Integer) this.tintColor.invoke(objInvoke, Reflect.EMPTY_ARGS)).intValue();
                }
                StatusBarBatteryTint statusBarBatteryTint = this.statusTint;
                if (statusBarBatteryTint != null) {
                    iIntValue = statusBarBatteryTint.color(view, iIntValue);
                }
                int i = (-16777216) | iIntValue;
                if (i != this.lastForeground) {
                    this.battery.tint(i);
                    this.lastForeground = i;
                }
                View view2 = this.battery.view;
                if (view2.getWidth() > 0 && view2.getHeight() > 0) {
                    this.requiredExtraWidth = 0;
                    float targetAlpha = artworkAlpha(iIntValue, this.original.getAlpha(), view.getAlpha());
                    if (view2.getAlpha() != targetAlpha) {
                        view2.setAlpha(targetAlpha);
                    }
                    return AospPanelsBridge.positionStatusBatteryArtwork(this, view, view2, this.adjacentSlot, this.mobileAdjacent, this.keyguard);
                }
                return false;
            } catch (Exception e) {
                fallback(e);
            }
        }
        return false;
    }

    static final class ChargingIndicator {
        private Rect savedClip;
        private LinearLayout.LayoutParams savedLayout;
        private final View view;

        ChargingIndicator(View view) {
            this.view = view;
        }

        boolean setHidden(boolean z) {
            View view = this.view;
            if (view != null) {
                if (z != (this.savedLayout != null)) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
                            return false;
                        }
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        this.savedLayout = layoutParams2;
                        this.savedClip = this.view.getClipBounds();
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(layoutParams2);
                        layoutParams3.width = 0;
                        layoutParams3.weight = 0.0f;
                        layoutParams3.rightMargin = 0;
                        layoutParams3.leftMargin = 0;
                        layoutParams3.setMarginStart(0);
                        layoutParams3.setMarginEnd(0);
                        this.view.setClipBounds(EMPTY_CLIP_RECT);
                        this.view.setLayoutParams(layoutParams3);
                    } else {
                        view.setClipBounds(this.savedClip);
                        this.view.setLayoutParams(this.savedLayout);
                        this.savedLayout = null;
                        this.savedClip = null;
                    }
                    return true;
                }
            }
            return false;
        }
    }

    static float artworkAlpha(int i, float f, float f2) {
        return (Color.alpha(i) / 255.0f) * f * f2;
    }

    void watchIcons(ViewGroup viewGroup) {
        this.icons = viewGroup;
        this.endPadding = new EndPadding(viewGroup);
        viewGroup.addOnLayoutChangeListener(this.iconLayout);
        post(this.checkIcons);
    }

    private void scheduleGap() {
        if (this.icons == null || this.pendingGap) {
            return;
        }
        if (this.endPadding.needs(cellInset(this.ready, this.mobileAdjacent, getResources().getDisplayMetrics().density))) {
            this.pendingGap = true;
            post(this.applyGap);
        }
    }

    private void applyIconGap(boolean z) {
        if (this.icons == null) {
            return;
        }
        this.endPadding.set(cellInset(z, z, getResources().getDisplayMetrics().density));
    }

    static final class EndPadding {
        int base;
        int extra;
        final ViewGroup group;
        int last;

        EndPadding(ViewGroup viewGroup) {
            this.group = viewGroup;
            int paddingEnd = viewGroup.getPaddingEnd();
            this.last = paddingEnd;
            this.base = paddingEnd;
        }

        boolean needs(int i) {
            return (i == this.extra && this.group.getPaddingEnd() == this.last) ? false : true;
        }

        void set(int i) {
            int paddingEnd = this.group.getPaddingEnd();
            if (paddingEnd != this.last) {
                this.base = paddingEnd;
            }
            this.extra = i;
            int i2 = i >= 0 ? i : this.base;
            this.last = i2;
            if (paddingEnd != i2) {
                ViewGroup viewGroup = this.group;
                viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), this.group.getPaddingTop(), this.last, this.group.getPaddingBottom());
            }
        }
    }

    String spacingReport() {
        return this.icons == null ? "no icon container" : "slot=" + this.adjacentSlot + " replacement=" + this.ready + " base=" + this.endPadding.base + "px extra=" + this.endPadding.extra + "px actualEnd=" + this.icons.getPaddingEnd() + "px";
    }

    static int slotWidth(int i, float f) {
        return Math.max(0, i - Math.round(f * 2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getLayoutDirection() == 1 ? 0 : (i3 - i) - this.original.getMeasuredWidth();
        LinearLayout linearLayout = this.original;
        linearLayout.layout(measuredWidth, 0, linearLayout.getMeasuredWidth() + measuredWidth, this.original.getMeasuredHeight());
        this.battery.view.layout(0, 0, this.battery.view.getMeasuredWidth(), this.battery.view.getMeasuredHeight());
    }
}
