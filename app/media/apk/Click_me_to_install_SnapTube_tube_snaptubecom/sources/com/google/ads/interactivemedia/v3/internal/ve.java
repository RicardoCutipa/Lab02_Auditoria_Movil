package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class ve {
    private long a;
    private long b;
    private volatile long c = C.TIME_UNSET;

    public ve(long j) {
        a(j);
    }

    public final synchronized void a(long j) {
        qi.c(this.c == C.TIME_UNSET);
        this.a = j;
    }

    public final long b() {
        if (this.c != C.TIME_UNSET) {
            return this.c + this.b;
        }
        long j = this.a;
        return j != Long.MAX_VALUE ? j : C.TIME_UNSET;
    }

    public final long c() {
        if (this.a == Long.MAX_VALUE) {
            return 0L;
        }
        return this.c == C.TIME_UNSET ? C.TIME_UNSET : this.b;
    }

    public final void d() {
        this.c = C.TIME_UNSET;
    }

    public final synchronized void e() throws InterruptedException {
        while (this.c == C.TIME_UNSET) {
            wait();
        }
    }

    public static long d(long j) {
        return (j * 1000000) / 90000;
    }

    public final long c(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.c != C.TIME_UNSET) {
            this.c = j;
        } else {
            long j2 = this.a;
            if (j2 != Long.MAX_VALUE) {
                this.b = j2 - j;
            }
            synchronized (this) {
                this.c = j;
                notifyAll();
            }
        }
        return j + this.b;
    }

    public static long e(long j) {
        return (j * 90000) / 1000000;
    }

    public final long a() {
        return this.a;
    }

    public final long b(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.c != C.TIME_UNSET) {
            long e = e(this.c);
            long j2 = (4294967296L + e) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - e) < Math.abs(j - e)) {
                j = j3;
            }
        }
        return c(d(j));
    }
}
