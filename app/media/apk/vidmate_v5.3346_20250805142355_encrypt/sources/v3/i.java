package v3;

import java.util.concurrent.TimeUnit;
/* compiled from: Scheduler.java */
/* loaded from: classes.dex */
public abstract class i {

    /* compiled from: Scheduler.java */
    /* loaded from: classes.dex */
    public static final class a implements x3.b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f4551a;

        /* renamed from: b  reason: collision with root package name */
        public final b f4552b;

        /* renamed from: c  reason: collision with root package name */
        public Thread f4553c;

        public a(Runnable runnable, b bVar) {
            this.f4551a = runnable;
            this.f4552b = bVar;
        }

        @Override // x3.b
        public final void g() {
            if (this.f4553c == Thread.currentThread()) {
                b bVar = this.f4552b;
                if (bVar instanceof i4.d) {
                    i4.d dVar = (i4.d) bVar;
                    if (!dVar.f1944b) {
                        dVar.f1944b = true;
                        dVar.f1943a.shutdown();
                        return;
                    }
                    return;
                }
            }
            this.f4552b.g();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f4553c = Thread.currentThread();
            try {
                this.f4551a.run();
            } finally {
                g();
                this.f4553c = null;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* loaded from: classes.dex */
    public static abstract class b implements x3.b {
        public abstract x3.b a(Runnable runnable, long j6, TimeUnit timeUnit);

        public void b(Runnable runnable) {
            a(runnable, 0L, TimeUnit.NANOSECONDS);
        }
    }

    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    public abstract b a();

    public x3.b b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public x3.b c(Runnable runnable, long j6, TimeUnit timeUnit) {
        b a6 = a();
        a aVar = new a(runnable, a6);
        a6.a(aVar, j6, timeUnit);
        return aVar;
    }
}
