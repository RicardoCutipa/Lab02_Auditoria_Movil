package o;
/* loaded from: classes4.dex */
public final class wp implements a76 {
    public final vp a;
    public final a76 b;

    public wp(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static v4 a(vp vpVar, ee5 ee5Var) {
        return (v4) d26.d(vpVar.a(ee5Var));
    }

    public static wp b(vp vpVar, a76 a76Var) {
        return new wp(vpVar, a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public v4 get() {
        return a(this.a, (ee5) this.b.get());
    }
}
