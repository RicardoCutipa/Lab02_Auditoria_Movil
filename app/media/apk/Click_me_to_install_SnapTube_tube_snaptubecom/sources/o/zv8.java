package o;

import com.google.android.exoplayer2.ParserException;
import java.util.Arrays;
/* loaded from: classes2.dex */
public abstract class zv8 {

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final int b;
        public final long[] c;
        public final int d;
        public final boolean e;

        public a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = jArr;
            this.d = i3;
            this.e = z;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final String a;
        public final String[] b;
        public final int c;

        public b(String str, String[] strArr, int i) {
            this.a = str;
            this.b = strArr;
            this.c = i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public c(boolean z, int i, int i2, int i3) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d {
        public final long a;
        public final int b;
        public final long c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.a = j;
            this.b = i;
            this.c = j2;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = z;
            this.j = bArr;
        }
    }

    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static long b(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    public static a c(xv8 xv8Var) {
        if (xv8Var.d(24) == 5653314) {
            int d2 = xv8Var.d(16);
            int d3 = xv8Var.d(24);
            long[] jArr = new long[d3];
            boolean c2 = xv8Var.c();
            long j = 0;
            if (!c2) {
                boolean c3 = xv8Var.c();
                for (int i = 0; i < d3; i++) {
                    if (c3) {
                        if (xv8Var.c()) {
                            jArr[i] = xv8Var.d(5) + 1;
                        } else {
                            jArr[i] = 0;
                        }
                    } else {
                        jArr[i] = xv8Var.d(5) + 1;
                    }
                }
            } else {
                int d4 = xv8Var.d(5) + 1;
                int i2 = 0;
                while (i2 < d3) {
                    int d5 = xv8Var.d(a(d3 - i2));
                    for (int i3 = 0; i3 < d5 && i2 < d3; i3++) {
                        jArr[i2] = d4;
                        i2++;
                    }
                    d4++;
                }
            }
            int d6 = xv8Var.d(4);
            if (d6 <= 2) {
                if (d6 == 1 || d6 == 2) {
                    xv8Var.e(32);
                    xv8Var.e(32);
                    int d7 = xv8Var.d(4) + 1;
                    xv8Var.e(1);
                    if (d6 == 1) {
                        if (d2 != 0) {
                            j = b(d3, d2);
                        }
                    } else {
                        j = d3 * d2;
                    }
                    xv8Var.e((int) (j * d7));
                }
                return new a(d2, d3, jArr, d6, c2);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + d6);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + xv8Var.b());
    }

    public static void d(xv8 xv8Var) {
        int d2 = xv8Var.d(6) + 1;
        for (int i = 0; i < d2; i++) {
            int d3 = xv8Var.d(16);
            if (d3 != 0) {
                if (d3 == 1) {
                    int d4 = xv8Var.d(5);
                    int[] iArr = new int[d4];
                    int i2 = -1;
                    for (int i3 = 0; i3 < d4; i3++) {
                        int d5 = xv8Var.d(4);
                        iArr[i3] = d5;
                        if (d5 > i2) {
                            i2 = d5;
                        }
                    }
                    int i4 = i2 + 1;
                    int[] iArr2 = new int[i4];
                    for (int i5 = 0; i5 < i4; i5++) {
                        iArr2[i5] = xv8Var.d(3) + 1;
                        int d6 = xv8Var.d(2);
                        if (d6 > 0) {
                            xv8Var.e(8);
                        }
                        for (int i6 = 0; i6 < (1 << d6); i6++) {
                            xv8Var.e(8);
                        }
                    }
                    xv8Var.e(2);
                    int d7 = xv8Var.d(4);
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 0; i9 < d4; i9++) {
                        i7 += iArr2[iArr[i9]];
                        while (i8 < i7) {
                            xv8Var.e(d7);
                            i8++;
                        }
                    }
                } else {
                    throw new ParserException("floor type greater than 1 not decodable: " + d3);
                }
            } else {
                xv8Var.e(8);
                xv8Var.e(16);
                xv8Var.e(16);
                xv8Var.e(6);
                xv8Var.e(8);
                int d8 = xv8Var.d(4) + 1;
                for (int i10 = 0; i10 < d8; i10++) {
                    xv8Var.e(8);
                }
            }
        }
    }

