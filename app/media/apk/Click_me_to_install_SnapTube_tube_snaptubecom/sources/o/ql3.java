package o;

import java.util.Iterator;
/* loaded from: classes5.dex */
public final class ql3 implements Iterable, ix3 {
    public final tu2 a;

    public ql3(tu2 tu2Var) {
        cr3.f(tu2Var, "iteratorFactory");
        this.a = tu2Var;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new rl3((Iterator) this.a.invoke());
    }
}
