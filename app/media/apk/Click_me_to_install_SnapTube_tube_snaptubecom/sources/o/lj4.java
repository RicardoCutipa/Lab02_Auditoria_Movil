package o;

import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public abstract class lj4 implements oj4 {
    public static lj4 b(Callable callable) {
        sc5.d(callable, "callable is null");
        return bn6.l(new mj4(callable));
    }

    @Override // o.oj4
    public final void a(nj4 nj4Var) {
        sc5.d(nj4Var, "observer is null");
        nj4 u = bn6.u(this, nj4Var);
        sc5.d(u, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            c(u);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            a62.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void c(nj4 nj4Var);
}
