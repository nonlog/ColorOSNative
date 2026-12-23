package dev.nonlog.colorosnative.panels;

import android.view.View;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

final class StatusBarBatteryTint {
    private final Method add;
    private Collection<?> areas;
    private final Object dispatcher;
    private final Method getTint;
    private final View host;
    private final Object receiver;
    private final Method remove;
    private int tint;

    StatusBarBatteryTint(PanelRuntime panelRuntime, View view) throws Throwable {
        this.host = view;
        this.dispatcher = panelRuntime.type("com.android.systemui.display.dagger.SystemUIDisplaySubcomponent").getMethod("getDarkIconDispatcher", new Class[0]).invoke(panelRuntime.type("com.android.app.displaylib.PerDisplayRepository").getMethod("get", Integer.TYPE).invoke(panelRuntime.provider("provideDisplayComponentRepositoryProvider"), Integer.valueOf(view.getDisplay().getDisplayId())), Reflect.EMPTY_ARGS);
        Class<?> clsType = panelRuntime.type("com.android.systemui.plugins.DarkIconDispatcher");
        Class<?> clsType2 = panelRuntime.type(clsType.getName() + "$DarkReceiver");
        this.getTint = clsType.getMethod("getTint", Collection.class, View.class, Integer.TYPE);
        this.add = clsType.getMethod("addDarkReceiver", clsType2);
        this.remove = clsType.getMethod("removeDarkReceiver", clsType2);
        this.receiver = Proxy.newProxyInstance(panelRuntime.loader, new Class[]{clsType2}, new InvocationHandler() {
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                return lambda$new$0(obj, method, objArr);
            }
        });
    }

    public /* synthetic */ Object lambda$new$0(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "AOSP status bar battery tint";
            case "equals":
                return Boolean.valueOf(obj == objArr[0]);
            case "onDarkChangedWithContrast":
                update(objArr[0], ((Integer) objArr[1]).intValue());
                return null;
            case "onDarkChanged":
                update(objArr[0], ((Integer) objArr[2]).intValue());
                return null;
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj));
            default:
                return null;
        }
    }

    private void update(Object obj, int i) {
        this.areas = (Collection) obj;
        this.tint = i;
        this.host.invalidate();
    }

    void attach() throws ReflectiveOperationException {
        this.add.invoke(this.dispatcher, this.receiver);
    }

    void detach() throws ReflectiveOperationException {
        this.remove.invoke(this.dispatcher, this.receiver);
    }

    int color(View view, int i) throws ReflectiveOperationException {
        Collection<?> collection = this.areas;
        if (collection == null) {
            return i;
        }
        return collection.isEmpty() ? this.tint : ((Integer) this.getTint.invoke(null, this.areas, view, Integer.valueOf(this.tint))).intValue();
    }
}
