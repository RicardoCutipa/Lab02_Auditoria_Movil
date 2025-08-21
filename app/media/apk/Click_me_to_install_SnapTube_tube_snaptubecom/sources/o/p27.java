package o;

import kotlinx.coroutines.internal.OnUndeliveredElementKt;
/* loaded from: classes5.dex */
public final class p27 extends o27 {
    public final vu2 f;

    public p27(Object obj, jh0 jh0Var, vu2 vu2Var) {
        super(obj, jh0Var);
        this.f = vu2Var;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public boolean M() {
        if (!super.M()) {
            return false;
        }
        V();
        return true;
    }

    @Override // o.m27
    public void V() {
        OnUndeliveredElementKt.b(this.f, S(), this.e.getContext());
    }
}
