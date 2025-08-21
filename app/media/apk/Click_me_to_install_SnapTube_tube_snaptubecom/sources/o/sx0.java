package o;

import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public final class sx0 extends ox0 {
    public final Callable a;

    public sx0(Callable callable) {
        this.a = callable;
    }

    @Override // o.ox0
    public void c(vx0 vx0Var) {
        co1 b = io.reactivex.disposables.a.b();
        vx0Var.onSubscribe(b);
        try {
            this.a.call();
            if (!b.isDisposed()) {
                vx0Var.onComplete();
            }
        } catch (Throwable th) {
            a62.b(th);
            if (!b.isDisposed()) {
                vx0Var.onError(th);
            } else {
                bn6.p(th);
            }
        }
    }
}
