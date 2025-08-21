package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.channels.BufferOverflow;
import o.be1;
import o.cr3;
import o.dd8;
import o.dr3;
import o.go1;
import o.gz4;
import o.h87;
import o.i87;
import o.io2;
import o.jo2;
import o.kh0;
import o.l1;
import o.m1;
import o.mh0;
import o.n1;
import o.nh0;
import o.vt7;
import o.zv2;
/* loaded from: classes5.dex */
public class SharedFlowImpl extends l1 implements gz4, nh0, zv2 {
    public final int e;
    public final int f;
    public final BufferOverflow g;
    public Object[] h;
    public long i;
    public long j;
    public int k;
    public int l;

    /* loaded from: classes5.dex */
    public static final class a implements go1 {
        public final SharedFlowImpl a;
        public long b;
        public final Object c;
        public final Continuation d;

        public a(SharedFlowImpl sharedFlowImpl, long j, Object obj, Continuation continuation) {
            this.a = sharedFlowImpl;
            this.b = j;
            this.c = obj;
            this.d = continuation;
        }

        @Override // o.go1
        public void dispose() {
            this.a.y(this);
        }
    }

    /* loaded from: classes5.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            a = iArr;
        }
    }

    public SharedFlowImpl(int i, int i2, BufferOverflow bufferOverflow) {
        this.e = i;
        this.f = i2;
        this.g = bufferOverflow;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|(3:(6:(1:(1:11)(2:41|42))(1:43)|12|13|14|15|(3:16|(3:28|29|(2:31|32)(1:33))(4:18|(1:20)|21|(2:23|24)(1:26))|27))(4:44|45|46|47)|37|38)(5:53|54|55|(2:57|(1:59))|61)|48|49|15|(3:16|(0)(0)|27)))|64|6|(0)(0)|48|49|15|(3:16|(0)(0)|27)) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c2, code lost:
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c3, code lost:
        r5 = r8;
        r8 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object A(kotlinx.coroutines.flow.SharedFlowImpl r8, o.jo2 r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.A(kotlinx.coroutines.flow.SharedFlowImpl, o.jo2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object F(SharedFlowImpl sharedFlowImpl, Object obj, Continuation continuation) {
        if (sharedFlowImpl.b(obj)) {
            return dd8.a;
        }
        Object G = sharedFlowImpl.G(obj, continuation);
        if (G == dr3.f()) {
            return G;
        }
        return dd8.a;
    }

    public final void B(long j) {
        n1[] g;
        if (l1.e(this) != 0 && (g = l1.g(this)) != null) {
            for (n1 n1Var : g) {
                if (n1Var != null) {
                    i87 i87Var = (i87) n1Var;
                    long j2 = i87Var.a;
                    if (j2 >= 0 && j2 < j) {
                        i87Var.a = j;
                    }
                }
            }
        }
        this.j = j;
    }

    @Override // o.l1
    /* renamed from: C */
    public i87 i() {
        return new i87();
    }

    @Override // o.l1
    /* renamed from: D */
    public i87[] j(int i) {
        return new i87[i];
    }

    public final void E() {
        Object[] objArr = this.h;
        cr3.c(objArr);
        h87.d(objArr, K(), null);
        this.k--;
        long K = K() + 1;
        if (this.i < K) {
            this.i = K;
        }
        if (this.j < K) {
            B(K);
        }
    }

