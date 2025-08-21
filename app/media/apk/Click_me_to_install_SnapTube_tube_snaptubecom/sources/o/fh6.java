package o;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;
/* loaded from: classes5.dex */
public final class fh6 {
    public final LockFreeLinkedListNode a;

    public fh6(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.a = lockFreeLinkedListNode;
    }

    public String toString() {
        return "Removed[" + this.a + ']';
    }
}
