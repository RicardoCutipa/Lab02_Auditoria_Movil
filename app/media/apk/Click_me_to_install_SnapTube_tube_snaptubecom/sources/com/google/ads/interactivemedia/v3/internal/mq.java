package com.google.ads.interactivemedia.v3.internal;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public class mq implements gc {
    private final sf a;
    private final int b;
    private final mo c;
    private final mp d;
    private final ut e;
    private mr f;
    private mr g;
    private mr h;
    private bs i;
    private boolean j;
    private bs k;
    private long l;
    private long m;
    private boolean n;

    /* renamed from: o  reason: collision with root package name */
    private ms f159o;

    public mq(sf sfVar) {
        this.a = sfVar;
        int c = sfVar.c();
        this.b = c;
        this.c = new mo();
        this.d = new mp();
        this.e = new ut(32);
        mr mrVar = new mr(0L, c);
        this.f = mrVar;
        this.g = mrVar;
        this.h = mrVar;
    }

    public final void a() {
        a(false);
    }

    public final void b() {
        this.n = true;
    }

    public final int c() {
        return this.c.a();
    }

    public final boolean d() {
        return this.c.e();
    }

    public final int e() {
        return this.c.b();
    }

    public final int f() {
        return this.c.c();
    }

    public final int g() {
        return this.c.d();
    }

    public final bs h() {
        return this.c.f();
    }

    public final long i() {
        return this.c.g();
    }

    public final boolean j() {
        return this.c.h();
    }

    public final long k() {
        return this.c.i();
    }

    public final void l() {
        this.c.j();
        this.g = this.f;
    }

    public final void m() {
        c(this.c.l());
    }

    public final void n() {
        c(this.c.m());
    }

    public final int o() {
        return this.c.k();
    }

    private final int d(int i) {
        mr mrVar = this.h;
        if (!mrVar.c) {
            se a = this.a.a();
            mr mrVar2 = new mr(this.h.b, this.b);
            mrVar.d = a;
            mrVar.e = mrVar2;
            mrVar.c = true;
        }
        return Math.min(i, (int) (this.h.b - this.m));
    }

    private final void e(int i) {
        long j = this.m + i;
        this.m = j;
        mr mrVar = this.h;
        if (j == mrVar.b) {
            this.h = mrVar.e;
        }
    }

    public final void a(boolean z) {
        this.c.a(z);
        a(this.f);
        mr mrVar = new mr(0L, this.b);
        this.f = mrVar;
        this.g = mrVar;
        this.h = mrVar;
        this.m = 0L;
        this.a.b();
    }

    public final void b(int i) {
        long a = this.c.a(i);
        this.m = a;
        if (a != 0) {
            mr mrVar = this.f;
            if (a != mrVar.a) {
                while (this.m > mrVar.b) {
                    mrVar = mrVar.e;
                }
                mr mrVar2 = mrVar.e;
                a(mrVar2);
                mr mrVar3 = new mr(mrVar.b, this.b);
                mrVar.e = mrVar3;
                if (this.m == mrVar.b) {
                    mrVar = mrVar3;
                }
                this.h = mrVar;
                if (this.g == mrVar2) {
                    this.g = mrVar3;
                    return;
                }
                return;
            }
        }
        a(this.f);
        mr mrVar4 = new mr(this.m, this.b);
        this.f = mrVar4;
        this.g = mrVar4;
        this.h = mrVar4;
    }

    public final boolean c(int i) {
        return this.c.c(i);
    }

    private final void c(long j) {
        mr mrVar;
        if (j == -1) {
            return;
        }
        while (true) {
            mrVar = this.f;
            if (j < mrVar.b) {
                break;
            }
            this.a.a(mrVar.d);
            this.f = this.f.a();
        }
        if (this.g.a < mrVar.a) {
            this.g = mrVar;
        }
    }

    public final void a(int i) {
        this.c.b(i);
    }

    public final void a(long j, boolean z, boolean z2) {
        c(this.c.b(j, z, z2));
    }

    public final int a(bu buVar, ex exVar, boolean z, boolean z2, long j) {
        int i;
        int a = this.c.a(buVar, exVar, z, z2, this.i, this.d);
        if (a == -5) {
            this.i = buVar.a;
            return -5;
        } else if (a != -4) {
            if (a == -3) {
                return -3;
            }
            throw new IllegalStateException();
        } else {
            if (!exVar.c()) {
                if (exVar.c < j) {
                    exVar.b(Integer.MIN_VALUE);
                }
                if (!exVar.e()) {
                    if (exVar.f()) {
                        mp mpVar = this.d;
                        long j2 = mpVar.b;
                        this.e.a(1);
                        a(j2, this.e.a, 1);
                        long j3 = j2 + 1;
                        byte b = this.e.a[0];
                        boolean z3 = (b & 128) != 0;
                        int i2 = b & Byte.MAX_VALUE;
                        eu euVar = exVar.a;
                        if (euVar.a == null) {
                            euVar.a = new byte[16];
                        }
                        a(j3, euVar.a, i2);
                        long j4 = j3 + i2;
                        if (z3) {
                            this.e.a(2);
                            a(j4, this.e.a, 2);
                            j4 += 2;
                            i = this.e.f();
                        } else {
                            i = 1;
                        }
                        eu euVar2 = exVar.a;
                        int[] iArr = euVar2.b;
                        if (iArr == null || iArr.length < i) {
                            iArr = new int[i];
                        }
                        int[] iArr2 = iArr;
                        int[] iArr3 = euVar2.c;
                        if (iArr3 == null || iArr3.length < i) {
                            iArr3 = new int[i];
                        }
                        int[] iArr4 = iArr3;
                        if (z3) {
                            int i3 = i * 6;
                            this.e.a(i3);
                            a(j4, this.e.a, i3);
                            j4 += i3;
                            this.e.c(0);
                            for (int i4 = 0; i4 < i; i4++) {
                                iArr2[i4] = this.e.f();
                                iArr4[i4] = this.e.p();
                            }
                        } else {
                            iArr2[0] = 0;
                            iArr4[0] = mpVar.a - ((int) (j4 - mpVar.b));
                        }
                        gd gdVar = mpVar.c;
                        eu euVar3 = exVar.a;
                        euVar3.a(i, iArr2, iArr4, gdVar.b, euVar3.a, gdVar.a, gdVar.c, gdVar.d);
                        long j5 = mpVar.b;
                        int i5 = (int) (j4 - j5);
                        mpVar.b = j5 + i5;
                        mpVar.a -= i5;
                    }
                    exVar.d(this.d.a);
                    mp mpVar2 = this.d;
                    long j6 = mpVar2.b;
                    ByteBuffer byteBuffer = exVar.b;
                    int i6 = mpVar2.a;
                    b(j6);
                    while (i6 > 0) {
                        int min = Math.min(i6, (int) (this.g.b - j6));
                        mr mrVar = this.g;
                        byteBuffer.put(mrVar.d.a, mrVar.a(j6), min);
                        i6 -= min;
                        j6 += min;
                        mr mrVar2 = this.g;
                        if (j6 == mrVar2.b) {
                            this.g = mrVar2.e;
                        }
                    }
                }
            }
            return -4;
        }
    }

    public final int b(long j, boolean z, boolean z2) {
        return this.c.a(j, true, z2);
    }

    private final void b(long j) {
        while (true) {
            mr mrVar = this.g;
            if (j < mrVar.b) {
                return;
            }
            this.g = mrVar.e;
        }
    }

    private final void a(long j, byte[] bArr, int i) {
        b(j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.g.b - j));
            mr mrVar = this.g;
            System.arraycopy(mrVar.d.a, mrVar.a(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            mr mrVar2 = this.g;
            if (j == mrVar2.b) {
                this.g = mrVar2.e;
            }
        }
    }

    public final void a(ms msVar) {
        this.f159o = msVar;
    }

    public final void a(long j) {
        if (this.l != j) {
            this.l = j;
            this.j = true;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public void a(bs bsVar) {
        bs bsVar2;
        long j = this.l;
        if (bsVar == null) {
            bsVar2 = null;
        } else {
            if (j != 0) {
                long j2 = bsVar.l;
                if (j2 != Long.MAX_VALUE) {
                    bsVar2 = bsVar.a(j2 + j);
                }
            }
            bsVar2 = bsVar;
        }
        boolean a = this.c.a(bsVar2);
        this.k = bsVar;
        this.j = false;
        ms msVar = this.f159o;
        if (msVar == null || !a) {
            return;
        }
        msVar.j();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final int a(fr frVar, int i, boolean z) throws IOException, InterruptedException {
        int d = d(i);
        mr mrVar = this.h;
        int a = frVar.a(mrVar.d.a, mrVar.a(this.m), d);
        if (a != -1) {
            e(a);
            return a;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(ut utVar, int i) {
        while (i > 0) {
            int d = d(i);
            mr mrVar = this.h;
            utVar.a(mrVar.d.a, mrVar.a(this.m), d);
            i -= d;
            e(d);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(long j, int i, int i2, int i3, gd gdVar) {
        if (this.j) {
            a(this.k);
        }
        long j2 = j + this.l;
        if (this.n) {
            if ((i & 1) == 0 || !this.c.a(j2)) {
                return;
            }
            this.n = false;
        }
        this.c.a(j2, i, (this.m - i2) - i3, i2, gdVar);
    }

    private final void a(mr mrVar) {
        if (mrVar.c) {
            mr mrVar2 = this.h;
            int i = (mrVar2.c ? 1 : 0) + (((int) (mrVar2.a - mrVar.a)) / this.b);
            se[] seVarArr = new se[i];
            for (int i2 = 0; i2 < i; i2++) {
                seVarArr[i2] = mrVar.d;
                mrVar = mrVar.a();
            }
            this.a.a(seVarArr);
        }
    }
}
