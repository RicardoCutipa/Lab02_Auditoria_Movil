package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.c;
import com.google.android.exoplayer2.source.dash.d;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.h;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.bi6;
import o.c82;
import o.dg;
import o.do5;
import o.ga4;
import o.h54;
import o.jf1;
import o.ju;
import o.mb1;
import o.nb1;
import o.ni8;
import o.nx1;
import o.r78;
import o.so4;
import o.t44;
import o.vz0;
import o.yh8;
import o.zb1;
import o.zc;
/* loaded from: classes2.dex */
public final class b extends com.google.android.exoplayer2.source.a {
    public IOException A;
    public Handler B;
    public Uri C;
    public Uri D;
    public mb1 E;
    public boolean F;
    public long G;
    public long H;
    public long I;
    public int J;
    public long K;
    public int L;
    public final boolean f;
    public final a.InterfaceC0227a g;
    public final a.InterfaceC0216a h;
    public final vz0 i;
    public final com.google.android.exoplayer2.drm.a j;
    public final t44 k;
    public final long l;
    public final boolean m;
    public final h.a n;

    /* renamed from: o  reason: collision with root package name */
    public final h.a f206o;
    public final f p;
    public final Object q;
    public final SparseArray r;
    public final Runnable s;
    public final Runnable t;
    public final d.b u;
    public final h54 v;
    public final Object w;
    public com.google.android.exoplayer2.upstream.a x;
    public Loader y;
    public r78 z;

    /* renamed from: com.google.android.exoplayer2.source.dash.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0217b extends k {
        public final long b;
        public final long c;
        public final int d;
        public final long e;
        public final long f;
        public final long g;
        public final mb1 h;
        public final Object i;

        public C0217b(long j, long j2, int i, long j3, long j4, long j5, mb1 mb1Var, Object obj) {
            this.b = j;
            this.c = j2;
            this.d = i;
            this.e = j3;
            this.f = j4;
            this.g = j5;
            this.h = mb1Var;
            this.i = obj;
        }

        public static boolean t(mb1 mb1Var) {
            if (mb1Var.d && mb1Var.e != C.TIME_UNSET && mb1Var.b == C.TIME_UNSET) {
                return true;
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.k
        public int b(Object obj) {
            int intValue;
            if (!(obj instanceof Integer) || (intValue = ((Integer) obj).intValue() - this.d) < 0 || intValue >= i()) {
                return -1;
            }
            return intValue;
        }

        @Override // com.google.android.exoplayer2.k
        public k.b g(int i, k.b bVar, boolean z) {
            String str;
            ju.c(i, 0, i());
            Integer num = null;
            if (z) {
                str = this.h.c(i).a;
            } else {
                str = null;
            }
            if (z) {
                num = Integer.valueOf(this.d + i);
            }
            return bVar.p(str, num, 0, this.h.f(i), com.google.android.exoplayer2.C.a(this.h.c(i).b - this.h.c(0).b) - this.e);
        }

        @Override // com.google.android.exoplayer2.k
        public int i() {
            return this.h.d();
        }

        @Override // com.google.android.exoplayer2.k
        public Object m(int i) {
            ju.c(i, 0, i());
            return Integer.valueOf(this.d + i);
        }

        @Override // com.google.android.exoplayer2.k
        public k.c o(int i, k.c cVar, long j) {
            ju.c(i, 0, 1);
            long s = s(j);
            Object obj = k.c.n;
            Object obj2 = this.i;
            mb1 mb1Var = this.h;
            return cVar.e(obj, obj2, mb1Var, this.b, this.c, true, t(mb1Var), this.h.d, s, this.f, 0, i() - 1, this.e);
        }

        @Override // com.google.android.exoplayer2.k
        public int p() {
            return 1;
        }

        public final long s(long j) {
            long j2 = this.g;
            if (!t(this.h)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f) {
                    return C.TIME_UNSET;
                }
            }
            long j3 = this.e + j2;
            long f = this.h.f(0);
            int i = 0;
            while (i < this.h.d() - 1 && j3 >= f) {
                j3 -= f;
                i++;
                f = this.h.f(i);
            }
            do5 c = this.h.c(i);
            int a = c.a(2);
            if (a == -1) {
                return j2;
            }
            zb1 h = ((bi6) ((zc) c.c.get(a)).c.get(0)).h();
            if (h != null && h.d(f) != 0) {
                return (j2 + h.getTimeUs(h.c(j3, f))) - j3;
            }
            return j2;
        }
    }

    /* loaded from: classes2.dex */
    public final class c implements d.b {
        public c() {
        }

