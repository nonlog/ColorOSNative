package dev.nonlog.colorosnative.panels;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

final class Reflect {
    static final Object[] EMPTY_ARGS = new Object[0];
    static final Class<?>[] EMPTY_TYPES = new Class<?>[0];

    Reflect() {
    }

    static Field field(Class<?> cls, String str) throws NoSuchFieldException {
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new NoSuchFieldException(cls.getName() + "." + str);
    }

    static Field optionalField(Class<?> cls, String str) {
        try {
            return field(cls, str);
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    static Object get(Object obj, String str) throws ReflectiveOperationException {
        return field(obj.getClass(), str).get(obj);
    }

    static Method method(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException(cls.getName() + "." + str);
    }

    static Method optionalMethod(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return method(cls, str, clsArr);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    static Object call(Object obj, String str) throws ReflectiveOperationException {
        return invoke(method(obj.getClass(), str, EMPTY_TYPES), obj, Reflect.EMPTY_ARGS);
    }

    static Object invoke(Method method, Object obj, Object... objArr) throws ReflectiveOperationException {
        try {
            return method.invoke(obj, objArr);
        } catch (InvocationTargetException e) {
            Throwable c = e.getCause();
            if (c instanceof RuntimeException) throw (RuntimeException) c;
            if (c instanceof Error) throw (Error) c;
            if (c instanceof ReflectiveOperationException) throw (ReflectiveOperationException) c;
            throw e;
        }
    }

    @SuppressWarnings("unchecked")
    static <E extends Throwable> RuntimeException sneaky(Throwable t) throws E {
        throw (E) t;
    }
}
