package o;

import com.snaptube.ad.guardian.GuardianManager;
import io.intercom.android.sdk.models.carousel.ActionType;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.util.ArrayListSupplier;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public abstract class vc5 implements nd5 {
    public static vc5 D(long j, TimeUnit timeUnit) {
        return E(j, timeUnit, ou6.a());
    }

    public static vc5 E(long j, TimeUnit timeUnit, iu6 iu6Var) {
        sc5.d(timeUnit, "unit is null");
        sc5.d(iu6Var, "scheduler is null");
        return bn6.m(new ObservableTimer(Math.max(j, 0L), timeUnit, iu6Var));
    }

    public static int e() {
        return oo2.b();
    }

    public static vc5 f(jd5 jd5Var) {
        sc5.d(jd5Var, "source is null");
        return bn6.m(new ObservableCreate(jd5Var));
    }

    public static vc5 g() {
        return bn6.m(xc5.a);
    }

    public static vc5 l(Callable callable) {
        sc5.d(callable, "supplier is null");
        return bn6.m(new zc5(callable));
    }

    public static vc5 m(Iterable iterable) {
        sc5.d(iterable, "source is null");
        return bn6.m(new ad5(iterable));
    }

    public static vc5 n(s96 s96Var) {
        sc5.d(s96Var, "publisher is null");
        return bn6.m(new bd5(s96Var));
    }

    public static vc5 o(long j, long j2, TimeUnit timeUnit) {
        return p(j, j2, timeUnit, ou6.a());
    }

    public static vc5 p(long j, long j2, TimeUnit timeUnit, iu6 iu6Var) {
        sc5.d(timeUnit, "unit is null");
        sc5.d(iu6Var, "scheduler is null");
        return bn6.m(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, iu6Var));
    }

    public static vc5 q(Object obj) {
        sc5.d(obj, "item is null");
        return bn6.m(new io.reactivex.internal.operators.observable.a(obj));
    }

    public abstract void A(pd5 pd5Var);

    public final vc5 B(iu6 iu6Var) {
        sc5.d(iu6Var, "scheduler is null");
        return bn6.m(new ObservableSubscribeOn(this, iu6Var));
    }

    public final vc5 C(f26 f26Var) {
        sc5.d(f26Var, "predicate is null");
        return bn6.m(new od5(this, f26Var));
    }

    @Override // o.nd5
    public final void a(pd5 pd5Var) {
        sc5.d(pd5Var, "observer is null");
        try {
            pd5 v = bn6.v(this, pd5Var);
            sc5.d(v, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            A(v);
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

    public final vc5 b(int i) {
        return c(i, i);
    }

    public final vc5 c(int i, int i2) {
        return d(i, i2, ArrayListSupplier.asCallable());
    }

    public final vc5 d(int i, int i2, Callable callable) {
        sc5.e(i, GuardianManager.COUNT);
        sc5.e(i2, ActionType.SKIP);
        sc5.d(callable, "bufferSupplier is null");
        return bn6.m(new ObservableBuffer(this, i, i2, callable));
    }

    public final vc5 h(kv2 kv2Var) {
        return i(kv2Var, false);
    }

    public final vc5 i(kv2 kv2Var, boolean z) {
        return j(kv2Var, z, Integer.MAX_VALUE);
    }

    public final vc5 j(kv2 kv2Var, boolean z, int i) {
        return k(kv2Var, z, i, e());
    }

    public final vc5 k(kv2 kv2Var, boolean z, int i, int i2) {
        sc5.d(kv2Var, "mapper is null");
        sc5.e(i, "maxConcurrency");
        sc5.e(i2, "bufferSize");
        if (this instanceof ir6) {
            Object call = ((ir6) this).call();
            if (call == null) {
                return g();
            }
            return ObservableScalarXMap.a(call, kv2Var);
        }
        return bn6.m(new ObservableFlatMap(this, kv2Var, z, i, i2));
    }

    public final vc5 r(kv2 kv2Var) {
        sc5.d(kv2Var, "mapper is null");
        return bn6.m(new id5(this, kv2Var));
    }

    public final vc5 s(iu6 iu6Var) {
        return t(iu6Var, false, e());
    }

    public final vc5 t(iu6 iu6Var, boolean z, int i) {
        sc5.d(iu6Var, "scheduler is null");
        sc5.e(i, "bufferSize");
        return bn6.m(new ObservableObserveOn(this, iu6Var, z, i));
    }

    public final m21 u() {
        return ObservablePublish.H(this);
    }

    public final vc5 v() {
        return u().G();
    }

    public final co1 w(l31 l31Var) {
        return z(l31Var, yv2.f, yv2.c, yv2.a());
    }

    public final co1 x(l31 l31Var, l31 l31Var2) {
        return z(l31Var, l31Var2, yv2.c, yv2.a());
    }

    public final co1 y(l31 l31Var, l31 l31Var2, x3 x3Var) {
        return z(l31Var, l31Var2, x3Var, yv2.a());
    }

    public final co1 z(l31 l31Var, l31 l31Var2, x3 x3Var, l31 l31Var3) {
        sc5.d(l31Var, "onNext is null");
        sc5.d(l31Var2, "onError is null");
        sc5.d(x3Var, "onComplete is null");
        sc5.d(l31Var3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(l31Var, l31Var2, x3Var, l31Var3);
        a(lambdaObserver);
        return lambdaObserver;
    }
}
