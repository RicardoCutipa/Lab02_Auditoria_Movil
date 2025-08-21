package o;
/* loaded from: classes3.dex */
public final class q10 implements a76 {
    public final k10 a;
    public final a76 b;

    public q10(k10 k10Var, a76 a76Var) {
        this.a = k10Var;
        this.b = a76Var;
    }

    public static q10 a(k10 k10Var, a76 a76Var) {
        return new q10(k10Var, a76Var);
    }

    public static ee5 c(k10 k10Var, k35 k35Var) {
        return (ee5) d26.d(k10Var.k(k35Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public ee5 get() {
        return c(this.a, (k35) this.b.get());
    }
}
