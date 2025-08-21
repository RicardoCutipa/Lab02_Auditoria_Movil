package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import o.ac2;
import o.em5;
import o.h17;
import o.j17;
import o.ju;
import o.l05;
import o.mb2;
import o.ns4;
import o.rw2;
import o.tb2;
import o.vg7;
import o.x1;
import o.x68;
import o.y06;
import o.y68;
/* loaded from: classes2.dex */
public final class Mp4Extractor implements Extractor, h17 {
    public static final ac2 v = new ac2() { // from class: o.wv4
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] k;
            k = Mp4Extractor.k();
            return k;
        }
    };
    public final int a;
    public final em5 b;
    public final em5 c;
    public final em5 d;
    public final em5 e;
    public final ArrayDeque f;
    public int g;
    public int h;
    public long i;
    public int j;
    public em5 k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f192o;
    public tb2 p;
    public a[] q;
    public long[][] r;
    public int s;
    public long t;
    public boolean u;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    /* loaded from: classes2.dex */
    public static final class a {
        public final Track a;
        public final y68 b;
        public final x68 c;
        public int d;

        public a(Track track, y68 y68Var, x68 x68Var) {
            this.a = track;
            this.b = y68Var;
            this.c = x68Var;
        }
    }

    public Mp4Extractor() {
        this(0);
    }

    public static long[][] f(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            jArr[i] = new long[aVarArr[i].b.b];
            jArr2[i] = aVarArr[i].b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < aVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            y68 y68Var = aVarArr[i3].b;
            j += y68Var.d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = y68Var.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    public static int h(y68 y68Var, long j) {
        int a2 = y68Var.a(j);
        if (a2 == -1) {
            return y68Var.b(j);
        }
        return a2;
    }

    public static /* synthetic */ Extractor[] k() {
        return new Extractor[]{new Mp4Extractor()};
    }

    public static long l(y68 y68Var, long j, long j2) {
        int h = h(y68Var, j);
        if (h == -1) {
            return j2;
        }
        return Math.min(y68Var.c[h], j2);
    }

    public static boolean o(em5 em5Var) {
        em5Var.M(8);
        if (em5Var.k() == 1903435808) {
            return true;
        }
        em5Var.N(4);
        while (em5Var.a() > 0) {
            if (em5Var.k() == 1903435808) {
                return true;
            }
        }
        return false;
    }

    public static boolean t(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    public static boolean u(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        return vg7.d(mb2Var);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.p = tb2Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        while (true) {
            int i = this.g;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return s(mb2Var, y06Var);
                    }
                    throw new IllegalStateException();
                } else if (r(mb2Var, y06Var)) {
                    return 1;
                }
            } else if (!q(mb2Var)) {
                return -1;
            }
        }
    }

    public final void g() {
        this.g = 0;
        this.j = 0;
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.t;
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        long j2;
        long j3;
        int b;
        a[] aVarArr = this.q;
        if (aVarArr.length == 0) {
            return new h17.a(j17.c);
        }
        int i = this.s;
        long j4 = -1;
        if (i != -1) {
            y68 y68Var = aVarArr[i].b;
            int h = h(y68Var, j);
            if (h == -1) {
                return new h17.a(j17.c);
            }
            long j5 = y68Var.f[h];
            j2 = y68Var.c[h];
            if (j5 < j && h < y68Var.b - 1 && (b = y68Var.b(j)) != -1 && b != h) {
                j3 = y68Var.f[b];
                j4 = y68Var.c[b];
            } else {
                j3 = -9223372036854775807L;
            }
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr2 = this.q;
            if (i2 >= aVarArr2.length) {
                break;
            }
            if (i2 != this.s) {
                y68 y68Var2 = aVarArr2[i2].b;
                long l = l(y68Var2, j, j2);
                if (j3 != C.TIME_UNSET) {
                    j4 = l(y68Var2, j3, j4);
                }
                j2 = l;
            }
            i2++;
        }
        j17 j17Var = new j17(j, j2);
        if (j3 == C.TIME_UNSET) {
            return new h17.a(j17Var);
        }
        return new h17.a(j17Var, new j17(j3, j4));
    }

    public final int i(long j) {
        boolean z;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z2 = true;
        long j3 = Long.MAX_VALUE;
        boolean z3 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.q;
            if (i3 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i3];
            int i4 = aVar.d;
            y68 y68Var = aVar.b;
            if (i4 != y68Var.b) {
                long j5 = y68Var.c[i4];
                long j6 = this.r[i3][i4];
                long j7 = j5 - j;
                if (j7 >= 0 && j7 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                    z = false;
                } else {
                    z = true;
                }
                if ((!z && z3) || (z == z3 && j7 < j4)) {
                    z3 = z;
                    j4 = j7;
                    i2 = i3;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z2 = z;
                    i = i3;
                    j2 = j6;
                }
            }
            i3++;
        }
        if (j2 == Long.MAX_VALUE || !z2 || j3 < j2 + 10485760) {
            return i2;
        }
        return i;
    }

    @Override // o.h17
    public boolean isSeekable() {
        return true;
    }

    public final ArrayList j(a.C0212a c0212a, rw2 rw2Var, boolean z) {
        Track v2;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c0212a.d.size(); i++) {
            a.C0212a c0212a2 = (a.C0212a) c0212a.d.get(i);
            if (c0212a2.a == 1953653099 && (v2 = b.v(c0212a2, c0212a.g(1836476516), C.TIME_UNSET, null, z, this.u)) != null) {
                y68 r = b.r(v2, c0212a2.f(1835297121).f(1835626086).f(1937007212), rw2Var);
                if (r.b != 0) {
                    arrayList.add(r);
                }
            }
        }
        return arrayList;
    }

    public final void m(mb2 mb2Var) {
        this.d.I(8);
        mb2Var.peekFully(this.d.a, 0, 8);
        this.d.N(4);
        if (this.d.k() == 1751411826) {
            mb2Var.resetPeekPosition();
        } else {
            mb2Var.skipFully(4);
        }
    }

    public final void n(long j) {
        while (!this.f.isEmpty() && ((a.C0212a) this.f.peek()).b == j) {
            a.C0212a c0212a = (a.C0212a) this.f.pop();
            if (c0212a.a == 1836019574) {
                p(c0212a);
                this.f.clear();
                this.g = 2;
            } else if (!this.f.isEmpty()) {
                ((a.C0212a) this.f.peek()).d(c0212a);
            }
        }
        if (this.g != 2) {
            g();
        }
    }

    public final void p(a.C0212a c0212a) {
        Metadata metadata;
        boolean z;
        y68 y68Var;
        long j;
        ArrayList arrayList = new ArrayList();
        rw2 rw2Var = new rw2();
        a.b g = c0212a.g(1969517665);
        Metadata metadata2 = null;
        if (g != null) {
            metadata = b.w(g, this.u);
            if (metadata != null) {
                rw2Var.c(metadata);
            }
        } else {
            metadata = null;
        }
        a.C0212a f = c0212a.f(1835365473);
        if (f != null) {
            metadata2 = b.l(f);
        }
        if ((this.a & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList j2 = j(c0212a, rw2Var, z);
        int size = j2.size();
        long j3 = C.TIME_UNSET;
        long j4 = -9223372036854775807L;
        int i = 0;
        int i2 = -1;
        while (i < size) {
            y68 y68Var2 = (y68) j2.get(i);
            Track track = y68Var2.a;
            long j5 = track.e;
            if (j5 != j3) {
                j = j5;
                y68Var = y68Var2;
            } else {
                y68Var = y68Var2;
                j = y68Var.h;
            }
            long max = Math.max(j4, j);
            ArrayList arrayList2 = j2;
            int i3 = size;
            a aVar = new a(track, y68Var, this.p.track(i, track.b));
            Format n = track.f.n(y68Var.e + 30);
            if (track.b == 2 && j > 0) {
                int i4 = y68Var.b;
                if (i4 > 1) {
                    n = n.f(i4 / (((float) j) / 1000000.0f));
                }
            }
            aVar.c.c(ns4.a(track.b, n, metadata, metadata2, rw2Var));
            if (track.b == 2 && i2 == -1) {
                i2 = arrayList.size();
            }
            arrayList.add(aVar);
            i++;
            j2 = arrayList2;
            size = i3;
            j4 = max;
            j3 = C.TIME_UNSET;
        }
        this.s = i2;
        this.t = j4;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.q = aVarArr;
        this.r = f(aVarArr);
        this.p.endTracks();
        this.p.h(this);
    }

    public final boolean q(mb2 mb2Var) {
        boolean z;
        boolean z2;
        if (this.j == 0) {
            if (!mb2Var.readFully(this.e.a, 0, 8, true)) {
                return false;
            }
            this.j = 8;
            this.e.M(0);
            this.i = this.e.B();
            this.h = this.e.k();
        }
        long j = this.i;
        if (j == 1) {
            mb2Var.readFully(this.e.a, 8, 8);
            this.j += 8;
            this.i = this.e.E();
        } else if (j == 0) {
            long length = mb2Var.getLength();
            if (length == -1 && !this.f.isEmpty()) {
                length = ((a.C0212a) this.f.peek()).b;
            }
            if (length != -1) {
                this.i = (length - mb2Var.getPosition()) + this.j;
            }
        }
        if (this.i >= this.j) {
            if (t(this.h)) {
                long position = mb2Var.getPosition();
                long j2 = this.i;
                int i = this.j;
                long j3 = (position + j2) - i;
                if (j2 != i && this.h == 1835365473) {
                    m(mb2Var);
                }
                this.f.push(new a.C0212a(this.h, j3));
                if (this.i == this.j) {
                    n(j3);
                } else {
                    g();
                }
            } else if (u(this.h)) {
                if (this.j == 8) {
                    z = true;
                } else {
                    z = false;
                }
                ju.g(z);
                if (this.i <= 2147483647L) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ju.g(z2);
                em5 em5Var = new em5((int) this.i);
                this.k = em5Var;
                System.arraycopy(this.e.a, 0, em5Var.a, 0, 8);
                this.g = 1;
            } else {
                this.k = null;
                this.g = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    public final boolean r(mb2 mb2Var, y06 y06Var) {
        boolean z;
        long j = this.i - this.j;
        long position = mb2Var.getPosition() + j;
        em5 em5Var = this.k;
        if (em5Var != null) {
            mb2Var.readFully(em5Var.a, this.j, (int) j);
            if (this.h == 1718909296) {
                this.u = o(this.k);
            } else if (!this.f.isEmpty()) {
                ((a.C0212a) this.f.peek()).e(new a.b(this.h, this.k));
            }
        } else if (j < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            mb2Var.skipFully((int) j);
        } else {
            y06Var.a = mb2Var.getPosition() + j;
            z = true;
            n(position);
            if (!z && this.g != 2) {
                return true;
            }
            return false;
        }
        z = false;
        n(position);
        if (!z) {
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public final int s(mb2 mb2Var, y06 y06Var) {
        long position = mb2Var.getPosition();
        if (this.l == -1) {
            int i = i(position);
            this.l = i;
            if (i == -1) {
                return -1;
            }
        }
        a aVar = this.q[this.l];
        x68 x68Var = aVar.c;
        int i2 = aVar.d;
        y68 y68Var = aVar.b;
        long j = y68Var.c[i2];
        int i3 = y68Var.d[i2];
        long j2 = (j - position) + this.m;
        if (j2 >= 0 && j2 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            if (aVar.a.g == 1) {
                j2 += 8;
                i3 -= 8;
            }
            mb2Var.skipFully((int) j2);
            Track track = aVar.a;
            int i4 = track.j;
            if (i4 != 0) {
                byte[] bArr = this.c.a;
                bArr[0] = 0;
                bArr[1] = 0;
                bArr[2] = 0;
                int i5 = 4 - i4;
                while (this.n < i3) {
                    int i6 = this.f192o;
                    if (i6 == 0) {
                        mb2Var.readFully(bArr, i5, i4);
                        this.m += i4;
                        this.c.M(0);
                        int k = this.c.k();
                        if (k < 0) {
                            return -1;
                        }
                        this.f192o = k;
                        this.b.M(0);
                        x68Var.d(this.b, 4);
                        this.n += 4;
                        i3 += i5;
                    } else {
                        int b = x68Var.b(mb2Var, i6, false);
                        this.m += b;
                        this.n += b;
                        this.f192o -= b;
                    }
                }
            } else {
                if ("audio/ac4".equals(track.f.i)) {
                    if (this.n == 0) {
                        x1.a(i3, this.d);
                        x68Var.d(this.d, 7);
                        this.n += 7;
                    }
                    i3 += 7;
                }
                while (true) {
                    int i7 = this.n;
                    if (i7 >= i3) {
                        break;
                    }
                    int b2 = x68Var.b(mb2Var, i3 - i7, false);
                    this.m += b2;
                    this.n += b2;
                    this.f192o -= b2;
                }
            }
            int i8 = i3;
            y68 y68Var2 = aVar.b;
            x68Var.a(y68Var2.f[i2], y68Var2.g[i2], i8, 0, null);
            aVar.d++;
            this.l = -1;
            this.m = 0;
            this.n = 0;
            this.f192o = 0;
            return 0;
        }
        y06Var.a = j;
        return 1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.f.clear();
        this.j = 0;
        this.l = -1;
        this.m = 0;
        this.n = 0;
        this.f192o = 0;
        if (j == 0) {
            g();
        } else if (this.q != null) {
            v(j2);
        }
    }

    public final void v(long j) {
        a[] aVarArr;
        for (a aVar : this.q) {
            y68 y68Var = aVar.b;
            int a2 = y68Var.a(j);
            if (a2 == -1) {
                a2 = y68Var.b(j);
            }
            aVar.d = a2;
        }
    }

    public Mp4Extractor(int i) {
        this.a = i;
        this.e = new em5(16);
        this.f = new ArrayDeque();
        this.b = new em5(l05.a);
        this.c = new em5(4);
        this.d = new em5();
        this.l = -1;
    }
}
