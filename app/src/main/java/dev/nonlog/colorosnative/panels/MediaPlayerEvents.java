package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.provider.Settings;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Supplier;

final class MediaPlayerEvents {
    private Field context;
    private Field extension;
    private final Supplier<Object> owner;
    private Field playerManager;

    @FunctionalInterface
    interface Cache {
        List<?> read() throws ReflectiveOperationException;
    }

    @FunctionalInterface
    interface Notification {
        void send() throws ReflectiveOperationException;
    }

    MediaPlayerEvents(Supplier<Object> supplier) {
        this.owner = supplier;
    }

    void install(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.oplus.systemui.media.controls.pipeline.OplusMediaPlayerManager$oplusMediaDataCallback$1");
        Class<?> clsType2 = panelRuntime.type("com.oplus.systemui.media.controls.pipeline.OplusMediaPlayerManager");
        final Field field = Reflect.field(clsType, "this$0");
        Method method = clsType.getMethod("onPlayerInfoChange", List.class);
        final Method method2 = clsType2.getMethod("getOplusMediaPlayerDataInfoList", new Class[0]);
        final Method method3 = clsType2.getMethod("notifyMediaPlayerDataInfoChanged", Integer.TYPE, List.class);
        final Method method4 = panelRuntime.type("com.android.systemui.oplusutils.OsBinderCacheUtils").getMethod("getCurrentUserId", new Class[0]);
        Field field2 = Reflect.field(panelRuntime.type("com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl"), "mediaDataManagerEx");
        this.extension = field2;
        this.context = Reflect.field(field2.getDeclaringClass(), "context");
        this.playerManager = Reflect.field(panelRuntime.type("com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl"), "mediaPlayerDataInfo");
        panelRuntime.module.hook(method).setId("native-panels:media-empty-player-event").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(field, method2, method3, method4, chain);
            }
        });
    }

    public /* synthetic */ Object lambda$install$2(Field field, final Method method, final Method method2, final Method method3, XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        List<?> list = (List) chain.getArg(0);
        if (list != null && list.isEmpty()) {
            final Object obj = field.get(chain.getThisObject());
            forwardEmpty(obj, list, new Cache() {
                @Override // dev.nonlog.colorosnative.panels.MediaPlayerEvents.Cache
                public final List read() {
                    try { return MediaPlayerEvents.lambda$install$0(method, obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            }, new Notification() {
                @Override // dev.nonlog.colorosnative.panels.MediaPlayerEvents.Notification
                public final void send() throws IllegalAccessException, InvocationTargetException {
                    method2.invoke(obj, method3.invoke(null, Reflect.EMPTY_ARGS), List.of());
                }
            });
        }
        return objProceed;
    }

    static /* synthetic */ List lambda$install$0(Method method, Object obj) throws Throwable {
        return (List) method.invoke(obj, Reflect.EMPTY_ARGS);
    }

    Object playerManager(Object obj) throws IllegalAccessException {
        if (!this.extension.getDeclaringClass().isInstance(obj) || Settings.Global.getInt(((Context) this.context.get(obj)).getContentResolver(), "qs_media_controls", 1) <= 0) {
            return null;
        }
        Object obj2 = this.extension.get(obj);
        if (this.playerManager.getDeclaringClass().isInstance(obj2)) {
            return this.playerManager.get(obj2);
        }
        return null;
    }

    boolean forwardEmpty(Object obj, List<?> list, Cache cache, Notification notification) throws ReflectiveOperationException {
        Object obj2;
        if (list == null || !list.isEmpty() || (obj2 = this.owner.get()) == null || obj2 != obj) {
            return false;
        }
        cache.read().clear();
        notification.send();
        return true;
    }
}
