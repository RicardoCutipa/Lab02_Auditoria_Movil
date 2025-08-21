package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import o.be1;
import o.ce1;
import o.cu0;
import o.dd8;
import o.dr3;
import o.dv;
import o.ed6;
import o.gd6;
import o.go1;
import o.j1;
import o.jh0;
import o.jk0;
import o.jm3;
import o.jv2;
import o.kh0;
import o.l90;
import o.lh0;
import o.m27;
import o.mh0;
import o.mm7;
import o.nc0;
import o.nk0;
import o.oh0;
import o.t84;
import o.u84;
import o.v84;
import o.vt7;
import o.vu2;
import o.w17;
import o.y;
import o.y17;
import o.yj0;
import o.z17;
import o.zc8;
/* loaded from: classes5.dex */
public abstract class AbstractChannel extends j1 implements yj0 {

    /* loaded from: classes5.dex */
    public static final class a implements jk0 {
        public final AbstractChannel a;
        public Object b = y.d;

        public a(AbstractChannel abstractChannel) {
            this.a = abstractChannel;
        }

        @Override // o.jk0
        public Object a(Continuation continuation) {
            Object obj = this.b;
            vt7 vt7Var = y.d;
            if (obj != vt7Var) {
                return nc0.a(b(obj));
            }
            Object X = this.a.X();
            this.b = X;
            if (X != vt7Var) {
                return nc0.a(b(X));
            }
            return c(continuation);
        }

        public final boolean b(Object obj) {
            if (obj instanceof cu0) {
                cu0 cu0Var = (cu0) obj;
                if (cu0Var.d == null) {
                    return false;
                }
                throw mm7.a(cu0Var.Y());
            }
            return true;
        }

        public final Object c(Continuation continuation) {
            vu2 vu2Var;
            kh0 b = mh0.b(IntrinsicsKt__IntrinsicsJvmKt.d(continuation));
            d dVar = new d(this, b);
            while (true) {
                if (this.a.M(dVar)) {
                    this.a.b0(b, dVar);
                    break;
                }
                Object X = this.a.X();
                d(X);
                if (X instanceof cu0) {
                    cu0 cu0Var = (cu0) X;
                    if (cu0Var.d == null) {
                        Result.a aVar = Result.Companion;
                        b.resumeWith(Result.m508constructorimpl(nc0.a(false)));
                    } else {
                        Result.a aVar2 = Result.Companion;
                        b.resumeWith(Result.m508constructorimpl(kotlin.c.a(cu0Var.Y())));
                    }
                } else if (X != y.d) {
                    Boolean a = nc0.a(true);
                    vu2 vu2Var2 = this.a.a;
                    if (vu2Var2 != null) {
                        vu2Var = OnUndeliveredElementKt.a(vu2Var2, X, b.getContext());
                    } else {
                        vu2Var = null;
                    }
                    b.D(a, vu2Var);
                }
            }
            Object u = b.u();
            if (u == dr3.f()) {
                be1.c(continuation);
            }
            return u;
        }

        public final void d(Object obj) {
            this.b = obj;
        }

        @Override // o.jk0
        public Object next() {
            Object obj = this.b;
            if (!(obj instanceof cu0)) {
                vt7 vt7Var = y.d;
                if (obj != vt7Var) {
                    this.b = vt7Var;
                    return obj;
                }
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            throw mm7.a(((cu0) obj).Y());
        }
    }

    /* loaded from: classes5.dex */
    public static class b extends ed6 {
        public final jh0 d;
        public final int e;

        public b(jh0 jh0Var, int i) {
            this.d = jh0Var;
            this.e = i;
        }

        @Override // o.ed6
        public void T(cu0 cu0Var) {
            if (this.e == 1) {
                this.d.resumeWith(Result.m508constructorimpl(nk0.b(nk0.b.a(cu0Var.d))));
                return;
            }
            jh0 jh0Var = this.d;
            Result.a aVar = Result.Companion;
            jh0Var.resumeWith(Result.m508constructorimpl(kotlin.c.a(cu0Var.Y())));
        }

        public final Object U(Object obj) {
            if (this.e == 1) {
                return nk0.b(nk0.b.c(obj));
            }
            return obj;
        }

        @Override // o.gd6
        public void h(Object obj) {
            this.d.G(lh0.a);
        }

