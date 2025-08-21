package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.List;
/* loaded from: classes2.dex */
public class vo extends jg {
    private static final int[] c = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean d;
    private static boolean e;
    private int A;
    private float B;
    private int C;
    private int D;
    private int E;
    private float F;
    private int G;
    private int H;
    private int I;
    private float J;
    private boolean K;
    private int L;
    private long M;
    private long N;
    private int O;
    private vp P;
    b b;
    private final Context f;
    private final vq g;
    private final vv h;
    private final long i;
    private final int j;
    private final boolean k;
    private final long[] l;
    private final long[] m;
    private a n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f176o;
    private Surface p;
    private Surface q;
    private int r;
    private boolean s;
    private long t;
    private long u;
    private long v;
    private int w;
    private int x;
    private int y;
    private long z;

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

    public vo(Context context, ji jiVar, long j, Handler handler, vu vuVar, int i) {
        this(context, jiVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, false, handler, vuVar, 50);
    }

    private final void B() {
        if (!this.s) {
            this.s = true;
            this.h.a(this.p);
        }
    }

    private final void C() {
        this.G = -1;
        this.H = -1;
        this.J = -1.0f;
        this.I = -1;
    }

    private final void D() {
        int i = this.C;
        if (i != -1 || this.D != -1) {
            if (this.G != i || this.H != this.D || this.I != this.E || this.J != this.F) {
                this.h.a(i, this.D, this.E, this.F);
                this.G = this.C;
                this.H = this.D;
                this.I = this.E;
                this.J = this.F;
            }
        }
    }

    private final void M() {
        int i = this.G;
        if (i != -1 || this.H != -1) {
            this.h.a(i, this.H, this.I, this.J);
        }
    }

    private final void N() {
        if (this.w > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.h.a(this.w, elapsedRealtime - this.v);
            this.w = 0;
            this.v = elapsedRealtime;
        }
    }

    private final void d() {
        long j;
        if (this.i > 0) {
            j = SystemClock.elapsedRealtime() + this.i;
        } else {
            j = C.TIME_UNSET;
        }
        this.u = j;
    }

