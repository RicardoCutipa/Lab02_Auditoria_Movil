package o;

import java.util.concurrent.Callable;
import rx.e;
/* loaded from: classes5.dex */
public final class ec7 implements e.c {
    public final Callable a;

    public ec7(Callable callable) {
        this.a = callable;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(rc7 rc7Var) {
        try {
            rc7Var.c(this.a.call());
        } catch (Throwable th) {
            b62.e(th);
            rc7Var.b(th);
        }
    }
}
