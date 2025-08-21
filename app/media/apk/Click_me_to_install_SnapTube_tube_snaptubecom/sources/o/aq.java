package o;
/* loaded from: classes4.dex */
public final class aq implements a76 {
    public final vp a;
    public final a76 b;

    public aq(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static bl a(vp vpVar, ee5 ee5Var) {
        return (bl) d26.d(vpVar.e(ee5Var));
    }

    public static aq b(vp vpVar, a76 a76Var) {
        return new aq(vpVar, a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public bl get() {
        return a(this.a, (ee5) this.b.get());
    }
}
