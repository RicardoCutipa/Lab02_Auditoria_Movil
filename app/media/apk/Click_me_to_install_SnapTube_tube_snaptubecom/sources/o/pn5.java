package o;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes.dex */
public final class pn5 extends CoroutineDispatcher {
    public final fn1 c = new fn1();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void e0(CoroutineContext coroutineContext, Runnable runnable) {
        cr3.f(coroutineContext, "context");
        cr3.f(runnable, "block");
        this.c.c(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean n0(CoroutineContext coroutineContext) {
        cr3.f(coroutineContext, "context");
        if (nn1.c().q0().n0(coroutineContext)) {
            return true;
        }
        return !this.c.b();
    }
}
