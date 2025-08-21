package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$IntRef;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.jv2;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__LimitKt {

    /* loaded from: classes5.dex */
    public static final class a implements io2 {
        public final /* synthetic */ io2 a;
        public final /* synthetic */ int b;

        public a(io2 io2Var, int i) {
            this.a = io2Var;
            this.b = i;
        }

        @Override // o.io2
        public Object collect(jo2 jo2Var, Continuation continuation) {
            Object collect = this.a.collect(new FlowKt__LimitKt$drop$2$1(new Ref$IntRef(), this.b, jo2Var), continuation);
            if (collect == dr3.f()) {
                return collect;
            }
            return dd8.a;
        }
    }

    public static final io2 a(io2 io2Var, int i) {
        if (i >= 0) {
            return new a(io2Var, i);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i).toString());
    }

    public static final io2 b(io2 io2Var, jv2 jv2Var) {
        return new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1(io2Var, jv2Var);
    }
}
