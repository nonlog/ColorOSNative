package dev.nonlog.colorosnative.panels;

import android.animation.ValueAnimator;
import android.app.Notification;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Predicate;

final class NotificationCards {
    private static final int JOIN_BOTTOM = 2;
    private static final int JOIN_TOP = 1;
    private static final Object[] EMPTY_ARGS = new Object[0];
    private final ArrayList<ViewGroup> groupContainersScratch = new ArrayList<>();
    private static final String ROW = "com.android.systemui.statusbar.notification.row.";
    private Method actualHeight;
    private Method adapterBundle;
    private Method adapterColorized;
    private Method adapterSbn;
    private Method alignRight;
    private Method animatingHeight;
    private Method animatingY;
    private Field appearing;
    private int attachEvents;
    private Method attachedGroupChildren;
    private Field background;
    private Card backgroundClipCard;
    private Method bgHeight;
    private Method bgWidth;
    private int bigTextLayout;
    private Field bottomClips;
    private Field bottomOverlap;
    private Method bottomRadius;
    private Field bottomRounded;
    private int boundPasses;
    private Method childrenAnimating;
    private Method childrenContainer;
    private Class<?> childrenContainerType;
    private Method childrenExpanded;
    private long lastMidQsUpdateMs;
    private Method clipBottom;
    private Method clipTop;
    private int collapsedLayout;
    private int color;
    private int columnId;
    private int commonRows;
    private Method contentTint;
    private Method contracted;
    private Field corners;
    private Method currentTint;
    private int darkToken;
    private int drawCount;
    private Field drawableAlpha;
    private int drawsThisPull;
    private boolean enabled;
    private Method entry;
    private Method entryAdapter;
    private Method expanded;
    private int expandedLayout;
    private Method expansionChanging;
    private Class<?> extensionAnimationType;
    private Method extensionChildrenAnimating;
    private Method groupChild;
    private Field groupHeaderField;
    private Field groupHidesBackground;
    private Method groupSummary;
    private Method gutsExposed;
    private Method headsUp;
    private Object heightProperty;
    private Field inShelf;
    private int lastCount;
    private int lastModified;
    private int lastTemplates;
    private Method launchRunning;
    private int lightToken;
    private int matchedPeak;
    private Field nativeBackgroundExtension;
    private Method nativeBlurProxy;
    private Method nativeClipBackground;
    private Method nativeSetRadius;
    private Method nativeSyncClip;
    private int normalToken;
    private Method notificationColorized;
    private Method notificationParent;
    private Field onKeyguard;
    private int otherStyles;
    private int outerMargin;
    private Method overlayDefaultDrawable;
    private Method entryBucket;
    private Method overScrollAmountMethod;
    private boolean overScrollAmountResolved;
    private int overlayDraws;
    private int overlayFlushes;
    private Card paintedRow;
    private int peakSeams;
    private Method privateLayout;
    private boolean ready;
    private Field removing;
    private Field rowDismissedField;
    private Field rowRemovedField;
    private int replacedThisPull;
    private int restrictedRows;
    private int rowDraws;
    private Field rowExtension;
    private Method rowTranslation;
    private Class<?> rowType;
    private Method rowViewState;
    private Method sbn;
    private int scannedRows;
    private View shadeRoot;
    private Method showingLayout;
    private Field showingPublic;
    private int smartReplyId;
    private int materialBgId = -1;
    private int rippleUntintedColorId = -1;
    private Field stateHeight;
    private Method stateTranslationY;
    private int templateId;
    private int tintedThisPull;
    private Field topOverlap;
    private Method topRadius;
    private Field userExpanding;
    private Method userLocked;
    private int visiblePeak;
    private final FluidCardClip fluidCards = new FluidCardClip();
    private final Map<View, Card> rows = new IdentityHashMap();
    private final Map<View, Card> bgToCard = new IdentityHashMap();
    private final Set<ViewGroup> rowParents = Collections.newSetFromMap(new IdentityHashMap());
    private final NotificationOverlayRegistry overlayBackgrounds = new NotificationOverlayRegistry();
    private final NotificationOverlayCorners overlayCorners = new NotificationOverlayCorners();
    private final Set<Method> overlayDrawMethods = new HashSet();
    private String overlayHook = "not installed";
    private String lastPaint = "none";
    private final Set<View> attached = Collections.newSetFromMap(new WeakHashMap());
    private final EnumSet<Surface> seenSurfaces = EnumSet.noneOf(Surface.class);
    private String problem = "";

    static /* bridge */ /* synthetic */ int m82$$Nest$fgetbigTextLayout(NotificationCards notificationCards) {
        return notificationCards.bigTextLayout;
    }

    static /* bridge */ /* synthetic */ int m90$$Nest$fgetcolumnId(NotificationCards notificationCards) {
        return notificationCards.columnId;
    }

    static /* bridge */ /* synthetic */ int m105$$Nest$fgetouterMargin(NotificationCards notificationCards) {
        return notificationCards.outerMargin;
    }

    static /* bridge */ /* synthetic */ NotificationOverlayRegistry m106$$Nest$fgetoverlayBackgrounds(NotificationCards notificationCards) {
        return notificationCards.overlayBackgrounds;
    }

    static /* bridge */ /* synthetic */ int m113$$Nest$fgetsmartReplyId(NotificationCards notificationCards) {
        return notificationCards.smartReplyId;
    }

    static boolean matchesLayoutId(boolean z, int i, int i2, int i3, int i4) {
        if (i == 0) {
            return false;
        }
        if (z) {
            return i == i2;
        }
        return i == i3 || i == i4;
    }

    static boolean ownsCollapsedGroup(boolean z, boolean z2, boolean z3, boolean z4) {
        return (z || z2 || z3 || z4) ? false : true;
    }

    NotificationCards() {
    }

    enum Surface {
        STANDARD,
        OUTER_ONLY,
        COLORIZED,
        UNBOUND,
        BUNDLE,
        SUMMARY,
        CALL,
        MEDIA,
        WAITING_FOR_TINT;

        boolean usesShadeBackground() {
            return this == STANDARD || this == OUTER_ONLY || this == BUNDLE || this == SUMMARY;
        }
    }

