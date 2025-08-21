package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
/* loaded from: classes5.dex */
public final class gc6 implements g87, nh0, zv2 {
    public final it3 a;
    public final /* synthetic */ g87 b;

    public gc6(g87 g87Var, it3 it3Var) {
        this.a = it3Var;
        this.b = g87Var;
    }

    @Override // o.zv2
    public io2 a(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return h87.e(this, coroutineContext, i, bufferOverflow);
    }

    @Override // o.g87, o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        return this.b.collect(jo2Var, continuation);
    }
}
