package o;
/* loaded from: classes5.dex */
public final class kr3 extends wt3 {
    public final vu2 e;

    public kr3(vu2 vu2Var) {
        this.e = vu2Var;
    }

    @Override // o.by0
    public void R(Throwable th) {
        this.e.invoke(th);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        R((Throwable) obj);
        return dd8.a;
    }
}
