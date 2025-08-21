package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import o.be1;
import o.ch0;
import o.dd8;
import o.dr3;
import o.i1;
import o.j27;
import o.jh0;
import o.k01;
import o.k27;
import o.kh0;
import o.l01;
import o.l17;
import o.l27;
import o.m59;
import o.mh0;
import o.o17;
import o.vt7;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class SemaphoreImpl implements j27 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");
    @NotNull
    volatile /* synthetic */ int _availablePermits;
    public final int a;
    public final vu2 b;
    @NotNull
    private volatile /* synthetic */ long deqIdx = 0;
    @NotNull
    private volatile /* synthetic */ long enqIdx = 0;
    @NotNull
    private volatile /* synthetic */ Object head;
    @NotNull
    private volatile /* synthetic */ Object tail;

    public SemaphoreImpl(int i, int i2) {
        this.a = i;
        if (i > 0) {
            if (i2 >= 0 && i2 <= i) {
                l27 l27Var = new l27(0L, null, 2);
                this.head = l27Var;
                this.tail = l27Var;
                this._availablePermits = i - i2;
                this.b = new vu2() { // from class: kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull Throwable th) {
                        SemaphoreImpl.this.release();
                    }
                };
                return;
            }
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
    }

    @Override // o.j27
    public int a() {
        return Math.max(this._availablePermits, 0);
    }

    @Override // o.j27
    public boolean b() {
        int i;
        do {
            i = this._availablePermits;
            if (i <= 0) {
                return false;
            }
        } while (!g.compareAndSet(this, i, i - 1));
        return true;
    }

    @Override // o.j27
    public Object c(Continuation continuation) {
        if (g.getAndDecrement(this) > 0) {
            return dd8.a;
        }
        Object f2 = f(continuation);
        if (f2 == dr3.f()) {
            return f2;
        }
        return dd8.a;
    }

    public final Object f(Continuation continuation) {
        kh0 b = mh0.b(IntrinsicsKt__IntrinsicsJvmKt.d(continuation));
        while (true) {
            if (!g(b)) {
                if (g.getAndDecrement(this) > 0) {
                    b.D(dd8.a, this.b);
                    break;
                }
            } else {
                break;
            }
        }
        Object u = b.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        if (u == dr3.f()) {
            return u;
        }
        return dd8.a;
    }

    public final boolean g(jh0 jh0Var) {
        int i;
        vt7 vt7Var;
        vt7 vt7Var2;
        Object a;
        int i2;
        vt7 vt7Var3;
        vt7 vt7Var4;
        l27 l27Var = (l27) this.tail;
        long andIncrement = f.getAndIncrement(this);
        i = k27.f;
        long j = andIncrement / i;
        loop0: while (true) {
            l27 l27Var2 = l27Var;
            while (true) {
                if (l27Var2.m() < j || l27Var2.g()) {
                    Object e2 = l27Var2.e();
                    vt7Var = k01.a;
                    if (e2 == vt7Var) {
                        vt7Var2 = k01.a;
                        a = o17.a(vt7Var2);
                        break;
                    }
                    l01 l01Var = (l17) ((l01) e2);
                    if (l01Var == null) {
                        l01Var = k27.j(l27Var2.m() + 1, l27Var2);
                        if (l27Var2.k(l01Var)) {
                            if (l27Var2.g()) {
                                l27Var2.j();
                            }
                        }
                    }
                    l27Var2 = l01Var;
                } else {
                    a = o17.a(l27Var2);
                    break;
                }
            }
            if (!o17.c(a)) {
                l17 b = o17.b(a);
                while (true) {
                    l17 l17Var = (l17) this.tail;
                    if (l17Var.m() >= b.m()) {
                        break loop0;
                    } else if (!b.p()) {
                        break;
                    } else if (i1.a(e, this, l17Var, b)) {
                        if (l17Var.l()) {
                            l17Var.j();
                        }
                    } else if (b.l()) {
                        b.j();
                    }
                }
            } else {
                break;
            }
        }
        l27 l27Var3 = (l27) o17.b(a);
        i2 = k27.f;
        int i3 = (int) (andIncrement % i2);
        if (!m59.a(l27Var3.e, i3, null, jh0Var)) {
            vt7Var3 = k27.b;
            vt7Var4 = k27.c;
            if (m59.a(l27Var3.e, i3, vt7Var3, vt7Var4)) {
                jh0Var.D(dd8.a, this.b);
                return true;
            }
            return false;
        }
        jh0Var.A(new ch0(l27Var3, i3));
        return true;
    }

    public final boolean h(jh0 jh0Var) {
        Object m = jh0Var.m(dd8.a, null, this.b);
        if (m == null) {
            return false;
        }
        jh0Var.G(m);
        return true;
    }

    public final boolean i() {
        int i;
        vt7 vt7Var;
        vt7 vt7Var2;
        Object a;
        int i2;
        vt7 vt7Var3;
        vt7 vt7Var4;
        int i3;
        vt7 vt7Var5;
        vt7 vt7Var6;
        vt7 vt7Var7;
        l27 l27Var = (l27) this.head;
        long andIncrement = d.getAndIncrement(this);
        i = k27.f;
        long j = andIncrement / i;
        loop0: while (true) {
            l27 l27Var2 = l27Var;
            while (true) {
                if (l27Var2.m() < j || l27Var2.g()) {
                    Object e2 = l27Var2.e();
                    vt7Var = k01.a;
                    if (e2 == vt7Var) {
                        vt7Var2 = k01.a;
                        a = o17.a(vt7Var2);
                        break;
                    }
                    l01 l01Var = (l17) ((l01) e2);
                    if (l01Var == null) {
                        l01Var = k27.j(l27Var2.m() + 1, l27Var2);
                        if (l27Var2.k(l01Var)) {
                            if (l27Var2.g()) {
                                l27Var2.j();
                            }
                        }
                    }
                    l27Var2 = l01Var;
                } else {
                    a = o17.a(l27Var2);
                    break;
                }
            }
            if (o17.c(a)) {
                break;
            }
            l17 b = o17.b(a);
            while (true) {
                l17 l17Var = (l17) this.head;
                if (l17Var.m() >= b.m()) {
                    break loop0;
                } else if (!b.p()) {
                    break;
                } else if (i1.a(c, this, l17Var, b)) {
                    if (l17Var.l()) {
                        l17Var.j();
                    }
                } else if (b.l()) {
                    b.j();
                }
            }
        }
        l27 l27Var3 = (l27) o17.b(a);
        l27Var3.b();
        if (l27Var3.m() <= j) {
            i2 = k27.f;
            int i4 = (int) (andIncrement % i2);
            vt7Var3 = k27.b;
            Object andSet = l27Var3.e.getAndSet(i4, vt7Var3);
            if (andSet == null) {
                i3 = k27.a;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj = l27Var3.e.get(i4);
                    vt7Var7 = k27.c;
                    if (obj == vt7Var7) {
                        return true;
                    }
                }
                vt7Var5 = k27.b;
                vt7Var6 = k27.d;
                return !m59.a(l27Var3.e, i4, vt7Var5, vt7Var6);
            }
            vt7Var4 = k27.e;
            if (andSet == vt7Var4) {
                return false;
            }
            return h((jh0) andSet);
        }
        return false;
    }

    @Override // o.j27
    public void release() {
        while (true) {
            int i = this._availablePermits;
            if (i < this.a) {
                if (g.compareAndSet(this, i, i + 1) && (i >= 0 || i())) {
                    return;
                }
            } else {
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.a).toString());
            }
        }
    }
}
