package i4;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v3.i;
/* compiled from: IoScheduler.java */
/* loaded from: classes.dex */
public final class b extends v3.i {

    /* renamed from: b  reason: collision with root package name */
    public static final e f1925b;

    /* renamed from: c  reason: collision with root package name */
    public static final e f1926c;

    /* renamed from: f  reason: collision with root package name */
    public static final c f1928f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f1929g;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference<a> f1930a;
    public static final TimeUnit e = TimeUnit.SECONDS;

    /* renamed from: d  reason: collision with root package name */
    public static final long f1927d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* compiled from: IoScheduler.java */
    /* loaded from: classes.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final long f1931a;

        /* renamed from: b  reason: collision with root package name */
        public final ConcurrentLinkedQueue<c> f1932b;

        /* renamed from: c  reason: collision with root package name */
        public final x3.a f1933c;

        /* renamed from: d  reason: collision with root package name */
        public final ScheduledExecutorService f1934d;
        public final ScheduledFuture e;

        /* renamed from: f  reason: collision with root package name */
        public final ThreadFactory f1935f;

        public a(long j6, TimeUnit timeUnit, ThreadFactory threadFactory) {
            long j7;
            ScheduledFuture<?> scheduledFuture;
            if (timeUnit != null) {
                j7 = timeUnit.toNanos(j6);
            } else {
                j7 = 0;
            }
            long j8 = j7;
            this.f1931a = j8;
            this.f1932b = new ConcurrentLinkedQueue<>();
            this.f1933c = new x3.a();
            this.f1935f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, b.f1926c);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j8, j8, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f1934d = scheduledExecutorService;
            this.e = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f1932b.isEmpty()) {
                long nanoTime = System.nanoTime();
                Iterator<c> it = this.f1932b.iterator();
                while (it.hasNext()) {
                    c next = it.next();
                    if (next.f1940c <= nanoTime) {
                        if (this.f1932b.remove(next)) {
                            this.f1933c.a(next);
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: i4.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0031b extends i.b {

        /* renamed from: b  reason: collision with root package name */
        public final a f1937b;

        /* renamed from: c  reason: collision with root package name */
        public final c f1938c;

        /* renamed from: d  reason: collision with root package name */
        public final AtomicBoolean f1939d = new AtomicBoolean();

        /* renamed from: a  reason: collision with root package name */
        public final x3.a f1936a = new x3.a();

        public C0031b(a aVar) {
            c cVar;
            c cVar2;
            this.f1937b = aVar;
            if (aVar.f1933c.f4682b) {
                cVar2 = b.f1928f;
            } else {
                while (true) {
                    if (!aVar.f1932b.isEmpty()) {
                        cVar = aVar.f1932b.poll();
                        if (cVar != null) {
                            break;
                        }
                    } else {
                        cVar = new c(aVar.f1935f);
                        aVar.f1933c.c(cVar);
                        break;
                    }
                }
                cVar2 = cVar;
            }
            this.f1938c = cVar2;
        }

        @Override // v3.i.b
        public final x3.b a(Runnable runnable, long j6, TimeUnit timeUnit) {
            if (this.f1936a.f4682b) {
                return a4.c.INSTANCE;
            }
            return this.f1938c.c(runnable, j6, timeUnit, this.f1936a);
        }

        @Override // x3.b
        public final void g() {
            if (this.f1939d.compareAndSet(false, true)) {
                this.f1936a.g();
                a aVar = this.f1937b;
                c cVar = this.f1938c;
                aVar.getClass();
                cVar.f1940c = System.nanoTime() + aVar.f1931a;
                aVar.f1932b.offer(cVar);
            }
        }
    }

    /* compiled from: IoScheduler.java */
    /* loaded from: classes.dex */
    public static final class c extends d {

        /* renamed from: c  reason: collision with root package name */
        public long f1940c;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f1940c = 0L;
        }
    }

    static {
        c cVar = new c(new e("RxCachedThreadSchedulerShutdown"));
        f1928f = cVar;
        cVar.g();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        e eVar = new e(max, "RxCachedThreadScheduler", false);
        f1925b = eVar;
        f1926c = new e(max, "RxCachedWorkerPoolEvictor", false);
        a aVar = new a(0L, null, eVar);
        f1929g = aVar;
        aVar.f1933c.g();
        ScheduledFuture scheduledFuture = aVar.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.f1934d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public b() {
        boolean z5;
        e eVar = f1925b;
        a aVar = f1929g;
        AtomicReference<a> atomicReference = new AtomicReference<>(aVar);
        this.f1930a = atomicReference;
        a aVar2 = new a(f1927d, e, eVar);
        while (true) {
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                z5 = true;
                break;
            } else if (atomicReference.get() != aVar) {
                z5 = false;
                break;
            }
        }
        if (!z5) {
            aVar2.f1933c.g();
            ScheduledFuture scheduledFuture = aVar2.e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = aVar2.f1934d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    @Override // v3.i
    public final i.b a() {
        return new C0031b(this.f1930a.get());
    }
}
