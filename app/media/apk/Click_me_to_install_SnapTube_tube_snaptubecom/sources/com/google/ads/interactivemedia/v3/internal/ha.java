package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class ha implements gy {
    private final int a;
    private final int b;
    private final ut c;

    public ha(gw gwVar) {
        ut utVar = gwVar.be;
        this.c = utVar;
        utVar.c(12);
        this.a = utVar.p();
        this.b = utVar.p();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gy
    public final int a() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gy
    public final int b() {
        int i = this.a;
        if (i == 0) {
            return this.c.p();
        }
        return i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gy
    public final boolean c() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }
}
