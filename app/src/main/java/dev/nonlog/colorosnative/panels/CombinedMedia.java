package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.function.Supplier;

final class CombinedMedia {
    private static final String MEDIA = "com.android.systemui.media.";
    private Method add;
    private Method addListener;
    private Object filter;
    private Object fullQsHeight;
    private Method rememberedValue;
    private Method updateRememberedValue;
    private Method thenModifier;
    private Method getActive;
    private Method getEntries;
    private Method getId;
    private Method getState;
    private Method getToken;
    private Method getValue;
    private Method hasActive;
    private Method hasAny;
    private boolean installed;
    private Method isPlaying;
    private Method isSwipedAway;
    private final ShadeLayout layout;
    private Object listener;
    private Class<?> listenerType;
    private boolean listening;
    private Object model;
    private MediaPlayerEvents playerEvents;
    private Object published;
    private Method remove;
    private Method removeListener;
    private boolean rendered;
    private volatile Object repository;
    private final PanelRuntime runtime;
    private Method setState;
    private Field userEntries;
    private volatile String cachedTransportPkg;
    private int cachedPlayContainerId;
    private int cachedPauseContainerId;
    private int cachedPrevContainerId;
    private int cachedNextContainerId;
    private int cachedPlayButtonId;
    private int cachedPauseButtonId;
    private int cachedPrevButtonId;
    private int cachedNextButtonId;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final MediaEntryBridge entries = new MediaEntryBridge();
    private final Runnable refresh = new Runnable() {
        @Override // java.lang.Runnable
        public final void run() {
            refresh();
        }
    };
    private final MediaEntryBridge.Store store = new MediaEntryBridge.Store() {
        @Override // dev.nonlog.colorosnative.panels.MediaEntryBridge.Store
        public Map<?, ?> entries() throws Exception {
            return (Map) CombinedMedia.this.getValue.invoke(CombinedMedia.this.getEntries.invoke(CombinedMedia.this.repository, Reflect.EMPTY_ARGS), Reflect.EMPTY_ARGS);
        }

        @Override // dev.nonlog.colorosnative.panels.MediaEntryBridge.Store
        public boolean dismissed() throws Exception {
            return ((Boolean) CombinedMedia.this.isSwipedAway.invoke(CombinedMedia.this.repository, Reflect.EMPTY_ARGS)).booleanValue();
        }

        @Override // dev.nonlog.colorosnative.panels.MediaEntryBridge.Store
        public void add(Object obj) throws Exception {
            CombinedMedia.this.add.invoke(CombinedMedia.this.repository, obj);
        }

        @Override // dev.nonlog.colorosnative.panels.MediaEntryBridge.Store
        public void remove(Object obj, Object obj2) throws Exception {
            CombinedMedia.this.remove.invoke(CombinedMedia.this.repository, obj, obj2);
        }
    };

    static boolean canSupply(Object obj, Object obj2) {
        return obj == null || obj == obj2;
    }

