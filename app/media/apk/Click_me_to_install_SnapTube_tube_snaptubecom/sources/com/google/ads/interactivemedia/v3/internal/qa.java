package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class qa implements fs, ms, mu, tl<ng>, tp {
    private bs A;
    private bs B;
    private boolean C;
    private mz D;
    private mz E;
    private int[] F;
    private int G;
    private boolean H;
    private long K;
    private long L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private long Q;
    private int R;
    private final int a;
    private final qe b;
    private final pm c;
    private final sf d;
    private final bs e;
    private final ti f;
    private final lr h;
    private final ArrayList<pw> j;
    private final List<pw> k;
    private final Runnable l;
    private final Runnable m;
    private final Handler n;

    /* renamed from: o  reason: collision with root package name */
    private final ArrayList<pz> f167o;
    private boolean r;
    private boolean t;
    private int v;
    private int w;
    private boolean x;
    private boolean y;
    private int z;
    private final tj g = new tj("Loader:HlsSampleStreamWrapper");
    private final pp i = new pp();
    private int[] q = new int[0];
    private int s = -1;
    private int u = -1;
    private mq[] p = new mq[0];
    private boolean[] J = new boolean[0];
    private boolean[] I = new boolean[0];

    public qa(int i, qe qeVar, pm pmVar, sf sfVar, long j, bs bsVar, ti tiVar, lr lrVar) {
        this.a = i;
        this.b = qeVar;
        this.c = pmVar;
        this.d = sfVar;
        this.e = bsVar;
        this.f = tiVar;
        this.h = lrVar;
        ArrayList<pw> arrayList = new ArrayList<>();
        this.j = arrayList;
        this.k = Collections.unmodifiableList(arrayList);
        this.f167o = new ArrayList<>();
        this.l = new Runnable(this) { // from class: com.google.ads.interactivemedia.v3.internal.qb
            private final qa a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.k();
            }
        };
        this.m = new Runnable(this) { // from class: com.google.ads.interactivemedia.v3.internal.qc
            private final qa a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l();
            }
        };
        this.n = new Handler();
        this.K = j;
        this.L = j;
    }

    private static int d(int i) {
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0 : 1;
            }
            return 3;
        }
        return 2;
    }

    private final void m() {
        for (mq mqVar : this.p) {
            mqVar.a(this.M);
        }
        this.M = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0077, code lost:
        r14.F[r4] = r5;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.qa.k():void");
    }

    private final pw o() {
        ArrayList<pw> arrayList = this.j;
        return arrayList.get(arrayList.size() - 1);
    }

    private final boolean p() {
        if (this.L != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final void a(long j) {
    }

    public final void b() {
        if (this.y) {
            return;
        }
        c(this.K);
    }

    public final void c() throws IOException {
        i();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final long e() {
        if (p()) {
            return this.L;
        }
        if (this.O) {
            return Long.MIN_VALUE;
        }
        return o().i;
    }

    public final mz f() {
        return this.D;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tp
    public final void g() {
        m();
    }

    public final void h() {
        if (this.y) {
            for (mq mqVar : this.p) {
                mqVar.n();
            }
        }
        this.g.a(this);
        this.n.removeCallbacksAndMessages(null);
        this.C = true;
        this.f167o.clear();
    }

    public final void i() throws IOException {
        this.g.a();
        this.c.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ms
    public final void j() {
        this.n.post(this.l);
    }

    public final /* synthetic */ void l() {
        this.x = true;
        k();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final void a(fy fyVar) {
    }

    public final boolean c(int i) {
        if (this.O) {
            return true;
        }
        return !p() && this.p[i].d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final long d() {
        ArrayList<pw> arrayList;
        if (this.O) {
            return Long.MIN_VALUE;
        }
        if (p()) {
            return this.L;
        }
        long j = this.K;
        pw o2 = o();
        if (!o2.h()) {
            o2 = this.j.size() > 1 ? this.j.get(arrayList.size() - 2) : null;
        }
        if (o2 != null) {
            j = Math.max(j, o2.i);
        }
        if (this.x) {
            for (mq mqVar : this.p) {
                j = Math.max(j, mqVar.i());
            }
        }
        return j;
    }

    public final void a(mz mzVar, int i, mz mzVar2) {
        this.y = true;
        this.D = mzVar;
        this.E = mzVar2;
        this.G = 0;
        Handler handler = this.n;
        qe qeVar = this.b;
        qeVar.getClass();
        handler.post(qd.a(qeVar));
    }

    public final void b(int i) {
        int i2 = this.F[i];
        qi.c(this.I[i2]);
        this.I[i2] = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final boolean c(long j) {
        List<pw> list;
        long max;
        if (this.O || this.g.b()) {
            return false;
        }
        if (p()) {
            list = Collections.emptyList();
            max = this.L;
        } else {
            list = this.k;
            pw o2 = o();
            if (o2.h()) {
                max = o2.i;
            } else {
                max = Math.max(this.K, o2.h);
            }
        }
        this.c.a(j, max, list, this.i);
        pp ppVar = this.i;
        boolean z = ppVar.b;
        ng ngVar = ppVar.a;
        qo qoVar = ppVar.c;
        ppVar.a();
        if (z) {
            this.L = C.TIME_UNSET;
            this.O = true;
            return true;
        } else if (ngVar == null) {
            if (qoVar != null) {
                this.b.a(qoVar);
            }
            return false;
        } else {
            if (ngVar instanceof pw) {
                this.L = C.TIME_UNSET;
                pw pwVar = (pw) ngVar;
                pwVar.a(this);
                this.j.add(pwVar);
                this.A = pwVar.e;
            }
            this.h.a(ngVar.c, ngVar.d, this.a, ngVar.e, ngVar.f, ngVar.g, ngVar.h, ngVar.i, this.g.a(ngVar, this, this.f.a(ngVar.d)));
            return true;
        }
    }

    public final boolean b(long j, boolean z) {
        int i;
        this.K = j;
        if (p()) {
            this.L = j;
            return true;
        }
        if (this.x && !z) {
            int length = this.p.length;
            while (i < length) {
                mq mqVar = this.p[i];
                mqVar.l();
                i = (mqVar.b(j, true, false) != -1 || (!this.J[i] && this.H)) ? i + 1 : 0;
            }
            return false;
        }
        this.L = j;
        this.O = false;
        this.j.clear();
        if (this.g.b()) {
            this.g.c();
        } else {
            m();
        }
        return true;
    }

    public final int a(int i) {
        int i2 = this.F[i];
        if (i2 == -1) {
            return this.E.a(this.D.a(i)) == -1 ? -2 : -3;
        }
        boolean[] zArr = this.I;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0121, code lost:
        if (r11.i() != r19.c.b().a(r1.e)) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.google.ads.interactivemedia.v3.internal.rt[] r20, boolean[] r21, com.google.ads.interactivemedia.v3.internal.mt[] r22, boolean[] r23, long r24, boolean r26) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.qa.a(com.google.ads.interactivemedia.v3.internal.rt[], boolean[], com.google.ads.interactivemedia.v3.internal.mt[], boolean[], long, boolean):boolean");
    }

    public final void b(long j) {
        this.Q = j;
        for (mq mqVar : this.p) {
            mqVar.a(j);
        }
    }

    private static fp b(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i);
        sb.append(" of type ");
        sb.append(i2);
        Log.w("HlsSampleStreamWrapper", sb.toString());
        return new fp();
    }

    public final void a(long j, boolean z) {
        if (!this.x || p()) {
            return;
        }
        int length = this.p.length;
        for (int i = 0; i < length; i++) {
            this.p[i].a(j, z, this.I[i]);
        }
    }

    public final void a(boolean z) {
        this.c.a(z);
    }

    public final boolean a(qo qoVar, long j) {
        return this.c.a(qoVar, j);
    }

    public final int a(int i, bu buVar, ex exVar, boolean z) {
        bs bsVar;
        if (p()) {
            return -3;
        }
        int i2 = 0;
        if (!this.j.isEmpty()) {
            int i3 = 0;
            loop0: while (i3 < this.j.size() - 1) {
                int i4 = this.j.get(i3).a;
                int length = this.p.length;
                for (int i5 = 0; i5 < length; i5++) {
                    if (this.I[i5] && this.p[i5].g() == i4) {
                        break loop0;
                    }
                }
                i3++;
            }
            vf.a(this.j, 0, i3);
            pw pwVar = this.j.get(0);
            bs bsVar2 = pwVar.e;
            if (!bsVar2.equals(this.B)) {
                this.h.a(this.a, bsVar2, pwVar.f, pwVar.g, pwVar.h);
            }
            this.B = bsVar2;
        }
        int a = this.p[i].a(buVar, exVar, z, this.O, this.K);
        if (a == -5 && i == this.w) {
            int g = this.p[i].g();
            while (i2 < this.j.size() && this.j.get(i2).a != g) {
                i2++;
            }
            if (i2 < this.j.size()) {
                bsVar = this.j.get(i2).e;
            } else {
                bsVar = this.A;
            }
            buVar.a = buVar.a.a(bsVar);
        }
        return a;
    }

    public final int a(int i, long j) {
        if (p()) {
            return 0;
        }
        mq mqVar = this.p[i];
        if (this.O && j > mqVar.i()) {
            return mqVar.o();
        }
        int b = mqVar.b(j, true, true);
        if (b == -1) {
            return 0;
        }
        return b;
    }

    public final void a(int i, boolean z, boolean z2) {
        if (!z2) {
            this.r = false;
            this.t = false;
        }
        this.R = i;
        for (mq mqVar : this.p) {
            mqVar.a(i);
        }
        if (z) {
            for (mq mqVar2 : this.p) {
                mqVar2.b();
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final gc a(int i, int i2) {
        mq[] mqVarArr = this.p;
        int length = mqVarArr.length;
        boolean z = false;
        if (i2 == 1) {
            int i3 = this.s;
            if (i3 != -1) {
                if (this.r) {
                    if (this.q[i3] == i) {
                        return mqVarArr[i3];
                    }
                    return b(i, i2);
                }
                this.r = true;
                this.q[i3] = i;
                return mqVarArr[i3];
            } else if (this.P) {
                return b(i, i2);
            }
        } else if (i2 == 2) {
            int i4 = this.u;
            if (i4 != -1) {
                if (this.t) {
                    if (this.q[i4] == i) {
                        return mqVarArr[i4];
                    }
                    return b(i, i2);
                }
                this.t = true;
                this.q[i4] = i;
                return mqVarArr[i4];
            } else if (this.P) {
                return b(i, i2);
            }
        } else {
            for (int i5 = 0; i5 < length; i5++) {
                if (this.q[i5] == i) {
                    return this.p[i5];
                }
            }
            if (this.P) {
                return b(i, i2);
            }
        }
        qf qfVar = new qf(this.d);
        qfVar.a(this.Q);
        qfVar.a(this.R);
        qfVar.a(this);
        int i6 = length + 1;
        int[] copyOf = Arrays.copyOf(this.q, i6);
        this.q = copyOf;
        copyOf[length] = i;
        mq[] mqVarArr2 = (mq[]) Arrays.copyOf(this.p, i6);
        this.p = mqVarArr2;
        mqVarArr2[length] = qfVar;
        boolean[] copyOf2 = Arrays.copyOf(this.J, i6);
        this.J = copyOf2;
        z = (i2 == 1 || i2 == 2) ? true : true;
        copyOf2[length] = z;
        this.H |= z;
        if (i2 == 1) {
            this.r = true;
            this.s = length;
        } else if (i2 == 2) {
            this.t = true;
            this.u = length;
        }
        if (d(i2) > d(this.v)) {
            this.w = length;
            this.v = i2;
        }
        this.I = Arrays.copyOf(this.I, i6);
        return qfVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final void a() {
        this.P = true;
        this.n.post(this.m);
    }

    private static bs a(bs bsVar, bs bsVar2, boolean z) {
        if (bsVar == null) {
            return bsVar2;
        }
        int i = z ? bsVar.d : -1;
        int i2 = bsVar.s;
        if (i2 == -1) {
            i2 = bsVar2.s;
        }
        int i3 = i2;
        String a = vf.a(bsVar.e, un.g(bsVar2.h));
        String f = un.f(a);
        if (f == null) {
            f = bsVar2.h;
        }
        return bsVar2.a(bsVar.a, bsVar.b, f, a, i, bsVar.m, bsVar.n, i3, bsVar.c, bsVar.x);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ tm a(ng ngVar, long j, long j2, IOException iOException, int i) {
        tm tmVar;
        ng ngVar2 = ngVar;
        long d = ngVar2.d();
        boolean z = ngVar2 instanceof pw;
        long a = this.f.a(iOException);
        boolean a2 = a != C.TIME_UNSET ? this.c.a(ngVar2, a) : false;
        if (a2) {
            if (z && d == 0) {
                ArrayList<pw> arrayList = this.j;
                qi.c(arrayList.remove(arrayList.size() - 1) == ngVar2);
                if (this.j.isEmpty()) {
                    this.L = this.K;
                }
            }
            tmVar = tj.b;
        } else {
            long a3 = this.f.a(iOException, i);
            if (a3 != C.TIME_UNSET) {
                tmVar = tj.a(false, a3);
            } else {
                tmVar = tj.c;
            }
        }
        tm tmVar2 = tmVar;
        this.h.a(ngVar2.c, ngVar2.e(), ngVar2.f(), ngVar2.d, this.a, ngVar2.e, ngVar2.f, ngVar2.g, ngVar2.h, ngVar2.i, j, j2, d, iOException, !tmVar2.a());
        if (a2) {
            if (!this.y) {
                c(this.K);
            } else {
                this.b.a(this);
            }
        }
        return tmVar2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(ng ngVar, long j, long j2, boolean z) {
        ng ngVar2 = ngVar;
        this.h.b(ngVar2.c, ngVar2.e(), ngVar2.f(), ngVar2.d, this.a, ngVar2.e, ngVar2.f, ngVar2.g, ngVar2.h, ngVar2.i, j, j2, ngVar2.d());
        if (z) {
            return;
        }
        m();
        if (this.z > 0) {
            this.b.a(this);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(ng ngVar, long j, long j2) {
        ng ngVar2 = ngVar;
        this.c.a(ngVar2);
        this.h.a(ngVar2.c, ngVar2.e(), ngVar2.f(), ngVar2.d, this.a, ngVar2.e, ngVar2.f, ngVar2.g, ngVar2.h, ngVar2.i, j, j2, ngVar2.d());
        if (!this.y) {
            c(this.K);
        } else {
            this.b.a(this);
        }
    }
}
