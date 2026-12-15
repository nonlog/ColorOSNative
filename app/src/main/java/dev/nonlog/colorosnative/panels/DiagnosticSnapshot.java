package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import java.util.Objects;

final class DiagnosticSnapshot {
    static final String SAVE = "save_diagnostics";
    private long failureCount;
    private long nextWrite;
    private boolean pending;
    private final PanelRuntime runtime;

    static final class Record {
        private final String text;
        private final long time;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Record)) {
                return false;
            }
            Record record = (Record) obj;
            return this.time == record.time && Objects.equals(this.text, record.text);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{Long.valueOf(this.time), this.text};
        }

        Record(long time, String text) {
            this.time = time;
            this.text = text;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.time, this.text);
        }

        public String text() {
            return this.text;
        }

        public long time() {
            return this.time;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Record.class, "time;text");
        }
    }

    private static SharedPreferences file(Context context) {
        return context.createDeviceProtectedStorageContext().getSharedPreferences("last_diagnostics", 0);
    }

    static void remember(Context context, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferencesFile = file(context);
        String strSubstring = str.substring(0, Math.min(str.length(), 24000));
        if (strSubstring.equals(sharedPreferencesFile.getString("text", null))) {
            return;
        }
        sharedPreferencesFile.edit().putLong("time", System.currentTimeMillis()).putString("text", strSubstring).apply();
    }

    static Record read(Context context) {
        SharedPreferences sharedPreferencesFile = file(context);
        String string = sharedPreferencesFile.getString("text", null);
        if (string == null) {
            return null;
        }
        return new Record(sharedPreferencesFile.getLong("time", 0L), string);
    }

    DiagnosticSnapshot(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
    }

    void failure(Context context) {
        this.failureCount++;
        schedule(context);
    }

    private void schedule(final Context context) {
        if (this.pending) {
            return;
        }
        this.pending = true;
        this.runtime.main.postAtTime(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$schedule$0(context); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        }, Math.max(this.nextWrite, SystemClock.uptimeMillis() + 400));
    }

    public void lambda$schedule$0(final Context context) throws Throwable {
        final DiagnosticSnapshot diagnosticSnapshot;
        final long j = this.failureCount;
        this.nextWrite = SystemClock.uptimeMillis() + 60000;
        try {
            final Bundle bundle = new Bundle();
            bundle.putString("report", this.runtime.status());
            diagnosticSnapshot = this;
            try {
                new Thread(new Runnable() {
                    @Override // java.lang.Runnable
                    public final void run() {
                        try { lambda$flush$2(context, bundle, j); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                    }
                }, "QS failure report").start();
            } catch (RuntimeException e) {
                diagnosticSnapshot.pending = false;
                Log.w("ColorOSNative-Panels", "Capture failure report", e);
            }
        } catch (RuntimeException e2) {
            this.pending = false;
            Log.w("ColorOSNative-Panels", "Capture failure report", e2);
        }
    }

    public /* synthetic */ void lambda$flush$2(final Context context, Bundle bundle, final long j) throws Throwable {
        try {
            context.getContentResolver().call(CombinedQsSettings.URI, SAVE, (String) null, bundle);
        } catch (RuntimeException e) {
            Log.w("ColorOSNative-Panels", "Save failure report", e);
        } finally {
            this.runtime.main.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$flush$1(j, context); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        }
    }

    public /* synthetic */ void lambda$flush$1(long j, Context context) throws Throwable {
        this.pending = false;
        if (j != this.failureCount) {
            schedule(context);
        }
    }
}
