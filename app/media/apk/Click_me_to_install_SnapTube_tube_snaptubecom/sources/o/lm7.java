package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public final class lm7 implements Continuation, e61 {
    public final Continuation a;
    public final CoroutineContext b;

    public lm7(Continuation continuation, CoroutineContext coroutineContext) {
        this.a = continuation;
        this.b = coroutineContext;
    }

    @Override // o.e61
    public e61 getCallerFrame() {
        Continuation continuation = this.a;
        if (continuation instanceof e61) {
            return (e61) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.b;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
