package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;

final class CombinedEditor {
    CombinedEditor() {
    }

    static String itemKey(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return "qs-edit:" + str;
    }

    static void install(final PanelRuntime panelRuntime) throws Exception {
        Class<?> clsType = panelRuntime.type("com.android.systemui.qs.panels.ui.model.TileGridCell");
        final Method method = clsType.getMethod("getTile", new Class[0]);
        final Method method2 = panelRuntime.type("com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel").getMethod("getTileSpec", new Class[0]);
        final Method method3 = panelRuntime.type("com.android.systemui.qs.pipeline.shared.TileSpec").getMethod("getSpec", new Class[0]);
        panelRuntime.module.hook(clsType.getMethod("getKey", new Class[0])).setId("native-panels:edit-placement").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedEditor.lambda$install$0(panelRuntime, method, method3, method2, chain);
            }
        });
        String[] strArr = {"com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda12", "com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1$2"};
        for (int i = 0; i < 2; i++) {
            try {
                for (Method method4 : panelRuntime.type(strArr[i]).getDeclaredMethods()) {
                    if (method4.getName().equals("invoke") || method4.getName().equals("emit")) {
                        panelRuntime.module.deoptimize(method4);
                    }
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            panelRuntime.combinedQs.editor.install();
        } catch (Exception e) {
            panelRuntime.module.log(5, "ColorOSNative-Panels", "Native editor tile metadata", e);
        }
    }

    static /* synthetic */ Object lambda$install$0(PanelRuntime panelRuntime, Method method, Method method2, Method method3, XposedInterface.Chain chain) throws Throwable {
        String strItemKey;
        return (!panelRuntime.combinedQs.layout.hasCombinedGrid() || (strItemKey = itemKey((String) method2.invoke(method3.invoke(method.invoke(chain.getThisObject(), new Object[0]), new Object[0]), new Object[0]))) == null) ? chain.proceed() : strItemKey;
    }
}
