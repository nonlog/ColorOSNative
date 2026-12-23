package dev.nonlog.colorosnative.panels;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Objects;
import java.util.function.Supplier;

final class CombinedBrightness {
    private static final int MAX = 65535;
    private static final String VM = "com.android.systemui.brightness.ui.viewmodel.";
    private final Supplier<Object> currentSlider;
    private volatile Curve curve;
    private DragType[] types;
    private volatile String installation = "not started";
    private volatile String feature = "unknown";
    private volatile int lastDisplayNative = -1;
    private volatile int lastDisplayUi = -1;
    private volatile int lastDragUi = -1;
    private volatile int lastDragNative = -1;

    interface Allocator {
        Object create(Class<?> cls) throws ReflectiveOperationException;
    }

    interface Curve {
        int gamma(float f) throws ReflectiveOperationException;

        float linear(int i) throws ReflectiveOperationException;
    }

    private static final class DragType {
        private final Allocator allocator;
        private final Field brightness;
        private final Class<?> type;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof DragType)) {
                return false;
            }
            DragType dragType = (DragType) obj;
            return Objects.equals(this.type, dragType.type) && Objects.equals(this.allocator, dragType.allocator) && Objects.equals(this.brightness, dragType.brightness);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.type, this.allocator, this.brightness};
        }

        private DragType(Class<?> type, Allocator allocator, Field brightness) {
            this.type = type;
            this.allocator = allocator;
            this.brightness = brightness;
        }

        public Allocator allocator() {
            return this.allocator;
        }

        public Field brightness() {
            return this.brightness;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.type, this.allocator, this.brightness);
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), DragType.class, "type;allocator;brightness");
        }

        public Class<?> type() {
            return this.type;
        }

        static DragType read(Class<?> cls, Allocator allocator) throws ReflectiveOperationException {
            if (cls.getSuperclass() != Object.class) {
                throw new NoSuchFieldException(cls.getName());
            }
            Field field = null;
            for (Field field2 : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field2.getModifiers())) {
                    if (field != null || !field2.getName().equals("brightness") || field2.getType() != Integer.TYPE) {
                        throw new NoSuchFieldException(cls.getName() + ".brightness-only event");
                    }
                    field = field2;
                }
            }
            if (field == null) {
                throw new NoSuchFieldException(cls.getName() + ".brightness");
            }
            field.setAccessible(true);
            Object objCreate = allocator.create(cls);
            if (objCreate == null || objCreate.getClass() != cls) {
                throw new InstantiationException(cls.getName());
            }
            field.setInt(objCreate, 1);
            if (field.getInt(objCreate) != 1) {
                throw new IllegalAccessException(cls.getName() + ".brightness");
            }
            return new DragType(cls, allocator, field);
        }
    }

    CombinedBrightness(Supplier<Object> supplier) {
        this.currentSlider = supplier;
    }

    static Allocator allocator(XposedInterface xposedInterface) throws ReflectiveOperationException {
        final XposedInterface.CtorInvoker type = xposedInterface.getInvoker(Object.class.getDeclaredConstructor(new Class[0])).setType(XposedInterface.Invoker.Type.ORIGIN);
        return new Allocator() {
            @Override // dev.nonlog.colorosnative.panels.CombinedBrightness.Allocator
            public final Object create(Class cls) {
                try { return type.newInstanceSpecial(cls, Reflect.EMPTY_ARGS); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        };
    }

    void configure(Curve curve, Allocator allocator, Class<?> cls, Class<?> cls2) throws ReflectiveOperationException {
        activate(curve, new DragType[]{DragType.read(cls, allocator), DragType.read(cls2, allocator)});
    }

    private void activate(Curve curve, DragType[] dragTypeArr) {
        this.types = dragTypeArr;
        this.curve = curve;
        this.installation = "ready";
    }

    void install(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.oplus.content.OplusFeatureConfigManager");
        boolean zEquals = Boolean.TRUE.equals(clsType.getMethod("hasFeature", String.class).invoke(clsType.getMethod("getInstance", new Class[0]).invoke(null, Reflect.EMPTY_ARGS), "oplus.software.display.multibits_dimming_support"));
        this.feature = Boolean.toString(zEquals);
        if (!zEquals) {
            this.installation = "feature disabled";
            return;
        }
        Class<?> clsType2 = panelRuntime.type("com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel");
        Method declaredMethod = clsType2.getDeclaredMethod("getCurrentBrightness-EFqf-m4", new Class[0]);
        Method declaredMethod2 = clsType2.getDeclaredMethod("onDrag", panelRuntime.type("com.android.systemui.brightness.ui.viewmodel.Drag"), panelRuntime.type("kotlin.coroutines.Continuation"));
        final Field field = Reflect.field(clsType2, "minBrightness");
        final Field field2 = Reflect.field(clsType2, "maxBrightness");
        Class<?> clsType3 = panelRuntime.type("com.android.systemui.brightness.ui.viewmodel.Drag$Dragging");
        Class<?> clsType4 = panelRuntime.type("com.android.systemui.brightness.ui.viewmodel.Drag$Stopped");
        Allocator allocator = allocator(panelRuntime.module);
        DragType[] dragTypeArr = {DragType.read(clsType3, allocator), DragType.read(clsType4, allocator)};
        Class<?> clsType5 = panelRuntime.type("com.android.settingslib.display.BrightnessUtils");
        final Method declaredMethod3 = clsType5.getDeclaredMethod("convertGammaToLinearFloat", Float.TYPE, Float.TYPE, Integer.TYPE);
        final Method declaredMethod4 = clsType5.getDeclaredMethod("convertLinearToGammaFloat", Float.TYPE, Float.TYPE, Float.TYPE);
        Class<?> clsType6 = panelRuntime.type("com.android.systemui.brightness.ui.compose.BrightnessSliderKt");
        Curve curve = new Curve() {
            @Override // dev.nonlog.colorosnative.panels.CombinedBrightness.Curve
            public float linear(int i) throws ReflectiveOperationException {
                return ((Float) declaredMethod3.invoke(null, Float.valueOf(0.0f), Float.valueOf(1.0f), Integer.valueOf(i))).floatValue();
            }

            @Override // dev.nonlog.colorosnative.panels.CombinedBrightness.Curve
            public int gamma(float f) throws ReflectiveOperationException {
                return ((Integer) declaredMethod4.invoke(null, Float.valueOf(f), Float.valueOf(0.0f), Float.valueOf(1.0f))).intValue();
            }
        };
        panelRuntime.module.hook(declaredMethod).setId("native-panels:brightness-progress").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(field, field2, chain);
            }
        });
        panelRuntime.module.hook(declaredMethod2).setId("native-panels:brightness-input").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(field, field2, chain);
            }
        });
        activate(curve, dragTypeArr);
        deoptimize(panelRuntime, declaredMethod);
        deoptimize(panelRuntime, declaredMethod2);
        for (Method method : clsType6.getDeclaredMethods()) {
            if (method.getName().equals("BrightnessSliderContainer")) {
                deoptimize(panelRuntime, method);
            }
        }
        String[] strArr = {"$BrightnessSliderContainer$4$5$1$1", "$BrightnessSliderContainer$4$6$1$1"};
        for (int i = 0; i < 2; i++) {
            try {
                deoptimize(panelRuntime, panelRuntime.type(clsType6.getName() + strArr[i]).getDeclaredMethod("invokeSuspend", Object.class));
            } catch (Exception unused) {
            }
        }
    }

    public /* synthetic */ Object lambda$install$1(Field field, Field field2, XposedInterface.Chain chain) throws Throwable {
        int iIntValue = ((Integer) chain.proceed()).intValue();
        Object thisObject = chain.getThisObject();
        if (owns(thisObject) && compatible(thisObject, field, field2)) {
            iIntValue = display(thisObject, iIntValue);
        }
        return Integer.valueOf(iIntValue);
    }

    public /* synthetic */ Object lambda$install$2(Field field, Field field2, XposedInterface.Chain chain) throws Throwable {
        Object arg = chain.getArg(0);
        Object thisObject = chain.getThisObject();
        Object objDrag = (owns(thisObject) && compatible(thisObject, field, field2)) ? drag(thisObject, arg) : arg;
        return objDrag == arg ? chain.proceed() : chain.proceed(new Object[]{objDrag, chain.getArg(1)});
    }

    private static void deoptimize(PanelRuntime panelRuntime, Method method) {
        try {
            panelRuntime.module.deoptimize(method);
        } catch (RuntimeException unused) {
        }
    }

    private static boolean compatible(Object obj, Field field, Field field2) {
        try {
            return field.getInt(obj) == 0 && field2.getInt(obj) == MAX;
        } catch (Exception unused) {
        }
        return false;
    }

    private boolean owns(Object obj) {
        return obj != null && this.currentSlider.get() == obj;
    }

    void failed(Throwable th) {
        this.curve = null;
        this.installation = "failed: " + th;
    }

    String report() {
        return "QS brightness: " + this.installation + " multibits=" + this.feature + " owner=" + (this.currentSlider.get() != null) + " read(native/ui)=" + this.lastDisplayNative + "/" + this.lastDisplayUi + " drag(ui/native)=" + this.lastDragUi + "/" + this.lastDragNative;
    }

    int display(Object obj, int i) {
        Curve curve = this.curve;
        if (curve != null && owns(obj) && i >= 0 && i <= MAX) {
            try {
                float fLinear = curve.linear(i);
                if (Float.isFinite(fLinear) && fLinear >= 0.0f && fLinear <= 1.0f) {
                    int iRound = Math.round(fLinear * 65535.0f);
                    this.lastDisplayNative = i;
                    this.lastDisplayUi = iRound;
                    return iRound;
                }
            } catch (Exception unused) {
            }
        }
        return i;
    }

    Object drag(Object obj, Object obj2) {
        int iGamma;
        Object objCreate;
        Curve curve = this.curve;
        if (curve != null && owns(obj) && obj2 != null) {
            for (DragType dragType : this.types) {
                if (obj2.getClass() == dragType.type()) {
                    try {
                        int i = dragType.brightness().getInt(obj2);
                        if (i < 0 || i > MAX || (iGamma = curve.gamma(i / 65535.0f)) < 0 || iGamma > MAX || (objCreate = dragType.allocator().create(dragType.type())) == null || objCreate.getClass() != dragType.type() || objCreate == obj2) {
                            break;
                            
// unreachable:                             break;
                            
// unreachable:                             break;
                            
// unreachable:                             break;
                        }
                        dragType.brightness().setInt(objCreate, iGamma);
                        this.lastDragUi = i;
                        this.lastDragNative = iGamma;
                        return objCreate;
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return obj2;
    }
}
