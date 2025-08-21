package o;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.CoroutineDispatcher;
import o.it3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class kh0 extends jn1 implements jh0, e61 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(kh0.class, "_decision");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(kh0.class, Object.class, "_state");
    @NotNull
    private volatile /* synthetic */ int _decision;
    @NotNull
    private volatile /* synthetic */ Object _state;
    public final Continuation d;
    public final CoroutineContext e;
    public go1 f;

    public kh0(Continuation continuation, int i) {
        super(i);
        this.d = continuation;
        this.e = continuation.getContext();
        this._decision = 0;
        this._state = l5.a;
    }

    private final boolean C() {
        if (kn1.c(this.c) && ((gn1) this.d).p()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void M(kh0 kh0Var, Object obj, int i, vu2 vu2Var, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 4) != 0) {
                vu2Var = null;
            }
            kh0Var.L(obj, i, vu2Var);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
    }

    private final boolean O() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!g.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean Q() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!g.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // o.jh0
    public void A(vu2 vu2Var) {
        ah0 E = E(vu2Var);
        while (true) {
            Object obj = this._state;
            if (obj instanceof l5) {
                if (i1.a(h, this, obj, E)) {
                    return;
                }
            } else if (obj instanceof ah0) {
                F(vu2Var, obj);
            } else if (obj instanceof zx0) {
                zx0 zx0Var = (zx0) obj;
                if (!zx0Var.b()) {
                    F(vu2Var, obj);
                }
                if (obj instanceof qh0) {
                    Throwable th = null;
                    if (!(obj instanceof zx0)) {
                        zx0Var = null;
                    }
                    if (zx0Var != null) {
                        th = zx0Var.a;
                    }
                    n(vu2Var, th);
                    return;
                }
                return;
            } else if (obj instanceof xx0) {
                xx0 xx0Var = (xx0) obj;
                if (xx0Var.b != null) {
                    F(vu2Var, obj);
                }
                if (E instanceof l90) {
                    return;
                }
                if (xx0Var.c()) {
                    n(vu2Var, xx0Var.e);
                    return;
                }
                if (i1.a(h, this, obj, xx0.b(xx0Var, null, E, null, null, null, 29, null))) {
                    return;
                }
            } else if (E instanceof l90) {
                return;
            } else {
                if (i1.a(h, this, obj, new xx0(obj, E, null, null, null, 28, null))) {
                    return;
                }
            }
        }
    }

    @Override // o.jh0
    public void B(CoroutineDispatcher coroutineDispatcher, Object obj) {
        gn1 gn1Var;
        int i;
        Continuation continuation = this.d;
        CoroutineDispatcher coroutineDispatcher2 = null;
        if (continuation instanceof gn1) {
            gn1Var = (gn1) continuation;
        } else {
            gn1Var = null;
        }
        if (gn1Var != null) {
            coroutineDispatcher2 = gn1Var.d;
        }
        if (coroutineDispatcher2 == coroutineDispatcher) {
            i = 4;
        } else {
            i = this.c;
        }
        M(this, obj, i, null, 4, null);
    }

    @Override // o.jh0
    public void D(Object obj, vu2 vu2Var) {
        L(obj, this.c, vu2Var);
    }

    public final ah0 E(vu2 vu2Var) {
        if (vu2Var instanceof ah0) {
            return (ah0) vu2Var;
        }
        return new ir3(vu2Var);
    }

    public final void F(vu2 vu2Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + vu2Var + ", already has " + obj).toString());
    }

    @Override // o.jh0
    public void G(Object obj) {
        s(this.c);
    }

    public String H() {
        return "CancellableContinuation";
    }

    public final void I(Throwable th) {
        if (p(th)) {
            return;
        }
        j(th);
        r();
    }

    public final void J() {
        gn1 gn1Var;
        Throwable s;
        Continuation continuation = this.d;
        if (continuation instanceof gn1) {
            gn1Var = (gn1) continuation;
        } else {
            gn1Var = null;
        }
        if (gn1Var != null && (s = gn1Var.s(this)) != null) {
            q();
            j(s);
        }
    }

    public final boolean K() {
        Object obj = this._state;
        if ((obj instanceof xx0) && ((xx0) obj).d != null) {
            q();
            return false;
        }
        this._decision = 0;
        this._state = l5.a;
        return true;
    }

    public final void L(Object obj, int i, vu2 vu2Var) {
        Object obj2;
        do {
            obj2 = this._state;
            if (obj2 instanceof x55) {
            } else {
                if (obj2 instanceof qh0) {
                    qh0 qh0Var = (qh0) obj2;
                    if (qh0Var.c()) {
                        if (vu2Var != null) {
                            o(vu2Var, qh0Var.a);
                            return;
                        }
                        return;
                    }
                }
                k(obj);
                throw new KotlinNothingValueException();
            }
        } while (!i1.a(h, this, obj2, N((x55) obj2, obj, i, vu2Var, null)));
        r();
        s(i);
    }

    public final Object N(x55 x55Var, Object obj, int i, vu2 vu2Var, Object obj2) {
        ah0 ah0Var;
        if (!(obj instanceof zx0)) {
            if (kn1.b(i) || obj2 != null) {
                if (vu2Var != null || (((x55Var instanceof ah0) && !(x55Var instanceof l90)) || obj2 != null)) {
                    if (x55Var instanceof ah0) {
                        ah0Var = (ah0) x55Var;
                    } else {
                        ah0Var = null;
                    }
                    return new xx0(obj, ah0Var, vu2Var, obj2, null, 16, null);
                }
                return obj;
            }
            return obj;
        }
        return obj;
    }

    public final vt7 P(Object obj, Object obj2, vu2 vu2Var) {
        Object obj3;
        do {
            obj3 = this._state;
            if (obj3 instanceof x55) {
            } else if (!(obj3 instanceof xx0) || obj2 == null || ((xx0) obj3).d != obj2) {
                return null;
            } else {
                return lh0.a;
            }
        } while (!i1.a(h, this, obj3, N((x55) obj3, obj, this.c, vu2Var, obj2)));
        r();
        return lh0.a;
    }

    @Override // o.jh0
    public boolean a() {
        return !(v() instanceof x55);
    }

    @Override // o.jn1
    public void b(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof x55)) {
                if (obj2 instanceof zx0) {
                    return;
                }
                if (obj2 instanceof xx0) {
                    xx0 xx0Var = (xx0) obj2;
                    if (!xx0Var.c()) {
                        if (i1.a(h, this, obj2, xx0.b(xx0Var, null, null, null, null, th, 15, null))) {
                            xx0Var.d(this, th);
                            return;
                        }
                    } else {
                        throw new IllegalStateException("Must be called at most once".toString());
                    }
                } else if (i1.a(h, this, obj2, new xx0(obj2, null, null, null, th, 14, null))) {
                    return;
                }
            } else {
                throw new IllegalStateException("Not completed".toString());
            }
        }
    }

    @Override // o.jn1
    public final Continuation c() {
        return this.d;
    }

    @Override // o.jn1
    public Throwable d(Object obj) {
        Throwable d = super.d(obj);
        if (d == null) {
            return null;
        }
        return d;
    }

    @Override // o.jh0
    public Object e(Object obj, Object obj2) {
        return P(obj, obj2, null);
    }

    @Override // o.jn1
    public Object f(Object obj) {
        if (obj instanceof xx0) {
            return ((xx0) obj).a;
        }
        return obj;
    }

    @Override // o.e61
    public e61 getCallerFrame() {
        Continuation continuation = this.d;
        if (continuation instanceof e61) {
            return (e61) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.e;
    }

    @Override // o.jn1
    public Object h() {
        return v();
    }

    @Override // o.jh0
    public Object i(Throwable th) {
        return P(new zx0(th, false, 2, null), null, null);
    }

    @Override // o.jh0
    public boolean isActive() {
        return v() instanceof x55;
    }

    @Override // o.jh0
    public boolean j(Throwable th) {
        Object obj;
        boolean z;
        ah0 ah0Var;
        do {
            obj = this._state;
            if (!(obj instanceof x55)) {
                return false;
            }
            z = obj instanceof ah0;
        } while (!i1.a(h, this, obj, new qh0(this, th, z)));
        if (z) {
            ah0Var = (ah0) obj;
        } else {
            ah0Var = null;
        }
        if (ah0Var != null) {
            l(ah0Var, th);
        }
        r();
        s(this.c);
        return true;
    }

    public final Void k(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    public final void l(ah0 ah0Var, Throwable th) {
        try {
            ah0Var.a(th);
        } catch (Throwable th2) {
            CoroutineContext context = getContext();
            a61.a(context, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // o.jh0
    public Object m(Object obj, Object obj2, vu2 vu2Var) {
        return P(obj, obj2, vu2Var);
    }

    public final void n(vu2 vu2Var, Throwable th) {
        try {
            vu2Var.invoke(th);
        } catch (Throwable th2) {
            CoroutineContext context = getContext();
            a61.a(context, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void o(vu2 vu2Var, Throwable th) {
        try {
            vu2Var.invoke(th);
        } catch (Throwable th2) {
            CoroutineContext context = getContext();
            a61.a(context, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final boolean p(Throwable th) {
        if (!C()) {
            return false;
        }
        return ((gn1) this.d).q(th);
    }

    public final void q() {
        go1 go1Var = this.f;
        if (go1Var == null) {
            return;
        }
        go1Var.dispose();
        this.f = k55.a;
    }

    public final void r() {
        if (!C()) {
            q();
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        M(this, cy0.b(obj, this), this.c, null, 4, null);
    }

    public final void s(int i) {
        if (O()) {
            return;
        }
        kn1.a(this, i);
    }

    public Throwable t(it3 it3Var) {
        return it3Var.k();
    }

    public String toString() {
        return H() + '(' + ce1.c(this.d) + "){" + w() + "}@" + ce1.b(this);
    }

    public final Object u() {
        it3 it3Var;
        boolean C = C();
        if (Q()) {
            if (this.f == null) {
                z();
            }
            if (C) {
                J();
            }
            return dr3.f();
        }
        if (C) {
            J();
        }
        Object v = v();
        if (!(v instanceof zx0)) {
            if (kn1.b(this.c) && (it3Var = (it3) getContext().get(it3.u0)) != null && !it3Var.isActive()) {
                CancellationException k = it3Var.k();
                b(v, k);
                throw k;
            }
            return f(v);
        }
        throw ((zx0) v).a;
    }

    public final Object v() {
        return this._state;
    }

    public final String w() {
        Object v = v();
        if (v instanceof x55) {
            return "Active";
        }
        if (v instanceof qh0) {
            return "Cancelled";
        }
        return "Completed";
    }

    public void y() {
        go1 z = z();
        if (z != null && a()) {
            z.dispose();
            this.f = k55.a;
        }
    }

    public final go1 z() {
        it3 it3Var = (it3) getContext().get(it3.u0);
        if (it3Var == null) {
            return null;
        }
        go1 d = it3.a.d(it3Var, true, false, new xl0(this), 2, null);
        this.f = d;
        return d;
    }
}
