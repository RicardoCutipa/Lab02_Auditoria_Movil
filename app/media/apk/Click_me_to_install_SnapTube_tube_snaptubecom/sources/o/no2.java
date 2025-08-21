package o;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.CancellableFlowImpl;
import o.zv2;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class no2 {
    public static final io2 a(io2 io2Var, int i, BufferOverflow bufferOverflow) {
        int i2;
        BufferOverflow bufferOverflow2;
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        } else if (i == -1 && bufferOverflow != BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        } else {
            if (i == -1) {
                bufferOverflow2 = BufferOverflow.DROP_OLDEST;
                i2 = 0;
            } else {
                i2 = i;
                bufferOverflow2 = bufferOverflow;
            }
            if (io2Var instanceof zv2) {
                return zv2.a.a((zv2) io2Var, null, i2, bufferOverflow2, 1, null);
            }
            return new hk0(io2Var, null, i2, bufferOverflow2, 2, null);
        }
    }

    public static /* synthetic */ io2 b(io2 io2Var, int i, BufferOverflow bufferOverflow, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return mo2.c(io2Var, i, bufferOverflow);
    }

    public static final io2 c(io2 io2Var) {
        if (!(io2Var instanceof nh0)) {
            return new CancellableFlowImpl(io2Var);
        }
        return io2Var;
    }

    public static final void d(CoroutineContext coroutineContext) {
        if (coroutineContext.get(it3.u0) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }

    public static final io2 e(io2 io2Var) {
        io2 b;
        b = b(io2Var, -1, null, 2, null);
        return b;
    }

    public static final io2 f(io2 io2Var, CoroutineContext coroutineContext) {
        d(coroutineContext);
        if (!cr3.a(coroutineContext, EmptyCoroutineContext.INSTANCE)) {
            if (io2Var instanceof zv2) {
                return zv2.a.a((zv2) io2Var, coroutineContext, 0, null, 6, null);
            }
            return new hk0(io2Var, coroutineContext, 0, null, 12, null);
        }
        return io2Var;
    }
}
