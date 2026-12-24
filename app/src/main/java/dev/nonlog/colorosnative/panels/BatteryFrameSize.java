package dev.nonlog.colorosnative.panels;


final class BatteryFrameSize {
    private final float bodyHeight;
    private final float bodyWidth;
    private final float capWidth;

    private /* synthetic */ boolean $record$equals(Object obj) {
        if (!(obj instanceof BatteryFrameSize)) {
            return false;
        }
        BatteryFrameSize batteryFrameSize = (BatteryFrameSize) obj;
        return this.bodyWidth == batteryFrameSize.bodyWidth && this.bodyHeight == batteryFrameSize.bodyHeight && this.capWidth == batteryFrameSize.capWidth;
    }

    private /* synthetic */ Object[] $record$getFieldsAsObjects() {
        return new Object[]{Float.valueOf(this.bodyWidth), Float.valueOf(this.bodyHeight), Float.valueOf(this.capWidth)};
    }

    BatteryFrameSize(float bodyWidth, float bodyHeight, float capWidth) {
        this.bodyWidth = bodyWidth;
        this.bodyHeight = bodyHeight;
        this.capWidth = capWidth;
    }

    public float bodyHeight() {
        return this.bodyHeight;
    }

    public float bodyWidth() {
        return this.bodyWidth;
    }

    public float capWidth() {
        return this.capWidth;
    }

    public final boolean equals(Object obj) {
        return $record$equals(obj);
    }

    public final int hashCode() {
        return RecordSupport.m(this.bodyWidth, this.bodyHeight, this.capWidth);
    }

    public final String toString() {
        return RecordSupport.m($record$getFieldsAsObjects(), BatteryFrameSize.class, "bodyWidth;bodyHeight;capWidth");
    }

    private static volatile BatteryFrameSize cached;

    static BatteryFrameSize read(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        BatteryFrameSize existing = cached;
        if (existing != null) {
            return existing;
        }
        Object obj = panelRuntime.type("com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryFrame").getField("INSTANCE").get(null);
        Object objInvoke = Reflect.method(obj.getClass(), "getBodyPathSpec", new Class[0]).invoke(obj, Reflect.EMPTY_ARGS);
        Object objInvoke2 = Reflect.method(obj.getClass(), "getCapPathSpec", new Class[0]).invoke(obj, Reflect.EMPTY_ARGS);
        BatteryFrameSize built = new BatteryFrameSize(objInvoke.getClass().getField("viewportWidth").getFloat(objInvoke), objInvoke.getClass().getField("viewportHeight").getFloat(objInvoke), objInvoke2.getClass().getField("viewportWidth").getFloat(objInvoke2));
        cached = built;
        return built;
    }

    static float fitScale(float f, float f2, float f3, float f4) {
        if (f <= 0.0f || f2 <= 0.0f || f3 <= 0.0f || f4 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(f3 / f, f4 / f2) * 0.8f;
    }

    int normalWidth(int i) {
        if (i <= 0) {
            return 0;
        }
        float f = this.bodyHeight;
        if (f <= 0.0f) {
            return 0;
        }
        float f2 = i / f;
        return Math.round(this.bodyWidth * f2) + Math.round(this.capWidth * f2) + Math.round(f2);
    }
}