        @Override // o.gd6
        public vt7 r(Object obj, LockFreeLinkedListNode.c cVar) {
            LockFreeLinkedListNode.a aVar;
            jh0 jh0Var = this.d;
            Object U = U(obj);
            if (cVar != null) {
                aVar = cVar.c;
            } else {
                aVar = null;
            }
            if (jh0Var.m(U, aVar, S(obj)) == null) {
                return null;
            }
            if (cVar != null) {
                cVar.d();
            }
            return lh0.a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ReceiveElement@" + ce1.b(this) + "[receiveMode=" + this.e + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends b {
        public final vu2 f;

        public c(jh0 jh0Var, int i, vu2 vu2Var) {
            super(jh0Var, i);
            this.f = vu2Var;
        }

        @Override // o.ed6
        public vu2 S(Object obj) {
            return OnUndeliveredElementKt.a(this.f, obj, this.d.getContext());
        }
    }

    /* loaded from: classes5.dex */
    public static class d extends ed6 {
        public final a d;
        public final jh0 e;

        public d(a aVar, jh0 jh0Var) {
            this.d = aVar;
            this.e = jh0Var;
        }

        @Override // o.ed6
        public vu2 S(Object obj) {
            vu2 vu2Var = this.d.a.a;
            if (vu2Var != null) {
                return OnUndeliveredElementKt.a(vu2Var, obj, this.e.getContext());
            }
            return null;
        }

        @Override // o.ed6
        public void T(cu0 cu0Var) {
            Object i;
            if (cu0Var.d == null) {
                i = jh0.a.a(this.e, Boolean.FALSE, null, 2, null);
            } else {
                i = this.e.i(cu0Var.Y());
            }
            if (i != null) {
                this.d.d(cu0Var);
                this.e.G(i);
            }
        }

        @Override // o.gd6
        public void h(Object obj) {
            this.d.d(obj);
            this.e.G(lh0.a);
        }

        @Override // o.gd6
        public vt7 r(Object obj, LockFreeLinkedListNode.c cVar) {
            LockFreeLinkedListNode.a aVar;
            jh0 jh0Var = this.e;
            Boolean bool = Boolean.TRUE;
            if (cVar != null) {
                aVar = cVar.c;
            } else {
                aVar = null;
            }
            if (jh0Var.m(bool, aVar, S(obj)) == null) {
                return null;
            }
            if (cVar != null) {
                cVar.d();
            }
            return lh0.a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ReceiveHasNext@" + ce1.b(this);
        }
    }

    /* loaded from: classes5.dex */
    public static final class e extends ed6 implements go1 {
        public final AbstractChannel d;
        public final y17 e;
        public final jv2 f;
        public final int g;

        public e(AbstractChannel abstractChannel, y17 y17Var, jv2 jv2Var, int i) {
            this.d = abstractChannel;
            this.e = y17Var;
            this.f = jv2Var;
            this.g = i;
        }

        @Override // o.ed6
        public vu2 S(Object obj) {
            vu2 vu2Var = this.d.a;
            if (vu2Var != null) {
                return OnUndeliveredElementKt.a(vu2Var, obj, this.e.o().getContext());
            }
            return null;
        }

        @Override // o.ed6
        public void T(cu0 cu0Var) {
            if (!this.e.l()) {
                return;
            }
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    oh0.e(this.f, nk0.b(nk0.b.a(cu0Var.d)), this.e.o(), null, 4, null);
                    return;
                }
                return;
            }
            this.e.p(cu0Var.Y());
        }

        @Override // o.go1
        public void dispose() {
            if (M()) {
                this.d.V();
            }
        }

        @Override // o.gd6
        public void h(Object obj) {
            Object obj2;
            jv2 jv2Var = this.f;
            if (this.g == 1) {
                obj2 = nk0.b(nk0.b.c(obj));
            } else {
                obj2 = obj;
            }
            oh0.d(jv2Var, obj2, this.e.o(), S(obj));
        }

        @Override // o.gd6
        public vt7 r(Object obj, LockFreeLinkedListNode.c cVar) {
            return (vt7) this.e.k(cVar);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ReceiveSelect@" + ce1.b(this) + '[' + this.e + ",receiveMode=" + this.g + ']';
        }
    }

    /* loaded from: classes5.dex */
    public final class f extends l90 {
        public final ed6 a;

        public f(ed6 ed6Var) {
            this.a = ed6Var;
        }

