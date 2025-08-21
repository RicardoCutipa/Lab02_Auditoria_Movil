package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class jg extends cj {
    private static final byte[] b = vf.i("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private int A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private ByteBuffer[] K;
    private ByteBuffer[] L;
    private long M;
    private int N;
    private int O;
    private ByteBuffer P;
    private boolean Q;
    private boolean R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    protected ew a;
    private boolean aa;
    private boolean ab;
    private final ji c;
    private final fe<fg> d;
    private final boolean e;
    private final float f;
    private final ex g;
    private final ex h;
    private final bu i;
    private final vd<bs> j;
    private final ArrayList<Long> k;
    private final MediaCodec.BufferInfo l;
    private bs m;
    private bs n;

    /* renamed from: o  reason: collision with root package name */
    private fd<fg> f156o;
    private fd<fg> p;
    private MediaCrypto q;
    private boolean r;
    private long s;
    private float t;
    private MediaCodec u;
    private bs v;
    private float w;
    private ArrayDeque<jf> x;
    private jh y;
    private jf z;

    public jg(int i, ji jiVar, fe<fg> feVar, boolean z, float f) {
        super(i);
        this.c = (ji) qi.a(jiVar);
        this.d = feVar;
        this.e = z;
        this.f = f;
        this.g = new ex(0);
        this.h = new ex(0);
        this.i = new bu();
        this.j = new vd<>();
        this.k = new ArrayList<>();
        this.l = new MediaCodec.BufferInfo();
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.w = -1.0f;
        this.t = 1.0f;
        this.s = C.TIME_UNSET;
    }

    private final void B() {
        this.N = -1;
        this.g.b = null;
    }

    private final void C() {
        this.O = -1;
        this.P = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x015a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean D() throws com.google.ads.interactivemedia.v3.internal.aw {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.jg.D():boolean");
    }

    private final void M() throws aw {
        if (vf.a < 23) {
            return;
        }
        float a = a(this.t, x());
        float f = this.w;
        if (f != a) {
            if (a == -1.0f) {
                O();
            } else if (f != -1.0f || a > this.f) {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", a);
                this.u.setParameters(bundle);
                this.w = a;
            }
        }
    }

    private final void N() throws aw {
        if (vf.a < 23) {
            O();
        } else if (this.V) {
            this.T = 1;
            this.U = 2;
        } else {
            R();
        }
    }

    private final void O() throws aw {
        if (this.V) {
            this.T = 1;
            this.U = 3;
            return;
        }
        Q();
    }

    private final void P() throws aw {
        int i = this.U;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    this.Y = true;
                    E();
                    return;
                }
                Q();
                return;
            }
            R();
            return;
        }
        K();
    }

    private final void Q() throws aw {
        J();
        F();
    }

    @TargetApi(23)
    private final void R() throws aw {
        fg c = this.p.c();
        if (c == null) {
            Q();
        } else if (at.e.equals(c.a)) {
            Q();
        } else if (!K()) {
            try {
                this.q.setMediaDrmSession(c.b);
                b(this.p);
                this.T = 0;
                this.U = 0;
            } catch (MediaCryptoException e) {
                throw aw.a(e, z());
            }
        }
    }

    private final boolean b(boolean z) throws aw {
        this.h.a();
        int a = a(this.i, this.h, z);
        if (a == -5) {
            b(this.i.a);
            return true;
        } else if (a == -4 && this.h.c()) {
            this.X = true;
            P();
            return false;
        } else {
            return false;
        }
    }

    private final boolean e() {
        if (this.O >= 0) {
            return true;
        }
        return false;
    }

    public void E() throws aw {
    }

    public final void F() throws aw {
        jh a;
        boolean z;
        if (this.u == null && this.m != null) {
            b(this.p);
            String str = this.m.h;
            fd<fg> fdVar = this.f156o;
            if (fdVar != null) {
                if (this.q == null) {
                    fg c = fdVar.c();
                    if (c == null) {
                        if (this.f156o.b() == null) {
                            return;
                        }
                    } else {
                        try {
                            MediaCrypto mediaCrypto = new MediaCrypto(c.a, c.b);
                            this.q = mediaCrypto;
                            if (!c.c && mediaCrypto.requiresSecureDecoderComponent(str)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.r = z;
                        } catch (MediaCryptoException e) {
                            throw aw.a(e, z());
                        }
                    }
                }
                if ("Amazon".equals(vf.c)) {
                    String str2 = vf.d;
                    if ("AFTM".equals(str2) || "AFTB".equals(str2)) {
                        int a2 = this.f156o.a();
                        if (a2 != 1) {
                            if (a2 != 4) {
                                return;
                            }
                        } else {
                            throw aw.a(this.f156o.b(), z());
                        }
                    }
                }
            }
            try {
                MediaCrypto mediaCrypto2 = this.q;
                boolean z2 = this.r;
                if (this.x == null) {
                    try {
                        List<jf> a3 = a(this.c, this.m, z2);
                        if (a3.isEmpty() && z2) {
                            a3 = a(this.c, this.m, false);
                            if (!a3.isEmpty()) {
                                String str3 = this.m.h;
                                String valueOf = String.valueOf(a3);
                                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 99 + valueOf.length());
                                sb.append("Drm session requires secure decoder for ");
                                sb.append(str3);
                                sb.append(", but no secure decoder available. Trying to proceed with ");
                                sb.append(valueOf);
                                sb.append(".");
                                Log.w("MediaCodecRenderer", sb.toString());
                            }
                        }
                        this.x = new ArrayDeque<>(a3);
                        this.y = null;
                    } catch (jm e2) {
                        throw new jh(this.m, e2, z2, -49998);
                    }
                }
                if (!this.x.isEmpty()) {
                    while (this.u == null) {
                        jf peekFirst = this.x.peekFirst();
                        if (a(peekFirst)) {
                            try {
                                a(peekFirst, mediaCrypto2);
                            } catch (Exception e3) {
                                String valueOf2 = String.valueOf(peekFirst);
                                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 30);
                                sb2.append("Failed to initialize decoder: ");
                                sb2.append(valueOf2);
                                uk.a("MediaCodecRenderer", sb2.toString(), e3);
                                this.x.removeFirst();
                                jh jhVar = new jh(this.m, e3, z2, peekFirst.a);
                                if (this.y != null) {
                                    a = this.y.a(jhVar);
                                    this.y = a;
                                } else {
                                    this.y = jhVar;
                                }
                                if (this.x.isEmpty()) {
                                    throw this.y;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    this.x = null;
                    return;
                }
                throw new jh(this.m, (Throwable) null, z2, -49999);
            } catch (jh e4) {
                throw aw.a(e4, z());
            }
        }
    }

    public boolean G() {
        return false;
    }

    public final MediaCodec H() {
        return this.u;
    }

    public final jf I() {
        return this.z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.ads.interactivemedia.v3.internal.fd, android.media.MediaCrypto] */
    public void J() {
        this.x = null;
        this.z = null;
        this.v = null;
        B();
        C();
        d();
        this.Z = false;
        this.M = C.TIME_UNSET;
        this.k.clear();
        try {
            MediaCodec mediaCodec = this.u;
            if (mediaCodec != null) {
                this.a.b++;
                mediaCodec.stop();
                this.u.release();
            }
            this.u = null;
            try {
                MediaCrypto mediaCrypto = this.q;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.u = null;
            try {
                MediaCrypto mediaCrypto2 = this.q;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public final boolean K() throws aw {
        boolean L = L();
        if (L) {
            F();
        }
        return L;
    }

    public boolean L() {
        MediaCodec mediaCodec = this.u;
        if (mediaCodec == null) {
            return false;
        }
        if (this.U != 3 && !this.D && (!this.E || !this.W)) {
            mediaCodec.flush();
            B();
            C();
            this.M = C.TIME_UNSET;
            this.W = false;
            this.V = false;
            this.aa = true;
            this.H = false;
            this.I = false;
            this.Q = false;
            this.Z = false;
            this.k.clear();
            this.T = 0;
            this.U = 0;
            this.S = this.R ? 1 : 0;
            return false;
        }
        J();
        return true;
    }

    public float a(float f, bs[] bsVarArr) {
        return -1.0f;
    }

    public abstract int a(ji jiVar, fe<fg> feVar, bs bsVar) throws jm;

    public abstract void a(jf jfVar, MediaCodec mediaCodec, bs bsVar, MediaCrypto mediaCrypto, float f) throws jm;

    public abstract boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, bs bsVar) throws aw;

    public void c(long j) {
    }

    public final bs d(long j) {
        bs a = this.j.a(j);
        if (a != null) {
            this.n = a;
        }
        return a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public boolean n() {
        if (this.m != null && !this.Z) {
            if (!A() && !e()) {
                if (this.M != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.M) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public boolean o() {
        return this.Y;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public final int s() {
        return 8;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public void t() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public void u() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public void v() {
        this.m = null;
        if (this.p == null && this.f156o == null) {
            L();
        } else {
            w();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public void w() {
        try {
            J();
        } finally {
            a((fd<fg>) null);
        }
    }

    private final void c(fd<fg> fdVar) {
        if (fdVar == null || fdVar == this.p || fdVar == this.f156o) {
            return;
        }
        this.d.c();
    }

    public int a(jf jfVar, bs bsVar, bs bsVar2) {
        return 0;
    }

    private final void d() {
        if (vf.a < 21) {
            this.K = null;
            this.L = null;
        }
    }

    public void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws aw {
    }

    public void a(ex exVar) {
    }

    public void a(String str, long j, long j2) {
    }

    public boolean a(jf jfVar) {
        return true;
    }

    private final void b(fd<fg> fdVar) {
        fd<fg> fdVar2 = this.f156o;
        this.f156o = fdVar;
        c(fdVar2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public final int a(bs bsVar) throws aw {
        try {
            return a(this.c, this.d, bsVar);
        } catch (jm e) {
            throw aw.a(e, z());
        }
    }

    public List<jf> a(ji jiVar, bs bsVar, boolean z) throws jm {
        return jiVar.a(bsVar.h, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public void a(boolean z) throws aw {
        this.a = new ew();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00bb, code lost:
        if (r5.n == r2.n) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(com.google.ads.interactivemedia.v3.internal.bs r5) throws com.google.ads.interactivemedia.v3.internal.aw {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.jg.b(com.google.ads.interactivemedia.v3.internal.bs):void");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public void a(long j, boolean z) throws aw {
        this.X = false;
        this.Y = false;
        K();
        this.j.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj, com.google.ads.interactivemedia.v3.internal.ci
    public final void a(float f) throws aw {
        this.t = f;
        if (this.u == null || this.U == 3 || f() == 0) {
            return;
        }
        M();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public final void a(long j, long j2) throws aw {
        if (this.Y) {
            E();
        } else if (this.m != null || b(true)) {
            F();
            if (this.u != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                qi.b("drainAndFeed");
                do {
                } while (b(j, j2));
                while (D() && (this.s == C.TIME_UNSET || SystemClock.elapsedRealtime() - elapsedRealtime < this.s)) {
                }
                qi.e();
            } else {
                this.a.d += b(j);
                b(false);
            }
            this.a.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x017f, code lost:
        if ("stvm8".equals(r5) == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x018f, code lost:
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r8) == false) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.google.ads.interactivemedia.v3.internal.jf r17, android.media.MediaCrypto r18) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.jg.a(com.google.ads.interactivemedia.v3.internal.jf, android.media.MediaCrypto):void");
    }

    private final boolean b(long j, long j2) throws aw {
        boolean a;
        int dequeueOutputBuffer;
        ByteBuffer byteBuffer;
        boolean z;
        if (!e()) {
            if (this.F && this.W) {
                try {
                    dequeueOutputBuffer = this.u.dequeueOutputBuffer(this.l, 0L);
                } catch (IllegalStateException unused) {
                    P();
                    if (this.Y) {
                        J();
                    }
                    return false;
                }
            } else {
                dequeueOutputBuffer = this.u.dequeueOutputBuffer(this.l, 0L);
            }
            if (dequeueOutputBuffer < 0) {
                if (dequeueOutputBuffer == -2) {
                    MediaFormat outputFormat = this.u.getOutputFormat();
                    if (this.A != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                        this.I = true;
                    } else {
                        if (this.G) {
                            outputFormat.setInteger("channel-count", 1);
                        }
                        a(this.u, outputFormat);
                    }
                    return true;
                } else if (dequeueOutputBuffer == -3) {
                    if (vf.a < 21) {
                        this.L = this.u.getOutputBuffers();
                    }
                    return true;
                } else {
                    if (this.J && (this.X || this.T == 2)) {
                        P();
                    }
                    return false;
                }
            } else if (this.I) {
                this.I = false;
                this.u.releaseOutputBuffer(dequeueOutputBuffer, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.l;
                if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                    P();
                    return false;
                }
                this.O = dequeueOutputBuffer;
                if (vf.a >= 21) {
                    byteBuffer = this.u.getOutputBuffer(dequeueOutputBuffer);
                } else {
                    byteBuffer = this.L[dequeueOutputBuffer];
                }
                this.P = byteBuffer;
                if (byteBuffer != null) {
                    byteBuffer.position(this.l.offset);
                    ByteBuffer byteBuffer2 = this.P;
                    MediaCodec.BufferInfo bufferInfo2 = this.l;
                    byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                }
                long j3 = this.l.presentationTimeUs;
                int size = this.k.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        z = false;
                        break;
                    } else if (this.k.get(i).longValue() == j3) {
                        this.k.remove(i);
                        z = true;
                        break;
                    } else {
                        i++;
                    }
                }
                this.Q = z;
                d(this.l.presentationTimeUs);
            }
        }
        if (this.F && this.W) {
            try {
                MediaCodec mediaCodec = this.u;
                ByteBuffer byteBuffer3 = this.P;
                int i2 = this.O;
                MediaCodec.BufferInfo bufferInfo3 = this.l;
                a = a(j, j2, mediaCodec, byteBuffer3, i2, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.Q, this.n);
            } catch (IllegalStateException unused2) {
                P();
                if (this.Y) {
                    J();
                }
                return false;
            }
        } else {
            MediaCodec mediaCodec2 = this.u;
            ByteBuffer byteBuffer4 = this.P;
            int i3 = this.O;
            MediaCodec.BufferInfo bufferInfo4 = this.l;
            a = a(j, j2, mediaCodec2, byteBuffer4, i3, bufferInfo4.flags, bufferInfo4.presentationTimeUs, this.Q, this.n);
        }
        if (a) {
            c(this.l.presentationTimeUs);
            boolean z2 = (this.l.flags & 4) != 0;
            C();
            if (!z2) {
                return true;
            }
            P();
        }
        return false;
    }

    private final void a(fd<fg> fdVar) {
        fd<fg> fdVar2 = this.p;
        this.p = fdVar;
        c(fdVar2);
    }
}
