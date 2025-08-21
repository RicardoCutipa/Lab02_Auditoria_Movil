package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
public abstract class cj implements ci {
    private final int a;
    private ck b;
    private int c;
    private int d;
    private mt e;
    private bs[] f;
    private long g;
    private long h = Long.MIN_VALUE;
    private boolean i;

    public cj(int i) {
        this.a = i;
    }

    public boolean A() {
        if (i()) {
            return this.i;
        }
        return this.e.b();
    }

    public abstract int a(bs bsVar) throws aw;

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void a(float f) throws aw {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public cj b() {
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public um c() {
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public int f() {
        return this.d;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void g() throws aw {
        boolean z = true;
        if (this.d != 1) {
            z = false;
        }
        qi.c(z);
        this.d = 2;
        t();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public mt h() {
        return this.e;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public boolean i() {
        if (this.h == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public long j() {
        return this.h;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void k() {
        this.i = true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public boolean l() {
        return this.i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void m() throws IOException {
        this.e.c();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void p() throws aw {
        boolean z;
        if (this.d == 2) {
            z = true;
        } else {
            z = false;
        }
        qi.c(z);
        this.d = 1;
        u();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void q() {
        boolean z = true;
        if (this.d != 1) {
            z = false;
        }
        qi.c(z);
        this.d = 0;
        this.e = null;
        this.f = null;
        this.i = false;
        v();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void r() {
        boolean z;
        if (this.d == 0) {
            z = true;
        } else {
            z = false;
        }
        qi.c(z);
        w();
    }

    public int s() throws aw {
        return 0;
    }

    public void t() throws aw {
    }

    public void u() throws aw {
    }

    public void v() {
    }

    public void w() {
    }

    public bs[] x() {
        return this.f;
    }

    public ck y() {
        return this.b;
    }

    public int z() {
        return this.c;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void a(int i, Object obj) throws aw {
    }

    public int b(long j) {
        return this.e.a_(j - this.g);
    }

    public void a(long j, boolean z) throws aw {
    }

    public void a(boolean z) throws aw {
    }

    public void a(bs[] bsVarArr, long j) throws aw {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public int a() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void a(int i) {
        this.c = i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void a(ck ckVar, bs[] bsVarArr, mt mtVar, long j, boolean z, long j2) throws aw {
        qi.c(this.d == 0);
        this.b = ckVar;
        this.d = 1;
        a(z);
        a(bsVarArr, mtVar, j2);
        a(j, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void a(bs[] bsVarArr, mt mtVar, long j) throws aw {
        qi.c(!this.i);
        this.e = mtVar;
        this.h = j;
        this.f = bsVarArr;
        this.g = j;
        a(bsVarArr, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ci
    public void a(long j) throws aw {
        this.i = false;
        this.h = j;
        a(j, false);
    }

    public int a(bu buVar, ex exVar, boolean z) {
        int a = this.e.a(buVar, exVar, z);
        if (a == -4) {
            if (exVar.c()) {
                this.h = Long.MIN_VALUE;
                return this.i ? -4 : -3;
            }
            long j = exVar.c + this.g;
            exVar.c = j;
            this.h = Math.max(this.h, j);
        } else if (a == -5) {
            bs bsVar = buVar.a;
            long j2 = bsVar.l;
            if (j2 != Long.MAX_VALUE) {
                buVar.a = bsVar.a(j2 + this.g);
            }
        }
        return a;
    }

    public static boolean a(fe<?> feVar, fa faVar) {
        if (faVar == null) {
            return true;
        }
        if (feVar == null) {
            return false;
        }
        return feVar.a();
    }
}
