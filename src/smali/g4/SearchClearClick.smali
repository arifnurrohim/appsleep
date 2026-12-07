.class public final Lg4/SearchClearClick;
.super Li7/i;
.source "SearchClearClick.smali"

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
.field private final a:La0/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La0/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(La0/x0;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Li7/i;-><init>(I)V

    iput-object p1, p0, Lg4/SearchClearClick;->a:La0/x0;

    return-void
.end method


# virtual methods
.method public final r()Ljava/lang/Object;
    .locals 2

    const-string v0, ""

    iget-object v1, p0, Lg4/SearchClearClick;->a:La0/x0;

    invoke-interface {v1, v0}, La0/x0;->setValue(Ljava/lang/Object;)V

    invoke-static {v0}, Lapp/arifnurrohim/appsleep/theme/SearchManager;->setQuery(Ljava/lang/String;)V

    sget-object v0, Lx6/k;->a:Lx6/k;

    return-object v0
.end method
