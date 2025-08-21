package o;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;
/* loaded from: classes5.dex */
public class t84 extends LockFreeLinkedListNode {
    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public boolean L() {
        return false;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public /* bridge */ /* synthetic */ boolean M() {
        return ((Boolean) S()).booleanValue();
    }

    public final boolean R() {
        if (F() == this) {
            return true;
        }
        return false;
    }

    public final Void S() {
        throw new IllegalStateException("head cannot be removed".toString());
    }
}
