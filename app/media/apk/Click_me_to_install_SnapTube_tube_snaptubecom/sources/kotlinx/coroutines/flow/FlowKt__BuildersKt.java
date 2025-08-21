package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import o.dd8;
import o.dr3;
import o.ek0;
import o.io2;
import o.jo2;
import o.jv2;
import o.uq6;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__BuildersKt {

    /* loaded from: classes5.dex */
    public static final class a implements io2 {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // o.io2
        public Object collect(jo2 jo2Var, Continuation continuation) {
            Object emit = jo2Var.emit(this.a, continuation);
            if (emit == dr3.f()) {
                return emit;
            }
            return dd8.a;
        }
    }

    public static final io2 a(jv2 jv2Var) {
        return new CallbackFlowBuilder(jv2Var, null, 0, null, 14, null);
    }

    public static final io2 b(jv2 jv2Var) {
        return new ek0(jv2Var, null, 0, null, 14, null);
    }

    public static final io2 c(jv2 jv2Var) {
        return new uq6(jv2Var);
    }

    public static final io2 d(Object obj) {
        return new a(obj);
    }

    public static final io2 e(Object... objArr) {
        return new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1(objArr);
    }
}
