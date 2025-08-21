package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class ql implements tl<tu<qr>>, Runnable {
    private final qo a;
    private final tj b = new tj("DefaultHlsPlaylistTracker:MediaPlaylist");
    private final tu<qr> c;
    private qp d;
    private long e;
    private long f;
    private long g;
    private long h;
    private boolean i;
    private IOException j;
    private final /* synthetic */ qj k;

    public ql(qj qjVar, qo qoVar) {
        ps psVar;
        qn qnVar;
        tv tvVar;
        this.k = qjVar;
        this.a = qoVar;
        psVar = qjVar.b;
        sn a = psVar.a();
        qnVar = qjVar.m;
        Uri a2 = qi.a(qnVar.n, qoVar.a);
        tvVar = qjVar.h;
        this.c = new tu<>(a, a2, 4, tvVar);
    }

    private final void f() {
        ti tiVar;
        lr lrVar;
        tj tjVar = this.b;
        tu<qr> tuVar = this.c;
        tiVar = this.k.d;
        long a = tjVar.a(tuVar, this, tiVar.a(this.c.b));
        lrVar = this.k.i;
        tu<qr> tuVar2 = this.c;
        lrVar.a(tuVar2.a, tuVar2.b, a);
    }

    public final qp a() {
        return this.d;
    }

    public final boolean b() {
        int i;
        if (this.d == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, at.a(this.d.m));
        qp qpVar = this.d;
        return qpVar.i || (i = qpVar.a) == 2 || i == 1 || this.e + max > elapsedRealtime;
    }

    public final void c() {
        this.b.a((tp) null);
    }

    public final void d() {
        Handler handler;
        this.h = 0L;
        if (!this.i && !this.b.b()) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime < this.g) {
                this.i = true;
                handler = this.k.k;
                handler.postDelayed(this, this.g - elapsedRealtime);
                return;
            }
            f();
        }
    }

    public final void e() throws IOException {
        this.b.a();
        IOException iOException = this.j;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i = false;
        f();
    }

    public final void a(qp qpVar, long j) {
        qp a;
        double d;
        ti tiVar;
        long j2;
        qo qoVar;
        qp qpVar2 = this.d;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.e = elapsedRealtime;
        a = this.k.a(qpVar2, qpVar);
        this.d = a;
        if (a != qpVar2) {
            this.j = null;
            this.f = elapsedRealtime;
            this.k.a(this.a, a);
        } else if (!a.i) {
            qp qpVar3 = this.d;
            if (qpVar.f + qpVar.l.size() >= qpVar3.f) {
                d = this.k.g;
                if (elapsedRealtime - this.f > at.a(qpVar3.h) * d) {
                    this.j = new qz(this.a.a);
                    tiVar = this.k.d;
                    long a2 = tiVar.a(this.j);
                    this.k.a(this.a, a2);
                    if (a2 != C.TIME_UNSET) {
                        a(a2);
                    }
                }
            } else {
                this.j = new qy(this.a.a);
                this.k.a(this.a, (long) C.TIME_UNSET);
            }
        }
        qp qpVar4 = this.d;
        if (qpVar4 != qpVar2) {
            j2 = qpVar4.h;
        } else {
            j2 = qpVar4.h / 2;
        }
        this.g = elapsedRealtime + at.a(j2);
        qo qoVar2 = this.a;
        qoVar = this.k.n;
        if (qoVar2 != qoVar || this.d.i) {
            return;
        }
        d();
    }

    private final boolean a(long j) {
        qo qoVar;
        boolean f;
        this.h = SystemClock.elapsedRealtime() + j;
        qoVar = this.k.n;
        if (qoVar == this.a) {
            f = this.k.f();
            return !f;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ tm a(tu<qr> tuVar, long j, long j2, IOException iOException, int i) {
        ti tiVar;
        boolean a;
        tm tmVar;
        lr lrVar;
        ti tiVar2;
        tu<qr> tuVar2 = tuVar;
        tiVar = this.k.d;
        long a2 = tiVar.a(iOException);
        boolean z = a2 != C.TIME_UNSET;
        a = this.k.a(this.a, a2);
        boolean z2 = a || !z;
        if (z) {
            z2 |= a(a2);
        }
        if (z2) {
            tiVar2 = this.k.d;
            long a3 = tiVar2.a(iOException, i);
            if (a3 != C.TIME_UNSET) {
                tmVar = tj.a(false, a3);
            } else {
                tmVar = tj.c;
            }
        } else {
            tmVar = tj.b;
        }
        tm tmVar2 = tmVar;
        lrVar = this.k.i;
        lrVar.a(tuVar2.a, tuVar2.e(), tuVar2.f(), 4, j, j2, tuVar2.d(), iOException, !tmVar2.a());
        return tmVar2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(tu<qr> tuVar, long j, long j2, boolean z) {
        lr lrVar;
        tu<qr> tuVar2 = tuVar;
        lrVar = this.k.i;
        lrVar.b(tuVar2.a, tuVar2.e(), tuVar2.f(), 4, j, j2, tuVar2.d());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(tu<qr> tuVar, long j, long j2) {
        lr lrVar;
        tu<qr> tuVar2 = tuVar;
        qr c = tuVar2.c();
        if (c instanceof qp) {
            a((qp) c, j2);
            lrVar = this.k.i;
            lrVar.a(tuVar2.a, tuVar2.e(), tuVar2.f(), 4, j, j2, tuVar2.d());
            return;
        }
        this.j = new ca("Loaded playlist has unexpected type.");
    }
}
