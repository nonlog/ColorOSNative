package dev.nonlog.colorosnative.panels;

import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

final class CombinedEditorTiles {
    private static final long QUERY_TIMEOUT_MS = 4000;
    private Method allTiles;
    private Method clearQuery;
    private int completed;
    private Method currentSpecs;
    private Field currentTiles;
    private Method currentUser;
    private int customFiltered;
    private Class<?> customTile;
    private Method dataAppIcon;
    private Method dataAppName;
    private Method dataCategory;
    private Constructor<?> dataConstructor;
    private Method dataIcon;
    private Method dataLabel;
    private Method dataSpec;
    private Method destroyTile;
    private Method editingState;
    private int filtered;
    private Method flowValue;
    private Method iconDrawable;
    private Method iconProvider;
    private int icons;
    private Method infoSpec;
    private Method infoState;
    private Method infoVisible;
    private int labels;
    private Method listen;
    private Class<?> listenerType;
    private Constructor<?> loadedDescription;
    private Constructor<?> loadedIcon;
    private Constructor<?> loadedText;
    private Method mappedSpecs;
    private Constructor<?> mapperConstructor;
    private Method providerIcon;
    private int queries;
    private Method query;
    private Field queryCache;
    private Field queryHandler;
    private final PanelRuntime runtime;
    private volatile Session session;
    private Method specName;
    private XposedInterface.Invoker<?, Method> startOriginal;
    private Field stateLabel;
    private Field stateValue;
    private Field stateSpec;
    private Method stateCopy;
    private volatile Catalog warmCatalog;
    private volatile Session warmFallbackSession;
    private volatile int warmUser = -1;
    private volatile Configuration warmConfig;
    private volatile boolean warming;
    private volatile boolean tilesFlowPrewarmed;
    private volatile WeakReference<Object> lastEditVmRef;
    private Field vmTilesField;
    private Field vmAppScopeField;
    private Constructor<?> vmFlatMapCtor;
    private Method stateFlowMutableOf;
    private Method flowTransformLatest;
    private Method flowStateIn;
    private Object sharingEagerly;
    private volatile String status = "not installed";
    private Method tileDestroyed;
    private Method tileMappers;
    private Method userContext;
    private final Map<Object, String> dataSpecCache = Collections.synchronizedMap(new WeakHashMap<>());
    private final Map<Object, Object> flattenedIconCache = Collections.synchronizedMap(new WeakHashMap<>());
    private Class<?> loadedIconClass;
    private Method loadedIconGetDrawable;
    private Method loadedIconGetDesc;

    CombinedEditorTiles(PanelRuntime panelRuntime) {
        this.runtime = panelRuntime;
    }

