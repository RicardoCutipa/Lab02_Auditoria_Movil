package com.google.ads.interactivemedia.v3.internal;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ea {
    private final eb a;
    private final long[] b;
    private AudioTrack c;
    private int d;
    private int e;
    private dy f;
    private int g;
    private boolean h;
    private long i;
    private long j;
    private long k;
    private Method l;
    private long m;
    private boolean n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f135o;
    private long p;
    private long q;
    private long r;
    private long s;
    private int t;
    private int u;
    private long v;
    private long w;
    private long x;
    private long y;

    public ea(eb ebVar) {
        this.a = (eb) qi.a(ebVar);
        if (vf.a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.b = new long[10];
    }

    private final void f(long j) {
        Method method;
        if (!this.f135o || (method = this.l) == null || j - this.p < 500000) {
            return;
        }
        try {
            long intValue = (((Integer) vf.a((Integer) method.invoke(qi.a(this.c), null))).intValue() * 1000) - this.i;
            this.m = intValue;
            long max = Math.max(intValue, 0L);
            this.m = max;
            if (max > 5000000) {
                this.a.a(max);
                this.m = 0L;
            }
        } catch (Exception unused) {
            this.l = null;
        }
        this.p = j;
    }

    private final long g(long j) {
        return (j * 1000000) / this.g;
    }

    public final void a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.c = audioTrack;
        this.d = i2;
        this.e = i3;
        this.f = new dy(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = vf.a < 23 && (i == 5 || i == 6);
        boolean c = vf.c(i);
        this.f135o = c;
        this.i = c ? g(i3 / i2) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = C.TIME_UNSET;
        this.w = C.TIME_UNSET;
        this.m = 0L;
    }

    public final boolean b() {
        return ((AudioTrack) qi.a(this.c)).getPlayState() == 3;
    }

    public final boolean c(long j) {
        return this.w != C.TIME_UNSET && j > 0 && SystemClock.elapsedRealtime() - this.w >= 200;
    }

    public final void d(long j) {
        this.x = g();
        this.v = SystemClock.elapsedRealtime() * 1000;
        this.y = j;
    }

    public final boolean e(long j) {
        if (j <= g()) {
            return this.h && ((AudioTrack) qi.a(this.c)).getPlayState() == 2 && g() == 0;
        }
        return true;
    }

    private final long g() {
        AudioTrack audioTrack = (AudioTrack) qi.a(this.c);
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
        if (vf.a <= 28) {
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

    public final int b(long j) {
        return this.e - ((int) (j - (g() * this.d)));
    }

    public final boolean c() {
        e();
        if (this.v == C.TIME_UNSET) {
            ((dy) qi.a(this.f)).e();
            return true;
        }
        return false;
    }

    public final void d() {
        e();
        this.c = null;
        this.f = null;
    }

    private final void e() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
    }

    private final long f() {
        return g(g());
    }

    public final long a(boolean z) {
        long j;
        if (((AudioTrack) qi.a(this.c)).getPlayState() == 3) {
            long f = f();
            if (f != 0) {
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
                if (!this.h) {
                    dy dyVar = (dy) qi.a(this.f);
                    if (dyVar.a(nanoTime)) {
                        long f2 = dyVar.f();
                        long g = dyVar.g();
                        if (Math.abs(f2 - nanoTime) > 5000000) {
                            this.a.b(g, f2, nanoTime, f);
                            dyVar.a();
                        } else if (Math.abs(g(g) - f) > 5000000) {
                            this.a.a(g, f2, nanoTime, f);
                            dyVar.a();
                        } else {
                            dyVar.b();
                        }
                    }
                    f(nanoTime);
                }
            }
        }
        long nanoTime2 = System.nanoTime() / 1000;
        dy dyVar2 = (dy) qi.a(this.f);
        if (dyVar2.c()) {
            long g2 = g(dyVar2.g());
            return !dyVar2.d() ? g2 : g2 + (nanoTime2 - dyVar2.f());
        }
        if (this.u == 0) {
            j = f();
        } else {
            j = nanoTime2 + this.j;
        }
        return !z ? j - this.m : j;
    }

    public final void a() {
        ((dy) qi.a(this.f)).e();
    }

    public final boolean a(long j) {
        eb ebVar;
        int playState = ((AudioTrack) qi.a(this.c)).getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.n = false;
                return false;
            } else if (playState == 1 && g() == 0) {
                return false;
            }
        }
        boolean z = this.n;
        boolean e = e(j);
        this.n = e;
        if (z && !e && playState != 1 && (ebVar = this.a) != null) {
            ebVar.a(this.e, at.a(this.i));
        }
        return true;
    }
}
