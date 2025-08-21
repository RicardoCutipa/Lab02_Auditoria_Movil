package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.b;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import o.ga4;
import o.hz;
import o.it5;
import o.ju;
import o.jv;
import o.kv;
import o.ni8;
import o.ux1;
import o.x1;
import o.yv4;
/* loaded from: classes2.dex */
public final class DefaultAudioSink implements AudioSink {
    public static boolean S = false;
    public static boolean T = false;
    public int A;
    public int B;
    public long C;
    public float D;
    public AudioProcessor[] E;
    public ByteBuffer[] F;
    public ByteBuffer G;
    public ByteBuffer H;
    public byte[] I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public hz P;
    public boolean Q;
    public long R;
    public final kv a;
    public final c b;
    public final boolean c;
    public final com.google.android.exoplayer2.audio.d d;
    public final j e;
    public final AudioProcessor[] f;
    public final AudioProcessor[] g;
    public final ConditionVariable h;
    public final com.google.android.exoplayer2.audio.b i;
    public final ArrayDeque j;
    public AudioSink.a k;
    public AudioTrack l;
    public d m;
    public d n;

    /* renamed from: o  reason: collision with root package name */
    public AudioTrack f179o;
    public jv p;
    public it5 q;
    public it5 r;
    public long s;
    public long t;
    public ByteBuffer u;
    public int v;
    public long w;
    public long x;
    public long y;
    public long z;

