package o;

import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class pn4 {
    public final com.google.android.exoplayer2.source.f a;
    public final Object b;
    public final ar6[] c;
    public boolean d;
    public boolean e;
    public qn4 f;
    public final boolean[] g;
    public final RendererCapabilities[] h;
    public final b78 i;
    public final com.google.android.exoplayer2.source.g j;
    public pn4 k;
    public TrackGroupArray l;
    public c78 m;
    public long n;

    public pn4(RendererCapabilities[] rendererCapabilitiesArr, long j, b78 b78Var, dg dgVar, com.google.android.exoplayer2.source.g gVar, qn4 qn4Var, c78 c78Var) {
        this.h = rendererCapabilitiesArr;
        this.n = j;
        this.i = b78Var;
        this.j = gVar;
        g.a aVar = qn4Var.a;
        this.b = aVar.a;
        this.f = qn4Var;
        this.l = TrackGroupArray.d;
        this.m = c78Var;
        this.c = new ar6[rendererCapabilitiesArr.length];
        this.g = new boolean[rendererCapabilitiesArr.length];
        this.a = e(aVar, gVar, dgVar, qn4Var.b, qn4Var.d);
    }

    public static com.google.android.exoplayer2.source.f e(g.a aVar, com.google.android.exoplayer2.source.g gVar, dg dgVar, long j, long j2) {
        com.google.android.exoplayer2.source.f l = gVar.l(aVar, dgVar, j);
        if (j2 != C.TIME_UNSET && j2 != Long.MIN_VALUE) {
            return new com.google.android.exoplayer2.source.b(l, true, 0L, j2);
        }
        return l;
    }

    public static void u(long j, com.google.android.exoplayer2.source.g gVar, com.google.android.exoplayer2.source.f fVar) {
        try {
            if (j != C.TIME_UNSET && j != Long.MIN_VALUE) {
                gVar.g(((com.google.android.exoplayer2.source.b) fVar).a);
            } else {
                gVar.g(fVar);
            }
        } catch (RuntimeException e) {
            ga4.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public long a(c78 c78Var, long j, boolean z) {
        return b(c78Var, j, z, new boolean[this.h.length]);
    }

    public long b(c78 c78Var, long j, boolean z, boolean[] zArr) {
        boolean z2;
        int i = 0;
        while (true) {
            boolean z3 = true;
            if (i >= c78Var.a) {
                break;
            }
            boolean[] zArr2 = this.g;
            if (z || !c78Var.b(this.m, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        g(this.c);
        f();
        this.m = c78Var;
        h();
        a78 a78Var = c78Var.c;
        long g = this.a.g(a78Var.b(), this.g, this.c, zArr, j);
        c(this.c);
        this.e = false;
        int i2 = 0;
        while (true) {
            ar6[] ar6VarArr = this.c;
            if (i2 < ar6VarArr.length) {
                if (ar6VarArr[i2] != null) {
                    ju.g(c78Var.c(i2));
                    if (this.h[i2].getTrackType() != 6) {
                        this.e = true;
                    }
                } else {
                    if (a78Var.a(i2) == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ju.g(z2);
                }
                i2++;
            } else {
                return g;
            }
        }
    }

    public final void c(ar6[] ar6VarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.h;
            if (i < rendererCapabilitiesArr.length) {
                if (rendererCapabilitiesArr[i].getTrackType() == 6 && this.m.c(i)) {
                    ar6VarArr[i] = new u22();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void d(long j) {
        ju.g(r());
        this.a.continueLoading(y(j));
    }

    public final void f() {
        if (!r()) {
            return;
        }
        int i = 0;
        while (true) {
            c78 c78Var = this.m;
            if (i < c78Var.a) {
                boolean c = c78Var.c(i);
                com.google.android.exoplayer2.trackselection.c a = this.m.c.a(i);
                if (c && a != null) {
                    a.disable();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void g(ar6[] ar6VarArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.h;
            if (i < rendererCapabilitiesArr.length) {
                if (rendererCapabilitiesArr[i].getTrackType() == 6) {
                    ar6VarArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void h() {
        if (!r()) {
            return;
        }
        int i = 0;
        while (true) {
            c78 c78Var = this.m;
            if (i < c78Var.a) {
                boolean c = c78Var.c(i);
                com.google.android.exoplayer2.trackselection.c a = this.m.c.a(i);
                if (c && a != null) {
                    a.enable();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public long i() {
        long j;
        if (!this.d) {
            return this.f.b;
        }
        if (this.e) {
            j = this.a.getBufferedPositionUs();
        } else {
            j = Long.MIN_VALUE;
        }
        if (j == Long.MIN_VALUE) {
            return this.f.e;
        }
        return j;
    }

    public pn4 j() {
        return this.k;
    }

    public long k() {
        if (!this.d) {
            return 0L;
        }
        return this.a.getNextLoadPositionUs();
    }

    public long l() {
        return this.n;
    }

    public long m() {
        return this.f.b + this.n;
    }

    public TrackGroupArray n() {
        return this.l;
    }

    public c78 o() {
        return this.m;
    }

    public void p(float f, com.google.android.exoplayer2.k kVar) {
        this.d = true;
        this.l = this.a.getTrackGroups();
        long a = a(v(f, kVar), this.f.b, false);
        long j = this.n;
        qn4 qn4Var = this.f;
        this.n = j + (qn4Var.b - a);
        this.f = qn4Var.b(a);
    }

    public boolean q() {
        if (this.d && (!this.e || this.a.getBufferedPositionUs() == Long.MIN_VALUE)) {
            return true;
        }
        return false;
    }

    public final boolean r() {
        if (this.k == null) {
            return true;
        }
        return false;
    }

    public void s(long j) {
        ju.g(r());
        if (this.d) {
            this.a.reevaluateBuffer(y(j));
        }
    }

    public void t() {
        f();
        u(this.f.d, this.j, this.a);
    }

    public c78 v(float f, com.google.android.exoplayer2.k kVar) {
        com.google.android.exoplayer2.trackselection.c[] b;
        c78 e = this.i.e(this.h, n(), this.f.a, kVar);
        for (com.google.android.exoplayer2.trackselection.c cVar : e.c.b()) {
            if (cVar != null) {
                cVar.onPlaybackSpeed(f);
            }
        }
        return e;
    }

    public void w(pn4 pn4Var) {
        if (pn4Var == this.k) {
            return;
        }
        f();
        this.k = pn4Var;
        h();
    }

    public void x(long j) {
        this.n = j;
    }

    public long y(long j) {
        return j - l();
    }

    public long z(long j) {
        return j + l();
    }
}
