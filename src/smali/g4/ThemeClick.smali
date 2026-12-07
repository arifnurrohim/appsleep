.class public final Lg4/ThemeClick;
.super Li7/i;
.source "SourceFile"

# interfaces
.implements Lh7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li7/i;",
        "Lh7/a<",
        "Lx6/k;",
        ">;"
    }
.end annotation


# instance fields
.field public final p:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    iput p1, p0, Lg4/ThemeClick;->p:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Li7/i;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final r()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lg4/ThemeClick;->p:I

    if-nez v0, :cond_0

    invoke-static {}, Lapp/arifnurrohim/appsleep/theme/ThemeActions;->flavor()V

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    invoke-static {}, Lapp/arifnurrohim/appsleep/theme/ThemeActions;->accent()V

    goto :goto_0

    :cond_1
    invoke-static {}, Lapp/arifnurrohim/appsleep/theme/ThemeActions;->cardUi()V

    :goto_0
    sget-object v0, Lx6/k;->a:Lx6/k;

    return-object v0
.end method