    public static void e(int i, xv8 xv8Var) {
        int i2;
        int d2 = xv8Var.d(6) + 1;
        for (int i3 = 0; i3 < d2; i3++) {
            int d3 = xv8Var.d(16);
            if (d3 != 0) {
                ga4.c("VorbisUtil", "mapping type other than 0 not supported: " + d3);
            } else {
                if (xv8Var.c()) {
                    i2 = xv8Var.d(4) + 1;
                } else {
                    i2 = 1;
                }
                if (xv8Var.c()) {
                    int d4 = xv8Var.d(8) + 1;
                    for (int i4 = 0; i4 < d4; i4++) {
                        int i5 = i - 1;
                        xv8Var.e(a(i5));
                        xv8Var.e(a(i5));
                    }
                }
                if (xv8Var.d(2) == 0) {
                    if (i2 > 1) {
                        for (int i6 = 0; i6 < i; i6++) {
                            xv8Var.e(4);
                        }
                    }
                    for (int i7 = 0; i7 < i2; i7++) {
                        xv8Var.e(8);
                        xv8Var.e(8);
                        xv8Var.e(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    public static c[] f(xv8 xv8Var) {
        int d2 = xv8Var.d(6) + 1;
        c[] cVarArr = new c[d2];
        for (int i = 0; i < d2; i++) {
            cVarArr[i] = new c(xv8Var.c(), xv8Var.d(16), xv8Var.d(16), xv8Var.d(8));
        }
        return cVarArr;
    }

    public static void g(xv8 xv8Var) {
        int i;
        int d2 = xv8Var.d(6) + 1;
        for (int i2 = 0; i2 < d2; i2++) {
            if (xv8Var.d(16) <= 2) {
                xv8Var.e(24);
                xv8Var.e(24);
                xv8Var.e(24);
                int d3 = xv8Var.d(6) + 1;
                xv8Var.e(8);
                int[] iArr = new int[d3];
                for (int i3 = 0; i3 < d3; i3++) {
                    int d4 = xv8Var.d(3);
                    if (xv8Var.c()) {
                        i = xv8Var.d(5);
                    } else {
                        i = 0;
                    }
                    iArr[i3] = (i * 8) + d4;
                }
                for (int i4 = 0; i4 < d3; i4++) {
                    for (int i5 = 0; i5 < 8; i5++) {
                        if ((iArr[i4] & (1 << i5)) != 0) {
                            xv8Var.e(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    public static b h(em5 em5Var) {
        return i(em5Var, true, true);
    }

    public static b i(em5 em5Var, boolean z, boolean z2) {
        if (z) {
            l(3, em5Var, false);
        }
        String w = em5Var.w((int) em5Var.p());
        int length = w.length();
        long p = em5Var.p();
        String[] strArr = new String[(int) p];
        int i = length + 15;
        for (int i2 = 0; i2 < p; i2++) {
            String w2 = em5Var.w((int) em5Var.p());
            strArr[i2] = w2;
            i = i + 4 + w2.length();
        }
        if (z2 && (em5Var.z() & 1) == 0) {
            throw new ParserException("framing bit expected to be set");
        }
        return new b(w, strArr, i + 1);
    }

    public static d j(em5 em5Var) {
        boolean z;
        l(1, em5Var, false);
        long p = em5Var.p();
        int z2 = em5Var.z();
        long p2 = em5Var.p();
        int n = em5Var.n();
        int n2 = em5Var.n();
        int n3 = em5Var.n();
        int z3 = em5Var.z();
        int pow = (int) Math.pow(2.0d, z3 & 15);
        int pow2 = (int) Math.pow(2.0d, (z3 & 240) >> 4);
        if ((em5Var.z() & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        return new d(p, z2, p2, n, n2, n3, pow, pow2, z, Arrays.copyOf(em5Var.a, em5Var.d()));
    }

    public static c[] k(em5 em5Var, int i) {
        l(5, em5Var, false);
        int z = em5Var.z() + 1;
        xv8 xv8Var = new xv8(em5Var.a);
        xv8Var.e(em5Var.c() * 8);
        for (int i2 = 0; i2 < z; i2++) {
            c(xv8Var);
        }
        int d2 = xv8Var.d(6) + 1;
        for (int i3 = 0; i3 < d2; i3++) {
            if (xv8Var.d(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        d(xv8Var);
        g(xv8Var);
        e(i, xv8Var);
        c[] f = f(xv8Var);
        if (xv8Var.c()) {
            return f;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    public static boolean l(int i, em5 em5Var, boolean z) {
        if (em5Var.a() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + em5Var.a());
        } else if (em5Var.z() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        } else if (em5Var.z() == 118 && em5Var.z() == 111 && em5Var.z() == 114 && em5Var.z() == 98 && em5Var.z() == 105 && em5Var.z() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }
}
