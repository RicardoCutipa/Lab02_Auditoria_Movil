package o;

import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes5.dex */
public final class l27 extends l17 {
    public /* synthetic */ AtomicReferenceArray e;

    public l27(long j, l27 l27Var, int i) {
        super(j, l27Var, i);
        int i2;
        i2 = k27.f;
        this.e = new AtomicReferenceArray(i2);
    }

    @Override // o.l17
    public int n() {
        int i;
        i = k27.f;
        return i;
    }

    public final void q(int i) {
        vt7 vt7Var;
        vt7Var = k27.e;
        this.e.set(i, vt7Var);
        o();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + m() + ", hashCode=" + hashCode() + ']';
    }
}
