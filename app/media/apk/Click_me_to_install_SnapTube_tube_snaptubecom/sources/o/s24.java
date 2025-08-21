package o;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes5.dex */
public final class s24 extends CoroutineDispatcher implements Runnable, wi1 {
    public final CoroutineDispatcher c;
    public final int d;
    public final /* synthetic */ wi1 e;
    public final w84 f;
    public final Object g;
    private volatile int runningWorkers;

    public s24(CoroutineDispatcher coroutineDispatcher, int i) {
        wi1 wi1Var;
        this.c = coroutineDispatcher;
        this.d = i;
        if (coroutineDispatcher instanceof wi1) {
            wi1Var = (wi1) coroutineDispatcher;
        } else {
            wi1Var = null;
        }
        this.e = wi1Var == null ? uf1.a() : wi1Var;
        this.f = new w84(false);
        this.g = new Object();
    }

    @Override // o.wi1
    public void Z(long j, jh0 jh0Var) {
        this.e.Z(j, jh0Var);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void e0(CoroutineContext coroutineContext, Runnable runnable) {
        if (!q0(runnable) && r0()) {
            this.c.e0(this, this);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void l0(CoroutineContext coroutineContext, Runnable runnable) {
        if (!q0(runnable) && r0()) {
            this.c.l0(this, this);
        }
    }

    @Override // o.wi1
    public go1 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return this.e.m(j, runnable, coroutineContext);
    }

    public final boolean q0(Runnable runnable) {
        this.f.a(runnable);
        if (this.runningWorkers >= this.d) {
            return true;
        }
        return false;
    }

    public final boolean r0() {
        synchronized (this.g) {
            if (this.runningWorkers >= this.d) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
        r1 = r4.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        if (r4.f.c() != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
        r4.runningWorkers++;
        r2 = o.dd8.a;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r4 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            o.w84 r2 = r4.f
            java.lang.Object r2 = r2.d()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            if (r2 == 0) goto L2a
            r2.run()     // Catch: java.lang.Throwable -> L10
            goto L16
        L10:
            r2 = move-exception
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            o.a61.a(r3, r2)
        L16:
            int r1 = r1 + 1
            r2 = 16
            if (r1 < r2) goto L2
            kotlinx.coroutines.CoroutineDispatcher r2 = r4.c
            boolean r2 = r2.n0(r4)
            if (r2 == 0) goto L2
            kotlinx.coroutines.CoroutineDispatcher r0 = r4.c
            r0.e0(r4, r4)
            return
        L2a:
            java.lang.Object r1 = r4.g
            monitor-enter(r1)
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + (-1)
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            o.w84 r2 = r4.f     // Catch: java.lang.Throwable -> L47
            int r2 = r2.c()     // Catch: java.lang.Throwable -> L47
            if (r2 != 0) goto L3d
            monitor-exit(r1)
            return
        L3d:
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + 1
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            o.dd8 r2 = o.dd8.a     // Catch: java.lang.Throwable -> L47
            monitor-exit(r1)
            goto L1
        L47:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.s24.run():void");
    }
}
