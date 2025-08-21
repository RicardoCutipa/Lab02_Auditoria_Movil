package o;

import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
/* loaded from: classes2.dex */
public class lg1 implements s44 {
    public final bf1 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;
    public final boolean h;
    public final long i;
    public final boolean j;
    public int k;
    public boolean l;
    public boolean m;

    /* loaded from: classes2.dex */
    public static final class a {
        public bf1 a;
        public int b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        public int c = DefaultLoadControl.DEFAULT_MAX_BUFFER_MS;
        public int d = DefaultLoadControl.DEFAULT_MAX_BUFFER_MS;
        public int e = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
        public int f = 5000;
        public int g = -1;
        public boolean h = true;
        public int i = 0;
        public boolean j = false;
        public boolean k;

        public lg1 a() {
            ju.g(!this.k);
            this.k = true;
            if (this.a == null) {
                this.a = new bf1(true, 65536);
            }
            return new lg1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        public a b(bf1 bf1Var) {
            ju.g(!this.k);
            this.a = bf1Var;
            return this;
        }

        public a c(int i, int i2, int i3, int i4) {
            ju.g(!this.k);
            lg1.c(i3, 0, "bufferForPlaybackMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            lg1.c(i4, 0, "bufferForPlaybackAfterRebufferMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            lg1.c(i, i3, "minBufferMs", "bufferForPlaybackMs");
            lg1.c(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            lg1.c(i2, i, "maxBufferMs", "minBufferMs");
            this.b = i;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            return this;
        }

        public a d(boolean z) {
            ju.g(!this.k);
            this.h = z;
            return this;
        }

        public a e(int i) {
            ju.g(!this.k);
            this.g = i;
            return this;
        }
    }

    public lg1() {
        this(new bf1(true, 65536));
    }

    public static void c(int i, int i2, String str, String str2) {
        boolean z;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        ju.b(z, str + " cannot be less than " + str2);
    }

    public static int e(int i) {
        switch (i) {
            case 0:
                return 36438016;
            case 1:
                return C.DEFAULT_AUDIO_BUFFER_SIZE;
            case 2:
                return 32768000;
            case 3:
            case 4:
            case 5:
                return 131072;
            case 6:
                return 0;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static boolean f(Renderer[] rendererArr, a78 a78Var) {
        for (int i = 0; i < rendererArr.length; i++) {
            if (rendererArr[i].getTrackType() == 2 && a78Var.a(i) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // o.s44
    public void a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, a78 a78Var) {
        this.m = f(rendererArr, a78Var);
        int i = this.g;
        if (i == -1) {
            i = d(rendererArr, a78Var);
        }
        this.k = i;
        this.a.e(i);
    }

    public int d(Renderer[] rendererArr, a78 a78Var) {
        int i = 0;
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            if (a78Var.a(i2) != null) {
                i += e(rendererArr[i2].getTrackType());
            }
        }
        return i;
    }

    public final void g(boolean z) {
        this.k = 0;
        this.l = false;
        if (z) {
            this.a.d();
        }
    }

    @Override // o.s44
    public dg getAllocator() {
        return this.a;
    }

    @Override // o.s44
    public long getBackBufferDurationUs() {
        return this.i;
    }

    @Override // o.s44
    public void onPrepared() {
        g(false);
    }

    @Override // o.s44
    public void onReleased() {
        g(true);
    }

    @Override // o.s44
    public void onStopped() {
        g(true);
    }

    @Override // o.s44
    public boolean retainBackBufferFromKeyframe() {
        return this.j;
    }

    @Override // o.s44
    public boolean shouldContinueLoading(long j, float f) {
        boolean z;
        long j2;
        boolean z2 = true;
        if (this.a.c() >= this.k) {
            z = true;
        } else {
            z = false;
        }
        if (this.m) {
            j2 = this.c;
        } else {
            j2 = this.b;
        }
        if (f > 1.0f) {
            j2 = Math.min(ni8.Q(j2, f), this.d);
        }
        if (j < j2) {
            if (!this.h && z) {
                z2 = false;
            }
            this.l = z2;
        } else if (j >= this.d || z) {
            this.l = false;
        }
        return this.l;
    }

    @Override // o.s44
    public boolean shouldStartPlayback(long j, float f, boolean z) {
        long j2;
        long V = ni8.V(j, f);
        if (z) {
            j2 = this.f;
        } else {
            j2 = this.e;
        }
        if (j2 > 0 && V < j2 && (this.h || this.a.c() < this.k)) {
            return false;
        }
        return true;
    }

    public lg1(bf1 bf1Var) {
        this(bf1Var, DefaultLoadControl.DEFAULT_MIN_BUFFER_MS, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 5000, -1, true, 0, false);
    }

    public lg1(bf1 bf1Var, int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, boolean z2) {
        c(i4, 0, "bufferForPlaybackMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        c(i5, 0, "bufferForPlaybackAfterRebufferMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        c(i, i4, "minBufferAudioMs", "bufferForPlaybackMs");
        c(i2, i4, "minBufferVideoMs", "bufferForPlaybackMs");
        c(i, i5, "minBufferAudioMs", "bufferForPlaybackAfterRebufferMs");
        c(i2, i5, "minBufferVideoMs", "bufferForPlaybackAfterRebufferMs");
        c(i3, i, "maxBufferMs", "minBufferAudioMs");
        c(i3, i2, "maxBufferMs", "minBufferVideoMs");
        c(i7, 0, "backBufferDurationMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.a = bf1Var;
        this.b = com.google.android.exoplayer2.C.a(i);
        this.c = com.google.android.exoplayer2.C.a(i2);
        this.d = com.google.android.exoplayer2.C.a(i3);
        this.e = com.google.android.exoplayer2.C.a(i4);
        this.f = com.google.android.exoplayer2.C.a(i5);
        this.g = i6;
        this.h = z;
        this.i = com.google.android.exoplayer2.C.a(i7);
        this.j = z2;
    }
}
