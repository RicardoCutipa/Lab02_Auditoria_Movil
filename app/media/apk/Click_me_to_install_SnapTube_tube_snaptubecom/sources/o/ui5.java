package o;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.c;
import rx.d;
/* loaded from: classes5.dex */
public final class ui5 implements c.b {
    public final long a;
    public final TimeUnit b;
    public final rx.d c;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 implements v3 {
        public static final Object c = new Object();
        public final nr7 a;
        public final AtomicReference b = new AtomicReference(c);

        public a(nr7 nr7Var) {
            this.a = nr7Var;
        }

        public final void c() {
            AtomicReference atomicReference = this.b;
            Object obj = c;
            Object andSet = atomicReference.getAndSet(obj);
            if (andSet != obj) {
                try {
                    this.a.onNext(andSet);
                } catch (Throwable th) {
                    b62.f(th, this);
                }
            }
        }

        @Override // o.v3
        public void call() {
            c();
        }

        @Override // o.qd5
        public void onCompleted() {
            c();
            this.a.onCompleted();
            unsubscribe();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.onError(th);
            unsubscribe();
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.b.set(obj);
        }

        @Override // o.nr7
        public void onStart() {
            request(Long.MAX_VALUE);
        }
    }

    public ui5(long j, TimeUnit timeUnit, rx.d dVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = dVar;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        x37 x37Var = new x37(nr7Var);
        d.a a2 = this.c.a();
        nr7Var.add(a2);
        a aVar = new a(x37Var);
        nr7Var.add(aVar);
        long j = this.a;
        a2.d(aVar, j, j, this.b);
        return aVar;
    }
}
