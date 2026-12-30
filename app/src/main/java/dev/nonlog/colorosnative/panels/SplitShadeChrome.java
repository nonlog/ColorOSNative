package dev.nonlog.colorosnative.panels;

import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.lang.reflect.Method;

final class SplitShadeChrome {
    private static int panelId = -1;
    private static int qsId = -1;
    private static int statusHeightId = -1;
    private View battery;
    private View header;
    private boolean hidBattery;
    private boolean hidIcons;
    private View carrierText;
    private boolean hidCarrierText;
    private boolean hidPrivacyGroup;
    private View icons;
    private long retryAfter;
    private View stockPrivacyGroup;

    static boolean narrow(int i, int i2) {
        return i > 0 && ((float) i) <= ((float) i2) * 0.7f;
    }

    SplitShadeChrome() {
    }

    static boolean landscape(View view) {
        return view.getResources().getConfiguration().orientation == 2;
    }

    static View qsSlot(View view) {
        if (qsId < 0) {
            qsId = view.getResources().getIdentifier("qs_frame", "id", "com.android.systemui");
        }
        int i = qsId;
        View view2 = view;
        while (view2 != null) {
            if (i != 0 && view2.getId() == i) {
                return view2;
            }
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        return view;
    }

    static boolean split(View view, boolean z) {
        if (!landscape(view)) {
            return false;
        }
        View rootView = view.getRootView();
        if (rootView.getWidth() <= rootView.getHeight()) {
            return false;
        }
        return z || narrow(view.getWidth(), rootView.getWidth()) || narrow(qsSlot(view).getWidth(), rootView.getWidth());
    }

    static int layoutCoordinate(View view, boolean z) {
        int left = 0;
        while (true) {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return left;
            }
            View view2 = (View) parent;
            left += z ? view.getLeft() : view.getTop();
            view = view2;
        }
    }

    static Insets safeInsets(WindowInsets windowInsets) {
        return windowInsets == null ? Insets.NONE : windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
    }

    static int barHeight(View view, WindowInsets windowInsets) {
        if (statusHeightId < 0) {
            statusHeightId = view.getResources().getIdentifier("status_bar_height", "dimen", "android");
        }
        int dimensionPixelSize = statusHeightId == 0 ? 0 : view.getResources().getDimensionPixelSize(statusHeightId);
        if (windowInsets == null) {
            return dimensionPixelSize;
        }
        int iMax = Math.max(dimensionPixelSize, windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top);
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        if (displayCutout == null || displayCutout.getSafeInsetTop() == 0) {
            return iMax;
        }
        Rect boundingRectTop = displayCutout.getBoundingRectTop();
        return Math.max(iMax, Math.max(displayCutout.getSafeInsetTop(), boundingRectTop.isEmpty() ? 0 : boundingRectTop.bottom + boundingRectTop.top));
    }

