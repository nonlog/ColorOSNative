.class public final synthetic Ldev/oos/nativepanels/RecorderTileDialog$$ExternalSyntheticLambda4;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/RecorderTileDialog;

.field public final synthetic f$1:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/RecorderTileDialog;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/RecorderTileDialog$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/RecorderTileDialog;

    iput-object p2, p0, Ldev/oos/nativepanels/RecorderTileDialog$$ExternalSyntheticLambda4;->f$1:Ljava/lang/reflect/Method;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/RecorderTileDialog$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/RecorderTileDialog;

    iget-object p0, p0, Ldev/oos/nativepanels/RecorderTileDialog$$ExternalSyntheticLambda4;->f$1:Ljava/lang/reflect/Method;

    invoke-static {v0, p0, p1}, Ldev/oos/nativepanels/RecorderTileDialog;->$r8$lambda$2SmijjU7pSb0bnjfqgacl-bRHO8(Ldev/oos/nativepanels/RecorderTileDialog;Ljava/lang/reflect/Method;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