    /* loaded from: classes2.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public /* synthetic */ InvalidAudioTrackTimestampException(String str, a aVar) {
            this(str);
        }

        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public class a extends Thread {
        public final /* synthetic */ AudioTrack a;

        public a(AudioTrack audioTrack) {
            this.a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.a.flush();
                this.a.release();
            } finally {
                DefaultAudioSink.this.h.open();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends Thread {
        public final /* synthetic */ AudioTrack a;

        public b(AudioTrack audioTrack) {
            this.a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.a.release();
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        it5 a(it5 it5Var);

        AudioProcessor[] getAudioProcessors();

        long getMediaDuration(long j);

        long getSkippedOutputFrameCount();
    }

    /* loaded from: classes2.dex */
    public static final class d {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final boolean j;
        public final AudioProcessor[] k;

        public d(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, AudioProcessor[] audioProcessorArr) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7 == 0 ? f() : i7;
            this.i = z2;
            this.j = z3;
            this.k = audioProcessorArr;
        }

        public AudioTrack a(boolean z, jv jvVar, int i) {
            AudioTrack audioTrack;
            if (ni8.a >= 21) {
                audioTrack = c(z, jvVar, i);
            } else {
                int X = ni8.X(jvVar.c);
                if (i == 0) {
                    audioTrack = new AudioTrack(X, this.e, this.f, this.g, this.h, 1);
                } else {
                    audioTrack = new AudioTrack(X, this.e, this.f, this.g, this.h, 1, i);
                }
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new AudioSink.InitializationException(state, this.e, this.f, this.h);
        }

        public boolean b(d dVar) {
            if (dVar.g == this.g && dVar.e == this.e && dVar.f == this.f) {
                return true;
            }
            return false;
        }

        public final AudioTrack c(boolean z, jv jvVar, int i) {
            AudioAttributes a;
            int i2;
            if (z) {
                a = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                a = jvVar.a();
            }
            AudioAttributes audioAttributes = a;
            AudioFormat build = new AudioFormat.Builder().setChannelMask(this.f).setEncoding(this.g).setSampleRate(this.e).build();
            int i3 = this.h;
            if (i != 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            return new AudioTrack(audioAttributes, build, i3, 1, i2);
        }

        public long d(long j) {
            return (j * this.e) / 1000000;
        }

        public long e(long j) {
            return (j * 1000000) / this.e;
        }

        public final int f() {
            boolean z;
            if (!this.a) {
                int s = DefaultAudioSink.s(this.g);
                if (this.g == 5) {
                    s *= 2;
                }
                return (int) ((s * 250000) / 1000000);
            }
            int minBufferSize = AudioTrack.getMinBufferSize(this.e, this.f, this.g);
            if (minBufferSize != -2) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            return ni8.r(minBufferSize * 4, ((int) d(250000L)) * this.d, (int) Math.max(minBufferSize, d(750000L) * this.d));
        }

        public long g(long j) {
            return (j * 1000000) / this.c;
        }
    }

    /* loaded from: classes2.dex */
    public static class e implements c {
        public final AudioProcessor[] a;
        public final h b;
        public final i c;

        public e(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new h(), new i());
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public it5 a(it5 it5Var) {
            this.b.q(it5Var.c);
            return new it5(this.c.d(it5Var.a), this.c.c(it5Var.b), it5Var.c);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public AudioProcessor[] getAudioProcessors() {
            return this.a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long getMediaDuration(long j) {
            return this.c.b(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long getSkippedOutputFrameCount() {
            return this.b.k();
        }

        public e(AudioProcessor[] audioProcessorArr, h hVar, i iVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.b = hVar;
            this.c = iVar;
            audioProcessorArr2[audioProcessorArr.length] = hVar;
            audioProcessorArr2[audioProcessorArr.length + 1] = iVar;
        }
    }

    /* loaded from: classes2.dex */
    public static final class f {
        public final it5 a;
        public final long b;
        public final long c;

        public /* synthetic */ f(it5 it5Var, long j, long j2, a aVar) {
            this(it5Var, j, j2);
        }

        public f(it5 it5Var, long j, long j2) {
            this.a = it5Var;
            this.b = j;
            this.c = j2;
        }
    }

    /* loaded from: classes2.dex */
    public final class g implements b.a {
        public g() {
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public void onInvalidLatency(long j) {
            ga4.i("AudioTrack", "Ignoring impossibly large audio latency: " + j);
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public void onPositionFramesMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.t() + ", " + DefaultAudioSink.this.u();
            if (!DefaultAudioSink.T) {
                ga4.i("AudioTrack", str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public void onSystemTimeUsMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.t() + ", " + DefaultAudioSink.this.u();
            if (!DefaultAudioSink.T) {
                ga4.i("AudioTrack", str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public void onUnderrun(int i, long j) {
            if (DefaultAudioSink.this.k != null) {
                DefaultAudioSink.this.k.onUnderrun(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.R);
            }
        }

        public /* synthetic */ g(DefaultAudioSink defaultAudioSink, a aVar) {
            this();
        }
    }

    public DefaultAudioSink(kv kvVar, AudioProcessor[] audioProcessorArr) {
        this(kvVar, audioProcessorArr, false);
    }

    public static void C(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    public static void D(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    public static int G(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    public static int q(int i, boolean z) {
        int i2 = ni8.a;
        if (i2 <= 28 && !z) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(ni8.b) && !z && i == 1) {
            i = 2;
        }
        return ni8.D(i);
    }

    public static int r(int i, ByteBuffer byteBuffer) {
        if (i != 14) {
            if (i != 17) {
                if (i != 18) {
                    switch (i) {
                        case 5:
                        case 6:
                            break;
                        case 7:
                        case 8:
                            return ux1.e(byteBuffer);
                        case 9:
                            return yv4.a(byteBuffer.get(byteBuffer.position()));
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i);
                    }
                }
                return Ac3Util.d(byteBuffer);
            }
            return x1.c(byteBuffer);
        }
        int a2 = Ac3Util.a(byteBuffer);
        if (a2 == -1) {
            return 0;
        }
        return Ac3Util.h(byteBuffer, a2) * 16;
    }

    public static int s(int i) {
        if (i != 5) {
            if (i != 6) {
                if (i != 7) {
                    if (i != 8) {
                        if (i != 14) {
                            if (i != 17) {
                                if (i != 18) {
                                    throw new IllegalArgumentException();
                                }
                                return 768000;
                            }
                            return 336000;
                        }
                        return 3062500;
                    }
                    return 2250000;
                }
                return 192000;
            }
            return 768000;
        }
        return 80000;
    }

    public static AudioTrack w(int i) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i);
    }

    public final void A() {
        AudioTrack audioTrack = this.l;
        if (audioTrack == null) {
            return;
        }
        this.l = null;
        new b(audioTrack).start();
    }

    public final void B() {
        if (x()) {
            if (ni8.a >= 21) {
                C(this.f179o, this.D);
            } else {
                D(this.f179o, this.D);
            }
        }
    }

    public final void E() {
        AudioProcessor[] audioProcessorArr = this.n.k;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.E = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.F = new ByteBuffer[size];
        p();
    }

    public final void F(ByteBuffer byteBuffer, long j) {
        boolean z;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.H;
        boolean z2 = true;
        int i = 0;
        if (byteBuffer2 != null) {
            if (byteBuffer2 == byteBuffer) {
                z = true;
            } else {
                z = false;
            }
            ju.a(z);
        } else {
            this.H = byteBuffer;
            if (ni8.a < 21) {
                int remaining = byteBuffer.remaining();
                byte[] bArr = this.I;
                if (bArr == null || bArr.length < remaining) {
                    this.I = new byte[remaining];
                }
                int position = byteBuffer.position();
                byteBuffer.get(this.I, 0, remaining);
                byteBuffer.position(position);
                this.J = 0;
            }
        }
        int remaining2 = byteBuffer.remaining();
        if (ni8.a < 21) {
            int c2 = this.i.c(this.y);
            if (c2 > 0) {
                i = this.f179o.write(this.I, this.J, Math.min(remaining2, c2));
                if (i > 0) {
                    this.J += i;
                    byteBuffer.position(byteBuffer.position() + i);
                }
            }
        } else if (this.Q) {
            if (j == C.TIME_UNSET) {
                z2 = false;
            }
            ju.g(z2);
            i = H(this.f179o, byteBuffer, remaining2, j);
        } else {
            i = G(this.f179o, byteBuffer, remaining2);
        }
        this.R = SystemClock.elapsedRealtime();
        if (i >= 0) {
            boolean z3 = this.n.a;
            if (z3) {
                this.y += i;
            }
            if (i == remaining2) {
                if (!z3) {
                    this.z += this.A;
                }
                this.H = null;
                return;
            }
            return;
        }
        throw new AudioSink.WriteException(i);
    }

    public final int H(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        int write;
        if (ni8.a >= 26) {
            write = audioTrack.write(byteBuffer, i, 1, j * 1000);
            return write;
        }
        if (this.u == null) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            this.u = allocate;
            allocate.order(ByteOrder.BIG_ENDIAN);
            this.u.putInt(1431633921);
        }
        if (this.v == 0) {
            this.u.putInt(4, i);
            this.u.putLong(8, j * 1000);
            this.u.position(0);
            this.v = i;
        }
        int remaining = this.u.remaining();
        if (remaining > 0) {
            int write2 = audioTrack.write(this.u, remaining, 1);
            if (write2 < 0) {
                this.v = 0;
                return write2;
            } else if (write2 < remaining) {
                return 0;
            }
        }
        int G = G(audioTrack, byteBuffer, i);
        if (G < 0) {
            this.v = 0;
            return G;
        }
        this.v -= G;
        return G;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void b(it5 it5Var) {
        d dVar = this.n;
        if (dVar != null && !dVar.j) {
            this.r = it5.e;
        } else if (!it5Var.equals(getPlaybackParameters())) {
            if (x()) {
                this.q = it5Var;
            } else {
                this.r = it5Var;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void c(jv jvVar) {
        if (this.p.equals(jvVar)) {
            return;
        }
        this.p = jvVar;
        if (this.Q) {
            return;
        }
        flush();
        this.O = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void configure(int i, int i2, int i3, int i4, int[] iArr, int i5, int i6) {
        int[] iArr2;
        boolean z;
        AudioProcessor[] audioProcessorArr;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2 = false;
        if (ni8.a < 21 && i2 == 8 && iArr == null) {
            iArr2 = new int[6];
            for (int i12 = 0; i12 < 6; i12++) {
                iArr2[i12] = i12;
            }
        } else {
            iArr2 = iArr;
        }
        boolean l0 = ni8.l0(i);
        if (this.c && f(i2, 4) && ni8.k0(i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            audioProcessorArr = this.g;
        } else {
            audioProcessorArr = this.f;
        }
        AudioProcessor[] audioProcessorArr2 = audioProcessorArr;
        if (l0) {
            this.e.j(i5, i6);
            this.d.h(iArr2);
            AudioProcessor.a aVar = new AudioProcessor.a(i3, i2, i);
            for (AudioProcessor audioProcessor : audioProcessorArr2) {
                try {
                    AudioProcessor.a a2 = audioProcessor.a(aVar);
                    if (audioProcessor.isActive()) {
                        aVar = a2;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e2) {
                    throw new AudioSink.ConfigurationException(e2);
                }
            }
            int i13 = aVar.a;
            i7 = aVar.b;
            i8 = aVar.c;
            i9 = i13;
        } else {
            i7 = i2;
            i8 = i;
            i9 = i3;
        }
        int q = q(i7, l0);
        if (q != 0) {
            if (l0) {
                i10 = ni8.U(i, i2);
            } else {
                i10 = -1;
            }
            if (l0) {
                i11 = ni8.U(i8, i7);
            } else {
                i11 = -1;
            }
            if (l0 && !z) {
                z2 = true;
            }
            d dVar = new d(l0, i10, i3, i11, i9, q, i8, i4, l0, z2, audioProcessorArr2);
            if (x()) {
                this.m = dVar;
                return;
            } else {
                this.n = dVar;
                return;
            }
        }
        throw new AudioSink.ConfigurationException("Unsupported channel count: " + i7);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void d(AudioSink.a aVar) {
        this.k = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() {
        if (this.Q) {
            this.Q = false;
            this.O = 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void e(hz hzVar) {
        if (this.P.equals(hzVar)) {
            return;
        }
        int i = hzVar.a;
        float f2 = hzVar.b;
        AudioTrack audioTrack = this.f179o;
        if (audioTrack != null) {
            if (this.P.a != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.f179o.setAuxEffectSendLevel(f2);
            }
        }
        this.P = hzVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void enableTunnelingV21(int i) {
        boolean z;
        if (ni8.a >= 21) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        if (!this.Q || this.O != i) {
            this.Q = true;
            this.O = i;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean f(int i, int i2) {
        if (ni8.l0(i2)) {
            if (i2 != 4 || ni8.a >= 21) {
                return true;
            }
            return false;
        }
        kv kvVar = this.a;
        if (kvVar != null && kvVar.e(i2) && (i == -1 || i <= this.a.d())) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        if (x()) {
            this.w = 0L;
            this.x = 0L;
            this.y = 0L;
            this.z = 0L;
            this.A = 0;
            it5 it5Var = this.q;
            if (it5Var != null) {
                this.r = it5Var;
                this.q = null;
            } else if (!this.j.isEmpty()) {
                this.r = ((f) this.j.getLast()).a;
            }
            this.j.clear();
            this.s = 0L;
            this.t = 0L;
            this.e.i();
            p();
            this.G = null;
            this.H = null;
            this.M = false;
            this.L = false;
            this.K = -1;
            this.u = null;
            this.v = 0;
            this.B = 0;
            if (this.i.i()) {
                this.f179o.pause();
            }
            AudioTrack audioTrack = this.f179o;
            this.f179o = null;
            d dVar = this.m;
            if (dVar != null) {
                this.n = dVar;
                this.m = null;
            }
            this.i.q();
            this.h.close();
            new a(audioTrack).start();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean z) {
        if (x() && this.B != 0) {
            return this.C + m(n(Math.min(this.i.d(z), this.n.e(u()))));
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public it5 getPlaybackParameters() {
        it5 it5Var = this.q;
        if (it5Var == null) {
            if (!this.j.isEmpty()) {
                return ((f) this.j.getLast()).a;
            }
            return this.r;
        }
        return it5Var;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean handleBuffer(ByteBuffer byteBuffer, long j) {
        boolean z;
        ByteBuffer byteBuffer2 = this.G;
        if (byteBuffer2 != null && byteBuffer != byteBuffer2) {
            z = false;
        } else {
            z = true;
        }
        ju.a(z);
        if (this.m != null) {
            if (!o()) {
                return false;
            }
            if (!this.m.b(this.n)) {
                y();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            } else {
                this.n = this.m;
                this.m = null;
            }
            l(this.r, j);
        }
        if (!x()) {
            v(j);
            if (this.N) {
                play();
            }
        }
        if (!this.i.k(u())) {
            return false;
        }
        if (this.G == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            d dVar = this.n;
            if (!dVar.a && this.A == 0) {
                int r = r(dVar.g, byteBuffer);
                this.A = r;
                if (r == 0) {
                    return true;
                }
            }
            if (this.q != null) {
                if (!o()) {
                    return false;
                }
                it5 it5Var = this.q;
                this.q = null;
                l(it5Var, j);
            }
            if (this.B == 0) {
                this.C = Math.max(0L, j);
                this.B = 1;
            } else {
                long g2 = this.C + this.n.g(t() - this.e.h());
                if (this.B == 1 && Math.abs(g2 - j) > 200000) {
                    ga4.c("AudioTrack", "Discontinuity detected [expected " + g2 + ", got " + j + "]");
                    this.B = 2;
                }
                if (this.B == 2) {
                    long j2 = j - g2;
                    this.C += j2;
                    this.B = 1;
                    AudioSink.a aVar = this.k;
                    if (aVar != null && j2 != 0) {
                        aVar.onPositionDiscontinuity();
                    }
                }
            }
            if (this.n.a) {
                this.w += byteBuffer.remaining();
            } else {
                this.x += this.A;
            }
            this.G = byteBuffer;
        }
        if (this.n.i) {
            z(j);
        } else {
            F(this.G, j);
        }
        if (!this.G.hasRemaining()) {
            this.G = null;
            return true;
        } else if (!this.i.j(u())) {
            return false;
        } else {
            ga4.i("AudioTrack", "Resetting stalled audio track");
            flush();
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
        if (this.B == 1) {
            this.B = 2;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
        if (x() && this.i.h(u())) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
        if (x() && (!this.L || hasPendingData())) {
            return false;
        }
        return true;
    }

    public final void l(it5 it5Var, long j) {
        it5 it5Var2;
        if (this.n.j) {
            it5Var2 = this.b.a(it5Var);
        } else {
            it5Var2 = it5.e;
        }
        this.j.add(new f(it5Var2, Math.max(0L, j), this.n.e(u()), null));
        E();
    }

    public final long m(long j) {
        return j + this.n.e(this.b.getSkippedOutputFrameCount());
    }

    public final long n(long j) {
        long j2;
        long Q;
        f fVar = null;
        while (!this.j.isEmpty() && j >= ((f) this.j.getFirst()).c) {
            fVar = (f) this.j.remove();
        }
        if (fVar != null) {
            this.r = fVar.a;
            this.t = fVar.c;
            this.s = fVar.b - this.C;
        }
        if (this.r.a == 1.0f) {
            return (j + this.s) - this.t;
        }
        if (this.j.isEmpty()) {
            j2 = this.s;
            Q = this.b.getMediaDuration(j - this.t);
        } else {
            j2 = this.s;
            Q = ni8.Q(j - this.t, this.r.a);
        }
        return j2 + Q;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0034 -> B:9:0x0014). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o() {
        /*
            r9 = this;
            int r0 = r9.K
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L16
            com.google.android.exoplayer2.audio.DefaultAudioSink$d r0 = r9.n
            boolean r0 = r0.i
            if (r0 == 0) goto Lf
            r0 = 0
            goto L12
        Lf:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r9.E
            int r0 = r0.length
        L12:
            r9.K = r0
        L14:
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            int r4 = r9.K
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.E
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L3a
            r4 = r5[r4]
            if (r0 == 0) goto L2a
            r4.queueEndOfStream()
        L2a:
            r9.z(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L34
            return r2
        L34:
            int r0 = r9.K
            int r0 = r0 + r1
            r9.K = r0
            goto L14
        L3a:
            java.nio.ByteBuffer r0 = r9.H
            if (r0 == 0) goto L46
            r9.F(r0, r7)
            java.nio.ByteBuffer r0 = r9.H
            if (r0 == 0) goto L46
            return r2
        L46:
            r9.K = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.o():boolean");
    }

    public final void p() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.E;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.flush();
                this.F[i] = audioProcessor.getOutput();
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.N = false;
        if (x() && this.i.p()) {
            this.f179o.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.N = true;
        if (x()) {
            this.i.t();
            this.f179o.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() {
        if (!this.L && x() && o()) {
            y();
            this.L = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        flush();
        A();
        for (AudioProcessor audioProcessor : this.f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.g) {
            audioProcessor2.reset();
        }
        this.O = 0;
        this.N = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float f2) {
        if (this.D != f2) {
            this.D = f2;
            B();
        }
    }

    public final long t() {
        d dVar = this.n;
        if (dVar.a) {
            return this.w / dVar.b;
        }
        return this.x;
    }

    public final long u() {
        d dVar = this.n;
        if (dVar.a) {
            return this.y / dVar.d;
        }
        return this.z;
    }

    public final void v(long j) {
        this.h.block();
        AudioTrack a2 = ((d) ju.e(this.n)).a(this.Q, this.p, this.O);
        this.f179o = a2;
        int audioSessionId = a2.getAudioSessionId();
        if (S && ni8.a < 21) {
            AudioTrack audioTrack = this.l;
            if (audioTrack != null && audioSessionId != audioTrack.getAudioSessionId()) {
                A();
            }
            if (this.l == null) {
                this.l = w(audioSessionId);
            }
        }
        if (this.O != audioSessionId) {
            this.O = audioSessionId;
            AudioSink.a aVar = this.k;
            if (aVar != null) {
                aVar.onAudioSessionId(audioSessionId);
            }
        }
        l(this.r, j);
        com.google.android.exoplayer2.audio.b bVar = this.i;
        AudioTrack audioTrack2 = this.f179o;
        d dVar = this.n;
        bVar.s(audioTrack2, dVar.g, dVar.d, dVar.h);
        B();
        int i = this.P.a;
        if (i != 0) {
            this.f179o.attachAuxEffect(i);
            this.f179o.setAuxEffectSendLevel(this.P.b);
        }
    }

    public final boolean x() {
        if (this.f179o != null) {
            return true;
        }
        return false;
    }

    public final void y() {
        if (!this.M) {
            this.M = true;
            this.i.g(u());
            this.f179o.stop();
            this.v = 0;
        }
    }

    public final void z(long j) {
        ByteBuffer byteBuffer;
        int length = this.E.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.F[i - 1];
            } else {
                byteBuffer = this.G;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.a;
                }
            }
            if (i == length) {
                F(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.E[i];
                audioProcessor.queueInput(byteBuffer);
                ByteBuffer output = audioProcessor.getOutput();
                this.F[i] = output;
                if (output.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            }
            i--;
        }
    }

    public DefaultAudioSink(kv kvVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(kvVar, new e(audioProcessorArr), z);
    }

    public DefaultAudioSink(kv kvVar, c cVar, boolean z) {
        this.a = kvVar;
        this.b = (c) ju.e(cVar);
        this.c = z;
        this.h = new ConditionVariable(true);
        this.i = new com.google.android.exoplayer2.audio.b(new g(this, null));
        com.google.android.exoplayer2.audio.d dVar = new com.google.android.exoplayer2.audio.d();
        this.d = dVar;
        j jVar = new j();
        this.e = jVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new com.google.android.exoplayer2.audio.g(), dVar, jVar);
        Collections.addAll(arrayList, cVar.getAudioProcessors());
        this.f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.g = new AudioProcessor[]{new com.google.android.exoplayer2.audio.e()};
        this.D = 1.0f;
        this.B = 0;
        this.p = jv.f;
        this.O = 0;
        this.P = new hz(0, 0.0f);
        this.r = it5.e;
        this.K = -1;
        this.E = new AudioProcessor[0];
        this.F = new ByteBuffer[0];
        this.j = new ArrayDeque();
    }
}
