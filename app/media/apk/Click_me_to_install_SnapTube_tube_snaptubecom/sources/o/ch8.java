package o;
/* loaded from: classes3.dex */
public final class ch8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public ch8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static dl a(bh8 bh8Var, ee5 ee5Var) {
        return (dl) d26.d(bh8Var.b(ee5Var));
    }

    public static ch8 b(bh8 bh8Var, a76 a76Var) {
        return new ch8(bh8Var, a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public dl get() {
        return a(this.a, (ee5) this.b.get());
    }
}
