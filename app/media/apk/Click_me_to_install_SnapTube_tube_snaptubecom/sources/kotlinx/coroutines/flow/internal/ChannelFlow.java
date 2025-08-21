package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import o.a56;
import o.c61;
import o.ce1;
import o.cr3;
import o.d61;
import o.dd8;
import o.dr3;
import o.fd6;
import o.io2;
import o.jo2;
import o.jv2;
import o.zv2;
/* loaded from: classes5.dex */
public abstract class ChannelFlow implements zv2 {
    public final CoroutineContext a;
    public final int b;
    public final BufferOverflow c;

    public ChannelFlow(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        this.a = coroutineContext;
        this.b = i;
        this.c = bufferOverflow;
    }

    public static /* synthetic */ Object g(ChannelFlow channelFlow, jo2 jo2Var, Continuation continuation) {
        Object e = d61.e(new ChannelFlow$collect$2(jo2Var, channelFlow, null), continuation);
        if (e == dr3.f()) {
            return e;
        }
        return dd8.a;
    }

    @Override // o.zv2
    public io2 a(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        CoroutineContext plus = coroutineContext.plus(this.a);
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            int i2 = this.b;
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            bufferOverflow = this.c;
        }
        if (cr3.a(plus, this.a) && i == this.b && bufferOverflow == this.c) {
            return this;
        }
        return i(plus, i, bufferOverflow);
    }

    @Override // o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        return g(this, jo2Var, continuation);
    }

    public String e() {
        return null;
    }

    public abstract Object h(a56 a56Var, Continuation continuation);

    public abstract ChannelFlow i(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow);

    public io2 j() {
        return null;
    }

    public final jv2 k() {
        return new ChannelFlow$collectToFun$1(this, null);
    }

    public final int l() {
        int i = this.b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public fd6 m(c61 c61Var) {
        return ProduceKt.d(c61Var, this.a, l(), this.c, CoroutineStart.ATOMIC, null, k(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String e = e();
        if (e != null) {
            arrayList.add(e);
        }
        if (this.a != EmptyCoroutineContext.INSTANCE) {
            arrayList.add("context=" + this.a);
        }
        if (this.b != -3) {
            arrayList.add("capacity=" + this.b);
        }
        if (this.c != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.c);
        }
        return ce1.a(this) + '[' + CollectionsKt___CollectionsKt.i0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
