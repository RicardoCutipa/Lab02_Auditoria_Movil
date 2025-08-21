package kotlinx.coroutines.flow;

import o.cr3;
import o.dn7;
import o.io2;
import o.jv2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__DistinctKt {
    public static final vu2 a = new vu2() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultKeySelector$1
        @Override // o.vu2
        @Nullable
        public final Object invoke(@Nullable Object obj) {
            return obj;
        }
    };
    public static final jv2 b = new jv2() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultAreEquivalent$1
        @Override // o.jv2
        @NotNull
        public final Boolean invoke(@Nullable Object obj, @Nullable Object obj2) {
            return Boolean.valueOf(cr3.a(obj, obj2));
        }
    };

    public static final io2 a(io2 io2Var) {
        if (!(io2Var instanceof dn7)) {
            return b(io2Var, a, b);
        }
        return io2Var;
    }

    public static final io2 b(io2 io2Var, vu2 vu2Var, jv2 jv2Var) {
        if (io2Var instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) io2Var;
            if (distinctFlowImpl.b == vu2Var && distinctFlowImpl.c == jv2Var) {
                return io2Var;
            }
        }
        return new DistinctFlowImpl(io2Var, vu2Var, jv2Var);
    }
}
