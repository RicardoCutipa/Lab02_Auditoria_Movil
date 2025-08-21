package i4;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import v3.i;
/* compiled from: TrampolineScheduler.java */
/* loaded from: classes.dex */
public final class j extends v3.i {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f1965a = 0;

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f1966a;

        /* renamed from: b  reason: collision with root package name */
        public final c f1967b;

        /* renamed from: c  reason: collision with root package name */
        public final long f1968c;

        public a(Runnable runnable, c cVar, long j6) {
            this.f1966a = runnable;
            this.f1967b = cVar;
            this.f1968c = j6;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f1967b.f1976d) {
                c cVar = this.f1967b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                cVar.getClass();
                long convert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
                long j6 = this.f1968c;
                if (j6 > convert) {
                    try {
                        Thread.sleep(j6 - convert);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        m4.a.b(e);
                        return;
                    }
                }
                if (!this.f1967b.f1976d) {
                    this.f1966a.run();
                }
            }
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f1969a;

        /* renamed from: b  reason: collision with root package name */
        public final long f1970b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1971c;

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f1972d;

        public b(Runnable runnable, Long l6, int i6) {
            this.f1969a = runnable;
            this.f1970b = l6.longValue();
            this.f1971c = i6;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            int i6;
            b bVar2 = bVar;
            int i7 = 0;
            int i8 = (this.f1970b > bVar2.f1970b ? 1 : (this.f1970b == bVar2.f1970b ? 0 : -1));
            if (i8 < 0) {
                i6 = -1;
            } else if (i8 > 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (i6 == 0) {
                int i9 = this.f1971c;
                int i10 = bVar2.f1971c;
                if (i9 < i10) {
                    i7 = -1;
                } else if (i9 > i10) {
                    i7 = 1;
                }
                return i7;
            }
            return i6;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes.dex */
    public static final class c extends i.b {

        /* renamed from: a  reason: collision with root package name */
        public final PriorityBlockingQueue<b> f1973a = new PriorityBlockingQueue<>();

        /* renamed from: b  reason: collision with root package name */
        public final AtomicInteger f1974b = new AtomicInteger();

        /* renamed from: c  reason: collision with root package name */
        public final AtomicInteger f1975c = new AtomicInteger();

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f1976d;

        /* compiled from: TrampolineScheduler.java */
        /* loaded from: classes.dex */
        public final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final b f1977a;

            public a(b bVar) {
                this.f1977a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f1977a.f1972d = true;
                c.this.f1973a.remove(this.f1977a);
            }
        }

        @Override // v3.i.b
        public final x3.b a(Runnable runnable, long j6, TimeUnit timeUnit) {
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            long millis = timeUnit.toMillis(j6) + timeUnit2.convert(System.currentTimeMillis(), timeUnit2);
            return c(millis, new a(runnable, this, millis));
        }

        @Override // v3.i.b
        public final void b(Runnable runnable) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c(timeUnit.convert(System.currentTimeMillis(), timeUnit), runnable);
        }

        public final x3.b c(long j6, Runnable runnable) {
            a4.c cVar = a4.c.INSTANCE;
            if (this.f1976d) {
                return cVar;
            }
            b bVar = new b(runnable, Long.valueOf(j6), this.f1975c.incrementAndGet());
            this.f1973a.add(bVar);
            if (this.f1974b.getAndIncrement() == 0) {
                int i6 = 1;
                while (!this.f1976d) {
                    b poll = this.f1973a.poll();
                    if (poll == null) {
                        i6 = this.f1974b.addAndGet(-i6);
                        if (i6 == 0) {
                            return cVar;
                        }
                    } else if (!poll.f1972d) {
                        poll.f1969a.run();
                    }
                }
                this.f1973a.clear();
                return cVar;
            }
            return new x3.c(new a(bVar));
        }

        @Override // x3.b
        public final void g() {
            this.f1976d = true;
        }
    }

    static {
        new j();
    }

    @Override // v3.i
    public final i.b a() {
        return new c();
    }

    @Override // v3.i
    public final x3.b b(Runnable runnable) {
        runnable.run();
        return a4.c.INSTANCE;
    }

    @Override // v3.i
    public final x3.b c(Runnable runnable, long j6, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j6);
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            m4.a.b(e);
        }
        return a4.c.INSTANCE;
    }
}
