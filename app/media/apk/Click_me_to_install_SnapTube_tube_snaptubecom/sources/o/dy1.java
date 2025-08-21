package o;

import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;
import o.zx1;
/* loaded from: classes5.dex */
public abstract class dy1 {
    public static final long i(long j, int i) {
        return zx1.i((j << 1) + i);
    }

    public static final long j(long j) {
        return zx1.i((j << 1) + 1);
    }

    public static final long k(long j) {
        if (new ec4(-4611686018426L, 4611686018426L).g(j)) {
            return l(n(j));
        }
        return j(tb6.l(j, -4611686018427387903L, 4611686018427387903L));
    }

    public static final long l(long j) {
        return zx1.i(j << 1);
    }

    public static final long m(long j) {
        if (new ec4(-4611686018426999999L, 4611686018426999999L).g(j)) {
            return l(j);
        }
        return j(o(j));
    }

    public static final long n(long j) {
        return j * 1000000;
    }

    public static final long o(long j) {
        return j / 1000000;
    }

    public static final long p(String str, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        long j;
        String str2 = str;
        int length = str.length();
        if (length != 0) {
            zx1.a aVar = zx1.b;
            long b = aVar.b();
            char charAt = str2.charAt(0);
            if (charAt == '+' || charAt == '-') {
                i = 1;
            } else {
                i = 0;
            }
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && StringsKt__StringsKt.H0(str2, '-', false, 2, null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (length > i) {
                char c = '9';
                char c2 = '0';
                if (str2.charAt(i) == 'P') {
                    int i2 = i + 1;
                    if (i2 != length) {
                        DurationUnit durationUnit = null;
                        boolean z4 = false;
                        while (i2 < length) {
                            if (str2.charAt(i2) == 'T') {
                                if (!z4 && (i2 = i2 + 1) != length) {
                                    z4 = true;
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            } else {
                                int i3 = i2;
                                while (i3 < str.length()) {
                                    char charAt2 = str2.charAt(i3);
                                    if (!new cl0(c2, c).g(charAt2) && !StringsKt__StringsKt.Q("+-.", charAt2, false, 2, null)) {
                                        break;
                                    }
                                    i3++;
                                    c = '9';
                                    c2 = '0';
                                }
                                cr3.d(str2, "null cannot be cast to non-null type java.lang.String");
                                String substring = str2.substring(i2, i3);
                                cr3.e(substring, "substring(...)");
                                if (substring.length() != 0) {
                                    int length2 = i2 + substring.length();
                                    if (length2 >= 0 && length2 <= StringsKt__StringsKt.W(str)) {
                                        char charAt3 = str2.charAt(length2);
                                        i2 = length2 + 1;
                                        DurationUnit d = gy1.d(charAt3, z4);
                                        if (durationUnit != null && durationUnit.compareTo(d) <= 0) {
                                            throw new IllegalArgumentException("Unexpected order of duration components");
                                        }
                                        int b0 = StringsKt__StringsKt.b0(substring, '.', 0, false, 6, null);
                                        if (d == DurationUnit.SECONDS && b0 > 0) {
                                            cr3.d(substring, "null cannot be cast to non-null type java.lang.String");
                                            String substring2 = substring.substring(0, b0);
                                            cr3.e(substring2, "substring(...)");
                                            long C = zx1.C(b, s(q(substring2), d));
                                            cr3.d(substring, "null cannot be cast to non-null type java.lang.String");
                                            String substring3 = substring.substring(b0);
                                            cr3.e(substring3, "substring(...)");
                                            b = zx1.C(C, r(Double.parseDouble(substring3), d));
                                        } else {
                                            b = zx1.C(b, s(q(substring), d));
                                        }
                                        durationUnit = d;
                                        c = '9';
                                        c2 = '0';
                                        str2 = str;
                                    } else {
                                        throw new IllegalArgumentException("Missing unit for value " + substring);
                                    }
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else if (!z) {
                    String str3 = "Unexpected order of duration components";
                    if (wq7.B(str, i, "Infinity", 0, Math.max(length - i, 8), true)) {
                        b = aVar.a();
                    } else {
                        boolean z5 = !z2;
                        if (z2 && str.charAt(i) == '(' && yq7.d1(str) == ')') {
                            i++;
                            length--;
                            if (i != length) {
                                j = b;
                                z5 = true;
                            } else {
                                throw new IllegalArgumentException("No components");
                            }
                        } else {
                            j = b;
                        }
                        boolean z6 = false;
                        DurationUnit durationUnit2 = null;
                        while (i < length) {
                            if (z6 && z5) {
                                while (i < str.length() && str.charAt(i) == ' ') {
                                    i++;
                                }
                            }
                            int i4 = i;
                            while (i4 < str.length()) {
                                char charAt4 = str.charAt(i4);
                                if (!new cl0('0', '9').g(charAt4) && charAt4 != '.') {
                                    break;
                                }
                                i4++;
                            }
                            cr3.d(str, "null cannot be cast to non-null type java.lang.String");
                            String substring4 = str.substring(i, i4);
                            cr3.e(substring4, "substring(...)");
                            if (substring4.length() != 0) {
                                int length3 = i + substring4.length();
                                int i5 = length3;
                                while (i5 < str.length()) {
                                    if (!new cl0('a', 'z').g(str.charAt(i5))) {
                                        break;
                                    }
                                    i5++;
                                }
                                cr3.d(str, "null cannot be cast to non-null type java.lang.String");
                                String substring5 = str.substring(length3, i5);
                                cr3.e(substring5, "substring(...)");
                                i = length3 + substring5.length();
                                DurationUnit e = gy1.e(substring5);
                                if (durationUnit2 == null || durationUnit2.compareTo(e) > 0) {
                                    String str4 = str3;
                                    int b02 = StringsKt__StringsKt.b0(substring4, '.', 0, false, 6, null);
                                    if (b02 > 0) {
                                        cr3.d(substring4, "null cannot be cast to non-null type java.lang.String");
                                        String substring6 = substring4.substring(0, b02);
                                        cr3.e(substring6, "substring(...)");
                                        long C2 = zx1.C(j, s(Long.parseLong(substring6), e));
                                        cr3.d(substring4, "null cannot be cast to non-null type java.lang.String");
                                        String substring7 = substring4.substring(b02);
                                        cr3.e(substring7, "substring(...)");
                                        j = zx1.C(C2, r(Double.parseDouble(substring7), e));
                                        if (i < length) {
                                            throw new IllegalArgumentException("Fractional component must be last");
                                        }
                                    } else {
                                        j = zx1.C(j, s(Long.parseLong(substring4), e));
                                    }
                                    durationUnit2 = e;
                                    str3 = str4;
                                    z6 = true;
                                } else {
                                    throw new IllegalArgumentException(str3);
                                }
                            } else {
                                throw new IllegalArgumentException();
                            }
                        }
                        b = j;
                    }
                } else {
                    throw new IllegalArgumentException();
                }
                if (z3) {
                    return zx1.G(b);
                }
                return b;
            }
            throw new IllegalArgumentException("No components");
        }
        throw new IllegalArgumentException("The string is empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long q(java.lang.String r9) {
        /*
            int r0 = r9.length()
            r1 = 1
            r2 = 0
            r3 = 2
            r4 = 0
            if (r0 <= 0) goto L18
            java.lang.String r5 = "+-"
            char r6 = r9.charAt(r4)
            boolean r5 = kotlin.text.StringsKt__StringsKt.Q(r5, r6, r4, r3, r2)
            if (r5 == 0) goto L18
            r5 = 1
            goto L19
        L18:
            r5 = 0
        L19:
            int r0 = r0 - r5
            r6 = 16
            if (r0 <= r6) goto L6b
            o.pp3 r0 = new o.pp3
            int r6 = kotlin.text.StringsKt__StringsKt.W(r9)
            r0.<init>(r5, r6)
            boolean r5 = r0 instanceof java.util.Collection
            if (r5 == 0) goto L35
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L35
            goto L5a
        L35:
            java.util.Iterator r0 = r0.iterator()
        L39:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L5a
            r5 = r0
            o.lp3 r5 = (o.lp3) r5
            int r5 = r5.a()
            o.cl0 r6 = new o.cl0
            r7 = 48
            r8 = 57
            r6.<init>(r7, r8)
            char r5 = r9.charAt(r5)
            boolean r5 = r6.g(r5)
            if (r5 != 0) goto L39
            goto L6b
        L5a:
            char r9 = r9.charAt(r4)
            r0 = 45
            if (r9 != r0) goto L65
            r0 = -9223372036854775808
            goto L6a
        L65:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L6a:
            return r0
        L6b:
            java.lang.String r0 = "+"
            boolean r0 = o.wq7.M(r9, r0, r4, r3, r2)
            if (r0 == 0) goto L77
            java.lang.String r9 = o.yq7.b1(r9, r1)
        L77:
            long r0 = java.lang.Long.parseLong(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.dy1.q(java.lang.String):long");
    }

    public static final long r(double d, DurationUnit durationUnit) {
        cr3.f(durationUnit, "unit");
        double a = fy1.a(d, durationUnit, DurationUnit.NANOSECONDS);
        if (!Double.isNaN(a)) {
            long c = bj4.c(a);
            if (new ec4(-4611686018426999999L, 4611686018426999999L).g(c)) {
                return l(c);
            }
            return k(bj4.c(fy1.a(d, durationUnit, DurationUnit.MILLISECONDS)));
        }
        throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
    }

    public static final long s(long j, DurationUnit durationUnit) {
        cr3.f(durationUnit, "unit");
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        long c = fy1.c(4611686018426999999L, durationUnit2, durationUnit);
        if (new ec4(-c, c).g(j)) {
            return l(fy1.c(j, durationUnit, durationUnit2));
        }
        return j(tb6.l(fy1.b(j, durationUnit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }
}
