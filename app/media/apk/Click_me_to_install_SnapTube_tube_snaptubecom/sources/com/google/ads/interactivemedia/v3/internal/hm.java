package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public final class hm implements fq, fy {
    private static final int a = vf.h("qt  ");
    private final int b;
    private final ut c;
    private final ut d;
    private final ut e;
    private final ArrayDeque<gv> f;
    private int g;
    private int h;
    private long i;
    private int j;
    private ut k;
    private int l;
    private int m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private fs f147o;
    private hn[] p;
    private long[][] q;
    private int r;
    private long s;
    private boolean t;

    public hm() {
        this(0);
    }

    private final void d() {
        this.g = 0;
        this.j = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final boolean a() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final long b() {
        return this.s;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    private hm(int i) {
        this.b = 0;
        this.e = new ut(16);
        this.f = new ArrayDeque<>();
        this.c = new ut(up.a);
        this.d = new ut(4);
        this.l = -1;
    }

    private final void b(long j) throws ca {
        js jsVar;
        int i;
        int i2;
        ArrayList arrayList;
        while (!this.f.isEmpty() && this.f.peek().be == j) {
            gv pop = this.f.pop();
            if (pop.bd == gu.O) {
                ArrayList arrayList2 = new ArrayList();
                fu fuVar = new fu();
                gw d = pop.d(gu.aK);
                if (d != null) {
                    jsVar = gx.a(d, this.t);
                    if (jsVar != null) {
                        fuVar.a(jsVar);
                    }
                } else {
                    jsVar = null;
                }
                gv e = pop.e(gu.aL);
                js a2 = e != null ? gx.a(e) : null;
                boolean z = (this.b & 1) != 0;
                ArrayList arrayList3 = new ArrayList();
                int i3 = 0;
                while (i3 < pop.bg.size()) {
                    gv gvVar = pop.bg.get(i3);
                    if (gvVar.bd == gu.Q) {
                        i2 = i3;
                        arrayList = arrayList3;
                        hr a3 = gx.a(gvVar, pop.d(gu.P), C.TIME_UNSET, null, z, this.t);
                        if (a3 != null) {
                            hu a4 = gx.a(a3, gvVar.e(gu.R).e(gu.S).e(gu.T), fuVar);
                            if (a4.b != 0) {
                                arrayList.add(a4);
                            }
                        }
                    } else {
                        i2 = i3;
                        arrayList = arrayList3;
                    }
                    i3 = i2 + 1;
                    arrayList3 = arrayList;
                }
                ArrayList arrayList4 = arrayList3;
                int size = arrayList4.size();
                long j2 = C.TIME_UNSET;
                long j3 = -9223372036854775807L;
                int i4 = 0;
                int i5 = -1;
                while (i4 < size) {
                    hu huVar = (hu) arrayList4.get(i4);
                    hr hrVar = huVar.a;
                    ArrayList arrayList5 = arrayList2;
                    long j4 = hrVar.e;
                    if (j4 == j2) {
                        j4 = huVar.h;
                    }
                    j3 = Math.max(j3, j4);
                    int i6 = size;
                    hn hnVar = new hn(hrVar, huVar, this.f147o.a(i4, hrVar.b));
                    bs a5 = hrVar.f.a(huVar.e + 30);
                    ArrayList arrayList6 = arrayList4;
                    if (hrVar.b == 2 && j4 > 0 && (i = huVar.b) > 1) {
                        a5 = a5.a(i / (((float) j4) / 1000000.0f));
                    }
                    hnVar.c.a(hl.a(hrVar.b, a5, jsVar, a2, fuVar));
                    if (hrVar.b == 2 && i5 == -1) {
                        i5 = arrayList5.size();
                    }
                    arrayList5.add(hnVar);
                    i4++;
                    arrayList2 = arrayList5;
                    size = i6;
                    arrayList4 = arrayList6;
                    j2 = C.TIME_UNSET;
                }
                long j5 = 0;
                this.r = i5;
                this.s = j3;
                hn[] hnVarArr = (hn[]) arrayList2.toArray(new hn[0]);
                this.p = hnVarArr;
                long[][] jArr = new long[hnVarArr.length];
                int[] iArr = new int[hnVarArr.length];
                long[] jArr2 = new long[hnVarArr.length];
                boolean[] zArr = new boolean[hnVarArr.length];
                for (int i7 = 0; i7 < hnVarArr.length; i7++) {
                    jArr[i7] = new long[hnVarArr[i7].b.b];
                    jArr2[i7] = hnVarArr[i7].b.f[0];
                }
                int i8 = 0;
                while (i8 < hnVarArr.length) {
                    long j6 = Long.MAX_VALUE;
                    int i9 = -1;
                    for (int i10 = 0; i10 < hnVarArr.length; i10++) {
                        if (!zArr[i10]) {
                            long j7 = jArr2[i10];
                            if (j7 <= j6) {
                                i9 = i10;
                                j6 = j7;
                            }
                        }
                    }
                    int i11 = iArr[i9];
                    long[] jArr3 = jArr[i9];
                    jArr3[i11] = j5;
                    hu huVar2 = hnVarArr[i9].b;
                    j5 += huVar2.d[i11];
                    int i12 = i11 + 1;
                    iArr[i9] = i12;
                    if (i12 < jArr3.length) {
                        jArr2[i9] = huVar2.f[i12];
                    } else {
                        zArr[i9] = true;
                        i8++;
                    }
                }
                this.q = jArr;
                this.f147o.a();
                this.f147o.a(this);
                this.f.clear();
                this.g = 2;
            } else if (!this.f.isEmpty()) {
                this.f.peek().a(pop);
            }
        }
        if (this.g != 2) {
            d();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final boolean a(fr frVar) throws IOException, InterruptedException {
        return hq.b(frVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.f147o = fsVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        this.f.clear();
        this.j = 0;
        this.l = -1;
        this.m = 0;
        this.n = 0;
        if (j == 0) {
            d();
            return;
        }
        hn[] hnVarArr = this.p;
        if (hnVarArr != null) {
            for (hn hnVar : hnVarArr) {
                hu huVar = hnVar.b;
                int a2 = huVar.a(j2);
                if (a2 == -1) {
                    a2 = huVar.b(j2);
                }
                hnVar.d = a2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x02e2, code lost:
        r4 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.google.ads.interactivemedia.v3.internal.fr r31, com.google.ads.interactivemedia.v3.internal.fx r32) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hm.a(com.google.ads.interactivemedia.v3.internal.fr, com.google.ads.interactivemedia.v3.internal.fx):int");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final fz a(long j) {
        long j2;
        long j3;
        int b;
        hn[] hnVarArr = this.p;
        if (hnVarArr.length == 0) {
            return new fz(gb.a);
        }
        int i = this.r;
        long j4 = -1;
        if (i != -1) {
            hu huVar = hnVarArr[i].b;
            int a2 = a(huVar, j);
            if (a2 == -1) {
                return new fz(gb.a);
            }
            long j5 = huVar.f[a2];
            j2 = huVar.c[a2];
            if (j5 >= j || a2 >= huVar.b - 1 || (b = huVar.b(j)) == -1 || b == a2) {
                j3 = -9223372036854775807L;
            } else {
                j3 = huVar.f[b];
                j4 = huVar.c[b];
            }
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            hn[] hnVarArr2 = this.p;
            if (i2 >= hnVarArr2.length) {
                break;
            }
            if (i2 != this.r) {
                hu huVar2 = hnVarArr2[i2].b;
                long a3 = a(huVar2, j, j2);
                if (j3 != C.TIME_UNSET) {
                    j4 = a(huVar2, j3, j4);
                }
                j2 = a3;
            }
            i2++;
        }
        gb gbVar = new gb(j, j2);
        if (j3 == C.TIME_UNSET) {
            return new fz(gbVar);
        }
        return new fz(gbVar, new gb(j3, j4));
    }

    private static long a(hu huVar, long j, long j2) {
        int a2 = a(huVar, j);
        return a2 == -1 ? j2 : Math.min(huVar.c[a2], j2);
    }

    private static int a(hu huVar, long j) {
        int a2 = huVar.a(j);
        return a2 == -1 ? huVar.b(j) : a2;
    }
}
