package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;
import o.dd8;
import o.dr3;
import o.gk0;
import o.jo2;
import o.jv2;
/* loaded from: classes5.dex */
public final class UndispatchedContextCollector implements jo2 {
    public final CoroutineContext a;
    public final Object b;
    public final jv2 c;

    public UndispatchedContextCollector(jo2 jo2Var, CoroutineContext coroutineContext) {
        this.a = coroutineContext;
        this.b = ThreadContextKt.b(coroutineContext);
        this.c = new UndispatchedContextCollector$emitRef$1(jo2Var, null);
    }

    @Override // o.jo2
    public Object emit(Object obj, Continuation continuation) {
        Object c = gk0.c(this.a, obj, this.b, this.c, continuation);
        if (c == dr3.f()) {
            return c;
        }
        return dd8.a;
    }
}
