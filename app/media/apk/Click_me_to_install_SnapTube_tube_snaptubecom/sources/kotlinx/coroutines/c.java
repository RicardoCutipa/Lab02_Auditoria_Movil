package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import o.c18;
import o.cr3;
import o.d18;
import o.d52;
import o.dd8;
import o.f52;
import o.go1;
import o.i1;
import o.jh0;
import o.k55;
import o.mh0;
import o.q1;
import o.r1;
import o.tb6;
import o.vt7;
import o.wi1;
import o.x84;
import o.z08;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class c extends d52 implements wi1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_queue");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_delayed");
    @NotNull
    private volatile /* synthetic */ Object _queue = null;
    @NotNull
    private volatile /* synthetic */ Object _delayed = null;
    @NotNull
    private volatile /* synthetic */ int _isCompleted = 0;

    /* loaded from: classes5.dex */
    public final class a extends AbstractRunnableC0497c {
        public final jh0 c;

        public a(long j, jh0 jh0Var) {
            super(j);
            this.c = jh0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.B(c.this, dd8.a);
        }

        @Override // kotlinx.coroutines.c.AbstractRunnableC0497c
        public String toString() {
            return super.toString() + this.c;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends AbstractRunnableC0497c {
        public final Runnable c;

        public b(long j, Runnable runnable) {
            super(j);
            this.c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.run();
        }

        @Override // kotlinx.coroutines.c.AbstractRunnableC0497c
        public String toString() {
            return super.toString() + this.c;
        }
    }

    /* renamed from: kotlinx.coroutines.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static abstract class AbstractRunnableC0497c implements Runnable, Comparable, go1, d18 {
        @Nullable
        private volatile Object _heap;
        public long a;
        public int b = -1;

        public AbstractRunnableC0497c(long j) {
            this.a = j;
        }

        @Override // o.d18
        public c18 a() {
            Object obj = this._heap;
            if (obj instanceof c18) {
                return (c18) obj;
            }
            return null;
        }

        @Override // o.d18
        public void b(c18 c18Var) {
            vt7 vt7Var;
            Object obj = this._heap;
            vt7Var = f52.a;
            if (obj != vt7Var) {
                this._heap = c18Var;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // o.d18
        public int d() {
            return this.b;
        }

        @Override // o.go1
        public final synchronized void dispose() {
            vt7 vt7Var;
            d dVar;
            vt7 vt7Var2;
            try {
                Object obj = this._heap;
                vt7Var = f52.a;
                if (obj == vt7Var) {
                    return;
                }
                if (obj instanceof d) {
                    dVar = (d) obj;
                } else {
                    dVar = null;
                }
                if (dVar != null) {
                    dVar.g(this);
                }
                vt7Var2 = f52.a;
                this._heap = vt7Var2;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.lang.Comparable
        /* renamed from: f */
        public int compareTo(AbstractRunnableC0497c abstractRunnableC0497c) {
            int i = ((this.a - abstractRunnableC0497c.a) > 0L ? 1 : ((this.a - abstractRunnableC0497c.a) == 0L ? 0 : -1));
            if (i > 0) {
                return 1;
            }
            if (i < 0) {
                return -1;
            }
            return 0;
        }

        public final synchronized int g(long j, d dVar, c cVar) {
            vt7 vt7Var;
            Object obj = this._heap;
            vt7Var = f52.a;
            if (obj == vt7Var) {
                return 2;
            }
            synchronized (dVar) {
                AbstractRunnableC0497c abstractRunnableC0497c = (AbstractRunnableC0497c) dVar.b();
                if (cVar.a()) {
                    return 1;
                }
                if (abstractRunnableC0497c == null) {
                    dVar.b = j;
                } else {
                    long j2 = abstractRunnableC0497c.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - dVar.b > 0) {
                        dVar.b = j;
                    }
                }
                long j3 = this.a;
                long j4 = dVar.b;
                if (j3 - j4 < 0) {
                    this.a = j4;
                }
                dVar.a(this);
                return 0;
            }
        }

        public final boolean h(long j) {
            if (j - this.a >= 0) {
                return true;
            }
            return false;
        }

        @Override // o.d18
        public void setIndex(int i) {
            this.b = i;
        }

        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends c18 {
        public long b;

        public d(long j) {
            this.b = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._isCompleted;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0057  */
    @Override // o.c52
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long D0() {
        /*
            r9 = this;
            boolean r0 = r9.E0()
            r1 = 0
            if (r0 == 0) goto L9
            return r1
        L9:
            java.lang.Object r0 = r9._delayed
            kotlinx.coroutines.c$d r0 = (kotlinx.coroutines.c.d) r0
            if (r0 == 0) goto L4d
            boolean r3 = r0.d()
            if (r3 != 0) goto L4d
            o.q1 r3 = o.r1.a()
            if (r3 == 0) goto L20
            long r3 = r3.a()
            goto L24
        L20:
            long r3 = java.lang.System.nanoTime()
        L24:
            monitor-enter(r0)
            o.d18 r5 = r0.b()     // Catch: java.lang.Throwable -> L3c
            r6 = 0
            if (r5 != 0) goto L2e
            monitor-exit(r0)
            goto L46
        L2e:
            kotlinx.coroutines.c$c r5 = (kotlinx.coroutines.c.AbstractRunnableC0497c) r5     // Catch: java.lang.Throwable -> L3c
            boolean r7 = r5.h(r3)     // Catch: java.lang.Throwable -> L3c
            r8 = 0
            if (r7 == 0) goto L3e
            boolean r5 = r9.N0(r5)     // Catch: java.lang.Throwable -> L3c
            goto L3f
        L3c:
            r1 = move-exception
            goto L4b
        L3e:
            r5 = 0
        L3f:
            if (r5 == 0) goto L45
            o.d18 r6 = r0.h(r8)     // Catch: java.lang.Throwable -> L3c
        L45:
            monitor-exit(r0)
        L46:
            kotlinx.coroutines.c$c r6 = (kotlinx.coroutines.c.AbstractRunnableC0497c) r6
            if (r6 != 0) goto L24
            goto L4d
        L4b:
            monitor-exit(r0)
            throw r1
        L4d:
            java.lang.Runnable r0 = r9.L0()
            if (r0 == 0) goto L57
            r0.run()
            return r1
        L57:
            long r0 = r9.y0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.c.D0():long");
    }

    public final void K0() {
        vt7 vt7Var;
        vt7 vt7Var2;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                vt7Var = f52.b;
                if (i1.a(atomicReferenceFieldUpdater, this, null, vt7Var)) {
                    return;
                }
            } else if (!(obj instanceof x84)) {
                vt7Var2 = f52.b;
                if (obj == vt7Var2) {
                    return;
                }
                x84 x84Var = new x84(8, true);
                x84Var.a((Runnable) obj);
                if (i1.a(f, this, obj, x84Var)) {
                    return;
                }
            } else {
                ((x84) obj).d();
                return;
            }
        }
    }

    public final Runnable L0() {
        vt7 vt7Var;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof x84)) {
                vt7Var = f52.b;
                if (obj == vt7Var) {
                    return null;
                }
                if (i1.a(f, this, obj, null)) {
                    return (Runnable) obj;
                }
            } else {
                x84 x84Var = (x84) obj;
                Object j = x84Var.j();
                if (j != x84.h) {
                    return (Runnable) j;
                }
                i1.a(f, this, obj, x84Var.i());
            }
        }
    }

    public void M0(Runnable runnable) {
        if (N0(runnable)) {
            I0();
        } else {
            kotlinx.coroutines.b.h.M0(runnable);
        }
    }

    public final boolean N0(Runnable runnable) {
        vt7 vt7Var;
        while (true) {
            Object obj = this._queue;
            if (a()) {
                return false;
            }
            if (obj == null) {
                if (i1.a(f, this, null, runnable)) {
                    return true;
                }
            } else if (!(obj instanceof x84)) {
                vt7Var = f52.b;
                if (obj == vt7Var) {
                    return false;
                }
                x84 x84Var = new x84(8, true);
                x84Var.a((Runnable) obj);
                x84Var.a(runnable);
                if (i1.a(f, this, obj, x84Var)) {
                    return true;
                }
            } else {
                x84 x84Var2 = (x84) obj;
                int a2 = x84Var2.a(runnable);
                if (a2 == 0) {
                    return true;
                }
                if (a2 != 1) {
                    if (a2 == 2) {
                        return false;
                    }
                } else {
                    i1.a(f, this, obj, x84Var2.i());
                }
            }
        }
    }

    public boolean O0() {
        vt7 vt7Var;
        if (!C0()) {
            return false;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof x84)) {
                vt7Var = f52.b;
                if (obj != vt7Var) {
                    return false;
                }
            } else {
                return ((x84) obj).g();
            }
        }
        return true;
    }

    public final void P0() {
        long nanoTime;
        AbstractRunnableC0497c abstractRunnableC0497c;
        q1 a2 = r1.a();
        if (a2 != null) {
            nanoTime = a2.a();
        } else {
            nanoTime = System.nanoTime();
        }
        while (true) {
            d dVar = (d) this._delayed;
            if (dVar != null && (abstractRunnableC0497c = (AbstractRunnableC0497c) dVar.i()) != null) {
                H0(nanoTime, abstractRunnableC0497c);
            } else {
                return;
            }
        }
    }

    public final void Q0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void R0(long j, AbstractRunnableC0497c abstractRunnableC0497c) {
        int S0 = S0(j, abstractRunnableC0497c);
        if (S0 != 0) {
            if (S0 != 1) {
                if (S0 != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
            H0(j, abstractRunnableC0497c);
        } else if (V0(abstractRunnableC0497c)) {
            I0();
        }
    }

    public final int S0(long j, AbstractRunnableC0497c abstractRunnableC0497c) {
        if (a()) {
            return 1;
        }
        d dVar = (d) this._delayed;
        if (dVar == null) {
            i1.a(g, this, null, new d(j));
            Object obj = this._delayed;
            cr3.c(obj);
            dVar = (d) obj;
        }
        return abstractRunnableC0497c.g(j, dVar, this);
    }

    public final go1 T0(long j, Runnable runnable) {
        long nanoTime;
        long c = f52.c(j);
        if (c < 4611686018427387903L) {
            q1 a2 = r1.a();
            if (a2 != null) {
                nanoTime = a2.a();
            } else {
                nanoTime = System.nanoTime();
            }
            b bVar = new b(c + nanoTime, runnable);
            R0(nanoTime, bVar);
            return bVar;
        }
        return k55.a;
    }

    public final void U0(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    public final boolean V0(AbstractRunnableC0497c abstractRunnableC0497c) {
        AbstractRunnableC0497c abstractRunnableC0497c2;
        d dVar = (d) this._delayed;
        if (dVar != null) {
            abstractRunnableC0497c2 = (AbstractRunnableC0497c) dVar.e();
        } else {
            abstractRunnableC0497c2 = null;
        }
        if (abstractRunnableC0497c2 == abstractRunnableC0497c) {
            return true;
        }
        return false;
    }

    @Override // o.wi1
    public void Z(long j, jh0 jh0Var) {
        long nanoTime;
        long c = f52.c(j);
        if (c < 4611686018427387903L) {
            q1 a2 = r1.a();
            if (a2 != null) {
                nanoTime = a2.a();
            } else {
                nanoTime = System.nanoTime();
            }
            a aVar = new a(c + nanoTime, jh0Var);
            R0(nanoTime, aVar);
            mh0.a(jh0Var, aVar);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void e0(CoroutineContext coroutineContext, Runnable runnable) {
        M0(runnable);
    }

    public go1 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return wi1.a.a(this, j, runnable, coroutineContext);
    }

    @Override // o.c52
    public void shutdown() {
        z08.a.c();
        U0(true);
        K0();
        do {
        } while (D0() <= 0);
        P0();
    }

    @Override // o.c52
    public long y0() {
        AbstractRunnableC0497c abstractRunnableC0497c;
        long nanoTime;
        vt7 vt7Var;
        if (super.y0() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof x84)) {
                vt7Var = f52.b;
                if (obj != vt7Var) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            } else if (!((x84) obj).g()) {
                return 0L;
            }
        }
        d dVar = (d) this._delayed;
        if (dVar == null || (abstractRunnableC0497c = (AbstractRunnableC0497c) dVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j = abstractRunnableC0497c.a;
        q1 a2 = r1.a();
        if (a2 != null) {
            nanoTime = a2.a();
        } else {
            nanoTime = System.nanoTime();
        }
        return tb6.d(j - nanoTime, 0L);
    }
}
