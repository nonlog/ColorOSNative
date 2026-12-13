.class final Ldev/oos/nativepanels/NotificationCards;
.super Ljava/lang/Object;
.source "NotificationCards.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/oos/nativepanels/NotificationCards$Surface;,
        Ldev/oos/nativepanels/NotificationCards$Card;,
        Ldev/oos/nativepanels/NotificationCards$Inset;
    }
.end annotation


# static fields
.field private static final JOIN_BOTTOM:I = 0x2

.field private static final JOIN_TOP:I = 0x1

.field private static final ROW:Ljava/lang/String; = "com.android.systemui.statusbar.notification.row."


# instance fields
.field private actualHeight:Ljava/lang/reflect/Method;

.field private adapterBundle:Ljava/lang/reflect/Method;

.field private adapterColorized:Ljava/lang/reflect/Method;

.field private adapterSbn:Ljava/lang/reflect/Method;

.field private alignRight:Ljava/lang/reflect/Method;

.field private animatingHeight:Ljava/lang/reflect/Method;

.field private animatingY:Ljava/lang/reflect/Method;

.field private appearing:Ljava/lang/reflect/Field;

.field private attachEvents:I

.field private final attached:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private attachedGroupChildren:Ljava/lang/reflect/Method;

.field private background:Ljava/lang/reflect/Field;

.field private backgroundClipCard:Ldev/oos/nativepanels/NotificationCards$Card;

.field private bgHeight:Ljava/lang/reflect/Method;

.field private bgWidth:Ljava/lang/reflect/Method;

.field private bigTextLayout:I

.field private bottomClips:Ljava/lang/reflect/Field;

.field private bottomOverlap:Ljava/lang/reflect/Field;

.field private bottomRadius:Ljava/lang/reflect/Method;

.field private bottomRounded:Ljava/lang/reflect/Field;

.field private boundPasses:I

.field private childrenAnimating:Ljava/lang/reflect/Method;

.field private childrenContainer:Ljava/lang/reflect/Method;

.field private childrenExpanded:Ljava/lang/reflect/Method;

.field private clipBottom:Ljava/lang/reflect/Method;

.field private clipTop:Ljava/lang/reflect/Method;

.field private collapsedLayout:I

.field private color:I

.field private columnId:I

.field private commonRows:I

.field private contentTint:Ljava/lang/reflect/Method;

.field private contracted:Ljava/lang/reflect/Method;

.field private corners:Ljava/lang/reflect/Field;

.field private currentTint:Ljava/lang/reflect/Method;

.field private darkToken:I

.field private drawCount:I

.field private drawableAlpha:Ljava/lang/reflect/Field;

.field private drawsThisPull:I

.field private enabled:Z

.field private entry:Ljava/lang/reflect/Method;

.field private entryAdapter:Ljava/lang/reflect/Method;

.field private expanded:Ljava/lang/reflect/Method;

.field private expandedLayout:I

.field private expansionChanging:Ljava/lang/reflect/Method;

.field private extensionAnimationType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private extensionChildrenAnimating:Ljava/lang/reflect/Method;

.field private final fluidCards:Ldev/oos/nativepanels/FluidCardClip;

.field private groupChild:Ljava/lang/reflect/Method;

.field private groupHidesBackground:Ljava/lang/reflect/Field;

.field private groupSummary:Ljava/lang/reflect/Method;

.field private gutsExposed:Ljava/lang/reflect/Method;

.field private headsUp:Ljava/lang/reflect/Method;

.field private heightProperty:Ljava/lang/Object;

.field private inShelf:Ljava/lang/reflect/Field;

.field private lastCount:I

.field private lastModified:I

.field private lastPaint:Ljava/lang/String;

.field private lastTemplates:I

.field private launchRunning:Ljava/lang/reflect/Method;

.field private lightToken:I

.field private matchedPeak:I

.field private nativeBackgroundExtension:Ljava/lang/reflect/Field;

.field private nativeBlurProxy:Ljava/lang/reflect/Method;

.field private nativeClipBackground:Ljava/lang/reflect/Method;

.field private nativeSetRadius:Ljava/lang/reflect/Method;

.field private nativeSyncClip:Ljava/lang/reflect/Method;

.field private normalToken:I

.field private notificationColorized:Ljava/lang/reflect/Method;

.field private notificationParent:Ljava/lang/reflect/Method;

.field private onKeyguard:Ljava/lang/reflect/Field;

.field private otherStyles:I

.field private outerMargin:I

.field private final overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

.field private final overlayCorners:Ldev/oos/nativepanels/NotificationOverlayCorners;

.field private overlayDefaultDrawable:Ljava/lang/reflect/Method;

.field private final overlayDrawMethods:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation
.end field

.field private overlayDraws:I

.field private overlayFlushes:I

.field private overlayHook:Ljava/lang/String;

.field private paintedRow:Ldev/oos/nativepanels/NotificationCards$Card;

.field private peakSeams:I

.field private privateLayout:Ljava/lang/reflect/Method;

.field private problem:Ljava/lang/String;

.field private ready:Z

.field private removing:Ljava/lang/reflect/Field;

.field private replacedThisPull:I

.field private restrictedRows:I

.field private rowDraws:I

.field private rowExtension:Ljava/lang/reflect/Field;

.field private final rowParents:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/ViewGroup;",
            ">;"
        }
    .end annotation
.end field

.field private rowTranslation:Ljava/lang/reflect/Method;

.field private rowType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private rowViewState:Ljava/lang/reflect/Method;

.field private final rows:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Ldev/oos/nativepanels/NotificationCards$Card;",
            ">;"
        }
    .end annotation
.end field

.field private sbn:Ljava/lang/reflect/Method;

.field private scannedRows:I

.field private final seenSurfaces:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Ldev/oos/nativepanels/NotificationCards$Surface;",
            ">;"
        }
    .end annotation
.end field

.field private shadeRoot:Landroid/view/View;

.field private showingLayout:Ljava/lang/reflect/Method;

.field private showingPublic:Ljava/lang/reflect/Field;

.field private smartReplyId:I

.field private stateHeight:Ljava/lang/reflect/Field;

.field private stateTranslationY:Ljava/lang/reflect/Method;

.field private templateId:I

.field private tintedThisPull:I

.field private topOverlap:Ljava/lang/reflect/Field;

.field private topRadius:Ljava/lang/reflect/Method;

.field private userExpanding:Ljava/lang/reflect/Field;

.field private userLocked:Ljava/lang/reflect/Method;

.field private visiblePeak:I


