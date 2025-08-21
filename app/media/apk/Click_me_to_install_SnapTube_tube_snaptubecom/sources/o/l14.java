package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes5.dex */
public final class l14 extends ri1 {
    public final Continuation c;

    public l14(CoroutineContext coroutineContext, jv2 jv2Var) {
        super(coroutineContext, false);
        this.c = IntrinsicsKt__IntrinsicsJvmKt.b(jv2Var, this, this);
    }

    @Override // o.xt3
    public void E0() {
        oh0.b(this.c, this);
    }
}
