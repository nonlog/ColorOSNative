package dev.nonlog.colorosnative.panels;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class BluetoothDialogIcons {
    private static final int METADATA_DEVICE_TYPE = 17;

    BluetoothDialogIcons() {
    }

    static void install(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor$updateDeviceItems$2");
        Class<?> clsType2 = panelRuntime.type("com.android.settingslib.bluetooth.CachedBluetoothDevice");
        Class<?> clsType3 = panelRuntime.type("com.android.settingslib.bluetooth.BluetoothUtils");
        Method method = Reflect.method(clsType, "invokeSuspend", Object.class);
        Method method2 = Reflect.method(clsType, "invoke", Object.class, Object.class);
        final Method method3 = Reflect.method(clsType2, "getDevice", new Class[0]);
        Method method4 = Reflect.method(clsType2, "getDrawableWithDescription", new Class[0]);
        Method method5 = Reflect.method(clsType3, "getBtDrawableWithDescription", Context.class, clsType2);
        final Method method6 = Reflect.method(clsType3, "getStringMetaData", BluetoothDevice.class, Integer.TYPE);
        final ThreadLocal threadLocal = new ThreadLocal();
        panelRuntime.module.hook(method).setId("native-panels:bluetooth-device-list-icons").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return BluetoothDialogIcons.lambda$install$0(threadLocal, chain);
            }
        });
        panelRuntime.module.hook(method5).setId("native-panels:bluetooth-watch-icon").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return BluetoothDialogIcons.lambda$install$1(threadLocal, method3, method6, chain);
            }
        });
        panelRuntime.module.deoptimize(method2);
        panelRuntime.module.deoptimize(method4);
        final Class<?> clsType4 = panelRuntime.type("com.android.settingslib.widget.AdaptiveOutlineDrawable");
        final Field field = Reflect.field(clsType4, "mBitmap");
        final Field field2 = Reflect.field(clsType4, "mPath");
        final Field field3 = Reflect.field(clsType4, "mOutlinePaint");
        final Field field4 = Reflect.field(clsType4, "mInsetPx");
        Method method7 = Reflect.method(panelRuntime.type("com.android.systemui.bluetooth.qsdialog.DeviceItemFactory$Companion"), "createDeviceItem", clsType2, panelRuntime.type("com.android.systemui.bluetooth.qsdialog.DeviceItemType"), String.class, Integer.TYPE, String.class, Boolean.TYPE, Integer.TYPE, Integer.TYPE);
        panelRuntime.module.hook(method4).setId("native-panels:bluetooth-product-icon").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return BluetoothDialogIcons.lambda$install$2(threadLocal, clsType4, field, field2, field3, field4, chain);
            }
        });
        panelRuntime.module.deoptimize(method7);
    }

    static /* synthetic */ Object lambda$install$0(ThreadLocal threadLocal, XposedInterface.Chain chain) throws Throwable {
        if (threadLocal.get() == Boolean.TRUE) {
            return chain.proceed();
        }
        threadLocal.set(true);
        try {
            return chain.proceed();
        } finally {
            threadLocal.remove();
        }
    }

    static /* synthetic */ Object lambda$install$1(ThreadLocal threadLocal, Method method, Method method2, XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        if (threadLocal.get() == Boolean.TRUE && (objProceed instanceof Pair)) {
            Pair pair = (Pair) objProceed;
            try {
                return icon((Context) chain.getArg(0), (BluetoothDevice) method.invoke(chain.getArg(1), Reflect.EMPTY_ARGS), pair, method2);
            } catch (Resources.NotFoundException | ReflectiveOperationException | SecurityException unused) {
            }
        }
        return objProceed;
    }

    static /* synthetic */ Object lambda$install$2(ThreadLocal threadLocal, Class cls, Field field, Field field2, Field field3, Field field4, XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        if (threadLocal.get() == Boolean.TRUE && (objProceed instanceof Pair)) {
            Pair pair = (Pair) objProceed;
            if (cls.isInstance(pair.first)) {
                Object obj = pair.first;
                Object obj2 = field.get(obj);
                if (obj2 instanceof Bitmap) {
                    Bitmap bitmap = (Bitmap) obj2;
                    if (!bitmap.isRecycled()) {
                        Object obj3 = field2.get(obj);
                        if (obj3 instanceof Path) {
                            Path path = (Path) obj3;
                            if (!path.isEmpty()) {
                                Object obj4 = field3.get(obj);
                                if (obj4 instanceof Paint) {
                                    Paint paint = (Paint) obj4;
                                    Object obj5 = field4.get(obj);
                                    if (obj5 instanceof Integer) {
                                        return Pair.create(new BluetoothProductIcon(bitmap, path, paint, ((Integer) obj5).intValue()), pair.second);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return objProceed;
    }

    private static volatile int cachedWatchIconId = -1;

    static Pair<?, ?> icon(Context context, BluetoothDevice bluetoothDevice, Pair<?, ?> pair, Method method) throws ReflectiveOperationException {
        if (bluetoothDevice != null && (pair.first instanceof Drawable) && !(pair.first instanceof BitmapDrawable) && isWatch(bluetoothDevice, method)) {
            int identifier = cachedWatchIconId;
            if (identifier < 0) {
                Resources resources = context.getResources();
                identifier = resources.getIdentifier("ic_media_smartwatch", "drawable", "com.android.systemui");
                if (identifier == 0) {
                    identifier = resources.getIdentifier("status_bar_qs_bt_watch_ic", "drawable", "com.android.systemui");
                }
                cachedWatchIconId = identifier;
            }
            Drawable drawable = identifier == 0 ? null : context.getDrawable(identifier);
            if (drawable != null) {
                return Pair.create(drawable, null);
            }
        }
        return pair;
    }

    private static boolean isWatch(BluetoothDevice bluetoothDevice, Method method) throws ReflectiveOperationException {
        BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
        if (bluetoothClass != null && bluetoothClass.getDeviceClass() == 1796) {
            return true;
        }
        Object objInvoke = method.invoke(null, bluetoothDevice, Integer.valueOf(METADATA_DEVICE_TYPE));
        return "Watch".equals(objInvoke) || "OplusWatch".equals(objInvoke);
    }
}
