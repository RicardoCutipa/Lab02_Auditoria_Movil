package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import o.co1;
import o.iu6;
import o.jc7;
import o.qc7;
import o.zb7;
/* loaded from: classes5.dex */
public final class SingleObserveOn extends zb7 {
    public final qc7 a;
    public final iu6 b;

    /* loaded from: classes5.dex */
    public static final class ObserveOnSingleObserver<T> extends AtomicReference<co1> implements jc7, co1, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        final jc7 downstream;
        Throwable error;
        final iu6 scheduler;
        T value;

        public ObserveOnSingleObserver(jc7 jc7Var, iu6 iu6Var) {
            this.downstream = jc7Var;
            this.scheduler = iu6Var;
        }

        @Override // o.co1
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // o.co1
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // o.jc7
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.b(this));
        }

        @Override // o.jc7
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.setOnce(this, co1Var)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // o.jc7
        public void onSuccess(T t) {
            this.value = t;
            DisposableHelper.replace(this, this.scheduler.b(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.downstream.onError(th);
            } else {
                this.downstream.onSuccess(this.value);
            }
        }
    }

    public SingleObserveOn(qc7 qc7Var, iu6 iu6Var) {
        this.a = qc7Var;
        this.b = iu6Var;
    }

    @Override // o.zb7
    public void c(jc7 jc7Var) {
        this.a.a(new ObserveOnSingleObserver(jc7Var, this.b));
    }
}
