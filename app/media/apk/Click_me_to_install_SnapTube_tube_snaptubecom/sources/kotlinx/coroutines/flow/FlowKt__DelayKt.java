package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import o.c61;
import o.fd6;
import o.io2;
import o.mo2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__DelayKt {
    public static final io2 a(io2 io2Var, final long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return io2Var;
            }
            return b(io2Var, new vu2() { // from class: kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final Long invoke(Object obj) {
                    return Long.valueOf(j);
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
    }

    public static final io2 b(io2 io2Var, vu2 vu2Var) {
        return FlowCoroutineKt.b(new FlowKt__DelayKt$debounceInternal$1(vu2Var, io2Var, null));
    }

    public static final fd6 c(c61 c61Var, long j, long j2) {
        if (j >= 0) {
            if (j2 >= 0) {
                return ProduceKt.e(c61Var, null, 0, new FlowKt__DelayKt$fixedPeriodTicker$3(j2, j, null), 1, null);
            }
            throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
        }
        throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
    }

    public static /* synthetic */ fd6 d(c61 c61Var, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        return mo2.y(c61Var, j, j2);
    }

    public static final io2 e(io2 io2Var, long j) {
        if (j > 0) {
            return FlowCoroutineKt.b(new FlowKt__DelayKt$sample$2(j, io2Var, null));
        }
        throw new IllegalArgumentException("Sample period should be positive".toString());
    }
}
