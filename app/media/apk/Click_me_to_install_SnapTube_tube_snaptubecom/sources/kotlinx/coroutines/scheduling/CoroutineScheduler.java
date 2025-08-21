package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.random.Random;
import o.bz7;
import o.ce1;
import o.cr3;
import o.dd8;
import o.hj6;
import o.hx7;
import o.n59;
import o.nf1;
import o.nx7;
import o.ny2;
import o.q1;
import o.r1;
import o.tb6;
import o.tx7;
import o.vt7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    @NotNull
    private volatile /* synthetic */ int _isTerminated;
    public final int a;
    public final int b;
    public final long c;
    @NotNull
    volatile /* synthetic */ long controlState;
    public final String d;
    public final ny2 e;
    public final ny2 f;
    public final hj6 g;
    @NotNull
    private volatile /* synthetic */ long parkedWorkersStack;
    public static final a h = new a(null);
    public static final vt7 l = new vt7("NOT_IN_STACK");
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
    public static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
    public static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            iArr[WorkerState.PARKING.ordinal()] = 1;
            iArr[WorkerState.BLOCKING.ordinal()] = 2;
            iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            iArr[WorkerState.DORMANT.ordinal()] = 4;
            iArr[WorkerState.TERMINATED.ordinal()] = 5;
            a = iArr;
        }
    }

    public CoroutineScheduler(int i2, int i3, long j2, String str) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 >= 1) {
            if (i3 >= i2) {
                if (i3 <= 2097150) {
                    if (j2 > 0) {
                        this.e = new ny2();
                        this.f = new ny2();
                        this.parkedWorkersStack = 0L;
                        this.g = new hj6(i2 + 1);
                        this.controlState = i2 << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i3 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i3 + " should be greater than or equals to core pool size " + i2).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i2 + " should be at least 1").toString());
    }

    public static /* synthetic */ boolean Y(CoroutineScheduler coroutineScheduler, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = coroutineScheduler.controlState;
        }
        return coroutineScheduler.U(j2);
    }

    public static /* synthetic */ void k(CoroutineScheduler coroutineScheduler, Runnable runnable, nx7 nx7Var, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            nx7Var = bz7.f;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        coroutineScheduler.g(runnable, nx7Var, z);
    }

    public final boolean U(long j2) {
        if (tb6.c(((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21)), 0) < this.a) {
            int b2 = b();
            if (b2 == 1 && this.a > 1) {
                b();
            }
            if (b2 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean Z() {
        c m;
        do {
            m = m();
            if (m == null) {
                return false;
            }
        } while (!c.h.compareAndSet(m, -1, 0));
        LockSupport.unpark(m);
        return true;
    }

    public final boolean a(hx7 hx7Var) {
        if (hx7Var.b.b() == 1) {
            return this.f.a(hx7Var);
        }
        return this.e.a(hx7Var);
    }

    public final int b() {
        synchronized (this.g) {
            if (isTerminated()) {
                return -1;
            }
            long j2 = this.controlState;
            int i2 = (int) (j2 & 2097151);
            int c2 = tb6.c(i2 - ((int) ((j2 & 4398044413952L) >> 21)), 0);
            if (c2 >= this.a) {
                return 0;
            }
            if (i2 >= this.b) {
                return 0;
            }
            int i3 = ((int) (this.controlState & 2097151)) + 1;
            if (i3 > 0 && this.g.b(i3) == null) {
                c cVar = new c(this, i3);
                this.g.c(i3, cVar);
                if (i3 == ((int) (2097151 & j.incrementAndGet(this)))) {
                    cVar.start();
                    return c2 + 1;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        v(10000L);
    }

    public final hx7 d(Runnable runnable, nx7 nx7Var) {
        long a2 = bz7.e.a();
        if (runnable instanceof hx7) {
            hx7 hx7Var = (hx7) runnable;
            hx7Var.a = a2;
            hx7Var.b = nx7Var;
            return hx7Var;
        }
        return new tx7(runnable, a2, nx7Var);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        k(this, runnable, null, false, 6, null);
    }

    public final c f() {
        c cVar;
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof c) {
            cVar = (c) currentThread;
        } else {
            cVar = null;
        }
        if (cVar == null || !cr3.a(CoroutineScheduler.this, this)) {
            return null;
        }
        return cVar;
    }

    public final void g(Runnable runnable, nx7 nx7Var, boolean z) {
        boolean z2;
        q1 a2 = r1.a();
        if (a2 != null) {
            a2.d();
        }
        hx7 d = d(runnable, nx7Var);
        c f = f();
        hx7 y = y(f, d, z);
        if (y != null && !a(y)) {
            throw new RejectedExecutionException(this.d + " was terminated");
        }
        if (z && f != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (d.b.b() == 0) {
            if (z2) {
                return;
            }
            x();
            return;
        }
        w(z2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final int l(c cVar) {
        Object h2 = cVar.h();
        while (h2 != l) {
            if (h2 == null) {
                return 0;
            }
            c cVar2 = (c) h2;
            int g = cVar2.g();
            if (g != 0) {
                return g;
            }
            h2 = cVar2.h();
        }
        return -1;
    }

    public final c m() {
        while (true) {
            long j2 = this.parkedWorkersStack;
            c cVar = (c) this.g.b((int) (2097151 & j2));
            if (cVar == null) {
                return null;
            }
            long j3 = (2097152 + j2) & (-2097152);
            int l2 = l(cVar);
            if (l2 >= 0 && i.compareAndSet(this, j2, l2 | j3)) {
                cVar.p(l);
                return cVar;
            }
        }
    }

    public final boolean r(c cVar) {
        long j2;
        int g;
        if (cVar.h() != l) {
            return false;
        }
        do {
            j2 = this.parkedWorkersStack;
            g = cVar.g();
            cVar.p(this.g.b((int) (2097151 & j2)));
        } while (!i.compareAndSet(this, j2, ((2097152 + j2) & (-2097152)) | g));
        return true;
    }

    public final void t(c cVar, int i2, int i3) {
        while (true) {
            long j2 = this.parkedWorkersStack;
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    i4 = l(cVar);
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0 && i.compareAndSet(this, j2, j3 | i4)) {
                return;
            }
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int a2 = this.g.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < a2; i7++) {
            c cVar = (c) this.g.b(i7);
            if (cVar != null) {
                int f = cVar.a.f();
                int i8 = b.a[cVar.b.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 != 4) {
                                if (i8 == 5) {
                                    i6++;
                                }
                            } else {
                                i5++;
                                if (f > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(f);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i2++;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f);
                            sb2.append('c');
                            arrayList.add(sb2.toString());
                        }
                    } else {
                        i3++;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(f);
                        sb3.append('b');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    i4++;
                }
            }
        }
        long j2 = this.controlState;
        return this.d + '@' + ce1.b(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final void u(hx7 hx7Var) {
        try {
            hx7Var.run();
        } catch (Throwable th) {
            try {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                q1 a2 = r1.a();
                if (a2 == null) {
                }
            } finally {
                q1 a3 = r1.a();
                if (a3 != null) {
                    a3.e();
                }
            }
        }
    }

    public final void v(long j2) {
        int i2;
        hx7 hx7Var;
        if (!k.compareAndSet(this, 0, 1)) {
            return;
        }
        c f = f();
        synchronized (this.g) {
            i2 = (int) (this.controlState & 2097151);
        }
        if (1 <= i2) {
            int i3 = 1;
            while (true) {
                Object b2 = this.g.b(i3);
                cr3.c(b2);
                c cVar = (c) b2;
                if (cVar != f) {
                    while (cVar.isAlive()) {
                        LockSupport.unpark(cVar);
                        cVar.join(j2);
                    }
                    cVar.a.g(this.f);
                }
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        this.f.b();
        this.e.b();
        while (true) {
            if (f != null) {
                hx7Var = f.f(true);
                if (hx7Var != null) {
                    continue;
                    u(hx7Var);
                }
            }
            hx7Var = (hx7) this.e.d();
            if (hx7Var == null && (hx7Var = (hx7) this.f.d()) == null) {
                break;
            }
            u(hx7Var);
        }
        if (f != null) {
            f.s(WorkerState.TERMINATED);
        }
        this.parkedWorkersStack = 0L;
        this.controlState = 0L;
    }

    public final void w(boolean z) {
        long addAndGet = j.addAndGet(this, 2097152L);
        if (z || Z() || U(addAndGet)) {
            return;
        }
        Z();
    }

    public final void x() {
        if (Z() || Y(this, 0L, 1, null)) {
            return;
        }
        Z();
    }

    public final hx7 y(c cVar, hx7 hx7Var, boolean z) {
        if (cVar == null) {
            return hx7Var;
        }
        if (cVar.b == WorkerState.TERMINATED) {
            return hx7Var;
        }
        if (hx7Var.b.b() == 0 && cVar.b == WorkerState.BLOCKING) {
            return hx7Var;
        }
        cVar.f = true;
        return cVar.a.a(hx7Var, z);
    }

    /* loaded from: classes5.dex */
    public final class c extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");
        public final n59 a;
        public WorkerState b;
        public long c;
        public long d;
        public int e;
        public boolean f;
        private volatile int indexInArray;
        @Nullable
        private volatile Object nextParkedWorker;
        @NotNull
        volatile /* synthetic */ int workerCtl;

        public c() {
            this.a = new n59();
            this.b = WorkerState.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = CoroutineScheduler.l;
            this.e = Random.Default.nextInt();
        }

        public final void b(int i) {
            if (i == 0) {
                return;
            }
            CoroutineScheduler.j.addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.b != WorkerState.TERMINATED) {
                this.b = WorkerState.DORMANT;
            }
        }

        public final void c(int i) {
            if (i != 0 && s(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.x();
            }
        }

        public final void d(hx7 hx7Var) {
            int b = hx7Var.b.b();
            i(b);
            c(b);
            CoroutineScheduler.this.u(hx7Var);
            b(b);
        }

        public final hx7 e(boolean z) {
            boolean z2;
            hx7 m;
            hx7 m2;
            if (z) {
                if (k(CoroutineScheduler.this.a * 2) == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (m2 = m()) != null) {
                    return m2;
                }
                hx7 h2 = this.a.h();
                if (h2 != null) {
                    return h2;
                }
                if (!z2 && (m = m()) != null) {
                    return m;
                }
            } else {
                hx7 m3 = m();
                if (m3 != null) {
                    return m3;
                }
            }
            return t(false);
        }

        public final hx7 f(boolean z) {
            hx7 hx7Var;
            if (q()) {
                return e(z);
            }
            if (z) {
                hx7Var = this.a.h();
                if (hx7Var == null) {
                    hx7Var = (hx7) CoroutineScheduler.this.f.d();
                }
            } else {
                hx7Var = (hx7) CoroutineScheduler.this.f.d();
            }
            if (hx7Var == null) {
                return t(true);
            }
            return hx7Var;
        }

        public final int g() {
            return this.indexInArray;
        }

        public final Object h() {
            return this.nextParkedWorker;
        }

        public final void i(int i) {
            this.c = 0L;
            if (this.b == WorkerState.PARKING) {
                this.b = WorkerState.BLOCKING;
            }
        }

        public final boolean j() {
            if (this.nextParkedWorker != CoroutineScheduler.l) {
                return true;
            }
            return false;
        }

        public final int k(int i) {
            int i2 = this.e;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.e = i5;
            int i6 = i - 1;
            if ((i6 & i) == 0) {
                return i5 & i6;
            }
            return (i5 & Integer.MAX_VALUE) % i;
        }

        public final void l() {
            if (this.c == 0) {
                this.c = System.nanoTime() + CoroutineScheduler.this.c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.c);
            if (System.nanoTime() - this.c >= 0) {
                this.c = 0L;
                u();
            }
        }

        public final hx7 m() {
            if (k(2) == 0) {
                hx7 hx7Var = (hx7) CoroutineScheduler.this.e.d();
                if (hx7Var != null) {
                    return hx7Var;
                }
                return (hx7) CoroutineScheduler.this.f.d();
            }
            hx7 hx7Var2 = (hx7) CoroutineScheduler.this.f.d();
            if (hx7Var2 != null) {
                return hx7Var2;
            }
            return (hx7) CoroutineScheduler.this.e.d();
        }

        public final void n() {
            loop0: while (true) {
                boolean z = false;
                while (!CoroutineScheduler.this.isTerminated() && this.b != WorkerState.TERMINATED) {
                    hx7 f = f(this.f);
                    if (f != null) {
                        this.d = 0L;
                        d(f);
                    } else {
                        this.f = false;
                        if (this.d != 0) {
                            if (!z) {
                                z = true;
                            } else {
                                s(WorkerState.PARKING);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.d);
                                this.d = 0L;
                            }
                        } else {
                            r();
                        }
                    }
                }
            }
            s(WorkerState.TERMINATED);
        }

        public final void o(int i) {
            String valueOf;
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.d);
            sb.append("-worker-");
            if (i == 0) {
                valueOf = "TERMINATED";
            } else {
                valueOf = String.valueOf(i);
            }
            sb.append(valueOf);
            this.indexInArray = i;
        }

        public final void p(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean q() {
            long j;
            if (this.b == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            do {
                j = coroutineScheduler.controlState;
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.j.compareAndSet(coroutineScheduler, j, j - 4398046511104L));
            this.b = WorkerState.CPU_ACQUIRED;
            return true;
        }

        public final void r() {
            if (!j()) {
                CoroutineScheduler.this.r(this);
                return;
            }
            this.workerCtl = -1;
            while (j() && this.workerCtl == -1 && !CoroutineScheduler.this.isTerminated() && this.b != WorkerState.TERMINATED) {
                s(WorkerState.PARKING);
                Thread.interrupted();
                l();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n();
        }

        public final boolean s(WorkerState workerState) {
            boolean z;
            WorkerState workerState2 = this.b;
            if (workerState2 == WorkerState.CPU_ACQUIRED) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                CoroutineScheduler.j.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.b = workerState;
            }
            return z;
        }

        public final hx7 t(boolean z) {
            long l;
            int i = (int) (CoroutineScheduler.this.controlState & 2097151);
            if (i < 2) {
                return null;
            }
            int k = k(i);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long j = Long.MAX_VALUE;
            for (int i2 = 0; i2 < i; i2++) {
                k++;
                if (k > i) {
                    k = 1;
                }
                c cVar = (c) coroutineScheduler.g.b(k);
                if (cVar != null && cVar != this) {
                    if (z) {
                        l = this.a.k(cVar.a);
                    } else {
                        l = this.a.l(cVar.a);
                    }
                    if (l == -1) {
                        return this.a.h();
                    }
                    if (l > 0) {
                        j = Math.min(j, l);
                    }
                }
            }
            if (j == Long.MAX_VALUE) {
                j = 0;
            }
            this.d = j;
            return null;
        }

        public final void u() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.g) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (coroutineScheduler.controlState & 2097151)) <= coroutineScheduler.a) {
                        return;
                    }
                    if (!h.compareAndSet(this, -1, 1)) {
                        return;
                    }
                    int i = this.indexInArray;
                    o(0);
                    coroutineScheduler.t(this, i, 0);
                    int andDecrement = (int) (CoroutineScheduler.j.getAndDecrement(coroutineScheduler) & 2097151);
                    if (andDecrement != i) {
                        Object b = coroutineScheduler.g.b(andDecrement);
                        cr3.c(b);
                        c cVar = (c) b;
                        coroutineScheduler.g.c(i, cVar);
                        cVar.o(i);
                        coroutineScheduler.t(cVar, andDecrement, i);
                    }
                    coroutineScheduler.g.c(andDecrement, null);
                    dd8 dd8Var = dd8.a;
                    this.b = WorkerState.TERMINATED;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public c(CoroutineScheduler coroutineScheduler, int i) {
            this();
            o(i);
        }
    }
}
