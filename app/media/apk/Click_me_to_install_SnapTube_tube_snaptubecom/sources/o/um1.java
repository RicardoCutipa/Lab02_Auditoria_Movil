package o;
/* loaded from: classes3.dex */
public class um1 {
    public static final long[] a = {600, 300, 180, 60, 30, 10, 5, 3, 1, 0};
    public static final long[] b = {25600, 12800, 6400, 3200, 1600, 800, 400, 200, 0};

    public static long a(long j) {
        long[] jArr;
        if (j <= 0) {
            return -1L;
        }
        for (long j2 : b) {
            if (j >= j2) {
                return j2;
            }
        }
        return -2L;
    }
}
