package dev.nonlog.colorosnative.panels;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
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
        installDialogSurfaceContrastFix(panelRuntime);
    }

    private static volatile int cachedInactiveSurfaceColorId = -1;
    private static volatile int cachedInactiveRadiusId = -1;
    private static volatile int cachedPairNewDeviceId = -1;
    private static volatile int cachedSeeAllId = -1;

    private static void installDialogSurfaceContrastFix(PanelRuntime panelRuntime) {
        try {
            Class<?> holderCls = panelRuntime.type("com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder");
            final Field containerField = Reflect.optionalField(holderCls, "container");
            if (containerField != null) {
                for (Method m : holderCls.getDeclaredMethods()) {
                    if (m.getName().startsWith("bind") && m.getParameterCount() == 1) {
                        final Field isActiveField = Reflect.optionalField(m.getParameterTypes()[0], "isActive");
                        panelRuntime.module.hook(m)
                            .setId("native-panels:bluetooth-dialog-row-surface")
                            .setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE)
                            .intercept(new XposedInterface.Hooker() {
                                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                                    Object res = chain.proceed();
                                    try {
                                        Object item = chain.getArg(0);
                                        boolean active = isActiveField != null && item != null && isActiveField.getBoolean(item);
                                        if (!active) {
                                            View container = (View) containerField.get(chain.getThisObject());
                                            if (container != null) {
                                                applyInactivePillSurface(container);
                                            }
                                        }
                                    } catch (Throwable ignored) {
                                    }
                                    return res;
                                }
                            });
                        break;
                    }
                }
            }

            Class<?> delegateCls = panelRuntime.type("com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate");
            for (Method m : delegateCls.getDeclaredMethods()) {
                if ("onCreate".equals(m.getName()) && m.getParameterCount() == 2) {
                    panelRuntime.module.hook(m)
                        .setId("native-panels:bluetooth-dialog-action-surface")
                        .setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE)
                        .intercept(new XposedInterface.Hooker() {
                            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                                Object res = chain.proceed();
                                try {
                                    Object dialog = chain.getArg(0);
                                    if (dialog instanceof android.app.Dialog) {
                                        View decor = ((android.app.Dialog) dialog).getWindow() != null
                                            ? ((android.app.Dialog) dialog).getWindow().getDecorView() : null;
                                        if (decor != null) {
                                            styleBluetoothDialogActionRows(decor);
                                        }
                                    }
                                } catch (Throwable ignored) {
                                }
                                return res;
                            }
                        });
                    break;
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static void styleBluetoothDialogActionRows(View root) {
        Context ctx = root.getContext();
        Resources res = ctx.getResources();
        int seeAllId = cachedSeeAllId;
        if (seeAllId < 0) {
            seeAllId = res.getIdentifier("see_all_button", "id", "com.android.systemui");
            cachedSeeAllId = seeAllId;
        }
        int pairId = cachedPairNewDeviceId;
        if (pairId < 0) {
            pairId = res.getIdentifier("pair_new_device_button", "id", "com.android.systemui");
            cachedPairNewDeviceId = pairId;
        }
        if (seeAllId != 0) {
            View seeAll = root.findViewById(seeAllId);
            if (seeAll != null) {
                applyInactivePillSurface(seeAll);
            }
        }
        if (pairId != 0) {
            View pairContainer = root.findViewById(pairId);
            if (pairContainer instanceof android.view.ViewGroup) {
                android.view.ViewGroup vg = (android.view.ViewGroup) pairContainer;
                for (int i = 0; i < vg.getChildCount(); i++) {
                    View child = vg.getChildAt(i);
                    if (child instanceof Button) {
                        applyInactivePillSurface(child);
                    }
                }
            } else if (pairContainer != null) {
                applyInactivePillSurface(pairContainer);
            }
        }
    }

    private static void applyInactivePillSurface(View view) {
        Context ctx = view.getContext();
        Resources res = ctx.getResources();
        boolean isNight = (res.getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        // ColorOS 17 stripped the solid shape item out of bluetooth_tile_dialog_bg_off.xml (leaving only ripple mask),
        // making inactive Bluetooth device cards and See All / Pair New Device blend into the #262E2E dialog surface.
        int fillColor;
        if (isNight) {
            fillColor = 0xFF333C3D;
            int id = cachedInactiveSurfaceColorId;
            if (id < 0) {
                id = res.getIdentifier("materialColorSurfaceContainerHighest", "color", "com.android.systemui");
                cachedInactiveSurfaceColorId = id;
            }
            if (id != 0) {
                try {
                    int candidate = ctx.getColor(id);
                    // Ensure clear elevation contrast against Theme.SystemUI.Dialog (#262E2E surfaceBright in dark mode)
                    if (candidate != 0xFF262E2E) {
                        fillColor = candidate;
                    }
                } catch (Throwable ignored) {
                }
            }
        } else {
            fillColor = 0xFFE9F0F0;
            try {
                int id = res.getIdentifier("materialColorSurfaceContainerHigh", "color", "com.android.systemui");
                if (id != 0) {
                    fillColor = ctx.getColor(id);
                }
            } catch (Throwable ignored) {
            }
        }
        float radiusPx = 28f * res.getDisplayMetrics().density;
        int rId = cachedInactiveRadiusId;
        if (rId < 0) {
            rId = res.getIdentifier("settingslib_switch_bar_radius", "dimen", "com.android.systemui");
            cachedInactiveRadiusId = rId;
        }
        if (rId != 0) {
            try {
                radiusPx = res.getDimension(rId);
            } catch (Throwable ignored) {
            }
        }
        GradientDrawable content = new GradientDrawable();
        content.setShape(GradientDrawable.RECTANGLE);
        content.setCornerRadius(radiusPx);
        content.setColor(fillColor);
        GradientDrawable mask = new GradientDrawable();
        mask.setShape(GradientDrawable.RECTANGLE);
        mask.setCornerRadius(radiusPx);
        mask.setColor(Color.WHITE);
        int rippleColor = isNight ? 0x26FFFFFF : 0x1A000000;
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(rippleColor), content, mask));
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
