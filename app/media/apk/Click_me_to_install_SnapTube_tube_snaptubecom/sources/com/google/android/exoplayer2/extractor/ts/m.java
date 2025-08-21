package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import o.dm5;
import o.em5;
import o.eu0;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class m implements h {
    public final String a;
    public final em5 b;
    public final dm5 c;
    public x68 d;
    public Format e;
    public String f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public boolean l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f199o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public int t;

    public m(String str) {
        this.a = str;
        em5 em5Var = new em5(1024);
        this.b = em5Var;
        this.c = new dm5(em5Var.a);
    }

    public static long a(dm5 dm5Var) {
        return dm5Var.h((dm5Var.h(2) + 1) * 8);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        while (em5Var.a() > 0) {
            int i = this.g;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            int min = Math.min(em5Var.a(), this.i - this.h);
                            em5Var.h(this.c.a, this.h, min);
                            int i2 = this.h + min;
                            this.h = i2;
                            if (i2 == this.i) {
                                this.c.o(0);
                                e(this.c);
                                this.g = 0;
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        int z = ((this.j & (-225)) << 8) | em5Var.z();
                        this.i = z;
                        if (z > this.b.a.length) {
                            k(z);
                        }
                        this.h = 0;
                        this.g = 3;
                    }
                } else {
                    int z2 = em5Var.z();
                    if ((z2 & 224) == 224) {
                        this.j = z2;
                        this.g = 2;
                    } else if (z2 != 86) {
                        this.g = 0;
                    }
                }
            } else if (em5Var.z() == 86) {
                this.g = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        this.d = tb2Var.track(dVar.c(), 1);
        this.f = dVar.b();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        this.k = j;
    }

    public final void e(dm5 dm5Var) {
        if (!dm5Var.g()) {
            this.l = true;
            j(dm5Var);
        } else if (!this.l) {
            return;
        }
        if (this.m == 0) {
            if (this.n == 0) {
                i(dm5Var, h(dm5Var));
                if (this.p) {
                    dm5Var.q((int) this.q);
                    return;
                }
                return;
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    public final int f(dm5 dm5Var) {
        int b = dm5Var.b();
        Pair i = eu0.i(dm5Var, true);
        this.r = ((Integer) i.first).intValue();
        this.t = ((Integer) i.second).intValue();
        return b - dm5Var.b();
    }

    public final void g(dm5 dm5Var) {
        int h = dm5Var.h(3);
        this.f199o = h;
        if (h != 0) {
            if (h != 1) {
                if (h != 3 && h != 4 && h != 5) {
                    if (h != 6 && h != 7) {
                        throw new IllegalStateException();
                    }
                    dm5Var.q(1);
                    return;
                }
                dm5Var.q(6);
                return;
            }
            dm5Var.q(9);
            return;
        }
        dm5Var.q(8);
    }

    public final int h(dm5 dm5Var) {
        int h;
        if (this.f199o == 0) {
            int i = 0;
            do {
                h = dm5Var.h(8);
                i += h;
            } while (h == 255);
            return i;
        }
        throw new ParserException();
    }

    public final void i(dm5 dm5Var, int i) {
        int e = dm5Var.e();
        if ((e & 7) == 0) {
            this.b.M(e >> 3);
        } else {
            dm5Var.i(this.b.a, 0, i * 8);
            this.b.M(0);
        }
        this.d.d(this.b, i);
        this.d.a(this.k, 1, i, 0, null);
        this.k += this.s;
    }

    public final void j(dm5 dm5Var) {
        int i;
        boolean g;
        int h = dm5Var.h(1);
        if (h == 1) {
            i = dm5Var.h(1);
        } else {
            i = 0;
        }
        this.m = i;
        if (i == 0) {
            if (h == 1) {
                a(dm5Var);
            }
            if (dm5Var.g()) {
                this.n = dm5Var.h(6);
                int h2 = dm5Var.h(4);
                int h3 = dm5Var.h(3);
                if (h2 == 0 && h3 == 0) {
                    if (h == 0) {
                        int e = dm5Var.e();
                        int f = f(dm5Var);
                        dm5Var.o(e);
                        byte[] bArr = new byte[(f + 7) / 8];
                        dm5Var.i(bArr, 0, f);
                        Format B = Format.B(this.f, MimeTypes.AUDIO_AAC, null, -1, -1, this.t, this.r, Collections.singletonList(bArr), null, 0, this.a);
                        if (!B.equals(this.e)) {
                            this.e = B;
                            this.s = 1024000000 / B.w;
                            this.d.c(B);
                        }
                    } else {
                        dm5Var.q(((int) a(dm5Var)) - f(dm5Var));
                    }
                    g(dm5Var);
                    boolean g2 = dm5Var.g();
                    this.p = g2;
                    this.q = 0L;
                    if (g2) {
                        if (h == 1) {
                            this.q = a(dm5Var);
                        } else {
                            do {
                                g = dm5Var.g();
                                this.q = (this.q << 8) + dm5Var.h(8);
                            } while (g);
                        }
                    }
                    if (dm5Var.g()) {
                        dm5Var.q(8);
                        return;
                    }
                    return;
                }
                throw new ParserException();
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    public final void k(int i) {
        this.b.I(i);
        this.c.m(this.b.a);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        this.g = 0;
        this.l = false;
    }
}
