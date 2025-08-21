package rx.internal.util;

import java.util.concurrent.atomic.AtomicBoolean;
import o.b62;
import o.g52;
import o.nr7;
import o.pr7;
import o.pu2;
import o.qr7;
import o.v3;
import o.x46;
import o.xm6;
import rx.c;
import rx.d;
import rx.internal.producers.SingleProducer;
/* loaded from: classes5.dex */
public final class ScalarSynchronousObservable extends rx.c {
    public static final boolean c = Boolean.valueOf(System.getProperty("rx.just.strong-mode", "false")).booleanValue();
    public final Object b;

    /* loaded from: classes5.dex */
    public static final class ScalarAsyncProducer<T> extends AtomicBoolean implements x46, v3 {
        private static final long serialVersionUID = -2466317989629281651L;
        final nr7 actual;
        final pu2 onSchedule;
        final T value;

        public ScalarAsyncProducer(nr7 nr7Var, T t, pu2 pu2Var) {
            this.actual = nr7Var;
            this.value = t;
            this.onSchedule = pu2Var;
        }

        @Override // o.v3
        public void call() {
            nr7 nr7Var = this.actual;
            if (nr7Var.isUnsubscribed()) {
                return;
            }
            T t = this.value;
            try {
                nr7Var.onNext(t);
                if (nr7Var.isUnsubscribed()) {
                    return;
                }
                nr7Var.onCompleted();
            } catch (Throwable th) {
                b62.g(th, nr7Var, t);
            }
        }

        @Override // o.x46
        public void request(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i >= 0) {
                if (i != 0 && compareAndSet(false, true)) {
                    this.actual.add((qr7) this.onSchedule.call(this));
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("n >= 0 required but it was " + j);
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "ScalarAsyncProducer[" + this.value + ", " + get() + "]";
        }
    }

    /* loaded from: classes5.dex */
    public class a implements pu2 {
        public final /* synthetic */ g52 a;

        public a(g52 g52Var) {
            this.a = g52Var;
        }

        @Override // o.pu2
        /* renamed from: a */
        public qr7 call(v3 v3Var) {
            return this.a.c(v3Var);
        }
    }

    /* loaded from: classes5.dex */
    public class b implements pu2 {
        public final /* synthetic */ rx.d a;

        /* loaded from: classes5.dex */
        public class a implements v3 {
            public final /* synthetic */ v3 a;
            public final /* synthetic */ d.a b;

            public a(v3 v3Var, d.a aVar) {
                this.a = v3Var;
                this.b = aVar;
            }

            @Override // o.v3
            public void call() {
                try {
                    this.a.call();
                } finally {
                    this.b.unsubscribe();
                }
            }
        }

        public b(rx.d dVar) {
            this.a = dVar;
        }

        @Override // o.pu2
        /* renamed from: a */
        public qr7 call(v3 v3Var) {
            d.a a2 = this.a.a();
            a2.b(new a(v3Var, a2));
            return a2;
        }
    }

    /* loaded from: classes5.dex */
    public class c implements c.a {
        public final /* synthetic */ pu2 a;

        public c(pu2 pu2Var) {
            this.a = pu2Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            rx.c cVar = (rx.c) this.a.call(ScalarSynchronousObservable.this.b);
            if (cVar instanceof ScalarSynchronousObservable) {
                nr7Var.setProducer(ScalarSynchronousObservable.W0(nr7Var, ((ScalarSynchronousObservable) cVar).b));
            } else {
                cVar.R0(pr7.c(nr7Var));
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class d implements c.a {
        public final Object a;

        public d(Object obj) {
            this.a = obj;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            nr7Var.setProducer(ScalarSynchronousObservable.W0(nr7Var, this.a));
        }
    }

    /* loaded from: classes5.dex */
    public static final class e implements c.a {
        public final Object a;
        public final pu2 b;

        public e(Object obj, pu2 pu2Var) {
            this.a = obj;
            this.b = pu2Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            nr7Var.setProducer(new ScalarAsyncProducer(nr7Var, this.a, this.b));
        }
    }

    /* loaded from: classes5.dex */
    public static final class f implements x46 {
        public final nr7 a;
        public final Object b;
        public boolean c;

        public f(nr7 nr7Var, Object obj) {
            this.a = nr7Var;
            this.b = obj;
        }

        @Override // o.x46
        public void request(long j) {
            if (this.c) {
                return;
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i >= 0) {
                if (i == 0) {
                    return;
                }
                this.c = true;
                nr7 nr7Var = this.a;
                if (nr7Var.isUnsubscribed()) {
                    return;
                }
                Object obj = this.b;
                try {
                    nr7Var.onNext(obj);
                    if (nr7Var.isUnsubscribed()) {
                        return;
                    }
                    nr7Var.onCompleted();
                    return;
                } catch (Throwable th) {
                    b62.g(th, nr7Var, obj);
                    return;
                }
            }
            throw new IllegalStateException("n >= required but it was " + j);
        }
    }

    public ScalarSynchronousObservable(Object obj) {
        super(xm6.h(new d(obj)));
        this.b = obj;
    }

    public static ScalarSynchronousObservable V0(Object obj) {
        return new ScalarSynchronousObservable(obj);
    }

    public static x46 W0(nr7 nr7Var, Object obj) {
        if (c) {
            return new SingleProducer(nr7Var, obj);
        }
        return new f(nr7Var, obj);
    }

    public Object X0() {
        return this.b;
    }

    public rx.c Y0(pu2 pu2Var) {
        return rx.c.Q0(new c(pu2Var));
    }

    public rx.c Z0(rx.d dVar) {
        pu2 bVar;
        if (dVar instanceof g52) {
            bVar = new a((g52) dVar);
        } else {
            bVar = new b(dVar);
        }
        return rx.c.Q0(new e(this.b, bVar));
    }
}
