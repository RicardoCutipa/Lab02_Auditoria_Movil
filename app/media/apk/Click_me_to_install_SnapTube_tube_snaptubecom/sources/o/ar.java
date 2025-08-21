package o;
/* loaded from: classes4.dex */
public final class ar implements a76 {
    public final vp a;
    public final a76 b;

    public ar(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static ar a(vp vpVar, a76 a76Var) {
        return new ar(vpVar, a76Var);
    }

    public static d87 c(vp vpVar, ee5 ee5Var) {
        return (d87) d26.d(vpVar.E(ee5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public d87 get() {
        return c(this.a, (ee5) this.b.get());
    }
}
