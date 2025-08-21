package o;
/* loaded from: classes5.dex */
public final class jo1 extends wt3 {
    public final go1 e;

    public jo1(go1 go1Var) {
        this.e = go1Var;
    }

    @Override // o.by0
    public void R(Throwable th) {
        this.e.dispose();
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        R((Throwable) obj);
        return dd8.a;
    }
}
