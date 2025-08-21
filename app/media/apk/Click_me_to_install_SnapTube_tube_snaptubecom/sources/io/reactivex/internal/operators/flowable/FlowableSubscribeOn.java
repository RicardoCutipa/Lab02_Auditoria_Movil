package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.iu6;
import o.j0;
import o.mr7;
import o.oo2;
import o.ro2;
import o.rr7;
import o.s96;
import o.yz;
/* loaded from: classes5.dex */
public final class FlowableSubscribeOn extends j0 {
    public final iu6 c;
    public final boolean d;

    /* loaded from: classes5.dex */
    public static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements ro2, rr7, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final mr7 downstream;
        final boolean nonScheduledRequests;
        s96 source;
        final iu6.c worker;
        final AtomicReference<rr7> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        /* loaded from: classes5.dex */
        public static final class a implements Runnable {
            public final rr7 a;
            public final long b;

            public a(rr7 rr7Var, long j) {
                this.a = rr7Var;
                this.b = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.request(this.b);
            }
        }

        public SubscribeOnSubscriber(mr7 mr7Var, iu6.c cVar, s96 s96Var, boolean z) {
            this.downstream = mr7Var;
            this.worker = cVar;
            this.source = s96Var;
            this.nonScheduledRequests = !z;
        }

        @Override // o.rr7
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // o.mr7
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // o.mr7
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // o.mr7
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // o.mr7
        public void onSubscribe(rr7 rr7Var) {
            if (SubscriptionHelper.setOnce(this.upstream, rr7Var)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, rr7Var);
                }
            }
        }

        @Override // o.rr7
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                rr7 rr7Var = this.upstream.get();
                if (rr7Var != null) {
                    requestUpstream(j, rr7Var);
                    return;
                }
                yz.a(this.requested, j);
                rr7 rr7Var2 = this.upstream.get();
                if (rr7Var2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, rr7Var2);
                    }
                }
            }
        }

        public void requestUpstream(long j, rr7 rr7Var) {
            if (!this.nonScheduledRequests && Thread.currentThread() != get()) {
                this.worker.b(new a(rr7Var, j));
            } else {
                rr7Var.request(j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            s96 s96Var = this.source;
            this.source = null;
            s96Var.a(this);
        }
    }

    public FlowableSubscribeOn(oo2 oo2Var, iu6 iu6Var, boolean z) {
        super(oo2Var);
        this.c = iu6Var;
        this.d = z;
    }

    @Override // o.oo2
    public void i(mr7 mr7Var) {
        iu6.c a = this.c.a();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(mr7Var, a, this.b, this.d);
        mr7Var.onSubscribe(subscribeOnSubscriber);
        a.b(subscribeOnSubscriber);
    }
}
