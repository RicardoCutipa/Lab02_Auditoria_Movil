package o;

import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn;
import io.reactivex.internal.subscribers.StrictSubscriber;
/* loaded from: classes5.dex */
public abstract class oo2 implements s96 {
    public static final int a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static int b() {
        return a;
    }

    public static oo2 c(qo2 qo2Var, BackpressureStrategy backpressureStrategy) {
        sc5.d(qo2Var, "source is null");
        sc5.d(backpressureStrategy, "mode is null");
        return bn6.k(new FlowableCreate(qo2Var, backpressureStrategy));
    }

    @Override // o.s96
    public final void a(mr7 mr7Var) {
        if (mr7Var instanceof ro2) {
            h((ro2) mr7Var);
            return;
        }
        sc5.d(mr7Var, "s is null");
        h(new StrictSubscriber(mr7Var));
    }

    public final oo2 d(kv2 kv2Var) {
        return e(kv2Var, false, Integer.MAX_VALUE);
    }

    public final oo2 e(kv2 kv2Var, boolean z, int i) {
        sc5.d(kv2Var, "mapper is null");
        sc5.e(i, "maxConcurrency");
        return bn6.k(new FlowableFlatMapMaybe(this, kv2Var, z, i));
    }

    public final oo2 f(iu6 iu6Var) {
        return g(iu6Var, false, b());
    }

    public final oo2 g(iu6 iu6Var, boolean z, int i) {
        sc5.d(iu6Var, "scheduler is null");
        sc5.e(i, "bufferSize");
        return bn6.k(new FlowableObserveOn(this, iu6Var, z, i));
    }

    public final void h(ro2 ro2Var) {
        sc5.d(ro2Var, "s is null");
        try {
            mr7 x = bn6.x(this, ro2Var);
            sc5.d(x, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            i(x);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            a62.b(th);
            bn6.p(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void i(mr7 mr7Var);

    public final oo2 j(iu6 iu6Var) {
        sc5.d(iu6Var, "scheduler is null");
        return k(iu6Var, !(this instanceof FlowableCreate));
    }

    public final oo2 k(iu6 iu6Var, boolean z) {
        sc5.d(iu6Var, "scheduler is null");
        return bn6.k(new FlowableSubscribeOn(this, iu6Var, z));
    }

    public final oo2 l(iu6 iu6Var) {
        sc5.d(iu6Var, "scheduler is null");
        return bn6.k(new FlowableUnsubscribeOn(this, iu6Var));
    }
}
