package o;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.video.DummySurface;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import o.nq8;
/* loaded from: classes2.dex */
public class gl4 extends MediaCodecRenderer {
    public static final int[] D1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean E1;
    public static boolean F1;
    public long A1;
    public int B1;
    public sn8 C1;
    public final Context P0;
    public final tn8 Q0;
    public final nq8.a R0;
    public final long S0;
    public final int T0;
    public final boolean U0;
    public final long[] V0;
    public final long[] W0;
    public a X0;
    public boolean Y0;
    public boolean Z0;
    public Surface a1;
    public Surface b1;
    public int c1;
    public boolean d1;
    public long e1;
    public long f1;
    public long g1;
    public int h1;
    public int i1;
    public int j1;
    public long k1;
    public int l1;
    public float m1;
    public MediaFormat n1;
    public int o1;
    public int p1;
    public int q1;
    public float r1;
    public int s1;
    public int t1;
    public int u1;
    public float v1;
    public boolean w1;
    public int x1;
    public b y1;
    public long z1;

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    /* loaded from: classes2.dex */
    public final class b implements MediaCodec.OnFrameRenderedListener, Handler.Callback {
        public final Handler a;

        public b(MediaCodec mediaCodec) {
            Handler handler = new Handler(this);
            this.a = handler;
            mediaCodec.setOnFrameRenderedListener(this, handler);
        }

        public final void a(long j) {
            gl4 gl4Var = gl4.this;
            if (this != gl4Var.y1) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                gl4Var.g1();
            } else {
                gl4Var.f1(j);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a(ni8.P0(message.arg1, message.arg2));
            return true;
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
            if (ni8.a < 30) {
                this.a.sendMessageAtFrontOfQueue(Message.obtain(this.a, 0, (int) (j >> 32), (int) j));
                return;
            }
            a(j);
        }
    }

    public gl4(Context context, com.google.android.exoplayer2.mediacodec.b bVar, long j, com.google.android.exoplayer2.drm.a aVar, boolean z, boolean z2, Handler handler, nq8 nq8Var, int i) {
        super(2, bVar, aVar, z, z2, 30.0f);
        this.S0 = j;
        this.T0 = i;
        Context applicationContext = context.getApplicationContext();
        this.P0 = applicationContext;
        this.Q0 = new tn8(applicationContext);
        this.R0 = new nq8.a(handler, nq8Var);
        this.U0 = O0();
        this.V0 = new long[10];
        this.W0 = new long[10];
        this.A1 = C.TIME_UNSET;
        this.z1 = C.TIME_UNSET;
        this.f1 = C.TIME_UNSET;
        this.o1 = -1;
        this.p1 = -1;
        this.r1 = -1.0f;
        this.m1 = -1.0f;
        this.c1 = 1;
        L0();
    }

