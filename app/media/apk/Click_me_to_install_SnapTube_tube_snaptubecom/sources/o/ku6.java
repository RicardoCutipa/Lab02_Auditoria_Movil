package o;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.scheduling.CoroutineScheduler;
/* loaded from: classes5.dex */
public class ku6 extends ExecutorCoroutineDispatcher {
    public final int d;
    public final int e;
    public final long f;
    public final String g;
    public CoroutineScheduler h;

    public ku6() {
        this(0, 0, 0L, null, 15, null);
    }

    public void close() {
        this.h.close();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void e0(CoroutineContext coroutineContext, Runnable runnable) {
        CoroutineScheduler.k(this.h, runnable, null, false, 6, null);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void l0(CoroutineContext coroutineContext, Runnable runnable) {
        CoroutineScheduler.k(this.h, runnable, null, true, 2, null);
    }

    public final CoroutineScheduler q0() {
        return new CoroutineScheduler(this.d, this.e, this.f, this.g);
    }

    public final void r0(Runnable runnable, nx7 nx7Var, boolean z) {
        this.h.g(runnable, nx7Var, z);
    }

    public /* synthetic */ ku6(int i, int i2, long j, String str, int i3, nf1 nf1Var) {
        this((i3 & 1) != 0 ? bz7.b : i, (i3 & 2) != 0 ? bz7.c : i2, (i3 & 4) != 0 ? bz7.d : j, (i3 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    public ku6(int i, int i2, long j, String str) {
        this.d = i;
        this.e = i2;
        this.f = j;
        this.g = str;
        this.h = q0();
    }
}
