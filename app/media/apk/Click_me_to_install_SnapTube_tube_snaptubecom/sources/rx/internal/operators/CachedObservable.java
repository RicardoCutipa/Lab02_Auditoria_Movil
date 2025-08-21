package rx.internal.operators;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import o.e34;
import o.nr7;
import o.q37;
import o.qd5;
import o.qr7;
import o.x46;
import rx.c;
/* loaded from: classes5.dex */
public final class CachedObservable extends c {
    public final a b;

    /* loaded from: classes5.dex */
    public static final class CachedSubscribe<T> extends AtomicBoolean implements c.a {
        private static final long serialVersionUID = -2817751667698696782L;
        final a state;

        public CachedSubscribe(a aVar) {
            this.state = aVar;
        }

        @Override // o.w3
        public void call(nr7 nr7Var) {
            ReplayProducer replayProducer = new ReplayProducer(nr7Var, this.state);
            this.state.e(replayProducer);
            nr7Var.add(replayProducer);
            nr7Var.setProducer(replayProducer);
            if (get() || !compareAndSet(false, true)) {
                return;
            }
            this.state.f();
        }
    }

    /* loaded from: classes5.dex */
    public static final class ReplayProducer<T> extends AtomicLong implements x46, qr7 {
        private static final long serialVersionUID = -2557562030197141021L;
        final nr7 child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        boolean emitting;
        int index;
        boolean missed;
        final a state;

        public ReplayProducer(nr7 nr7Var, a aVar) {
            this.child = nr7Var;
            this.state = aVar;
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            if (get() < 0) {
                return true;
            }
            return false;
        }

        public long produced(long j) {
            return addAndGet(-j);
        }

        /* JADX WARN: Removed duplicated region for block: B:89:0x00e1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void replay() {
            /*
                Method dump skipped, instructions count: 236
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.CachedObservable.ReplayProducer.replay():void");
        }

        @Override // o.x46
        public void request(long j) {
            long j2;
            long j3;
            do {
                j2 = get();
                if (j2 < 0) {
                    return;
                }
                j3 = j2 + j;
                if (j3 < 0) {
                    j3 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j2, j3));
            replay();
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (get() >= 0 && getAndSet(-1L) >= 0) {
                this.state.h(this);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends e34 implements qd5 {
        public static final ReplayProducer[] k = new ReplayProducer[0];
        public final c f;
        public final q37 g;
        public volatile ReplayProducer[] h;
        public volatile boolean i;
        public boolean j;

        /* renamed from: rx.internal.operators.CachedObservable$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0598a extends nr7 {
            public C0598a() {
            }

            @Override // o.qd5
            public void onCompleted() {
                a.this.onCompleted();
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                a.this.onError(th);
            }

            @Override // o.qd5
            public void onNext(Object obj) {
                a.this.onNext(obj);
            }
        }

        public a(c cVar, int i) {
            super(i);
            this.f = cVar;
            this.h = k;
            this.g = new q37();
        }

        public void e(ReplayProducer replayProducer) {
            synchronized (this.g) {
                ReplayProducer[] replayProducerArr = this.h;
                int length = replayProducerArr.length;
                ReplayProducer[] replayProducerArr2 = new ReplayProducer[length + 1];
                System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, length);
                replayProducerArr2[length] = replayProducer;
                this.h = replayProducerArr2;
            }
        }

        public void f() {
            C0598a c0598a = new C0598a();
            this.g.a(c0598a);
            this.f.R0(c0598a);
            this.i = true;
        }

        public void g() {
            for (ReplayProducer replayProducer : this.h) {
                replayProducer.replay();
            }
        }

        public void h(ReplayProducer replayProducer) {
            synchronized (this.g) {
                try {
                    ReplayProducer[] replayProducerArr = this.h;
                    int length = replayProducerArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (!replayProducerArr[i].equals(replayProducer)) {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    if (i < 0) {
                        return;
                    }
                    if (length == 1) {
                        this.h = k;
                        return;
                    }
                    ReplayProducer[] replayProducerArr2 = new ReplayProducer[length - 1];
                    System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, i);
                    System.arraycopy(replayProducerArr, i + 1, replayProducerArr2, i, (length - i) - 1);
                    this.h = replayProducerArr2;
                } finally {
                }
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.j) {
                this.j = true;
                a(NotificationLite.b());
                this.g.unsubscribe();
                g();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.j) {
                this.j = true;
                a(NotificationLite.c(th));
                this.g.unsubscribe();
                g();
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!this.j) {
                a(NotificationLite.h(obj));
                g();
            }
        }
    }

    public CachedObservable(c.a aVar, a aVar2) {
        super(aVar);
        this.b = aVar2;
    }

    public static CachedObservable V0(c cVar) {
        return W0(cVar, 16);
    }

    public static CachedObservable W0(c cVar, int i) {
        if (i >= 1) {
            a aVar = new a(cVar, i);
            return new CachedObservable(new CachedSubscribe(aVar), aVar);
        }
        throw new IllegalArgumentException("capacityHint > 0 required");
    }
}
