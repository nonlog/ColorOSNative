package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

final class MediaAppIcons {
    private static final String MEDIA = "com.android.systemui.media.remedia.";
    private final ReferenceQueue<Object> collected = new ReferenceQueue<>();
    private final Map<IdentityKey, WeakReference<Object>> fullColor = new HashMap();
    private final Supplier<Object> repository;

    MediaAppIcons(Supplier<Object> supplier) {
        this.repository = (Supplier) Objects.requireNonNull(supplier);
    }

    void install(PanelRuntime panelRuntime, final ShadeLayout shadeLayout, Class<?> cls) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$getAltIcon$2");
        final Field field = Reflect.field(clsType, "this$0");
        Method declaredMethod = clsType.getDeclaredMethod("invokeSuspend", Object.class);
        Class<?> clsType2 = panelRuntime.type("com.android.systemui.common.shared.model.Icon");
        final Class<?> clsType3 = panelRuntime.type(clsType2.getName() + "$Loaded");
        Method declaredMethod2 = panelRuntime.type("com.android.systemui.common.ui.compose.IconKt").getDeclaredMethod("Icon-FNF3uiM", clsType2, panelRuntime.type("androidx.compose.ui.Modifier"), Long.TYPE, cls, Integer.TYPE, Integer.TYPE);
        Object obj = panelRuntime.type("androidx.compose.ui.graphics.Color").getField("Companion").get(null);
        final long jLongValue = ((Long) obj.getClass().getMethod("getUnspecified-0d7_KjU", new Class[0]).invoke(obj, Reflect.EMPTY_ARGS)).longValue();
        Method declaredMethod3 = panelRuntime.type("com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda5").getDeclaredMethod("invoke", Object.class, Object.class, Object.class);
        panelRuntime.module.hook(declaredMethod).setId("native-panels:media-app-icon-source").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(field, clsType3, chain);
            }
        });
        panelRuntime.module.hook(declaredMethod2).setId("native-panels:media-app-icon-colors").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(shadeLayout, jLongValue, chain);
            }
        });
        deoptimize(panelRuntime, declaredMethod3);
        deoptimize(panelRuntime, declaredMethod);
        deoptimize(panelRuntime, clsType.getDeclaredMethod("invoke", Object.class, Object.class));
    }

    public /* synthetic */ Object lambda$install$0(Field field, Class cls, XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        remember(field.get(chain.getThisObject()), objProceed, cls.isInstance(objProceed));
        return objProceed;
    }

    public /* synthetic */ Object lambda$install$1(ShadeLayout shadeLayout, long j, XposedInterface.Chain chain) throws Throwable {
        if (!isFullColor(chain.getArg(0)) || shadeLayout.compositionOwner(chain.getArg(3)) == null) {
            return chain.proceed();
        }
        return chain.proceed(withoutTint(chain.getArgs().toArray(), j));
    }

    synchronized void remember(Object obj, Object obj2, boolean z) {
        drain();
        if (z && obj2 != null && obj != null && obj == this.repository.get()) {
            this.fullColor.put(new IdentityKey(obj2, this.collected), new WeakReference<>(obj));
        }
    }

    synchronized boolean isFullColor(Object obj) {
        drain();
        Object obj2 = this.repository.get();
        boolean z = false;
        if (obj2 != null && obj != null) {
            WeakReference<Object> weakReference = this.fullColor.get(new IdentityKey(obj, null));
            if (weakReference != null && weakReference.get() == obj2) {
                z = true;
            }
            return z;
        }
        return false;
    }

    static Object[] withoutTint(Object[] objArr, long j) {
        Object[] objArr2 = (Object[]) objArr.clone();
        objArr2[2] = Long.valueOf(j);
        objArr2[4] = Integer.valueOf(((Integer) objArr2[4]).intValue() & (-449));
        objArr2[5] = Integer.valueOf(((Integer) objArr2[5]).intValue() & (-5));
        return objArr2;
    }

    private void drain() {
        while (true) {
            IdentityKey identityKey = (IdentityKey) this.collected.poll();
            if (identityKey == null) {
                return;
            } else {
                this.fullColor.remove(identityKey);
            }
        }
    }

    private static void deoptimize(PanelRuntime panelRuntime, Method method) {
        try {
            panelRuntime.module.deoptimize(method);
        } catch (RuntimeException unused) {
        }
    }

    private static final class IdentityKey extends WeakReference<Object> {
        private final int hash;

        IdentityKey(Object obj, ReferenceQueue<Object> referenceQueue) {
            super(obj, referenceQueue);
            this.hash = System.identityHashCode(obj);
        }

        public int hashCode() {
            return this.hash;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            Object obj2 = get();
            return obj2 != null && (obj instanceof IdentityKey) && obj2 == ((IdentityKey) obj).get();
        }
    }
}
