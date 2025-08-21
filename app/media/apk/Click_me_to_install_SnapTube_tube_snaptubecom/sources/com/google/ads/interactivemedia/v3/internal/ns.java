package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public abstract class ns extends ng {
    public final long k;

    public ns(sn snVar, sr srVar, bs bsVar, int i, Object obj, long j, long j2, long j3) {
        super(snVar, srVar, 1, bsVar, i, obj, j, j2);
        qi.a(bsVar);
        this.k = j3;
    }

    public long g() {
        long j = this.k;
        if (j == -1) {
            return -1L;
        }
        return j + 1;
    }

    public abstract boolean h();
}
