package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import o.a62;
import o.bn6;
import o.db6;
import o.iu6;
import o.j0;
import o.mr7;
import o.ob7;
import o.oo2;
import o.ro2;
import o.rr7;
import o.yz;
/* loaded from: classes5.dex */
public final class FlowableObserveOn extends j0 {
    public final iu6 c;
    public final boolean d;
    public final int e;

    /* loaded from: classes5.dex */
    public static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements ro2, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        boolean outputFused;
        final int prefetch;
        long produced;
        ob7 queue;
        final AtomicLong requested = new AtomicLong();
        int sourceMode;
        rr7 upstream;
        final iu6.c worker;

        public BaseObserveOnSubscriber(iu6.c cVar, boolean z, int i) {
            this.worker = cVar;
            this.delayError = z;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, o.rr7
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public final boolean checkTerminated(boolean z, boolean z2, mr7 mr7Var) {
            if (this.cancelled) {
                clear();
                return true;
            } else if (z) {
                if (this.delayError) {
                    if (z2) {
                        this.cancelled = true;
                        Throwable th = this.error;
                        if (th != null) {
                            mr7Var.onError(th);
                        } else {
                            mr7Var.onComplete();
                        }
                        this.worker.dispose();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.cancelled = true;
                    clear();
                    mr7Var.onError(th2);
                    this.worker.dispose();
                    return true;
                } else if (z2) {
                    this.cancelled = true;
                    mr7Var.onComplete();
                    this.worker.dispose();
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, o.ob7
        public final void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, o.ob7
        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // o.mr7
        public final void onComplete() {
            if (!this.done) {
                this.done = true;
                trySchedule();
            }
        }

        @Override // o.mr7
        public final void onError(Throwable th) {
            if (this.done) {
                bn6.p(th);
                return;
            }
            this.error = th;
            this.done = true;
            trySchedule();
        }

        @Override // o.mr7
        public final void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                trySchedule();
                return;
            }
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                this.error = new MissingBackpressureException("Queue is full?!");
                this.done = true;
            }
            trySchedule();
        }

        @Override // o.mr7
        public abstract /* synthetic */ void onSubscribe(@NonNull rr7 rr7Var);

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, o.ob7
        @Nullable
        public abstract /* synthetic */ Object poll() throws Exception;

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, o.rr7
        public final void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                yz.a(this.requested, j);
                trySchedule();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, o.bb6
        public final int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.outputFused) {
                runBackfused();
            } else if (this.sourceMode == 1) {
                runSync();
            } else {
                runAsync();
            }
        }

        public abstract void runAsync();

        public abstract void runBackfused();

        public abstract void runSync();

        public final void trySchedule() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.worker.b(this);
        }
    }

    /* loaded from: classes5.dex */
    public static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements ro2 {
        private static final long serialVersionUID = -4547113800637756442L;
        final mr7 downstream;

        public ObserveOnSubscriber(mr7 mr7Var, iu6.c cVar, boolean z, int i) {
            super(cVar, z, i);
            this.downstream = mr7Var;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, o.mr7
        public void onSubscribe(rr7 rr7Var) {
            if (SubscriptionHelper.validate(this.upstream, rr7Var)) {
                this.upstream = rr7Var;
                if (rr7Var instanceof db6) {
                    db6 db6Var = (db6) rr7Var;
                    int requestFusion = db6Var.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = db6Var;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = db6Var;
                        this.downstream.onSubscribe(this);
                        rr7Var.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                rr7Var.request(this.prefetch);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, o.ob7
        @Nullable
        public T poll() throws Exception {
            T t = (T) this.queue.poll();
            if (t != null && this.sourceMode != 1) {
                long j = this.produced + 1;
                if (j == this.limit) {
                    this.produced = 0L;
                    this.upstream.request(j);
                } else {
                    this.produced = j;
                }
            }
            return t;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runAsync() {
            int i;
            boolean z;
            mr7 mr7Var = this.downstream;
            ob7 ob7Var = this.queue;
            long j = this.produced;
            int i2 = 1;
            while (true) {
                long j2 = this.requested.get();
                while (true) {
                    i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z2 = this.done;
                    try {
                        Object poll = ob7Var.poll();
                        if (poll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (checkTerminated(z2, z, mr7Var)) {
                            return;
                        }
                        if (z) {
                            break;
                        }
                        mr7Var.onNext(poll);
                        j++;
                        if (j == this.limit) {
                            if (j2 != Long.MAX_VALUE) {
                                j2 = this.requested.addAndGet(-j);
                            }
                            this.upstream.request(j);
                            j = 0;
                        }
                    } catch (Throwable th) {
                        a62.b(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        ob7Var.clear();
                        mr7Var.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (i == 0 && checkTerminated(this.done, ob7Var.isEmpty(), mr7Var)) {
                    return;
                }
                int i3 = get();
                if (i2 == i3) {
                    this.produced = j;
                    i2 = addAndGet(-i2);
                    if (i2 == 0) {
                        return;
                    }
                } else {
                    i2 = i3;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runBackfused() {
            int i = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                this.downstream.onNext(null);
                if (z) {
                    this.cancelled = true;
                    Throwable th = this.error;
                    if (th != null) {
                        this.downstream.onError(th);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runSync() {
            mr7 mr7Var = this.downstream;
            ob7 ob7Var = this.queue;
            long j = this.produced;
            int i = 1;
            while (true) {
                long j2 = this.requested.get();
                while (j != j2) {
                    try {
                        Object poll = ob7Var.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (poll == null) {
                            this.cancelled = true;
                            mr7Var.onComplete();
                            this.worker.dispose();
                            return;
                        }
                        mr7Var.onNext(poll);
                        j++;
                    } catch (Throwable th) {
                        a62.b(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        mr7Var.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (ob7Var.isEmpty()) {
                    this.cancelled = true;
                    mr7Var.onComplete();
                    this.worker.dispose();
                    return;
                }
                int i2 = get();
                if (i == i2) {
                    this.produced = j;
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    i = i2;
                }
            }
        }
    }

    public FlowableObserveOn(oo2 oo2Var, iu6 iu6Var, boolean z, int i) {
        super(oo2Var);
        this.c = iu6Var;
        this.d = z;
        this.e = i;
    }

    @Override // o.oo2
    public void i(mr7 mr7Var) {
        this.b.h(new ObserveOnSubscriber(mr7Var, this.c.a(), this.d, this.e));
    }
}
