package o;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes5.dex */
public final class c31 implements d37 {
    public final AtomicReference a;

    public c31(d37 d37Var) {
        cr3.f(d37Var, "sequence");
        this.a = new AtomicReference(d37Var);
    }

    @Override // o.d37
    public Iterator iterator() {
        d37 d37Var = (d37) this.a.getAndSet(null);
        if (d37Var != null) {
            return d37Var.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
