package o;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt__ChannelsKt;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class ck0 extends ChannelFlow {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(ck0.class, "consumed");
    @NotNull
    private volatile /* synthetic */ int consumed;
    public final fd6 d;
    public final boolean e;

    public /* synthetic */ ck0(fd6 fd6Var, boolean z, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, int i2, nf1 nf1Var) {
        this(fd6Var, z, (i2 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 8) != 0 ? -3 : i, (i2 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        Object d;
        if (this.b == -3) {
            n();
            d = FlowKt__ChannelsKt.d(jo2Var, this.d, this.e, continuation);
            if (d == dr3.f()) {
                return d;
            }
            return dd8.a;
        }
        Object collect = super.collect(jo2Var, continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String e() {
        return "channel=" + this.d;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object h(a56 a56Var, Continuation continuation) {
        Object d;
        d = FlowKt__ChannelsKt.d(new r27(a56Var), this.d, this.e, continuation);
        if (d == dr3.f()) {
            return d;
        }
        return dd8.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public ChannelFlow i(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new ck0(this.d, this.e, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public io2 j() {
        return new ck0(this.d, this.e, null, 0, null, 28, null);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public fd6 m(c61 c61Var) {
        n();
        if (this.b == -3) {
            return this.d;
        }
        return super.m(c61Var);
    }

    public final void n() {
        if (this.e && f.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
        }
    }

    public ck0(fd6 fd6Var, boolean z, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(coroutineContext, i, bufferOverflow);
        this.d = fd6Var;
        this.e = z;
        this.consumed = 0;
    }
}
