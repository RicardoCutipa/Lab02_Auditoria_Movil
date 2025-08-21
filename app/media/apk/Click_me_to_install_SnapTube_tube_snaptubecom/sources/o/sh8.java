package o;
/* loaded from: classes4.dex */
public final class sh8 implements a76 {
    public final rh8 a;
    public final a76 b;

    public sh8(rh8 rh8Var, a76 a76Var) {
        this.a = rh8Var;
        this.b = a76Var;
    }

    public static sh8 a(rh8 rh8Var, a76 a76Var) {
        return new sh8(rh8Var, a76Var);
    }

    public static dl1 b(rh8 rh8Var, p34 p34Var) {
        return (dl1) d26.d(rh8Var.a(p34Var));
    }

    @Override // o.a76
    /* renamed from: c */
    public dl1 get() {
        return b(this.a, (p34) this.b.get());
    }
}