    void install() throws ReflectiveOperationException {
        Class<?> clsType = this.runtime.type("com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel");
        this.editingState = clsType.getMethod("isEditing", new Class[0]);
        try {
            this.vmTilesField = Reflect.field(clsType, "tiles");
            this.vmAppScopeField = Reflect.field(clsType, "applicationScope");
            Class<?> flatMapCls = this.runtime.type("com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel$special$$inlined$flatMapLatest$1");
            this.vmFlatMapCtor = flatMapCls.getDeclaredConstructor(clsType, this.runtime.type("kotlin.coroutines.Continuation"));
            this.vmFlatMapCtor.setAccessible(true);
            this.stateFlowMutableOf = this.runtime.type("kotlinx.coroutines.flow.StateFlowKt").getMethod("MutableStateFlow", Object.class);
            Class<?> flowCls = this.runtime.type("kotlinx.coroutines.flow.Flow");
            this.flowTransformLatest = this.runtime.type("kotlinx.coroutines.flow.FlowKt").getMethod("transformLatest", flowCls, this.runtime.type("kotlin.jvm.functions.Function3"));
            Object sharingComp = this.runtime.type("kotlinx.coroutines.flow.SharingStarted").getField("Companion").get(null);
            this.sharingEagerly = sharingComp.getClass().getMethod("getEagerly", new Class[0]).invoke(sharingComp, Reflect.EMPTY_ARGS);
            this.flowStateIn = this.runtime.type("kotlinx.coroutines.flow.FlowKt").getMethod("stateIn", flowCls, this.runtime.type("kotlinx.coroutines.CoroutineScope"), this.runtime.type("kotlinx.coroutines.flow.SharingStarted"), Object.class);
        } catch (Throwable ignored) {
        }
        Field field = Reflect.field(clsType, "currentTilesInteractor");
        this.currentTiles = field;
        Class<?> type = field.getType();
        this.currentUser = type.getMethod("getUserId", new Class[0]);
        this.userContext = type.getMethod("getUserContext", new Class[0]);
        this.currentSpecs = type.getMethod("getCurrentTilesSpecs", new Class[0]);
        this.flowValue = this.runtime.type("kotlinx.coroutines.flow.StateFlow").getMethod("getValue", new Class[0]);
        Class<?> clsType2 = this.runtime.type("com.android.systemui.qs.pipeline.shared.TileSpec");
        this.specName = clsType2.getMethod("getSpec", new Class[0]);
        Class<?> clsType3 = this.runtime.type("com.oplus.systemui.qs.customize.OplusTileQueryHelper");
        this.listenerType = this.runtime.type("com.android.systemui.plugins.qs.QSTileQueryHelper$ColorTileStateListener");
        this.query = clsType3.getMethod("queryTiles", new Class[0]);
        this.clearQuery = clsType3.getMethod("clearCacheTile", new Class[0]);
        this.listen = clsType3.getMethod("setColorTileStateListener", this.listenerType);
        this.allTiles = clsType3.getMethod("getAllTiles", new Class[0]);
        this.queryHandler = Reflect.field(clsType3, "mBgHandler");
        this.queryCache = Reflect.field(clsType3, "mCacheTiles");
        Class<?> clsType4 = this.runtime.type("com.android.systemui.plugins.qs.QSTile");
        this.tileDestroyed = clsType4.getMethod("isDestroyed", new Class[0]);
        this.destroyTile = clsType4.getMethod("destroy", new Class[0]);
        this.customTile = this.runtime.type("com.android.systemui.qs.external.CustomTile");
        Class<?> clsType5 = this.runtime.type("com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider");
        this.mapperConstructor = clsType5.getConstructor(Resources.class);
        this.tileMappers = clsType5.getMethod("getTileMappers", new Class[0]);
        this.mappedSpecs = this.runtime.type("javax.inject.Provider").getMethod("get", new Class[0]);
        Class<?> clsType6 = this.runtime.type("com.android.systemui.plugins.qs.QSTileQueryHelper$OplusTileInfo");
        this.infoSpec = clsType6.getMethod("getSpec", new Class[0]);
        this.infoState = clsType6.getMethod("getState", new Class[0]);
        this.infoVisible = clsType6.getMethod("getVisible", new Class[0]);
        Class<?> clsType7 = this.runtime.type("com.android.systemui.plugins.qs.QSTile$State");
        this.stateLabel = clsType7.getField("label");
        this.stateValue = clsType7.getField("state");
        this.stateSpec = clsType7.getField("spec");
        this.stateCopy = clsType7.getMethod("copy", new Class[0]);
        this.iconProvider = this.runtime.type("com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt").getMethod("toIconProvider", clsType7);
        this.providerIcon = this.runtime.type("com.android.systemui.qs.panels.ui.viewmodel.IconProvider").getMethod("getIcon", new Class[0]);
        this.iconDrawable = this.runtime.type("com.android.systemui.plugins.qs.QSTile$Icon").getMethod("getDrawable", Context.class);
        Class<?> clsType8 = this.runtime.type("com.android.systemui.common.shared.model.Icon");
        Class<?> clsType9 = this.runtime.type("com.android.systemui.common.shared.model.Text");
        Class<?> clsType10 = this.runtime.type("com.android.systemui.common.shared.model.ContentDescription");
        this.loadedIconClass = this.runtime.type(clsType8.getName() + "$Loaded");
        this.loadedIcon = this.loadedIconClass.getConstructor(Drawable.class, clsType10);
        try {
            this.loadedIconGetDrawable = this.loadedIconClass.getMethod("getDrawable", new Class[0]);
            this.loadedIconGetDesc = this.loadedIconClass.getMethod("getContentDescription", new Class[0]);
        } catch (Throwable ignored) {}
        this.loadedText = this.runtime.type(clsType9.getName() + "$Loaded").getConstructor(String.class);
        this.loadedDescription = this.runtime.type(clsType10.getName() + "$Loaded").getConstructor(String.class);
        Class<?> clsType11 = this.runtime.type("com.android.systemui.qs.panels.shared.model.EditTileData");
        Class<?> clsType12 = this.runtime.type("com.android.systemui.qs.shared.model.TileCategory");
        this.dataConstructor = clsType11.getConstructor(clsType2, clsType8, clsType9, clsType9, clsType8, clsType12);
        this.dataSpec = clsType11.getMethod("getTileSpec", new Class[0]);
        this.dataIcon = clsType11.getMethod("getIcon", new Class[0]);
        this.dataLabel = clsType11.getMethod("getLabel", new Class[0]);
        this.dataAppName = clsType11.getMethod("getAppName", new Class[0]);
        this.dataAppIcon = clsType11.getMethod("getAppIcon", new Class[0]);
        this.dataCategory = clsType11.getMethod("getCategory", new Class[0]);
        this.specName.setAccessible(true);
        this.dataConstructor.setAccessible(true);
        this.dataSpec.setAccessible(true);
        this.dataIcon.setAccessible(true);
        this.dataLabel.setAccessible(true);
        this.dataAppName.setAccessible(true);
        this.dataAppIcon.setAccessible(true);
        this.dataCategory.setAccessible(true);
        Constructor<?> constructor = this.runtime.type("com.android.systemui.qs.panels.domain.model.EditTilesModel").getConstructor(List.class, List.class);
        Method method = clsType.getMethod("startEditing", new Class[0]);
        this.startOriginal = this.runtime.module.getInvoker(method).setType(XposedInterface.Invoker.Type.ORIGIN);
        this.runtime.module.hook(method).setId("native-panels:edit-query").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$0(chain);
            }
        });
        this.runtime.module.hook(clsType.getMethod("stopEditing", new Class[0])).setId("native-panels:edit-query-cancel").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(chain);
            }
        });
        this.runtime.module.hook(constructor).setId("native-panels:edit-tile-metadata").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(chain);
            }
        });
        for (Constructor<?> vmCtor : clsType.getDeclaredConstructors()) {
            this.runtime.module.hook(vmCtor).setId("native-panels:edit-vm-warm").intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    Object r = chain.proceed();
                    Object self = chain.getThisObject();
                    if (self != null) {
                        if (lastEditVmRef == null || lastEditVmRef.get() != self) {
                            lastEditVmRef = new WeakReference<>(self);
                        }
                        scheduleWarm(280L);
                    }
                    return r;
                }
            });
        }
        deoptimize("com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor", "getTilesToEdit");
        deoptimize("com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor$getTilesToEdit$1", "invokeSuspend");
        deoptimize("com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel", "onButtonClick");
        deoptimize("com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel$onButtonClick$1", "invokeSuspend");
        try {
            installRecorderPreview(type, clsType4, clsType7, clsType2, clsType8, clsType12);
        } catch (Exception unused) {
        }
        this.status = "ready";
    }

    public /* synthetic */ Object lambda$install$0(XposedInterface.Chain chain) throws Throwable {
        if (!this.runtime.combinedQs.layout.hasCombinedGrid()) {
            return chain.proceed();
        }
        Object thisObject = chain.getThisObject();
        if (this.lastEditVmRef == null || this.lastEditVmRef.get() != thisObject) {
            this.lastEditVmRef = new WeakReference<>(thisObject);
        }
        try {
            if (!Boolean.TRUE.equals(this.flowValue.invoke(this.editingState.invoke(thisObject, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS))) {
                if (this.session != null && this.session.owner.get() == thisObject && this.session.gate.pending() && this.session.current()) {
                    return null;
                }
                cancel();
                Object source = this.currentTiles.get(thisObject);
                int userId = ((Integer) this.flowValue.invoke(this.currentUser.invoke(source, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).intValue();
                Context ctx = (Context) this.flowValue.invoke(this.userContext.invoke(source, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS);
                Configuration curCfg = ctx.getResources().getConfiguration();
                Catalog cached = this.warmCatalog;
                if (cached != null && this.warmUser == userId && this.warmConfig != null && this.warmConfig.equals(curCfg)) {
                    LinkedHashSet<String> freshSelected = new LinkedHashSet<>();
                    for (Object specObj : (List<?>) this.currentSpecs.invoke(source, Reflect.EMPTY_ARGS)) {
                        freshSelected.add((String) this.specName.invoke(specObj, Reflect.EMPTY_ARGS));
                    }
                    Catalog instantCatalog = new Catalog(cached.available(), Collections.unmodifiableSet(freshSelected), cached.presentation(), cached.aliases());
                    Session instantSession = new Session(thisObject, source, ctx, userId, null);
                    instantSession.catalog = instantCatalog;
                    instantSession.opened = true;
                    this.session = instantSession;
                    this.completed++;
                    this.status = "ready";
                    try {
                        this.startOriginal.invoke(thisObject, Reflect.EMPTY_ARGS);
                    } catch (Throwable th) {
                        this.status = "could not open warm editor: " + th;
                    }
                    return null;
                }
                begin(thisObject);
                return null;
            }
        } catch (Exception e) {
            cancel();
            this.status = "query unavailable: " + e;
            this.runtime.module.log(5, "ColorOSNative-Panels", "Editor tile query", e);
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$1(XposedInterface.Chain chain) throws Throwable {
        if (this.session != null && this.session.owner.get() == chain.getThisObject()) {
            cancel();
        }
        Object res = chain.proceed();
        scheduleWarm(1800L);
        return res;
    }

    public /* synthetic */ Object lambda$install$2(XposedInterface.Chain chain) throws Throwable {
        Object[] objArr;
        Session session = this.session;
        boolean usingWarmFallback = false;
        if (session == null || session.catalog == null) {
            Session fb = this.warmFallbackSession;
            if (fb != null && fb.catalog != null && AospPanelsBridge.isCombinedQsEnabled() && fb.userId == this.warmUser && this.warmConfig != null && fb.context != null && fb.context.getResources().getConfiguration().diff(this.warmConfig) == 0) {
                session = fb;
                usingWarmFallback = true;
            }
        }
        if (session == null || session.catalog == null || (!usingWarmFallback && !session.current())) {
            return chain.proceed();
        }
        try {
            List<?> listPresentPlatform = presentPlatform((List) chain.getArg(0), session);
            objArr = new Object[]{listPresentPlatform, presentCustom((List) chain.getArg(1), listPresentPlatform, session)};
        } catch (Exception e) {
            this.status = "metadata unavailable: " + e;
            objArr = null;
        }
        return objArr == null ? chain.proceed() : chain.proceed(objArr);
    }

    private void installRecorderPreview(Class<?> cls, Class<?> cls2, Class<?> cls3, Class<?> cls4, Class<?> cls5, Class<?> cls6) throws ReflectiveOperationException {
        Class<?> clsType = this.runtime.type("androidx.compose.ui.text.AnnotatedString");
        Constructor<?> constructor = this.runtime.type("com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel").getConstructor(cls4, cls5, clsType, clsType, clsType, cls5, Boolean.TYPE, Boolean.TYPE, Set.class, cls6);
        final Method method = cls.getMethod("getCurrentQSTiles", new Class[0]);
        final Method method2 = cls2.getMethod("getTileSpec", new Class[0]);
        final Method method3 = cls2.getMethod("getState", new Class[0]);
        final Field field = cls3.getField("dualTarget");
        this.runtime.module.hook(constructor).setId("native-panels:edit-recorder-targets").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installRecorderPreview$3(method, method2, field, method3, chain);
            }
        });
        deoptimize("com.android.systemui.qs.panels.ui.viewmodel.UnloadedEditTileViewModel", "load");
    }

    public /* synthetic */ Object lambda$installRecorderPreview$3(Method method, Method method2, Field field, Method method3, XposedInterface.Chain chain) throws Throwable {
        Session session = this.session;
        if (session == null || !((Boolean) chain.getArg(6)).booleanValue() || ((Boolean) chain.getArg(7)).booleanValue()) {
            return chain.proceed();
        }
        String str = (String) this.specName.invoke(chain.getArg(0), Reflect.EMPTY_ARGS);
        if (!CombinedTileClicks.recorderSpec(str) || !session.current()) {
            return chain.proceed();
        }
        for (Object obj : (List) method.invoke(session.source, Reflect.EMPTY_ARGS)) {
            if (CombinedTileClicks.recorderBackend(str, obj.getClass().getName()) && str.equals(method2.invoke(obj, Reflect.EMPTY_ARGS)) && field.getBoolean(method3.invoke(obj, Reflect.EMPTY_ARGS))) {
                Object[] array = chain.getArgs().toArray();
                array[7] = true;
                return chain.proceed(array);
            }
        }
        return chain.proceed();
    }

    private void begin(Object obj) throws ReflectiveOperationException {
        Object obj2 = this.currentTiles.get(obj);
        int iIntValue = ((Integer) this.flowValue.invoke(this.currentUser.invoke(obj2, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).intValue();
        Context context = (Context) this.flowValue.invoke(this.userContext.invoke(obj2, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS);
        Object obj3 = this.runtime.graph;
        if (obj3 == null) {
            throw new IllegalStateException("SystemUI graph is not ready");
        }
        Object objInvoke = Reflect.method(obj3.getClass(), "oplusTileQueryHelperFactory", new Class[0]).invoke(obj3, Reflect.EMPTY_ARGS);
        Object objInvoke2 = objInvoke.getClass().getMethod("create", new Class[0]).invoke(objInvoke, Reflect.EMPTY_ARGS);
        final Handler handler = (Handler) this.queryHandler.get(objInvoke2);
        final Session session = new Session(obj, obj2, context, iIntValue, objInvoke2);
        this.session = session;
        try {
            this.listen.invoke(objInvoke2, Proxy.newProxyInstance(this.runtime.loader, new Class[]{this.listenerType}, new InvocationHandler() {
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj4, Method method, Object[] objArr) throws Throwable {
                    return lambda$begin$4(session, obj4, method, objArr);
                }
            }));
            this.queries++;
            this.status = "querying";
            this.runtime.main.postDelayed(session.timeout, QUERY_TIMEOUT_MS);
            this.query.invoke(objInvoke2, Reflect.EMPTY_ARGS);
        } finally {
            handler.post(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$begin$6(handler, session); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        }
    }

    public /* synthetic */ Object lambda$begin$4(Session session, Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getName().equals("onStockTilesChanged")) {
            if (!session.gate.pending() || !session.current() || session.helper == null) {
                return null;
            }
            try {
                session.gate.complete(snapshot(session));
            } catch (Exception e) {
                this.status = "metadata query failed: " + e;
                session.gate.timeout();
            }
        }
        if (method.getName().equals("hashCode")) {
            return Integer.valueOf(System.identityHashCode(obj));
        }
        if (method.getName().equals("equals")) {
            return Boolean.valueOf(obj == objArr[0]);
        }
        if (method.getName().equals("toString")) {
            return "NativePanelsEditorQuery";
        }
        return null;
    }

    public /* synthetic */ void lambda$begin$5(final Session session) throws Throwable {
        Handler handler = this.runtime.main;
        Objects.requireNonNull(session);
        handler.post(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                session.drained();
            }
        });
    }

    public /* synthetic */ void lambda$begin$6(Handler handler, final Session session) throws Throwable {
        handler.post(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$begin$5(session); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    private Catalog snapshot(Session session) throws ReflectiveOperationException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = ((List) this.currentSpecs.invoke(session.source, Reflect.EMPTY_ARGS)).iterator();
        while (it.hasNext()) {
            linkedHashSet2.add((String) this.specName.invoke(it.next(), Reflect.EMPTY_ARGS));
        }
        for (Object obj : (List) this.allTiles.invoke(session.helper, Reflect.EMPTY_ARGS)) {
            String str = (String) this.infoSpec.invoke(obj, Reflect.EMPTY_ARGS);
            if (str != null && !str.isEmpty()) {
                if (((Boolean) this.infoVisible.invoke(obj, Reflect.EMPTY_ARGS)).booleanValue()) {
                    linkedHashSet.add(str);
                }
                if (!str.startsWith("custom(")) {
                    Object objInvoke = this.infoState.invoke(obj, Reflect.EMPTY_ARGS);
                    Object objNewInstance = null;
                    CharSequence charSequence = objInvoke == null ? null : (CharSequence) this.stateLabel.get(objInvoke);
                    if (charSequence != null && charSequence.length() != 0) {
                        String string = charSequence.toString();
                        try {
                            Object stateForIcon = objInvoke;
                            if (objInvoke != null && this.stateCopy != null) {
                                Object copiedState = this.stateCopy.invoke(objInvoke, Reflect.EMPTY_ARGS);
                                if (copiedState != null) {
                                    if (this.stateSpec != null) {
                                        this.stateSpec.set(copiedState, str);
                                    }
                                    if (this.stateValue != null) {
                                        this.stateValue.setInt(copiedState, 2);
                                    }
                                    stateForIcon = copiedState;
                                }
                            }
                            Object objInvoke2 = this.providerIcon.invoke(this.iconProvider.invoke(null, stateForIcon), Reflect.EMPTY_ARGS);
                            Drawable drawableIndependentIcon = independentIcon(objInvoke2 == null ? null : (Drawable) this.iconDrawable.invoke(objInvoke2, session.context), session.context.getResources());
                            if (drawableIndependentIcon != null) {
                                objNewInstance = this.loadedIcon.newInstance(drawableIndependentIcon, this.loadedDescription.newInstance(string));
                                this.icons++;
                            }
                        } catch (Exception unused) {
                        }
                        linkedHashMap.put(str, new Presentation(objNewInstance, this.loadedText.newInstance(string)));
                        this.labels++;
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        try {
            for (Map.Entry<?, ?> entry : ((Map<?, ?>) this.tileMappers.invoke(this.mapperConstructor.newInstance(session.context.getResources()), Reflect.EMPTY_ARGS)).entrySet()) {
                Object key = entry.getKey();
                if (key instanceof String) {
                    String str2 = (String) key;
                    if (str2.startsWith("custom(")) {
                        Object objInvoke3 = this.mappedSpecs.invoke(entry.getValue(), Reflect.EMPTY_ARGS);
                        if (objInvoke3 instanceof List) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = ((List) objInvoke3).iterator();
                            while (it2.hasNext()) {
                                arrayList.add((String) it2.next());
                            }
                            linkedHashMap2.put(str2, Collections.unmodifiableList(arrayList));
                        }
                    }
                }
            }
        } catch (Exception e) {
            linkedHashMap2.clear();
            this.runtime.module.log(5, "ColorOSNative-Panels", "Editor service aliases", e);
        }
        return new Catalog(Collections.unmodifiableSet(linkedHashSet), Collections.unmodifiableSet(linkedHashSet2), Collections.unmodifiableMap(linkedHashMap), Collections.unmodifiableMap(linkedHashMap2));
    }

    static boolean keepPlatform(String str, Set<String> set, Set<String> set2) {
        if (str != null) {
            return str.startsWith("custom(") || set.contains(str) || set2.contains(str);
        }
        return false;
    }

    private String resolveEditDataSpec(Object obj) throws ReflectiveOperationException {
        if (obj == null) {
            return null;
        }
        String cached = this.dataSpecCache.get(obj);
        if (cached != null) {
            return cached;
        }
        Object specObj = this.dataSpec.invoke(obj, Reflect.EMPTY_ARGS);
        String str = specObj == null ? null : (String) this.specName.invoke(specObj, Reflect.EMPTY_ARGS);
        if (str != null) {
            this.dataSpecCache.put(obj, str);
        }
        return str;
    }

    List<?> presentPlatform(List<?> list, Session session) throws ReflectiveOperationException {
        Catalog catalog = session.catalog;
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            String str = resolveEditDataSpec(obj);
            if (!keepPlatform(str, catalog.available, catalog.selected)) {
                this.filtered++;
            } else {
                Object cachedOut = session.presentedPlatformCache.get(obj);
                if (cachedOut != null) {
                    arrayList.add(cachedOut);
                } else {
                    Presentation presentation = (Presentation) catalog.presentation.get(str);
                    Object outObj;
                    if (presentation == null || str.startsWith("custom(")) {
                        outObj = obj;
                    } else {
                        Resources res = session.context.getResources();
                        Object rawIcon = presentation.icon != null ? presentation.icon : this.dataIcon.invoke(obj, Reflect.EMPTY_ARGS);
                        Object rawAppIcon = this.dataAppIcon.invoke(obj, Reflect.EMPTY_ARGS);
                        outObj = this.dataConstructor.newInstance(this.dataSpec.invoke(obj, Reflect.EMPTY_ARGS), flattenAdaptiveIcon(rawIcon, res), presentation.label != null ? presentation.label : this.dataLabel.invoke(obj, Reflect.EMPTY_ARGS), this.dataAppName.invoke(obj, Reflect.EMPTY_ARGS), flattenAdaptiveIcon(rawAppIcon, res), this.dataCategory.invoke(obj, Reflect.EMPTY_ARGS));
                        this.dataSpecCache.put(outObj, str);
                    }
                    session.presentedPlatformCache.put(obj, outObj);
                    arrayList.add(outObj);
                }
            }
        }
        return arrayList;
    }

    private Object flattenAdaptiveIcon(Object iconObj, Resources res) {
        if (iconObj == null || res == null || this.loadedIconClass == null || this.loadedIconGetDrawable == null || !this.loadedIconClass.isInstance(iconObj)) {
            return iconObj;
        }
        Object cached = this.flattenedIconCache.get(iconObj);
        if (cached != null) {
            return cached;
        }
        try {
            Drawable d = (Drawable) this.loadedIconGetDrawable.invoke(iconObj, Reflect.EMPTY_ARGS);
            if (!(d instanceof AdaptiveIconDrawable)) {
                return iconObj;
            }
            // Pre-rasterize AdaptiveIconDrawable ONCE into a BitmapDrawable to bypass ColorOS
            // AdaptiveIconDrawableExtImpl.hookDraw CPU software rasterization (48.5% UI-thread jank)
            int sz = Math.max(64, Math.min(128, Math.round(res.getDisplayMetrics().density * 28f)));
            Bitmap bmp = Bitmap.createBitmap(sz, sz, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bmp);
            Drawable.ConstantState cs = d.getConstantState();
            Drawable copy = cs != null ? cs.newDrawable(res).mutate() : d;
            android.graphics.Rect savedBounds = cs == null ? d.copyBounds() : null;
            try {
                copy.setBounds(0, 0, sz, sz);
                copy.draw(canvas);
            } finally {
                if (savedBounds != null) {
                    d.setBounds(savedBounds);
                }
            }
            Object desc = this.loadedIconGetDesc != null ? this.loadedIconGetDesc.invoke(iconObj, Reflect.EMPTY_ARGS) : null;
            Object flat = this.loadedIcon.newInstance(new BitmapDrawable(res, bmp), desc);
            this.flattenedIconCache.put(iconObj, flat);
            return flat;
        } catch (Throwable ignored) {
            return iconObj;
        }
    }

    List<?> presentCustom(List<?> list, List<?> list2, Session session) throws ReflectiveOperationException {
        Catalog catalog = session.catalog;
        Resources res = session.context.getResources();
        LinkedHashSet linkedHashSet = new LinkedHashSet(catalog.selected);
        Iterator<?> it = list2.iterator();
        while (it.hasNext()) {
            String s = resolveEditDataSpec(it.next());
            if (s != null) linkedHashSet.add(s);
        }
        Iterator<?> it2 = list.iterator();
        while (it2.hasNext()) {
            String s = resolveEditDataSpec(it2.next());
            if (s != null) linkedHashSet.add(s);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            String str = resolveEditDataSpec(obj);
            List<String> list3 = (List) catalog.aliases.get(str);
            boolean z = list3 == null || catalog.selected.contains(str) || list3.contains(str);
            if (!z) {
                for (String str2 : list3) {
                    if (catalog.available.contains(str2) && !linkedHashSet.contains(str2)) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                Object outObj = obj;
                try {
                    Object origIcon = this.dataIcon.invoke(obj, Reflect.EMPTY_ARGS);
                    Object origAppIcon = this.dataAppIcon.invoke(obj, Reflect.EMPTY_ARGS);
                    Object flatIcon = flattenAdaptiveIcon(origIcon, res);
                    Object flatAppIcon = flattenAdaptiveIcon(origAppIcon, res);
                    if (flatIcon != origIcon || flatAppIcon != origAppIcon) {
                        outObj = this.dataConstructor.newInstance(
                            this.dataSpec.invoke(obj, Reflect.EMPTY_ARGS),
                            flatIcon,
                            this.dataLabel.invoke(obj, Reflect.EMPTY_ARGS),
                            this.dataAppName.invoke(obj, Reflect.EMPTY_ARGS),
                            flatAppIcon,
                            this.dataCategory.invoke(obj, Reflect.EMPTY_ARGS)
                        );
                        this.dataSpecCache.put(outObj, str);
                    }
                } catch (Throwable ignored) {}
                arrayList.add(outObj);
            } else {
                this.customFiltered++;
            }
        }
        return arrayList;
    }

    static Drawable independentIcon(Drawable drawable, Resources resources) {
        if (drawable == null || drawable.getConstantState() == null) {
            return null;
        }
        return drawable.getConstantState().newDrawable(resources).mutate();
    }

    void destroyOrphanedTiles(Object obj) throws ReflectiveOperationException {
        Object obj2 = null;
        for (Object obj3 : new ArrayList(((Map) this.queryCache.get(obj)).values())) {
            try {
                if (!this.customTile.isInstance(obj3) && !Boolean.TRUE.equals(this.tileDestroyed.invoke(obj3, Reflect.EMPTY_ARGS))) {
                    this.destroyTile.invoke(obj3, Reflect.EMPTY_ARGS);
                }
            } catch (Exception e) {
                if (obj2 == null) {
                    obj2 = e;
                }
            }
        }
        if (obj2 instanceof ReflectiveOperationException) {
            throw ((ReflectiveOperationException) obj2);
        }
        if (obj2 instanceof RuntimeException) {
            throw ((RuntimeException) obj2);
        }
    }

    void scheduleWarm(long delayMs) {
        this.runtime.main.postDelayed(new Runnable() {
            @Override
            public void run() {
                warmAsync();
            }
        }, delayMs);
    }

    public void ensureWarm() {
        if (this.warmCatalog == null && !this.warming && this.session == null) {
            warmAsync();
        }
    }

    private void installEagerTilesFlowIfNeeded(Object vm, Session readyWarmSession) {
        // Keep only the warmFallbackSession snapshot without replacing EditModeViewModel.tiles with an
        // always-active SharingStarted.Eagerly MutableStateFlow(TRUE): keeping the 50+ tile edit pipeline
        // running 24/7 outside Edit Mode caused continuous background CustomTile Icon.loadDrawable
        // AssetManager mutex contention on 120Hz Control Center swipes.
        if (readyWarmSession != null) {
            this.warmFallbackSession = readyWarmSession;
        }
    }

    void warmAsync() {
        boolean editingNow = false;
        try {
            editingNow = this.runtime.combinedQs.layout.isEditing();
        } catch (Throwable ignored) {
        }
        if (this.session != null || this.warming || editingNow) {
            return;
        }
        float curQsExp = AospPanelsBridge.currentQsExpansionFraction();
        if (curQsExp > 0.02f && curQsExp < 0.98f) {
            scheduleWarm(1500L);
            return;
        }
        if (!this.runtime.combinedQs.layout.hasCombinedGrid() || this.runtime.graph == null) {
            if (this.warmCatalog == null) {
                scheduleWarm(2000L);
            }
            return;
        }
        Object vm = this.lastEditVmRef != null ? this.lastEditVmRef.get() : null;
        if (vm == null) {
            try {
                vm = this.runtime.provider("editModeViewModelProvider");
                if (vm != null) {
                    this.lastEditVmRef = new WeakReference<>(vm);
                }
            } catch (Throwable ignored) {
            }
        }
        if (vm == null) {
            if (this.warmCatalog == null) {
                scheduleWarm(2000L);
            }
            return;
        }
        final Object targetVm = vm;
        try {
            final Object source = this.currentTiles.get(targetVm);
            final int userId = ((Integer) this.flowValue.invoke(this.currentUser.invoke(source, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).intValue();
            final Context context = (Context) this.flowValue.invoke(this.userContext.invoke(source, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS);
            Object factory = Reflect.method(this.runtime.graph.getClass(), "oplusTileQueryHelperFactory", new Class[0]).invoke(this.runtime.graph, Reflect.EMPTY_ARGS);
            final Object helper = factory.getClass().getMethod("create", new Class[0]).invoke(factory, Reflect.EMPTY_ARGS);
            final Handler bgHandler = (Handler) this.queryHandler.get(helper);
            final Session warmSession = new Session(targetVm, source, context, userId, helper);
            this.warming = true;
            final boolean[] warmFinished = new boolean[]{false};
            final Runnable finishWarm = new Runnable() {
                @Override
                public void run() {
                    if (warmFinished[0]) {
                        return;
                    }
                    warmFinished[0] = true;
                    runtime.main.removeCallbacks(this);
                    warming = false;
                    warmSession.cleanup();
                    Catalog cat = warmCatalog;
                    if (cat != null) {
                        Session fb = new Session(targetVm, source, context, userId, null);
                        fb.catalog = cat;
                        fb.opened = true;
                        warmFallbackSession = fb;
                        installEagerTilesFlowIfNeeded(targetVm, fb);
                    }
                }
            };
            this.listen.invoke(helper, Proxy.newProxyInstance(this.runtime.loader, new Class[]{this.listenerType}, new InvocationHandler() {
                @Override
                public Object invoke(Object proxy, Method m, Object[] args) throws Throwable {
                    String mn = m.getName();
                    if ("onStockTilesChanged".equals(mn)) {
                        try {
                            Catalog cat = snapshot(warmSession);
                            warmCatalog = cat;
                            warmUser = userId;
                            warmConfig = new Configuration(context.getResources().getConfiguration());
                        } catch (Throwable ignored) {
                        } finally {
                            runtime.main.post(finishWarm);
                        }
                        return null;
                    }
                    if ("hashCode".equals(mn)) return Integer.valueOf(System.identityHashCode(proxy));
                    if ("equals".equals(mn)) return Boolean.valueOf(proxy == args[0]);
                    if ("toString".equals(mn)) return "NativePanelsWarmQuery";
                    return null;
                }
            }));
            this.runtime.main.postDelayed(finishWarm, QUERY_TIMEOUT_MS);
            this.query.invoke(helper, Reflect.EMPTY_ARGS);
            if (bgHandler != null) {
                bgHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (warming) runtime.main.post(finishWarm);
                    }
                }, QUERY_TIMEOUT_MS);
            }
        } catch (Throwable ignored) {
            this.warming = false;
        }
    }

    private void cancel() {
        Session session = this.session;
        this.session = null;
        if (session != null) {
            this.runtime.main.removeCallbacks(session.timeout);
            session.gate.cancel();
        }
    }

    private void deoptimize(String str, String str2) {
        try {
            for (Method method : this.runtime.type(str).getDeclaredMethods()) {
                if (method.getName().equals(str2)) {
                    this.runtime.module.deoptimize(method);
                }
            }
        } catch (Exception unused) {
        }
    }

    String report() {
        return "editor=" + this.status + " queries=" + this.queries + " completed=" + this.completed + " labels=" + this.labels + " icons=" + this.icons + " filtered=" + this.filtered + " customAliases=" + this.customFiltered;
    }

    static final class Presentation {
        private final Object icon;
        private final Object label;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Presentation)) {
                return false;
            }
            Presentation presentation = (Presentation) obj;
            return Objects.equals(this.icon, presentation.icon) && Objects.equals(this.label, presentation.label);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.icon, this.label};
        }

        Presentation(Object icon, Object label) {
            this.icon = icon;
            this.label = label;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.icon, this.label);
        }

        public Object icon() {
            return this.icon;
        }

        public Object label() {
            return this.label;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Presentation.class, "icon;label");
        }
    }

    static final class Catalog {
        private final Map<String, List<String>> aliases;
        private final Set<String> available;
        private final Map<String, Presentation> presentation;
        private final Set<String> selected;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Catalog)) {
                return false;
            }
            Catalog catalog = (Catalog) obj;
            return Objects.equals(this.available, catalog.available) && Objects.equals(this.selected, catalog.selected) && Objects.equals(this.presentation, catalog.presentation) && Objects.equals(this.aliases, catalog.aliases);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.available, this.selected, this.presentation, this.aliases};
        }

        Catalog(Set<String> available, Set<String> selected, Map<String, Presentation> presentation, Map<String, List<String>> aliases) {
            this.available = available;
            this.selected = selected;
            this.presentation = presentation;
            this.aliases = aliases;
        }

        public Map<String, List<String>> aliases() {
            return this.aliases;
        }

        public Set<String> available() {
            return this.available;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.available, this.selected, this.presentation, this.aliases);
        }

        public Map<String, Presentation> presentation() {
            return this.presentation;
        }

        public Set<String> selected() {
            return this.selected;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Catalog.class, "available;selected;presentation;aliases");
        }

        Catalog(Set<String> set, Set<String> set2, Map<String, Presentation> map) {
            this(set, set2, map, Map.of());
        }
    }

    final class Session {
        volatile Catalog catalog;
        final Configuration configuration;
        final Context context;
        final EditorQuerySession<Catalog> gate;
        Object helper;
        boolean opened;
        final WeakReference<Object> owner;
        final Object source;
        final Runnable timeout;
        final int user;
        final Map<Object, Object> presentedPlatformCache = Collections.synchronizedMap(new WeakHashMap<>());

        Session(Object obj, Object obj2, Context context, int i, Object obj3) {
            this.owner = new WeakReference<>(obj);
            this.source = obj2;
            this.context = context;
            this.configuration = new Configuration(context.getResources().getConfiguration());
            this.user = i;
            this.helper = obj3;
            final EditorQuerySession<Catalog> editorQuerySession = new EditorQuerySession<>(new BooleanSupplier() {
                @Override // java.util.function.BooleanSupplier
                public final boolean getAsBoolean() {
                    return current();
                }
            }, new Consumer() {
                @Override // java.util.function.Consumer
                public final void accept(Object obj4) {
                    try { lambda$new$0((CombinedEditorTiles.Catalog) obj4); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            }, new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    try { lambda$new$1(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            }, new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    cleanup();
                }
            });
            this.gate = editorQuerySession;
            Objects.requireNonNull(editorQuerySession);
            this.timeout = new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    editorQuerySession.timeout();
                }
            };
        }

        public /* synthetic */ void lambda$new$0(Catalog catalog) throws Throwable {
            this.catalog = catalog;
            CombinedEditorTiles.this.warmCatalog = catalog;
            CombinedEditorTiles.this.warmUser = this.user;
            CombinedEditorTiles.this.warmConfig = new Configuration(this.configuration);
            Session fb = new Session(this.owner.get(), this.source, this.context, this.user, null);
            fb.catalog = catalog;
            fb.opened = true;
            CombinedEditorTiles.this.warmFallbackSession = fb;
            CombinedEditorTiles.this.installEagerTilesFlowIfNeeded(this.owner.get(), fb);
            CombinedEditorTiles.this.completed++;
            CombinedEditorTiles.this.status = "ready";
            open();
        }

        public /* synthetic */ void lambda$new$1() throws Throwable {
            CombinedEditorTiles.this.status = "native query timed out";
            open();
        }

        boolean current() {
            if (CombinedEditorTiles.this.session == this && this.owner.get() != null && CombinedEditorTiles.this.runtime.combinedQs.layout.hasCombinedGrid() && ((this.opened || CombinedEditorTiles.this.runtime.combinedQs.layout.gridVisible()) && !CombinedEditorTiles.this.runtime.locked() && this.configuration.equals(this.context.getResources().getConfiguration()))) {
                try {
                    if (this.user == ((Integer) CombinedEditorTiles.this.flowValue.invoke(CombinedEditorTiles.this.currentUser.invoke(this.source, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS)).intValue()) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            return false;
        }

        void open() {
            CombinedEditorTiles.this.runtime.main.removeCallbacks(this.timeout);
            Object obj = this.owner.get();
            if (obj == null) {
                return;
            }
            this.opened = true;
            try {
                CombinedEditorTiles.this.startOriginal.invoke(obj, Reflect.EMPTY_ARGS);
            } catch (Throwable th) {
                CombinedEditorTiles.this.status = "could not open editor: " + th;
                CombinedEditorTiles.this.runtime.module.log(5, "ColorOSNative-Panels", "Native tile editor", th);
            }
        }

        void drained() {
            try {
                this.gate.drained();
            } catch (RuntimeException e) {
                CombinedEditorTiles.this.status = "query cleanup failed: " + e;
                CombinedEditorTiles.this.runtime.module.log(5, "ColorOSNative-Panels", "Editor query cleanup", e);
            }
        }

        void cleanup() {
            String str = "Destroy unfinished editor query tiles";
            if (!this.opened && CombinedEditorTiles.this.session == this) {
                CombinedEditorTiles.this.session = null;
            }
            CombinedEditorTiles.this.runtime.main.removeCallbacks(this.timeout);
            Object obj = this.helper;
            this.helper = null;
            if (obj == null) {
                return;
            }
            try {
                CombinedEditorTiles.this.listen.invoke(obj, Reflect.NULL_ONE_ARG);
            } catch (Exception e6) {
                CombinedEditorTiles.this.runtime.module.log(5, "ColorOSNative-Panels", "Detach editor query listener", e6);
            } finally {
                try {
                    CombinedEditorTiles.this.destroyOrphanedTiles(obj);
                } catch (Exception e8) {
                    CombinedEditorTiles.this.runtime.module.log(5, "ColorOSNative-Panels", "Destroy unfinished editor query tiles", e8);
                } finally {
                    try {
                        CombinedEditorTiles.this.clearQuery.invoke(obj, Reflect.EMPTY_ARGS);
                    } catch (Exception e9) {
                        CombinedEditorTiles.this.runtime.module.log(5, "ColorOSNative-Panels", "Clear editor query cache", e9);
                    }
                }
            }
        }
    }
}
