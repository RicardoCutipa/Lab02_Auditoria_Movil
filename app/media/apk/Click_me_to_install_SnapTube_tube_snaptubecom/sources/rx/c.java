package rx;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import o.ag5;
import o.aj5;
import o.b62;
import o.bg5;
import o.bj5;
import o.cg5;
import o.cj5;
import o.dg5;
import o.ds7;
import o.fb0;
import o.fg5;
import o.gg5;
import o.hg5;
import o.ig5;
import o.ii5;
import o.jg5;
import o.ji5;
import o.jn6;
import o.kg5;
import o.ki5;
import o.l21;
import o.lg5;
import o.li5;
import o.m4;
import o.mi5;
import o.ni5;
import o.nr7;
import o.oi5;
import o.pi5;
import o.pu2;
import o.pu6;
import o.qd5;
import o.qi5;
import o.qr7;
import o.qu2;
import o.ri5;
import o.ru2;
import o.sd5;
import o.si5;
import o.su2;
import o.t4;
import o.ti5;
import o.u4;
import o.ui5;
import o.v3;
import o.vi5;
import o.w3;
import o.wi5;
import o.xf5;
import o.xi5;
import o.xm6;
import o.xv2;
import o.yf5;
import o.yi5;
import o.yq6;
import o.zf5;
import o.zi5;
import rx.Emitter;
import rx.exceptions.OnErrorFailedException;
import rx.internal.operators.CachedObservable;
import rx.internal.operators.EmptyObservableHolder;
import rx.internal.operators.OnSubscribeCombineLatest;
import rx.internal.operators.OnSubscribeCreate;
import rx.internal.operators.OnSubscribeFromArray;
import rx.internal.operators.OnSubscribeFromIterable;
import rx.internal.operators.OnSubscribeRange;
import rx.internal.operators.OperatorBufferWithSize;
import rx.internal.operators.OperatorMerge;
import rx.internal.operators.OperatorOnBackpressureLatest;
import rx.internal.operators.OperatorPublish;
import rx.internal.operators.OperatorReplay;
import rx.internal.operators.OperatorZip;
import rx.internal.util.InternalObservableUtils;
import rx.internal.util.ScalarSynchronousObservable;
import rx.internal.util.UtilityFunctions;
/* loaded from: classes5.dex */
public class c<T> {
    public final a a;

    /* loaded from: classes5.dex */
    public interface a extends w3 {
    }

    /* loaded from: classes5.dex */
    public interface b extends pu2 {
    }

