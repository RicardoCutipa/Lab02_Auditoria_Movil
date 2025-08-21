package i4;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v3.i;
/* compiled from: SingleScheduler.java */
/* loaded from: classes.dex */
public final class i extends v3.i {

    /* renamed from: b  reason: collision with root package name */
    public static final e f1960b;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference<ScheduledExecutorService> f1961a;

    /* compiled from: SingleScheduler.java */
    /* loaded from: classes.dex */
    public static final class a extends i.b {

        /* renamed from: a  reason: collision with root package name */
        public final ScheduledExecutorService f1962a;

        /* renamed from: b  reason: collision with root package name */
        public final x3.a f1963b = new x3.a();

        /* renamed from: c  reason: collision with root package name */
        public volatile boolean f1964c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f1962a = scheduledExecutorService;
        }

        @Override // v3.i.b
        public final x3.b a(Runnable runnable, long j6, TimeUnit timeUnit) {
            Future<?> schedule;
            a4.c cVar = a4.c.INSTANCE;
            if (this.f1964c) {
                return cVar;
            }
            m4.a.c(runnable);
            g gVar = new g(runnable, this.f1963b);
            this.f1963b.c(gVar);
            try {
                if (j6 <= 0) {
                    schedule = this.f1962a.submit((Callable) gVar);
                } else {
                    schedule = this.f1962a.schedule((Callable) gVar, j6, timeUnit);
                }
                gVar.a(schedule);
                return gVar;
            } catch (RejectedExecutionException e) {
                g();
                m4.a.b(e);
                return cVar;
            }
        }

        @Override // x3.b
        public final void g() {
            if (!this.f1964c) {
                this.f1964c = true;
                this.f1963b.g();
            }
        }
    }

    static {
        Executors.newScheduledThreadPool(0).shutdown();
        f1960b = new e(Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), "RxSingleScheduler", true);
    }

    public i() {
        e eVar = f1960b;
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f1961a = atomicReference;
        boolean z5 = h.f1956a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, eVar);
        if (h.f1956a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            h.f1959d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        atomicReference.lazySet(newScheduledThreadPool);
    }

    @Override // v3.i
    public final i.b a() {
        return new a(this.f1961a.get());
    }

    @Override // v3.i
    public final x3.b c(Runnable runnable, long j6, TimeUnit timeUnit) {
        Future<?> schedule;
        f fVar = new f(runnable);
        try {
            if (j6 <= 0) {
                schedule = this.f1961a.get().submit(fVar);
            } else {
                schedule = this.f1961a.get().schedule(fVar, j6, timeUnit);
            }
            fVar.a(schedule);
            return fVar;
        } catch (RejectedExecutionException e) {
            m4.a.b(e);
            return a4.c.INSTANCE;
        }
    }
}
