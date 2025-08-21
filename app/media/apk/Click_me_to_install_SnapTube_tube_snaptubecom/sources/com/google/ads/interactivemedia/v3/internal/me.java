package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class me implements fs, ll, ms, tl<lk>, tp {
    private static final bs a = bs.a("icy", "application/x-icy", Long.MAX_VALUE);
    private boolean A;
    private boolean B;
    private int C;
    private long F;
    private boolean H;
    private int I;
    private boolean J;
    private boolean K;
    private final Uri b;
    private final sn c;
    private final ti d;
    private final lr e;
    private final mi f;
    private final sf g;
    private final String h;
    private final long i;
    private final mh k;
    private lm p;
    private fy q;
    private jy r;
    private boolean u;
    private boolean v;
    private mj w;
    private boolean x;
    private boolean z;
    private final tj j = new tj("Loader:ProgressiveMediaPeriod");
    private final uo l = new uo();
    private final Runnable m = new Runnable(this) { // from class: com.google.ads.interactivemedia.v3.internal.mf
        private final me a;

        {
            this.a = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.m();
        }
    };
    private final Runnable n = new Runnable(this) { // from class: com.google.ads.interactivemedia.v3.internal.mg
        private final me a;

        {
            this.a = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.k();
        }
    };

    /* renamed from: o  reason: collision with root package name */
    private final Handler f157o = new Handler();
    private ml[] t = new ml[0];
    private mq[] s = new mq[0];
    private long G = C.TIME_UNSET;
    private long E = -1;
    private long D = C.TIME_UNSET;
    private int y = 1;

    public me(Uri uri, sn snVar, fq[] fqVarArr, ti tiVar, lr lrVar, mi miVar, sf sfVar, String str, int i) {
        this.b = uri;
        this.c = snVar;
        this.d = tiVar;
        this.e = lrVar;
        this.f = miVar;
        this.g = sfVar;
        this.h = str;
        this.i = i;
        this.k = new mh(fqVarArr);
        lrVar.a();
    }

    private final boolean n() {
        if (!this.A && !s()) {
            return false;
        }
        return true;
    }

    private final mj o() {
        return (mj) qi.a(this.w);
    }

    private final void p() {
        lk lkVar = new lk(this, this.b, this.c, this.k, this, this.l);
        if (this.v) {
            fy fyVar = o().a;
            qi.c(s());
            long j = this.D;
            if (j != C.TIME_UNSET && this.G >= j) {
                this.J = true;
                this.G = C.TIME_UNSET;
                return;
            }
            lk.a(lkVar, fyVar.a(this.G).a.c, this.G);
            this.G = C.TIME_UNSET;
        }
        this.I = q();
        this.e.a(lk.a(lkVar), 1, -1, (bs) null, 0, (Object) null, lk.c(lkVar), this.D, this.j.a(lkVar, this, this.d.a(this.y)));
    }

    private final int q() {
        int i = 0;
        for (mq mqVar : this.s) {
            i += mqVar.c();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long r() {
        long j = Long.MIN_VALUE;
        for (mq mqVar : this.s) {
            j = Math.max(j, mqVar.i());
        }
        return j;
    }

    private final boolean s() {
        if (this.G != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final void a(long j) {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a_() throws IOException {
        h();
        if (this.J && !this.v) {
            throw new ca("Loading finished before preparation is complete.");
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final mz b() {
        return o().b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final boolean c(long j) {
        if (this.J || this.H) {
            return false;
        }
        if (this.v && this.C == 0) {
            return false;
        }
        boolean a2 = this.l.a();
        if (this.j.b()) {
            return a2;
        }
        p();
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final long d() {
        long j;
        boolean[] zArr = o().c;
        if (this.J) {
            return Long.MIN_VALUE;
        }
        if (s()) {
            return this.G;
        }
        if (this.x) {
            int length = this.s.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.s[i].j()) {
                    j = Math.min(j, this.s[i].i());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = r();
        }
        return j == Long.MIN_VALUE ? this.F : j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final long e() {
        if (this.C == 0) {
            return Long.MIN_VALUE;
        }
        return d();
    }

    public final void f() {
        if (this.v) {
            for (mq mqVar : this.s) {
                mqVar.n();
            }
        }
        this.j.a(this);
        this.f157o.removeCallbacksAndMessages(null);
        this.p = null;
        this.K = true;
        this.e.b();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tp
    public final void g() {
        for (mq mqVar : this.s) {
            mqVar.a(false);
        }
        this.k.a();
    }

    public final void h() throws IOException {
        this.j.a(this.d.a(this.y));
    }

    public final gc i() {
        return a(new ml(0, true));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ms
    public final void j() {
        this.f157o.post(this.m);
    }

    public final /* synthetic */ void k() {
        if (!this.K) {
            ((lm) qi.a(this.p)).a((lm) this);
        }
    }

    public final /* synthetic */ void m() {
        int i;
        boolean z;
        js a2;
        int i2;
        fy fyVar = this.q;
        if (!this.K && !this.v && this.u && fyVar != null) {
            for (mq mqVar : this.s) {
                if (mqVar.h() == null) {
                    return;
                }
            }
            this.l.b();
            int length = this.s.length;
            mx[] mxVarArr = new mx[length];
            boolean[] zArr = new boolean[length];
            this.D = fyVar.b();
            for (int i3 = 0; i3 < length; i3++) {
                bs h = this.s[i3].h();
                String str = h.h;
                boolean a3 = un.a(str);
                if (!a3 && !un.b(str)) {
                    z = false;
                } else {
                    z = true;
                }
                zArr[i3] = z;
                this.x = z | this.x;
                jy jyVar = this.r;
                if (jyVar != null) {
                    if (a3 || this.t[i3].a) {
                        js jsVar = h.f;
                        if (jsVar == null) {
                            a2 = new js(jyVar);
                        } else {
                            a2 = jsVar.a(jyVar);
                        }
                        h = h.a(a2);
                    }
                    if (a3 && h.d == -1 && (i2 = jyVar.a) != -1) {
                        h = h.b(i2);
                    }
                }
                mxVarArr[i3] = new mx(h);
            }
            if (this.E == -1 && fyVar.b() == C.TIME_UNSET) {
                i = 7;
            } else {
                i = 1;
            }
            this.y = i;
            this.w = new mj(fyVar, new mz(mxVarArr), zArr);
            this.v = true;
            this.f.a(this.D, fyVar.a());
            ((lm) qi.a(this.p)).a((ll) this);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a(lm lmVar, long j) {
        this.p = lmVar;
        this.l.a();
        p();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long b(long j) {
        int i;
        mj o2 = o();
        fy fyVar = o2.a;
        boolean[] zArr = o2.c;
        if (!fyVar.a()) {
            j = 0;
        }
        this.A = false;
        this.F = j;
        if (s()) {
            this.G = j;
            return j;
        }
        if (this.y != 7) {
            int length = this.s.length;
            while (i < length) {
                mq mqVar = this.s[i];
                mqVar.l();
                i = (mqVar.b(j, true, false) != -1 || (!zArr[i] && this.x)) ? i + 1 : 0;
            }
            return j;
        }
        this.H = false;
        this.G = j;
        this.J = false;
        if (this.j.b()) {
            this.j.c();
        } else {
            for (mq mqVar2 : this.s) {
                mqVar2.a(false);
            }
        }
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long a(rt[] rtVarArr, boolean[] zArr, mt[] mtVarArr, boolean[] zArr2, long j) {
        rt rtVar;
        int i;
        mj o2 = o();
        mz mzVar = o2.b;
        boolean[] zArr3 = o2.d;
        int i2 = this.C;
        int i3 = 0;
        for (int i4 = 0; i4 < rtVarArr.length; i4++) {
            mt mtVar = mtVarArr[i4];
            if (mtVar != null && (rtVarArr[i4] == null || !zArr[i4])) {
                i = ((mk) mtVar).a;
                qi.c(zArr3[i]);
                this.C--;
                zArr3[i] = false;
                mtVarArr[i4] = null;
            }
        }
        boolean z = !this.z ? j == 0 : i2 != 0;
        for (int i5 = 0; i5 < rtVarArr.length; i5++) {
            if (mtVarArr[i5] == null && (rtVar = rtVarArr[i5]) != null) {
                qi.c(rtVar.g() == 1);
                qi.c(rtVar.b(0) == 0);
                int a2 = mzVar.a(rtVar.f());
                qi.c(!zArr3[a2]);
                this.C++;
                zArr3[a2] = true;
                mtVarArr[i5] = new mk(this, a2);
                zArr2[i5] = true;
                if (!z) {
                    mq mqVar = this.s[a2];
                    mqVar.l();
                    z = mqVar.b(j, true, true) == -1 && mqVar.f() != 0;
                }
            }
        }
        if (this.C == 0) {
            this.H = false;
            this.A = false;
            if (this.j.b()) {
                mq[] mqVarArr = this.s;
                int length = mqVarArr.length;
                while (i3 < length) {
                    mqVarArr[i3].n();
                    i3++;
                }
                this.j.c();
            } else {
                for (mq mqVar2 : this.s) {
                    mqVar2.a(false);
                }
            }
        } else if (z) {
            j = b(j);
            while (i3 < mtVarArr.length) {
                if (mtVarArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.z = true;
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long c() {
        if (!this.B) {
            this.e.c();
            this.B = true;
        }
        if (this.A) {
            if (this.J || q() > this.I) {
                this.A = false;
                return this.F;
            }
            return C.TIME_UNSET;
        }
        return C.TIME_UNSET;
    }

    private final void c(int i) {
        boolean[] zArr = o().c;
        if (this.H && zArr[i] && !this.s[i].d()) {
            this.G = 0L;
            this.H = false;
            this.A = true;
            this.F = 0L;
            this.I = 0;
            for (mq mqVar : this.s) {
                mqVar.a(false);
            }
            ((lm) qi.a(this.p)).a((lm) this);
        }
    }

    private final void b(int i) {
        mj o2 = o();
        boolean[] zArr = o2.e;
        if (zArr[i]) {
            return;
        }
        bs a2 = o2.b.a(i).a(0);
        this.e.a(un.g(a2.h), a2, 0, null, this.F);
        zArr[i] = true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a(long j, boolean z) {
        if (s()) {
            return;
        }
        boolean[] zArr = o().d;
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            this.s[i].a(j, z, zArr[i]);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long a(long j, cm cmVar) {
        fy fyVar = o().a;
        if (fyVar.a()) {
            fz a2 = fyVar.a(j);
            return vf.a(j, cmVar, a2.a.b, a2.b.b);
        }
        return 0L;
    }

    public final boolean a(int i) {
        if (n()) {
            return false;
        }
        return this.J || this.s[i].d();
    }

    public final int a(int i, bu buVar, ex exVar, boolean z) {
        if (n()) {
            return -3;
        }
        b(i);
        int a2 = this.s[i].a(buVar, exVar, z, this.J, this.F);
        if (a2 == -3) {
            c(i);
        }
        return a2;
    }

    public final int a(int i, long j) {
        int i2 = 0;
        if (n()) {
            return 0;
        }
        b(i);
        mq mqVar = this.s[i];
        if (this.J && j > mqVar.i()) {
            i2 = mqVar.o();
        } else {
            int b = mqVar.b(j, true, true);
            if (b != -1) {
                i2 = b;
            }
        }
        if (i2 == 0) {
            c(i);
        }
        return i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final gc a(int i, int i2) {
        return a(new ml(i, false));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final void a() {
        this.u = true;
        this.f157o.post(this.m);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final void a(fy fyVar) {
        if (this.r != null) {
            fyVar = new ga(C.TIME_UNSET);
        }
        this.q = fyVar;
        this.f157o.post(this.m);
    }

    private final gc a(ml mlVar) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (mlVar.equals(this.t[i])) {
                return this.s[i];
            }
        }
        mq mqVar = new mq(this.g);
        mqVar.a(this);
        int i2 = length + 1;
        ml[] mlVarArr = (ml[]) Arrays.copyOf(this.t, i2);
        mlVarArr[length] = mlVar;
        this.t = (ml[]) vf.a((Object[]) mlVarArr);
        mq[] mqVarArr = (mq[]) Arrays.copyOf(this.s, i2);
        mqVarArr[length] = mqVar;
        this.s = (mq[]) vf.a((Object[]) mqVarArr);
        return mqVar;
    }

    private final void a(lk lkVar) {
        if (this.E == -1) {
            this.E = lk.d(lkVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ tm a(lk lkVar, long j, long j2, IOException iOException, int i) {
        tm a2;
        fy fyVar;
        lk lkVar2 = lkVar;
        a(lkVar2);
        long a3 = this.d.a(iOException, i);
        if (a3 == C.TIME_UNSET) {
            a2 = tj.c;
        } else {
            int q = q();
            boolean z = q > this.I;
            if (this.E == -1 && ((fyVar = this.q) == null || fyVar.b() == C.TIME_UNSET)) {
                if (this.v && !n()) {
                    this.H = true;
                    a2 = tj.b;
                } else {
                    this.A = this.v;
                    this.F = 0L;
                    this.I = 0;
                    for (mq mqVar : this.s) {
                        mqVar.a(false);
                    }
                    lk.a(lkVar2, 0L, 0L);
                }
            } else {
                this.I = q;
            }
            a2 = tj.a(z, a3);
        }
        this.e.a(lk.a(lkVar2), lk.b(lkVar2).f(), lk.b(lkVar2).g(), 1, -1, null, 0, null, lk.c(lkVar2), this.D, j, j2, lk.b(lkVar2).e(), iOException, !a2.a());
        return a2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(lk lkVar, long j, long j2, boolean z) {
        lk lkVar2 = lkVar;
        this.e.b(lk.a(lkVar2), lk.b(lkVar2).f(), lk.b(lkVar2).g(), 1, -1, null, 0, null, lk.c(lkVar2), this.D, j, j2, lk.b(lkVar2).e());
        if (z) {
            return;
        }
        a(lkVar2);
        for (mq mqVar : this.s) {
            mqVar.a(false);
        }
        if (this.C > 0) {
            ((lm) qi.a(this.p)).a((lm) this);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(lk lkVar, long j, long j2) {
        fy fyVar;
        lk lkVar2 = lkVar;
        if (this.D == C.TIME_UNSET && (fyVar = this.q) != null) {
            boolean a2 = fyVar.a();
            long r = r();
            long j3 = r == Long.MIN_VALUE ? 0L : r + 10000;
            this.D = j3;
            this.f.a(j3, a2);
        }
        this.e.a(lk.a(lkVar2), lk.b(lkVar2).f(), lk.b(lkVar2).g(), 1, -1, null, 0, null, lk.c(lkVar2), this.D, j, j2, lk.b(lkVar2).e());
        a(lkVar2);
        this.J = true;
        ((lm) qi.a(this.p)).a((lm) this);
    }
}
