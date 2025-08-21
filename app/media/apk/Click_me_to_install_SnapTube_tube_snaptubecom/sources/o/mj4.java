package o;

import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public final class mj4 extends lj4 implements Callable {
    public final Callable a;

    public mj4(Callable callable) {
        this.a = callable;
    }

    @Override // o.lj4
    public void c(nj4 nj4Var) {
        co1 b = io.reactivex.disposables.a.b();
        nj4Var.onSubscribe(b);
        if (!b.isDisposed()) {
            try {
                Object call = this.a.call();
                if (!b.isDisposed()) {
                    if (call == null) {
                        nj4Var.onComplete();
                    } else {
                        nj4Var.onSuccess(call);
                    }
                }
            } catch (Throwable th) {
                a62.b(th);
                if (!b.isDisposed()) {
                    nj4Var.onError(th);
                } else {
                    bn6.p(th);
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.a.call();
    }
}
