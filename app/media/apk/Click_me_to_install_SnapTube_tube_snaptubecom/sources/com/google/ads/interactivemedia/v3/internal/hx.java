package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class hx implements ic {
    private final us a;
    private final ut b;
    private final String c;
    private String d;
    private gc e;
    private int f;
    private int g;
    private boolean h;
    private long i;
    private bs j;
    private int k;
    private long l;

    public hx() {
        this(null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    public hx(String str) {
        us usVar = new us(new byte[128]);
        this.a = usVar;
        this.b = new ut(usVar.a);
        this.f = 0;
        this.c = str;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        jdVar.a();
        this.d = jdVar.c();
        this.e = fsVar.a(jdVar.b(), 1);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        this.l = j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(ut utVar) {
        while (utVar.b() > 0) {
            int i = this.f;
            if (i == 0) {
                while (true) {
                    if (utVar.b() <= 0) {
                        break;
                    } else if (!this.h) {
                        this.h = utVar.e() == 11;
                    } else {
                        int e = utVar.e();
                        if (e == 119) {
                            this.h = false;
                            this.f = 1;
                            byte[] bArr = this.b.a;
                            bArr[0] = 11;
                            bArr[1] = 119;
                            this.g = 2;
                            break;
                        }
                        this.h = e == 11;
                    }
                }
            } else if (i == 1) {
                byte[] bArr2 = this.b.a;
                int min = Math.min(utVar.b(), 128 - this.g);
                utVar.a(bArr2, this.g, min);
                int i2 = this.g + min;
                this.g = i2;
                if (i2 == 128) {
                    this.a.a(0);
                    db a = da.a(this.a);
                    bs bsVar = this.j;
                    if (bsVar == null || a.c != bsVar.s || a.b != bsVar.t || a.a != bsVar.h) {
                        bs a2 = bs.a(this.d, a.a, null, -1, -1, a.c, a.b, null, null, 0, this.c);
                        this.j = a2;
                        this.e.a(a2);
                    }
                    this.k = a.d;
                    this.i = (a.e * 1000000) / this.j.t;
                    this.b.c(0);
                    this.e.a(this.b, 128);
                    this.f = 2;
                }
            } else if (i == 2) {
                int min2 = Math.min(utVar.b(), this.k - this.g);
                this.e.a(utVar, min2);
                int i3 = this.g + min2;
                this.g = i3;
                int i4 = this.k;
                if (i3 == i4) {
                    this.e.a(this.l, 1, i4, 0, null);
                    this.l += this.i;
                    this.f = 0;
                }
            }
        }
    }
}
