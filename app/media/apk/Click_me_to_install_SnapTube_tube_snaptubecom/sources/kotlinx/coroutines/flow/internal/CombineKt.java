package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.lv2;
import o.tu2;
/* loaded from: classes5.dex */
public abstract class CombineKt {
    public static final Object a(jo2 jo2Var, io2[] io2VarArr, tu2 tu2Var, lv2 lv2Var, Continuation continuation) {
        Object a = FlowCoroutineKt.a(new CombineKt$combineInternal$2(io2VarArr, tu2Var, lv2Var, jo2Var, null), continuation);
        if (a == dr3.f()) {
            return a;
        }
        return dd8.a;
    }
}
