package o;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
/* loaded from: classes5.dex */
public abstract class mh0 {
    public static final void a(jh0 jh0Var, go1 go1Var) {
        jh0Var.A(new ho1(go1Var));
    }

    public static final kh0 b(Continuation continuation) {
        if (!(continuation instanceof gn1)) {
            return new kh0(continuation, 1);
        }
        kh0 l = ((gn1) continuation).l();
        if (l != null) {
            if (!l.K()) {
                l = null;
            }
            if (l != null) {
                return l;
            }
        }
        return new kh0(continuation, 2);
    }

    public static final void c(jh0 jh0Var, LockFreeLinkedListNode lockFreeLinkedListNode) {
        jh0Var.A(new dh6(lockFreeLinkedListNode));
    }
}
