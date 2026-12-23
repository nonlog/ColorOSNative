package dev.nonlog.colorosnative.panels;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;

final class BrightnessPreview {
    private Object depth;
    private final ShadeLayout layout;
    private Object mirrorState;
    private final ShadeDecor owner;
    private Method readState;
    private final PanelRuntime runtime;
    int shown;
    private boolean visible;
    private Method writeState;
    private final Map<View, Float> faded = new IdentityHashMap();
    private long down = -1;

    BrightnessPreview(ShadeDecor shadeDecor, ShadeLayout shadeLayout, PanelRuntime panelRuntime) {
        this.owner = shadeDecor;
        this.layout = shadeLayout;
        this.runtime = panelRuntime;
    }

    void down(MotionEvent motionEvent) {
        reset();
        this.down = motionEvent.getDownTime();
    }

    void finish(MotionEvent motionEvent) {
        if (this.down == motionEvent.getDownTime()) {
            reset();
        }
    }

    void attachState(Method method, Method method2, Method method3) throws ReflectiveOperationException {
        if (this.mirrorState != null) {
            return;
        }
        this.mirrorState = method.invoke(null, false);
        this.readState = method2;
        this.writeState = method3;
    }

    boolean requested() throws ReflectiveOperationException {
        return this.mirrorState != null && Boolean.TRUE.equals(this.readState.invoke(this.mirrorState, Reflect.EMPTY_ARGS));
    }

    void start() {
        if (this.down < 0 || this.visible || this.mirrorState == null || this.runtime.locked()) {
            return;
        }
        try {
            View rootView = this.owner.frame.getRootView();
            int identifier = rootView.getResources().getIdentifier("legacy_window_root", "id", rootView.getContext().getPackageName());
            if (identifier != 0) {
                View viewFindViewById = rootView.findViewById(identifier);
                if (viewFindViewById instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                    this.writeState.invoke(this.mirrorState, true);
                    this.visible = true;
                    String[] strArr = {"panel_view_pager", "scrim_behind", "scrim_notifications", "oplus_background_mask"};
                    for (int i = 0; i < 4; i++) {
                        fade(viewGroup.findViewById(viewGroup.getResources().getIdentifier(strArr[i], "id", viewGroup.getContext().getPackageName())));
                    }
                    try {
                        Object objProvider = this.runtime.provider("notificationShadeDepthControllerProvider");
                        if (Boolean.FALSE.equals(Reflect.call(objProvider, "getBrightnessMirrorVisible"))) {
                            this.depth = objProvider;
                            Reflect.method(objProvider.getClass(), "setBrightnessMirrorVisible", Boolean.TYPE).invoke(objProvider, true);
                        }
                    } catch (Throwable th) {
                        this.layout.warn(th);
                    }
                    this.shown++;
                }
            }
        } catch (Exception e) {
            reset();
            this.layout.warn(e);
        }
    }

    void fade(View view) {
        if (view == null || this.faded.containsKey(view)) {
            return;
        }
        this.faded.put(view, Float.valueOf(view.getTransitionAlpha()));
        view.setTransitionAlpha(0.0f);
    }

    void reset() {
        this.down = -1L;
        if (this.visible) {
            this.visible = false;
            try {
                this.writeState.invoke(this.mirrorState, false);
            } catch (Exception e) {
                this.layout.warn(e);
            }
        }
        for (Map.Entry<View, Float> entry : this.faded.entrySet()) {
            if (entry.getKey().getTransitionAlpha() == 0.0f) {
                entry.getKey().setTransitionAlpha(entry.getValue().floatValue());
            }
        }
        this.faded.clear();
        Object obj = this.depth;
        if (obj != null) {
            try {
                Reflect.method(obj.getClass(), "setBrightnessMirrorVisible", Boolean.TYPE).invoke(this.depth, false);
            } catch (Exception e2) {
                this.layout.warn(e2);
            }
            this.depth = null;
        }
    }

    boolean visible() {
        return this.visible;
    }
}
