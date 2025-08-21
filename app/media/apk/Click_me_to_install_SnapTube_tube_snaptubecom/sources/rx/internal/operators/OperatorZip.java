package rx.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import o.b62;
import o.jn6;
import o.nr7;
import o.qd5;
import o.qu2;
import o.ru2;
import o.su2;
import o.x46;
import o.xv2;
import o.xz0;
import o.zz;
import rx.c;
import rx.exceptions.MissingBackpressureException;
/* loaded from: classes5.dex */
public final class OperatorZip implements c.b {
    public final su2 a;

    /* loaded from: classes5.dex */
    public static final class Zip<R> extends AtomicLong {
        static final int THRESHOLD = (int) (jn6.d * 0.7d);
        private static final long serialVersionUID = 5995274816189928317L;
        final qd5 child;
        private final xz0 childSubscription;
        int emitted;
        private AtomicLong requested;
        private volatile Object[] subscribers;
        private final su2 zipFunction;

        /* loaded from: classes5.dex */
        public final class a extends nr7 {
            public final jn6 a = jn6.a();

            public a() {
            }

            public void c(long j) {
                request(j);
            }

            @Override // o.qd5
            public void onCompleted() {
                this.a.f();
                Zip.this.tick();
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                Zip.this.child.onError(th);
            }

            @Override // o.qd5
            public void onNext(Object obj) {
                try {
                    this.a.g(obj);
                } catch (MissingBackpressureException e) {
                    onError(e);
                }
                Zip.this.tick();
            }

            @Override // o.nr7
            public void onStart() {
                request(jn6.d);
            }
        }

        public Zip(nr7 nr7Var, su2 su2Var) {
            xz0 xz0Var = new xz0();
            this.childSubscription = xz0Var;
            this.child = nr7Var;
            this.zipFunction = su2Var;
            nr7Var.add(xz0Var);
        }

        public void start(c[] cVarArr, AtomicLong atomicLong) {
            Object[] objArr = new Object[cVarArr.length];
            for (int i = 0; i < cVarArr.length; i++) {
                a aVar = new a();
                objArr[i] = aVar;
                this.childSubscription.a(aVar);
            }
            this.requested = atomicLong;
            this.subscribers = objArr;
            for (int i2 = 0; i2 < cVarArr.length; i2++) {
                cVarArr[i2].R0((a) objArr[i2]);
            }
        }

        public void tick() {
            Object[] objArr = this.subscribers;
            if (objArr != null && getAndIncrement() == 0) {
                int length = objArr.length;
                qd5 qd5Var = this.child;
                AtomicLong atomicLong = this.requested;
                while (true) {
                    Object[] objArr2 = new Object[length];
                    boolean z = true;
                    for (int i = 0; i < length; i++) {
                        jn6 jn6Var = ((a) objArr[i]).a;
                        Object h = jn6Var.h();
                        if (h == null) {
                            z = false;
                        } else if (jn6Var.d(h)) {
                            qd5Var.onCompleted();
                            this.childSubscription.unsubscribe();
                            return;
                        } else {
                            objArr2[i] = jn6Var.c(h);
                        }
                    }
                    if (z && atomicLong.get() > 0) {
                        try {
                            qd5Var.onNext(this.zipFunction.call(objArr2));
                            atomicLong.decrementAndGet();
                            this.emitted++;
                            for (Object obj : objArr) {
                                jn6 jn6Var2 = ((a) obj).a;
                                jn6Var2.i();
                                if (jn6Var2.d(jn6Var2.h())) {
                                    qd5Var.onCompleted();
                                    this.childSubscription.unsubscribe();
                                    return;
                                }
                            }
                            if (this.emitted > THRESHOLD) {
                                for (Object obj2 : objArr) {
                                    ((a) obj2).c(this.emitted);
                                }
                                this.emitted = 0;
                            }
                        } catch (Throwable th) {
                            b62.g(th, qd5Var, objArr2);
                            return;
                        }
                    } else if (decrementAndGet() <= 0) {
                        return;
                    }
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class ZipProducer<R> extends AtomicLong implements x46 {
        private static final long serialVersionUID = -1216676403723546796L;
        final Zip<R> zipper;

        public ZipProducer(Zip<R> zip) {
            this.zipper = zip;
        }

        @Override // o.x46
        public void request(long j) {
            zz.b(this, j);
            this.zipper.tick();
        }
    }

    /* loaded from: classes5.dex */
    public final class a extends nr7 {
        public final nr7 a;
        public final Zip b;
        public final ZipProducer c;
        public boolean d;

        public a(nr7 nr7Var, Zip zip, ZipProducer zipProducer) {
            this.a = nr7Var;
            this.b = zip;
            this.c = zipProducer;
        }

        @Override // o.qd5
        /* renamed from: c */
        public void onNext(c[] cVarArr) {
            if (cVarArr != null && cVarArr.length != 0) {
                this.d = true;
                this.b.start(cVarArr, this.c);
                return;
            }
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.d) {
                this.a.onCompleted();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.onError(th);
        }
    }

    public OperatorZip(qu2 qu2Var) {
        this.a = xv2.a(qu2Var);
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        Zip zip = new Zip(nr7Var, this.a);
        ZipProducer zipProducer = new ZipProducer(zip);
        a aVar = new a(nr7Var, zip, zipProducer);
        nr7Var.add(aVar);
        nr7Var.setProducer(zipProducer);
        return aVar;
    }

    public OperatorZip(ru2 ru2Var) {
        this.a = xv2.b(ru2Var);
    }
}
