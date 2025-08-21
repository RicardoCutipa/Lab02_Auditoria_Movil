package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class en extends jg implements um {
    private final Context b;
    private final dm c;
    private final dt d;
    private final long[] e;
    private int f;
    private boolean g;
    private boolean h;
    private boolean i;
    private MediaFormat j;
    private int k;
    private int l;
    private int m;
    private int n;

    /* renamed from: o */
    private long f137o;
    private boolean p;
    private boolean q;
    private long r;
    private int s;

    public en(Context context, ji jiVar, Handler handler, dl dlVar) {
        this(context, jiVar, null, false, handler, dlVar);
    }

    public static void B() {
    }

    public static void C() {
    }

    public static void D() {
    }

    private final void M() {
        long a = this.d.a(o());
        if (a != Long.MIN_VALUE) {
            if (!this.q) {
                a = Math.max(this.f137o, a);
            }
            this.f137o = a;
            this.q = false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void E() throws aw {
        try {
            this.d.c();
        } catch (dx e) {
            throw aw.a(e, z());
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final int a(ji jiVar, fe<fg> feVar, bs bsVar) throws jm {
        boolean z;
        String str = bsVar.h;
        if (un.a(str)) {
            int i = vf.a >= 21 ? 32 : 0;
            boolean a = cj.a(feVar, bsVar.k);
            if (a && a(bsVar.s, str) && jiVar.a() != null) {
                return i | 12;
            }
            if ((!MimeTypes.AUDIO_RAW.equals(str) || this.d.a(bsVar.s, bsVar.u)) && this.d.a(bsVar.s, 2)) {
                fa faVar = bsVar.k;
                if (faVar != null) {
                    z = false;
                    for (int i2 = 0; i2 < faVar.b; i2++) {
                        z |= faVar.a(i2).b;
                    }
                } else {
                    z = false;
                }
                List<jf> a2 = jiVar.a(bsVar.h, z);
                if (a2.isEmpty()) {
                    return (!z || jiVar.a(bsVar.h, false).isEmpty()) ? 1 : 2;
                } else if (a) {
                    jf jfVar = a2.get(0);
                    boolean a3 = jfVar.a(bsVar);
                    return ((a3 && jfVar.b(bsVar)) ? 16 : 8) | i | (a3 ? 4 : 3);
                } else {
                    return 2;
                }
            }
            return 1;
        }
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void b(bs bsVar) throws aw {
        int i;
        super.b(bsVar);
        this.c.a(bsVar);
        if (MimeTypes.AUDIO_RAW.equals(bsVar.h)) {
            i = bsVar.u;
        } else {
            i = 2;
        }
        this.k = i;
        this.l = bsVar.s;
        this.m = bsVar.v;
        this.n = bsVar.w;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj, com.google.ads.interactivemedia.v3.internal.ci
    public final um c() {
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final long d() {
        if (f() == 2) {
            M();
        }
        return this.f137o;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final cc e() {
        return this.d.f();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.ci
    public final boolean n() {
        if (!this.d.e() && !super.n()) {
            return false;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.ci
    public final boolean o() {
        if (super.o() && this.d.d()) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void t() {
        super.t();
        this.d.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void u() {
        M();
        this.d.h();
        super.u();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void v() {
        try {
            this.r = C.TIME_UNSET;
            this.s = 0;
            this.d.i();
            try {
                super.v();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.v();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void w() {
        try {
            super.w();
        } finally {
            this.d.j();
        }
    }

    private en(Context context, ji jiVar, fe<fg> feVar, boolean z, Handler handler, dl dlVar) {
        this(context, jiVar, null, false, handler, dlVar, null, new dj[0]);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void c(long j) {
        while (this.s != 0 && j >= this.e[0]) {
            this.d.b();
            int i = this.s - 1;
            this.s = i;
            long[] jArr = this.e;
            System.arraycopy(jArr, 1, jArr, 0, i);
        }
    }

    private en(Context context, ji jiVar, fe<fg> feVar, boolean z, Handler handler, dl dlVar, de deVar, dj... djVarArr) {
        this(context, jiVar, feVar, z, handler, dlVar, new ef(null, djVarArr));
    }

    private en(Context context, ji jiVar, fe<fg> feVar, boolean z, Handler handler, dl dlVar, dt dtVar) {
        super(1, jiVar, feVar, z, 44100.0f);
        this.b = context.getApplicationContext();
        this.d = dtVar;
        this.r = C.TIME_UNSET;
        this.e = new long[10];
        this.c = new dm(handler, dlVar);
        dtVar.a(new dw(this, (byte) 0));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final List<jf> a(ji jiVar, bs bsVar, boolean z) throws jm {
        jf a;
        if (a(bsVar.s, bsVar.h) && (a = jiVar.a()) != null) {
            return Collections.singletonList(a);
        }
        return super.a(jiVar, bsVar, z);
    }

    private final boolean a(int i, String str) {
        return this.d.a(i, un.h(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x00a5, code lost:
        if (r0.startsWith("ms01") == false) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x007f  */
    @Override // com.google.ads.interactivemedia.v3.internal.jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.jf r9, android.media.MediaCodec r10, com.google.ads.interactivemedia.v3.internal.bs r11, android.media.MediaCrypto r12, float r13) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.en.a(com.google.ads.interactivemedia.v3.internal.jf, android.media.MediaCodec, com.google.ads.interactivemedia.v3.internal.bs, android.media.MediaCrypto, float):void");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final int a(jf jfVar, bs bsVar, bs bsVar2) {
        if (a(jfVar, bsVar2) <= this.f && bsVar.v == 0 && bsVar.w == 0 && bsVar2.v == 0 && bsVar2.w == 0) {
            if (jfVar.a(bsVar, bsVar2, true)) {
                return 3;
            }
            if (vf.a((Object) bsVar.h, (Object) bsVar2.h) && bsVar.s == bsVar2.s && bsVar.t == bsVar2.t && bsVar.b(bsVar2)) {
                return 1;
            }
        }
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final float a(float f, bs[] bsVarArr) {
        int i = -1;
        for (bs bsVar : bsVarArr) {
            int i2 = bsVar.t;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void a(String str, long j, long j2) {
        this.c.a(str, j, j2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws aw {
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.j;
        if (mediaFormat2 != null) {
            i = un.h(mediaFormat2.getString(Format.Fields.MIME));
            mediaFormat = this.j;
        } else {
            i = this.k;
        }
        int i3 = i;
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.h && integer == 6 && (i2 = this.l) < 6) {
            iArr = new int[i2];
            for (int i4 = 0; i4 < this.l; i4++) {
                iArr[i4] = i4;
            }
        } else {
            iArr = null;
        }
        try {
            this.d.a(i3, integer, integer2, 0, iArr, this.m, this.n);
        } catch (du e) {
            throw aw.a(e, z());
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void a(boolean z) throws aw {
        super.a(z);
        this.c.a(((jg) this).a);
        int i = y().b;
        if (i != 0) {
            this.d.a(i);
        } else {
            this.d.g();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj
    public final void a(bs[] bsVarArr, long j) throws aw {
        super.a(bsVarArr, j);
        if (this.r != C.TIME_UNSET) {
            int i = this.s;
            long[] jArr = this.e;
            if (i == jArr.length) {
                long j2 = jArr[i - 1];
                StringBuilder sb = new StringBuilder(67);
                sb.append("Too many stream changes, so dropping change at ");
                sb.append(j2);
                Log.w("MediaCodecAudioRenderer", sb.toString());
            } else {
                this.s = i + 1;
            }
            this.e[this.s - 1] = this.r;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg, com.google.ads.interactivemedia.v3.internal.cj
    public final void a(long j, boolean z) throws aw {
        super.a(j, z);
        this.d.i();
        this.f137o = j;
        this.p = true;
        this.q = true;
        this.r = C.TIME_UNSET;
        this.s = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final cc a(cc ccVar) {
        return this.d.a(ccVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final void a(ex exVar) {
        if (this.p && !exVar.b()) {
            if (Math.abs(exVar.c - this.f137o) > 500000) {
                this.f137o = exVar.c;
            }
            this.p = false;
        }
        this.r = Math.max(exVar.c, this.r);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jg
    public final boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, bs bsVar) throws aw {
        if (this.i && j3 == 0 && (i2 & 4) != 0) {
            long j4 = this.r;
            if (j4 != C.TIME_UNSET) {
                j3 = j4;
            }
        }
        if (this.g && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } else if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            ((jg) this).a.f++;
            this.d.b();
            return true;
        } else {
            try {
                if (this.d.a(byteBuffer, j3)) {
                    mediaCodec.releaseOutputBuffer(i, false);
                    ((jg) this).a.e++;
                    return true;
                }
                return false;
            } catch (dv | dx e) {
                throw aw.a(e, z());
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cj, com.google.ads.interactivemedia.v3.internal.ci
    public final void a(int i, Object obj) throws aw {
        if (i == 2) {
            this.d.a(((Float) obj).floatValue());
        } else if (i == 3) {
            this.d.a((dc) obj);
        } else if (i != 5) {
            super.a(i, obj);
        } else {
            this.d.a((ec) obj);
        }
    }

    private final int a(jf jfVar, bs bsVar) {
        int i;
        if (!"OMX.google.raw.decoder".equals(jfVar.a) || (i = vf.a) >= 24 || (i == 23 && vf.c(this.b))) {
            return bsVar.i;
        }
        return -1;
    }

    public static /* synthetic */ boolean a(en enVar, boolean z) {
        enVar.q = true;
        return true;
    }
}
