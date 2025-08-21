package com.google.ads.interactivemedia.v3.internal;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class iw implements fq {
    private static final long a = vf.h("AC-3");
    private static final long b = vf.h("EAC3");
    private static final long c = vf.h("HEVC");
    private final int d;
    private final List<ve> e;
    private final ut f;
    private final SparseIntArray g;
    private final jc h;
    private final SparseArray<iz> i;
    private final SparseBooleanArray j;
    private final SparseBooleanArray k;
    private final iv l;
    private it m;
    private fs n;

    /* renamed from: o  reason: collision with root package name */
    private int f155o;
    private boolean p;
    private boolean q;
    private boolean r;
    private iz s;
    private int t;
    private int u;

    public iw() {
        this(0);
    }

    public static /* synthetic */ int b(iw iwVar) {
        int i = iwVar.f155o;
        iwVar.f155o = i + 1;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r1 = r1 + 1;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.google.ads.interactivemedia.v3.internal.fr r7) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r6 = this;
            com.google.ads.interactivemedia.v3.internal.ut r0 = r6.f
            byte[] r0 = r0.a
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.c(r0, r2, r1)
            r1 = 0
        Lb:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L27
            r3 = 0
        L10:
            r4 = 5
            if (r3 >= r4) goto L22
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L1f
            int r1 = r1 + 1
            goto Lb
        L1f:
            int r3 = r3 + 1
            goto L10
        L22:
            r7.b(r1)
            r7 = 1
            return r7
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.iw.a(com.google.ads.interactivemedia.v3.internal.fr):boolean");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    private iw(int i) {
        this(1, 0);
    }

    private iw(int i, int i2) {
        this(1, new ve(0L), new jc(i2));
    }

    public iw(int i, ve veVar, jc jcVar) {
        jc jcVar2 = (jc) qi.a(jcVar);
        this.h = jcVar2;
        this.d = i;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.e = arrayList;
            arrayList.add(veVar);
        } else {
            this.e = Collections.singletonList(veVar);
        }
        this.f = new ut(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.j = sparseBooleanArray;
        this.k = new SparseBooleanArray();
        SparseArray<iz> sparseArray = new SparseArray<>();
        this.i = sparseArray;
        this.g = new SparseIntArray();
        this.l = new iv();
        this.u = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray<iz> a2 = jcVar2.a();
        int size = a2.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.i.put(a2.keyAt(i2), a2.valueAt(i2));
        }
        this.i.put(0, new iq(new ix(this)));
        this.s = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.n = fsVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        it itVar;
        qi.c(this.d != 2);
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            ve veVar = this.e.get(i);
            if (veVar.c() == C.TIME_UNSET || (veVar.c() != 0 && veVar.a() != j2)) {
                veVar.d();
                veVar.a(j2);
            }
        }
        if (j2 != 0 && (itVar = this.m) != null) {
            itVar.a(j2);
        }
        this.f.a();
        this.g.clear();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.i.valueAt(i2).a();
        }
        this.t = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final int a(fr frVar, fx fxVar) throws IOException, InterruptedException {
        ?? r13;
        ?? r15;
        boolean z;
        boolean z2;
        long d = frVar.d();
        if (!this.p) {
            r13 = 0;
            r15 = 1;
        } else if (d != -1 && this.d != 2 && !this.l.a()) {
            return this.l.a(frVar, fxVar, this.u);
        } else {
            if (this.q) {
                z = false;
                z2 = true;
            } else {
                this.q = true;
                if (this.l.b() != C.TIME_UNSET) {
                    z = false;
                    z2 = true;
                    it itVar = new it(this.l.c(), this.l.b(), d, this.u);
                    this.m = itVar;
                    this.n.a(itVar.a());
                } else {
                    z = false;
                    z2 = true;
                    this.n.a(new ga(this.l.b()));
                }
            }
            if (this.r) {
                this.r = z;
                a(0L, 0L);
                if (frVar.c() != 0) {
                    fxVar.a = 0L;
                    return z2 ? 1 : 0;
                }
            }
            it itVar2 = this.m;
            r13 = z;
            r15 = z2;
            if (itVar2 != null) {
                r13 = z;
                r15 = z2;
                if (itVar2.b()) {
                    return this.m.a(frVar, fxVar, (ho) null);
                }
            }
        }
        ut utVar = this.f;
        byte[] bArr = utVar.a;
        if (9400 - utVar.d() < 188) {
            int b2 = this.f.b();
            if (b2 > 0) {
                System.arraycopy(bArr, this.f.d(), bArr, r13, b2);
            }
            this.f.a(bArr, b2);
        }
        while (this.f.b() < 188) {
            int c2 = this.f.c();
            int a2 = frVar.a(bArr, c2, 9400 - c2);
            if (a2 == -1) {
                return -1;
            }
            this.f.b(c2 + a2);
        }
        int d2 = this.f.d();
        int c3 = this.f.c();
        int a3 = ho.a(this.f.a, d2, c3);
        this.f.c(a3);
        int i = a3 + 188;
        if (i > c3) {
            int i2 = this.t + (a3 - d2);
            this.t = i2;
            if (this.d == 2 && i2 > 376) {
                throw new ca("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.t = r13;
        }
        int c4 = this.f.c();
        if (i > c4) {
            return r13;
        }
        int l = this.f.l();
        if ((8388608 & l) != 0) {
            this.f.c(i);
            return r13;
        }
        int i3 = (4194304 & l) != 0 ? 1 : 0;
        int i4 = (2096896 & l) >> 8;
        boolean z3 = (l & 32) != 0;
        iz izVar = (l & 16) != 0 ? this.i.get(i4) : null;
        if (izVar == null) {
            this.f.c(i);
            return r13;
        }
        if (this.d != 2) {
            int i5 = l & 15;
            int i6 = this.g.get(i4, i5 - 1);
            this.g.put(i4, i5);
            if (i6 == i5) {
                this.f.c(i);
                return r13;
            } else if (i5 != ((i6 + r15) & 15)) {
                izVar.a();
            }
        }
        if (z3) {
            int e = this.f.e();
            i3 |= (this.f.e() & 64) != 0 ? 2 : 0;
            this.f.d(e - r15);
        }
        boolean z4 = this.p;
        if (this.d == 2 || z4 || !this.k.get(i4, r13)) {
            this.f.b(i);
            izVar.a(this.f, i3);
            this.f.b(c4);
        }
        if (this.d != 2 && !z4 && this.p && d != -1) {
            this.r = r15;
        }
        this.f.c(i);
        return r13;
    }

    public static /* synthetic */ boolean a(iw iwVar, boolean z) {
        iwVar.p = true;
        return true;
    }
}