    public static void N0(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    public static boolean O0() {
        return "NVIDIA".equals(ni8.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int Q0(com.google.android.exoplayer2.mediacodec.a aVar, String str, int i, int i2) {
        char c;
        int i3;
        int i4 = 4;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals(MimeTypes.VIDEO_H263)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals(MimeTypes.VIDEO_H265)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals(MimeTypes.VIDEO_MP4V)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals(MimeTypes.VIDEO_H264)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals(MimeTypes.VIDEO_VP8)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals(MimeTypes.VIDEO_VP9)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 2:
            case 4:
                i3 = i * i2;
                i4 = 2;
                break;
            case 1:
            case 5:
                i3 = i * i2;
                break;
            case 3:
                String str2 = ni8.d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(ni8.c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && aVar.g)))) {
                    return -1;
                }
                i3 = ni8.l(i, 16) * ni8.l(i2, 16) * 256;
                i4 = 2;
                break;
                break;
            default:
                return -1;
        }
        return (i3 * 3) / (i4 * 2);
    }

    public static Point R0(com.google.android.exoplayer2.mediacodec.a aVar, Format format) {
        boolean z;
        int i;
        int[] iArr;
        int i2;
        int i3;
        int i4 = format.f178o;
        int i5 = format.n;
        if (i4 > i5) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = i4;
        } else {
            i = i5;
        }
        if (z) {
            i4 = i5;
        }
        float f = i4 / i;
        for (int i6 : D1) {
            int i7 = (int) (i6 * f);
            if (i6 <= i || i7 <= i4) {
                break;
            }
            if (ni8.a >= 21) {
                if (z) {
                    i3 = i7;
                } else {
                    i3 = i6;
                }
                if (!z) {
                    i6 = i7;
                }
                Point b2 = aVar.b(i3, i6);
                if (aVar.t(b2.x, b2.y, format.p)) {
                    return b2;
                }
            } else {
                try {
                    int l = ni8.l(i6, 16) * 16;
                    int l2 = ni8.l(i7, 16) * 16;
                    if (l * l2 <= MediaCodecUtil.H()) {
                        if (z) {
                            i2 = l2;
                        } else {
                            i2 = l;
                        }
                        if (!z) {
                            l = l2;
                        }
                        return new Point(i2, l);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    public static List T0(com.google.android.exoplayer2.mediacodec.b bVar, Format format, boolean z, boolean z2) {
        Pair l;
        String str = format.i;
        if (str == null) {
            return Collections.emptyList();
        }
        List p = MediaCodecUtil.p(bVar.a(str, z, z2), format);
        if ("video/dolby-vision".equals(str) && (l = MediaCodecUtil.l(format)) != null) {
            int intValue = ((Integer) l.first).intValue();
            if (intValue != 16 && intValue != 256) {
                if (intValue == 512) {
                    p.addAll(bVar.a(MimeTypes.VIDEO_H264, z, z2));
                }
            } else {
                p.addAll(bVar.a(MimeTypes.VIDEO_H265, z, z2));
            }
        }
        return Collections.unmodifiableList(p);
    }

    public static int U0(com.google.android.exoplayer2.mediacodec.a aVar, Format format) {
        if (format.j != -1) {
            int size = format.k.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += ((byte[]) format.k.get(i2)).length;
            }
            return format.j + i;
        }
        return Q0(aVar, format.i, format.n, format.f178o);
    }

    public static boolean W0(long j) {
        if (j < -30000) {
            return true;
        }
        return false;
    }

    public static boolean X0(long j) {
        if (j < -500000) {
            return true;
        }
        return false;
    }

    public static void k1(MediaCodec mediaCodec, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodec.setParameters(bundle);
    }

    public static void m1(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean D0(com.google.android.exoplayer2.mediacodec.a aVar) {
        if (this.a1 == null && !r1(aVar)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int F0(com.google.android.exoplayer2.mediacodec.b bVar, com.google.android.exoplayer2.drm.a aVar, Format format) {
        boolean z;
        int i;
        int i2;
        int i3 = 0;
        if (!ys4.n(format.i)) {
            return hh6.a(0);
        }
        DrmInitData drmInitData = format.l;
        if (drmInitData != null) {
            z = true;
        } else {
            z = false;
        }
        List T0 = T0(bVar, format, z, false);
        if (z && T0.isEmpty()) {
            T0 = T0(bVar, format, false, false);
        }
        if (T0.isEmpty()) {
            return hh6.a(1);
        }
        if (drmInitData != null && !rt2.class.equals(format.C) && (format.C != null || !p60.w(aVar, drmInitData))) {
            return hh6.a(2);
        }
        com.google.android.exoplayer2.mediacodec.a aVar2 = (com.google.android.exoplayer2.mediacodec.a) T0.get(0);
        boolean l = aVar2.l(format);
        if (aVar2.n(format)) {
            i = 16;
        } else {
            i = 8;
        }
        if (l) {
            List T02 = T0(bVar, format, z, true);
            if (!T02.isEmpty()) {
                com.google.android.exoplayer2.mediacodec.a aVar3 = (com.google.android.exoplayer2.mediacodec.a) T02.get(0);
                if (aVar3.l(format) && aVar3.n(format)) {
                    i3 = 32;
                }
            }
        }
        if (l) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        return hh6.b(i2, i, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void H(com.google.android.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f) {
        String str = aVar.c;
        a S0 = S0(aVar, format, k());
        this.X0 = S0;
        MediaFormat V0 = V0(format, str, S0, f, this.U0, this.x1);
        if (this.a1 == null) {
            ju.g(r1(aVar));
            if (this.b1 == null) {
                this.b1 = DummySurface.d(this.P0, aVar.g);
            }
            this.a1 = this.b1;
        }
        mediaCodec.configure(V0, this.a1, mediaCrypto, 0);
        if (ni8.a >= 23 && this.w1) {
            this.y1 = new b(mediaCodec);
        }
    }

    public final void K0() {
        MediaCodec Q;
        this.d1 = false;
        if (ni8.a >= 23 && this.w1 && (Q = Q()) != null) {
            this.y1 = new b(Q);
        }
    }

    public final void L0() {
        this.s1 = -1;
        this.t1 = -1;
        this.v1 = -1.0f;
        this.u1 = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:424:0x0656 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean M0(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 2400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.gl4.M0(java.lang.String):boolean");
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean O() {
        try {
            return super.O();
        } finally {
            this.j1 = 0;
        }
    }

    public void P0(MediaCodec mediaCodec, int i, long j) {
        n68.a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        n68.c();
        t1(1);
    }

    public a S0(com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format[] formatArr) {
        boolean z;
        int Q0;
        int i = format.n;
        int i2 = format.f178o;
        int U0 = U0(aVar, format);
        if (formatArr.length == 1) {
            if (U0 != -1 && (Q0 = Q0(aVar, format.i, format.n, format.f178o)) != -1) {
                U0 = Math.min((int) (U0 * 1.5f), Q0);
            }
            return new a(i, i2, U0);
        }
        boolean z2 = false;
        for (Format format2 : formatArr) {
            if (aVar.o(format, format2, false)) {
                int i3 = format2.n;
                if (i3 != -1 && format2.f178o != -1) {
                    z = false;
                } else {
                    z = true;
                }
                z2 |= z;
                i = Math.max(i, i3);
                i2 = Math.max(i2, format2.f178o);
                U0 = Math.max(U0, U0(aVar, format2));
            }
        }
        if (z2) {
            ga4.i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i + SnapAdConstants.KEY_X + i2);
            Point R0 = R0(aVar, format);
            if (R0 != null) {
                i = Math.max(i, R0.x);
                i2 = Math.max(i2, R0.y);
                U0 = Math.max(U0, Q0(aVar, format.i, i, i2));
                ga4.i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i + SnapAdConstants.KEY_X + i2);
            }
        }
        return new a(i, i2, U0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean T() {
        if (this.w1 && ni8.a < 23) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float U(float f, Format format, Format[] formatArr) {
        float f2 = -1.0f;
        for (Format format2 : formatArr) {
            float f3 = format2.p;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public List V(com.google.android.exoplayer2.mediacodec.b bVar, Format format, boolean z) {
        return T0(bVar, format, z, this.w1);
    }

    public MediaFormat V0(Format format, String str, a aVar, float f, boolean z, int i) {
        Pair l;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(Format.Fields.MIME, str);
        mediaFormat.setInteger("width", format.n);
        mediaFormat.setInteger("height", format.f178o);
        km4.e(mediaFormat, format.k);
        km4.c(mediaFormat, "frame-rate", format.p);
        km4.d(mediaFormat, "rotation-degrees", format.q);
        km4.b(mediaFormat, format.u);
        if ("video/dolby-vision".equals(format.i) && (l = MediaCodecUtil.l(format)) != null) {
            km4.d(mediaFormat, Scopes.PROFILE, ((Integer) l.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.a);
        mediaFormat.setInteger("max-height", aVar.b);
        km4.d(mediaFormat, "max-input-size", aVar.c);
        if (ni8.a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            N0(mediaFormat, i);
        }
        return mediaFormat;
    }

    public boolean Y0(MediaCodec mediaCodec, int i, long j, long j2, boolean z) {
        int v = v(j2);
        if (v == 0) {
            return false;
        }
        ne1 ne1Var = this.N0;
        ne1Var.i++;
        int i2 = this.j1 + v;
        if (z) {
            ne1Var.f += i2;
        } else {
            t1(i2);
        }
        N();
        return true;
    }

    public final void Z0() {
        if (this.h1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R0.j(this.h1, elapsedRealtime - this.g1);
            this.h1 = 0;
            this.g1 = elapsedRealtime;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a0(DecoderInputBuffer decoderInputBuffer) {
        if (!this.Z0) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ju.e(decoderInputBuffer.f);
        if (byteBuffer.remaining() >= 7) {
            byte b2 = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b3 = byteBuffer.get();
            byte b4 = byteBuffer.get();
            byteBuffer.position(0);
            if (b2 == -75 && s == 60 && s2 == 1 && b3 == 4 && b4 == 0) {
                byte[] bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
                byteBuffer.position(0);
                k1(Q(), bArr);
            }
        }
    }

    public void a1() {
        if (!this.d1) {
            this.d1 = true;
            this.R0.t(this.a1);
        }
    }

    public final void b1() {
        int i = this.o1;
        if (i != -1 || this.p1 != -1) {
            if (this.s1 != i || this.t1 != this.p1 || this.u1 != this.q1 || this.v1 != this.r1) {
                this.R0.u(i, this.p1, this.q1, this.r1);
                this.s1 = this.o1;
                this.t1 = this.p1;
                this.u1 = this.q1;
                this.v1 = this.r1;
            }
        }
    }

    public final void c1() {
        if (this.d1) {
            this.R0.t(this.a1);
        }
    }

    public final void d1() {
        int i = this.s1;
        if (i != -1 || this.t1 != -1) {
            this.R0.u(i, this.t1, this.u1, this.v1);
        }
    }

    public final void e1(long j, long j2, com.google.android.exoplayer2.Format format, MediaFormat mediaFormat) {
        sn8 sn8Var = this.C1;
        if (sn8Var != null) {
            sn8Var.b(j, j2, format, mediaFormat);
        }
    }

    public void f1(long j) {
        com.google.android.exoplayer2.Format I0 = I0(j);
        if (I0 != null) {
            h1(Q(), I0.n, I0.f178o);
        }
        b1();
        this.N0.e++;
        a1();
        m0(j);
    }

    public final void g1() {
        A0();
    }

    public final void h1(MediaCodec mediaCodec, int i, int i2) {
        this.o1 = i;
        this.p1 = i2;
        float f = this.m1;
        this.r1 = f;
        if (ni8.a >= 21) {
            int i3 = this.l1;
            if (i3 == 90 || i3 == 270) {
                this.o1 = i2;
                this.p1 = i;
                this.r1 = 1.0f / f;
            }
        } else {
            this.q1 = this.l1;
        }
        mediaCodec.setVideoScalingMode(this.c1);
    }

    @Override // o.p60, com.google.android.exoplayer2.i.b
    public void handleMessage(int i, Object obj) {
        if (i == 1) {
            n1((Surface) obj);
        } else if (i == 4) {
            this.c1 = ((Integer) obj).intValue();
            MediaCodec Q = Q();
            if (Q != null) {
                Q.setVideoScalingMode(this.c1);
            }
        } else if (i == 6) {
            this.C1 = (sn8) obj;
        } else {
            super.handleMessage(i, obj);
        }
    }

    public void i1(MediaCodec mediaCodec, int i, long j) {
        b1();
        n68.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        n68.c();
        this.k1 = SystemClock.elapsedRealtime() * 1000;
        this.N0.e++;
        this.i1 = 0;
        a1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.d1 || (((surface = this.b1) != null && this.a1 == surface) || Q() == null || this.w1))) {
            this.f1 = C.TIME_UNSET;
            return true;
        } else if (this.f1 == C.TIME_UNSET) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f1) {
                return true;
            }
            this.f1 = C.TIME_UNSET;
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void j0(String str, long j, long j2) {
        this.R0.h(str, j, j2);
        this.Y0 = M0(str);
        this.Z0 = ((com.google.android.exoplayer2.mediacodec.a) ju.e(S())).m();
    }

    public void j1(MediaCodec mediaCodec, int i, long j, long j2) {
        b1();
        n68.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        n68.c();
        this.k1 = SystemClock.elapsedRealtime() * 1000;
        this.N0.e++;
        this.i1 = 0;
        a1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void k0(yp2 yp2Var) {
        super.k0(yp2Var);
        com.google.android.exoplayer2.Format format = yp2Var.c;
        this.R0.l(format);
        this.m1 = format.r;
        this.l1 = format.q;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void l0(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        boolean z;
        int integer;
        int integer2;
        this.n1 = mediaFormat;
        if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        if (z) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        h1(mediaCodec, integer, integer2);
    }

    public final void l1() {
        long j;
        if (this.S0 > 0) {
            j = SystemClock.elapsedRealtime() + this.S0;
        } else {
            j = C.TIME_UNSET;
        }
        this.f1 = j;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void m0(long j) {
        if (!this.w1) {
            this.j1--;
        }
        while (true) {
            int i = this.B1;
            if (i != 0 && j >= this.W0[0]) {
                long[] jArr = this.V0;
                this.A1 = jArr[0];
                int i2 = i - 1;
                this.B1 = i2;
                System.arraycopy(jArr, 1, jArr, 0, i2);
                long[] jArr2 = this.W0;
                System.arraycopy(jArr2, 1, jArr2, 0, this.B1);
                K0();
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void n() {
        this.z1 = C.TIME_UNSET;
        this.A1 = C.TIME_UNSET;
        this.B1 = 0;
        this.n1 = null;
        L0();
        K0();
        this.Q0.d();
        this.y1 = null;
        try {
            super.n();
        } finally {
            this.R0.i(this.N0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void n0(DecoderInputBuffer decoderInputBuffer) {
        if (!this.w1) {
            this.j1++;
        }
        this.z1 = Math.max(decoderInputBuffer.e, this.z1);
        if (ni8.a < 23 && this.w1) {
            f1(decoderInputBuffer.e);
        }
    }

    public final void n1(Surface surface) {
        if (surface == null) {
            Surface surface2 = this.b1;
            if (surface2 != null) {
                surface = surface2;
            } else {
                com.google.android.exoplayer2.mediacodec.a S = S();
                if (S != null && r1(S)) {
                    surface = DummySurface.d(this.P0, S.g);
                    this.b1 = surface;
                }
            }
        }
        if (this.a1 != surface) {
            this.a1 = surface;
            int state = getState();
            MediaCodec Q = Q();
            if (Q != null) {
                if (ni8.a >= 23 && surface != null && !this.Y0) {
                    m1(Q, surface);
                } else {
                    u0();
                    g0();
                }
            }
            if (surface != null && surface != this.b1) {
                d1();
                K0();
                if (state == 2) {
                    l1();
                    return;
                }
                return;
            }
            L0();
            K0();
        } else if (surface != null && surface != this.b1) {
            d1();
            c1();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void o(boolean z) {
        boolean z2;
        super.o(z);
        int i = this.x1;
        int i2 = h().a;
        this.x1 = i2;
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.w1 = z2;
        if (i2 != i) {
            u0();
        }
        this.R0.k(this.N0);
        this.Q0.e();
    }

    public boolean o1(long j, long j2, boolean z) {
        if (X0(j) && !z) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void p(long j, boolean z) {
        super.p(j, z);
        K0();
        this.e1 = C.TIME_UNSET;
        this.i1 = 0;
        this.z1 = C.TIME_UNSET;
        int i = this.B1;
        if (i != 0) {
            this.A1 = this.V0[i - 1];
            this.B1 = 0;
        }
        if (z) {
            l1();
        } else {
            this.f1 = C.TIME_UNSET;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean p0(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2, com.google.android.exoplayer2.Format format) {
        boolean z3;
        boolean z4;
        if (this.e1 == C.TIME_UNSET) {
            this.e1 = j;
        }
        long j4 = j3 - this.A1;
        if (z && !z2) {
            s1(mediaCodec, i, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.a1 == this.b1) {
            if (!W0(j5)) {
                return false;
            }
            s1(mediaCodec, i, j4);
            return true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j6 = elapsedRealtime - this.k1;
        if (getState() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f1 == C.TIME_UNSET && j >= this.A1 && (!this.d1 || (z3 && q1(j5, j6)))) {
            long nanoTime = System.nanoTime();
            e1(j4, nanoTime, format, this.n1);
            if (ni8.a >= 21) {
                j1(mediaCodec, i, j4, nanoTime);
                return true;
            }
            i1(mediaCodec, i, j4);
            return true;
        }
        if (z3 && j != this.e1) {
            long nanoTime2 = System.nanoTime();
            tn8 tn8Var = this.Q0;
            long b2 = tn8Var.b(j3, ((j5 - (elapsedRealtime - j2)) * 1000) + nanoTime2);
            long j7 = (b2 - nanoTime2) / 1000;
            if (this.f1 != C.TIME_UNSET) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (o1(j7, j2, z2) && Y0(mediaCodec, i, j4, j, z4)) {
                return false;
            }
            if (p1(j7, j2, z2)) {
                if (z4) {
                    s1(mediaCodec, i, j4);
                    return true;
                }
                P0(mediaCodec, i, j4);
                return true;
            } else if (ni8.a >= 21) {
                if (j7 < 50000) {
                    e1(j4, b2, format, this.n1);
                    j1(mediaCodec, i, j4, b2);
                    return true;
                }
            } else if (j7 < 30000) {
                if (j7 > 11000) {
                    try {
                        Thread.sleep((j7 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                e1(j4, b2, format, this.n1);
                i1(mediaCodec, i, j4);
                return true;
            }
        }
        return false;
    }

    public boolean p1(long j, long j2, boolean z) {
        if (W0(j) && !z) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void q() {
        try {
            super.q();
            Surface surface = this.b1;
            if (surface != null) {
                if (this.a1 == surface) {
                    this.a1 = null;
                }
                surface.release();
                this.b1 = null;
            }
        } catch (Throwable th) {
            if (this.b1 != null) {
                Surface surface2 = this.a1;
                Surface surface3 = this.b1;
                if (surface2 == surface3) {
                    this.a1 = null;
                }
                surface3.release();
                this.b1 = null;
            }
            throw th;
        }
    }

    public boolean q1(long j, long j2) {
        if (W0(j) && j2 > 100000) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void r() {
        super.r();
        this.h1 = 0;
        this.g1 = SystemClock.elapsedRealtime();
        this.k1 = SystemClock.elapsedRealtime() * 1000;
    }

    public final boolean r1(com.google.android.exoplayer2.mediacodec.a aVar) {
        if (ni8.a >= 23 && !this.w1 && !M0(aVar.a) && (!aVar.g || DummySurface.c(this.P0))) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void s() {
        this.f1 = C.TIME_UNSET;
        Z0();
        super.s();
    }

    public void s1(MediaCodec mediaCodec, int i, long j) {
        n68.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        n68.c();
        this.N0.f++;
    }

    @Override // o.p60
    public void t(com.google.android.exoplayer2.Format[] formatArr, long j) {
        if (this.A1 == C.TIME_UNSET) {
            this.A1 = j;
        } else {
            int i = this.B1;
            if (i == this.V0.length) {
                ga4.i("MediaCodecVideoRenderer", "Too many stream changes, so dropping offset: " + this.V0[this.B1 - 1]);
            } else {
                this.B1 = i + 1;
            }
            long[] jArr = this.V0;
            int i2 = this.B1;
            jArr[i2 - 1] = j;
            this.W0[i2 - 1] = this.z1;
        }
        super.t(formatArr, j);
    }

    public void t1(int i) {
        ne1 ne1Var = this.N0;
        ne1Var.g += i;
        this.h1 += i;
        int i2 = this.i1 + i;
        this.i1 = i2;
        ne1Var.h = Math.max(i2, ne1Var.h);
        int i3 = this.T0;
        if (i3 > 0 && this.h1 >= i3) {
            Z0();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void u0() {
        try {
            super.u0();
        } finally {
            this.j1 = 0;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int x(MediaCodec mediaCodec, com.google.android.exoplayer2.mediacodec.a aVar, com.google.android.exoplayer2.Format format, com.google.android.exoplayer2.Format format2) {
        if (aVar.o(format, format2, true)) {
            int i = format2.n;
            a aVar2 = this.X0;
            if (i <= aVar2.a && format2.f178o <= aVar2.b && U0(aVar, format2) <= this.X0.c) {
                if (format.Q(format2)) {
                    return 3;
                }
                return 2;
            }
            return 0;
        }
        return 0;
    }
}
