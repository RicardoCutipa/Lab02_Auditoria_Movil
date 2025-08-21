package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.CopyOnWriteArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class bd implements Runnable {
    private final cb a;
    private final CopyOnWriteArrayList<ar> b;
    private final rz c;
    private final boolean d;
    private final int e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;

    public bd(cb cbVar, cb cbVar2, CopyOnWriteArrayList<ar> copyOnWriteArrayList, rz rzVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        this.a = cbVar;
        this.b = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        this.c = rzVar;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.g = z2;
        this.l = z3;
        if (cbVar2.f != cbVar.f) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.h = z4;
        if (cbVar2.a == cbVar.a && cbVar2.b == cbVar.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.i = z5;
        if (cbVar2.g != cbVar.g) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.j = z6;
        this.k = cbVar2.i != cbVar.i;
    }

    public final /* synthetic */ void a(cf cfVar) {
        cfVar.a(this.l, this.a.f);
    }

    public final /* synthetic */ void b(cf cfVar) {
        cfVar.a(this.a.g);
    }

    public final /* synthetic */ void c(cf cfVar) {
        cb cbVar = this.a;
        cfVar.a(cbVar.h, cbVar.i.c);
    }

    public final /* synthetic */ void d(cf cfVar) {
        cfVar.a_(this.e);
    }

    public final /* synthetic */ void e(cf cfVar) {
        cb cbVar = this.a;
        cfVar.a(cbVar.a, cbVar.b, this.f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.i || this.f == 0) {
            ay.c(this.b, new as(this) { // from class: com.google.ads.interactivemedia.v3.internal.be
                private final bd a;

                {
                    this.a = this;
                }

                @Override // com.google.ads.interactivemedia.v3.internal.as
                public final void a(cf cfVar) {
                    this.a.e(cfVar);
                }
            });
        }
        if (this.d) {
            ay.c(this.b, new as(this) { // from class: com.google.ads.interactivemedia.v3.internal.bf
                private final bd a;

                {
                    this.a = this;
                }

                @Override // com.google.ads.interactivemedia.v3.internal.as
                public final void a(cf cfVar) {
                    this.a.d(cfVar);
                }
            });
        }
        if (this.k) {
            this.c.a(this.a.i.d);
            ay.c(this.b, new as(this) { // from class: com.google.ads.interactivemedia.v3.internal.bg
                private final bd a;

                {
                    this.a = this;
                }

                @Override // com.google.ads.interactivemedia.v3.internal.as
                public final void a(cf cfVar) {
                    this.a.c(cfVar);
                }
            });
        }
        if (this.j) {
            ay.c(this.b, new as(this) { // from class: com.google.ads.interactivemedia.v3.internal.bh
                private final bd a;

                {
                    this.a = this;
                }

                @Override // com.google.ads.interactivemedia.v3.internal.as
                public final void a(cf cfVar) {
                    this.a.b(cfVar);
                }
            });
        }
        if (this.h) {
            ay.c(this.b, new as(this) { // from class: com.google.ads.interactivemedia.v3.internal.bi
                private final bd a;

                {
                    this.a = this;
                }

                @Override // com.google.ads.interactivemedia.v3.internal.as
                public final void a(cf cfVar) {
                    this.a.a(cfVar);
                }
            });
        }
        if (this.g) {
            ay.c(this.b, bj.a);
        }
    }
}