        @Override // o.bh0
        public void a(Throwable th) {
            if (this.a.M()) {
                AbstractChannel.this.V();
            }
        }

        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return dd8.a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.a + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class g extends LockFreeLinkedListNode.d {
        public g(t84 t84Var) {
            super(t84Var);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.d, kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public Object e(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (!(lockFreeLinkedListNode instanceof cu0)) {
                if (!(lockFreeLinkedListNode instanceof m27)) {
                    return y.d;
                }
                return null;
            }
            return lockFreeLinkedListNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public Object j(LockFreeLinkedListNode.c cVar) {
            vt7 U = ((m27) cVar.a).U(cVar);
            if (U == null) {
                return v84.a;
            }
            Object obj = dv.b;
            if (U == obj) {
                return obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public void k(LockFreeLinkedListNode lockFreeLinkedListNode) {
            ((m27) lockFreeLinkedListNode).V();
        }
    }

    /* loaded from: classes5.dex */
    public static final class h extends LockFreeLinkedListNode.b {
        public final /* synthetic */ AbstractChannel d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LockFreeLinkedListNode lockFreeLinkedListNode, AbstractChannel abstractChannel) {
            super(lockFreeLinkedListNode);
            this.d = abstractChannel;
        }

        @Override // o.ev
        /* renamed from: k */
        public Object i(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.d.Q()) {
                return null;
            }
            return u84.a();
        }
    }

    /* loaded from: classes5.dex */
    public static final class i implements w17 {
        public i() {
        }

        @Override // o.w17
        public void o(y17 y17Var, jv2 jv2Var) {
            AbstractChannel.this.a0(y17Var, 0, jv2Var);
        }
    }

    /* loaded from: classes5.dex */
    public static final class j implements w17 {
        public j() {
        }

        @Override // o.w17
        public void o(y17 y17Var, jv2 jv2Var) {
            AbstractChannel.this.a0(y17Var, 1, jv2Var);
        }
    }

    public AbstractChannel(vu2 vu2Var) {
        super(vu2Var);
    }

    @Override // o.j1
    public gd6 D() {
        gd6 D = super.D();
        if (D != null && !(D instanceof cu0)) {
            V();
        }
        return D;
    }

    public final boolean K(Throwable th) {
        boolean C = C(th);
        T(C);
        return C;
    }

    public final g L() {
        return new g(k());
    }

    public final boolean M(ed6 ed6Var) {
        boolean N = N(ed6Var);
        if (N) {
            W();
        }
        return N;
    }

    public boolean N(ed6 ed6Var) {
        int Q;
        LockFreeLinkedListNode I;
        if (P()) {
            t84 k = k();
            do {
                I = k.I();
                if (!(!(I instanceof m27))) {
                    return false;
                }
            } while (!I.x(ed6Var, k));
        } else {
            t84 k2 = k();
            h hVar = new h(ed6Var, this);
            do {
                LockFreeLinkedListNode I2 = k2.I();
                if (!(!(I2 instanceof m27))) {
                    return false;
                }
                Q = I2.Q(ed6Var, k2, hVar);
                if (Q != 1) {
                }
            } while (Q != 2);
            return false;
        }
        return true;
    }

    public final boolean O(y17 y17Var, jv2 jv2Var, int i2) {
        e eVar = new e(this, y17Var, jv2Var, i2);
        boolean M = M(eVar);
        if (M) {
            y17Var.q(eVar);
        }
        return M;
    }

    public abstract boolean P();

    public abstract boolean Q();

    public boolean R() {
        if (i() != null && Q()) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        if (!(k().H() instanceof m27) && Q()) {
            return true;
        }
        return false;
    }

    public void T(boolean z) {
        cu0 j2 = j();
        if (j2 != null) {
            Object b2 = jm3.b(null, 1, null);
            while (true) {
                LockFreeLinkedListNode I = j2.I();
                if (I instanceof t84) {
                    U(b2, j2);
                    return;
                } else if (!I.M()) {
                    I.J();
                } else {
                    b2 = jm3.c(b2, (m27) I);
                }
            }
        } else {
            throw new IllegalStateException("Cannot happen".toString());
        }
    }

    public void U(Object obj, cu0 cu0Var) {
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                ((m27) obj).T(cu0Var);
                return;
            }
            ArrayList arrayList = (ArrayList) obj;
            int size = arrayList.size();
            while (true) {
                size--;
                if (-1 < size) {
                    ((m27) arrayList.get(size)).T(cu0Var);
                } else {
                    return;
                }
            }
        }
    }

