package o;

import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public abstract class ox0 {
    public static ox0 a(Callable callable) {
        sc5.d(callable, "callable is null");
        return bn6.i(new sx0(callable));
    }

    public static NullPointerException d(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    public final void b(vx0 vx0Var) {
        sc5.d(vx0Var, "observer is null");
        try {
            vx0 t = bn6.t(this, vx0Var);
            sc5.d(t, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            c(t);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            a62.b(th);
            bn6.p(th);
            throw d(th);
        }
    }

    public abstract void c(vx0 vx0Var);
}
