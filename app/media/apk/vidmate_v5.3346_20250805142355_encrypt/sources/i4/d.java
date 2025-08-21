package i4;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import v3.i;
/* compiled from: NewThreadWorker.java */
/* loaded from: classes.dex */
public class d extends i.b {

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f1943a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f1944b;

    public d(ThreadFactory threadFactory) {
        boolean z5 = h.f1956a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (h.f1956a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            h.f1959d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        this.f1943a = newScheduledThreadPool;
    }

    @Override // v3.i.b
    public final x3.b a(Runnable runnable, long j6, TimeUnit timeUnit) {
        if (this.f1944b) {
            return a4.c.INSTANCE;
        }
        return c(runnable, j6, timeUnit, null);
    }

    @Override // v3.i.b
    public final void b(Runnable runnable) {
        a(runnable, 0L, null);
    }

    public final g c(Runnable runnable, long j6, TimeUnit timeUnit, a4.a aVar) {
        Future<?> schedule;
        m4.a.c(runnable);
        g gVar = new g(runnable, aVar);
        if (aVar != null && !aVar.c(gVar)) {
            return gVar;
        }
        try {
            if (j6 <= 0) {
                schedule = this.f1943a.submit((Callable) gVar);
            } else {
                schedule = this.f1943a.schedule((Callable) gVar, j6, timeUnit);
            }
            gVar.a(schedule);
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.a(gVar);
            }
            m4.a.b(e);
        }
        return gVar;
    }

    @Override // x3.b
    public final void g() {
        if (!this.f1944b) {
            this.f1944b = true;
            this.f1943a.shutdownNow();
        }
    }
}
