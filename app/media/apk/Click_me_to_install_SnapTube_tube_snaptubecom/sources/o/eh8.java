package o;
/* loaded from: classes3.dex */
public final class eh8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public eh8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static eh8 a(bh8 bh8Var, a76 a76Var) {
        return new eh8(bh8Var, a76Var);
    }

    public static wc3 b(bh8 bh8Var, ee5 ee5Var) {
        return (wc3) d26.d(bh8Var.d(ee5Var));
    }

    @Override // o.a76
    /* renamed from: c */
    public wc3 get() {
        return b(this.a, (ee5) this.b.get());
    }
}
