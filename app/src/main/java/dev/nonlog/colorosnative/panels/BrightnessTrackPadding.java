package dev.nonlog.colorosnative.panels;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

final class BrightnessTrackPadding {
    private final Method any;
    private final Object base;
    private final Object matchesPadding;
    private final Object padding;
    private final Method then;

    BrightnessTrackPadding(Class<?> cls, Class<?> cls2, Object obj, final Object obj2) throws ReflectiveOperationException {
        this.base = obj;
        this.padding = obj2;
        this.any = cls.getMethod("any", cls2);
        this.then = cls.getMethod("then", cls);
        this.matchesPadding = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() {
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj3, Method method, Object[] objArr) throws Throwable {
                return BrightnessTrackPadding.lambda$new$0(obj2, obj3, method, objArr);
            }
        });
    }

    static /* synthetic */ Object lambda$new$0(Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "QS brightness button spacing";
            case "equals":
                return Boolean.valueOf(obj2 == objArr[0]);
            case "invoke":
                return Boolean.valueOf(objArr[0] == obj);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj2));
            default:
                throw new UnsupportedOperationException(method.getName());
        }
    }

    boolean reserve(Object[] objArr) throws ReflectiveOperationException {
        int iIntValue = ((Integer) objArr[17]).intValue();
        Object obj = (iIntValue & 512) != 0 ? this.base : objArr[9];
        if (((Boolean) this.any.invoke(obj, this.matchesPadding)).booleanValue()) {
            return false;
        }
        objArr[9] = this.then.invoke(this.padding, obj);
        objArr[15] = Integer.valueOf(((Integer) objArr[15]).intValue() & (-1879048193));
        objArr[17] = Integer.valueOf(iIntValue & (-513));
        return true;
    }
}
