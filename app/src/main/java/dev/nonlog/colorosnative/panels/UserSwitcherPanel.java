package dev.nonlog.colorosnative.panels;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

final class UserSwitcherPanel {
    private Constructor<?> adapterConstructor;
    private Method create;
    private Constructor<?> delegateConstructor;
    private Method enabled;
    private final PanelRuntime r;
    boolean ready;
    private Method shadeContext;
    private volatile WeakReference<Dialog> showing = new WeakReference<>(null);

    UserSwitcherPanel(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws Exception {
        Class<?> clsType = this.r.type("com.android.systemui.user.ui.dialog.UserSwitchDialogDelegate");
        Class<?> clsType2 = this.r.type("com.android.systemui.user.domain.interactor.UserSwitcherInteractor");
        Class<?> clsType3 = this.r.type("com.android.systemui.qs.tiles.UserDetailView$Adapter");
        Class<?> clsType4 = this.r.type("com.android.internal.logging.UiEventLogger");
        Class<?> clsType5 = this.r.type("com.android.systemui.plugins.FalsingManager");
        this.adapterConstructor = clsType3.getConstructor(Context.class, this.r.type("com.android.systemui.statusbar.policy.UserSwitcherController"), clsType4, clsType5);
        this.delegateConstructor = clsType.getConstructor(clsType3, clsType4, clsType5, this.r.type("com.android.systemui.plugins.ActivityStarter"), this.r.type("com.android.systemui.animation.DialogTransitionAnimator"), this.r.type("com.android.systemui.statusbar.phone.SystemUIDialog$Factory"), Context.class);
        this.create = clsType.getMethod("createDialog", new Class[0]);
        this.enabled = clsType2.getMethod("isUserSwitcherEnabled", new Class[0]);
        this.shadeContext = this.r.type("com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor").getMethod("getContext", new Class[0]);
        final Handler handler = new Handler(Looper.getMainLooper());
        this.r.module.hook(clsType2.getMethod("dismissDialog", new Class[0])).setId("native-panels:footer-users-dismiss").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(handler, chain);
            }
        });
        this.ready = true;
        this.r.module.hook(this.r.type("com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl").getMethod("showUserSwitcher", this.r.type("com.android.systemui.animation.Expandable"))).setId("native-panels:footer-users").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(chain);
            }
        });
    }

    public /* synthetic */ Object lambda$install$1(Handler handler, XposedInterface.Chain chain) throws Throwable {
        final Dialog dialog = this.showing.get();
        if (dialog != null) {
            handler.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { UserSwitcherPanel.lambda$install$0(dialog); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        }
        return chain.proceed();
    }

    static /* synthetic */ void lambda$install$0(Dialog dialog) throws Throwable {
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    public /* synthetic */ Object lambda$install$3(XposedInterface.Chain chain) throws Throwable {
        if (!this.r.combinedQs.layout.active() || !this.r.enabled("users") || this.r.locked()) {
            return chain.proceed();
        }
        final Object arg = chain.getArg(0);
        return this.r.redirect(chain, "users", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$install$2(arg); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$2(Object obj) throws Throwable {
        show(obj);
        return null;
    }

    void preview() throws Exception {
        if (!((Boolean) this.enabled.invoke(this.r.provider("userSwitcherInteractorProvider"), Reflect.EMPTY_ARGS)).booleanValue()) {
            this.r.message(PanelIds.string.users_disabled);
        } else {
            show(null);
        }
    }

    void show(Object obj) throws Exception {
        if (this.r.locked()) {
            return;
        }
        Dialog dialog = this.showing.get();
        if (dialog == null || !dialog.isShowing()) {
            Context context = (Context) this.shadeContext.invoke(this.r.provider("provideShadeDialogContextInteractorProvider"), Reflect.EMPTY_ARGS);
            Object objProvider = this.r.provider("qsEventLoggerImplProvider");
            Object objProvider2 = this.r.provider("falsingManagerProxyProvider");
            Object objNewInstance = this.delegateConstructor.newInstance(this.adapterConstructor.newInstance(context, this.r.provider("userSwitcherControllerProvider"), objProvider, objProvider2), objProvider, objProvider2, this.r.provider("activityStarterImplProvider"), this.r.provider("provideDialogTransitionAnimatorProvider"), Reflect.get(this.r.provider("internetDialogManagerProvider"), "systemUIDialogFactory"), context);
            Dialog dialog2 = (Dialog) this.create.invoke(objNewInstance, Reflect.EMPTY_ARGS);
            try {
                this.r.motion.showFromTile(dialog2, obj, objNewInstance, "user_switcher");
            } catch (Throwable th) {
                if (!dialog2.isShowing()) {
                    try { throw th; } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            }
            this.showing = new WeakReference<>(dialog2);
            this.r.note(PanelIds.string.users_opened, Reflect.EMPTY_ARGS);
        }
    }
}
