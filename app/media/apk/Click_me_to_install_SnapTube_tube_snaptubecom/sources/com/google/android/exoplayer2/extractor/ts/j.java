package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import o.em5;
import o.eu0;
import o.fm5;
import o.k05;
import o.l05;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class j implements h {
    public final s a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public x68 j;
    public b k;
    public boolean l;
    public long m;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final k05 d = new k05(7, 128);
    public final k05 e = new k05(8, 128);
    public final k05 f = new k05(6, 128);

    /* renamed from: o  reason: collision with root package name */
    public final em5 f196o = new em5();

    /* loaded from: classes2.dex */
    public static final class b {
        public final x68 a;
        public final boolean b;
        public final boolean c;
        public final fm5 f;
        public byte[] g;
        public int h;
        public int i;
        public long j;
        public boolean k;
        public long l;

        /* renamed from: o  reason: collision with root package name */
        public boolean f197o;
        public long p;
        public long q;
        public boolean r;
        public final SparseArray d = new SparseArray();
        public final SparseArray e = new SparseArray();
        public a m = new a();
        public a n = new a();

        /* loaded from: classes2.dex */
        public static final class a {
            public boolean a;
            public boolean b;
            public l05.b c;
            public int d;
            public int e;
            public int f;
            public int g;
            public boolean h;
            public boolean i;
            public boolean j;
            public boolean k;
            public int l;
            public int m;
            public int n;

            /* renamed from: o  reason: collision with root package name */
            public int f198o;
            public int p;

            public a() {
            }

            public void b() {
                this.b = false;
                this.a = false;
            }

            public final boolean c(a aVar) {
                boolean z;
                boolean z2;
                if (this.a) {
                    if (!aVar.a || this.f != aVar.f || this.g != aVar.g || this.h != aVar.h) {
                        return true;
                    }
                    if (this.i && aVar.i && this.j != aVar.j) {
                        return true;
                    }
                    int i = this.d;
                    int i2 = aVar.d;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    int i3 = this.c.k;
                    if (i3 == 0 && aVar.c.k == 0 && (this.m != aVar.m || this.n != aVar.n)) {
                        return true;
                    }
                    if ((i3 == 1 && aVar.c.k == 1 && (this.f198o != aVar.f198o || this.p != aVar.p)) || (z = this.k) != (z2 = aVar.k)) {
                        return true;
                    }
                    if (z && z2 && this.l != aVar.l) {
                        return true;
                    }
                }
                return false;
            }

            public boolean d() {
                int i;
                if (this.b && ((i = this.e) == 7 || i == 2)) {
                    return true;
                }
                return false;
            }

            public void e(l05.b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.c = bVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.f198o = i8;
                this.p = i9;
                this.a = true;
                this.b = true;
            }

            public void f(int i) {
                this.e = i;
                this.b = true;
            }
        }

        public b(x68 x68Var, boolean z, boolean z2) {
            this.a = x68Var;
            this.b = z;
            this.c = z2;
            byte[] bArr = new byte[128];
            this.g = bArr;
            this.f = new fm5(bArr, 0, 0);
            g();
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0155  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.j.b.a(byte[], int, int):void");
        }

        public boolean b(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.i == 9 || (this.c && this.n.c(this.m))) {
                if (z && this.f197o) {
                    d(i + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.f197o = true;
            }
            if (this.b) {
                z2 = this.n.d();
            }
            boolean z4 = this.r;
            int i2 = this.i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.r = z5;
            return z5;
        }

        public boolean c() {
            return this.c;
        }

        public final void d(int i) {
            boolean z = this.r;
            this.a.a(this.q, z ? 1 : 0, (int) (this.j - this.p), i, null);
        }

        public void e(l05.a aVar) {
            this.e.append(aVar.a, aVar);
        }

        public void f(l05.b bVar) {
            this.d.append(bVar.d, bVar);
        }

        public void g() {
            this.k = false;
            this.f197o = false;
            this.n.b();
        }

        public void h(long j, int i, long j2) {
            this.i = i;
            this.l = j2;
            this.j = j;
            if (!this.b || i != 1) {
                if (this.c) {
                    if (i != 5 && i != 1 && i != 2) {
                        return;
                    }
                } else {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            aVar.b();
            this.h = 0;
            this.k = true;
        }
    }

    public j(s sVar, boolean z, boolean z2) {
        this.a = sVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(long j, int i, int i2, long j2) {
        if (!this.l || this.k.c()) {
            this.d.b(i2);
            this.e.b(i2);
            if (!this.l) {
                if (this.d.c() && this.e.c()) {
                    ArrayList arrayList = new ArrayList();
                    k05 k05Var = this.d;
                    arrayList.add(Arrays.copyOf(k05Var.d, k05Var.e));
                    k05 k05Var2 = this.e;
                    arrayList.add(Arrays.copyOf(k05Var2.d, k05Var2.e));
                    k05 k05Var3 = this.d;
                    l05.b i3 = l05.i(k05Var3.d, 3, k05Var3.e);
                    k05 k05Var4 = this.e;
                    l05.a h = l05.h(k05Var4.d, 3, k05Var4.e);
                    this.j.c(Format.N(this.i, MimeTypes.VIDEO_H264, eu0.c(i3.a, i3.b, i3.c), -1, -1, i3.e, i3.f, -1.0f, arrayList, -1, i3.g, null));
                    this.l = true;
                    this.k.f(i3);
                    this.k.e(h);
                    this.d.d();
                    this.e.d();
                }
            } else if (this.d.c()) {
                k05 k05Var5 = this.d;
                this.k.f(l05.i(k05Var5.d, 3, k05Var5.e));
                this.d.d();
            } else if (this.e.c()) {
                k05 k05Var6 = this.e;
                this.k.e(l05.h(k05Var6.d, 3, k05Var6.e));
                this.e.d();
            }
        }
        if (this.f.b(i2)) {
            k05 k05Var7 = this.f;
            this.f196o.K(this.f.d, l05.k(k05Var7.d, k05Var7.e));
            this.f196o.M(4);
            this.a.a(j2, this.f196o);
        }
        if (this.k.b(j, i, this.l, this.n)) {
            this.n = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        int i;
        int c = em5Var.c();
        int d = em5Var.d();
        byte[] bArr = em5Var.a;
        this.g += em5Var.a();
        this.j.d(em5Var, em5Var.a());
        while (true) {
            int c2 = l05.c(bArr, c, d, this.h);
            if (c2 == d) {
                e(bArr, c, d);
                return;
            }
            int f = l05.f(bArr, c2);
            int i2 = c2 - c;
            if (i2 > 0) {
                e(bArr, c, c2);
            }
            int i3 = d - c2;
            long j = this.g - i3;
            if (i2 < 0) {
                i = -i2;
            } else {
                i = 0;
            }
            a(j, i3, i, this.m);
            f(j, f, this.m);
            c = c2 + 3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        this.i = dVar.b();
        x68 track = tb2Var.track(dVar.c(), 2);
        this.j = track;
        this.k = new b(track, this.b, this.c);
        this.a.b(tb2Var, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        boolean z;
        this.m = j;
        boolean z2 = this.n;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z2 | z;
    }

    public final void e(byte[] bArr, int i, int i2) {
        if (!this.l || this.k.c()) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    public final void f(long j, int i, long j2) {
        if (!this.l || this.k.c()) {
            this.d.e(i);
            this.e.e(i);
        }
        this.f.e(i);
        this.k.h(j, i, j2);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        l05.a(this.h);
        this.d.d();
        this.e.d();
        this.f.d();
        this.k.g();
        this.g = 0L;
        this.n = false;
    }
}
