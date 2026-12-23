package dev.nonlog.colorosnative.panels;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.os.UserHandle;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

final class ModesPanel {
    static final String DELEGATE = "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate";
    private Object delegate;
    private Dialog ownedDialog;
    private final PanelRuntime r;

    interface Result {
        void accept(Object obj) throws Throwable;
    }

    static /* synthetic */ void lambda$toggleFromGrid$6(Object obj) throws Throwable {
    }

    ModesPanel(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws Throwable {
        Class<?> clsType = this.r.type(DELEGATE);
        this.r.module.hook(Reflect.method(clsType, "openSettings", this.r.type("com.android.systemui.statusbar.phone.SystemUIDialog"))).setId("native-panels:modes-settings").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(chain);
            }
        });
        this.r.module.hook(Reflect.method(clsType, "launchFromDialog", Intent.class)).setId("native-panels:modes-rule-settings").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(chain);
            }
        });
        this.r.module.hook(Reflect.method(this.r.type("com.oplus.systemui.qs.tiles.OplusDndTile"), "handleSecondaryClick", this.r.type("com.android.systemui.animation.Expandable"))).setId("native-panels:modes-tile").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$5(chain);
            }
        });
        this.r.modesHook = true;
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        return !owns(chain.getThisObject()) ? chain.proceed() : this.r.redirect(chain, "modes", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$0(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$0() throws Throwable {
        Reflect.call(Reflect.get(this.delegate, "dialogEventLogger"), "logDialogSettings");
        openSettings();
        return null;
    }

    public /* synthetic */ Object lambda$install$3(XposedInterface.Chain chain) throws Throwable {
        if (!owns(chain.getThisObject()) || !OosModesSettings.handles((Intent) chain.getArg(0))) {
            return chain.proceed();
        }
        return this.r.redirect(chain, "modes", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$2(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$2() throws Throwable {
        openSettings();
        return null;
    }

    public /* synthetic */ Object lambda$install$5(XposedInterface.Chain chain) throws Throwable {
        if (!this.r.enabled("modes") || this.r.locked()) {
            return chain.proceed();
        }
        final Object arg = chain.getArg(0);
        return this.r.redirect(chain, "modes", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$4(arg); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$4(Object obj) throws Throwable {
        show(obj);
        return null;
    }

    void toggleFromGrid() throws Throwable {
        final UserHandle userHandleCurrentUser = this.r.currentUser();
        Object objProvider = this.r.provider("modesTileDataInteractorProvider");
        final Object objProvider2 = this.r.provider("modesTileUserActionInteractorProvider");
        final Class<?> clsType = this.r.type("kotlin.coroutines.Continuation");
        Class<?> clsType2 = this.r.type("com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel");
        Method method = Reflect.method(objProvider.getClass(), "getCurrentTileModel", clsType);
        final Method method2 = Reflect.method(objProvider2.getClass(), "handleToggleClick", clsType2, clsType);
        Object obj = this.r.type("kotlin.coroutines.intrinsics.CoroutineSingletons").getField("COROUTINE_SUSPENDED").get(null);
        final Object objInvoke = Reflect.invoke(Reflect.method(this.r.type("kotlinx.coroutines.Dispatchers"), "getMain", new Class[0]), null, Reflect.EMPTY_ARGS);
        Result result = new Result() {
            @Override // dev.nonlog.colorosnative.panels.ModesPanel.Result
            public final void accept(Object obj2) throws Throwable {
                lambda$toggleFromGrid$7(userHandleCurrentUser, method2, objProvider2, clsType, objInvoke, obj2);
            }
        };
        Object objInvoke2 = Reflect.invoke(method, objProvider, completion(clsType, objInvoke, result));
        if (objInvoke2 != obj) {
            try { result.accept(objInvoke2); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
        }
    }

    public /* synthetic */ void lambda$toggleFromGrid$7(UserHandle userHandle, Method method, Object obj, Class cls, Object obj2, Object obj3) throws Throwable {
        if (this.r.locked() || !userHandle.equals(this.r.currentUser())) {
            return;
        }
        Reflect.invoke(method, obj, obj3, completion(cls, obj2, new Result() {
            @Override // dev.nonlog.colorosnative.panels.ModesPanel.Result
            public final void accept(Object obj4) throws Throwable {
                ModesPanel.lambda$toggleFromGrid$6(obj4);
            }
        }));
    }

    private Object completion(Class<?> cls, final Object obj, final Result result) throws Exception {
        final Method method = Reflect.method(this.r.type("kotlin.ResultKt"), "throwOnFailure", Object.class);
        return Proxy.newProxyInstance(this.r.loader, new Class[]{cls}, new InvocationHandler() {
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj2, Method method2, Object[] objArr) throws Throwable {
                return lambda$completion$9(obj, method, result, obj2, method2, objArr);
            }
        });
    }

    public /* synthetic */ Object lambda$completion$9(Object obj, final Method method, final Result result, Object obj2, Method method2, final Object[] objArr) throws Throwable {
        String name = method2.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "ModesTile continuation";
            case "equals":
                return Boolean.valueOf(obj2 == objArr[0]);
            case "resumeWith":
                Runnable runnable = new Runnable() {
                    @Override // java.lang.Runnable
                    public final void run() {
                        try { lambda$completion$8(method, objArr, result); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                    }
                };
                if (Looper.myLooper() == this.r.main.getLooper()) {
                    runnable.run();
                    return null;
                }
                this.r.main.post(runnable);
                return null;
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj2));
            case "getContext":
                return obj;
            default:
                throw new UnsupportedOperationException(method2.getName());
        }
    }

    public /* synthetic */ void lambda$completion$8(Method method, Object[] objArr, Result result) throws Throwable {
        try {
            Reflect.invoke(method, null, objArr[0]);
            result.accept(objArr[0]);
        } catch (Throwable th) {
            this.r.failure("modes", th);
        }
    }

    void show(Object obj) throws Throwable {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException(this.r.text(PanelIds.string.modes_thread, Reflect.EMPTY_ARGS));
        }
        if (this.delegate == null) {
            this.delegate = this.r.provider("modesDialogDelegateProvider");
        }
        Dialog dialog = (Dialog) Reflect.call(this.delegate, "getCurrentDialog");
        if (dialog == null || !dialog.isShowing()) {
            if (dialog == null) {
                dialog = (Dialog) Reflect.call(this.delegate, "createDialog");
            }
            this.ownedDialog = dialog;
            this.r.motion.showFromTile(dialog, obj, this.delegate, "configure_priority_modes");
            this.r.note(PanelIds.string.modes_open, Reflect.EMPTY_ARGS);
        }
    }

    private boolean owns(Object obj) throws Throwable {
        return obj == this.delegate && this.ownedDialog != null && Reflect.call(obj, "getCurrentDialog") == this.ownedDialog;
    }

    private void openSettings() throws Throwable {
        PackageManager packageManager = ((Context) Reflect.call(this.delegate, "getContext")).getPackageManager();
        Intent intentMain = OosModesSettings.main();
        if (packageManager.resolveActivity(intentMain, 65536) == null) {
            intentMain = OosModesSettings.explicitMain();
            if (packageManager.resolveActivity(intentMain, 0) == null) {
                throw new IllegalStateException(this.r.text(PanelIds.string.modes_error, Reflect.EMPTY_ARGS));
            }
        }
        Reflect.invoke(Reflect.method(this.r.type(DELEGATE), "access$actualLaunchFromDialog", this.r.type(DELEGATE), Intent.class), null, this.delegate, intentMain);
        this.r.note(PanelIds.string.modes_settings, Reflect.EMPTY_ARGS);
    }

    void dismiss() {
        Dialog dialog = this.ownedDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.ownedDialog = null;
    }
}
