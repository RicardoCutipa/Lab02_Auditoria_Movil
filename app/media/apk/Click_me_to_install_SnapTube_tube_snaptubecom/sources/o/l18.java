package o;

import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public final class l18 {
    public final CoroutineContext a;
    public final Object[] b;
    public final x08[] c;
    public int d;

    public l18(CoroutineContext coroutineContext, int i) {
        this.a = coroutineContext;
        this.b = new Object[i];
        this.c = new x08[i];
    }

    public final void a(x08 x08Var, Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        objArr[i] = obj;
        x08[] x08VarArr = this.c;
        this.d = i + 1;
        x08VarArr[i] = x08Var;
    }

    public final void b(CoroutineContext coroutineContext) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            x08 x08Var = this.c[length];
            cr3.c(x08Var);
            x08Var.r(coroutineContext, this.b[length]);
            if (i >= 0) {
                length = i;
            } else {
                return;
            }
        }
    }
}
