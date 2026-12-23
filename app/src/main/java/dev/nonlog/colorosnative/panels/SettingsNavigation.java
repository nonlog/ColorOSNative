package dev.nonlog.colorosnative.panels;

import android.content.Intent;
import android.view.View;
import io.github.libxposed.api.XposedInterface;

final class SettingsNavigation {
    private final PanelRuntime r;

    SettingsNavigation(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws Throwable {
        Class<?> clsType = this.r.type("com.android.systemui.qs.tiles.dialog.InternetDetailsContentController");
        final Class<?> clsType2 = this.r.type("com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy");
        this.r.module.hook(Reflect.method(clsType, "startActivity", Intent.class, View.class)).setId("native-panels:oos-settings").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(clsType2, chain);
            }
        });
        this.r.navigationHook = true;
    }

    public /* synthetic */ Object lambda$install$0(Class cls, XposedInterface.Chain chain) throws Throwable {
        if (this.r.internetManager == null) {
            return chain.proceed();
        }
        Object obj = Reflect.get(chain.getThisObject(), "mCallback");
        if (!cls.isInstance(obj) || Reflect.get(obj, "mInternetDialogManager") != this.r.internetManager) {
            return chain.proceed();
        }
        Intent intent = (Intent) chain.getArg(0);
        Intent intentRedirect = OosSettingsIntents.redirect(intent);
        if (intentRedirect == intent) {
            return chain.proceed();
        }
        this.r.note(intentRedirect.getComponent() == null ? PanelIds.string.wifi_settings : PanelIds.string.network_settings, Reflect.EMPTY_ARGS);
        return chain.proceed(new Object[]{intentRedirect, chain.getArg(1)});
    }
}
