package o;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.h;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o.em7;
import o.fi1;
import o.h54;
/* loaded from: classes2.dex */
public final class hm7 extends com.google.android.exoplayer2.source.a implements Loader.b {
    public final boolean f;
    public final Uri g;
    public final a.InterfaceC0227a h;
    public final em7.a i;
    public final vz0 j;
    public final com.google.android.exoplayer2.drm.a k;
    public final t44 l;
    public final long m;
    public final h.a n;

    /* renamed from: o  reason: collision with root package name */
    public final h.a f574o;
    public final ArrayList p;
    public final Object q;
    public com.google.android.exoplayer2.upstream.a r;
    public Loader s;
    public h54 t;
    public r78 u;
    public long v;
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.a w;
    public Handler x;

    /* loaded from: classes2.dex */
    public static final class b implements so4 {
        public final em7.a a;
        public final a.InterfaceC0227a b;
        public h.a c;
        public List d;
        public vz0 e;
        public com.google.android.exoplayer2.drm.a f;
        public t44 g;
        public long h;
        public boolean i;
        public Object j;

        public b(a.InterfaceC0227a interfaceC0227a) {
            this(new fi1.a(interfaceC0227a), interfaceC0227a);
        }

        @Override // o.so4
        /* renamed from: c */
        public hm7 createMediaSource(Uri uri) {
            this.i = true;
            if (this.c == null) {
                this.c = new SsManifestParser();
            }
            List list = this.d;
            if (list != null) {
                this.c = new FilteringManifestParser(this.c, list);
            }
            return new hm7(null, (Uri) ju.e(uri), this.b, this.c, this.a, this.e, this.f, this.g, this.h, this.j);
        }

        @Override // o.so4
        /* renamed from: d */
        public b b(com.google.android.exoplayer2.drm.a aVar) {
            ju.g(!this.i);
            if (aVar == null) {
                aVar = nx1.d();
            }
            this.f = aVar;
            return this;
        }

        @Override // o.so4
        /* renamed from: e */
        public b a(List list) {
            ju.g(!this.i);
            this.d = list;
            return this;
        }

        @Override // o.so4
        public int[] getSupportedTypes() {
            return new int[]{1};
        }

        public b(em7.a aVar, a.InterfaceC0227a interfaceC0227a) {
            this.a = (em7.a) ju.e(aVar);
            this.b = interfaceC0227a;
            this.f = nx1.d();
            this.g = new com.google.android.exoplayer2.upstream.f();
            this.h = 30000L;
            this.e = new jf1();
        }
    }

    static {
        c82.a("goog.exo.smoothstreaming");
    }

    public final void A() {
        a.b[] bVarArr;
        long j;
        mc7 mc7Var;
        long j2;
        for (int i = 0; i < this.p.size(); i++) {
            ((fm7) this.p.get(i)).m(this.w);
        }
        long j3 = Long.MIN_VALUE;
        long j4 = Long.MAX_VALUE;
        for (a.b bVar : this.w.f) {
            if (bVar.k > 0) {
                j4 = Math.min(j4, bVar.e(0));
                j3 = Math.max(j3, bVar.e(bVar.k - 1) + bVar.c(bVar.k - 1));
            }
        }
        if (j4 == Long.MAX_VALUE) {
            if (this.w.d) {
                j2 = -9223372036854775807L;
            } else {
                j2 = 0;
            }
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.w;
            boolean z = aVar.d;
            mc7Var = new mc7(j2, 0L, 0L, 0L, true, z, z, aVar, this.q);
        } else {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar2 = this.w;
            if (aVar2.d) {
                long j5 = aVar2.h;
                if (j5 != C.TIME_UNSET && j5 > 0) {
                    j4 = Math.max(j4, j3 - j5);
                }
                long j6 = j4;
                long j7 = j3 - j6;
                long a2 = j7 - com.google.android.exoplayer2.C.a(this.m);
                if (a2 < 5000000) {
                    a2 = Math.min(5000000L, j7 / 2);
                }
                mc7Var = new mc7(C.TIME_UNSET, j7, j6, a2, true, true, true, this.w, this.q);
            } else {
                long j8 = aVar2.g;
                if (j8 != C.TIME_UNSET) {
                    j = j8;
                } else {
                    j = j3 - j4;
                }
                mc7Var = new mc7(j4 + j, j, j4, 0L, true, false, false, this.w, this.q);
            }
        }
        u(mc7Var);
    }

