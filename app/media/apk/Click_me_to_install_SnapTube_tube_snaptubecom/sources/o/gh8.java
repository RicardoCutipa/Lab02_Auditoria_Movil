package o;
/* loaded from: classes3.dex */
public final class gh8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public gh8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static gh8 a(bh8 bh8Var, a76 a76Var) {
        return new gh8(bh8Var, a76Var);
    }

    public static gm6 b(bh8 bh8Var, wc3 wc3Var) {
        return (gm6) d26.d(bh8Var.f(wc3Var));
    }

    @Override // o.a76
    /* renamed from: c */
    public gm6 get() {
        return b(this.a, (wc3) this.b.get());
    }
}
