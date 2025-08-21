package o;

import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public final class zc5 extends vc5 implements Callable {
    public final Callable a;

    public zc5(Callable callable) {
        this.a = callable;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(pd5Var);
        pd5Var.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            deferredScalarDisposable.complete(sc5.d(this.a.call(), "Callable returned null"));
        } catch (Throwable th) {
            a62.b(th);
            if (!deferredScalarDisposable.isDisposed()) {
                pd5Var.onError(th);
            } else {
                bn6.p(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return sc5.d(this.a.call(), "The callable returned a null value");
    }
}
