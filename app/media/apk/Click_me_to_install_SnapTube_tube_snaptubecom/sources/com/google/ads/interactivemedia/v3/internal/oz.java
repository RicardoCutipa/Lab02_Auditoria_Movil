package com.google.ads.interactivemedia.v3.internal;

import java.util.List;
/* loaded from: classes2.dex */
public final class oz extends oy implements ok {
    private final pc e;

    public oz(long j, bs bsVar, String str, pc pcVar, List<ou> list) {
        super(j, bsVar, str, pcVar, list, (byte) 0);
        this.e = pcVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public final long a(long j, long j2) {
        pc pcVar = this.e;
        long j3 = pcVar.d;
        long b = pcVar.b(j2);
        if (b == 0) {
            return j3;
        }
        if (pcVar.f == null) {
            long j4 = pcVar.d + (j / ((pcVar.e * 1000000) / pcVar.b));
            return j4 < j3 ? j3 : b == -1 ? j4 : Math.min(j4, (j3 + b) - 1);
        }
        long j5 = (b + j3) - 1;
        long j6 = j3;
        while (j6 <= j5) {
            long j7 = ((j5 - j6) / 2) + j6;
            int i = (pcVar.a(j7) > j ? 1 : (pcVar.a(j7) == j ? 0 : -1));
            if (i < 0) {
                j6 = j7 + 1;
            } else if (i <= 0) {
                return j7;
            } else {
                j5 = j7 - 1;
            }
        }
        return j6 == j3 ? j6 : j5;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public final ox b(long j) {
        return this.e.a(this, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public final long b_() {
        return this.e.d;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public final int c(long j) {
        return this.e.b(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.oy
    public final ox d() {
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.oy
    public final ok e() {
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.oy
    public final String f() {
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public final long b(long j, long j2) {
        pc pcVar = this.e;
        List<pf> list = pcVar.f;
        if (list != null) {
            return (list.get((int) (j - pcVar.d)).b * 1000000) / pcVar.b;
        }
        int b = pcVar.b(j2);
        if (b != -1 && j == (pcVar.d + b) - 1) {
            return j2 - pcVar.a(j);
        }
        return (pcVar.e * 1000000) / pcVar.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public final long a(long j) {
        return this.e.a(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public final boolean b() {
        return this.e.a();
    }
}
