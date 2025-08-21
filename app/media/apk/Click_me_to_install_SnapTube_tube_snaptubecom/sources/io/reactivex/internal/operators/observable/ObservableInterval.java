package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import o.co1;
import o.iu6;
import o.n78;
import o.pd5;
import o.vc5;
/* loaded from: classes5.dex */
public final class ObservableInterval extends vc5 {
    public final iu6 a;
    public final long b;
    public final long c;
    public final TimeUnit d;

    /* loaded from: classes5.dex */
    public static final class IntervalObserver extends AtomicReference<co1> implements co1, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        long count;
        final pd5 downstream;

        public IntervalObserver(pd5 pd5Var) {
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
            if (get() != DisposableHelper.DISPOSED) {
                pd5 pd5Var = this.downstream;
                long j = this.count;
                this.count = 1 + j;
                pd5Var.onNext(Long.valueOf(j));
            }
        }

        public void setResource(co1 co1Var) {
            DisposableHelper.setOnce(this, co1Var);
        }
    }

    public ObservableInterval(long j, long j2, TimeUnit timeUnit, iu6 iu6Var) {
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.a = iu6Var;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        IntervalObserver intervalObserver = new IntervalObserver(pd5Var);
        pd5Var.onSubscribe(intervalObserver);
        iu6 iu6Var = this.a;
        if (iu6Var instanceof n78) {
            iu6.c a = iu6Var.a();
            intervalObserver.setResource(a);
            a.d(intervalObserver, this.b, this.c, this.d);
            return;
        }
        intervalObserver.setResource(iu6Var.d(intervalObserver, this.b, this.c, this.d));
    }
}
