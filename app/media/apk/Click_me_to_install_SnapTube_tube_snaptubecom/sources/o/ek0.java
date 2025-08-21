package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;
/* loaded from: classes5.dex */
public class ek0 extends ChannelFlow {
    public final jv2 d;

    public /* synthetic */ ek0(jv2 jv2Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, int i2, nf1 nf1Var) {
        this(jv2Var, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    public static /* synthetic */ Object n(ek0 ek0Var, a56 a56Var, Continuation continuation) {
        Object invoke = ek0Var.d.invoke(a56Var, continuation);
        if (invoke == dr3.f()) {
            return invoke;
        }
        return dd8.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object h(a56 a56Var, Continuation continuation) {
        return n(this, a56Var, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public ChannelFlow i(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new ek0(this.d, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }

    public ek0(jv2 jv2Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(coroutineContext, i, bufferOverflow);
        this.d = jv2Var;
    }
}
