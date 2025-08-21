package rx.internal.operators;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.bm7;
import o.hh0;
import o.jn6;
import o.nr7;
import o.q37;
import o.qr7;
import o.vl7;
import o.w3;
import o.wd8;
import o.x46;
import o.xm6;
import o.zz;
import rx.Emitter;
import rx.c;
import rx.exceptions.MissingBackpressureException;
import rx.internal.subscriptions.CancellableSubscription;
/* loaded from: classes5.dex */
public final class OnSubscribeCreate implements c.a {
    public final w3 a;
    public final Emitter.BackpressureMode b;

    /* loaded from: classes5.dex */
    public static abstract class BaseEmitter<T> extends AtomicLong implements Emitter, x46, qr7 {
        private static final long serialVersionUID = 7326289992464377023L;
        final nr7 actual;
        final q37 serial = new q37();

        public BaseEmitter(nr7 nr7Var) {
            this.actual = nr7Var;
        }

        @Override // o.qr7
        public final boolean isUnsubscribed() {
            return this.serial.isUnsubscribed();
        }

        @Override // o.qd5
        public void onCompleted() {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            try {
                this.actual.onCompleted();
            } finally {
                this.serial.unsubscribe();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            try {
                this.actual.onError(th);
            } finally {
                this.serial.unsubscribe();
            }
        }

        @Override // o.qd5
        public abstract /* synthetic */ void onNext(Object obj);

        public void onRequested() {
        }

        public void onUnsubscribed() {
        }

        @Override // o.x46
        public final void request(long j) {
            if (zz.j(j)) {
                zz.b(this, j);
                onRequested();
            }
        }

        public final long requested() {
            return get();
        }

        public final void setCancellation(hh0 hh0Var) {
            setSubscription(new CancellableSubscription(hh0Var));
        }

        public final void setSubscription(qr7 qr7Var) {
            this.serial.a(qr7Var);
        }

        @Override // o.qr7
        public final void unsubscribe() {
            this.serial.unsubscribe();
            onUnsubscribed();
        }
    }

    /* loaded from: classes5.dex */
    public static final class BufferEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 2427151001689639875L;
        volatile boolean done;
        Throwable error;
        final Queue<Object> queue;
        final AtomicInteger wip;

        public BufferEmitter(nr7 nr7Var, int i) {
            super(nr7Var);
            Queue<Object> bm7Var;
            if (wd8.b()) {
                bm7Var = new vl7(i);
            } else {
                bm7Var = new bm7(i);
            }
            this.queue = bm7Var;
            this.wip = new AtomicInteger();
        }