    public final Object G(Object obj, Continuation continuation) {
        Continuation[] continuationArr;
        a aVar;
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        Continuation[] continuationArr2 = m1.a;
        synchronized (this) {
            try {
                if (R(obj)) {
                    Result.a aVar2 = Result.Companion;
                    kh0Var.resumeWith(Result.m508constructorimpl(dd8.a));
                    continuationArr = I(continuationArr2);
                    aVar = null;
                } else {
                    a aVar3 = new a(this, P() + K(), obj, kh0Var);
                    H(aVar3);
                    this.l++;
                    if (this.f == 0) {
                        continuationArr2 = I(continuationArr2);
                    }
                    continuationArr = continuationArr2;
                    aVar = aVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            mh0.a(kh0Var, aVar);
        }
        for (Continuation continuation2 : continuationArr) {
            if (continuation2 != null) {
                Result.a aVar4 = Result.Companion;
                continuation2.resumeWith(Result.m508constructorimpl(dd8.a));
            }
        }
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        if (u == dr3.f()) {
            return u;
        }
        return dd8.a;
    }

    public final void H(Object obj) {
        int P = P();
        Object[] objArr = this.h;
        if (objArr == null) {
            objArr = Q(null, 0, 2);
        } else if (P >= objArr.length) {
            objArr = Q(objArr, P, objArr.length * 2);
        }
        h87.d(objArr, K() + P, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object[], java.lang.Object] */
    public final Continuation[] I(Continuation[] continuationArr) {
        n1[] g;
        i87 i87Var;
        Continuation continuation;
        int length = continuationArr.length;
        if (l1.e(this) != 0 && (g = l1.g(this)) != null) {
            int length2 = g.length;
            int i = 0;
            continuationArr = continuationArr;
            while (i < length2) {
                n1 n1Var = g[i];
                if (n1Var != null && (continuation = (i87Var = (i87) n1Var).b) != null && T(i87Var) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(continuationArr, Math.max(2, continuationArr.length * 2));
                        cr3.e(copyOf, "copyOf(this, newSize)");
                        continuationArr = copyOf;
                    }
                    continuationArr[length] = continuation;
                    i87Var.b = null;
                    length++;
                }
                i++;
                continuationArr = continuationArr;
            }
        }
        return continuationArr;
    }

    public final long J() {
        return K() + this.k;
    }

    public final long K() {
        return Math.min(this.j, this.i);
    }

    public final Object L() {
        Object[] objArr = this.h;
        cr3.c(objArr);
        return h87.c(objArr, (this.i + O()) - 1);
    }

    public final Object M(long j) {
        Object[] objArr = this.h;
        cr3.c(objArr);
        Object c = h87.c(objArr, j);
        if (c instanceof a) {
            return ((a) c).c;
        }
        return c;
    }

    public final long N() {
        return K() + this.k + this.l;
    }

    public final int O() {
        return (int) ((K() + this.k) - this.i);
    }

    public final int P() {
        return this.k + this.l;
    }

    public final Object[] Q(Object[] objArr, int i, int i2) {
        if (i2 > 0) {
            Object[] objArr2 = new Object[i2];
            this.h = objArr2;
            if (objArr == null) {
                return objArr2;
            }
            long K = K();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + K;
                h87.d(objArr2, j, h87.c(objArr, j));
            }
            return objArr2;
        }
        throw new IllegalStateException("Buffer size overflow".toString());
    }

    public final boolean R(Object obj) {
        if (l() == 0) {
            return S(obj);
        }
        if (this.k >= this.f && this.j <= this.i) {
            int i = b.a[this.g.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return true;
                }
            } else {
                return false;
            }
        }
        H(obj);
        int i2 = this.k + 1;
        this.k = i2;
        if (i2 > this.f) {
            E();
        }
        if (O() > this.e) {
            V(this.i + 1, this.j, J(), N());
        }
        return true;
    }

    public final boolean S(Object obj) {
        if (this.e == 0) {
            return true;
        }
        H(obj);
        int i = this.k + 1;
        this.k = i;
        if (i > this.e) {
            E();
        }
        this.j = K() + this.k;
        return true;
    }

    public final long T(i87 i87Var) {
        long j = i87Var.a;
        if (j < J()) {
            return j;
        }
        if (this.f > 0 || j > K() || this.l == 0) {
            return -1L;
        }
        return j;
    }

