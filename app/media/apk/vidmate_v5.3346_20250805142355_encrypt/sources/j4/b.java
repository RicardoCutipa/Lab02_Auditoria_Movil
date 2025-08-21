package j4;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import k3.e;
/* compiled from: SubscriptionArbiter.java */
/* loaded from: classes.dex */
public final class b extends AtomicInteger implements t5.c {

    /* renamed from: a  reason: collision with root package name */
    public t5.c f2090a;

    /* renamed from: b  reason: collision with root package name */
    public long f2091b;

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f2095g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2096h;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2094f = false;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference<t5.c> f2092c = new AtomicReference<>();

    /* renamed from: d  reason: collision with root package name */
    public final AtomicLong f2093d = new AtomicLong();
    public final AtomicLong e = new AtomicLong();

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        b();
    }

    public final void b() {
        t5.c cVar = null;
        t5.c cVar2 = null;
        long j6 = 0;
        int i6 = 1;
        while (true) {
            t5.c cVar3 = this.f2092c.get();
            if (cVar3 != null) {
                cVar3 = this.f2092c.getAndSet(cVar);
            }
            long j7 = this.f2093d.get();
            if (j7 != 0) {
                j7 = this.f2093d.getAndSet(0L);
            }
            long j8 = this.e.get();
            if (j8 != 0) {
                j8 = this.e.getAndSet(0L);
            }
            t5.c cVar4 = this.f2090a;
            if (this.f2095g) {
                if (cVar4 != null) {
                    cVar4.cancel();
                    this.f2090a = cVar;
                }
                if (cVar3 != null) {
                    cVar3.cancel();
                }
            } else {
                long j9 = this.f2091b;
                if (j9 != Long.MAX_VALUE) {
                    j9 = c1.a.g(j9, j7);
                    if (j9 != Long.MAX_VALUE) {
                        j9 -= j8;
                        if (j9 < 0) {
                            m4.a.b(new y3.c(e.d("More produced than requested: ", j9)));
                            j9 = 0;
                        }
                    }
                    this.f2091b = j9;
                }
                if (cVar3 != null) {
                    if (cVar4 != null && this.f2094f) {
                        cVar4.cancel();
                    }
                    this.f2090a = cVar3;
                    if (j9 != 0) {
                        j6 = c1.a.g(j6, j9);
                        cVar2 = cVar3;
                    }
                } else if (cVar4 != null && j7 != 0) {
                    j6 = c1.a.g(j6, j7);
                    cVar2 = cVar4;
                }
            }
            i6 = addAndGet(-i6);
            if (i6 == 0) {
                break;
            }
            cVar = null;
        }
        if (j6 != 0) {
            cVar2.g(j6);
        }
    }

    @Override // t5.c
    public final void cancel() {
        if (!this.f2095g) {
            this.f2095g = true;
            a();
        }
    }

    @Override // t5.c
    public final void g(long j6) {
        if (!c.f(j6) || this.f2096h) {
            return;
        }
        if (get() == 0 && compareAndSet(0, 1)) {
            long j7 = this.f2091b;
            if (j7 != Long.MAX_VALUE) {
                long g6 = c1.a.g(j7, j6);
                this.f2091b = g6;
                if (g6 == Long.MAX_VALUE) {
                    this.f2096h = true;
                }
            }
            t5.c cVar = this.f2090a;
            if (decrementAndGet() != 0) {
                b();
            }
            if (cVar != null) {
                cVar.g(j6);
                return;
            }
            return;
        }
        c1.a.f(this.f2093d, j6);
        a();
    }
}
