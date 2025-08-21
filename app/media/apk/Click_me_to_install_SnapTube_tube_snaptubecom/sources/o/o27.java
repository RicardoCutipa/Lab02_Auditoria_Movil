package o;

import kotlin.Result;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
/* loaded from: classes5.dex */
public class o27 extends m27 {
    public final Object d;
    public final jh0 e;

    public o27(Object obj, jh0 jh0Var) {
        this.d = obj;
        this.e = jh0Var;
    }

    @Override // o.m27
    public void R() {
        this.e.G(lh0.a);
    }

    @Override // o.m27
    public Object S() {
        return this.d;
    }

    @Override // o.m27
    public void T(cu0 cu0Var) {
        jh0 jh0Var = this.e;
        Result.a aVar = Result.Companion;
        jh0Var.resumeWith(Result.m508constructorimpl(kotlin.c.a(cu0Var.Z())));
    }

    @Override // o.m27
    public vt7 U(LockFreeLinkedListNode.c cVar) {
        LockFreeLinkedListNode.a aVar;
        jh0 jh0Var = this.e;
        dd8 dd8Var = dd8.a;
        if (cVar != null) {
            aVar = cVar.c;
        } else {
            aVar = null;
        }
        if (jh0Var.e(dd8Var, aVar) == null) {
            return null;
        }
        if (cVar != null) {
            cVar.d();
        }
        return lh0.a;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return ce1.a(this) + '@' + ce1.b(this) + '(' + S() + ')';
    }
}
