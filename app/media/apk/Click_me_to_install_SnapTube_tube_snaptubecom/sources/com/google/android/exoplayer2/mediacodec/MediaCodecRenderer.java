package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import o.ga4;
import o.ju;
import o.k38;
import o.l05;
import o.mx1;
import o.n68;
import o.ne1;
import o.ni8;
import o.p60;
import o.rt2;
import o.yp2;
/* loaded from: classes2.dex */
public abstract class MediaCodecRenderer extends p60 {
    public static final byte[] O0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public MediaCrypto A;
    public int A0;
    public boolean B;
    public boolean B0;
    public long C;
    public boolean C0;
    public float D;
    public boolean D0;
    public MediaCodec E;
    public long E0;
    public Format F;
    public long F0;
    public float G;
    public boolean G0;
    public ArrayDeque H;
    public boolean H0;
    public DecoderInitializationException I;
    public boolean I0;
    public a J;
    public boolean J0;
    public int K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public ne1 N0;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public ByteBuffer[] V;
    public ByteBuffer[] W;
    public long X;
    public int Y;
    public int Z;
    public ByteBuffer f0;
    public final b l;
    public final com.google.android.exoplayer2.drm.a m;
    public final boolean n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f202o;
    public final float p;
    public final DecoderInputBuffer q;
    public final DecoderInputBuffer r;
    public final k38 s;
    public final ArrayList t;
    public final MediaCodec.BufferInfo u;
    public boolean v;
    public boolean v0;
    public Format w;
    public boolean w0;
    public Format x;
    public boolean x0;
    public DrmSession y;
    public int y0;
    public DrmSession z;
    public int z0;

    public MediaCodecRenderer(int i, b bVar, com.google.android.exoplayer2.drm.a aVar, boolean z, boolean z2, float f) {
        super(i);
        this.l = (b) ju.e(bVar);
        this.m = aVar;
        this.n = z;
        this.f202o = z2;
        this.p = f;
        this.q = new DecoderInputBuffer(0);
        this.r = DecoderInputBuffer.p();
        this.s = new k38();
        this.t = new ArrayList();
        this.u = new MediaCodec.BufferInfo();
        this.y0 = 0;
        this.z0 = 0;
        this.A0 = 0;
        this.G = -1.0f;
        this.D = 1.0f;
        this.C = C.TIME_UNSET;
    }

