package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class ga implements fy {
    private final long a;
    private final fz b;

    public ga(long j) {
        this(j, 0L);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final boolean a() {
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final long b() {
        return this.a;
    }

    public ga(long j, long j2) {
        this.a = j;
        this.b = new fz(j2 == 0 ? gb.a : new gb(0L, j2));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final fz a(long j) {
        return this.b;
    }
}
