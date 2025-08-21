package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
/* loaded from: classes5.dex */
public abstract class g0 extends xt3 implements it3, Continuation, c61 {
    public final CoroutineContext b;

    public g0(CoroutineContext coroutineContext, boolean z, boolean z2) {
        super(z2);
        if (z) {
            q0((it3) coroutineContext.get(it3.u0));
        }
        this.b = coroutineContext.plus(this);
    }

    @Override // o.xt3
    public final void D0(Object obj) {
        if (obj instanceof zx0) {
            zx0 zx0Var = (zx0) obj;
            W0(zx0Var.a, zx0Var.a());
            return;
        }
        X0(obj);
    }

    @Override // o.xt3
    public String T() {
        return ce1.a(this) + " was cancelled";
    }

    public void V0(Object obj) {
        L(obj);
    }

    public final void Y0(CoroutineStart coroutineStart, Object obj, jv2 jv2Var) {
        coroutineStart.invoke(jv2Var, obj, this);
    }

    @Override // o.c61
    public CoroutineContext Z() {
        return this.b;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.b;
    }

    @Override // o.xt3, o.it3
    public boolean isActive() {
        return super.isActive();
    }

    @Override // o.xt3
    public final void p0(Throwable th) {
        a61.a(this.b, th);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object w0 = w0(cy0.d(obj, null, 1, null));
        if (w0 == yt3.b) {
            return;
        }
        V0(w0);
    }

    @Override // o.xt3
    public String y0() {
        String b = CoroutineContextKt.b(this.b);
        if (b == null) {
            return super.y0();
        }
        return '\"' + b + "\":" + super.y0();
    }

    public void X0(Object obj) {
    }

    public void W0(Throwable th, boolean z) {
    }
}
