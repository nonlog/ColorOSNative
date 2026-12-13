.class public final synthetic Ldev/oos/nativepanels/ShadeBattery$$ExternalSyntheticLambda7;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/ShadeBattery$Block;

.field public final synthetic f$1:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/ShadeBattery$Block;Ljava/lang/Class;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/ShadeBattery$$ExternalSyntheticLambda7;->f$0:Ldev/oos/nativepanels/ShadeBattery$Block;

    iput-object p2, p0, Ldev/oos/nativepanels/ShadeBattery$$ExternalSyntheticLambda7;->f$1:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Ldev/oos/nativepanels/ShadeBattery$$ExternalSyntheticLambda7;->f$0:Ldev/oos/nativepanels/ShadeBattery$Block;

    iget-object p0, p0, Ldev/oos/nativepanels/ShadeBattery$$ExternalSyntheticLambda7;->f$1:Ljava/lang/Class;

    invoke-static {v0, p0, p1, p2, p3}, Ldev/oos/nativepanels/ShadeBattery;->lambda$function$0(Ldev/oos/nativepanels/ShadeBattery$Block;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
