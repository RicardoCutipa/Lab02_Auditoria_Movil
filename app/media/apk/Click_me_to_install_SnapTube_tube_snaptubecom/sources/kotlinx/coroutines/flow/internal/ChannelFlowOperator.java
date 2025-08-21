package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlinx.coroutines.channels.BufferOverflow;
import o.a56;
import o.cr3;
import o.dd8;
import o.dr3;
import o.gk0;
import o.io2;
import o.jo2;
import o.r27;
/* loaded from: classes5.dex */
public abstract class ChannelFlowOperator extends ChannelFlow {
    public final io2 d;

    public ChannelFlowOperator(io2 io2Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(coroutineContext, i, bufferOverflow);
        this.d = io2Var;
    }

    public static /* synthetic */ Object n(ChannelFlowOperator channelFlowOperator, jo2 jo2Var, Continuation continuation) {
        if (channelFlowOperator.b == -3) {
            CoroutineContext context = continuation.getContext();
            CoroutineContext plus = context.plus(channelFlowOperator.a);
            if (cr3.a(plus, context)) {
                Object q = channelFlowOperator.q(jo2Var, continuation);
                if (q == dr3.f()) {
                    return q;
                }
                return dd8.a;
            }
            c.b bVar = c.r0;
            if (cr3.a(plus.get(bVar), context.get(bVar))) {
                Object p = channelFlowOperator.p(jo2Var, plus, continuation);
                if (p == dr3.f()) {
                    return p;
                }
                return dd8.a;
            }
        }
        Object collect = super.collect(jo2Var, continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    public static /* synthetic */ Object o(ChannelFlowOperator channelFlowOperator, a56 a56Var, Continuation continuation) {
        Object q = channelFlowOperator.q(new r27(a56Var), continuation);
        if (q == dr3.f()) {
            return q;
        }
        return dd8.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        return n(this, jo2Var, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object h(a56 a56Var, Continuation continuation) {
        return o(this, a56Var, continuation);
    }

    public final Object p(jo2 jo2Var, CoroutineContext coroutineContext, Continuation continuation) {
        Object d = gk0.d(coroutineContext, gk0.a(jo2Var, continuation.getContext()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), continuation, 4, null);
        if (d == dr3.f()) {
            return d;
        }
        return dd8.a;
    }

    public abstract Object q(jo2 jo2Var, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return this.d + " -> " + super.toString();
    }
}
