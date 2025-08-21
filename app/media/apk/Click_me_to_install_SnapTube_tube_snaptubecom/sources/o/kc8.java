package o;

import kotlin.KotlinNothingValueException;
/* loaded from: classes5.dex */
public abstract class kc8 {
    public static final byte a(String str) {
        cr3.f(str, "<this>");
        xa8 b = b(str);
        if (b != null) {
            return b.g();
        }
        vq7.l(str);
        throw new KotlinNothingValueException();
    }

    public static final xa8 b(String str) {
        cr3.f(str, "<this>");
        return c(str, 10);
    }

    public static final xa8 c(String str, int i) {
        int compare;
        cr3.f(str, "<this>");
        lb8 f = f(str, i);
        if (f == null) {
            return null;
        }
        int g = f.g();
        compare = Integer.compare(g ^ Integer.MIN_VALUE, lb8.b(255) ^ Integer.MIN_VALUE);
        if (compare > 0) {
            return null;
        }
        return xa8.a(xa8.b((byte) g));
    }

    public static final int d(String str) {
        cr3.f(str, "<this>");
        lb8 e = e(str);
        if (e != null) {
            return e.g();
        }
        vq7.l(str);
        throw new KotlinNothingValueException();
    }

    public static final lb8 e(String str) {
        cr3.f(str, "<this>");
        return f(str, 10);
    }

    public static final lb8 f(String str, int i) {
        int i2;
        int compare;
        int compare2;
        int compare3;
        cr3.f(str, "<this>");
        el0.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        if (cr3.h(charAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int b = lb8.b(i);
        int i4 = 119304647;
        while (i2 < length) {
            int b2 = el0.b(str.charAt(i2), i);
            if (b2 >= 0) {
                compare = Integer.compare(i3 ^ Integer.MIN_VALUE, i4 ^ Integer.MIN_VALUE);
                if (compare > 0) {
                    if (i4 == 119304647) {
                        i4 = jc8.a(-1, b);
                        compare3 = Integer.compare(i3 ^ Integer.MIN_VALUE, i4 ^ Integer.MIN_VALUE);
                        if (compare3 > 0) {
                        }
                    }
                    return null;
                }
                int b3 = lb8.b(i3 * b);
                int b4 = lb8.b(lb8.b(b2) + b3);
                compare2 = Integer.compare(b4 ^ Integer.MIN_VALUE, b3 ^ Integer.MIN_VALUE);
                if (compare2 < 0) {
                    return null;
                }
                i2++;
                i3 = b4;
            } else {
                return null;
            }
        }
        return lb8.a(i3);
    }

    public static final long g(String str) {
        cr3.f(str, "<this>");
        qb8 h = h(str);
        if (h != null) {
            return h.g();
        }
        vq7.l(str);
        throw new KotlinNothingValueException();
    }

    public static final qb8 h(String str) {
        cr3.f(str, "<this>");
        return i(str, 10);
    }

    public static final qb8 i(String str, int i) {
        int b;
        int compare;
        int compare2;
        int compare3;
        cr3.f(str, "<this>");
        el0.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char charAt = str.charAt(0);
        if (cr3.h(charAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long b2 = qb8.b(i);
        long j = 0;
        long j2 = 512409557603043100L;
        while (i2 < length) {
            if (el0.b(str.charAt(i2), i) >= 0) {
                compare = Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
                if (compare > 0) {
                    if (j2 == 512409557603043100L) {
                        j2 = hc8.a(-1L, b2);
                        compare3 = Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
                        if (compare3 > 0) {
                        }
                    }
                    return null;
                }
                long b3 = qb8.b(j * b2);
                long b4 = qb8.b(qb8.b(lb8.b(b) & 4294967295L) + b3);
                compare2 = Long.compare(b4 ^ Long.MIN_VALUE, b3 ^ Long.MIN_VALUE);
                if (compare2 < 0) {
                    return null;
                }
                i2++;
                j = b4;
            } else {
                return null;
            }
        }
        return qb8.a(j);
    }

    public static final short j(String str) {
        cr3.f(str, "<this>");
        bc8 k = k(str);
        if (k != null) {
            return k.g();
        }
        vq7.l(str);
        throw new KotlinNothingValueException();
    }

    public static final bc8 k(String str) {
        cr3.f(str, "<this>");
        return l(str, 10);
    }

    public static final bc8 l(String str, int i) {
        int compare;
        cr3.f(str, "<this>");
        lb8 f = f(str, i);
        if (f == null) {
            return null;
        }
        int g = f.g();
        compare = Integer.compare(g ^ Integer.MIN_VALUE, lb8.b(65535) ^ Integer.MIN_VALUE);
        if (compare > 0) {
            return null;
        }
        return bc8.a(bc8.b((short) g));
    }
}
