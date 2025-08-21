package o;
/* loaded from: classes2.dex */
public final class t88 implements n88 {
    public final p88 a;
    public final String b;
    public final k32 c;
    public final a88 d;
    public final u88 e;

    public t88(p88 p88Var, String str, k32 k32Var, a88 a88Var, u88 u88Var) {
        this.a = p88Var;
        this.b = str;
        this.c = k32Var;
        this.d = a88Var;
        this.e = u88Var;
    }

    @Override // o.n88
    public void a(o42 o42Var) {
        b(o42Var, new g98() { // from class: o.s88
            @Override // o.g98
            public final void a(Exception exc) {
                t88.d(exc);
            }
        });
    }

    @Override // o.n88
    public void b(o42 o42Var, g98 g98Var) {
        this.e.a(q27.a().e(this.a).c(o42Var).f(this.b).d(this.d).b(this.c).a(), g98Var);
    }

    public static /* synthetic */ void d(Exception exc) {
    }
}
