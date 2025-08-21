package o;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import rx.c;
import rx.d;
import rx.internal.subscriptions.SequentialSubscription;
/* loaded from: classes5.dex */
public final class jg5 implements c.a {
    public final rx.c a;
    public final long b;
    public final TimeUnit c;
    public final rx.d d;
    public final rx.c e;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 {
        public final nr7 a;
        public final y46 b;

        public a(nr7 nr7Var, y46 y46Var) {
            this.a = nr7Var;
            this.b = y46Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.onNext(obj);
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.b.c(x46Var);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends nr7 {
        public final nr7 a;
        public final long b;
        public final TimeUnit c;
        public final d.a d;
        public final rx.c e;
        public final y46 f = new y46();
        public final AtomicLong g = new AtomicLong();
        public final SequentialSubscription h;
        public final SequentialSubscription i;
        public long j;

        /* loaded from: classes5.dex */
        public final class a implements v3 {
            public final long a;

            public a(long j) {
                this.a = j;
            }

            @Override // o.v3
            public void call() {
                b.this.c(this.a);
            }
        }

        public b(nr7 nr7Var, long j, TimeUnit timeUnit, d.a aVar, rx.c cVar) {
            this.a = nr7Var;
            this.b = j;
            this.c = timeUnit;
            this.d = aVar;
            this.e = cVar;
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            this.h = sequentialSubscription;
            this.i = new SequentialSubscription(this);
            add(aVar);
            add(sequentialSubscription);
        }

        public void c(long j) {
            if (!this.g.compareAndSet(j, Long.MAX_VALUE)) {
                return;
            }
            unsubscribe();
            if (this.e == null) {
                this.a.onError(new TimeoutException());
                return;
            }
            long j2 = this.j;
            if (j2 != 0) {
                this.f.b(j2);
            }
            a aVar = new a(this.a, this.f);
            if (this.i.replace(aVar)) {
                this.e.v0(aVar);
            }
        }

        public void d(long j) {
            this.h.replace(this.d.c(new a(j), this.b, this.c));
        }

        @Override // o.qd5
        public void onCompleted() {
            if (this.g.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.h.unsubscribe();
                this.a.onCompleted();
                this.d.unsubscribe();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.g.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.h.unsubscribe();
                this.a.onError(th);
                this.d.unsubscribe();
                return;
            }
            xm6.j(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            long j = this.g.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.g.compareAndSet(j, j2)) {
                    qr7 qr7Var = this.h.get();
                    if (qr7Var != null) {
                        qr7Var.unsubscribe();
                    }
                    this.j++;
                    this.a.onNext(obj);
                    d(j2);
                }
            }
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.f.c(x46Var);
        }
    }

    public jg5(rx.c cVar, long j, TimeUnit timeUnit, rx.d dVar, rx.c cVar2) {
        this.a = cVar;
        this.b = j;
        this.c = timeUnit;
        this.d = dVar;
        this.e = cVar2;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        b bVar = new b(nr7Var, this.b, this.c, this.d.a(), this.e);
        nr7Var.add(bVar.i);
        nr7Var.setProducer(bVar.f);
        bVar.d(0L);
        this.a.v0(bVar);
    }
}
