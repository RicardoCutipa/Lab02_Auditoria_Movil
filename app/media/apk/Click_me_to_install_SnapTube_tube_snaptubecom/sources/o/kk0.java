package o;

import kotlinx.coroutines.channels.BufferOverflow;
/* loaded from: classes5.dex */
public abstract class kk0 {
    public static final yj0 a(int i, BufferOverflow bufferOverflow, vu2 vu2Var) {
        int i2 = 1;
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (i == 1 && bufferOverflow == BufferOverflow.DROP_OLDEST) {
                            return new j21(vu2Var);
                        }
                        return new ft(i, bufferOverflow, vu2Var);
                    }
                    return new k34(vu2Var);
                } else if (bufferOverflow == BufferOverflow.SUSPEND) {
                    return new kh6(vu2Var);
                } else {
                    return new ft(1, bufferOverflow, vu2Var);
                }
            } else if (bufferOverflow == BufferOverflow.SUSPEND) {
                return new j21(vu2Var);
            } else {
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
        }
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            i2 = yj0.s0.a();
        }
        return new ft(i2, bufferOverflow, vu2Var);
    }

    public static /* synthetic */ yj0 b(int i, BufferOverflow bufferOverflow, vu2 vu2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            vu2Var = null;
        }
        return a(i, bufferOverflow, vu2Var);
    }
}
