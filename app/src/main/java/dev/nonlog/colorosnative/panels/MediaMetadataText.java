package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.function.Supplier;

final class MediaMetadataText {
    private final ThreadLocal<Object> converting = new ThreadLocal<>();
    private final Supplier<Object> repository;

    @FunctionalInterface
    interface Conversion {
        Object run() throws Throwable;
    }

    MediaMetadataText(Supplier<Object> supplier) {
        this.repository = (Supplier) Objects.requireNonNull(supplier);
    }

    void install(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$toDataModel$2");
        final Field field = Reflect.field(clsType, "$this_toDataModel");
        final Field field2 = Reflect.field(clsType, "this$0");
        Method method = Reflect.method(clsType, "invokeSuspend", Object.class);
        Class<?> clsType2 = panelRuntime.type("com.android.systemui.media.controls.shared.model.MediaData");
        Method[] methodArr = {clsType2.getMethod("getApp", new Class[0]), clsType2.getMethod("getSong", new Class[0]), clsType2.getMethod("getArtist", new Class[0])};
        panelRuntime.module.hook(method).setId("native-panels:media-text-conversion").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(field2, field, chain);
            }
        });
        for (int i = 0; i < 3; i++) {
            Method method2 = methodArr[i];
            panelRuntime.module.hook(method2).setId("native-panels:media-text-" + method2.getName()).setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$1(chain);
                }
            });
        }
        try {
            panelRuntime.module.deoptimize(method);
        } catch (RuntimeException unused) {
        }
    }

    public /* synthetic */ Object lambda$install$0(Field field, Field field2, final XposedInterface.Chain chain) throws Throwable {
        Object obj = field.get(chain.getThisObject());
        Object obj2 = field2.get(chain.getThisObject());
        Objects.requireNonNull(chain);
        return convert(obj, obj2, new Conversion() {
            @Override // dev.nonlog.colorosnative.panels.MediaMetadataText.Conversion
            public final Object run() {
                try { return chain.proceed(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        return value(chain.getThisObject(), chain.proceed());
    }

    Object convert(Object obj, Object obj2, Conversion conversion) throws Throwable {
        Object obj3 = this.converting.get();
        Object obj4 = this.repository.get();
        if (obj4 != null && obj4 == obj && obj2 != null) {
            this.converting.set(obj2);
        } else {
            this.converting.remove();
        }
        try {
            Object objRun = conversion.run();
        } finally {
            if (obj3 == null) {
                this.converting.remove();
            } else {
                this.converting.set(obj3);
            }
        }
        return null;
    }

    Object value(Object obj, Object obj2) {
        return (obj2 == null && obj != null && this.converting.get() == obj) ? "" : obj2;
    }
}
