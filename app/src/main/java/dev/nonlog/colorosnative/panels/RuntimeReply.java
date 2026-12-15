package dev.nonlog.colorosnative.panels;

import android.content.res.Resources;
import android.os.Bundle;
import java.util.Objects;
import java.util.function.Supplier;

final class RuntimeReply {
    private final int code;
    private final RuntimeException failure;
    private final String report;
    private final Bundle values;

    private /* synthetic */ boolean $record$equals(Object obj) {
        if (!(obj instanceof RuntimeReply)) {
            return false;
        }
        RuntimeReply runtimeReply = (RuntimeReply) obj;
        return this.code == runtimeReply.code && Objects.equals(this.report, runtimeReply.report) && Objects.equals(this.values, runtimeReply.values) && Objects.equals(this.failure, runtimeReply.failure);
    }

    private /* synthetic */ Object[] $record$getFieldsAsObjects() {
        return new Object[]{Integer.valueOf(this.code), this.report, this.values, this.failure};
    }

    RuntimeReply(int code, String report, Bundle values, RuntimeException failure) {
        this.code = code;
        this.report = report;
        this.values = values;
        this.failure = failure;
    }

    public int code() {
        return this.code;
    }

    public final boolean equals(Object obj) {
        return $record$equals(obj);
    }

    public RuntimeException failure() {
        return this.failure;
    }

    public final int hashCode() {
        return RecordSupport.m(this.code, this.report, this.values, this.failure);
    }

    public String report() {
        return this.report;
    }

    public final String toString() {
        return RecordSupport.m($record$getFieldsAsObjects(), RuntimeReply.class, "code;report;values;failure");
    }

    public Bundle values() {
        return this.values;
    }

    static RuntimeReply capture(Supplier<RuntimeReply> supplier) {
        try {
            return supplier.get();
        } catch (RuntimeException e) {
            return new RuntimeReply(-1, fallback(e), Bundle.EMPTY, e);
        }
    }

    static RuntimeReply withReport(int i, Bundle bundle, Supplier<String> supplier) {
        try {
            return new RuntimeReply(i, supplier.get(), bundle, null);
        } catch (RuntimeException e) {
            return new RuntimeReply(i, fallback(e), bundle, e);
        }
    }

    private static String fallback(RuntimeException runtimeException) {
        return "AOSP Panels 0.6.85\nSystemUI diagnostics unavailable: " + runtimeException.getClass().getSimpleName();
    }

    static String text(Resources resources, int i, Object... objArr) {
        try {
            return resources.getString(i, objArr);
        } catch (RuntimeException unused) {
            return "AOSP Panels";
        }
    }
}
