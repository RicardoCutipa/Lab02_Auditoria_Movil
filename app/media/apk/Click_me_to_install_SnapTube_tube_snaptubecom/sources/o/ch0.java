package o;
/* loaded from: classes5.dex */
public final class ch0 extends ah0 {
    public final l27 a;
    public final int b;

    public ch0(l27 l27Var, int i) {
        this.a = l27Var;
        this.b = i;
    }

    @Override // o.bh0
    public void a(Throwable th) {
        this.a.q(this.b);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return dd8.a;
    }

    public String toString() {
        return "CancelSemaphoreAcquisitionHandler[" + this.a + ", " + this.b + ']';
    }
}
