package o;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;
/* loaded from: classes5.dex */
public final class dh6 extends l90 {
    public final LockFreeLinkedListNode a;

    public dh6(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.a = lockFreeLinkedListNode;
    }

    @Override // o.bh0
    public void a(Throwable th) {
        this.a.M();
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return dd8.a;
    }

    public String toString() {
        return "RemoveOnCancel[" + this.a + ']';
    }
}
