package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.d;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.m;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o.ar6;
import o.bo7;
import o.dg;
import o.em5;
import o.h17;
import o.i17;
import o.ju;
import o.mb2;
import o.ni8;
import o.o01;
import o.on4;
import o.t44;
import o.tb2;
import o.vf1;
import o.x68;
import o.y06;
import o.yp2;
import o.ys4;
/* loaded from: classes2.dex */
public final class j implements com.google.android.exoplayer2.source.f, tb2, Loader.b, Loader.f, m.b {
    public static final Map M = w();
    public static final Format N = Format.E("icy", "application/x-icy", Long.MAX_VALUE);
    public boolean A;
    public boolean B;
    public int C;
    public boolean F;
    public long G;
    public boolean I;
    public int J;
    public boolean K;
    public boolean L;
    public final Uri a;
    public final com.google.android.exoplayer2.upstream.a b;
    public final com.google.android.exoplayer2.drm.a c;
    public final t44 d;
    public final h.a e;
    public final c f;
    public final dg g;
    public final String h;
    public final long i;
    public final b k;
    public f.a p;
    public h17 q;
    public IcyHeaders r;
    public boolean u;
    public boolean v;
    public d w;
    public boolean x;
    public boolean z;
    public final Loader j = new Loader("Loader:ProgressiveMediaPeriod");
    public final o01 l = new o01();
    public final Runnable m = new Runnable() { // from class: o.y56
        @Override // java.lang.Runnable
        public final void run() {
            com.google.android.exoplayer2.source.j.this.E();
        }
    };
    public final Runnable n = new Runnable() { // from class: o.z56
        @Override // java.lang.Runnable
        public final void run() {
            com.google.android.exoplayer2.source.j.this.D();
        }
    };

    /* renamed from: o  reason: collision with root package name */
    public final Handler f211o = new Handler();
    public f[] t = new f[0];
    public m[] s = new m[0];
    public long H = C.TIME_UNSET;
    public long E = -1;
    public long D = C.TIME_UNSET;
    public int y = 1;

    /* loaded from: classes2.dex */
    public final class a implements Loader.e, d.a {
        public final Uri a;
        public final bo7 b;
        public final b c;
        public final tb2 d;
        public final o01 e;
        public volatile boolean g;
        public long i;
        public x68 l;
        public boolean m;
        public final y06 f = new y06();
        public boolean h = true;
        public long k = -1;
        public DataSpec j = g(0);

        public a(Uri uri, com.google.android.exoplayer2.upstream.a aVar, b bVar, tb2 tb2Var, o01 o01Var) {
            this.a = uri;
            this.b = new bo7(aVar);
            this.c = bVar;
            this.d = tb2Var;
            this.e = o01Var;
        }

