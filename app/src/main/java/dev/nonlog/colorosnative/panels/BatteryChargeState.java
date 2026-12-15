package dev.nonlog.colorosnative.panels;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import java.util.function.Consumer;

final class BatteryChargeState implements View.OnAttachStateChangeListener {
    private final Consumer<Boolean> changed;
    private final Context context;
    private boolean full;
    private BroadcastReceiver receiver;

    BatteryChargeState(View view, Consumer<Boolean> consumer) {
        this.context = view.getContext();
        this.changed = consumer;
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            onViewAttachedToWindow(view);
        }
    }

    static boolean isFullyCharged(Intent intent) {
        return intent != null && intent.getBooleanExtra("present", true) && intent.getIntExtra("status", 1) == 5;
    }

    public void publish(boolean z) {
        if (this.full == z) {
            return;
        }
        this.full = z;
        this.changed.accept(Boolean.valueOf(z));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (this.receiver != null) {
            return;
        }
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() {
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (BatteryChargeState.this.receiver == this && intent != null && "android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    BatteryChargeState.this.publish(BatteryChargeState.isFullyCharged(intent));
                }
            }
        };
        this.receiver = broadcastReceiver;
        try {
            publish(isFullyCharged(this.context.registerReceiver(broadcastReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"))));
        } catch (RuntimeException unused) {
            this.receiver = null;
            publish(false);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        BroadcastReceiver broadcastReceiver = this.receiver;
        this.receiver = null;
        if (broadcastReceiver != null) {
            try {
                this.context.unregisterReceiver(broadcastReceiver);
            } catch (RuntimeException unused) {
            }
        }
        publish(false);
    }
}
