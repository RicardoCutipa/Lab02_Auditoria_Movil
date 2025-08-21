package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
/* loaded from: classes5.dex */
public final class hc6 implements dn7, nh0, zv2 {
    public final it3 a;
    public final /* synthetic */ dn7 b;

    public hc6(dn7 dn7Var, it3 it3Var) {
        this.a = it3Var;
        this.b = dn7Var;
    }

    @Override // o.zv2
    public io2 a(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return en7.d(this, coroutineContext, i, bufferOverflow);
    }

    @Override // o.g87, o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        return this.b.collect(jo2Var, continuation);
    }

    @Override // o.dn7
    public Object getValue() {
        return this.b.getValue();
    }
}
