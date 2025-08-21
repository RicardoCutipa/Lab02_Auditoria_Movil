package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import o.ap1;
import o.em5;
import o.ga4;
import o.ju;
import o.kz;
import o.ni8;
import o.ns4;
import o.p68;
import o.v23;
import o.ys4;
import org.mozilla.javascript.Context;
/* loaded from: classes2.dex */
public abstract class b {
    public static final byte[] a = ni8.f0("OpusHead");

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public int b;
        public int c;
        public long d;
        public final boolean e;
        public final em5 f;
        public final em5 g;
        public int h;
        public int i;

        public a(em5 em5Var, em5 em5Var2, boolean z) {
            this.g = em5Var;
            this.f = em5Var2;
            this.e = z;
            em5Var2.M(12);
            this.a = em5Var2.D();
            em5Var.M(12);
            this.i = em5Var.D();
            ju.h(em5Var.k() == 1, "first_chunk must be 1");
            this.b = -1;
        }

        public boolean a() {
            long B;
            int i;
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == this.a) {
                return false;
            }
            if (this.e) {
                B = this.f.E();
            } else {
                B = this.f.B();
            }
            this.d = B;
            if (this.b == this.h) {
                this.c = this.g.D();
                this.g.N(4);
                int i3 = this.i - 1;
                this.i = i3;
                if (i3 > 0) {
                    i = this.g.D() - 1;
                } else {
                    i = -1;
                }
                this.h = i;
            }
            return true;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0213b {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final p68[] a;
        public Format b;
        public int c;
        public int d = 0;

        public c(int i) {
            this.a = new p68[i];
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements InterfaceC0213b {
        public final int a;
        public final int b;
        public final em5 c;

        public d(a.b bVar) {
            em5 em5Var = bVar.b;
            this.c = em5Var;
            em5Var.M(12);
            this.a = em5Var.D();
            this.b = em5Var.D();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.b.InterfaceC0213b
        public int getSampleCount() {
            return this.b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.b.InterfaceC0213b
        public boolean isFixedSampleSize() {
            if (this.a != 0) {
                return true;
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.b.InterfaceC0213b
        public int readNextSampleSize() {
            int i = this.a;
            if (i == 0) {
                return this.c.D();
            }
            return i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements InterfaceC0213b {
        public final em5 a;
        public final int b;
        public final int c;
        public int d;
        public int e;

        public e(a.b bVar) {
            em5 em5Var = bVar.b;
            this.a = em5Var;
            em5Var.M(12);
            this.c = em5Var.D() & 255;
            this.b = em5Var.D();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.b.InterfaceC0213b
        public int getSampleCount() {
            return this.b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.b.InterfaceC0213b
        public boolean isFixedSampleSize() {
            return false;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.b.InterfaceC0213b
        public int readNextSampleSize() {
            int i = this.c;
            if (i == 8) {
                return this.a.z();
            }
            if (i == 16) {
                return this.a.F();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 == 0) {
                int z = this.a.z();
                this.e = z;
                return (z & 240) >> 4;
            }
            return this.e & 15;
        }
    }

    /* loaded from: classes2.dex */
    public static final class f {
        public final int a;
        public final long b;
        public final int c;

        public f(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    public static boolean a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        int r = ni8.r(4, 0, length);
        int r2 = ni8.r(jArr.length - 4, 0, length);
        if (jArr[0] <= j2 && j2 < jArr[r] && jArr[r2] < j3 && j3 <= j) {
            return true;
        }
        return false;
    }

    public static int b(em5 em5Var, int i, int i2) {
        boolean z;
        int c2 = em5Var.c();
        while (c2 - i < i2) {
            em5Var.M(c2);
            int k = em5Var.k();
            if (k > 0) {
                z = true;
            } else {
                z = false;
            }
            ju.b(z, "childAtomSize should be positive");
            if (em5Var.k() == 1702061171) {
                return c2;
            }
            c2 += k;
        }
        return -1;
    }

    public static int c(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 4 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(o.em5 r28, int r29, int r30, int r31, int r32, java.lang.String r33, boolean r34, com.google.android.exoplayer2.drm.DrmInitData r35, com.google.android.exoplayer2.extractor.mp4.b.c r36, int r37) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.b.d(o.em5, int, int, int, int, java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData, com.google.android.exoplayer2.extractor.mp4.b$c, int):void");
    }

    public static Pair e(em5 em5Var, int i, int i2) {
        boolean z;
        boolean z2;
        int i3 = i + 8;
        boolean z3 = false;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            em5Var.M(i3);
            int k = em5Var.k();
            int k2 = em5Var.k();
            if (k2 == 1718775137) {
                num = Integer.valueOf(em5Var.k());
            } else if (k2 == 1935894637) {
                em5Var.N(4);
                str = em5Var.w(4);
            } else if (k2 == 1935894633) {
                i4 = i3;
                i5 = k;
            }
            i3 += k;
        }
        if (!C.CENC_TYPE_cenc.equals(str) && !C.CENC_TYPE_cbc1.equals(str) && !C.CENC_TYPE_cens.equals(str) && !C.CENC_TYPE_cbcs.equals(str)) {
            return null;
        }
        if (num != null) {
            z = true;
        } else {
            z = false;
        }
        ju.b(z, "frma atom is mandatory");
        if (i4 != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ju.b(z2, "schi atom is mandatory");
        p68 q = q(em5Var, i4, i5, str);
        if (q != null) {
            z3 = true;
        }
        ju.b(z3, "tenc atom is mandatory");
        return Pair.create(num, q);
    }

    public static Pair f(a.C0212a c0212a) {
        a.b g;
        long B;
        long k;
        if (c0212a != null && (g = c0212a.g(1701606260)) != null) {
            em5 em5Var = g.b;
            em5Var.M(8);
            int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
            int D = em5Var.D();
            long[] jArr = new long[D];
            long[] jArr2 = new long[D];
            for (int i = 0; i < D; i++) {
                if (c2 == 1) {
                    B = em5Var.E();
                } else {
                    B = em5Var.B();
                }
                jArr[i] = B;
                if (c2 == 1) {
                    k = em5Var.s();
                } else {
                    k = em5Var.k();
                }
                jArr2[i] = k;
                if (em5Var.v() == 1) {
                    em5Var.N(2);
                } else {
                    throw new IllegalArgumentException("Unsupported media rate.");
                }
            }
            return Pair.create(jArr, jArr2);
        }
        return Pair.create(null, null);
    }

    public static Pair g(em5 em5Var, int i) {
        em5Var.M(i + 12);
        em5Var.N(1);
        h(em5Var);
        em5Var.N(2);
        int z = em5Var.z();
        if ((z & 128) != 0) {
            em5Var.N(2);
        }
        if ((z & 64) != 0) {
            em5Var.N(em5Var.F());
        }
        if ((z & 32) != 0) {
            em5Var.N(2);
        }
        em5Var.N(1);
        h(em5Var);
        String f2 = ys4.f(em5Var.z());
        if (!MimeTypes.AUDIO_MPEG.equals(f2) && !MimeTypes.AUDIO_DTS.equals(f2) && !MimeTypes.AUDIO_DTS_HD.equals(f2)) {
            em5Var.N(12);
            em5Var.N(1);
            int h = h(em5Var);
            byte[] bArr = new byte[h];
            em5Var.h(bArr, 0, h);
            return Pair.create(f2, bArr);
        }
        return Pair.create(f2, null);
    }

    public static int h(em5 em5Var) {
        int z = em5Var.z();
        int i = z & 127;
        while ((z & 128) == 128) {
            z = em5Var.z();
            i = (i << 7) | (z & 127);
        }
        return i;
    }

    public static int i(em5 em5Var) {
        em5Var.M(16);
        return em5Var.k();
    }

    public static Metadata j(em5 em5Var, int i) {
        em5Var.N(8);
        ArrayList arrayList = new ArrayList();
        while (em5Var.c() < i) {
            Metadata.Entry d2 = ns4.d(em5Var);
            if (d2 != null) {
                arrayList.add(d2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Pair k(em5 em5Var) {
        int i;
        int i2 = 8;
        em5Var.M(8);
        int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
        if (c2 == 0) {
            i = 8;
        } else {
            i = 16;
        }
        em5Var.N(i);
        long B = em5Var.B();
        if (c2 == 0) {
            i2 = 4;
        }
        em5Var.N(i2);
        int F = em5Var.F();
        return Pair.create(Long.valueOf(B), "" + ((char) (((F >> 10) & 31) + 96)) + ((char) (((F >> 5) & 31) + 96)) + ((char) ((F & 31) + 96)));
    }

    public static Metadata l(a.C0212a c0212a) {
        a.b g = c0212a.g(1751411826);
        a.b g2 = c0212a.g(1801812339);
        a.b g3 = c0212a.g(1768715124);
        if (g == null || g2 == null || g3 == null || i(g.b) != 1835299937) {
            return null;
        }
        em5 em5Var = g2.b;
        em5Var.M(12);
        int k = em5Var.k();
        String[] strArr = new String[k];
        for (int i = 0; i < k; i++) {
            int k2 = em5Var.k();
            em5Var.N(4);
            strArr[i] = em5Var.w(k2 - 8);
        }
        em5 em5Var2 = g3.b;
        em5Var2.M(8);
        ArrayList arrayList = new ArrayList();
        while (em5Var2.a() > 8) {
            int c2 = em5Var2.c();
            int k3 = em5Var2.k();
            int k4 = em5Var2.k() - 1;
            if (k4 >= 0 && k4 < k) {
                MdtaMetadataEntry g4 = ns4.g(em5Var2, c2 + k3, strArr[k4]);
                if (g4 != null) {
                    arrayList.add(g4);
                }
            } else {
                ga4.i("AtomParsers", "Skipped metadata with unknown key index: " + k4);
            }
            em5Var2.M(c2 + k3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static long m(em5 em5Var) {
        int i = 8;
        em5Var.M(8);
        if (com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k()) != 0) {
            i = 16;
        }
        em5Var.N(i);
        return em5Var.B();
    }

    public static float n(em5 em5Var, int i) {
        em5Var.M(i + 8);
        return em5Var.D() / em5Var.D();
    }

    public static byte[] o(em5 em5Var, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            em5Var.M(i3);
            int k = em5Var.k();
            if (em5Var.k() == 1886547818) {
                return Arrays.copyOfRange(em5Var.a, i3, k + i3);
            }
            i3 += k;
        }
        return null;
    }

    public static Pair p(em5 em5Var, int i, int i2) {
        boolean z;
        Pair e2;
        int c2 = em5Var.c();
        while (c2 - i < i2) {
            em5Var.M(c2);
            int k = em5Var.k();
            if (k > 0) {
                z = true;
            } else {
                z = false;
            }
            ju.b(z, "childAtomSize should be positive");
            if (em5Var.k() == 1936289382 && (e2 = e(em5Var, c2, k)) != null) {
                return e2;
            }
            c2 += k;
        }
        return null;
    }

    public static p68 q(em5 em5Var, int i, int i2, String str) {
        int i3;
        int i4;
        boolean z;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            em5Var.M(i5);
            int k = em5Var.k();
            if (em5Var.k() == 1952804451) {
                int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
                em5Var.N(1);
                if (c2 == 0) {
                    em5Var.N(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int z2 = em5Var.z();
                    i3 = z2 & 15;
                    i4 = (z2 & 240) >> 4;
                }
                if (em5Var.z() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                int z3 = em5Var.z();
                byte[] bArr2 = new byte[16];
                em5Var.h(bArr2, 0, 16);
                if (z && z3 == 0) {
                    int z4 = em5Var.z();
                    bArr = new byte[z4];
                    em5Var.h(bArr, 0, z4);
                }
                return new p68(z, str, z3, bArr2, i4, i3, bArr);
            }
            i5 += k;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03f0 A[EDGE_INSN: B:209:0x03f0->B:162:0x03f0 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o.y68 r(com.google.android.exoplayer2.extractor.mp4.Track r38, com.google.android.exoplayer2.extractor.mp4.a.C0212a r39, o.rw2 r40) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.b.r(com.google.android.exoplayer2.extractor.mp4.Track, com.google.android.exoplayer2.extractor.mp4.a$a, o.rw2):o.y68");
    }

    public static c s(em5 em5Var, int i, int i2, String str, DrmInitData drmInitData, boolean z) {
        boolean z2;
        em5Var.M(12);
        int k = em5Var.k();
        c cVar = new c(k);
        for (int i3 = 0; i3 < k; i3++) {
            int c2 = em5Var.c();
            int k2 = em5Var.k();
            if (k2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ju.b(z2, "childAtomSize should be positive");
            int k3 = em5Var.k();
            if (k3 != 1635148593 && k3 != 1635148595 && k3 != 1701733238 && k3 != 1836070006 && k3 != 1752589105 && k3 != 1751479857 && k3 != 1932670515 && k3 != 1987063864 && k3 != 1987063865 && k3 != 1635135537 && k3 != 1685479798 && k3 != 1685479729 && k3 != 1685481573 && k3 != 1685481521) {
                if (k3 != 1836069985 && k3 != 1701733217 && k3 != 1633889587 && k3 != 1700998451 && k3 != 1633889588 && k3 != 1685353315 && k3 != 1685353317 && k3 != 1685353320 && k3 != 1685353324 && k3 != 1935764850 && k3 != 1935767394 && k3 != 1819304813 && k3 != 1936684916 && k3 != 1953984371 && k3 != 778924083 && k3 != 1634492771 && k3 != 1634492791 && k3 != 1970037111 && k3 != 1332770163 && k3 != 1716281667) {
                    if (k3 != 1414810956 && k3 != 1954034535 && k3 != 2004251764 && k3 != 1937010800 && k3 != 1664495672) {
                        if (k3 == 1667329389) {
                            cVar.b = Format.F(Integer.toString(i), MimeTypes.APPLICATION_CAMERA_MOTION, null, -1, null);
                        }
                    } else {
                        t(em5Var, k3, c2, k2, i, str, cVar);
                    }
                } else {
                    d(em5Var, k3, c2, k2, i, str, z, drmInitData, cVar, i3);
                }
            } else {
                y(em5Var, k3, c2, k2, i, i2, drmInitData, cVar, i3);
            }
            em5Var.M(c2 + k2);
        }
        return cVar;
    }

    public static void t(em5 em5Var, int i, int i2, int i3, int i4, String str, c cVar) {
        em5Var.M(i2 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        List list = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = i3 - 16;
                byte[] bArr = new byte[i5];
                em5Var.h(bArr, 0, i5);
                list = Collections.singletonList(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i == 1937010800) {
                j = 0;
            } else if (i == 1664495672) {
                cVar.d = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.b = Format.K(Integer.toString(i4), str2, null, -1, 0, str, -1, null, j, list);
    }

    public static f u(em5 em5Var) {
        int i;
        long j;
        long E;
        int i2 = 8;
        em5Var.M(8);
        int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
        if (c2 == 0) {
            i = 8;
        } else {
            i = 16;
        }
        em5Var.N(i);
        int k = em5Var.k();
        em5Var.N(4);
        int c3 = em5Var.c();
        if (c2 == 0) {
            i2 = 4;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            j = C.TIME_UNSET;
            if (i4 < i2) {
                if (em5Var.a[c3 + i4] != -1) {
                    if (c2 == 0) {
                        E = em5Var.B();
                    } else {
                        E = em5Var.E();
                    }
                    if (E != 0) {
                        j = E;
                    }
                } else {
                    i4++;
                }
            } else {
                em5Var.N(i2);
                break;
            }
        }
        em5Var.N(16);
        int k2 = em5Var.k();
        int k3 = em5Var.k();
        em5Var.N(4);
        int k4 = em5Var.k();
        int k5 = em5Var.k();
        if (k2 == 0 && k3 == 65536 && k4 == -65536 && k5 == 0) {
            i3 = 90;
        } else if (k2 == 0 && k3 == -65536 && k4 == 65536 && k5 == 0) {
            i3 = 270;
        } else if (k2 == -65536 && k3 == 0 && k4 == 0 && k5 == -65536) {
            i3 = Context.VERSION_1_8;
        }
        return new f(k, j, i3);
    }

    public static Track v(a.C0212a c0212a, a.b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) {
        a.b bVar2;
        long j2;
        long[] jArr;
        long[] jArr2;
        a.C0212a f2 = c0212a.f(1835297121);
        int c2 = c(i(f2.g(1751411826).b));
        if (c2 == -1) {
            return null;
        }
        f u = u(c0212a.g(1953196132).b);
        long j3 = C.TIME_UNSET;
        if (j == C.TIME_UNSET) {
            bVar2 = bVar;
            j2 = u.b;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long m = m(bVar2.b);
        if (j2 != C.TIME_UNSET) {
            j3 = ni8.E0(j2, 1000000L, m);
        }
        long j4 = j3;
        a.C0212a f3 = f2.f(1835626086).f(1937007212);
        Pair k = k(f2.g(1835296868).b);
        c s = s(f3.g(1937011556).b, u.a, u.c, (String) k.second, drmInitData, z2);
        if (!z) {
            Pair f4 = f(c0212a.f(1701082227));
            jArr2 = (long[]) f4.second;
            jArr = (long[]) f4.first;
        } else {
            jArr = null;
            jArr2 = null;
        }
        if (s.b == null) {
            return null;
        }
        return new Track(u.a, c2, ((Long) k.first).longValue(), m, j4, s.b, s.d, s.a, s.c, jArr, jArr2);
    }

    public static Metadata w(a.b bVar, boolean z) {
        if (z) {
            return null;
        }
        em5 em5Var = bVar.b;
        em5Var.M(8);
        while (em5Var.a() >= 8) {
            int c2 = em5Var.c();
            int k = em5Var.k();
            if (em5Var.k() == 1835365473) {
                em5Var.M(c2);
                return x(em5Var, c2 + k);
            }
            em5Var.M(c2 + k);
        }
        return null;
    }

    public static Metadata x(em5 em5Var, int i) {
        em5Var.N(12);
        while (em5Var.c() < i) {
            int c2 = em5Var.c();
            int k = em5Var.k();
            if (em5Var.k() == 1768715124) {
                em5Var.M(c2);
                return j(em5Var, c2 + k);
            }
            em5Var.M(c2 + k);
        }
        return null;
    }

    public static void y(em5 em5Var, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, c cVar, int i6) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        DrmInitData drmInitData2 = drmInitData;
        em5Var.M(i2 + 16);
        em5Var.N(16);
        int F = em5Var.F();
        int F2 = em5Var.F();
        em5Var.N(50);
        int c2 = em5Var.c();
        String str2 = null;
        int i7 = i;
        if (i7 == 1701733238) {
            Pair p = p(em5Var, i2, i3);
            if (p != null) {
                i7 = ((Integer) p.first).intValue();
                if (drmInitData2 == null) {
                    drmInitData2 = null;
                } else {
                    drmInitData2 = drmInitData2.c(((p68) p.second).b);
                }
                cVar.a[i6] = (p68) p.second;
            }
            em5Var.M(c2);
        }
        DrmInitData drmInitData3 = drmInitData2;
        String str3 = null;
        List list = null;
        byte[] bArr = null;
        boolean z8 = false;
        float f2 = 1.0f;
        int i8 = -1;
        while (c2 - i2 < i3) {
            em5Var.M(c2);
            int c3 = em5Var.c();
            int k = em5Var.k();
            if (k == 0 && em5Var.c() - i2 == i3) {
                break;
            }
            if (k > 0) {
                z = true;
            } else {
                z = false;
            }
            ju.b(z, "childAtomSize should be positive");
            int k2 = em5Var.k();
            if (k2 == 1635148611) {
                if (str2 == null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ju.g(z7);
                em5Var.M(c3 + 8);
                kz b = kz.b(em5Var);
                list = b.a;
                cVar.c = b.b;
                if (!z8) {
                    f2 = b.e;
                }
                str2 = MimeTypes.VIDEO_H264;
            } else if (k2 == 1752589123) {
                if (str2 == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                ju.g(z6);
                em5Var.M(c3 + 8);
                v23 a2 = v23.a(em5Var);
                list = a2.a;
                cVar.c = a2.b;
                str2 = MimeTypes.VIDEO_H265;
            } else if (k2 != 1685480259 && k2 != 1685485123) {
                if (k2 == 1987076931) {
                    if (str2 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ju.g(z5);
                    if (i7 == 1987063864) {
                        str = MimeTypes.VIDEO_VP8;
                    } else {
                        str = MimeTypes.VIDEO_VP9;
                    }
                    str2 = str;
                } else if (k2 == 1635135811) {
                    if (str2 == null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ju.g(z4);
                    str2 = "video/av01";
                } else if (k2 == 1681012275) {
                    if (str2 == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ju.g(z3);
                    str2 = MimeTypes.VIDEO_H263;
                } else if (k2 == 1702061171) {
                    if (str2 == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ju.g(z2);
                    Pair g = g(em5Var, c3);
                    str2 = (String) g.first;
                    list = Collections.singletonList((byte[]) g.second);
                } else if (k2 == 1885434736) {
                    f2 = n(em5Var, c3);
                    z8 = true;
                } else if (k2 == 1937126244) {
                    bArr = o(em5Var, c3, k);
                } else if (k2 == 1936995172) {
                    int z9 = em5Var.z();
                    em5Var.N(3);
                    if (z9 == 0) {
                        int z10 = em5Var.z();
                        if (z10 != 0) {
                            if (z10 != 1) {
                                if (z10 != 2) {
                                    if (z10 == 3) {
                                        i8 = 3;
                                    }
                                } else {
                                    i8 = 2;
                                }
                            } else {
                                i8 = 1;
                            }
                        } else {
                            i8 = 0;
                        }
                    }
                }
            } else {
                ap1 a3 = ap1.a(em5Var);
                if (a3 != null) {
                    str3 = a3.c;
                    str2 = "video/dolby-vision";
                }
            }
            c2 += k;
        }
        if (str2 == null) {
            return;
        }
        cVar.b = Format.O(Integer.toString(i4), str2, str3, -1, -1, F, F2, -1.0f, list, i5, f2, bArr, i8, null, drmInitData3);
    }
}