    public final void B() {
        if (!this.w.d) {
            return;
        }
        this.x.postDelayed(new Runnable() { // from class: o.gm7
            @Override // java.lang.Runnable
            public final void run() {
                hm7.this.C();
            }
        }, Math.max(0L, (this.v + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) - SystemClock.elapsedRealtime()));
    }

    public final void C() {
        if (this.s.h()) {
            return;
        }
        com.google.android.exoplayer2.upstream.h hVar = new com.google.android.exoplayer2.upstream.h(this.r, this.g, 4, this.f574o);
        this.n.H(hVar.a, hVar.b, this.s.m(hVar, this, this.l.b(hVar.b)));
    }

    @Override // com.google.android.exoplayer2.source.g
    public void g(com.google.android.exoplayer2.source.f fVar) {
        ((fm7) fVar).l();
        this.p.remove(fVar);
    }

    @Override // com.google.android.exoplayer2.source.g
    public com.google.android.exoplayer2.source.f l(g.a aVar, dg dgVar, long j) {
        fm7 fm7Var = new fm7(this.w, this.i, this.u, this.j, this.k, this.l, o(aVar), this.t, dgVar);
        this.p.add(fm7Var);
        return fm7Var;
    }

    @Override // com.google.android.exoplayer2.source.g
    public void maybeThrowSourceInfoRefreshError() {
        this.t.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.a
    public void t(r78 r78Var) {
        this.u = r78Var;
        this.k.prepare();
        if (this.f) {
            this.t = new h54.a();
            A();
            return;
        }
        this.r = this.h.createDataSource();
        Loader loader = new Loader("Loader:Manifest");
        this.s = loader;
        this.t = loader;
        this.x = new Handler();
        C();
    }

    @Override // com.google.android.exoplayer2.source.a
    public void v() {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar;
        if (this.f) {
            aVar = this.w;
        } else {
            aVar = null;
        }
        this.w = aVar;
        this.r = null;
        this.v = 0L;
        Loader loader = this.s;
        if (loader != null) {
            loader.k();
            this.s = null;
        }
        Handler handler = this.x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.x = null;
        }
        this.k.release();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: x */
    public void b(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, boolean z) {
        this.n.y(hVar.a, hVar.d(), hVar.b(), hVar.b, j, j2, hVar.a());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: y */
    public void e(com.google.android.exoplayer2.upstream.h hVar, long j, long j2) {
        this.n.B(hVar.a, hVar.d(), hVar.b(), hVar.b, j, j2, hVar.a());
        this.w = (com.google.android.exoplayer2.source.smoothstreaming.manifest.a) hVar.c();
        this.v = j - j2;
        A();
        B();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: z */
    public Loader.c i(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, IOException iOException, int i) {
        Loader.c g;
        long c = this.l.c(4, j2, iOException, i);
        if (c == C.TIME_UNSET) {
            g = Loader.g;
        } else {
            g = Loader.g(false, c);
        }
        this.n.E(hVar.a, hVar.d(), hVar.b(), hVar.b, j, j2, hVar.a(), iOException, !g.c());
        return g;
    }

    public hm7(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, Uri uri, a.InterfaceC0227a interfaceC0227a, h.a aVar2, em7.a aVar3, vz0 vz0Var, com.google.android.exoplayer2.drm.a aVar4, t44 t44Var, long j, Object obj) {
        ju.g(aVar == null || !aVar.d);
        this.w = aVar;
        this.g = uri == null ? null : ni8.z(uri);
        this.h = interfaceC0227a;
        this.f574o = aVar2;
        this.i = aVar3;
        this.j = vz0Var;
        this.k = aVar4;
        this.l = t44Var;
        this.m = j;
        this.n = o(null);
        this.q = obj;
        this.f = aVar != null;
        this.p = new ArrayList();
    }
}
