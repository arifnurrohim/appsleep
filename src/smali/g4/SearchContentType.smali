.class public final Lg4/SearchContentType;
.super Li7/i;
.source "SearchContentType.smali"

# interfaces
.implements Lh7/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li7/i;",
        "Lh7/l<",
        "Ljava/lang/Object;",
        "Lx6/k;",
        ">;"
    }
.end annotation


# static fields
.field public static final p:Lg4/SearchContentType;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lg4/SearchContentType;

    invoke-direct {v0}, Lg4/SearchContentType;-><init>()V

    sput-object v0, Lg4/SearchContentType;->p:Lg4/SearchContentType;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Li7/i;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final d0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    sget-object p1, Lx6/k;->a:Lx6/k;

    return-object p1
.end method
