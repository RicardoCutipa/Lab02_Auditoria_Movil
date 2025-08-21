package o;
/* loaded from: classes4.dex */
public final class vy6 implements a76 {
    public final sy6 a;
    public final a76 b;

    public vy6(sy6 sy6Var, a76 a76Var) {
        this.a = sy6Var;
        this.b = a76Var;
    }

    public static vy6 a(sy6 sy6Var, a76 a76Var) {
        return new vy6(sy6Var, a76Var);
    }

    public static th3 c(sy6 sy6Var, ee5 ee5Var) {
        return (th3) d26.d(sy6Var.c(ee5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public th3 get() {
        return c(this.a, (ee5) this.b.get());
    }
}
