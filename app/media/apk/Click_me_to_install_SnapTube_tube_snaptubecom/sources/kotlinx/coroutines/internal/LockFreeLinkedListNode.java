package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;
import o.bv;
import o.ce1;
import o.cr3;
import o.dv;
import o.ev;
import o.fh6;
import o.i1;
import o.u84;
import o.v84;
import o.yh5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public class LockFreeLinkedListNode {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    @NotNull
    volatile /* synthetic */ Object _next = this;
    @NotNull
    volatile /* synthetic */ Object _prev = this;
    @NotNull
    private volatile /* synthetic */ Object _removedRef = null;

    /* loaded from: classes5.dex */
    public static abstract class a extends bv {
        @Override // o.bv
        public final void a(ev evVar, Object obj) {
            boolean z;
            LockFreeLinkedListNode i;
            Object obj2;
            if (obj == null) {
                z = true;
            } else {
                z = false;
            }
            LockFreeLinkedListNode h = h();
            if (h == null || (i = i()) == null) {
                return;
            }
            if (z) {
                obj2 = n(h, i);
            } else {
                obj2 = i;
            }
            if (i1.a(LockFreeLinkedListNode.a, h, evVar, obj2) && z) {
                f(h, i);
            }
        }

        @Override // o.bv
        public final Object c(ev evVar) {
            while (true) {
                LockFreeLinkedListNode m = m(evVar);
                if (m == null) {
                    return dv.b;
                }
                Object obj = m._next;
                if (obj == evVar || evVar.h()) {
                    return null;
                }
                if (obj instanceof yh5) {
                    yh5 yh5Var = (yh5) obj;
                    if (evVar.b(yh5Var)) {
                        return dv.b;
                    }
                    yh5Var.c(m);
                } else {
                    Object e = e(m);
                    if (e != null) {
                        return e;
                    }
                    if (l(m, obj)) {
                        continue;
                    } else {
                        c cVar = new c(m, (LockFreeLinkedListNode) obj, this);
                        if (i1.a(LockFreeLinkedListNode.a, m, obj, cVar)) {
                            try {
                                if (cVar.c(m) != v84.a) {
                                    return null;
                                }
                            } catch (Throwable th) {
                                i1.a(LockFreeLinkedListNode.a, m, cVar, obj);
                                throw th;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }

        public Object e(LockFreeLinkedListNode lockFreeLinkedListNode) {
            return null;
        }

        public abstract void f(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2);

        public abstract void g(c cVar);

        public abstract LockFreeLinkedListNode h();

        public abstract LockFreeLinkedListNode i();

        public Object j(c cVar) {
            g(cVar);
            return null;
        }

        public void k(LockFreeLinkedListNode lockFreeLinkedListNode) {
        }

        public boolean l(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            return false;
        }

        public LockFreeLinkedListNode m(yh5 yh5Var) {
            LockFreeLinkedListNode h = h();
            cr3.c(h);
            return h;
        }

        public abstract Object n(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2);
    }

    /* loaded from: classes5.dex */
    public static abstract class b extends ev {
        public final LockFreeLinkedListNode b;
        public LockFreeLinkedListNode c;

        public b(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.b = lockFreeLinkedListNode;
        }

        @Override // o.ev
        /* renamed from: j */
        public void d(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            boolean z;
            LockFreeLinkedListNode lockFreeLinkedListNode2;
            if (obj == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                lockFreeLinkedListNode2 = this.b;
            } else {
                lockFreeLinkedListNode2 = this.c;
            }
            if (lockFreeLinkedListNode2 != null && i1.a(LockFreeLinkedListNode.a, lockFreeLinkedListNode, this, lockFreeLinkedListNode2) && z) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = this.b;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = this.c;
                cr3.c(lockFreeLinkedListNode4);
                lockFreeLinkedListNode3.E(lockFreeLinkedListNode4);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends yh5 {
        public final LockFreeLinkedListNode a;
        public final LockFreeLinkedListNode b;
        public final a c;

        public c(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, a aVar) {
            this.a = lockFreeLinkedListNode;
            this.b = lockFreeLinkedListNode2;
            this.c = aVar;
        }

        @Override // o.yh5
        public ev a() {
            return this.c.b();
        }

        @Override // o.yh5
        public Object c(Object obj) {
            Object f;
            Object obj2;
            if (obj != null) {
                LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                Object j = this.c.j(this);
                Object obj3 = v84.a;
                if (j == obj3) {
                    LockFreeLinkedListNode lockFreeLinkedListNode2 = this.b;
                    if (i1.a(LockFreeLinkedListNode.a, lockFreeLinkedListNode, this, lockFreeLinkedListNode2.P())) {
                        this.c.k(lockFreeLinkedListNode);
                        lockFreeLinkedListNode2.z(null);
                    }
                    return obj3;
                }
                if (j != null) {
                    f = a().e(j);
                } else {
                    f = a().f();
                }
                if (f == dv.a) {
                    obj2 = a();
                } else if (f == null) {
                    obj2 = this.c.n(lockFreeLinkedListNode, this.b);
                } else {
                    obj2 = this.b;
                }
                i1.a(LockFreeLinkedListNode.a, lockFreeLinkedListNode, this, obj2);
                return null;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        }

        public final void d() {
            this.c.g(this);
        }

        @Override // o.yh5
        public String toString() {
            return "PrepareOp(op=" + a() + ')';
        }
    }

    /* loaded from: classes5.dex */
    public static class d extends a {
        public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_affectedNode");
        public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_originalNext");
        @NotNull
        private volatile /* synthetic */ Object _affectedNode = null;
        @NotNull
        private volatile /* synthetic */ Object _originalNext = null;
        public final LockFreeLinkedListNode b;

        public d(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.b = lockFreeLinkedListNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public Object e(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (lockFreeLinkedListNode == this.b) {
                return u84.b();
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public final void f(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
            lockFreeLinkedListNode2.z(null);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public void g(c cVar) {
            i1.a(c, this, null, cVar.a);
            i1.a(d, this, null, cVar.b);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public final LockFreeLinkedListNode h() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public final LockFreeLinkedListNode i() {
            return (LockFreeLinkedListNode) this._originalNext;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public final boolean l(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            if (!(obj instanceof fh6)) {
                return false;
            }
            ((fh6) obj).a.K();
            return true;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public final LockFreeLinkedListNode m(yh5 yh5Var) {
            LockFreeLinkedListNode lockFreeLinkedListNode = this.b;
            while (true) {
                Object obj = lockFreeLinkedListNode._next;
                if (obj instanceof yh5) {
                    yh5 yh5Var2 = (yh5) obj;
                    if (yh5Var.b(yh5Var2)) {
                        return null;
                    }
                    yh5Var2.c(this.b);
                } else {
                    return (LockFreeLinkedListNode) obj;
                }
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public final Object n(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
            return lockFreeLinkedListNode2.P();
        }

        public final Object o() {
            LockFreeLinkedListNode h = h();
            cr3.c(h);
            return h;
        }
    }

    public final LockFreeLinkedListNode C(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.L()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) lockFreeLinkedListNode._prev;
        }
        return lockFreeLinkedListNode;
    }

    public final void E(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) lockFreeLinkedListNode._prev;
            if (F() != lockFreeLinkedListNode) {
                return;
            }
        } while (!i1.a(b, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (L()) {
            lockFreeLinkedListNode.z(null);
        }
    }

    public final Object F() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof yh5)) {
                return obj;
            }
            ((yh5) obj).c(this);
        }
    }

    public final LockFreeLinkedListNode H() {
        return u84.c(F());
    }

    public final LockFreeLinkedListNode I() {
        LockFreeLinkedListNode z = z(null);
        if (z == null) {
            return C((LockFreeLinkedListNode) this._prev);
        }
        return z;
    }

    public final void J() {
        ((fh6) F()).a.K();
    }

    public final void K() {
        LockFreeLinkedListNode lockFreeLinkedListNode = this;
        while (true) {
            Object F = lockFreeLinkedListNode.F();
            if (F instanceof fh6) {
                lockFreeLinkedListNode = ((fh6) F).a;
            } else {
                lockFreeLinkedListNode.z(null);
                return;
            }
        }
    }

    public boolean L() {
        return F() instanceof fh6;
    }

    public boolean M() {
        if (O() == null) {
            return true;
        }
        return false;
    }

    public final LockFreeLinkedListNode N() {
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) F();
            if (lockFreeLinkedListNode == this) {
                return null;
            }
            if (lockFreeLinkedListNode.M()) {
                return lockFreeLinkedListNode;
            }
            lockFreeLinkedListNode.J();
        }
    }

    public final LockFreeLinkedListNode O() {
        Object F;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            F = F();
            if (F instanceof fh6) {
                return ((fh6) F).a;
            }
            if (F == this) {
                return (LockFreeLinkedListNode) F;
            }
            lockFreeLinkedListNode = (LockFreeLinkedListNode) F;
        } while (!i1.a(a, this, F, lockFreeLinkedListNode.P()));
        lockFreeLinkedListNode.z(null);
        return null;
    }

    public final fh6 P() {
        fh6 fh6Var = (fh6) this._removedRef;
        if (fh6Var == null) {
            fh6 fh6Var2 = new fh6(this);
            c.lazySet(this, fh6Var2);
            return fh6Var2;
        }
        return fh6Var;
    }

    public final int Q(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, b bVar) {
        b.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        bVar.c = lockFreeLinkedListNode2;
        if (!i1.a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, bVar)) {
            return 0;
        }
        if (bVar.c(this) == null) {
            return 1;
        }
        return 2;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0
            @Nullable
            public Object get() {
                return ce1.a(this.receiver);
            }
        } + '@' + ce1.b(this);
    }

    public final void w(LockFreeLinkedListNode lockFreeLinkedListNode) {
        do {
        } while (!I().x(lockFreeLinkedListNode, this));
    }

    public final boolean x(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
        b.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        if (!i1.a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
            return false;
        }
        lockFreeLinkedListNode.E(lockFreeLinkedListNode2);
        return true;
    }

    public final boolean y(LockFreeLinkedListNode lockFreeLinkedListNode) {
        b.lazySet(lockFreeLinkedListNode, this);
        a.lazySet(lockFreeLinkedListNode, this);
        while (F() == this) {
            if (i1.a(a, this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.E(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
        if (o.i1.a(kotlinx.coroutines.internal.LockFreeLinkedListNode.a, r3, r2, ((o.fh6) r4).a) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlinx.coroutines.internal.LockFreeLinkedListNode z(o.yh5 r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = r7._prev
            kotlinx.coroutines.internal.LockFreeLinkedListNode r0 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r0
            r1 = 0
            r2 = r0
        L6:
            r3 = r1
        L7:
            java.lang.Object r4 = r2._next
            if (r4 != r7) goto L18
            if (r0 != r2) goto Le
            return r2
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.LockFreeLinkedListNode.b
            boolean r0 = o.i1.a(r1, r7, r0, r2)
            if (r0 != 0) goto L17
            goto L0
        L17:
            return r2
        L18:
            boolean r5 = r7.L()
            if (r5 == 0) goto L1f
            return r1
        L1f:
            if (r4 != r8) goto L22
            return r2
        L22:
            boolean r5 = r4 instanceof o.yh5
            if (r5 == 0) goto L38
            if (r8 == 0) goto L32
            r0 = r4
            o.yh5 r0 = (o.yh5) r0
            boolean r0 = r8.b(r0)
            if (r0 == 0) goto L32
            return r1
        L32:
            o.yh5 r4 = (o.yh5) r4
            r4.c(r2)
            goto L0
        L38:
            boolean r5 = r4 instanceof o.fh6
            if (r5 == 0) goto L52
            if (r3 == 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.internal.LockFreeLinkedListNode.a
            o.fh6 r4 = (o.fh6) r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = r4.a
            boolean r2 = o.i1.a(r5, r3, r2, r4)
            if (r2 != 0) goto L4b
            goto L0
        L4b:
            r2 = r3
            goto L6
        L4d:
            java.lang.Object r2 = r2._prev
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            goto L7
        L52:
            r3 = r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeLinkedListNode.z(o.yh5):kotlinx.coroutines.internal.LockFreeLinkedListNode");
    }
}
