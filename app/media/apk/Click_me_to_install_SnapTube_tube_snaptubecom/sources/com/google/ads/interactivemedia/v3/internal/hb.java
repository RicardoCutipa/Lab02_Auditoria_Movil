package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class hb implements gy {
    private final ut a;
    private final int b;
    private final int c;
    private int d;
    private int e;

    public hb(gw gwVar) {
        ut utVar = gwVar.be;
        this.a = utVar;
        utVar.c(12);
        this.c = utVar.p() & 255;
        this.b = utVar.p();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gy
    public final int a() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gy
    public final int b() {
        int i = this.c;
        if (i == 8) {
            return this.a.e();
        }
        if (i == 16) {
            return this.a.f();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            int e = this.a.e();
            this.e = e;
            return (e & 240) >> 4;
        }
        return this.e & 15;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gy
    public final boolean c() {
        return false;
    }
}