    private static boolean f(long j) {
        return j < -30000;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final boolean G() {
        return this.K;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void J() {
        try {
            super.J();
        } finally {
            this.y = 0;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final boolean L() {
        try {
            return super.L();
        } finally {
            this.y = 0;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final int a(ji jiVar, fe<fg> feVar, bs bsVar) throws jm {
        boolean z;
        if (un.b(bsVar.h)) {
            fa faVar = bsVar.k;
            if (faVar != null) {
                z = false;
                for (int i = 0; i < faVar.b; i++) {
                    z |= faVar.a(i).b;
                }
            } else {
                z = false;
            }
            List<jf> a2 = jiVar.a(bsVar.h, z);
            if (a2.isEmpty()) {
                return (!z || jiVar.a(bsVar.h, false).isEmpty()) ? 1 : 2;
            } else if (cj.a(feVar, faVar)) {
                jf jfVar = a2.get(0);
                return (jfVar.a(bsVar) ? 4 : 3) | (jfVar.b(bsVar) ? 16 : 8) | (jfVar.c ? 32 : 0);
            } else {
                return 2;
            }
        }
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void b(bs bsVar) throws aw {
        super.b(bsVar);
        this.h.a(bsVar);
        this.B = bsVar.q;
        this.A = bsVar.p;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void c(long j) {
        this.y--;
        while (true) {
            int i = this.O;
            if (i != 0 && j >= this.m[0]) {
                long[] jArr = this.l;
                this.N = jArr[0];
                int i2 = i - 1;
                this.O = i2;
                System.arraycopy(jArr, 1, jArr, 0, i2);
                long[] jArr2 = this.m;
                System.arraycopy(jArr2, 1, jArr2, 0, this.O);
            } else {
                return;
            }
        }
    }

    public final void e(long j) {
        bs d2 = d(j);
        if (d2 != null) {
            a(H(), d2.m, d2.n);
        }
        D();
        B();
        c(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.ci
    public final boolean n() {
        Surface surface;
        if (super.n() && (this.s || (((surface = this.q) != null && this.p == surface) || H() == null || this.K))) {
            this.u = C.TIME_UNSET;
            return true;
        } else if (this.u == C.TIME_UNSET) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.u) {
                return true;
            }
            this.u = C.TIME_UNSET;
            return false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void t() {
        super.t();
        this.w = 0;
        this.v = SystemClock.elapsedRealtime();
        this.z = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void u() {
        this.u = C.TIME_UNSET;
        N();
        super.u();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void v() {
        this.M = C.TIME_UNSET;
        this.N = C.TIME_UNSET;
        this.O = 0;
        C();
        e();
        this.g.b();
        this.b = null;
        try {
            super.v();
        } finally {
            this.h.b(((jg) this).a);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void w() {
        try {
            super.w();
            Surface surface = this.q;
            if (surface != null) {
                if (this.p == surface) {
                    this.p = null;
                }
                surface.release();
                this.q = null;
            }
        } catch (Throwable th) {
            if (this.q != null) {
                Surface surface2 = this.p;
                Surface surface3 = this.q;
                if (surface2 == surface3) {
                    this.p = null;
                }
                surface3.release();
                this.q = null;
            }
            throw th;
        }
    }

    @TargetApi(23)
    /* loaded from: classes2.dex */
    public final class b implements MediaCodec.OnFrameRenderedListener {
        private b(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
            vo voVar = vo.this;
            if (this != voVar.b) {
                return;
            }
            voVar.e(j);
        }

        public /* synthetic */ b(vo voVar, MediaCodec mediaCodec, byte b) {
            this(mediaCodec);
        }
    }

    private vo(Context context, ji jiVar, long j, fe<fg> feVar, boolean z, Handler handler, vu vuVar, int i) {
        super(2, jiVar, null, false, 30.0f);
        this.i = j;
        this.j = i;
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext;
        this.g = new vq(applicationContext);
        this.h = new vv(handler, vuVar);
        this.k = "NVIDIA".equals(vf.c);
        this.l = new long[10];
        this.m = new long[10];
        this.N = C.TIME_UNSET;
        this.M = C.TIME_UNSET;
        this.u = C.TIME_UNSET;
        this.C = -1;
        this.D = -1;
        this.F = -1.0f;
        this.B = -1.0f;
        this.r = 1;
        C();
    }

    private final void b(int i) {
        ew ewVar = ((jg) this).a;
        ewVar.g += i;
        this.w += i;
        int i2 = this.x + i;
        this.x = i2;
        ewVar.h = Math.max(i2, ewVar.h);
        int i3 = this.j;
        if (i3 <= 0 || this.w < i3) {
            return;
        }
        N();
    }

    private final void e() {
        MediaCodec H;
        this.s = false;
        if (vf.a < 23 || !this.K || (H = H()) == null) {
            return;
        }
        this.b = new b(this, H, (byte) 0);
    }

    private final void b(MediaCodec mediaCodec, int i) {
        D();
        qi.b("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        qi.e();
        this.z = SystemClock.elapsedRealtime() * 1000;
        ((jg) this).a.e++;
        this.x = 0;
        B();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void a(boolean z) throws aw {
        super.a(z);
        int i = this.L;
        int i2 = y().b;
        this.L = i2;
        this.K = i2 != 0;
        if (i2 != i) {
            J();
        }
        this.h.a(((jg) this).a);
        this.g.a();
    }

    private final boolean b(jf jfVar) {
        if (vf.a < 23 || this.K || a(jfVar.a)) {
            return false;
        }
        return !jfVar.d || vl.a(this.f);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public final void a(bs[] bsVarArr, long j) throws aw {
        if (this.N == C.TIME_UNSET) {
            this.N = j;
        } else {
            int i = this.O;
            long[] jArr = this.l;
            if (i == jArr.length) {
                long j2 = jArr[i - 1];
                StringBuilder sb = new StringBuilder(65);
                sb.append("Too many stream changes, so dropping offset: ");
                sb.append(j2);
                Log.w("MediaCodecVideoRenderer", sb.toString());
            } else {
                this.O = i + 1;
            }
            long[] jArr2 = this.l;
            int i2 = this.O;
            jArr2[i2 - 1] = j;
            this.m[i2 - 1] = this.M;
        }
        super.a(bsVarArr, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void a(long j, boolean z) throws aw {
        super.a(j, z);
        e();
        this.t = C.TIME_UNSET;
        this.x = 0;
        this.M = C.TIME_UNSET;
        int i = this.O;
        if (i != 0) {
            this.N = this.l[i - 1];
            this.O = 0;
        }
        if (z) {
            d();
        } else {
            this.u = C.TIME_UNSET;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj, com.google.ads.interactivemedia.v3.internal.ci
    public final void a(int i, Object obj) throws aw {
        if (i != 1) {
            if (i != 4) {
                if (i == 6) {
                    this.P = (vp) obj;
                    return;
                } else {
                    super.a(i, obj);
                    return;
                }
            }
            this.r = ((Integer) obj).intValue();
            MediaCodec H = H();
            if (H != null) {
                H.setVideoScalingMode(this.r);
                return;
            }
            return;
        }
        Surface surface = (Surface) obj;
        if (surface == null) {
            Surface surface2 = this.q;
            if (surface2 != null) {
                surface = surface2;
            } else {
                jf I = I();
                if (I != null && b(I)) {
                    surface = vl.a(this.f, I.d);
                    this.q = surface;
                }
            }
        }
        if (this.p != surface) {
            this.p = surface;
            int f = f();
            MediaCodec H2 = H();
            if (H2 != null) {
                if (vf.a >= 23 && surface != null && !this.f176o) {
                    H2.setOutputSurface(surface);
                } else {
                    J();
                    F();
                }
            }
            if (surface != null && surface != this.q) {
                M();
                e();
                if (f == 2) {
                    d();
                    return;
                }
                return;
            }
            C();
            e();
        } else if (surface == null || surface == this.q) {
        } else {
            M();
            if (this.s) {
                this.h.a(this.p);
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final boolean a(jf jfVar) {
        return this.p != null || b(jfVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void a(jf jfVar, MediaCodec mediaCodec, bs bsVar, MediaCrypto mediaCrypto, float f) throws jm {
        a aVar;
        Point point;
        Point point2;
        boolean z;
        Pair<Integer, Integer> a2;
        int a3;
        bs[] x = x();
        int i = bsVar.m;
        int i2 = bsVar.n;
        int a4 = a(jfVar, bsVar);
        boolean z2 = false;
        if (x.length == 1) {
            if (a4 != -1 && (a3 = a(jfVar, bsVar.h, bsVar.m, bsVar.n)) != -1) {
                a4 = Math.min((int) (a4 * 1.5f), a3);
            }
            aVar = new a(i, i2, a4);
        } else {
            int length = x.length;
            int i3 = 0;
            boolean z3 = false;
            while (i3 < length) {
                bs bsVar2 = x[i3];
                if (jfVar.a(bsVar, bsVar2, z2)) {
                    int i4 = bsVar2.m;
                    z3 |= i4 == -1 || bsVar2.n == -1;
                    i = Math.max(i, i4);
                    i2 = Math.max(i2, bsVar2.n);
                    a4 = Math.max(a4, a(jfVar, bsVar2));
                }
                i3++;
                z2 = false;
            }
            if (z3) {
                StringBuilder sb = new StringBuilder(66);
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(i);
                sb.append(SnapAdConstants.KEY_X);
                sb.append(i2);
                Log.w("MediaCodecVideoRenderer", sb.toString());
                int i5 = bsVar.n;
                int i6 = bsVar.m;
                boolean z4 = i5 > i6;
                int i7 = z4 ? i5 : i6;
                if (z4) {
                    i5 = i6;
                }
                float f2 = i5 / i7;
                int[] iArr = c;
                int length2 = iArr.length;
                int i8 = 0;
                while (true) {
                    point = null;
                    if (i8 >= length2) {
                        break;
                    }
                    int i9 = length2;
                    int i10 = iArr[i8];
                    int[] iArr2 = iArr;
                    int i11 = (int) (i10 * f2);
                    if (i10 <= i7 || i11 <= i5) {
                        break;
                    }
                    int i12 = i5;
                    float f3 = f2;
                    if (vf.a >= 21) {
                        int i13 = z4 ? i11 : i10;
                        if (!z4) {
                            i10 = i11;
                        }
                        Point a5 = jfVar.a(i13, i10);
                        point = a5;
                        if (jfVar.a(a5.x, a5.y, bsVar.f133o)) {
                            break;
                        }
                    } else {
                        int a6 = vf.a(i10, 16) << 4;
                        int a7 = vf.a(i11, 16) << 4;
                        if (a6 * a7 <= jl.b()) {
                            int i14 = z4 ? a7 : a6;
                            if (!z4) {
                                a6 = a7;
                            }
                            point2 = new Point(i14, a6);
                        }
                    }
                    i8++;
                    length2 = i9;
                    iArr = iArr2;
                    i5 = i12;
                    f2 = f3;
                }
                point2 = point;
                if (point2 != null) {
                    i = Math.max(i, point2.x);
                    i2 = Math.max(i2, point2.y);
                    a4 = Math.max(a4, a(jfVar, bsVar.h, i, i2));
                    StringBuilder sb2 = new StringBuilder(57);
                    sb2.append("Codec max resolution adjusted to: ");
                    sb2.append(i);
                    sb2.append(SnapAdConstants.KEY_X);
                    sb2.append(i2);
                    Log.w("MediaCodecVideoRenderer", sb2.toString());
                }
            }
            aVar = new a(i, i2, a4);
        }
        this.n = aVar;
        boolean z5 = this.k;
        int i15 = this.L;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(Format.Fields.MIME, bsVar.h);
        mediaFormat.setInteger("width", bsVar.m);
        mediaFormat.setInteger("height", bsVar.n);
        ho.a(mediaFormat, bsVar.j);
        ho.a(mediaFormat, "frame-rate", bsVar.f133o);
        ho.a(mediaFormat, "rotation-degrees", bsVar.p);
        ho.a(mediaFormat, bsVar.r);
        if ("video/dolby-vision".equals(bsVar.h) && (a2 = jl.a(bsVar.e)) != null) {
            ho.a(mediaFormat, Scopes.PROFILE, ((Integer) a2.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.a);
        mediaFormat.setInteger("max-height", aVar.b);
        ho.a(mediaFormat, "max-input-size", aVar.c);
        int i16 = vf.a;
        if (i16 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z5) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i15 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i15);
        }
        if (this.p == null) {
            qi.c(b(jfVar));
            if (this.q == null) {
                this.q = vl.a(this.f, jfVar.d);
            }
            this.p = this.q;
        }
        mediaCodec.configure(mediaFormat, this.p, mediaCrypto, 0);
        if (i16 < 23 || !this.K) {
            return;
        }
        this.b = new b(this, mediaCodec, (byte) 0);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final int a(jf jfVar, bs bsVar, bs bsVar2) {
        if (jfVar.a(bsVar, bsVar2, true)) {
            int i = bsVar2.m;
            a aVar = this.n;
            if (i > aVar.a || bsVar2.n > aVar.b || a(jfVar, bsVar2) > this.n.c) {
                return 0;
            }
            return bsVar.b(bsVar2) ? 3 : 2;
        }
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final float a(float f, bs[] bsVarArr) {
        float f2 = -1.0f;
        for (bs bsVar : bsVarArr) {
            float f3 = bsVar.f133o;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void a(String str, long j, long j2) {
        this.h.a(str, j, j2);
        this.f176o = a(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void a(ex exVar) {
        this.y++;
        this.M = Math.max(exVar.c, this.M);
        if (vf.a >= 23 || !this.K) {
            return;
        }
        e(exVar.c);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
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
        a(mediaCodec, integer, integer2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
        if (r4 > 100000) goto L60;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(long r22, long r24, android.media.MediaCodec r26, java.nio.ByteBuffer r27, int r28, int r29, long r30, boolean r32, com.google.ads.interactivemedia.v3.internal.bs r33) throws com.google.ads.interactivemedia.v3.internal.aw {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.vo.a(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean, com.google.ads.interactivemedia.v3.internal.bs):boolean");
    }

    private final void a(MediaCodec mediaCodec, int i, int i2) {
        this.C = i;
        this.D = i2;
        float f = this.B;
        this.F = f;
        if (vf.a >= 21) {
            int i3 = this.A;
            if (i3 == 90 || i3 == 270) {
                this.C = i2;
                this.D = i;
                this.F = 1.0f / f;
            }
        } else {
            this.E = this.A;
        }
        mediaCodec.setVideoScalingMode(this.r);
    }

    private final void a(long j, long j2, bs bsVar) {
        vp vpVar = this.P;
        if (vpVar != null) {
            vpVar.a();
        }
    }

    private final void a(MediaCodec mediaCodec, int i) {
        qi.b("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        qi.e();
        ((jg) this).a.f++;
    }

    @TargetApi(21)
    private final void a(MediaCodec mediaCodec, int i, long j) {
        D();
        qi.b("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j);
        qi.e();
        this.z = SystemClock.elapsedRealtime() * 1000;
        ((jg) this).a.e++;
        this.x = 0;
        B();
    }

    private static int a(jf jfVar, bs bsVar) {
        if (bsVar.i != -1) {
            int size = bsVar.j.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += bsVar.j.get(i2).length;
            }
            return bsVar.i + i;
        }
        return a(jfVar, bsVar.h, bsVar.m, bsVar.n);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static int a(jf jfVar, String str, int i, int i2) {
        char c2;
        int i3;
        int i4 = 4;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals(MimeTypes.VIDEO_H263)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1662541442:
                if (str.equals(MimeTypes.VIDEO_H265)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1187890754:
                if (str.equals(MimeTypes.VIDEO_MP4V)) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 1331836730:
                if (str.equals(MimeTypes.VIDEO_H264)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 1599127256:
                if (str.equals(MimeTypes.VIDEO_VP8)) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1599127257:
                if (str.equals(MimeTypes.VIDEO_VP9)) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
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
                String str2 = vf.d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(vf.c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !jfVar.d)))) {
                    i3 = (vf.a(i, 16) * vf.a(i2, 16)) << 8;
                    i4 = 2;
                    break;
                } else {
                    return -1;
                }
                break;
            default:
                return -1;
        }
        return (i3 * 3) / (i4 * 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:412:0x062b A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 2342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.vo.a(java.lang.String):boolean");
    }
}
