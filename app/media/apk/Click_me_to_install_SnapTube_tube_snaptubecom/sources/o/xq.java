package o;
/* loaded from: classes4.dex */
public final class xq implements a76 {
    public final vp a;
    public final a76 b;

    public xq(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static xq a(vp vpVar, a76 a76Var) {
        return new xq(vpVar, a76Var);
    }

    public static ho6 c(vp vpVar, ee5 ee5Var) {
        return (ho6) d26.d(vpVar.B(ee5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public ho6 get() {
        return c(this.a, (ee5) this.b.get());
    }
}
