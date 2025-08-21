package com.google.android.exoplayer2.source;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import o.dg;
import o.em5;
import o.ju;
import o.mb2;
import o.ni8;
import o.x68;
import o.yp2;
import o.ys4;
/* loaded from: classes2.dex */
public class m implements x68 {
    public int A;
    public boolean B;
    public Format C;
    public long D;
    public boolean E;
    public final l a;
    public final com.google.android.exoplayer2.drm.a c;
    public b d;
    public final Looper e;
    public Format f;
    public DrmSession g;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean v;
    public Format y;
    public Format z;
    public final a b = new a();
    public int h = 1000;
    public int[] i = new int[1000];
    public long[] j = new long[1000];
    public long[] m = new long[1000];
    public int[] l = new int[1000];
    public int[] k = new int[1000];
    public x68.a[] n = new x68.a[1000];

    /* renamed from: o  reason: collision with root package name */
    public Format[] f213o = new Format[1000];
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public boolean x = true;
    public boolean w = true;

    /* loaded from: classes2.dex */
    public static final class a {
        public int a;
        public long b;
        public x68.a c;
    }

    /* loaded from: classes2.dex */
    public interface b {
        void c(Format format);
    }

    public m(dg dgVar, Looper looper, com.google.android.exoplayer2.drm.a aVar) {
        this.a = new l(dgVar);
        this.e = looper;
        this.c = aVar;
    }

    public final int A() {
        return this.q + this.p;
    }

    public final boolean B() {
        if (this.s != this.p) {
            return true;
        }
        return false;
    }

    public final void C() {
        this.B = true;
    }

    public final synchronized boolean D() {
        return this.v;
    }

    public synchronized boolean E(boolean z) {
        Format format;
        boolean z2 = true;
        if (!B()) {
            if (!z && !this.v && ((format = this.y) == null || format == this.f)) {
                z2 = false;
            }
            return z2;
        }
        int y = y(this.s);
        if (this.f213o[y] != this.f) {
            return true;
        }
        return F(y);
    }

    public final boolean F(int i) {
        DrmSession drmSession;
        if (this.c == com.google.android.exoplayer2.drm.a.a || (drmSession = this.g) == null || drmSession.getState() == 4) {
            return true;
        }
        if ((this.l[i] & 1073741824) == 0 && this.g.b()) {
            return true;
        }
        return false;
    }

