package o;

import java.util.concurrent.atomic.AtomicInteger;
import rx.c;
/* loaded from: classes5.dex */
public final class gg5 implements c.a {
    public final rx.c a;
    public final rx.c b;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 {
        public final y46 a;
        public final nr7 b;

        public a(nr7 nr7Var, y46 y46Var) {
            this.b = nr7Var;
            this.a = y46Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.b.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.b.onNext(obj);
            this.a.b(1L);
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.a.c(x46Var);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends nr7 {
        public final nr7 b;
        public final q37 c;
        public final y46 d;
        public final rx.c e;
        public volatile boolean g;
        public boolean a = true;
        public final AtomicInteger f = new AtomicInteger();

        public b(nr7 nr7Var, q37 q37Var, y46 y46Var, rx.c cVar) {
            this.b = nr7Var;
            this.c = q37Var;
            this.d = y46Var;
            this.e = cVar;
        }

        public void c(rx.c cVar) {
            if (this.f.getAndIncrement() == 0) {
                while (!this.b.isUnsubscribed()) {
                    if (!this.g) {
                        if (cVar == null) {
                            a aVar = new a(this.b, this.d);
                            this.c.a(aVar);
                            this.g = true;
                            this.e.R0(aVar);
                        } else {
                            this.g = true;
                            cVar.R0(this);
                            cVar = null;
                        }
                    }
                    if (this.f.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.a) {
                this.b.onCompleted();
            } else if (!this.b.isUnsubscribed()) {
                this.g = false;
                c(null);
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a = false;
            this.b.onNext(obj);
            this.d.b(1L);
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.d.c(x46Var);
        }
    }

    public gg5(rx.c cVar, rx.c cVar2) {
        this.a = cVar;
        this.b = cVar2;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        q37 q37Var = new q37();
        y46 y46Var = new y46();
        b bVar = new b(nr7Var, q37Var, y46Var, this.b);
        q37Var.a(bVar);
        nr7Var.add(q37Var);
        nr7Var.setProducer(y46Var);
        bVar.c(this.a);
    }
}
