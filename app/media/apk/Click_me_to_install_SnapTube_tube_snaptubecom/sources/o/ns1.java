package o;
/* loaded from: classes4.dex */
public abstract class ns1 {
    public static volatile long a = -1;
    public static volatile vb6 b;

    public static vb6 a() {
        if (a < 0) {
            return null;
        }
        if (b == null) {
            synchronized (ns1.class) {
                try {
                    long j = a;
                    if (b == null && j > 0) {
                        b = vb6.c(a);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static void b(long j) {
        if (j != a) {
            a = j;
            if (j > 0 && b != null) {
                b.l(j);
            }
        }
    }
}
