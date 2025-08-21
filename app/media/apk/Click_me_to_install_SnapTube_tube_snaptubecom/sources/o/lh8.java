package o;
/* loaded from: classes3.dex */
public final class lh8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public lh8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static lh8 a(bh8 bh8Var, a76 a76Var) {
        return new lh8(bh8Var, a76Var);
    }

    public static k66 c(bh8 bh8Var, ee5 ee5Var) {
        return (k66) d26.d(bh8Var.u(ee5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public k66 get() {
        return c(this.a, (ee5) this.b.get());
    }
}
