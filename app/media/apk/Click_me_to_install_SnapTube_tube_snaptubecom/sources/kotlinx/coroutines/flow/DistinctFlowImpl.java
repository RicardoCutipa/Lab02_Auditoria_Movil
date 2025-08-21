package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.dd8;
import o.dr3;
import o.io2;
import o.jc5;
import o.jo2;
import o.jv2;
import o.vu2;
/* loaded from: classes5.dex */
public final class DistinctFlowImpl implements io2 {
    public final io2 a;
    public final vu2 b;
    public final jv2 c;

    public DistinctFlowImpl(io2 io2Var, vu2 vu2Var, jv2 jv2Var) {
        this.a = io2Var;
        this.b = vu2Var;
        this.c = jv2Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, o.vt7] */
    @Override // o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = jc5.a;
        Object collect = this.a.collect(new DistinctFlowImpl$collect$2(this, ref$ObjectRef, jo2Var), continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }
}