    private static final class Feed {
        private final Object interactor;
        private final Object repository;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Feed)) {
                return false;
            }
            Feed feed = (Feed) obj;
            return Objects.equals(this.repository, feed.repository) && Objects.equals(this.interactor, feed.interactor);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.repository, this.interactor};
        }

        private Feed(Object repository, Object interactor) {
            this.repository = repository;
            this.interactor = interactor;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.repository, this.interactor);
        }

        public Object interactor() {
            return this.interactor;
        }

        public Object repository() {
            return this.repository;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Feed.class, "repository;interactor");
        }
    }

    enum Scenes {
        LEGACY,
        EMPTY,
        SHARED,
        EXPANDED_ONLY;

        static Scenes fromCards(boolean z, boolean z2, boolean z3) {
            if (z) {
                return (!z2 || z3) ? EXPANDED_ONLY : SHARED;
            }
            return EMPTY;
        }

        boolean visible(boolean z) {
            if (this != SHARED) {
                return this == EXPANDED_ONLY && !z;
            }
            return true;
        }
    }

    CombinedMedia(PanelRuntime panelRuntime, ShadeLayout shadeLayout) {
        this.runtime = panelRuntime;
        this.layout = shadeLayout;
    }

    void install(Class<?> cls) throws Exception {
        String str;
        Class<?> clsType = this.runtime.type("com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel");
        Class<?> clsType2 = this.runtime.type("com.android.systemui.qs.composefragment.QSFragmentComposeKt");
        Class<?> clsType3 = this.runtime.type("androidx.compose.ui.Modifier");
        Class<?> clsType4 = this.runtime.type("kotlin.jvm.functions.Function0");
        Class<?> clsType5 = this.runtime.type("com.android.systemui.media.remedia.ui.compose.MediaKt");
        Class<?> clsType6 = this.runtime.type("com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$Factory");
        Class<?> clsType7 = this.runtime.type("com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle");
        Class<?> clsType8 = this.runtime.type("com.android.systemui.media.remedia.ui.compose.MediaUiBehavior");
        Class<?> clsType9 = this.runtime.type("com.android.systemui.media.remedia.ui.compose.Media$Location");
        final Method declaredMethod = clsType5.getDeclaredMethod("Media", clsType6, clsType7, clsType8, clsType4, clsType3, clsType4, clsType4, clsType9, clsType4, cls, Integer.TYPE, Integer.TYPE);
        Method declaredMethod2 = clsType2.getDeclaredMethod("MediaObject", this.runtime.type("com.android.compose.animation.scene.ContentScope"), this.runtime.type("com.android.systemui.media.controls.ui.view.MediaHost"), clsType3, clsType6, clsType7, clsType4, clsType8, clsType4, clsType9, clsType4, cls, Integer.TYPE, Integer.TYPE);
        final Object obj = clsType3.getField("Companion").get(null);
        this.published = this.runtime.type("androidx.compose.runtime.SnapshotStateKt").getMethod("mutableStateOf$default", Object.class).invoke(null, Reflect.NULL_ONE_ARG);
        this.getState = this.runtime.type("androidx.compose.runtime.State").getMethod("getValue", new Class[0]);
        this.setState = this.runtime.type("androidx.compose.runtime.MutableState").getMethod("setValue", Object.class);
        this.getValue = this.runtime.type("kotlinx.coroutines.flow.StateFlow").getMethod("getValue", new Class[0]);
        Class<?> clsType10 = this.runtime.type("com.android.systemui.media.controls.shared.model.MediaData");
        Class<?> clsType11 = this.runtime.type("com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl");
        Class<?> clsType12 = this.runtime.type("com.android.internal.logging.InstanceId");
        this.isSwipedAway = clsType11.getMethod("isSwipedAway", new Class[0]);
        this.getEntries = clsType11.getMethod("getCurrentUserEntries", new Class[0]);
        this.getId = clsType10.getMethod("getInstanceId", new Class[0]);
        this.getToken = clsType10.getMethod("getToken", new Class[0]);
        this.isPlaying = clsType10.getMethod("isPlaying", new Class[0]);
        this.getActive = clsType10.getMethod("getActive", new Class[0]);
        Class<?> clsType13 = this.runtime.type("com.android.systemui.media.remedia.domain.interactor.MediaInteractor");
        this.hasActive = clsType13.getMethod("getHasActiveMedia", new Class[0]);
        this.hasAny = clsType13.getMethod("getHasAnyMedia", new Class[0]);
        this.add = clsType11.getMethod("addCurrentUserMediaEntry", clsType10);
        this.remove = clsType11.getMethod("removeCurrentUserMediaEntry", clsType12, clsType10);
        Class<?> clsType14 = this.runtime.type("com.android.compose.animation.scene.ContentScope");
        Class<?> clsType15 = this.runtime.type("com.android.compose.animation.scene.ElementKey");
        final Class<?> clsType16 = this.runtime.type("kotlin.jvm.functions.Function3");
        final Class<?> clsType17 = this.runtime.type("kotlin.jvm.functions.Function1");
        Class<?> clsType18 = this.runtime.type("com.android.systemui.media.remedia.ui.compose.Media$Elements");
        final Object objInvoke = clsType18.getMethod("getMediaCarousel", new Class[0]).invoke(clsType18.getField("INSTANCE").get(null), Reflect.EMPTY_ARGS);
        final Method method = clsType14.getMethod("Element", clsType15, clsType3, clsType16, cls, Integer.TYPE);
        final Object obj2 = clsType9.getField("SHADE").get(null);
        final Method method2 = this.runtime.type("androidx.compose.runtime.internal.ComposableLambdaKt").getMethod("rememberComposableLambda", Integer.TYPE, Boolean.TYPE, Object.class, cls, Integer.TYPE);
        final Object obj3 = this.runtime.type("kotlin.Unit").getField("INSTANCE").get(null);
        final Method method3 = this.runtime.type("com.android.compose.modifiers.SizeKt").getMethod("height", clsType3, clsType17);
        final Method method4 = this.runtime.type("androidx.compose.ui.unit.Density").getMethod("roundToPx-0680j_4", Float.TYPE);
        final Method method5 = clsType4.getMethod("invoke", new Class[0]);
        Class<?> clsType19 = this.runtime.type("com.android.systemui.media.remedia.ui.compose.Media");
        final float f = clsType19.getField("COMPRESSED_HEIGHT").getFloat(null);
        final float f2 = clsType19.getField("DEFAULT_HEIGHT").getFloat(null);
        this.thenModifier = clsType3.getMethod("then", clsType3);
        this.fullQsHeight = this.runtime.type("androidx.compose.foundation.layout.SizeKt")
                .getMethod("height-3ABfNKs", clsType3, float.class).invoke(null, obj, f2);
        final Object obj4 = clsType7.getField("Compressed").get(null);
        this.rememberedValue = cls.getMethod("rememberedValue");
        this.updateRememberedValue = cls.getMethod("updateRememberedValue", Object.class);
        final Method method6 = cls.getMethod("startReplaceGroup", Integer.TYPE);
        final Method method7 = cls.getMethod("endReplaceGroup", new Class[0]);
        this.runtime.module.hook(declaredMethod2).setId("native-panels:systemui-media").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(obj2, method6, obj, declaredMethod, obj4, clsType17, method4, f, f2, method5, method3, clsType16, obj3, method2, method, objInvoke, method7, chain);
            }
        });
        String[] strArr = {"getQqsMediaVisible", "getQsMediaVisible"};
        for (int i = 0; i < 2; i++) {
            String str2 = strArr[i];
            final boolean zEquals = str2.equals("getQqsMediaVisible");
            this.runtime.module.hook(clsType.getDeclaredMethod(str2, new Class[0])).setId("native-panels:" + str2).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$install$3(zEquals, chain);
                }
            });
        }
        try {
            str = "invoke";
            try {
                this.runtime.module.deoptimize(this.runtime.type("com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda13").getDeclaredMethod(str, Object.class, Object.class));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "invoke";
        }
        try {
            this.runtime.module.deoptimize(this.runtime.type("com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$$ExternalSyntheticLambda0").getDeclaredMethod(str, new Class[0]));
        } catch (Exception e) {
            this.layout.warn(e);
        }
        try {
            installTransportGlyph(clsType5, cls);
        } catch (Exception e2) {
            this.layout.warn(e2);
        }
        try {
            final ShadeLayout shadeLayout = this.layout;
            Objects.requireNonNull(shadeLayout);
            new MediaCarouselCorners(new Supplier() {
                @Override // java.util.function.Supplier
                public final Object get() {
                    return shadeLayout.hapticOwner();
                }
            }).install(this.runtime, this.layout, clsType5, cls);
        } catch (Exception e3) {
            this.layout.warn(e3);
        }
        try {
            new MediaMetadataText(new Supplier() {
                @Override // java.util.function.Supplier
                public final Object get() {
                    try { return lambda$install$4(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            }).install(this.runtime);
        } catch (Exception e4) {
            this.layout.warn(e4);
        }
        try {
            new MediaAppIcons(new Supplier() {
                @Override // java.util.function.Supplier
                public final Object get() {
                    try { return lambda$install$5(); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            }).install(this.runtime, this.layout, cls);
        } catch (Exception e5) {
            this.layout.warn(e5);
        }
        try {
            MediaPlayerEvents mediaPlayerEvents = new MediaPlayerEvents(new Supplier() {
                @Override // java.util.function.Supplier
                public final Object get() {
                    return playerEventOwner();
                }
            });
            mediaPlayerEvents.install(this.runtime);
            this.playerEvents = mediaPlayerEvents;
        } catch (Exception e6) {
            this.layout.warn(e6);
        }
        try {
            Class<?> clsType20 = this.runtime.type("com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataFilterImpl");
            this.userEntries = Reflect.field(clsType20, "userEntries");
            Class<?> clsType21 = this.runtime.type("com.android.systemui.media.controls.domain.pipeline.MediaDataManager$Listener");
            this.listenerType = clsType21;
            this.addListener = clsType20.getMethod("addListener", clsType21);
            this.removeListener = clsType20.getMethod("removeListener", this.listenerType);
        } catch (Exception e7) {
            this.layout.warn(e7);
        }
        try {
            installPausedSessionRetention(clsType10);
        } catch (ReflectiveOperationException e) {
            this.layout.warn(e);
        }
        this.installed = true;
    }

    private void installPausedSessionRetention(Class<?> mediaData) throws ReflectiveOperationException {
        Class<?> manager = this.runtime.type(MEDIA + "controls.domain.pipeline.LegacyMediaDataManagerImpl");
        Method setInactive = manager.getDeclaredMethod("setInactive", String.class, boolean.class, boolean.class);
        Method getData = manager.getMethod("getMediaData", String.class);
        Method resumption = mediaData.getMethod("getResumption");
        Field managerFilter = Reflect.field(manager, "mediaDataFilter");
        this.runtime.module.deoptimize(this.runtime.type(manager.getName() + "$$ExternalSyntheticLambda0")
                .getDeclaredMethod("invoke", Object.class, Object.class));
        this.runtime.module.hook(setInactive).setId("native-panels:media-paused-timeout")
                .setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(chain -> {
            if (!this.listening || !Boolean.TRUE.equals(chain.getArg(1)) || !Boolean.FALSE.equals(chain.getArg(2))
                    || managerFilter.get(chain.getThisObject()) != this.filter) {
                return chain.proceed();
            }
            Object key = chain.getArg(0);
            Object data = getData.invoke(chain.getThisObject(), key);
            if (data == null || Boolean.TRUE.equals(resumption.invoke(data))
                    || !hasPausedSession(this.getToken.invoke(data))) {
                return chain.proceed();
            }
            // ColorOS normally deletes timed-out players. Its update branch marks them
            // inactive and redispatches the same id, keeping them available in full QS.
            return chain.proceed(new Object[]{key, true, true});
        });
    }

    // New tracked blocks invalidate their readers. Keep captured inputs in the
    // owning composition so the shade and lock screen cannot share callbacks.
    private static final class CarouselBinding {
        Object factory, style, behavior, controller, actions, location, expansion;
        Object content, height, base;
    }

    private static boolean hasPausedSession(Object token) {
        Context context = AospPanelsBridge.hostApplicationContext();
        if (token == null || context == null) return false;
        MediaSessionManager sessions = context.getSystemService(MediaSessionManager.class);
        for (MediaController controller : sessions.getActiveSessions(null)) {
            if (token.equals(controller.getSessionToken())) {
                PlaybackState state = controller.getPlaybackState();
                return state != null && state.getState() == PlaybackState.STATE_PAUSED;
            }
        }
        return false;
    }

    public /* synthetic */ Object lambda$install$2(Object obj, Method method, final Object obj2, final Method method2, Object obj3, Class cls, final Method method3, final float f, final float f2, final Method method4, Method method5, Class cls2, final Object obj4, Method method6, Method method7, Object obj5, Method method8, XposedInterface.Chain chain) throws Throwable {
        Scenes scenes;
        int i;
        Method method9;
        int i2;
        Object obj6;
        Object arg = chain.getArg(10);
        if (this.layout.compositionOwner(arg) != null && (scenes = scenes()) != Scenes.LEGACY) {
            final Object arg2 = chain.getArg(8);
            boolean z = arg2 == obj;
            method.invoke(arg, Integer.valueOf(scenes.ordinal() + 21765492));
            try {
                if (scenes.visible(z)) {
                    Object arg3 = chain.getArg(2) == null ? obj2 : chain.getArg(2);
                    // Keep the same outer constraint when the shared carousel becomes QS-only.
                    // The SHADE slot still interpolates from compressed to full during the drag.
                    if (!z) {
                        arg3 = arg3 == obj2 ? this.fullQsHeight : this.thenModifier.invoke(arg3, this.fullQsHeight);
                    }
                    final Object arg4 = chain.getArg(3);
                    final Object arg5 = chain.getArg(4);
                    final Object arg6 = chain.getArg(5);
                    final Object arg7 = chain.getArg(6);
                    final Object arg8 = chain.getArg(7);
                    final Object arg9 = chain.getArg(9);
                    this.rendered = true;
                    if (scenes == Scenes.EXPANDED_ONLY) {
                        method2.invoke(null, arg4, arg5, arg7, arg6, arg3, arg8, null, arg2, arg9, arg, 0, 64);
                    } else {
                        Object value = this.rememberedValue.invoke(arg, Reflect.EMPTY_ARGS);
                        CarouselBinding binding = value instanceof CarouselBinding ? (CarouselBinding) value : null;
                        if (binding == null || binding.factory != arg4 || binding.style != arg5 || binding.behavior != arg7
                                || binding.controller != arg6 || binding.actions != arg8 || binding.location != arg2
                                || binding.expansion != arg9) {
                            binding = new CarouselBinding();
                            binding.factory = arg4;
                            binding.style = arg5;
                            binding.behavior = arg7;
                            binding.controller = arg6;
                            binding.actions = arg8;
                            binding.location = arg2;
                            binding.expansion = arg9;
                            binding.content = Proxy.newProxyInstance(this.runtime.loader, new Class[]{cls2}, (proxy, m, args) ->
                                    CombinedMedia.lambda$install$1(method2, arg4, arg5, arg7, arg6, obj2, arg8, arg2, arg9, obj4, proxy, m, args));
                            this.updateRememberedValue.invoke(arg, binding);
                        }
                        if (arg5 == obj3) {
                            if (binding.base != arg3) {
                                Object height = Proxy.newProxyInstance(this.runtime.loader, new Class[]{cls}, (proxy, m, args) ->
                                        CombinedMedia.lambda$install$0(method3, f, f2, method4, arg9, proxy, m, args));
                                binding.height = method5.invoke(null, arg3, height);
                                binding.base = arg3;
                            }
                            arg3 = binding.height;
                        }
                        Object content = method6.invoke(null, 21765494, true, binding.content, arg, 54);
                        method7.invoke(chain.getArg(0), obj5, arg3, content, arg, 0);
                    }
                }
                return null;
            } finally {
                method8.invoke(arg, Reflect.EMPTY_ARGS);
            }
        }
        return chain.proceed();
    }

    static /* synthetic */ Object lambda$install$0(Method method, float f, float f2, Method method2, Object obj, Object obj2, Method method3, Object[] objArr) throws Throwable {
        String name = method3.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "QS compressed media height";
            case "equals":
                return Boolean.valueOf(obj2 == objArr[0]);
            case "invoke":
                return method.invoke(objArr[0], Float.valueOf(mediaHeight(f, f2, ((Float) method2.invoke(obj, Reflect.EMPTY_ARGS)).floatValue())));
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj2));
            default:
                throw new UnsupportedOperationException(method3.getName());
        }
    }

    static /* synthetic */ Object lambda$install$1(Method method, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Method method2, Object[] objArr) throws Throwable {
        String name = method2.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "SystemUI media carousel";
            case "equals":
                return Boolean.valueOf(obj10 == objArr[0]);
            case "invoke":
                method.invoke(null, obj, obj2, obj3, obj4, obj5, obj6, null, obj7, obj8, objArr[1], 0, 64);
                return obj9;
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj10));
            default:
                throw new UnsupportedOperationException(method2.getName());
        }
    }

    public /* synthetic */ Object lambda$install$3(boolean z, XposedInterface.Chain chain) throws Throwable {
        Scenes scenes;
        if (chain.getThisObject() == this.model && (scenes = scenes()) != Scenes.LEGACY) {
            return Boolean.valueOf(scenes.visible(z));
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$4() throws Throwable {
        return this.repository;
    }

    public /* synthetic */ Object lambda$install$5() throws Throwable {
        return this.repository;
    }

    private void installTransportGlyph(Class<?> cls, Class<?> cls2) throws Exception {
        Class<?> clsType = this.runtime.type("com.android.systemui.media.controls.shared.model.MediaAction");
        final Class<?> clsType2 = this.runtime.type("com.android.systemui.media.remedia.domain.model.MediaActionModel$Action");
        Class<?> clsType3 = this.runtime.type("com.android.systemui.common.shared.model.Icon");
        Class<?> clsType4 = this.runtime.type("com.android.systemui.common.shared.model.ContentDescription");
        Class<?> clsType5 = this.runtime.type("com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel");
        Class<?> clsType6 = this.runtime.type("com.android.systemui.media.remedia.shared.model.MediaSessionState");
        Class<?> clsType7 = this.runtime.type("kotlin.jvm.functions.Function0");
        Method declaredMethod = this.runtime.type("com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl").getDeclaredMethod("getMediaActionModel", clsType, Integer.class);
        final Method getActionIcon = clsType.getMethod("getIcon", new Class[0]);
        final Method setActionIcon = clsType.getMethod("setIcon", Drawable.class);
        final Method method = clsType.getMethod("getMediaActionEx", new Class[0]);
        final Method method2 = method.getReturnType().getMethod("getIcon", new Class[0]);
        Method getAodIconMethod = null;
        try {
            getAodIconMethod = method.getReturnType().getMethod("getIconForAod", new Class[0]);
        } catch (NoSuchMethodException unused) {
        }
        final Method getActionAodIcon = getAodIconMethod;
        final Method method3 = clsType2.getMethod("getIcon", new Class[0]);
        Method declaredMethod2 = cls.getDeclaredMethod("PlayPauseAction-Y0xEhic", this.runtime.type("com.android.compose.animation.scene.ContentScope"), clsType5, Long.TYPE, Long.TYPE, this.runtime.type("kotlin.jvm.functions.Function1"), this.runtime.type("androidx.compose.ui.Modifier"), cls2, Integer.TYPE);
        final Method method4 = clsType5.getMethod("getIcon", new Class[0]);
        final Method method5 = clsType5.getMethod("getState", new Class[0]);
        final Method method6 = clsType5.getMethod("getOnClick", new Class[0]);
        final Method method7 = clsType3.getMethod("getContentDescription", new Class[0]);
        final Method method8 = clsType5.getMethod("copy", clsType6, clsType3, clsType7);
        final Constructor<?> constructor = this.runtime.type("com.android.systemui.common.shared.model.Icon$Resource").getConstructor(Integer.TYPE, clsType4);
        final Map mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        this.runtime.module.hook(declaredMethod).setId("native-panels:media-action-source").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installTransportGlyph$6(clsType2, getActionIcon, setActionIcon, method, method2, getActionAodIcon, mapSynchronizedMap, method3, chain);
            }
        });
        this.runtime.module.hook(declaredMethod2).setId("native-panels:qs-transport-glyph").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$installTransportGlyph$7(method4, mapSynchronizedMap, constructor, method7, method8, method5, method6, chain);
            }
        });
    }

    private void ensureTransportResourceIds(Context context) {
        String packageName = context.getPackageName();
        if (packageName.equals(this.cachedTransportPkg)) {
            return;
        }
        Resources resources = context.getResources();
        int playId = resources.getIdentifier("qs_media_container_action_play", "drawable", packageName);
        if (playId == 0) {
            playId = resources.getIdentifier("qs_media_container_action_play", "id", packageName);
        }
        int pauseId = resources.getIdentifier("qs_media_container_action_pause", "drawable", packageName);
        if (pauseId == 0) {
            pauseId = resources.getIdentifier("qs_media_container_action_pause", "id", packageName);
        }
        this.cachedPlayContainerId = playId;
        this.cachedPauseContainerId = pauseId;
        this.cachedPrevContainerId = resources.getIdentifier("qs_media_container_action_pre", "drawable", packageName);
        this.cachedNextContainerId = resources.getIdentifier("qs_media_container_action_after", "drawable", packageName);
        this.cachedPlayButtonId = resources.getIdentifier("ic_media_play_button", "drawable", packageName);
        this.cachedPauseButtonId = resources.getIdentifier("ic_media_pause_button", "drawable", packageName);
        this.cachedPrevButtonId = resources.getIdentifier("ic_media_prev", "drawable", packageName);
        this.cachedNextButtonId = resources.getIdentifier("ic_media_next", "drawable", packageName);
        this.cachedTransportPkg = packageName;
    }

    private Drawable resolveOplusStandardActionDrawable(Context context, Icon exIcon, Drawable aodIcon) {
        if (context == null) {
            return aodIcon;
        }
        if (exIcon != null && exIcon.getType() == 2) {
            int resId = exIcon.getResId();
            if (resId > 0 && (resId >>> 24) != 0 && (resId >>> 24) != 0xff && context.getPackageName().equals(exIcon.getResPackage())) {
                ensureTransportResourceIds(context);
                int aospId = 0;
                if (resId == this.cachedPrevContainerId) {
                    aospId = this.cachedPrevButtonId;
                } else if (resId == this.cachedNextContainerId) {
                    aospId = this.cachedNextButtonId;
                } else if (resId == this.cachedPlayContainerId) {
                    aospId = this.cachedPlayButtonId;
                } else if (resId == this.cachedPauseContainerId) {
                    aospId = this.cachedPauseButtonId;
                }
                if (aospId != 0) {
                    try {
                        Drawable d = context.getDrawable(aospId);
                        if (d != null) {
                            return d;
                        }
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            }
        }
        if (exIcon != null) {
            try {
                Drawable loaded = exIcon.loadDrawable(context);
                if (loaded != null) {
                    return loaded;
                }
            } catch (Throwable unused) {
            }
        }
        return aodIcon;
    }

    private Object lambda$installTransportGlyph$6(Class<?> cls, Method getActionIcon, Method setActionIcon, Method method, Method method2, Method getActionAodIcon, Map map, Method method3, XposedInterface.Chain chain) throws Throwable {
        Object mediaAction = chain.getArg(0);
        Object actionEx = null;
        Icon exIcon = null;
        if (mediaAction != null) {
            actionEx = method.invoke(mediaAction, Reflect.EMPTY_ARGS);
            exIcon = actionEx == null ? null : (Icon) method2.invoke(actionEx, Reflect.EMPTY_ARGS);
            // ColorOS OplusMediaDataManagerStrategy creates standard prev/next/play/pause MediaActions
            // with MediaAction.icon == null and stores the icon in OplusMediaActionEx.icon instead.
            // AOSP MediaInteractorImpl.getMediaActionModel() returns MediaActionModel.None when
            // MediaAction.icon == null, causing Compose MediaKt.Navigation to drop Prev/Next buttons.
            if (AospPanelsBridge.isPanelFeatureEnabled("media") && getActionIcon.invoke(mediaAction, Reflect.EMPTY_ARGS) == null && actionEx != null) {
                Drawable aodIcon = getActionAodIcon == null ? null : (Drawable) getActionAodIcon.invoke(actionEx, Reflect.EMPTY_ARGS);
                if (exIcon != null || aodIcon != null) {
                    Context ctx = AospPanelsBridge.hostApplicationContext();
                    Drawable resolved = resolveOplusStandardActionDrawable(ctx, exIcon, aodIcon);
                    if (resolved != null) {
                        setActionIcon.invoke(mediaAction, resolved);
                    }
                }
            }
        }
        Object objProceed = chain.proceed();
        if (cls.isInstance(objProceed) && exIcon != null && exIcon.getType() == 2) {
            int resId = exIcon.getResId();
            if (resId > 0 && (resId >>> 24) != 0 && (resId >>> 24) != 0xff) {
                map.put(method3.invoke(objProceed, Reflect.EMPTY_ARGS), exIcon);
            }
        }
        return objProceed;
    }

    public /* synthetic */ Object lambda$installTransportGlyph$7(Method method, Map map, Constructor constructor, Method method2, Method method3, Method method4, Method method5, XposedInterface.Chain chain) throws Throwable {
        Object arg = chain.getArg(1);
        Object objInvoke = method.invoke(arg, Reflect.EMPTY_ARGS);
        Icon icon = (Icon) map.get(objInvoke);
        if (icon == null) {
            return chain.proceed();
        }
        ShadeDecor shadeDecorCompositionOwner = this.layout.compositionOwner(chain.getArg(6));
        Context context = shadeDecorCompositionOwner != null ? shadeDecorCompositionOwner.frame.getContext() : (AospPanelsBridge.isPanelFeatureEnabled("media") ? AospPanelsBridge.hostApplicationContext() : null);
        if (context == null) {
            return chain.proceed();
        }
        int iconResId = icon.getResId();
        if (iconResId <= 0 || (iconResId >>> 24) == 0 || (iconResId >>> 24) == 0xff) {
            return chain.proceed();
        }
        String packageName = context.getPackageName();
        if (!packageName.equals(icon.getResPackage())) {
            return chain.proceed();
        }
        Resources resources = context.getResources();
        try {
            ensureTransportResourceIds(context);
            boolean matchesContainer;
            if (this.cachedPlayContainerId != 0 || this.cachedPauseContainerId != 0) {
                matchesContainer = (iconResId == this.cachedPlayContainerId || iconResId == this.cachedPauseContainerId);
            } else {
                matchesContainer = isOosTransportContainer(resources.getResourceEntryName(iconResId));
            }
            if (!matchesContainer) {
                return chain.proceed();
            }
            int identifier = this.cachedPlayButtonId;
            if (identifier == 0) {
                return chain.proceed();
            }
            Object objNewInstance = constructor.newInstance(Integer.valueOf(identifier), method2.invoke(objInvoke, Reflect.EMPTY_ARGS));
            Object[] array = chain.getArgs().toArray();
            array[1] = method3.invoke(arg, method4.invoke(arg, Reflect.EMPTY_ARGS), objNewInstance, method5.invoke(arg, Reflect.EMPTY_ARGS));
            array[7] = Integer.valueOf(((Integer) array[7]).intValue() & (-57));
            return chain.proceed(array);
        } catch (Resources.NotFoundException unused) {
            return chain.proceed();
        }
    }

    static boolean isOosTransportContainer(String str) {
        return "qs_media_container_action_play".equals(str) || "qs_media_container_action_pause".equals(str);
    }

    static float mediaHeight(float f, float f2, float f3) {
        return f + ((f2 - f) * (Float.isFinite(f3) ? Math.max(0.0f, Math.min(1.0f, f3)) : 0.0f));
    }

    private Scenes scenes() throws ReflectiveOperationException {
        boolean z = false;
        Feed feed = (Feed) this.getState.invoke(this.published, Reflect.EMPTY_ARGS);
        if (feed == null) {
            return Scenes.LEGACY;
        }
        boolean zBooleanValue = ((Boolean) this.hasAny.invoke(feed.interactor, Reflect.EMPTY_ARGS)).booleanValue();
        boolean z2 = zBooleanValue && ((Boolean) this.isSwipedAway.invoke(feed.repository, Reflect.EMPTY_ARGS)).booleanValue();
        if (zBooleanValue && !z2 && ((Boolean) this.hasActive.invoke(feed.interactor, Reflect.EMPTY_ARGS)).booleanValue()) {
            z = true;
        }
        return Scenes.fromCards(zBooleanValue, z, z2);
    }

    boolean isListening() {
        return this.listening;
    }

    void bind(Object obj) {
        if (obj == null && !AospPanelsBridge.isPanelFeatureEnabled("media")) {
            stop();
        }
        this.model = obj;
        this.rendered = false;
        if (!this.listening && (obj != null || AospPanelsBridge.isPanelFeatureEnabled("media"))) {
            Context ctx = AospPanelsBridge.hostApplicationContext();
            if (ctx != null) {
                start(ctx);
            }
        }
    }

    void start(Context context) {
        if (!this.installed || this.runtime.ensureGraph() == null) {
            return;
        }
        try {
            if (Settings.Global.getInt(context.getContentResolver(), "qs_media_controls", 1) <= 0) {
                if (this.listening) {
                    stop();
                }
                return;
            }
            if (this.listening) {
                refresh();
                return;
            }
            this.repository = this.runtime.provider("providesMediaRepositoryProvider");
            Object objProvider = this.runtime.provider("providesMediaDataManagerProvider");
            Field fieldOptionalField = Reflect.optionalField(objProvider.getClass(), "mediaDataFilter");
            if (fieldOptionalField != null && this.userEntries != null && this.addListener != null && this.removeListener != null) {
                Object obj = fieldOptionalField.get(objProvider);
                if (this.userEntries.getDeclaringClass().isInstance(obj)) {
                    this.filter = obj;
                }
            }
            if (this.filter == null) {
                return;
            }
            this.listening = true;
            Object obj2 = this.filter;
            if (obj2 != null) {
                for (Map.Entry<?, ?> entry : ((Map<?, ?>) this.userEntries.get(obj2)).entrySet()) {
                    this.entries.loaded(entry.getKey(), null, mediaEntry(entry.getValue()));
                }
                Object objNewProxyInstance = Proxy.newProxyInstance(this.runtime.loader, new Class[]{this.listenerType}, new InvocationHandler() {
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj3, Method method, Object[] objArr) throws Throwable {
                        return lambda$start$9(obj3, method, objArr);
                    }
                });
                this.listener = objNewProxyInstance;
                this.addListener.invoke(this.filter, objNewProxyInstance);
            }
            refresh();
            this.setState.invoke(this.published, new Feed(this.repository, this.runtime.provider("providesMediaInteractorProvider")));
        } catch (Throwable th) {
            stop();
            this.layout.warn(th);
        }
    }

    public /* synthetic */ Object lambda$start$9(final Object obj, final Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "toString":
                return "Native panels media listener";
            case "equals":
                return Boolean.valueOf(obj == objArr[0]);
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj));
            case "onMediaDataRemoved":
            case "onMediaDataLoaded":
                final Object[] objArr2 = (Object[]) objArr.clone();
                if (Looper.myLooper() == this.main.getLooper()) {
                    sourceChanged(obj, method.getName(), objArr2);
                } else {
                    this.main.post(new Runnable() {
                        @Override // java.lang.Runnable
                        public final void run() {
                            try { lambda$start$8(obj, method, objArr2); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                        }
                    });
                }
                return null;
            default:
                return null;
        }
    }

    public /* synthetic */ void lambda$start$8(Object obj, Method method, Object[] objArr) throws Throwable {
        sourceChanged(obj, method.getName(), objArr);
    }

    public void refresh() {
        if (!this.listening || this.filter == null) {
            return;
        }
        try {
            this.entries.refresh(this.store);
            boolean hasLiveEntry = false;
            Boolean playing = null;
            if (this.entries.size() > 0 && this.repository != null && !this.store.dismissed()) {
                Map<?, ?> liveEntries = this.store.entries();
                if (liveEntries != null) {
                    for (Object val : liveEntries.values()) {
                        if (val == null) continue;
                        hasLiveEntry |= Boolean.TRUE.equals(this.getActive.invoke(val));
                        if (!Boolean.TRUE.equals(playing)) {
                            Boolean state = (Boolean) this.isPlaying.invoke(val);
                            if (state != null) playing = state;
                        }
                        if (hasLiveEntry && Boolean.TRUE.equals(playing)) break;
                    }
                }
            }
            AospPanelsBridge.onMediaPlaybackChanged(playing);
            AospPanelsBridge.onBridgedMediaUpdated(hasLiveEntry);
        } catch (Exception e) {
            this.layout.warn(e);
        }
    }

    public Object playerEventOwner() {
        if (this.installed && this.playerEvents != null && (this.runtime.combinedQs.status == PanelIds.string.combined_selected || AospPanelsBridge.isPanelFeatureEnabled("media"))) {
            try {
                return this.playerEvents.playerManager(this.runtime.provider("providesMediaDataManagerProvider"));
            } catch (Throwable th) {
                this.layout.warn(th);
            }
        }
        return null;
    }

    private MediaEntryBridge.Entry mediaEntry(Object obj) throws ReflectiveOperationException {
        return new MediaEntryBridge.Entry(obj, this.getId.invoke(obj, Reflect.EMPTY_ARGS), this.getToken.invoke(obj, Reflect.EMPTY_ARGS), Boolean.TRUE.equals(this.isPlaying.invoke(obj, Reflect.EMPTY_ARGS)));
    }

    private void sourceChanged(Object obj, String str, Object[] objArr) {
        if (this.listening && this.listener == obj) {
            try {
                if (str.equals("onMediaDataLoaded")) {
                    this.entries.loaded(objArr[0], objArr[1], mediaEntry(objArr[2]));
                } else {
                    this.entries.removed(objArr[0]);
                }
                this.main.removeCallbacks(this.refresh);
                this.main.post(this.refresh);
            } catch (Exception e) {
                this.layout.warn(e);
            }
        }
    }

    void onShadeLocked() {
        if (this.listening) {
            refresh();
        }
    }

    void stop() {
        Object obj;
        this.main.removeCallbacks(this.refresh);
        this.listening = false;
        Object obj2 = this.listener;
        this.listener = null;
        if (obj2 != null && (obj = this.filter) != null) {
            try {
                this.removeListener.invoke(obj, obj2);
            } catch (Exception e) {
                this.layout.warn(e);
            }
        }
        this.filter = null;
        Object obj3 = this.published;
        if (obj3 != null) {
            try {
                this.setState.invoke(obj3, Reflect.NULL_ONE_ARG);
            } catch (Exception e2) {
                this.layout.warn(e2);
            }
        }
        try {
            this.entries.clear(this.repository == null ? null : this.store);
        } catch (Exception e3) {
            this.layout.warn(e3);
        }
        this.repository = null;
        AospPanelsBridge.onMediaPlaybackChanged(null);
        AospPanelsBridge.onBridgedMediaUpdated(false);
    }

    String report() {
        String strName;
        if (this.installed) {
            try {
                strName = scenes().name();
            } catch (Exception unused) {
                strName = "unavailable";
            }
        } else {
            strName = "unavailable";
        }
        return "QS media: listening=" + this.listening + " bridged=" + this.entries.size() + " nativeRendered=" + this.rendered + " scenes=" + strName;
    }
}
