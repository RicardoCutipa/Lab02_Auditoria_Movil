package o;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.AbstractFlow;
/* loaded from: classes5.dex */
public final class uq6 extends AbstractFlow {
    public final jv2 a;

    public uq6(jv2 jv2Var) {
        this.a = jv2Var;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    public Object e(jo2 jo2Var, Continuation continuation) {
        Object invoke = this.a.invoke(jo2Var, continuation);
        if (invoke == dr3.f()) {
            return invoke;
        }
        return dd8.a;
    }
}
