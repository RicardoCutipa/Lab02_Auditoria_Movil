package o;

import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
/* loaded from: classes5.dex */
public abstract class zb7 implements qc7 {
    @Override // o.qc7
    public final void a(jc7 jc7Var) {
        sc5.d(jc7Var, "observer is null");
        jc7 w = bn6.w(this, jc7Var);
        sc5.d(w, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            c(w);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            a62.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final zb7 b(iu6 iu6Var) {
        sc5.d(iu6Var, "scheduler is null");
        return bn6.n(new SingleObserveOn(this, iu6Var));
    }

    public abstract void c(jc7 jc7Var);

    public final zb7 d(iu6 iu6Var) {
        sc5.d(iu6Var, "scheduler is null");
        return bn6.n(new SingleSubscribeOn(this, iu6Var));
    }
}
