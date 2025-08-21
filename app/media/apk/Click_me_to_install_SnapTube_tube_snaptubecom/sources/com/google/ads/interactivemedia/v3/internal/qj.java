package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
/* loaded from: classes2.dex */
public final class qj implements qv, tl<tu<qr>> {
    public static final qw a = qk.a;
    private final ps b;
    private final qu c;
    private final ti d;
    private final IdentityHashMap<qo, ql> e;
    private final List<qx> f;
    private final double g;
    private tv<qr> h;
    private lr i;
    private tj j;
    private Handler k;
    private ra l;
    private qn m;
    private qo n;

    /* renamed from: o  reason: collision with root package name */
    private qp f169o;
    private boolean p;
    private long q;

    public qj(ps psVar, ti tiVar, qu quVar) {
        this(psVar, tiVar, quVar, 3.5d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f() {
        List<qo> list = this.m.b;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            ql qlVar = this.e.get(list.get(i));
            if (elapsedRealtime > ql.a(qlVar)) {
                this.n = ql.b(qlVar);
                qlVar.d();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final void a(Uri uri, lr lrVar, ra raVar) {
        this.k = new Handler();
        this.i = lrVar;
        this.l = raVar;
        tu tuVar = new tu(this.b.a(), uri, 4, this.c.a());
        qi.c(this.j == null);
        tj tjVar = new tj("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.j = tjVar;
        lrVar.a(tuVar.a, tuVar.b, tjVar.a(tuVar, this, this.d.a(tuVar.b)));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final void b(qx qxVar) {
        this.f.remove(qxVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final long c() {
        return this.q;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final void d() throws IOException {
        tj tjVar = this.j;
        if (tjVar != null) {
            tjVar.a();
        }
        qo qoVar = this.n;
        if (qoVar != null) {
            b(qoVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final boolean e() {
        return this.p;
    }

    private qj(ps psVar, ti tiVar, qu quVar, double d) {
        this.b = psVar;
        this.c = quVar;
        this.d = tiVar;
        this.g = 3.5d;
        this.f = new ArrayList();
        this.e = new IdentityHashMap<>();
        this.q = C.TIME_UNSET;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final qn b() {
        return this.m;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final void c(qo qoVar) {
        this.e.get(qoVar).d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final void b(qo qoVar) throws IOException {
        this.e.get(qoVar).e();
    }

    private static qq b(qp qpVar, qp qpVar2) {
        int i = (int) (qpVar2.f - qpVar.f);
        List<qq> list = qpVar.l;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final void a() {
        this.n = null;
        this.f169o = null;
        this.m = null;
        this.q = C.TIME_UNSET;
        this.j.a((tp) null);
        this.j = null;
        for (ql qlVar : this.e.values()) {
            qlVar.c();
        }
        this.k.removeCallbacksAndMessages(null);
        this.k = null;
        this.e.clear();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final void a(qx qxVar) {
        this.f.add(qxVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final qp a(qo qoVar, boolean z) {
        qp qpVar;
        qp a2 = this.e.get(qoVar).a();
        if (a2 != null && z && qoVar != this.n && this.m.b.contains(qoVar) && ((qpVar = this.f169o) == null || !qpVar.i)) {
            this.n = qoVar;
            this.e.get(qoVar).d();
        }
        return a2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qv
    public final boolean a(qo qoVar) {
        return this.e.get(qoVar).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(qo qoVar, qp qpVar) {
        if (qoVar == this.n) {
            if (this.f169o == null) {
                this.p = !qpVar.i;
                this.q = qpVar.c;
            }
            this.f169o = qpVar;
            this.l.a(qpVar);
        }
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            this.f.get(i).i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(qo qoVar, long j) {
        int size = this.f.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !this.f.get(i).a(qoVar, j);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final qp a(qp qpVar, qp qpVar2) {
        long j;
        int i;
        qq b;
        int i2;
        int size;
        int size2;
        if (qpVar != null) {
            long j2 = qpVar2.f;
            long j3 = qpVar.f;
            if (j2 <= j3 && (j2 < j3 || ((size = qpVar2.l.size()) <= (size2 = qpVar.l.size()) && (size != size2 || !qpVar2.i || qpVar.i)))) {
                return (!qpVar2.i || qpVar.i) ? qpVar : new qp(qpVar.a, qpVar.n, qpVar.f170o, qpVar.b, qpVar.c, qpVar.d, qpVar.e, qpVar.f, qpVar.g, qpVar.h, qpVar.p, true, qpVar.j, qpVar.k, qpVar.l);
            }
        }
        if (qpVar2.j) {
            j = qpVar2.c;
        } else {
            qp qpVar3 = this.f169o;
            j = qpVar3 != null ? qpVar3.c : 0L;
            if (qpVar != null) {
                int size3 = qpVar.l.size();
                qq b2 = b(qpVar, qpVar2);
                if (b2 != null) {
                    j = qpVar.c + b2.e;
                } else if (size3 == qpVar2.f - qpVar.f) {
                    j = qpVar.a();
                }
            }
        }
        long j4 = j;
        if (qpVar2.d) {
            i2 = qpVar2.e;
        } else {
            qp qpVar4 = this.f169o;
            int i3 = qpVar4 != null ? qpVar4.e : 0;
            if (qpVar != null && (b = b(qpVar, qpVar2)) != null) {
                i2 = (qpVar.e + b.d) - qpVar2.l.get(0).d;
            } else {
                i = i3;
                return new qp(qpVar2.a, qpVar2.n, qpVar2.f170o, qpVar2.b, j4, true, i, qpVar2.f, qpVar2.g, qpVar2.h, qpVar2.p, qpVar2.i, qpVar2.j, qpVar2.k, qpVar2.l);
            }
        }
        i = i2;
        return new qp(qpVar2.a, qpVar2.n, qpVar2.f170o, qpVar2.b, j4, true, i, qpVar2.f, qpVar2.g, qpVar2.h, qpVar2.p, qpVar2.i, qpVar2.j, qpVar2.k, qpVar2.l);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ tm a(tu<qr> tuVar, long j, long j2, IOException iOException, int i) {
        tu<qr> tuVar2 = tuVar;
        long a2 = this.d.a(iOException, i);
        boolean z = a2 == C.TIME_UNSET;
        this.i.a(tuVar2.a, tuVar2.e(), tuVar2.f(), 4, j, j2, tuVar2.d(), iOException, z);
        if (z) {
            return tj.c;
        }
        return tj.a(false, a2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(tu<qr> tuVar, long j, long j2, boolean z) {
        tu<qr> tuVar2 = tuVar;
        this.i.b(tuVar2.a, tuVar2.e(), tuVar2.f(), 4, j, j2, tuVar2.d());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(tu<qr> tuVar, long j, long j2) {
        qn qnVar;
        tu<qr> tuVar2 = tuVar;
        qr c = tuVar2.c();
        boolean z = c instanceof qp;
        if (z) {
            qnVar = qn.a(c.n);
        } else {
            qnVar = (qn) c;
        }
        this.m = qnVar;
        this.h = this.c.a(qnVar);
        this.n = qnVar.b.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(qnVar.b);
        arrayList.addAll(qnVar.c);
        arrayList.addAll(qnVar.d);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qo qoVar = (qo) arrayList.get(i);
            this.e.put(qoVar, new ql(this, qoVar));
        }
        ql qlVar = this.e.get(this.n);
        if (z) {
            ql.a(qlVar, (qp) c, j2);
        } else {
            qlVar.d();
        }
        this.i.a(tuVar2.a, tuVar2.e(), tuVar2.f(), 4, j, j2, tuVar2.d());
    }
}
