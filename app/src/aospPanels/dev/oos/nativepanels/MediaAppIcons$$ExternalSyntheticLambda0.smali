.class public final synthetic Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/MediaAppIcons;

.field public final synthetic f$1:Ljava/lang/reflect/Field;

.field public final synthetic f$2:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/MediaAppIcons;Ljava/lang/reflect/Field;Ljava/lang/Class;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/MediaAppIcons;

    iput-object p2, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Field;

    iput-object p3, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;->f$2:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;->f$0:Ldev/oos/nativepanels/MediaAppIcons;

    iget-object v1, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;->f$1:Ljava/lang/reflect/Field;

    iget-object p0, p0, Ldev/oos/nativepanels/MediaAppIcons$$ExternalSyntheticLambda0;->f$2:Ljava/lang/Class;

    invoke-static {v0, v1, p0, p1}, Ldev/oos/nativepanels/MediaAppIcons;->$r8$lambda$dIS63YqY0vhvjzjF4rPmgaKiisw(Ldev/oos/nativepanels/MediaAppIcons;Ljava/lang/reflect/Field;Ljava/lang/Class;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
