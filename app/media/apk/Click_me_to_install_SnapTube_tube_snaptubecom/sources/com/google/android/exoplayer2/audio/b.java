package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;
import o.bx;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public final class b {
    public long A;
    public boolean B;
    public long C;
    public long D;
    public final a a;
    public final long[] b;
    public AudioTrack c;
    public int d;
    public int e;
    public bx f;
    public int g;
    public boolean h;
    public long i;
    public long j;
    public long k;
    public Method l;
    public long m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f180o;
    public long p;
    public long q;
    public long r;
    public long s;
    public int t;
    public int u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    /* loaded from: classes2.dex */
    public interface a {
        void onInvalidLatency(long j);

        void onPositionFramesMismatch(long j, long j2, long j3, long j4);

        void onSystemTimeUsMismatch(long j, long j2, long j3, long j4);

        void onUnderrun(int i, long j);
    }

    public b(a aVar) {
        this.a = (a) ju.e(aVar);
        if (ni8.a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.b = new long[10];
    }

    public static boolean o(int i) {
        if (ni8.a < 23 && (i == 5 || i == 6)) {
            return true;
        }
        return false;
    }

    public final boolean a() {
        if (this.h && ((AudioTrack) ju.e(this.c)).getPlayState() == 2 && e() == 0) {
            return true;
        }
        return false;
    }

    public final long b(long j) {
        return (j * 1000000) / this.g;
    }

    public int c(long j) {
        return this.e - ((int) (j - (e() * this.d)));
    }

    public long d(boolean z) {
        long j;
        if (((AudioTrack) ju.e(this.c)).getPlayState() == 3) {
            m();
        }
        long nanoTime = System.nanoTime() / 1000;
        bx bxVar = (bx) ju.e(this.f);
        boolean d = bxVar.d();
        if (d) {
            j = b(bxVar.b()) + (nanoTime - bxVar.c());
        } else {
            if (this.u == 0) {
                j = f();
            } else {
                j = this.j + nanoTime;
            }
            if (!z) {
                j = Math.max(0L, j - this.m);
            }
        }
        if (this.B != d) {
            this.D = this.A;
            this.C = this.z;
        }
        long j2 = nanoTime - this.D;
        if (j2 < 1000000) {
            long j3 = this.C + j2;
            long j4 = (j2 * 1000) / 1000000;
            j = ((j * j4) + ((1000 - j4) * j3)) / 1000;
        }
        this.A = nanoTime;
        this.z = j;
        this.B = d;
        return j;
    }

    public final long e() {
        AudioTrack audioTrack = (AudioTrack) ju.e(this.c);
        if (this.v != C.TIME_UNSET) {
            return Math.min(this.y, this.x + ((((SystemClock.elapsedRealtime() * 1000) - this.v) * this.g) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
        if (this.h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.s = this.q;
            }
            playbackHeadPosition += this.s;
        }
        if (ni8.a <= 29) {
            if (playbackHeadPosition == 0 && this.q > 0 && playState == 3) {
                if (this.w == C.TIME_UNSET) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.q;
            }
            this.w = C.TIME_UNSET;
        }
        if (this.q > playbackHeadPosition) {
            this.r++;
        }
        this.q = playbackHeadPosition;
        return playbackHeadPosition + (this.r << 32);
    }

    public final long f() {
        return b(e());
    }

    public void g(long j) {
        this.x = e();
        this.v = SystemClock.elapsedRealtime() * 1000;
        this.y = j;
    }

    public boolean h(long j) {
        if (j <= e() && !a()) {
            return false;
        }
        return true;
    }

    public boolean i() {
        if (((AudioTrack) ju.e(this.c)).getPlayState() == 3) {
            return true;
        }
        return false;
    }

    public boolean j(long j) {
        if (this.w != C.TIME_UNSET && j > 0 && SystemClock.elapsedRealtime() - this.w >= 200) {
            return true;
        }
        return false;
    }

    public boolean k(long j) {
        a aVar;
        int playState = ((AudioTrack) ju.e(this.c)).getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.n = false;
                return false;
            } else if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z = this.n;
        boolean h = h(j);
        this.n = h;
        if (z && !h && playState != 1 && (aVar = this.a) != null) {
            aVar.onUnderrun(this.e, com.google.android.exoplayer2.C.b(this.i));
        }
        return true;
    }

    public final void l(long j, long j2) {
        bx bxVar = (bx) ju.e(this.f);
        if (!bxVar.e(j)) {
            return;
        }
        long c = bxVar.c();
        long b = bxVar.b();
        if (Math.abs(c - j) > 5000000) {
            this.a.onSystemTimeUsMismatch(b, c, j, j2);
            bxVar.f();
        } else if (Math.abs(b(b) - j2) > 5000000) {
            this.a.onPositionFramesMismatch(b, c, j, j2);
            bxVar.f();
        } else {
            bxVar.a();
        }
    }

    public final void m() {
        long f = f();
        if (f == 0) {
            return;
        }
        long nanoTime = System.nanoTime() / 1000;
        if (nanoTime - this.k >= 30000) {
            long[] jArr = this.b;
            int i = this.t;
            jArr[i] = f - nanoTime;
            this.t = (i + 1) % 10;
            int i2 = this.u;
            if (i2 < 10) {
                this.u = i2 + 1;
            }
            this.k = nanoTime;
            this.j = 0L;
            int i3 = 0;
            while (true) {
                int i4 = this.u;
                if (i3 >= i4) {
                    break;
                }
                this.j += this.b[i3] / i4;
                i3++;
            }
        }
        if (this.h) {
            return;
        }
        l(nanoTime, f);
        n(nanoTime);
    }

    public final void n(long j) {
        Method method;
        if (this.f180o && (method = this.l) != null && j - this.p >= 500000) {
            try {
                long intValue = (((Integer) ni8.j((Integer) method.invoke(ju.e(this.c), null))).intValue() * 1000) - this.i;
                this.m = intValue;
                long max = Math.max(intValue, 0L);
                this.m = max;
                if (max > 5000000) {
                    this.a.onInvalidLatency(max);
                    this.m = 0L;
                }
            } catch (Exception unused) {
                this.l = null;
            }
            this.p = j;
        }
    }

    public boolean p() {
        r();
        if (this.v == C.TIME_UNSET) {
            ((bx) ju.e(this.f)).g();
            return true;
        }
        return false;
    }

    public void q() {
        r();
        this.c = null;
        this.f = null;
    }

    public final void r() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
        this.A = 0L;
        this.D = 0L;
    }

    public void s(AudioTrack audioTrack, int i, int i2, int i3) {
        long j;
        this.c = audioTrack;
        this.d = i2;
        this.e = i3;
        this.f = new bx(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = o(i);
        boolean l0 = ni8.l0(i);
        this.f180o = l0;
        if (l0) {
            j = b(i3 / i2);
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = C.TIME_UNSET;
        this.w = C.TIME_UNSET;
        this.p = 0L;
        this.m = 0L;
    }

    public void t() {
        ((bx) ju.e(this.f)).g();
    }
}