    public static boolean A(String str) {
        int i = ni8.a;
        if (i > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i <= 19) {
                String str2 = ni8.b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean B(String str) {
        if (ni8.a == 21 && "OMX.google.aac.decoder".equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean C(a aVar) {
        String str = aVar.a;
        int i = ni8.a;
        if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || ((i <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(ni8.c) && "AFTS".equals(ni8.d) && aVar.g)))) {
            return true;
        }
        return false;
    }

    public static boolean D(String str) {
        int i = ni8.a;
        if (i >= 18 && ((i != 18 || (!"OMX.SEC.avc.dec".equals(str) && !"OMX.SEC.avc.dec.secure".equals(str))) && (i != 19 || !ni8.d.startsWith("SM-G800") || (!"OMX.Exynos.avc.dec".equals(str) && !"OMX.Exynos.avc.dec.secure".equals(str))))) {
            return false;
        }
        return true;
    }

    public static boolean E(String str, Format format) {
        if (ni8.a <= 18 && format.v == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean F(String str) {
        if (ni8.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean G(String str) {
        if (ni8.a == 29 && "c2.android.aac.decoder".equals(str)) {
            return true;
        }
        return false;
    }

    public static MediaCodec.CryptoInfo X(DecoderInputBuffer decoderInputBuffer, int i) {
        MediaCodec.CryptoInfo a = decoderInputBuffer.b.a();
        if (i == 0) {
            return a;
        }
        if (a.numBytesOfClearData == null) {
            a.numBytesOfClearData = new int[1];
        }
        int[] iArr = a.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return a;
    }

    public static boolean e0(IllegalStateException illegalStateException) {
        if (ni8.a >= 21 && f0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        if (stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
            return true;
        }
        return false;
    }

    public static boolean f0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    public static boolean i0(DrmSession drmSession, Format format) {
        drmSession.getMediaCrypto();
        return true;
    }

    public static boolean z(String str, Format format) {
        if (ni8.a < 21 && format.k.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str)) {
            return true;
        }
        return false;
    }

    public final void A0() {
        this.M0 = true;
    }

    public final void B0(DrmSession drmSession) {
        mx1.a(this.z, drmSession);
        this.z = drmSession;
    }

    public final boolean C0(long j) {
        if (this.C != C.TIME_UNSET && SystemClock.elapsedRealtime() - j >= this.C) {
            return false;
        }
        return true;
    }

    public boolean D0(a aVar) {
        return true;
    }

    public final boolean E0(boolean z) {
        DrmSession drmSession = this.y;
        if (drmSession == null || (!z && (this.n || drmSession.b()))) {
            return false;
        }
        int state = this.y.getState();
        if (state != 1) {
            if (state == 4) {
                return false;
            }
            return true;
        }
        throw g(this.y.getError(), this.w);
    }

    public abstract int F0(b bVar, com.google.android.exoplayer2.drm.a aVar, Format format);

    public final void G0() {
        if (ni8.a < 23) {
            return;
        }
        float U = U(this.D, this.F, k());
        float f = this.G;
        if (f != U) {
            if (U == -1.0f) {
                J();
            } else if (f != -1.0f || U > this.p) {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", U);
                this.E.setParameters(bundle);
                this.G = U;
            }
        }
    }

    public abstract void H(a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f);

    public final void H0() {
        this.z.getMediaCrypto();
        t0();
    }

    public final void I() {
        if (this.B0) {
            this.z0 = 1;
            this.A0 = 1;
        }
    }

    public final Format I0(long j) {
        Format format = (Format) this.s.i(j);
        if (format != null) {
            this.x = format;
        }
        return format;
    }

    public final void J() {
        if (this.B0) {
            this.z0 = 1;
            this.A0 = 3;
            return;
        }
        t0();
    }

    public final void K() {
        if (ni8.a < 23) {
            J();
        } else if (this.B0) {
            this.z0 = 1;
            this.A0 = 2;
        } else {
            H0();
        }
    }

    public final boolean L(long j, long j2) {
        boolean z;
        boolean p0;
        boolean z2;
        int dequeueOutputBuffer;
        boolean z3;
        if (!b0()) {
            if (this.Q && this.C0) {
                try {
                    dequeueOutputBuffer = this.E.dequeueOutputBuffer(this.u, W());
                } catch (IllegalStateException unused) {
                    o0();
                    if (this.H0) {
                        u0();
                    }
                    return false;
                }
            } else {
                dequeueOutputBuffer = this.E.dequeueOutputBuffer(this.u, W());
            }
            if (dequeueOutputBuffer < 0) {
                if (dequeueOutputBuffer == -2) {
                    r0();
                    return true;
                } else if (dequeueOutputBuffer == -3) {
                    q0();
                    return true;
                } else {
                    if (this.U && (this.G0 || this.z0 == 2)) {
                        o0();
                    }
                    return false;
                }
            } else if (this.T) {
                this.T = false;
                this.E.releaseOutputBuffer(dequeueOutputBuffer, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.u;
                if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                    o0();
                    return false;
                }
                this.Z = dequeueOutputBuffer;
                ByteBuffer Z = Z(dequeueOutputBuffer);
                this.f0 = Z;
                if (Z != null) {
                    Z.position(this.u.offset);
                    ByteBuffer byteBuffer = this.f0;
                    MediaCodec.BufferInfo bufferInfo2 = this.u;
                    byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                }
                this.v0 = d0(this.u.presentationTimeUs);
                long j3 = this.F0;
                long j4 = this.u.presentationTimeUs;
                if (j3 == j4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.w0 = z3;
                I0(j4);
            }
        }
        if (this.Q && this.C0) {
            try {
                MediaCodec mediaCodec = this.E;
                ByteBuffer byteBuffer2 = this.f0;
                int i = this.Z;
                MediaCodec.BufferInfo bufferInfo3 = this.u;
                z = false;
                try {
                    p0 = p0(j, j2, mediaCodec, byteBuffer2, i, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.v0, this.w0, this.x);
                } catch (IllegalStateException unused2) {
                    o0();
                    if (this.H0) {
                        u0();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            MediaCodec mediaCodec2 = this.E;
            ByteBuffer byteBuffer3 = this.f0;
            int i2 = this.Z;
            MediaCodec.BufferInfo bufferInfo4 = this.u;
            p0 = p0(j, j2, mediaCodec2, byteBuffer3, i2, bufferInfo4.flags, bufferInfo4.presentationTimeUs, this.v0, this.w0, this.x);
        }
        if (p0) {
            m0(this.u.presentationTimeUs);
            if ((this.u.flags & 4) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            y0();
            if (!z2) {
                return true;
            }
            o0();
        }
        return z;
    }

    public final boolean M() {
        int position;
        int u;
        MediaCodec mediaCodec = this.E;
        if (mediaCodec == null || this.z0 == 2 || this.G0) {
            return false;
        }
        if (this.Y < 0) {
            int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            this.Y = dequeueInputBuffer;
            if (dequeueInputBuffer < 0) {
                return false;
            }
            this.q.c = Y(dequeueInputBuffer);
            this.q.b();
        }
        if (this.z0 == 1) {
            if (!this.U) {
                this.C0 = true;
                this.E.queueInputBuffer(this.Y, 0, 0, 0L, 4);
                x0();
            }
            this.z0 = 2;
            return false;
        } else if (this.S) {
            this.S = false;
            ByteBuffer byteBuffer = this.q.c;
            byte[] bArr = O0;
            byteBuffer.put(bArr);
            this.E.queueInputBuffer(this.Y, 0, bArr.length, 0L, 0);
            x0();
            this.B0 = true;
            return true;
        } else {
            yp2 i = i();
            if (this.I0) {
                u = -4;
                position = 0;
            } else {
                if (this.y0 == 1) {
                    for (int i2 = 0; i2 < this.F.k.size(); i2++) {
                        this.q.c.put((byte[]) this.F.k.get(i2));
                    }
                    this.y0 = 2;
                }
                position = this.q.c.position();
                u = u(i, this.q, false);
            }
            if (hasReadStreamToEnd()) {
                this.F0 = this.E0;
            }
            if (u == -3) {
                return false;
            }
            if (u == -5) {
                if (this.y0 == 2) {
                    this.q.b();
                    this.y0 = 1;
                }
                k0(i);
                return true;
            } else if (this.q.h()) {
                if (this.y0 == 2) {
                    this.q.b();
                    this.y0 = 1;
                }
                this.G0 = true;
                if (!this.B0) {
                    o0();
                    return false;
                }
                try {
                    if (!this.U) {
                        this.C0 = true;
                        this.E.queueInputBuffer(this.Y, 0, 0, 0L, 4);
                        x0();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw g(e, this.w);
                }
            } else if (this.J0 && !this.q.i()) {
                this.q.b();
                if (this.y0 == 2) {
                    this.y0 = 1;
                }
                return true;
            } else {
                this.J0 = false;
                boolean n = this.q.n();
                boolean E0 = E0(n);
                this.I0 = E0;
                if (E0) {
                    return false;
                }
                if (this.M && !n) {
                    l05.b(this.q.c);
                    if (this.q.c.position() == 0) {
                        return true;
                    }
                    this.M = false;
                }
                try {
                    DecoderInputBuffer decoderInputBuffer = this.q;
                    long j = decoderInputBuffer.e;
                    if (decoderInputBuffer.g()) {
                        this.t.add(Long.valueOf(j));
                    }
                    if (this.K0) {
                        this.s.a(j, this.w);
                        this.K0 = false;
                    }
                    this.E0 = Math.max(this.E0, j);
                    this.q.m();
                    if (this.q.f()) {
                        a0(this.q);
                    }
                    n0(this.q);
                    if (n) {
                        this.E.queueSecureInputBuffer(this.Y, 0, X(this.q, position), j, 0);
                    } else {
                        this.E.queueInputBuffer(this.Y, 0, this.q.c.limit(), j, 0);
                    }
                    x0();
                    this.B0 = true;
                    this.y0 = 0;
                    this.N0.c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw g(e2, this.w);
                }
            }
        }
    }

    public final boolean N() {
        boolean O = O();
        if (O) {
            g0();
        }
        return O;
    }

    public boolean O() {
        MediaCodec mediaCodec = this.E;
        if (mediaCodec == null) {
            return false;
        }
        if (this.A0 != 3 && !this.N && ((!this.O || this.D0) && (!this.P || !this.C0))) {
            mediaCodec.flush();
            x0();
            y0();
            this.X = C.TIME_UNSET;
            this.C0 = false;
            this.B0 = false;
            this.J0 = true;
            this.S = false;
            this.T = false;
            this.v0 = false;
            this.w0 = false;
            this.I0 = false;
            this.t.clear();
            this.E0 = C.TIME_UNSET;
            this.F0 = C.TIME_UNSET;
            this.z0 = 0;
            this.A0 = 0;
            this.y0 = this.x0 ? 1 : 0;
            return false;
        }
        u0();
        return true;
    }

    public final List P(boolean z) {
        List V = V(this.l, this.w, z);
        if (V.isEmpty() && z) {
            V = V(this.l, this.w, false);
            if (!V.isEmpty()) {
                ga4.i("MediaCodecRenderer", "Drm session requires secure decoder for " + this.w.i + ", but no secure decoder available. Trying to proceed with " + V + ".");
            }
        }
        return V;
    }

    public final MediaCodec Q() {
        return this.E;
    }

    public final void R(MediaCodec mediaCodec) {
        if (ni8.a < 21) {
            this.V = mediaCodec.getInputBuffers();
            this.W = mediaCodec.getOutputBuffers();
        }
    }

    public final a S() {
        return this.J;
    }

    public boolean T() {
        return false;
    }

    public abstract float U(float f, Format format, Format[] formatArr);

    public abstract List V(b bVar, Format format, boolean z);

    public long W() {
        return 0L;
    }

    public final ByteBuffer Y(int i) {
        if (ni8.a >= 21) {
            return this.E.getInputBuffer(i);
        }
        return this.V[i];
    }

    public final ByteBuffer Z(int i) {
        if (ni8.a >= 21) {
            return this.E.getOutputBuffer(i);
        }
        return this.W[i];
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public final int a(Format format) {
        try {
            return F0(this.l, this.m, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw g(e, format);
        }
    }

    public void a0(DecoderInputBuffer decoderInputBuffer) {
    }

    public final boolean b0() {
        if (this.Z >= 0) {
            return true;
        }
        return false;
    }

    public final void c0(a aVar, MediaCrypto mediaCrypto) {
        float U;
        boolean z;
        long j;
        String str = aVar.a;
        float f = -1.0f;
        if (ni8.a < 23) {
            U = -1.0f;
        } else {
            U = U(this.D, this.w, k());
        }
        if (U > this.p) {
            f = U;
        }
        MediaCodec mediaCodec = null;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            n68.a("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            n68.c();
            n68.a("configureCodec");
            H(aVar, mediaCodec, this.w, mediaCrypto, f);
            n68.c();
            n68.a("startCodec");
            mediaCodec.start();
            n68.c();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            R(mediaCodec);
            this.E = mediaCodec;
            this.J = aVar;
            this.G = f;
            this.F = this.w;
            this.K = y(str);
            this.L = F(str);
            this.M = z(str, this.F);
            this.N = D(str);
            this.O = G(str);
            this.P = A(str);
            this.Q = B(str);
            this.R = E(str, this.F);
            if (!C(aVar) && !T()) {
                z = false;
            } else {
                z = true;
            }
            this.U = z;
            x0();
            y0();
            if (getState() == 2) {
                j = SystemClock.elapsedRealtime() + 1000;
            } else {
                j = -9223372036854775807L;
            }
            this.X = j;
            this.x0 = false;
            this.y0 = 0;
            this.C0 = false;
            this.B0 = false;
            this.E0 = C.TIME_UNSET;
            this.F0 = C.TIME_UNSET;
            this.z0 = 0;
            this.A0 = 0;
            this.S = false;
            this.T = false;
            this.v0 = false;
            this.w0 = false;
            this.J0 = true;
            this.N0.a++;
            j0(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Exception e) {
            if (mediaCodec != null) {
                w0();
                mediaCodec.release();
            }
            throw e;
        }
    }

    @Override // o.p60, com.google.android.exoplayer2.Renderer
    public final void d(float f) {
        this.D = f;
        if (this.E != null && this.A0 != 3 && getState() != 0) {
            G0();
        }
    }

    public final boolean d0(long j) {
        int size = this.t.size();
        for (int i = 0; i < size; i++) {
            if (((Long) this.t.get(i)).longValue() == j) {
                this.t.remove(i);
                return true;
            }
        }
        return false;
    }

    public final void g0() {
        if (this.E == null && this.w != null) {
            z0(this.z);
            String str = this.w.i;
            DrmSession drmSession = this.y;
            if (drmSession != null) {
                if (this.A == null) {
                    drmSession.getMediaCrypto();
                    if (this.y.getError() == null) {
                        return;
                    }
                }
                if (rt2.a) {
                    int state = this.y.getState();
                    if (state != 1) {
                        if (state != 4) {
                            return;
                        }
                    } else {
                        throw g(this.y.getError(), this.w);
                    }
                }
            }
            try {
                h0(this.A, this.B);
            } catch (DecoderInitializationException e) {
                throw g(e, this.w);
            }
        }
    }

    public final void h0(MediaCrypto mediaCrypto, boolean z) {
        if (this.H == null) {
            try {
                List P = P(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.H = arrayDeque;
                if (this.f202o) {
                    arrayDeque.addAll(P);
                } else if (!P.isEmpty()) {
                    this.H.add((a) P.get(0));
                }
                this.I = null;
            } catch (MediaCodecUtil.DecoderQueryException e) {
                throw new DecoderInitializationException(this.w, e, z, -49998);
            }
        }
        if (!this.H.isEmpty()) {
            while (this.E == null) {
                a aVar = (a) this.H.peekFirst();
                if (!D0(aVar)) {
                    return;
                }
                try {
                    c0(aVar, mediaCrypto);
                } catch (Exception e2) {
                    ga4.j("MediaCodecRenderer", "Failed to initialize decoder: " + aVar, e2);
                    this.H.removeFirst();
                    DecoderInitializationException decoderInitializationException = new DecoderInitializationException(this.w, e2, z, aVar);
                    if (this.I == null) {
                        this.I = decoderInitializationException;
                    } else {
                        this.I = this.I.b(decoderInitializationException);
                    }
                    if (this.H.isEmpty()) {
                        throw this.I;
                    }
                }
            }
            this.H = null;
            return;
        }
        throw new DecoderInitializationException(this.w, (Throwable) null, z, -49999);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.H0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        if (this.w != null && !this.I0 && (m() || b0() || (this.X != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.X))) {
            return true;
        }
        return false;
    }

    public abstract void j0(String str, long j, long j2);

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
        if (r1.f178o == r2.f178o) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k0(o.yp2 r5) {
        /*
            r4 = this;
            r0 = 1
            r4.K0 = r0
            com.google.android.exoplayer2.Format r1 = r5.c
            java.lang.Object r1 = o.ju.e(r1)
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r2 = r5.a
            if (r2 == 0) goto L15
            com.google.android.exoplayer2.drm.DrmSession r5 = r5.b
            r4.B0(r5)
            goto L21
        L15:
            com.google.android.exoplayer2.Format r5 = r4.w
            com.google.android.exoplayer2.drm.a r2 = r4.m
            com.google.android.exoplayer2.drm.DrmSession r3 = r4.z
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.l(r5, r1, r2, r3)
            r4.z = r5
        L21:
            r4.w = r1
            android.media.MediaCodec r5 = r4.E
            if (r5 != 0) goto L2b
            r4.g0()
            return
        L2b:
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.z
            if (r5 != 0) goto L33
            com.google.android.exoplayer2.drm.DrmSession r2 = r4.y
            if (r2 != 0) goto L55
        L33:
            if (r5 == 0) goto L39
            com.google.android.exoplayer2.drm.DrmSession r2 = r4.y
            if (r2 == 0) goto L55
        L39:
            com.google.android.exoplayer2.drm.DrmSession r2 = r4.y
            if (r5 == r2) goto L49
            com.google.android.exoplayer2.mediacodec.a r2 = r4.J
            boolean r2 = r2.g
            if (r2 != 0) goto L49
            boolean r5 = i0(r5, r1)
            if (r5 != 0) goto L55
        L49:
            int r5 = o.ni8.a
            r2 = 23
            if (r5 >= r2) goto L59
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.z
            com.google.android.exoplayer2.drm.DrmSession r2 = r4.y
            if (r5 == r2) goto L59
        L55:
            r4.J()
            return
        L59:
            android.media.MediaCodec r5 = r4.E
            com.google.android.exoplayer2.mediacodec.a r2 = r4.J
            com.google.android.exoplayer2.Format r3 = r4.F
            int r5 = r4.x(r5, r2, r3, r1)
            if (r5 == 0) goto Lc8
            if (r5 == r0) goto Lb5
            r2 = 2
            if (r5 == r2) goto L82
            r0 = 3
            if (r5 != r0) goto L7c
            r4.F = r1
            r4.G0()
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.z
            com.google.android.exoplayer2.drm.DrmSession r0 = r4.y
            if (r5 == r0) goto Lcb
            r4.K()
            goto Lcb
        L7c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>()
            throw r5
        L82:
            boolean r5 = r4.L
            if (r5 == 0) goto L8a
            r4.J()
            goto Lcb
        L8a:
            r4.x0 = r0
            r4.y0 = r0
            int r5 = r4.K
            if (r5 == r2) goto La4
            if (r5 != r0) goto La3
            int r5 = r1.n
            com.google.android.exoplayer2.Format r2 = r4.F
            int r3 = r2.n
            if (r5 != r3) goto La3
            int r5 = r1.f178o
            int r2 = r2.f178o
            if (r5 != r2) goto La3
            goto La4
        La3:
            r0 = 0
        La4:
            r4.S = r0
            r4.F = r1
            r4.G0()
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.z
            com.google.android.exoplayer2.drm.DrmSession r0 = r4.y
            if (r5 == r0) goto Lcb
            r4.K()
            goto Lcb
        Lb5:
            r4.F = r1
            r4.G0()
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.z
            com.google.android.exoplayer2.drm.DrmSession r0 = r4.y
            if (r5 == r0) goto Lc4
            r4.K()
            goto Lcb
        Lc4:
            r4.I()
            goto Lcb
        Lc8:
            r4.J()
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.k0(o.yp2):void");
    }

    public abstract void l0(MediaCodec mediaCodec, MediaFormat mediaFormat);

    public abstract void m0(long j);

    @Override // o.p60
    public void n() {
        this.w = null;
        if (this.z == null && this.y == null) {
            O();
        } else {
            q();
        }
    }

    public abstract void n0(DecoderInputBuffer decoderInputBuffer);

    @Override // o.p60
    public void o(boolean z) {
        com.google.android.exoplayer2.drm.a aVar = this.m;
        if (aVar != null && !this.v) {
            this.v = true;
            aVar.prepare();
        }
        this.N0 = new ne1();
    }

    public final void o0() {
        int i = this.A0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    this.H0 = true;
                    v0();
                    return;
                }
                t0();
                return;
            }
            H0();
            return;
        }
        N();
    }

    @Override // o.p60
    public void p(long j, boolean z) {
        this.G0 = false;
        this.H0 = false;
        this.M0 = false;
        N();
        this.s.c();
    }

    public abstract boolean p0(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2, Format format);

    @Override // o.p60
    public void q() {
        try {
            u0();
            B0(null);
            com.google.android.exoplayer2.drm.a aVar = this.m;
            if (aVar != null && this.v) {
                this.v = false;
                aVar.release();
            }
        } catch (Throwable th) {
            B0(null);
            throw th;
        }
    }

    public final void q0() {
        if (ni8.a < 21) {
            this.W = this.E.getOutputBuffers();
        }
    }

    @Override // o.p60
    public void r() {
    }

    public final void r0() {
        this.D0 = true;
        MediaFormat outputFormat = this.E.getOutputFormat();
        if (this.K != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.T = true;
            return;
        }
        if (this.R) {
            outputFormat.setInteger("channel-count", 1);
        }
        l0(this.E, outputFormat);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) {
        if (this.M0) {
            this.M0 = false;
            o0();
        }
        try {
            if (this.H0) {
                v0();
            } else if (this.w == null && !s0(true)) {
            } else {
                g0();
                if (this.E != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    n68.a("drainAndFeed");
                    while (L(j, j2)) {
                    }
                    while (M() && C0(elapsedRealtime)) {
                    }
                    n68.c();
                } else {
                    this.N0.d += v(j);
                    s0(false);
                }
                this.N0.a();
            }
        } catch (IllegalStateException e) {
            if (e0(e)) {
                throw g(e, this.w);
            }
            throw e;
        }
    }

    @Override // o.p60
    public void s() {
    }

    public final boolean s0(boolean z) {
        yp2 i = i();
        this.r.b();
        int u = u(i, this.r, z);
        if (u == -5) {
            k0(i);
            return true;
        } else if (u == -4 && this.r.h()) {
            this.G0 = true;
            o0();
            return false;
        } else {
            return false;
        }
    }

    @Override // o.p60, com.google.android.exoplayer2.RendererCapabilities
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    public final void t0() {
        u0();
        g0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.exoplayer2.drm.DrmSession, android.media.MediaCrypto] */
    public void u0() {
        this.H = null;
        this.J = null;
        this.F = null;
        this.D0 = false;
        x0();
        y0();
        w0();
        this.I0 = false;
        this.X = C.TIME_UNSET;
        this.t.clear();
        this.E0 = C.TIME_UNSET;
        this.F0 = C.TIME_UNSET;
        try {
            MediaCodec mediaCodec = this.E;
            if (mediaCodec != null) {
                this.N0.b++;
                if (!this.L0) {
                    mediaCodec.stop();
                }
                this.E.release();
            }
            this.E = null;
            try {
                MediaCrypto mediaCrypto = this.A;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.E = null;
            try {
                MediaCrypto mediaCrypto2 = this.A;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void v0() {
    }

    public final void w0() {
        if (ni8.a < 21) {
            this.V = null;
            this.W = null;
        }
    }

    public abstract int x(MediaCodec mediaCodec, a aVar, Format format, Format format2);

    public final void x0() {
        this.Y = -1;
        this.q.c = null;
    }

    public final int y(String str) {
        int i = ni8.a;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = ni8.d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i < 24) {
            if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
                String str3 = ni8.b;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    return 1;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public final void y0() {
        this.Z = -1;
        this.f0 = null;
    }

    public final void z0(DrmSession drmSession) {
        mx1.a(this.y, drmSession);
        this.y = drmSession;
    }

    /* loaded from: classes2.dex */
    public static class DecoderInitializationException extends Exception {
        @Nullable
        public final a codecInfo;
        @Nullable
        public final String diagnosticInfo;
        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + format, th, format.i, z, null, a(i), null);
        }

        public static String a(int i) {
            String str;
            if (i < 0) {
                str = "neg_";
            } else {
                str = "";
            }
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + str + Math.abs(i);
        }

        public static String c(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public final DecoderInitializationException b(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, decoderInitializationException);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, a aVar) {
            this("Decoder init failed: " + aVar.a + ", " + format, th, format.i, z, aVar, ni8.a >= 21 ? c(th) : null, null);
        }

        public DecoderInitializationException(String str, Throwable th, String str2, boolean z, a aVar, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z;
            this.codecInfo = aVar;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }
    }
}
