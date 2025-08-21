package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import o.co1;
import o.iu6;
import o.jc7;
import o.qc7;
import o.zb7;
/* loaded from: classes5.dex */
public final class SingleSubscribeOn extends zb7 {
    public final qc7 a;
    public final iu6 b;

    /* loaded from: classes5.dex */
    public static final class SubscribeOnObserver<T> extends AtomicReference<co1> implements jc7, co1, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final jc7 downstream;
        final qc7 source;
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnObserver(jc7 jc7Var, qc7 qc7Var) {
            this.downstream = jc7Var;
            this.source = qc7Var;
        }

        @Override // o.co1
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // o.co1
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // o.jc7
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // o.jc7
        public void onSubscribe(co1 co1Var) {
            DisposableHelper.setOnce(this, co1Var);
        }

        @Override // o.jc7
        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.a(this);
        }
    }

    public SingleSubscribeOn(qc7 qc7Var, iu6 iu6Var) {
        this.a = qc7Var;
        this.b = iu6Var;
    }

    @Override // o.zb7
    public void c(jc7 jc7Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(jc7Var, this.a);
        jc7Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.b.b(subscribeOnObserver));
    }
}