    public void V() {
    }

    public void W() {
    }

    public Object X() {
        while (true) {
            m27 G = G();
            if (G == null) {
                return y.d;
            }
            if (G.U(null) != null) {
                G.R();
                return G.S();
            }
            G.V();
        }
    }

    public Object Y(y17 y17Var) {
        g L = L();
        Object n = y17Var.n(L);
        if (n != null) {
            return n;
        }
        ((m27) L.o()).R();
        return ((m27) L.o()).S();
    }

    public final Object Z(int i2, Continuation continuation) {
        b cVar;
        kh0 b2 = mh0.b(IntrinsicsKt__IntrinsicsJvmKt.d(continuation));
        if (this.a == null) {
            cVar = new b(b2, i2);
        } else {
            cVar = new c(b2, i2, this.a);
        }
        while (true) {
            if (M(cVar)) {
                b0(b2, cVar);
                break;
            }
            Object X = X();
            if (X instanceof cu0) {
                cVar.T((cu0) X);
                break;
            } else if (X != y.d) {
                b2.D(cVar.U(X), cVar.S(X));
                break;
            }
        }
        Object u = b2.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    public final void a0(y17 y17Var, int i2, jv2 jv2Var) {
        while (!y17Var.f()) {
            if (S()) {
                if (O(y17Var, jv2Var, i2)) {
                    return;
                }
            } else {
                Object Y = Y(y17Var);
                if (Y == z17.d()) {
                    return;
                }
                if (Y != y.d && Y != dv.b) {
                    c0(jv2Var, y17Var, i2, Y);
                }
            }
        }
    }

    @Override // o.fd6
    public final void b(CancellationException cancellationException) {
        if (R()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(ce1.a(this) + " was cancelled");
        }
        K(cancellationException);
    }

    public final void b0(jh0 jh0Var, ed6 ed6Var) {
        jh0Var.A(new f(ed6Var));
    }

    public final void c0(jv2 jv2Var, y17 y17Var, int i2, Object obj) {
        Object c2;
        boolean z = obj instanceof cu0;
        if (z) {
            if (i2 != 0) {
                if (i2 != 1 || !y17Var.l()) {
                    return;
                }
                zc8.d(jv2Var, nk0.b(nk0.b.a(((cu0) obj).d)), y17Var.o());
                return;
            }
            throw mm7.a(((cu0) obj).Y());
        } else if (i2 == 1) {
            nk0.b bVar = nk0.b;
            if (z) {
                c2 = bVar.a(((cu0) obj).d);
            } else {
                c2 = bVar.c(obj);
            }
            zc8.d(jv2Var, nk0.b(c2), y17Var.o());
        } else {
            zc8.d(jv2Var, obj, y17Var.o());
        }
    }

    @Override // o.fd6
    public final jk0 iterator() {
        return new a(this);
    }

    @Override // o.fd6
    public final w17 p() {
        return new i();
    }

    @Override // o.fd6
    public final w17 q() {
        return new j();
    }

    @Override // o.fd6
    public final Object s() {
        Object X = X();
        if (X == y.d) {
            return nk0.b.b();
        }
        if (X instanceof cu0) {
            return nk0.b.a(((cu0) X).d);
        }
        return nk0.b.c(X);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // o.fd6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1
            if (r0 == 0) goto L13
            r0 = r5
            kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1 r0 = (kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1 r0 = new kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.c.b(r5)
            goto L5b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.c.b(r5)
            java.lang.Object r5 = r4.X()
            o.vt7 r2 = o.y.d
            if (r5 == r2) goto L52
            boolean r0 = r5 instanceof o.cu0
            if (r0 == 0) goto L4b
            o.nk0$b r0 = o.nk0.b
            o.cu0 r5 = (o.cu0) r5
            java.lang.Throwable r5 = r5.d
            java.lang.Object r5 = r0.a(r5)
            goto L51
        L4b:
            o.nk0$b r0 = o.nk0.b
            java.lang.Object r5 = r0.c(r5)
        L51:
            return r5
        L52:
            r0.label = r3
            java.lang.Object r5 = r4.Z(r3, r0)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            o.nk0 r5 = (o.nk0) r5
            java.lang.Object r5 = r5.k()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractChannel.z(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
