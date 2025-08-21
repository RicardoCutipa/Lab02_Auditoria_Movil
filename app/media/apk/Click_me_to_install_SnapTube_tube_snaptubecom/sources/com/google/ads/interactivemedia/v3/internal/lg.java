package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class lg implements mu {
    private final mu[] a;

    public lg(mu[] muVarArr) {
        this.a = muVarArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final void a(long j) {
        for (mu muVar : this.a) {
            muVar.a(j);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final boolean c(long j) {
        mu[] muVarArr;
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long e = e();
            if (e == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (mu muVar : this.a) {
                long e2 = muVar.e();
                if (e2 != Long.MIN_VALUE && e2 <= j) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (e2 == e || z2) {
                    z |= muVar.c(j);
                }
            }
            z3 |= z;
        } while (z);
        return z3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final long d() {
        long j = Long.MAX_VALUE;
        for (mu muVar : this.a) {
            long d = muVar.d();
            if (d != Long.MIN_VALUE) {
                j = Math.min(j, d);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final long e() {
        long j = Long.MAX_VALUE;
        for (mu muVar : this.a) {
            long e = muVar.e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }
}