    static int bottomInset(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return 0;
        }
        int i = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        return windowInsets.getDisplayCutout() == null ? i : Math.max(i, windowInsets.getDisplayCutout().getSafeInsetBottom());
    }

    static final class PaneMargins {
        private ViewGroup.MarginLayoutParams adjusted;
        private int appliedBottom;
        private int appliedTop;
        private int baseBottom;
        private int baseTop;
        private View child;

        PaneMargins() {
        }

        void fit(View view, int i, int i2) {
            if (this.child != view) {
                restore();
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (this.adjusted != marginLayoutParams || marginLayoutParams.topMargin != this.appliedTop) {
                        this.baseTop = marginLayoutParams.topMargin;
                    }
                    if (this.adjusted != marginLayoutParams || marginLayoutParams.bottomMargin != this.appliedBottom) {
                        this.baseBottom = marginLayoutParams.bottomMargin;
                    }
                    this.adjusted = marginLayoutParams;
                    this.child = view;
                    int iLayoutCoordinate = SplitShadeChrome.layoutCoordinate(viewGroup, false);
                    this.appliedTop = Math.min(this.baseTop, Math.max(0, (i - iLayoutCoordinate) - viewGroup.getPaddingTop()));
                    this.appliedBottom = Math.min(this.baseBottom, Math.max(0, ((iLayoutCoordinate + viewGroup.getHeight()) - viewGroup.getPaddingBottom()) - i2));
                    if (this.appliedTop == marginLayoutParams.topMargin && this.appliedBottom == marginLayoutParams.bottomMargin) {
                        return;
                    }
                    marginLayoutParams.topMargin = this.appliedTop;
                    marginLayoutParams.bottomMargin = this.appliedBottom;
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }

        void restore() {
            View view = this.child;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = this.adjusted;
                if (layoutParams == marginLayoutParams) {
                    int i = marginLayoutParams.topMargin == this.appliedTop ? this.baseTop : this.adjusted.topMargin;
                    int i2 = this.adjusted.bottomMargin == this.appliedBottom ? this.baseBottom : this.adjusted.bottomMargin;
                    if (i != this.adjusted.topMargin || i2 != this.adjusted.bottomMargin) {
                        this.adjusted.topMargin = i;
                        this.adjusted.bottomMargin = i2;
                        this.child.setLayoutParams(this.adjusted);
                    }
                }
            }
            this.child = null;
            this.adjusted = null;
        }
    }

    static final class SharedHeader {
        int height;
        private final PaneMargins margins = new PaneMargins();
        private FrameLayout panel;
        int reserve;

        SharedHeader() {
        }

        boolean placed() {
            return this.panel != null;
        }

        void place(View view, View view2, FrameLayout frameLayout, int i) {
            if (this.panel == null) {
                if (frameLayout == null || view2.getParent() != frameLayout) {
                    return;
                }
                if (SplitShadeChrome.panelId < 0) {
                    SplitShadeChrome.panelId = view.getResources().getIdentifier("notification_panel", "id", "com.android.systemui");
                }
                View view3 = view;
                while (SplitShadeChrome.panelId != 0 && view3 != null) {
                    if (view3.getId() == SplitShadeChrome.panelId && (view3 instanceof FrameLayout)) {
                        FrameLayout frameLayout2 = (FrameLayout) view3;
                        if (!SplitShadeChrome.narrow(frameLayout2.getWidth(), view.getRootView().getWidth()) && frameLayout2.getWidth() > 0) {
                            this.panel = frameLayout2;
                            break;
                        }
                    }
                    Object parent = view3.getParent();
                    view3 = parent instanceof View ? (View) parent : null;
                }
                if (this.panel == null) {
                    return;
                }
                frameLayout.removeView(view2);
                this.panel.addView(view2, new FrameLayout.LayoutParams(-1, 0, 48));
            }
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            this.height = SplitShadeChrome.barHeight(view, rootWindowInsets);
            Insets insetsSafeInsets = SplitShadeChrome.safeInsets(rootWindowInsets);
            int iLayoutCoordinate = SplitShadeChrome.layoutCoordinate(this.panel, true);
            int iMax = Math.max(0, (view.getRootView().getWidth() - iLayoutCoordinate) - this.panel.getWidth());
            int iMax2 = Math.max(0, (insetsSafeInsets.left - iLayoutCoordinate) - this.panel.getPaddingLeft()) + i;
            int iMax3 = Math.max(0, (insetsSafeInsets.right - iMax) - this.panel.getPaddingRight()) + i;
            if (view2.getPaddingLeft() != iMax2 || view2.getPaddingRight() != iMax3 || view2.getPaddingTop() != 0 || view2.getPaddingBottom() != 0) {
                view2.setPadding(iMax2, 0, iMax3, 0);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int iLayoutCoordinate2 = SplitShadeChrome.layoutCoordinate(this.panel, false) + this.panel.getPaddingTop();
            if (layoutParams.height != this.height || layoutParams.topMargin != (-iLayoutCoordinate2)) {
                layoutParams.height = this.height;
                layoutParams.topMargin = -iLayoutCoordinate2;
                view2.setLayoutParams(layoutParams);
            }
            View viewQsSlot = SplitShadeChrome.qsSlot(view);
            if (SplitShadeChrome.qsId != 0 && viewQsSlot.getId() == SplitShadeChrome.qsId) {
                this.margins.fit(viewQsSlot, this.height, view.getRootView().getHeight() - SplitShadeChrome.bottomInset(rootWindowInsets));
            }
            this.reserve = Math.max(0, (this.height - SplitShadeChrome.layoutCoordinate(view, false)) - view.getPaddingTop());
        }

        void restore(View view, FrameLayout frameLayout) {
            FrameLayout frameLayout2 = this.panel;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.removeView(view);
            this.margins.restore();
            this.panel = null;
            this.reserve = 0;
            this.height = 0;
            view.setAlpha(1.0f);
            view.setPadding(0, 0, 0, 0);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 48));
            if (frameLayout == null || view.getParent() != null) {
                return;
            }
            frameLayout.addView(view);
        }
    }

    private static final java.util.concurrent.ConcurrentHashMap<String, Integer> namedIdCache = new java.util.concurrent.ConcurrentHashMap<>();

    private static View named(View view, String str) {
        Integer cached = namedIdCache.get(str);
        int identifier;
        if (cached != null) {
            identifier = cached.intValue();
        } else {
            identifier = view.getResources().getIdentifier(str, "id", "com.android.systemui");
            namedIdCache.put(str, Integer.valueOf(identifier));
        }
        if (identifier == 0) {
            return null;
        }
        return view.findViewById(identifier);
    }

    void showNativeHeader(View view, boolean z) {
        View view2;
        if (!z || ((view2 = this.header) != null && (!view2.isAttachedToWindow() || this.header.getRootView() != view.getRootView()))) {
            restore();
        }
        if (z) {
            if (this.header == null || (this.icons == null && this.battery == null)) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis < this.retryAfter) {
                    return;
                }
                this.retryAfter = jUptimeMillis + 350;
                View viewNamed = named(view.getRootView(), "split_shade_status_bar");
                this.header = viewNamed;
                if (viewNamed == null) {
                    return;
                }
                this.carrierText = named(viewNamed, "qs_carrier_text");
                View viewNamed2 = named(viewNamed, "batteryRemainingIcon");
                this.battery = viewNamed2;
                View viewNamed3 = viewNamed2 == null ? named(this.header, "shade_header_system_icons") : null;
                this.icons = viewNamed3;
                if (viewNamed3 == null) {
                    this.icons = named(this.header, "statusIcons");
                }
            }
            this.hidCarrierText = suppress(this.carrierText, this.hidCarrierText);
            this.hidIcons = suppress(this.icons, this.hidIcons);
            this.hidBattery = suppress(this.battery, this.hidBattery);
        }
    }

    private static boolean suppress(View view, boolean z) {
        if (view == null || view.getVisibility() == 8) {
            return false;
        }
        if (view.getVisibility() != 0) {
            return z;
        }
        view.setVisibility(4);
        return true;
    }

    void syncPrivacy(boolean z) {
        View view;
        if (z && (view = this.header) != null) {
            if (this.stockPrivacyGroup == null) {
                this.stockPrivacyGroup = named(view, "icons");
            }
            this.hidPrivacyGroup = suppress(this.stockPrivacyGroup, this.hidPrivacyGroup);
        } else if (this.hidPrivacyGroup) {
            View view2 = this.stockPrivacyGroup;
            if (view2 != null && view2.getVisibility() == 4) {
                this.stockPrivacyGroup.setVisibility(0);
            }
            this.hidPrivacyGroup = false;
        }
    }

    void restore() {
        View view;
        View view2;
        if (this.hidIcons && (view2 = this.icons) != null && view2.getVisibility() == 4) {
            this.icons.setVisibility(0);
        }
        if (this.hidBattery && (view = this.battery) != null && view.getVisibility() == 4) {
            this.battery.setVisibility(0);
        }
        if (this.hidCarrierText && this.carrierText != null && this.carrierText.getVisibility() == View.INVISIBLE) {
            this.carrierText.setVisibility(View.VISIBLE);
        }
        this.hidCarrierText = false;
        this.carrierText = null;
        syncPrivacy(false);
        this.header = null;
        this.battery = null;
        this.icons = null;
        this.stockPrivacyGroup = null;
        this.hidBattery = false;
        this.hidIcons = false;
        this.retryAfter = 0L;
    }

    boolean suppressed() {
        return this.hidIcons || this.hidBattery;
    }

    static final class Surface extends View {
        private final Rect bounds;
        private int draws;
        private final int gutterId;
        private int gutterPx;
        private final View list;
        private final Path listPath;
        private final Rect localClip;
        private final PaneMargins margins;
        private final int[] origin;
        private final Paint paint;
        private final int[] qsAt;
        private int radius;
        private final int radiusId;
        private final Method readPadding;
        private final int sharedId;
        private final int[] stackAt;
        private float systemPadding;
        private int targetPadding;
        private final Method updatePadding;
        private boolean writingPadding;
        private java.lang.reflect.Field stackAlgoField;
        private java.lang.reflect.Field algoScrimPadField;
        private boolean algoScrimPadResolved;

        private int resolveAlgoScrimPadding(View nsslView) {
            if (!this.algoScrimPadResolved) {
                this.algoScrimPadResolved = true;
                try {
                    this.stackAlgoField = Reflect.optionalField(nsslView.getClass(), "mStackScrollAlgorithm");
                    if (this.stackAlgoField != null) {
                        Object algo = this.stackAlgoField.get(nsslView);
                        if (algo != null) {
                            this.algoScrimPadField = Reflect.optionalField(algo.getClass(), "mNotificationScrimPadding");
                        }
                    }
                } catch (Throwable ignored) {
                }
            }
            try {
                if (this.stackAlgoField != null) {
                    Object algo = this.stackAlgoField.get(nsslView);
                    if (algo != null) {
                        if (this.algoScrimPadField == null) {
                            this.algoScrimPadField = Reflect.optionalField(algo.getClass(), "mNotificationScrimPadding");
                        }
                        if (this.algoScrimPadField != null) {
                            return Math.max(0, Math.round(((Number) this.algoScrimPadField.get(algo)).floatValue()));
                        }
                    }
                }
            } catch (Throwable ignored) {
            }
            return 0;
        }

        Surface(ViewGroup viewGroup, View view) {
            super(viewGroup.getContext());
            Method method;
            this.paint = new Paint(1);
            this.bounds = new Rect();
            this.origin = new int[2];
            this.stackAt = new int[2];
            this.qsAt = new int[2];
            this.localClip = new Rect();
            this.listPath = new Path();
            this.targetPadding = -1;
            this.margins = new PaneMargins();
            this.list = view;
            Method method2 = null;
            try {
                method = view.getClass().getMethod("getTopPadding", new Class[0]);
                try {
                    method2 = view.getClass().getMethod("updateTopPadding", Float.TYPE, Boolean.TYPE);
                } catch (NoSuchMethodException unused) {
                }
            } catch (NoSuchMethodException unused2) {
                method = null;
            }
            this.readPadding = method;
            this.updatePadding = method2;
            this.sharedId = getResources().getIdentifier("shared_notification_container", "id", "com.android.systemui");
            setId(View.generateViewId());
            setImportantForAccessibility(2);
            setVisibility(4);
            this.gutterId = getResources().getIdentifier("notification_side_paddings_split", "dimen", "com.android.systemui");
            this.radiusId = getResources().getIdentifier("notification_corner_radius", "dimen", "com.android.systemui");
            viewGroup.addView(this, viewGroup.indexOfChild(view), new ViewGroup.LayoutParams(-1, -1));
        }

        private int dimension(int i, int i2) {
            if (i != 0) {
                return getResources().getDimensionPixelSize(i);
            }
            return Math.round(i2 * getResources().getDisplayMetrics().density);
        }

        float onSystemPadding(float f) {
            int i;
            if (this.writingPadding || (i = this.targetPadding) < 0) {
                return f;
            }
            this.systemPadding = f;
            return i;
        }

        private void writePadding(float f) throws ReflectiveOperationException {
            this.writingPadding = true;
            try {
                this.updatePadding.invoke(this.list, Float.valueOf(f), false);
            } finally {
                this.writingPadding = false;
            }
        }

        private void setRowTop(int i) throws ReflectiveOperationException {
            if (this.updatePadding == null || i == this.targetPadding) {
                return;
            }
            int iIntValue = ((Integer) this.readPadding.invoke(this.list, Reflect.EMPTY_ARGS)).intValue();
            if (this.targetPadding < 0) {
                this.systemPadding = iIntValue;
            }
            this.targetPadding = i;
            if (iIntValue != i) {
                writePadding(i);
            }
        }

        private void restoreList() {
            int i = this.targetPadding;
            if (i >= 0) {
                this.targetPadding = -1;
                try {
                    if (((Integer) this.readPadding.invoke(this.list, Reflect.EMPTY_ARGS)).intValue() == i) {
                        float f = this.systemPadding;
                        if (((int) f) != i) {
                            writePadding(f);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            this.margins.restore();
        }

        void hideColumn() {
            restoreList();
            if (getVisibility() != 4) {
                setVisibility(4);
                this.list.invalidate();
            }
        }

        boolean ownsList(View view) {
            return view == this.list;
        }

        boolean forList(View view) {
            return this.list == view && isShown() && !this.localClip.isEmpty();
        }

        void clipRows(Canvas canvas) {
            canvas.clipPath(this.listPath);
        }

        boolean containsTouch(float f, float f2) {
            float scrollX = f + this.list.getScrollX();
            float scrollY = f2 + this.list.getScrollY();
            if (scrollX >= this.localClip.left && scrollX < this.localClip.right && scrollY >= this.localClip.top && scrollY < this.localClip.bottom) {
                float fMin = Math.min(this.radius, Math.min(this.localClip.width(), this.localClip.height()) / 2.0f);
                float fMax = scrollX - Math.max(this.localClip.left + fMin, Math.min(scrollX, this.localClip.right - fMin));
                float fMax2 = scrollY - Math.max(this.localClip.top + fMin, Math.min(scrollY, this.localClip.bottom - fMin));
                if ((fMax * fMax) + (fMax2 * fMax2) <= fMin * fMin) {
                    return true;
                }
            }
            return false;
        }

        int scrollEnd(int i) {
            return (this.localClip.bottom - this.list.getScrollY()) - Math.max(0, this.gutterPx - Math.max(0, i));
        }

        boolean place(View view, View view2, int i, int i2) throws ReflectiveOperationException {
            if (getWidth() == 0 || getHeight() == 0 || view.getHeight() == 0 || !view.isShown()) {
                hideColumn();
                return false;
            }
            getLocationInWindow(this.origin);
            view.getLocationInWindow(this.stackAt);
            View viewQsSlot = SplitShadeChrome.qsSlot(view2);
            View rootView = view2.getRootView();
            viewQsSlot.getLocationInWindow(this.qsAt);
            int width = rootView.getWidth();
            int i3 = this.stackAt[0];
            view.getWidth();
            boolean z = !SplitShadeChrome.narrow(view.getWidth(), width) ? !SplitShadeChrome.narrow(viewQsSlot.getWidth(), width) ? !(view2.getLayoutDirection() == 1) : this.qsAt[0] + (viewQsSlot.getWidth() / 2) < width / 2 : i3 + (view.getWidth() / 2) >= width / 2;
            int i4 = width / 2;
            int iDimension = dimension(this.gutterId, 16);
            WindowInsets rootWindowInsets = view2.getRootWindowInsets();
            Insets insetsSafeInsets = SplitShadeChrome.safeInsets(rootWindowInsets);
            int i5 = z ? i4 : insetsSafeInsets.left;
            if (z) {
                i4 = width - insetsSafeInsets.right;
            }
            int iBarHeight = SplitShadeChrome.barHeight(view2, rootWindowInsets);
            int height = rootView.getHeight() - SplitShadeChrome.bottomInset(rootWindowInsets);
            if (iBarHeight >= height) {
                hideColumn();
                return false;
            }
            if (this.sharedId != 0) {
                Object parent = view.getParent();
                if ((parent instanceof View) && ((View) parent).getId() == this.sharedId) {
                    this.margins.fit(view, iBarHeight, height);
                }
            }
            int iLayoutCoordinate = SplitShadeChrome.layoutCoordinate(view, false);
            int iMax = Math.max(iBarHeight, iLayoutCoordinate);
            int iMin = Math.min(height, iLayoutCoordinate + view.getHeight());
            this.gutterPx = iDimension;
            int algoScrimPad = resolveAlgoScrimPadding(view);
            int extraTopPad = Math.max(0, iDimension - algoScrimPad);
            setRowTop(Math.max(0, (iBarHeight + extraTopPad) - SplitShadeChrome.layoutCoordinate(view, false)));
            int iMax2 = Math.max(0, i5 - this.origin[0]);
            int iMin2 = Math.min(getWidth(), i4 - this.origin[0]);
            int iMax3 = Math.max(0, iMax - this.origin[1]);
            int iMin3 = Math.min(getHeight(), iMin - this.origin[1]);
            if (iMax2 >= iMin2 || iMax3 >= iMin3) {
                hideColumn();
                return false;
            }
            int i6 = (i & 16777215) | (Math.max(0, Math.min(255, i2)) << 24);
            int iDimension2 = Math.max(dimension(this.radiusId, 32), Math.round(32.0f * getResources().getDisplayMetrics().density));
            int scrollX = (this.origin[0] - this.stackAt[0]) + this.list.getScrollX();
            int scrollY = (this.origin[1] - this.stackAt[1]) + this.list.getScrollY();
            int i7 = iMax2 + scrollX;
            if (this.localClip.left != i7 || this.localClip.top != iMax3 + scrollY || this.localClip.right != iMin2 + scrollX || this.localClip.bottom != iMin3 + scrollY || this.radius != iDimension2 || getVisibility() != 0) {
                this.localClip.set(i7, iMax3 + scrollY, scrollX + iMin2, scrollY + iMin3);
                this.listPath.rewind();
                float f = iDimension2;
                this.listPath.addRoundRect(this.localClip.left, this.localClip.top, this.localClip.right, this.localClip.bottom, f, f, Path.Direction.CW);
                this.list.invalidate();
            }
            if (this.bounds.left != iMax2 || this.bounds.right != iMin2 || this.bounds.top != iMax3 || this.bounds.bottom != iMin3 || this.radius != iDimension2 || this.paint.getColor() != i6) {
                this.bounds.set(iMax2, iMax3, iMin2, iMin3);
                this.radius = iDimension2;
                this.paint.setColor(i6);
                invalidate();
            }
            if (getVisibility() != 0) {
                setVisibility(0);
            }
            return true;
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float f = this.bounds.left;
            float f2 = this.bounds.top;
            float f3 = this.bounds.right;
            float f4 = this.bounds.bottom;
            int i = this.radius;
            canvas.drawRoundRect(f, f2, f3, f4, i, i, this.paint);
            this.draws++;
        }

        String status() {
            return this.bounds.toShortString() + " rowTopPadding=" + this.targetPadding + " draws=" + this.draws;
        }
    }
}
