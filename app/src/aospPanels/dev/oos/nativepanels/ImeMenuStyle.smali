.class final Ldev/oos/nativepanels/ImeMenuStyle;
.super Ljava/lang/Object;
.source "ImeMenuStyle.java"


# static fields
.field static final KEY:Ljava/lang/String; = "ime_switcher_menu_style"

.field private static final PREVIOUS:Ljava/lang/String; = "ime_style_before_replacement"


# instance fields
.field private final prefs:Landroid/content/SharedPreferences;

.field private final resolver:Landroid/content/ContentResolver;

.field private final strings:Ljava/util/function/IntFunction;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/IntFunction<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroid/content/ContentResolver;Landroid/content/SharedPreferences;Ljava/util/function/IntFunction;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/ContentResolver;",
            "Landroid/content/SharedPreferences;",
            "Ljava/util/function/IntFunction<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Ldev/oos/nativepanels/ImeMenuStyle;->resolver:Landroid/content/ContentResolver;

    .line 19
    iput-object p3, p0, Ldev/oos/nativepanels/ImeMenuStyle;->strings:Ljava/util/function/IntFunction;

    .line 20
    iput-object p2, p0, Ldev/oos/nativepanels/ImeMenuStyle;->prefs:Landroid/content/SharedPreferences;

    return-void
.end method


# virtual methods
.method read()Ljava/lang/String;
    .locals 1

    .line 24
    iget-object p0, p0, Ldev/oos/nativepanels/ImeMenuStyle;->resolver:Landroid/content/ContentResolver;

    const-string v0, "ime_switcher_menu_style"

    invoke-static {p0, v0}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method setEnabled(Z)V
    .locals 7

    .line 28
    invoke-virtual {p0}, Ldev/oos/nativepanels/ImeMenuStyle;->read()Ljava/lang/String;

    move-result-object v0

    .line 29
    const-string v1, "1"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-ne p1, v2, :cond_0

    goto :goto_2

    .line 31
    :cond_0
    const-string v2, "ime_style_before_replacement"

    if-eqz p1, :cond_2

    .line 33
    iget-object v3, p0, Ldev/oos/nativepanels/ImeMenuStyle;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    invoke-interface {v3, v2, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 34
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    iget-object p0, p0, Ldev/oos/nativepanels/ImeMenuStyle;->strings:Ljava/util/function/IntFunction;

    sget v0, Ldev/oos/nativepanels/R$string;->ime_save_error:I

    invoke-interface {p0, v0}, Ljava/util/function/IntFunction;->apply(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 38
    :cond_2
    iget-object v0, p0, Ldev/oos/nativepanels/ImeMenuStyle;->prefs:Landroid/content/SharedPreferences;

    const/4 v1, 0x0

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 40
    :goto_0
    const-string v0, "ime_switcher_menu_style"

    if-nez v1, :cond_3

    .line 41
    iget-object v3, p0, Ldev/oos/nativepanels/ImeMenuStyle;->resolver:Landroid/content/ContentResolver;

    sget-object v4, Landroid/provider/Settings$Global;->CONTENT_URI:Landroid/net/Uri;

    const-string v5, "DELETE_global"

    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    invoke-virtual {v3, v4, v5, v0, v6}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    goto :goto_1

    .line 42
    :cond_3
    iget-object v3, p0, Ldev/oos/nativepanels/ImeMenuStyle;->resolver:Landroid/content/ContentResolver;

    invoke-static {v3, v0, v1}, Landroid/provider/Settings$Global;->putString(Landroid/content/ContentResolver;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 45
    :goto_1
    invoke-virtual {p0}, Ldev/oos/nativepanels/ImeMenuStyle;->read()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    if-nez p1, :cond_4

    .line 46
    iget-object p0, p0, Ldev/oos/nativepanels/ImeMenuStyle;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_4
    :goto_2
    return-void

    .line 45
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    iget-object p0, p0, Ldev/oos/nativepanels/ImeMenuStyle;->strings:Ljava/util/function/IntFunction;

    sget v0, Ldev/oos/nativepanels/R$string;->ime_verify_error:I

    invoke-interface {p0, v0}, Ljava/util/function/IntFunction;->apply(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 43
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    iget-object p0, p0, Ldev/oos/nativepanels/ImeMenuStyle;->strings:Ljava/util/function/IntFunction;

    sget v0, Ldev/oos/nativepanels/R$string;->ime_write_error:I

    invoke-interface {p0, v0}, Ljava/util/function/IntFunction;->apply(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
