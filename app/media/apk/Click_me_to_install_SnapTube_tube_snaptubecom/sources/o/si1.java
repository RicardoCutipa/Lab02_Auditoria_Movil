package o;

import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes5.dex */
public abstract class si1 extends nr7 {
    public final nr7 a;
    public Object b;
    public final AtomicInteger c = new AtomicInteger();

    /* loaded from: classes5.dex */
    public static final class a implements x46 {
        public final si1 a;

        public a(si1 si1Var) {
            this.a = si1Var;
        }

        @Override // o.x46
        public void request(long j) {
            this.a.e(j);
        }
    }

    public si1(nr7 nr7Var) {
        this.a = nr7Var;
    }

    public final void c() {
        this.a.onCompleted();
    }

    public final void d(Object obj) {
        nr7 nr7Var = this.a;
        do {
            int i = this.c.get();
            if (i != 2 && i != 3 && !nr7Var.isUnsubscribed()) {
                if (i == 1) {
                    nr7Var.onNext(obj);
                    if (!nr7Var.isUnsubscribed()) {
                        nr7Var.onCompleted();
                    }
                    this.c.lazySet(3);
                    return;
                }
                this.b = obj;
            } else {
                return;
            }
        } while (!this.c.compareAndSet(0, 2));
    }

    public final void e(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i != 0) {
                nr7 nr7Var = this.a;
                do {
                    int i2 = this.c.get();
                    if (i2 != 1 && i2 != 3 && !nr7Var.isUnsubscribed()) {
                        if (i2 == 2) {
                            if (this.c.compareAndSet(2, 3)) {
                                nr7Var.onNext(this.b);
                                if (!nr7Var.isUnsubscribed()) {
                                    nr7Var.onCompleted();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                } while (!this.c.compareAndSet(0, 1));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + j);
    }

    public final void f() {
        nr7 nr7Var = this.a;
        nr7Var.add(this);
        nr7Var.setProducer(new a(this));
    }

    public final void g(rx.c cVar) {
        f();
        cVar.R0(this);
    }

    @Override // o.qd5
    public void onError(Throwable th) {
        this.b = null;
        this.a.onError(th);
    }

    @Override // o.nr7
    public final void setProducer(x46 x46Var) {
        x46Var.request(Long.MAX_VALUE);
    }
}
