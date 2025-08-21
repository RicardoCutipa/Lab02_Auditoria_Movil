package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.List;
/* loaded from: classes2.dex */
public final class px extends ln implements ra {
    private final pt a;
    private final Uri b;
    private final ps c;
    private final lh d;
    private final ti e;
    private final boolean f;
    private final qv g;
    private final Object h;
    private tz i;

    static {
        br.a("goog.exo.hls");
    }

    private px(Uri uri, ps psVar, pt ptVar, lh lhVar, ti tiVar, qv qvVar, boolean z, Object obj) {
        this.b = uri;
        this.c = psVar;
        this.a = ptVar;
        this.d = lhVar;
        this.e = tiVar;
        this.g = qvVar;
        this.f = z;
        this.h = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a(tz tzVar) {
        this.i = tzVar;
        this.g.a(this.b, a((lo) null), this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void b() {
        this.g.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a() throws IOException {
        this.g.d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final ll a(lo loVar, sf sfVar) {
        return new qe(this.a, this.g, this.c, this.i, this.e, a(loVar), sfVar, this.d, this.f);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a(ll llVar) {
        ((qe) llVar).g();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ra
    public final void a(qp qpVar) {
        mw mwVar;
        long j;
        long a = qpVar.j ? at.a(qpVar.c) : -9223372036854775807L;
        int i = qpVar.a;
        long j2 = (i == 2 || i == 1) ? a : -9223372036854775807L;
        long j3 = qpVar.b;
        if (this.g.e()) {
            long c = qpVar.c - this.g.c();
            long j4 = qpVar.i ? c + qpVar.m : -9223372036854775807L;
            List<qq> list = qpVar.l;
            if (j3 == C.TIME_UNSET) {
                j = list.isEmpty() ? 0L : list.get(Math.max(0, list.size() - 3)).e;
            } else {
                j = j3;
            }
            mwVar = new mw(j2, a, j4, qpVar.m, c, j, true, !qpVar.i, this.h);
        } else {
            long j5 = j3 == C.TIME_UNSET ? 0L : j3;
            long j6 = qpVar.m;
            mwVar = new mw(j2, a, j6, j6, 0L, j5, true, false, this.h);
        }
        a(mwVar, new pv(this.g.b(), qpVar));
    }

    public /* synthetic */ px(Uri uri, ps psVar, pt ptVar, lh lhVar, ti tiVar, qv qvVar, boolean z, Object obj, byte b) {
        this(uri, psVar, ptVar, lhVar, tiVar, qvVar, z, obj);
    }
}
