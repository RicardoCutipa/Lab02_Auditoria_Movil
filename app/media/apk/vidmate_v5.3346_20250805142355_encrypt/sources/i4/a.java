package i4;

import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v3.i;
/* compiled from: ComputationScheduler.java */
/* loaded from: classes.dex */
public final class a extends v3.i {

    /* renamed from: b  reason: collision with root package name */
    public static final b f1914b;

    /* renamed from: c  reason: collision with root package name */
    public static final e f1915c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f1916d;
    public static final c e;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference<b> f1917a;

    /* compiled from: ComputationScheduler.java */
    /* renamed from: i4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0030a extends i.b {

        /* renamed from: a  reason: collision with root package name */
        public final a4.d f1918a;

        /* renamed from: b  reason: collision with root package name */
        public final x3.a f1919b;

        /* renamed from: c  reason: collision with root package name */
        public final a4.d f1920c;

        /* renamed from: d  reason: collision with root package name */
        public final c f1921d;
        public volatile boolean e;

        public C0030a(c cVar) {
            this.f1921d = cVar;
            a4.d dVar = new a4.d();
            this.f1918a = dVar;
            x3.a aVar = new x3.a();
            this.f1919b = aVar;
            a4.d dVar2 = new a4.d();
            this.f1920c = dVar2;
            dVar2.c(dVar);
            dVar2.c(aVar);
        }

        @Override // v3.i.b
        public final x3.b a(Runnable runnable, long j6, TimeUnit timeUnit) {
            if (this.e) {
                return a4.c.INSTANCE;
            }
            return this.f1921d.c(runnable, j6, timeUnit, this.f1919b);
        }

        @Override // v3.i.b
        public final void b(Runnable runnable) {
            if (this.e) {
                return;
            }
            this.f1921d.c(runnable, 0L, TimeUnit.MILLISECONDS, this.f1918a);
        }

        @Override // x3.b
        public final void g() {
            if (!this.e) {
                this.e = true;
                this.f1920c.g();
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f1922a;

        /* renamed from: b  reason: collision with root package name */
        public final c[] f1923b;

        /* renamed from: c  reason: collision with root package name */
        public long f1924c;

        public b(int i6, ThreadFactory threadFactory) {
            this.f1922a = i6;
            this.f1923b = new c[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                this.f1923b[i7] = new c(threadFactory);
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes.dex */
    public static final class c extends d {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        f1916d = availableProcessors;
        c cVar = new c(new e("RxComputationShutdown"));
        e = cVar;
        cVar.g();
        e eVar = new e(Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), "RxComputationThreadPool", true);
        f1915c = eVar;
        b bVar = new b(0, eVar);
        f1914b = bVar;
        for (c cVar2 : bVar.f1923b) {
            cVar2.g();
        }
    }

    public a() {
        int i6;
        boolean z5;
        e eVar = f1915c;
        b bVar = f1914b;
        AtomicReference<b> atomicReference = new AtomicReference<>(bVar);
        this.f1917a = atomicReference;
        b bVar2 = new b(f1916d, eVar);
        while (true) {
            if (atomicReference.compareAndSet(bVar, bVar2)) {
                z5 = true;
                break;
            } else if (atomicReference.get() != bVar) {
                z5 = false;
                break;
            }
        }
        if (!z5) {
            for (c cVar : bVar2.f1923b) {
                cVar.g();
            }
        }
    }

    @Override // v3.i
    public final i.b a() {
        c cVar;
        b bVar = this.f1917a.get();
        int i6 = bVar.f1922a;
        if (i6 == 0) {
            cVar = e;
        } else {
            c[] cVarArr = bVar.f1923b;
            long j6 = bVar.f1924c;
            bVar.f1924c = 1 + j6;
            cVar = cVarArr[(int) (j6 % i6)];
        }
        return new C0030a(cVar);
    }

    @Override // v3.i
    public final x3.b c(Runnable runnable, long j6, TimeUnit timeUnit) {
        c cVar;
        Future<?> schedule;
        b bVar = this.f1917a.get();
        int i6 = bVar.f1922a;
        if (i6 == 0) {
            cVar = e;
        } else {
            c[] cVarArr = bVar.f1923b;
            long j7 = bVar.f1924c;
            bVar.f1924c = 1 + j7;
            cVar = cVarArr[(int) (j7 % i6)];
        }
        cVar.getClass();
        f fVar = new f(runnable);
        try {
            if (j6 <= 0) {
                schedule = cVar.f1943a.submit(fVar);
            } else {
                schedule = cVar.f1943a.schedule(fVar, j6, timeUnit);
            }
            fVar.a(schedule);
            return fVar;
        } catch (RejectedExecutionException e6) {
            m4.a.b(e6);
            return a4.c.INSTANCE;
        }
    }
}
