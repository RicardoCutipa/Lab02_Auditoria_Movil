package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.List;
/* loaded from: classes2.dex */
final class pm {
    private final pt a;
    private final sn b;
    private final sn c;
    private final qg d;
    private final qo[] e;
    private final qv f;
    private final mx g;
    private final List<bs> h;
    private boolean j;
    private byte[] k;
    private IOException l;
    private qo m;
    private boolean n;

    /* renamed from: o  reason: collision with root package name */
    private rt f165o;
    private boolean q;
    private final po i = new po();
    private long p = C.TIME_UNSET;

    public pm(pt ptVar, qv qvVar, qo[] qoVarArr, ps psVar, tz tzVar, qg qgVar, List<bs> list) {
        this.a = ptVar;
        this.f = qvVar;
        this.e = qoVarArr;
        this.d = qgVar;
        this.h = list;
        bs[] bsVarArr = new bs[qoVarArr.length];
        int[] iArr = new int[qoVarArr.length];
        for (int i = 0; i < qoVarArr.length; i++) {
            bsVarArr[i] = qoVarArr[i].b;
            iArr[i] = i;
        }
        sn a = psVar.a();
        this.b = a;
        if (tzVar != null) {
            a.a(tzVar);
        }
        this.c = psVar.a();
        mx mxVar = new mx(bsVarArr);
        this.g = mxVar;
        this.f165o = new pr(mxVar, iArr);
    }

    public final void a() throws IOException {
        IOException iOException = this.l;
        if (iOException == null) {
            qo qoVar = this.m;
            if (qoVar == null || !this.q) {
                return;
            }
            this.f.b(qoVar);
            return;
        }
        throw iOException;
    }

    public final mx b() {
        return this.g;
    }

    public final rt c() {
        return this.f165o;
    }

    public final void d() {
        this.l = null;
    }

    public final void a(rt rtVar) {
        this.f165o = rtVar;
    }

    public final void a(boolean z) {
        this.j = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r27, long r29, java.util.List<com.google.ads.interactivemedia.v3.internal.pw> r31, com.google.ads.interactivemedia.v3.internal.pp r32) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.pm.a(long, long, java.util.List, com.google.ads.interactivemedia.v3.internal.pp):void");
    }

    public final void a(ng ngVar) {
        if (ngVar instanceof pn) {
            pn pnVar = (pn) ngVar;
            this.k = pnVar.c();
            this.i.put(pnVar.c.a, pnVar.g());
        }
    }

    public final boolean a(ng ngVar, long j) {
        rt rtVar = this.f165o;
        return rtVar.a(rtVar.c(this.g.a(ngVar.e)), j);
    }

    public final boolean a(qo qoVar, long j) {
        int c;
        int a = this.g.a(qoVar.b);
        if (a == -1 || (c = this.f165o.c(a)) == -1) {
            return true;
        }
        this.q = (this.m == qoVar) | this.q;
        return j == C.TIME_UNSET || this.f165o.a(c, j);
    }

    public final nt[] a(pw pwVar, long j) {
        int a = pwVar == null ? -1 : this.g.a(pwVar.e);
        int g = this.f165o.g();
        nt[] ntVarArr = new nt[g];
        for (int i = 0; i < g; i++) {
            int b = this.f165o.b(i);
            qo qoVar = this.e[b];
            if (!this.f.a(qoVar)) {
                ntVarArr[i] = nt.a;
            } else {
                qp a2 = this.f.a(qoVar, false);
                long c = a2.c - this.f.c();
                long a3 = a(pwVar, b != a, a2, c, j);
                long j2 = a2.f;
                if (a3 < j2) {
                    ntVarArr[i] = nt.a;
                } else {
                    ntVarArr[i] = new pq(a2, c, (int) (a3 - j2));
                }
            }
        }
        return ntVarArr;
    }

    private final long a(pw pwVar, boolean z, qp qpVar, long j, long j2) {
        long a;
        long j3;
        if (pwVar != null && !z) {
            return pwVar.g();
        }
        long j4 = qpVar.m + j;
        if (pwVar != null && !this.n) {
            j2 = pwVar.h;
        }
        if (!qpVar.i && j2 >= j4) {
            a = qpVar.f;
            j3 = qpVar.l.size();
        } else {
            a = vf.a((List<? extends Comparable<? super Long>>) qpVar.l, Long.valueOf(j2 - j), true, !this.f.e() || pwVar == null);
            j3 = qpVar.f;
        }
        return a + j3;
    }

    private final ng a(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        if (this.i.containsKey(uri)) {
            po poVar = this.i;
            poVar.put(uri, poVar.remove(uri));
            return null;
        }
        return new pn(this.c, new sr(uri, 0L, -1L, null, 1), this.e[i].b, this.f165o.b(), this.f165o.c(), this.k);
    }

    private static Uri a(qp qpVar, qq qqVar) {
        String str;
        if (qqVar == null || (str = qqVar.g) == null) {
            return null;
        }
        return qi.a(qpVar.n, str);
    }
}
