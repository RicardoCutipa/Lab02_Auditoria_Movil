package o;
/* loaded from: classes4.dex */
public final class hq implements a76 {
    public final vp a;
    public final a76 b;

    public hq(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static yg0 a(vp vpVar, ee5 ee5Var) {
        return (yg0) d26.d(vpVar.l(ee5Var));
    }

    public static hq b(vp vpVar, a76 a76Var) {
        return new hq(vpVar, a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public yg0 get() {
        return a(this.a, (ee5) this.b.get());
    }
}
