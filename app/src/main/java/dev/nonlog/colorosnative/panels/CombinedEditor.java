package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

final class CombinedEditor {
    private static final Map<Object, String> CELL_KEY_CACHE = Collections.synchronizedMap(new WeakHashMap<>());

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
        method.setAccessible(true);
        method2.setAccessible(true);
        method3.setAccessible(true);
        panelRuntime.module.hook(clsType.getMethod("getKey", new Class[0])).setId("native-panels:edit-placement").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedEditor.lambda$install$0(panelRuntime, method, method3, method2, chain);
            }
        });
        try {
            panelRuntime.combinedQs.editor.install();
        } catch (Exception e) {
            panelRuntime.module.log(5, "ColorOSNative-Panels", "Native editor tile metadata", e);
        }
    }

    static /* synthetic */ Object lambda$install$0(PanelRuntime panelRuntime, Method method, Method method2, Method method3, XposedInterface.Chain chain) throws Throwable {
        if (!panelRuntime.combinedQs.layout.hasCombinedGrid()) {
            return chain.proceed();
        }
        Object cell = chain.getThisObject();
        if (cell == null) {
            return chain.proceed();
        }
        String cached = CELL_KEY_CACHE.get(cell);
        if (cached != null) {
            return cached;
        }
        Object tileVm = method.invoke(cell, Reflect.EMPTY_ARGS);
        if (tileVm == null) {
            return chain.proceed();
        }
        String cachedVm = CELL_KEY_CACHE.get(tileVm);
        if (cachedVm != null) {
            CELL_KEY_CACHE.put(cell, cachedVm);
            return cachedVm;
        }
        Object tileSpec = method3.invoke(tileVm, Reflect.EMPTY_ARGS);
        String strItemKey = tileSpec == null ? null : itemKey((String) method2.invoke(tileSpec, Reflect.EMPTY_ARGS));
        if (strItemKey == null) {
            return chain.proceed();
        }
        CELL_KEY_CACHE.put(tileVm, strItemKey);
        CELL_KEY_CACHE.put(cell, strItemKey);
        return strItemKey;
    }
}
