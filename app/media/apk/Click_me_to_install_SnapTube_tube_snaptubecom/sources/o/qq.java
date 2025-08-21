package o;
/* loaded from: classes4.dex */
public final class qq implements a76 {
    public final vp a;
    public final a76 b;
    public final a76 c;

    public qq(vp vpVar, a76 a76Var, a76 a76Var2) {
        this.a = vpVar;
        this.b = a76Var;
        this.c = a76Var2;
    }

    public static qq a(vp vpVar, a76 a76Var, a76 a76Var2) {
        return new qq(vpVar, a76Var, a76Var2);
    }

    public static cn5 c(vp vpVar, ee5 ee5Var, k35 k35Var) {
        return (cn5) d26.d(vpVar.u(ee5Var, k35Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public cn5 get() {
        return c(this.a, (ee5) this.b.get(), (k35) this.c.get());
    }
}
