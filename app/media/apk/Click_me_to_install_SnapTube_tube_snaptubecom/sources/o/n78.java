package o;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import o.iu6;
/* loaded from: classes5.dex */
public final class n78 extends iu6 {
    public static final n78 b = new n78();

    /* loaded from: classes5.dex */
    public static final class a implements Runnable {
        public final Runnable a;
        public final c b;
        public final long c;

        public a(Runnable runnable, c cVar, long j) {
            this.a = runnable;
            this.b = cVar;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.b.d) {
                long a = this.b.a(TimeUnit.MILLISECONDS);
                long j = this.c;
                if (j > a) {
                    try {
                        Thread.sleep(j - a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        bn6.p(e);
                        return;
                    }
                }
                if (!this.b.d) {
                    this.a.run();
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements Comparable {
        public final Runnable a;
        public final long b;
        public final int c;
        public volatile boolean d;

        public b(Runnable runnable, Long l, int i) {
            this.a = runnable;
            this.b = l.longValue();
            this.c = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(b bVar) {
            int b = sc5.b(this.b, bVar.b);
            if (b == 0) {
                return sc5.a(this.c, bVar.c);
            }
            return b;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends iu6.c implements co1 {
        public final PriorityBlockingQueue a = new PriorityBlockingQueue();
        public final AtomicInteger b = new AtomicInteger();
        public final AtomicInteger c = new AtomicInteger();
        public volatile boolean d;

        /* loaded from: classes5.dex */
        public final class a implements Runnable {
            public final b a;

            public a(b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d = true;
                c.this.a.remove(this.a);
            }
        }

        @Override // o.iu6.c
        public co1 b(Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // o.iu6.c
        public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
            long a2 = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return e(new a(runnable, this, a2), a2);
        }

        @Override // o.co1
        public void dispose() {
            this.d = true;
        }

        public co1 e(Runnable runnable, long j) {
            if (this.d) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.c.incrementAndGet());
            this.a.add(bVar);
            if (this.b.getAndIncrement() == 0) {
                int i = 1;
                while (!this.d) {
                    b bVar2 = (b) this.a.poll();
                    if (bVar2 == null) {
                        i = this.b.addAndGet(-i);
                        if (i == 0) {
                            return EmptyDisposable.INSTANCE;
                        }
                    } else if (!bVar2.d) {
                        bVar2.a.run();
                    }
                }
                this.a.clear();
                return EmptyDisposable.INSTANCE;
            }
            return io.reactivex.disposables.a.d(new a(bVar));
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.d;
        }
    }

    public static n78 e() {
        return b;
    }

    @Override // o.iu6
    public iu6.c a() {
        return new c();
    }

    @Override // o.iu6
    public co1 b(Runnable runnable) {
        bn6.r(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // o.iu6
    public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            bn6.r(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            bn6.p(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
