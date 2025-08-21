package o;

import java.util.Iterator;
/* loaded from: classes3.dex */
public final class ii6 implements Iterable, ix3 {
    public final ji6 a;

    public ii6(ji6 ji6Var) {
        cr3.f(ji6Var, "requestConditionElement");
        this.a = ji6Var;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.a.a();
    }
}
