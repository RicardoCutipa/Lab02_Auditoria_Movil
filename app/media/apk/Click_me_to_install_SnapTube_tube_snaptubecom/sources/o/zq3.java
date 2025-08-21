package o;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.KotlinNothingValueException;
/* loaded from: classes.dex */
public final class zq3 extends fq2 implements vu2 {
    public final AtomicInteger a;
    public final Thread b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq3(jh0 jh0Var, bi7 bi7Var) {
        super(bi7Var);
        int i;
        cr3.f(jh0Var, "continuation");
        cr3.f(bi7Var, "delegate");
        AtomicInteger atomicInteger = new AtomicInteger(1);
        this.a = atomicInteger;
        this.b = Thread.currentThread();
        jh0Var.A(this);
        do {
            i = atomicInteger.get();
            if (i != 1) {
                if (i != 3 && i != 4 && i != 5) {
                    b(i);
                    throw new KotlinNothingValueException();
                }
                return;
            }
        } while (!this.a.compareAndSet(i, 1));
    }

    public final void a() {
        AtomicInteger atomicInteger = this.a;
        while (true) {
            int i = atomicInteger.get();
            if (i != 0 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        Thread.interrupted();
                        return;
                    } else {
                        b(i);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (this.a.compareAndSet(i, 2)) {
                return;
            }
        }
    }

    public final Void b(int i) {
        throw new IllegalStateException(cr3.o("Illegal state: ", Integer.valueOf(i)).toString());
    }

    public void c(Throwable th) {
        AtomicInteger atomicInteger = this.a;
        while (true) {
            int i = atomicInteger.get();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2 && i != 3 && i != 4 && i != 5) {
                        b(i);
                        throw new KotlinNothingValueException();
                    }
                    return;
                } else if (this.a.compareAndSet(i, 3)) {
                    return;
                }
            } else if (this.a.compareAndSet(i, 4)) {
                this.b.interrupt();
                this.a.set(5);
                return;
            }
        }
    }

    public final void d(boolean z) {
        AtomicInteger atomicInteger = this.a;
        while (true) {
            int i = atomicInteger.get();
            if (i != 0 && i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Thread.interrupted();
                            return;
                        } else {
                            b(i);
                            throw new KotlinNothingValueException();
                        }
                    }
                } else if (this.a.compareAndSet(i, 4)) {
                    this.b.interrupt();
                    this.a.set(5);
                    return;
                }
            } else {
                if (this.a.compareAndSet(i, 1 ^ (z ? 1 : 0))) {
                    return;
                }
            }
        }
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        c((Throwable) obj);
        return dd8.a;
    }

    @Override // o.fq2, o.bi7
    public long read(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        try {
            d(false);
            return super.read(qd0Var, j);
        } finally {
            d(true);
        }
    }
}
