package o;
/* loaded from: classes5.dex */
public abstract class yd8 {
    public static final int a(int i, int i2) {
        return cr3.h(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    public static final int b(long j, long j2) {
        return cr3.i(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    public static final String c(long j) {
        return d(j, 10);
    }

    public static final String d(long j, int i) {
        if (j >= 0) {
            String l = Long.toString(j, el0.a(i));
            cr3.e(l, "toString(...)");
            return l;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String l2 = Long.toString(j3, el0.a(i));
        cr3.e(l2, "toString(...)");
        sb.append(l2);
        String l3 = Long.toString(j4, el0.a(i));
        cr3.e(l3, "toString(...)");
        sb.append(l3);
        return sb.toString();
    }
}
