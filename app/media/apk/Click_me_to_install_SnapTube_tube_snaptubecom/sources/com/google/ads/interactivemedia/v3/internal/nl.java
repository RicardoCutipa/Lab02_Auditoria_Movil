package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.internal.no;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class nl<T extends no> implements mt, mu, tl<ng>, tp {
    public final int a;
    long b;
    boolean c;
    private final int[] d;
    private final bs[] e;
    private final boolean[] f;
    private final T g;
    private final mv<nl<T>> h;
    private final lr i;
    private final ti j;
    private final tj k = new tj("Loader:ChunkSampleStream");
    private final nk l = new nk();
    private final ArrayList<ne> m;
    private final List<ne> n;

    /* renamed from: o  reason: collision with root package name */
    private final mq f160o;
    private final mq[] p;
    private final nj q;
    private bs r;
    private nn<T> s;
    private long t;
    private long u;
    private int v;

    public nl(int i, int[] iArr, bs[] bsVarArr, T t, mv<nl<T>> mvVar, sf sfVar, long j, ti tiVar, lr lrVar) {
        int length;
        this.a = i;
        this.d = iArr;
        this.e = bsVarArr;
        this.g = t;
        this.h = mvVar;
        this.i = lrVar;
        this.j = tiVar;
        ArrayList<ne> arrayList = new ArrayList<>();
        this.m = arrayList;
        this.n = Collections.unmodifiableList(arrayList);
        int i2 = 0;
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length;
        }
        this.p = new mq[length];
        this.f = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        mq[] mqVarArr = new mq[i3];
        mq mqVar = new mq(sfVar);
        this.f160o = mqVar;
        iArr2[0] = i;
        mqVarArr[0] = mqVar;
        while (i2 < length) {
            mq mqVar2 = new mq(sfVar);
            this.p[i2] = mqVar2;
            int i4 = i2 + 1;
            mqVarArr[i4] = mqVar2;
            iArr2[i4] = iArr[i2];
            i2 = i4;
        }
        this.q = new nj(iArr2, mqVarArr);
        this.t = j;
        this.u = j;
    }

    private final void h() {
        int a = a(this.f160o.f(), this.v - 1);
        while (true) {
            int i = this.v;
            if (i <= a) {
                this.v = i + 1;
                ne neVar = this.m.get(i);
                bs bsVar = neVar.e;
                if (!bsVar.equals(this.r)) {
                    this.i.a(this.a, bsVar, neVar.f, neVar.g, neVar.h);
                }
                this.r = bsVar;
            } else {
                return;
            }
        }
    }

    private final ne i() {
        ArrayList<ne> arrayList = this.m;
        return arrayList.get(arrayList.size() - 1);
    }

    public final void a(long j, boolean z) {
        if (f()) {
            return;
        }
        int e = this.f160o.e();
        this.f160o.a(j, z, true);
        int e2 = this.f160o.e();
        if (e2 > e) {
            long k = this.f160o.k();
            int i = 0;
            while (true) {
                mq[] mqVarArr = this.p;
                if (i >= mqVarArr.length) {
                    break;
                }
                mqVarArr[i].a(k, z, this.f[i]);
                i++;
            }
        }
        int min = Math.min(a(e2, 0), this.v);
        if (min > 0) {
            vf.a(this.m, 0, min);
            this.v -= min;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a_(long j) {
        int i = 0;
        if (f()) {
            return 0;
        }
        if (this.c && j > this.f160o.i()) {
            i = this.f160o.o();
        } else {
            int b = this.f160o.b(j, true, true);
            if (b != -1) {
                i = b;
            }
        }
        h();
        return i;
    }

    public final void b(long j) {
        ne neVar;
        boolean z;
        mq[] mqVarArr;
        this.u = j;
        if (f()) {
            this.t = j;
            return;
        }
        for (int i = 0; i < this.m.size(); i++) {
            neVar = this.m.get(i);
            int i2 = (neVar.h > j ? 1 : (neVar.h == j ? 0 : -1));
            if (i2 == 0 && neVar.a == C.TIME_UNSET) {
                break;
            }
            if (i2 > 0) {
                break;
            }
        }
        neVar = null;
        this.f160o.l();
        if (neVar != null) {
            z = this.f160o.c(neVar.a(0));
            this.b = 0L;
        } else {
            z = this.f160o.b(j, true, (j > e() ? 1 : (j == e() ? 0 : -1)) < 0) != -1;
            this.b = this.u;
        }
        if (z) {
            this.v = a(this.f160o.f(), 0);
            for (mq mqVar : this.p) {
                mqVar.l();
                mqVar.b(j, true, false);
            }
            return;
        }
        this.t = j;
        this.c = false;
        this.m.clear();
        this.v = 0;
        if (this.k.b()) {
            this.k.c();
            return;
        }
        this.f160o.a();
        for (mq mqVar2 : this.p) {
            mqVar2.a();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final void c() throws IOException {
        this.k.a();
        if (this.k.b()) {
            return;
        }
        this.g.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final long d() {
        if (this.c) {
            return Long.MIN_VALUE;
        }
        if (f()) {
            return this.t;
        }
        long j = this.u;
        ne i = i();
        if (!i.h()) {
            if (this.m.size() > 1) {
                ArrayList<ne> arrayList = this.m;
                i = arrayList.get(arrayList.size() - 2);
            } else {
                i = null;
            }
        }
        if (i != null) {
            j = Math.max(j, i.i);
        }
        return Math.max(j, this.f160o.i());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final long e() {
        if (f()) {
            return this.t;
        }
        if (this.c) {
            return Long.MIN_VALUE;
        }
        return i().i;
    }

    public final boolean f() {
        if (this.t != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tp
    public final void g() {
        this.f160o.a();
        for (mq mqVar : this.p) {
            mqVar.a();
        }
        nn<T> nnVar = this.s;
        if (nnVar != null) {
            nnVar.a(this);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final boolean c(long j) {
        List<ne> list;
        long j2;
        if (this.c || this.k.b()) {
            return false;
        }
        boolean f = f();
        if (f) {
            list = Collections.emptyList();
            j2 = this.t;
        } else {
            list = this.n;
            j2 = i().i;
        }
        this.g.a(j, j2, list, this.l);
        nk nkVar = this.l;
        boolean z = nkVar.b;
        ng ngVar = nkVar.a;
        nkVar.a = null;
        nkVar.b = false;
        if (z) {
            this.t = C.TIME_UNSET;
            this.c = true;
            return true;
        } else if (ngVar == null) {
            return false;
        } else {
            if (ngVar instanceof ne) {
                ne neVar = (ne) ngVar;
                if (f) {
                    long j3 = neVar.h;
                    long j4 = this.t;
                    if (j3 == j4) {
                        j4 = 0;
                    }
                    this.b = j4;
                    this.t = C.TIME_UNSET;
                }
                neVar.a(this.q);
                this.m.add(neVar);
            }
            this.i.a(ngVar.c, ngVar.d, this.a, ngVar.e, ngVar.f, ngVar.g, ngVar.h, ngVar.i, this.k.a(ngVar, this, this.j.a(ngVar.d)));
            return true;
        }
    }

    public final nm a(long j, int i) {
        for (int i2 = 0; i2 < this.p.length; i2++) {
            if (this.d[i2] == i) {
                qi.c(!this.f[i2]);
                this.f[i2] = true;
                this.p[i2].l();
                this.p[i2].b(j, true, true);
                return new nm(this, this, this.p[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    public final T a() {
        return this.g;
    }

    public final long a(long j, cm cmVar) {
        return this.g.a(j, cmVar);
    }

    public final void a(nn<T> nnVar) {
        this.s = nnVar;
        this.f160o.n();
        for (mq mqVar : this.p) {
            mqVar.n();
        }
        this.k.a(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a(bu buVar, ex exVar, boolean z) {
        if (f()) {
            return -3;
        }
        h();
        return this.f160o.a(buVar, exVar, z, this.c, this.b);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mu
    public final void a(long j) {
        int size;
        int a;
        if (this.k.b() || f() || (size = this.m.size()) <= (a = this.g.a(j, this.n))) {
            return;
        }
        while (true) {
            if (a >= size) {
                a = size;
                break;
            } else if (!a(a)) {
                break;
            } else {
                a++;
            }
        }
        if (a == size) {
            return;
        }
        long j2 = i().i;
        ne b = b(a);
        if (this.m.isEmpty()) {
            this.t = this.u;
        }
        this.c = false;
        this.i.a(this.a, b.h, j2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final boolean b() {
        if (this.c) {
            return true;
        }
        return !f() && this.f160o.d();
    }

    private final ne b(int i) {
        ne neVar = this.m.get(i);
        ArrayList<ne> arrayList = this.m;
        vf.a(arrayList, i, arrayList.size());
        this.v = Math.max(this.v, this.m.size());
        int i2 = 0;
        this.f160o.b(neVar.a(0));
        while (true) {
            mq[] mqVarArr = this.p;
            if (i2 >= mqVarArr.length) {
                return neVar;
            }
            mq mqVar = mqVarArr[i2];
            i2++;
            mqVar.b(neVar.a(i2));
        }
    }

    private final boolean a(int i) {
        int f;
        ne neVar = this.m.get(i);
        if (this.f160o.f() > neVar.a(0)) {
            return true;
        }
        int i2 = 0;
        do {
            mq[] mqVarArr = this.p;
            if (i2 >= mqVarArr.length) {
                return false;
            }
            f = mqVarArr[i2].f();
            i2++;
        } while (f <= neVar.a(i2));
        return true;
    }

    private final int a(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.m.size()) {
                return this.m.size() - 1;
            }
        } while (this.m.get(i2).a(0) <= i);
        return i2 - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    @Override // com.google.ads.interactivemedia.v3.internal.tl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ com.google.ads.interactivemedia.v3.internal.tm a(com.google.ads.interactivemedia.v3.internal.ng r25, long r26, long r28, java.io.IOException r30, int r31) {
        /*
            r24 = this;
            r0 = r24
            r14 = r30
            r12 = r25
            com.google.ads.interactivemedia.v3.internal.ng r12 = (com.google.ads.interactivemedia.v3.internal.ng) r12
            com.google.ads.interactivemedia.v3.internal.ty r1 = r12.j
            long r18 = r1.e()
            boolean r7 = r12 instanceof com.google.ads.interactivemedia.v3.internal.ne
            java.util.ArrayList<com.google.ads.interactivemedia.v3.internal.ne> r1 = r0.m
            int r1 = r1.size()
            r8 = 1
            int r9 = r1 + (-1)
            r1 = 0
            r10 = 0
            int r3 = (r18 > r1 ? 1 : (r18 == r1 ? 0 : -1))
            if (r3 == 0) goto L2b
            if (r7 == 0) goto L2b
            boolean r1 = r0.a(r9)
            if (r1 != 0) goto L29
            goto L2b
        L29:
            r11 = 0
            goto L2c
        L2b:
            r11 = 1
        L2c:
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r11 == 0) goto L3b
            com.google.ads.interactivemedia.v3.internal.ti r1 = r0.j
            long r1 = r1.a(r14)
            r5 = r1
            goto L3c
        L3b:
            r5 = r15
        L3c:
            T extends com.google.ads.interactivemedia.v3.internal.no r1 = r0.g
            r2 = r12
            r3 = r11
            r4 = r30
            boolean r1 = r1.a(r2, r3, r4, r5)
            if (r1 == 0) goto L6e
            if (r11 == 0) goto L67
            com.google.ads.interactivemedia.v3.internal.tm r1 = com.google.ads.interactivemedia.v3.internal.tj.b
            if (r7 == 0) goto L6f
            com.google.ads.interactivemedia.v3.internal.ne r2 = r0.b(r9)
            if (r2 != r12) goto L56
            r2 = 1
            goto L57
        L56:
            r2 = 0
        L57:
            com.google.ads.interactivemedia.v3.internal.qi.c(r2)
            java.util.ArrayList<com.google.ads.interactivemedia.v3.internal.ne> r2 = r0.m
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6f
            long r2 = r0.u
            r0.t = r2
            goto L6f
        L67:
            java.lang.String r1 = "ChunkSampleStream"
            java.lang.String r2 = "Ignoring attempt to cancel non-cancelable load."
            android.util.Log.w(r1, r2)
        L6e:
            r1 = 0
        L6f:
            if (r1 != 0) goto L84
            com.google.ads.interactivemedia.v3.internal.ti r1 = r0.j
            r2 = r31
            long r1 = r1.a(r14, r2)
            int r3 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r3 == 0) goto L82
            com.google.ads.interactivemedia.v3.internal.tm r1 = com.google.ads.interactivemedia.v3.internal.tj.a(r10, r1)
            goto L84
        L82:
            com.google.ads.interactivemedia.v3.internal.tm r1 = com.google.ads.interactivemedia.v3.internal.tj.c
        L84:
            r22 = r1
            boolean r1 = r22.a()
            r23 = r1 ^ 1
            r21 = r23
            com.google.ads.interactivemedia.v3.internal.lr r1 = r0.i
            com.google.ads.interactivemedia.v3.internal.sr r2 = r12.c
            com.google.ads.interactivemedia.v3.internal.ty r3 = r12.j
            android.net.Uri r3 = r3.f()
            com.google.ads.interactivemedia.v3.internal.ty r4 = r12.j
            java.util.Map r4 = r4.g()
            int r5 = r12.d
            int r6 = r0.a
            com.google.ads.interactivemedia.v3.internal.bs r7 = r12.e
            int r8 = r12.f
            java.lang.Object r9 = r12.g
            long r10 = r12.h
            long r12 = r12.i
            r14 = r26
            r16 = r28
            r20 = r30
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18, r20, r21)
            if (r23 == 0) goto Lbc
            com.google.ads.interactivemedia.v3.internal.mv<com.google.ads.interactivemedia.v3.internal.nl<T extends com.google.ads.interactivemedia.v3.internal.no>> r1 = r0.h
            r1.a(r0)
        Lbc:
            return r22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.nl.a(com.google.ads.interactivemedia.v3.internal.to, long, long, java.io.IOException, int):com.google.ads.interactivemedia.v3.internal.tm");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(ng ngVar, long j, long j2, boolean z) {
        ng ngVar2 = ngVar;
        this.i.b(ngVar2.c, ngVar2.j.f(), ngVar2.j.g(), ngVar2.d, this.a, ngVar2.e, ngVar2.f, ngVar2.g, ngVar2.h, ngVar2.i, j, j2, ngVar2.j.e());
        if (z) {
            return;
        }
        this.f160o.a();
        for (mq mqVar : this.p) {
            mqVar.a();
        }
        this.h.a(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tl
    public final /* synthetic */ void a(ng ngVar, long j, long j2) {
        ng ngVar2 = ngVar;
        this.g.a(ngVar2);
        this.i.a(ngVar2.c, ngVar2.j.f(), ngVar2.j.g(), ngVar2.d, this.a, ngVar2.e, ngVar2.f, ngVar2.g, ngVar2.h, ngVar2.i, j, j2, ngVar2.j.e());
        this.h.a(this);
    }
}
