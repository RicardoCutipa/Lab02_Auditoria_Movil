package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class iq implements iz {
    private final ip a;
    private final ut b = new ut(32);
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    public iq(ip ipVar) {
        this.a = ipVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.iz
    public final void a(ve veVar, fs fsVar, jd jdVar) {
        this.a.a(veVar, fsVar, jdVar);
        this.f = true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.iz
    public final void a() {
        this.f = true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.iz
    public final void a(ut utVar, int i) {
        boolean z = (i & 1) != 0;
        int d = z ? utVar.d() + utVar.e() : 0;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            utVar.c(d);
            this.d = 0;
        }
        while (utVar.b() > 0) {
            int i2 = this.d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int e = utVar.e();
                    utVar.c(utVar.d() - 1);
                    if (e == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(utVar.b(), 3 - this.d);
                utVar.a(this.b.a, this.d, min);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    this.b.a(3);
                    this.b.d(1);
                    int e2 = this.b.e();
                    int e3 = this.b.e();
                    this.e = (e2 & 128) != 0;
                    int i4 = (((e2 & 15) << 8) | e3) + 3;
                    this.c = i4;
                    ut utVar2 = this.b;
                    byte[] bArr = utVar2.a;
                    if (bArr.length < i4) {
                        utVar2.a(Math.min(4098, Math.max(i4, bArr.length << 1)));
                        System.arraycopy(bArr, 0, this.b.a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(utVar.b(), this.c - this.d);
                utVar.a(this.b.a, this.d, min2);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (this.e) {
                        if (vf.a(this.b.a, 0, i6, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.a(this.c - 4);
                    } else {
                        this.b.a(i6);
                    }
                    this.a.a(this.b);
                    this.d = 0;
                }
            }
        }
    }
}
