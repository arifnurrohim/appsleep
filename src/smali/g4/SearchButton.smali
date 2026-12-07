.class public final Lg4/SearchButton;
.super Li7/i;
.source "SearchButton.smali"

# interfaces
.implements Lh7/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li7/i;",
        "Lh7/r<",
        "Lp/g;",
        "Ljava/lang/Integer;",
        "La0/g;",
        "Ljava/lang/Integer;",
        "Lx6/k;",
        ">;"
    }
.end annotation


# static fields
.field public static final p:La0/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La0/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lapp/arifnurrohim/appsleep/theme/SearchManager;->getQuery()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg/a;->w(Ljava/lang/Object;)La0/x0;

    move-result-object v0

    sput-object v0, Lg4/SearchButton;->p:La0/x0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x4

    invoke-direct {p0, v0}, Li7/i;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final x0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    check-cast p1, Lp/g;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Number;->intValue()I

    move-object/from16 v19, p3

    check-cast v19, La0/g;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Number;->intValue()I

    sget-object v0, Lg4/SearchButton;->p:La0/x0;

    invoke-interface {v0}, La0/x0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v1, Lg4/SearchChange;

    sget-object v2, Lg4/SearchButton;->p:La0/x0;

    invoke-direct {v1, v2}, Lg4/SearchChange;-><init>(La0/x0;)V

    sget-object v2, Ll0/j$a;->o:Ll0/j$a;

    invoke-static {v2}, Lo/j1;->g(Ll0/j;)Ll0/j;

    move-result-object v2

    const/high16 v3, 0x41800000    # 16.0f

    const/high16 v4, 0x41000000    # 8.0f

    move v5, v3

    move v6, v4

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/platform/u;->G(Ll0/j;FFFFI)Ll0/j;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    new-instance v9, Lg4/SearchClear;

    sget-object v10, Lg4/SearchButton;->p:La0/x0;

    invoke-direct {v9, v10}, Lg4/SearchClear;-><init>(La0/x0;)V

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x1

    const/16 v16, 0x0

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static/range {v3 .. v3}, Lt/f;->a(F)Lt/e;

    move-result-object v17

    const/4 v3, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const v22, 0x579f8

    invoke-static/range {v0 .. v22}, Lw/a2;->a(Ljava/lang/String;Lh7/l;Ll0/j;ZZLm1/w;Lh7/p;Lh7/p;Lh7/p;Lh7/p;ZLs1/d0;Lu/s0;Lu/r0;ZILn/l;Lq0/n0;Lw/u4;La0/g;III)V

    sget-object v0, Lx6/k;->a:Lx6/k;

    return-object v0
.end method