    /* renamed from: rx.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0596c extends pu2 {
    }

    public c(a aVar) {
        this.a = aVar;
    }

    public static c A() {
        return EmptyObservableHolder.instance();
    }

    public static c B(Throwable th) {
        return Q0(new ig5(th));
    }

    public static c I(Iterable iterable) {
        return Q0(new OnSubscribeFromIterable(iterable));
    }

    public static c J(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return A();
        }
        if (length == 1) {
            return O(objArr[0]);
        }
        return Q0(new OnSubscribeFromArray(objArr));
    }

    public static c K(Callable callable) {
        return Q0(new ag5(callable));
    }

    public static c K0(long j, TimeUnit timeUnit) {
        return L0(j, timeUnit, pu6.a());
    }

    public static c L0(long j, TimeUnit timeUnit, d dVar) {
        return Q0(new kg5(j, timeUnit, dVar));
    }

    public static c M(long j, long j2, TimeUnit timeUnit) {
        return N(j, j2, timeUnit, pu6.a());
    }

    public static c N(long j, long j2, TimeUnit timeUnit, d dVar) {
        return Q0(new lg5(j, j2, timeUnit, dVar));
    }

    public static c O(Object obj) {
        return ScalarSynchronousObservable.V0(obj);
    }

    public static c P(Object obj, Object obj2) {
        return J(new Object[]{obj, obj2});
    }

    public static c Q0(a aVar) {
        return new c(xm6.h(aVar));
    }

    public static c S0(c cVar, c cVar2, qu2 qu2Var) {
        return O(new c[]{cVar, cVar2}).R(new OperatorZip(qu2Var));
    }

    public static c T(c cVar) {
        if (cVar.getClass() == ScalarSynchronousObservable.class) {
            return ((ScalarSynchronousObservable) cVar).Y0(UtilityFunctions.b());
        }
        return cVar.R(OperatorMerge.b(false));
    }

    public static c T0(c cVar, c cVar2, c cVar3, ru2 ru2Var) {
        return O(new c[]{cVar, cVar2, cVar3}).R(new OperatorZip(ru2Var));
    }

    public static c U(c cVar, c cVar2, c cVar3, c cVar4) {
        return V(new c[]{cVar, cVar2, cVar3, cVar4});
    }

    public static c V(c[] cVarArr) {
        return T(J(cVarArr));
    }

    public static c e(List list, su2 su2Var) {
        return Q0(new OnSubscribeCombineLatest(list, su2Var));
    }

    public static c f(c cVar, c cVar2, qu2 qu2Var) {
        return e(Arrays.asList(cVar, cVar2), xv2.a(qu2Var));
    }

    public static c g0(int i, int i2) {
        if (i2 >= 0) {
            if (i2 == 0) {
                return A();
            }
            if (i <= Integer.MIN_VALUE - i2) {
                if (i2 == 1) {
                    return O(Integer.valueOf(i));
                }
                return Q0(new OnSubscribeRange(i, (i2 - 1) + i));
            }
            throw new IllegalArgumentException("start + count can not exceed Integer.MAX_VALUE");
        }
        throw new IllegalArgumentException("Count can not be negative");
    }

    public static c h(Iterable iterable) {
        return i(I(iterable));
    }

    public static c i(c cVar) {
        return cVar.k(UtilityFunctions.b());
    }

    public static c j(c cVar, c cVar2) {
        return i(P(cVar, cVar2));
    }

    public static c l(w3 w3Var, Emitter.BackpressureMode backpressureMode) {
        return Q0(new OnSubscribeCreate(w3Var, backpressureMode));
    }

    public static c m(a aVar) {
        return new c(xm6.h(aVar));
    }

    public static qr7 w0(nr7 nr7Var, c cVar) {
        if (nr7Var != null) {
            if (cVar.a != null) {
                nr7Var.onStart();
                if (!(nr7Var instanceof yq6)) {
                    nr7Var = new yq6(nr7Var);
                }
                try {
                    xm6.o(cVar, cVar.a).call(nr7Var);
                    return xm6.n(nr7Var);
                } catch (Throwable th) {
                    b62.e(th);
                    if (nr7Var.isUnsubscribed()) {
                        xm6.j(xm6.l(th));
                    } else {
                        try {
                            nr7Var.onError(xm6.l(th));
                        } catch (Throwable th2) {
                            b62.e(th2);
                            OnErrorFailedException onErrorFailedException = new OnErrorFailedException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                            xm6.l(onErrorFailedException);
                            throw onErrorFailedException;
                        }
                    }
                    return ds7.c();
                }
            }
            throw new IllegalStateException("onSubscribe function can not be null.");
        }
        throw new IllegalArgumentException("subscriber can not be null");
    }

    public final c A0(int i) {
        return R(new yi5(i));
    }

    public final c B0(pu2 pu2Var) {
        return C(pu2Var).A0(1);
    }

    public final c C(pu2 pu2Var) {
        return Q0(new zf5(this, pu2Var));
    }

    public final c C0(int i) {
        if (i == 0) {
            return L();
        }
        if (i == 1) {
            return Q0(new hg5(this));
        }
        return R(new zi5(i));
    }

    public final c D() {
        return A0(1).p0();
    }

    public final c D0(c cVar) {
        return R(new aj5(cVar));
    }

    public final c E(pu2 pu2Var) {
        return B0(pu2Var).p0();
    }

    public final c E0(long j, TimeUnit timeUnit) {
        return F0(j, timeUnit, pu6.a());
    }

    public final c F(pu2 pu2Var) {
        if (getClass() == ScalarSynchronousObservable.class) {
            return ((ScalarSynchronousObservable) this).Y0(pu2Var);
        }
        return T(S(pu2Var));
    }

    public final c F0(long j, TimeUnit timeUnit, d dVar) {
        return R(new bj5(j, timeUnit, dVar));
    }

    public final c G(pu2 pu2Var) {
        return H(pu2Var, jn6.d);
    }

    public final c G0(long j, TimeUnit timeUnit) {
        return m0(j, timeUnit);
    }

    public final c H(pu2 pu2Var, int i) {
        return rx.internal.operators.a.b(this, pu2Var, i);
    }

    public final c H0(long j, TimeUnit timeUnit, d dVar) {
        return n0(j, timeUnit, dVar);
    }

    public final c I0(long j, TimeUnit timeUnit) {
        return J0(j, timeUnit, null, pu6.a());
    }

    public final c J0(long j, TimeUnit timeUnit, c cVar, d dVar) {
        return Q0(new jg5(this, j, timeUnit, dVar, cVar));
    }

    public final c L() {
        return R(pi5.b());
    }

    public final fb0 M0() {
        return fb0.c(this);
    }

    public rx.b N0() {
        return rx.b.d(this);
    }

    public final c O0() {
        return R(cj5.b());
    }

    public e P0() {
        return new e(fg5.b(this));
    }

    public final c Q() {
        return C0(1).p0();
    }

    public final c R(b bVar) {
        return Q0(new bg5(this.a, bVar));
    }

    public final qr7 R0(nr7 nr7Var) {
        try {
            nr7Var.onStart();
            xm6.o(this, this.a).call(nr7Var);
            return xm6.n(nr7Var);
        } catch (Throwable th) {
            b62.e(th);
            try {
                nr7Var.onError(xm6.l(th));
                return ds7.c();
            } catch (Throwable th2) {
                b62.e(th2);
                OnErrorFailedException onErrorFailedException = new OnErrorFailedException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                xm6.l(onErrorFailedException);
                throw onErrorFailedException;
            }
        }
    }

    public final c S(pu2 pu2Var) {
        return Q0(new cg5(this, pu2Var));
    }

    public final c U0(c cVar, qu2 qu2Var) {
        return S0(this, cVar, qu2Var);
    }

    public final c W(d dVar) {
        return X(dVar, jn6.d);
    }

    public final c X(d dVar, int i) {
        return Y(dVar, false, i);
    }

    public final c Y(d dVar, boolean z, int i) {
        if (this instanceof ScalarSynchronousObservable) {
            return ((ScalarSynchronousObservable) this).Z0(dVar);
        }
        return R(new qi5(dVar, z, i));
    }

    public final c Z() {
        return R(ri5.b());
    }

    public final c a() {
        return R(ii5.b());
    }

    public final c a0() {
        return R(si5.b());
    }

    public final c b(int i) {
        return c(i, i);
    }

    public final c b0() {
        return R(OperatorOnBackpressureLatest.b());
    }

    public final c c(int i, int i2) {
        return R(new OperatorBufferWithSize(i, i2));
    }

    public final c c0(pu2 pu2Var) {
        return R(new ti5(pu2Var));
    }

    public final c d() {
        return CachedObservable.V0(this);
    }

    public final c d0(c cVar) {
        return R(ti5.b(cVar));
    }

    public final c e0(pu2 pu2Var) {
        return R(ti5.c(pu2Var));
    }

    public final l21 f0() {
        return OperatorPublish.b1(this);
    }

    public c g(InterfaceC0596c interfaceC0596c) {
        return (c) interfaceC0596c.call(this);
    }

    public final l21 h0() {
        return OperatorReplay.b1(this);
    }

    public final l21 i0(int i) {
        return OperatorReplay.c1(this, i);
    }

    public final l21 j0(int i, long j, TimeUnit timeUnit, d dVar) {
        if (i >= 0) {
            return OperatorReplay.e1(this, j, timeUnit, dVar, i);
        }
        throw new IllegalArgumentException("bufferSize < 0");
    }

    public final c k(pu2 pu2Var) {
        if (this instanceof ScalarSynchronousObservable) {
            return ((ScalarSynchronousObservable) this).Y0(pu2Var);
        }
        return Q0(new xf5(this, pu2Var, 2, 0));
    }

    public final l21 k0(long j, TimeUnit timeUnit, d dVar) {
        return OperatorReplay.d1(this, j, timeUnit, dVar);
    }

    public final c l0(long j) {
        return dg5.b(this, j);
    }

    public final c m0(long j, TimeUnit timeUnit) {
        return n0(j, timeUnit, pu6.a());
    }

    public final c n(long j, TimeUnit timeUnit) {
        return o(j, timeUnit, pu6.a());
    }

    public final c n0(long j, TimeUnit timeUnit, d dVar) {
        return R(new ui5(j, timeUnit, dVar));
    }

    public final c o(long j, TimeUnit timeUnit, d dVar) {
        return R(new ji5(j, timeUnit, dVar));
    }

    public final c o0() {
        return f0().a1();
    }

    public final c p(Object obj) {
        return z0(O(obj));
    }

    public final c p0() {
        return R(vi5.b());
    }

    public final c q(long j, TimeUnit timeUnit) {
        return r(j, timeUnit, pu6.a());
    }

    public final c q0(int i) {
        return R(new wi5(i));
    }

    public final c r(long j, TimeUnit timeUnit, d dVar) {
        return R(new ki5(j, timeUnit, dVar));
    }

    public final qr7 r0(w3 w3Var) {
        if (w3Var != null) {
            return v0(new t4(w3Var, InternalObservableUtils.ERROR_NOT_IMPLEMENTED, u4.a()));
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final c s() {
        return R(li5.b());
    }

    public final qr7 s0(w3 w3Var, w3 w3Var2) {
        if (w3Var != null) {
            if (w3Var2 != null) {
                return v0(new t4(w3Var, w3Var2, u4.a()));
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final c t(v3 v3Var) {
        return R(new mi5(v3Var));
    }

    public final qr7 t0(w3 w3Var, w3 w3Var2, v3 v3Var) {
        if (w3Var != null) {
            if (w3Var2 != null) {
                if (v3Var != null) {
                    return v0(new t4(w3Var, w3Var2, v3Var));
                }
                throw new IllegalArgumentException("onComplete can not be null");
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final c u(v3 v3Var) {
        return Q0(new yf5(this, new m4(u4.a(), u4.a(), v3Var)));
    }

    public final qr7 u0(qd5 qd5Var) {
        if (qd5Var instanceof nr7) {
            return v0((nr7) qd5Var);
        }
        if (qd5Var != null) {
            return v0(new sd5(qd5Var));
        }
        throw new NullPointerException("observer is null");
    }

    public final c v(w3 w3Var) {
        return Q0(new yf5(this, new m4(u4.a(), w3Var, u4.a())));
    }

    public final qr7 v0(nr7 nr7Var) {
        return w0(nr7Var, this);
    }

    public final c w(w3 w3Var) {
        return Q0(new yf5(this, new m4(w3Var, u4.a(), u4.a())));
    }

    public final c x(v3 v3Var) {
        return R(new ni5(v3Var));
    }

    public final c x0(d dVar) {
        return y0(dVar, !(this.a instanceof OnSubscribeCreate));
    }

    public final c y(v3 v3Var) {
        return Q0(new yf5(this, new m4(u4.a(), u4.b(v3Var), v3Var)));
    }

    public final c y0(d dVar, boolean z) {
        if (this instanceof ScalarSynchronousObservable) {
            return ((ScalarSynchronousObservable) this).Z0(dVar);
        }
        return Q0(new xi5(this, dVar, z));
    }

    public final c z(v3 v3Var) {
        return R(new oi5(v3Var));
    }

    public final c z0(c cVar) {
        if (cVar != null) {
            return Q0(new gg5(this, cVar));
        }
        throw new NullPointerException("alternate is null");
    }
}
