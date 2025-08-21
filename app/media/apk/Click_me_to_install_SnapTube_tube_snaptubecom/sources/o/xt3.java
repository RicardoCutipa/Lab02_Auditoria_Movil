package o;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import o.it3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class xt3 implements it3, am0, cm5 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(xt3.class, Object.class, "_state");
    @NotNull
    private volatile /* synthetic */ Object _parentHandle;
    @NotNull
    private volatile /* synthetic */ Object _state;

    /* loaded from: classes5.dex */
    public static final class a extends kh0 {
        public final xt3 i;

        public a(Continuation continuation, xt3 xt3Var) {
            super(continuation, 1);
            this.i = xt3Var;
        }

        @Override // o.kh0
        public String H() {
            return "AwaitContinuation";
        }

        @Override // o.kh0
        public Throwable t(it3 it3Var) {
            Throwable e;
            Object n0 = this.i.n0();
            if ((n0 instanceof c) && (e = ((c) n0).e()) != null) {
                return e;
            }
            if (n0 instanceof zx0) {
                return ((zx0) n0).a;
            }
            return it3Var.k();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends wt3 {
        public final xt3 e;
        public final c f;
        public final zl0 g;
        public final Object h;

        public b(xt3 xt3Var, c cVar, zl0 zl0Var, Object obj) {
            this.e = xt3Var;
            this.f = cVar;
            this.g = zl0Var;
            this.h = obj;
        }

        @Override // o.by0
        public void R(Throwable th) {
            this.e.X(this.f, this.g, this.h);
        }

        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            R((Throwable) obj);
            return dd8.a;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements kl3 {
        @NotNull
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        @NotNull
        private volatile /* synthetic */ int _isCompleting;
        @NotNull
        private volatile /* synthetic */ Object _rootCause;
        public final g55 a;

        public c(g55 g55Var, boolean z, Throwable th) {
            this.a = g55Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        public final void a(Throwable th) {
            Throwable e = e();
            if (e == null) {
                l(th);
            } else if (th == e) {
            } else {
                Object c = c();
                if (c == null) {
                    k(th);
                } else if (c instanceof Throwable) {
                    if (th == c) {
                        return;
                    }
                    ArrayList b = b();
                    b.add(c);
                    b.add(th);
                    k(b);
                } else if (c instanceof ArrayList) {
                    ((ArrayList) c).add(th);
                } else {
                    throw new IllegalStateException(("State is " + c).toString());
                }
            }
        }

        public final ArrayList b() {
            return new ArrayList(4);
        }

        public final Object c() {
            return this._exceptionsHolder;
        }

        @Override // o.kl3
        public g55 d() {
            return this.a;
        }

        public final Throwable e() {
            return (Throwable) this._rootCause;
        }

        public final boolean f() {
            if (e() != null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean g() {
            return this._isCompleting;
        }

        public final boolean h() {
            vt7 vt7Var;
            Object c = c();
            vt7Var = yt3.e;
            if (c == vt7Var) {
                return true;
            }
            return false;
        }

        public final List i(Throwable th) {
            ArrayList arrayList;
            vt7 vt7Var;
            Object c = c();
            if (c == null) {
                arrayList = b();
            } else if (c instanceof Throwable) {
                ArrayList b = b();
                b.add(c);
                arrayList = b;
            } else if (c instanceof ArrayList) {
                arrayList = (ArrayList) c;
            } else {
                throw new IllegalStateException(("State is " + c).toString());
            }
            Throwable e = e();
            if (e != null) {
                arrayList.add(0, e);
            }
            if (th != null && !cr3.a(th, e)) {
                arrayList.add(th);
            }
            vt7Var = yt3.e;
            k(vt7Var);
            return arrayList;
        }

        @Override // o.kl3
        public boolean isActive() {
            if (e() == null) {
                return true;
            }
            return false;
        }

        public final void j(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final void k(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void l(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + e() + ", exceptions=" + c() + ", list=" + d() + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends LockFreeLinkedListNode.b {
        public final /* synthetic */ xt3 d;
        public final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LockFreeLinkedListNode lockFreeLinkedListNode, xt3 xt3Var, Object obj) {
            super(lockFreeLinkedListNode);
            this.d = xt3Var;
            this.e = obj;
        }

        @Override // o.ev
        /* renamed from: k */
        public Object i(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.d.n0() == this.e) {
                return null;
            }
            return u84.a();
        }
    }

    public xt3(boolean z) {
        this._state = z ? yt3.g : yt3.f;
        this._parentHandle = null;
    }

    public static /* synthetic */ CancellationException O0(xt3 xt3Var, Throwable th, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return xt3Var.N0(th, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    public final void A0(g55 g55Var, Throwable th) {
        C0(th);
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) g55Var.F(); !cr3.a(lockFreeLinkedListNode, g55Var); lockFreeLinkedListNode = lockFreeLinkedListNode.H()) {
            if (lockFreeLinkedListNode instanceof kt3) {
                wt3 wt3Var = (wt3) lockFreeLinkedListNode;
                try {
                    wt3Var.R(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        f62.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + wt3Var + " for " + this, th2);
                        dd8 dd8Var = dd8.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            p0(completionHandlerException);
        }
        S(th);
    }

    public final void B0(g55 g55Var, Throwable th) {
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) g55Var.F(); !cr3.a(lockFreeLinkedListNode, g55Var); lockFreeLinkedListNode = lockFreeLinkedListNode.H()) {
            if (lockFreeLinkedListNode instanceof wt3) {
                wt3 wt3Var = (wt3) lockFreeLinkedListNode;
                try {
                    wt3Var.R(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        f62.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + wt3Var + " for " + this, th2);
                        dd8 dd8Var = dd8.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            p0(completionHandlerException);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [o.hl3] */
    public final void F0(f22 f22Var) {
        g55 g55Var = new g55();
        if (!f22Var.isActive()) {
            g55Var = new hl3(g55Var);
        }
        i1.a(a, this, f22Var, g55Var);
    }

    public final void G0(wt3 wt3Var) {
        wt3Var.y(new g55());
        i1.a(a, this, wt3Var, wt3Var.H());
    }

    public final void H0(y17 y17Var, jv2 jv2Var) {
        Object n0;
        do {
            n0 = n0();
            if (y17Var.f()) {
                return;
            }
            if (!(n0 instanceof kl3)) {
                if (y17Var.l()) {
                    if (n0 instanceof zx0) {
                        y17Var.p(((zx0) n0).a);
                        return;
                    } else {
                        zc8.d(jv2Var, yt3.h(n0), y17Var.o());
                        return;
                    }
                }
                return;
            }
        } while (L0(n0) != 0);
        y17Var.q(g0(new t17(y17Var, jv2Var)));
    }

    public final void I0(wt3 wt3Var) {
        Object n0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        f22 f22Var;
        do {
            n0 = n0();
            if (n0 instanceof wt3) {
                if (n0 != wt3Var) {
                    return;
                }
                atomicReferenceFieldUpdater = a;
                f22Var = yt3.g;
            } else if ((n0 instanceof kl3) && ((kl3) n0).d() != null) {
                wt3Var.M();
                return;
            } else {
                return;
            }
        } while (!i1.a(atomicReferenceFieldUpdater, this, n0, f22Var));
    }

    public final boolean J(Object obj, g55 g55Var, wt3 wt3Var) {
        int Q;
        d dVar = new d(wt3Var, this, obj);
        do {
            Q = g55Var.I().Q(wt3Var, g55Var, dVar);
            if (Q == 1) {
                return true;
            }
        } while (Q != 2);
        return false;
    }

    public final void J0(y17 y17Var, jv2 jv2Var) {
        Object n0 = n0();
        if (n0 instanceof zx0) {
            y17Var.p(((zx0) n0).a);
        } else {
            oh0.e(jv2Var, yt3.h(n0), y17Var.o(), null, 4, null);
        }
    }

    public final void K(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Throwable th2 = (Throwable) it2.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                f62.a(th, th2);
            }
        }
    }

    public final void K0(yl0 yl0Var) {
        this._parentHandle = yl0Var;
    }

    public final int L0(Object obj) {
        f22 f22Var;
        if (obj instanceof f22) {
            if (((f22) obj).isActive()) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            f22Var = yt3.g;
            if (!i1.a(atomicReferenceFieldUpdater, this, obj, f22Var)) {
                return -1;
            }
            E0();
            return 1;
        } else if (!(obj instanceof hl3)) {
            return 0;
        } else {
            if (!i1.a(a, this, obj, ((hl3) obj).d())) {
                return -1;
            }
            E0();
            return 1;
        }
    }

    public final Object M(Continuation continuation) {
        Object n0;
        do {
            n0 = n0();
            if (!(n0 instanceof kl3)) {
                if (!(n0 instanceof zx0)) {
                    return yt3.h(n0);
                }
                throw ((zx0) n0).a;
            }
        } while (L0(n0) < 0);
        return N(continuation);
    }

    public final String M0(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.f()) {
                return "Cancelling";
            }
            if (!cVar.g()) {
                return "Active";
            }
            return "Completing";
        } else if (obj instanceof kl3) {
            if (((kl3) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof zx0) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public final Object N(Continuation continuation) {
        a aVar = new a(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), this);
        aVar.y();
        mh0.a(aVar, g0(new wk6(aVar)));
        Object u = aVar.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    public final CancellationException N0(Throwable th, String str) {
        CancellationException cancellationException;
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            if (str == null) {
                str = T();
            }
            cancellationException = new JobCancellationException(str, th, this);
        }
        return cancellationException;
    }

    public final boolean O(Throwable th) {
        return P(th);
    }

    public final boolean P(Object obj) {
        Object obj2;
        vt7 vt7Var;
        vt7 vt7Var2;
        vt7 vt7Var3;
        obj2 = yt3.a;
        if (!k0() || (obj2 = R(obj)) != yt3.b) {
            vt7Var = yt3.a;
            if (obj2 == vt7Var) {
                obj2 = u0(obj);
            }
            vt7Var2 = yt3.a;
            if (obj2 != vt7Var2 && obj2 != yt3.b) {
                vt7Var3 = yt3.d;
                if (obj2 == vt7Var3) {
                    return false;
                }
                L(obj2);
                return true;
            }
            return true;
        }
        return true;
    }

    public final String P0() {
        return y0() + '{' + M0(n0()) + '}';
    }

    public void Q(Throwable th) {
        P(th);
    }

    public final boolean Q0(kl3 kl3Var, Object obj) {
        if (!i1.a(a, this, kl3Var, yt3.g(obj))) {
            return false;
        }
        C0(null);
        D0(obj);
        W(kl3Var, obj);
        return true;
    }

    public final Object R(Object obj) {
        vt7 vt7Var;
        Object S0;
        vt7 vt7Var2;
        do {
            Object n0 = n0();
            if (!(n0 instanceof kl3) || ((n0 instanceof c) && ((c) n0).g())) {
                vt7Var = yt3.a;
                return vt7Var;
            }
            S0 = S0(n0, new zx0(a0(obj), false, 2, null));
            vt7Var2 = yt3.c;
        } while (S0 == vt7Var2);
        return S0;
    }

    public final boolean R0(kl3 kl3Var, Throwable th) {
        g55 l0 = l0(kl3Var);
        if (l0 == null) {
            return false;
        }
        if (!i1.a(a, this, kl3Var, new c(l0, false, th))) {
            return false;
        }
        A0(l0, th);
        return true;
    }

    public final boolean S(Throwable th) {
        if (r0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        yl0 m0 = m0();
        if (m0 != null && m0 != k55.a) {
            if (m0.c(th) || z) {
                return true;
            }
            return false;
        }
        return z;
    }

    public final Object S0(Object obj, Object obj2) {
        vt7 vt7Var;
        vt7 vt7Var2;
        if (!(obj instanceof kl3)) {
            vt7Var2 = yt3.a;
            return vt7Var2;
        } else if (((obj instanceof f22) || (obj instanceof wt3)) && !(obj instanceof zl0) && !(obj2 instanceof zx0)) {
            if (!Q0((kl3) obj, obj2)) {
                vt7Var = yt3.c;
                return vt7Var;
            }
            return obj2;
        } else {
            return T0((kl3) obj, obj2);
        }
    }

    public String T() {
        return "Job was cancelled";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, T] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final Object T0(kl3 kl3Var, Object obj) {
        c cVar;
        zx0 zx0Var;
        vt7 vt7Var;
        vt7 vt7Var2;
        vt7 vt7Var3;
        g55 l0 = l0(kl3Var);
        if (l0 == null) {
            vt7Var3 = yt3.c;
            return vt7Var3;
        }
        ?? r2 = 0;
        if (kl3Var instanceof c) {
            cVar = (c) kl3Var;
        } else {
            cVar = null;
        }
        if (cVar == null) {
            cVar = new c(l0, false, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (cVar) {
            if (cVar.g()) {
                vt7Var2 = yt3.a;
                return vt7Var2;
            }
            cVar.j(true);
            if (cVar != kl3Var && !i1.a(a, this, kl3Var, cVar)) {
                vt7Var = yt3.c;
                return vt7Var;
            }
            boolean f = cVar.f();
            if (obj instanceof zx0) {
                zx0Var = (zx0) obj;
            } else {
                zx0Var = null;
            }
            if (zx0Var != null) {
                cVar.a(zx0Var.a);
            }
            Throwable e = cVar.e();
            if (true ^ f) {
                r2 = e;
            }
            ref$ObjectRef.element = r2;
            dd8 dd8Var = dd8.a;
            if (r2 != 0) {
                A0(l0, r2);
            }
            zl0 c0 = c0(kl3Var);
            if (c0 != null && U0(cVar, c0, obj)) {
                return yt3.b;
            }
            return b0(cVar, obj);
        }
    }

    @Override // o.it3
    public final Object U(Continuation continuation) {
        if (!s0()) {
            tt3.g(continuation.getContext());
            return dd8.a;
        }
        Object t0 = t0(continuation);
        if (t0 == dr3.f()) {
            return t0;
        }
        return dd8.a;
    }

    public final boolean U0(c cVar, zl0 zl0Var, Object obj) {
        while (it3.a.d(zl0Var.e, false, false, new b(this, cVar, zl0Var, obj), 1, null) == k55.a) {
            zl0Var = z0(zl0Var);
            if (zl0Var == null) {
                return false;
            }
        }
        return true;
    }

    public boolean V(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        if (P(th) && j0()) {
            return true;
        }
        return false;
    }

    public final void W(kl3 kl3Var, Object obj) {
        zx0 zx0Var;
        yl0 m0 = m0();
        if (m0 != null) {
            m0.dispose();
            K0(k55.a);
        }
        Throwable th = null;
        if (obj instanceof zx0) {
            zx0Var = (zx0) obj;
        } else {
            zx0Var = null;
        }
        if (zx0Var != null) {
            th = zx0Var.a;
        }
        if (kl3Var instanceof wt3) {
            try {
                ((wt3) kl3Var).R(th);
                return;
            } catch (Throwable th2) {
                p0(new CompletionHandlerException("Exception in completion handler " + kl3Var + " for " + this, th2));
                return;
            }
        }
        g55 d2 = kl3Var.d();
        if (d2 != null) {
            B0(d2, th);
        }
    }

    public final void X(c cVar, zl0 zl0Var, Object obj) {
        zl0 z0 = z0(zl0Var);
        if (z0 != null && U0(cVar, z0, obj)) {
            return;
        }
        L(b0(cVar, obj));
    }

    @Override // o.it3
    public final go1 Y(boolean z, boolean z2, vu2 vu2Var) {
        zx0 zx0Var;
        wt3 x0 = x0(vu2Var, z);
        while (true) {
            Object n0 = n0();
            if (n0 instanceof f22) {
                f22 f22Var = (f22) n0;
                if (f22Var.isActive()) {
                    if (i1.a(a, this, n0, x0)) {
                        return x0;
                    }
                } else {
                    F0(f22Var);
                }
            } else {
                Throwable th = null;
                if (n0 instanceof kl3) {
                    g55 d2 = ((kl3) n0).d();
                    if (d2 == null) {
                        if (n0 != null) {
                            G0((wt3) n0);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        }
                    } else {
                        go1 go1Var = k55.a;
                        if (z && (n0 instanceof c)) {
                            synchronized (n0) {
                                try {
                                    th = ((c) n0).e();
                                    if (th != null) {
                                        if ((vu2Var instanceof zl0) && !((c) n0).g()) {
                                        }
                                        dd8 dd8Var = dd8.a;
                                    }
                                    if (J(n0, d2, x0)) {
                                        if (th == null) {
                                            return x0;
                                        }
                                        go1Var = x0;
                                        dd8 dd8Var2 = dd8.a;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        if (th != null) {
                            if (z2) {
                                vu2Var.invoke(th);
                            }
                            return go1Var;
                        } else if (J(n0, d2, x0)) {
                            return x0;
                        }
                    }
                } else {
                    if (z2) {
                        if (n0 instanceof zx0) {
                            zx0Var = (zx0) n0;
                        } else {
                            zx0Var = null;
                        }
                        if (zx0Var != null) {
                            th = zx0Var.a;
                        }
                        vu2Var.invoke(th);
                    }
                    return k55.a;
                }
            }
        }
    }

    @Override // o.it3
    public final boolean a() {
        return !(n0() instanceof kl3);
    }

    public final Throwable a0(Object obj) {
        boolean z;
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof Throwable;
        }
        if (z) {
            Throwable th = (Throwable) obj;
            if (th == null) {
                return new JobCancellationException(T(), null, this);
            }
            return th;
        } else if (obj != null) {
            return ((cm5) obj).v();
        } else {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        }
    }

    @Override // o.it3
    public void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(T(), null, this);
        }
        Q(cancellationException);
    }

    public final Object b0(c cVar, Object obj) {
        zx0 zx0Var;
        Throwable th;
        boolean f;
        Throwable i0;
        if (obj instanceof zx0) {
            zx0Var = (zx0) obj;
        } else {
            zx0Var = null;
        }
        if (zx0Var != null) {
            th = zx0Var.a;
        } else {
            th = null;
        }
        synchronized (cVar) {
            f = cVar.f();
            List i = cVar.i(th);
            i0 = i0(cVar, i);
            if (i0 != null) {
                K(i0, i);
            }
        }
        if (i0 != null && i0 != th) {
            obj = new zx0(i0, false, 2, null);
        }
        if (i0 != null && (S(i0) || o0(i0))) {
            if (obj != null) {
                ((zx0) obj).b();
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
        }
        if (!f) {
            C0(i0);
        }
        D0(obj);
        i1.a(a, this, cVar, yt3.g(obj));
        W(cVar, obj);
        return obj;
    }

    public final zl0 c0(kl3 kl3Var) {
        zl0 zl0Var;
        if (kl3Var instanceof zl0) {
            zl0Var = (zl0) kl3Var;
        } else {
            zl0Var = null;
        }
        if (zl0Var == null) {
            g55 d2 = kl3Var.d();
            if (d2 == null) {
                return null;
            }
            return z0(d2);
        }
        return zl0Var;
    }

    public final Object f0() {
        Object n0 = n0();
        if (!(n0 instanceof kl3)) {
            if (!(n0 instanceof zx0)) {
                return yt3.h(n0);
            }
            throw ((zx0) n0).a;
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, jv2 jv2Var) {
        return it3.a.b(this, obj, jv2Var);
    }

    @Override // o.it3
    public final go1 g0(vu2 vu2Var) {
        return Y(false, true, vu2Var);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext.a get(CoroutineContext.b bVar) {
        return it3.a.c(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public final CoroutineContext.b getKey() {
        return it3.u0;
    }

    public final Throwable h0(Object obj) {
        zx0 zx0Var;
        if (obj instanceof zx0) {
            zx0Var = (zx0) obj;
        } else {
            zx0Var = null;
        }
        if (zx0Var == null) {
            return null;
        }
        return zx0Var.a;
    }

    public final Throwable i0(c cVar, List list) {
        Object obj;
        Object obj2 = null;
        if (list.isEmpty()) {
            if (!cVar.f()) {
                return null;
            }
            return new JobCancellationException(T(), null, this);
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // o.it3
    public boolean isActive() {
        Object n0 = n0();
        if ((n0 instanceof kl3) && ((kl3) n0).isActive()) {
            return true;
        }
        return false;
    }

    @Override // o.it3
    public final boolean isCancelled() {
        Object n0 = n0();
        if (!(n0 instanceof zx0) && (!(n0 instanceof c) || !((c) n0).f())) {
            return false;
        }
        return true;
    }

    public boolean j0() {
        return true;
    }

    @Override // o.it3
    public final CancellationException k() {
        Object n0 = n0();
        if (n0 instanceof c) {
            Throwable e = ((c) n0).e();
            if (e != null) {
                CancellationException N0 = N0(e, ce1.a(this) + " is cancelling");
                if (N0 != null) {
                    return N0;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (!(n0 instanceof kl3)) {
            if (n0 instanceof zx0) {
                return O0(this, ((zx0) n0).a, null, 1, null);
            }
            return new JobCancellationException(ce1.a(this) + " has completed normally", null, this);
        } else {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
    }

    public boolean k0() {
        return false;
    }

    public final g55 l0(kl3 kl3Var) {
        g55 d2 = kl3Var.d();
        if (d2 == null) {
            if (kl3Var instanceof f22) {
                return new g55();
            }
            if (kl3Var instanceof wt3) {
                G0((wt3) kl3Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + kl3Var).toString());
        }
        return d2;
    }

    public final yl0 m0() {
        return (yl0) this._parentHandle;
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b bVar) {
        return it3.a.e(this, bVar);
    }

    public final Object n0() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof yh5)) {
                return obj;
            }
            ((yh5) obj).c(this);
        }
    }

    public boolean o0(Throwable th) {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return it3.a.f(this, coroutineContext);
    }

    public final void q0(it3 it3Var) {
        if (it3Var == null) {
            K0(k55.a);
            return;
        }
        it3Var.start();
        yl0 y = it3Var.y(this);
        K0(y);
        if (a()) {
            y.dispose();
            K0(k55.a);
        }
    }

    public boolean r0() {
        return false;
    }

    public final boolean s0() {
        Object n0;
        do {
            n0 = n0();
            if (!(n0 instanceof kl3)) {
                return false;
            }
        } while (L0(n0) < 0);
        return true;
    }

    @Override // o.it3
    public final boolean start() {
        int L0;
        do {
            L0 = L0(n0());
            if (L0 == 0) {
                return false;
            }
        } while (L0 != 1);
        return true;
    }

    public final Object t0(Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        mh0.a(kh0Var, g0(new xk6(kh0Var)));
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        if (u == dr3.f()) {
            return u;
        }
        return dd8.a;
    }

    public String toString() {
        return P0() + '@' + ce1.b(this);
    }

    public final Object u0(Object obj) {
        vt7 vt7Var;
        vt7 vt7Var2;
        vt7 vt7Var3;
        vt7 vt7Var4;
        vt7 vt7Var5;
        vt7 vt7Var6;
        Throwable th = null;
        Throwable th2 = null;
        while (true) {
            Object n0 = n0();
            if (n0 instanceof c) {
                synchronized (n0) {
                    if (((c) n0).h()) {
                        vt7Var2 = yt3.d;
                        return vt7Var2;
                    }
                    boolean f = ((c) n0).f();
                    if (obj != null || !f) {
                        if (th2 == null) {
                            th2 = a0(obj);
                        }
                        ((c) n0).a(th2);
                    }
                    Throwable e = ((c) n0).e();
                    if (!f) {
                        th = e;
                    }
                    if (th != null) {
                        A0(((c) n0).d(), th);
                    }
                    vt7Var = yt3.a;
                    return vt7Var;
                }
            } else if (!(n0 instanceof kl3)) {
                vt7Var3 = yt3.d;
                return vt7Var3;
            } else {
                if (th2 == null) {
                    th2 = a0(obj);
                }
                kl3 kl3Var = (kl3) n0;
                if (kl3Var.isActive()) {
                    if (R0(kl3Var, th2)) {
                        vt7Var4 = yt3.a;
                        return vt7Var4;
                    }
                } else {
                    Object S0 = S0(n0, new zx0(th2, false, 2, null));
                    vt7Var5 = yt3.a;
                    if (S0 != vt7Var5) {
                        vt7Var6 = yt3.c;
                        if (S0 != vt7Var6) {
                            return S0;
                        }
                    } else {
                        throw new IllegalStateException(("Cannot happen in " + n0).toString());
                    }
                }
            }
        }
    }

    @Override // o.cm5
    public CancellationException v() {
        Throwable th;
        Object n0 = n0();
        CancellationException cancellationException = null;
        if (n0 instanceof c) {
            th = ((c) n0).e();
        } else if (n0 instanceof zx0) {
            th = ((zx0) n0).a;
        } else if (!(n0 instanceof kl3)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + n0).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new JobCancellationException("Parent job is " + M0(n0), th, this);
        }
        return cancellationException;
    }

    public final boolean v0(Object obj) {
        Object S0;
        vt7 vt7Var;
        vt7 vt7Var2;
        do {
            S0 = S0(n0(), obj);
            vt7Var = yt3.a;
            if (S0 == vt7Var) {
                return false;
            }
            if (S0 != yt3.b) {
                vt7Var2 = yt3.c;
            } else {
                return true;
            }
        } while (S0 == vt7Var2);
        L(S0);
        return true;
    }

    @Override // o.am0
    public final void w(cm5 cm5Var) {
        P(cm5Var);
    }

    public final Object w0(Object obj) {
        Object S0;
        vt7 vt7Var;
        vt7 vt7Var2;
        do {
            S0 = S0(n0(), obj);
            vt7Var = yt3.a;
            if (S0 != vt7Var) {
                vt7Var2 = yt3.c;
            } else {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, h0(obj));
            }
        } while (S0 == vt7Var2);
        return S0;
    }

    public final wt3 x0(vu2 vu2Var, boolean z) {
        wt3 wt3Var = null;
        if (z) {
            if (vu2Var instanceof kt3) {
                wt3Var = (kt3) vu2Var;
            }
            if (wt3Var == null) {
                wt3Var = new jr3(vu2Var);
            }
        } else {
            if (vu2Var instanceof wt3) {
                wt3Var = (wt3) vu2Var;
            }
            if (wt3Var == null) {
                wt3Var = new kr3(vu2Var);
            }
        }
        wt3Var.T(this);
        return wt3Var;
    }

    @Override // o.it3
    public final yl0 y(am0 am0Var) {
        return (yl0) it3.a.d(this, true, false, new zl0(am0Var), 2, null);
    }

    public String y0() {
        return ce1.a(this);
    }

    public final zl0 z0(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.L()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.I();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.H();
            if (!lockFreeLinkedListNode.L()) {
                if (lockFreeLinkedListNode instanceof zl0) {
                    return (zl0) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof g55) {
                    return null;
                }
            }
        }
    }

    public void E0() {
    }

    public void C0(Throwable th) {
    }

    public void D0(Object obj) {
    }

    public void L(Object obj) {
    }

    public void p0(Throwable th) {
        throw th;
    }
}
