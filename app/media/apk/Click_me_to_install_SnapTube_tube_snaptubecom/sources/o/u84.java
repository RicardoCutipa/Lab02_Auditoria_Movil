package o;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;
/* loaded from: classes5.dex */
public abstract class u84 {
    public static final Object a = new vt7("CONDITION_FALSE");
    public static final Object b = new vt7("LIST_EMPTY");

    public static final Object a() {
        return a;
    }

    public static final Object b() {
        return b;
    }

    public static final LockFreeLinkedListNode c(Object obj) {
        fh6 fh6Var;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        if (obj instanceof fh6) {
            fh6Var = (fh6) obj;
        } else {
            fh6Var = null;
        }
        if (fh6Var == null || (lockFreeLinkedListNode = fh6Var.a) == null) {
            return (LockFreeLinkedListNode) obj;
        }
        return lockFreeLinkedListNode;
    }
}
