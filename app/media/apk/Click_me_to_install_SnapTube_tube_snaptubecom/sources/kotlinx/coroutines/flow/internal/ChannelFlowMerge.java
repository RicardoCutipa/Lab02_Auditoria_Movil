package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import o.a56;
import o.c61;
import o.dd8;
import o.dr3;
import o.fd6;
import o.io2;
import o.it3;
import o.k27;
import o.nf1;
import o.r27;
/* loaded from: classes5.dex */
public final class ChannelFlowMerge extends ChannelFlow {
    public final io2 d;
    public final int e;

    public /* synthetic */ ChannelFlowMerge(io2 io2Var, int i, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow, int i3, nf1 nf1Var) {
        this(io2Var, i, (i3 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i3 & 8) != 0 ? -2 : i2, (i3 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String e() {
        return "concurrency=" + this.e;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object h(a56 a56Var, Continuation continuation) {
        Object collect = this.d.collect(new ChannelFlowMerge$collectTo$2((it3) continuation.getContext().get(it3.u0), k27.b(this.e, 0, 2, null), a56Var, new r27(a56Var)), continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public ChannelFlow i(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new ChannelFlowMerge(this.d, this.e, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public fd6 m(c61 c61Var) {
        return ProduceKt.c(c61Var, this.a, this.b, k());
    }

    public ChannelFlowMerge(io2 io2Var, int i, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.d = io2Var;
        this.e = i;
    }
}
