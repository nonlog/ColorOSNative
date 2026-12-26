package dev.nonlog.colorosnative.panels;

import android.app.Dialog;
import android.app.KeyguardManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.view.View;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

final class ChannelPanel {
    private static final String MENU = "com.oplus.systemui.notification.row.menupanel.OplusNotificationPopupMenuImpl";
    private static final String ROW = "com.android.systemui.statusbar.notification.row.";
    private WeakReference<Dialog> active = new WeakReference<>(null);
    private final PanelRuntime r;

    ChannelPanel(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws Throwable {
        Class<?> menuCls = this.r.type(MENU);
        Class<?> rowCls = this.r.type(ROW + "ExpandableNotificationRow");
        Method target = Reflect.optionalMethod(menuCls, "tryShowPopupMenu", rowCls, Boolean.TYPE);
        if (target != null) {
            this.r.module.hook(target)
                .setId("native-panels:notification-channel")
                .setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE)
                .intercept(new XposedInterface.Hooker() {
                    public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                        return lambda$install$tryShowPopupMenu(chain);
                    }
                });
            this.r.channelsHook = true;
            return;
        }
        // Fallback for older ColorOS builds that expose a static $r8$lambda$ helper instead of tryShowPopupMenu
        for (Method m : menuCls.getDeclaredMethods()) {
            Class<?>[] params = m.getParameterTypes();
            if (m.getName().startsWith("$r8$lambda$")
                    && params.length == 4
                    && params[0] == rowCls
                    && params[1] == menuCls
                    && params[2] == Boolean.TYPE) {
                this.r.module.hook(m)
                    .setId("native-panels:notification-channel")
                    .setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE)
                    .intercept(new XposedInterface.Hooker() {
                        public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                            return lambda$install$0(chain);
                        }
                    });
                this.r.channelsHook = true;
                return;
            }
        }
        throw new NoSuchMethodException("No popup menu entrypoint found on " + MENU);
    }

    public /* synthetic */ Object lambda$install$tryShowPopupMenu(XposedInterface.Chain chain) throws Throwable {
        if (!((Boolean) chain.getArg(1)).booleanValue() || !this.r.enabled("channels") || this.r.locked()) {
            return chain.proceed();
        }
        try {
            if (!show((View) chain.getArg(0))) {
                return chain.proceed();
            }
            return null;
        } catch (Throwable th) {
            this.r.failure("channels", th);
            return chain.proceed();
        }
    }

    public /* synthetic */ Object lambda$install$0(XposedInterface.Chain chain) throws Throwable {
        if (!((Boolean) chain.getArg(2)).booleanValue() || !this.r.enabled("channels") || this.r.locked()) {
            return chain.proceed();
        }
        try {
            if (!show((View) chain.getArg(0))) {
                return chain.proceed();
            }
            return Reflect.call(chain.getArg(3), "invoke");
        } catch (Throwable th) {
            this.r.failure("channels", th);
            return chain.proceed();
        }
    }

    private boolean show(final View view) throws Exception {
        if (!view.isAttachedToWindow() || ((Boolean) Reflect.get(view, "mShowingPublic")).booleanValue() || ((Boolean) Reflect.call(view, "isSummaryWithChildren")).booleanValue()) {
            return false;
        }
        Object objCall = Reflect.call(view, "getEntry");
        if (objCall == null || !((Boolean) Reflect.get(objCall, "mBlockable")).booleanValue()) {
            return false;
        }
        StatusBarNotification statusBarNotification = (StatusBarNotification) Reflect.call(objCall, "getSbn");
        NotificationChannel notificationChannel = (NotificationChannel) Reflect.call(objCall, "getChannel");
        if (statusBarNotification == null || notificationChannel == null) {
            return false;
        }
        final int iIntValue = ((Integer) Reflect.call(statusBarNotification, "getUid")).intValue();
        final String packageName = statusBarNotification.getPackageName();
        UserHandle user = statusBarNotification.getUser();
        if (iIntValue < 0 || !UserHandle.getUserHandleForUid(iIntValue).equals(user)) {
            return false;
        }
        final Context context = (Context) Reflect.invoke(Reflect.method(Context.class, "createContextAsUser", UserHandle.class, Integer.TYPE), view.getContext(), user, 0);
        if (((KeyguardManager) context.getSystemService(KeyguardManager.class)).isDeviceLocked()) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            if (applicationInfo.uid != iIntValue) {
                return false;
            }
            Dialog dialog = this.active.get();
            if (dialog != null && dialog.isShowing()) {
                return true;
            }
            Object objProvider = this.r.provider("channelEditorDialogControllerProvider");
            Class<?> clsType = this.r.type("com.android.systemui.statusbar.notification.row.ChannelEditorDialog$Builder");
            Object objNewInstance = objProvider.getClass().getConstructor(this.r.type("com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor"), this.r.type("android.app.INotificationManager"), clsType).newInstance(Reflect.get(objProvider, "shadeDialogContextInteractor"), Reflect.get(objProvider, "noMan"), clsType.getConstructor(new Class[0]).newInstance(Reflect.EMPTY_ARGS));
            Class<?> clsType2 = this.r.type("com.android.systemui.statusbar.notification.row.NotificationInfo$OnSettingsClickListener");
            final Object objProvider2 = this.r.provider("notificationGutsManagerProvider");
            final Method method = Reflect.method(objProvider2.getClass(), "startAppNotificationSettingsActivity", String.class, Integer.TYPE, NotificationChannel.class, this.r.type("com.android.systemui.statusbar.notification.row.ExpandableNotificationRow"));
            Reflect.invoke(Reflect.method(objNewInstance.getClass(), "prepareDialogForApp", String.class, String.class, Integer.TYPE, NotificationChannel.class, Drawable.class, clsType2), objNewInstance, applicationInfo.loadLabel(packageManager).toString(), packageName, Integer.valueOf(iIntValue), notificationChannel, applicationInfo.loadIcon(packageManager), Proxy.newProxyInstance(this.r.loader, new Class[]{clsType2}, new InvocationHandler() {
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) throws Throwable {
                    return lambda$show$1(context, iIntValue, method, objProvider2, packageName, view, obj, method2, objArr);
                }
            }));
            Dialog dialog2 = (Dialog) Reflect.get(objNewInstance, "dialog");
            dialog2.show();
            this.active = new WeakReference<>(dialog2);
            try {
                view.performHapticFeedback(0, 1);
            } catch (RuntimeException e) {
                this.r.note(PanelIds.string.haptic_error, e.getClass().getSimpleName());
            }
            this.r.note(PanelIds.string.channels_open, Reflect.EMPTY_ARGS);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public /* synthetic */ Object lambda$show$1(Context context, int i, Method method, Object obj, String str, View view, Object obj2, Method method2, Object[] objArr) throws Throwable {
        String name = method2.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "Notification channel settings";
            case "onClick":
                if (this.r.locked() || ((KeyguardManager) context.getSystemService(KeyguardManager.class)).isDeviceLocked() || ((Integer) objArr[1]).intValue() != i) {
                    return null;
                }
                try {
                    Reflect.invoke(method, obj, str, Integer.valueOf(i), objArr[0], view);
                    return null;
                } catch (Throwable th) {
                    this.r.failure("channels", th);
                    return null;
                }
            case "equals":
                return Boolean.valueOf(obj2 == objArr[0]);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj2));
            default:
                throw new UnsupportedOperationException(method2.getName());
        }
    }
}
