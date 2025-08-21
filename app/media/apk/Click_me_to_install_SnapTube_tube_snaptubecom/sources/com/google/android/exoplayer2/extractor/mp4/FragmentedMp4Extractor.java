package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.a;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import o.ac2;
import o.em5;
import o.ga4;
import o.h17;
import o.i52;
import o.i96;
import o.jo0;
import o.ju;
import o.l05;
import o.mb2;
import o.ni8;
import o.o38;
import o.p68;
import o.pj0;
import o.q68;
import o.tb2;
import o.vg7;
import o.x1;
import o.x68;
import o.xh1;
import o.y06;
/* loaded from: classes2.dex */
public class FragmentedMp4Extractor implements Extractor {
    public static final ac2 I = new ac2() { // from class: o.kt2
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] k;
            k = FragmentedMp4Extractor.k();
            return k;
        }
    };
    public static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final Format K = Format.E(null, MimeTypes.APPLICATION_EMSG, Long.MAX_VALUE);
    public int A;
    public int B;
    public int C;
    public boolean D;
    public tb2 E;
    public x68[] F;
    public x68[] G;
    public boolean H;
    public final int a;
    public final Track b;
    public final List c;
    public final SparseArray d;
    public final em5 e;
    public final em5 f;
    public final em5 g;
    public final byte[] h;
    public final em5 i;
    public final o38 j;
    public final i52 k;
    public final em5 l;
    public final ArrayDeque m;
    public final ArrayDeque n;

    /* renamed from: o  reason: collision with root package name */
    public final x68 f191o;
    public int p;
    public int q;
    public long r;
    public int s;
    public em5 t;
    public long u;
    public int v;
    public long w;
    public long x;
    public long y;
    public b z;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    /* loaded from: classes2.dex */
    public static final class a {
        public final long a;
        public final int b;

        public a(long j, int i) {
            this.a = j;
            this.b = i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final x68 a;
        public Track d;
        public xh1 e;
        public int f;
        public int g;
        public int h;
        public int i;
        public final q68 b = new q68();
        public final em5 c = new em5();
        public final em5 j = new em5(1);
        public final em5 k = new em5();

        public b(x68 x68Var) {
            this.a = x68Var;
        }

        public final p68 c() {
            q68 q68Var = this.b;
            int i = q68Var.a.a;
            p68 p68Var = q68Var.f638o;
            if (p68Var == null) {
                p68Var = this.d.a(i);
            }
            if (p68Var == null || !p68Var.a) {
                return null;
            }
            return p68Var;
        }

        public void d(Track track, xh1 xh1Var) {
            this.d = (Track) ju.e(track);
            this.e = (xh1) ju.e(xh1Var);
            this.a.c(track.f);
            g();
        }

        public boolean e() {
            this.f++;
            int i = this.g + 1;
            this.g = i;
            int[] iArr = this.b.h;
            int i2 = this.h;
            if (i != iArr[i2]) {
                return true;
            }
            this.h = i2 + 1;
            this.g = 0;
            return false;
        }

        public int f(int i, int i2) {
            em5 em5Var;
            boolean z;
            int i3;
            p68 c = c();
            if (c == null) {
                return 0;
            }
            int i4 = c.d;
            if (i4 != 0) {
                em5Var = this.b.q;
            } else {
                byte[] bArr = c.e;
                this.k.K(bArr, bArr.length);
                em5 em5Var2 = this.k;
                i4 = bArr.length;
                em5Var = em5Var2;
            }
            boolean g = this.b.g(this.f);
            if (!g && i2 == 0) {
                z = false;
            } else {
                z = true;
            }
            em5 em5Var3 = this.j;
            byte[] bArr2 = em5Var3.a;
            if (z) {
                i3 = 128;
            } else {
                i3 = 0;
            }
            bArr2[0] = (byte) (i3 | i4);
            em5Var3.M(0);
            this.a.d(this.j, 1);
            this.a.d(em5Var, i4);
            if (!z) {
                return i4 + 1;
            }
            if (!g) {
                this.c.I(8);
                em5 em5Var4 = this.c;
                byte[] bArr3 = em5Var4.a;
                bArr3[0] = 0;
                bArr3[1] = 1;
                bArr3[2] = (byte) ((i2 >> 8) & 255);
                bArr3[3] = (byte) (i2 & 255);
                bArr3[4] = (byte) ((i >> 24) & 255);
                bArr3[5] = (byte) ((i >> 16) & 255);
                bArr3[6] = (byte) ((i >> 8) & 255);
                bArr3[7] = (byte) (i & 255);
                this.a.d(em5Var4, 8);
                return i4 + 9;
            }
            em5 em5Var5 = this.b.q;
            int F = em5Var5.F();
            em5Var5.N(-2);
            int i5 = (F * 6) + 2;
            if (i2 != 0) {
                this.c.I(i5);
                this.c.h(em5Var5.a, 0, i5);
                em5Var5.N(i5);
                em5Var5 = this.c;
                byte[] bArr4 = em5Var5.a;
                int i6 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
                bArr4[2] = (byte) ((i6 >> 8) & 255);
                bArr4[3] = (byte) (i6 & 255);
            }
            this.a.d(em5Var5, i5);
            return i4 + 1 + i5;
        }

        public void g() {
            this.b.f();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
        }

        public void h(long j) {
            int i = this.f;
            while (true) {
                q68 q68Var = this.b;
                if (i < q68Var.f && q68Var.c(i) < j) {
                    if (this.b.l[i]) {
                        this.i = i;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }

        public final void i() {
            p68 c = c();
            if (c == null) {
                return;
            }
            em5 em5Var = this.b.q;
            int i = c.d;
            if (i != 0) {
                em5Var.N(i);
            }
            if (this.b.g(this.f)) {
                em5Var.N(em5Var.F() * 6);
            }
        }

        public void j(DrmInitData drmInitData) {
            String str;
            p68 a = this.d.a(this.b.a.a);
            if (a != null) {
                str = a.b;
            } else {
                str = null;
            }
            this.a.c(this.d.f.d(drmInitData.c(str)));
        }
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    public static Pair A(em5 em5Var, long j) {
        long E;
        long E2;
        em5Var.M(8);
        int c = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
        em5Var.N(4);
        long B = em5Var.B();
        if (c == 0) {
            E = em5Var.B();
            E2 = em5Var.B();
        } else {
            E = em5Var.E();
            E2 = em5Var.E();
        }
        long j2 = E;
        long j3 = j + E2;
        long E0 = ni8.E0(j2, 1000000L, B);
        em5Var.N(2);
        int F = em5Var.F();
        int[] iArr = new int[F];
        long[] jArr = new long[F];
        long[] jArr2 = new long[F];
        long[] jArr3 = new long[F];
        long j4 = j2;
        long j5 = E0;
        int i = 0;
        while (i < F) {
            int k = em5Var.k();
            if ((k & Integer.MIN_VALUE) == 0) {
                long B2 = em5Var.B();
                iArr[i] = k & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j5;
                long j6 = j4 + B2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                int i2 = F;
                int[] iArr2 = iArr;
                long E02 = ni8.E0(j6, 1000000L, B);
                jArr4[i] = E02 - jArr5[i];
                em5Var.N(4);
                j3 += iArr2[i];
                i++;
                iArr = iArr2;
                jArr3 = jArr5;
                jArr2 = jArr4;
                jArr = jArr;
                F = i2;
                j4 = j6;
                j5 = E02;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(E0), new jo0(iArr, jArr, jArr2, jArr3));
    }

    public static long B(em5 em5Var) {
        em5Var.M(8);
        if (com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k()) == 1) {
            return em5Var.E();
        }
        return em5Var.B();
    }

    public static b C(em5 em5Var, SparseArray sparseArray) {
        int i;
        int i2;
        int i3;
        int i4;
        em5Var.M(8);
        int b2 = com.google.android.exoplayer2.extractor.mp4.a.b(em5Var.k());
        b j = j(sparseArray, em5Var.k());
        if (j == null) {
            return null;
        }
        if ((b2 & 1) != 0) {
            long E = em5Var.E();
            q68 q68Var = j.b;
            q68Var.c = E;
            q68Var.d = E;
        }
        xh1 xh1Var = j.e;
        if ((b2 & 2) != 0) {
            i = em5Var.k() - 1;
        } else {
            i = xh1Var.a;
        }
        if ((b2 & 8) != 0) {
            i2 = em5Var.k();
        } else {
            i2 = xh1Var.b;
        }
        if ((b2 & 16) != 0) {
            i3 = em5Var.k();
        } else {
            i3 = xh1Var.c;
        }
        if ((b2 & 32) != 0) {
            i4 = em5Var.k();
        } else {
            i4 = xh1Var.d;
        }
        j.b.a = new xh1(i, i2, i3, i4);
        return j;
    }

    public static void D(a.C0212a c0212a, SparseArray sparseArray, int i, byte[] bArr) {
        String str;
        b C = C(c0212a.g(1952868452).b, sparseArray);
        if (C == null) {
            return;
        }
        q68 q68Var = C.b;
        long j = q68Var.s;
        C.g();
        if (c0212a.g(1952867444) != null && (i & 2) == 0) {
            j = B(c0212a.g(1952867444).b);
        }
        G(c0212a, C, j, i);
        p68 a2 = C.d.a(q68Var.a.a);
        a.b g = c0212a.g(1935763834);
        if (g != null) {
            w(a2, g.b, q68Var);
        }
        a.b g2 = c0212a.g(1935763823);
        if (g2 != null) {
            v(g2.b, q68Var);
        }
        a.b g3 = c0212a.g(1936027235);
        if (g3 != null) {
            z(g3.b, q68Var);
        }
        if (a2 != null) {
            str = a2.b;
        } else {
            str = null;
        }
        x(c0212a, str, q68Var);
        int size = c0212a.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            a.b bVar = (a.b) c0212a.c.get(i2);
            if (bVar.a == 1970628964) {
                H(bVar.b, q68Var, bArr);
            }
        }
    }

    public static Pair E(em5 em5Var) {
        em5Var.M(12);
        return Pair.create(Integer.valueOf(em5Var.k()), new xh1(em5Var.k() - 1, em5Var.k(), em5Var.k(), em5Var.k()));
    }

    public static int F(b bVar, int i, long j, int i2, em5 em5Var, int i3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j2;
        int i4;
        boolean z7;
        int i5;
        boolean z8;
        int i6;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        em5Var.M(8);
        int b2 = com.google.android.exoplayer2.extractor.mp4.a.b(em5Var.k());
        Track track = bVar.d;
        q68 q68Var = bVar.b;
        xh1 xh1Var = q68Var.a;
        q68Var.h[i] = em5Var.D();
        long[] jArr = q68Var.g;
        long j3 = q68Var.c;
        jArr[i] = j3;
        if ((b2 & 1) != 0) {
            jArr[i] = j3 + em5Var.k();
        }
        if ((b2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i7 = xh1Var.d;
        if (z) {
            i7 = em5Var.k();
        }
        if ((b2 & 256) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((b2 & 512) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((b2 & 1024) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((b2 & 2048) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        long[] jArr2 = track.h;
        long j4 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j4 = ni8.E0(track.i[0], 1000000L, track.c);
        }
        int[] iArr = q68Var.i;
        int[] iArr2 = q68Var.j;
        long[] jArr3 = q68Var.k;
        boolean[] zArr = q68Var.l;
        int i8 = i7;
        if (track.b == 2 && (i2 & 1) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i9 = i3 + q68Var.h[i];
        long j5 = track.c;
        long j6 = j4;
        if (i > 0) {
            j2 = q68Var.s;
        } else {
            j2 = j;
        }
        long j7 = j2;
        int i10 = i3;
        while (i10 < i9) {
            if (z2) {
                i4 = em5Var.k();
            } else {
                i4 = xh1Var.b;
            }
            int e = e(i4);
            if (z3) {
                i5 = em5Var.k();
                z7 = z2;
            } else {
                z7 = z2;
                i5 = xh1Var.c;
            }
            int e2 = e(i5);
            if (z4) {
                z8 = z;
                i6 = em5Var.k();
            } else if (i10 == 0 && z) {
                z8 = z;
                i6 = i8;
            } else {
                z8 = z;
                i6 = xh1Var.d;
            }
            if (z5) {
                z9 = z5;
                z10 = z3;
                z11 = z4;
                iArr2[i10] = (int) ((em5Var.k() * 1000000) / j5);
            } else {
                z9 = z5;
                z10 = z3;
                z11 = z4;
                iArr2[i10] = 0;
            }
            jArr3[i10] = ni8.E0(j7, 1000000L, j5) - j6;
            iArr[i10] = e2;
            if (((i6 >> 16) & 1) == 0 && (!z6 || i10 == 0)) {
                z12 = true;
            } else {
                z12 = false;
            }
            zArr[i10] = z12;
            i10++;
            j7 += e;
            j5 = j5;
            z2 = z7;
            z = z8;
            z5 = z9;
            z3 = z10;
            z4 = z11;
        }
        q68Var.s = j7;
        return i9;
    }

    public static void G(a.C0212a c0212a, b bVar, long j, int i) {
        List list = c0212a.c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            a.b bVar2 = (a.b) list.get(i4);
            if (bVar2.a == 1953658222) {
                em5 em5Var = bVar2.b;
                em5Var.M(12);
                int D = em5Var.D();
                if (D > 0) {
                    i3 += D;
                    i2++;
                }
            }
        }
        bVar.h = 0;
        bVar.g = 0;
        bVar.f = 0;
        bVar.b.e(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            a.b bVar3 = (a.b) list.get(i7);
            if (bVar3.a == 1953658222) {
                i6 = F(bVar, i5, j, i, bVar3.b, i6);
                i5++;
            }
        }
    }

    public static void H(em5 em5Var, q68 q68Var, byte[] bArr) {
        em5Var.M(8);
        em5Var.h(bArr, 0, 16);
        if (!Arrays.equals(bArr, J)) {
            return;
        }
        y(em5Var, 16, q68Var);
    }

    private void I(long j) {
        while (!this.m.isEmpty() && ((a.C0212a) this.m.peek()).b == j) {
            n((a.C0212a) this.m.pop());
        }
        f();
    }

    private boolean J(mb2 mb2Var) {
        if (this.s == 0) {
            if (!mb2Var.readFully(this.l.a, 0, 8, true)) {
                return false;
            }
            this.s = 8;
            this.l.M(0);
            this.r = this.l.B();
            this.q = this.l.k();
        }
        long j = this.r;
        if (j == 1) {
            mb2Var.readFully(this.l.a, 8, 8);
            this.s += 8;
            this.r = this.l.E();
        } else if (j == 0) {
            long length = mb2Var.getLength();
            if (length == -1 && !this.m.isEmpty()) {
                length = ((a.C0212a) this.m.peek()).b;
            }
            if (length != -1) {
                this.r = (length - mb2Var.getPosition()) + this.s;
            }
        }
        if (this.r >= this.s) {
            long position = mb2Var.getPosition() - this.s;
            if (this.q == 1836019558) {
                int size = this.d.size();
                for (int i = 0; i < size; i++) {
                    q68 q68Var = ((b) this.d.valueAt(i)).b;
                    q68Var.b = position;
                    q68Var.d = position;
                    q68Var.c = position;
                }
            }
            int i2 = this.q;
            if (i2 == 1835295092) {
                this.z = null;
                this.u = this.r + position;
                if (!this.H) {
                    this.E.h(new h17.b(this.x, position));
                    this.H = true;
                }
                this.p = 2;
                return true;
            }
            if (N(i2)) {
                long position2 = (mb2Var.getPosition() + this.r) - 8;
                this.m.push(new a.C0212a(this.q, position2));
                if (this.r == this.s) {
                    I(position2);
                } else {
                    f();
                }
            } else if (O(this.q)) {
                if (this.s == 8) {
                    long j2 = this.r;
                    if (j2 <= 2147483647L) {
                        em5 em5Var = new em5((int) j2);
                        this.t = em5Var;
                        System.arraycopy(this.l.a, 0, em5Var.a, 0, 8);
                        this.p = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.r <= 2147483647L) {
                this.t = null;
                this.p = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    private static boolean N(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    private static boolean O(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783;
    }

    public static int e(int i) {
        if (i >= 0) {
            return i;
        }
        throw new ParserException("Unexpected negtive value: " + i);
    }

    private void f() {
        this.p = 0;
        this.s = 0;
    }

    public static DrmInitData h(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            a.b bVar = (a.b) list.get(i);
            if (bVar.a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.b.a;
                UUID d = i96.d(bArr);
                if (d == null) {
                    ga4.i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(d, MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    public static b i(SparseArray sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            b bVar2 = (b) sparseArray.valueAt(i);
            int i2 = bVar2.h;
            q68 q68Var = bVar2.b;
            if (i2 != q68Var.e) {
                long j2 = q68Var.g[i2];
                if (j2 < j) {
                    bVar = bVar2;
                    j = j2;
                }
            }
        }
        return bVar;
    }

    public static b j(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (b) sparseArray.valueAt(0);
        }
        return (b) sparseArray.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] k() {
        return new Extractor[]{new FragmentedMp4Extractor()};
    }

    public static long t(em5 em5Var) {
        em5Var.M(8);
        if (com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k()) == 0) {
            return em5Var.B();
        }
        return em5Var.E();
    }

    public static void u(a.C0212a c0212a, SparseArray sparseArray, int i, byte[] bArr) {
        int size = c0212a.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            a.C0212a c0212a2 = (a.C0212a) c0212a.d.get(i2);
            if (c0212a2.a == 1953653094) {
                D(c0212a2, sparseArray, i, bArr);
            }
        }
    }

    public static void v(em5 em5Var, q68 q68Var) {
        long E;
        em5Var.M(8);
        int k = em5Var.k();
        if ((com.google.android.exoplayer2.extractor.mp4.a.b(k) & 1) == 1) {
            em5Var.N(8);
        }
        int D = em5Var.D();
        if (D == 1) {
            int c = com.google.android.exoplayer2.extractor.mp4.a.c(k);
            long j = q68Var.d;
            if (c == 0) {
                E = em5Var.B();
            } else {
                E = em5Var.E();
            }
            q68Var.d = j + E;
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + D);
    }

    public static void w(p68 p68Var, em5 em5Var, q68 q68Var) {
        int i;
        boolean z;
        int i2 = p68Var.d;
        em5Var.M(8);
        boolean z2 = true;
        if ((com.google.android.exoplayer2.extractor.mp4.a.b(em5Var.k()) & 1) == 1) {
            em5Var.N(8);
        }
        int z3 = em5Var.z();
        int D = em5Var.D();
        if (D <= q68Var.f) {
            if (z3 == 0) {
                boolean[] zArr = q68Var.n;
                i = 0;
                for (int i3 = 0; i3 < D; i3++) {
                    int z4 = em5Var.z();
                    i += z4;
                    if (z4 > i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zArr[i3] = z;
                }
            } else {
                if (z3 <= i2) {
                    z2 = false;
                }
                i = z3 * D;
                Arrays.fill(q68Var.n, 0, D, z2);
            }
            Arrays.fill(q68Var.n, D, q68Var.f, false);
            if (i > 0) {
                q68Var.d(i);
                return;
            }
            return;
        }
        throw new ParserException("Saiz sample count " + D + " is greater than fragment sample count" + q68Var.f);
    }

    public static void x(a.C0212a c0212a, String str, q68 q68Var) {
        boolean z;
        byte[] bArr = null;
        em5 em5Var = null;
        em5 em5Var2 = null;
        for (int i = 0; i < c0212a.c.size(); i++) {
            a.b bVar = (a.b) c0212a.c.get(i);
            em5 em5Var3 = bVar.b;
            int i2 = bVar.a;
            if (i2 == 1935828848) {
                em5Var3.M(12);
                if (em5Var3.k() == 1936025959) {
                    em5Var = em5Var3;
                }
            } else if (i2 == 1936158820) {
                em5Var3.M(12);
                if (em5Var3.k() == 1936025959) {
                    em5Var2 = em5Var3;
                }
            }
        }
        if (em5Var != null && em5Var2 != null) {
            em5Var.M(8);
            int c = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
            em5Var.N(4);
            if (c == 1) {
                em5Var.N(4);
            }
            if (em5Var.k() == 1) {
                em5Var2.M(8);
                int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var2.k());
                em5Var2.N(4);
                if (c2 == 1) {
                    if (em5Var2.B() == 0) {
                        throw new ParserException("Variable length description in sgpd found (unsupported)");
                    }
                } else if (c2 >= 2) {
                    em5Var2.N(4);
                }
                if (em5Var2.B() == 1) {
                    em5Var2.N(1);
                    int z2 = em5Var2.z();
                    int i3 = (z2 & 240) >> 4;
                    int i4 = z2 & 15;
                    if (em5Var2.z() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return;
                    }
                    int z3 = em5Var2.z();
                    byte[] bArr2 = new byte[16];
                    em5Var2.h(bArr2, 0, 16);
                    if (z3 == 0) {
                        int z4 = em5Var2.z();
                        bArr = new byte[z4];
                        em5Var2.h(bArr, 0, z4);
                    }
                    q68Var.m = true;
                    q68Var.f638o = new p68(z, str, z3, bArr2, i3, i4, bArr);
                    return;
                }
                throw new ParserException("Entry count in sgpd != 1 (unsupported).");
            }
            throw new ParserException("Entry count in sbgp != 1 (unsupported).");
        }
    }

    public static void y(em5 em5Var, int i, q68 q68Var) {
        boolean z;
        em5Var.M(i + 8);
        int b2 = com.google.android.exoplayer2.extractor.mp4.a.b(em5Var.k());
        if ((b2 & 1) == 0) {
            if ((b2 & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int D = em5Var.D();
            if (D == 0) {
                Arrays.fill(q68Var.n, 0, q68Var.f, false);
                return;
            } else if (D == q68Var.f) {
                Arrays.fill(q68Var.n, 0, D, z);
                q68Var.d(em5Var.a());
                q68Var.b(em5Var);
                return;
            } else {
                throw new ParserException("Senc sample count " + D + " is different from fragment sample count" + q68Var.f);
            }
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static void z(em5 em5Var, q68 q68Var) {
        y(em5Var, 0, q68Var);
    }

    public final void K(mb2 mb2Var) {
        int i = ((int) this.r) - this.s;
        em5 em5Var = this.t;
        if (em5Var != null) {
            mb2Var.readFully(em5Var.a, 8, i);
            p(new a.b(this.q, this.t), mb2Var.getPosition());
        } else {
            mb2Var.skipFully(i);
        }
        I(mb2Var.getPosition());
    }

    public final void L(mb2 mb2Var) {
        int size = this.d.size();
        b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            q68 q68Var = ((b) this.d.valueAt(i)).b;
            if (q68Var.r) {
                long j2 = q68Var.d;
                if (j2 < j) {
                    bVar = (b) this.d.valueAt(i);
                    j = j2;
                }
            }
        }
        if (bVar == null) {
            this.p = 3;
            return;
        }
        int position = (int) (j - mb2Var.getPosition());
        if (position >= 0) {
            mb2Var.skipFully(position);
            bVar.b.a(mb2Var);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [o.x68] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public final boolean M(mb2 mb2Var) {
        ?? r13;
        x68.a aVar;
        boolean z;
        int b2;
        int i = 4;
        int i2 = 1;
        int i3 = 0;
        if (this.p == 3) {
            if (this.z == null) {
                b i4 = i(this.d);
                if (i4 == null) {
                    int position = (int) (this.u - mb2Var.getPosition());
                    if (position >= 0) {
                        mb2Var.skipFully(position);
                        f();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int position2 = (int) (i4.b.g[i4.h] - mb2Var.getPosition());
                if (position2 < 0) {
                    ga4.i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                    position2 = 0;
                }
                mb2Var.skipFully(position2);
                this.z = i4;
            }
            b bVar = this.z;
            int[] iArr = bVar.b.i;
            int i5 = bVar.f;
            int i6 = iArr[i5];
            this.A = i6;
            if (i5 < bVar.i) {
                mb2Var.skipFully(i6);
                this.z.i();
                if (!this.z.e()) {
                    this.z = null;
                }
                this.p = 3;
                return true;
            }
            if (bVar.d.g == 1) {
                this.A = i6 - 8;
                mb2Var.skipFully(8);
            }
            if ("audio/ac4".equals(this.z.d.f.i)) {
                this.B = this.z.f(this.A, 7);
                x1.a(this.A, this.i);
                this.z.a.d(this.i, 7);
                this.B += 7;
            } else {
                this.B = this.z.f(this.A, 0);
            }
            this.A += this.B;
            this.p = 4;
            this.C = 0;
        }
        b bVar2 = this.z;
        q68 q68Var = bVar2.b;
        Track track = bVar2.d;
        ?? r10 = bVar2.a;
        int i7 = bVar2.f;
        long c = q68Var.c(i7);
        o38 o38Var = this.j;
        if (o38Var != null) {
            c = o38Var.a(c);
        }
        long j = c;
        int i8 = track.j;
        if (i8 == 0) {
            while (true) {
                int i9 = this.B;
                int i10 = this.A;
                if (i9 >= i10) {
                    break;
                }
                this.B += r10.b(mb2Var, i10 - i9, false);
            }
        } else {
            byte[] bArr = this.f.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i11 = i8 + 1;
            int i12 = 4 - i8;
            while (this.B < this.A) {
                int i13 = this.C;
                if (i13 == 0) {
                    mb2Var.readFully(bArr, i12, i11);
                    this.f.M(i3);
                    int k = this.f.k();
                    if (k >= i2) {
                        this.C = k - 1;
                        this.e.M(i3);
                        r10.d(this.e, i);
                        r10.d(this.f, i2);
                        if (this.G.length > 0 && l05.g(track.f.i, bArr[i])) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.D = z;
                        this.B += 5;
                        this.A += i12;
                    } else {
                        throw new ParserException("Invalid NAL length");
                    }
                } else {
                    if (this.D) {
                        this.g.I(i13);
                        mb2Var.readFully(this.g.a, i3, this.C);
                        r10.d(this.g, this.C);
                        b2 = this.C;
                        em5 em5Var = this.g;
                        int k2 = l05.k(em5Var.a, em5Var.d());
                        this.g.M(MimeTypes.VIDEO_H265.equals(track.f.i) ? 1 : 0);
                        this.g.L(k2);
                        pj0.a(j, this.g, this.G);
                    } else {
                        b2 = r10.b(mb2Var, i13, false);
                    }
                    this.B += b2;
                    this.C -= b2;
                    i = 4;
                    i2 = 1;
                    i3 = 0;
                }
            }
        }
        boolean z2 = q68Var.l[i7];
        p68 c2 = this.z.c();
        if (c2 != null) {
            r13 = z2 | true;
            aVar = c2.c;
        } else {
            r13 = z2;
            aVar = null;
        }
        r10.a(j, r13, this.A, 0, aVar);
        s(j);
        if (!this.z.e()) {
            this.z = null;
        }
        this.p = 3;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        return vg7.b(mb2Var);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.E = tb2Var;
        Track track = this.b;
        if (track != null) {
            b bVar = new b(tb2Var.track(0, track.b));
            bVar.d(this.b, new xh1(0, 0, 0, 0));
            this.d.put(0, bVar);
            l();
            this.E.endTracks();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        while (true) {
            int i = this.p;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (M(mb2Var)) {
                            return 0;
                        }
                    } else {
                        L(mb2Var);
                    }
                } else {
                    K(mb2Var);
                }
            } else if (!J(mb2Var)) {
                return -1;
            }
        }
    }

    public final xh1 g(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (xh1) sparseArray.valueAt(0);
        }
        return (xh1) ju.e((xh1) sparseArray.get(i));
    }

    public final void l() {
        int i;
        if (this.F == null) {
            x68[] x68VarArr = new x68[2];
            this.F = x68VarArr;
            x68 x68Var = this.f191o;
            if (x68Var != null) {
                x68VarArr[0] = x68Var;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.a & 4) != 0) {
                x68VarArr[i] = this.E.track(this.d.size(), 4);
                i++;
            }
            x68[] x68VarArr2 = (x68[]) Arrays.copyOf(this.F, i);
            this.F = x68VarArr2;
            for (x68 x68Var2 : x68VarArr2) {
                x68Var2.c(K);
            }
        }
        if (this.G == null) {
            this.G = new x68[this.c.size()];
            for (int i2 = 0; i2 < this.G.length; i2++) {
                x68 track = this.E.track(this.d.size() + 1 + i2, 3);
                track.c((Format) this.c.get(i2));
                this.G[i2] = track;
            }
        }
    }

    public Track m(Track track) {
        return track;
    }

    public final void n(a.C0212a c0212a) {
        int i = c0212a.a;
        if (i == 1836019574) {
            r(c0212a);
        } else if (i == 1836019558) {
            q(c0212a);
        } else if (!this.m.isEmpty()) {
            ((a.C0212a) this.m.peek()).d(c0212a);
        }
    }

    public final void o(em5 em5Var) {
        long E0;
        long j;
        String str;
        long E02;
        String str2;
        long B;
        long j2;
        x68[] x68VarArr;
        x68[] x68VarArr2 = this.F;
        if (x68VarArr2 != null && x68VarArr2.length != 0) {
            em5Var.M(8);
            int c = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
            if (c != 0) {
                if (c != 1) {
                    ga4.i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + c);
                    return;
                }
                long B2 = em5Var.B();
                j2 = ni8.E0(em5Var.E(), 1000000L, B2);
                long E03 = ni8.E0(em5Var.B(), 1000L, B2);
                long B3 = em5Var.B();
                str = (String) ju.e(em5Var.t());
                E02 = E03;
                B = B3;
                str2 = (String) ju.e(em5Var.t());
                E0 = -9223372036854775807L;
            } else {
                String str3 = (String) ju.e(em5Var.t());
                String str4 = (String) ju.e(em5Var.t());
                long B4 = em5Var.B();
                E0 = ni8.E0(em5Var.B(), 1000000L, B4);
                long j3 = this.y;
                if (j3 != C.TIME_UNSET) {
                    j = j3 + E0;
                } else {
                    j = -9223372036854775807L;
                }
                str = str3;
                E02 = ni8.E0(em5Var.B(), 1000L, B4);
                str2 = str4;
                B = em5Var.B();
                j2 = j;
            }
            byte[] bArr = new byte[em5Var.a()];
            em5Var.h(bArr, 0, em5Var.a());
            em5 em5Var2 = new em5(this.k.a(new EventMessage(str, str2, E02, B, bArr)));
            int a2 = em5Var2.a();
            for (x68 x68Var : this.F) {
                em5Var2.M(0);
                x68Var.d(em5Var2, a2);
            }
            if (j2 == C.TIME_UNSET) {
                this.n.addLast(new a(E0, a2));
                this.v += a2;
                return;
            }
            o38 o38Var = this.j;
            if (o38Var != null) {
                j2 = o38Var.a(j2);
            }
            for (x68 x68Var2 : this.F) {
                x68Var2.a(j2, 1, a2, 0, null);
            }
        }
    }

    public final void p(a.b bVar, long j) {
        if (!this.m.isEmpty()) {
            ((a.C0212a) this.m.peek()).e(bVar);
            return;
        }
        int i = bVar.a;
        if (i == 1936286840) {
            Pair A = A(bVar.b, j);
            this.y = ((Long) A.first).longValue();
            this.E.h((h17) A.second);
            this.H = true;
        } else if (i == 1701671783) {
            o(bVar.b);
        }
    }

    public final void q(a.C0212a c0212a) {
        u(c0212a, this.d, this.a, this.h);
        DrmInitData h = h(c0212a.c);
        if (h != null) {
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                ((b) this.d.valueAt(i)).j(h);
            }
        }
        if (this.w != C.TIME_UNSET) {
            int size2 = this.d.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((b) this.d.valueAt(i2)).h(this.w);
            }
            this.w = C.TIME_UNSET;
        }
    }

    public final void r(a.C0212a c0212a) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        int i3 = 0;
        boolean z3 = true;
        if (this.b == null) {
            z = true;
        } else {
            z = false;
        }
        ju.h(z, "Unexpected moov box.");
        DrmInitData h = h(c0212a.c);
        a.C0212a f = c0212a.f(1836475768);
        SparseArray sparseArray = new SparseArray();
        int size = f.c.size();
        long j = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            a.b bVar = (a.b) f.c.get(i4);
            int i5 = bVar.a;
            if (i5 == 1953654136) {
                Pair E = E(bVar.b);
                sparseArray.put(((Integer) E.first).intValue(), (xh1) E.second);
            } else if (i5 == 1835362404) {
                j = t(bVar.b);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = c0212a.d.size();
        int i6 = 0;
        while (i6 < size2) {
            a.C0212a c0212a2 = (a.C0212a) c0212a.d.get(i6);
            if (c0212a2.a == 1953653099) {
                a.b g = c0212a.g(1836476516);
                if ((this.a & 16) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i = i6;
                boolean z4 = z2;
                i2 = size2;
                Track m = m(com.google.android.exoplayer2.extractor.mp4.b.v(c0212a2, g, j, h, z4, false));
                if (m != null) {
                    sparseArray2.put(m.a, m);
                }
            } else {
                i = i6;
                i2 = size2;
            }
            i6 = i + 1;
            size2 = i2;
        }
        int size3 = sparseArray2.size();
        if (this.d.size() == 0) {
            while (i3 < size3) {
                Track track = (Track) sparseArray2.valueAt(i3);
                b bVar2 = new b(this.E.track(i3, track.b));
                bVar2.d(track, g(sparseArray, track.a));
                this.d.put(track.a, bVar2);
                this.x = Math.max(this.x, track.e);
                i3++;
            }
            l();
            this.E.endTracks();
            return;
        }
        if (this.d.size() != size3) {
            z3 = false;
        }
        ju.g(z3);
        while (i3 < size3) {
            Track track2 = (Track) sparseArray2.valueAt(i3);
            ((b) this.d.get(track2.a)).d(track2, g(sparseArray, track2.a));
            i3++;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public final void s(long j) {
        while (!this.n.isEmpty()) {
            a aVar = (a) this.n.removeFirst();
            this.v -= aVar.b;
            long j2 = aVar.a + j;
            o38 o38Var = this.j;
            if (o38Var != null) {
                j2 = o38Var.a(j2);
            }
            for (x68 x68Var : this.F) {
                x68Var.a(j2, 1, aVar.b, this.v, null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            ((b) this.d.valueAt(i)).g();
        }
        this.n.clear();
        this.v = 0;
        this.w = j2;
        this.m.clear();
        f();
    }

    public FragmentedMp4Extractor(int i) {
        this(i, null);
    }

    public FragmentedMp4Extractor(int i, o38 o38Var) {
        this(i, o38Var, null, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, o38 o38Var, Track track) {
        this(i, o38Var, track, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, o38 o38Var, Track track, List list) {
        this(i, o38Var, track, list, null);
    }

    public FragmentedMp4Extractor(int i, o38 o38Var, Track track, List list, x68 x68Var) {
        this.a = i | (track != null ? 8 : 0);
        this.j = o38Var;
        this.b = track;
        this.c = Collections.unmodifiableList(list);
        this.f191o = x68Var;
        this.k = new i52();
        this.l = new em5(16);
        this.e = new em5(l05.a);
        this.f = new em5(5);
        this.g = new em5();
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new em5(bArr);
        this.m = new ArrayDeque();
        this.n = new ArrayDeque();
        this.d = new SparseArray();
        this.x = C.TIME_UNSET;
        this.w = C.TIME_UNSET;
        this.y = C.TIME_UNSET;
        f();
    }
}
