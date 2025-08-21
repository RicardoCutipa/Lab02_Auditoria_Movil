package o;
/* loaded from: classes3.dex */
public final class oh8 implements a76 {
    public final bh8 a;
    public final a76 b;
    public final a76 c;

    public oh8(bh8 bh8Var, a76 a76Var, a76 a76Var2) {
        this.a = bh8Var;
        this.b = a76Var;
        this.c = a76Var2;
    }

    public static oh8 a(bh8 bh8Var, a76 a76Var, a76 a76Var2) {
        return new oh8(bh8Var, a76Var, a76Var2);
    }

    public static n99 c(bh8 bh8Var, ee5 ee5Var, ih3 ih3Var) {
        return (n99) d26.d(bh8Var.x(ee5Var, ih3Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public n99 get() {
        return c(this.a, (ee5) this.b.get(), (ih3) this.c.get());
    }
}
