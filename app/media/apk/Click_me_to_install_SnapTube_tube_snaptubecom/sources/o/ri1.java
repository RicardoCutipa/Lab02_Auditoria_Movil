package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public class ri1 extends g0 implements qi1, w17 {
    public ri1(CoroutineContext coroutineContext, boolean z) {
        super(coroutineContext, true, z);
    }

    public static /* synthetic */ Object Z0(ri1 ri1Var, Continuation continuation) {
        Object M = ri1Var.M(continuation);
        dr3.f();
        return M;
    }

    @Override // o.qi1
    public Object l(Continuation continuation) {
        return Z0(this, continuation);
    }

    @Override // o.w17
    public void o(y17 y17Var, jv2 jv2Var) {
        H0(y17Var, jv2Var);
    }
}
