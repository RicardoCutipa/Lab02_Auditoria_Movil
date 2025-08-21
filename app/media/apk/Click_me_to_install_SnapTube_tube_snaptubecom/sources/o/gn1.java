package o;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class gn1 extends jn1 implements e61, Continuation {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(gn1.class, Object.class, "_reusableCancellableContinuation");
    @NotNull
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final CoroutineDispatcher d;
    public final Continuation e;
    public Object f;
    public final Object g;

    public gn1(CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(-1);
        this.d = coroutineDispatcher;
        this.e = continuation;
        this.f = hn1.a();
        this.g = ThreadContextKt.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    @Override // o.jn1
    public void b(Object obj, Throwable th) {
        if (obj instanceof ay0) {
            ((ay0) obj).b.invoke(th);
        }
    }

    @Override // o.e61
    public e61 getCallerFrame() {
        Continuation continuation = this.e;
        if (continuation instanceof e61) {
            return (e61) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.e.getContext();
    }

    @Override // o.jn1
    public Object h() {
        Object obj = this.f;
        this.f = hn1.a();
        return obj;
    }

    public final void k() {
        do {
        } while (this._reusableCancellableContinuation == hn1.b);
    }

    public final kh0 l() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = hn1.b;
                return null;
            } else if (obj instanceof kh0) {
                if (i1.a(h, this, obj, hn1.b)) {
                    return (kh0) obj;
                }
            } else if (obj != hn1.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void n(CoroutineContext coroutineContext, Object obj) {
        this.f = obj;
        this.c = 1;
        this.d.l0(coroutineContext, this);
    }

    public final kh0 o() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof kh0) {
            return (kh0) obj;
        }
        return null;
    }

    public final boolean p() {
        if (this._reusableCancellableContinuation != null) {
            return true;
        }
        return false;
    }

    public final boolean q(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            vt7 vt7Var = hn1.b;
            if (cr3.a(obj, vt7Var)) {
                if (i1.a(h, this, vt7Var, th)) {
                    return true;
                }
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                if (i1.a(h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void r() {
        k();
        kh0 o2 = o();
        if (o2 != null) {
            o2.q();
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        CoroutineContext context = this.e.getContext();
        Object d = cy0.d(obj, null, 1, null);
        if (this.d.n0(context)) {
            this.f = d;
            this.c = 0;
            this.d.e0(context, this);
            return;
        }
        c52 b = z08.a.b();
        if (b.B0()) {
            this.f = d;
            this.c = 0;
            b.x0(this);
            return;
        }
        b.z0(true);
        try {
            CoroutineContext context2 = getContext();
            Object c = ThreadContextKt.c(context2, this.g);
            this.e.resumeWith(obj);
            dd8 dd8Var = dd8.a;
            ThreadContextKt.a(context2, c);
            do {
            } while (b.E0());
        } catch (Throwable th) {
            try {
                g(th, null);
            } finally {
                b.q0(true);
            }
        }
    }

    public final Throwable s(jh0 jh0Var) {
        vt7 vt7Var;
        do {
            Object obj = this._reusableCancellableContinuation;
            vt7Var = hn1.b;
            if (obj != vt7Var) {
                if (obj instanceof Throwable) {
                    if (i1.a(h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!i1.a(h, this, vt7Var, jh0Var));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ce1.c(this.e) + ']';
    }

    @Override // o.jn1
    public Continuation c() {
        return this;
    }
}
