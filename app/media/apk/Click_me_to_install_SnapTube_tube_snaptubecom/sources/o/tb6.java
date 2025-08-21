package o;

import java.util.NoSuchElementException;
import kotlin.random.Random;
import o.np3;
/* loaded from: classes5.dex */
public class tb6 extends sb6 {
    public static float b(float f, float f2) {
        if (f < f2) {
            return f2;
        }
        return f;
    }

    public static int c(int i, int i2) {
        if (i < i2) {
            return i2;
        }
        return i;
    }

    public static long d(long j, long j2) {
        if (j < j2) {
            return j2;
        }
        return j;
    }

    public static double e(double d, double d2) {
        if (d > d2) {
            return d2;
        }
        return d;
    }

    public static float f(float f, float f2) {
        if (f > f2) {
            return f2;
        }
        return f;
    }

    public static int g(int i, int i2) {
        if (i > i2) {
            return i2;
        }
        return i;
    }

    public static long h(long j, long j2) {
        if (j > j2) {
            return j2;
        }
        return j;
    }

    public static double i(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            if (d > d3) {
                return d3;
            }
            return d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static int j(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            if (i > i3) {
                return i3;
            }
            return i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static int k(int i, du0 du0Var) {
        cr3.f(du0Var, "range");
        if (!du0Var.isEmpty()) {
            if (i < ((Number) du0Var.a()).intValue()) {
                return ((Number) du0Var.a()).intValue();
            }
            if (i > ((Number) du0Var.b()).intValue()) {
                return ((Number) du0Var.b()).intValue();
            }
            return i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + du0Var + '.');
    }

    public static long l(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            if (j > j3) {
                return j3;
            }
            return j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static np3 m(int i, int i2) {
        return np3.d.a(i, i2, -1);
    }

    public static int n(pp3 pp3Var, Random random) {
        cr3.f(pp3Var, "<this>");
        cr3.f(random, "random");
        try {
            return ob6.f(random, pp3Var);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static np3 o(np3 np3Var, int i) {
        boolean z;
        cr3.f(np3Var, "<this>");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        sb6.a(z, Integer.valueOf(i));
        np3.a aVar = np3.d;
        int d = np3Var.d();
        int e = np3Var.e();
        if (np3Var.f() <= 0) {
            i = -i;
        }
        return aVar.a(d, e, i);
    }

    public static pp3 p(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return pp3.e.a();
        }
        return new pp3(i, i2 - 1);
    }
}
