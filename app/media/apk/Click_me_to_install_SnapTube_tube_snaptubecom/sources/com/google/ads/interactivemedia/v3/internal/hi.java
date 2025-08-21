package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class hi {
    public final gc a;
    public hr c;
    public hd d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final ht b = new ht();
    private final ut i = new ut(1);
    private final ut j = new ut();

    public hi(gc gcVar) {
        this.a = gcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        hs e = e();
        if (e == null) {
            return;
        }
        ut utVar = this.b.p;
        int i = e.d;
        if (i != 0) {
            utVar.d(i);
        }
        if (this.b.c(this.e)) {
            utVar.d(utVar.f() * 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final hs e() {
        ht htVar = this.b;
        int i = htVar.a.a;
        hs hsVar = htVar.n;
        if (hsVar == null) {
            hsVar = this.c.a(i);
        }
        if (hsVar != null && hsVar.a) {
            return hsVar;
        }
        return null;
    }

    public final void a(hr hrVar, hd hdVar) {
        this.c = (hr) qi.a(hrVar);
        this.d = (hd) qi.a(hdVar);
        this.a.a(hrVar.f);
        a();
    }

    public final boolean b() {
        this.e++;
        int i = this.f + 1;
        this.f = i;
        int[] iArr = this.b.g;
        int i2 = this.g;
        if (i == iArr[i2]) {
            this.g = i2 + 1;
            this.f = 0;
            return false;
        }
        return true;
    }

    public final int c() {
        ut utVar;
        int i;
        hs e = e();
        if (e == null) {
            return 0;
        }
        int i2 = e.d;
        if (i2 != 0) {
            utVar = this.b.p;
        } else {
            byte[] bArr = e.e;
            this.j.a(bArr, bArr.length);
            ut utVar2 = this.j;
            i2 = bArr.length;
            utVar = utVar2;
        }
        boolean c = this.b.c(this.e);
        ut utVar3 = this.i;
        byte[] bArr2 = utVar3.a;
        if (c) {
            i = 128;
        } else {
            i = 0;
        }
        bArr2[0] = (byte) (i | i2);
        utVar3.c(0);
        this.a.a(this.i, 1);
        this.a.a(utVar, i2);
        if (!c) {
            return i2 + 1;
        }
        ut utVar4 = this.b.p;
        int f = utVar4.f();
        utVar4.d(-2);
        int i3 = (f * 6) + 2;
        this.a.a(utVar4, i3);
        return i2 + 1 + i3;
    }

    public final void a() {
        ht htVar = this.b;
        htVar.d = 0;
        htVar.r = 0L;
        htVar.l = false;
        htVar.q = false;
        htVar.n = null;
        this.e = 0;
        this.g = 0;
        this.f = 0;
        this.h = 0;
    }

    public static /* synthetic */ hs b(hi hiVar) {
        return hiVar.e();
    }

    public static /* synthetic */ void a(hi hiVar) {
        hiVar.d();
    }
}
