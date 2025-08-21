package o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
public final class yy7 {
    public static final b h = new b(null);
    public static final yy7 i = new yy7(new c(si8.N(cr3.o(si8.i, " TaskRunner"), true)));
    public static final Logger j;
    public final a a;
    public int b;
    public boolean c;
    public long d;
    public final List e;
    public final List f;
    public final Runnable g;

    /* loaded from: classes5.dex */
    public interface a {
        void a(yy7 yy7Var);

        void b(yy7 yy7Var, long j);

        void execute(Runnable runnable);

        long nanoTime();
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final Logger a() {
            return yy7.j;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements a {
        public final ThreadPoolExecutor a;

        public c(ThreadFactory threadFactory) {
            cr3.f(threadFactory, "threadFactory");
            this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // o.yy7.a
        public void a(yy7 yy7Var) {
            cr3.f(yy7Var, "taskRunner");
            yy7Var.notify();
        }

        @Override // o.yy7.a
        public void b(yy7 yy7Var, long j) {
            cr3.f(yy7Var, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                yy7Var.wait(j2, (int) j3);
            }
        }

        @Override // o.yy7.a
        public void execute(Runnable runnable) {
            cr3.f(runnable, "runnable");
            this.a.execute(runnable);
        }

        @Override // o.yy7.a
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    /* loaded from: classes5.dex */
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ix7 d;
            long j;
            while (true) {
                yy7 yy7Var = yy7.this;
                synchronized (yy7Var) {
                    d = yy7Var.d();
                }
                if (d == null) {
                    return;
                }
                ty7 d2 = d.d();
                cr3.c(d2);
                yy7 yy7Var2 = yy7.this;
                boolean isLoggable = yy7.h.a().isLoggable(Level.FINE);
                if (isLoggable) {
                    j = d2.h().g().nanoTime();
                    xx7.c(d, d2, "starting");
                } else {
                    j = -1;
                }
                try {
                    yy7Var2.j(d);
                    dd8 dd8Var = dd8.a;
                    if (isLoggable) {
                        xx7.c(d, d2, cr3.o("finished run in ", xx7.b(d2.h().g().nanoTime() - j)));
                    }
                } catch (Throwable th) {
                    if (isLoggable) {
                        xx7.c(d, d2, cr3.o("failed a run in ", xx7.b(d2.h().g().nanoTime() - j)));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(yy7.class.getName());
        cr3.e(logger, "getLogger(TaskRunner::class.java.name)");
        j = logger;
    }

    public yy7(a aVar) {
        cr3.f(aVar, "backend");
        this.a = aVar;
        this.b = 10000;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new d();
    }

    public final void c(ix7 ix7Var, long j2) {
        if (si8.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        ty7 d2 = ix7Var.d();
        cr3.c(d2);
        if (d2.c() == ix7Var) {
            boolean d3 = d2.d();
            d2.m(false);
            d2.l(null);
            this.e.remove(d2);
            if (j2 != -1 && !d3 && !d2.g()) {
                d2.k(ix7Var, j2, true);
            }
            if (!d2.e().isEmpty()) {
                this.f.add(d2);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final ix7 d() {
        boolean z;
        if (si8.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        while (!this.f.isEmpty()) {
            long nanoTime = this.a.nanoTime();
            Iterator it2 = this.f.iterator();
            long j2 = Long.MAX_VALUE;
            ix7 ix7Var = null;
            while (true) {
                if (it2.hasNext()) {
                    ix7 ix7Var2 = (ix7) ((ty7) it2.next()).e().get(0);
                    long max = Math.max(0L, ix7Var2.c() - nanoTime);
                    if (max > 0) {
                        j2 = Math.min(max, j2);
                    } else if (ix7Var != null) {
                        z = true;
                        break;
                    } else {
                        ix7Var = ix7Var2;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (ix7Var != null) {
                e(ix7Var);
                if (z || (!this.c && (!this.f.isEmpty()))) {
                    this.a.execute(this.g);
                }
                return ix7Var;
            } else if (this.c) {
                if (j2 < this.d - nanoTime) {
                    this.a.a(this);
                }
                return null;
            } else {
                this.c = true;
                this.d = nanoTime + j2;
                try {
                    try {
                        this.a.b(this, j2);
                    } catch (InterruptedException unused) {
                        f();
                    }
                } finally {
                    this.c = false;
                }
            }
        }
        return null;
    }

    public final void e(ix7 ix7Var) {
        if (si8.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        ix7Var.g(-1L);
        ty7 d2 = ix7Var.d();
        cr3.c(d2);
        d2.e().remove(ix7Var);
        this.f.remove(d2);
        d2.l(ix7Var);
        this.e.add(d2);
    }

    public final void f() {
        int size = this.e.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                ((ty7) this.e.get(size)).b();
                if (i2 < 0) {
                    break;
                }
                size = i2;
            }
        }
        int size2 = this.f.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i3 = size2 - 1;
            ty7 ty7Var = (ty7) this.f.get(size2);
            ty7Var.b();
            if (ty7Var.e().isEmpty()) {
                this.f.remove(size2);
            }
            if (i3 >= 0) {
                size2 = i3;
            } else {
                return;
            }
        }
    }

    public final a g() {
        return this.a;
    }

    public final void h(ty7 ty7Var) {
        cr3.f(ty7Var, "taskQueue");
        if (si8.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        if (ty7Var.c() == null) {
            if (!ty7Var.e().isEmpty()) {
                si8.c(this.f, ty7Var);
            } else {
                this.f.remove(ty7Var);
            }
        }
        if (this.c) {
            this.a.a(this);
        } else {
            this.a.execute(this.g);
        }
    }

    public final ty7 i() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new ty7(this, cr3.o("Q", Integer.valueOf(i2)));
    }

    public final void j(ix7 ix7Var) {
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        Thread.currentThread().getName();
        ix7Var.b();
        try {
            long f = ix7Var.f();
            synchronized (this) {
                c(ix7Var, f);
                dd8 dd8Var = dd8.a;
            }
        } catch (Throwable th) {
            synchronized (this) {
                c(ix7Var, -1L);
                dd8 dd8Var2 = dd8.a;
                throw th;
            }
        }
    }
}
