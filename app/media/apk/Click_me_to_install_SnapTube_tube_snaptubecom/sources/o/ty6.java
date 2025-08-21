package o;
/* loaded from: classes4.dex */
public final class ty6 implements a76 {
    public final sy6 a;
    public final a76 b;

    public ty6(sy6 sy6Var, a76 a76Var) {
        this.a = sy6Var;
        this.b = a76Var;
    }

    public static ty6 a(sy6 sy6Var, a76 a76Var) {
        return new ty6(sy6Var, a76Var);
    }

    public static an3 c(sy6 sy6Var, ee5 ee5Var) {
        return (an3) d26.d(sy6Var.a(ee5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public an3 get() {
        return c(this.a, (ee5) this.b.get());
    }
}
