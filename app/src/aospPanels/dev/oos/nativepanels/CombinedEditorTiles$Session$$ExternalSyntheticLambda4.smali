.class public final synthetic Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda4;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Ldev/oos/nativepanels/EditorQuerySession;


# direct methods
.method public synthetic constructor <init>(Ldev/oos/nativepanels/EditorQuerySession;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/EditorQuerySession;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 0

    .line 0
    iget-object p0, p0, Ldev/oos/nativepanels/CombinedEditorTiles$Session$$ExternalSyntheticLambda4;->f$0:Ldev/oos/nativepanels/EditorQuerySession;

    invoke-virtual {p0}, Ldev/oos/nativepanels/EditorQuerySession;->timeout()V

    return-void
.end method