        @Override // com.google.android.exoplayer2.source.dash.d.b
        public void a(long j) {
            b.this.D(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.d.b
        public void b() {
            b.this.E();
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements so4 {
        public final a.InterfaceC0216a a;
        public final a.InterfaceC0227a b;
        public com.google.android.exoplayer2.drm.a c;
        public h.a d;
        public List e;
        public vz0 f;
        public t44 g;
        public long h;
        public boolean i;
        public boolean j;
        public Object k;

        public d(a.InterfaceC0227a interfaceC0227a) {
            this(new c.a(interfaceC0227a), interfaceC0227a);
        }

        @Override // o.so4
        /* renamed from: c */
        public b createMediaSource(Uri uri) {
            this.j = true;
            if (this.d == null) {
                this.d = new nb1();
            }
            List list = this.e;
            if (list != null) {
                this.d = new FilteringManifestParser(this.d, list);
            }
            return new b(null, (Uri) ju.e(uri), this.b, this.d, this.a, this.f, this.c, this.g, this.h, this.i, this.k);
        }

        @Override // o.so4
        /* renamed from: d */
        public d b(com.google.android.exoplayer2.drm.a aVar) {
            ju.g(!this.j);
            if (aVar == null) {
                aVar = nx1.d();
            }
            this.c = aVar;
            return this;
        }

        @Override // o.so4
        /* renamed from: e */
        public d a(List list) {
            ju.g(!this.j);
            this.e = list;
            return this;
        }

        @Override // o.so4
        public int[] getSupportedTypes() {
            return new int[]{0};
        }

        public d(a.InterfaceC0216a interfaceC0216a, a.InterfaceC0227a interfaceC0227a) {
            this.a = (a.InterfaceC0216a) ju.e(interfaceC0216a);
            this.b = interfaceC0227a;
            this.c = nx1.d();
            this.g = new com.google.android.exoplayer2.upstream.f();
            this.h = 30000L;
            this.f = new jf1();
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements h.a {
        public static final Pattern a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        @Override // com.google.android.exoplayer2.upstream.h.a
        /* renamed from: a */
        public Long parse(Uri uri, InputStream inputStream) {
            long j;
            long parseLong;
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = a.matcher(readLine);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    long time = simpleDateFormat.parse(group).getTime();
                    if (!"Z".equals(matcher.group(2))) {
                        if ("+".equals(matcher.group(4))) {
                            j = 1;
                        } else {
                            j = -1;
                        }
                        long parseLong2 = Long.parseLong(matcher.group(5));
                        String group2 = matcher.group(7);
                        if (TextUtils.isEmpty(group2)) {
                            parseLong = 0;
                        } else {
                            parseLong = Long.parseLong(group2);
                        }
                        time -= j * (((parseLong2 * 60) + parseLong) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                    }
                    return Long.valueOf(time);
                }
                throw new ParserException("Couldn't parse timestamp: " + readLine);
            } catch (ParseException e) {
                throw new ParserException(e);
            }
        }
    }

    /* loaded from: classes2.dex */
    public final class f implements Loader.b {
        public f() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: a */
        public void b(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, boolean z) {
            b.this.F(hVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: c */
        public void e(com.google.android.exoplayer2.upstream.h hVar, long j, long j2) {
            b.this.G(hVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: d */
        public Loader.c i(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, IOException iOException, int i) {
            return b.this.H(hVar, j, j2, iOException, i);
        }
    }

    /* loaded from: classes2.dex */
    public final class g implements h54 {
        public g() {
        }

        public final void a() {
            if (b.this.A == null) {
                return;
            }
            throw b.this.A;
        }

        @Override // o.h54
        public void maybeThrowError() {
            b.this.y.maybeThrowError();
            a();
        }
    }

    /* loaded from: classes2.dex */
    public static final class h {
        public final boolean a;
        public final long b;
        public final long c;

        public h(boolean z, long j, long j2) {
            this.a = z;
            this.b = j;
            this.c = j2;
        }

        public static h a(do5 do5Var, long j) {
            boolean z;
            boolean z2;
            long j2;
            int size = do5Var.c.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = ((zc) do5Var.c.get(i2)).b;
                if (i3 == 1 || i3 == 2) {
                    z = true;
                    break;
                }
            }
            z = false;
            long j3 = Long.MAX_VALUE;
            int i4 = 0;
            boolean z3 = false;
            long j4 = 0;
            boolean z4 = false;
            while (i4 < size) {
                zc zcVar = (zc) do5Var.c.get(i4);
                if (!z || zcVar.b != 3) {
                    zb1 h = ((bi6) zcVar.c.get(i)).h();
                    if (h == null) {
                        return new h(true, 0L, j);
                    }
                    z3 |= h.e();
                    int d = h.d(j);
                    if (d == 0) {
                        z2 = z;
                        j2 = 0;
                        j4 = 0;
                        z4 = true;
                    } else if (!z4) {
                        z2 = z;
                        long f = h.f();
                        long j5 = j3;
                        j4 = Math.max(j4, h.getTimeUs(f));
                        if (d != -1) {
                            long j6 = (f + d) - 1;
                            j2 = Math.min(j5, h.getTimeUs(j6) + h.a(j6, j));
                        } else {
                            j2 = j5;
                        }
                    }
                    i4++;
                    j3 = j2;
                    z = z2;
                    i = 0;
                }
                z2 = z;
                j2 = j3;
                i4++;
                j3 = j2;
                z = z2;
                i = 0;
            }
            return new h(z3, j4, j3);
        }
    }

    /* loaded from: classes2.dex */
    public final class i implements Loader.b {
        public i() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: a */
        public void b(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, boolean z) {
            b.this.F(hVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: c */
        public void e(com.google.android.exoplayer2.upstream.h hVar, long j, long j2) {
            b.this.I(hVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* renamed from: d */
        public Loader.c i(com.google.android.exoplayer2.upstream.h hVar, long j, long j2, IOException iOException, int i) {
            return b.this.J(hVar, j, j2, iOException);
        }
    }

    /* loaded from: classes2.dex */
    public static final class j implements h.a {
        public j() {
        }

        @Override // com.google.android.exoplayer2.upstream.h.a
        /* renamed from: a */
        public Long parse(Uri uri, InputStream inputStream) {
            return Long.valueOf(ni8.z0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        c82.a("goog.exo.dash");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        M(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        Uri uri;
        this.B.removeCallbacks(this.s);
        if (this.y.h()) {
            return;
        }
        if (this.y.i()) {
            this.F = true;
            return;
        }
        synchronized (this.q) {
            uri = this.D;
        }
        this.F = false;
        R(new com.google.android.exoplayer2.upstream.h(this.x, uri, 4, this.f206o), this.p, this.k.b(4));
    }

    public final long A() {
        return Math.min((this.J - 1) * 1000, 5000);
    }

    public final long B() {
        if (this.I != 0) {
            return com.google.android.exoplayer2.C.a(SystemClock.elapsedRealtime() + this.I);
        }
        return com.google.android.exoplayer2.C.a(System.currentTimeMillis());
    }

    public void D(long j2) {
        long j3 = this.K;
        if (j3 == C.TIME_UNSET || j3 < j2) {
            this.K = j2;
        }
    }

    public void E() {
        this.B.removeCallbacks(this.t);
        S();
    }

    public void F(com.google.android.exoplayer2.upstream.h hVar, long j2, long j3) {
        this.n.y(hVar.a, hVar.d(), hVar.b(), hVar.b, j2, j3, hVar.a());
    }

    public void G(com.google.android.exoplayer2.upstream.h hVar, long j2, long j3) {
        int d2;
        yh8 yh8Var;
        this.n.B(hVar.a, hVar.d(), hVar.b(), hVar.b, j2, j3, hVar.a());
        mb1 mb1Var = (mb1) hVar.c();
        mb1 mb1Var2 = this.E;
        if (mb1Var2 == null) {
            d2 = 0;
        } else {
            d2 = mb1Var2.d();
        }
        long j4 = mb1Var.c(0).b;
        int i2 = 0;
        while (i2 < d2 && this.E.c(i2).b < j4) {
            i2++;
        }
        if (mb1Var.d) {
            if (d2 - i2 > mb1Var.d()) {
                ga4.i("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = this.K;
                if (j5 != C.TIME_UNSET && mb1Var.h * 1000 <= j5) {
                    ga4.i("DashMediaSource", "Loaded stale dynamic manifest: " + mb1Var.h + ", " + this.K);
                } else {
                    this.J = 0;
                }
            }
            int i3 = this.J;
            this.J = i3 + 1;
            if (i3 < this.k.b(hVar.b)) {
                Q(A());
                return;
            } else {
                this.A = new DashManifestStaleException();
                return;
            }
        }
        this.E = mb1Var;
        this.F = mb1Var.d & this.F;
        this.G = j2 - j3;
        this.H = j2;
        synchronized (this.q) {
            try {
                if (hVar.a.a == this.D) {
                    Uri uri = this.E.j;
                    if (uri == null) {
                        uri = hVar.d();
                    }
                    this.D = uri;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d2 == 0) {
            mb1 mb1Var3 = this.E;
            if (mb1Var3.d && (yh8Var = mb1Var3.i) != null) {
                N(yh8Var);
                return;
            } else {
                M(true);
                return;
            }
        }
        this.L += i2;
        M(true);
    }

    public Loader.c H(com.google.android.exoplayer2.upstream.h hVar, long j2, long j3, IOException iOException, int i2) {
        Loader.c g2;
        long c2 = this.k.c(4, j3, iOException, i2);
        if (c2 == C.TIME_UNSET) {
            g2 = Loader.g;
        } else {
            g2 = Loader.g(false, c2);
        }
        this.n.E(hVar.a, hVar.d(), hVar.b(), hVar.b, j2, j3, hVar.a(), iOException, !g2.c());
        return g2;
    }

    public void I(com.google.android.exoplayer2.upstream.h hVar, long j2, long j3) {
        this.n.B(hVar.a, hVar.d(), hVar.b(), hVar.b, j2, j3, hVar.a());
        L(((Long) hVar.c()).longValue() - j2);
    }

    public Loader.c J(com.google.android.exoplayer2.upstream.h hVar, long j2, long j3, IOException iOException) {
        this.n.E(hVar.a, hVar.d(), hVar.b(), hVar.b, j2, j3, hVar.a(), iOException, true);
        K(iOException);
        return Loader.f;
    }

    public final void K(IOException iOException) {
        ga4.d("DashMediaSource", "Failed to resolve UtcTiming element.", iOException);
        M(true);
    }

    public final void L(long j2) {
        this.I = j2;
        M(true);
    }

    public final void M(boolean z) {
        long j2;
        boolean z2;
        long j3;
        long j4;
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            int keyAt = this.r.keyAt(i2);
            if (keyAt >= this.L) {
                ((DashMediaPeriod) this.r.valueAt(i2)).D(this.E, keyAt - this.L);
            }
        }
        int d2 = this.E.d() - 1;
        h a2 = h.a(this.E.c(0), this.E.f(0));
        h a3 = h.a(this.E.c(d2), this.E.f(d2));
        long j5 = a2.b;
        long j6 = a3.c;
        if (this.E.d && !a3.a) {
            j6 = Math.min((B() - com.google.android.exoplayer2.C.a(this.E.a)) - com.google.android.exoplayer2.C.a(this.E.c(d2).b), j6);
            long j7 = this.E.f;
            if (j7 != C.TIME_UNSET) {
                long a4 = j6 - com.google.android.exoplayer2.C.a(j7);
                while (a4 < 0 && d2 > 0) {
                    d2--;
                    a4 += this.E.f(d2);
                }
                if (d2 == 0) {
                    j5 = Math.max(j5, a4);
                } else {
                    j5 = this.E.f(0);
                }
            }
            j2 = j5;
            z2 = true;
        } else {
            j2 = j5;
            z2 = false;
        }
        long j8 = j6 - j2;
        for (int i3 = 0; i3 < this.E.d() - 1; i3++) {
            j8 += this.E.f(i3);
        }
        mb1 mb1Var = this.E;
        if (mb1Var.d) {
            long j9 = this.l;
            if (!this.m) {
                long j10 = mb1Var.g;
                if (j10 != C.TIME_UNSET) {
                    j9 = j10;
                }
            }
            long a5 = j8 - com.google.android.exoplayer2.C.a(j9);
            if (a5 < 5000000) {
                a5 = Math.min(5000000L, j8 / 2);
            }
            j3 = a5;
        } else {
            j3 = 0;
        }
        mb1 mb1Var2 = this.E;
        long j11 = mb1Var2.a;
        if (j11 != C.TIME_UNSET) {
            j4 = j11 + mb1Var2.c(0).b + com.google.android.exoplayer2.C.b(j2);
        } else {
            j4 = -9223372036854775807L;
        }
        mb1 mb1Var3 = this.E;
        u(new C0217b(mb1Var3.a, j4, this.L, j2, j8, j3, mb1Var3, this.w));
        if (!this.f) {
            this.B.removeCallbacks(this.t);
            long j12 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            if (z2) {
                this.B.postDelayed(this.t, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
            if (this.F) {
                S();
            } else if (z) {
                mb1 mb1Var4 = this.E;
                if (mb1Var4.d) {
                    long j13 = mb1Var4.e;
                    if (j13 != C.TIME_UNSET) {
                        if (j13 != 0) {
                            j12 = j13;
                        }
                        Q(Math.max(0L, (this.G + j12) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
    }

    public final void N(yh8 yh8Var) {
        String str = yh8Var.a;
        if (!ni8.e(str, "urn:mpeg:dash:utc:direct:2014") && !ni8.e(str, "urn:mpeg:dash:utc:direct:2012")) {
            if (!ni8.e(str, "urn:mpeg:dash:utc:http-iso:2014") && !ni8.e(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                if (!ni8.e(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !ni8.e(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                    K(new IOException("Unsupported UTC timing scheme"));
                    return;
                } else {
                    P(yh8Var, new j());
                    return;
                }
            }
            P(yh8Var, new e());
            return;
        }
        O(yh8Var);
    }

    public final void O(yh8 yh8Var) {
        try {
            L(ni8.z0(yh8Var.b) - this.H);
        } catch (ParserException e2) {
            K(e2);
        }
    }

    public final void P(yh8 yh8Var, h.a aVar) {
        R(new com.google.android.exoplayer2.upstream.h(this.x, Uri.parse(yh8Var.b), 5, aVar), new i(), 1);
    }

    public final void Q(long j2) {
        this.B.postDelayed(this.s, j2);
    }

    public final void R(com.google.android.exoplayer2.upstream.h hVar, Loader.b bVar, int i2) {
        this.n.H(hVar.a, hVar.b, this.y.m(hVar, bVar, i2));
    }

    @Override // com.google.android.exoplayer2.source.g
    public void g(com.google.android.exoplayer2.source.f fVar) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) fVar;
        dashMediaPeriod.z();
        this.r.remove(dashMediaPeriod.a);
    }

    @Override // com.google.android.exoplayer2.source.g
    public com.google.android.exoplayer2.source.f l(g.a aVar, dg dgVar, long j2) {
        int intValue = ((Integer) aVar.a).intValue() - this.L;
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(this.L + intValue, this.E, intValue, this.h, this.z, this.j, this.k, p(aVar, this.E.c(intValue).b), this.I, this.v, dgVar, this.i, this.u);
        this.r.put(dashMediaPeriod.a, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.g
    public void maybeThrowSourceInfoRefreshError() {
        this.v.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.a
    public void t(r78 r78Var) {
        this.z = r78Var;
        this.j.prepare();
        if (this.f) {
            M(false);
            return;
        }
        this.x = this.g.createDataSource();
        this.y = new Loader("Loader:DashMediaSource");
        this.B = new Handler();
        S();
    }

    @Override // com.google.android.exoplayer2.source.a
    public void v() {
        mb1 mb1Var;
        this.F = false;
        this.x = null;
        Loader loader = this.y;
        if (loader != null) {
            loader.k();
            this.y = null;
        }
        this.G = 0L;
        this.H = 0L;
        if (this.f) {
            mb1Var = this.E;
        } else {
            mb1Var = null;
        }
        this.E = mb1Var;
        this.D = this.C;
        this.A = null;
        Handler handler = this.B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.B = null;
        }
        this.I = 0L;
        this.J = 0;
        this.K = C.TIME_UNSET;
        this.L = 0;
        this.r.clear();
        this.j.release();
    }

    public b(mb1 mb1Var, Uri uri, a.InterfaceC0227a interfaceC0227a, h.a aVar, a.InterfaceC0216a interfaceC0216a, vz0 vz0Var, com.google.android.exoplayer2.drm.a aVar2, t44 t44Var, long j2, boolean z, Object obj) {
        this.C = uri;
        this.E = mb1Var;
        this.D = uri;
        this.g = interfaceC0227a;
        this.f206o = aVar;
        this.h = interfaceC0216a;
        this.j = aVar2;
        this.k = t44Var;
        this.l = j2;
        this.m = z;
        this.i = vz0Var;
        this.w = obj;
        boolean z2 = mb1Var != null;
        this.f = z2;
        this.n = o(null);
        this.q = new Object();
        this.r = new SparseArray();
        this.u = new c();
        this.K = C.TIME_UNSET;
        if (z2) {
            ju.g(!mb1Var.d);
            this.p = null;
            this.s = null;
            this.t = null;
            this.v = new h54.a();
            return;
        }
        this.p = new f();
        this.v = new g();
        this.s = new Runnable() { // from class: o.pb1
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.exoplayer2.source.dash.b.this.S();
            }
        };
        this.t = new Runnable() { // from class: o.qb1
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.exoplayer2.source.dash.b.this.C();
            }
        };
    }
}
