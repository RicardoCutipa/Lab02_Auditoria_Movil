package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import o.em5;
import o.tb2;
import o.ux1;
import o.x68;
/* loaded from: classes2.dex */
public final class f implements h {
    public final String b;
    public String c;
    public x68 d;
    public int f;
    public int g;
    public long h;
    public Format i;
    public int j;
    public long k;
    public final em5 a = new em5(new byte[18]);
    public int e = 0;

    public f(String str) {
        this.b = str;
    }

    private boolean a(em5 em5Var, byte[] bArr, int i) {
        int min = Math.min(em5Var.a(), i - this.f);
        em5Var.h(bArr, this.f, min);
        int i2 = this.f + min;
        this.f = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    private void e() {
        byte[] bArr = this.a.a;
        if (this.i == null) {
            Format g = ux1.g(bArr, this.c, this.b, null);
            this.i = g;
            this.d.c(g);
        }
        this.j = ux1.a(bArr);
        this.h = (int) ((ux1.f(bArr) * 1000000) / this.i.w);
    }

    private boolean f(em5 em5Var) {
        while (em5Var.a() > 0) {
            int i = this.g << 8;
            this.g = i;
            int z = i | em5Var.z();
            this.g = z;
            if (ux1.d(z)) {
                byte[] bArr = this.a.a;
                int i2 = this.g;
                bArr[0] = (byte) ((i2 >> 24) & 255);
                bArr[1] = (byte) ((i2 >> 16) & 255);
                bArr[2] = (byte) ((i2 >> 8) & 255);
                bArr[3] = (byte) (i2 & 255);
                this.f = 4;
                this.g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        while (em5Var.a() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(em5Var.a(), this.j - this.f);
                        this.d.d(em5Var, min);
                        int i2 = this.f + min;
                        this.f = i2;
                        int i3 = this.j;
                        if (i2 == i3) {
                            this.d.a(this.k, 1, i3, 0, null);
                            this.k += this.h;
                            this.e = 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (a(em5Var, this.a.a, 18)) {
                    e();
                    this.a.M(0);
                    this.d.d(this.a, 18);
                    this.e = 2;
                }
            } else if (f(em5Var)) {
                this.e = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        this.c = dVar.b();
        this.d = tb2Var.track(dVar.c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        this.k = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
    }
}
