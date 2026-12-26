package dev.nonlog.colorosnative.panels;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.ContentObserver;
import android.graphics.Color;
import android.os.Looper;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import java.lang.reflect.Method;

final class CombinedStatusIcons implements View.OnAttachStateChangeListener {
    private Method addGroup;
    private ShadeBattery battery;
    private View batteryHost;
    private View chip;
    private Object controller;
    private Method getSlot;
    private ViewGroup icons;
    private String lastMobile = "unseen";
    private boolean listening;
    private Object manager;
    private final View percentFallback;
    private final ContentObserver percentObserver;
    private Object privacy;
    private final PanelRuntime r;
    private boolean registered;
    private Method removeGroup;
    private final LinearLayout row;
    private ContentResolver settings;

    static boolean insidePercent(int i) {
        return (i == 0 || i == 2) ? false : true;
    }

    public void completeDeferredDetach() {
        ViewGroup viewGroup = this.icons;
        if (viewGroup == null || !viewGroup.isAttachedToWindow()) {
            attached(false);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        AospPanelsBridge.scheduleDeferredStatusIconsDetach(this, this.r.main, this.icons);
    }

    CombinedStatusIcons(PanelRuntime panelRuntime, LinearLayout linearLayout, View view) {
        this.r = panelRuntime;
        this.row = linearLayout;
        this.percentFallback = view;
        this.percentObserver = new ContentObserver(panelRuntime.main) {
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                CombinedStatusIcons.this.updatePercent();
            }
        };
    }

    void bind(Object obj, int i) throws Exception {
        if (this.manager != null) {
            return;
        }
        Context context = this.row.getContext();
        Class<?> clsType = this.r.type("com.android.systemui.statusbar.phone.StatusIconContainer");
        Class<?> clsType2 = this.r.type("com.android.systemui.statusbar.phone.StatusBarLocation");
        this.getSlot = this.r.type("com.android.systemui.statusbar.StatusIconDisplayable").getMethod("getSlot", new Class[0]);
        Object obj2 = Reflect.get(obj, "tintedIconManagerFactory");
        Object obj3 = Reflect.get(obj, "statusBarIconController");
        this.icons = (ViewGroup) clsType.getConstructor(Context.class).newInstance(context);
        Reflect.method(clsType, "setShouldRestrictIcons", Boolean.TYPE).invoke(this.icons, false);
        Reflect.method(clsType, "setEnableAnimation", Boolean.TYPE).invoke(this.icons, false);
        Object objInvoke = Reflect.method(obj2.getClass(), "create", ViewGroup.class, clsType2).invoke(obj2, this.icons, clsType2.getField("QS").get(null));
        LinearLayout linearLayout = this.row;
        linearLayout.addView(this.icons, linearLayout.indexOfChild(this.percentFallback), params(24));
        this.manager = objInvoke;
        try {
            ShadeBattery shadeBattery = new ShadeBattery(this.r, context, i);
            this.battery = shadeBattery;
            View viewForHeader = QsBatteryView.forHeader(this.r, obj, shadeBattery.view);
            this.batteryHost = viewForHeader;
            LinearLayout linearLayout2 = this.row;
            linearLayout2.addView(viewForHeader, linearLayout2.indexOfChild(this.percentFallback), params(-2));
            this.percentFallback.setVisibility(8);
        } catch (Throwable th) {
            this.battery = null;
            this.r.combinedQs.layout.warn(th);
        }
        try {
            Class<?> clsType3 = this.r.type("com.android.systemui.privacy.OngoingPrivacyChip");
            View view = (View) clsType3.getConstructor(Context.class).newInstance(context);
            this.chip = view;
            view.setVisibility(8);
            Object objProvider = this.r.provider("headerPrivacyIconsControllerFactoryProvider");
            this.privacy = Reflect.method(objProvider.getClass(), "createHeaderPrivacyIconsController", clsType3, clsType).invoke(objProvider, this.chip, this.icons);
            this.row.addView(this.chip, params(28));
        } catch (Throwable th2) {
            this.privacy = null;
            this.r.combinedQs.layout.warn(th2);
        }
        this.icons.addOnLayoutChangeListener(this.iconsLayoutListener);
        updateSpacing();
        tint(i);
        observeGroup(obj3, this.r.type("com.android.systemui.statusbar.phone.ui.IconManager"));
    }

