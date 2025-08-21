package o;

import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public final class r27 implements jo2 {
    public final n27 a;

    public r27(n27 n27Var) {
        this.a = n27Var;
    }

    @Override // o.jo2
    public Object emit(Object obj, Continuation continuation) {
        Object E = this.a.E(obj, continuation);
        if (E == dr3.f()) {
            return E;
        }
        return dd8.a;
    }
}
