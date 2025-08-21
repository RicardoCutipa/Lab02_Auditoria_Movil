package o;

import kotlin.Result;
/* loaded from: classes5.dex */
public final class wk6 extends wt3 {
    public final kh0 e;

    public wk6(kh0 kh0Var) {
        this.e = kh0Var;
    }

    @Override // o.by0
    public void R(Throwable th) {
        Object n0 = S().n0();
        if (n0 instanceof zx0) {
            kh0 kh0Var = this.e;
            Result.a aVar = Result.Companion;
            kh0Var.resumeWith(Result.m508constructorimpl(kotlin.c.a(((zx0) n0).a)));
            return;
        }
        kh0 kh0Var2 = this.e;
        Result.a aVar2 = Result.Companion;
        kh0Var2.resumeWith(Result.m508constructorimpl(yt3.h(n0)));
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        R((Throwable) obj);
        return dd8.a;
    }
}
