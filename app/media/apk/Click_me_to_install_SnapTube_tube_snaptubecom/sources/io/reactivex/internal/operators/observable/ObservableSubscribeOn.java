package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import o.c1;
import o.co1;
import o.iu6;
import o.nd5;
import o.pd5;
/* loaded from: classes5.dex */
public final class ObservableSubscribeOn extends c1 {
    public final iu6 b;

    /* loaded from: classes5.dex */
    public static final class SubscribeOnObserver<T> extends AtomicReference<co1> implements pd5, co1 {
        private static final long serialVersionUID = 8094547886072529208L;
        final pd5 downstream;
        final AtomicReference<co1> upstream = new AtomicReference<>();

        public SubscribeOnObserver(pd5 pd5Var) {
            this.downstream = pd5Var;
        }

        @Override // o.co1
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
        }

        @Override // o.co1
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // o.pd5
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // o.pd5
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            DisposableHelper.setOnce(this.upstream, co1Var);
        }

        public void setDisposable(co1 co1Var) {
            DisposableHelper.setOnce(this, co1Var);
        }
    }

    /* loaded from: classes5.dex */
    public final class a implements Runnable {
        public final SubscribeOnObserver a;

        public a(SubscribeOnObserver subscribeOnObserver) {
            this.a = subscribeOnObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObservableSubscribeOn.this.a.a(this.a);
        }
    }

    public ObservableSubscribeOn(nd5 nd5Var, iu6 iu6Var) {
        super(nd5Var);
        this.b = iu6Var;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(pd5Var);
        pd5Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.setDisposable(this.b.b(new a(subscribeOnObserver)));
    }
}
