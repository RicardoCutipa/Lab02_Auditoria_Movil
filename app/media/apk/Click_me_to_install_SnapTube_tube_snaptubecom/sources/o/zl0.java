package o;
/* loaded from: classes5.dex */
public final class zl0 extends kt3 implements yl0 {
    public final am0 e;

    public zl0(am0 am0Var) {
        this.e = am0Var;
    }

    @Override // o.by0
    public void R(Throwable th) {
        this.e.w(S());
    }

    @Override // o.yl0
    public boolean c(Throwable th) {
        return S().V(th);
    }

    @Override // o.yl0
    public it3 getParent() {
        return S();
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        R((Throwable) obj);
        return dd8.a;
    }
}
