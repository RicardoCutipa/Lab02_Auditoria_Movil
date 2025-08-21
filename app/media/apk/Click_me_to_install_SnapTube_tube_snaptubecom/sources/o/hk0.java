package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowOperator;
/* loaded from: classes5.dex */
public final class hk0 extends ChannelFlowOperator {
    public /* synthetic */ hk0(io2 io2Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, int i2, nf1 nf1Var) {
        this(io2Var, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public ChannelFlow i(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new hk0(this.d, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public io2 j() {
        return this.d;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    public Object q(jo2 jo2Var, Continuation continuation) {
        Object collect = this.d.collect(jo2Var, continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    public hk0(io2 io2Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(io2Var, coroutineContext, i, bufferOverflow);
    }
}
