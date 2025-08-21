package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import o.cr3;
import o.vu2;
/* loaded from: classes5.dex */
public abstract class b implements CoroutineContext.b {
    public final vu2 a;
    public final CoroutineContext.b b;

    public b(CoroutineContext.b bVar, vu2 vu2Var) {
        cr3.f(bVar, "baseKey");
        cr3.f(vu2Var, "safeCast");
        this.a = vu2Var;
        this.b = bVar instanceof b ? ((b) bVar).b : bVar;
    }

    public final boolean a(CoroutineContext.b bVar) {
        cr3.f(bVar, "key");
        if (bVar != this && this.b != bVar) {
            return false;
        }
        return true;
    }

    public final CoroutineContext.a b(CoroutineContext.a aVar) {
        cr3.f(aVar, "element");
        return (CoroutineContext.a) this.a.invoke(aVar);
    }
}
