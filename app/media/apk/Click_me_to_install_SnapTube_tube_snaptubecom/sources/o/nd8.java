package o;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes5.dex */
public final class nd8 extends CoroutineDispatcher {
    public static final nd8 c = new nd8();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void e0(CoroutineContext coroutineContext, Runnable runnable) {
        ai1.i.r0(runnable, bz7.g, false);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void l0(CoroutineContext coroutineContext, Runnable runnable) {
        ai1.i.r0(runnable, bz7.g, true);
    }
}
