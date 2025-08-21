package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class o38 {
    public long a;
    public long b;
    public volatile long c = C.TIME_UNSET;

    public o38(long j) {
        h(j);
    }

    public static long f(long j) {
        return (j * 1000000) / 90000;
    }

    public static long i(long j) {
        return (j * 90000) / 1000000;
    }

    public long a(long j) {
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

    public long b(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.c != C.TIME_UNSET) {
            long i = i(this.c);
            long j2 = (4294967296L + i) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - i) < Math.abs(j - i)) {
                j = j3;
            }
        }
        return a(f(j));
    }

    public long c() {
        return this.a;
    }

    public long d() {
        if (this.c != C.TIME_UNSET) {
            return this.b + this.c;
        }
        long j = this.a;
        if (j == Long.MAX_VALUE) {
            return C.TIME_UNSET;
        }
        return j;
    }

    public long e() {
        if (this.a == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.c == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        return this.b;
    }

    public void g() {
        this.c = C.TIME_UNSET;
    }

    public synchronized void h(long j) {
        boolean z;
        if (this.c == C.TIME_UNSET) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.a = j;
    }

    public synchronized void j() {
        while (this.c == C.TIME_UNSET) {
            wait();
        }
    }
}
