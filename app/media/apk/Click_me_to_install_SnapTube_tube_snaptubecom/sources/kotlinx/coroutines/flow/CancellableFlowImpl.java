package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.nh0;
/* loaded from: classes5.dex */
public final class CancellableFlowImpl implements nh0 {
    public final io2 a;

    public CancellableFlowImpl(io2 io2Var) {
        this.a = io2Var;
    }

    @Override // o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        Object collect = this.a.collect(new CancellableFlowImpl$collect$2(jo2Var), continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }
}
