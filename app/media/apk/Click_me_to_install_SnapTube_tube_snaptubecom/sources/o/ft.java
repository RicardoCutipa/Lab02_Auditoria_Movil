package o;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.channels.AbstractChannel;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class ft extends AbstractChannel {
    public final int d;
    public final BufferOverflow e;
    public final ReentrantLock f;
    public Object[] g;
    public int h;
    @NotNull
    private volatile /* synthetic */ int size;

    /* loaded from: classes5.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            a = iArr;
        }
    }

    public ft(int i, BufferOverflow bufferOverflow, vu2 vu2Var) {
        super(vu2Var);
        this.d = i;
        this.e = bufferOverflow;
        if (i >= 1) {
            this.f = new ReentrantLock();
            Object[] objArr = new Object[Math.min(i, 8)];
            ut.l(objArr, y.a, 0, 0, 6, null);
            this.g = objArr;
            this.size = 0;
            return;
        }
        throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i + " was specified").toString());
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public boolean N(ed6 ed6Var) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.N(ed6Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public final boolean P() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public final boolean Q() {
        if (this.size == 0) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public boolean R() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.R();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public void T(boolean z) {
        vu2 vu2Var = this.a;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            UndeliveredElementException undeliveredElementException = null;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = this.g[this.h];
                if (vu2Var != null && obj != y.a) {
                    undeliveredElementException = OnUndeliveredElementKt.c(vu2Var, obj, undeliveredElementException);
                }
                Object[] objArr = this.g;
                int i3 = this.h;
                objArr[i3] = y.a;
                this.h = (i3 + 1) % objArr.length;
            }
            this.size = 0;
            dd8 dd8Var = dd8.a;
            reentrantLock.unlock();
            super.T(z);
            if (undeliveredElementException == null) {
                return;
            }
            throw undeliveredElementException;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public Object X() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object j = j();
                if (j == null) {
                    j = y.d;
                }
                return j;
            }
            Object[] objArr = this.g;
            int i2 = this.h;
            Object obj = objArr[i2];
            m27 m27Var = null;
            objArr[i2] = null;
            this.size = i - 1;
            Object obj2 = y.d;
            boolean z = false;
            if (i == this.d) {
                m27 m27Var2 = null;
                while (true) {
                    m27 G = G();
                    if (G == null) {
                        m27Var = m27Var2;
                        break;
                    }
                    cr3.c(G);
                    if (G.U(null) != null) {
                        obj2 = G.S();
                        m27Var = G;
                        z = true;
                        break;
                    }
                    G.V();
                    m27Var2 = G;
                }
            }
            if (obj2 != y.d && !(obj2 instanceof cu0)) {
                this.size = i;
                Object[] objArr2 = this.g;
                objArr2[(this.h + i) % objArr2.length] = obj2;
            }
            this.h = (this.h + 1) % this.g.length;
            dd8 dd8Var = dd8.a;
            if (z) {
                cr3.c(m27Var);
                m27Var.R();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #0 {all -> 0x0013, blocks: (B:3:0x0006, B:5:0x000a, B:7:0x0010, B:13:0x001a, B:15:0x002d, B:17:0x0037, B:34:0x0084, B:36:0x0088, B:38:0x008c, B:44:0x00ae, B:39:0x0098, B:41:0x009e, B:19:0x0047, B:21:0x004b, B:23:0x004f, B:25:0x0055, B:28:0x0061, B:31:0x0068, B:32:0x0082), top: B:51:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    @Override // kotlinx.coroutines.channels.AbstractChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object Y(o.y17 r9) {
        /*
            r8 = this;
            r0 = 1
            java.util.concurrent.locks.ReentrantLock r1 = r8.f
            r1.lock()
            int r2 = r8.size     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L1a
            o.cu0 r9 = r8.j()     // Catch: java.lang.Throwable -> L13
            if (r9 != 0) goto L16
            o.vt7 r9 = o.y.d     // Catch: java.lang.Throwable -> L13
            goto L16
        L13:
            r9 = move-exception
            goto Lc7
        L16:
            r1.unlock()
            return r9
        L1a:
            java.lang.Object[] r3 = r8.g     // Catch: java.lang.Throwable -> L13
            int r4 = r8.h     // Catch: java.lang.Throwable -> L13
            r5 = r3[r4]     // Catch: java.lang.Throwable -> L13
            r6 = 0
            r3[r4] = r6     // Catch: java.lang.Throwable -> L13
            int r3 = r2 + (-1)
            r8.size = r3     // Catch: java.lang.Throwable -> L13
            o.vt7 r3 = o.y.d     // Catch: java.lang.Throwable -> L13
            int r4 = r8.d     // Catch: java.lang.Throwable -> L13
            if (r2 != r4) goto L83
        L2d:
            kotlinx.coroutines.channels.AbstractChannel$g r4 = r8.L()     // Catch: java.lang.Throwable -> L13
            java.lang.Object r7 = r9.n(r4)     // Catch: java.lang.Throwable -> L13
            if (r7 != 0) goto L47
            java.lang.Object r6 = r4.o()     // Catch: java.lang.Throwable -> L13
            o.cr3.c(r6)     // Catch: java.lang.Throwable -> L13
            r3 = r6
            o.m27 r3 = (o.m27) r3     // Catch: java.lang.Throwable -> L13
            java.lang.Object r3 = r3.S()     // Catch: java.lang.Throwable -> L13
        L45:
            r4 = 1
            goto L84
        L47:
            o.vt7 r4 = o.y.d     // Catch: java.lang.Throwable -> L13
            if (r7 == r4) goto L83
            java.lang.Object r4 = o.dv.b     // Catch: java.lang.Throwable -> L13
            if (r7 == r4) goto L2d
            java.lang.Object r3 = o.z17.d()     // Catch: java.lang.Throwable -> L13
            if (r7 != r3) goto L61
            r8.size = r2     // Catch: java.lang.Throwable -> L13
            java.lang.Object[] r9 = r8.g     // Catch: java.lang.Throwable -> L13
            int r0 = r8.h     // Catch: java.lang.Throwable -> L13
            r9[r0] = r5     // Catch: java.lang.Throwable -> L13
            r1.unlock()
            return r7
        L61:
            boolean r3 = r7 instanceof o.cu0     // Catch: java.lang.Throwable -> L13
            if (r3 == 0) goto L68
            r3 = r7
            r6 = r3
            goto L45
        L68:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L13
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r0.<init>()     // Catch: java.lang.Throwable -> L13
            java.lang.String r2 = "performAtomicTrySelect(describeTryOffer) returned "
            r0.append(r2)     // Catch: java.lang.Throwable -> L13
            r0.append(r7)     // Catch: java.lang.Throwable -> L13
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L13
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L13
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L13
            throw r9     // Catch: java.lang.Throwable -> L13
        L83:
            r4 = 0
        L84:
            o.vt7 r7 = o.y.d     // Catch: java.lang.Throwable -> L13
            if (r3 == r7) goto L98
            boolean r7 = r3 instanceof o.cu0     // Catch: java.lang.Throwable -> L13
            if (r7 != 0) goto L98
            r8.size = r2     // Catch: java.lang.Throwable -> L13
            java.lang.Object[] r9 = r8.g     // Catch: java.lang.Throwable -> L13
            int r7 = r8.h     // Catch: java.lang.Throwable -> L13
            int r7 = r7 + r2
            int r2 = r9.length     // Catch: java.lang.Throwable -> L13
            int r7 = r7 % r2
            r9[r7] = r3     // Catch: java.lang.Throwable -> L13
            goto Lae
        L98:
            boolean r9 = r9.l()     // Catch: java.lang.Throwable -> L13
            if (r9 != 0) goto Lae
            r8.size = r2     // Catch: java.lang.Throwable -> L13
            java.lang.Object[] r9 = r8.g     // Catch: java.lang.Throwable -> L13
            int r0 = r8.h     // Catch: java.lang.Throwable -> L13
            r9[r0] = r5     // Catch: java.lang.Throwable -> L13
            java.lang.Object r9 = o.z17.d()     // Catch: java.lang.Throwable -> L13
            r1.unlock()
            return r9
        Lae:
            int r9 = r8.h     // Catch: java.lang.Throwable -> L13
            int r9 = r9 + r0
            java.lang.Object[] r0 = r8.g     // Catch: java.lang.Throwable -> L13
            int r0 = r0.length     // Catch: java.lang.Throwable -> L13
            int r9 = r9 % r0
            r8.h = r9     // Catch: java.lang.Throwable -> L13
            o.dd8 r9 = o.dd8.a     // Catch: java.lang.Throwable -> L13
            r1.unlock()
            if (r4 == 0) goto Lc6
            o.cr3.c(r6)
            o.m27 r6 = (o.m27) r6
            r6.R()
        Lc6:
            return r5
        Lc7:
            r1.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ft.Y(o.y17):java.lang.Object");
    }

    public final void d0(int i, Object obj) {
        if (i < this.d) {
            f0(i);
            Object[] objArr = this.g;
            objArr[(this.h + i) % objArr.length] = obj;
            return;
        }
        Object[] objArr2 = this.g;
        int i2 = this.h;
        objArr2[i2 % objArr2.length] = null;
        objArr2[(i + i2) % objArr2.length] = obj;
        this.h = (i2 + 1) % objArr2.length;
    }

    @Override // o.j1
    public Object f(m27 m27Var) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.f(m27Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void f0(int i) {
        Object[] objArr = this.g;
        if (i >= objArr.length) {
            int min = Math.min(objArr.length * 2, this.d);
            Object[] objArr2 = new Object[min];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr3 = this.g;
                objArr2[i2] = objArr3[(this.h + i2) % objArr3.length];
            }
            ut.k(objArr2, y.a, i, min);
            this.g = objArr2;
            this.h = 0;
        }
    }

    @Override // o.j1
    public String g() {
        return "(buffer:capacity=" + this.d + ",size=" + this.size + ')';
    }

    public final vt7 g0(int i) {
        if (i < this.d) {
            this.size = i + 1;
            return null;
        }
        int i2 = a.a[this.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            return y.b;
        }
        return y.c;
    }

    @Override // o.j1
    public final boolean u() {
        return false;
    }

    @Override // o.j1
    public final boolean v() {
        if (this.size == this.d && this.e == BufferOverflow.SUSPEND) {
            return true;
        }
        return false;
    }

    @Override // o.j1
    public Object x(Object obj) {
        gd6 D;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            cu0 j = j();
            if (j != null) {
                return j;
            }
            vt7 g0 = g0(i);
            if (g0 != null) {
                return g0;
            }
            if (i == 0) {
                do {
                    D = D();
                    if (D != null) {
                        if (D instanceof cu0) {
                            this.size = i;
                            return D;
                        }
                        cr3.c(D);
                    }
                } while (D.r(obj, null) == null);
                this.size = i;
                dd8 dd8Var = dd8.a;
                reentrantLock.unlock();
                D.h(obj);
                return D.b();
            }
            d0(i, obj);
            return y.b;
        } finally {
            reentrantLock.unlock();
        }
    }
}
