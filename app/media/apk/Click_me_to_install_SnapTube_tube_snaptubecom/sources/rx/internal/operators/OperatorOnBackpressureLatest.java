package rx.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.f24;
import o.nr7;
import o.qd5;
import o.qr7;
import o.x46;
import rx.c;
/* loaded from: classes5.dex */
public final class OperatorOnBackpressureLatest implements c.b {

    /* loaded from: classes5.dex */
    public static final class LatestEmitter<T> extends AtomicLong implements x46, qr7, qd5 {
        static final Object EMPTY = new Object();
        static final long NOT_REQUESTED = -4611686018427387904L;
        private static final long serialVersionUID = -1364393685005146274L;
        final nr7 child;
        volatile boolean done;
        boolean emitting;
        boolean missed;
        b parent;
        Throwable terminal;
        final AtomicReference<Object> value = new AtomicReference<>(EMPTY);

        public LatestEmitter(nr7 nr7Var) {
            this.child = nr7Var;
            lazySet(NOT_REQUESTED);
        }

        public void emit() {
            boolean z;
            Object obj;
            synchronized (this) {
                try {
                    boolean z2 = true;
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    this.missed = false;
                    while (true) {
                        try {
                            long j = get();
                            if (j != Long.MIN_VALUE) {
                                Object obj2 = this.value.get();
                                if (j > 0 && obj2 != (obj = EMPTY)) {
                                    this.child.onNext(obj2);
                                    f24.a(this.value, obj2, obj);
                                    produced(1L);
                                    obj2 = obj;
                                }
                                if (obj2 == EMPTY && this.done) {
                                    Throwable th = this.terminal;
                                    if (th != null) {
                                        this.child.onError(th);
                                    } else {
                                        this.child.onCompleted();
                                    }
                                }
                                try {
                                    synchronized (this) {
                                        try {
                                            if (!this.missed) {
                                                this.emitting = false;
                                                return;
                                            }
                                            this.missed = false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z2 = false;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    z = z2;
                                    th = th4;
                                    if (!z) {
                                        synchronized (this) {
                                            this.emitting = false;
                                        }
                                    }
                                    throw th;
                                }
                            }
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            z = false;
                        }
                    }
                } finally {
                }
            }
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.done = true;
            emit();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.terminal = th;
            this.done = true;
            emit();
        }

        @Override // o.qd5
        public void onNext(T t) {
            this.value.lazySet(t);
            emit();
        }

        public long produced(long j) {
            long j2;
            long j3;
            do {
                j2 = get();
                if (j2 < 0) {
                    return j2;
                }
                j3 = j2 - j;
            } while (!compareAndSet(j2, j3));
            return j3;
        }

        @Override // o.x46
        public void request(long j) {
            long j2;
            int i;
            long j3;
            if (j >= 0) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        return;
                    }
                    i = (j2 > NOT_REQUESTED ? 1 : (j2 == NOT_REQUESTED ? 0 : -1));
                    if (i == 0) {
                        j3 = j;
                    } else {
                        j3 = j2 + j;
                        if (j3 < 0) {
                            j3 = Long.MAX_VALUE;
                        }
                    }
                } while (!compareAndSet(j2, j3));
                if (i == 0) {
                    this.parent.c(Long.MAX_VALUE);
                }
                emit();
            }
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (get() >= 0) {
                getAndSet(Long.MIN_VALUE);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a {
        public static final OperatorOnBackpressureLatest a = new OperatorOnBackpressureLatest();
    }

    /* loaded from: classes5.dex */
    public static final class b extends nr7 {
        public final LatestEmitter a;

        public b(LatestEmitter latestEmitter) {
            this.a = latestEmitter;
        }

        public void c(long j) {
            request(j);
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
        public void onStart() {
            request(0L);
        }
    }

    public static OperatorOnBackpressureLatest b() {
        return a.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        LatestEmitter latestEmitter = new LatestEmitter(nr7Var);
        b bVar = new b(latestEmitter);
        latestEmitter.parent = bVar;
        nr7Var.add(bVar);
        nr7Var.add(latestEmitter);
        nr7Var.setProducer(latestEmitter);
        return bVar;
    }
}
