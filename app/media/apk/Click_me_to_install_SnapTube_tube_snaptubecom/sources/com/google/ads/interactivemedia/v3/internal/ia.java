package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class ia implements ic {
    private final String b;
    private String c;
    private gc d;
    private int f;
    private int g;
    private long h;
    private bs i;
    private int j;
    private long k;
    private final ut a = new ut(new byte[18]);
    private int e = 0;

    public ia(String str) {
        this.b = str;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        jdVar.a();
        this.c = jdVar.c();
        this.d = fsVar.a(jdVar.b(), 1);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        this.k = j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(ut utVar) {
        while (utVar.b() > 0) {
            int i = this.e;
            if (i == 0) {
                while (true) {
                    if (utVar.b() > 0) {
                        int i2 = this.g << 8;
                        this.g = i2;
                        int e = i2 | utVar.e();
                        this.g = e;
                        if (el.a(e)) {
                            byte[] bArr = this.a.a;
                            int i3 = this.g;
                            bArr[0] = (byte) (i3 >>> 24);
                            bArr[1] = (byte) (i3 >> 16);
                            bArr[2] = (byte) (i3 >> 8);
                            bArr[3] = (byte) i3;
                            this.f = 4;
                            this.g = 0;
                            this.e = 1;
                            break;
                        }
                    }
                }
            } else if (i == 1) {
                byte[] bArr2 = this.a.a;
                int min = Math.min(utVar.b(), 18 - this.f);
                utVar.a(bArr2, this.f, min);
                int i4 = this.f + min;
                this.f = i4;
                if (i4 == 18) {
                    byte[] bArr3 = this.a.a;
                    if (this.i == null) {
                        bs a = el.a(bArr3, this.c, this.b, null);
                        this.i = a;
                        this.d.a(a);
                    }
                    this.j = el.b(bArr3);
                    this.h = (int) ((el.a(bArr3) * 1000000) / this.i.t);
                    this.a.c(0);
                    this.d.a(this.a, 18);
                    this.e = 2;
                }
            } else if (i == 2) {
                int min2 = Math.min(utVar.b(), this.j - this.f);
                this.d.a(utVar, min2);
                int i5 = this.f + min2;
                this.f = i5;
                int i6 = this.j;
                if (i5 == i6) {
                    this.d.a(this.k, 1, i6, 0, null);
                    this.k += this.h;
                    this.e = 0;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
