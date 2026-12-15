package dev.nonlog.colorosnative.panels;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.function.UnaryOperator;

final class BatteryAccessibility {
    private final UnaryOperator<CharSequence> description;
    private final View host;
    private View.AccessibilityDelegate installed;
    private View.AccessibilityDelegate original;

    BatteryAccessibility(View view, UnaryOperator<CharSequence> unaryOperator) {
        this.host = view;
        this.description = unaryOperator;
    }

    void attach() {
        if (this.installed != null) {
            return;
        }
        View.AccessibilityDelegate rawDelegate = this.host.getAccessibilityDelegate();
        this.original = rawDelegate;
        final View.AccessibilityDelegate accessibilityDelegate = rawDelegate != null ? rawDelegate : new View.AccessibilityDelegate();
        View.AccessibilityDelegate accessibilityDelegate2 = new View.AccessibilityDelegate() {
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setContentDescription(describe(accessibilityNodeInfo.getContentDescription()));
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                accessibilityDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
                describe(accessibilityEvent);
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                accessibilityDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
                describe(accessibilityEvent);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                boolean zDispatchPopulateAccessibilityEvent = accessibilityDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                describe(accessibilityEvent);
                return zDispatchPopulateAccessibilityEvent;
            }

            private void describe(AccessibilityEvent accessibilityEvent) {
                accessibilityEvent.setContentDescription(describe(accessibilityEvent.getContentDescription()));
            }

            private CharSequence describe(CharSequence charSequence) {
                return (BatteryAccessibility.this.installed == this && BatteryAccessibility.this.host.getAccessibilityDelegate() == this) ? (CharSequence) BatteryAccessibility.this.description.apply(charSequence) : charSequence;
            }

            @Override // android.view.View.AccessibilityDelegate
            public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
                return accessibilityDelegate.getAccessibilityNodeProvider(view);
            }

            @Override // android.view.View.AccessibilityDelegate
            public void addExtraDataToAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
                accessibilityDelegate.addExtraDataToAccessibilityNodeInfo(view, accessibilityNodeInfo, str, bundle);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                return accessibilityDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                return accessibilityDelegate.performAccessibilityAction(view, i, bundle);
            }

            @Override // android.view.View.AccessibilityDelegate
            public void sendAccessibilityEvent(View view, int i) {
                accessibilityDelegate.sendAccessibilityEvent(view, i);
            }

            @Override // android.view.View.AccessibilityDelegate
            public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
                accessibilityDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        };
        this.installed = accessibilityDelegate2;
        this.host.setAccessibilityDelegate(accessibilityDelegate2);
    }

    void detach() {
        if (this.installed != null && this.host.getAccessibilityDelegate() == this.installed) {
            this.host.setAccessibilityDelegate(this.original);
        }
        this.original = null;
        this.installed = null;
    }
}
