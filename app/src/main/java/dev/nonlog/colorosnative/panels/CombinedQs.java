package dev.nonlog.colorosnative.panels;

import android.app.Fragment;
import android.util.Log;
import android.view.View;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;

final class CombinedQs {
    final CombinedEditorTiles editor;
    volatile String error;
    final ShadeLayout layout;
    private final PanelRuntime runtime;
    final CombinedQsExpansion expansion = new CombinedQsExpansion();
    volatile int status = PanelIds.string.combined_unavailable;

    public /* synthetic */ Object lambda$install$0(XposedInterface.Invoker invoker, Class cls, XposedInterface.Chain chain) throws Throwable {
        this.expansion.reset();
        this.layout.clear();
        this.error = null;
        if (Boolean.TRUE.equals(chain.getArg(2))) {
            this.status = PanelIds.string.combined_separate;
            return chain.proceed();
        }
        try {
            if (!AospPanelsBridge.isCombinedQsEnabled()) {
                this.status = PanelIds.string.combined_oos;
                return chain.proceed();
            }
            Object objInvokeSpecial = invoker.invokeSpecial(chain.getThisObject(), new Object[]{chain.getArg(0), (View) chain.getArg(1), false});
            if (!cls.isInstance(objInvokeSpecial)) {
                throw new IllegalStateException("Unexpected QS fragment: " + objInvokeSpecial);
            }
            this.layout.select((Fragment) objInvokeSpecial);
            this.status = PanelIds.string.combined_selected;
            return objInvokeSpecial;
        } catch (Exception | LinkageError e) {
            this.status = PanelIds.string.combined_fallback;
            this.error = Log.getStackTraceString(e);
            AospPanelsBridge.onPanelWarning("CombinedQs", e);
        }
        return null;
    }

    CombinedQs(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
        this.layout = new ShadeLayout(panelRuntime);
        this.editor = new CombinedEditorTiles(panelRuntime);
    }

    void install() throws Exception {
        Class<?> clsType = this.runtime.type("com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl");
        final Class<?> clsType2 = this.runtime.type("com.android.systemui.qs.composefragment.QSFragmentCompose");
        Class<?>[] clsArr = {this.runtime.type("com.android.systemui.fragments.FragmentService"), this.runtime.type("com.android.systemui.shade.NotificationShadeWindowView"), Boolean.TYPE};
        Method declaredMethod = clsType.getDeclaredMethod("createDefaultQSFragment", clsArr);
        final XposedInterface.Invoker type = this.runtime.module.getInvoker(Reflect.method(clsType.getSuperclass(), declaredMethod.getName(), clsArr)).setType(XposedInterface.Invoker.Type.ORIGIN);
        this.layout.install(clsType2);
        this.expansion.install(this.runtime, clsType2);
        this.runtime.module.hook(declaredMethod).setId("native-panels:combined-qs").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(type, clsType2, chain);
            }
        });
        this.status = PanelIds.string.combined_waiting;
    }
}
