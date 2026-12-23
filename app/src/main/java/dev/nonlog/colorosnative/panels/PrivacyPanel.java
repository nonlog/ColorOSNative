package dev.nonlog.colorosnative.panels;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.UserHandle;
import android.view.View;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class PrivacyPanel {
    private static final String CHIP = "com.android.systemui.privacy.AbstractOngoingPrivacyChip";
    private static final String CONTROLLER = "com.android.systemui.privacy.PrivacyDialogControllerV2";
    private static final String OOS_DIALOG = "com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController";
    private Class<?> chipType;
    private Request pending;
    private final PanelRuntime r;
    private Method showNative;

    static final class Request extends ContextWrapper {
        final boolean preview;
        final UserHandle user;

        Request(Context context, UserHandle userHandle, boolean z) {
            super(context);
            this.user = userHandle;
            this.preview = z;
        }
    }

    PrivacyPanel(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws Throwable {
        this.chipType = this.r.type(CHIP);
        Class<?> clsType = this.r.type(CONTROLLER);
        this.showNative = Reflect.method(clsType, "showDialog", Context.class, this.chipType);
        Reflect.field(clsType, "dialog");
        hookWorker("com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1", false);
        hookWorker("com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1$1", true);
        hookIndicator("com.oplus.systemui.separate.OplusSeparateQSPrivacyManager$QSPrivaryImpl");
        hookIndicator(OOS_DIALOG);
        this.r.privacyHook = true;
    }

    private void hookIndicator(String str) throws Throwable {
        this.r.module.hook(Reflect.method(this.r.type(str), "showDialog", View.class)).setId("native-panels:privacy-indicator").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$hookIndicator$1(chain);
            }
        });
    }

    public /* synthetic */ Object lambda$hookIndicator$1(XposedInterface.Chain chain) throws Throwable {
        if (!this.r.enabled("privacy") || this.r.locked()) {
            return chain.proceed();
        }
        final View view = (View) chain.getArg(0);
        return this.r.redirect(chain, "privacy", null, new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() {
                try { return lambda$hookIndicator$0(view); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$hookIndicator$0(View view) throws Throwable {
        show(view, false);
        return null;
    }

    private void hookWorker(String str, final boolean z) throws Throwable {
        Class<?> clsType = this.r.type(str);
        final Field field = Reflect.field(clsType, "$context");
        final Field field2 = z ? Reflect.field(clsType, "this$0") : null;
        this.r.module.hook(Reflect.method(clsType, "run", new Class[0])).setId(z ? "native-panels:privacy-ui" : "native-panels:privacy-query").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$hookWorker$3(field, z, field2, chain);
            }
        });
    }

    public /* synthetic */ Object lambda$hookWorker$3(Field field, boolean z, Field field2, XposedInterface.Chain chain) throws Throwable {
        Object thisObject = chain.getThisObject();
        Object obj = field.get(thisObject);
        if (!(obj instanceof Request)) {
            return chain.proceed();
        }
        final Request request = (Request) obj;
        if (z) {
            try {
                if (this.pending != request || this.r.locked() || !request.user.equals(this.r.currentUser()) || (!request.preview && !this.r.enabled("privacy"))) {
                    if (this.pending == request) {
                        this.pending = null;
                    }
                    return null;
                }
            } catch (Throwable th) {
                this.r.main.post(new Runnable() {
                    @Override // java.lang.Runnable
                    public final void run() {
                        try { lambda$hookWorker$2(request, th); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                    }
                });
                return null;
            }
        }
        Object objProceed = chain.proceed();
        if (z) {
            Dialog dialog = (Dialog) Reflect.get(field2.get(thisObject), "dialog");
            if (dialog == null || !dialog.isShowing()) {
                this.r.message(PanelIds.string.privacy_empty);
            } else {
                this.r.note(PanelIds.string.privacy_opened, Reflect.EMPTY_ARGS);
            }
            this.pending = null;
        }
        return objProceed;
    }

    public /* synthetic */ void lambda$hookWorker$2(Request request, Throwable th) throws Throwable {
        if (this.pending == request) {
            this.pending = null;
            this.r.failure("privacy", th);
        }
    }

    void show(View view, boolean z) throws Throwable {
        if (this.r.locked()) {
            return;
        }
        Object objProvider = this.r.provider("privacyDialogControllerV2Provider");
        Request request = new Request((Context) Reflect.call(this.r.provider("shadeDialogContextInteractorImplProvider"), "getContext"), this.r.currentUser(), z);
        this.pending = request;
        try {
            Reflect.invoke(this.showNative, objProvider, request, findChip(view));
        } catch (Throwable th) {
            this.pending = null;
            throw th;
        }
    }

    private Object findChip(View view) {
        while (view != null && view.isAttachedToWindow()) {
            if (this.chipType.isInstance(view)) {
                return view;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }
}