# direct methods
.method public static synthetic $r8$lambda$7bbLMoWbcPbdtFRR_G-oYIX91Iw(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$DpktLG2R-Je2EYhjOFK5Si9KGiE(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$GeBW7-zBA8qHRMhxCuJtCjZ-kBw(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$hookOverlayDrawable$7(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$Q7xqccC2E8tK77PPQeLzxyVlvWw(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$installNativeClip$9(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$QZYbBptbUezahZnCw4eTWmOB_Oc(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$R-0LQAzUT9s_4JD6Yhz-qh_q-OI(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$installNativeCorners$8(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$_6wotzjVDsR7DuJVHt0gxxK4Xlk(Ldev/oos/nativepanels/NotificationCards;Ldev/oos/nativepanels/PanelRuntime;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCards;->lambda$installOverlayBackgrounds$6(Ldev/oos/nativepanels/PanelRuntime;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$ettsdQhoIP9riAQbKZCd9oSOCNk(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCards;->lambda$installNativeClip$10(Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$gAwTbAix11XVqc8QQO05RGwbJRI(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;)Z
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$install$5(Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method public static synthetic $r8$lambda$qV0pkf324b5W910bKZa_O44iZtU(Ldev/oos/nativepanels/NotificationCards;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetactualHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->actualHeight:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetalignRight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->alignRight:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetanimatingHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->animatingHeight:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetanimatingY(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->animatingY:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetappearing(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->appearing:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetbgHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->bgHeight:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetbgWidth(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->bgWidth:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetbigTextLayout(Ldev/oos/nativepanels/NotificationCards;)I
    .locals 0

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards;->bigTextLayout:I

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetbottomClips(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->bottomClips:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetbottomOverlap(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->bottomOverlap:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetbottomRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->bottomRadius:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetbottomRounded(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->bottomRounded:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetchildrenContainer(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->childrenContainer:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetclipBottom(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->clipBottom:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetclipTop(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->clipTop:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetcolumnId(Ldev/oos/nativepanels/NotificationCards;)I
    .locals 0

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards;->columnId:I

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetcorners(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->corners:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetdrawableAlpha(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->drawableAlpha:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetgroupChild(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->groupChild:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetgroupHidesBackground(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->groupHidesBackground:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetgroupSummary(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->groupSummary:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetgutsExposed(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->gutsExposed:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetheightProperty(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->heightProperty:Ljava/lang/Object;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetinShelf(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->inShelf:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetlaunchRunning(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->launchRunning:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetnativeBackgroundExtension(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->nativeBackgroundExtension:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetnativeBlurProxy(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->nativeBlurProxy:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetnativeClipBackground(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->nativeClipBackground:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetnativeSetRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->nativeSetRadius:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetnativeSyncClip(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->nativeSyncClip:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetouterMargin(Ldev/oos/nativepanels/NotificationCards;)I
    .locals 0

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards;->outerMargin:I

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetoverlayBackgrounds(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayRegistry;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetoverlayCorners(Ldev/oos/nativepanels/NotificationCards;)Ldev/oos/nativepanels/NotificationOverlayCorners;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayCorners:Ldev/oos/nativepanels/NotificationOverlayCorners;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetprivateLayout(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->privateLayout:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetremoving(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->removing:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetrowTranslation(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->rowTranslation:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetrowViewState(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->rowViewState:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetshadeRoot(Ldev/oos/nativepanels/NotificationCards;)Landroid/view/View;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetsmartReplyId(Ldev/oos/nativepanels/NotificationCards;)I
    .locals 0

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards;->smartReplyId:I

    return p0
.end method

.method static bridge synthetic -$$Nest$fgetstateHeight(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->stateHeight:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetstateTranslationY(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->stateTranslationY:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgettopOverlap(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->topOverlap:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgettopRadius(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->topRadius:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetuserExpanding(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Field;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->userExpanding:Ljava/lang/reflect/Field;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fgetuserLocked(Ldev/oos/nativepanels/NotificationCards;)Ljava/lang/reflect/Method;
    .locals 0

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->userLocked:Ljava/lang/reflect/Method;

    return-object p0
.end method

.method static bridge synthetic -$$Nest$fputlastPaint(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    return-void
.end method

.method static bridge synthetic -$$Nest$fputproblem(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    return-void
.end method

.method static bridge synthetic -$$Nest$mcanTintBackground(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;)Z
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->canTintBackground(Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method static bridge synthetic -$$Nest$mrestricted(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;)Z
    .locals 0

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->restricted(Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method constructor <init>()V
    .locals 1

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    new-instance v0, Ldev/oos/nativepanels/FluidCardClip;

    invoke-direct {v0}, Ldev/oos/nativepanels/FluidCardClip;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->fluidCards:Ldev/oos/nativepanels/FluidCardClip;

    .line 41
    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    .line 42
    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowParents:Ljava/util/Set;

    .line 52
    new-instance v0, Ldev/oos/nativepanels/NotificationOverlayRegistry;

    invoke-direct {v0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    .line 53
    new-instance v0, Ldev/oos/nativepanels/NotificationOverlayCorners;

    invoke-direct {v0}, Ldev/oos/nativepanels/NotificationOverlayCorners;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayCorners:Ldev/oos/nativepanels/NotificationOverlayCorners;

    .line 59
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDrawMethods:Ljava/util/Set;

    .line 61
    const-string v0, "not installed"

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayHook:Ljava/lang/String;

    .line 63
    const-string v0, "none"

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    .line 68
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->attached:Ljava/util/Set;

    .line 86
    const-class v0, Ldev/oos/nativepanels/NotificationCards$Surface;

    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->seenSurfaces:Ljava/util/EnumSet;

    .line 93
    const-string v0, ""

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    return-void
.end method

.method private backgroundClipRadius(Landroid/view/View;FZ)F
    .locals 1

    .line 456
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->backgroundClipCard:Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz p0, :cond_1

    .line 457
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    if-ne v0, p1, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    if-eqz p3, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, 0x4

    :goto_0
    aget p0, p0, p1

    return p0

    :cond_1
    return p2
.end method

.method private canTintBackground(Landroid/view/View;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 507
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->safeNativeBackground(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 508
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->groupChild:Ljava/lang/reflect/Method;

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    return v2

    .line 509
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->notificationParent:Ljava/lang/reflect/Method;

    if-nez v0, :cond_2

    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    :goto_0
    if-eqz p1, :cond_3

    .line 510
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->safeNativeBackground(Landroid/view/View;)Z

    move-result p0

    if-eqz p0, :cond_3

    return v2

    :cond_3
    return v1
.end method

.method private cardForBackground(Landroid/view/View;)Ldev/oos/nativepanels/NotificationCards$Card;
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 424
    :cond_0
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz v1, :cond_1

    .line 425
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    if-ne v2, p1, :cond_1

    return-object v1

    .line 426
    :cond_1
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationCards$Card;

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    if-ne v2, p1, :cond_2

    return-object v1

    :cond_3
    return-object v0
.end method

.method private static deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    .locals 1

    .line 461
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isNative(I)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 462
    :cond_0
    :try_start_0
    iget-object p0, p0, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {p0, p1}, Lio/github/libxposed/api/XposedModule;->deoptimize(Ljava/lang/reflect/Executable;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method private discover(Landroid/view/View;)I
    .locals 3

    .line 668
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->fluidCards:Ldev/oos/nativepanels/FluidCardClip;

    invoke-virtual {v0, p1}, Ldev/oos/nativepanels/FluidCardClip;->invalidateIfRow(Landroid/view/View;)V

    .line 669
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 670
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->attached:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v1

    .line 674
    :goto_0
    instance-of v2, p1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_1

    check-cast p1, Landroid/view/ViewGroup;

    .line 675
    :goto_1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_1

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-direct {p0, v2}, Ldev/oos/nativepanels/NotificationCards;->discover(Landroid/view/View;)I

    move-result v2

    add-int/2addr v0, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return v0
.end method

.method private findTemplate(Landroid/view/View;Z)Landroid/view/View;
    .locals 2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 790
    :cond_0
    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCards;->matchesTemplate(Landroid/view/View;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    return-object p1

    .line 792
    :cond_1
    iget v1, p0, Ldev/oos/nativepanels/NotificationCards;->templateId:I

    if-nez v1, :cond_2

    move-object v1, v0

    goto :goto_0

    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_3

    if-eq v1, p1, :cond_3

    .line 793
    invoke-direct {p0, v1, p2}, Ldev/oos/nativepanels/NotificationCards;->matchesTemplate(Landroid/view/View;Z)Z

    move-result p0

    if-eqz p0, :cond_3

    return-object v1

    :cond_3
    return-object v0
.end method

.method private groupAnimationRunning(Landroid/view/View;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 486
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->childrenAnimating:Ljava/lang/reflect/Method;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    return v1

    .line 489
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowExtension:Ljava/lang/reflect/Field;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_0
    if-nez p1, :cond_2

    return v2

    .line 492
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    .line 493
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->extensionAnimationType:Ljava/lang/Class;

    if-eq v3, v0, :cond_3

    .line 494
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->extensionAnimationType:Ljava/lang/Class;

    .line 495
    const-string v3, "isChildrenExpandedAnimating"

    invoke-static {v0, v3}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->extensionChildrenAnimating:Ljava/lang/reflect/Method;

    .line 497
    :cond_3
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->extensionChildrenAnimating:Ljava/lang/reflect/Method;

    if-eqz p0, :cond_4

    new-array v0, v2, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_4

    return v1

    :cond_4
    return v2
.end method

.method private hookOverlayDrawable(Ldev/oos/nativepanels/PanelRuntime;Landroid/graphics/drawable/Drawable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 309
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Class;

    const/4 v1, 0x0

    const-class v2, Landroid/graphics/Canvas;

    aput-object v2, v0, v1

    const-string v1, "draw"

    invoke-static {p2, v1, v0}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p2

    .line 310
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDrawMethods:Ljava/util/Set;

    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 311
    :cond_0
    iget-object v0, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v0, p2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "native-panels:notification-overlay-draw:"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 312
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda10;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda10;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 326
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDrawMethods:Ljava/util/Set;

    invoke-interface {p0, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 327
    invoke-static {p1, p2}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    return-void
.end method

.method private id(Landroid/content/res/Resources;Ljava/lang/String;)I
    .locals 1

    .line 573
    const-string p0, "id"

    const-string v0, "android"

    invoke-virtual {p1, p2, p0, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method private installNativeClip(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 13

    .line 379
    :try_start_0
    const-string v0, "com.android.systemui.statusbar.notification.row.ExpandableOutlineView"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 380
    const-string v1, "getRoundedRectPath"

    const/4 v2, 0x7

    new-array v2, v2, [Ljava/lang/Class;

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x1

    aput-object v3, v2, v5

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v6, 0x2

    aput-object v3, v2, v6

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v7, 0x3

    aput-object v3, v2, v7

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v8, 0x4

    aput-object v3, v2, v8

    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v9, 0x5

    aput-object v3, v2, v9

    const-class v3, Landroid/graphics/Path;

    const/4 v10, 0x6

    aput-object v3, v2, v10

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 382
    iget-object v2, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    const-string v3, "native-panels:notification-background-clip"

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    sget-object v3, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 383
    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    new-instance v3, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda11;

    invoke-direct {v3, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda11;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 392
    const-string v2, "com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl"

    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 393
    const-string v3, "getNotiBgView"

    new-array v11, v4, [Ljava/lang/Class;

    invoke-static {v2, v3, v11}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 394
    const-string v11, "syncClipCanvasToBgView"

    new-array v10, v10, [Ljava/lang/Class;

    sget-object v12, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v12, v10, v4

    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v12, v10, v5

    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v12, v10, v6

    sget-object v6, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v6, v10, v7

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v10, v8

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v10, v9

    invoke-static {v2, v11, v10}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 396
    iget-object v6, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v6, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    const-string v7, "native-panels:notification-background-clip-sync"

    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    sget-object v7, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 397
    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v6

    new-instance v7, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda12;

    invoke-direct {v7, p0, v3}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda12;-><init>(Ldev/oos/nativepanels/NotificationCards;Ljava/lang/reflect/Method;)V

    invoke-interface {v6, v7}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 414
    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->nativeSyncClip:Ljava/lang/reflect/Method;

    .line 415
    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->nativeClipBackground:Ljava/lang/reflect/Method;

    .line 416
    invoke-static {p1, v1}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    .line 417
    invoke-static {p1, v2}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    .line 418
    const-string p0, "getClipPath"

    new-array v1, v5, [Ljava/lang/Class;

    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v2, v1, v4

    invoke-static {v0, p0, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    invoke-static {p1, p0}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method private installNativeCorners(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldev/oos/nativepanels/PanelRuntime;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 332
    :try_start_0
    const-string v0, "setRadius"

    const/4 v1, 0x3

    new-array v1, v1, [Ljava/lang/Class;

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/4 v4, 0x1

    aput-object v2, v1, v4

    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v4, 0x2

    aput-object v2, v1, v4

    invoke-static {p2, v0, v1}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 333
    iget-object v1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    const-string v2, "native-panels:notification-corners"

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 334
    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v1

    new-instance v2, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda1;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda1;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-interface {v1, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 360
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->nativeSetRadius:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 362
    :try_start_1
    const-string v1, "mExt"

    invoke-static {p2, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/NotificationCards;->nativeBackgroundExtension:Ljava/lang/reflect/Field;

    .line 363
    const-string p2, "com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp"

    invoke-virtual {p1, p2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p2

    const-string v1, "getViewBlurProxy"

    new-array v2, v3, [Ljava/lang/Class;

    invoke-static {p2, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p2

    iput-object p2, p0, Ldev/oos/nativepanels/NotificationCards;->nativeBlurProxy:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 366
    :catch_0
    :try_start_2
    invoke-static {p1, v0}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    .line 369
    :try_start_3
    const-string p0, "com.android.systemui.statusbar.notification.row.ActivatableNotificationView"

    invoke-virtual {p1, p0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string p2, "applyRoundnessAndInvalidate"

    new-array v0, v3, [Ljava/lang/Class;

    invoke-static {p0, p2, v0}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    invoke-static {p1, p0}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_0

    :catch_1
    const/4 p1, 0x0

    .line 373
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->nativeSetRadius:Ljava/lang/reflect/Method;

    :catch_2
    :goto_0
    return-void
.end method

.method private installOverlayBackgrounds(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 9

    .line 246
    :try_start_0
    const-string v0, "com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 247
    const-string v1, "flushBackground"

    const/4 v2, 0x3

    new-array v2, v2, [Ljava/lang/Class;

    const-class v3, Landroid/view/View;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const/4 v5, 0x1

    aput-object v3, v2, v5

    const-class v3, Ljava/lang/String;

    const/4 v6, 0x2

    aput-object v3, v2, v6

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_2

    .line 249
    :try_start_1
    const-string v2, "com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable"

    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v3, "getDefaultDrawable"

    new-array v6, v4, [Ljava/lang/Class;

    invoke-static {v2, v3, v6}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDefaultDrawable:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 252
    :catch_0
    :try_start_2
    iget-object v2, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v1}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    const-string v3, "native-panels:notification-overlay-bind"

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    sget-object v3, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 253
    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v2

    new-instance v3, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda2;

    invoke-direct {v3, p0, p1}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda2;-><init>(Ldev/oos/nativepanels/NotificationCards;Ldev/oos/nativepanels/PanelRuntime;)V

    invoke-interface {v2, v3}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 289
    invoke-static {p1, v1}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V

    .line 292
    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v1

    array-length v2, v1

    move v3, v4

    :goto_0
    if-ge v3, v2, :cond_2

    aget-object v6, v1, v3

    .line 293
    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v7

    .line 294
    const-string v8, "onUiModeChanged"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_0

    const-string v8, "getOverlayBlurDrawable"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_0

    const-string v8, "updateOverlayClipping"

    .line 295
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    :cond_0
    invoke-static {p1, v6}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 298
    :cond_2
    :try_start_3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "$createOverlayContainer$2$1"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 299
    const-string v1, "onViewAttachedToWindow"

    new-array v2, v5, [Ljava/lang/Class;

    const-class v3, Landroid/view/View;

    aput-object v3, v2, v4

    invoke-static {v0, v1, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-static {p1, v0}, Ldev/oos/nativepanels/NotificationCards;->deoptimizeOverlayMethod(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/reflect/Method;)V
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1

    .line 301
    :catch_1
    :try_start_4
    const-string p1, "ready"

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->overlayHook:Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_1

    :catch_2
    move-exception p1

    .line 304
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "unavailable: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->overlayHook:Ljava/lang/String;

    :goto_1
    return-void
.end method

.method private installStackMotion(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 8

    const/4 v0, 0x0

    .line 432
    :try_start_0
    const-string v1, "com.android.systemui.statusbar.notification.stack.ViewState"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 433
    const-string v2, "com.android.systemui.statusbar.notification.PhysicsProperty"

    invoke-virtual {p1, v2}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 434
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v4, "getViewState"

    const/4 v5, 0x0

    new-array v6, v5, [Ljava/lang/Class;

    invoke-virtual {v3, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->rowViewState:Ljava/lang/reflect/Method;

    .line 435
    const-string v3, "getYTranslation"

    new-array v4, v5, [Ljava/lang/Class;

    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->stateTranslationY:Ljava/lang/reflect/Method;

    .line 436
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->rowViewState:Ljava/lang/reflect/Method;

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "height"

    invoke-static {v3, v4}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->stateHeight:Ljava/lang/reflect/Field;

    .line 437
    const-string v3, "isAnimatingY"

    const/4 v4, 0x1

    new-array v6, v4, [Ljava/lang/Class;

    const-class v7, Landroid/view/View;

    aput-object v7, v6, v5

    invoke-virtual {v1, v3, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->animatingY:Ljava/lang/reflect/Method;

    .line 438
    const-string v3, "isAnimating"

    const/4 v6, 0x2

    new-array v6, v6, [Ljava/lang/Class;

    const-class v7, Landroid/view/View;

    aput-object v7, v6, v5

    aput-object v2, v6, v4

    invoke-virtual {v1, v3, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->animatingHeight:Ljava/lang/reflect/Method;

    .line 439
    const-string v1, "com.android.systemui.statusbar.notification.row.ExpandableView"

    invoke-virtual {p1, v1}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    const-string v1, "HEIGHT_PROPERTY"

    invoke-static {p1, v1}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->heightProperty:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 442
    :catch_0
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->animatingHeight:Ljava/lang/reflect/Method;

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->animatingY:Ljava/lang/reflect/Method;

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->stateTranslationY:Ljava/lang/reflect/Method;

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowViewState:Ljava/lang/reflect/Method;

    .line 443
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->stateHeight:Ljava/lang/reflect/Field;

    .line 444
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->heightProperty:Ljava/lang/Object;

    return-void
.end method

.method private joinGroupCorners(Landroid/view/ViewGroup;)I
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    move v3, v2

    .line 724
    :goto_0
    :try_start_0
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    const/4 v5, 0x0

    if-ge v3, v4, :cond_2

    .line 725
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    .line 726
    iget-object v6, v0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    invoke-virtual {v6, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    iget-object v6, v0, Ldev/oos/nativepanels/NotificationCards;->groupChild:Ljava/lang/reflect/Method;

    new-array v7, v2, [Ljava/lang/Object;

    invoke-virtual {v6, v4, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_1

    .line 727
    iget-object v3, v0, Ldev/oos/nativepanels/NotificationCards;->notificationParent:Ljava/lang/reflect/Method;

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    goto :goto_2

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    move-object v3, v5

    :goto_2
    if-eqz v3, :cond_10

    .line 731
    iget-object v4, v0, Ldev/oos/nativepanels/NotificationCards;->childrenContainer:Ljava/lang/reflect/Method;

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v1, :cond_3

    goto/16 :goto_7

    .line 734
    :cond_3
    iget-object v4, v0, Ldev/oos/nativepanels/NotificationCards;->childrenExpanded:Ljava/lang/reflect/Method;

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_5

    iget-object v4, v0, Ldev/oos/nativepanels/NotificationCards;->expansionChanging:Ljava/lang/reflect/Method;

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_5

    .line 735
    invoke-direct {v0, v3}, Ldev/oos/nativepanels/NotificationCards;->groupAnimationRunning(Landroid/view/View;)Z

    move-result v4

    if-nez v4, :cond_5

    iget-object v4, v0, Ldev/oos/nativepanels/NotificationCards;->userExpanding:Ljava/lang/reflect/Field;

    invoke-virtual {v4, v3}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    iget-object v4, v0, Ldev/oos/nativepanels/NotificationCards;->userLocked:Ljava/lang/reflect/Method;

    if-eqz v4, :cond_4

    new-array v6, v2, [Ljava/lang/Object;

    .line 736
    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_5

    :cond_4
    return v2

    .line 738
    :cond_5
    iget-object v4, v0, Ldev/oos/nativepanels/NotificationCards;->attachedGroupChildren:Ljava/lang/reflect/Method;

    if-eqz v4, :cond_6

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v1, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    goto :goto_4

    .line 742
    :cond_6
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    move v6, v2

    .line 743
    :goto_3
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v7

    if-ge v6, v7, :cond_8

    .line 744
    iget-object v7, v0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    invoke-virtual {v1, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-virtual {v1, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    .line 745
    :cond_8
    new-instance v6, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda3;

    invoke-direct {v6}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda3;-><init>()V

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->sort(Ljava/util/Comparator;)V

    .line 750
    :goto_4
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move v6, v2

    :cond_9
    :goto_5
    move-object v7, v5

    :cond_a
    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 751
    instance-of v9, v8, Landroid/view/View;

    if-eqz v9, :cond_9

    check-cast v8, Landroid/view/View;

    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v9

    if-ne v9, v1, :cond_9

    iget-object v9, v0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    .line 752
    invoke-virtual {v9, v8}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_9

    iget-object v9, v0, Ldev/oos/nativepanels/NotificationCards;->groupChild:Ljava/lang/reflect/Method;

    new-array v10, v2, [Ljava/lang/Object;

    invoke-virtual {v9, v8, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-eqz v9, :cond_9

    iget-object v9, v0, Ldev/oos/nativepanels/NotificationCards;->notificationParent:Ljava/lang/reflect/Method;

    new-array v10, v2, [Ljava/lang/Object;

    .line 753
    invoke-virtual {v9, v8, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-eq v9, v3, :cond_b

    goto :goto_5

    .line 754
    :cond_b
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    move-result v9

    if-nez v9, :cond_a

    invoke-virtual {v8}, Landroid/view/View;->getAlpha()F

    move-result v9

    const/4 v10, 0x0

    cmpg-float v9, v9, v10

    if-lez v9, :cond_a

    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    move-result v9

    if-nez v9, :cond_c

    goto :goto_6

    .line 755
    :cond_c
    iget-object v9, v0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz v9, :cond_9

    .line 756
    invoke-virtual {v9}, Ldev/oos/nativepanels/NotificationCards$Card;->hasVisibleGroupBackground()Z

    move-result v10

    if-eqz v10, :cond_9

    const/4 v10, 0x1

    .line 757
    invoke-virtual {v9, v10}, Ldev/oos/nativepanels/NotificationCards$Card;->measureStackPosition(Z)Z

    move-result v11

    if-nez v11, :cond_d

    goto :goto_5

    :cond_d
    if-eqz v7, :cond_e

    .line 758
    iget v12, v7, Ldev/oos/nativepanels/NotificationCards$Card;->stackBottom:F

    iget v13, v9, Ldev/oos/nativepanels/NotificationCards$Card;->stackTop:F

    iget v14, v7, Ldev/oos/nativepanels/NotificationCards$Card;->stackX:F

    iget v15, v9, Ldev/oos/nativepanels/NotificationCards$Card;->stackX:F

    iget-object v11, v7, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    .line 759
    invoke-virtual {v11}, Landroid/view/View;->getWidth()I

    move-result v16

    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    move-result v17

    iget v8, v9, Ldev/oos/nativepanels/NotificationCards$Card;->joinGap:I

    iget v11, v9, Ldev/oos/nativepanels/NotificationCards$Card;->alignmentTolerance:I

    move/from16 v18, v8

    move/from16 v19, v11

    .line 758
    invoke-static/range {v12 .. v19}, Ldev/oos/nativepanels/NotificationCards;->sameSeam(FFFFIIII)Z

    move-result v8

    if-eqz v8, :cond_e

    iget v8, v7, Ldev/oos/nativepanels/NotificationCards$Card;->bottomClip:I

    if-gtz v8, :cond_e

    iget v8, v9, Ldev/oos/nativepanels/NotificationCards$Card;->topClip:I

    if-gtz v8, :cond_e

    .line 762
    iget v8, v7, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    or-int/lit8 v8, v8, 0x2

    iput v8, v7, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    .line 763
    iget v7, v9, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    or-int/2addr v7, v10

    iput v7, v9, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v6, v6, 0x1

    :cond_e
    move-object v7, v9

    goto/16 :goto_6

    :cond_f
    return v6

    :cond_10
    :goto_7
    const/4 v0, -0x1

    return v0

    :catch_0
    return v2
.end method

.method private synthetic lambda$hookOverlayDrawable$7(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 313
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 314
    iget-boolean v1, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-eqz v1, :cond_0

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    invoke-virtual {v3, v0, v1}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->ownerOf(Landroid/graphics/drawable/Drawable;Landroid/view/View;)Landroid/view/View;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    if-nez v1, :cond_1

    goto :goto_1

    .line 315
    :cond_1
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/NotificationCards$Card;

    :goto_1
    const/4 v3, 0x0

    if-eqz v2, :cond_2

    .line 317
    iget-boolean v4, v2, Ldev/oos/nativepanels/NotificationCards$Card;->keepNativeFill:Z

    if-nez v4, :cond_2

    .line 318
    :try_start_0
    invoke-direct {p0, v1}, Ldev/oos/nativepanels/NotificationCards;->canTintBackground(Landroid/view/View;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    :cond_2
    move v1, v3

    :goto_2
    if-nez v1, :cond_3

    .line 321
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 322
    :cond_3
    iget v1, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDraws:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDraws:I

    .line 323
    const-string v1, "native group overlay tinted"

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    .line 324
    iget-object p0, v2, Ldev/oos/nativepanels/NotificationCards$Card;->nativeTint:Ldev/oos/nativepanels/NotificationBackgroundTint;

    invoke-interface {p1, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Canvas;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda0;

    invoke-direct {v2, p1}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda0;-><init>(Lio/github/libxposed/api/XposedInterface$Chain;)V

    invoke-virtual {p0, v1, v0, v2}, Ldev/oos/nativepanels/NotificationBackgroundTint;->draw(Landroid/graphics/Canvas;Landroid/graphics/Rect;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$install$0(Ldev/oos/nativepanels/NotificationCards$Card;Lio/github/libxposed/api/XposedInterface$Chain;II)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 182
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeTint:Ldev/oos/nativepanels/NotificationBackgroundTint;

    const/4 v1, 0x0

    .line 183
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Canvas;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v5, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda0;

    invoke-direct {v5, p1}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda0;-><init>(Lio/github/libxposed/api/XposedInterface$Chain;)V

    move v3, p2

    move v4, p3

    .line 182
    invoke-virtual/range {v0 .. v5}, Ldev/oos/nativepanels/NotificationBackgroundTint;->draw(Landroid/graphics/Canvas;Landroid/view/View;IILdev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$1(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 158
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->paintedRow:Ldev/oos/nativepanels/NotificationCards$Card;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    .line 159
    iget-object v3, v0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v4

    if-ne v3, v4, :cond_0

    iget-object v0, v0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    if-ne v0, v3, :cond_0

    .line 160
    iget p1, p0, Ldev/oos/nativepanels/NotificationCards;->replacedThisPull:I

    add-int/2addr p1, v1

    iput p1, p0, Ldev/oos/nativepanels/NotificationCards;->replacedThisPull:I

    .line 161
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    .line 163
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/NotificationCards$Card;

    .line 164
    iget-boolean v3, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    if-eqz v3, :cond_3

    if-eqz v0, :cond_3

    iget-object v3, v0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v4

    if-ne v3, v4, :cond_3

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-eqz v3, :cond_3

    iget-object v3, v0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    .line 165
    invoke-virtual {v3}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-ne v3, v4, :cond_3

    .line 169
    :try_start_0
    iget-object v3, v0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-direct {p0, v3}, Ldev/oos/nativepanels/NotificationCards;->canTintBackground(Landroid/view/View;)Z

    move-result v3
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_2

    if-eqz v3, :cond_1

    .line 170
    :try_start_1
    iget-boolean v4, v0, Ldev/oos/nativepanels/NotificationCards$Card;->keepNativeFill:Z

    if-nez v4, :cond_1

    .line 171
    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->bgWidth:Ljava/lang/reflect/Method;

    iget-object v5, v0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 172
    :try_start_2
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards;->bgHeight:Ljava/lang/reflect/Method;

    iget-object v6, v0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    new-array v7, v2, [Ljava/lang/Object;

    invoke-virtual {v5, v6, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v2
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :catch_0
    move-exception v5

    goto :goto_0

    :catch_1
    move-exception v5

    move v4, v2

    goto :goto_0

    :cond_1
    move v4, v2

    goto :goto_2

    :catch_2
    move-exception v5

    move v3, v2

    move v4, v3

    .line 175
    :goto_0
    invoke-virtual {v5}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    :goto_1
    move v8, v4

    move v4, v2

    move v2, v8

    :goto_2
    if-eqz v3, :cond_3

    .line 178
    iget-boolean v3, v0, Ldev/oos/nativepanels/NotificationCards$Card;->keepNativeFill:Z

    if-eqz v3, :cond_2

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda0;

    invoke-direct {v1, p1}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda0;-><init>(Lio/github/libxposed/api/XposedInterface$Chain;)V

    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/NotificationCards;->withBackgroundClip(Ldev/oos/nativepanels/NotificationCards$Card;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 179
    :cond_2
    iget v3, p0, Ldev/oos/nativepanels/NotificationCards;->tintedThisPull:I

    add-int/2addr v3, v1

    iput v3, p0, Ldev/oos/nativepanels/NotificationCards;->tintedThisPull:I

    .line 180
    const-string v1, "native background tinted"

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    .line 182
    new-instance v1, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;

    invoke-direct {v1, v0, p1, v2, v4}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda4;-><init>(Ldev/oos/nativepanels/NotificationCards$Card;Lio/github/libxposed/api/XposedInterface$Chain;II)V

    invoke-direct {p0, v0, v1}, Ldev/oos/nativepanels/NotificationCards;->withBackgroundClip(Ldev/oos/nativepanels/NotificationCards$Card;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 186
    :cond_3
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$2(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 191
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v0

    .line 192
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 193
    iget v1, p0, Ldev/oos/nativepanels/NotificationCards;->attachEvents:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Ldev/oos/nativepanels/NotificationCards;->attachEvents:I

    .line 194
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->attached:Ljava/util/Set;

    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method private synthetic lambda$install$3(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 200
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 201
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 202
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->attached:Ljava/util/Set;

    invoke-interface {v1, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 203
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz v0, :cond_0

    .line 204
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/NotificationCards;->remove(Ldev/oos/nativepanels/NotificationCards$Card;)V

    .line 206
    :cond_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$install$4(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 212
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 213
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->paintedRow:Ldev/oos/nativepanels/NotificationCards$Card;

    const/4 v2, 0x0

    .line 214
    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->paintedRow:Ldev/oos/nativepanels/NotificationCards$Card;

    .line 216
    :try_start_0
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-ne v2, v3, :cond_3

    .line 217
    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowDraws:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowDraws:I

    .line 218
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->attached:Ljava/util/Set;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 219
    :cond_0
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz v2, :cond_3

    .line 221
    iget v3, p0, Ldev/oos/nativepanels/NotificationCards;->boundPasses:I

    add-int/lit8 v3, v3, 0x1

    iput v3, p0, Ldev/oos/nativepanels/NotificationCards;->boundPasses:I

    .line 222
    const-string v3, "transition or restricted"

    iput-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 224
    :try_start_1
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/NotificationCards;->restricted(Landroid/view/View;)Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->gutsExposed:Ljava/lang/reflect/Method;

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->launchRunning:Ljava/lang/reflect/Method;

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->userExpanding:Ljava/lang/reflect/Field;

    .line 225
    invoke-virtual {v3, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->userLocked:Ljava/lang/reflect/Method;

    if-eqz v3, :cond_1

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_3

    :cond_1
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->appearing:Ljava/lang/reflect/Field;

    if-eqz v3, :cond_2

    .line 226
    invoke-virtual {v3, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    invoke-interface {p1, v4}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Canvas;

    invoke-virtual {v2, v0}, Ldev/oos/nativepanels/NotificationCards$Card;->drawInRow(Landroid/graphics/Canvas;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 227
    const-string v0, "painted"

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    .line 228
    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->paintedRow:Ldev/oos/nativepanels/NotificationCards$Card;

    .line 229
    iget v0, p0, Ldev/oos/nativepanels/NotificationCards;->drawCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->drawCount:I

    .line 230
    iget v0, p0, Ldev/oos/nativepanels/NotificationCards;->drawsThisPull:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->drawsThisPull:I
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 232
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    .line 235
    :cond_3
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 236
    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->paintedRow:Ldev/oos/nativepanels/NotificationCards$Card;

    return-object p1

    :catchall_0
    move-exception p1

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->paintedRow:Ldev/oos/nativepanels/NotificationCards$Card;

    throw p1
.end method

.method private synthetic lambda$install$5(Landroid/view/View;)Z
    .locals 1

    .line 240
    iget-boolean v0, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-ne p1, p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private synthetic lambda$installNativeClip$10(Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 398
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->cardForBackground(Landroid/view/View;)Ldev/oos/nativepanels/NotificationCards$Card;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 399
    iget-boolean p1, v2, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    if-nez p1, :cond_3

    iget-boolean p1, v2, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    if-eqz p1, :cond_3

    iget-boolean p1, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-eqz p1, :cond_3

    iget-object p1, v2, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    .line 400
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-ne p1, v0, :cond_3

    iget-object p1, v2, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->canTintBackground(Landroid/view/View;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 406
    :cond_0
    invoke-virtual {v2}, Ldev/oos/nativepanels/NotificationCards$Card;->prepareNativeBlur()V

    .line 407
    iget-object p0, v2, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    const/4 p1, 0x3

    if-eqz p0, :cond_1

    iget-object p0, v2, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    invoke-interface {p2, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    invoke-interface {p2, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    invoke-virtual {p0, v0, v3}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->nativeRadius(FF)V

    .line 408
    :cond_1
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {p2, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result v4

    const/4 p0, 0x1

    .line 409
    invoke-interface {p2, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const/4 p0, 0x2

    invoke-interface {p2, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-interface {p2, p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result v7

    const/4 p0, 0x4

    .line 410
    invoke-interface {p2, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v8

    const/4 p0, 0x5

    invoke-interface {p2, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    .line 408
    invoke-virtual/range {v2 .. v9}, Ldev/oos/nativepanels/NotificationCards$Card;->nativeClipArguments(Ljava/lang/Object;FIIFII)[Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p2, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 411
    iget-object p1, v2, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz p1, :cond_2

    iget-object p1, v2, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    invoke-virtual {p1}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->written()Z

    :cond_2
    return-object p0

    :cond_3
    :goto_0
    if-eqz v2, :cond_4

    .line 403
    iget-boolean p0, v2, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    if-nez p0, :cond_4

    invoke-virtual {v2}, Ldev/oos/nativepanels/NotificationCards$Card;->clearNativeClipOwnership()V

    .line 404
    :cond_4
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installNativeClip$9(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 384
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 385
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->backgroundClipCard:Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz v1, :cond_1

    iget-object v1, v1, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    if-eq v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 388
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x1

    move v4, v3

    invoke-interface {p1, v4}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v3

    const/4 v5, 0x2

    invoke-interface {p1, v5}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v5

    const/4 v6, 0x3

    invoke-interface {p1, v6}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v6

    const/4 v7, 0x4

    .line 389
    invoke-interface {p1, v7}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Float;

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    invoke-direct {p0, v0, v7, v4}, Ldev/oos/nativepanels/NotificationCards;->backgroundClipRadius(Landroid/view/View;FZ)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    const/4 v7, 0x5

    .line 390
    invoke-interface {p1, v7}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Float;

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    invoke-direct {p0, v0, v7, v1}, Ldev/oos/nativepanels/NotificationCards;->backgroundClipRadius(Landroid/view/View;FZ)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    const/4 p0, 0x6

    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v6

    move-object v6, v4

    move-object v4, v5

    move-object v5, v9

    filled-new-array/range {v2 .. v8}, [Ljava/lang/Object;

    move-result-object p0

    .line 388
    invoke-interface {p1, p0}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 385
    :cond_1
    :goto_0
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installNativeCorners$8(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 335
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->getThisObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 336
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/NotificationCards;->cardForBackground(Landroid/view/View;)Ldev/oos/nativepanels/NotificationCards$Card;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 337
    iget-boolean v1, v0, Ldev/oos/nativepanels/NotificationCards$Card;->applyingNativeCorners:Z

    if-eqz v1, :cond_0

    goto/16 :goto_2

    .line 338
    :cond_0
    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards$Card;->prepareNativeBlur()V

    const/4 v1, 0x0

    .line 339
    invoke-interface {p1, v1}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    const/4 v3, 0x1

    invoke-interface {p1, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Float;

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    invoke-virtual {v0, v2, v4}, Ldev/oos/nativepanels/NotificationCards$Card;->captureNativeCorners(FF)V

    .line 340
    iget-boolean v2, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    if-eqz v2, :cond_1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-eqz v2, :cond_1

    iget-object v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-ne v2, v4, :cond_1

    move v2, v3

    goto :goto_0

    :cond_1
    move v2, v1

    .line 342
    :goto_0
    :try_start_0
    iget-object v4, v0, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-direct {p0, v4}, Ldev/oos/nativepanels/NotificationCards;->canTintBackground(Landroid/view/View;)Z

    move-result v4

    and-int/2addr v2, v4

    if-eqz v2, :cond_2

    .line 343
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Ldev/oos/nativepanels/NotificationCards$Card;->resolveCorners(J)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move v2, v1

    :cond_2
    :goto_1
    if-nez v2, :cond_3

    .line 346
    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards$Card;->releaseCorners()V

    .line 347
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 349
    :cond_3
    iput-boolean v3, v0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    .line 350
    iget-object v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    aget v2, v2, v1

    iput v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    .line 351
    iget-object v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->radii:[F

    const/4 v4, 0x4

    aget v2, v2, v4

    iput v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    .line 352
    iget v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iget v4, v0, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    const/4 v5, 0x2

    invoke-interface {p1, v5}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v5

    filled-new-array {v2, v4, v5}, [Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p1, v2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 353
    iget-object v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    if-eqz v2, :cond_4

    iget-object v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->nativeBlur:Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;

    invoke-virtual {v2}, Ldev/oos/nativepanels/NotificationNativeBlurSnapshot;->written()Z

    .line 356
    :cond_4
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->bottomRounded:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_6

    iget-object v2, v0, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    iget v4, v0, Ldev/oos/nativepanels/NotificationCards$Card;->originalBottom:F

    const/4 v5, 0x0

    cmpl-float v4, v4, v5

    if-eqz v4, :cond_5

    move v1, v3

    :cond_5
    invoke-virtual {p0, v2, v1}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V

    .line 357
    :cond_6
    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards$Card;->applyOverlayCorners()V

    return-object p1

    .line 337
    :cond_7
    :goto_2
    invoke-interface {p1}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$installOverlayBackgrounds$6(Ldev/oos/nativepanels/PanelRuntime;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 254
    invoke-interface {p2}, Lio/github/libxposed/api/XposedInterface$Chain;->proceed()Ljava/lang/Object;

    move-result-object v1

    const/4 v0, 0x0

    .line 256
    :try_start_0
    invoke-interface {p2, v0}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x1

    invoke-interface {p2, v3}, Lio/github/libxposed/api/XposedInterface$Chain;->getArg(I)Ljava/lang/Object;

    move-result-object p2

    .line 257
    instance-of v4, v2, Landroid/view/View;

    if-eqz v4, :cond_2

    move-object v6, v2

    check-cast v6, Landroid/view/View;

    instance-of v2, p2, Landroid/view/View;

    if-eqz v2, :cond_2

    move-object v9, p2

    check-cast v9, Landroid/view/View;

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    invoke-virtual {p2, v9}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 258
    invoke-virtual {v6}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v7

    if-eqz v7, :cond_2

    .line 260
    invoke-direct {p0, p1, v7}, Ldev/oos/nativepanels/NotificationCards;->hookOverlayDrawable(Ldev/oos/nativepanels/PanelRuntime;Landroid/graphics/drawable/Drawable;)V

    .line 261
    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    invoke-virtual {p2, v7, v6, v9}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->register(Landroid/graphics/drawable/Drawable;Landroid/view/View;Landroid/view/View;)V

    .line 262
    iget p2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayFlushes:I

    add-int/2addr p2, v3

    iput p2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayFlushes:I

    .line 266
    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDefaultDrawable:Ljava/lang/reflect/Method;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2, v7}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 267
    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDefaultDrawable:Ljava/lang/reflect/Method;

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p2, v7, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 268
    instance-of v0, p2, Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    check-cast p2, Landroid/graphics/drawable/Drawable;

    if-eq p2, v7, :cond_0

    .line 269
    invoke-direct {p0, p1, p2}, Ldev/oos/nativepanels/NotificationCards;->hookOverlayDrawable(Ldev/oos/nativepanels/PanelRuntime;Landroid/graphics/drawable/Drawable;)V

    .line 270
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    iget-object v10, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDefaultDrawable:Ljava/lang/reflect/Method;

    move-object v8, v6

    move-object v6, p2

    invoke-virtual/range {v5 .. v10}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->registerDefault(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/view/View;Landroid/view/View;Ljava/lang/reflect/Method;)V

    move-object v6, v8

    .line 273
    :cond_0
    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {p1, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ldev/oos/nativepanels/NotificationCards$Card;

    .line 274
    iget-boolean p2, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    if-eqz p2, :cond_2

    if-eqz p1, :cond_2

    iget-boolean p2, p1, Ldev/oos/nativepanels/NotificationCards$Card;->shapePrepared:Z

    if-eqz p2, :cond_2

    invoke-direct {p0, v9}, Ldev/oos/nativepanels/NotificationCards;->canTintBackground(Landroid/view/View;)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 277
    iget-boolean p2, p1, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    if-eqz p2, :cond_1

    iget-object p2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    invoke-virtual {p2, v7, v0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->ownerOf(Landroid/graphics/drawable/Drawable;Landroid/view/View;)Landroid/view/View;

    move-result-object p2

    if-ne p2, v9, :cond_1

    .line 278
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards;->overlayCorners:Ldev/oos/nativepanels/NotificationOverlayCorners;

    iget v7, p1, Ldev/oos/nativepanels/NotificationCards$Card;->appliedTop:F

    iget v8, p1, Ldev/oos/nativepanels/NotificationCards$Card;->appliedBottom:F

    iget v9, p1, Ldev/oos/nativepanels/NotificationCards$Card;->originalTop:F

    iget v10, p1, Ldev/oos/nativepanels/NotificationCards$Card;->originalBottom:F

    invoke-virtual/range {v5 .. v10}, Ldev/oos/nativepanels/NotificationOverlayCorners;->nativeFallbackSource(Landroid/view/View;FFFF)V

    .line 280
    :cond_1
    invoke-virtual {p1}, Ldev/oos/nativepanels/NotificationCards$Card;->applyOverlayCorners()V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception v0

    move-object p1, v0

    .line 285
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "background unavailable: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->overlayHook:Ljava/lang/String;

    :cond_2
    return-object v1
.end method

.method static synthetic lambda$joinGroupCorners$11(Landroid/view/View;Landroid/view/View;)I
    .locals 0

    .line 745
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    move-result p0

    invoke-virtual {p1}, Landroid/view/View;->getY()F

    move-result p1

    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    move-result p0

    return p0
.end method

.method static matchesLayoutId(ZIIII)Z
    .locals 0

    if-eqz p1, :cond_2

    if-eqz p0, :cond_0

    if-ne p1, p2, :cond_2

    goto :goto_0

    :cond_0
    if-eq p1, p3, :cond_1

    if-ne p1, p4, :cond_2

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method private matchesTemplate(Landroid/view/View;Z)Z
    .locals 2

    const v0, 0x1020018

    .line 797
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    .line 798
    instance-of v1, v0, Ljava/lang/Integer;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eqz v1, :cond_0

    .line 799
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget v0, p0, Ldev/oos/nativepanels/NotificationCards;->collapsedLayout:I

    iget v1, p0, Ldev/oos/nativepanels/NotificationCards;->expandedLayout:I

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards;->bigTextLayout:I

    invoke-static {p2, p1, v0, v1, p0}, Ldev/oos/nativepanels/NotificationCards;->matchesLayoutId(ZIIII)Z

    move-result p0

    return p0

    .line 800
    :cond_0
    iget v0, p0, Ldev/oos/nativepanels/NotificationCards;->templateId:I

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    iget p0, p0, Ldev/oos/nativepanels/NotificationCards;->templateId:I

    if-eq v0, p0, :cond_1

    goto :goto_1

    .line 801
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p0

    if-eqz p2, :cond_2

    .line 802
    const-string p1, "base"

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0

    :cond_2
    const-string p1, "big"

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    const-string p1, "bigText"

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    goto :goto_0

    :cond_3
    return v1

    :cond_4
    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_5
    :goto_1
    return v1
.end method

.method private static optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 535
    :try_start_0
    new-array v0, v0, [Ljava/lang/Class;

    invoke-virtual {p0, p1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method static ownsCollapsedGroup(ZZZZ)Z
    .locals 0

    if-nez p0, :cond_0

    if-nez p1, :cond_0

    if-nez p2, :cond_0

    if-nez p3, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private remove(Ldev/oos/nativepanels/NotificationCards$Card;)V
    .locals 2

    .line 810
    invoke-virtual {p1}, Ldev/oos/nativepanels/NotificationCards$Card;->releaseCorners()V

    .line 811
    invoke-virtual {p1}, Ldev/oos/nativepanels/NotificationCards$Card;->restore()V

    iget-object v0, p1, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/RippleDrawable;->jumpToCurrentState()V

    iget-object v0, p1, Ldev/oos/nativepanels/NotificationCards$Card;->ripple:Landroid/graphics/drawable/RippleDrawable;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/RippleDrawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    iget-object v0, p1, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    iget-object v0, p1, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 812
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    iget-object p1, p1, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {p0, p1}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->invalidateOwner(Landroid/view/View;)V

    return-void
.end method

.method private restricted(Landroid/view/View;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 467
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->restrictedSurface(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    .line 468
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->groupChild:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 469
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->notificationParent:Ljava/lang/reflect/Method;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    :goto_0
    if-eqz v0, :cond_3

    .line 472
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/NotificationCards;->restrictedSurface(Landroid/view/View;)Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->groupHidesBackground:Ljava/lang/reflect/Field;

    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->childrenExpanded:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    .line 473
    invoke-virtual {p1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->expansionChanging:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->userExpanding:Ljava/lang/reflect/Field;

    .line 474
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    .line 475
    invoke-direct {p0, v0}, Ldev/oos/nativepanels/NotificationCards;->groupAnimationRunning(Landroid/view/View;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->gutsExposed:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    .line 476
    invoke-virtual {p1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->launchRunning:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {p1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->appearing:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_2

    .line 477
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    goto :goto_1

    :cond_2
    return v2

    :cond_3
    :goto_1
    return v1

    .line 479
    :cond_4
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->groupSummary:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    return v2

    .line 480
    :cond_5
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->groupAnimationRunning(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->childrenExpanded:Ljava/lang/reflect/Method;

    new-array v3, v2, [Ljava/lang/Object;

    .line 481
    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->expansionChanging:Ljava/lang/reflect/Method;

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v3, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->userExpanding:Ljava/lang/reflect/Field;

    .line 482
    invoke-virtual {v4, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v4

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->groupHidesBackground:Ljava/lang/reflect/Field;

    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0

    .line 481
    invoke-static {v0, v3, v4, p0}, Ldev/oos/nativepanels/NotificationCards;->ownsCollapsedGroup(ZZZZ)Z

    move-result p0

    if-nez p0, :cond_6

    goto :goto_2

    :cond_6
    return v2

    :cond_7
    :goto_2
    return v1
.end method

.method private restrictedSurface(Landroid/view/View;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 501
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->onKeyguard:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->showingPublic:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->headsUp:Ljava/lang/reflect/Method;

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    return v0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method private safeNativeBackground(Landroid/view/View;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 514
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->restrictedSurface(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->gutsExposed:Ljava/lang/reflect/Method;

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->launchRunning:Ljava/lang/reflect/Method;

    new-array v2, v1, [Ljava/lang/Object;

    .line 515
    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->appearing:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    return v1
.end method

.method static sameSeam(FFFFIIII)Z
    .locals 0

    sub-float/2addr p1, p0

    neg-int p0, p7

    int-to-float p0, p0

    cmpl-float p0, p1, p0

    if-ltz p0, :cond_0

    const/4 p0, 0x1

    add-int/2addr p6, p0

    int-to-float p6, p6

    cmpg-float p1, p1, p6

    if-gtz p1, :cond_0

    sub-float/2addr p2, p3

    .line 775
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p1

    int-to-float p2, p7

    cmpg-float p1, p1, p2

    if-gtz p1, :cond_0

    if-lez p4, :cond_0

    sub-int/2addr p4, p5

    .line 776
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    move-result p1

    if-gt p1, p7, :cond_0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method static scaleRadius(FFFF)F
    .locals 1

    cmpg-float v0, p0, p1

    if-lez v0, :cond_1

    cmpg-float v0, p2, p1

    if-gtz v0, :cond_0

    goto :goto_0

    :cond_0
    sub-float/2addr p0, p1

    sub-float/2addr p2, p1

    div-float/2addr p0, p2

    const/high16 p2, 0x3f800000    # 1.0f

    .line 1218
    invoke-static {p2, p0}, Ljava/lang/Math;->min(FF)F

    move-result p0

    sub-float/2addr p3, p1

    mul-float/2addr p0, p3

    add-float/2addr p1, p0

    return p1

    :cond_1
    :goto_0
    return p0
.end method

.method static summaryHeight(III)I
    .locals 0

    sub-int/2addr p0, p1

    const/4 p1, 0x0

    .line 527
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    sub-int/2addr p0, p2

    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method static supportedTemplate(Ljava/lang/String;)Z
    .locals 1

    if-eqz p0, :cond_1

    .line 531
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    const-class v0, Landroid/app/Notification$BigTextStyle;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method static surface(Ljava/lang/String;Ljava/lang/String;ZZ)Ldev/oos/nativepanels/NotificationCards$Surface;
    .locals 1

    .line 540
    const-string v0, "call"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    const-string p1, "android.app.Notification$CallStyle"

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    .line 542
    :cond_0
    const-string p1, "android.app.Notification$MediaStyle"

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "android.app.Notification$DecoratedMediaCustomViewStyle"

    .line 543
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    if-eqz p3, :cond_2

    .line 544
    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->COLORIZED:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0

    :cond_2
    if-eqz p2, :cond_3

    .line 545
    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->SUMMARY:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0

    .line 546
    :cond_3
    invoke-static {p0}, Ldev/oos/nativepanels/NotificationCards;->supportedTemplate(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_4

    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->STANDARD:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0

    :cond_4
    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->OUTER_ONLY:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0

    .line 543
    :cond_5
    :goto_0
    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->MEDIA:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0

    .line 541
    :cond_6
    :goto_1
    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->CALL:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0
.end method

.method private surfaceForRow(Landroid/view/View;)Ldev/oos/nativepanels/NotificationCards$Surface;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 550
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->entryAdapter:Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    .line 551
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->adapterBundle:Ljava/lang/reflect/Method;

    if-eqz v3, :cond_1

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->BUNDLE:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0

    :cond_1
    if-eqz v0, :cond_3

    .line 552
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->adapterSbn:Ljava/lang/reflect/Method;

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/service/notification/StatusBarNotification;

    goto :goto_2

    :cond_3
    :goto_1
    move-object v3, v1

    :goto_2
    if-nez v3, :cond_4

    .line 553
    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->sbn:Ljava/lang/reflect/Method;

    if-eqz v4, :cond_4

    .line 554
    iget-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->entry:Ljava/lang/reflect/Method;

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v4, p1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 555
    iget-object v3, p0, Ldev/oos/nativepanels/NotificationCards;->sbn:Ljava/lang/reflect/Method;

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v3, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Landroid/service/notification/StatusBarNotification;

    :cond_4
    if-nez v3, :cond_5

    move-object p1, v1

    goto :goto_3

    .line 557
    :cond_5
    invoke-virtual {v3}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object p1

    :goto_3
    if-nez p1, :cond_6

    .line 558
    sget-object p0, Ldev/oos/nativepanels/NotificationCards$Surface;->UNBOUND:Ldev/oos/nativepanels/NotificationCards$Surface;

    return-object p0

    .line 559
    :cond_6
    iget-object v3, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    if-nez v3, :cond_7

    goto :goto_4

    :cond_7
    iget-object v1, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v3, "android.template"

    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 560
    :goto_4
    iget-object v3, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const/4 v4, 0x1

    if-eqz v3, :cond_8

    iget-object v3, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v5, "android.colorized"

    invoke-virtual {v3, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_8

    move v3, v4

    goto :goto_5

    :cond_8
    move v3, v2

    :goto_5
    if-eqz v3, :cond_a

    if-eqz v0, :cond_9

    .line 563
    iget-object v5, p0, Ldev/oos/nativepanels/NotificationCards;->adapterColorized:Ljava/lang/reflect/Method;

    if-eqz v5, :cond_9

    new-array p0, v2, [Ljava/lang/Object;

    invoke-virtual {v5, v0, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    goto :goto_6

    .line 564
    :cond_9
    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->notificationColorized:Ljava/lang/reflect/Method;

    if-eqz p0, :cond_a

    new-array v0, v2, [Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    .line 566
    :cond_a
    :goto_6
    iget-object p0, p1, Landroid/app/Notification;->category:Ljava/lang/String;

    iget p1, p1, Landroid/app/Notification;->flags:I

    and-int/lit16 p1, p1, 0x200

    if-eqz p1, :cond_b

    move v2, v4

    :cond_b
    invoke-static {v1, p0, v2, v3}, Ldev/oos/nativepanels/NotificationCards;->surface(Ljava/lang/String;Ljava/lang/String;ZZ)Ldev/oos/nativepanels/NotificationCards$Surface;

    move-result-object p0

    return-object p0
.end method

.method private updateJoinedCorners()V
    .locals 19

    move-object/from16 v1, p0

    .line 682
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->rowParents:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 684
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/NotificationCards$Card;

    .line 685
    iput v3, v2, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    .line 686
    iget-object v2, v2, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_0

    check-cast v2, Landroid/view/ViewGroup;

    iget-object v3, v1, Ldev/oos/nativepanels/NotificationCards;->rowParents:Ljava/util/Set;

    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 688
    :cond_1
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->rowParents:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v2, v3

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/ViewGroup;

    .line 689
    invoke-direct {v1, v4}, Ldev/oos/nativepanels/NotificationCards;->joinGroupCorners(Landroid/view/ViewGroup;)I

    move-result v5

    if-ltz v5, :cond_3

    add-int/2addr v2, v5

    goto :goto_1

    :cond_3
    const/4 v5, 0x0

    move v6, v3

    move-object v7, v5

    .line 692
    :goto_2
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v8

    if-ge v6, v8, :cond_2

    .line 693
    invoke-virtual {v4, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v8

    .line 694
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    move-result v9

    if-nez v9, :cond_8

    invoke-virtual {v8}, Landroid/view/View;->getAlpha()F

    move-result v9

    const/4 v10, 0x0

    cmpg-float v9, v9, v10

    if-lez v9, :cond_8

    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    move-result v9

    if-nez v9, :cond_4

    goto :goto_4

    .line 695
    :cond_4
    iget-object v9, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz v9, :cond_7

    .line 696
    invoke-virtual {v9}, Ldev/oos/nativepanels/NotificationCards$Card;->measureStackPosition()Z

    move-result v10

    if-nez v10, :cond_5

    goto :goto_3

    :cond_5
    if-eqz v7, :cond_6

    .line 697
    iget v11, v7, Ldev/oos/nativepanels/NotificationCards$Card;->stackBottom:F

    iget v12, v9, Ldev/oos/nativepanels/NotificationCards$Card;->stackTop:F

    iget v13, v7, Ldev/oos/nativepanels/NotificationCards$Card;->stackX:F

    iget v14, v9, Ldev/oos/nativepanels/NotificationCards$Card;->stackX:F

    iget-object v10, v7, Ldev/oos/nativepanels/NotificationCards$Card;->row:Landroid/view/View;

    .line 698
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    move-result v15

    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    move-result v16

    iget v8, v9, Ldev/oos/nativepanels/NotificationCards$Card;->joinGap:I

    iget v10, v9, Ldev/oos/nativepanels/NotificationCards$Card;->alignmentTolerance:I

    move/from16 v17, v8

    move/from16 v18, v10

    .line 697
    invoke-static/range {v11 .. v18}, Ldev/oos/nativepanels/NotificationCards;->sameSeam(FFFFIIII)Z

    move-result v8

    if-eqz v8, :cond_6

    iget v8, v7, Ldev/oos/nativepanels/NotificationCards$Card;->bottomClip:I

    if-gtz v8, :cond_6

    iget v8, v9, Ldev/oos/nativepanels/NotificationCards$Card;->topClip:I

    if-gtz v8, :cond_6

    .line 700
    iget v8, v7, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    or-int/lit8 v8, v8, 0x2

    iput v8, v7, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    .line 701
    iget v7, v9, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    or-int/lit8 v7, v7, 0x1

    iput v7, v9, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    add-int/lit8 v2, v2, 0x1

    :cond_6
    move-object v7, v9

    goto :goto_4

    :cond_7
    :goto_3
    move-object v7, v5

    :cond_8
    :goto_4
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    .line 707
    :cond_9
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->rowParents:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 708
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->peakSeams:I

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->peakSeams:I

    .line 709
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    .line 710
    invoke-static {}, Landroid/animation/ValueAnimator;->areAnimatorsEnabled()Z

    move-result v4

    .line 711
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/oos/nativepanels/NotificationCards$Card;

    .line 712
    iget v6, v0, Ldev/oos/nativepanels/NotificationCards$Card;->nextJoined:I

    iput v6, v0, Ldev/oos/nativepanels/NotificationCards$Card;->joined:I

    .line 713
    iget-object v6, v0, Ldev/oos/nativepanels/NotificationCards$Card;->cornerTransition:Ldev/oos/nativepanels/NotificationCornerTransition;

    iget v7, v0, Ldev/oos/nativepanels/NotificationCards$Card;->joined:I

    invoke-virtual {v6, v7, v2, v3, v4}, Ldev/oos/nativepanels/NotificationCornerTransition;->target(IJZ)V

    .line 714
    :try_start_0
    invoke-virtual {v0, v2, v3}, Ldev/oos/nativepanels/NotificationCards$Card;->updateCorners(J)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception v0

    .line 715
    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    goto :goto_5

    :cond_a
    return-void
.end method

.method private withBackgroundClip(Ldev/oos/nativepanels/NotificationCards$Card;Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 449
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->backgroundClipCard:Ldev/oos/nativepanels/NotificationCards$Card;

    .line 450
    iget-boolean v1, p1, Ldev/oos/nativepanels/NotificationCards$Card;->nativeCornersOwned:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Ldev/oos/nativepanels/NotificationCards;->backgroundClipCard:Ldev/oos/nativepanels/NotificationCards$Card;

    .line 451
    :try_start_0
    invoke-interface {p2}, Ldev/oos/nativepanels/NotificationBackgroundTint$Draw;->run()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 452
    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->backgroundClipCard:Ldev/oos/nativepanels/NotificationCards$Card;

    return-object p1

    :catchall_0
    move-exception p1

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->backgroundClipCard:Ldev/oos/nativepanels/NotificationCards$Card;

    throw p1
.end method


# virtual methods
.method beginPull()V
    .locals 2

    const/4 v0, 0x0

    .line 780
    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->peakSeams:I

    .line 781
    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->tintedThisPull:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->replacedThisPull:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->boundPasses:I

    .line 782
    const-string v1, "none"

    iput-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    .line 783
    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->seenSurfaces:Ljava/util/EnumSet;

    invoke-virtual {v1}, Ljava/util/EnumSet;->clear()V

    .line 784
    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowDraws:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->drawsThisPull:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->visiblePeak:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->matchedPeak:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->scannedRows:I

    .line 785
    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->lastModified:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->lastTemplates:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->otherStyles:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->restrictedRows:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->commonRows:I

    iput v0, p0, Ldev/oos/nativepanels/NotificationCards;->lastCount:I

    return-void
.end method

.method clear()V
    .locals 2

    .line 816
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    .line 817
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->fluidCards:Ldev/oos/nativepanels/FluidCardClip;

    invoke-virtual {v0}, Ldev/oos/nativepanels/FluidCardClip;->clear()V

    .line 818
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldev/oos/nativepanels/NotificationCards$Card;

    invoke-direct {p0, v1}, Ldev/oos/nativepanels/NotificationCards;->remove(Ldev/oos/nativepanels/NotificationCards$Card;)V

    goto :goto_0

    .line 821
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayBackgrounds:Ldev/oos/nativepanels/NotificationOverlayRegistry;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationOverlayRegistry;->invalidateAll()V

    .line 822
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->overlayCorners:Ldev/oos/nativepanels/NotificationOverlayCorners;

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationOverlayCorners;->clear()V

    .line 823
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowParents:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 824
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    const/4 v0, 0x0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    return-void
.end method

.method install(Ldev/oos/nativepanels/PanelRuntime;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 96
    const-string v0, "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const/4 v1, 0x0

    .line 97
    new-array v2, v1, [Ljava/lang/Class;

    const-string v3, "isChildInGroup"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->groupChild:Ljava/lang/reflect/Method;

    .line 98
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "isSummaryWithChildren"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->groupSummary:Ljava/lang/reflect/Method;

    .line 99
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "getChildrenContainer"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->childrenContainer:Ljava/lang/reflect/Method;

    .line 100
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    const-string v2, "getAttachedChildren"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->attachedGroupChildren:Ljava/lang/reflect/Method;

    .line 101
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "areChildrenExpanded"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->childrenExpanded:Ljava/lang/reflect/Method;

    .line 102
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "isGroupExpansionChanging"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->expansionChanging:Ljava/lang/reflect/Method;

    .line 103
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "getNotificationParent"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->notificationParent:Ljava/lang/reflect/Method;

    .line 104
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "isChildrenExpandedAnimating"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->childrenAnimating:Ljava/lang/reflect/Method;

    .line 105
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "mRowEx"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowExtension:Ljava/lang/reflect/Field;

    .line 106
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "mShowNoBackground"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->groupHidesBackground:Ljava/lang/reflect/Field;

    .line 107
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "mIsUserSwipingToExpandRow"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->userExpanding:Ljava/lang/reflect/Field;

    .line 108
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "isHeadsUpState"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->headsUp:Ljava/lang/reflect/Method;

    .line 109
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "getEntryAdapter"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->entryAdapter:Ljava/lang/reflect/Method;

    .line 110
    const-string v2, "isColorized"

    const-string v3, "getSbn"

    if-eqz v0, :cond_0

    .line 111
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    .line 112
    invoke-static {v0, v3}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->adapterSbn:Ljava/lang/reflect/Method;

    .line 113
    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, p0, Ldev/oos/nativepanels/NotificationCards;->adapterColorized:Ljava/lang/reflect/Method;

    .line 114
    const-string v4, "isBundle"

    invoke-static {v0, v4}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->adapterBundle:Ljava/lang/reflect/Method;

    .line 116
    :cond_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v4, "getEntry"

    invoke-static {v0, v4}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->entry:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_1

    .line 117
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0, v3}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->sbn:Ljava/lang/reflect/Method;

    .line 118
    :cond_1
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->adapterSbn:Ljava/lang/reflect/Method;

    if-nez v0, :cond_3

    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->sbn:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    new-instance p0, Ljava/lang/NoSuchMethodException;

    const-string p1, "notification entry getSbn"

    invoke-direct {p0, p1}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 119
    :cond_3
    :goto_0
    const-class v0, Landroid/app/Notification;

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->notificationColorized:Ljava/lang/reflect/Method;

    .line 120
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "getCurrentBackgroundTint"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->currentTint:Ljava/lang/reflect/Method;

    .line 121
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "getShowingLayout"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->showingLayout:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_4

    .line 122
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    const-string v2, "getBackgroundColorForExpansionState"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->contentTint:Ljava/lang/reflect/Method;

    .line 123
    :cond_4
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "getPrivateLayout"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->privateLayout:Ljava/lang/reflect/Method;

    .line 124
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    const-string v2, "getContractedChild"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->contracted:Ljava/lang/reflect/Method;

    .line 125
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->privateLayout:Ljava/lang/reflect/Method;

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    const-string v2, "getExpandedChild"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->expanded:Ljava/lang/reflect/Method;

    .line 126
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "mShowingPublic"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->showingPublic:Ljava/lang/reflect/Field;

    .line 127
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "mOnKeyguard"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->onKeyguard:Ljava/lang/reflect/Field;

    .line 128
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "mBackgroundNormal"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->background:Ljava/lang/reflect/Field;

    .line 129
    invoke-virtual {v0}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v0

    .line 130
    const-string v2, "mCornerRadii"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->corners:Ljava/lang/reflect/Field;

    .line 131
    const-string v2, "mDrawableAlpha"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->drawableAlpha:Ljava/lang/reflect/Field;

    .line 132
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    new-array v3, v1, [Ljava/lang/Class;

    const-string v4, "getActualHeight"

    invoke-virtual {v2, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->actualHeight:Ljava/lang/reflect/Method;

    .line 133
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "getTranslation"

    invoke-static {v2, v3}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowTranslation:Ljava/lang/reflect/Method;

    .line 134
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->installStackMotion(Ldev/oos/nativepanels/PanelRuntime;)V

    .line 135
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "mInShelf"

    invoke-static {v2, v3}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->inShelf:Ljava/lang/reflect/Field;

    .line 136
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "mInRemovalAnimation"

    invoke-static {v2, v3}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->removing:Ljava/lang/reflect/Field;

    .line 137
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "getClipTopAmount"

    new-array v5, v1, [Ljava/lang/Class;

    invoke-virtual {v2, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->clipTop:Ljava/lang/reflect/Method;

    .line 138
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "getClipBottomAmount"

    new-array v5, v1, [Ljava/lang/Class;

    invoke-virtual {v2, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->clipBottom:Ljava/lang/reflect/Method;

    .line 139
    const-string v2, "getActualWidth"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->bgWidth:Ljava/lang/reflect/Method;

    .line 140
    new-array v2, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->bgHeight:Ljava/lang/reflect/Method;

    .line 141
    const-string v2, "isAlignedToRight"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-static {v0, v2, v3}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->alignRight:Ljava/lang/reflect/Method;

    .line 142
    const-string v2, "mTopOverlap"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->topOverlap:Ljava/lang/reflect/Field;

    .line 143
    const-string v2, "mBottomOverlap"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->bottomOverlap:Ljava/lang/reflect/Field;

    .line 144
    const-string v2, "mBottomIsRounded"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->bottomRounded:Ljava/lang/reflect/Field;

    .line 145
    const-string v2, "mBottomAmountClips"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->bottomClips:Ljava/lang/reflect/Field;

    .line 146
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "getTopCornerRadius"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->topRadius:Ljava/lang/reflect/Method;

    .line 147
    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "getBottomCornerRadius"

    new-array v4, v1, [Ljava/lang/Class;

    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    iput-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->bottomRadius:Ljava/lang/reflect/Method;

    .line 148
    invoke-direct {p0, p1, v0}, Ldev/oos/nativepanels/NotificationCards;->installNativeCorners(Ldev/oos/nativepanels/PanelRuntime;Ljava/lang/Class;)V

    .line 149
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->installNativeClip(Ldev/oos/nativepanels/PanelRuntime;)V

    .line 150
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "areGutsExposed"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->gutsExposed:Ljava/lang/reflect/Method;

    .line 151
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "isExpandAnimationRunning"

    new-array v3, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->launchRunning:Ljava/lang/reflect/Method;

    .line 152
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "isUserLocked"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/NotificationCards;->optional(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->userLocked:Ljava/lang/reflect/Method;

    .line 153
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v2, "mDrawingAppearAnimation"

    invoke-static {v0, v2}, Ldev/oos/nativepanels/Reflect;->optionalField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->appearing:Ljava/lang/reflect/Field;

    .line 155
    const-string v0, "com.android.systemui.statusbar.notification.row.ExpandableOutlineView"

    invoke-virtual {p1, v0}, Ldev/oos/nativepanels/PanelRuntime;->type(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v2, 0x3

    new-array v2, v2, [Ljava/lang/Class;

    const-class v3, Landroid/graphics/Canvas;

    aput-object v3, v2, v1

    const-class v3, Landroid/view/View;

    const/4 v4, 0x1

    aput-object v3, v2, v4

    const/4 v3, 0x2

    sget-object v5, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v5, v2, v3

    const-string v3, "drawChild"

    invoke-static {v0, v3, v2}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 156
    iget-object v2, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v2, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:notification-background-child"

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 157
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda5;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda5;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 188
    iget-object v0, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "onAttachedToWindow"

    new-array v5, v1, [Ljava/lang/Class;

    invoke-virtual {v2, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:notification-row-attach"

    .line 189
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 190
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda6;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda6;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 197
    iget-object v0, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    const-string v3, "onDetachedFromWindow"

    new-array v5, v1, [Ljava/lang/Class;

    invoke-static {v2, v3, v5}, Ldev/oos/nativepanels/Reflect;->method(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v2, "native-panels:notification-row-detach"

    .line 198
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v2, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 199
    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v2, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda7;

    invoke-direct {v2, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda7;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-interface {v0, v2}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 208
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->rowType:Ljava/lang/Class;

    new-array v2, v4, [Ljava/lang/Class;

    const-class v3, Landroid/graphics/Canvas;

    aput-object v3, v2, v1

    const-string v1, "dispatchDraw"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 209
    iget-object v1, p1, Ldev/oos/nativepanels/PanelRuntime;->module:Lio/github/libxposed/api/XposedModule;

    invoke-virtual {v1, v0}, Lio/github/libxposed/api/XposedModule;->hook(Ljava/lang/reflect/Executable;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    const-string v1, "native-panels:notification-row-draw"

    .line 210
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setId(Ljava/lang/String;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    sget-object v1, Lio/github/libxposed/api/XposedInterface$ExceptionMode;->PROTECTIVE:Lio/github/libxposed/api/XposedInterface$ExceptionMode;

    .line 211
    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->setExceptionMode(Lio/github/libxposed/api/XposedInterface$ExceptionMode;)Lio/github/libxposed/api/XposedInterface$HookBuilder;

    move-result-object v0

    new-instance v1, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda8;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda8;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-interface {v0, v1}, Lio/github/libxposed/api/XposedInterface$HookBuilder;->intercept(Lio/github/libxposed/api/XposedInterface$Hooker;)Lio/github/libxposed/api/XposedInterface$HookHandle;

    .line 238
    iput-boolean v4, p0, Ldev/oos/nativepanels/NotificationCards;->ready:Z

    .line 239
    invoke-direct {p0, p1}, Ldev/oos/nativepanels/NotificationCards;->installOverlayBackgrounds(Ldev/oos/nativepanels/PanelRuntime;)V

    .line 240
    :try_start_0
    iget-object v0, p0, Ldev/oos/nativepanels/NotificationCards;->fluidCards:Ldev/oos/nativepanels/FluidCardClip;

    new-instance v1, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda9;

    invoke-direct {v1, p0}, Ldev/oos/nativepanels/NotificationCards$$ExternalSyntheticLambda9;-><init>(Ldev/oos/nativepanels/NotificationCards;)V

    invoke-virtual {v0, p1, v1}, Ldev/oos/nativepanels/FluidCardClip;->install(Ldev/oos/nativepanels/PanelRuntime;Ljava/util/function/Predicate;)V
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method isReady()Z
    .locals 0

    .line 569
    iget-boolean p0, p0, Ldev/oos/nativepanels/NotificationCards;->ready:Z

    return p0
.end method

.method report()Ljava/lang/String;
    .locals 5

    .line 828
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-boolean v1, p0, Ldev/oos/nativepanels/NotificationCards;->ready:Z

    if-eqz v1, :cond_2

    .line 835
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "enabled="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v2, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " active="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    .line 828
    invoke-interface {v2}, Ljava/util/Map;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " peak="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->lastCount:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " attachedEvents="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->attachEvents:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " scanned="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->scannedRows:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " matched="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->matchedPeak:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " shown="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->visiblePeak:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " rowDraws="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->rowDraws:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " seamsPeak="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->peakSeams:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " eligible="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->commonRows:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " templates="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->lastTemplates:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " insets="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->lastModified:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " draws="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->drawCount:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " drawsThisPull="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->drawsThisPull:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " replacedChild="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->replacedThisPull:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " tintedChild="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->tintedThisPull:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " boundPasses="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->boundPasses:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " lastPaint="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->lastPaint:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " restricted="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->restrictedRows:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " other="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->otherStyles:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " overlayHook="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayHook:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " overlayDrawHooks="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDrawMethods:Ljava/util/Set;

    .line 833
    invoke-interface {v2}, Ljava/util/Set;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " overlayBindings="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayFlushes:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " overlayDraws="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->overlayDraws:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " nativeCorners="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->nativeSetRadius:Ljava/lang/reflect/Method;

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->nativeSyncClip:Ljava/lang/reflect/Method;

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    move v3, v4

    :goto_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " kinds="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Ldev/oos/nativepanels/NotificationCards;->seenSurfaces:Ljava/util/EnumSet;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " tint=#"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Ldev/oos/nativepanels/NotificationCards;->color:I

    .line 835
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_2
    const-string v1, "unavailable"

    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    const-string p0, ""

    goto :goto_3

    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_3
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method setEnabled(Z)V
    .locals 0

    .line 571
    iput-boolean p1, p0, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    return-void
.end method

.method update(Landroid/view/View;)V
    .locals 19

    move-object/from16 v1, p0

    .line 576
    const-string v0, "color"

    const-string v2, "layout"

    const-string v3, "android"

    iget-boolean v4, v1, Ldev/oos/nativepanels/NotificationCards;->ready:Z

    if-eqz v4, :cond_1c

    iget-boolean v4, v1, Ldev/oos/nativepanels/NotificationCards;->enabled:Z

    if-nez v4, :cond_0

    goto/16 :goto_11

    .line 578
    :cond_0
    :try_start_0
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v5

    if-eq v4, v5, :cond_1

    .line 579
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationCards;->clear()V

    .line 580
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v4

    iput-object v4, v1, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    .line 581
    iget v5, v1, Ldev/oos/nativepanels/NotificationCards;->scannedRows:I

    invoke-direct {v1, v4}, Ldev/oos/nativepanels/NotificationCards;->discover(Landroid/view/View;)I

    move-result v4

    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    iput v4, v1, Ldev/oos/nativepanels/NotificationCards;->scannedRows:I

    .line 582
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    .line 583
    const-string v5, "notification_main_column"

    invoke-direct {v1, v4, v5}, Ldev/oos/nativepanels/NotificationCards;->id(Landroid/content/res/Resources;Ljava/lang/String;)I

    move-result v5

    iput v5, v1, Ldev/oos/nativepanels/NotificationCards;->columnId:I

    .line 584
    const-string v5, "status_bar_latest_event_content"

    invoke-direct {v1, v4, v5}, Ldev/oos/nativepanels/NotificationCards;->id(Landroid/content/res/Resources;Ljava/lang/String;)I

    move-result v5

    iput v5, v1, Ldev/oos/nativepanels/NotificationCards;->templateId:I

    .line 585
    const-string v5, "notification_2025_template_collapsed_base"

    invoke-virtual {v4, v5, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v5

    iput v5, v1, Ldev/oos/nativepanels/NotificationCards;->collapsedLayout:I

    .line 586
    const-string v5, "notification_2025_template_expanded_base"

    invoke-virtual {v4, v5, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v5

    iput v5, v1, Ldev/oos/nativepanels/NotificationCards;->expandedLayout:I

    .line 587
    const-string v5, "notification_2025_template_expanded_big_text"

    invoke-virtual {v4, v5, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    iput v2, v1, Ldev/oos/nativepanels/NotificationCards;->bigTextLayout:I

    .line 588
    const-string v2, "smart_reply_container"

    invoke-direct {v1, v4, v2}, Ldev/oos/nativepanels/NotificationCards;->id(Landroid/content/res/Resources;Ljava/lang/String;)I

    move-result v2

    iput v2, v1, Ldev/oos/nativepanels/NotificationCards;->smartReplyId:I

    .line 589
    const-string v2, "customColorSurfaceEffect1"

    invoke-virtual {v4, v2, v0, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    iput v2, v1, Ldev/oos/nativepanels/NotificationCards;->normalToken:I

    .line 590
    const-string v2, "system_surface_container_dark"

    invoke-virtual {v4, v2, v0, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    iput v2, v1, Ldev/oos/nativepanels/NotificationCards;->darkToken:I

    .line 591
    const-string v2, "system_surface_container_light"

    invoke-virtual {v4, v2, v0, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->lightToken:I

    .line 592
    const-string v0, "notification_2025_margin"

    const-string v2, "dimen"

    invoke-virtual {v4, v0, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->outerMargin:I

    .line 594
    :cond_1
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 595
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    iget v2, v2, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v2, v2, 0x30

    const/16 v3, 0x20

    const/4 v5, 0x0

    if-ne v2, v3, :cond_2

    const/4 v2, 0x1

    goto :goto_0

    :cond_2
    move v2, v5

    .line 596
    :goto_0
    const-class v3, Landroid/view/WindowManager;

    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/WindowManager;

    if-eqz v3, :cond_3

    .line 597
    invoke-interface {v3}, Landroid/view/WindowManager;->isCrossWindowBlurEnabled()Z

    move-result v3

    if-eqz v3, :cond_3

    const/4 v3, 0x1

    goto :goto_1

    :cond_3
    move v3, v5

    :goto_1
    if-eqz v3, :cond_4

    .line 598
    iget v2, v1, Ldev/oos/nativepanels/NotificationCards;->normalToken:I

    goto :goto_2

    :cond_4
    if-eqz v2, :cond_5

    iget v2, v1, Ldev/oos/nativepanels/NotificationCards;->darkToken:I

    goto :goto_2

    :cond_5
    iget v2, v1, Ldev/oos/nativepanels/NotificationCards;->lightToken:I

    :goto_2
    if-nez v2, :cond_6

    .line 599
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationCards;->clear()V

    const-string v0, "missing notification surface color"

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    return-void

    .line 600
    :cond_6
    invoke-virtual {v0, v2}, Landroid/content/Context;->getColor(I)I

    move-result v0

    if-eqz v3, :cond_7

    .line 601
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v2

    const/16 v3, 0xff

    if-ne v2, v3, :cond_7

    const v2, 0xffffff

    and-int/2addr v0, v2

    const/high16 v2, -0x76000000

    or-int/2addr v0, v2

    :cond_7
    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->color:I

    .line 602
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/NotificationCards$Card;

    iput-boolean v5, v2, Ldev/oos/nativepanels/NotificationCards$Card;->present:Z

    goto :goto_3

    .line 604
    :cond_8
    const-string v0, ""

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    .line 605
    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->attached:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v0, v5

    move v3, v0

    move v6, v3

    move v7, v6

    move v8, v7

    move v9, v8

    move v10, v9

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_19

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/view/View;

    .line 606
    invoke-virtual {v11}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v12

    if-eqz v12, :cond_18

    invoke-virtual {v11}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v12

    iget-object v13, v1, Ldev/oos/nativepanels/NotificationCards;->shadeRoot:Landroid/view/View;

    if-eq v12, v13, :cond_9

    goto/16 :goto_e

    :cond_9
    add-int/lit8 v12, v0, 0x1

    .line 608
    invoke-virtual {v11}, Landroid/view/View;->isShown()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_3

    if-nez v0, :cond_a

    :goto_5
    move v0, v12

    goto :goto_4

    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 611
    :try_start_1
    invoke-direct {v1, v11}, Ldev/oos/nativepanels/NotificationCards;->restricted(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-direct {v1, v11}, Ldev/oos/nativepanels/NotificationCards;->canTintBackground(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_b

    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    .line 612
    :cond_b
    invoke-direct {v1, v11}, Ldev/oos/nativepanels/NotificationCards;->surfaceForRow(Landroid/view/View;)Ldev/oos/nativepanels/NotificationCards$Surface;

    move-result-object v0

    .line 613
    iget-object v13, v1, Ldev/oos/nativepanels/NotificationCards;->seenSurfaces:Ljava/util/EnumSet;

    invoke-virtual {v13, v0}, Ljava/util/EnumSet;->add(Ljava/lang/Object;)Z

    .line 614
    iget v13, v1, Ldev/oos/nativepanels/NotificationCards;->color:I

    .line 615
    sget-object v14, Ldev/oos/nativepanels/NotificationCards$Surface;->COLORIZED:Ldev/oos/nativepanels/NotificationCards$Surface;

    if-ne v0, v14, :cond_e

    .line 616
    iget-object v13, v1, Ldev/oos/nativepanels/NotificationCards;->currentTint:Ljava/lang/reflect/Method;

    if-nez v13, :cond_c

    move v13, v5

    goto :goto_6

    :cond_c
    new-array v14, v5, [Ljava/lang/Object;

    invoke-virtual {v13, v11, v14}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    .line 617
    :goto_6
    invoke-static {v13}, Landroid/graphics/Color;->alpha(I)I

    move-result v14

    if-nez v14, :cond_d

    iget-object v14, v1, Ldev/oos/nativepanels/NotificationCards;->contentTint:Ljava/lang/reflect/Method;

    if-eqz v14, :cond_d

    .line 618
    iget-object v14, v1, Ldev/oos/nativepanels/NotificationCards;->showingLayout:Ljava/lang/reflect/Method;

    new-array v15, v5, [Ljava/lang/Object;

    invoke-virtual {v14, v11, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    if-eqz v14, :cond_d

    .line 619
    iget-object v13, v1, Ldev/oos/nativepanels/NotificationCards;->contentTint:Ljava/lang/reflect/Method;

    new-array v15, v5, [Ljava/lang/Object;

    invoke-virtual {v13, v14, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    .line 621
    :cond_d
    invoke-static {v13}, Landroid/graphics/Color;->alpha(I)I

    move-result v14

    if-nez v14, :cond_f

    iget-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->seenSurfaces:Ljava/util/EnumSet;

    sget-object v11, Ldev/oos/nativepanels/NotificationCards$Surface;->WAITING_FOR_TINT:Ldev/oos/nativepanels/NotificationCards$Surface;

    invoke-virtual {v0, v11}, Ljava/util/EnumSet;->add(Ljava/lang/Object;)Z

    goto :goto_7

    .line 622
    :cond_e
    sget-object v14, Ldev/oos/nativepanels/NotificationCards$Surface;->CALL:Ldev/oos/nativepanels/NotificationCards$Surface;

    if-eq v0, v14, :cond_f

    invoke-virtual {v0}, Ldev/oos/nativepanels/NotificationCards$Surface;->usesShadeBackground()Z

    move-result v14

    if-nez v14, :cond_f

    :goto_7
    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_f
    add-int/lit8 v7, v7, 0x1

    .line 626
    iget-object v14, v1, Ldev/oos/nativepanels/NotificationCards;->background:Ljava/lang/reflect/Field;

    invoke-virtual {v14, v11}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroid/view/View;

    if-nez v14, :cond_10

    goto :goto_5

    .line 629
    :cond_10
    sget-object v15, Ldev/oos/nativepanels/NotificationCards$Surface;->STANDARD:Ldev/oos/nativepanels/NotificationCards$Surface;

    const/16 v16, 0x0

    if-ne v0, v15, :cond_11

    iget-object v15, v1, Ldev/oos/nativepanels/NotificationCards;->groupSummary:Ljava/lang/reflect/Method;

    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v15, v11, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_11

    iget-object v4, v1, Ldev/oos/nativepanels/NotificationCards;->groupChild:Ljava/lang/reflect/Method;

    new-array v15, v5, [Ljava/lang/Object;

    invoke-virtual {v4, v11, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_11

    .line 630
    iget-object v4, v1, Ldev/oos/nativepanels/NotificationCards;->privateLayout:Ljava/lang/reflect/Method;

    new-array v15, v5, [Ljava/lang/Object;

    invoke-virtual {v4, v11, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_11

    .line 632
    iget-object v15, v1, Ldev/oos/nativepanels/NotificationCards;->contracted:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    move-object/from16 v17, v2

    :try_start_2
    new-array v2, v5, [Ljava/lang/Object;

    invoke-virtual {v15, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    const/4 v15, 0x1

    invoke-direct {v1, v2, v15}, Ldev/oos/nativepanels/NotificationCards;->findTemplate(Landroid/view/View;Z)Landroid/view/View;

    move-result-object v2

    .line 633
    iget-object v15, v1, Ldev/oos/nativepanels/NotificationCards;->expanded:Ljava/lang/reflect/Method;

    move-object/from16 v18, v2

    new-array v2, v5, [Ljava/lang/Object;

    invoke-virtual {v15, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-direct {v1, v2, v5}, Ldev/oos/nativepanels/NotificationCards;->findTemplate(Landroid/view/View;Z)Landroid/view/View;

    move-result-object v2

    move-object v4, v2

    move-object/from16 v2, v18

    goto :goto_8

    :cond_11
    move-object/from16 v17, v2

    move-object/from16 v2, v16

    move-object v4, v2

    .line 636
    :goto_8
    iget-object v15, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v15, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ldev/oos/nativepanels/NotificationCards$Card;

    if-eqz v15, :cond_12

    .line 637
    iget-object v5, v15, Ldev/oos/nativepanels/NotificationCards$Card;->bg:Landroid/view/View;

    if-eq v5, v14, :cond_12

    invoke-direct {v1, v15}, Ldev/oos/nativepanels/NotificationCards;->remove(Ldev/oos/nativepanels/NotificationCards$Card;)V

    iget-object v5, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v5, v11}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_12
    move-object/from16 v16, v15

    :goto_9
    if-nez v16, :cond_13

    .line 639
    new-instance v5, Ldev/oos/nativepanels/NotificationCards$Card;

    invoke-direct {v5, v1, v11, v14}, Ldev/oos/nativepanels/NotificationCards$Card;-><init>(Ldev/oos/nativepanels/NotificationCards;Landroid/view/View;Landroid/view/View;)V

    .line 640
    iget-object v14, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v14, v11, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 641
    invoke-virtual {v11}, Landroid/view/View;->invalidate()V
    :try_end_2
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_a

    :cond_13
    move-object/from16 v5, v16

    :goto_a
    const/4 v15, 0x1

    .line 643
    :try_start_3
    iput-boolean v15, v5, Ldev/oos/nativepanels/NotificationCards$Card;->present:Z

    .line 644
    invoke-virtual {v5, v0, v2, v4, v13}, Ldev/oos/nativepanels/NotificationCards$Card;->update(Ldev/oos/nativepanels/NotificationCards$Surface;Landroid/view/View;Landroid/view/View;I)V

    if-nez v2, :cond_14

    if-eqz v4, :cond_15

    :cond_14
    add-int/lit8 v9, v9, 0x1

    .line 646
    :cond_15
    iget-object v0, v5, Ldev/oos/nativepanels/NotificationCards$Card;->insets:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_16
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/oos/nativepanels/NotificationCards$Inset;

    iget-boolean v2, v2, Ldev/oos/nativepanels/NotificationCards$Inset;->owned:Z
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0

    if-eqz v2, :cond_16

    add-int/lit8 v10, v10, 0x1

    goto :goto_b

    :catch_0
    move-exception v0

    goto :goto_d

    :catch_1
    move-exception v0

    goto :goto_c

    :catch_2
    move-exception v0

    move-object/from16 v17, v2

    :goto_c
    const/4 v15, 0x1

    .line 648
    :goto_d
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    :cond_17
    move v0, v12

    goto :goto_f

    :cond_18
    :goto_e
    move-object/from16 v17, v2

    const/4 v15, 0x1

    :goto_f
    move-object/from16 v2, v17

    const/4 v5, 0x0

    goto/16 :goto_4

    .line 651
    :cond_19
    iget-object v2, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1a
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1b

    .line 652
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ldev/oos/nativepanels/NotificationCards$Card;

    iget-boolean v5, v4, Ldev/oos/nativepanels/NotificationCards$Card;->present:Z

    if-nez v5, :cond_1a

    invoke-direct {v1, v4}, Ldev/oos/nativepanels/NotificationCards;->remove(Ldev/oos/nativepanels/NotificationCards$Card;)V

    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    goto :goto_10

    .line 654
    :cond_1b
    invoke-direct {v1}, Ldev/oos/nativepanels/NotificationCards;->updateJoinedCorners()V

    .line 655
    iget v2, v1, Ldev/oos/nativepanels/NotificationCards;->matchedPeak:I

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->matchedPeak:I

    .line 656
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->visiblePeak:I

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->visiblePeak:I

    .line 657
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->lastCount:I

    iget-object v2, v1, Ldev/oos/nativepanels/NotificationCards;->rows:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->size()I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->lastCount:I

    .line 658
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->commonRows:I

    invoke-static {v0, v7}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->commonRows:I

    .line 659
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->restrictedRows:I

    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->restrictedRows:I

    .line 660
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->otherStyles:I

    invoke-static {v0, v8}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->otherStyles:I

    .line 661
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->lastTemplates:I

    invoke-static {v0, v9}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->lastTemplates:I

    .line 662
    iget v0, v1, Ldev/oos/nativepanels/NotificationCards;->lastModified:I

    invoke-static {v0, v10}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Ldev/oos/nativepanels/NotificationCards;->lastModified:I
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_11

    :catch_3
    move-exception v0

    .line 663
    invoke-virtual {v1}, Ldev/oos/nativepanels/NotificationCards;->clear()V

    invoke-virtual {v0}, Ljava/lang/RuntimeException;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Ldev/oos/nativepanels/NotificationCards;->problem:Ljava/lang/String;

    :cond_1c
    :goto_11
    return-void
.end method
