.class public final synthetic Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lio/github/libxposed/api/XposedInterface$Hooker;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/ShadeLayout;

.field public final synthetic f$1:Ldev/oos/nativepanels/BrightnessTrackPadding;

.field public final synthetic f$2:Ljava/lang/Class;

.field public final synthetic f$3:Ldev/oos/nativepanels/ShadeLayout$TileColorReader;

.field public final synthetic f$4:Ljava/lang/Object;

.field public final synthetic f$5:Ljava/lang/reflect/Method;

.field public final synthetic f$6:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/BrightnessTrackPadding;Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout$TileColorReader;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$0:Ldev/oos/nativepanels/ShadeLayout;

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$1:Ldev/oos/nativepanels/BrightnessTrackPadding;

    iput-object p3, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$2:Ljava/lang/Class;

    iput-object p4, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$3:Ldev/oos/nativepanels/ShadeLayout$TileColorReader;

    iput-object p5, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$4:Ljava/lang/Object;

    iput-object p6, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$5:Ljava/lang/reflect/Method;

    iput-object p7, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$6:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final intercept(Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;
    .locals 8

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$0:Ldev/oos/nativepanels/ShadeLayout;

    iget-object v1, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$1:Ldev/oos/nativepanels/BrightnessTrackPadding;

    iget-object v2, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$2:Ljava/lang/Class;

    iget-object v3, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$3:Ldev/oos/nativepanels/ShadeLayout$TileColorReader;

    iget-object v4, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$4:Ljava/lang/Object;

    iget-object v5, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$5:Ljava/lang/reflect/Method;

    iget-object v6, p0, Ldev/oos/nativepanels/ShadeLayout$$ExternalSyntheticLambda12;->f$6:Ljava/lang/Object;

    move-object v7, p1

    invoke-static/range {v0 .. v7}, Ldev/oos/nativepanels/ShadeLayout;->$r8$lambda$gvNRupKNOpu6HgyqWfUxSxL8LHM(Ldev/oos/nativepanels/ShadeLayout;Ldev/oos/nativepanels/BrightnessTrackPadding;Ljava/lang/Class;Ldev/oos/nativepanels/ShadeLayout$TileColorReader;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/Object;Lio/github/libxposed/api/XposedInterface$Chain;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
