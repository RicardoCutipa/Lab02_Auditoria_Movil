package o;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class n59 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(n59.class, Object.class, "lastScheduledTask");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(n59.class, "producerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(n59.class, "consumerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(n59.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    @NotNull
    private volatile /* synthetic */ Object lastScheduledTask = null;
    @NotNull
    private volatile /* synthetic */ int producerIndex = 0;
    @NotNull
    private volatile /* synthetic */ int consumerIndex = 0;
    @NotNull
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ hx7 b(n59 n59Var, hx7 hx7Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return n59Var.a(hx7Var, z);
    }

    public final hx7 a(hx7 hx7Var, boolean z) {
        if (z) {
            return c(hx7Var);
        }
        hx7 hx7Var2 = (hx7) b.getAndSet(this, hx7Var);
        if (hx7Var2 == null) {
            return null;
        }
        return c(hx7Var2);
    }

    public final hx7 c(hx7 hx7Var) {
        if (hx7Var.b.b() == 1) {
            e.incrementAndGet(this);
        }
        if (e() == 127) {
            return hx7Var;
        }
        int i = this.producerIndex & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, hx7Var);
        c.incrementAndGet(this);
        return null;
    }

    public final void d(hx7 hx7Var) {
        if (hx7Var != null && hx7Var.b.b() == 1) {
            e.decrementAndGet(this);
        }
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        if (this.lastScheduledTask != null) {
            return e() + 1;
        }
        return e();
    }

    public final void g(ny2 ny2Var) {
        hx7 hx7Var = (hx7) b.getAndSet(this, null);
        if (hx7Var != null) {
            ny2Var.a(hx7Var);
        }
        do {
        } while (j(ny2Var));
    }

    public final hx7 h() {
        hx7 hx7Var = (hx7) b.getAndSet(this, null);
        if (hx7Var == null) {
            return i();
        }
        return hx7Var;
    }

    public final hx7 i() {
        hx7 hx7Var;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (hx7Var = (hx7) this.a.getAndSet(i2, null)) != null) {
                d(hx7Var);
                return hx7Var;
            }
        }
    }

    public final boolean j(ny2 ny2Var) {
        hx7 i = i();
        if (i == null) {
            return false;
        }
        ny2Var.a(i);
        return true;
    }

    public final long k(n59 n59Var) {
        int i = n59Var.producerIndex;
        AtomicReferenceArray atomicReferenceArray = n59Var.a;
        for (int i2 = n59Var.consumerIndex; i2 != i; i2++) {
            int i3 = i2 & 127;
            if (n59Var.blockingTasksInBuffer == 0) {
                break;
            }
            hx7 hx7Var = (hx7) atomicReferenceArray.get(i3);
            if (hx7Var != null && hx7Var.b.b() == 1 && m59.a(atomicReferenceArray, i3, hx7Var, null)) {
                e.decrementAndGet(n59Var);
                b(this, hx7Var, false, 2, null);
                return -1L;
            }
        }
        return m(n59Var, true);
    }

    public final long l(n59 n59Var) {
        hx7 i = n59Var.i();
        if (i != null) {
            b(this, i, false, 2, null);
            return -1L;
        }
        return m(n59Var, false);
    }

    public final long m(n59 n59Var, boolean z) {
        hx7 hx7Var;
        do {
            hx7Var = (hx7) n59Var.lastScheduledTask;
            if (hx7Var == null) {
                return -2L;
            }
            if (z && hx7Var.b.b() != 1) {
                return -2L;
            }
            long a = bz7.e.a() - hx7Var.a;
            long j = bz7.a;
            if (a < j) {
                return j - a;
            }
        } while (!i1.a(b, n59Var, hx7Var, null));
        b(this, hx7Var, false, 2, null);
        return -1L;
    }
}
