package dev.nonlog.colorosnative.panels;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

final class Reflect {
    static final Object[] EMPTY_ARGS = new Object[0];
    static final Object[] NULL_ONE_ARG = new Object[]{null};
    static final Class<?>[] EMPTY_TYPES = new Class<?>[0];
    private static final Field MISSING_FIELD;
    private static final Method MISSING_METHOD;
    private static final ConcurrentHashMap<Class<?>, ConcurrentHashMap<String, Field>> FIELD_CACHE = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Class<?>, ConcurrentHashMap<String, Method>> ZERO_ARG_METHOD_CACHE = new ConcurrentHashMap<>();

    static {
        try {
            MISSING_FIELD = Reflect.class.getDeclaredField("EMPTY_ARGS");
            MISSING_METHOD = Object.class.getDeclaredMethod("toString");
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    Reflect() {
    }

    static Field field(Class<?> cls, String str) throws NoSuchFieldException {
        ConcurrentHashMap<String, Field> byName = FIELD_CACHE.get(cls);
        if (byName == null) {
            byName = new ConcurrentHashMap<>();
            ConcurrentHashMap<String, Field> prev = FIELD_CACHE.putIfAbsent(cls, byName);
            if (prev != null) {
                byName = prev;
            }
        }
        Field cached = byName.get(str);
        if (cached != null) {
            if (cached == MISSING_FIELD) {
                throw new NoSuchFieldException(cls.getName() + "." + str);
            }
            return cached;
        }
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                byName.put(str, declaredField);
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        byName.put(str, MISSING_FIELD);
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
        if (clsArr == null || clsArr.length == 0) {
            ConcurrentHashMap<String, Method> byName = ZERO_ARG_METHOD_CACHE.get(cls);
            if (byName == null) {
                byName = new ConcurrentHashMap<>();
                ConcurrentHashMap<String, Method> prev = ZERO_ARG_METHOD_CACHE.putIfAbsent(cls, byName);
                if (prev != null) {
                    byName = prev;
                }
            }
            Method cached = byName.get(str);
            if (cached != null) {
                if (cached == MISSING_METHOD) {
                    throw new NoSuchMethodException(cls.getName() + "." + str);
                }
                return cached;
            }
            for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                try {
                    Method declaredMethod = superclass.getDeclaredMethod(str, EMPTY_TYPES);
                    declaredMethod.setAccessible(true);
                    byName.put(str, declaredMethod);
                    return declaredMethod;
                } catch (NoSuchMethodException unused) {
                }
            }
            byName.put(str, MISSING_METHOD);
            throw new NoSuchMethodException(cls.getName() + "." + str);
        }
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