    void install(PanelRuntime panelRuntime) throws ReflectiveOperationException {
        Class<?> clsType = panelRuntime.type("com.android.systemui.statusbar.notification.row.ExpandableNotificationRow");
        this.rowType = clsType;
        this.groupChild = clsType.getMethod("isChildInGroup", new Class[0]);
        this.groupChild.setAccessible(true);
        this.groupSummary = this.rowType.getMethod("isSummaryWithChildren", new Class[0]);
        this.groupSummary.setAccessible(true);
        Method method = this.rowType.getMethod("getChildrenContainer", new Class[0]);
        method.setAccessible(true);
        this.childrenContainer = method;
        this.attachedGroupChildren = optional(method.getReturnType(), "getAttachedChildren");
        this.groupHeaderField = Reflect.optionalField(method.getReturnType(), "mGroupHeader");
        this.rowDismissedField = Reflect.optionalField(this.rowType, "mDismissed");
        this.rowRemovedField = Reflect.optionalField(this.rowType, "mRemoved");
        this.childrenExpanded = this.rowType.getMethod("areChildrenExpanded", new Class[0]);
        this.childrenExpanded.setAccessible(true);
        this.expansionChanging = this.rowType.getMethod("isGroupExpansionChanging", new Class[0]);
        this.expansionChanging.setAccessible(true);
        this.notificationParent = optional(this.rowType, "getNotificationParent");
        this.childrenAnimating = optional(this.rowType, "isChildrenExpandedAnimating");
        this.rowExtension = Reflect.optionalField(this.rowType, "mRowEx");
        this.groupHidesBackground = Reflect.field(this.rowType, "mShowNoBackground");
        this.userExpanding = Reflect.field(this.rowType, "mIsUserSwipingToExpandRow");
        this.headsUp = this.rowType.getMethod("isHeadsUpState", new Class[0]);
        this.headsUp.setAccessible(true);
        Method methodOptional = optional(this.rowType, "getEntryAdapter");
        this.entryAdapter = methodOptional;
        if (methodOptional != null) {
            Class<?> returnType = methodOptional.getReturnType();
            this.adapterSbn = optional(returnType, "getSbn");
            this.adapterColorized = optional(returnType, "isColorized");
            this.adapterBundle = optional(returnType, "isBundle");
        }
        Method methodOptional2 = optional(this.rowType, "getEntry");
        this.entry = methodOptional2;
        if (methodOptional2 != null) {
            this.sbn = optional(methodOptional2.getReturnType(), "getSbn");
            this.entryBucket = optional(methodOptional2.getReturnType(), "getBucket");
        }
        if (this.adapterSbn == null && this.sbn == null) {
            throw new NoSuchMethodException("notification entry getSbn");
        }
        this.notificationColorized = optional(Notification.class, "isColorized");
        this.currentTint = optional(this.rowType, "getCurrentBackgroundTint");
        Method methodOptional3 = optional(this.rowType, "getShowingLayout");
        this.showingLayout = methodOptional3;
        if (methodOptional3 != null) {
            this.contentTint = optional(methodOptional3.getReturnType(), "getBackgroundColorForExpansionState");
        }
        Method method2 = this.rowType.getMethod("getPrivateLayout", new Class[0]);
        method2.setAccessible(true);
        this.privateLayout = method2;
        this.contracted = method2.getReturnType().getMethod("getContractedChild", new Class[0]);
        this.contracted.setAccessible(true);
        this.expanded = this.privateLayout.getReturnType().getMethod("getExpandedChild", new Class[0]);
        this.expanded.setAccessible(true);
        this.showingPublic = Reflect.field(this.rowType, "mShowingPublic");
        this.onKeyguard = Reflect.field(this.rowType, "mOnKeyguard");
        Field field = Reflect.field(this.rowType, "mBackgroundNormal");
        this.background = field;
        Class<?> type = field.getType();
        this.corners = Reflect.field(type, "mCornerRadii");
        this.drawableAlpha = Reflect.field(type, "mDrawableAlpha");
        this.actualHeight = this.rowType.getMethod("getActualHeight", new Class[0]);
        try {
            this.childrenContainerType = panelRuntime.type("com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer");
        } catch (Throwable ignored) {
        }
        this.actualHeight.setAccessible(true);
        this.rowTranslation = optional(this.rowType, "getTranslation");
        installStackMotion(panelRuntime);
        this.inShelf = Reflect.optionalField(this.rowType, "mInShelf");
        this.removing = Reflect.optionalField(this.rowType, "mInRemovalAnimation");
        this.clipTop = this.rowType.getMethod("getClipTopAmount", new Class[0]);
        this.clipTop.setAccessible(true);
        this.clipBottom = this.rowType.getMethod("getClipBottomAmount", new Class[0]);
        this.clipBottom.setAccessible(true);
        this.bgWidth = type.getMethod("getActualWidth", new Class[0]);
        this.bgWidth.setAccessible(true);
        this.bgHeight = type.getMethod("getActualHeight", new Class[0]);
        this.bgHeight.setAccessible(true);
        this.alignRight = Reflect.method(type, "isAlignedToRight", new Class[0]);
        this.topOverlap = Reflect.optionalField(type, "mTopOverlap");
        this.bottomOverlap = Reflect.optionalField(type, "mBottomOverlap");
        this.bottomRounded = Reflect.optionalField(type, "mBottomIsRounded");
        this.bottomClips = Reflect.optionalField(type, "mBottomAmountClips");
        this.topRadius = this.rowType.getMethod("getTopCornerRadius", new Class[0]);
        this.topRadius.setAccessible(true);
        this.bottomRadius = this.rowType.getMethod("getBottomCornerRadius", new Class[0]);
        this.bottomRadius.setAccessible(true);
        installNativeCorners(panelRuntime, type);
        installNativeClip(panelRuntime);
        this.gutsExposed = this.rowType.getMethod("areGutsExposed", new Class[0]);
        this.gutsExposed.setAccessible(true);
        this.launchRunning = this.rowType.getMethod("isExpandAnimationRunning", new Class[0]);
        this.launchRunning.setAccessible(true);
        this.userLocked = optional(this.rowType, "isUserLocked");
        this.appearing = null;
        panelRuntime.module.hook(Reflect.method(panelRuntime.type("com.android.systemui.statusbar.notification.row.ExpandableOutlineView"), "drawChild", Canvas.class, View.class, Long.TYPE)).setId("native-panels:notification-background-child").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(chain);
            }
        });
        panelRuntime.module.hook(this.rowType.getDeclaredMethod("onAttachedToWindow", new Class[0])).setId("native-panels:notification-row-attach").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(chain);
            }
        });
        panelRuntime.module.hook(Reflect.method(this.rowType, "onDetachedFromWindow", new Class[0])).setId("native-panels:notification-row-detach").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(chain);
            }
        });
        panelRuntime.module.hook(this.rowType.getDeclaredMethod("dispatchDraw", Canvas.class)).setId("native-panels:notification-row-draw").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$4(chain);
            }
        });
        this.ready = true;
        installOverlayBackgrounds(panelRuntime);
        try {
            this.fluidCards.install(panelRuntime, new Predicate() {
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    try { return lambda$install$5((View) obj); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ Object lambda$install$1(final XposedInterface.Chain chain) throws Throwable {
        boolean zCanTintBackground;
        int iIntValue;
        final int i;
        Card card = this.paintedRow;
        final int iIntValue2 = 0;
        if (card != null && card.row == chain.getThisObject() && card.bg == chain.getArg(JOIN_TOP)) {
            this.replacedThisPull += JOIN_TOP;
            return false;
        }
        final Card card2 = this.rows.get(chain.getThisObject());
        if (this.enabled && card2 != null && card2.bg == chain.getArg(1) && this.shadeRoot != null && card2.row.getRootView() == this.shadeRoot) {
            try {
                if (canTintBackground(card2.row)) {
                    if (card2.keepNativeFill) {
                        Objects.requireNonNull(chain);
                        return withBackgroundClip(card2, chain::proceed);
                    }
                    int w = ((Integer) this.bgWidth.invoke(card2.bg, EMPTY_ARGS)).intValue();
                    int h = ((Integer) this.bgHeight.invoke(card2.bg, EMPTY_ARGS)).intValue();
                    this.tintedThisPull += 1;
                    this.lastPaint = "native background tinted";
                    return withBackgroundClip(card2, () -> NotificationCards.lambda$install$0(card2, chain, w, h));
                }
            } catch (Exception e3) {
                this.lastPaint = e3.toString();
            }
        }
        return chain.proceed();
    }

    static /* synthetic */ Object lambda$install$0(Card card, XposedInterface.Chain chain, int i, int i2) throws Throwable {
        NotificationBackgroundTint notificationBackgroundTint = card.nativeTint;
        Canvas canvas = (Canvas) chain.getArg(0);
        View view = card.bg;
        Objects.requireNonNull(chain);
        return notificationBackgroundTint.draw(canvas, view, i, i2, chain::proceed);
    }

    public /* synthetic */ Object lambda$install$2(XposedInterface.Chain chain) throws Throwable {
        Object objProceed = chain.proceed();
        View view = (View) chain.getThisObject();
        this.attachEvents += JOIN_TOP;
        this.attached.add(view);
        return objProceed;
    }

    public /* synthetic */ Object lambda$install$3(XposedInterface.Chain chain) throws Throwable {
        View view = (View) chain.getThisObject();
        if (this.rowType.isInstance(view)) {
            this.attached.remove(view);
            Card cardRemove = this.rows.remove(view);
            if (cardRemove != null) {
                remove(cardRemove);
            }
        }
        return chain.proceed();
    }

    private boolean isDismissingGroupChild(View row) {
        if (row == null || !this.rowType.isInstance(row)) {
            return false;
        }
        try {
            if (this.removing != null && this.removing.getBoolean(row)) return true;
            if (this.rowDismissedField != null && this.rowDismissedField.getBoolean(row)) return true;
            if (this.rowRemovedField != null && this.rowRemovedField.getBoolean(row)) return true;
        } catch (Throwable ignored) {
        }
        return false;
    }

    private boolean isChildRowActiveInGroup(View row) {
        if (row == null || !this.rowType.isInstance(row) || row.getVisibility() != View.VISIBLE || row.getAlpha() <= 0.04f) {
            return false;
        }
        try {
            if (this.rowRemovedField != null && this.rowRemovedField.getBoolean(row)) {
                return false;
            }
        } catch (Throwable ignored) {
        }
        if (!isDismissingGroupChild(row)) {
            return true;
        }
        int colW = 0;
        if (row.getParent() instanceof View) {
            colW = ((View) row.getParent()).getWidth();
        }
        if (colW <= 0) {
            colW = row.getWidth() > 0 ? row.getWidth() : Math.round(328.0f * row.getResources().getDisplayMetrics().density);
        }
        return Math.abs(row.getTranslationX()) < colW * 0.85f;
    }

    private boolean isGroupHeaderActiveForExpandedGroup(View parentContainer, List<?> attached) {
        if (parentContainer == null) {
            return false;
        }
        try {
            if (this.groupHeaderField != null) {
                Object hdrObj = this.groupHeaderField.get(parentContainer);
                if (hdrObj instanceof View) {
                    View hdr = (View) hdrObj;
                    if (hdr.getVisibility() != View.VISIBLE || hdr.getAlpha() <= 0.05f) {
                        return false;
                    }
                }
            }
            int activeCount = 0;
            View singleActive = null;
            if (attached != null) {
                for (Object item : attached) {
                    if ((item instanceof View) && isChildRowActiveInGroup((View) item)) {
                        activeCount++;
                        singleActive = (View) item;
                    }
                }
            } else if (parentContainer instanceof ViewGroup) {
                ViewGroup vg = (ViewGroup) parentContainer;
                for (int i = 0; i < vg.getChildCount(); i++) {
                    View ch = vg.getChildAt(i);
                    if (isChildRowActiveInGroup(ch)) {
                        activeCount++;
                        singleActive = ch;
                    }
                }
            }
            if (activeCount >= 2) {
                return true;
            }
            if (activeCount == 1 && singleActive != null) {
                View summaryRow = this.notificationParent == null ? null : (View) this.notificationParent.invoke(singleActive, EMPTY_ARGS);
                boolean parentExpanded = isSummaryShowingExpandedCards(summaryRow);
                if (parentExpanded) {
                    float minHeaderClearancePx = Math.round(36f * singleActive.getResources().getDisplayMetrics().density);
                    if (singleActive.getTop() + singleActive.getTranslationY() >= minHeaderClearancePx) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable ignored) {
            return true;
        }
    }

    boolean isSummaryShowingExpandedCards(View summaryRow) throws ReflectiveOperationException {
        if (summaryRow == null) {
            return false;
        }
        return ((Boolean) this.childrenExpanded.invoke(summaryRow, EMPTY_ARGS)).booleanValue()
                || AospPanelsBridge.isGroupCollapsingWithCards(summaryRow);
    }

    private float computeExpandedGroupChildLocalClipTop(View child) {
        try {
            if (!this.enabled || child == null || child.getVisibility() != View.VISIBLE || child.getAlpha() <= 0.01f) {
                return 0f;
            }
            if (!((Boolean) this.groupChild.invoke(child, EMPTY_ARGS)).booleanValue()) {
                return 0f;
            }
            View parentContainer = (child.getParent() instanceof View) ? (View) child.getParent() : null;
            View summaryRow = this.notificationParent == null ? null : (View) this.notificationParent.invoke(child, EMPTY_ARGS);
            if (parentContainer == null || summaryRow == null) {
                return 0f;
            }
            if (!isSummaryShowingExpandedCards(summaryRow)) {
                return 0f;
            }
            float density = child.getResources().getDisplayMetrics().density;
            float maxSwipe = 3f * density;
            if (Math.abs(child.getTranslationX()) > maxSwipe || AospPanelsBridge.shouldForceSwipedOuterCorners(child)) {
                return 0f;
            }
            List<?> attached = this.attachedGroupChildren == null ? null : (List<?>) this.attachedGroupChildren.invoke(parentContainer, EMPTY_ARGS);
            boolean headerActive = isGroupHeaderActiveForExpandedGroup(parentContainer, attached);
            float gapPx = Math.round(2f * density);
            float minAllowedTop = headerActive ? (Math.round(48f * density) + gapPx) : Float.NEGATIVE_INFINITY;
            if (attached != null) {
                for (Object item : attached) {
                    if (!(item instanceof View)) continue;
                    View sib = (View) item;
                    if (sib == child) break;
                    if (!isChildRowActiveInGroup(sib) || sib.getAlpha() < 0.75f) continue;
                    if (Math.abs(sib.getTranslationX()) > maxSwipe || AospPanelsBridge.shouldForceSwipedOuterCorners(sib)) continue;
                    int sibAh = ((Number) this.actualHeight.invoke(sib, EMPTY_ARGS)).intValue();
                    int sibH = sibAh > 0 ? sibAh : sib.getHeight();
                    if (sibH <= 0) continue;
                    float sibBottom = sib.getTop() + sib.getTranslationY() + sibH;
                    if (sibBottom + gapPx > minAllowedTop) {
                        minAllowedTop = sibBottom + gapPx;
                    }
                }
            }
            if (!Float.isFinite(minAllowedTop)) {
                return 0f;
            }
            float curTop = child.getTop() + child.getTranslationY();
            float localClipTop = minAllowedTop - curTop;
            if (localClipTop <= 0.5f) {
                return 0f;
            }
            int curAh = ((Number) this.actualHeight.invoke(child, EMPTY_ARGS)).intValue();
            int curH = curAh > 0 ? curAh : child.getHeight();
            int curCb = ((Number) this.clipBottom.invoke(child, EMPTY_ARGS)).intValue();
            float visBottom = curH - Math.max(0, curCb);
            if (localClipTop >= visBottom - Math.round(8f * density)) {
                return Float.POSITIVE_INFINITY;
            }
            return localClipTop;
        } catch (Throwable ignored) {
            return 0f;
        }
    }

    private boolean shouldSuppressBottomShelfSliver(View row) {
        try {
            if (!this.enabled || row == null || this.shadeRoot == null || row.getRootView() != this.shadeRoot) {
                return false;
            }
            if (AospPanelsBridge.isRowOnKeyguard(row)) {
                return false;
            }
            if (this.childInGroup != null && Boolean.TRUE.equals(this.childInGroup.invoke(row, EMPTY_ARGS))
                    && isDismissingGroupChild(row)) {
                View groupParent = this.notificationParent == null ? null : (View) this.notificationParent.invoke(row, EMPTY_ARGS);
                if (groupParent != null && AospPanelsBridge.isGroupCollapsingWithCards(groupParent)) {
                    return false;
                }
            }
            int cb = ((Integer) this.clipBottom.invoke(row, EMPTY_ARGS)).intValue();
            if (cb <= 0) {
                return false;
            }
            int ah = ((Integer) this.actualHeight.invoke(row, EMPTY_ARGS)).intValue();
            if (ah <= 0) {
                return false;
            }
            int ct = ((Integer) this.clipTop.invoke(row, EMPTY_ARGS)).intValue();
            int minVisPx = Math.round(6f * row.getResources().getDisplayMetrics().density);
            return (ah - Math.max(0, ct) - cb) < minVisPx;
        } catch (Throwable ignored) {
            return false;
        }
    }

    public /* synthetic */ Object lambda$install$4(XposedInterface.Chain chain) throws Throwable {
        View view = (View) chain.getThisObject();
        Canvas canvas = (Canvas) chain.getArg(0);
        float localClipTop = canvas != null ? computeExpandedGroupChildLocalClipTop(view) : 0f;
        if (Float.isInfinite(localClipTop) || (canvas != null && shouldSuppressBottomShelfSliver(view))) {
            AospPanelsBridge.releaseCardBlur(view);
            return null;
        }
        Card card = this.paintedRow;
        this.paintedRow = null;
        int clipSave = -1;
        try {
            int clipBottomBound = Math.max(view.getHeight(), 4096);
            if (localClipTop > 0f && canvas != null) {
                clipSave = canvas.save();
                if (!canvas.clipRect(-16f, localClipTop, view.getWidth() + 16f, clipBottomBound)) {
                    return null;
                }
            }
            if (this.shadeRoot != null && view.getRootView() == this.shadeRoot) {
                this.rowDraws += JOIN_TOP;
                if (this.attached.add(view)) {
                    this.shadeRoot.postInvalidateOnAnimation();
                }
                Card card2 = this.rows.get(view);
                if (card2 != null) {
                    this.boundPasses += JOIN_TOP;
                    this.lastPaint = "transition or restricted";
                    try {
                        if (!restricted(view) && !((Boolean) this.gutsExposed.invoke(view, EMPTY_ARGS)).booleanValue() && !((Boolean) this.launchRunning.invoke(view, EMPTY_ARGS)).booleanValue() && card2.drawInRow(canvas, localClipTop)) {
                            this.lastPaint = "painted";
                            this.paintedRow = card2;
                            this.drawCount += JOIN_TOP;
                            this.drawsThisPull += JOIN_TOP;
                        }
                    } catch (Exception e) {
                        this.lastPaint = e.toString();
                    }
                }
            }
            if (localClipTop > 0f && canvas != null && this.paintedRow != null) {
                float density = view.getResources().getDisplayMetrics().density;
                int curAh = ((Number) this.actualHeight.invoke(view, EMPTY_ARGS)).intValue();
                int curCb = ((Number) this.clipBottom.invoke(view, EMPTY_ARGS)).intValue();
                float visH = (curAh > 0 ? curAh : view.getHeight()) - Math.max(0, curCb) - localClipTop;
                float minContentVisH = Math.round(18f * density);
                if (visH <= minContentVisH) {
                    return null;
                }
                float contentClipTop = localClipTop + Math.round(10f * density);
                if (!canvas.clipRect(-16f, contentClipTop, view.getWidth() + 16f, clipBottomBound)) {
                    return null;
                }
                float revealFrac = Math.min(1f, (visH - minContentVisH) / (26f * density));
                if (revealFrac < 0.99f) {
                    float layerBot = Math.min(clipBottomBound, (curAh > 0 ? curAh : view.getHeight()) + 16f);
                    canvas.saveLayerAlpha(0f, contentClipTop, view.getWidth(), layerBot, Math.max(1, Math.round(255f * revealFrac)));
                }
            }
            return chain.proceed();
        } finally {
            if (clipSave >= 0 && canvas != null) {
                canvas.restoreToCount(clipSave);
            }
            this.paintedRow = card;
        }
    }

    public /* synthetic */ boolean lambda$install$5(View view) throws Throwable {
        return this.enabled && this.shadeRoot != null && view.getRootView() == this.shadeRoot;
    }

    private void installOverlayBackgrounds(final PanelRuntime panelRuntime) {
        try {
            Class<?> clsType = panelRuntime.type("com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl");
            Method method = Reflect.method(clsType, "flushBackground", View.class, this.rowType, String.class);
            try {
                this.overlayDefaultDrawable = Reflect.method(panelRuntime.type("com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable"), "getDefaultDrawable", new Class[0]);
            } catch (Exception unused) {
            }
            panelRuntime.module.hook(method).setId("native-panels:notification-overlay-bind").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$installOverlayBackgrounds$6(panelRuntime, chain);
                }
            });
            deoptimizeOverlayMethod(panelRuntime, method);
            Method[] declaredMethods = clsType.getDeclaredMethods();
            int length = declaredMethods.length;
            for (int i = 0; i < length; i += JOIN_TOP) {
                Method method2 = declaredMethods[i];
                String name = method2.getName();
                if (name.equals("onUiModeChanged") || name.equals("getOverlayBlurDrawable") || name.equals("updateOverlayClipping")) {
                    deoptimizeOverlayMethod(panelRuntime, method2);
                }
            }
            try {
                deoptimizeOverlayMethod(panelRuntime, Reflect.method(panelRuntime.type(clsType.getName() + "$createOverlayContainer$2$1"), "onViewAttachedToWindow", View.class));
            } catch (Exception unused2) {
            }
            this.overlayHook = "ready";
        } catch (Exception e) {
            this.overlayHook = "unavailable: " + e;
        }
    }

    public /* synthetic */ Object lambda$installOverlayBackgrounds$6(PanelRuntime panelRuntime, XposedInterface.Chain chain) throws Throwable {
        Drawable background;
        Drawable drawable;
        Object objProceed = chain.proceed();
        try {
            Object arg = chain.getArg(0);
            Object arg2 = chain.getArg(JOIN_TOP);
            if (arg instanceof View) {
                View view = (View) arg;
                if (arg2 instanceof View) {
                    View view2 = (View) arg2;
                    if (this.rowType.isInstance(view2) && (background = view.getBackground()) != null) {
                        hookOverlayDrawable(panelRuntime, background);
                        this.overlayBackgrounds.register(background, view, view2);
                        this.overlayFlushes += JOIN_TOP;
                        Method method = this.overlayDefaultDrawable;
                        if (method != null && method.getDeclaringClass().isInstance(background)) {
                            Object objInvoke = this.overlayDefaultDrawable.invoke(background, EMPTY_ARGS);
                            if ((objInvoke instanceof Drawable) && (drawable = (Drawable) objInvoke) != background) {
                                hookOverlayDrawable(panelRuntime, drawable);
                                this.overlayBackgrounds.registerDefault(drawable, background, view, view2, this.overlayDefaultDrawable);
                                view = view;
                            }
                        }
                        Card card = this.rows.get(view2);
                        if (this.enabled && card != null && card.shapePrepared && canTintBackground(view2)) {
                            if (card.nativeCornersOwned && this.overlayBackgrounds.ownerOf(background, this.shadeRoot) == view2) {
                                this.overlayCorners.nativeFallbackSource(view, card.appliedTop, card.appliedBottom, card.originalTop, card.originalBottom);
                            }
                            card.applyOverlayCorners();
                            return objProceed;
                        }
                    }
                }
            }
        } catch (Exception e) {
            this.overlayHook = "background unavailable: " + e;
        }
        return objProceed;
    }

    private void hookOverlayDrawable(PanelRuntime panelRuntime, Drawable drawable) throws ReflectiveOperationException {
        Method method = Reflect.method(drawable.getClass(), "draw", Canvas.class);
        if (this.overlayDrawMethods.contains(method)) {
            return;
        }
        panelRuntime.module.hook(method).setId("native-panels:notification-overlay-draw:" + method.getDeclaringClass().getName()).setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$hookOverlayDrawable$7(chain);
            }
        });
        this.overlayDrawMethods.add(method);
        deoptimizeOverlayMethod(panelRuntime, method);
    }

    public /* synthetic */ Object lambda$hookOverlayDrawable$7(XposedInterface.Chain chain) throws Throwable {
        boolean zCanTintBackground;
        View view;
        Drawable drawable = (Drawable) chain.getThisObject();
        View viewOwnerOf = (!this.enabled || (view = this.shadeRoot) == null) ? null : this.overlayBackgrounds.ownerOf(drawable, view);
        Card card = viewOwnerOf != null ? this.rows.get(viewOwnerOf) : null;
        if (card == null || card.keepNativeFill) {
            zCanTintBackground = false;
        } else {
            try {
                zCanTintBackground = canTintBackground(viewOwnerOf);
            } catch (Exception unused) {
                zCanTintBackground = false;
            }
        }
        if (!zCanTintBackground) {
            return chain.proceed();
        }
        this.overlayDraws += JOIN_TOP;
        this.lastPaint = "native group overlay tinted";
        NotificationBackgroundTint notificationBackgroundTint = card.nativeTint;
        Canvas canvas = (Canvas) chain.getArg(0);
        Rect bounds = drawable.getBounds();
        Objects.requireNonNull(chain);
        return notificationBackgroundTint.draw(canvas, bounds, chain::proceed);
    }

    private void installNativeCorners(PanelRuntime panelRuntime, Class<?> cls) {
        try {
            Method method = Reflect.method(cls, "setRadius", Float.TYPE, Float.TYPE, Boolean.TYPE);
            panelRuntime.module.hook(method).setId("native-panels:notification-corners").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$installNativeCorners$8(chain);
                }
            });
            this.nativeSetRadius = method;
            try {
                this.nativeBackgroundExtension = Reflect.field(cls, "mExt");
                this.nativeBlurProxy = Reflect.method(panelRuntime.type("com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp"), "getViewBlurProxy", new Class[0]);
            } catch (Exception unused) {
            }
            try {
                deoptimizeOverlayMethod(panelRuntime, Reflect.method(panelRuntime.type("com.android.systemui.statusbar.notification.row.ActivatableNotificationView"), "applyRoundnessAndInvalidate", new Class[0]));
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            this.nativeSetRadius = null;
        }
    }

    public /* synthetic */ Object lambda$installNativeCorners$8(XposedInterface.Chain chain) throws Throwable {
        boolean zCanTintBackground;
        Card cardCardForBackground = cardForBackground((View) chain.getThisObject());
        if (cardCardForBackground == null || cardCardForBackground.applyingNativeCorners) {
            return chain.proceed();
        }
        cardCardForBackground.prepareNativeBlur();
        float origTop = ((Float) chain.getArg(0)).floatValue();
        float origBottom = ((Float) chain.getArg(JOIN_TOP)).floatValue();
        cardCardForBackground.captureNativeCorners(origTop, origBottom);
        try {
            zCanTintBackground = ((this.enabled && this.shadeRoot != null && cardCardForBackground.row.getRootView() == this.shadeRoot) ? true : false) & canTintBackground(cardCardForBackground.row);
            if (zCanTintBackground) {
                cardCardForBackground.resolveCorners(SystemClock.uptimeMillis());
            }
        } catch (Exception unused) {
            zCanTintBackground = false;
        }
        if (!zCanTintBackground) {
            cardCardForBackground.releaseCorners();
            if (this.enabled && AospPanelsBridge.isNotificationCardsEnabled()) {
                try {
                    if (((Boolean) this.headsUp.invoke(cardCardForBackground.row, EMPTY_ARGS)).booleanValue()) {
                        float hunR = cardCardForBackground.outerRadius;
                        return chain.proceed(new Object[]{Float.valueOf(hunR), Float.valueOf(hunR), chain.getArg(JOIN_BOTTOM)});
                    }
                } catch (Exception ignoredHun) {
                }
            }
            return chain.proceed();
        }
        cardCardForBackground.nativeCornersOwned = true;
        cardCardForBackground.appliedTop = cardCardForBackground.radii[0];
        cardCardForBackground.appliedBottom = cardCardForBackground.radii[4];
        Object objProceed = (origTop == cardCardForBackground.appliedTop && origBottom == cardCardForBackground.appliedBottom)
            ? chain.proceed()
            : chain.proceed(new Object[]{Float.valueOf(cardCardForBackground.appliedTop), Float.valueOf(cardCardForBackground.appliedBottom), chain.getArg(JOIN_BOTTOM)});
        if (cardCardForBackground.nativeBlur != null) {
            cardCardForBackground.nativeBlur.written();
        }
        Field field = this.bottomRounded;
        if (field != null) {
            field.setBoolean(cardCardForBackground.bg, cardCardForBackground.originalBottom != 0.0f ? true : false);
        }
        cardCardForBackground.applyOverlayCorners();
        return objProceed;
    }

    private void installNativeClip(PanelRuntime panelRuntime) {
        try {
            Class<?> clsType = panelRuntime.type("com.android.systemui.statusbar.notification.row.ExpandableOutlineView");
            Method method = Reflect.method(clsType, "getRoundedRectPath", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Float.TYPE, Float.TYPE, Path.class);
            panelRuntime.module.hook(method).setId("native-panels:notification-background-clip").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$installNativeClip$9(chain);
                }
            });
            Class<?> clsType2 = panelRuntime.type("com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl");
            final Method method2 = Reflect.method(clsType2, "getNotiBgView", new Class[0]);
            Method method3 = Reflect.method(clsType2, "syncClipCanvasToBgView", Float.TYPE, Integer.TYPE, Integer.TYPE, Float.TYPE, Integer.TYPE, Integer.TYPE);
            panelRuntime.module.hook(method3).setId("native-panels:notification-background-clip-sync").setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(new XposedInterface.Hooker() {
                public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                    return lambda$installNativeClip$10(method2, chain);
                }
            });
            this.nativeSyncClip = method3;
            this.nativeClipBackground = method2;
            deoptimizeOverlayMethod(panelRuntime, Reflect.method(clsType, "getClipPath", Boolean.TYPE));
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ Object lambda$installNativeClip$9(XposedInterface.Chain chain) throws Throwable {
        View view = (View) chain.getThisObject();
        Card card = this.backgroundClipCard;
        if (card == null || card.row != view) {
            return chain.proceed();
        }
        float origTop = ((Float) chain.getArg(4)).floatValue();
        float origBot = ((Float) chain.getArg(5)).floatValue();
        float newTop = backgroundClipRadius(view, origTop, true);
        float newBot = backgroundClipRadius(view, origBot, false);
        if (newTop == origTop && newBot == origBot) {
            return chain.proceed();
        }
        return chain.proceed(new Object[]{chain.getArg(0), chain.getArg(JOIN_TOP), chain.getArg(JOIN_BOTTOM), chain.getArg(3), Float.valueOf(newTop), Float.valueOf(newBot), chain.getArg(6)});
    }

    public /* synthetic */ Object lambda$installNativeClip$10(Method method, XposedInterface.Chain chain) throws Throwable {
        Card cardCardForBackground = cardForBackground((View) method.invoke(chain.getThisObject(), EMPTY_ARGS));
        if (cardCardForBackground == null || cardCardForBackground.applyingNativeCorners || !cardCardForBackground.nativeCornersOwned || !this.enabled || this.shadeRoot == null || cardCardForBackground.row.getRootView() != this.shadeRoot || !canTintBackground(cardCardForBackground.row)) {
            if (cardCardForBackground != null && !cardCardForBackground.applyingNativeCorners) {
                cardCardForBackground.clearNativeClipOwnership();
                if (this.enabled && AospPanelsBridge.isNotificationCardsEnabled()) {
                    try {
                        if (((Boolean) this.headsUp.invoke(cardCardForBackground.row, EMPTY_ARGS)).booleanValue()) {
                            float hunR = cardCardForBackground.outerRadius;
                            Object[] hunArgs = chain.getArgs().toArray();
                            hunArgs[0] = Float.valueOf(hunR);
                            hunArgs[3] = Float.valueOf(hunR);
                            return chain.proceed(hunArgs);
                        }
                    } catch (Exception ignoredHun) {
                    }
                }
            }
            return chain.proceed();
        }
        cardCardForBackground.prepareNativeBlur();
        if (cardCardForBackground.nativeBlur != null) {
            cardCardForBackground.nativeBlur.nativeRadius(((Float) chain.getArg(0)).floatValue(), ((Float) chain.getArg(3)).floatValue());
        }
        Object objProceed = chain.proceed(cardCardForBackground.nativeClipArguments(chain.getThisObject(), ((Float) chain.getArg(0)).floatValue(), ((Integer) chain.getArg(JOIN_TOP)).intValue(), ((Integer) chain.getArg(JOIN_BOTTOM)).intValue(), ((Float) chain.getArg(3)).floatValue(), ((Integer) chain.getArg(4)).intValue(), ((Integer) chain.getArg(5)).intValue()));
        if (cardCardForBackground.nativeBlur != null) {
            cardCardForBackground.nativeBlur.written();
        }
        return objProceed;
    }

    private Card cardForBackground(View view) {
        if (view == null) {
            return null;
        }
        Card byBg = this.bgToCard.get(view);
        if (byBg != null && byBg.bg == view) {
            return byBg;
        }
        Card card = this.rows.get(view.getParent());
        if (card != null && card.bg == view) {
            this.bgToCard.put(view, card);
            return card;
        }
        return null;
    }

    private void installStackMotion(PanelRuntime panelRuntime) {
        try {
            Class<?> clsType = panelRuntime.type("com.android.systemui.statusbar.notification.stack.ViewState");
            Class<?> clsType2 = panelRuntime.type("com.android.systemui.statusbar.notification.PhysicsProperty");
            this.rowViewState = this.rowType.getMethod("getViewState", new Class[0]);
            this.rowViewState.setAccessible(true);
            this.stateTranslationY = clsType.getMethod("getYTranslation", new Class[0]);
            this.stateTranslationY.setAccessible(true);
            this.stateHeight = Reflect.field(this.rowViewState.getReturnType(), "height");
            this.animatingY = clsType.getMethod("isAnimatingY", View.class);
            this.animatingY.setAccessible(true);
            this.animatingHeight = clsType.getMethod("isAnimating", View.class, clsType2);
            this.animatingHeight.setAccessible(true);
            this.heightProperty = Reflect.field(panelRuntime.type("com.android.systemui.statusbar.notification.row.ExpandableView"), "HEIGHT_PROPERTY").get(null);
        } catch (Exception unused) {
            this.animatingHeight = null;
            this.animatingY = null;
            this.stateTranslationY = null;
            this.rowViewState = null;
            this.stateHeight = null;
            this.heightProperty = null;
        }
    }

    private Object withBackgroundClip(Card card, NotificationBackgroundTint.Draw draw) throws Throwable {
        Card card2 = this.backgroundClipCard;
        if (!card.nativeCornersOwned) {
            card = null;
        }
        this.backgroundClipCard = card;
        try {
            return draw.run();
        } finally {
            this.backgroundClipCard = card2;
        }
    }

    private float backgroundClipRadius(View view, float f, boolean z) {
        Card card = this.backgroundClipCard;
        if (card == null || card.row != view) {
            return f;
        }
        return card.radii[z ? (char) 0 : (char) 4];
    }

    private static void deoptimizeOverlayMethod(PanelRuntime panelRuntime, Method method) {
        if (Modifier.isAbstract(method.getModifiers()) || Modifier.isNative(method.getModifiers())) {
            return;
        }
        try {
            panelRuntime.module.deoptimize(method);
        } catch (RuntimeException unused) {
        }
    }

    public boolean restricted(View view) throws ReflectiveOperationException {
        if (restrictedSurface(view)) {
            return true;
        }
        if (((Boolean) this.groupChild.invoke(view, EMPTY_ARGS)).booleanValue()) {
            Method method = this.notificationParent;
            View view2 = method == null ? null : (View) method.invoke(view, EMPTY_ARGS);
            if (view2 == null || restrictedSurface(view2) || ((Boolean) this.gutsExposed.invoke(view2, EMPTY_ARGS)).booleanValue() || ((Boolean) this.launchRunning.invoke(view2, EMPTY_ARGS)).booleanValue()) {
                return true;
            }
            if (isDismissingGroupChild(view) && this.rows.containsKey(view)) {
                return false;
            }
            if (!isSummaryShowingExpandedCards(view2)) {
                return true;
            }
            if (this.groupHidesBackground.getBoolean(view)) {
                this.groupHidesBackground.setBoolean(view, false);
            }
            return false;
        }
        if (((Boolean) this.groupSummary.invoke(view, EMPTY_ARGS)).booleanValue()) {
            if (AospPanelsBridge.isGroupCollapsingWithCards(view)) {
                return true;
            }
            boolean isSummaryExpanded = ((Boolean) this.childrenExpanded.invoke(view, EMPTY_ARGS)).booleanValue();
            if (!isSummaryExpanded && !this.userExpanding.getBoolean(view)) {
                if (this.groupHidesBackground.getBoolean(view)) {
                    this.groupHidesBackground.setBoolean(view, false);
                }
                return false;
            }
            return groupAnimationRunning(view) || !ownsCollapsedGroup(isSummaryExpanded, ((Boolean) this.expansionChanging.invoke(view, EMPTY_ARGS)).booleanValue(), this.userExpanding.getBoolean(view), this.groupHidesBackground.getBoolean(view));
        }
        return false;
    }

    boolean isExpandedGroupSummaryForJoin(View view) throws ReflectiveOperationException {
        if (!((Boolean) this.groupSummary.invoke(view, EMPTY_ARGS)).booleanValue()) {
            return false;
        }
        if (restrictedSurface(view) || ((Boolean) this.gutsExposed.invoke(view, EMPTY_ARGS)).booleanValue() || ((Boolean) this.launchRunning.invoke(view, EMPTY_ARGS)).booleanValue()) {
            return false;
        }
        return isSummaryShowingExpandedCards(view);
    }

    boolean isGroupTransitionActive(View view) throws ReflectiveOperationException {
        if (view == null) {
            return false;
        }
        return ((Boolean) this.expansionChanging.invoke(view, EMPTY_ARGS)).booleanValue()
                || groupAnimationRunning(view)
                || this.userExpanding.getBoolean(view);
    }

    private boolean groupAnimationRunning(View view) throws ReflectiveOperationException {
        Method method = this.childrenAnimating;
        if (method != null && ((Boolean) method.invoke(view, EMPTY_ARGS)).booleanValue()) {
            return true;
        }
        Field field = this.rowExtension;
        Object obj = field == null ? null : field.get(view);
        if (obj == null) {
            return false;
        }
        Class<?> cls = obj.getClass();
        if (this.extensionAnimationType != cls) {
            this.extensionAnimationType = cls;
            this.extensionChildrenAnimating = optional(cls, "isChildrenExpandedAnimating");
        }
        Method method2 = this.extensionChildrenAnimating;
        return method2 != null && ((Boolean) method2.invoke(obj, EMPTY_ARGS)).booleanValue();
    }

    private boolean restrictedSurface(View view) throws ReflectiveOperationException {
        return AospPanelsBridge.isRestrictedNotificationSurface(this.onKeyguard.getBoolean(view), ((Boolean) this.headsUp.invoke(view, EMPTY_ARGS)).booleanValue());
    }

    public boolean canTintBackground(View view) throws ReflectiveOperationException {
        if (!safeNativeBackground(view)) {
            return false;
        }
        if (!((Boolean) this.groupChild.invoke(view, EMPTY_ARGS)).booleanValue()) {
            return true;
        }
        Method method = this.notificationParent;
        View view2 = method == null ? null : (View) method.invoke(view, EMPTY_ARGS);
        if (view2 == null || !safeNativeBackground(view2)) {
            return false;
        }
        if (isSummaryShowingExpandedCards(view2)) {
            return true;
        }
        return isDismissingGroupChild(view) && this.rows.containsKey(view);
    }

    private boolean safeNativeBackground(View view) throws ReflectiveOperationException {
        return (restrictedSurface(view) || ((Boolean) this.gutsExposed.invoke(view, EMPTY_ARGS)).booleanValue() || ((Boolean) this.launchRunning.invoke(view, EMPTY_ARGS)).booleanValue()) ? false : true;
    }

    static int summaryHeight(int i, int i2, int i3) {
        return Math.max(0, (i - i2) - Math.max(0, i3));
    }

    static boolean supportedTemplate(String str) {
        return str == null || str.isEmpty() || Notification.BigTextStyle.class.getName().equals(str);
    }

    private static Method optional(Class<?> cls, String str) {
        try {
            Method m = cls.getMethod(str, new Class[0]);
            m.setAccessible(true);
            return m;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    static Surface surface(String str, String str2, boolean z, boolean z2) {
        if ("call".equals(str2) || "android.app.Notification$CallStyle".equals(str)) {
            return Surface.CALL;
        }
        if ("android.app.Notification$MediaStyle".equals(str) || "android.app.Notification$DecoratedMediaCustomViewStyle".equals(str)) {
            return Surface.MEDIA;
        }
        if (z2) {
            return Surface.COLORIZED;
        }
        if (z) {
            return Surface.SUMMARY;
        }
        return supportedTemplate(str) ? Surface.STANDARD : Surface.OUTER_ONLY;
    }

    private Surface surfaceForRow(View view, Card cachedCard) throws ReflectiveOperationException {
        Method method;
        Object objInvoke;
        Method method2;
        Method method3;
        Method method4 = this.entryAdapter;
        Object objInvoke2 = method4 == null ? null : method4.invoke(view, EMPTY_ARGS);
        if (objInvoke2 != null && (method3 = this.adapterBundle) != null && ((Boolean) method3.invoke(objInvoke2, EMPTY_ARGS)).booleanValue()) {
            return Surface.BUNDLE;
        }
        StatusBarNotification statusBarNotification = (objInvoke2 == null || (method2 = this.adapterSbn) == null) ? null : (StatusBarNotification) method2.invoke(objInvoke2, EMPTY_ARGS);
        if (statusBarNotification == null && this.sbn != null && (objInvoke = this.entry.invoke(view, EMPTY_ARGS)) != null) {
            statusBarNotification = (StatusBarNotification) this.sbn.invoke(objInvoke, EMPTY_ARGS);
        }
        Notification notification = statusBarNotification == null ? null : statusBarNotification.getNotification();
        if (notification == null) {
            return Surface.UNBOUND;
        }
        if (cachedCard != null && cachedCard.cachedNotification == notification && cachedCard.cachedSurface != null) {
            return cachedCard.cachedSurface;
        }
        String string = notification.extras != null ? notification.extras.getString("android.template") : null;
        boolean zBooleanValue = (notification.extras == null || !notification.extras.getBoolean("android.colorized")) ? false : true;
        if (zBooleanValue) {
            if (objInvoke2 == null || (method = this.adapterColorized) == null) {
                Method method5 = this.notificationColorized;
                if (method5 != null) {
                    zBooleanValue = ((Boolean) method5.invoke(notification, EMPTY_ARGS)).booleanValue();
                }
            } else {
                zBooleanValue = ((Boolean) method.invoke(objInvoke2, EMPTY_ARGS)).booleanValue();
            }
        }
        Surface resolved = surface(string, notification.category, (notification.flags & 512) != 0 ? true : false, zBooleanValue);
        if (cachedCard != null) {
            cachedCard.cachedNotification = notification;
            cachedCard.cachedSurface = resolved;
        }
        return resolved;
    }

    boolean isReady() {
        return this.ready;
    }

    void setEnabled(boolean z) {
        this.enabled = z;
    }

    private int id(Resources resources, String str) {
        return resources.getIdentifier(str, "id", "android");
    }

    void update(View view) {
        Iterator<View> it;
        int i;
        View view2;
        Object obj;
        View view3;
        View viewFindTemplate;
        Card card;
        Card card2;
        Iterator<Inset> it2;
        Object objInvoke;
        if (this.ready && this.enabled) {
            try {
                if (this.shadeRoot != view.getRootView()) {
                    clear();
                    View rootView = view.getRootView();
                    this.shadeRoot = rootView;
                    this.scannedRows = Math.max(this.scannedRows, discover(rootView));
                    Resources resources = view.getResources();
                    this.columnId = id(resources, "notification_main_column");
                    this.templateId = id(resources, "status_bar_latest_event_content");
                    this.collapsedLayout = resources.getIdentifier("notification_2025_template_collapsed_base", "layout", "android");
                    this.expandedLayout = resources.getIdentifier("notification_2025_template_expanded_base", "layout", "android");
                    this.bigTextLayout = resources.getIdentifier("notification_2025_template_expanded_big_text", "layout", "android");
                    this.smartReplyId = id(resources, "smart_reply_container");
                    this.normalToken = resources.getIdentifier("customColorSurfaceEffect1", "color", "android");
                    this.darkToken = resources.getIdentifier("system_surface_container_dark", "color", "android");
                    this.lightToken = resources.getIdentifier("system_surface_container_light", "color", "android");
                    this.outerMargin = resources.getIdentifier("notification_2025_margin", "dimen", "android");
                    String pkg = view.getContext().getPackageName();
                    this.materialBgId = resources.getIdentifier("notification_material_bg", "drawable", pkg);
                    this.rippleUntintedColorId = resources.getIdentifier("notification_ripple_untinted_color", "color", pkg);
                } else if (AospPanelsBridge.isMidQsExpansion() && !this.rows.isEmpty()) {
                    float qsFrac = AospPanelsBridge.currentQsExpansionFraction();
                    if (qsFrac >= 0.35f) {
                        return;
                    }
                    long nowMs = SystemClock.uptimeMillis();
                    if (nowMs - this.lastMidQsUpdateMs < 48L) {
                        return;
                    }
                    this.lastMidQsUpdateMs = nowMs;
                }
                Context context = view.getContext();
                int i2 = 0;
                int i3 = (context.getResources().getConfiguration().uiMode & 48) == 32 ? this.darkToken : this.lightToken;
                if (i3 == 0 && (i3 = this.normalToken) == 0) {
                    clear();
                    this.problem = "missing notification surface color";
                    return;
                }
                this.color = AospPanelsBridge.resolveNotificationCardColor(context, i3);
                Iterator<Card> it3 = this.rows.values().iterator();
                while (it3.hasNext()) {
                    it3.next().present = false;
                }
                this.problem = "";
                AospPanelsBridge.pruneHiddenSurfaceBlurs();
                int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
                for (View next : this.attached) {
                    if (!next.isAttachedToWindow() || next.getRootView() != this.shadeRoot) {
                        continue;
                    }
                    i4++;
                    if (!next.isShown() || AospPanelsBridge.effectiveWindowAlpha(next) <= 0.01f) {
                        AospPanelsBridge.releaseCardBlur(next);
                        continue;
                    }
                    i5++;
                    try {
                        Card existing = this.rows.get(next);
                        boolean isRestr = restricted(next);
                        if (isRestr && !canTintBackground(next) && !isExpandedGroupSummaryForJoin(next)) {
                            if (existing != null) {
                                existing.wasRestricted = true;
                            }
                            i6++;
                            continue;
                        }
                        Surface surfaceForRow = surfaceForRow(next, existing);
                        this.seenSurfaces.add(surfaceForRow);
                        int rowTint = this.color;
                        if (surfaceForRow == Surface.COLORIZED) {
                            int ct = this.currentTint == null ? 0 : ((Integer) this.currentTint.invoke(next, EMPTY_ARGS)).intValue();
                            if (ct == 0) {
                                i6++;
                                continue;
                            }
                            rowTint = ct;
                        } else if (surfaceForRow != Surface.CALL && !surfaceForRow.usesShadeBackground()) {
                            i8++;
                        }
                        i7++;
                        View bgView = (View) this.background.get(next);
                        if (bgView == null) {
                            continue;
                        }
                        View smallTpl = null;
                        View largeTpl = null;
                        boolean midQsAnim = AospPanelsBridge.isMidQsExpansion();
                        boolean isSummary = false;
                        boolean isChild = false;
                        if (existing != null && existing.bg == bgView && midQsAnim) {
                            smallTpl = existing.small;
                            largeTpl = existing.large;
                            isSummary = existing.cachedIsSummary;
                            isChild = existing.cachedIsChild;
                        } else {
                            isSummary = ((Boolean) this.groupSummary.invoke(next, EMPTY_ARGS)).booleanValue();
                            isChild = ((Boolean) this.groupChild.invoke(next, EMPTY_ARGS)).booleanValue();
                            Object priv = (surfaceForRow == Surface.STANDARD && !isSummary && !isChild)
                                    ? this.privateLayout.invoke(next, EMPTY_ARGS) : null;
                            if (priv != null) {
                                try {
                                    View cRoot = (View) this.contracted.invoke(priv, EMPTY_ARGS);
                                    View eRoot = (View) this.expanded.invoke(priv, EMPTY_ARGS);
                                    if (existing != null && existing.bg == bgView
                                            && existing.cachedTemplatesReady
                                            && existing.cachedContractedRoot == cRoot
                                            && existing.cachedExpandedRoot == eRoot) {
                                        smallTpl = existing.small;
                                        largeTpl = existing.large;
                                    } else {
                                        smallTpl = findTemplate(cRoot, true);
                                        largeTpl = findTemplate(eRoot, false);
                                        if (existing != null && existing.bg == bgView) {
                                            existing.cachedContractedRoot = cRoot;
                                            existing.cachedExpandedRoot = eRoot;
                                            existing.cachedTemplatesReady = true;
                                        }
                                    }
                                } catch (Exception eTpl) {
                                    this.problem = eTpl.toString();
                                }
                            }
                        }
                        if (existing != null && existing.bg != bgView) {
                            remove(existing);
                            this.rows.remove(next);
                            existing = null;
                        }
                        if (existing == null) {
                            existing = new Card(next, bgView);
                            this.rows.put(next, existing);
                            this.bgToCard.put(bgView, existing);
                            next.invalidate();
                        } else if (existing.wasRestricted && !isRestr) {
                            existing.wasRestricted = false;
                            if (next.willNotDraw()) {
                                next.setWillNotDraw(false);
                            }
                            next.invalidate();
                            bgView.invalidate();
                        }
                        existing.wasRestricted = isRestr;
                        existing.cachedIsSummary = isSummary;
                        existing.cachedIsChild = isChild;
                        existing.present = true;
                        existing.update(surfaceForRow, smallTpl, largeTpl, rowTint);
                        if (smallTpl != null || largeTpl != null) {
                            i9++;
                        }
                        for (Inset ins : existing.insets) {
                            if (ins.owned) i10++;
                        }
                    } catch (Exception eRow) {
                        this.problem = eRow.toString();
                    }
                }
                Iterator<Card> it5 = this.rows.values().iterator();
                while (it5.hasNext()) {
                    Card next2 = it5.next();
                    if (!next2.present) {
                        remove(next2);
                        it5.remove();
                    }
                }
                updateJoinedCorners();
                this.matchedPeak = Math.max(this.matchedPeak, i4);
                this.visiblePeak = Math.max(this.visiblePeak, i5);
                this.lastCount = Math.max(this.lastCount, this.rows.size());
                this.commonRows = Math.max(this.commonRows, i7);
                this.restrictedRows = Math.max(this.restrictedRows, i6);
                this.otherStyles = Math.max(this.otherStyles, i8);
                this.lastTemplates = Math.max(this.lastTemplates, i9);
                this.lastModified = Math.max(this.lastModified, i10);
            } catch (RuntimeException e4) {
                clear();
                this.problem = e4.toString();
            }
        }
    }

    private int discover(View view) {
        if (view == null) {
            return 0;
        }
        this.fluidCards.invalidateIfRow(view);
        if (this.rowType.isInstance(view)) {
            this.attached.add(view);
            int iDiscover = JOIN_TOP;
            try {
                if (this.childrenContainer != null) {
                    Object childCont = this.childrenContainer.invoke(view, EMPTY_ARGS);
                    if (childCont instanceof View) {
                        iDiscover += discover((View) childCont);
                    }
                }
            } catch (Throwable ignored) {
            }
            return iDiscover;
        }
        int iDiscover = 0;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i += JOIN_TOP) {
                iDiscover += discover(viewGroup.getChildAt(i));
            }
        }
        return iDiscover;
    }

    private boolean isGroupContainer(ViewGroup viewGroup) {
        if (this.childrenContainerType != null) {
            return this.childrenContainerType.isInstance(viewGroup);
        }
        try {
            for (int idx = 0; idx < viewGroup.getChildCount(); idx++) {
                View ch = viewGroup.getChildAt(idx);
                if (this.rowType.isInstance(ch) && ((Boolean) this.groupChild.invoke(ch, EMPTY_ARGS)).booleanValue()) {
                    View parentRow = this.notificationParent != null ? (View) this.notificationParent.invoke(ch, EMPTY_ARGS) : null;
                    return parentRow != null && this.childrenContainer.invoke(parentRow, EMPTY_ARGS) == viewGroup;
                }
            }
        } catch (Exception ignored) {}
        return false;
    }

    private void updateJoinedCorners() {
        int i;
        this.rowParents.clear();
        for (Card card : this.rows.values()) {
            card.nextJoined = 0;
            card.measuredThisPass = false;
            ViewParent parent = card.row.getParent();
            if (parent instanceof ViewGroup) {
                this.rowParents.add((ViewGroup) parent);
            }
        }
        int i2 = 0;
        ArrayList<ViewGroup> groupContainers = this.groupContainersScratch;
        groupContainers.clear();
        for (ViewGroup viewGroup : this.rowParents) {
            if (isGroupContainer(viewGroup)) {
                groupContainers.add(viewGroup);
                continue;
            }
            boolean nsslOverscrolling = isStackOverscrolling(viewGroup);
            float density = viewGroup.getResources().getDisplayMetrics().density;
            int dp120 = Math.round(120.0f * density);
            int dp1 = Math.round(density);
            int dp20 = Math.round(20.0f * density);
            boolean unlockedShadeResolved = false;
            boolean unlockedShade = false;
            List<View> listSortedVisibleStackChildren = AospPanelsBridge.sortedVisibleStackChildren(viewGroup);
            Card card2 = null;
            for (int i3 = 0; i3 < listSortedVisibleStackChildren.size(); i3++) {
                View view = listSortedVisibleStackChildren.get(i3);
                if (view.getVisibility() == 0 && view.getHeight() != 0) {
                    Card card3 = this.rows.get(view);
                    if (card3 == null) {
                        card2 = null;
                    } else if (!card3.measureStackPosition()) {
                        card2 = null;
                    } else {
                        card3.measuredThisPass = true;
                        if (!unlockedShadeResolved) {
                            unlockedShade = !AospPanelsBridge.isRowOnKeyguard(view);
                            unlockedShadeResolved = true;
                        }
                        boolean sameSectionPair = card2 != null && unlockedShade && sameNotificationBucket(card2.row, view);
                        boolean wasJoinedPair = card2 != null
                                && (card2.joined & JOIN_BOTTOM) != 0
                                && (card3.joined & JOIN_TOP) != 0;
                        // ColorOS custom spring overscroll stretches inter-card spacing without setting AOSP
                        // getCurrentOverScrollAmount(); consecutive rows in the same section bucket (with no
                        // intervening SectionHeaderView/MediaContainerView) must keep 4dp inner corners joined.
                        int effGap = (unlockedShade && (sameSectionPair || (nsslOverscrolling && wasJoinedPair)))
                                ? dp120
                                : card3.joinGap;
                        int effTol = card3.alignmentTolerance;
                        int clipLimit = card3.joinGap;
                        float card3VisH = (card3.stackBottom - card3.stackTop) - Math.max(0, card3.topClip) - Math.max(0, card3.bottomClip);
                        int minJoinVisH = unlockedShade ? dp1 : dp20;
                        if (card2 != null
                                && card3VisH >= minJoinVisH
                                && sameSeam(card2.stackBottom, card3.stackTop, card2.stackX, card3.stackX, card2.row.getWidth(), view.getWidth(), effGap, effTol)
                                && card2.bottomClip <= clipLimit
                                && card3.topClip <= clipLimit) {
                            boolean c2Swiped = AospPanelsBridge.shouldForceSwipedOuterCorners(card2.row);
                            boolean c3Swiped = AospPanelsBridge.shouldForceSwipedOuterCorners(view);
                            if (!c2Swiped && !c3Swiped) {
                                card2.nextJoined |= JOIN_BOTTOM;
                                card3.nextJoined |= JOIN_TOP;
                            }
                            i2++;
                        }
                        card2 = card3;
                    }
                }
            }
        }
        for (Card card : this.rows.values()) {
            if (!card.measuredThisPass) {
                continue;
            }
            if (card.cachedIsSummary) {
                AospPanelsBridge.setGroupSummaryJoinFlags(
                        card.row,
                        (card.nextJoined & JOIN_TOP) != 0,
                        (card.nextJoined & JOIN_BOTTOM) != 0
                );
            }
        }
        for (ViewGroup groupVg : groupContainers) {
            int gSeams = joinGroupCorners(groupVg);
            if (gSeams > 0) {
                i2 += gSeams;
            }
        }
        this.rowParents.clear();
        this.peakSeams = Math.max(this.peakSeams, i2);
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zAreAnimatorsEnabled = ValueAnimator.areAnimatorsEnabled();
        boolean anyRowMoving = false;
        for (Card card4 : this.rows.values()) {
            card4.joined = card4.nextJoined;
            boolean skipJoinAnim = false;
            try {
                if (!anyRowMoving) {
                    if (this.animatingY != null && ((Boolean) this.animatingY.invoke(null, card4.row)).booleanValue()) {
                        anyRowMoving = true;
                    } else if (this.animatingHeight != null && this.heightProperty != null
                            && ((Boolean) this.animatingHeight.invoke(null, card4.row, this.heightProperty)).booleanValue()) {
                        anyRowMoving = true;
                    } else if (isGroupTransitionActive(card4.row)) {
                        anyRowMoving = true;
                    }
                }
                if (card4.cachedIsChild) {
                    View pRow = this.notificationParent == null ? null : (View) this.notificationParent.invoke(card4.row, EMPTY_ARGS);
                    View pCont = (card4.row.getParent() instanceof View) ? (View) card4.row.getParent() : null;
                    if ((pRow != null && isGroupTransitionActive(pRow)) || (pCont != null && !isGroupHeaderActiveForExpandedGroup(pCont, null))) {
                        anyRowMoving = true;
                    }
                }
            } catch (Exception ignored) {}
            if (!card4.measuredThisPass) {
                boolean keepSeeded = false;
                try {
                    if (isGroupTransitionActive(card4.row)) {
                        keepSeeded = true;
                    } else if (card4.cachedIsChild && this.notificationParent != null) {
                        View pRow = (View) this.notificationParent.invoke(card4.row, EMPTY_ARGS);
                        if (pRow != null && isGroupTransitionActive(pRow)) {
                            keepSeeded = true;
                        }
                    }
                } catch (Exception ignored) {}
                if (!keepSeeded) {
                    card4.joinSeeded = false;
                }
            } else if (!skipJoinAnim && card4.nextJoined != 0 && AospPanelsBridge.isShadePullingDown() && !AospPanelsBridge.isRowOnKeyguard(card4.row)) {
                skipJoinAnim = true;
            }
            boolean animateJoin = zAreAnimatorsEnabled && card4.joinSeeded && !skipJoinAnim;
            if (card4.measuredThisPass) {
                card4.joinSeeded = true;
                boolean movedNow = !Float.isNaN(card4.prevStackTop)
                        && (Math.abs(card4.stackTop - card4.prevStackTop) > 0.25f
                        || Math.abs(card4.stackBottom - card4.prevStackBottom) > 0.25f);
                card4.prevStackTop = card4.stackTop;
                card4.prevStackBottom = card4.stackBottom;
                if (movedNow) {
                    card4.settleFrames = 3;
                    anyRowMoving = true;
                } else if (card4.settleFrames > 0) {
                    card4.settleFrames--;
                    anyRowMoving = true;
                }
            }
            card4.cornerTransition.target(card4.joined, jUptimeMillis, animateJoin);
            try {
                card4.updateCorners(jUptimeMillis);
                if (card4.cachedIsSummary) {
                    AospPanelsBridge.syncExpandedGroupHeaderTopRadius(card4.row, card4.radii[0]);
                }
                if (card4.cornerTransition.isRunning(jUptimeMillis)
                        || card4.nativeCornerTransition.isRunning(jUptimeMillis)) {
                    anyRowMoving = true;
                }
            } catch (Exception e) {
                this.problem = e.toString();
            }
        }
        if (anyRowMoving && this.shadeRoot != null) {
            this.shadeRoot.postInvalidateOnAnimation();
            AospPanelsBridge.requestImmediateCardsFrame(this.shadeRoot);
        }
    }

    private int rowBucket(View row) {
        if (row == null || this.entry == null || this.entryBucket == null) {
            return -1;
        }
        try {
            Object ent = this.entry.invoke(row, EMPTY_ARGS);
            if (ent == null) {
                return -1;
            }
            Object b = this.entryBucket.invoke(ent, EMPTY_ARGS);
            return b instanceof Number ? ((Number) b).intValue() : -1;
        } catch (Throwable ignored) {
            return -1;
        }
    }

    private boolean sameNotificationBucket(View rowA, View rowB) {
        int bA = rowBucket(rowA);
        int bB = rowBucket(rowB);
        return bA >= 0 && bA == bB;
    }

    private boolean isStackOverscrolling(ViewGroup vg) {
        if (vg == null) {
            return false;
        }
        try {
            if (!this.overScrollAmountResolved) {
                this.overScrollAmountResolved = true;
                try {
                    this.overScrollAmountMethod = vg.getClass().getMethod("getCurrentOverScrollAmount", Boolean.TYPE);
                } catch (NoSuchMethodException ignored) {
                    this.overScrollAmountMethod = null;
                }
            }
            if (this.overScrollAmountMethod != null && this.overScrollAmountMethod.getDeclaringClass().isInstance(vg)) {
                Object topObj = this.overScrollAmountMethod.invoke(vg, Boolean.TRUE);
                Object botObj = this.overScrollAmountMethod.invoke(vg, Boolean.FALSE);
                float top = topObj instanceof Number ? Math.abs(((Number) topObj).floatValue()) : 0f;
                float bot = botObj instanceof Number ? Math.abs(((Number) botObj).floatValue()) : 0f;
                if (top > 0.5f || bot > 0.5f) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    private int joinGroupCorners(ViewGroup viewGroup) {
        try {
            View view = null;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (this.rowType.isInstance(childAt) && ((Boolean) this.groupChild.invoke(childAt, EMPTY_ARGS)).booleanValue()) {
                    Method method2 = this.notificationParent;
                    if (method2 != null) {
                        view = (View) method2.invoke(childAt, EMPTY_ARGS);
                        break;
                    }
                }
            }
            if (view == null || this.childrenContainer.invoke(view, EMPTY_ARGS) != viewGroup) {
                return -1;
            }
            Method method = this.userLocked;
            if (!isSummaryShowingExpandedCards(view)
                    && !((Boolean) this.expansionChanging.invoke(view, EMPTY_ARGS)).booleanValue()
                    && !groupAnimationRunning(view)
                    && !this.userExpanding.getBoolean(view)
                    && (method == null || !((Boolean) method.invoke(view, EMPTY_ARGS)).booleanValue())) {
                return 0;
            }
            List<?> list;
            Method method3 = this.attachedGroupChildren;
            if (method3 != null) {
                list = (List<?>) method3.invoke(viewGroup, EMPTY_ARGS);
            } else {
                ArrayList<View> arrayList = new ArrayList<>();
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    if (this.rowType.isInstance(viewGroup.getChildAt(i3))) {
                        arrayList.add(viewGroup.getChildAt(i3));
                    }
                }
                arrayList.sort((a, b) -> Float.compare(a.getY(), b.getY()));
                list = arrayList;
            }
            boolean isSummaryExpandedNow = isSummaryShowingExpandedCards(view);
            boolean isExpandingGroupNow = isSummaryExpandedNow && (isGroupTransitionActive(view) || AospPanelsBridge.isGroupCollapsingWithCards(view));
            boolean headerActive = isGroupHeaderActiveForExpandedGroup(viewGroup, list);
            Card summaryCard = this.rows.get(view);
            int i4 = 0;
            Card card = null;
            for (Object obj : list) {
                if (obj instanceof View) {
                    View view2 = (View) obj;
                    if (view2.getParent() == viewGroup && this.rowType.isInstance(view2)
                            && ((Boolean) this.groupChild.invoke(view2, EMPTY_ARGS)).booleanValue()
                            && this.notificationParent.invoke(view2, EMPTY_ARGS) == view) {
                        if (isChildRowActiveInGroup(view2) && view2.getHeight() != 0) {
                            Card card2 = this.rows.get(view2);
                            if (card2 != null && card2.hasVisibleGroupBackground() && card2.measureStackPosition(true)) {
                                card2.measuredThisPass = true;
                                boolean c2Swiped = AospPanelsBridge.shouldForceSwipedOuterCorners(view2);
                                if (card != null) {
                                    int gap = card2.joinGap;
                                    boolean expandingOverlapSeam = isExpandingGroupNow
                                            && Math.abs(card.stackX - card2.stackX) <= card2.alignmentTolerance
                                            && card2.stackTop <= (card.stackBottom + gap + card2.alignmentTolerance);
                                    if ((sameSeam(card.stackBottom, card2.stackTop, card.stackX, card2.stackX, card.row.getWidth(), view2.getWidth(), gap, card2.alignmentTolerance)
                                            && card.bottomClip <= gap && card2.topClip <= gap) || expandingOverlapSeam) {
                                        boolean c1Swiped = AospPanelsBridge.shouldForceSwipedOuterCorners(card.row);
                                        if (!c1Swiped && !c2Swiped) {
                                            card.nextJoined |= JOIN_BOTTOM;
                                            card2.nextJoined |= JOIN_TOP;
                                        }
                                        i4++;
                                    }
                                } else if (!c2Swiped) {
                                    boolean nearHeaderTop = view2.getY() <= card2.dp(64) || isExpandingGroupNow;
                                    if (headerActive && nearHeaderTop && (card2.topClip <= card2.joinGap || isExpandingGroupNow)) {
                                        card2.nextJoined |= JOIN_TOP;
                                        i4++;
                                    } else if (!headerActive && summaryCard != null && (summaryCard.nextJoined & JOIN_TOP) != 0 && card2.topClip <= card2.joinGap) {
                                        card2.nextJoined |= JOIN_TOP;
                                        i4++;
                                    }
                                }
                                card = card2;
                            }
                        }
                    }
                }
            }
            if (card != null && !AospPanelsBridge.shouldForceSwipedOuterCorners(card.row)) {
                if (summaryCard != null && (summaryCard.nextJoined & JOIN_BOTTOM) != 0
                        && (isSummaryExpandedNow ? summaryCard.bottomClip <= summaryCard.joinGap : card.bottomClip <= card.joinGap)) {
                    card.nextJoined |= JOIN_BOTTOM;
                    i4++;
                }
            }
            return i4;
        } catch (Throwable unused) {
            return 0;
        }
    }

    static boolean sameSeam(float f, float f2, float f3, float f4, int i, int i2, int i3, int i4) {
        float f5 = f2 - f;
        return f5 >= ((float) (-Math.min(i4, 4))) && f5 <= ((float) (i3 + JOIN_TOP)) && Math.abs(f3 - f4) <= ((float) i4) && i > 0 && Math.abs(i - i2) <= i4;
    }

    void beginPull() {
        for (Card c : this.rows.values()) {
            c.joinSeeded = false;
        }
        this.peakSeams = 0;
        this.tintedThisPull = 0;
        this.replacedThisPull = 0;
        this.boundPasses = 0;
        this.lastPaint = "none";
        this.seenSurfaces.clear();
        this.rowDraws = 0;
        this.drawsThisPull = 0;
        this.visiblePeak = 0;
        this.matchedPeak = 0;
        this.scannedRows = 0;
        this.lastModified = 0;
        this.lastTemplates = 0;
        this.otherStyles = 0;
        this.restrictedRows = 0;
        this.commonRows = 0;
        this.lastCount = 0;
    }

    private View findTemplate(View view, boolean z) {
        if (view == null) {
            return null;
        }
        if (matchesTemplate(view, z)) {
            return view;
        }
        int i = this.templateId;
        View viewFindViewById = i == 0 ? null : view.findViewById(i);
        if (viewFindViewById == null || viewFindViewById == view || !matchesTemplate(viewFindViewById, z)) {
            return null;
        }
        return viewFindViewById;
    }

    private boolean matchesTemplate(View view, boolean z) {
        Object tag = view.getTag(android.R.id.widget_frame);
        if (tag instanceof Integer) {
            Integer num = (Integer) tag;
            if (num.intValue() != 0) {
                return matchesLayoutId(z, num.intValue(), this.collapsedLayout, this.expandedLayout, this.bigTextLayout);
            }
        }
        if (this.templateId == 0 || view.getId() != this.templateId) {
            return false;
        }
        Object tag2 = view.getTag();
        if (z) {
            return "base".equals(tag2);
        }
        return "big".equals(tag2) || "bigText".equals(tag2);
    }

    private void remove(Card card) {
        this.bgToCard.remove(card.bg);
        AospPanelsBridge.releaseCardBlur(card.row);
        card.releaseCorners();
        card.restore();
        card.ripple.jumpToCurrentState();
        card.ripple.setCallback(null);
        card.row.invalidate();
        card.bg.invalidate();
        this.overlayBackgrounds.invalidateOwner(card.row);
    }

    void clear() {
        if (this.rows.isEmpty() && this.shadeRoot == null) {
            return;
        }
        this.fluidCards.clear();
        Iterator<Card> it = this.rows.values().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        this.overlayBackgrounds.invalidateAll();
        this.overlayCorners.clear();
        this.rowParents.clear();
        this.bgToCard.clear();
        this.rows.clear();
        this.shadeRoot = null;
    }

    String report() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.ready) {
            str = "enabled=" + this.enabled + " active=" + this.rows.size() + " peak=" + this.lastCount + " attachedEvents=" + this.attachEvents + " scanned=" + this.scannedRows + " matched=" + this.matchedPeak + " shown=" + this.visiblePeak + " rowDraws=" + this.rowDraws + " seamsPeak=" + this.peakSeams + " eligible=" + this.commonRows + " templates=" + this.lastTemplates + " insets=" + this.lastModified + " draws=" + this.drawCount + " drawsThisPull=" + this.drawsThisPull + " replacedChild=" + this.replacedThisPull + " tintedChild=" + this.tintedThisPull + " boundPasses=" + this.boundPasses + " lastPaint=" + this.lastPaint + " restricted=" + this.restrictedRows + " other=" + this.otherStyles + " overlayHook=" + this.overlayHook + " overlayDrawHooks=" + this.overlayDrawMethods.size() + " overlayBindings=" + this.overlayFlushes + " overlayDraws=" + this.overlayDraws + " nativeCorners=" + (this.nativeSetRadius != null ? true : false) + "/" + (this.nativeSyncClip != null) + " kinds=" + this.seenSurfaces + " tint=#" + Integer.toHexString(this.color);
        } else {
            str = "unavailable";
        }
        return sb.append(str).append(this.problem.isEmpty() ? "" : " " + this.problem).toString();
    }

    final class Card {
        final int alignmentTolerance;
        float appliedBottom;
        float appliedTop;
        boolean applyingNativeCorners;
        final LayerDrawable art;
        final GradientDrawable base;
        final View bg;
        int bottomClip;
        final Drawable.Callback callback;
        final int innerRadius;
        final int joinGap;
        int joined;
        boolean keepNativeFill;
        View large;
        NotificationNativeBlurSnapshot nativeBlur;
        Object[] nativeClipOwned;
        Object nativeClipOwner;
        Object[] nativeClipSource;
        boolean nativeCornersOwned;
        int nextJoined;
        float originalBottom;
        float originalTop;
        final int outerRadius;
        boolean present;
        final float[] radii;
        final RippleDrawable ripple;
        final View row;
        boolean joinSeeded;
        boolean measuredThisPass;
        boolean cachedIsSummary;
        boolean cachedIsChild;
        float prevStackTop = Float.NaN;
        float prevStackBottom = Float.NaN;
        int settleFrames;
        boolean shapePrepared;
        boolean wasRestricted;
        View small;
        float stackBottom;
        float stackTop;
        float stackX;
        int tint;
        int topClip;
        Notification cachedNotification;
        Surface cachedSurface;
        View cachedContractedRoot;
        View cachedExpandedRoot;
        boolean cachedTemplatesReady;
        final NotificationBackgroundTint nativeTint = new NotificationBackgroundTint();
        final NotificationCornerTransition cornerTransition = new NotificationCornerTransition();
        final NotificationCornerTransition nativeCornerTransition = new NotificationCornerTransition();
        final Set<View> shapedOverlays = Collections.newSetFromMap(new WeakHashMap());
        final ArrayList<Inset> insets = new ArrayList<>();

        Card(final View view, final View view2) throws ReflectiveOperationException {
            float[] fArr = new float[8];
            this.radii = fArr;
            this.row = view;
            this.bg = view2;
            Resources resources = view.getResources();
            int identifier = NotificationCards.this.materialBgId >= 0
                    ? NotificationCards.this.materialBgId
                    : resources.getIdentifier("notification_material_bg", "drawable", view.getContext().getPackageName());
            Drawable drawable = identifier == 0 ? null : view.getContext().getDrawable(identifier);
            if (drawable != null) {
                Drawable drawableMutate = drawable.mutate();
                if (drawableMutate instanceof LayerDrawable) {
                    LayerDrawable layerDrawable = (LayerDrawable) drawableMutate;
                    if (layerDrawable.getNumberOfLayers() > 0) {
                        Drawable drawable2 = layerDrawable.getDrawable(0);
                        if (drawable2 instanceof GradientDrawable) {
                            this.art = layerDrawable;
                            this.base = (GradientDrawable) drawable2;
                        } else {
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            this.base = gradientDrawable;
                            this.art = new LayerDrawable(new Drawable[]{gradientDrawable});
                        }
                    } else {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        this.base = gradientDrawable2;
                        this.art = new LayerDrawable(new Drawable[]{gradientDrawable2});
                    }
                } else {
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    this.base = gradientDrawable3;
                    this.art = new LayerDrawable(new Drawable[]{gradientDrawable3});
                }
            } else {
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                this.base = gradientDrawable4;
                this.art = new LayerDrawable(new Drawable[]{gradientDrawable4});
            }
            int identifier2 = NotificationCards.this.rippleUntintedColorId >= 0
                    ? NotificationCards.this.rippleUntintedColorId
                    : resources.getIdentifier("notification_ripple_untinted_color", "color", view.getContext().getPackageName());
            int color = identifier2 != 0 ? view.getContext().getColor(identifier2) : 536870912;
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            gradientDrawable5.setColor(-1);
            RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(color), this.art, gradientDrawable5);
            this.ripple = rippleDrawable;
            Drawable.Callback callback = new Drawable.Callback() {
                @Override // android.graphics.drawable.Drawable.Callback
                public void invalidateDrawable(Drawable drawable3) {
                    view.invalidate();
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public void scheduleDrawable(Drawable drawable3, Runnable runnable, long j) {
                    if (view2.getHandler() != null) {
                        view2.getHandler().postAtTime(runnable, drawable3, j);
                    }
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public void unscheduleDrawable(Drawable drawable3, Runnable runnable) {
                    view2.removeCallbacks(runnable);
                }
            };
            if (view.willNotDraw()) {
                view.setWillNotDraw(false);
            }
            this.callback = callback;
            rippleDrawable.setCallback(callback);
            this.innerRadius = dp(4);
            this.joinGap = dp(6);
            this.alignmentTolerance = Math.max(NotificationCards.JOIN_TOP, dp(NotificationCards.JOIN_TOP));
            // Aligned with marble Android 17: 24dp outer corners keep single-line collapsed cards
            // as crisp rounded rectangles (straight vertical sides) instead of half-circle pills.
            this.outerRadius = dp(24);
            Arrays.fill(fArr, -1.0f);
            float[] fArr2 = (float[]) NotificationCards.this.corners.get(view2);
            captureNativeCorners(fArr2[0], fArr2[4]);
        }

        int dp(int i) {
            return Math.round(i * this.row.getResources().getDisplayMetrics().density);
        }

        boolean drawInRow(Canvas canvas) throws ReflectiveOperationException {
            return drawInRow(canvas, 0f);
        }

        boolean drawInRow(Canvas canvas, float localClipTop) throws ReflectiveOperationException {
            int iMax;
            int iMax2;
            if (this.keepNativeFill) {
                return false;
            }
            boolean zBooleanValue = ((Boolean) NotificationCards.this.groupChild.invoke(this.row, EMPTY_ARGS)).booleanValue();
            if (AospPanelsBridge.effectiveWindowAlpha(this.row) <= 0.01f) {
                AospPanelsBridge.releaseCardBlur(this.row);
                NotificationCards.this.lastPaint = "row effectively hidden";
                return false;
            }
            boolean keepDismissingPaint = false;
            View groupParentRow = null;
            if (zBooleanValue) {
                groupParentRow = NotificationCards.this.notificationParent == null ? null : (View) NotificationCards.this.notificationParent.invoke(this.row, EMPTY_ARGS);
                keepDismissingPaint = NotificationCards.this.isDismissingGroupChild(this.row);
                if (!keepDismissingPaint) {
                    boolean parentExpanded = NotificationCards.this.isSummaryShowingExpandedCards(groupParentRow);
                    if (!parentExpanded) {
                        AospPanelsBridge.releaseCardBlur(this.row);
                        NotificationCards.this.lastPaint = "group background hidden";
                        return false;
                    }
                    if (NotificationCards.this.groupHidesBackground.getBoolean(this.row)) {
                        NotificationCards.this.groupHidesBackground.setBoolean(this.row, false);
                    }
                }
            }
            // Never use mPrivateLayout.getHeight() (which is maxContentHeight = 880px expanded height!) for swiping or
            // magnetically pulled group children; only bypass summary-collapse clipBottom during active 2->1 / collapsing dismiss.
            boolean unclipCollapsingDismissChild = zBooleanValue
                    && keepDismissingPaint
                    && groupParentRow != null
                    && AospPanelsBridge.isGroupCollapsingWithCards(groupParentRow);
            boolean zBooleanValue2 = ((Boolean) NotificationCards.this.groupSummary.invoke(this.row, EMPTY_ARGS)).booleanValue();
            View view = zBooleanValue2 ? (View) NotificationCards.this.childrenContainer.invoke(this.row, EMPTY_ARGS) : null;
            if (view == null || !view.isShown() || view.getAlpha() <= 0.0f) {
                view = (View) NotificationCards.this.privateLayout.invoke(this.row, EMPTY_ARGS);
            }
            View viewResolveVisibleCardContentLayout = AospPanelsBridge.resolveVisibleCardContentLayout(this.row, view);
            if (viewResolveVisibleCardContentLayout == null || !viewResolveVisibleCardContentLayout.isShown() || viewResolveVisibleCardContentLayout.getAlpha() <= 0.0f) {
                AospPanelsBridge.releaseCardBlur(this.row);
                NotificationCards.this.lastPaint = "no visible content";
                return false;
            }
            int iIntValue = ((Integer) NotificationCards.this.actualHeight.invoke(this.row, EMPTY_ARGS)).intValue();
            int iIntValue2 = ((Integer) NotificationCards.this.bgWidth.invoke(this.bg, EMPTY_ARGS)).intValue();
            int iIntValue3 = ((Integer) NotificationCards.this.bgHeight.invoke(this.bg, EMPTY_ARGS)).intValue();
            View view2 = (this.bg.getWidth() <= 0 || this.bg.getVisibility() != 0) ? viewResolveVisibleCardContentLayout : this.bg;
            if (view2 == viewResolveVisibleCardContentLayout || iIntValue2 <= 0) {
                iIntValue2 = view2.getWidth();
            }
            if (view2 == viewResolveVisibleCardContentLayout || iIntValue3 <= 0 || unclipCollapsingDismissChild) {
                iIntValue3 = iIntValue;
            }
            int iIntValue4 = unclipCollapsingDismissChild ? 0 : ((Integer) NotificationCards.this.clipTop.invoke(this.row, EMPTY_ARGS)).intValue();
            int iIntValue5 = unclipCollapsingDismissChild ? 0 : ((Integer) NotificationCards.this.clipBottom.invoke(this.row, EMPTY_ARGS)).intValue();
            int iMax3 = (unclipCollapsingDismissChild || view2 != this.bg || NotificationCards.this.topOverlap == null) ? 0 : Math.max(0, NotificationCards.this.topOverlap.getInt(this.bg));
            int iMax4 = (unclipCollapsingDismissChild || view2 != this.bg || NotificationCards.this.bottomOverlap == null) ? 0 : Math.max(0, NotificationCards.this.bottomOverlap.getInt(this.bg));
            if (zBooleanValue2) {
                boolean summaryExpanded = NotificationCards.this.isSummaryShowingExpandedCards(this.row);
                int effBottomOverlap = summaryExpanded ? iMax4 : 0;
                int iRound = Math.round(view2.getY());
                int iSummaryHeight = NotificationCards.summaryHeight(iIntValue, iRound, effBottomOverlap);
                iMax = Math.max(iMax3, iIntValue4 - iRound);
                iMax2 = Math.max(0, iIntValue5 - effBottomOverlap);
                iIntValue3 = iSummaryHeight;
            } else {
                iMax = Math.max(iIntValue4, iMax3);
                iMax2 = Math.max(iIntValue5, iMax4);
            }
            int localTopPx = localClipTop > 0f ? Math.max(0, Math.round(localClipTop) - view2.getTop()) : 0;
            int effClipTop = Math.max(0, Math.max(iMax, localTopPx));
            int iMin = (zBooleanValue2 ? iIntValue3 : (iIntValue > 0 ? iIntValue : iIntValue3)) - Math.max(0, iMax2);
            if (iIntValue2 <= 0 || iIntValue3 <= 0 || iMin <= effClipTop) {
                AospPanelsBridge.releaseCardBlur(this.row);
                NotificationCards.this.lastPaint = "empty bounds";
                return false;
            }
            iIntValue3 = iMin;
            int width = ((Boolean) NotificationCards.this.alignRight.invoke(this.bg, EMPTY_ARGS)).booleanValue() ? view2.getWidth() - iIntValue2 : 0;
            prepare(zBooleanValue2, zBooleanValue);
            int iSave = canvas.save();
            try {
                float fCanvasLeft = AospPanelsBridge.resolveCardCanvasLeft(this.row, view2);
                canvas.translate(fCanvasLeft, view2.getTop());
                canvas.concat(view2.getMatrix());
                int iMax5 = effClipTop;
                int i = iIntValue2 + width;
                if (!canvas.clipRect(width, iMax5, i, iMin)) {
                    AospPanelsBridge.releaseCardBlur(this.row);
                    NotificationCards.this.lastPaint = "canvas clipped";
                    return false;
                }
                this.ripple.setBounds(width, localTopPx > 0 ? iMax5 : 0, i, iIntValue3);
                AospPanelsBridge.applyCardClipBounds(this.row, width, iMax5, i, iMin, fCanvasLeft + view2.getTranslationX(), view2.getTop() + view2.getTranslationY());
                this.ripple.draw(canvas);
                return true;
            } finally {
                canvas.restoreToCount(iSave);
            }
        }

        boolean measureStackPosition() {
            return measureStackPosition(false);
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        boolean measureStackPosition(boolean isGroupChild) {
            try {
                if (!isGroupChild && ((Boolean) NotificationCards.this.groupChild.invoke(this.row, EMPTY_ARGS)).booleanValue()) {
                    return false;
                }
                if (isGroupChild) {
                    if (!NotificationCards.this.canTintBackground(this.row)) {
                        return false;
                    }
                } else if (NotificationCards.this.restricted(this.row) && !NotificationCards.this.isExpandedGroupSummaryForJoin(this.row)) {
                    return false;
                }
                if ((NotificationCards.this.removing != null && NotificationCards.this.removing.getBoolean(this.row))
                        || ((Boolean) NotificationCards.this.gutsExposed.invoke(this.row, EMPTY_ARGS)).booleanValue()
                        || ((Boolean) NotificationCards.this.launchRunning.invoke(this.row, EMPTY_ARGS)).booleanValue()) {
                    return false;
                }
                int iIntValue = ((Integer) NotificationCards.this.actualHeight.invoke(this.row, EMPTY_ARGS)).intValue();
                this.topClip = ((Integer) NotificationCards.this.clipTop.invoke(this.row, EMPTY_ARGS)).intValue();
                this.bottomClip = ((Integer) NotificationCards.this.clipBottom.invoke(this.row, EMPTY_ARGS)).intValue();
                int visBeforeState = iIntValue - Math.max(0, this.topClip) - Math.max(0, this.bottomClip);
                boolean rowOnKg = !isGroupChild && AospPanelsBridge.isRowOnKeyguard(this.row);
                if (visBeforeState <= 0 || (rowOnKg && visBeforeState < dp(20))) {
                    return false;
                }
                if (!isGroupChild && !rowOnKg && this.bottomClip > 0 && visBeforeState < dp(6)) {
                    return false;
                }
                if (NotificationCards.this.inShelf != null && NotificationCards.this.inShelf.getBoolean(this.row)) {
                    if (!rowOnKg && visBeforeState < dp(6)) {
                        return false;
                    }
                }
                // Always measure live on-screen bounds (row.getY() and actualHeight) in the same
                // coordinate space as sortedVisibleStackChildren(), preventing target-Y ViewState
                // lookahead from rendering sharp 4dp corners while cards are separated in flight or
                // mixing live vs target coordinates into asymmetric 4dp-against-24dp seams.
                this.stackTop = this.row.getY();
                this.stackBottom = this.stackTop + iIntValue;
                this.stackX = this.row.getLeft();
                return iIntValue > Math.max(0, this.topClip) + Math.max(0, this.bottomClip);
            } catch (Exception unused) {
                return false;
            }
        }

        boolean hasVisibleGroupBackground() throws ReflectiveOperationException {
            View parentRow = NotificationCards.this.notificationParent == null ? null : (View) NotificationCards.this.notificationParent.invoke(this.row, EMPTY_ARGS);
            if (NotificationCards.this.isSummaryShowingExpandedCards(parentRow)) {
                return true;
            }
            if (!NotificationCards.this.groupHidesBackground.getBoolean(this.row)) {
                if (this.bg.getVisibility() == 0 && this.bg.getAlpha() > 0.0f && NotificationCards.this.drawableAlpha.getInt(this.bg) > 0) {
                    return true;
                }
            }
            for (View view : NotificationCards.this.overlayBackgrounds.targetsForOwner(this.row, NotificationCards.this.shadeRoot)) {
                if (view.isShown() && view.getAlpha() > 0.0f) {
                    return true;
                }
            }
            return false;
        }

        void prepare(boolean z, boolean z2) throws ReflectiveOperationException {
            long nowMs = SystemClock.uptimeMillis();
            if (!this.shapePrepared) {
                this.cornerTransition.target(this.joined, nowMs, false);
                resolveCorners(nowMs);
            } else if (this.cornerTransition.isRunning(nowMs) || this.nativeCornerTransition.isRunning(nowMs)) {
                resolveCorners(nowMs);
                if (NotificationCards.this.canTintBackground(this.row)) {
                    applyNativeCorners();
                    applyOverlayCorners();
                }
                if (this.cornerTransition.isRunning(nowMs) || this.nativeCornerTransition.isRunning(nowMs)) {
                    this.row.postInvalidateOnAnimation();
                }
            }
            int iRound = NotificationCards.this.drawableAlpha.getInt(this.bg);
            if (z2) {
                int baseAlpha = (iRound > 0 && this.bg.getVisibility() == 0) ? iRound : 255;
                float bgAlpha = (this.bg.getVisibility() == 0 && this.bg.getAlpha() > 0.0f) ? this.bg.getAlpha() : 1.0f;
                iRound = Math.round(baseAlpha * bgAlpha);
            } else if (iRound <= 0 || this.bg.getVisibility() != 0) {
                iRound = 255;
            }
            if (this.ripple.getAlpha() != iRound) {
                this.ripple.setAlpha(iRound);
            }
            AospPanelsBridge.syncCardSurfaceAndRipple(this.ripple, this.row, this.art, this.base, this.radii);
            int bgDir = this.bg.getLayoutDirection();
            if (this.ripple.getLayoutDirection() != bgDir) {
                this.ripple.setLayoutDirection(bgDir);
            }
        }

        void captureNativeCorners(float f, float f2) {
            this.originalTop = f;
            this.originalBottom = f2;
            NotificationNativeBlurSnapshot notificationNativeBlurSnapshot = this.nativeBlur;
            if (notificationNativeBlurSnapshot != null) {
                notificationNativeBlurSnapshot.nativeRadius(f, f2);
            }
        }

        void prepareNativeBlur() {
            if (NotificationCards.this.enabled || NotificationCards.this.nativeBackgroundExtension == null || NotificationCards.this.nativeBlurProxy == null) {
                return;
            }
            try {
                Object obj = NotificationCards.this.nativeBackgroundExtension.get(this.bg);
                if (obj != null && NotificationCards.this.nativeBlurProxy.getDeclaringClass().isInstance(obj)) {
                    Object objInvoke = NotificationCards.this.nativeBlurProxy.invoke(obj, EMPTY_ARGS);
                    NotificationNativeBlurSnapshot notificationNativeBlurSnapshot = this.nativeBlur;
                    if (notificationNativeBlurSnapshot != null && !notificationNativeBlurSnapshot.matches(objInvoke)) {
                        this.nativeBlur.restore();
                        this.nativeBlur = null;
                    }
                    if (this.nativeBlur == null && objInvoke != null) {
                        this.nativeBlur = NotificationNativeBlurSnapshot.capture(objInvoke);
                    }
                    NotificationNativeBlurSnapshot notificationNativeBlurSnapshot2 = this.nativeBlur;
                    if (notificationNativeBlurSnapshot2 != null) {
                        notificationNativeBlurSnapshot2.beforeWrite();
                    }
                }
            } catch (Exception unused) {
            }
        }

        void resolveCorners(long j) throws ReflectiveOperationException {
            float fDp = this.outerRadius;
            this.nativeCornerTransition.target(fDp, fDp, j, ValueAnimator.areAnimatorsEnabled());
            float pVar = this.nativeCornerTransition.top(j);
            float fBottom = this.nativeCornerTransition.bottom(j);
            float pVar2 = pVar + ((this.innerRadius - pVar) * this.cornerTransition.top(j));
            float fBottom2 = fBottom + ((this.innerRadius - fBottom) * this.cornerTransition.bottom(j));
            int iShelfClipBottom = ((Integer) NotificationCards.this.clipBottom.invoke(this.row, EMPTY_ARGS)).intValue();
            if (iShelfClipBottom > 0) {
                boolean isGroupClip = false;
                if (this.cachedIsChild && NotificationCards.this.notificationParent != null) {
                    try {
                        View pRow = (View) NotificationCards.this.notificationParent.invoke(this.row, EMPTY_ARGS);
                        if (pRow != null && NotificationCards.this.isGroupTransitionActive(pRow)) {
                            isGroupClip = true;
                        }
                    } catch (Exception ignored) {}
                }
                if (!isGroupClip) {
                    float fShelfRound = Math.min(1.0f, iShelfClipBottom / (float) Math.max(1, this.innerRadius));
                    fBottom2 += (fBottom - fBottom2) * fShelfRound;
                }
            }
            boolean z2 = !this.shapePrepared;
            int i = 0;
            while (true) {
                float[] fArr = this.radii;
                if (i >= fArr.length) {
                    break;
                }
                float f2 = i < 4 ? pVar2 : fBottom2;
                if (fArr[i] != f2) {
                    fArr[i] = f2;
                    z2 = true;
                }
                i += NotificationCards.JOIN_TOP;
            }
            this.shapePrepared = true;
            if (z2) {
                for (int i2 = 0; i2 < this.art.getNumberOfLayers(); i2 += NotificationCards.JOIN_TOP) {
                    Drawable drawable = this.art.getDrawable(i2);
                    if (drawable instanceof GradientDrawable) {
                        ((GradientDrawable) drawable).setCornerRadii(this.radii);
                    }
                }
                this.row.invalidate();
            }
        }

        void updateCorners(long j) throws ReflectiveOperationException {
            float[] fArr = (float[]) NotificationCards.this.corners.get(this.bg);
            if (!this.nativeCornersOwned || fArr[0] != this.appliedTop || fArr[4] != this.appliedBottom) {
                captureNativeCorners(fArr[0], fArr[4]);
                this.nativeCornersOwned = false;
                clearNativeClipOwnership();
            }
            resolveCorners(j);
            if (!NotificationCards.this.canTintBackground(this.row)) {
                releaseCorners();
                return;
            }
            applyNativeCorners();
            applyOverlayCorners();
            AospPanelsBridge.syncCardSurfaceAndRipple(this.ripple, this.row, this.art, this.base, this.radii);
            if (this.cornerTransition.isRunning(j) || this.nativeCornerTransition.isRunning(j)) {
                this.row.postInvalidateOnAnimation();
                NotificationCards.this.overlayBackgrounds.invalidateOwner(this.row);
            }
        }

        void applyNativeCorners() throws ReflectiveOperationException {
            if (NotificationCards.this.nativeSetRadius == null) {
                return;
            }
            if (this.nativeCornersOwned) {
                float f = this.appliedTop;
                float[] fArr = this.radii;
                if (f == fArr[0] && this.appliedBottom == fArr[4]) {
                    return;
                }
            }
            prepareNativeBlur();
            float[] fArr2 = this.radii;
            this.appliedTop = fArr2[0];
            this.appliedBottom = fArr2[4];
            boolean z = true;
            this.nativeCornersOwned = true;
            this.applyingNativeCorners = true;
            try {
                NotificationCards.this.nativeSetRadius.invoke(this.bg, Float.valueOf(this.appliedTop), Float.valueOf(this.appliedBottom), false);
                NotificationNativeBlurSnapshot notificationNativeBlurSnapshot = this.nativeBlur;
                if (notificationNativeBlurSnapshot != null) {
                    notificationNativeBlurSnapshot.written();
                }
                if (NotificationCards.this.bottomRounded != null) {
                    Field field = NotificationCards.this.bottomRounded;
                    View view = this.bg;
                    if (this.originalBottom == 0.0f) {
                        z = false;
                    }
                    field.setBoolean(view, z);
                }
            } finally {
                this.applyingNativeCorners = false;
            }
        }

        void applyOverlayCorners() {
            if (this.shapedOverlays.isEmpty() && NotificationCards.this.overlayBackgrounds.isEmpty()) {
                return;
            }
            List<View> listTargetsForOwner = NotificationCards.this.overlayBackgrounds.targetsForOwner(this.row, NotificationCards.this.shadeRoot);
            Iterator<View> it = this.shapedOverlays.iterator();
            while (it.hasNext()) {
                View next = it.next();
                if (!listTargetsForOwner.contains(next)) {
                    NotificationCards.this.overlayCorners.restore(next);
                    it.remove();
                }
            }
            for (View view : listTargetsForOwner) {
                NotificationOverlayCorners notificationOverlayCorners = NotificationCards.this.overlayCorners;
                float[] fArr = this.radii;
                notificationOverlayCorners.apply(view, fArr[0], fArr[4]);
                this.shapedOverlays.add(view);
            }
        }

        Object[] nativeClipArguments(Object obj, float f, int i, int i2, float f2, int i3, int i4) {
            this.nativeClipOwner = obj;
            if (this.nativeClipSource == null) {
                this.nativeClipSource = new Object[6];
                this.nativeClipOwned = new Object[6];
            }
            this.nativeClipSource[0] = Float.valueOf(f);
            Object[] objArr = this.nativeClipSource;
            Object[] objArr2 = this.nativeClipOwned;
            Integer numValueOf = Integer.valueOf(i);
            objArr2[NotificationCards.JOIN_TOP] = numValueOf;
            objArr[NotificationCards.JOIN_TOP] = numValueOf;
            Object[] objArr3 = this.nativeClipSource;
            Object[] objArr4 = this.nativeClipOwned;
            Integer numValueOf2 = Integer.valueOf(i2);
            objArr4[NotificationCards.JOIN_BOTTOM] = numValueOf2;
            objArr3[NotificationCards.JOIN_BOTTOM] = numValueOf2;
            this.nativeClipSource[3] = Float.valueOf(f2);
            Object[] objArr5 = this.nativeClipSource;
            Object[] objArr6 = this.nativeClipOwned;
            Integer numValueOf3 = Integer.valueOf(i3);
            objArr6[4] = numValueOf3;
            objArr5[4] = numValueOf3;
            Object[] objArr7 = this.nativeClipSource;
            Object[] objArr8 = this.nativeClipOwned;
            Integer numValueOf4 = Integer.valueOf(i4);
            objArr8[5] = numValueOf4;
            objArr7[5] = numValueOf4;
            this.nativeClipOwned[0] = Float.valueOf(this.radii[0]);
            this.nativeClipOwned[3] = Float.valueOf(this.radii[4]);
            return this.nativeClipOwned;
        }

        void clearNativeClipOwnership() {
            this.nativeClipOwner = null;
            this.nativeClipOwned = null;
            this.nativeClipSource = null;
        }

        void releaseCorners() {
            Iterator<View> it = this.shapedOverlays.iterator();
            while (it.hasNext()) {
                NotificationCards.this.overlayCorners.restore(it.next());
            }
            this.shapedOverlays.clear();
            if (!this.nativeCornersOwned) {
                clearNativeClipOwnership();
                NotificationNativeBlurSnapshot notificationNativeBlurSnapshot = this.nativeBlur;
                if (notificationNativeBlurSnapshot != null) {
                    notificationNativeBlurSnapshot.restore();
                }
                this.nativeBlur = null;
                return;
            }
            this.nativeCornersOwned = false;
            this.applyingNativeCorners = true;
            try {
                float[] fArr = (float[]) NotificationCards.this.corners.get(this.bg);
                if (fArr[0] == this.appliedTop && fArr[4] == this.appliedBottom) {
                    if (NotificationCards.this.nativeSetRadius != null) {
                        NotificationCards.this.nativeSetRadius.invoke(this.bg, Float.valueOf(this.originalTop), Float.valueOf(this.originalBottom), false);
                    }
                    if (NotificationCards.this.nativeSyncClip != null && this.nativeClipOwner != null && this.nativeClipSource != null && (NotificationCards.this.nativeClipBackground == null || NotificationCards.this.nativeClipBackground.invoke(this.nativeClipOwner, EMPTY_ARGS) == this.bg)) {
                        NotificationCards.this.nativeSyncClip.invoke(this.nativeClipOwner, this.nativeClipSource);
                    }
                }
            } catch (Exception e) {
                NotificationCards.this.problem = e.toString();
            } finally {
                NotificationNativeBlurSnapshot notificationNativeBlurSnapshot2 = this.nativeBlur;
                if (notificationNativeBlurSnapshot2 != null) {
                    notificationNativeBlurSnapshot2.restore();
                }
                this.nativeBlur = null;
                clearNativeClipOwnership();
                this.applyingNativeCorners = false;
            }
        }

        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: boolean
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 5 more
            */
        void update(Surface surface, View smallView, View largeView, int tintColor) {
            boolean keepFill = false;
            if (this.keepNativeFill != keepFill || (!keepFill && this.tint != tintColor)) {
                this.keepNativeFill = keepFill;
                if (!keepFill) {
                    this.tint = tintColor;
                    this.base.setColor(tintColor);
                    this.nativeTint.setColor(tintColor);
                }
                this.row.invalidate();
                NotificationCards.this.overlayBackgrounds.invalidateOwner(this.row);
            }
            if (this.small != smallView || this.large != largeView || (!this.insets.isEmpty() && this.insets.get(0).density != this.row.getResources().getDisplayMetrics().densityDpi)) {
                restore();
                this.small = smallView;
                this.large = largeView;
                if (NotificationCards.this.outerMargin == 0) {
                    return;
                }
                int outerPx = this.row.getResources().getDimensionPixelSize(NotificationCards.this.outerMargin);
                if (this.large != null) {
                    boolean isBigText = "bigText".equals(this.large.getTag()) || Integer.valueOf(NotificationCards.this.bigTextLayout).equals(this.large.getTag(android.R.id.widget_frame));
                    add(this.large, NotificationCards.this.columnId, isBigText, outerPx, dp(16));
                    add(this.large, NotificationCards.this.smartReplyId, false, outerPx, dp(16));
                }
            }
            for (Inset inset : this.insets) {
                inset.apply();
            }
        }

        void add(View view, int i, boolean z, int i2, int i3) {
            View viewFindViewById;
            if (i == 0 || i2 == i3 || (viewFindViewById = view.findViewById(i)) == null || !(viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            this.insets.add(new Inset(viewFindViewById, z, i2, i3));
        }

        void restore() {
            Iterator<Inset> it = this.insets.iterator();
            while (it.hasNext()) {
                it.next().restore();
            }
            this.insets.clear();
            this.large = null;
            this.small = null;
        }
    }

    static float scaleRadius(float f, float f2, float f3, float f4) {
        return (f <= f2 || f3 <= f2) ? f : f2 + (Math.min(1.0f, (f - f2) / (f3 - f2)) * (f4 - f2));
    }

    private static final class Inset {
        final int density;
        final int from;
        boolean owned;
        final boolean padding;
        int previous;
        final int to;
        final View view;

        Inset(View view, boolean z, int i, int i2) {
            this.view = view;
            this.padding = z;
            this.from = i;
            this.to = i2;
            this.density = view.getResources().getDisplayMetrics().densityDpi;
        }

        int get(ViewGroup.MarginLayoutParams marginLayoutParams) {
            return this.padding ? this.view.getPaddingEnd() : marginLayoutParams.getMarginEnd();
        }

        void set(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
            if (this.padding) {
                View view = this.view;
                view.setPaddingRelative(view.getPaddingStart(), this.view.getPaddingTop(), i, this.view.getPaddingBottom());
            } else {
                marginLayoutParams.setMarginEnd(i);
                this.view.setLayoutParams(marginLayoutParams);
            }
        }

        void apply() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            int i;
            int i2;
            ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (i = get((marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams))) == (i2 = this.to)) {
                return;
            }
            this.owned = false;
            if (i == this.from) {
                this.previous = i;
                set(marginLayoutParams, i2);
                this.owned = true;
            }
        }

        void restore() {
            if (this.owned) {
                ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (get(marginLayoutParams) == this.to) {
                        set(marginLayoutParams, this.previous);
                    }
                }
            }
        }
    }
}