    public void G() {
        DrmSession drmSession = this.g;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) ju.e(this.g.getError()));
        }
    }

    public final void H(Format format, yp2 yp2Var) {
        boolean z;
        DrmInitData drmInitData;
        DrmSession c;
        yp2Var.c = format;
        Format format2 = this.f;
        if (format2 == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            drmInitData = null;
        } else {
            drmInitData = format2.l;
        }
        this.f = format;
        if (this.c == com.google.android.exoplayer2.drm.a.a) {
            return;
        }
        DrmInitData drmInitData2 = format.l;
        yp2Var.a = true;
        yp2Var.b = this.g;
        if (!z && ni8.e(drmInitData, drmInitData2)) {
            return;
        }
        DrmSession drmSession = this.g;
        if (drmInitData2 != null) {
            c = this.c.d(this.e, drmInitData2);
        } else {
            c = this.c.c(this.e, ys4.h(format.i));
        }
        this.g = c;
        yp2Var.b = c;
        if (drmSession != null) {
            drmSession.release();
        }
    }

    public final synchronized int I() {
        int i;
        try {
            int y = y(this.s);
            if (B()) {
                i = this.i[y];
            } else {
                i = this.A;
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public void J() {
        n();
        N();
    }

    public int K(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, long j) {
        int L = L(yp2Var, decoderInputBuffer, z, z2, j, this.b);
        if (L == -4 && !decoderInputBuffer.h() && !decoderInputBuffer.o()) {
            this.a.k(decoderInputBuffer, this.b);
        }
        return L;
    }

    public final synchronized int L(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, long j, a aVar) {
        boolean B;
        try {
            decoderInputBuffer.d = false;
            int i = -1;
            while (true) {
                B = B();
                if (!B) {
                    break;
                }
                i = y(this.s);
                if (this.m[i] >= j || !ys4.a(this.f213o[i].i)) {
                    break;
                }
                this.s++;
            }
            if (!B) {
                if (!z2 && !this.v) {
                    Format format = this.y;
                    if (format == null || (!z && format == this.f)) {
                        return -3;
                    }
                    H((Format) ju.e(format), yp2Var);
                    return -5;
                }
                decoderInputBuffer.j(4);
                return -4;
            }
            if (!z && this.f213o[i] == this.f) {
                if (!F(i)) {
                    decoderInputBuffer.d = true;
                    return -3;
                }
                decoderInputBuffer.j(this.l[i]);
                long j2 = this.m[i];
                decoderInputBuffer.e = j2;
                if (j2 < j) {
                    decoderInputBuffer.a(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.o()) {
                    return -4;
                }
                aVar.a = this.k[i];
                aVar.b = this.j[i];
                aVar.c = this.n[i];
                this.s++;
                return -4;
            }
            H(this.f213o[i], yp2Var);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void M() {
        P(true);
        N();
    }

    public final void N() {
        DrmSession drmSession = this.g;
        if (drmSession != null) {
            drmSession.release();
            this.g = null;
            this.f = null;
        }
    }

    public final void O() {
        P(false);
    }

    public void P(boolean z) {
        this.a.l();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.w = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = false;
        this.z = null;
        if (z) {
            this.C = null;
            this.y = null;
            this.x = true;
        }
    }

    public final synchronized void Q() {
        this.s = 0;
        this.a.m();
    }

    public final synchronized boolean R(int i) {
        Q();
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.s = i - i2;
            return true;
        }
        return false;
    }

    public final synchronized boolean S(long j, boolean z) {
        Q();
        int y = y(this.s);
        if (B() && j >= this.m[y] && (j <= this.u || z)) {
            int r = r(y, this.p - this.s, j, true);
            if (r == -1) {
                return false;
            }
            this.s += r;
            return true;
        }
        return false;
    }

    public final void T(long j) {
        if (this.D != j) {
            this.D = j;
            C();
        }
    }

    public final synchronized boolean U(Format format) {
        if (format == null) {
            this.x = true;
            return false;
        }
        this.x = false;
        if (ni8.e(format, this.y)) {
            return false;
        }
        if (ni8.e(format, this.z)) {
            this.y = this.z;
            return true;
        }
        this.y = format;
        return true;
    }

    public final void V(b bVar) {
        this.d = bVar;
    }

    public final void W(int i) {
        this.A = i;
    }

    public final void X() {
        this.E = true;
    }

    @Override // o.x68
    public final void a(long j, int i, int i2, int i3, x68.a aVar) {
        if (this.B) {
            c(this.C);
        }
        long j2 = j + this.D;
        if (this.E) {
            if ((i & 1) != 0 && g(j2)) {
                this.E = false;
            } else {
                return;
            }
        }
        h(j2, i, (this.a.e() - i2) - i3, i2, aVar);
    }

    @Override // o.x68
    public final int b(mb2 mb2Var, int i, boolean z) {
        return this.a.n(mb2Var, i, z);
    }

    @Override // o.x68
    public final void c(Format format) {
        Format s = s(format);
        this.B = false;
        this.C = format;
        boolean U = U(s);
        b bVar = this.d;
        if (bVar != null && U) {
            bVar.c(s);
        }
    }

    @Override // o.x68
    public final void d(em5 em5Var, int i) {
        this.a.o(em5Var, i);
    }

    public final synchronized int e(long j) {
        int y = y(this.s);
        if (B() && j >= this.m[y]) {
            int r = r(y, this.p - this.s, j, true);
            if (r == -1) {
                return 0;
            }
            this.s += r;
            return r;
        }
        return 0;
    }

    public final synchronized int f() {
        int i;
        int i2 = this.p;
        i = i2 - this.s;
        this.s = i2;
        return i;
    }

    public final synchronized boolean g(long j) {
        boolean z = false;
        if (this.p == 0) {
            if (j > this.t) {
                z = true;
            }
            return z;
        } else if (Math.max(this.t, w(this.s)) >= j) {
            return false;
        } else {
            int i = this.p;
            int y = y(i - 1);
            while (i > this.s && this.m[y] >= j) {
                i--;
                y--;
                if (y == -1) {
                    y = this.h - 1;
                }
            }
            p(this.q + i);
            return true;
        }
    }

    public final synchronized void h(long j, int i, long j2, int i2, x68.a aVar) {
        boolean z;
        try {
            if (this.w) {
                if ((i & 1) == 0) {
                    return;
                }
                this.w = false;
            }
            ju.g(!this.x);
            if ((536870912 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.v = z;
            this.u = Math.max(this.u, j);
            int y = y(this.p);
            this.m[y] = j;
            long[] jArr = this.j;
            jArr[y] = j2;
            this.k[y] = i2;
            this.l[y] = i;
            this.n[y] = aVar;
            Format[] formatArr = this.f213o;
            Format format = this.y;
            formatArr[y] = format;
            this.i[y] = this.A;
            this.z = format;
            int i3 = this.p + 1;
            this.p = i3;
            int i4 = this.h;
            if (i3 == i4) {
                int i5 = i4 + 1000;
                int[] iArr = new int[i5];
                long[] jArr2 = new long[i5];
                long[] jArr3 = new long[i5];
                int[] iArr2 = new int[i5];
                int[] iArr3 = new int[i5];
                x68.a[] aVarArr = new x68.a[i5];
                Format[] formatArr2 = new Format[i5];
                int i6 = this.r;
                int i7 = i4 - i6;
                System.arraycopy(jArr, i6, jArr2, 0, i7);
                System.arraycopy(this.m, this.r, jArr3, 0, i7);
                System.arraycopy(this.l, this.r, iArr2, 0, i7);
                System.arraycopy(this.k, this.r, iArr3, 0, i7);
                System.arraycopy(this.n, this.r, aVarArr, 0, i7);
                System.arraycopy(this.f213o, this.r, formatArr2, 0, i7);
                System.arraycopy(this.i, this.r, iArr, 0, i7);
                int i8 = this.r;
                System.arraycopy(this.j, 0, jArr2, i7, i8);
                System.arraycopy(this.m, 0, jArr3, i7, i8);
                System.arraycopy(this.l, 0, iArr2, i7, i8);
                System.arraycopy(this.k, 0, iArr3, i7, i8);
                System.arraycopy(this.n, 0, aVarArr, i7, i8);
                System.arraycopy(this.f213o, 0, formatArr2, i7, i8);
                System.arraycopy(this.i, 0, iArr, i7, i8);
                this.j = jArr2;
                this.m = jArr3;
                this.l = iArr2;
                this.k = iArr3;
                this.n = aVarArr;
                this.f213o = formatArr2;
                this.i = iArr;
                this.r = 0;
                this.h = i5;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long i(long j, boolean z, boolean z2) {
        int i;
        try {
            int i2 = this.p;
            if (i2 != 0) {
                long[] jArr = this.m;
                int i3 = this.r;
                if (j >= jArr[i3]) {
                    if (z2 && (i = this.s) != i2) {
                        i2 = i + 1;
                    }
                    int r = r(i3, i2, j, z);
                    if (r == -1) {
                        return -1L;
                    }
                    return l(r);
                }
            }
            return -1L;
        } finally {
        }
    }

    public final synchronized long j() {
        int i = this.p;
        if (i == 0) {
            return -1L;
        }
        return l(i);
    }

    public synchronized long k() {
        int i = this.s;
        if (i == 0) {
            return -1L;
        }
        return l(i);
    }

    public final long l(int i) {
        int i2;
        this.t = Math.max(this.t, w(i));
        int i3 = this.p - i;
        this.p = i3;
        this.q += i;
        int i4 = this.r + i;
        this.r = i4;
        int i5 = this.h;
        if (i4 >= i5) {
            this.r = i4 - i5;
        }
        int i6 = this.s - i;
        this.s = i6;
        if (i6 < 0) {
            this.s = 0;
        }
        if (i3 == 0) {
            int i7 = this.r;
            if (i7 != 0) {
                i5 = i7;
            }
            return this.j[i5 - 1] + this.k[i2];
        }
        return this.j[this.r];
    }

    public final void m(long j, boolean z, boolean z2) {
        this.a.c(i(j, z, z2));
    }

    public final void n() {
        this.a.c(j());
    }

    public final void o() {
        this.a.c(k());
    }

    public final long p(int i) {
        boolean z;
        int A = A() - i;
        boolean z2 = false;
        if (A >= 0 && A <= this.p - this.s) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        int i2 = this.p - A;
        this.p = i2;
        this.u = Math.max(this.t, w(i2));
        if (A == 0 && this.v) {
            z2 = true;
        }
        this.v = z2;
        int i3 = this.p;
        if (i3 != 0) {
            int y = y(i3 - 1);
            return this.j[y] + this.k[y];
        }
        return 0L;
    }

    public final void q(int i) {
        this.a.d(p(i));
    }

    public final int r(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2 && this.m[i] <= j; i4++) {
            if (!z || (this.l[i] & 1) != 0) {
                i3 = i4;
            }
            i++;
            if (i == this.h) {
                i = 0;
            }
        }
        return i3;
    }

    public Format s(Format format) {
        long j = this.D;
        if (j != 0) {
            long j2 = format.m;
            if (j2 != Long.MAX_VALUE) {
                return format.q(j2 + j);
            }
            return format;
        }
        return format;
    }

    public final int t() {
        return this.q;
    }

    public final synchronized long u() {
        long j;
        if (this.p == 0) {
            j = Long.MIN_VALUE;
        } else {
            j = this.m[this.r];
        }
        return j;
    }

    public final synchronized long v() {
        return this.u;
    }

    public final long w(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int y = y(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.m[y]);
            if ((this.l[y] & 1) != 0) {
                break;
            }
            y--;
            if (y == -1) {
                y = this.h - 1;
            }
        }
        return j;
    }

    public final int x() {
        return this.q + this.s;
    }

    public final int y(int i) {
        int i2 = this.r + i;
        int i3 = this.h;
        if (i2 >= i3) {
            return i2 - i3;
        }
        return i2;
    }

    public final synchronized Format z() {
        Format format;
        if (this.x) {
            format = null;
        } else {
            format = this.y;
        }
        return format;
    }
}
