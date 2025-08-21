package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import o.be1;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.jv2;
import o.ko2;
import o.lv2;
import o.zc8;
/* loaded from: classes5.dex */
public abstract class FlowCoroutineKt {

    /* loaded from: classes5.dex */
    public static final class a implements io2 {
        public final /* synthetic */ lv2 a;

        public a(lv2 lv2Var) {
            this.a = lv2Var;
        }

        @Override // o.io2
        public Object collect(jo2 jo2Var, Continuation continuation) {
            Object a = FlowCoroutineKt.a(new FlowCoroutineKt$scopedFlow$1$1(this.a, jo2Var, null), continuation);
            if (a == dr3.f()) {
                return a;
            }
            return dd8.a;
        }
    }

    public static final Object a(jv2 jv2Var, Continuation continuation) {
        ko2 ko2Var = new ko2(continuation.getContext(), continuation);
        Object e = zc8.e(ko2Var, ko2Var, jv2Var);
        if (e == dr3.f()) {
            be1.c(continuation);
        }
        return e;
    }

    public static final io2 b(lv2 lv2Var) {
        return new a(lv2Var);
    }
}
