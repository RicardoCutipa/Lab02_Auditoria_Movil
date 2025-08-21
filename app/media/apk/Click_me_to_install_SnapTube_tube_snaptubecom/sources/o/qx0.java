package o;

import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public final class qx0 extends xt3 implements px0, w17 {
    public qx0(it3 it3Var) {
        super(true);
        q0(it3Var);
    }

    @Override // o.qi1
    public Object f() {
        return f0();
    }

    @Override // o.xt3
    public boolean k0() {
        return true;
    }

    @Override // o.qi1
    public Object l(Continuation continuation) {
        Object M = M(continuation);
        dr3.f();
        return M;
    }

    @Override // o.w17
    public void o(y17 y17Var, jv2 jv2Var) {
        H0(y17Var, jv2Var);
    }

    @Override // o.px0
    public boolean t(Throwable th) {
        return v0(new zx0(th, false, 2, null));
    }

    @Override // o.px0
    public boolean u(Object obj) {
        return v0(obj);
    }
}
