package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.f;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import o.c82;
import o.dg;
import o.dg1;
import o.e43;
import o.f43;
import o.fg1;
import o.g43;
import o.i43;
import o.jf1;
import o.ju;
import o.k43;
import o.mc7;
import o.nj2;
import o.nx1;
import o.r78;
import o.so4;
import o.t44;
import o.vz0;
/* loaded from: classes2.dex */
public final class HlsMediaSource extends com.google.android.exoplayer2.source.a implements HlsPlaylistTracker.c {
    public final f43 f;
    public final Uri g;
    public final e43 h;
    public final vz0 i;
    public final com.google.android.exoplayer2.drm.a j;
    public final t44 k;
    public final boolean l;
    public final int m;
    public final boolean n;

    /* renamed from: o  reason: collision with root package name */
    public final HlsPlaylistTracker f207o;
    public final Object p;
    public r78 q;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface MetadataType {
    }

    /* loaded from: classes2.dex */
    public static final class b implements so4 {
        public final e43 a;
        public f43 b;
        public k43 c;
        public List d;
        public HlsPlaylistTracker.a e;
        public vz0 f;
        public com.google.android.exoplayer2.drm.a g;
        public t44 h;
        public boolean i;
        public int j;
        public boolean k;
        public boolean l;
        public Object m;

        public b(a.InterfaceC0227a interfaceC0227a) {
            this(new dg1(interfaceC0227a));
        }

        @Override // o.so4
        /* renamed from: c */
        public HlsMediaSource createMediaSource(Uri uri) {
            this.l = true;
            List list = this.d;
            if (list != null) {
                this.c = new nj2(this.c, list);
            }
            e43 e43Var = this.a;
            f43 f43Var = this.b;
            vz0 vz0Var = this.f;
            com.google.android.exoplayer2.drm.a aVar = this.g;
            t44 t44Var = this.h;
            return new HlsMediaSource(uri, e43Var, f43Var, vz0Var, aVar, t44Var, this.e.a(e43Var, t44Var, this.c), this.i, this.j, this.k, this.m);
        }

        @Override // o.so4
        /* renamed from: d */
        public b b(com.google.android.exoplayer2.drm.a aVar) {
            ju.g(!this.l);
            if (aVar == null) {
                aVar = nx1.d();
            }
            this.g = aVar;
            return this;
        }

        @Override // o.so4
        /* renamed from: e */
        public b a(List list) {
            ju.g(!this.l);
            this.d = list;
            return this;
        }

        @Override // o.so4
        public int[] getSupportedTypes() {
            return new int[]{2};
        }

        public b(e43 e43Var) {
            this.a = (e43) ju.e(e43Var);
            this.c = new fg1();
            this.e = com.google.android.exoplayer2.source.hls.playlist.a.q;
            this.b = f43.a;
            this.g = nx1.d();
            this.h = new f();
            this.f = new jf1();
            this.j = 1;
        }
    }

    static {
        c82.a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.c
    public void c(HlsMediaPlaylist hlsMediaPlaylist) {
        long j;
        long j2;
        long j3;
        mc7 mc7Var;
        long j4;
        long j5;
        if (hlsMediaPlaylist.m) {
            j = C.b(hlsMediaPlaylist.f);
        } else {
            j = -9223372036854775807L;
        }
        int i = hlsMediaPlaylist.d;
        if (i != 2 && i != 1) {
            j2 = -9223372036854775807L;
        } else {
            j2 = j;
        }
        long j6 = hlsMediaPlaylist.e;
        g43 g43Var = new g43((com.google.android.exoplayer2.source.hls.playlist.b) ju.e(this.f207o.f()), hlsMediaPlaylist);
        if (this.f207o.k()) {
            long d = hlsMediaPlaylist.f - this.f207o.d();
            if (hlsMediaPlaylist.l) {
                j4 = d + hlsMediaPlaylist.p;
            } else {
                j4 = -9223372036854775807L;
            }
            List list = hlsMediaPlaylist.f208o;
            if (j6 == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                if (!list.isEmpty()) {
                    int max = Math.max(0, list.size() - 3);
                    long j7 = hlsMediaPlaylist.p - (hlsMediaPlaylist.k * 2);
                    while (max > 0 && ((HlsMediaPlaylist.a) list.get(max)).f > j7) {
                        max--;
                    }
                    j5 = ((HlsMediaPlaylist.a) list.get(max)).f;
                } else {
                    j5 = 0;
                }
            } else {
                j5 = j6;
            }
            mc7Var = new mc7(j2, j, j4, hlsMediaPlaylist.p, d, j5, true, !hlsMediaPlaylist.l, true, g43Var, this.p);
        } else {
            if (j6 == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                j3 = 0;
            } else {
                j3 = j6;
            }
            long j8 = hlsMediaPlaylist.p;
            mc7Var = new mc7(j2, j, j8, j8, 0L, j3, true, false, false, g43Var, this.p);
        }
        u(mc7Var);
    }

    @Override // com.google.android.exoplayer2.source.g
    public void g(com.google.android.exoplayer2.source.f fVar) {
        ((i43) fVar).r();
    }

    @Override // com.google.android.exoplayer2.source.g
    public com.google.android.exoplayer2.source.f l(g.a aVar, dg dgVar, long j) {
        return new i43(this.f, this.f207o, this.h, this.q, this.j, this.k, o(aVar), dgVar, this.i, this.l, this.m, this.n);
    }

    @Override // com.google.android.exoplayer2.source.g
    public void maybeThrowSourceInfoRefreshError() {
        this.f207o.m();
    }

    @Override // com.google.android.exoplayer2.source.a
    public void t(r78 r78Var) {
        this.q = r78Var;
        this.j.prepare();
        this.f207o.l(this.g, o(null), this);
    }

    @Override // com.google.android.exoplayer2.source.a
    public void v() {
        this.f207o.stop();
        this.j.release();
    }

    public HlsMediaSource(Uri uri, e43 e43Var, f43 f43Var, vz0 vz0Var, com.google.android.exoplayer2.drm.a aVar, t44 t44Var, HlsPlaylistTracker hlsPlaylistTracker, boolean z, int i, boolean z2, Object obj) {
        this.g = uri;
        this.h = e43Var;
        this.f = f43Var;
        this.i = vz0Var;
        this.j = aVar;
        this.k = t44Var;
        this.f207o = hlsPlaylistTracker;
        this.l = z;
        this.m = i;
        this.n = z2;
        this.p = obj;
    }
}
