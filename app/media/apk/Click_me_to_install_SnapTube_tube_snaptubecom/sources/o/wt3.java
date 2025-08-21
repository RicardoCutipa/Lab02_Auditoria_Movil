package o;
/* loaded from: classes5.dex */
public abstract class wt3 extends by0 implements go1, kl3 {
    public xt3 d;

    public final xt3 S() {
        xt3 xt3Var = this.d;
        if (xt3Var != null) {
            return xt3Var;
        }
        cr3.w("job");
        return null;
    }

    public final void T(xt3 xt3Var) {
        this.d = xt3Var;
    }

    @Override // o.kl3
    public g55 d() {
        return null;
    }

    @Override // o.go1
    public void dispose() {
        S().I0(this);
    }

    @Override // o.kl3
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return ce1.a(this) + '@' + ce1.b(this) + "[job@" + ce1.b(S()) + ']';
    }
}
