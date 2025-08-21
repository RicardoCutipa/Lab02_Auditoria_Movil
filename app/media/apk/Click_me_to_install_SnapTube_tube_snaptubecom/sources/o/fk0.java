package o;

import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class fk0 implements jo2 {
    public final n27 a;

    public fk0(n27 n27Var) {
        cr3.f(n27Var, "channel");
        this.a = n27Var;
    }

    public final n27 a() {
        return this.a;
    }

    @Override // o.jo2
    public Object emit(Object obj, Continuation continuation) {
        Object E = a().E(obj, continuation);
        if (E == dr3.f()) {
            return E;
        }
        return dd8.a;
    }
}
