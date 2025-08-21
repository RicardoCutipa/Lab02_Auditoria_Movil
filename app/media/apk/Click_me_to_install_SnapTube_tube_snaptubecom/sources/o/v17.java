package o;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import o.it3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class v17 extends t84 implements u17, y17, Continuation, e61 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(v17.class, Object.class, "_state");
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(v17.class, Object.class, "_result");
    @NotNull
    private volatile /* synthetic */ Object _parentHandle;
    @NotNull
    private volatile /* synthetic */ Object _result;
    @NotNull
    volatile /* synthetic */ Object _state = z17.e();
    public final Continuation d;

    /* loaded from: classes5.dex */
    public static final class a extends ev {
        public final v17 b;
        public final bv c;
        public final long d;

        public a(v17 v17Var, bv bvVar) {
            c37 c37Var;
            this.b = v17Var;
            this.c = bvVar;
            c37Var = z17.e;
            this.d = c37Var.a();
            bvVar.d(this);
        }

        @Override // o.ev
        public void d(Object obj, Object obj2) {
            j(obj2);
            this.c.a(this, obj2);
        }

        @Override // o.ev
        public long g() {
            return this.d;
        }

        @Override // o.ev
        public Object i(Object obj) {
            Object k;
            if (obj == null && (k = k()) != null) {
                return k;
            }
            try {
                return this.c.c(this);
            } catch (Throwable th) {
                if (obj == null) {
                    l();
                }
                throw th;
            }
        }

        public final void j(Object obj) {
            boolean z;
            Object e;
            if (obj == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                e = null;
            } else {
                e = z17.e();
            }
            if (i1.a(v17.e, this.b, this, e) && z) {
                this.b.U();
            }
        }

        public final Object k() {
            v17 v17Var = this.b;
            while (true) {
                Object obj = v17Var._state;
                if (obj == this) {
                    return null;
                }
                if (obj instanceof yh5) {
                    ((yh5) obj).c(this.b);
                } else if (obj == z17.e()) {
                    if (i1.a(v17.e, this.b, z17.e(), this)) {
                        return null;
                    }
                } else {
                    return z17.d();
                }
            }
        }

        public final void l() {
            i1.a(v17.e, this.b, this, z17.e());
        }

        @Override // o.yh5
        public String toString() {
            return "AtomicSelectOp(sequence=" + g() + ')';
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends LockFreeLinkedListNode {
        public final go1 d;

        public b(go1 go1Var) {
            this.d = go1Var;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends yh5 {
        public final LockFreeLinkedListNode.c a;

        public c(LockFreeLinkedListNode.c cVar) {
            this.a = cVar;
        }

        @Override // o.yh5
        public ev a() {
            return this.a.a();
        }

        @Override // o.yh5
        public Object c(Object obj) {
            Object e;
            if (obj != null) {
                v17 v17Var = (v17) obj;
                this.a.d();
                Object e2 = this.a.a().e(null);
                if (e2 == null) {
                    e = this.a.c;
                } else {
                    e = z17.e();
                }
                i1.a(v17.e, v17Var, this, e);
                return e2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.selects.SelectBuilderImpl<*>");
        }
    }

    /* loaded from: classes5.dex */
    public final class d extends kt3 {
        public d() {
        }

        @Override // o.by0
        public void R(Throwable th) {
            if (v17.this.l()) {
                v17.this.p(S().k());
            }
        }

        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            R((Throwable) obj);
            return dd8.a;
        }
    }

    /* loaded from: classes5.dex */
    public static final class e implements Runnable {
        public final /* synthetic */ vu2 b;

        public e(vu2 vu2Var) {
            this.b = vu2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (v17.this.l()) {
                oh0.c(this.b, v17.this.o());
            }
        }
    }

    public v17(Continuation continuation) {
        Object obj;
        this.d = continuation;
        obj = z17.c;
        this._result = obj;
        this._parentHandle = null;
    }

    private final void Y() {
        it3 it3Var = (it3) getContext().get(it3.u0);
        if (it3Var == null) {
            return;
        }
        go1 d2 = it3.a.d(it3Var, true, false, new d(), 2, null);
        Z(d2);
        if (f()) {
            d2.dispose();
        }
    }

    public final void U() {
        go1 V = V();
        if (V != null) {
            V.dispose();
        }
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) F(); !cr3.a(lockFreeLinkedListNode, this); lockFreeLinkedListNode = lockFreeLinkedListNode.H()) {
            if (lockFreeLinkedListNode instanceof b) {
                ((b) lockFreeLinkedListNode).d.dispose();
            }
        }
    }

    public final go1 V() {
        return (go1) this._parentHandle;
    }

    public final Object W() {
        Object obj;
        Object obj2;
        Object obj3;
        if (!f()) {
            Y();
        }
        Object obj4 = this._result;
        obj = z17.c;
        if (obj4 == obj) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            obj3 = z17.c;
            if (i1.a(atomicReferenceFieldUpdater, this, obj3, dr3.f())) {
                return dr3.f();
            }
            obj4 = this._result;
        }
        obj2 = z17.d;
        if (obj4 != obj2) {
            if (!(obj4 instanceof zx0)) {
                return obj4;
            }
            throw ((zx0) obj4).a;
        }
        throw new IllegalStateException("Already resumed");
    }

    public final void X(Throwable th) {
        if (l()) {
            Result.a aVar = Result.Companion;
            resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
        } else if (!(th instanceof CancellationException)) {
            Object W = W();
            if (!(W instanceof zx0) || ((zx0) W).a != th) {
                a61.a(getContext(), th);
            }
        }
    }

    public final void Z(go1 go1Var) {
        this._parentHandle = go1Var;
    }

    @Override // o.y17
    public boolean f() {
        while (true) {
            Object obj = this._state;
            if (obj == z17.e()) {
                return false;
            }
            if (obj instanceof yh5) {
                ((yh5) obj).c(this);
            } else {
                return true;
            }
        }
    }

    @Override // o.u17
    public void g(long j, vu2 vu2Var) {
        if (j <= 0) {
            if (l()) {
                zc8.c(vu2Var, o());
                return;
            }
            return;
        }
        q(yi1.b(getContext()).m(j, new e(vu2Var), getContext()));
    }

    @Override // o.e61
    public e61 getCallerFrame() {
        Continuation continuation = this.d;
        if (continuation instanceof e61) {
            return (e61) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.d.getContext();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        U();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        return o.lh0.a;
     */
    @Override // o.y17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(kotlinx.coroutines.internal.LockFreeLinkedListNode.c r4) {
        /*
            r3 = this;
        L0:
            java.lang.Object r0 = r3._state
            java.lang.Object r1 = o.z17.e()
            r2 = 0
            if (r0 != r1) goto L36
            if (r4 != 0) goto L18
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = o.v17.e
            java.lang.Object r1 = o.z17.e()
            boolean r0 = o.i1.a(r0, r3, r1, r2)
            if (r0 != 0) goto L30
            goto L0
        L18:
            o.v17$c r0 = new o.v17$c
            r0.<init>(r4)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = o.v17.e
            java.lang.Object r2 = o.z17.e()
            boolean r1 = o.i1.a(r1, r3, r2, r0)
            if (r1 == 0) goto L0
            java.lang.Object r4 = r0.c(r3)
            if (r4 == 0) goto L30
            return r4
        L30:
            r3.U()
            o.vt7 r4 = o.lh0.a
            return r4
        L36:
            boolean r1 = r0 instanceof o.yh5
            if (r1 == 0) goto L6a
            if (r4 == 0) goto L64
            o.ev r1 = r4.a()
            boolean r2 = r1 instanceof o.v17.a
            if (r2 == 0) goto L58
            r2 = r1
            o.v17$a r2 = (o.v17.a) r2
            o.v17 r2 = r2.b
            if (r2 == r3) goto L4c
            goto L58
        L4c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot use matching select clauses on the same object"
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L58:
            r2 = r0
            o.yh5 r2 = (o.yh5) r2
            boolean r1 = r1.b(r2)
            if (r1 == 0) goto L64
            java.lang.Object r4 = o.dv.b
            return r4
        L64:
            o.yh5 r0 = (o.yh5) r0
            r0.c(r3)
            goto L0
        L6a:
            if (r4 != 0) goto L6d
            return r2
        L6d:
            kotlinx.coroutines.internal.LockFreeLinkedListNode$a r4 = r4.c
            if (r0 != r4) goto L74
            o.vt7 r4 = o.lh0.a
            return r4
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.v17.k(kotlinx.coroutines.internal.LockFreeLinkedListNode$c):java.lang.Object");
    }

    @Override // o.y17
    public boolean l() {
        Object k = k(null);
        if (k == lh0.a) {
            return true;
        }
        if (k == null) {
            return false;
        }
        throw new IllegalStateException(("Unexpected trySelectIdempotent result " + k).toString());
    }

    @Override // o.y17
    public Object n(bv bvVar) {
        return new a(this, bvVar).c(null);
    }

    @Override // o.y17
    public void p(Throwable th) {
        Object obj;
        Object obj2;
        Object obj3;
        while (true) {
            Object obj4 = this._result;
            obj = z17.c;
            if (obj4 == obj) {
                zx0 zx0Var = new zx0(th, false, 2, null);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                obj2 = z17.c;
                if (i1.a(atomicReferenceFieldUpdater, this, obj2, zx0Var)) {
                    return;
                }
            } else if (obj4 == dr3.f()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                Object f2 = dr3.f();
                obj3 = z17.d;
                if (i1.a(atomicReferenceFieldUpdater2, this, f2, obj3)) {
                    Continuation d2 = IntrinsicsKt__IntrinsicsJvmKt.d(this.d);
                    Result.a aVar = Result.Companion;
                    d2.resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
                    return;
                }
            } else {
                throw new IllegalStateException("Already resumed");
            }
        }
    }

    @Override // o.y17
    public void q(go1 go1Var) {
        b bVar = new b(go1Var);
        if (!f()) {
            w(bVar);
            if (!f()) {
                return;
            }
        }
        go1Var.dispose();
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = this._result;
            obj2 = z17.c;
            if (obj5 == obj2) {
                Object d2 = cy0.d(obj, null, 1, null);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                obj3 = z17.c;
                if (i1.a(atomicReferenceFieldUpdater, this, obj3, d2)) {
                    return;
                }
            } else if (obj5 == dr3.f()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                Object f2 = dr3.f();
                obj4 = z17.d;
                if (i1.a(atomicReferenceFieldUpdater2, this, f2, obj4)) {
                    if (Result.m513isFailureimpl(obj)) {
                        Continuation continuation = this.d;
                        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(obj);
                        cr3.c(m511exceptionOrNullimpl);
                        continuation.resumeWith(Result.m508constructorimpl(kotlin.c.a(m511exceptionOrNullimpl)));
                        return;
                    }
                    this.d.resumeWith(obj);
                    return;
                }
            } else {
                throw new IllegalStateException("Already resumed");
            }
        }
    }

    @Override // o.u17
    public void s(w17 w17Var, jv2 jv2Var) {
        w17Var.o(this, jv2Var);
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return "SelectInstance(state=" + this._state + ", result=" + this._result + ')';
    }

    @Override // o.y17
    public Continuation o() {
        return this;
    }
}
