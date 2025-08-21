package o;
/* loaded from: classes5.dex */
public final class ir3 extends ah0 {
    public final vu2 a;

    public ir3(vu2 vu2Var) {
        this.a = vu2Var;
    }

    @Override // o.bh0
    public void a(Throwable th) {
        this.a.invoke(th);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return dd8.a;
    }

    public String toString() {
        return "InvokeOnCancel[" + ce1.a(this.a) + '@' + ce1.b(this) + ']';
    }
}
