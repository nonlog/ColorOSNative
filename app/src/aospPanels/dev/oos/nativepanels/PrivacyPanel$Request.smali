.class final Ldev/oos/nativepanels/PrivacyPanel$Request;
.super Landroid/content/ContextWrapper;
.source "PrivacyPanel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/PrivacyPanel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Request"
.end annotation


# instance fields
.field final preview:Z

.field final user:Landroid/os/UserHandle;


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/os/UserHandle;Z)V
    .locals 0

    .line 29
    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    .line 30
    iput-object p2, p0, Ldev/oos/nativepanels/PrivacyPanel$Request;->user:Landroid/os/UserHandle;

    .line 31
    iput-boolean p3, p0, Ldev/oos/nativepanels/PrivacyPanel$Request;->preview:Z

    return-void
.end method
