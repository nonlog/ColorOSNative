.class final Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;
.super Ljava/lang/ref/WeakReference;
.source "MediaAppIcons.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/oos/nativepanels/MediaAppIcons;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "IdentityKey"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ref/WeakReference<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field private final hash:I


# direct methods
.method constructor <init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/ref/ReferenceQueue<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 94
    invoke-direct {p0, p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 95
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p1

    iput p1, p0, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;->hash:I

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    .line 100
    :cond_0
    invoke-virtual {p0}, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;->get()Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_1

    .line 101
    instance-of v1, p1, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;

    if-eqz v1, :cond_1

    check-cast p1, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;

    invoke-virtual {p1}, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;->get()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_1

    return v0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public hashCode()I
    .locals 0

    .line 97
    iget p0, p0, Ldev/oos/nativepanels/MediaAppIcons$IdentityKey;->hash:I

    return p0
.end method
