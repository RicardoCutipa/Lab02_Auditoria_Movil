package o;

import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;
/* loaded from: classes5.dex */
public final class zx1 implements Comparable {
    public static final a b = new a(null);
    public static final long c = i(0);
    public static final long d;
    public static final long e;
    public final long a;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final long a() {
            return zx1.d;
        }

        public final long b() {
            return zx1.c;
        }

        public final long c(String str) {
            long p;
            cr3.f(str, "value");
            try {
                p = dy1.p(str, true);
                return p;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + str + "'.", e);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        long j;
        long j2;
        j = dy1.j(4611686018427387903L);
        d = j;
        j2 = dy1.j(-4611686018427387903L);
        e = j2;
    }

    public /* synthetic */ zx1(long j) {
        this.a = j;
    }

    public static final boolean A(long j) {
        if (j != d && j != e) {
            return false;
        }
        return true;
    }

    public static final boolean B(long j) {
        if (j < 0) {
            return true;
        }
        return false;
    }

    public static final long C(long j, long j2) {
        long k;
        long m;
        if (A(j)) {
            if (!w(j2) && (j2 ^ j) < 0) {
                throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
            }
            return j;
        } else if (A(j2)) {
            return j2;
        } else {
            if ((((int) j) & 1) == (((int) j2) & 1)) {
                long u = u(j) + u(j2);
                if (y(j)) {
                    m = dy1.m(u);
                    return m;
                }
                k = dy1.k(u);
                return k;
            } else if (x(j)) {
                return c(j, u(j), u(j2));
            } else {
                return c(j, u(j2), u(j));
            }
        }
    }

