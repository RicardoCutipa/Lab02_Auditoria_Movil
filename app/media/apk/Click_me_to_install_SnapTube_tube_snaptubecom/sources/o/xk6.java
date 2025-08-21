package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public final class xk6 extends wt3 {
    public final Continuation e;

    public xk6(Continuation continuation) {
        this.e = continuation;
    }

    @Override // o.by0
    public void R(Throwable th) {
        Continuation continuation = this.e;
        Result.a aVar = Result.Companion;
        continuation.resumeWith(Result.m508constructorimpl(dd8.a));
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        R((Throwable) obj);
        return dd8.a;
    }
}
