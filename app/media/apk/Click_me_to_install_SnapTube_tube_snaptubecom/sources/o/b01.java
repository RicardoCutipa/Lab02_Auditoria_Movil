package o;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import o.iu6;
/* loaded from: classes5.dex */
public final class b01 extends iu6 {
    public static final b d;
    public static final RxThreadFactory e;
    public static final int f = e(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());
    public static final c g;
    public final ThreadFactory b;
    public final AtomicReference c;

    /* loaded from: classes5.dex */
    public static final class a extends iu6.c {
        public final o34 a;
        public final rz0 b;
        public final o34 c;
        public final c d;
        public volatile boolean e;

        public a(c cVar) {
            this.d = cVar;
            o34 o34Var = new o34();
            this.a = o34Var;
            rz0 rz0Var = new rz0();
            this.b = rz0Var;
            o34 o34Var2 = new o34();
            this.c = o34Var2;
            o34Var2.c(o34Var);
            o34Var2.c(rz0Var);
        }

        @Override // o.iu6.c
        public co1 b(Runnable runnable) {
            if (this.e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.d.e(runnable, 0L, TimeUnit.MILLISECONDS, this.a);
        }

        @Override // o.iu6.c
        public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.d.e(runnable, j, timeUnit, this.b);
        }

        @Override // o.co1
        public void dispose() {
            if (!this.e) {
                this.e = true;
                this.c.dispose();
            }
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.e;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public final int a;
        public final c[] b;
        public long c;

        public b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.a;
            if (i == 0) {
                return b01.g;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % i)];
        }

        public void b() {
            for (c cVar : this.b) {
                cVar.dispose();
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends io.reactivex.internal.schedulers.a {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        g = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        e = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        d = bVar;
        bVar.b();
    }

    public b01() {
        this(e);
    }

    public static int e(int i, int i2) {
        if (i2 > 0 && i2 <= i) {
            return i2;
        }
        return i;
    }

    @Override // o.iu6
    public iu6.c a() {
        return new a(((b) this.c.get()).a());
    }

    @Override // o.iu6
    public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
        return ((b) this.c.get()).a().f(runnable, j, timeUnit);
    }

    @Override // o.iu6
    public co1 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return ((b) this.c.get()).a().g(runnable, j, j2, timeUnit);
    }

    public void f() {
        b bVar = new b(f, this.b);
        if (!f24.a(this.c, d, bVar)) {
            bVar.b();
        }
    }

    public b01(ThreadFactory threadFactory) {
        this.b = threadFactory;
        this.c = new AtomicReference(d);
        f();
    }
}
