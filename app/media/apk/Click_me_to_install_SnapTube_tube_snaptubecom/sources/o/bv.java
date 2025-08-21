package o;
/* loaded from: classes5.dex */
public abstract class bv {
    public ev a;

    public abstract void a(ev evVar, Object obj);

    public final ev b() {
        ev evVar = this.a;
        if (evVar != null) {
            return evVar;
        }
        cr3.w("atomicOp");
        return null;
    }

    public abstract Object c(ev evVar);

    public final void d(ev evVar) {
        this.a = evVar;
    }
}
