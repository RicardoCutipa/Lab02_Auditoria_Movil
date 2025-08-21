package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import o.e43;
import o.j43;
import o.ju;
import o.k43;
import o.t44;
/* loaded from: classes2.dex */
public final class a implements HlsPlaylistTracker, Loader.b {
    public static final HlsPlaylistTracker.a q = new HlsPlaylistTracker.a() { // from class: o.gg1
        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
        public final HlsPlaylistTracker a(e43 e43Var, t44 t44Var, k43 k43Var) {
            return new com.google.android.exoplayer2.source.hls.playlist.a(e43Var, t44Var, k43Var);
        }
    };
    public final e43 a;
    public final k43 b;
    public final t44 c;
    public final HashMap d;
    public final List e;
    public final double f;
    public h.a g;
    public h.a h;
    public Loader i;
    public Handler j;
    public HlsPlaylistTracker.c k;
    public b l;
    public Uri m;
    public HlsMediaPlaylist n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f209o;
    public long p;

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class RunnableC0220a implements Loader.b, Runnable {
        public final Uri a;
        public final Loader b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");
        public final com.google.android.exoplayer2.upstream.h c;
        public HlsMediaPlaylist d;
        public long e;
        public long f;
        public long g;
        public long h;
        public boolean i;
        public IOException j;

        public RunnableC0220a(Uri uri) {
            this.a = uri;
            this.c = new com.google.android.exoplayer2.upstream.h(a.this.a.a(4), uri, 4, a.this.g);
        }

        public final boolean f(long j) {
            this.h = SystemClock.elapsedRealtime() + j;
            if (this.a.equals(a.this.m) && !a.this.F()) {
                return true;
            }
            return false;
        }

        public HlsMediaPlaylist g() {
            return this.d;
        }

        public boolean h() {
            int i;
            if (this.d == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, C.b(this.d.p));
            HlsMediaPlaylist hlsMediaPlaylist = this.d;
            if (!hlsMediaPlaylist.l && (i = hlsMediaPlaylist.d) != 2 && i != 1 && this.e + max <= elapsedRealtime) {
                return false;
            }
            return true;
        }

        public void j() {
            this.h = 0L;
            if (!this.i && !this.b.i() && !this.b.h()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.g) {
                    this.i = true;
                    a.this.j.postDelayed(this, this.g - elapsedRealtime);
                    return;
                }
                k();
            }
        }

        public final void k() {
            long m = this.b.m(this.c, this, a.this.c.b(this.c.b));
            h.a aVar = a.this.h;
            com.google.android.exoplayer2.upstream.h hVar = this.c;
            aVar.H(hVar.a, hVar.b, m);
        }

