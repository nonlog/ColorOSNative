package dev.nonlog.colorosnative.panels;

final class NotificationCornerTransition {
    static final int BOTTOM = 2;
    static final long DURATION_MILLIS = 180;
    private static final double FOLLOW_END = -Math.expm1(-8.0d);
    static final int TOP = 1;
    private final Edge bottom;
    private final Edge top;

    public static float ease(float f) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        for (int i = 0; i < 16; i += TOP) {
            float f4 = (f2 + f3) * 0.5f;
            float f5 = 1.0f - f4;
            float f6 = 3.0f * f5;
            if ((f5 * f6 * f4 * 0.4f) + (f6 * f4 * f4 * 0.2f) + (f4 * f4 * f4) < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
        float f7 = (f2 + f3) * 0.5f;
        return f7 * f7 * (3.0f - (f7 * 2.0f));
    }

    NotificationCornerTransition() {
        this.top = new Edge();
        this.bottom = new Edge();
    }

    void target(int i, long j, boolean z) {
        this.top.target((i & TOP) != 0 ? 1.0f : 0.0f, j, z, false);
        this.bottom.target((i & BOTTOM) != 0 ? 1.0f : 0.0f, j, z, false);
    }

    void target(float f, float f2, long j, boolean z) {
        this.top.target(f, j, z, true);
        this.bottom.target(f2, j, z, true);
    }

    float top(long j) {
        return this.top.value(j);
    }

    float bottom(long j) {
        return this.bottom.value(j);
    }

    boolean isRunning(long j) {
        return this.top.isRunning(j) || this.bottom.isRunning(j);
    }

    private static final class Edge {
        private boolean followsNative;
        private float from;
        private boolean initialized;
        private long started;
        private float to;

        private Edge() {
        }

        void target(float f, long j, boolean z, boolean z2) {
            if (!this.initialized || !z) {
                this.initialized = true;
                this.to = f;
                this.from = f;
                this.started = j;
                this.followsNative = z2;
                return;
            }
            if (f != this.to) {
                this.from = value(j);
                this.to = f;
                this.started = j;
                this.followsNative = z2;
            }
        }

        float value(long j) {
            float f = this.from;
            float f2 = this.to;
            if (f != f2) {
                long j2 = this.started;
                if (j - j2 < NotificationCornerTransition.DURATION_MILLIS) {
                    if (j <= j2) {
                        return f;
                    }
                    float f3 = (j - j2) / 180.0f;
                    float fEase = this.followsNative ? (float) ((-Math.expm1(((double) f3) * (-8.0d))) / NotificationCornerTransition.FOLLOW_END) : NotificationCornerTransition.ease(f3);
                    float f4 = this.from;
                    return f4 + ((this.to - f4) * fEase);
                }
            }
            return f2;
        }

        boolean isRunning(long j) {
            return this.from != this.to && j - this.started < NotificationCornerTransition.DURATION_MILLIS;
        }
    }
}
