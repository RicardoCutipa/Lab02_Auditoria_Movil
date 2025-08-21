package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import o.dm5;
import o.em5;
import o.tb2;
import o.x1;
import o.x68;
/* loaded from: classes2.dex */
public final class d implements h {
    public final dm5 a;
    public final em5 b;
    public final String c;
    public String d;
    public x68 e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public long j;
    public Format k;
    public int l;
    public long m;

    public d() {
        this(null);
    }

    private boolean a(em5 em5Var, byte[] bArr, int i) {
        int min = Math.min(em5Var.a(), i - this.g);
        em5Var.h(bArr, this.g, min);
        int i2 = this.g + min;
        this.g = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    private void e() {
        this.a.o(0);
        x1.b d = x1.d(this.a);
        Format format = this.k;
        if (format == null || d.c != format.v || d.b != format.w || !"audio/ac4".equals(format.i)) {
            Format B = Format.B(this.d, "audio/ac4", null, -1, -1, d.c, d.b, null, null, 0, this.c);
            this.k = B;
            this.e.c(B);
        }
        this.l = d.d;
        this.j = (d.e * 1000000) / this.k.w;
    }

    private boolean f(em5 em5Var) {
        boolean z;
        int z2;
        boolean z3;
        while (true) {
            z = false;
            if (em5Var.a() <= 0) {
                return false;
            }
            if (!this.h) {
                if (em5Var.z() == 172) {
                    z = true;
                }
                this.h = z;
            } else {
                z2 = em5Var.z();
                if (z2 == 172) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.h = z3;
                if (z2 == 64 || z2 == 65) {
                    break;
                }
            }
        }
        if (z2 == 65) {
            z = true;
        }
        this.i = z;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        int i;
        while (em5Var.a() > 0) {
            int i2 = this.f;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int min = Math.min(em5Var.a(), this.l - this.g);
                        this.e.d(em5Var, min);
                        int i3 = this.g + min;
                        this.g = i3;
                        int i4 = this.l;
                        if (i3 == i4) {
                            this.e.a(this.m, 1, i4, 0, null);
                            this.m += this.j;
                            this.f = 0;
                        }
                    }
                } else if (a(em5Var, this.b.a, 16)) {
                    e();
                    this.b.M(0);
                    this.e.d(this.b, 16);
                    this.f = 2;
                }
            } else if (f(em5Var)) {
                this.f = 1;
                byte[] bArr = this.b.a;
                bArr[0] = -84;
                if (this.i) {
                    i = 65;
                } else {
                    i = 64;
                }
                bArr[1] = (byte) i;
                this.g = 2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        this.d = dVar.b();
        this.e = tb2Var.track(dVar.c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        this.m = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
    }

    public d(String str) {
        dm5 dm5Var = new dm5(new byte[16]);
        this.a = dm5Var;
        this.b = new em5(dm5Var.a);
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.c = str;
    }
}
