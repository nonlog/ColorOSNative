.class public final synthetic Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ljava/lang/Class;

.field public final synthetic f$1:Ljava/lang/reflect/Method;

.field public final synthetic f$2:Ljava/lang/reflect/Method;

.field public final synthetic f$3:Ljava/util/Map;

.field public final synthetic f$4:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$0:Ljava/lang/Class;

    iput-object p2, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Method;

    iput-object p3, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$2:Ljava/lang/reflect/Method;

    iput-object p4, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$3:Ljava/util/Map;

    iput-object p5, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$4:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$0:Ljava/lang/Class;

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Method;

    iget-object v2, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$2:Ljava/lang/reflect/Method;

    iget-object v3, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$3:Ljava/util/Map;

    iget-object v4, p0, Ldev/oos/nativepanels/CombinedMedia$$ExternalSyntheticLambda0;->f$4:Ljava/lang/reflect/Method;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Ldev/oos/nativepanels/CombinedMedia;->lambda$installTransportGlyph$6(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/util/Map;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
