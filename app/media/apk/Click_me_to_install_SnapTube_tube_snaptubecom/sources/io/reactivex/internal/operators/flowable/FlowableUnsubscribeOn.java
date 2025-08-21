package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import o.bn6;
import o.iu6;
import o.j0;
import o.mr7;
import o.oo2;
import o.ro2;
import o.rr7;
/* loaded from: classes5.dex */
public final class FlowableUnsubscribeOn extends j0 {
    public final iu6 c;

    /* loaded from: classes5.dex */
    public static final class UnsubscribeSubscriber<T> extends AtomicBoolean implements ro2, rr7 {
        private static final long serialVersionUID = 1015244841293359600L;
        final mr7 downstream;
        final iu6 scheduler;
        rr7 upstream;

        /* loaded from: classes5.dex */
        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnsubscribeSubscriber.this.upstream.cancel();
            }
        }

        public UnsubscribeSubscriber(mr7 mr7Var, iu6 iu6Var) {
            this.downstream = mr7Var;
            this.scheduler = iu6Var;
        }

        @Override // o.rr7
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.scheduler.b(new a());
            }
        }

        @Override // o.mr7
        public void onComplete() {
            if (!get()) {
                this.downstream.onComplete();
            }
        }

        @Override // o.mr7
        public void onError(Throwable th) {
            if (get()) {
                bn6.p(th);
            } else {
                this.downstream.onError(th);
            }
        }

        @Override // o.mr7
        public void onNext(T t) {
            if (!get()) {
                this.downstream.onNext(t);
            }
        }

        @Override // o.mr7
        public void onSubscribe(rr7 rr7Var) {
            if (SubscriptionHelper.validate(this.upstream, rr7Var)) {
                this.upstream = rr7Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // o.rr7
        public void request(long j) {
            this.upstream.request(j);
        }
    }

    public FlowableUnsubscribeOn(oo2 oo2Var, iu6 iu6Var) {
        super(oo2Var);
        this.c = iu6Var;
    }

    @Override // o.oo2
    public void i(mr7 mr7Var) {
        this.b.h(new UnsubscribeSubscriber(mr7Var, this.c));
    }
}
