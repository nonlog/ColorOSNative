package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

final class MediaCarouselCorners {
    private static final String MEDIA = "com.android.systemui.media.remedia.ui.";
    private final Bindings bindings = new Bindings();
    private final ThreadLocal<Composition> composing = new ThreadLocal<>();
    private final Supplier<Object> currentOwner;

    @FunctionalInterface
    interface CardCount {
        int get(Object obj) throws ReflectiveOperationException;
    }

    @FunctionalInterface
    interface Original {
        Object run() throws Throwable;
    }

    @FunctionalInterface
    interface Scrolling {
        boolean get(Object obj) throws ReflectiveOperationException;
    }

    private static final class Composition {
        private final Object behavior;
        private final Object model;
        private final Object owner;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Composition)) {
                return false;
            }
            Composition composition = (Composition) obj;
            return Objects.equals(this.owner, composition.owner) && Objects.equals(this.model, composition.model) && Objects.equals(this.behavior, composition.behavior);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.owner, this.model, this.behavior};
        }

        private Composition(Object owner, Object model, Object behavior) {
            this.owner = owner;
            this.model = model;
            this.behavior = behavior;
        }

        public Object behavior() {
            return this.behavior;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.owner, this.model, this.behavior);
        }

        public Object model() {
            return this.model;
        }

        public Object owner() {
            return this.owner;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Composition.class, "owner;model;behavior");
        }
    }

    MediaCarouselCorners(Supplier<Object> supplier) {
        this.currentOwner = supplier;
    }

    void install(PanelRuntime panelRuntime, final ShadeLayout shadeLayout, Class<?> cls, Class<?> cls2) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel");
        Class<?> clsType2 = panelRuntime.type("com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle");
        Class<?> clsType3 = panelRuntime.type("com.android.systemui.media.remedia.ui.compose.MediaUiBehavior");
        Class<?> clsType4 = panelRuntime.type("kotlin.jvm.functions.Function0");
        Class<?> clsType5 = panelRuntime.type("androidx.compose.foundation.shape.RoundedCornerShape");
        Method declaredMethod = cls.getDeclaredMethod("CardCarouselContent", clsType, clsType2, clsType3, clsType4, panelRuntime.type("androidx.compose.ui.Modifier"), clsType4, clsType4, cls2, Integer.TYPE);
        Method declaredMethod2 = cls.getDeclaredMethod("CardCarouselContent$lambda$31$PagerContent", panelRuntime.type("androidx.compose.material3.carousel.CarouselState"), Boolean.TYPE, clsType3, clsType, clsType2, clsType5, clsType4, clsType4, cls2);
        Class<?> clsType6 = panelRuntime.type("com.android.systemui.media.remedia.ui.compose.MediaKt$$ExternalSyntheticLambda45");
        final Field field = Reflect.field(clsType6, "$r8$classId");
        final Field field2 = Reflect.field(clsType6, "f$0");
        Method declaredMethod3 = clsType6.getDeclaredMethod("invoke", Object.class);
        final Method method = clsType.getMethod("getCards", new Class[0]);
        final Field field3 = Reflect.field(clsType3, "isCarouselScrollingEnabled");
        final Method method2 = panelRuntime.type("androidx.compose.ui.graphics.GraphicsLayerScope").getMethod("setShape", panelRuntime.type("androidx.compose.ui.graphics.Shape"));
        final Object objInvoke = panelRuntime.type("androidx.compose.ui.graphics.RectangleShapeKt").getMethod("getRectangleShape", new Class[0]).invoke(null, Reflect.EMPTY_ARGS);
        final CardCount cardCount = new CardCount() {
            @Override // dev.nonlog.colorosnative.panels.MediaCarouselCorners.CardCount
            public final int get(Object obj) {
                try {
                    List<?> cards = (List<?>) method.invoke(obj, Reflect.EMPTY_ARGS);
                    return cards == null ? 0 : cards.size();
                } catch (Throwable _t) {
                    throw Reflect.sneaky(_t);
                }
            }
        };
        Objects.requireNonNull(field3);
        final Scrolling scrolling = new Scrolling() {
            @Override // dev.nonlog.colorosnative.panels.MediaCarouselCorners.Scrolling
            public final boolean get(Object obj) {
                try { return field3.getBoolean(obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        };
        panelRuntime.module.hook(declaredMethod).setId("native-panels:media-corner-composition").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(shadeLayout, chain);
            }
        });
        panelRuntime.module.hook(declaredMethod2).setId("native-panels:media-corner-owner").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(shadeLayout, chain);
            }
        });
        panelRuntime.module.hook(declaredMethod3).setId("native-panels:media-carousel-clip").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(field, field2, cardCount, scrolling, method2, objInvoke, chain);
            }
        });
        Method[] methodArr = {declaredMethod, declaredMethod2, declaredMethod3};
        for (int i = 0; i < 3; i++) {
            if (!dev.nonlog.colorosnative.xposed.ModuleRuntime.skipForStudy("media")) deoptimize(panelRuntime, methodArr[i]);
        }
        String[] strArr = {"MediaKt$$ExternalSyntheticLambda61", "MediaKt$$ExternalSyntheticLambda65", "MediaKt$$ExternalSyntheticLambda67"};
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                for (Method method3 : panelRuntime.type("com.android.systemui.media.remedia.ui.compose." + strArr[i2]).getDeclaredMethods()) {
                    if (method3.getName().equals("invoke")) {
                        deoptimize(panelRuntime, method3);
                    }
                }
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    public /* synthetic */ Object lambda$install$1(ShadeLayout shadeLayout, final XposedInterface.Chain chain) throws Throwable {
        ShadeDecor shadeDecorCompositionOwner = shadeLayout.compositionOwner(chain.getArg(7));
        Object arg = chain.getArg(0);
        Object arg2 = chain.getArg(2);
        Objects.requireNonNull(chain);
        return compose(shadeDecorCompositionOwner, arg, arg2, new Original() {
            @Override // dev.nonlog.colorosnative.panels.MediaCarouselCorners.Original
            public final Object run() {
                try { return chain.proceed(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ Object lambda$install$2(ShadeLayout shadeLayout, XposedInterface.Chain chain) throws Throwable {
        bind(chain.getArg(5), shadeLayout.compositionOwner(chain.getArg(8)), chain.getArg(3), chain.getArg(2));
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$3(Field field, Field field2, CardCount cardCount, Scrolling scrolling, Method method, Object obj, XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        try {
            if (field.getInt(chain.getThisObject()) == 2 && rectangular(field2.get(chain.getThisObject()), cardCount, scrolling)) {
                method.invoke(chain.getArg(0), obj);
            }
        } catch (Exception unused) {
        }
        return objProceed;
    }

    private static void deoptimize(PanelRuntime panelRuntime, Method method) {
        try {
            panelRuntime.module.deoptimize(method);
        } catch (RuntimeException unused) {
        }
    }

    Object compose(Object obj, Object obj2, Object obj3, Original original) throws Throwable {
        Composition composition = this.composing.get();
        if (obj == null) {
            this.composing.remove();
        } else {
            this.composing.set(new Composition(obj, obj2, obj3));
        }
        try {
            return original.run();
        } finally {
            if (composition == null) {
                this.composing.remove();
            } else {
                this.composing.set(composition);
            }
        }
    }

    void bind(Object obj, Object obj2, Object obj3, Object obj4) {
        this.bindings.bind(obj, obj2, obj3, obj4);
    }

    boolean rectangular(Object obj, CardCount cardCount, Scrolling scrolling) throws ReflectiveOperationException {
        if (dev.nonlog.colorosnative.nativeui.AospPanelsBridge.isPanelFeatureEnabled("media")) {
            return false;
        }
        Composition composition = this.composing.get();
        if (composition != null) {
            bind(obj, composition.owner, composition.model, composition.behavior);
        }
        Bound boundFind = this.bindings.find(obj, this.currentOwner.get());
        if (boundFind == null) {
            return false;
        }
        Object obj2 = boundFind.model.get();
        Object obj3 = boundFind.behavior.get();
        return obj2 != null && obj3 != null && scrolling.get(obj3) && cardCount.get(obj2) > 1;
    }

    static final class Bound {
        final WeakReference<Object> behavior;
        final WeakReference<Object> model;
        final WeakReference<Object> owner;
        final WeakReference<Object> shape;

        Bound(Object obj, Object obj2, Object obj3, Object obj4) {
            this.shape = new WeakReference<>(obj);
            this.owner = new WeakReference<>(obj2);
            this.model = new WeakReference<>(obj3);
            this.behavior = new WeakReference<>(obj4);
        }

        boolean expired() {
            return this.shape.get() == null || this.owner.get() == null || this.model.get() == null || this.behavior.get() == null;
        }
    }

    private static final class Bindings {
        private final ArrayList<Bound> values;

        private Bindings() {
            this.values = new ArrayList<>();
        }

        synchronized void bind(Object obj, Object obj2, Object obj3, Object obj4) {
            this.values.removeIf(Bound::expired);
            for (int i = 0; i < this.values.size(); i++) {
                Bound bound = this.values.get(i);
                if (bound.shape.get() == obj) {
                    if (bound.owner.get() != obj2 || bound.model.get() != obj3 || bound.behavior.get() != obj4) {
                        this.values.remove(i);
                        break;
                    }
                    return;
                }
            }
            if (obj != null && obj2 != null && obj3 != null && obj4 != null) {
                this.values.add(new Bound(obj, obj2, obj3, obj4));
            }
        }

        synchronized Bound find(Object obj, Object obj2) {
            this.values.removeIf(Bound::expired);
            if (obj != null && obj2 != null) {
                for (Bound bound : this.values) {
                    if (bound.shape.get() == obj && bound.owner.get() == obj2) {
                        return bound;
                    }
                }
                return null;
            }
            return null;
        }
    }
}
