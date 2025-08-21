package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class fi implements fy {
    private final fk a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;

    public fi(fk fkVar, long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = fkVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final boolean a() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final long b() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final fz a(long j) {
        return new fz(new gb(j, fj.a(this.a.a(j), this.c, this.d, this.e, this.f, this.g)));
    }

    public final long b(long j) {
        return this.a.a(j);
    }
}
