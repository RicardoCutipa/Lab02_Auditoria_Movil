package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.b13;
import o.mr7;
import o.ro2;
import o.rr7;
/* loaded from: classes5.dex */
public class StrictSubscriber<T> extends AtomicInteger implements ro2, rr7 {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final mr7 downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<rr7> upstream = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(mr7 mr7Var) {
        this.downstream = mr7Var;
    }

    @Override // o.rr7
    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }

    @Override // o.mr7
    public void onComplete() {
        this.done = true;
        b13.a(this.downstream, this, this.error);
    }

    @Override // o.mr7
    public void onError(Throwable th) {
        this.done = true;
        b13.b(this.downstream, th, this, this.error);
    }

    @Override // o.mr7
    public void onNext(T t) {
        b13.c(this.downstream, t, this, this.error);
    }

    @Override // o.mr7
    public void onSubscribe(rr7 rr7Var) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, rr7Var);
            return;
        }
        rr7Var.cancel();
        cancel();
        onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    @Override // o.rr7
    public void request(long j) {
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
            return;
        }
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }
}