        @Override // com.google.android.exoplayer2.source.d.a
        public void a(em5 em5Var) {
            long max;
            if (!this.m) {
                max = this.i;
            } else {
                max = Math.max(j.this.y(), this.i);
            }
            long j = max;
            int a = em5Var.a();
            x68 x68Var = (x68) ju.e(this.l);
            x68Var.d(em5Var, a);
            x68Var.a(j, 1, a, 0, null);
            this.m = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void cancelLoad() {
            this.g = true;
        }

        public final DataSpec g(long j) {
            return new DataSpec(this.a, j, -1L, j.this.h, 6, j.M);
        }

        public final void h(long j, long j2) {
            this.f.a = j;
            this.i = j2;
            this.h = true;
            this.m = false;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void load() {
            long j;
            Uri uri;
            vf1 vf1Var;
            int i = 0;
            while (i == 0 && !this.g) {
                vf1 vf1Var2 = null;
                try {
                    j = this.f.a;
                    DataSpec g = g(j);
                    this.j = g;
                    long a = this.b.a(g);
                    this.k = a;
                    if (a != -1) {
                        this.k = a + j;
                    }
                    uri = (Uri) ju.e(this.b.getUri());
                    j.this.r = IcyHeaders.a(this.b.getResponseHeaders());
                    com.google.android.exoplayer2.upstream.a aVar = this.b;
                    if (j.this.r != null && j.this.r.f != -1) {
                        aVar = new com.google.android.exoplayer2.source.d(this.b, j.this.r.f, this);
                        x68 A = j.this.A();
                        this.l = A;
                        A.c(j.N);
                    }
                    vf1Var = new vf1(aVar, j, this.k);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    Extractor b = this.c.b(vf1Var, this.d, uri);
                    if (j.this.r != null && (b instanceof Mp3Extractor)) {
                        ((Mp3Extractor) b).f();
                    }
                    if (this.h) {
                        b.seek(j, this.i);
                        this.h = false;
                    }
                    while (i == 0 && !this.g) {
                        this.e.a();
                        i = b.d(vf1Var, this.f);
                        if (vf1Var.getPosition() > j.this.i + j) {
                            j = vf1Var.getPosition();
                            this.e.b();
                            j.this.f211o.post(j.this.n);
                        }
                    }
                    if (i == 1) {
                        i = 0;
                    } else {
                        this.f.a = vf1Var.getPosition();
                    }
                    ni8.n(this.b);
                } catch (Throwable th2) {
                    th = th2;
                    vf1Var2 = vf1Var;
                    if (i != 1 && vf1Var2 != null) {
                        this.f.a = vf1Var2.getPosition();
                    }
                    ni8.n(this.b);
                    throw th;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final Extractor[] a;
        public Extractor b;

        public b(Extractor[] extractorArr) {
            this.a = extractorArr;
        }

        public void a() {
            Extractor extractor = this.b;
            if (extractor != null) {
                extractor.release();
                this.b = null;
            }
        }

        public Extractor b(mb2 mb2Var, tb2 tb2Var, Uri uri) {
            Extractor extractor = this.b;
            if (extractor != null) {
                return extractor;
            }
            Extractor[] extractorArr = this.a;
            int i = 0;
            if (extractorArr.length == 1) {
                this.b = extractorArr[0];
            } else {
                int length = extractorArr.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Extractor extractor2 = extractorArr[i];
                    try {
                        if (extractor2.a(mb2Var)) {
                            this.b = extractor2;
                            mb2Var.resetPeekPosition();
                            break;
                        }
                    } catch (EOFException unused) {
                    } catch (Throwable th) {
                        mb2Var.resetPeekPosition();
                        throw th;
                    }
                    mb2Var.resetPeekPosition();
                    i++;
                }
                if (this.b == null) {
                    throw new UnrecognizedInputFormatException("None of the available extractors (" + ni8.G(this.a) + ") could read the stream.", uri);
                }
            }
            this.b.b(tb2Var);
            return this.b;
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void k(long j, boolean z, boolean z2);
    }

    /* loaded from: classes2.dex */
    public static final class d {
        public final h17 a;
        public final TrackGroupArray b;
        public final boolean[] c;
        public final boolean[] d;
        public final boolean[] e;

        public d(h17 h17Var, TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.a = h17Var;
            this.b = trackGroupArray;
            this.c = zArr;
            int i = trackGroupArray.a;
            this.d = new boolean[i];
            this.e = new boolean[i];
        }
    }

    /* loaded from: classes2.dex */
    public final class e implements ar6 {
        public final int a;

        public e(int i) {
            this.a = i;
        }

        @Override // o.ar6
        public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
            return j.this.N(this.a, yp2Var, decoderInputBuffer, z);
        }

        @Override // o.ar6
        public boolean isReady() {
            return j.this.C(this.a);
        }

        @Override // o.ar6
        public void maybeThrowError() {
            j.this.I(this.a);
        }

        @Override // o.ar6
        public int skipData(long j) {
            return j.this.Q(this.a, j);
        }
    }

    /* loaded from: classes2.dex */
    public static final class f {
        public final int a;
        public final boolean b;

        public f(int i, boolean z) {
            this.a = i;
            this.b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            if (this.a == fVar.a && this.b == fVar.b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.a * 31) + (this.b ? 1 : 0);
        }
    }

    public j(Uri uri, com.google.android.exoplayer2.upstream.a aVar, Extractor[] extractorArr, com.google.android.exoplayer2.drm.a aVar2, t44 t44Var, h.a aVar3, c cVar, dg dgVar, String str, int i) {
        this.a = uri;
        this.b = aVar;
        this.c = aVar2;
        this.d = t44Var;
        this.e = aVar3;
        this.f = cVar;
        this.g = dgVar;
        this.h = str;
        this.i = i;
        this.k = new b(extractorArr);
        aVar3.I();
    }

    private boolean B() {
        if (this.H != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    public static Map w() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(hashMap);
    }

    public x68 A() {
        return M(new f(0, true));
    }

    public boolean C(int i) {
        if (!S() && this.s[i].E(this.K)) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void D() {
        if (!this.L) {
            ((f.a) ju.e(this.p)).e(this);
        }
    }

    public final void E() {
        int i;
        boolean z;
        Metadata a2;
        int i2;
        boolean z2 = false;
        h17 h17Var = this.q;
        if (!this.L && !this.v && this.u && h17Var != null) {
            for (m mVar : this.s) {
                if (mVar.z() == null) {
                    return;
                }
            }
            this.l.b();
            int length = this.s.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            boolean[] zArr = new boolean[length];
            this.D = h17Var.getDurationUs();
            for (int i3 = 0; i3 < length; i3++) {
                Format z3 = this.s[i3].z();
                String str = z3.i;
                boolean l = ys4.l(str);
                if (!l && !ys4.n(str)) {
                    z = false;
                } else {
                    z = true;
                }
                zArr[i3] = z;
                this.x = z | this.x;
                IcyHeaders icyHeaders = this.r;
                if (icyHeaders != null) {
                    if (l || this.t[i3].b) {
                        Metadata metadata = z3.g;
                        if (metadata == null) {
                            a2 = new Metadata(icyHeaders);
                        } else {
                            a2 = metadata.a(icyHeaders);
                        }
                        z3 = z3.p(a2);
                    }
                    if (l && z3.e == -1 && (i2 = icyHeaders.a) != -1) {
                        z3 = z3.b(i2);
                    }
                }
                DrmInitData drmInitData = z3.l;
                if (drmInitData != null) {
                    z3 = z3.e(this.c.b(drmInitData));
                }
                trackGroupArr[i3] = new TrackGroup(z3);
            }
            if (this.E == -1 && h17Var.getDurationUs() == C.TIME_UNSET) {
                z2 = true;
            }
            this.F = z2;
            if (z2) {
                i = 7;
            } else {
                i = 1;
            }
            this.y = i;
            this.w = new d(h17Var, new TrackGroupArray(trackGroupArr), zArr);
            this.v = true;
            this.f.k(this.D, h17Var.isSeekable(), this.F);
            ((f.a) ju.e(this.p)).i(this);
        }
    }

    public final void F(int i) {
        d z = z();
        boolean[] zArr = z.e;
        if (!zArr[i]) {
            Format a2 = z.b.a(i).a(0);
            this.e.l(ys4.h(a2.i), a2, 0, null, this.G);
            zArr[i] = true;
        }
    }

    public final void G(int i) {
        boolean[] zArr = z().c;
        if (this.I && zArr[i]) {
            if (!this.s[i].E(false)) {
                this.H = 0L;
                this.I = false;
                this.A = true;
                this.G = 0L;
                this.J = 0;
                for (m mVar : this.s) {
                    mVar.O();
                }
                ((f.a) ju.e(this.p)).e(this);
            }
        }
    }

    public void H() {
        this.j.j(this.d.b(this.y));
    }

    public void I(int i) {
        this.s[i].G();
        H();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: J */
    public void b(a aVar, long j, long j2, boolean z) {
        this.e.x(aVar.j, aVar.b.d(), aVar.b.e(), 1, -1, null, 0, null, aVar.i, this.D, j, j2, aVar.b.c());
        if (!z) {
            v(aVar);
            for (m mVar : this.s) {
                mVar.O();
            }
            if (this.C > 0) {
                ((f.a) ju.e(this.p)).e(this);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: K */
    public void e(a aVar, long j, long j2) {
        h17 h17Var;
        long j3;
        if (this.D == C.TIME_UNSET && (h17Var = this.q) != null) {
            boolean isSeekable = h17Var.isSeekable();
            long y = y();
            if (y == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = y + 10000;
            }
            this.D = j3;
            this.f.k(j3, isSeekable, this.F);
        }
        this.e.A(aVar.j, aVar.b.d(), aVar.b.e(), 1, -1, null, 0, null, aVar.i, this.D, j, j2, aVar.b.c());
        v(aVar);
        this.K = true;
        ((f.a) ju.e(this.p)).e(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: L */
    public Loader.c i(a aVar, long j, long j2, IOException iOException, int i) {
        boolean z;
        a aVar2;
        Loader.c cVar;
        v(aVar);
        long c2 = this.d.c(this.y, j2, iOException, i);
        if (c2 == C.TIME_UNSET) {
            cVar = Loader.g;
        } else {
            int x = x();
            if (x > this.J) {
                aVar2 = aVar;
                z = true;
            } else {
                z = false;
                aVar2 = aVar;
            }
            if (u(aVar2, x)) {
                cVar = Loader.g(z, c2);
            } else {
                cVar = Loader.f;
            }
        }
        this.e.D(aVar.j, aVar.b.d(), aVar.b.e(), 1, -1, null, 0, null, aVar.i, this.D, j, j2, aVar.b.c(), iOException, !cVar.c());
        return cVar;
    }

    public final x68 M(f fVar) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (fVar.equals(this.t[i])) {
                return this.s[i];
            }
        }
        m mVar = new m(this.g, this.f211o.getLooper(), this.c);
        mVar.V(this);
        int i2 = length + 1;
        f[] fVarArr = (f[]) Arrays.copyOf(this.t, i2);
        fVarArr[length] = fVar;
        this.t = (f[]) ni8.k(fVarArr);
        m[] mVarArr = (m[]) Arrays.copyOf(this.s, i2);
        mVarArr[length] = mVar;
        this.s = (m[]) ni8.k(mVarArr);
        return mVar;
    }

    public int N(int i, yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (S()) {
            return -3;
        }
        F(i);
        int K = this.s[i].K(yp2Var, decoderInputBuffer, z, this.K, this.G);
        if (K == -3) {
            G(i);
        }
        return K;
    }

    public void O() {
        if (this.v) {
            for (m mVar : this.s) {
                mVar.J();
            }
        }
        this.j.l(this);
        this.f211o.removeCallbacksAndMessages(null);
        this.p = null;
        this.L = true;
        this.e.J();
    }

    public final boolean P(boolean[] zArr, long j) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (!this.s[i].S(j, false) && (zArr[i] || !this.x)) {
                return false;
            }
        }
        return true;
    }

    public int Q(int i, long j) {
        int e2;
        if (S()) {
            return 0;
        }
        F(i);
        m mVar = this.s[i];
        if (this.K && j > mVar.v()) {
            e2 = mVar.f();
        } else {
            e2 = mVar.e(j);
        }
        if (e2 == 0) {
            G(i);
        }
        return e2;
    }

    public final void R() {
        a aVar = new a(this.a, this.b, this.k, this, this.l);
        if (this.v) {
            h17 h17Var = z().a;
            ju.g(B());
            long j = this.D;
            if (j == C.TIME_UNSET || this.H <= j) {
                aVar.h(h17Var.getSeekPoints(this.H).a.b, this.H);
                this.H = C.TIME_UNSET;
            } else {
                this.K = true;
                this.H = C.TIME_UNSET;
                return;
            }
        }
        this.J = x();
        this.e.G(aVar.j, 1, -1, null, 0, null, aVar.i, this.D, this.j.m(aVar, this, this.d.b(this.y)));
    }

    public final boolean S() {
        if (!this.A && !B()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        h17 h17Var = z().a;
        if (!h17Var.isSeekable()) {
            return 0L;
        }
        h17.a seekPoints = h17Var.getSeekPoints(j);
        return ni8.D0(j, i17Var, seekPoints.a.a, seekPoints.b.a);
    }

    @Override // com.google.android.exoplayer2.source.m.b
    public void c(Format format) {
        this.f211o.post(this.m);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        if (!this.K && !this.j.h() && !this.I) {
            if (!this.v || this.C != 0) {
                boolean d2 = this.l.d();
                if (!this.j.i()) {
                    R();
                    return true;
                }
                return d2;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.f
    public /* synthetic */ List d(List list) {
        return on4.a(this, list);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
        if (B()) {
            return;
        }
        boolean[] zArr = z().d;
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            this.s[i].m(j, z, zArr[i]);
        }
    }

    @Override // o.tb2
    public void endTracks() {
        this.u = true;
        this.f211o.post(this.m);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        this.p = aVar;
        this.l.d();
        R();
    }

    @Override // com.google.android.exoplayer2.source.f
    public long g(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr, boolean[] zArr2, long j) {
        boolean z;
        com.google.android.exoplayer2.trackselection.c cVar;
        boolean z2;
        boolean z3;
        d z4 = z();
        TrackGroupArray trackGroupArray = z4.b;
        boolean[] zArr3 = z4.d;
        int i = this.C;
        int i2 = 0;
        for (int i3 = 0; i3 < cVarArr.length; i3++) {
            ar6 ar6Var = ar6VarArr[i3];
            if (ar6Var != null && (cVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((e) ar6Var).a;
                ju.g(zArr3[i4]);
                this.C--;
                zArr3[i4] = false;
                ar6VarArr[i3] = null;
            }
        }
        if (!this.z ? j != 0 : i == 0) {
            z = true;
        } else {
            z = false;
        }
        for (int i5 = 0; i5 < cVarArr.length; i5++) {
            if (ar6VarArr[i5] == null && (cVar = cVarArr[i5]) != null) {
                if (cVar.length() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ju.g(z2);
                if (cVar.getIndexInTrackGroup(0) == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ju.g(z3);
                int b2 = trackGroupArray.b(cVar.getTrackGroup());
                ju.g(!zArr3[b2]);
                this.C++;
                zArr3[b2] = true;
                ar6VarArr[i5] = new e(b2);
                zArr2[i5] = true;
                if (!z) {
                    m mVar = this.s[b2];
                    if (!mVar.S(j, true) && mVar.x() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
        }
        if (this.C == 0) {
            this.I = false;
            this.A = false;
            if (this.j.i()) {
                m[] mVarArr = this.s;
                int length = mVarArr.length;
                while (i2 < length) {
                    mVarArr[i2].n();
                    i2++;
                }
                this.j.e();
            } else {
                m[] mVarArr2 = this.s;
                int length2 = mVarArr2.length;
                while (i2 < length2) {
                    mVarArr2[i2].O();
                    i2++;
                }
            }
        } else if (z) {
            j = seekToUs(j);
            while (i2 < ar6VarArr.length) {
                if (ar6VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.z = true;
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        long j;
        boolean[] zArr = z().c;
        if (this.K) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.H;
        }
        if (this.x) {
            int length = this.s.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.s[i].D()) {
                    j = Math.min(j, this.s[i].v());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = y();
        }
        if (j == Long.MIN_VALUE) {
            return this.G;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        if (this.C == 0) {
            return Long.MIN_VALUE;
        }
        return getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return z().b;
    }

    @Override // o.tb2
    public void h(h17 h17Var) {
        if (this.r != null) {
            h17Var = new h17.b(C.TIME_UNSET);
        }
        this.q = h17Var;
        this.f211o.post(this.m);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        if (this.j.i() && this.l.c()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
        H();
        if (this.K && !this.v) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void onLoaderReleased() {
        for (m mVar : this.s) {
            mVar.M();
        }
        this.k.a();
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        if (!this.B) {
            this.e.L();
            this.B = true;
        }
        if (this.A) {
            if (this.K || x() > this.J) {
                this.A = false;
                return this.G;
            }
            return C.TIME_UNSET;
        }
        return C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
    }

    @Override // com.google.android.exoplayer2.source.f
    public long seekToUs(long j) {
        d z = z();
        h17 h17Var = z.a;
        boolean[] zArr = z.c;
        if (!h17Var.isSeekable()) {
            j = 0;
        }
        this.A = false;
        this.G = j;
        if (B()) {
            this.H = j;
            return j;
        } else if (this.y != 7 && P(zArr, j)) {
            return j;
        } else {
            this.I = false;
            this.H = j;
            this.K = false;
            if (this.j.i()) {
                this.j.e();
            } else {
                this.j.f();
                for (m mVar : this.s) {
                    mVar.O();
                }
            }
            return j;
        }
    }

    @Override // o.tb2
    public x68 track(int i, int i2) {
        return M(new f(i, false));
    }

    public final boolean u(a aVar, int i) {
        h17 h17Var;
        if (this.E == -1 && ((h17Var = this.q) == null || h17Var.getDurationUs() == C.TIME_UNSET)) {
            if (this.v && !S()) {
                this.I = true;
                return false;
            }
            this.A = this.v;
            this.G = 0L;
            this.J = 0;
            for (m mVar : this.s) {
                mVar.O();
            }
            aVar.h(0L, 0L);
            return true;
        }
        this.J = i;
        return true;
    }

    public final void v(a aVar) {
        if (this.E == -1) {
            this.E = aVar.k;
        }
    }

    public final int x() {
        int i = 0;
        for (m mVar : this.s) {
            i += mVar.A();
        }
        return i;
    }

    public final long y() {
        long j = Long.MIN_VALUE;
        for (m mVar : this.s) {
            j = Math.max(j, mVar.v());
        }
        return j;
    }

    public final d z() {
        return (d) ju.e(this.w);
    }
}
