package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
final class cb {
    private static final lo n = new lo(new Object());
    public final cq a;
    public final Object b;
    public final lo c;
    public final long d;
    public final long e;
    public final int f;
    public final boolean g;
    public final mz h;
    public final sb i;
    public final lo j;
    public volatile long k;
    public volatile long l;
    public volatile long m;

    public cb(cq cqVar, Object obj, lo loVar, long j, long j2, int i, boolean z, mz mzVar, sb sbVar, lo loVar2, long j3, long j4, long j5) {
        this.a = cqVar;
        this.b = obj;
        this.c = loVar;
        this.d = j;
        this.e = j2;
        this.f = i;
        this.g = z;
        this.h = mzVar;
        this.i = sbVar;
        this.j = loVar2;
        this.k = j3;
        this.l = j4;
        this.m = j5;
    }

    public static cb a(long j, sb sbVar) {
        cq cqVar = cq.a;
        lo loVar = n;
        return new cb(cqVar, null, loVar, j, C.TIME_UNSET, 1, false, mz.a, sbVar, loVar, j, 0L, j);
    }

    public final lo a(boolean z, ct ctVar) {
        if (this.a.a()) {
            return n;
        }
        cq cqVar = this.a;
        return new lo(this.a.a(cqVar.a(cqVar.c(), ctVar, false, 0L).b));
    }

    public final cb a(lo loVar, long j, long j2) {
        return new cb(this.a, this.b, loVar, j, loVar.a() ? j2 : -9223372036854775807L, this.f, this.g, this.h, this.i, loVar, j, 0L, j);
    }

    public final cb a(lo loVar, long j, long j2, long j3) {
        return new cb(this.a, this.b, loVar, j, loVar.a() ? j2 : -9223372036854775807L, this.f, this.g, this.h, this.i, this.j, this.k, j3, j);
    }

    public final cb a(mz mzVar, sb sbVar) {
        return new cb(this.a, this.b, this.c, this.d, this.e, this.f, this.g, mzVar, sbVar, this.j, this.k, this.l, this.m);
    }
}
