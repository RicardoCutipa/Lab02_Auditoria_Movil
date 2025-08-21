package o;
/* loaded from: classes2.dex */
public final class bc4 {
    public static long a(long j, long j2) {
        boolean z;
        long j3 = j + j2;
        boolean z2 = false;
        if ((j2 ^ j) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j ^ j3) >= 0) {
            z2 = true;
        }
        if (z | z2) {
            return j3;
        }
        return ((j3 >>> 63) ^ 1) + Long.MAX_VALUE;
    }
}
