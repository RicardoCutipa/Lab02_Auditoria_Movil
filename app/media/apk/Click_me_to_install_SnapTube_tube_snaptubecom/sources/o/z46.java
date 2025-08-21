package o;

import kotlin.coroutines.CoroutineContext;
import o.n27;
/* loaded from: classes5.dex */
public final class z46 extends dk0 implements a56 {
    public z46(CoroutineContext coroutineContext, yj0 yj0Var) {
        super(coroutineContext, yj0Var, true, true);
    }

    @Override // o.g0
    public void W0(Throwable th, boolean z) {
        if (!a1().C(th) && !z) {
            a61.a(getContext(), th);
        }
    }

    @Override // o.g0
    /* renamed from: b1 */
    public void X0(dd8 dd8Var) {
        n27.a.a(a1(), null, 1, null);
    }

    @Override // o.a56
    public /* bridge */ /* synthetic */ n27 c() {
        return Z0();
    }

    @Override // o.g0, o.xt3, o.it3
    public boolean isActive() {
        return super.isActive();
    }
}
