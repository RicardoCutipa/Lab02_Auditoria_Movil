package o;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.d;
import rx.internal.schedulers.ScheduledAction;
import rx.internal.util.RxThreadFactory;
/* loaded from: classes5.dex */
public final class eg0 extends rx.d implements lu6 {
    public static final long c;
    public static final TimeUnit d = TimeUnit.SECONDS;
    public static final c e;
    public static final a f;
    public final ThreadFactory a;
    public final AtomicReference b = new AtomicReference(f);

    /* loaded from: classes5.dex */
    public static final class a {
        public final ThreadFactory a;
        public final long b;
        public final ConcurrentLinkedQueue c;
        public final xz0 d;
        public final ScheduledExecutorService e;
        public final Future f;

        /* renamed from: o.eg0$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class ThreadFactoryC0514a implements ThreadFactory {
            public final /* synthetic */ ThreadFactory a;

            public ThreadFactoryC0514a(ThreadFactory threadFactory) {
                this.a = threadFactory;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread newThread = this.a.newThread(runnable);
                StringBuilder sb = new StringBuilder();
                sb.append(newThread.getName());
                sb.append(" (Evictor)");
                return newThread;
            }
        }

        /* loaded from: classes5.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a();
            }
        }

        public a(ThreadFactory threadFactory, long j, TimeUnit timeUnit) {
            long j2;
            ScheduledExecutorService scheduledExecutorService;
            ScheduledFuture<?> scheduledFuture;
            this.a = threadFactory;
            if (timeUnit != null) {
                j2 = timeUnit.toNanos(j);
            } else {
                j2 = 0;
            }
            long j3 = j2;
            this.b = j3;
            this.c = new ConcurrentLinkedQueue();
            this.d = new xz0();
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, new ThreadFactoryC0514a(threadFactory));
                p45.l(scheduledExecutorService);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(new b(), j3, j3, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorService = null;
                scheduledFuture = null;
            }
            this.e = scheduledExecutorService;
            this.f = scheduledFuture;
        }

        public void a() {
            if (!this.c.isEmpty()) {
                long c = c();
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    c cVar = (c) it2.next();
                    if (cVar.m() <= c) {
                        if (this.c.remove(cVar)) {
                            this.d.c(cVar);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        public c b() {
            if (this.d.isUnsubscribed()) {
                return eg0.e;
            }
            while (!this.c.isEmpty()) {
                c cVar = (c) this.c.poll();
                if (cVar != null) {
                    return cVar;
                }
            }
            c cVar2 = new c(this.a);
            this.d.a(cVar2);
            return cVar2;
        }

        public long c() {
            return System.nanoTime();
        }

        public void d(c cVar) {
            cVar.n(c() + this.b);
            this.c.offer(cVar);
        }

        public void e() {
            try {
                Future future = this.f;
                if (future != null) {
                    future.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = this.e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                this.d.unsubscribe();
            } catch (Throwable th) {
                this.d.unsubscribe();
                throw th;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends d.a implements v3 {
        public final a b;
        public final c c;
        public final xz0 a = new xz0();
        public final AtomicBoolean d = new AtomicBoolean();

        /* loaded from: classes5.dex */
        public class a implements v3 {
            public final /* synthetic */ v3 a;

            public a(v3 v3Var) {
                this.a = v3Var;
            }

            @Override // o.v3
            public void call() {
                if (b.this.isUnsubscribed()) {
                    return;
                }
                this.a.call();
            }
        }

        public b(a aVar) {
            this.b = aVar;
            this.c = aVar.b();
        }

        @Override // rx.d.a
        public qr7 b(v3 v3Var) {
            return c(v3Var, 0L, null);
        }

        @Override // rx.d.a
        public qr7 c(v3 v3Var, long j, TimeUnit timeUnit) {
            if (this.a.isUnsubscribed()) {
                return ds7.c();
            }
            ScheduledAction i = this.c.i(new a(v3Var), j, timeUnit);
            this.a.a(i);
            i.addParent(this.a);
            return i;
        }

        @Override // o.v3
        public void call() {
            this.b.d(this.c);
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.a.isUnsubscribed();
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (this.d.compareAndSet(false, true)) {
                this.c.b(this);
            }
            this.a.unsubscribe();
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends p45 {
        public long i;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.i = 0L;
        }

        public long m() {
            return this.i;
        }

        public void n(long j) {
            this.i = j;
        }
    }

    static {
        c cVar = new c(RxThreadFactory.NONE);
        e = cVar;
        cVar.unsubscribe();
        a aVar = new a(null, 0L, null);
        f = aVar;
        aVar.e();
        c = Integer.getInteger("rx.io-scheduler.keepalive", 60).intValue();
    }

    public eg0(ThreadFactory threadFactory) {
        this.a = threadFactory;
        c();
    }

    @Override // rx.d
    public d.a a() {
        return new b((a) this.b.get());
    }

    public void c() {
        a aVar = new a(this.a, c, d);
        if (!f24.a(this.b, f, aVar)) {
            aVar.e();
        }
    }

    @Override // o.lu6
    public void shutdown() {
        a aVar;
        a aVar2;
        do {
            aVar = (a) this.b.get();
            aVar2 = f;
            if (aVar == aVar2) {
                return;
            }
        } while (!f24.a(this.b, aVar, aVar2));
        aVar.e();
    }
}
