package o;
/* loaded from: classes5.dex */
public final class ho1 extends ah0 {
    public final go1 a;

    public ho1(go1 go1Var) {
        this.a = go1Var;
    }

    @Override // o.bh0
    public void a(Throwable th) {
        this.a.dispose();
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return dd8.a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.a + ']';
    }
}
