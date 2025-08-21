package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import o.p69;
/* loaded from: classes5.dex */
public final class d extends CoroutineDispatcher {
    public static final d c = new d();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void e0(CoroutineContext coroutineContext, Runnable runnable) {
        p69 p69Var = (p69) coroutineContext.get(p69.c);
        if (p69Var != null) {
            p69Var.b = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean n0(CoroutineContext coroutineContext) {
        return false;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
