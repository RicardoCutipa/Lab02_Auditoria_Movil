package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class mo {
    private int i;
    private int j;
    private int k;
    private int l;

    /* renamed from: o  reason: collision with root package name */
    private boolean f158o;
    private bs r;
    private int s;
    private int a = 1000;
    private int[] b = new int[1000];
    private long[] c = new long[1000];
    private long[] f = new long[1000];
    private int[] e = new int[1000];
    private int[] d = new int[1000];
    private gd[] g = new gd[1000];
    private bs[] h = new bs[1000];
    private long m = Long.MIN_VALUE;
    private long n = Long.MIN_VALUE;
    private boolean q = true;
    private boolean p = true;

    public final void a(boolean z) {
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.p = true;
        this.m = Long.MIN_VALUE;
        this.n = Long.MIN_VALUE;
        this.f158o = false;
        if (z) {
            this.r = null;
            this.q = true;
        }
    }

    public final void b(int i) {
        this.s = i;
    }

    public final int c() {
        return this.j + this.l;
    }

    public final int d() {
        return e() ? this.b[f(this.l)] : this.s;
    }

    public final synchronized boolean e() {
        return this.l != this.i;
    }

    public final synchronized bs f() {
        if (this.q) {
            return null;
        }
        return this.r;
    }

    public final synchronized long g() {
        return this.n;
    }

    public final synchronized boolean h() {
        return this.f158o;
    }

    public final synchronized long i() {
        if (this.i == 0) {
            return Long.MIN_VALUE;
        }
        return this.f[this.k];
    }

    public final synchronized void j() {
        this.l = 0;
    }

    public final synchronized int k() {
        int i;
        int i2 = this.i;
        i = i2 - this.l;
        this.l = i2;
        return i;
    }

    public final synchronized long l() {
        int i = this.l;
        if (i == 0) {
            return -1L;
        }
        return d(i);
    }

    public final synchronized long m() {
        int i = this.i;
        if (i == 0) {
            return -1L;
        }
        return d(i);
    }

    private final long e(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int f = f(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f[f]);
            if ((this.e[f] & 1) != 0) {
                break;
            }
            f--;
            if (f == -1) {
                f = this.a - 1;
            }
        }
        return j;
    }

    private final int f(int i) {
        int i2 = this.k + i;
        int i3 = this.a;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final int b() {
        return this.j;
    }

    public final synchronized boolean c(int i) {
        int i2 = this.j;
        if (i2 > i || i > this.i + i2) {
            return false;
        }
        this.l = i - i2;
        return true;
    }

    private final long d(int i) {
        int i2;
        this.m = Math.max(this.m, e(i));
        int i3 = this.i - i;
        this.i = i3;
        this.j += i;
        int i4 = this.k + i;
        this.k = i4;
        int i5 = this.a;
        if (i4 >= i5) {
            this.k = i4 - i5;
        }
        int i6 = this.l - i;
        this.l = i6;
        if (i6 < 0) {
            this.l = 0;
        }
        if (i3 == 0) {
            int i7 = this.k;
            if (i7 != 0) {
                i5 = i7;
            }
            return this.c[i5 - 1] + this.d[i2];
        }
        return this.c[this.k];
    }

    public final synchronized long b(long j, boolean z, boolean z2) {
        int i;
        try {
            int i2 = this.i;
            if (i2 != 0) {
                long[] jArr = this.f;
                int i3 = this.k;
                if (j >= jArr[i3]) {
                    if (z2 && (i = this.l) != i2) {
                        i2 = i + 1;
                    }
                    int a = a(i3, i2, j, z);
                    if (a == -1) {
                        return -1L;
                    }
                    return d(a);
                }
            }
            return -1L;
        } finally {
        }
    }

    public final int a() {
        return this.j + this.i;
    }

    public final long a(int i) {
        int a = a() - i;
        boolean z = false;
        qi.b(a >= 0 && a <= this.i - this.l);
        int i2 = this.i - a;
        this.i = i2;
        this.n = Math.max(this.m, e(i2));
        if (a == 0 && this.f158o) {
            z = true;
        }
        this.f158o = z;
        int i3 = this.i;
        if (i3 == 0) {
            return 0L;
        }
        int f = f(i3 - 1);
        return this.c[f] + this.d[f];
    }

    public final synchronized int a(bu buVar, ex exVar, boolean z, boolean z2, bs bsVar, mp mpVar) {
        if (!e()) {
            if (!z2 && !this.f158o) {
                bs bsVar2 = this.r;
                if (bsVar2 == null || (!z && bsVar2 == bsVar)) {
                    return -3;
                }
                buVar.a = bsVar2;
                return -5;
            }
            exVar.a(4);
            return -4;
        }
        int f = f(this.l);
        if (!z && this.h[f] == bsVar) {
            exVar.a(this.e[f]);
            exVar.c = this.f[f];
            if (exVar.e()) {
                return -4;
            }
            mpVar.a = this.d[f];
            mpVar.b = this.c[f];
            mpVar.c = this.g[f];
            this.l++;
            return -4;
        }
        buVar.a = this.h[f];
        return -5;
    }

    public final synchronized int a(long j, boolean z, boolean z2) {
        int f = f(this.l);
        if (e() && j >= this.f[f] && (j <= this.n || z2)) {
            int a = a(f, this.i - this.l, j, z);
            if (a == -1) {
                return -1;
            }
            this.l += a;
            return a;
        }
        return -1;
    }

    public final synchronized boolean a(bs bsVar) {
        if (bsVar == null) {
            this.q = true;
            return false;
        }
        this.q = false;
        if (vf.a(bsVar, this.r)) {
            return false;
        }
        this.r = bsVar;
        return true;
    }

    public final synchronized void a(long j, int i, long j2, int i2, gd gdVar) {
        try {
            if (this.p) {
                if ((i & 1) == 0) {
                    return;
                }
                this.p = false;
            }
            qi.c(!this.q);
            this.f158o = (536870912 & i) != 0;
            this.n = Math.max(this.n, j);
            int f = f(this.i);
            this.f[f] = j;
            long[] jArr = this.c;
            jArr[f] = j2;
            this.d[f] = i2;
            this.e[f] = i;
            this.g[f] = gdVar;
            this.h[f] = this.r;
            this.b[f] = this.s;
            int i3 = this.i + 1;
            this.i = i3;
            int i4 = this.a;
            if (i3 == i4) {
                int i5 = i4 + 1000;
                int[] iArr = new int[i5];
                long[] jArr2 = new long[i5];
                long[] jArr3 = new long[i5];
                int[] iArr2 = new int[i5];
                int[] iArr3 = new int[i5];
                gd[] gdVarArr = new gd[i5];
                bs[] bsVarArr = new bs[i5];
                int i6 = this.k;
                int i7 = i4 - i6;
                System.arraycopy(jArr, i6, jArr2, 0, i7);
                System.arraycopy(this.f, this.k, jArr3, 0, i7);
                System.arraycopy(this.e, this.k, iArr2, 0, i7);
                System.arraycopy(this.d, this.k, iArr3, 0, i7);
                System.arraycopy(this.g, this.k, gdVarArr, 0, i7);
                System.arraycopy(this.h, this.k, bsVarArr, 0, i7);
                System.arraycopy(this.b, this.k, iArr, 0, i7);
                int i8 = this.k;
                System.arraycopy(this.c, 0, jArr2, i7, i8);
                System.arraycopy(this.f, 0, jArr3, i7, i8);
                System.arraycopy(this.e, 0, iArr2, i7, i8);
                System.arraycopy(this.d, 0, iArr3, i7, i8);
                System.arraycopy(this.g, 0, gdVarArr, i7, i8);
                System.arraycopy(this.h, 0, bsVarArr, i7, i8);
                System.arraycopy(this.b, 0, iArr, i7, i8);
                this.c = jArr2;
                this.f = jArr3;
                this.e = iArr2;
                this.d = iArr3;
                this.g = gdVarArr;
                this.h = bsVarArr;
                this.b = iArr;
                this.k = 0;
                this.i = this.a;
                this.a = i5;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean a(long j) {
        if (this.i == 0) {
            return j > this.m;
        } else if (Math.max(this.m, e(this.l)) >= j) {
            return false;
        } else {
            int i = this.i;
            int f = f(i - 1);
            while (i > this.l && this.f[f] >= j) {
                i--;
                f--;
                if (f == -1) {
                    f = this.a - 1;
                }
            }
            a(this.j + i);
            return true;
        }
    }

    private final int a(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2 && this.f[i] <= j; i4++) {
            if (!z || (this.e[i] & 1) != 0) {
                i3 = i4;
            }
            i++;
            if (i == this.a) {
                i = 0;
            }
        }
        return i3;
    }
}
