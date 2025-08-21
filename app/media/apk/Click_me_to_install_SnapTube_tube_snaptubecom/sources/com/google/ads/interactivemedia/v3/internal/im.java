package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class im implements ic {
    private final ut a;
    private final fw b;
    private final String c;
    private String d;
    private gc e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private int k;
    private long l;

    public im() {
        this(null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        this.f = 0;
        this.g = 0;
        this.i = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    public im(String str) {
        this.f = 0;
        ut utVar = new ut(4);
        this.a = utVar;
        utVar.a[0] = -1;
        this.b = new fw();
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
                byte[] bArr = utVar.a;
                int d = utVar.d();
                int c = utVar.c();
                while (true) {
                    if (d < c) {
                        byte b = bArr[d];
                        boolean z = (b & 255) == 255;
                        boolean z2 = this.i && (b & 224) == 224;
                        this.i = z;
                        if (z2) {
                            utVar.c(d + 1);
                            this.i = false;
                            this.a.a[1] = bArr[d];
                            this.g = 2;
                            this.f = 1;
                            break;
                        }
                        d++;
                    } else {
                        utVar.c(c);
                        break;
                    }
                }
            } else if (i == 1) {
                int min = Math.min(utVar.b(), 4 - this.g);
                utVar.a(this.a.a, this.g, min);
                int i2 = this.g + min;
                this.g = i2;
                if (i2 >= 4) {
                    this.a.c(0);
                    if (!fw.a(this.a.l(), this.b)) {
                        this.g = 0;
                        this.f = 1;
                    } else {
                        fw fwVar = this.b;
                        this.k = fwVar.c;
                        if (!this.h) {
                            int i3 = fwVar.d;
                            this.j = (fwVar.g * 1000000) / i3;
                            this.e.a(bs.a(this.d, fwVar.b, null, -1, 4096, fwVar.e, i3, null, null, 0, this.c));
                            this.h = true;
                        }
                        this.a.c(0);
                        this.e.a(this.a, 4);
                        this.f = 2;
                    }
                }
            } else if (i == 2) {
                int min2 = Math.min(utVar.b(), this.k - this.g);
                this.e.a(utVar, min2);
                int i4 = this.g + min2;
                this.g = i4;
                int i5 = this.k;
                if (i4 >= i5) {
                    this.e.a(this.l, 1, i5, 0, null);
                    this.l += this.j;
                    this.g = 0;
                    this.f = 0;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
