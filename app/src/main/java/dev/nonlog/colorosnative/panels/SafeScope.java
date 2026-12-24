package dev.nonlog.colorosnative.panels;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

final class SafeScope {
    private static final String[] FIELDS = {"deviceItemInteractor", "deviceItemActionInteractor", "bluetoothStateInteractor", "bluetoothAutoOnInteractor", "audioSharingInteractor", "audioModeInteractor", "audioSharingButtonViewModelFactory", "bluetoothDeviceMetadataInteractor", "dialogTransitionAnimator", "logger", "coroutineScope", "mainDispatcher", "backgroundDispatcher", "sharedPreferences", "bluetoothDialogDelegateFactory", "bluetoothDetailsContentManagerFactory"};

    SafeScope() {
    }

    static Object copyBluetoothModel(PanelRuntime panelRuntime, Object obj) throws Throwable {
        int length = FIELDS.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr[i] = Reflect.get(obj, FIELDS[i]);
        }
        objArr[10] = isolated(panelRuntime, objArr[10]);
        for (Constructor<?> constructor : obj.getClass().getDeclaredConstructors()) {
            if (constructor.getParameterCount() == length) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                boolean z = true;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj2 = objArr[i2];
                    if (obj2 != null && !parameterTypes[i2].isInstance(obj2)) {
                        z = false;
                    }
                }
                if (z) {
                    constructor.setAccessible(true);
                    try {
                        return constructor.newInstance(objArr);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
            }
        }
        throw new NoSuchMethodException(panelRuntime.text(PanelIds.string.bt_model_error, Reflect.EMPTY_ARGS));
    }

    private static Object isolated(final PanelRuntime panelRuntime, Object obj) throws Throwable {
        Class<?> clsType = panelRuntime.type("kotlin.coroutines.CoroutineContext");
        final Class<?> clsType2 = panelRuntime.type("kotlin.coroutines.CoroutineContext$Element");
        Class<?> clsType3 = panelRuntime.type("kotlin.coroutines.CoroutineContext$Key");
        Class<?> clsType4 = panelRuntime.type("kotlinx.coroutines.CoroutineExceptionHandler");
        final Object obj2 = clsType4.getField("Key").get(null);
        final Class<?> clsType5 = panelRuntime.type("kotlin.coroutines.CoroutineContext$Element$DefaultImpls");
        Object objNewProxyInstance = Proxy.newProxyInstance(panelRuntime.loader, new Class[]{clsType4}, new InvocationHandler() {
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj3, Method method, Object[] objArr) throws Throwable {
                return SafeScope.lambda$isolated$0(panelRuntime, obj2, clsType2, clsType5, obj3, method, objArr);
            }
        });
        Object objCall = Reflect.call(obj, "getCoroutineContext");
        Class<?> clsType6 = panelRuntime.type("kotlinx.coroutines.Job");
        Object objInvoke = Reflect.invoke(Reflect.method(clsType, "minusKey", clsType3), objCall, clsType6.getField("Key").get(null));
        Object objInvoke2 = Reflect.invoke(Reflect.method(panelRuntime.type("kotlinx.coroutines.SupervisorKt"), "SupervisorJob", clsType6), null, Reflect.NULL_ONE_ARG);
        Method method = Reflect.method(clsType, "plus", clsType);
        return Reflect.invoke(Reflect.method(panelRuntime.type("kotlinx.coroutines.CoroutineScopeKt"), "CoroutineScope", clsType), null, Reflect.invoke(method, Reflect.invoke(method, objInvoke, objInvoke2), objNewProxyInstance));
    }

    static /* synthetic */ Object lambda$isolated$0(PanelRuntime panelRuntime, Object obj, Class cls, Class cls2, Object obj2, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        if (name.equals("handleException")) {
            panelRuntime.failure("bluetooth", (Throwable) objArr[1]);
            return null;
        }
        if (name.equals("getKey")) {
            return obj;
        }
        if (name.equals("toString")) {
            return "OOSNativePanelsBluetoothExceptionHandler";
        }
        if (name.equals("hashCode")) {
            return Integer.valueOf(System.identityHashCode(obj2));
        }
        if (name.equals("equals")) {
            return Boolean.valueOf(obj2 == objArr[0]);
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class[] clsArr = new Class[parameterTypes.length + 1];
        clsArr[0] = cls;
        System.arraycopy(parameterTypes, 0, clsArr, 1, parameterTypes.length);
        Object[] objArr2 = new Object[parameterTypes.length + 1];
        objArr2[0] = obj2;
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 1, objArr.length);
        }
        return Reflect.invoke(Reflect.method(cls2, name, clsArr), null, objArr2);
    }
}
