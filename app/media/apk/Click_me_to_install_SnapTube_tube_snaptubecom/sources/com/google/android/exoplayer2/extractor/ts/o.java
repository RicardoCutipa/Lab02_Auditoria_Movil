package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.dm5;
import o.em5;
import o.ga4;
import o.o38;
import o.tb2;
/* loaded from: classes2.dex */
public final class o implements TsPayloadReader {
    public final h a;
    public final dm5 b = new dm5(new byte[10]);
    public int c = 0;
    public int d;
    public o38 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    public o(h hVar) {
        this.a = hVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void a(o38 o38Var, tb2 tb2Var, TsPayloadReader.d dVar) {
        this.e = o38Var;
        this.a.c(tb2Var, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public final void b(em5 em5Var, int i) {
        if ((i & 1) != 0) {
            int i2 = this.c;
            if (i2 != 0 && i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        if (this.j != -1) {
                            ga4.i("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        this.a.packetFinished();
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    ga4.i("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            f(1);
        }
        while (em5Var.a() > 0) {
            int i3 = this.c;
            if (i3 != 0) {
                int i4 = 0;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            int a = em5Var.a();
                            int i5 = this.j;
                            if (i5 != -1) {
                                i4 = a - i5;
                            }
                            if (i4 > 0) {
                                a -= i4;
                                em5Var.L(em5Var.c() + a);
                            }
                            this.a.b(em5Var);
                            int i6 = this.j;
                            if (i6 != -1) {
                                int i7 = i6 - a;
                                this.j = i7;
                                if (i7 == 0) {
                                    this.a.packetFinished();
                                    f(1);
                                }
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        if (c(em5Var, this.b.a, Math.min(10, this.i)) && c(em5Var, null, this.i)) {
                            e();
                            if (this.k) {
                                i4 = 4;
                            }
                            i |= i4;
                            this.a.d(this.l, i);
                            f(3);
                        }
                    }
                } else if (c(em5Var, this.b.a, 9)) {
                    if (d()) {
                        i4 = 2;
                    }
                    f(i4);
                }
            } else {
                em5Var.N(em5Var.a());
            }
        }
    }

    public final boolean c(em5 em5Var, byte[] bArr, int i) {
        int min = Math.min(em5Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            em5Var.N(min);
        } else {
            em5Var.h(bArr, this.d, min);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        this.b.o(0);
        int h = this.b.h(24);
        if (h != 1) {
            ga4.i("PesReader", "Unexpected start code prefix: " + h);
            this.j = -1;
            return false;
        }
        this.b.q(8);
        int h2 = this.b.h(16);
        this.b.q(5);
        this.k = this.b.g();
        this.b.q(2);
        this.f = this.b.g();
        this.g = this.b.g();
        this.b.q(6);
        int h3 = this.b.h(8);
        this.i = h3;
        if (h2 == 0) {
            this.j = -1;
        } else {
            this.j = (h2 - 3) - h3;
        }
        return true;
    }

    public final void e() {
        this.b.o(0);
        this.l = C.TIME_UNSET;
        if (this.f) {
            this.b.q(4);
            this.b.q(1);
            this.b.q(1);
            long h = (this.b.h(3) << 30) | (this.b.h(15) << 15) | this.b.h(15);
            this.b.q(1);
            if (!this.h && this.g) {
                this.b.q(4);
                this.b.q(1);
                this.b.q(1);
                this.b.q(1);
                this.e.b((this.b.h(3) << 30) | (this.b.h(15) << 15) | this.b.h(15));
                this.h = true;
            }
            this.l = this.e.b(h);
        }
    }

    public final void f(int i) {
        this.c = i;
        this.d = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public final void seek() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.seek();
    }
}
