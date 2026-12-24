package dev.nonlog.colorosnative.panels;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

final class QsBatteryView extends FrameLayout {
    private final View artwork;
    private final BatteryFrameSize frame;
    private final View icon;
    private final View oldStyle;
    private int slotHeight;
    private final View.OnLayoutChangeListener slotLayout;
    private int slotWidth;

    public /* synthetic */ void lambda$new$0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws Throwable {
        refreshSlot();
    }

    static View forHeader(PanelRuntime panelRuntime, Object obj, View view) {
        View viewNamedChild;
        try {
            Object obj2 = Reflect.field(obj.getClass(), "header").get(obj);
            if ((obj2 instanceof View) && (viewNamedChild = namedChild((View) obj2, "batteryRemainingIcon")) != null) {
                View viewNamedChild2 = namedChild(viewNamedChild, "battery_icon_view");
                View viewNamedChild3 = namedChild(viewNamedChild, "battery_content");
                if (viewNamedChild2 != null && viewNamedChild3 != null) {
                    return new QsBatteryView(view, viewNamedChild2, viewNamedChild3, BatteryFrameSize.read(panelRuntime));
                }
            }
        } catch (Exception unused) {
        }
        return view;
    }

    private static volatile int cachedRemainingId = -1;
    private static volatile int cachedIconViewId = -1;
    private static volatile int cachedContentViewId = -1;

    private static View namedChild(View view, String str) {
        int identifier;
        if ("batteryRemainingIcon".equals(str)) {
            identifier = cachedRemainingId;
            if (identifier < 0) {
                identifier = view.getResources().getIdentifier(str, "id", "com.android.systemui");
                cachedRemainingId = identifier;
            }
        } else if ("battery_icon_view".equals(str)) {
            identifier = cachedIconViewId;
            if (identifier < 0) {
                identifier = view.getResources().getIdentifier(str, "id", "com.android.systemui");
                cachedIconViewId = identifier;
            }
        } else if ("battery_content".equals(str)) {
            identifier = cachedContentViewId;
            if (identifier < 0) {
                identifier = view.getResources().getIdentifier(str, "id", "com.android.systemui");
                cachedContentViewId = identifier;
            }
        } else {
            identifier = view.getResources().getIdentifier(str, "id", "com.android.systemui");
        }
        if (identifier == 0) {
            return null;
        }
        return view.findViewById(identifier);
    }

    QsBatteryView(View view, View view2, View view3, BatteryFrameSize batteryFrameSize) {
        super(view.getContext());
        this.slotLayout = new View.OnLayoutChangeListener() {
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                try { lambda$new$0(view4, i, i2, i3, i4, i5, i6, i7, i8); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        };
        this.artwork = view;
        this.icon = view2;
        this.oldStyle = view3;
        this.frame = batteryFrameSize;
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        addView(view, new FrameLayout.LayoutParams(-2, -2));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.icon.addOnLayoutChangeListener(this.slotLayout);
        this.oldStyle.addOnLayoutChangeListener(this.slotLayout);
        refreshSlot();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.icon.removeOnLayoutChangeListener(this.slotLayout);
        this.oldStyle.removeOnLayoutChangeListener(this.slotLayout);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    void refreshSlot() {
        if (readSlot()) {
            requestLayout();
        }
    }

    private boolean readSlot() {
        int measuredHeight;
        int measuredWidth;
        View view = this.icon.getVisibility() == 0 ? this.icon : this.oldStyle;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (view.getVisibility() != 0 || layoutParams == null) {
            measuredHeight = 0;
            measuredWidth = 0;
        } else {
            measuredWidth = layoutParams.width > 0 ? layoutParams.width : view.getMeasuredWidth();
            measuredHeight = layoutParams.height > 0 ? layoutParams.height : view.getMeasuredHeight();
        }
        boolean z = (measuredWidth == this.slotWidth && measuredHeight == this.slotHeight) ? false : true;
        this.slotWidth = measuredWidth;
        this.slotHeight = measuredHeight;
        return z;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        readSlot();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.artwork.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredWidth = this.artwork.getMeasuredWidth();
        int measuredHeight = this.artwork.getMeasuredHeight();
        float f = measuredHeight;
        // Match HomeStatusBattery's 12.8dp target height (AospPanelsBridge.positionStatusBatteryArtwork)
        // instead of shrinking by 0.8x against ColorOS's smaller header slot.
        float density = getResources().getDisplayMetrics().density;
        float fFitScale = (measuredHeight > 0)
                ? Math.max(0.5f, Math.min(2.0f, (12.8f * density) / f))
                : 1.0f;
        if (measuredWidth > 0 && View.MeasureSpec.getMode(i) != 0) {
            fFitScale = Math.min(fFitScale, View.MeasureSpec.getSize(i) / measuredWidth);
        }
        if (measuredHeight > 0 && View.MeasureSpec.getMode(i2) != 0) {
            fFitScale = Math.min(fFitScale, View.MeasureSpec.getSize(i2) / f);
        }
        if (this.artwork.getScaleX() != fFitScale) {
            this.artwork.setScaleX(fFitScale);
        }
        if (this.artwork.getScaleY() != fFitScale) {
            this.artwork.setScaleY(fFitScale);
        }
        setMeasuredDimension(resolveSize((int) Math.ceil(measuredWidth * fFitScale), i), resolveSize((int) Math.ceil(f * fFitScale), i2));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.artwork;
        view.layout(0, 0, view.getMeasuredWidth(), this.artwork.getMeasuredHeight());
    }
}
