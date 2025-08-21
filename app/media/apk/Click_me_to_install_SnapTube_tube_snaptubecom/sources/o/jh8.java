package o;
/* loaded from: classes3.dex */
public final class jh8 implements a76 {
    public final bh8 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;

    public jh8(bh8 bh8Var, a76 a76Var, a76 a76Var2, a76 a76Var3) {
        this.a = bh8Var;
        this.b = a76Var;
        this.c = a76Var2;
        this.d = a76Var3;
    }

    public static jh8 a(bh8 bh8Var, a76 a76Var, a76 a76Var2, a76 a76Var3) {
        return new jh8(bh8Var, a76Var, a76Var2, a76Var3);
    }

    public static ee5 c(bh8 bh8Var, ih3 ih3Var, k35 k35Var, r51 r51Var) {
        return (ee5) d26.d(bh8Var.n(ih3Var, k35Var, r51Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public ee5 get() {
        return c(this.a, (ih3) this.b.get(), (k35) this.c.get(), (r51) this.d.get());
    }
}