    void observeGroup(Object obj, Class<?> cls) throws ReflectiveOperationException {
        this.controller = obj;
        this.addGroup = Reflect.method(obj.getClass(), "addIconGroup", cls);
        this.removeGroup = Reflect.method(this.controller.getClass(), "removeIconGroup", cls);
        this.icons.addOnAttachStateChangeListener(this);
        if (this.icons.isAttachedToWindow()) {
            attached(true);
        }
    }

    boolean chipVisible() {
        View view;
        return this.listening && (view = this.chip) != null && view.isShown();
    }

    private static final int[] ATTR_TEXT_COLOR_PRIMARY_INVERSE = new int[]{android.R.attr.textColorPrimaryInverse};
    private int privacyMarginId = -1;
    private Method managerSetTintMethod;
    private Class<?> managerSetTintClass;

    private final View.OnLayoutChangeListener iconsLayoutListener = new View.OnLayoutChangeListener() {
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
            updateSpacing();
        }
    };

    void updateSpacing() {
        View view = this.batteryHost;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                int iRound = AospPanelsBridge.resolveQsBatteryMarginStartPx(this.icons);
                if (iRound != layoutParams2.getMarginStart()) {
                    layoutParams2.setMarginStart(iRound);
                    this.batteryHost.setLayoutParams(layoutParams2);
                }
            }
        }
        View view2 = this.chip;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                Resources resources = this.row.getResources();
                if (this.privacyMarginId < 0) {
                    this.privacyMarginId = resources.getIdentifier("qs_privacy_to_header_view_margin", "dimen", "com.android.systemui");
                }
                int iRound2 = this.privacyMarginId == 0 ? Math.round(resources.getDisplayMetrics().density * 4.0f) : resources.getDimensionPixelSize(this.privacyMarginId);
                if (iRound2 != layoutParams4.getMarginStart()) {
                    layoutParams4.setMarginStart(iRound2);
                    this.chip.setLayoutParams(layoutParams4);
                }
            }
        }
    }

    private LinearLayout.LayoutParams params(int i) {
        if (i >= 0) {
            i = Math.round(i * this.row.getResources().getDisplayMetrics().density);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, i);
        layoutParams.gravity = 16;
        return layoutParams;
    }

    void tint(int i) {
        if (this.manager == null) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = this.row.getContext().obtainStyledAttributes(ATTR_TEXT_COLOR_PRIMARY_INVERSE);
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, i);
                typedArrayObtainStyledAttributes.recycle();
                if (darkIntensity(color) == darkIntensity(i)) {
                    color = darkIntensity(i) == 0.0f ? -16777216 : -1;
                }
                Class<?> mgrCls = this.manager.getClass();
                if (this.managerSetTintClass != mgrCls) {
                    this.managerSetTintMethod = Reflect.method(mgrCls, "setTint", Integer.TYPE, Integer.TYPE);
                    this.managerSetTintClass = mgrCls;
                }
                this.managerSetTintMethod.invoke(this.manager, Integer.valueOf(i), Integer.valueOf(color));
                ShadeBattery shadeBattery = this.battery;
                if (shadeBattery != null) {
                    shadeBattery.tint(i);
                }
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            this.r.combinedQs.layout.warn(th2);
        }
    }

    static float darkIntensity(int i) {
        return Color.luminance(i) < 0.5f ? 1.0f : 0.0f;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        attached(true);
    }

    void dispose() {
        active(false);
        ViewGroup viewGroup = this.icons;
        if (viewGroup != null) {
            viewGroup.removeOnLayoutChangeListener(this.iconsLayoutListener);
            viewGroup.removeOnAttachStateChangeListener(this);
        }
        attached(false);
    }

    private void attached(boolean z) {
        if (!z) {
            releasePercent();
        }
        Object obj = this.manager;
        if (obj == null || z == this.registered) {
            return;
        }
        try {
            (z ? this.addGroup : this.removeGroup).invoke(this.controller, obj);
            this.registered = z;
            if (z) {
                bindUser();
            }
        } catch (Throwable th) {
            this.r.combinedQs.layout.warn(th);
        }
    }

    private void releasePercent() {
        ContentResolver contentResolver = this.settings;
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.percentObserver);
            this.settings = null;
        }
    }

    void bindUser() {
        releasePercent();
        if (this.battery == null || !this.registered) {
            return;
        }
        try {
            ContentResolver contentResolver = ((Context) Reflect.invoke(Reflect.method(Context.class, "createContextAsUser", UserHandle.class, Integer.TYPE), this.row.getContext(), this.r.currentUser(), 0)).getContentResolver();
            contentResolver.registerContentObserver(Settings.System.getUriFor("display_power_percent"), false, this.percentObserver);
            this.settings = contentResolver;
            updatePercent();
        } catch (Throwable th) {
            this.r.combinedQs.layout.warn(th);
        }
    }

    public void updatePercent() {
        ContentResolver contentResolver = this.settings;
        if (contentResolver == null || this.battery == null) {
            return;
        }
        try {
            int i = Settings.System.getInt(contentResolver, "display_power_percent", -1);
            this.battery.showDigits(insidePercent(i));
            int fallbackVis = i == 2 ? 0 : 8;
            if (this.percentFallback.getVisibility() != fallbackVis) {
                this.percentFallback.setVisibility(fallbackVis);
            }
        } catch (Throwable th) {
            this.r.combinedQs.layout.warn(th);
        }
    }

    void active(boolean z) {
        if (this.manager == null) {
            return;
        }
        if (z) {
            try {
                View view = this.batteryHost;
                if (view instanceof QsBatteryView) {
                    ((QsBatteryView) view).refreshSlot();
                }
                if (this.icons.isAttachedToWindow()) {
                    attached(true);
                }
                this.icons.requestLayout();
                this.icons.postOnAnimation(new Runnable() {
                    @Override // java.lang.Runnable
                    public final void run() {
                        sample();
                    }
                });
            } catch (Throwable th) {
                this.r.combinedQs.layout.warn(th);
                return;
            }
        }
        Object obj = this.privacy;
        if (obj == null || z == this.listening) {
            return;
        }
        if (z) {
            try { Reflect.call(obj, "onParentVisible"); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            try { Reflect.call(this.privacy, "startListening"); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
        } else {
            try { Reflect.call(obj, "stopListening"); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            try { Reflect.call(this.privacy, "onParentInvisible"); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
        }
        this.listening = z;
    }

    void sample() {
        ViewGroup viewGroup = this.icons;
        if (viewGroup == null || !viewGroup.isShown() || this.icons.getWidth() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.icons.getChildCount(); i++) {
            View childAt = this.icons.getChildAt(i);
            try {
                String str = (String) this.getSlot.invoke(childAt, Reflect.EMPTY_ARGS);
                if (HomeBatteryHook.mobileSlot(str)) {
                    if (sb.length() > 0) {
                        sb.append(',');
                    }
                    sb.append(str).append('=').append(childAt.getVisibility()).append('/').append(childAt.getWidth()).append('/').append(childAt.getAlpha());
                }
            } catch (IllegalArgumentException | ReflectiveOperationException unused) {
            }
        }
        this.lastMobile = sb.length() == 0 ? "no holder" : sb.toString();
    }

    String status() {
        if (Looper.myLooper() == this.r.main.getLooper()) {
            sample();
        }
        if (this.manager == null) {
            return "unbound";
        }
        return this.icons.getChildCount() + " mobile(last)=" + this.lastMobile + " battery=" + (this.battery == null ? "percent" : "shade-compose");
    }
}
