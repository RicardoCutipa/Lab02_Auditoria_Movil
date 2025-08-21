package androidx.lifecycle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import o.cr3;
import o.dd8;
import o.dr3;
import o.nn1;
import o.q44;
import o.xd0;
/* loaded from: classes.dex */
public final class LiveDataScopeImpl implements q44 {
    public CoroutineLiveData a;
    public final CoroutineContext b;

    public LiveDataScopeImpl(CoroutineLiveData coroutineLiveData, CoroutineContext coroutineContext) {
        cr3.f(coroutineLiveData, "target");
        cr3.f(coroutineContext, "context");
        this.a = coroutineLiveData;
        this.b = coroutineContext.plus(nn1.c().q0());
    }

    public final CoroutineLiveData a() {
        return this.a;
    }

    @Override // o.q44
    public Object emit(Object obj, Continuation continuation) {
        Object g = xd0.g(this.b, new LiveDataScopeImpl$emit$2(this, obj, null), continuation);
        if (g == dr3.f()) {
            return g;
        }
        return dd8.a;
    }
}
