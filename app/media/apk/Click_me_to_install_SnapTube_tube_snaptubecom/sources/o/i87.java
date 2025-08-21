package o;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.SharedFlowImpl;
/* loaded from: classes5.dex */
public final class i87 extends n1 {
    public long a = -1;
    public Continuation b;

    @Override // o.n1
    /* renamed from: c */
    public boolean a(SharedFlowImpl sharedFlowImpl) {
        if (this.a >= 0) {
            return false;
        }
        this.a = sharedFlowImpl.X();
        return true;
    }

    @Override // o.n1
    /* renamed from: d */
    public Continuation[] b(SharedFlowImpl sharedFlowImpl) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return sharedFlowImpl.W(j);
    }
}
