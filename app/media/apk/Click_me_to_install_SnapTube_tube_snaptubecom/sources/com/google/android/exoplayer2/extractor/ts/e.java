package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import o.dm5;
import o.em5;
import o.eu0;
import o.ga4;
import o.tb2;
import o.x68;
import o.xx1;
/* loaded from: classes2.dex */
public final class e implements h {
    public static final byte[] v = {73, 68, 51};
    public final boolean a;
    public final dm5 b;
    public final em5 c;
    public final String d;
    public String e;
    public x68 f;
    public x68 g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f194o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public x68 t;
    public long u;

    public e(boolean z) {
        this(z, null);
    }

    private boolean f(em5 em5Var, byte[] bArr, int i) {
        int min = Math.min(em5Var.a(), i - this.i);
        em5Var.h(bArr, this.i, min);
        int i2 = this.i + min;
        this.i = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public static boolean j(int i) {
        return (i & 65526) == 65520;
    }

    public final void a(em5 em5Var) {
        if (em5Var.a() == 0) {
            return;
        }
        this.b.a[0] = em5Var.a[em5Var.c()];
        this.b.o(2);
        int h = this.b.h(4);
        int i = this.n;
        if (i != -1 && h != i) {
            n();
            return;
        }
        if (!this.l) {
            this.l = true;
            this.m = this.f194o;
            this.n = h;
        }
        q();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        int i;
        while (em5Var.a() > 0) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                m(em5Var);
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            if (this.k) {
                                i = 7;
                            } else {
                                i = 5;
                            }
                            if (f(em5Var, this.b.a, i)) {
                                k();
                            }
                        }
                    } else if (f(em5Var, this.c.a, 10)) {
                        l();
                    }
                } else {
                    a(em5Var);
                }
            } else {
                g(em5Var);
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        this.e = dVar.b();
        this.f = tb2Var.track(dVar.c(), 1);
        if (this.a) {
            dVar.a();
            x68 track = tb2Var.track(dVar.c(), 4);
            this.g = track;
            track.c(Format.F(dVar.b(), MimeTypes.APPLICATION_ID3, null, -1, null));
            return;
        }
        this.g = new xx1();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        this.s = j;
    }

    public final boolean e(em5 em5Var, int i) {
        em5Var.M(i + 1);
        if (!t(em5Var, this.b.a, 1)) {
            return false;
        }
        this.b.o(4);
        int h = this.b.h(1);
        int i2 = this.m;
        if (i2 != -1 && h != i2) {
            return false;
        }
        if (this.n != -1) {
            if (!t(em5Var, this.b.a, 1)) {
                return true;
            }
            this.b.o(2);
            if (this.b.h(4) != this.n) {
                return false;
            }
            em5Var.M(i + 2);
        }
        if (!t(em5Var, this.b.a, 4)) {
            return true;
        }
        this.b.o(14);
        int h2 = this.b.h(13);
        if (h2 < 7) {
            return false;
        }
        byte[] bArr = em5Var.a;
        int d = em5Var.d();
        int i3 = i + h2;
        if (i3 >= d) {
            return true;
        }
        byte b = bArr[i3];
        if (b == -1) {
            int i4 = i3 + 1;
            if (i4 == d) {
                return true;
            }
            if (i((byte) -1, bArr[i4]) && ((bArr[i4] & 8) >> 3) == h) {
                return true;
            }
            return false;
        } else if (b != 73) {
            return false;
        } else {
            int i5 = i3 + 1;
            if (i5 == d) {
                return true;
            }
            if (bArr[i5] != 68) {
                return false;
            }
            int i6 = i3 + 2;
            if (i6 == d || bArr[i6] == 51) {
                return true;
            }
            return false;
        }
    }

    public final void g(em5 em5Var) {
        byte[] bArr = em5Var.a;
        int c = em5Var.c();
        int d = em5Var.d();
        while (c < d) {
            int i = c + 1;
            byte b = bArr[c];
            int i2 = b & 255;
            if (this.j == 512 && i((byte) -1, (byte) i2) && (this.l || e(em5Var, c - 1))) {
                this.f194o = (b & 8) >> 3;
                boolean z = true;
                if ((b & 1) != 0) {
                    z = false;
                }
                this.k = z;
                if (!this.l) {
                    o();
                } else {
                    q();
                }
                em5Var.M(i);
                return;
            }
            int i3 = this.j;
            int i4 = i2 | i3;
            if (i4 != 329) {
                if (i4 != 511) {
                    if (i4 != 836) {
                        if (i4 != 1075) {
                            if (i3 != 256) {
                                this.j = 256;
                            }
                        } else {
                            r();
                            em5Var.M(i);
                            return;
                        }
                    } else {
                        this.j = 1024;
                    }
                } else {
                    this.j = 512;
                }
            } else {
                this.j = 768;
            }
            c = i;
        }
        em5Var.M(c);
    }

    public long h() {
        return this.q;
    }

    public final boolean i(byte b, byte b2) {
        return j(((b & 255) << 8) | (b2 & 255));
    }

    public final void k() {
        this.b.o(0);
        if (!this.p) {
            int i = 2;
            int h = this.b.h(2) + 1;
            if (h != 2) {
                ga4.i("AdtsReader", "Detected audio object type: " + h + ", but assuming AAC LC.");
            } else {
                i = h;
            }
            this.b.q(5);
            byte[] a = eu0.a(i, this.n, this.b.h(3));
            Pair j = eu0.j(a);
            Format B = Format.B(this.e, MimeTypes.AUDIO_AAC, null, -1, -1, ((Integer) j.second).intValue(), ((Integer) j.first).intValue(), Collections.singletonList(a), null, 0, this.d);
            this.q = 1024000000 / B.w;
            this.f.c(B);
            this.p = true;
        } else {
            this.b.q(10);
        }
        this.b.q(4);
        int h2 = this.b.h(13);
        int i2 = h2 - 7;
        if (this.k) {
            i2 = h2 - 9;
        }
        s(this.f, this.q, 0, i2);
    }

    public final void l() {
        this.g.d(this.c, 10);
        this.c.M(6);
        s(this.g, 0L, 10, this.c.y() + 10);
    }

    public final void m(em5 em5Var) {
        int min = Math.min(em5Var.a(), this.r - this.i);
        this.t.d(em5Var, min);
        int i = this.i + min;
        this.i = i;
        int i2 = this.r;
        if (i == i2) {
            this.t.a(this.s, 1, i2, 0, null);
            this.s += this.u;
            p();
        }
    }

    public final void n() {
        this.l = false;
        p();
    }

    public final void o() {
        this.h = 1;
        this.i = 0;
    }

    public final void p() {
        this.h = 0;
        this.i = 0;
        this.j = 256;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    public final void q() {
        this.h = 3;
        this.i = 0;
    }

    public final void r() {
        this.h = 2;
        this.i = v.length;
        this.r = 0;
        this.c.M(0);
    }

    public final void s(x68 x68Var, long j, int i, int i2) {
        this.h = 4;
        this.i = i;
        this.t = x68Var;
        this.u = j;
        this.r = i2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        n();
    }

    public final boolean t(em5 em5Var, byte[] bArr, int i) {
        if (em5Var.a() < i) {
            return false;
        }
        em5Var.h(bArr, 0, i);
        return true;
    }

    public e(boolean z, String str) {
        this.b = new dm5(new byte[7]);
        this.c = new em5(Arrays.copyOf(v, 10));
        p();
        this.m = -1;
        this.n = -1;
        this.q = C.TIME_UNSET;
        this.a = z;
        this.d = str;
    }
}
