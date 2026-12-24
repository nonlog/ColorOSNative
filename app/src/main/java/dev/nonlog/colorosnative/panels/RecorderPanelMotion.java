package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.function.Function;

final class RecorderPanelMotion {
    private final WeakHashMap<Object, Boolean> combinedAtOpen = new WeakHashMap<>();

    RecorderPanelMotion() {
    }

    Object origin(Object obj, String str, final boolean z, PanelRuntime.Work work, PanelRuntime.Work work2) throws Throwable {
        if (!CombinedTileClicks.recorderSpec(str)) {
            return work2.run();
        }
        Boolean cached = this.combinedAtOpen.get(obj);
        if (cached == null) {
            cached = Boolean.valueOf(z);
            this.combinedAtOpen.put(obj, cached);
        }
        if (!cached.booleanValue()) {
            return work2.run();
        }
        return work.run();
    }

    void install(final PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel");
        final Field field = Reflect.field(clsType, "viewTag");
        final Field field2 = Reflect.field(clsType, "adapter");
        final Method method = field2.getType().getMethod("getExpandableView", new Class[0]);
        panelRuntime.module.hook(clsType.getDeclaredMethod("getOriginView", new Class[0])).setId("native-panels:recorder-motion").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(field, panelRuntime, method, field2, chain);
            }
        });
        String[] strArr = {"$collectViewLifecycle$2", "$collectDismissDialogEvent$2"};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            try {
                String str2 = str.startsWith("$collectViewLifecycle") ? "invokeSuspend" : "emit";
                for (Method method2 : panelRuntime.type("com.oplus.systemui.viewdialog.ui.binder.ViewDialogContentBinder" + str).getDeclaredMethods()) {
                    if (method2.getName().equals(str2)) {
                        panelRuntime.module.deoptimize(method2);
                    }
                }
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    public /* synthetic */ Object lambda$install$2(Field field, PanelRuntime panelRuntime, final Method method, final Field field2, XposedInterface.Chain chain) throws Throwable {
        final Object thisObject = chain.getThisObject();
        String str = (String) field.get(thisObject);
        boolean zHasCombinedGrid = panelRuntime.combinedQs.layout.hasCombinedGrid();
        PanelRuntime.Work work = new PanelRuntime.Work() {
            @Override // dev.nonlog.colorosnative.panels.PanelRuntime.Work
            public final Object run() throws Throwable {
                return method.invoke(field2.get(thisObject), Reflect.EMPTY_ARGS);
            }
        };
        Objects.requireNonNull(chain);
        return origin(thisObject, str, zHasCombinedGrid, work, chain::proceed);
    }
}