    public final Object U(i87 i87Var) {
        Object obj;
        Continuation[] continuationArr = m1.a;
        synchronized (this) {
            try {
                long T = T(i87Var);
                if (T < 0) {
                    obj = h87.a;
                } else {
                    long j = i87Var.a;
                    Object M = M(T);
                    i87Var.a = T + 1;
                    continuationArr = W(j);
                    obj = M;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArr) {
            if (continuation != null) {
                Result.a aVar = Result.Companion;
                continuation.resumeWith(Result.m508constructorimpl(dd8.a));
            }
        }
        return obj;
    }

    public final void V(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long K = K(); K < min; K++) {
            Object[] objArr = this.h;
            cr3.c(objArr);
            h87.d(objArr, K, null);
        }
        this.i = j;
        this.j = j2;
        this.k = (int) (j3 - min);
        this.l = (int) (j4 - j3);
    }

    public final Continuation[] W(long j) {
        int i;
        long j2;
        long j3;
        long j4;
        boolean z;
        long j5;
        n1[] g;
        if (j > this.j) {
            return m1.a;
        }
        long K = K();
        long j6 = this.k + K;
        if (this.f == 0 && this.l > 0) {
            j6++;
        }
        if (l1.e(this) != 0 && (g = l1.g(this)) != null) {
            for (n1 n1Var : g) {
                if (n1Var != null) {
                    long j7 = ((i87) n1Var).a;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.j) {
            return m1.a;
        }
        long J = J();
        if (l() > 0) {
            i = Math.min(this.l, this.f - ((int) (J - j6)));
        } else {
            i = this.l;
        }
        Continuation[] continuationArr = m1.a;
        long j8 = this.l + J;
        if (i > 0) {
            continuationArr = new Continuation[i];
            Object[] objArr = this.h;
            cr3.c(objArr);
            long j9 = J;
            int i2 = 0;
            while (true) {
                if (J < j8) {
                    Object c = h87.c(objArr, J);
                    j2 = j6;
                    vt7 vt7Var = h87.a;
                    if (c != vt7Var) {
                        if (c != null) {
                            a aVar = (a) c;
                            int i3 = i2 + 1;
                            j3 = j8;
                            continuationArr[i2] = aVar.d;
                            h87.d(objArr, J, vt7Var);
                            h87.d(objArr, j9, aVar.c);
                            j5 = 1;
                            j9++;
                            if (i3 >= i) {
                                break;
                            }
                            i2 = i3;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                        }
                    } else {
                        j3 = j8;
                        j5 = 1;
                    }
                    J += j5;
                    j6 = j2;
                    j8 = j3;
                } else {
                    j2 = j6;
                    j3 = j8;
                    break;
                }
            }
            J = j9;
        } else {
            j2 = j6;
            j3 = j8;
        }
        int i4 = (int) (J - K);
        if (l() == 0) {
            j4 = J;
        } else {
            j4 = j2;
        }
        long max = Math.max(this.i, J - Math.min(this.e, i4));
        if (this.f == 0 && max < j3) {
            Object[] objArr2 = this.h;
            cr3.c(objArr2);
            if (cr3.a(h87.c(objArr2, max), h87.a)) {
                J++;
                max++;
            }
        }
        V(max, j4, J, j3);
        z();
        if (continuationArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return I(continuationArr);
        }
        return continuationArr;
    }

    public final long X() {
        long j = this.i;
        if (j < this.j) {
            this.j = j;
        }
        return j;
    }

    @Override // o.zv2
    public io2 a(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return h87.e(this, coroutineContext, i, bufferOverflow);
    }

    @Override // o.gz4
    public boolean b(Object obj) {
        int i;
        boolean z;
        Continuation[] continuationArr = m1.a;
        synchronized (this) {
            if (R(obj)) {
                continuationArr = I(continuationArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation continuation : continuationArr) {
            if (continuation != null) {
                Result.a aVar = Result.Companion;
                continuation.resumeWith(Result.m508constructorimpl(dd8.a));
            }
        }
        return z;
    }

    @Override // o.g87, o.io2
    public Object collect(jo2 jo2Var, Continuation continuation) {
        return A(this, jo2Var, continuation);
    }

    @Override // o.gz4, o.jo2
    public Object emit(Object obj, Continuation continuation) {
        return F(this, obj, continuation);
    }

    @Override // o.gz4
    public void f() {
        synchronized (this) {
            V(J(), this.j, J(), N());
            dd8 dd8Var = dd8.a;
        }
    }

    public final Object x(i87 i87Var, Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        synchronized (this) {
            try {
                if (T(i87Var) < 0) {
                    i87Var.b = kh0Var;
                } else {
                    Result.a aVar = Result.Companion;
                    kh0Var.resumeWith(Result.m508constructorimpl(dd8.a));
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        if (u == dr3.f()) {
            return u;
        }
        return dd8.a;
    }

    public final void y(a aVar) {
        synchronized (this) {
            if (aVar.b < K()) {
                return;
            }
            Object[] objArr = this.h;
            cr3.c(objArr);
            if (h87.c(objArr, aVar.b) != aVar) {
                return;
            }
            h87.d(objArr, aVar.b, h87.a);
            z();
            dd8 dd8Var = dd8.a;
        }
    }

    public final void z() {
        if (this.f == 0 && this.l <= 1) {
            return;
        }
        Object[] objArr = this.h;
        cr3.c(objArr);
        while (this.l > 0 && h87.c(objArr, (K() + P()) - 1) == h87.a) {
            this.l--;
            h87.d(objArr, K() + P(), null);
        }
    }
}
