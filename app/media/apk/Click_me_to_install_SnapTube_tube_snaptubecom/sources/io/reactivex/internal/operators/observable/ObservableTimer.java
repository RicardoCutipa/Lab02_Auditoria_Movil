package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import o.co1;
import o.iu6;
import o.pd5;
import o.vc5;
/* loaded from: classes5.dex */
public final class ObservableTimer extends vc5 {
    public final iu6 a;
    public final long b;
    public final TimeUnit c;

    /* loaded from: classes5.dex */
    public static final class TimerObserver extends AtomicReference<co1> implements co1, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        final pd5 downstream;

        public TimerObserver(pd5 pd5Var) {
            this.downstream = pd5Var;
        }

        @Override // o.co1
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // o.co1
        public boolean isDisposed() {
            if (get() == DisposableHelper.DISPOSED) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!isDisposed()) {
                this.downstream.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
            }
        }

        public void setResource(co1 co1Var) {
            DisposableHelper.trySet(this, co1Var);
        }
    }

    public ObservableTimer(long j, TimeUnit timeUnit, iu6 iu6Var) {
        this.b = j;
        this.c = timeUnit;
        this.a = iu6Var;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        TimerObserver timerObserver = new TimerObserver(pd5Var);
        pd5Var.onSubscribe(timerObserver);
        timerObserver.setResource(this.a.c(timerObserver, this.b, this.c));
    }
}
