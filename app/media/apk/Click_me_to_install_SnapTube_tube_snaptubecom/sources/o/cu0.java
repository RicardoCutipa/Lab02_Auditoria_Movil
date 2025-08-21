package o;

import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
/* loaded from: classes5.dex */
public final class cu0 extends m27 implements gd6 {
    public final Throwable d;

    public cu0(Throwable th) {
        this.d = th;
    }

    @Override // o.m27
    public vt7 U(LockFreeLinkedListNode.c cVar) {
        vt7 vt7Var = lh0.a;
        if (cVar != null) {
            cVar.d();
        }
        return vt7Var;
    }

    public final Throwable Y() {
        Throwable th = this.d;
        if (th == null) {
            return new ClosedReceiveChannelException("Channel was closed");
        }
        return th;
    }

    public final Throwable Z() {
        Throwable th = this.d;
        if (th == null) {
            return new ClosedSendChannelException("Channel was closed");
        }
        return th;
    }

    @Override // o.gd6
    public vt7 r(Object obj, LockFreeLinkedListNode.c cVar) {
        vt7 vt7Var = lh0.a;
        if (cVar != null) {
            cVar.d();
        }
        return vt7Var;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return "Closed@" + ce1.b(this) + '[' + this.d + ']';
    }

    @Override // o.m27
    public void R() {
    }

    @Override // o.gd6
    /* renamed from: W */
    public cu0 b() {
        return this;
    }

    @Override // o.m27
    /* renamed from: X */
    public cu0 S() {
        return this;
    }

    @Override // o.m27
    public void T(cu0 cu0Var) {
    }

    @Override // o.gd6
    public void h(Object obj) {
    }
}
