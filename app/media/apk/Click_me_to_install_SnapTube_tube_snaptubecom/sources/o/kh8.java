package o;
/* loaded from: classes3.dex */
public final class kh8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public kh8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static kh8 a(bh8 bh8Var, a76 a76Var) {
        return new kh8(bh8Var, a76Var);
    }

    public static tw5 c(bh8 bh8Var, ee5 ee5Var) {
        return (tw5) d26.d(bh8Var.t(ee5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public tw5 get() {
        return c(this.a, (ee5) this.b.get());
    }
}
