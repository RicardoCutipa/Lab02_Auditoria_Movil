package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import o.em5;
import o.fm5;
import o.ga4;
import o.k05;
import o.l05;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class k implements h {
    public final s a;
    public String b;
    public x68 c;
    public a d;
    public boolean e;
    public long l;
    public long m;
    public final boolean[] f = new boolean[3];
    public final k05 g = new k05(32, 128);
    public final k05 h = new k05(33, 128);
    public final k05 i = new k05(34, 128);
    public final k05 j = new k05(39, 128);
    public final k05 k = new k05(40, 128);
    public final em5 n = new em5();

    /* loaded from: classes2.dex */
    public static final class a {
        public final x68 a;
        public long b;
        public boolean c;
        public int d;
        public long e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public long k;
        public long l;
        public boolean m;

        public a(x68 x68Var) {
            this.a = x68Var;
        }

        public static boolean b(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        public static boolean c(int i) {
            return i < 32 || i == 40;
        }

        public void a(long j, int i, boolean z) {
            if (this.j && this.g) {
                this.m = this.c;
                this.j = false;
            } else if (this.h || this.g) {
                if (z && this.i) {
                    d(i + ((int) (j - this.b)));
                }
                this.k = this.b;
                this.l = this.e;
                this.m = this.c;
                this.i = true;
            }
        }

        public final void d(int i) {
            boolean z = this.m;
            this.a.a(this.l, z ? 1 : 0, (int) (this.b - this.k), i, null);
        }

        public void e(byte[] bArr, int i, int i2) {
            boolean z;
            if (this.f) {
                int i3 = this.d;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    if ((bArr[i4] & 128) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g = z;
                    this.f = false;
                    return;
                }
                this.d = i3 + (i2 - i);
            }
        }

        public void f() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void g(long j, int i, int i2, long j2, boolean z) {
            boolean z2;
            boolean z3 = false;
            this.g = false;
            this.h = false;
            this.e = j2;
            this.d = 0;
            this.b = j;
            if (!c(i2)) {
                if (this.i && !this.j) {
                    if (z) {
                        d(i);
                    }
                    this.i = false;
                }
                if (b(i2)) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            if (i2 >= 16 && i2 <= 21) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.c = z2;
            this.f = (z2 || i2 <= 9) ? true : true;
        }
    }

    public k(s sVar) {
        this.a = sVar;
    }

    private void a(long j, int i, int i2, long j2) {
        this.d.a(j, i, this.e);
        if (!this.e) {
            this.g.b(i2);
            this.h.b(i2);
            this.i.b(i2);
            if (this.g.c() && this.h.c() && this.i.c()) {
                this.c.c(f(this.b, this.g, this.h, this.i));
                this.e = true;
            }
        }
        if (this.j.b(i2)) {
            k05 k05Var = this.j;
            this.n.K(this.j.d, l05.k(k05Var.d, k05Var.e));
            this.n.N(5);
            this.a.a(j2, this.n);
        }
        if (this.k.b(i2)) {
            k05 k05Var2 = this.k;
            this.n.K(this.k.d, l05.k(k05Var2.d, k05Var2.e));
            this.n.N(5);
            this.a.a(j2, this.n);
        }
    }

    private void e(byte[] bArr, int i, int i2) {
        this.d.e(bArr, i, i2);
        if (!this.e) {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    public static Format f(String str, k05 k05Var, k05 k05Var2, k05 k05Var3) {
        int i;
        float f;
        int i2;
        int i3 = k05Var.e;
        byte[] bArr = new byte[k05Var2.e + i3 + k05Var3.e];
        System.arraycopy(k05Var.d, 0, bArr, 0, i3);
        System.arraycopy(k05Var2.d, 0, bArr, k05Var.e, k05Var2.e);
        System.arraycopy(k05Var3.d, 0, bArr, k05Var.e + k05Var2.e, k05Var3.e);
        fm5 fm5Var = new fm5(k05Var2.d, 0, k05Var2.e);
        fm5Var.l(44);
        int e = fm5Var.e(3);
        fm5Var.k();
        fm5Var.l(88);
        fm5Var.l(8);
        int i4 = 0;
        for (int i5 = 0; i5 < e; i5++) {
            if (fm5Var.d()) {
                i4 += 89;
            }
            if (fm5Var.d()) {
                i4 += 8;
            }
        }
        fm5Var.l(i4);
        if (e > 0) {
            fm5Var.l((8 - e) * 2);
        }
        fm5Var.h();
        int h = fm5Var.h();
        if (h == 3) {
            fm5Var.k();
        }
        int h2 = fm5Var.h();
        int h3 = fm5Var.h();
        if (fm5Var.d()) {
            int h4 = fm5Var.h();
            int h5 = fm5Var.h();
            int h6 = fm5Var.h();
            int h7 = fm5Var.h();
            int i6 = 1;
            if (h != 1 && h != 2) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            if (h == 1) {
                i6 = 2;
            }
            h2 -= i2 * (h4 + h5);
            h3 -= i6 * (h6 + h7);
        }
        int i7 = h2;
        int i8 = h3;
        fm5Var.h();
        fm5Var.h();
        int h8 = fm5Var.h();
        if (fm5Var.d()) {
            i = 0;
        } else {
            i = e;
        }
        while (i <= e) {
            fm5Var.h();
            fm5Var.h();
            fm5Var.h();
            i++;
        }
        fm5Var.h();
        fm5Var.h();
        fm5Var.h();
        fm5Var.h();
        fm5Var.h();
        fm5Var.h();
        if (fm5Var.d() && fm5Var.d()) {
            g(fm5Var);
        }
        fm5Var.l(2);
        if (fm5Var.d()) {
            fm5Var.l(8);
            fm5Var.h();
            fm5Var.h();
            fm5Var.k();
        }
        h(fm5Var);
        if (fm5Var.d()) {
            for (int i9 = 0; i9 < fm5Var.h(); i9++) {
                fm5Var.l(h8 + 5);
            }
        }
        fm5Var.l(2);
        float f2 = 1.0f;
        if (fm5Var.d() && fm5Var.d()) {
            int e2 = fm5Var.e(8);
            if (e2 == 255) {
                int e3 = fm5Var.e(16);
                int e4 = fm5Var.e(16);
                if (e3 != 0 && e4 != 0) {
                    f2 = e3 / e4;
                }
                f = f2;
            } else {
                float[] fArr = l05.b;
                if (e2 < fArr.length) {
                    f = fArr[e2];
                } else {
                    ga4.i("H265Reader", "Unexpected aspect_ratio_idc value: " + e2);
                }
            }
            return Format.N(str, MimeTypes.VIDEO_H265, null, -1, -1, i7, i8, -1.0f, Collections.singletonList(bArr), -1, f, null);
        }
        f = 1.0f;
        return Format.N(str, MimeTypes.VIDEO_H265, null, -1, -1, i7, i8, -1.0f, Collections.singletonList(bArr), -1, f, null);
    }

    public static void g(fm5 fm5Var) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (!fm5Var.d()) {
                    fm5Var.h();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        fm5Var.g();
                    }
                    for (int i4 = 0; i4 < min; i4++) {
                        fm5Var.g();
                    }
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    public static void h(fm5 fm5Var) {
        int h = fm5Var.h();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < h; i2++) {
            if (i2 != 0) {
                z = fm5Var.d();
            }
            if (z) {
                fm5Var.k();
                fm5Var.h();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (fm5Var.d()) {
                        fm5Var.k();
                    }
                }
            } else {
                int h2 = fm5Var.h();
                int h3 = fm5Var.h();
                int i4 = h2 + h3;
                for (int i5 = 0; i5 < h2; i5++) {
                    fm5Var.h();
                    fm5Var.k();
                }
                for (int i6 = 0; i6 < h3; i6++) {
                    fm5Var.h();
                    fm5Var.k();
                }
                i = i4;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        int i;
        while (em5Var.a() > 0) {
            int c = em5Var.c();
            int d = em5Var.d();
            byte[] bArr = em5Var.a;
            this.l += em5Var.a();
            this.c.d(em5Var, em5Var.a());
            while (c < d) {
                int c2 = l05.c(bArr, c, d, this.f);
                if (c2 == d) {
                    e(bArr, c, d);
                    return;
                }
                int e = l05.e(bArr, c2);
                int i2 = c2 - c;
                if (i2 > 0) {
                    e(bArr, c, c2);
                }
                int i3 = d - c2;
                long j = this.l - i3;
                if (i2 < 0) {
                    i = -i2;
                } else {
                    i = 0;
                }
                a(j, i3, i, this.m);
                i(j, i3, e, this.m);
                c = c2 + 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        this.b = dVar.b();
        x68 track = tb2Var.track(dVar.c(), 2);
        this.c = track;
        this.d = new a(track);
        this.a.b(tb2Var, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        this.m = j;
    }

    public final void i(long j, int i, int i2, long j2) {
        this.d.g(j, i, i2, j2, this.e);
        if (!this.e) {
            this.g.e(i2);
            this.h.e(i2);
            this.i.e(i2);
        }
        this.j.e(i2);
        this.k.e(i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        l05.a(this.f);
        this.g.d();
        this.h.d();
        this.i.d();
        this.j.d();
        this.k.d();
        this.d.f();
        this.l = 0L;
    }
}
