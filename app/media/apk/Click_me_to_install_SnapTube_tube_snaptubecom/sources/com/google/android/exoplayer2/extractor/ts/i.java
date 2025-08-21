package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import o.em5;
import o.k05;
import o.l05;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class i implements h {
    public static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public x68 b;
    public boolean c;
    public long d;
    public final u e;
    public final em5 f;
    public final boolean[] g;
    public final a h;
    public final k05 i;
    public long j;
    public boolean k;
    public long l;
    public long m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f195o;
    public boolean p;

    /* loaded from: classes2.dex */
    public static final class a {
        public static final byte[] e = {0, 0, 1};
        public boolean a;
        public int b;
        public int c;
        public byte[] d;

        public a(int i) {
            this.d = new byte[i];
        }

        public void a(byte[] bArr, int i, int i2) {
            if (!this.a) {
                return;
            }
            int i3 = i2 - i;
            byte[] bArr2 = this.d;
            int length = bArr2.length;
            int i4 = this.b;
            if (length < i4 + i3) {
                this.d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.d, this.b, i3);
            this.b += i3;
        }

        public boolean b(int i, int i2) {
            if (this.a) {
                int i3 = this.b - i2;
                this.b = i3;
                if (this.c == 0 && i == 181) {
                    this.c = i3;
                } else {
                    this.a = false;
                    return true;
                }
            } else if (i == 179) {
                this.a = true;
            }
            byte[] bArr = e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.a = false;
            this.b = 0;
            this.c = 0;
        }
    }

    public i() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair a(com.google.android.exoplayer2.extractor.ts.i.a r20, java.lang.String r21) {
        /*
            r0 = r20
            byte[] r1 = r0.d
            int r2 = r0.b
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            r2 = 4
            r3 = r1[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 5
            r5 = r1[r4]
            r6 = r5 & 255(0xff, float:3.57E-43)
            r7 = 6
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r3 = r3 << r2
            int r6 = r6 >> r2
            r13 = r3 | r6
            r3 = r5 & 15
            int r3 = r3 << 8
            r14 = r3 | r7
            r3 = 7
            r5 = r1[r3]
            r5 = r5 & 240(0xf0, float:3.36E-43)
            int r5 = r5 >> r2
            r6 = 2
            if (r5 == r6) goto L46
            r6 = 3
            if (r5 == r6) goto L40
            if (r5 == r2) goto L36
            r2 = 1065353216(0x3f800000, float:1.0)
            r18 = 1065353216(0x3f800000, float:1.0)
            goto L4c
        L36:
            int r2 = r14 * 121
            float r2 = (float) r2
            int r5 = r13 * 100
        L3b:
            float r5 = (float) r5
            float r2 = r2 / r5
            r18 = r2
            goto L4c
        L40:
            int r2 = r14 * 16
            float r2 = (float) r2
            int r5 = r13 * 9
            goto L3b
        L46:
            int r2 = r14 * 4
            float r2 = (float) r2
            int r5 = r13 * 3
            goto L3b
        L4c:
            java.util.List r16 = java.util.Collections.singletonList(r1)
            r17 = -1
            r19 = 0
            java.lang.String r9 = "video/mpeg2"
            r10 = 0
            r11 = -1
            r12 = -1
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8 = r21
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.N(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r3 = r1[r3]
            r3 = r3 & 15
            int r3 = r3 + (-1)
            if (r3 < 0) goto L8f
            double[] r5 = com.google.android.exoplayer2.extractor.ts.i.q
            int r6 = r5.length
            if (r3 >= r6) goto L8f
            r6 = r5[r3]
            int r0 = r0.c
            int r0 = r0 + 9
            r0 = r1[r0]
            r1 = r0 & 96
            int r1 = r1 >> r4
            r0 = r0 & 31
            if (r1 == r0) goto L87
            double r3 = (double) r1
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r8
            int r0 = r0 + 1
            double r0 = (double) r0
            double r3 = r3 / r0
            double r6 = r6 * r3
        L87:
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 / r6
            long r0 = (long) r0
            goto L91
        L8f:
            r0 = 0
        L91:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            android.util.Pair r0 = android.util.Pair.create(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.i.a(com.google.android.exoplayer2.extractor.ts.i$a, java.lang.String):android.util.Pair");
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        int i;
        int i2;
        int c = em5Var.c();
        int d = em5Var.d();
        byte[] bArr = em5Var.a;
        this.j += em5Var.a();
        this.b.d(em5Var, em5Var.a());
        while (true) {
            int c2 = l05.c(bArr, c, d, this.g);
            if (c2 == d) {
                break;
            }
            int i3 = c2 + 3;
            int i4 = em5Var.a[i3] & 255;
            int i5 = c2 - c;
            boolean z = false;
            if (!this.c) {
                if (i5 > 0) {
                    this.h.a(bArr, c, c2);
                }
                if (i5 < 0) {
                    i2 = -i5;
                } else {
                    i2 = 0;
                }
                if (this.h.b(i4, i2)) {
                    Pair a2 = a(this.h, this.a);
                    this.b.c((Format) a2.first);
                    this.d = ((Long) a2.second).longValue();
                    this.c = true;
                }
            }
            if (this.e != null) {
                if (i5 > 0) {
                    this.i.a(bArr, c, c2);
                    i = 0;
                } else {
                    i = -i5;
                }
                if (this.i.b(i)) {
                    k05 k05Var = this.i;
                    this.f.K(this.i.d, l05.k(k05Var.d, k05Var.e));
                    this.e.a(this.n, this.f);
                }
                if (i4 == 178 && em5Var.a[c2 + 2] == 1) {
                    this.i.e(i4);
                }
            }
            if (i4 != 0 && i4 != 179) {
                if (i4 == 184) {
                    this.f195o = true;
                }
            } else {
                int i6 = d - c2;
                if (this.k && this.p && this.c) {
                    this.b.a(this.n, this.f195o ? 1 : 0, ((int) (this.j - this.m)) - i6, i6, null);
                }
                boolean z2 = this.k;
                if (!z2 || this.p) {
                    this.m = this.j - i6;
                    long j = this.l;
                    if (j == C.TIME_UNSET) {
                        if (z2) {
                            j = this.n + this.d;
                        } else {
                            j = 0;
                        }
                    }
                    this.n = j;
                    this.f195o = false;
                    this.l = C.TIME_UNSET;
                    this.k = true;
                }
                if (i4 == 0) {
                    z = true;
                }
                this.p = z;
            }
            c = i3;
        }
        if (!this.c) {
            this.h.a(bArr, c, d);
        }
        if (this.e != null) {
            this.i.a(bArr, c, d);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        this.a = dVar.b();
        this.b = tb2Var.track(dVar.c(), 2);
        u uVar = this.e;
        if (uVar != null) {
            uVar.b(tb2Var, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        this.l = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        l05.a(this.g);
        this.h.c();
        if (this.e != null) {
            this.i.d();
        }
        this.j = 0L;
        this.k = false;
    }

    public i(u uVar) {
        this.e = uVar;
        this.g = new boolean[4];
        this.h = new a(128);
        if (uVar != null) {
            this.i = new k05(178, 128);
            this.f = new em5();
            return;
        }
        this.i = null;
        this.f = null;
    }
}
