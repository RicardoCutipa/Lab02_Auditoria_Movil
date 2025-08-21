package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import o.em5;
import o.tb2;
import o.x68;
import o.yv4;
/* loaded from: classes2.dex */
public final class n implements h {
    public final em5 a;
    public final yv4 b;
    public final String c;
    public String d;
    public x68 e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public long j;
    public int k;
    public long l;

    public n() {
        this(null);
    }

    public final void a(em5 em5Var) {
        boolean z;
        boolean z2;
        byte[] bArr = em5Var.a;
        int d = em5Var.d();
        for (int c = em5Var.c(); c < d; c++) {
            byte b = bArr[c];
            if ((b & 255) == 255) {
                z = true;
            } else {
                z = false;
            }
            if (this.i && (b & 224) == 224) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.i = z;
            if (z2) {
                em5Var.M(c + 1);
                this.i = false;
                this.a.a[1] = bArr[c];
                this.g = 2;
                this.f = 1;
                return;
            }
        }
        em5Var.M(d);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        while (em5Var.a() > 0) {
            int i = this.f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        e(em5Var);
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    f(em5Var);
                }
            } else {
                a(em5Var);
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
        this.l = j;
    }

    public final void e(em5 em5Var) {
        int min = Math.min(em5Var.a(), this.k - this.g);
        this.e.d(em5Var, min);
        int i = this.g + min;
        this.g = i;
        int i2 = this.k;
        if (i < i2) {
            return;
        }
        this.e.a(this.l, 1, i2, 0, null);
        this.l += this.j;
        this.g = 0;
        this.f = 0;
    }

    public final void f(em5 em5Var) {
        int min = Math.min(em5Var.a(), 4 - this.g);
        em5Var.h(this.a.a, this.g, min);
        int i = this.g + min;
        this.g = i;
        if (i < 4) {
            return;
        }
        this.a.M(0);
        if (!yv4.e(this.a.k(), this.b)) {
            this.g = 0;
            this.f = 1;
            return;
        }
        yv4 yv4Var = this.b;
        this.k = yv4Var.c;
        if (!this.h) {
            int i2 = yv4Var.d;
            this.j = (yv4Var.g * 1000000) / i2;
            this.e.c(Format.B(this.d, yv4Var.b, null, -1, 4096, yv4Var.e, i2, null, null, 0, this.c));
            this.h = true;
        }
        this.a.M(0);
        this.e.d(this.a, 4);
        this.f = 2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        this.f = 0;
        this.g = 0;
        this.i = false;
    }

    public n(String str) {
        this.f = 0;
        em5 em5Var = new em5(4);
        this.a = em5Var;
        em5Var.a[0] = -1;
        this.b = new yv4();
        this.c = str;
    }
}
