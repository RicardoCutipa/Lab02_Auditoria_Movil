package com.google.android.exoplayer2;

import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
import o.c78;
/* loaded from: classes2.dex */
public final class h {
    public static final g.a n = new g.a(new Object());
    public final k a;
    public final g.a b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;
    public final TrackGroupArray h;
    public final c78 i;
    public final g.a j;
    public volatile long k;
    public volatile long l;
    public volatile long m;

    public h(k kVar, g.a aVar, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, TrackGroupArray trackGroupArray, c78 c78Var, g.a aVar2, long j3, long j4, long j5) {
        this.a = kVar;
        this.b = aVar;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = trackGroupArray;
        this.i = c78Var;
        this.j = aVar2;
        this.k = j3;
        this.l = j4;
        this.m = j5;
    }

    public static h h(long j, c78 c78Var) {
        k kVar = k.a;
        g.a aVar = n;
        return new h(kVar, aVar, j, com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET, 1, null, false, TrackGroupArray.d, c78Var, aVar, j, 0L, j);
    }

    public h a(boolean z) {
        return new h(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public h b(g.a aVar) {
        return new h(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, aVar, this.k, this.l, this.m);
    }

    public h c(g.a aVar, long j, long j2, long j3) {
        long j4;
        k kVar = this.a;
        if (aVar.b()) {
            j4 = j2;
        } else {
            j4 = -9223372036854775807L;
        }
        return new h(kVar, aVar, j, j4, this.e, this.f, this.g, this.h, this.i, this.j, this.k, j3, j);
    }

    public h d(ExoPlaybackException exoPlaybackException) {
        return new h(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public h e(int i) {
        return new h(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public h f(k kVar) {
        return new h(kVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public h g(TrackGroupArray trackGroupArray, c78 c78Var) {
        return new h(this.a, this.b, this.c, this.d, this.e, this.f, this.g, trackGroupArray, c78Var, this.j, this.k, this.l, this.m);
    }

    public g.a i(boolean z, k.c cVar, k.b bVar) {
        long j;
        if (this.a.q()) {
            return n;
        }
        int a = this.a.a(z);
        int i = this.a.n(a, cVar).i;
        int b = this.a.b(this.b.a);
        if (b != -1 && a == this.a.f(b, bVar).c) {
            j = this.b.d;
        } else {
            j = -1;
        }
        return new g.a(this.a.m(i), j);
    }
}