        public void drain() {
            int i;
            boolean z;
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            nr7 nr7Var = this.actual;
            Queue<Object> queue = this.queue;
            int i2 = 1;
            do {
                long j = get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (nr7Var.isUnsubscribed()) {
                        queue.clear();
                        return;
                    } else {
                        boolean z2 = this.done;
                        Object poll = queue.poll();
                        if (poll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z2 && z) {
                            Throwable th = this.error;
                            if (th != null) {
                                super.onError(th);
                                return;
                            } else {
                                super.onCompleted();
                                return;
                            }
                        } else if (z) {
                            break;
                        } else {
                            nr7Var.onNext(NotificationLite.e(poll));
                            j2++;
                        }
                    }
                }
                if (i == 0) {
                    if (nr7Var.isUnsubscribed()) {
                        queue.clear();
                        return;
                    }
                    boolean z3 = this.done;
                    boolean isEmpty = queue.isEmpty();
                    if (z3 && isEmpty) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            super.onError(th2);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    zz.i(this, j2);
                }
                i2 = this.wip.addAndGet(-i2);
            } while (i2 != 0);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onCompleted() {
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onNext(T t) {
            this.queue.offer(NotificationLite.h(t));
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onRequested() {
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class DropEmitter<T> extends NoOverflowBaseEmitter<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        public DropEmitter(nr7 nr7Var) {
            super(nr7Var);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
        }
    }

    /* loaded from: classes5.dex */
    public static final class ErrorEmitter<T> extends NoOverflowBaseEmitter<T> {
        private static final long serialVersionUID = 338953216916120960L;
        private boolean done;

        public ErrorEmitter(nr7 nr7Var) {
            super(nr7Var);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onCompleted() {
            if (this.done) {
                return;
            }
            this.done = true;
            super.onCompleted();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onError(Throwable th) {
            if (this.done) {
                xm6.j(th);
                return;
            }
            this.done = true;
            super.onError(th);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter, rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            super.onNext(t);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    /* loaded from: classes5.dex */
    public static final class LatestEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4023437720691792495L;
        volatile boolean done;
        Throwable error;
        final AtomicReference<Object> queue;
        final AtomicInteger wip;

        public LatestEmitter(nr7 nr7Var) {
            super(nr7Var);
            this.queue = new AtomicReference<>();
            this.wip = new AtomicInteger();
        }

        public void drain() {
            boolean z;
            int i;
            boolean z2;
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            nr7 nr7Var = this.actual;
            AtomicReference<Object> atomicReference = this.queue;
            int i2 = 1;
            do {
                long j = get();
                long j2 = 0;
                while (true) {
                    z = false;
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (nr7Var.isUnsubscribed()) {
                        atomicReference.lazySet(null);
                        return;
                    } else {
                        boolean z3 = this.done;
                        Object andSet = atomicReference.getAndSet(null);
                        if (andSet == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z3 && z2) {
                            Throwable th = this.error;
                            if (th != null) {
                                super.onError(th);
                                return;
                            } else {
                                super.onCompleted();
                                return;
                            }
                        } else if (z2) {
                            break;
                        } else {
                            nr7Var.onNext(NotificationLite.e(andSet));
                            j2++;
                        }
                    }
                }
                if (i == 0) {
                    if (nr7Var.isUnsubscribed()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z4 = this.done;
                    if (atomicReference.get() == null) {
                        z = true;
                    }
                    if (z4 && z) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            super.onError(th2);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    zz.i(this, j2);
                }
                i2 = this.wip.addAndGet(-i2);
            } while (i2 != 0);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onCompleted() {
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onNext(T t) {
            this.queue.set(NotificationLite.h(t));
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onRequested() {
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class NoOverflowBaseEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        public NoOverflowBaseEmitter(nr7 nr7Var) {
            super(nr7Var);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onNext(T t) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            if (get() != 0) {
                this.actual.onNext(t);
                zz.i(this, 1L);
                return;
            }
            onOverflow();
        }

        public abstract void onOverflow();
    }

    /* loaded from: classes5.dex */
    public static final class NoneEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        public NoneEmitter(nr7 nr7Var) {
            super(nr7Var);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, o.qd5
        public void onNext(T t) {
            long j;
            if (this.actual.isUnsubscribed()) {
                return;
            }
            this.actual.onNext(t);
            do {
                j = get();
                if (j == 0) {
                    return;
                }
            } while (!compareAndSet(j, j - 1));
        }
    }

    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Emitter.BackpressureMode.values().length];
            a = iArr;
            try {
                iArr[Emitter.BackpressureMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Emitter.BackpressureMode.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Emitter.BackpressureMode.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Emitter.BackpressureMode.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public OnSubscribeCreate(w3 w3Var, Emitter.BackpressureMode backpressureMode) {
        this.a = w3Var;
        this.b = backpressureMode;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        BaseEmitter noneEmitter;
        int i = a.a[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        noneEmitter = new BufferEmitter(nr7Var, jn6.d);
                    } else {
                        noneEmitter = new LatestEmitter(nr7Var);
                    }
                } else {
                    noneEmitter = new DropEmitter(nr7Var);
                }
            } else {
                noneEmitter = new ErrorEmitter(nr7Var);
            }
        } else {
            noneEmitter = new NoneEmitter(nr7Var);
        }
        nr7Var.add(noneEmitter);
        nr7Var.setProducer(noneEmitter);
        this.a.call(noneEmitter);
    }
}
