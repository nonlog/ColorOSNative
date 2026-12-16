package dev.nonlog.colorosnative.panels;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;

final class PanelMotion {
    private final PanelRuntime r;
    final ThreadLocal<Object> source = new ThreadLocal<>();

    PanelMotion(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    Object fromSourceOrView(View view) throws Throwable {
        Object obj = this.source.get();
        if (obj != null) {
            return obj;
        }
        View viewLaunchable = launchable(view);
        if (viewLaunchable == null) {
            return null;
        }
        return Reflect.invoke(Reflect.method(this.r.type("com.android.systemui.animation.Expandable"), "fromView", View.class), null, viewLaunchable);
    }

    private View launchable(View view) throws ClassNotFoundException {
        Class<?> clsType = this.r.type("com.android.systemui.animation.LaunchableView");
        for (int i = 0; view != null && i < 12; i++) {
            if (clsType.isInstance(view) && view.isAttachedToWindow()) {
                return view;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    Object mediaController(View view) throws Throwable {
        Object objFromSourceOrView = fromSourceOrView(view);
        if (objFromSourceOrView == null) {
            return null;
        }
        Class<?> clsType = this.r.type("com.android.systemui.animation.DialogCuj");
        return Reflect.invoke(Reflect.method(objFromSourceOrView.getClass(), "dialogTransitionController", clsType), objFromSourceOrView, clsType.getConstructor(Integer.TYPE, String.class).newInstance(58, "media_output"));
    }

    static void clearWindowFadeForMorph(Dialog dialog) {
        if (dialog == null) {
            return;
        }
        Window window = dialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
            WindowManager.LayoutParams lp = window.getAttributes();
            if (lp != null && lp.windowAnimations != 0) {
                lp.windowAnimations = 0;
                window.setAttributes(lp);
            }
        }
    }

    void showFromTile(Dialog dialog, Object obj, Object obj2, String str) throws Throwable {
        AospPanelsBridge.onQsDetailDialogShown(dialog);
        Object objDialogController = dialogController(obj, str);
        if (objDialogController == null) {
            if (dialog.getWindow() != null) {
                dialog.getWindow().setWindowAnimations(android.R.style.Animation_Dialog);
            }
            dialog.show();
        } else {
            clearWindowFadeForMorph(dialog);
            if (showWithController(dialog, Reflect.get(obj2, "dialogTransitionAnimator"), objDialogController) || dialog.isShowing()) {
                clearWindowFadeForMorph(dialog);
                return;
            }
            if (dialog.getWindow() != null) {
                dialog.getWindow().setWindowAnimations(android.R.style.Animation_Dialog);
            }
            dialog.show();
        }
    }

    Object dialogController(Object obj, String str) throws Throwable {
        if (obj == null) {
            return null;
        }
        Class<?> clsType = this.r.type("com.android.systemui.animation.DialogCuj");
        return Reflect.invoke(this.r.type("com.android.systemui.animation.Expandable").getMethod("dialogTransitionController", clsType), obj, clsType.getConstructor(Integer.TYPE, String.class).newInstance(58, str));
    }

    boolean showWithController(Dialog dialog, Object obj, Object obj2) throws Throwable {
        AospPanelsBridge.onQsDetailDialogShown(dialog);
        clearWindowFadeForMorph(dialog);
        boolean shown = ((Boolean) Reflect.invoke(Reflect.method(obj.getClass(), "show", Dialog.class, this.r.type("com.android.systemui.animation.DialogTransitionAnimator$Controller"), Boolean.TYPE), obj, dialog, obj2, Boolean.TRUE)).booleanValue();
        clearWindowFadeForMorph(dialog);
        return shown;
    }

    void install() throws Throwable {
        String[] strArr = {
            "com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy",
            "com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate",
            "com.android.systemui.media.dialog.MediaOutputDialogDelegate",
            "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate"
        };
        for (int i = 0; i < strArr.length; i++) {
            try {
                this.r.module.hook(Reflect.method(this.r.type(strArr[i]), "createDialog", new Class[0])).setId("native-panels:window-motion:" + i).setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                    public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                        return PanelMotion.lambda$install$0(chain);
                    }
                });
            } catch (Throwable unused) {
            }
        }
        try {
            Class<?> animDlgClass = this.r.type("com.android.systemui.animation.AnimatedDialog");
            final Field dlgField = Reflect.field(animDlgClass, "dialog");
            final Field startCtrlField = Reflect.optionalField(animDlgClass, "startController");
            this.r.module.hook(Reflect.method(animDlgClass, "start", new Class[0])).setId("native-panels:anim-dialog-opaque-start").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    Object res = chain.proceed();
                    Object self = chain.getThisObject();
                    if (self != null) {
                        Dialog d = (Dialog) dlgField.get(self);
                        Object ctrl = startCtrlField != null ? startCtrlField.get(self) : Boolean.TRUE;
                        if (d != null && ctrl != null) {
                            PanelMotion.clearWindowFadeForMorph(d);
                        }
                    }
                    return res;
                }
            });
            this.r.module.hook(Reflect.method(animDlgClass, "onDialogDismissed", new Class[0])).setId("native-panels:anim-dialog-qs-dismiss").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    Object self = chain.getThisObject();
                    if (self != null) {
                        Dialog d = (Dialog) dlgField.get(self);
                        if (AospPanelsBridge.isTrackedQsDetailDialog(d)) {
                            AospPanelsBridge.onQsDetailDialogDismissing(d);
                            PanelMotion.clearWindowFadeForMorph(d);
                        }
                    }
                    return chain.proceed();
                }
            });
        } catch (Throwable unused2) {
        }
        try {
            Class<?> sysDlgClass = this.r.type("com.android.systemui.statusbar.phone.SystemUIDialog");
            this.r.module.hook(Reflect.method(sysDlgClass, "dismiss", new Class[0])).setId("native-panels:sysui-dialog-dismiss-guard").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    Object self = chain.getThisObject();
                    if (self instanceof Dialog && AospPanelsBridge.isTrackedQsDetailDialog((Dialog) self)) {
                        AospPanelsBridge.onQsDetailDialogDismissing((Dialog) self);
                    }
                    return chain.proceed();
                }
            });
            this.r.module.hook(Reflect.method(sysDlgClass, "onStop", new Class[0])).setId("native-panels:sysui-dialog-stop-guard").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    Object self = chain.getThisObject();
                    try {
                        return chain.proceed();
                    } finally {
                        if (self instanceof Dialog && AospPanelsBridge.isTrackedQsDetailDialog((Dialog) self)) {
                            AospPanelsBridge.onQsDetailDialogStopped((Dialog) self);
                        }
                    }
                }
            });
        } catch (Throwable unused3) {
        }
    }

    static /* synthetic */ Object lambda$install$0(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        if (objProceed instanceof Dialog) {
            Dialog dialog = (Dialog) objProceed;
            if (AospPanelsBridge.isCombinedQsEnabled()) {
                AospPanelsBridge.onQsDetailDialogShown(dialog);
                clearWindowFadeForMorph(dialog);
            }
        }
        return objProceed;
    }
}