    public static final String D(long j) {
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder();
        if (B(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long k = k(j);
        long n = n(k);
        int q = q(k);
        int s = s(k);
        int r = r(k);
        if (A(j)) {
            n = 9999999999999L;
        }
        boolean z3 = false;
        if (n != 0) {
            z = true;
        } else {
            z = false;
        }
        if (s == 0 && r == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (q != 0 || (z2 && z)) {
            z3 = true;
        }
        if (z) {
            sb.append(n);
            sb.append('H');
        }
        if (z3) {
            sb.append(q);
            sb.append('M');
        }
        if (z2 || (!z && !z3)) {
            d(j, sb, s, r, 9, "S", true);
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "toString(...)");
        return sb2;
    }

    public static final long E(long j, DurationUnit durationUnit) {
        cr3.f(durationUnit, "unit");
        if (j == d) {
            return Long.MAX_VALUE;
        }
        if (j == e) {
            return Long.MIN_VALUE;
        }
        return fy1.b(u(j), t(j), durationUnit);
    }

    public static String F(long j) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (j == 0) {
            return "0s";
        }
        if (j == d) {
            return "Infinity";
        }
        if (j == e) {
            return "-Infinity";
        }
        boolean B = B(j);
        StringBuilder sb = new StringBuilder();
        if (B) {
            sb.append('-');
        }
        long k = k(j);
        long m = m(k);
        int l = l(k);
        int q = q(k);
        int s = s(k);
        int r = r(k);
        int i = 0;
        if (m != 0) {
            z = true;
        } else {
            z = false;
        }
        if (l != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (q != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (s == 0 && r == 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z) {
            sb.append(m);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(l);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(q);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (s == 0 && !z && !z2 && !z3) {
                if (r >= 1000000) {
                    d(j, sb, r / 1000000, r % 1000000, 6, "ms", false);
                } else if (r >= 1000) {
                    d(j, sb, r / 1000, r % 1000, 3, "us", false);
                } else {
                    sb.append(r);
                    sb.append("ns");
                }
            } else {
                d(j, sb, s, r, 9, "s", false);
            }
            i = i4;
        }
        if (B && i > 1) {
            sb.insert(1, '(').append(')');
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "toString(...)");
        return sb2;
    }

    public static final long G(long j) {
        long i;
        i = dy1.i(-u(j), ((int) j) & 1);
        return i;
    }

    public static final long c(long j, long j2, long j3) {
        long o2;
        long j4;
        long n;
        long n2;
        long l;
        o2 = dy1.o(j3);
        long j5 = j2 + o2;
        if (new ec4(-4611686018426L, 4611686018426L).g(j5)) {
            n = dy1.n(o2);
            long j6 = j3 - n;
            n2 = dy1.n(j5);
            l = dy1.l(n2 + j6);
            return l;
        }
        j4 = dy1.j(tb6.l(j5, -4611686018427387903L, 4611686018427387903L));
        return j4;
    }

    public static final void d(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String m0 = StringsKt__StringsKt.m0(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = m0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (m0.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (!z && i6 < 3) {
                sb.append((CharSequence) m0, 0, i6);
                cr3.e(sb, "append(...)");
            } else {
                sb.append((CharSequence) m0, 0, ((i4 + 3) / 3) * 3);
                cr3.e(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    public static final /* synthetic */ zx1 f(long j) {
        return new zx1(j);
    }

    public static int h(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 >= 0 && (((int) j3) & 1) != 0) {
            int i = (((int) j) & 1) - (((int) j2) & 1);
            if (B(j)) {
                return -i;
            }
            return i;
        }
        return cr3.i(j, j2);
    }

    public static long i(long j) {
        if (by1.a()) {
            if (y(j)) {
                if (!new ec4(-4611686018426999999L, 4611686018426999999L).g(u(j))) {
                    throw new AssertionError(u(j) + " ns is out of nanoseconds range");
                }
            } else if (new ec4(-4611686018427387903L, 4611686018427387903L).g(u(j))) {
                if (new ec4(-4611686018426L, 4611686018426L).g(u(j))) {
                    throw new AssertionError(u(j) + " ms is denormalized");
                }
            } else {
                throw new AssertionError(u(j) + " ms is out of milliseconds range");
            }
        }
        return j;
    }

    public static boolean j(long j, Object obj) {
        if (!(obj instanceof zx1) || j != ((zx1) obj).H()) {
            return false;
        }
        return true;
    }

    public static final long k(long j) {
        if (B(j)) {
            return G(j);
        }
        return j;
    }

    public static final int l(long j) {
        if (A(j)) {
            return 0;
        }
        return (int) (n(j) % 24);
    }

    public static final long m(long j) {
        return E(j, DurationUnit.DAYS);
    }

    public static final long n(long j) {
        return E(j, DurationUnit.HOURS);
    }

    public static final long o(long j) {
        return E(j, DurationUnit.MINUTES);
    }

    public static final long p(long j) {
        return E(j, DurationUnit.SECONDS);
    }

    public static final int q(long j) {
        if (A(j)) {
            return 0;
        }
        return (int) (o(j) % 60);
    }

    public static final int r(long j) {
        long u;
        if (A(j)) {
            return 0;
        }
        if (x(j)) {
            u = dy1.n(u(j) % 1000);
        } else {
            u = u(j) % 1000000000;
        }
        return (int) u;
    }

    public static final int s(long j) {
        if (A(j)) {
            return 0;
        }
        return (int) (p(j) % 60);
    }

    public static final DurationUnit t(long j) {
        if (y(j)) {
            return DurationUnit.NANOSECONDS;
        }
        return DurationUnit.MILLISECONDS;
    }

    public static final long u(long j) {
        return j >> 1;
    }

    public static int v(long j) {
        return gq5.a(j);
    }

    public static final boolean w(long j) {
        return !A(j);
    }

    public static final boolean x(long j) {
        if ((((int) j) & 1) == 1) {
            return true;
        }
        return false;
    }

    public static final boolean y(long j) {
        if ((((int) j) & 1) == 0) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ long H() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return g(((zx1) obj).H());
    }

    public boolean equals(Object obj) {
        return j(this.a, obj);
    }

    public int g(long j) {
        return h(this.a, j);
    }

    public int hashCode() {
        return v(this.a);
    }

    public String toString() {
        return F(this.a);
    }
}
