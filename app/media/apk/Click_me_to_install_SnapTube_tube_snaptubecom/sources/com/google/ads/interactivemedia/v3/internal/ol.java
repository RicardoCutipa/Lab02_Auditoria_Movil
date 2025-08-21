package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public final class ol implements no {
    private final ts a;
    private final int[] b;
    private final rt c;
    private final int d;
    private final sn e;
    private final long f;
    private final int g;
    private final os h;
    private final om[] i;
    private tc j;
    private int k;
    private IOException l;
    private boolean m;
    private long n;

    public ol(ts tsVar, tc tcVar, int i, int[] iArr, rt rtVar, int i2, sn snVar, long j, int i3, boolean z, boolean z2, os osVar) {
        this.a = tsVar;
        this.j = tcVar;
        this.b = iArr;
        this.c = rtVar;
        this.d = i2;
        this.e = snVar;
        this.k = i;
        this.f = j;
        this.g = i3;
        this.h = osVar;
        long c = tcVar.c(i);
        this.n = C.TIME_UNSET;
        ArrayList<oy> b = b();
        this.i = new om[rtVar.g()];
        for (int i4 = 0; i4 < this.i.length; i4++) {
            this.i[i4] = new om(c, i2, b.get(rtVar.b(i4)), z, z2, osVar);
        }
    }

    private final ArrayList<oy> b() {
        List<rr> list = this.j.a(this.k).c;
        ArrayList<oy> arrayList = new ArrayList<>();
        for (int i : this.b) {
            arrayList.addAll(list.get(i).c);
        }
        return arrayList;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.no
    public final long a(long j, cm cmVar) {
        om[] omVarArr;
        for (om omVar : this.i) {
            if (omVar.c != null) {
                long c = omVar.c(j);
                long a = omVar.a(c);
                return vf.a(j, cmVar, a, (a >= j || c >= ((long) (omVar.b() + (-1)))) ? a : omVar.a(c + 1));
            }
        }
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.no
    public final void a(tc tcVar, int i) {
        try {
            this.j = tcVar;
            this.k = i;
            long c = tcVar.c(i);
            ArrayList<oy> b = b();
            for (int i2 = 0; i2 < this.i.length; i2++) {
                om[] omVarArr = this.i;
                omVarArr[i2] = omVarArr[i2].a(c, b.get(this.c.b(i2)));
            }
        } catch (ld e) {
            this.l = e;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.no
    public final void a() throws IOException {
        IOException iOException = this.l;
        if (iOException == null) {
            this.a.a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.no
    public final int a(long j, List<? extends ns> list) {
        if (this.l == null && this.c.g() >= 2) {
            return this.c.a(j, list);
        }
        return list.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017d  */
    @Override // com.google.ads.interactivemedia.v3.internal.no
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r44, long r46, java.util.List<? extends com.google.ads.interactivemedia.v3.internal.ns> r48, com.google.ads.interactivemedia.v3.internal.nk r49) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ol.a(long, long, java.util.List, com.google.ads.interactivemedia.v3.internal.nk):void");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.no
    public final void a(ng ngVar) {
        fy b;
        if (ngVar instanceof nr) {
            int a = this.c.a(((nr) ngVar).e);
            om omVar = this.i[a];
            if (omVar.c == null && (b = omVar.a.b()) != null) {
                this.i[a] = omVar.a(new qm((fn) b, omVar.b.c));
            }
        }
        os osVar = this.h;
        if (osVar != null) {
            osVar.a.b(ngVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.no
    public final boolean a(ng ngVar, boolean z, Exception exc, long j) {
        om omVar;
        int b;
        if (z) {
            os osVar = this.h;
            if (osVar == null || !osVar.a.a(ngVar)) {
                if (!this.j.d && (ngVar instanceof ns) && (exc instanceof tg) && ((tg) exc).a == 404 && (b = (omVar = this.i[this.c.a(ngVar.e)]).b()) != -1 && b != 0) {
                    if (((ns) ngVar).g() > (omVar.a() + b) - 1) {
                        this.m = true;
                        return true;
                    }
                }
                if (j != C.TIME_UNSET) {
                    rt rtVar = this.c;
                    if (rtVar.a(rtVar.a(ngVar.e), j)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        return false;
    }

    private static long a(om omVar, ns nsVar, long j, long j2, long j3) {
        if (nsVar != null) {
            return nsVar.g();
        }
        return vf.a(omVar.c(j), j2, j3);
    }
}
