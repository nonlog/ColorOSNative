package dev.nonlog.colorosnative.panels;

import android.app.ActivityManager;
import android.app.Dialog;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.view.View;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;

final class FlashlightPanel {
    private final PanelRuntime r;
    private Object startedByModule;
    private Object startedRepo;
    private volatile int cachedLevels = -1;
    private WeakReference<Dialog> active = new WeakReference<>(null);

    FlashlightPanel(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws Throwable {
        this.r.module.hook(Reflect.method(this.r.type("com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl"), "start", new Class[0])).setId("native-panels:torch-start").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(chain);
            }
        });
        this.r.module.hook(Reflect.method(this.r.type("com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel"), "setFlashlightLevel$1", Integer.TYPE, Boolean.TYPE)).setId("native-panels:flashlight-restrictions").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(chain);
            }
        });
        final Class<?> clsType = this.r.type("com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailProvider");
        this.r.module.hook(Reflect.method(this.r.type("com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor"), "showDialog", this.r.type("com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter"))).setId("native-panels:flashlight-detail").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(clsType, chain);
            }
        });
        this.r.flashlightHook = true;
    }

    public /* synthetic */ Object lambda$install$0(XposedInterface.Chain chain) throws Throwable {
        synchronized (this) {
            if (this.startedByModule == chain.getThisObject()) {
                return null;
            }
            Object objProceed = chain.proceed();
            this.startedRepo = chain.getThisObject();
            return objProceed;
        }
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        int reqLevel = ((Integer) chain.getArg(0)).intValue();
        if (reqLevel > 0) {
            markUserFlashlightInteraction(true);
        }
        Dialog dialog = this.active.get();
        if (dialog == null || !dialog.isShowing() || reqLevel == 0) {
            return chain.proceed();
        }
        if (this.r.locked() || restricted()) {
            dialog.dismiss();
            this.r.message(PanelIds.string.torch_limited);
            return null;
        }
        return chain.proceed();
    }

    private void markUserFlashlightInteraction(boolean z) {
        try {
            Object fc = this.r.provider("flashlightControllerImplProvider");
            if (fc != null) {
                Reflect.field(fc.getClass(), "mUserInteraction").setBoolean(fc, z);
            }
        } catch (Throwable ignored) {
        }
    }

    public /* synthetic */ Object lambda$install$3(Class cls, XposedInterface.Chain chain) throws Throwable {
        Object arg = chain.getArg(0);
        if (!cls.isInstance(arg) || !this.r.enabled("flashlight") || this.r.locked()) {
            return chain.proceed();
        }
        if (restricted()) {
            return chain.proceed();
        }
        final View view = (View) Reflect.call(arg, "getExpandableView");
        return this.r.redirect(chain, "flashlight", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$2(view); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$2(View view) throws Throwable {
        show(this.r.motion.fromSourceOrView(view), false);
        return null;
    }

    void test() throws Throwable {
        if (restricted()) {
            this.r.message(PanelIds.string.torch_retry);
        } else {
            show(null, false);
        }
    }

    private boolean restricted() throws Throwable {
        return ((Boolean) Reflect.get(this.r.provider("flashlightControllerImplProvider"), "mTorchLimited")).booleanValue() || ((Boolean) Reflect.call(this.r.provider("superPowerSaveRepositoryImplProvider"), "getInSuperPowerSaveMode")).booleanValue();
    }

    boolean supportsGridPanel() {
        if (this.cachedLevels >= 0) {
            return this.cachedLevels > 1;
        }
        try {
            return strengthLevels((CameraManager) Reflect.get(this.r.provider("flashlightRepositoryImplProvider"), "cameraManager")) > 1;
        } catch (Throwable unused) {
        }
        return false;
    }

    void showFromGrid(Object obj) throws Throwable {
        if (ActivityManager.isUserAMonkey()) {
            return;
        }
        if (restricted()) {
            this.r.message(PanelIds.string.torch_limited);
        } else {
            show(obj, true);
        }
    }

    private void show(Object obj, boolean z) throws Exception {
        Object objProvider = this.r.provider("flashlightRepositoryImplProvider");
        int iStrengthLevels = strengthLevels((CameraManager) Reflect.get(objProvider, "cameraManager"));
        if (iStrengthLevels <= 1) {
            throw new IllegalStateException(this.r.text(PanelIds.string.torch_unsupported, Integer.valueOf(iStrengthLevels)));
        }
        synchronized (this) {
            if (this.startedRepo != objProvider && !((Boolean) Reflect.call(objProvider, "getDeviceSupportsFlashlight")).booleanValue()) {
                Reflect.call(objProvider, "start");
                this.startedRepo = objProvider;
                this.startedByModule = objProvider;
            }
        }
        Object objProvider2 = this.r.provider("flashlightDialogDelegateProvider");
        Dialog dialog = (Dialog) Reflect.get(objProvider2, "currentDialog");
        if (dialog == null || !dialog.isShowing()) {
            Dialog dialog2 = (Dialog) Reflect.call(objProvider2, "createDialog");
            Reflect.field(objProvider2.getClass(), "currentDialog").set(objProvider2, dialog2);
            this.active = new WeakReference<>(dialog2);
            if (z) {
                try {
                    markUserFlashlightInteraction(true);
                    Object objProvider3 = this.r.provider("flashlightInteractorProvider");
                    Reflect.invoke(Reflect.method(objProvider3.getClass(), "setEnabled", Boolean.TYPE), objProvider3, true);
                } catch (Throwable th) {
                    dialog2.dismiss();
                    Reflect.field(objProvider2.getClass(), "currentDialog").set(objProvider2, null);
                    throw th;
                }
            }
            try { this.r.motion.showFromTile(dialog2, obj, objProvider2, "flashlight"); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            this.r.note(PanelIds.string.torch_open, Integer.valueOf(iStrengthLevels));
        }
    }

    private int strengthLevels(CameraManager cameraManager) throws Exception {
        if (this.cachedLevels >= 0) {
            return this.cachedLevels;
        }
        for (String str : cameraManager.getCameraIdList()) {
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            if (Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE))) {
                Integer num = 1;
                if (num.equals(cameraCharacteristics.get(CameraCharacteristics.LENS_FACING))) {
                    if (cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_STRENGTH_DEFAULT_LEVEL) == null) {
                        this.cachedLevels = 1;
                        return 1;
                    }
                    Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_STRENGTH_MAXIMUM_LEVEL);
                    int iIntValue = num2 != null ? num2.intValue() : 1;
                    this.cachedLevels = iIntValue;
                    return iIntValue;
                }
            }
        }
        return 0;
    }
}
