.class public final Lg4/SearchClear;
.super Li7/i;
.source "SearchClear.smali"

# interfaces
.implements Lh7/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li7/i;",
        "Lh7/p<",
        "La0/g;",
        "Ljava/lang/Integer;",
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

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Li7/i;-><init>(I)V

    iput-object p1, p0, Lg4/SearchClear;->a:La0/x0;

    return-void
.end method


# virtual methods
.method public final V(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    check-cast p1, La0/g;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Number;->intValue()I

    move-object/from16 v0, p0

    iget-object v0, v0, Lg4/SearchClear;->a:La0/x0;

    invoke-interface {v0}, La0/x0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lx6/k;->a:Lx6/k;

    return-object v0

    :cond_0
    move-object/from16 v0, p0

    iget-object v0, v0, Lg4/SearchClear;->a:La0/x0;

    new-instance v2, Lg4/SearchClearClick;

    invoke-direct {v2, v0}, Lg4/SearchClearClick;-><init>(La0/x0;)V

    sget-object v0, Ll0/j$a;->o:Ll0/j$a;

    const/4 v1, 0x1

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3}, Ll/n;->d(Ll0/j;ZLh7/a;I)Ll0/j;

    move-result-object v2

    const-string v1, "\u2715"

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v21, p1

    const/16 v22, 0x0

    const/16 v23, 0x0

    const v24, 0xfffc

    invoke-static/range {v1 .. v24}, Lw/k5;->c(Ljava/lang/String;Ll0/j;JJLr1/s;Lr1/u;Lr1/l;JLx1/f;Lx1/e;JIZILh7/l;Lm1/w;La0/g;III)V

    sget-object v0, Lx6/k;->a:Lx6/k;

    return-object v0
.end method
