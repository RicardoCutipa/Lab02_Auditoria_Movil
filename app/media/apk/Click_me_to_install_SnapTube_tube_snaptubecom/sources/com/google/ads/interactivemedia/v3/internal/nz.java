package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class nz extends ln {
    private long A;
    private long B;
    private long C;
    private int D;
    private long E;
    private int F;
    private final boolean a;
    private final so b;
    private final nw c;
    private final lh d;
    private final ti e;
    private final long f;
    private final boolean g;
    private final lr h;
    private final tv<? extends tc> i;
    private final of j;
    private final Object k;
    private final SparseArray<nx> l;
    private final Runnable m;
    private final Runnable n;

    /* renamed from: o  reason: collision with root package name */
    private final or f164o;
    private final ts p;
    private final Object q;
    private sn r;
    private tj s;
    private tz t;
    private IOException u;
    private Handler v;
    private Uri w;
    private Uri x;
    private tc y;
    private boolean z;

    static {
        br.a("goog.exo.dash");
    }

    private nz(tc tcVar, Uri uri, so soVar, tv<? extends tc> tvVar, nw nwVar, lh lhVar, ti tiVar, long j, boolean z, Object obj) {
        this.w = uri;
        this.y = tcVar;
        this.x = uri;
        this.b = soVar;
        this.i = tvVar;
        this.c = nwVar;
        this.e = tiVar;
        this.f = j;
        this.g = z;
        this.d = lhVar;
        this.q = obj;
        boolean z2 = tcVar != null;
        this.a = z2;
        this.h = a((lo) null);
        this.k = new Object();
        this.l = new SparseArray<>();
        this.f164o = new or(this, (byte) 0);
        this.E = C.TIME_UNSET;
        if (z2) {
            qi.c(!tcVar.d);
            this.j = null;
            this.m = null;
            this.n = null;
            this.p = new tt();
            return;
        }
        this.j = new of(this, (byte) 0);
        this.p = new og(this);
        this.m = new Runnable(this) { // from class: com.google.ads.interactivemedia.v3.internal.oa
            private final nz a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        };
        this.n = new Runnable(this) { // from class: com.google.ads.interactivemedia.v3.internal.ob
            private final nz a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void e() {
        Uri uri;
        this.v.removeCallbacks(this.m);
        if (this.s.b()) {
            this.z = true;
            return;
        }
        synchronized (this.k) {
            uri = this.x;
        }
        this.z = false;
        a(new tu(this.r, uri, 4, this.i), this.j, this.e.a(4));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a(tz tzVar) {
        this.t = tzVar;
        if (this.a) {
            a(false);
            return;
        }
        this.r = this.b.a();
        this.s = new tj("Loader:DashMediaSource");
        this.v = new Handler();
        e();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void b() {
        this.z = false;
        this.r = null;
        tj tjVar = this.s;
        if (tjVar != null) {
            tjVar.a((tp) null);
            this.s = null;
        }
        this.A = 0L;
        this.B = 0L;
        this.y = this.a ? this.y : null;
        this.x = this.w;
        this.u = null;
        Handler handler = this.v;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.v = null;
        }
        this.C = 0L;
        this.D = 0;
        this.E = C.TIME_UNSET;
        this.F = 0;
        this.l.clear();
    }

    public final void c() {
        this.v.removeCallbacks(this.n);
        e();
    }

    public final /* synthetic */ void d() {
        a(false);
    }

    public final void c(tu<?> tuVar, long j, long j2) {
        this.h.b(tuVar.a, tuVar.e(), tuVar.f(), tuVar.b, j, j2, tuVar.d());
    }

    private final void c(long j) {
        this.v.postDelayed(this.m, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a() throws IOException {
        this.p.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final ll a(lo loVar, sf sfVar) {
        int intValue = ((Integer) loVar.a).intValue() - this.F;
        nx nxVar = new nx(this.F + intValue, this.y, intValue, this.c, this.t, this.e, a(loVar, this.y.a(intValue).b), this.C, this.p, sfVar, this.d, this.f164o);
        this.l.put(nxVar.a, nxVar);
        return nxVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a(ll llVar) {
        nx nxVar = (nx) llVar;
        nxVar.f();
        this.l.remove(nxVar.a);
    }

    public final void a(long j) {
        long j2 = this.E;
        if (j2 == C.TIME_UNSET || j2 < j) {
            this.E = j;
        }
    }

    public final void a(tu<tc> tuVar, long j, long j2) {
        pj pjVar;
        this.h.a(tuVar.a, tuVar.e(), tuVar.f(), tuVar.b, j, j2, tuVar.d());
        tc c = tuVar.c();
        tc tcVar = this.y;
        int a = tcVar == null ? 0 : tcVar.a();
        long j3 = c.a(0).b;
        int i = 0;
        while (i < a && this.y.a(i).b < j3) {
            i++;
        }
        if (c.d) {
            if (a - i > c.a()) {
                Log.w("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j4 = this.E;
                if (j4 != C.TIME_UNSET) {
                    long j5 = c.h;
                    if (1000 * j5 <= j4) {
                        StringBuilder sb = new StringBuilder(73);
                        sb.append("Loaded stale dynamic manifest: ");
                        sb.append(j5);
                        sb.append(", ");
                        sb.append(j4);
                        Log.w("DashMediaSource", sb.toString());
                    }
                }
                this.D = 0;
            }
            int i2 = this.D;
            this.D = i2 + 1;
            if (i2 < this.e.a(tuVar.b)) {
                c(Math.min((this.D - 1) * 1000, 5000));
                return;
            } else {
                this.u = new ahd();
                return;
            }
        }
        this.y = c;
        this.z &= c.d;
        this.A = j - j2;
        this.B = j;
        if (c.j != null) {
            synchronized (this.k) {
                try {
                    if (tuVar.a.a == this.x) {
                        this.x = this.y.j;
                    }
                } finally {
                }
            }
        }
        if (a == 0) {
            tc tcVar2 = this.y;
            if (tcVar2.d && (pjVar = tcVar2.i) != null) {
                String str = pjVar.a;
                if (!vf.a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") && !vf.a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
                    if (!vf.a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") && !vf.a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!vf.a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") && !vf.a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            a(new IOException("Unsupported UTC timing scheme"));
                            return;
                        } else {
                            a(pjVar, new oj((byte) 0));
                            return;
                        }
                    }
                    a(pjVar, new oe());
                    return;
                }
                a(pjVar);
                return;
            }
            a(true);
            return;
        }
        this.F += i;
        a(true);
    }

    public final void b(tu<Long> tuVar, long j, long j2) {
        this.h.a(tuVar.a, tuVar.e(), tuVar.f(), tuVar.b, j, j2, tuVar.d());
        b(tuVar.c().longValue() - j);
    }

    public final tm b(tu<Long> tuVar, long j, long j2, IOException iOException) {
        this.h.a(tuVar.a, tuVar.e(), tuVar.f(), tuVar.b, j, j2, tuVar.d(), iOException, true);
        a(iOException);
        return tj.b;
    }

    public /* synthetic */ nz(tc tcVar, Uri uri, so soVar, tv tvVar, nw nwVar, lh lhVar, ti tiVar, long j, boolean z, Object obj, byte b) {
        this(null, uri, soVar, tvVar, nwVar, lhVar, tiVar, j, z, obj);
    }

    private final void b(long j) {
        this.C = j;
        a(true);
    }

    public final tm a(tu<tc> tuVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ca;
        this.h.a(tuVar.a, tuVar.e(), tuVar.f(), tuVar.b, j, j2, tuVar.d(), iOException, z);
        return z ? tj.c : tj.a;
    }

    private final void a(pj pjVar) {
        try {
            b(vf.g(pjVar.b) - this.B);
        } catch (ca e) {
            a(e);
        }
    }

    private final void a(pj pjVar, tv<Long> tvVar) {
        a(new tu(this.r, Uri.parse(pjVar.b), 5, tvVar), new oi(this, (byte) 0), 1);
    }

    private final void a(IOException iOException) {
        uk.b("DashMediaSource", "Failed to resolve UtcTiming element.", iOException);
        a(true);
    }

    private final void a(boolean z) {
        long j;
        boolean z2;
        long j2;
        long b;
        for (int i = 0; i < this.l.size(); i++) {
            int keyAt = this.l.keyAt(i);
            if (keyAt >= this.F) {
                this.l.valueAt(i).a(this.y, keyAt - this.F);
            }
        }
        int a = this.y.a() - 1;
        oh a2 = oh.a(this.y.a(0), this.y.c(0));
        oh a3 = oh.a(this.y.a(a), this.y.c(a));
        long j3 = a2.b;
        long j4 = a3.c;
        if (!this.y.d || a3.a) {
            j = j3;
            z2 = false;
        } else {
            if (this.C != 0) {
                b = at.b(SystemClock.elapsedRealtime() + this.C);
            } else {
                b = at.b(System.currentTimeMillis());
            }
            j4 = Math.min((b - at.b(this.y.a)) - at.b(this.y.a(a).b), j4);
            long j5 = this.y.f;
            if (j5 != C.TIME_UNSET) {
                long b2 = j4 - at.b(j5);
                while (b2 < 0 && a > 0) {
                    a--;
                    b2 += this.y.c(a);
                }
                if (a == 0) {
                    j3 = Math.max(j3, b2);
                } else {
                    j3 = this.y.c(0);
                }
            }
            j = j3;
            z2 = true;
        }
        long j6 = j4 - j;
        for (int i2 = 0; i2 < this.y.a() - 1; i2++) {
            j6 += this.y.c(i2);
        }
        tc tcVar = this.y;
        if (tcVar.d) {
            long j7 = this.f;
            if (!this.g) {
                long j8 = tcVar.g;
                if (j8 != C.TIME_UNSET) {
                    j7 = j8;
                }
            }
            long b3 = j6 - at.b(j7);
            if (b3 < 5000000) {
                b3 = Math.min(5000000L, j6 / 2);
            }
            j2 = b3;
        } else {
            j2 = 0;
        }
        tc tcVar2 = this.y;
        long a4 = tcVar2.a + tcVar2.a(0).b + at.a(j);
        tc tcVar3 = this.y;
        a(new oc(tcVar3.a, a4, this.F, j, j6, j2, tcVar3, this.q), this.y);
        if (this.a) {
            return;
        }
        this.v.removeCallbacks(this.n);
        long j9 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        if (z2) {
            this.v.postDelayed(this.n, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        if (this.z) {
            e();
        } else if (z) {
            tc tcVar4 = this.y;
            if (tcVar4.d) {
                long j10 = tcVar4.e;
                if (j10 != C.TIME_UNSET) {
                    if (j10 != 0) {
                        j9 = j10;
                    }
                    c(Math.max(0L, (this.A + j9) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private final <T> void a(tu<T> tuVar, tl<tu<T>> tlVar, int i) {
        this.h.a(tuVar.a, tuVar.b, this.s.a(tuVar, tlVar, i));
    }
}
