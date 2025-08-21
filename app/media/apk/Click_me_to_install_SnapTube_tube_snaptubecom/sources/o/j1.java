package o;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class j1 implements n27 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(j1.class, Object.class, "onCloseHandler");
    public final vu2 a;
    public final t84 b = new t84();
    @NotNull
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* loaded from: classes5.dex */
    public static final class b extends LockFreeLinkedListNode.b {
        public final /* synthetic */ j1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LockFreeLinkedListNode lockFreeLinkedListNode, j1 j1Var) {
            super(lockFreeLinkedListNode);
            this.d = j1Var;
        }

        @Override // o.ev
        /* renamed from: k */
        public Object i(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.d.v()) {
                return null;
            }
            return u84.a();
        }
    }

    public j1(vu2 vu2Var) {
        this.a = vu2Var;
    }

    public final gd6 A(Object obj) {
        LockFreeLinkedListNode I;
        LockFreeLinkedListNode lockFreeLinkedListNode = this.b;
        a aVar = new a(obj);
        do {
            I = lockFreeLinkedListNode.I();
            if (I instanceof gd6) {
                return (gd6) I;
            }
        } while (!I.x(aVar, lockFreeLinkedListNode));
        return null;
    }

    public final Object B(Object obj, Continuation continuation) {
        m27 p27Var;
        kh0 b2 = mh0.b(IntrinsicsKt__IntrinsicsJvmKt.d(continuation));
        while (true) {
            if (w()) {
                if (this.a == null) {
                    p27Var = new o27(obj, b2);
                } else {
                    p27Var = new p27(obj, b2, this.a);
                }
                Object f = f(p27Var);
                if (f == null) {
                    mh0.c(b2, p27Var);
                    break;
                } else if (f instanceof cu0) {
                    r(b2, obj, (cu0) f);
                    break;
                } else if (f != y.e && !(f instanceof ed6)) {
                    throw new IllegalStateException(("enqueueSend returned " + f).toString());
                }
            }
            Object x = x(obj);
            if (x == y.b) {
                Result.a aVar = Result.Companion;
                b2.resumeWith(Result.m508constructorimpl(dd8.a));
                break;
            } else if (x != y.c) {
                if (x instanceof cu0) {
                    r(b2, obj, (cu0) x);
                } else {
                    throw new IllegalStateException(("offerInternal returned " + x).toString());
                }
            }
        }
        Object u = b2.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        if (u == dr3.f()) {
            return u;
        }
        return dd8.a;
    }

    @Override // o.n27
    public boolean C(Throwable th) {
        boolean z;
        cu0 cu0Var = new cu0(th);
        LockFreeLinkedListNode lockFreeLinkedListNode = this.b;
        while (true) {
            LockFreeLinkedListNode I = lockFreeLinkedListNode.I();
            z = true;
            if (!(!(I instanceof cu0))) {
                z = false;
                break;
            } else if (I.x(cu0Var, lockFreeLinkedListNode)) {
                break;
            }
        }
        if (!z) {
            cu0Var = (cu0) this.b.I();
        }
        m(cu0Var);
        if (z) {
            t(th);
        }
        return z;
    }

    public gd6 D() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        LockFreeLinkedListNode O;
        t84 t84Var = this.b;
        while (true) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) t84Var.F();
            if (lockFreeLinkedListNode != t84Var && (lockFreeLinkedListNode instanceof gd6)) {
                if (((((gd6) lockFreeLinkedListNode) instanceof cu0) && !lockFreeLinkedListNode.L()) || (O = lockFreeLinkedListNode.O()) == null) {
                    break;
                }
                O.K();
            }
        }
        lockFreeLinkedListNode = null;
        return (gd6) lockFreeLinkedListNode;
    }

    @Override // o.n27
    public final Object E(Object obj, Continuation continuation) {
        if (x(obj) == y.b) {
            return dd8.a;
        }
        Object B = B(obj, continuation);
        if (B == dr3.f()) {
            return B;
        }
        return dd8.a;
    }

    @Override // o.n27
    public final boolean F() {
        if (j() != null) {
            return true;
        }
        return false;
    }

    public final m27 G() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        LockFreeLinkedListNode O;
        t84 t84Var = this.b;
        while (true) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) t84Var.F();
            if (lockFreeLinkedListNode != t84Var && (lockFreeLinkedListNode instanceof m27)) {
                if (((((m27) lockFreeLinkedListNode) instanceof cu0) && !lockFreeLinkedListNode.L()) || (O = lockFreeLinkedListNode.O()) == null) {
                    break;
                }
                O.K();
            }
        }
        lockFreeLinkedListNode = null;
        return (m27) lockFreeLinkedListNode;
    }

    public final int e() {
        t84 t84Var = this.b;
        int i = 0;
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) t84Var.F(); !cr3.a(lockFreeLinkedListNode, t84Var); lockFreeLinkedListNode = lockFreeLinkedListNode.H()) {
            if (lockFreeLinkedListNode instanceof LockFreeLinkedListNode) {
                i++;
            }
        }
        return i;
    }

    public Object f(m27 m27Var) {
        int Q;
        LockFreeLinkedListNode I;
        if (u()) {
            LockFreeLinkedListNode lockFreeLinkedListNode = this.b;
            do {
                I = lockFreeLinkedListNode.I();
                if (I instanceof gd6) {
                    return I;
                }
            } while (!I.x(m27Var, lockFreeLinkedListNode));
            return null;
        }
        LockFreeLinkedListNode lockFreeLinkedListNode2 = this.b;
        b bVar = new b(m27Var, this);
        do {
            LockFreeLinkedListNode I2 = lockFreeLinkedListNode2.I();
            if (I2 instanceof gd6) {
                return I2;
            }
            Q = I2.Q(m27Var, lockFreeLinkedListNode2, bVar);
            if (Q == 1) {
                return null;
            }
        } while (Q != 2);
        return y.e;
    }

    public String g() {
        return "";
    }

    @Override // o.n27
    public void h(vu2 vu2Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        if (!i1.a(atomicReferenceFieldUpdater, this, null, vu2Var)) {
            Object obj = this.onCloseHandler;
            if (obj == y.f) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            }
            throw new IllegalStateException("Another handler was already registered: " + obj);
        }
        cu0 j = j();
        if (j != null && i1.a(atomicReferenceFieldUpdater, this, vu2Var, y.f)) {
            vu2Var.invoke(j.d);
        }
    }

    public final cu0 i() {
        cu0 cu0Var;
        LockFreeLinkedListNode H = this.b.H();
        if (H instanceof cu0) {
            cu0Var = (cu0) H;
        } else {
            cu0Var = null;
        }
        if (cu0Var == null) {
            return null;
        }
        m(cu0Var);
        return cu0Var;
    }

    public final cu0 j() {
        cu0 cu0Var;
        LockFreeLinkedListNode I = this.b.I();
        if (I instanceof cu0) {
            cu0Var = (cu0) I;
        } else {
            cu0Var = null;
        }
        if (cu0Var == null) {
            return null;
        }
        m(cu0Var);
        return cu0Var;
    }

    public final t84 k() {
        return this.b;
    }

    public final String l() {
        String str;
        LockFreeLinkedListNode H = this.b.H();
        if (H == this.b) {
            return "EmptyQueue";
        }
        if (H instanceof cu0) {
            str = H.toString();
        } else if (H instanceof ed6) {
            str = "ReceiveQueued";
        } else if (H instanceof m27) {
            str = "SendQueued";
        } else {
            str = "UNEXPECTED:" + H;
        }
        LockFreeLinkedListNode I = this.b.I();
        if (I != H) {
            String str2 = str + ",queueSize=" + e();
            if (I instanceof cu0) {
                return str2 + ",closedForSend=" + I;
            }
            return str2;
        }
        return str;
    }

    public final void m(cu0 cu0Var) {
        ed6 ed6Var;
        Object b2 = jm3.b(null, 1, null);
        while (true) {
            LockFreeLinkedListNode I = cu0Var.I();
            if (I instanceof ed6) {
                ed6Var = (ed6) I;
            } else {
                ed6Var = null;
            }
            if (ed6Var == null) {
                break;
            } else if (!ed6Var.M()) {
                ed6Var.J();
            } else {
                b2 = jm3.c(b2, ed6Var);
            }
        }
        if (b2 != null) {
            if (!(b2 instanceof ArrayList)) {
                ((ed6) b2).T(cu0Var);
            } else {
                ArrayList arrayList = (ArrayList) b2;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    ((ed6) arrayList.get(size)).T(cu0Var);
                }
            }
        }
        y(cu0Var);
    }

    @Override // o.n27
    public final Object n(Object obj) {
        Object x = x(obj);
        if (x == y.b) {
            return nk0.b.c(dd8.a);
        }
        if (x == y.c) {
            cu0 j = j();
            if (j == null) {
                return nk0.b.b();
            }
            return nk0.b.a(o(j));
        } else if (x instanceof cu0) {
            return nk0.b.a(o((cu0) x));
        } else {
            throw new IllegalStateException(("trySend returned " + x).toString());
        }
    }

    public final Throwable o(cu0 cu0Var) {
        m(cu0Var);
        return cu0Var.Z();
    }

    public final void r(Continuation continuation, Object obj, cu0 cu0Var) {
        UndeliveredElementException d;
        m(cu0Var);
        Throwable Z = cu0Var.Z();
        vu2 vu2Var = this.a;
        if (vu2Var != null && (d = OnUndeliveredElementKt.d(vu2Var, obj, null, 2, null)) != null) {
            f62.a(d, Z);
            Result.a aVar = Result.Companion;
            continuation.resumeWith(Result.m508constructorimpl(kotlin.c.a(d)));
            return;
        }
        Result.a aVar2 = Result.Companion;
        continuation.resumeWith(Result.m508constructorimpl(kotlin.c.a(Z)));
    }

    public final void t(Throwable th) {
        vt7 vt7Var;
        Object obj = this.onCloseHandler;
        if (obj != null && obj != (vt7Var = y.f) && i1.a(c, this, obj, vt7Var)) {
            ((vu2) ma8.e(obj, 1)).invoke(th);
        }
    }

    public String toString() {
        return ce1.a(this) + '@' + ce1.b(this) + '{' + l() + '}' + g();
    }

    public abstract boolean u();

    public abstract boolean v();

    public final boolean w() {
        if (!(this.b.H() instanceof gd6) && v()) {
            return true;
        }
        return false;
    }

    public Object x(Object obj) {
        gd6 D;
        do {
            D = D();
            if (D == null) {
                return y.c;
            }
        } while (D.r(obj, null) == null);
        D.h(obj);
        return D.b();
    }

    /* loaded from: classes5.dex */
    public static final class a extends m27 {
        public final Object d;

        public a(Object obj) {
            this.d = obj;
        }

        @Override // o.m27
        public Object S() {
            return this.d;
        }

        @Override // o.m27
        public vt7 U(LockFreeLinkedListNode.c cVar) {
            vt7 vt7Var = lh0.a;
            if (cVar != null) {
                cVar.d();
            }
            return vt7Var;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "SendBuffered@" + ce1.b(this) + '(' + this.d + ')';
        }

        @Override // o.m27
        public void R() {
        }

        @Override // o.m27
        public void T(cu0 cu0Var) {
        }
    }

    public void y(LockFreeLinkedListNode lockFreeLinkedListNode) {
    }
}
