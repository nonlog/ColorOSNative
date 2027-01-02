package dev.nonlog.colorosnative.panels;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextClock;
import android.widget.TextView;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import java.lang.reflect.Method;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.function.Predicate;

final class ShadeDecor implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    private float addedMotion;
    private float appliedMotion;
    private boolean automatic;
    private final TextView battery;
    Object brightnessHapticProvider;
    Object brightnessHaptics;
    private boolean brightnessWritable;
    Object buttonFactory;
    Object buttonUpdate;
    ButtonColors buttonUpdateColors;
    private final TextClock clock;
    private boolean actionsBound;
    private Object clockGraph;
    private float clockScale;
    private final Context context;
    private final TextClock date;
    private boolean disposed;
    int dragStarts;
    boolean dragging;
    private final TextClock expandedClock;
    private ButtonColors fallbackColors;
    private int foreground;
    private float fraction;
    final FrameLayout frame;
    int hapticAccepted;
    int hapticRequests;
    final boolean hasAutomaticBrightness;
    private final LinearLayout header;
    private boolean headerBound;
    private final FrameLayout headerHost;
    private float headerTranslation;
    private final int horizontal;
    private int lastSharedHeight;
    private int lastSharedWidth;
    long lastTick;
    private final ShadeLayout layout;
    private boolean listening;
    private Locale locale;
    boolean lockedShade;
    int mirrorClears;
    private View movingContent;
    private boolean open;
    private int orientation;
    final int panelPaddingTop;
    private final int panelVerticalPadding;
    final BrightnessPreview preview;
    private ContentResolver resolver;
    private long retryBrightnessAt;
    private final PanelRuntime runtime;
    private final int selectedRadius;
    private int sideLeft;
    private int sideRight;
    Object slider;
    private final CombinedStatusIcons statusIcons;
    private int top;
    private final int unselectedRadius;
    private final int vertical;
    private final SplitShadeChrome.SharedHeader sharedHeader = new SplitShadeChrome.SharedHeader();
    private int lastReserve = -1;
    private boolean refreshInsets = true;
    private final SplitShadeChrome splitChrome = new SplitShadeChrome();
    private int lastPortraitInset = -1;
    private int lastSplitInset = -1;
    private final int[] hostOrigin = new int[2];
    final WeakHashMap<Object, Boolean> hapticTiles = new WeakHashMap<>();
    int brightnessBand = -1;
    private final Rect clockBounds = new Rect();
    private final Rect dateBounds = new Rect();
    private final Rect controlBounds = new Rect();
    private final Map<ImageButton, ButtonColors> buttons = new WeakHashMap();
    private final int[] location = new int[2];
    private int cachedHeaderHeight = -1;
    private int cachedHeaderLineMax = -1;
    private int cachedHeaderTop = Integer.MIN_VALUE;
    private float cachedHeaderDensity = -1.0f;
    private int cachedExpandedClockHeight = -1;
    private int cachedExpandedClockLine = -1;
    private int cachedExpandedClockTop = Integer.MIN_VALUE;
    private float cachedExpandedClockDensity = -1.0f;
    private int cachedExpandedHeight = -1;
    private int cachedExpandedHeightHdr = -1;
    private int cachedExpandedHeightClockH = -1;
    private int cachedExpandedHeightClockLine = -1;
    private int cachedExpandedHeightBatLine = -1;
    private int cachedExpandedHeightTop = Integer.MIN_VALUE;
    private float cachedExpandedHeightDensity = -1.0f;
    private boolean cachedExpandedHeightSplit = false;
    private int headerChildCountCache = -1;
    private float lastHeaderChildAlpha = Float.NaN;
    private NumberFormat percentFormat;
    private Locale percentFormatLocale;
    private int lastBatteryLevel = -1;
    private int lastBatteryScale = -1;
    private float cachedDateTextWidth = -1.0f;
    private CharSequence cachedDateText;
    private final ContentObserver observer = new ContentObserver(new Handler(Looper.getMainLooper())) {
        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            ShadeDecor.this.readMode();
        }
    };
    private final BroadcastReceiver changes = new BroadcastReceiver() {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                ShadeDecor.this.updateBattery(intent);
                return;
            }
            if (ShadeDecor.this.runtime != null) {
                ShadeDecor.this.preview.reset();
                if (ShadeDecor.this.statusIcons != null) {
                    ShadeDecor.this.statusIcons.bindUser();
                }
                ShadeDecor.this.layout.media.stop();
                if (ShadeDecor.this.open && !ShadeDecor.this.lockedShade) {
                    ShadeDecor.this.layout.media.start(ShadeDecor.this.context);
                }
                ShadeDecor.this.bindBrightness();
            }
        }
    };
    private int styledNightMode = -1;
    private boolean wasEditing = false;
    private long editExitStartMs = 0L;
    private float editExitAlpha = 1.0f;
    private WindowInsets lastInsetsObj = null;
    private int lastInsetsFrameW = -1;
    private int lastInsetsFrameTop = Integer.MIN_VALUE;
    private int lastInsetsFrameLeft = Integer.MIN_VALUE;
    private boolean lastInsetsSplit = false;
    private int lastHeaderPadStart = -1;
    private int lastHeaderPadEnd = -1;

    boolean splitLayout() {
        ShadeLayout shadeLayout = this.layout;
        return shadeLayout != null && shadeLayout.notificationScrim.splitFor(this.frame);
    }

    boolean orientationChangedTo(View view) {
        return this.orientation != view.getResources().getConfiguration().orientation;
    }

    public void checkOrientation() {
        int i = this.context.getResources().getConfiguration().orientation;
        if (this.orientation == i) {
            return;
        }
        this.orientation = i;
        this.refreshInsets = true;
        resetPlacement(true);
        updateHostHeight();
        this.frame.requestApplyInsets();
    }

    private void resetPlacement(boolean z) {
        resetContentMotion();
        this.headerTranslation = 0.0f;
        this.headerHost.setTranslationY(0.0f);
        this.headerHost.setScrollY(0);
        restoreSharedHeader();
        this.splitChrome.restore();
        ShadeLayout shadeLayout = this.layout;
        if (shadeLayout != null) {
            shadeLayout.resetGeometry(this, z);
        }
    }

    static final class ButtonColors {
        private final int activeBackground;
        private final int activeIcon;
        private final int inactiveBackground;
        private final int inactiveIcon;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof ButtonColors)) {
                return false;
            }
            ButtonColors buttonColors = (ButtonColors) obj;
            return this.activeBackground == buttonColors.activeBackground && this.activeIcon == buttonColors.activeIcon && this.inactiveBackground == buttonColors.inactiveBackground && this.inactiveIcon == buttonColors.inactiveIcon;
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{Integer.valueOf(this.activeBackground), Integer.valueOf(this.activeIcon), Integer.valueOf(this.inactiveBackground), Integer.valueOf(this.inactiveIcon)};
        }

        ButtonColors(int activeBackground, int activeIcon, int inactiveBackground, int inactiveIcon) {
            this.activeBackground = activeBackground;
            this.activeIcon = activeIcon;
            this.inactiveBackground = inactiveBackground;
            this.inactiveIcon = inactiveIcon;
        }

        public int activeBackground() {
            return this.activeBackground;
        }

        public int activeIcon() {
            return this.activeIcon;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.activeBackground, this.activeIcon, this.inactiveBackground, this.inactiveIcon);
        }

        public int inactiveBackground() {
            return this.inactiveBackground;
        }

        public int inactiveIcon() {
            return this.inactiveIcon;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), ButtonColors.class, "activeBackground;activeIcon;inactiveBackground;inactiveIcon");
        }
    }

    ShadeDecor(FrameLayout frameLayout, ShadeLayout shadeLayout, PanelRuntime panelRuntime) {
        this.clockScale = 2.57f;
        this.frame = frameLayout;
        this.preview = new BrightnessPreview(this, shadeLayout, panelRuntime);
        this.layout = shadeLayout;
        this.runtime = panelRuntime;
        Context context = frameLayout.getContext();
        this.context = context;
        this.headerHost = new FrameLayout(context);
        this.orientation = context.getResources().getConfiguration().orientation;
        this.panelPaddingTop = id("qs_panel_padding_top", "dimen");
        this.panelVerticalPadding = id("overlay_qs_layout_vertical_padding", "dimen");
        this.selectedRadius = buttonRadius("common_tile_default_active_icon_corner_radius", 16);
        this.unselectedRadius = buttonRadius("common_tile_default_inactive_icon_corner_radius", 24);
        this.horizontal = id("qs_tile_margin_horizontal", "dimen");
        this.vertical = id("qs_tile_margin_vertical", "dimen");
        int identifier = context.getResources().getIdentifier("config_automatic_brightness_available", "bool", "android");
        SensorManager sensorManager = (SensorManager) context.getSystemService(SensorManager.class);
        this.hasAutomaticBrightness = id("status_bar_qs_brightness_icon_auto", "drawable") != 0 && ((identifier != 0 && context.getResources().getBoolean(identifier)) || !(sensorManager == null || sensorManager.getDefaultSensor(5) == null));
        LinearLayout linearLayout = new LinearLayout(context) {
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration configuration) {
                super.onConfigurationChanged(configuration);
                ShadeDecor.this.checkOrientation();
                if (ShadeDecor.this.statusIcons != null) {
                    ShadeDecor.this.statusIcons.updateSpacing();
                }
            }
        };
        this.header = linearLayout;
        linearLayout.setGravity(16);
        TextClock textClockHeaderClock = headerClock(context);
        this.clock = textClockHeaderClock;
        TextClock textClockHeaderClock2 = headerClock(context);
        this.expandedClock = textClockHeaderClock2;
        textClockHeaderClock2.setGravity(8388627);
        textClockHeaderClock2.setSingleLine(true);
        textClockHeaderClock2.setIncludeFontPadding(false);
        textClockHeaderClock2.setVisibility(4);
        int iId = id("qqs_expand_clock_scale", "dimen");
        if (iId != 0) {
            TypedValue typedValue = new TypedValue();
            context.getResources().getValue(iId, typedValue, true);
            if (typedValue.type == 4 && typedValue.getFloat() >= 1.0f) {
                this.clockScale = typedValue.getFloat();
            }
        }
        textClockHeaderClock2.setTextSize(this.clockScale * 14.0f);
        TextClock textClock = headerDate(context);
        this.date = textClock;
        TextView textView = new TextView(context);
        this.battery = textView;
        TextView[] textViewArr = {textClockHeaderClock, textClock, textView};
        for (int i = 0; i < 3; i++) {
            TextView textView2 = textViewArr[i];
            textView2.setSingleLine(true);
            textView2.setTextSize(14.0f);
            textView2.setImportantForAccessibility(1);
            textView2.setGravity(16);
            textView2.setIncludeFontPadding(false);
        }
        this.date.setEllipsize(TextUtils.TruncateAt.END);
        this.header.addView(this.clock, new LinearLayout.LayoutParams(-2, -1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.setMarginStart(dp(10.0f));
        layoutParams.setMarginEnd(dp(8.0f));
        this.header.addView(this.date, layoutParams);
        this.header.addView(this.battery);
        this.statusIcons = panelRuntime == null ? null : new CombinedStatusIcons(panelRuntime, this.header, this.battery);
        this.header.setVisibility(4);
    }

    ImageButton createBrightnessButton(Context context) {
        if (this.fallbackColors == null) {
            style();
        }
        ImageButton imageButton = new ImageButton(context);
        int iId = id("status_bar_qs_brightness_icon_auto", "drawable");
        if (this.hasAutomaticBrightness) {
            int iId2 = id("status_bar_brightness_auto_mode_icon_alphabet", "drawable");
            if (iId2 == 0) {
                imageButton.setImageResource(iId);
            } else {
                imageButton.setImageDrawable(new LayerDrawable(new Drawable[]{this.context.getDrawable(iId), this.context.getDrawable(iId2)}));
            }
        }
        int iDp = dp(12.0f);
        imageButton.setPadding(iDp, iDp, iDp, iDp);
        imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                toggleMode(view);
            }
        });
        imageButton.setAccessibilityDelegate(new View.AccessibilityDelegate() {
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Switch");
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ShadeDecor.this.automatic);
            }
        });
        this.buttons.put(imageButton, null);
        try {
            imageButton.setContentDescription(this.runtime.text(PanelIds.string.automatic_brightness, Reflect.EMPTY_ARGS));
        } catch (RuntimeException unused) {
            int iId3 = id("state_button_brightness", "string");
            imageButton.setContentDescription(iId3 == 0 ? "Automatic brightness" : this.context.getText(iId3));
        }
        imageButton.setEnabled(this.brightnessWritable);
        imageButton.setAlpha(this.brightnessWritable ? 1.0f : 0.5f);
        paintButton(imageButton);
        return imageButton;
    }

    private int id(String str, String str2) {
        return this.context.getResources().getIdentifier(str, str2, this.context.getPackageName());
    }

    private int dp(float f) {
        return Math.round(f * this.context.getResources().getDisplayMetrics().density);
    }

    private int headerPadStart() {
        return AospPanelsBridge.resolveShadeHeaderSidePaddingPx(this.context, false, splitLayout());
    }

    private int headerPadEnd() {
        return AospPanelsBridge.resolveShadeHeaderSidePaddingPx(this.context, true, splitLayout());
    }

    private int buttonRadius(String str, int i) {
        int iId = id(str, "dimen");
        return Math.min(dp(24.0f), iId == 0 ? dp(i) : this.context.getResources().getDimensionPixelSize(iId));
    }

    boolean isTileGap(int i) {
        if (i != 0) {
            return i == this.horizontal || i == this.vertical;
        }
        return false;
    }

    int headerHeight() {
        float density = this.context.getResources().getDisplayMetrics().density;
        int lineMax = Math.max(this.clock.getLineHeight(), this.battery.getLineHeight());
        if (this.cachedHeaderHeight >= 0 && this.cachedHeaderTop == this.top
                && this.cachedHeaderLineMax == lineMax && this.cachedHeaderDensity == density) {
            return this.cachedHeaderHeight;
        }
        int iMax = Math.max(this.top, Math.round(36.0f * density));
        int iDp = Math.round(8.0f * density);
        int result = Math.max(iMax, lineMax + iDp) + iDp;
        this.cachedHeaderHeight = result;
        this.cachedHeaderTop = this.top;
        this.cachedHeaderLineMax = lineMax;
        this.cachedHeaderDensity = density;
        return result;
    }

    int gridHeaderHeight() {
        SplitShadeChrome.SharedHeader sharedHeader = this.sharedHeader;
        return (sharedHeader == null || !sharedHeader.placed()) ? headerHeight() : this.sharedHeader.reserve;
    }

    int expandedGridHeaderHeight(boolean z) {
        float offsetDp = 8.0f;
        if (z) {
            android.util.DisplayMetrics dm = this.context.getResources().getDisplayMetrics();
            float heightDp = dm.heightPixels / Math.max(1.0f, dm.density);
            offsetDp = heightDp <= 380.0f ? 12.0f : 2.0f;
        }
        return expandedSpacer(z ? gridHeaderHeight() : expandedHeight(), this.panelVerticalPadding == 0 ? 0 : this.context.getResources().getDimensionPixelSize(this.panelVerticalPadding), dp(offsetDp));
    }

    static int expandedSpacer(int i, int i2, int i3) {
        return Math.max(0, i - Math.min(i2, i3));
    }

    private void restoreSharedHeader() {
        if (this.sharedHeader.placed()) {
            this.sharedHeader.restore(this.header, this.headerHost);
            boolean rtl = this.frame.getLayoutDirection() == 1;
            int padLeft = (rtl ? headerPadEnd() : headerPadStart()) + this.sideLeft;
            int padRight = (rtl ? headerPadStart() : headerPadEnd()) + this.sideRight;
            this.header.setPadding(padLeft, 0, padRight, dp(8.0f));
            this.header.setLayoutParams(new FrameLayout.LayoutParams(-1, headerHeight(), 48));
            this.refreshInsets = true;
            this.lastReserve = -1;
            updateHostHeight();
            this.layout.measuredHeader(headerHeight(), expandedHeight());
        }
    }

    int expandedHeight() {
        return expandedHeight(headerHeight());
    }

    private int expandedClockHeight() {
        float density = this.context.getResources().getDisplayMetrics().density;
        int line = this.expandedClock.getLineHeight();
        if (this.cachedExpandedClockHeight >= 0 && this.cachedExpandedClockLine == line
                && this.cachedExpandedClockTop == this.top && this.cachedExpandedClockDensity == density) {
            return this.cachedExpandedClockHeight;
        }
        int result = Math.max(Math.round(44.0f * density), line + Math.round(6.0f * density));
        this.cachedExpandedClockHeight = result;
        this.cachedExpandedClockLine = line;
        this.cachedExpandedClockTop = this.top;
        this.cachedExpandedClockDensity = density;
        return result;
    }

    private int expandedHeight(int hdrH) {
        boolean isSplit = splitLayout();
        if (isSplit) {
            return hdrH;
        }
        float density = this.context.getResources().getDisplayMetrics().density;
        int clockLine = this.clock.getLineHeight();
        int batLine = this.battery.getLineHeight();
        int clockH = expandedClockHeight();
        if (this.cachedExpandedHeight >= 0 && this.cachedExpandedHeightHdr == hdrH
                && this.cachedExpandedHeightClockH == clockH
                && this.cachedExpandedHeightClockLine == clockLine
                && this.cachedExpandedHeightBatLine == batLine
                && this.cachedExpandedHeightTop == this.top
                && this.cachedExpandedHeightDensity == density
                && !this.cachedExpandedHeightSplit) {
            return this.cachedExpandedHeight;
        }
        int dateRowH = Math.max(Math.round(28.0f * density), Math.max(clockLine, batLine) + Math.round(12.0f * density));
        int result = Math.max(hdrH, this.top + clockH + dateRowH);
        this.cachedExpandedHeight = result;
        this.cachedExpandedHeightHdr = hdrH;
        this.cachedExpandedHeightClockH = clockH;
        this.cachedExpandedHeightClockLine = clockLine;
        this.cachedExpandedHeightBatLine = batLine;
        this.cachedExpandedHeightTop = this.top;
        this.cachedExpandedHeightDensity = density;
        this.cachedExpandedHeightSplit = false;
        return result;
    }

    void expansion(float f) {
        float fMax = Float.isFinite(f) ? Math.max(0.0f, Math.min(1.0f, f)) : 0.0f;
        if (this.fraction == fMax) {
            return;
        }
        this.fraction = fMax;
        updateHostHeight();
        this.frame.invalidate();
    }

    void headerTranslation(float f) {
        if ((this.layout != null && !this.open) || !Float.isFinite(f)) {
            f = 0.0f;
        }
        this.headerTranslation = f;
        if (this.layout == null) {
            syncHeaderTranslation();
        }
    }

    private int visibleHeaderHeight() {
        return this.sharedHeader.placed() ? this.sharedHeader.reserve : expandedHeight();
    }

    private void updateHostHeight() {
        ViewGroup.LayoutParams layoutParams = this.headerHost.getLayoutParams();
        int iVisibleHeaderHeight = visibleHeaderHeight();
        if (layoutParams == null || layoutParams.height == iVisibleHeaderHeight) {
            return;
        }
        layoutParams.height = iVisibleHeaderHeight;
        this.headerHost.setLayoutParams(layoutParams);
    }

    static float remainingTranslation(float f, float f2) {
        if (f < 0.0f) {
            return Math.min(0.0f, f - Math.min(0.0f, f2));
        }
        if (f > 0.0f) {
            return Math.max(0.0f, f - Math.max(0.0f, f2));
        }
        return 0.0f;
    }

    private void resetContentMotion() {
        View view = this.movingContent;
        if (view != null && this.addedMotion != 0.0f) {
            float translationY = view.getTranslationY();
            float f = this.appliedMotion;
            if (translationY == f) {
                this.movingContent.setTranslationY(f - this.addedMotion);
            }
        }
        this.movingContent = null;
        this.appliedMotion = 0.0f;
        this.addedMotion = 0.0f;
    }

    private float syncContentMotion() throws ReflectiveOperationException {
        View childAt = this.frame.getChildAt(0);
        if (childAt != this.movingContent) {
            resetContentMotion();
        }
        if (childAt == null || childAt == this.headerHost || this.runtime.settingsLaunch.isTracking(this.frame)) {
            resetContentMotion();
            syncHeaderTranslation();
            return Float.NaN;
        }
        float fContentTranslation = this.layout.contentTranslation();
        if (!Float.isFinite(fContentTranslation)) {
            resetContentMotion();
            syncHeaderTranslation();
            return Float.NaN;
        }
        if (fContentTranslation == 0.0f) {
            resetContentMotion();
            if (this.headerHost.getTranslationY() != 0.0f) {
                this.headerHost.setTranslationY(0.0f);
            }
            return 0.0f;
        }
        this.movingContent = childAt;
        float translationY = childAt.getTranslationY();
        if (translationY != this.appliedMotion) {
            this.addedMotion = 0.0f;
        }
        childAt.getLocationInWindow(this.hostOrigin);
        this.frame.getLocationInWindow(this.location);
        float translationY2 = ((this.hostOrigin[1] - this.location[1]) + this.frame.getTranslationY()) - this.addedMotion;
        Object parent = this.frame.getParent();
        if (parent instanceof View) {
            translationY2 += ((View) parent).getTranslationY();
        }
        float fRound = Math.round(remainingTranslation(fContentTranslation, translationY2));
        float f = (translationY - this.addedMotion) + fRound;
        this.appliedMotion = f;
        this.addedMotion = fRound;
        if (translationY != f) {
            childAt.setTranslationY(f);
        }
        if (this.headerHost.getTranslationY() != f) {
            this.headerHost.setTranslationY(f);
        }
        return fContentTranslation;
    }

    private void syncHeaderTranslation() {
        float targetTy = remainingTranslation(this.headerTranslation, this.frame.getTranslationY());
        if (this.headerHost.getTranslationY() != targetTy) {
            this.headerHost.setTranslationY(targetTy);
        }
    }

    void positionHeader(float f, float f2) {
        float f3;
        boolean isSplit = splitLayout();
        boolean zIsFinite = Float.isFinite(f);
        if (zIsFinite) {
            f3 = 1.0f;
        } else {
            f3 = isSplit ? 0.0f : this.fraction;
        }
        float density = this.context.getResources().getDisplayMetrics().density;
        float fChromeAlpha = LockscreenQsMotion.chromeAlpha(f) * this.editExitAlpha;
        if (fChromeAlpha <= 0.005f) {
            if (this.header.getVisibility() != 4) this.header.setVisibility(4);
            if (this.expandedClock.getVisibility() != 4) this.expandedClock.setVisibility(4);
            return;
        }
        int hdrH = headerHeight();
        int iExpandedHeight = expandedHeight(hdrH) - hdrH;
        if (this.header.getVisibility() != 0) this.header.setVisibility(0);
        PanelRuntime panelRuntime = this.runtime;
        if (panelRuntime != null && (!this.actionsBound || this.clockGraph != panelRuntime.graph)) {
            bindClockAction();
        }
        boolean z = this.open && fChromeAlpha > 0.0f && !this.preview.visible();
        clockTarget(this.clock, z && f3 < 0.20f);
        clockTarget(this.expandedClock, z && f3 >= 0.20f);
        if (!this.sharedHeader.placed() && this.header.getAlpha() != fChromeAlpha) {
            this.header.setAlpha(fChromeAlpha);
        }
        // Match AOSP Android 17 (marble) QQS <-> QS header cross-fade: snap header row cleanly between
        // QQS (Y=0) and Full QS (Y=iExpandedHeight) while date + right-side status/battery icons are
        // faded out in the mid-band (0.16..0.90) so the Brightness Slider never overlaps them mid-drag.
        // Scroll the whole header in step with the native spacer, independently of shade translation.
        int scrollY = !isSplit && f3 > 0.78f && this.layout != null ? this.layout.currentScrollValue() : 0;
        if (this.headerHost.getScrollY() != scrollY) this.headerHost.setScrollY(scrollY);
        float hdrShiftY = f3 < 0.55f ? 0.0f : iExpandedHeight;
        float hdrTy = hdrShiftY + (zIsFinite ? LockscreenQsMotion.offset(f, Math.round(72.0f * density), f2) : 0.0f);
        if (this.header.getTranslationY() != hdrTy) this.header.setTranslationY(hdrTy);
        float smallClockAlpha = Math.max(0.0f, 1.0f - (f3 / 0.18f));
        if (this.clock.getAlpha() != smallClockAlpha) this.clock.setAlpha(smallClockAlpha);
        int smallClockVis = smallClockAlpha <= 0.005f ? 4 : 0;
        if (this.clock.getVisibility() != smallClockVis) this.clock.setVisibility(smallClockVis);
        if (this.clock.getTranslationY() != -hdrShiftY) this.clock.setTranslationY(-hdrShiftY);
        int clockA11y = f3 < 0.20f ? 1 : 2;
        if (this.clock.getImportantForAccessibility() != clockA11y) this.clock.setImportantForAccessibility(clockA11y);
        float dateAlpha = f3 < 0.16f ? (1.0f - (f3 / 0.16f)) : Math.max(0.0f, (f3 - 0.90f) / 0.10f);
        if (this.date.getAlpha() != dateAlpha) this.date.setAlpha(dateAlpha);
        int dateVis = dateAlpha <= 0.005f ? 4 : 0;
        if (this.date.getVisibility() != dateVis) this.date.setVisibility(dateVis);
        if (dateAlpha != this.lastHeaderChildAlpha || this.header.getChildCount() != this.headerChildCountCache) {
            int childCount = this.header.getChildCount();
            for (int ci = 0; ci < childCount; ci++) {
                View hdrChild = this.header.getChildAt(ci);
                if (hdrChild != this.clock && hdrChild != this.date && hdrChild.getAlpha() != dateAlpha) {
                    hdrChild.setAlpha(dateAlpha);
                }
            }
            this.lastHeaderChildAlpha = dateAlpha;
            this.headerChildCountCache = childCount;
        }
        clockTarget(this.date, z && dateAlpha > 0.20f);
        int dateA11y = dateAlpha > 0.20f ? 1 : 2;
        if (this.date.getImportantForAccessibility() != dateA11y) this.date.setImportantForAccessibility(dateA11y);
        float dateTx = f3 < 0.55f ? 0.0f : ((this.header.getLayoutDirection() == 1 ? 1 : -1) * (this.clock.getWidth() + Math.round(10.0f * density)));
        if (this.date.getTranslationX() != dateTx) this.date.setTranslationX(dateTx);
        float bigClockProgress = Math.min(1.0f, Math.max(0.0f, (f3 - 0.78f) / 0.22f));
        int bigClockVis = bigClockProgress <= 0.005f ? 4 : 0;
        if (this.expandedClock.getVisibility() != bigClockVis) this.expandedClock.setVisibility(bigClockVis);
        int bigClockA11y = bigClockProgress > 0.20f ? 1 : 2;
        if (this.expandedClock.getImportantForAccessibility() != bigClockA11y) this.expandedClock.setImportantForAccessibility(bigClockA11y);
        float bigClockAlpha = fChromeAlpha * bigClockProgress;
        if (this.expandedClock.getAlpha() != bigClockAlpha) this.expandedClock.setAlpha(bigClockAlpha);
        float f4 = this.clockScale;
        float f5 = (((f4 - 1.0f) * (0.35f + 0.65f * bigClockProgress)) + 1.0f) / f4;
        float pivotX = this.frame.getLayoutDirection() == 1 ? this.expandedClock.getWidth() : 0.0f;
        if (this.expandedClock.getPivotX() != pivotX) this.expandedClock.setPivotX(pivotX);
        float pivotY = this.expandedClock.getHeight() / 2.0f;
        if (this.expandedClock.getPivotY() != pivotY) this.expandedClock.setPivotY(pivotY);
        if (this.expandedClock.getScaleX() != f5) this.expandedClock.setScaleX(f5);
        if (this.expandedClock.getScaleY() != f5) this.expandedClock.setScaleY(f5);
        float bigClockTy = this.top + (zIsFinite ? LockscreenQsMotion.offset(f, dp(48.0f), f2) : 0.0f);
        if (this.expandedClock.getTranslationY() != bigClockTy) this.expandedClock.setTranslationY(bigClockTy);
    }

    void install() {
        style();
        int identifier = this.context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        this.top = identifier == 0 ? 0 : this.context.getResources().getDimensionPixelSize(identifier);
        int padStart = headerPadStart();
        int padEnd = headerPadEnd();
        this.header.setPaddingRelative(padStart, 0, padEnd, dp(8.0f));
        this.header.setLayoutParams(new FrameLayout.LayoutParams(-1, headerHeight(), 48));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, expandedClockHeight(), 8388659);
        layoutParams.setMarginStart(padStart);
        this.expandedClock.setLayoutParams(layoutParams);
        // A full-width AndroidView above the scene masks the top of the scroll viewport in Compose.
        // Keep the header beside the ComposeView so empty space passes touches through to QS.
        this.headerHost.setClipChildren(false);
        this.headerHost.setClipToPadding(false);
        this.headerHost.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        this.headerHost.addView(this.header);
        this.headerHost.addView(this.expandedClock);
        this.frame.addView(this.headerHost, new FrameLayout.LayoutParams(-1, visibleHeaderHeight(), 48));
        this.frame.addOnAttachStateChangeListener(this);
        if (this.frame.isAttachedToWindow()) {
            onViewAttachedToWindow(this.frame);
        }
    }

    FrameLayout headerHost() {
        return this.headerHost;
    }

    private void style() {
        Locale locale = this.context.getResources().getConfiguration().getLocales().get(0);
        this.locale = locale;
        this.clock.setFormat12Hour(DateFormat.getBestDateTimePattern(locale, "hm"));
        this.clock.setFormat24Hour(DateFormat.getBestDateTimePattern(this.locale, "Hm"));
        this.expandedClock.setFormat12Hour(this.clock.getFormat12Hour());
        this.expandedClock.setFormat24Hour(this.clock.getFormat24Hour());
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(this.locale, "MMMEd");
        this.date.setFormat12Hour(bestDateTimePattern);
        this.date.setFormat24Hour(bestDateTimePattern);
        int i = this.context.getResources().getConfiguration().uiMode & 48;
        this.styledNightMode = i;
        boolean z = i == 32;
        this.foreground = this.context.getColor(z ? android.R.color.system_neutral1_100 : android.R.color.system_neutral1_900);
        this.fallbackColors = systemButtonColors(z);
        TextView[] textViewArr = {this.clock, this.date, this.battery};
        for (int i2 = 0; i2 < 3; i2++) {
            textViewArr[i2].setTextColor(this.foreground);
        }
        this.expandedClock.setTextColor(this.foreground);
        AospPanelsBridge.styleShadeHeaderViews(this.clock, this.expandedClock, this.date, this.battery, this.locale);
        this.buttons.keySet().forEach(this::paintButton);
        CombinedStatusIcons combinedStatusIcons = this.statusIcons;
        if (combinedStatusIcons != null) {
            combinedStatusIcons.tint(this.foreground);
        }
    }

    void bindHeader(Object obj) {
        CombinedStatusIcons combinedStatusIcons;
        if (this.headerBound || (combinedStatusIcons = this.statusIcons) == null) {
            return;
        }
        try {
            combinedStatusIcons.bind(obj, this.foreground);
            this.headerBound = true;
            this.statusIcons.active(this.listening);
        } catch (Throwable th) {
            this.layout.warn(th);
        }
    }

    private TextClock headerDate(Context context) {
        return new TextClock(context) {
            @Override // android.widget.TextView, android.view.View
            public CharSequence getAccessibilityClassName() {
                return isClickable() ? Button.class.getName() : super.getAccessibilityClassName();
            }

            @Override // android.widget.TextView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                if (motionEvent != null && motionEvent.getActionMasked() == 0) {
                    int maxHitX = ShadeDecor.this.dateTextHitWidth(this);
                    if (getLayoutDirection() == 1) {
                        if (motionEvent.getX() < getWidth() - maxHitX) {
                            return false;
                        }
                    } else if (motionEvent.getX() > maxHitX) {
                        return false;
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
        };
    }

    int dateTextHitWidth(TextView textView) {
        CharSequence text = textView.getText();
        if (text != this.cachedDateText || this.cachedDateTextWidth < 0.0f) {
            this.cachedDateText = text;
            this.cachedDateTextWidth = (text == null || text.length() == 0) ? 0.0f : textView.getPaint().measureText(text, 0, text.length());
        }
        int target = Math.max(dp(48.0f), ((int) Math.ceil(this.cachedDateTextWidth)) + dp(16.0f));
        return textView.getWidth() > 0 ? Math.min(textView.getWidth(), target) : target;
    }

    private static TextClock headerClock(Context context) {
        return new TextClock(context) {
            @Override // android.widget.TextView, android.view.View
            public CharSequence getAccessibilityClassName() {
                return isClickable() ? Button.class.getName() : super.getAccessibilityClassName();
            }
        };
    }

    private void bindClockAction() {
        View.OnClickListener onClickListener = null;
        Object obj = this.runtime.graph;
        if (obj == null) {
            try {
                this.runtime.provider("activityStarterImplProvider");
                obj = this.runtime.graph;
            } catch (Throwable unused) {
            }
        }
        this.actionsBound = true;
        this.clockGraph = obj;
        if (obj != null) {
            try {
                final Object objProvider = this.runtime.provider("clockInteractorProvider");
                final Method method = Reflect.method(objProvider.getClass(), "launchClockActivity", new Class[0]);
                onClickListener = new View.OnClickListener() {
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        try { lambda$bindClockAction$0(method, objProvider, view); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                    }
                };
            } catch (Throwable th) {
                this.layout.warn(th);
                onClickListener = null;
            }
        }
        if (onClickListener == null) {
            onClickListener = new View.OnClickListener() {
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    launchClockFallback(view);
                }
            };
        }
        View.OnClickListener dateClickListener = new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                launchCalendarActivity(view);
            }
        };
        this.clock.setOnClickListener(onClickListener);
        this.expandedClock.setOnClickListener(onClickListener);
        this.date.setOnClickListener(dateClickListener);
    }

    private Intent resolveCalendarIntent() {
        PackageManager pm = this.context.getPackageManager();
        long nowMs = System.currentTimeMillis();
        Uri todayUri = Uri.parse("content://com.android.calendar/time/" + nowMs);
        Intent categoryCal = new Intent(Intent.ACTION_MAIN)
                .addCategory(Intent.CATEGORY_APP_CALENDAR)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ResolveInfo defaultCal = pm.resolveActivity(categoryCal, PackageManager.MATCH_DEFAULT_ONLY);
        if (defaultCal == null || defaultCal.activityInfo == null) {
            defaultCal = pm.resolveActivity(categoryCal, 0);
        }
        String calPkg = (defaultCal != null && defaultCal.activityInfo != null) ? defaultCal.activityInfo.packageName : null;
        if (calPkg == null || "android".equals(calPkg)) {
            String[] knownPackages = {
                "com.coloros.calendar",
                "com.oplus.calendar",
                "com.google.android.calendar",
                "com.android.calendar",
                "org.fossify.calendar"
            };
            for (String candidate : knownPackages) {
                if (pm.getLaunchIntentForPackage(candidate) != null) {
                    calPkg = candidate;
                    break;
                }
            }
        }
        if (calPkg != null && !"android".equals(calPkg)) {
            Intent viewToday = new Intent(Intent.ACTION_VIEW, todayUri)
                    .setPackage(calPkg)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            if (pm.resolveActivity(viewToday, 0) != null) {
                return viewToday;
            }
            Intent launchPkg = pm.getLaunchIntentForPackage(calPkg);
            if (launchPkg != null) {
                return launchPkg.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            }
        }
        if (defaultCal != null && defaultCal.activityInfo != null) {
            return categoryCal.setClassName(defaultCal.activityInfo.packageName, defaultCal.activityInfo.name);
        }
        return new Intent(Intent.ACTION_VIEW, todayUri)
                .setType("time/epoch")
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
    }

    private void collapseShadeAndStartExternalIntent(Intent intent) {
        try {
            Object starter = this.runtime.provider("activityStarterImplProvider");
            if (this.runtime.locked() || !this.layout.active()) {
                Method postStart = Reflect.method(starter.getClass(), "postStartActivityDismissingKeyguard", Intent.class, Integer.TYPE);
                Reflect.invoke(postStart, starter, intent, 0);
                return;
            }
            if (this.layout.sceneFraction() >= 0.80f) {
                AospPanelsBridge.setFullQsExitActive(true);
            }
            AospPanelsBridge.notifyQsDialogActivityLaunch();
            try {
                Object shadeCtrl = this.runtime.provider("shadeControllerImplProvider");
                Method collapse = Reflect.method(shadeCtrl.getClass(), "animateCollapseShade", Float.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
                Reflect.invoke(collapse, shadeCtrl, Float.valueOf(1.0f), 2, true, false);
            } catch (Throwable unused) {
                collapsePanelsFallback();
            }
            Method start = Reflect.method(starter.getClass(), "startActivity", Intent.class, Boolean.TYPE);
            Reflect.invoke(start, starter, intent, false);
            return;
        } catch (Throwable th) {
            this.layout.warn(th);
        }
        try {
            if (this.layout.sceneFraction() >= 0.80f) {
                AospPanelsBridge.setFullQsExitActive(true);
            }
            AospPanelsBridge.notifyQsDialogActivityLaunch();
            collapsePanelsFallback();
            this.context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } catch (Throwable th2) {
            this.layout.warn(th2);
        }
    }

    private void collapsePanelsFallback() {
        try {
            Object sbm = this.context.getSystemService("statusbar");
            if (sbm != null) {
                Method m = Reflect.method(sbm.getClass(), "collapsePanels", new Class[0]);
                Reflect.invoke(m, sbm, Reflect.EMPTY_ARGS);
            }
        } catch (Throwable unused) {
        }
    }

    private void launchClockFallback(View view) {
        if (!this.open || this.disposed || !view.isShown() || !view.isClickable() || this.preview.visible()) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SHOW_ALARMS").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PackageManager pm = this.context.getPackageManager();
        if (pm.resolveActivity(intent, 0) == null) {
            String[] pkgs = {"com.oneplus.deskclock", "com.coloros.alarmclock", "com.google.android.deskclock", "com.android.deskclock"};
            for (String p : pkgs) {
                Intent launch = pm.getLaunchIntentForPackage(p);
                if (launch != null) {
                    intent = launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    break;
                }
            }
        }
        collapseShadeAndStartExternalIntent(intent);
    }

    private void launchCalendarActivity(View view) {
        if (!this.open || this.disposed || !view.isShown() || !view.isClickable() || this.preview.visible()) {
            return;
        }
        collapseShadeAndStartExternalIntent(resolveCalendarIntent());
    }

    public /* synthetic */ void lambda$bindClockAction$0(Method method, Object obj, View view) throws Throwable {
        if (this.open && !this.disposed && view.isShown() && view.isClickable() && !this.preview.visible()) {
            try {
                Reflect.invoke(method, obj, Reflect.EMPTY_ARGS);
            } catch (Throwable th) {
                this.layout.warn(th);
            }
        }
    }

    private static void clockTarget(TextClock textClock, boolean z) {
        boolean z2 = z && textClock.hasOnClickListeners();
        if (textClock.isClickable() != z2) {
            textClock.setClickable(z2);
        }
        if (textClock.isFocusable() != z2) {
            textClock.setFocusable(z2);
        }
    }

    boolean hitClock(float f, float f2) {
        TextClock textClock = this.expandedClock.isClickable() ? this.expandedClock : this.clock;
        if (!this.open || !textClock.isClickable() || !textClock.isShown() || !textClock.getGlobalVisibleRect(this.clockBounds)) {
            return false;
        }
        textClock.getRootView().getLocationInWindow(this.location);
        return this.clockBounds.contains((int) Math.floor(f - this.location[0]), (int) Math.floor(f2 - this.location[1]));
    }

    boolean hitDate(float f, float f2) {
        if (!this.open || !this.date.isClickable() || !this.date.isShown() || !this.date.getGlobalVisibleRect(this.dateBounds)) {
            return false;
        }
        int hitW = dateTextHitWidth(this.date);
        if (this.date.getLayoutDirection() == 1) {
            this.dateBounds.left = Math.max(this.dateBounds.left, this.dateBounds.right - hitW);
        } else {
            this.dateBounds.right = Math.min(this.dateBounds.right, this.dateBounds.left + hitW);
        }
        this.date.getRootView().getLocationInWindow(this.location);
        return this.dateBounds.contains((int) Math.floor(f - this.location[0]), (int) Math.floor(f2 - this.location[1]));
    }

    boolean hitControl(float f, float f2) {
        boolean z;
        int[] iArr = this.location;
        Rect rect = this.controlBounds;
        Iterator<ImageButton> it = this.buttons.keySet().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            ImageButton next = it.next();
            if (next.isShown() && next.getLocalVisibleRect(rect)) {
                next.getLocationInWindow(iArr);
                z = true;
                if (rect.contains((int) Math.floor(f - iArr[0]), (int) Math.floor(f2 - iArr[1]))) {
                    break;
                }
            }
        }
        return z;
    }

    void feedback(int i) {
        this.hapticRequests++;
        if (this.frame.performHapticFeedback(i)) {
            this.hapticAccepted++;
        }
    }

    String report() {
        StringBuilder sb = new StringBuilder("QS layout: headerScrollY=");
        StringBuilder sbAppend = sb.append(this.headerHost.getScrollY()).append(" split=").append(splitLayout()).append(" lastSplitHeader=").append(this.lastSharedWidth).append("x").append(this.lastSharedHeight).append(" oosIconsHidden=").append(this.splitChrome.suppressed()).append(" inset(portrait/split)=").append(this.lastPortraitInset).append("/").append(this.lastSplitInset).append(" headerY=").append(this.headerTranslation).append(" header=").append(this.header.getHeight()).append("px mode=").append(this.hasAutomaticBrightness ? "supported" : "unavailable").append(" iconGroup=");
        CombinedStatusIcons combinedStatusIcons = this.statusIcons;
        return sbAppend.append(combinedStatusIcons == null ? "none" : combinedStatusIcons.status()).append(" brightnessInSlider=").append(this.buttons.keySet().stream().anyMatch(new Predicate() {
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((ImageButton) obj).isAttachedToWindow();
            }
        })).append(" brightnessObserver=").append(this.resolver != null).append(" inlineDragStarts=").append(this.dragStarts).append(" previews=").append(this.preview.shown).append(" previewActive=").append(this.preview.visible()).append(" mirrorClears=").append(this.mirrorClears).append(" hapticsAccepted/requests=").append(this.hapticAccepted).append("/").append(this.hapticRequests).toString();
    }

    void setOpen(boolean z, boolean z2) {
        boolean z3 = this.open;
        if (z3 == z && this.lockedShade == z2) {
            return;
        }
        boolean z4 = this.lockedShade != z2;
        boolean z5 = (!z || z3 || z2) ? false : true;
        ShadeLayout shadeLayout = this.layout;
        if (shadeLayout != null && z && !z2 && (!z3 || z4)) {
            shadeLayout.cards.beginPull();
        }
        this.lockedShade = z2;
        this.open = z;
        if (!z) {
            this.wasEditing = false;
            this.editExitStartMs = 0L;
            this.editExitAlpha = 1.0f;
        }
        AospPanelsBridge.updateSplitShadeActive(z && splitLayout());
        AospPanelsBridge.updateShadeDecorState(z, false);
        ShadeLayout shadeLayout2 = this.layout;
        if (shadeLayout2 != null && (!z || z2)) {
            shadeLayout2.touch.cancelGestures();
            this.layout.notificationScrim.endPull();
            if (!AospPanelsBridge.isLockscreenNotificationCardsEnabled()) {
                this.layout.cards.clear();
            }
        }
        if (z4 && z2) {
            this.preview.reset();
            ShadeLayout shadeLayout3 = this.layout;
            if (shadeLayout3 != null) {
                if (this.listening) {
                    shadeLayout3.media.start(this.context);
                }
                shadeLayout3.media.onShadeLocked();
            }
            unbindBrightness();
        } else if (z4 && z && this.listening) {
            ShadeLayout shadeLayout4 = this.layout;
            if (shadeLayout4 != null) {
                shadeLayout4.media.start(this.context);
            }
            bindBrightness();
        }
        if (z5 && this.layout != null && !this.preview.visible() && this.frame.isAttachedToWindow()) {
            try {
                if (!this.layout.isEditing()) {
                    float openScrimExp = (z2 && AospPanelsBridge.isLockscreenCenterClosing() && this.fraction < 0.05f)
                            ? 0.0f
                            : this.layout.shadeExpansion;
                    this.layout.notificationScrim.update(this.frame, openScrimExp, this.fraction);
                }
            } catch (Exception e) {
                this.layout.warn(e);
            }
        }
        if (this.frame.isAttachedToWindow()) {
            listen(this.open);
        }
        if (!z || z2) {
            restoreSharedHeader();
            this.splitChrome.restore();
        }
        if (z) {
            return;
        }
        resetPlacement(false);
        CombinedStatusIcons combinedStatusIcons = this.statusIcons;
        if (combinedStatusIcons != null) {
            combinedStatusIcons.sample();
        }
        this.brightnessBand = -1;
        this.dragging = false;
        this.preview.reset();
        this.header.setVisibility(4);
        this.expandedClock.setVisibility(4);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.frame.getViewTreeObserver().addOnPreDrawListener(this);
        if (this.layout != null) {
            this.frame.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$onViewAttachedToWindow$1(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        }
        listen(this.open);
    }

    public /* synthetic */ void lambda$onViewAttachedToWindow$1() throws Throwable {
        if (this.disposed || !this.frame.isAttachedToWindow()) {
            return;
        }
        try {
            this.layout.notificationScrim.attachLayer(this.frame);
        } catch (RuntimeException e) {
            this.layout.warn(e);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        resetPlacement(false);
        if (this.layout != null) {
            if (!AospPanelsBridge.isLockscreenNotificationCardsEnabled()) {
                this.layout.cards.clear();
            }
            this.layout.notificationScrim.release();
            if (!AospPanelsBridge.isPanelFeatureEnabled("media")) {
                this.layout.media.stop();
            }
        }
        this.preview.reset();
        if (this.frame.getViewTreeObserver().isAlive()) {
            this.frame.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        listen(false);
    }

    void dispose() {
        this.disposed = true;
        AospPanelsBridge.updateShadeDecorState(false, false);
        CombinedStatusIcons combinedStatusIcons = this.statusIcons;
        if (combinedStatusIcons != null) {
            combinedStatusIcons.dispose();
        }
        restoreSharedHeader();
        this.preview.reset();
        if (this.frame.isAttachedToWindow()) {
            onViewDetachedFromWindow(this.frame);
        }
        this.frame.removeOnAttachStateChangeListener(this);
        this.frame.removeView(this.headerHost);
        this.buttonFactory = null;
        this.buttonUpdate = null;
        this.buttonUpdateColors = null;
        this.buttons.clear();
        this.slider = null;
        this.hapticTiles.clear();
        this.brightnessHaptics = null;
        this.brightnessHapticProvider = null;
    }

    private void listen(boolean z) {
        if (this.listening == z) {
            return;
        }
        ShadeLayout shadeLayout = this.layout;
        if (shadeLayout != null && z && !this.lockedShade) {
            shadeLayout.media.start(this.context);
        }
        if (z) {
            style();
            CombinedStatusIcons combinedStatusIcons = this.statusIcons;
            if (combinedStatusIcons != null) {
                combinedStatusIcons.active(true);
            }
            IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            intentFilter.addAction("android.intent.action.USER_SWITCHED");
            Intent intentRegisterReceiver = this.context.registerReceiver(this.changes, intentFilter);
            this.listening = true;
            if (intentRegisterReceiver != null && "android.intent.action.BATTERY_CHANGED".equals(intentRegisterReceiver.getAction())) {
                updateBattery(intentRegisterReceiver);
            }
            bindBrightness();
            return;
        }
        this.listening = false;
        CombinedStatusIcons combinedStatusIcons2 = this.statusIcons;
        if (combinedStatusIcons2 != null) {
            combinedStatusIcons2.active(false);
        }
        this.context.unregisterReceiver(this.changes);
        unbindBrightness();
    }

    public void updateBattery(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", 0);
        if (intExtra == this.lastBatteryLevel && intExtra2 == this.lastBatteryScale &&
                Objects.equals(this.percentFormatLocale, this.locale)) {
            return;
        }
        this.lastBatteryLevel = intExtra;
        this.lastBatteryScale = intExtra2;
        if (intExtra < 0 || intExtra2 <= 0) {
            this.battery.setText("");
            return;
        }
        if (this.percentFormat == null || !Objects.equals(this.percentFormatLocale, this.locale)) {
            this.percentFormat = NumberFormat.getPercentInstance(this.locale);
            this.percentFormatLocale = this.locale;
        }
        this.battery.setText(this.percentFormat.format(((double) intExtra) / ((double) intExtra2)));
    }

    private void enableBrightness(boolean z) {
        this.brightnessWritable = z;
        for (ImageButton imageButton : this.buttons.keySet()) {
            imageButton.setEnabled(z);
            imageButton.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    private void unbindBrightness() {
        enableBrightness(false);
        ContentResolver contentResolver = this.resolver;
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.observer);
            this.resolver = null;
        }
    }

    public void bindBrightness() {
        Context context;
        this.retryBrightnessAt = SystemClock.uptimeMillis() + 2000;
        unbindBrightness();
        if (!this.hasAutomaticBrightness || this.lockedShade) {
            return;
        }
        try {
            try {
                context = (Context) Reflect.call(this.runtime.provider("provideUserTrackerProvider"), "getUserContext");
            } catch (IllegalStateException | ReflectiveOperationException unused) {
                context = (Context) Reflect.method(Context.class, "createContextAsUser", UserHandle.class, Integer.TYPE).invoke(this.context, (UserHandle) Reflect.method(UserHandle.class, "of", Integer.TYPE).invoke(null, Integer.valueOf(((Integer) Reflect.method(ActivityManager.class, "getCurrentUser", new Class[0]).invoke(null, Reflect.EMPTY_ARGS)).intValue())), 0);
            }
            UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
            if (userManager == null || !userManager.hasUserRestriction("no_config_brightness")) {
                ContentResolver contentResolver = context.getContentResolver();
                contentResolver.registerContentObserver(Settings.System.getUriFor("screen_brightness_mode"), false, this.observer);
                this.resolver = contentResolver;
                readMode();
                enableBrightness(true);
            }
        } catch (Throwable th) {
            this.layout.warn(th);
        }
    }

    public void readMode() {
        ContentResolver contentResolver = this.resolver;
        if (contentResolver == null) {
            return;
        }
        this.automatic = Settings.System.getInt(contentResolver, "screen_brightness_mode", 0) == 1;
        this.buttons.keySet().forEach(this::paintButton);
    }

    private ButtonColors systemButtonColors(boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            return new ButtonColors(this.context.getColor(z ? android.R.color.system_primary_dark : android.R.color.system_primary_light), this.context.getColor(z ? android.R.color.system_on_primary_dark : android.R.color.system_on_primary_light), this.context.getColor(z ? android.R.color.system_surface_container_high_dark : android.R.color.system_surface_container_high_light), this.context.getColor(z ? android.R.color.system_on_surface_dark : android.R.color.system_on_surface_light));
        }
        TypedValue typedValue = new TypedValue();
        this.context.getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true);
        return new ButtonColors(typedValue.data, z ? -16777216 : -1, this.context.getColor(z ? android.R.color.background_dark : android.R.color.background_light), this.foreground);
    }

    void setButtonColors(ImageButton imageButton, ButtonColors buttonColors) {
        if (Objects.equals(this.buttons.put(imageButton, buttonColors), buttonColors)) {
            return;
        }
        paintButton(imageButton);
    }

    private static final ColorStateList AUTO_BTN_RIPPLE_CSL = ColorStateList.valueOf(814254216);

    public void paintButton(ImageButton imageButton) {
        ButtonColors buttonColors = this.buttons.get(imageButton);
        if (buttonColors == null) {
            buttonColors = this.fallbackColors;
        }
        float radius = this.automatic ? this.selectedRadius : this.unselectedRadius;
        int bgColor = this.automatic ? buttonColors.activeBackground() : buttonColors.inactiveBackground();
        int iconColor = this.automatic ? buttonColors.activeIcon() : buttonColors.inactiveIcon();
        Drawable bg = imageButton.getBackground();
        if (bg instanceof RippleDrawable && ((RippleDrawable) bg).getNumberOfLayers() > 0 && ((RippleDrawable) bg).getDrawable(0) instanceof GradientDrawable) {
            GradientDrawable existing = (GradientDrawable) ((RippleDrawable) bg).getDrawable(0);
            existing.setCornerRadius(radius);
            existing.setColor(bgColor);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(radius);
            gradientDrawable.setColor(bgColor);
            imageButton.setBackground(new RippleDrawable(AUTO_BTN_RIPPLE_CSL, gradientDrawable, null));
        }
        if (imageButton.isSelected() != this.automatic) {
            imageButton.setSelected(this.automatic);
        }
        ColorStateList curTint = imageButton.getImageTintList();
        if (curTint == null || curTint.getDefaultColor() != iconColor) {
            imageButton.setImageTintList(ColorStateList.valueOf(iconColor));
        }
    }

    public void toggleMode(View view) {
        Object objProvider;
        if (this.lockedShade) {
            return;
        }
        PanelRuntime panelRuntime = this.runtime;
        if (panelRuntime == null || !panelRuntime.locked()) {
            bindBrightness();
            if (this.resolver == null) {
                return;
            }
            Method method = null;
            try {
                try {
                    objProvider = this.runtime.provider("autoBrightnessControllerProvider");
                    try {
                        method = Reflect.method(objProvider.getClass(), "setAutoBrightnessOn", Boolean.TYPE);
                    } catch (IllegalStateException | ReflectiveOperationException unused) {
                    }
                } catch (IllegalStateException | ReflectiveOperationException unused2) {
                    objProvider = null;
                }
                if (method != null) {
                    method.invoke(objProvider, Boolean.valueOf(!this.automatic));
                } else if (!Settings.System.putInt(this.resolver, "screen_brightness_mode", 1 ^ (this.automatic ? 1 : 0))) {
                    return;
                }
                view.performHapticFeedback(4);
            } catch (Throwable th) {
                this.layout.warn(th);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        CombinedStatusIcons combinedStatusIcons;
        if (this.preview.visible() && (!this.frame.hasWindowFocus() || this.runtime.locked())) {
            this.preview.reset();
        }
        if (this.disposed) {
            return true;
        }
        checkOrientation();
        if (!this.open || !this.frame.isShown() || (this.lockedShade && this.fraction <= 0.01f && this.layout.shadeExpansion <= 0.01f)) {
            AospPanelsBridge.updateShadeDecorState(false, false);
            AospPanelsBridge.driveLockscreenCardsWhenShadeClosed(this.frame);
            return true;
        }
        AospPanelsBridge.notifyCardsDrivenByShadeDecor();
        if ((this.context.getResources().getConfiguration().uiMode & 48) != this.styledNightMode) {
            style();
        }
        try {
            boolean zIsEditing = this.layout.isEditing();
            boolean isSplitNow = splitLayout();
            AospPanelsBridge.updateSplitShadeActive(isSplitNow);
            if (zIsEditing && this.wasEditing) {
                AospPanelsBridge.updateShadeDecorState(true, true);
                if (this.header.getVisibility() != 4) {
                    this.header.setVisibility(4);
                }
                if (this.expandedClock.getVisibility() != 4) {
                    this.expandedClock.setVisibility(4);
                }
                return true;
            }
            AospPanelsBridge.updateShadeDecorState(true, zIsEditing || (this.fraction >= 0.98f && !isSplitNow));
            boolean z = !(this.lockedShade || zIsEditing || this.preview.visible() || !isSplitNow);
            if (z) {
                this.sharedHeader.place(this.frame, this.header, this.headerHost, dp(16.0f));
            } else {
                restoreSharedHeader();
            }
            if (this.sharedHeader.placed() && this.lastReserve != this.sharedHeader.reserve) {
                this.lastReserve = this.sharedHeader.reserve;
                updateHostHeight();
                ShadeLayout shadeLayout = this.layout;
                int i = this.lastReserve;
                shadeLayout.measuredHeader(i, i);
            }
            this.splitChrome.showNativeHeader(this.frame, this.headerBound && this.sharedHeader.placed());
            this.splitChrome.syncPrivacy(this.sharedHeader.placed() && (combinedStatusIcons = this.statusIcons) != null && combinedStatusIcons.chipVisible());
            boolean closingLsCenter = this.lockedShade && AospPanelsBridge.isLockscreenCenterClosing() && this.fraction < 0.05f;
            boolean showLockedShadeScrim = this.lockedShade && !closingLsCenter && !zIsEditing && !this.preview.visible() && this.layout.shadeExpansion > 0.35f && this.fraction < 0.68f;
            if ((this.lockedShade && !showLockedShadeScrim) || zIsEditing || this.preview.visible()) {
                this.layout.notificationScrim.hide();
            } else {
                this.layout.notificationScrim.update(this.frame, this.layout.shadeExpansion, this.fraction);
            }
            boolean zEnabled = AospPanelsBridge.isNotificationCardsEnabled();
            this.layout.cards.setEnabled(zEnabled);
            if (((this.lockedShade || zIsEditing) && !AospPanelsBridge.isLockscreenNotificationCardsEnabled()) || this.preview.visible() || !zEnabled) {
                this.layout.cards.clear();
            } else if (!zIsEditing && !AospPanelsBridge.shouldSuppressNotificationStackDraw() && (this.fraction < 0.98f || isSplitNow)) {
                this.layout.cards.update(this.frame);
            }
            if (zIsEditing) {
                this.wasEditing = true;
                this.editExitStartMs = 0L;
                this.editExitAlpha = 0.0f;
                resetContentMotion();
                this.header.setVisibility(4);
                this.expandedClock.setVisibility(4);
                return true;
            }
            if (this.wasEditing) {
                this.wasEditing = false;
                this.editExitStartMs = SystemClock.uptimeMillis();
            }
            if (this.editExitStartMs > 0L) {
                long editElapsed = SystemClock.uptimeMillis() - this.editExitStartMs;
                if (editElapsed < 220L) {
                    this.editExitAlpha = 0.0f;
                    this.frame.postInvalidateOnAnimation();
                } else if (editElapsed < 360L) {
                    this.editExitAlpha = (editElapsed - 220L) / 140.0f;
                    this.frame.postInvalidateOnAnimation();
                } else {
                    this.editExitStartMs = 0L;
                    this.editExitAlpha = 1.0f;
                }
            } else {
                this.editExitAlpha = 1.0f;
            }
        } catch (Exception e) {
            this.layout.warn(e);
        }
        WindowInsets rootWindowInsets = this.frame.getRootWindowInsets();
        if (!this.sharedHeader.placed() && rootWindowInsets != null) {
            boolean curSplit = splitLayout();
            int curW = this.frame.getWidth();
            int curTop = this.frame.getTop();
            int curLeft = this.frame.getLeft();
            int padStartNow = headerPadStart();
            int padEndNow = headerPadEnd();
            if (this.refreshInsets || rootWindowInsets != this.lastInsetsObj || curW != this.lastInsetsFrameW || curTop != this.lastInsetsFrameTop || curLeft != this.lastInsetsFrameLeft || curSplit != this.lastInsetsSplit || padStartNow != this.lastHeaderPadStart || padEndNow != this.lastHeaderPadEnd) {
                this.lastInsetsObj = rootWindowInsets;
                this.lastInsetsFrameW = curW;
                this.lastInsetsFrameTop = curTop;
                this.lastInsetsFrameLeft = curLeft;
                this.lastInsetsSplit = curSplit;
                Insets insetsIgnoringVisibility = rootWindowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout());
                int iLayoutCoordinate = SplitShadeChrome.layoutCoordinate(this.frame, false);
                int iLayoutCoordinate2 = SplitShadeChrome.layoutCoordinate(this.frame, true);
                int iMax = Math.max(0, insetsIgnoringVisibility.top - Math.max(0, iLayoutCoordinate));
                int iMax2 = Math.max(0, insetsIgnoringVisibility.left - iLayoutCoordinate2);
                int iMax3 = Math.max(0, insetsIgnoringVisibility.right - ((this.frame.getRootView().getWidth() - iLayoutCoordinate2) - curW));
                if (curSplit) {
                    this.lastSplitInset = iMax;
                } else {
                    this.lastPortraitInset = iMax;
                }
                if (this.refreshInsets || iMax != this.top || iMax2 != this.sideLeft || iMax3 != this.sideRight || padStartNow != this.lastHeaderPadStart || padEndNow != this.lastHeaderPadEnd) {
                    this.refreshInsets = false;
                    this.top = iMax;
                    this.sideLeft = iMax2;
                    this.sideRight = iMax3;
                    this.lastHeaderPadStart = padStartNow;
                    this.lastHeaderPadEnd = padEndNow;
                    int hdrH = headerHeight();
                    int expH = expandedHeight(hdrH);
                    boolean rtl = this.frame.getLayoutDirection() == 1;
                    int padLeft = (rtl ? padEndNow : padStartNow) + iMax2;
                    int padRight = (rtl ? padStartNow : padEndNow) + iMax3;
                    this.header.setPadding(padLeft, 0, padRight, dp(8.0f));
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.header.getLayoutParams();
                    layoutParams.height = hdrH;
                    this.header.setLayoutParams(layoutParams);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.expandedClock.getLayoutParams();
                    if (rtl) {
                        iMax2 = iMax3;
                    }
                    layoutParams2.setMarginStart(padStartNow + iMax2);
                    layoutParams2.height = expandedClockHeight();
                    this.expandedClock.setLayoutParams(layoutParams2);
                    updateHostHeight();
                    this.layout.measuredHeader(hdrH, expH);
                }
            }
        }
        try {
            float cachedContentTranslation = Float.NaN;
            boolean computedContentTranslation = false;
            if (this.preview.visible() || splitLayout()) {
                resetContentMotion();
                if (this.headerHost.getTranslationY() != 0.0f) {
                    this.headerHost.setTranslationY(0.0f);
                }
            } else {
                cachedContentTranslation = syncContentMotion();
                computedContentTranslation = true;
            }
            if (this.frame.getAlpha() != 1.0f) {
                this.frame.setAlpha(1.0f);
            }
            float qsA = this.layout.qsAlpha();
            if (Math.abs(this.headerHost.getAlpha() - qsA) > 0.002f) {
                this.headerHost.setAlpha(qsA);
            }
            if (this.sharedHeader.placed()) {
                float sharedA = qsA * this.editExitAlpha;
                if (Math.abs(this.header.getAlpha() - sharedA) > 0.002f) {
                    this.header.setAlpha(sharedA);
                }
                this.lastSharedWidth = this.header.getWidth();
                this.lastSharedHeight = this.sharedHeader.height;
            }
            float fDirectLockProgress = (!this.lockedShade || this.preview.visible()) ? Float.NaN : this.layout.directLockProgress();
            float headerMotion = Float.isFinite(fDirectLockProgress)
                    ? (computedContentTranslation ? cachedContentTranslation : this.layout.contentTranslation())
                    : 0.0f;
            positionHeader(fDirectLockProgress, Float.isFinite(headerMotion) ? headerMotion : 0.0f);
            if (!this.lockedShade && !this.buttons.isEmpty() && this.resolver == null && this.listening && SystemClock.uptimeMillis() >= this.retryBrightnessAt) {
                bindBrightness();
            }
        } catch (Exception e2) {
            this.layout.warn(e2);
        }
        return true;
    }
}
