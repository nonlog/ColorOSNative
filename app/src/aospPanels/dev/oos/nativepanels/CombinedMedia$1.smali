.class Ldev/oos/nativepanels/CombinedMedia$1;
.super Ljava/lang/Object;
.source "CombinedMedia.java"

# interfaces
.implements Ldev/oos/nativepanels/MediaEntryBridge$Store;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/CombinedMedia;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/oos/nativepanels/CombinedMedia;


# direct methods
.method constructor <init>(Ldev/oos/nativepanels/CombinedMedia;)V
    .locals 0

    .line 46
    iput-object p1, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public add(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 49
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetadd(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetrepository(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public dismissed()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 48
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetisSwipedAway(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetrepository(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;

    move-result-object p0

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public entries()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 47
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetgetValue(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v1, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {v1}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetgetEntries(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;

    move-result-object v1

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetrepository(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;

    move-result-object p0

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v1, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    return-object p0
.end method

.method public remove(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 50
    iget-object v0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {v0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetremove(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object p0, p0, Ldev/oos/nativepanels/CombinedMedia$1;->this$0:Ldev/oos/nativepanels/CombinedMedia;

    invoke-static {p0}, Ldev/oos/nativepanels/CombinedMedia;->-$$Nest$fgetrepository(Ldev/oos/nativepanels/CombinedMedia;)Ljava/lang/Object;

    move-result-object p0

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
