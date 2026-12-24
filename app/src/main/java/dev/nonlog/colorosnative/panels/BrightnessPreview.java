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
    private int cachedLegacyRootId = -1;
    private int[] cachedFadeIds;
    private Method cachedGetMirrorVisible;
    private Method cachedSetMirrorVisible;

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
            if (this.cachedLegacyRootId < 0) {
                String pkg = rootView.getContext().getPackageName();
                this.cachedLegacyRootId = rootView.getResources().getIdentifier("legacy_window_root", "id", pkg);
                String[] strArr = {"panel_view_pager", "scrim_behind", "scrim_notifications", "oplus_background_mask"};
                this.cachedFadeIds = new int[4];
                for (int i = 0; i < 4; i++) {
                    this.cachedFadeIds[i] = rootView.getResources().getIdentifier(strArr[i], "id", pkg);
                }
            }
            if (this.cachedLegacyRootId != 0) {
                View viewFindViewById = rootView.findViewById(this.cachedLegacyRootId);
                if (viewFindViewById instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                    this.writeState.invoke(this.mirrorState, true);
                    this.visible = true;
                    for (int i = 0; i < 4; i++) {
                        int fid = this.cachedFadeIds[i];
                        if (fid != 0) {
                            fade(viewGroup.findViewById(fid));
                        }
                    }
                    try {
                        Object objProvider = this.runtime.provider("notificationShadeDepthControllerProvider");
                        if (objProvider != null) {
                            if (this.cachedGetMirrorVisible == null) {
                                this.cachedGetMirrorVisible = Reflect.method(objProvider.getClass(), "getBrightnessMirrorVisible");
                            }
                            if (this.cachedSetMirrorVisible == null) {
                                this.cachedSetMirrorVisible = Reflect.method(objProvider.getClass(), "setBrightnessMirrorVisible", Boolean.TYPE);
                            }
                            if (Boolean.FALSE.equals(this.cachedGetMirrorVisible.invoke(objProvider, Reflect.EMPTY_ARGS))) {
                                this.depth = objProvider;
                                this.cachedSetMirrorVisible.invoke(objProvider, true);
                            }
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
            try {
                this.writeState.invoke(this.mirrorState, false);
                this.visible = false;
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
                if (this.cachedSetMirrorVisible == null) {
                    this.cachedSetMirrorVisible = Reflect.method(obj.getClass(), "setBrightnessMirrorVisible", Boolean.TYPE);
                }
                this.cachedSetMirrorVisible.invoke(this.depth, false);
                this.depth = null;
            } catch (Exception e2) {
                this.layout.warn(e2);
            }
        }
    }

    boolean visible() {
        return this.visible;
    }
}
