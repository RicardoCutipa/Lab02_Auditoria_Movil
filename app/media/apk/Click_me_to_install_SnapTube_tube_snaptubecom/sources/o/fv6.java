package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes5.dex */
public class fv6 extends g0 implements e61 {
    public final Continuation c;

    public fv6(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, true, true);
        this.c = continuation;
    }

    @Override // o.xt3
    public void L(Object obj) {
        hn1.c(IntrinsicsKt__IntrinsicsJvmKt.d(this.c), cy0.a(obj, this.c), null, 2, null);
    }

    @Override // o.g0
    public void V0(Object obj) {
        Continuation continuation = this.c;
        continuation.resumeWith(cy0.a(obj, continuation));
    }

    public final it3 Z0() {
        yl0 m0 = m0();
        if (m0 != null) {
            return m0.getParent();
        }
        return null;
    }

    @Override // o.e61
    public final e61 getCallerFrame() {
        Continuation continuation = this.c;
        if (continuation instanceof e61) {
            return (e61) continuation;
        }
        return null;
    }

    @Override // o.xt3
    public final boolean r0() {
        return true;
    }
}
