package o;

import kotlin.random.Random;
/* loaded from: classes5.dex */
public abstract class ob6 {
    public static final String a(Object obj, Object obj2) {
        cr3.f(obj, "from");
        cr3.f(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void b(double d, double d2) {
        if (d2 > d) {
            return;
        }
        throw new IllegalArgumentException(a(Double.valueOf(d), Double.valueOf(d2)).toString());
    }

    public static final void c(int i, int i2) {
        if (i2 > i) {
            return;
        }
        throw new IllegalArgumentException(a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
    }

    public static final void d(long j, long j2) {
        if (j2 > j) {
            return;
        }
        throw new IllegalArgumentException(a(Long.valueOf(j), Long.valueOf(j2)).toString());
    }

    public static final int e(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final int f(Random random, pp3 pp3Var) {
        cr3.f(random, "<this>");
        cr3.f(pp3Var, "range");
        if (!pp3Var.isEmpty()) {
            if (pp3Var.e() < Integer.MAX_VALUE) {
                return random.nextInt(pp3Var.d(), pp3Var.e() + 1);
            }
            if (pp3Var.d() > Integer.MIN_VALUE) {
                return random.nextInt(pp3Var.d() - 1, pp3Var.e()) + 1;
            }
            return random.nextInt();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + pp3Var);
    }

    public static final int g(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
