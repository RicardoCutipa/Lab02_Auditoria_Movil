package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import o.dm5;
import o.em5;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class b implements h {
    public final dm5 a;
    public final em5 b;
    public final String c;
    public String d;
    public x68 e;
    public int f;
    public int g;
    public boolean h;
    public long i;
    public Format j;
    public int k;
    public long l;

    public b() {
        this(null);
    }

    public final boolean a(em5 em5Var, byte[] bArr, int i) {
        int min = Math.min(em5Var.a(), i - this.g);
        em5Var.h(bArr, this.g, min);
        int i2 = this.g + min;
        this.g = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        while (em5Var.a() > 0) {
            int i = this.f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(em5Var.a(), this.k - this.g);
                        this.e.d(em5Var, min);
                        int i2 = this.g + min;
                        this.g = i2;
                        int i3 = this.k;
                        if (i2 == i3) {
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.i;
                            this.f = 0;
                        }
                    }
                } else if (a(em5Var, this.b.a, 128)) {
                    e();
                    this.b.M(0);
                    this.e.d(this.b, 128);
                    this.f = 2;
                }
            } else if (f(em5Var)) {
                this.f = 1;
                byte[] bArr = this.b.a;
                bArr[0] = 11;
                bArr[1] = 119;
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
        this.l = j;
    }

    public final void e() {
        this.a.o(0);
        Ac3Util.SyncFrameInfo e = Ac3Util.e(this.a);
        Format format = this.j;
        if (format == null || e.d != format.v || e.c != format.w || e.a != format.i) {
            Format B = Format.B(this.d, e.a, null, -1, -1, e.d, e.c, null, null, 0, this.c);
            this.j = B;
            this.e.c(B);
        }
        this.k = e.e;
        this.i = (e.f * 1000000) / this.j.w;
    }

    public final boolean f(em5 em5Var) {
        while (true) {
            boolean z = false;
            if (em5Var.a() <= 0) {
                return false;
            }
            if (!this.h) {
                if (em5Var.z() == 11) {
                    z = true;
                }
                this.h = z;
            } else {
                int z2 = em5Var.z();
                if (z2 == 119) {
                    this.h = false;
                    return true;
                }
                if (z2 == 11) {
                    z = true;
                }
                this.h = z;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        this.f = 0;
        this.g = 0;
        this.h = false;
    }

    public b(String str) {
        dm5 dm5Var = new dm5(new byte[128]);
        this.a = dm5Var;
        this.b = new em5(dm5Var.a);
        this.f = 0;
        this.c = str;
    }
}