        public void l() {
            this.b.maybeThrowError();
            IOException iOException = this.j;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: m */
        public void b(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, boolean z) {
            a.this.h.y(hVar.a, hVar.d(), hVar.b(), 4, j, j2, hVar.a());
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: n */
        public void e(com.google.android.exoplayer2.upstream.h hVar, long j, long j2) {
            j43 j43Var = (j43) hVar.c();
            if (j43Var instanceof HlsMediaPlaylist) {
                p((HlsMediaPlaylist) j43Var, j2);
                a.this.h.B(hVar.a, hVar.d(), hVar.b(), 4, j, j2, hVar.a());
                return;
            }
            this.j = new ParserException("Loaded playlist has unexpected type.");
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: o */
        public Loader.c i(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, IOException iOException, int i) {
            boolean z;
            boolean z2;
            Loader.c cVar;
            long a = a.this.c.a(hVar.b, j2, iOException, i);
            if (a != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                z = true;
            } else {
                z = false;
            }
            if (!a.this.H(this.a, a) && z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z) {
                z2 |= f(a);
            }
            if (z2) {
                long c = a.this.c.c(hVar.b, j2, iOException, i);
                if (c != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                    cVar = Loader.g(false, c);
                } else {
                    cVar = Loader.g;
                }
            } else {
                cVar = Loader.f;
            }
            a.this.h.E(hVar.a, hVar.d(), hVar.b(), 4, j, j2, hVar.a(), iOException, !cVar.c());
            return cVar;
        }

        public final void p(HlsMediaPlaylist hlsMediaPlaylist, long j) {
            long j2;
            HlsMediaPlaylist hlsMediaPlaylist2 = this.d;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.e = elapsedRealtime;
            HlsMediaPlaylist B = a.this.B(hlsMediaPlaylist2, hlsMediaPlaylist);
            this.d = B;
            if (B != hlsMediaPlaylist2) {
                this.j = null;
                this.f = elapsedRealtime;
                a.this.L(this.a, B);
            } else if (!B.l) {
                HlsMediaPlaylist hlsMediaPlaylist3 = this.d;
                if (hlsMediaPlaylist.i + hlsMediaPlaylist.f208o.size() < hlsMediaPlaylist3.i) {
                    this.j = new HlsPlaylistTracker.PlaylistResetException(this.a);
                    a.this.H(this.a, com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET);
                } else if (elapsedRealtime - this.f > C.b(hlsMediaPlaylist3.k) * a.this.f) {
                    this.j = new HlsPlaylistTracker.PlaylistStuckException(this.a);
                    long a = a.this.c.a(4, j, this.j, 1);
                    a.this.H(this.a, a);
                    if (a != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                        f(a);
                    }
                }
            }
            HlsMediaPlaylist hlsMediaPlaylist4 = this.d;
            if (hlsMediaPlaylist4 != hlsMediaPlaylist2) {
                j2 = hlsMediaPlaylist4.k;
            } else {
                j2 = hlsMediaPlaylist4.k / 2;
            }
            this.g = elapsedRealtime + C.b(j2);
            if (this.a.equals(a.this.m) && !this.d.l) {
                j();
            }
        }

        public void q() {
            this.b.k();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i = false;
            k();
        }
    }

    public a(e43 e43Var, t44 t44Var, k43 k43Var) {
        this(e43Var, t44Var, k43Var, 3.5d);
    }

    public static HlsMediaPlaylist.a A(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i = (int) (hlsMediaPlaylist2.i - hlsMediaPlaylist.i);
        List list = hlsMediaPlaylist.f208o;
        if (i < list.size()) {
            return (HlsMediaPlaylist.a) list.get(i);
        }
        return null;
    }

    public final HlsMediaPlaylist B(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (!hlsMediaPlaylist2.e(hlsMediaPlaylist)) {
            if (hlsMediaPlaylist2.l) {
                return hlsMediaPlaylist.c();
            }
            return hlsMediaPlaylist;
        }
        return hlsMediaPlaylist2.b(D(hlsMediaPlaylist, hlsMediaPlaylist2), C(hlsMediaPlaylist, hlsMediaPlaylist2));
    }

    public final int C(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i;
        if (hlsMediaPlaylist2.g) {
            return hlsMediaPlaylist2.h;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.n;
        if (hlsMediaPlaylist3 != null) {
            i = hlsMediaPlaylist3.h;
        } else {
            i = 0;
        }
        if (hlsMediaPlaylist == null) {
            return i;
        }
        HlsMediaPlaylist.a A = A(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (A != null) {
            return (hlsMediaPlaylist.h + A.e) - ((HlsMediaPlaylist.a) hlsMediaPlaylist2.f208o.get(0)).e;
        }
        return i;
    }

    public final long D(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        long j;
        if (hlsMediaPlaylist2.m) {
            return hlsMediaPlaylist2.f;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.n;
        if (hlsMediaPlaylist3 != null) {
            j = hlsMediaPlaylist3.f;
        } else {
            j = 0;
        }
        if (hlsMediaPlaylist == null) {
            return j;
        }
        int size = hlsMediaPlaylist.f208o.size();
        HlsMediaPlaylist.a A = A(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (A != null) {
            return hlsMediaPlaylist.f + A.f;
        }
        if (size == hlsMediaPlaylist2.i - hlsMediaPlaylist.i) {
            return hlsMediaPlaylist.d();
        }
        return j;
    }

    public final boolean E(Uri uri) {
        List list = this.l.e;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(((b.C0221b) list.get(i)).a)) {
                return true;
            }
        }
        return false;
    }

    public final boolean F() {
        List list = this.l.e;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            RunnableC0220a runnableC0220a = (RunnableC0220a) this.d.get(((b.C0221b) list.get(i)).a);
            if (elapsedRealtime > runnableC0220a.h) {
                this.m = runnableC0220a.a;
                runnableC0220a.j();
                return true;
            }
        }
        return false;
    }

    public final void G(Uri uri) {
        if (!uri.equals(this.m) && E(uri)) {
            HlsMediaPlaylist hlsMediaPlaylist = this.n;
            if (hlsMediaPlaylist == null || !hlsMediaPlaylist.l) {
                this.m = uri;
                ((RunnableC0220a) this.d.get(uri)).j();
            }
        }
    }

    public final boolean H(Uri uri, long j) {
        int size = this.e.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !((HlsPlaylistTracker.b) this.e.get(i)).c(uri, j);
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: I */
    public void b(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, boolean z) {
        this.h.y(hVar.a, hVar.d(), hVar.b(), 4, j, j2, hVar.a());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: J */
    public void e(com.google.android.exoplayer2.upstream.h hVar, long j, long j2) {
        b bVar;
        j43 j43Var = (j43) hVar.c();
        boolean z = j43Var instanceof HlsMediaPlaylist;
        if (z) {
            bVar = b.d(j43Var.a);
        } else {
            bVar = (b) j43Var;
        }
        this.l = bVar;
        this.g = this.b.b(bVar);
        this.m = ((b.C0221b) bVar.e.get(0)).a;
        z(bVar.d);
        RunnableC0220a runnableC0220a = (RunnableC0220a) this.d.get(this.m);
        if (z) {
            runnableC0220a.p((HlsMediaPlaylist) j43Var, j2);
        } else {
            runnableC0220a.j();
        }
        this.h.B(hVar.a, hVar.d(), hVar.b(), 4, j, j2, hVar.a());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: K */
    public Loader.c i(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, IOException iOException, int i) {
        boolean z;
        long c = this.c.c(hVar.b, j2, iOException, i);
        if (c == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            z = true;
        } else {
            z = false;
        }
        this.h.E(hVar.a, hVar.d(), hVar.b(), 4, j, j2, hVar.a(), iOException, z);
        if (z) {
            return Loader.g;
        }
        return Loader.g(false, c);
    }

    public final void L(Uri uri, HlsMediaPlaylist hlsMediaPlaylist) {
        if (uri.equals(this.m)) {
            if (this.n == null) {
                this.f209o = !hlsMediaPlaylist.l;
                this.p = hlsMediaPlaylist.f;
            }
            this.n = hlsMediaPlaylist;
            this.k.c(hlsMediaPlaylist);
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            ((HlsPlaylistTracker.b) this.e.get(i)).b();
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(HlsPlaylistTracker.b bVar) {
        this.e.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void c(Uri uri) {
        ((RunnableC0220a) this.d.get(uri)).l();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public long d() {
        return this.p;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public b f() {
        return this.l;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void g(Uri uri) {
        ((RunnableC0220a) this.d.get(uri)).j();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void h(HlsPlaylistTracker.b bVar) {
        this.e.add(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean j(Uri uri) {
        return ((RunnableC0220a) this.d.get(uri)).h();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean k() {
        return this.f209o;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void l(Uri uri, h.a aVar, HlsPlaylistTracker.c cVar) {
        boolean z;
        this.j = new Handler();
        this.h = aVar;
        this.k = cVar;
        com.google.android.exoplayer2.upstream.h hVar = new com.google.android.exoplayer2.upstream.h(this.a.a(4), uri, 4, this.b.a());
        if (this.i == null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.i = loader;
        aVar.H(hVar.a, hVar.b, loader.m(hVar, this, this.c.b(hVar.b)));
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void m() {
        Loader loader = this.i;
        if (loader != null) {
            loader.maybeThrowError();
        }
        Uri uri = this.m;
        if (uri != null) {
            c(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public HlsMediaPlaylist n(Uri uri, boolean z) {
        HlsMediaPlaylist g = ((RunnableC0220a) this.d.get(uri)).g();
        if (g != null && z) {
            G(uri);
        }
        return g;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.m = null;
        this.n = null;
        this.l = null;
        this.p = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        this.i.k();
        this.i = null;
        for (RunnableC0220a runnableC0220a : this.d.values()) {
            runnableC0220a.q();
        }
        this.j.removeCallbacksAndMessages(null);
        this.j = null;
        this.d.clear();
    }

    public final void z(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = (Uri) list.get(i);
            this.d.put(uri, new RunnableC0220a(uri));
        }
    }

    public a(e43 e43Var, t44 t44Var, k43 k43Var, double d) {
        this.a = e43Var;
        this.b = k43Var;
        this.c = t44Var;
        this.f = d;
        this.e = new ArrayList();
        this.d = new HashMap();
        this.p = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
    }
}
