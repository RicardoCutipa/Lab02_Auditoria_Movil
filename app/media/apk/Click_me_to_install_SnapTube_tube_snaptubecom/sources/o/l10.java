package o;
/* loaded from: classes3.dex */
public final class l10 implements a76 {
    public final k10 a;
    public final a76 b;

    public l10(k10 k10Var, a76 a76Var) {
        this.a = k10Var;
        this.b = a76Var;
    }

    public static ee5 a(k10 k10Var, k35 k35Var) {
        return (ee5) d26.d(k10Var.a(k35Var));
    }

    public static l10 b(k10 k10Var, a76 a76Var) {
        return new l10(k10Var, a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public ee5 get() {
        return a(this.a, (k35) this.b.get());
    }
}
