package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import o.d61;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.lv2;
import o.nf1;
/* loaded from: classes5.dex */
public final class ChannelFlowTransformLatest extends ChannelFlowOperator {
    public final lv2 e;

    public /* synthetic */ ChannelFlowTransformLatest(lv2 lv2Var, io2 io2Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, int i2, nf1 nf1Var) {
        this(lv2Var, io2Var, (i2 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public ChannelFlow i(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new ChannelFlowTransformLatest(this.e, this.d, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    public Object q(jo2 jo2Var, Continuation continuation) {
        Object e = d61.e(new ChannelFlowTransformLatest$flowCollect$3(this, jo2Var, null), continuation);
        if (e == dr3.f()) {
            return e;
        }
        return dd8.a;
    }

    public ChannelFlowTransformLatest(lv2 lv2Var, io2 io2Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(io2Var, coroutineContext, i, bufferOverflow);
        this.e = lv2Var;
    }
}
