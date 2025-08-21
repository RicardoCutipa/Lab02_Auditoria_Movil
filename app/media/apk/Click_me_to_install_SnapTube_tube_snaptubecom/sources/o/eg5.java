package o;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import rx.c;
/* loaded from: classes5.dex */
public final class eg5 implements c.a {
    public final l21 a;
    public volatile xz0 b = new xz0();
    public final AtomicInteger c = new AtomicInteger(0);
    public final ReentrantLock d = new ReentrantLock();

    /* loaded from: classes5.dex */
    public class a implements w3 {
        public final /* synthetic */ nr7 a;
        public final /* synthetic */ AtomicBoolean b;

        public a(nr7 nr7Var, AtomicBoolean atomicBoolean) {
            this.a = nr7Var;
            this.b = atomicBoolean;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(qr7 qr7Var) {
            try {
                eg5.this.b.a(qr7Var);
                eg5 eg5Var = eg5.this;
                eg5Var.d(this.a, eg5Var.b);
            } finally {
                eg5.this.d.unlock();
                this.b.set(false);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b extends nr7 {
        public final /* synthetic */ nr7 a;
        public final /* synthetic */ xz0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(nr7 nr7Var, nr7 nr7Var2, xz0 xz0Var) {
            super(nr7Var);
            this.a = nr7Var2;
            this.b = xz0Var;
        }

        public void c() {
            eg5.this.d.lock();
            try {
                if (eg5.this.b == this.b) {
                    if (eg5.this.a instanceof qr7) {
                        ((qr7) eg5.this.a).unsubscribe();
                    }
                    eg5.this.b.unsubscribe();
                    eg5.this.b = new xz0();
                    eg5.this.c.set(0);
                }
                eg5.this.d.unlock();
            } catch (Throwable th) {
                eg5.this.d.unlock();
                throw th;
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            c();
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            c();
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.onNext(obj);
        }
    }

    /* loaded from: classes5.dex */
    public class c implements v3 {
        public final /* synthetic */ xz0 a;

        public c(xz0 xz0Var) {
            this.a = xz0Var;
        }

        @Override // o.v3
        public void call() {
            eg5.this.d.lock();
            try {
                if (eg5.this.b == this.a && eg5.this.c.decrementAndGet() == 0) {
                    if (eg5.this.a instanceof qr7) {
                        ((qr7) eg5.this.a).unsubscribe();
                    }
                    eg5.this.b.unsubscribe();
                    eg5.this.b = new xz0();
                }
                eg5.this.d.unlock();
            } catch (Throwable th) {
                eg5.this.d.unlock();
                throw th;
            }
        }
    }

    public eg5(l21 l21Var) {
        this.a = l21Var;
    }

    @Override // o.w3
    /* renamed from: b */
    public void call(nr7 nr7Var) {
        boolean z;
        this.d.lock();
        if (this.c.incrementAndGet() == 1) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            try {
                this.a.Z0(e(nr7Var, atomicBoolean));
                if (z) {
                    return;
                }
                return;
            } finally {
                if (atomicBoolean.get()) {
                }
            }
        }
        try {
            d(nr7Var, this.b);
        } finally {
            this.d.unlock();
        }
    }

    public final qr7 c(xz0 xz0Var) {
        return ds7.a(new c(xz0Var));
    }

    public void d(nr7 nr7Var, xz0 xz0Var) {
        nr7Var.add(c(xz0Var));
        this.a.R0(new b(nr7Var, nr7Var, xz0Var));
    }

    public final w3 e(nr7 nr7Var, AtomicBoolean atomicBoolean) {
        return new a(nr7Var, atomicBoolean);
    }
}
