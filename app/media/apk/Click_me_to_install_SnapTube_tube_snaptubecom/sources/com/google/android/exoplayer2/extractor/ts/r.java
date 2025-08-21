package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import o.em5;
import o.ni8;
import o.o38;
import o.tb2;
/* loaded from: classes2.dex */
public final class r implements TsPayloadReader {
    public final q a;
    public final em5 b = new em5(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public r(q qVar) {
        this.a = qVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void a(o38 o38Var, tb2 tb2Var, TsPayloadReader.d dVar) {
        this.a.a(o38Var, tb2Var, dVar);
        this.f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void b(em5 em5Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = em5Var.c() + em5Var.z();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            em5Var.M(i2);
            this.d = 0;
        }
        while (em5Var.a() > 0) {
            int i3 = this.d;
            if (i3 < 3) {
                if (i3 == 0) {
                    int z3 = em5Var.z();
                    em5Var.M(em5Var.c() - 1);
                    if (z3 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(em5Var.a(), 3 - this.d);
                em5Var.h(this.b.a, this.d, min);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    this.b.I(3);
                    this.b.N(1);
                    int z4 = this.b.z();
                    int z5 = this.b.z();
                    if ((z4 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    this.c = (((z4 & 15) << 8) | z5) + 3;
                    int b = this.b.b();
                    int i5 = this.c;
                    if (b < i5) {
                        em5 em5Var2 = this.b;
                        byte[] bArr = em5Var2.a;
                        em5Var2.I(Math.min(4098, Math.max(i5, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.b.a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(em5Var.a(), this.c - this.d);
                em5Var.h(this.b.a, this.d, min2);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (ni8.u(this.b.a, 0, i7, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.I(this.c - 4);
                    } else {
                        this.b.I(i7);
                    }
                    this.a.b(this.b);
                    this.d = 0;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void seek() {
        this.f = true;
    }
}
