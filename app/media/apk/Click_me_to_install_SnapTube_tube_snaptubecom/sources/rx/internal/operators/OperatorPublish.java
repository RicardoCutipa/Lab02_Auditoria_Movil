package rx.internal.operators;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.ds7;
import o.f24;
import o.jn6;
import o.l21;
import o.ll7;
import o.nr7;
import o.qr7;
import o.sl7;
import o.v3;
import o.w3;
import o.wd8;
import o.x46;
import rx.c;
import rx.exceptions.MissingBackpressureException;
/* loaded from: classes5.dex */
public final class OperatorPublish extends l21 {
    public final c b;
    public final AtomicReference c;

    /* loaded from: classes5.dex */
    public static final class InnerProducer<T> extends AtomicLong implements x46, qr7 {
        static final long NOT_REQUESTED = -4611686018427387904L;
        static final long UNSUBSCRIBED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        final nr7 child;
        final b parent;

        public InnerProducer(b bVar, nr7 nr7Var) {
            this.parent = bVar;
            this.child = nr7Var;
            lazySet(NOT_REQUESTED);
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        public long produced(long j) {
            long j2;
            long j3;
            if (j > 0) {
                do {
                    j2 = get();
                    if (j2 != NOT_REQUESTED) {
                        if (j2 == Long.MIN_VALUE) {
                            return Long.MIN_VALUE;
                        }
                        j3 = j2 - j;
                        if (j3 < 0) {
                            throw new IllegalStateException("More produced (" + j + ") than requested (" + j2 + ")");
                        }
                    } else {
                        throw new IllegalStateException("Produced without request");
                    }
                } while (!compareAndSet(j2, j3));
                return j3;
            }
            throw new IllegalArgumentException("Cant produce zero or less");
        }

        @Override // o.x46
        public void request(long j) {
            long j2;
            long j3;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                return;
            }
            do {
                j2 = get();
                if (j2 == Long.MIN_VALUE) {
                    return;
                }
                if (j2 >= 0 && i == 0) {
                    return;
                }
                if (j2 == NOT_REQUESTED) {
                    j3 = j;
                } else {
                    j3 = j2 + j;
                    if (j3 < 0) {
                        j3 = Long.MAX_VALUE;
                    }
                }
            } while (!compareAndSet(j2, j3));
            this.parent.e();
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.g(this);
                this.parent.e();
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class a implements c.a {
        public final /* synthetic */ AtomicReference a;

        public a(AtomicReference atomicReference) {
            this.a = atomicReference;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            while (true) {
                b bVar = (b) this.a.get();
                if (bVar == null || bVar.isUnsubscribed()) {
                    b bVar2 = new b(this.a);
                    bVar2.f();
                    if (f24.a(this.a, bVar, bVar2)) {
                        bVar = bVar2;
                    } else {
                        continue;
                    }
                }
                InnerProducer innerProducer = new InnerProducer(bVar, nr7Var);
                if (bVar.c(innerProducer)) {
                    nr7Var.add(innerProducer);
                    nr7Var.setProducer(innerProducer);
                    return;
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends nr7 implements qr7 {
        public static final InnerProducer[] h = new InnerProducer[0];
        public static final InnerProducer[] i = new InnerProducer[0];
        public final Queue a;
        public final AtomicReference b;
        public volatile Object c;
        public final AtomicReference d;
        public final AtomicBoolean e;
        public boolean f;
        public boolean g;

        /* loaded from: classes5.dex */
        public class a implements v3 {
            public a() {
            }

            @Override // o.v3
            public void call() {
                b.this.d.getAndSet(b.i);
                b bVar = b.this;
                f24.a(bVar.b, bVar, null);
            }
        }

        public b(AtomicReference atomicReference) {
            Queue sl7Var;
            if (wd8.b()) {
                sl7Var = new ll7(jn6.d);
            } else {
                sl7Var = new sl7(jn6.d);
            }
            this.a = sl7Var;
            this.d = new AtomicReference(h);
            this.b = atomicReference;
            this.e = new AtomicBoolean();
        }

        public boolean c(InnerProducer innerProducer) {
            InnerProducer[] innerProducerArr;
            InnerProducer[] innerProducerArr2;
            innerProducer.getClass();
            do {
                innerProducerArr = (InnerProducer[]) this.d.get();
                if (innerProducerArr == i) {
                    return false;
                }
                int length = innerProducerArr.length;
                innerProducerArr2 = new InnerProducer[length + 1];
                System.arraycopy(innerProducerArr, 0, innerProducerArr2, 0, length);
                innerProducerArr2[length] = innerProducer;
            } while (!f24.a(this.d, innerProducerArr, innerProducerArr2));
            return true;
        }

        public boolean d(Object obj, boolean z) {
            int i2 = 0;
            if (obj != null) {
                if (NotificationLite.f(obj)) {
                    if (z) {
                        f24.a(this.b, this, null);
                        try {
                            InnerProducer[] innerProducerArr = (InnerProducer[]) this.d.getAndSet(i);
                            int length = innerProducerArr.length;
                            while (i2 < length) {
                                innerProducerArr[i2].child.onCompleted();
                                i2++;
                            }
                            return true;
                        } finally {
                        }
                    }
                } else {
                    Throwable d = NotificationLite.d(obj);
                    f24.a(this.b, this, null);
                    try {
                        InnerProducer[] innerProducerArr2 = (InnerProducer[]) this.d.getAndSet(i);
                        int length2 = innerProducerArr2.length;
                        while (i2 < length2) {
                            innerProducerArr2[i2].child.onError(d);
                            i2++;
                        }
                        return true;
                    } finally {
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:66:0x00ca, code lost:
            if (r4 == false) goto L61;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void e() {
            /*
                Method dump skipped, instructions count: 245
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OperatorPublish.b.e():void");
        }

        public void f() {
            add(ds7.a(new a()));
        }

        public void g(InnerProducer innerProducer) {
            InnerProducer[] innerProducerArr;
            InnerProducer[] innerProducerArr2;
            do {
                innerProducerArr = (InnerProducer[]) this.d.get();
                if (innerProducerArr != h && innerProducerArr != i) {
                    int length = innerProducerArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (innerProducerArr[i2].equals(innerProducer)) {
                                break;
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 < 0) {
                        return;
                    }
                    if (length == 1) {
                        innerProducerArr2 = h;
                    } else {
                        InnerProducer[] innerProducerArr3 = new InnerProducer[length - 1];
                        System.arraycopy(innerProducerArr, 0, innerProducerArr3, 0, i2);
                        System.arraycopy(innerProducerArr, i2 + 1, innerProducerArr3, i2, (length - i2) - 1);
                        innerProducerArr2 = innerProducerArr3;
                    }
                } else {
                    return;
                }
            } while (!f24.a(this.d, innerProducerArr, innerProducerArr2));
        }

        @Override // o.qd5
        public void onCompleted() {
            if (this.c == null) {
                this.c = NotificationLite.b();
                e();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.c == null) {
                this.c = NotificationLite.c(th);
                e();
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!this.a.offer(NotificationLite.h(obj))) {
                onError(new MissingBackpressureException());
            } else {
                e();
            }
        }

        @Override // o.nr7
        public void onStart() {
            request(jn6.d);
        }
    }

    public OperatorPublish(c.a aVar, c cVar, AtomicReference atomicReference) {
        super(aVar);
        this.b = cVar;
        this.c = atomicReference;
    }

    public static l21 b1(c cVar) {
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorPublish(new a(atomicReference), cVar, atomicReference);
    }

    @Override // o.l21
    public void Z0(w3 w3Var) {
        b bVar;
        while (true) {
            bVar = (b) this.c.get();
            if (bVar != null && !bVar.isUnsubscribed()) {
                break;
            }
            b bVar2 = new b(this.c);
            bVar2.f();
            if (f24.a(this.c, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z = false;
        if (!bVar.e.get() && bVar.e.compareAndSet(false, true)) {
            z = true;
        }
        w3Var.call(bVar);
        if (z) {
            this.b.R0(bVar);
        }
    }
}
