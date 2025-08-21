package o;
/* loaded from: classes5.dex */
public final class t17 extends wt3 {
    public final y17 e;
    public final jv2 f;

    public t17(y17 y17Var, jv2 jv2Var) {
        this.e = y17Var;
        this.f = jv2Var;
    }

    @Override // o.by0
    public void R(Throwable th) {
        if (this.e.l()) {
            S().J0(this.e, this.f);
        }
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        R((Throwable) obj);
        return dd8.a;
    }
}
