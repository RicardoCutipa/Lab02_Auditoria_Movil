package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
/* loaded from: classes2.dex */
public final class re extends rg {
    private final rf b;
    private final long c;
    private final long d;
    private final long e;
    private final float f;
    private final long g;
    private final ua h;
    private final bs[] i;
    private final int[] j;
    private final int[] k;
    private rq l;
    private float m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private int f172o;
    private long p;

    private re(mx mxVar, int[] iArr, rf rfVar, long j, long j2, long j3, float f, long j4, ua uaVar) {
        super(mxVar, iArr);
        this.b = rfVar;
        this.c = j * 1000;
        this.d = j2 * 1000;
        this.e = j3 * 1000;
        this.f = f;
        this.g = j4;
        this.h = uaVar;
        this.m = 1.0f;
        this.f172o = 0;
        this.p = C.TIME_UNSET;
        this.l = rq.a;
        int i = this.a;
        this.i = new bs[i];
        this.j = new int[i];
        this.k = new int[i];
        for (int i2 = 0; i2 < this.a; i2++) {
            bs a = a(i2);
            this.i[i2] = a;
            this.j[i2] = a.d;
        }
    }

    public final void a(rq rqVar) {
        this.l = rqVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rt
    public final int b() {
        return this.f172o;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rt
    public final Object c() {
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rg, com.google.ads.interactivemedia.v3.internal.rt
    public final void d() {
        this.p = C.TIME_UNSET;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rg, com.google.ads.interactivemedia.v3.internal.rt
    public final void a(float f) {
        this.m = f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rg, com.google.ads.interactivemedia.v3.internal.rt
    public final void a(long j, long j2, long j3, List<? extends ns> list, nt[] ntVarArr) {
        long j4;
        long a = this.h.a();
        this.l.a(this.i, list, ntVarArr, this.k);
        if (this.f172o == 0) {
            this.f172o = 1;
            this.n = a(a, this.k);
            return;
        }
        int i = this.n;
        int a2 = a(a, this.k);
        this.n = a2;
        if (a2 == i) {
            return;
        }
        if (!b(i, a)) {
            bs a3 = a(i);
            int i2 = a(this.n).d;
            int i3 = a3.d;
            if (i2 > i3) {
                if (j3 != C.TIME_UNSET && j3 <= this.c) {
                    j4 = ((float) j3) * this.f;
                } else {
                    j4 = this.c;
                }
                if (j2 < j4) {
                    this.n = i;
                }
            }
            if (i2 < i3 && j2 >= this.d) {
                this.n = i;
            }
        }
        if (this.n != i) {
            this.f172o = 3;
        }
    }

    public /* synthetic */ re(mx mxVar, int[] iArr, rf rfVar, long j, long j2, long j3, float f, long j4, ua uaVar, byte b) {
        this(mxVar, iArr, rfVar, j, j2, j3, f, j4, uaVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rt
    public final int a() {
        return this.n;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rg, com.google.ads.interactivemedia.v3.internal.rt
    public final int a(long j, List<? extends ns> list) {
        int i;
        int i2;
        long a = this.h.a();
        long j2 = this.p;
        if (j2 != C.TIME_UNSET && a - j2 < this.g) {
            return list.size();
        }
        this.p = a;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long b = vf.b(list.get(size - 1).h - j, this.m);
        long j3 = this.e;
        if (b < j3) {
            return size;
        }
        bs a2 = a(a(a, this.j));
        for (int i3 = 0; i3 < size; i3++) {
            ns nsVar = list.get(i3);
            bs bsVar = nsVar.e;
            if (vf.b(nsVar.h - j, this.m) >= j3 && bsVar.d < a2.d && (i = bsVar.n) != -1 && i < 720 && (i2 = bsVar.m) != -1 && i2 < 1280 && i < a2.n) {
                return i3;
            }
        }
        return size;
    }

    private final int a(long j, int[] iArr) {
        long a = this.b.a();
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            if (j == Long.MIN_VALUE || !b(i2, j)) {
                if (Math.round(iArr[i2] * this.m) <= a) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }
}
