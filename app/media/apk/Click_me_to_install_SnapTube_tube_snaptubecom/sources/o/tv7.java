package o;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class tv7 {
    public static final int a(String str, int i, int i2, int i3) {
        return (int) rv7.c(str, i, i2, i3);
    }

    public static final long b(String str, long j, long j2, long j3) {
        String d = rv7.d(str);
        if (d == null) {
            return j;
        }
        Long o2 = vq7.o(d);
        if (o2 != null) {
            long longValue = o2.longValue();
            if (j2 <= longValue && longValue <= j3) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + d + '\'').toString());
    }

    public static final boolean c(String str, boolean z) {
        String d = rv7.d(str);
        if (d != null) {
            return Boolean.parseBoolean(d);
        }
        return z;
    }

    public static /* synthetic */ int d(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return rv7.b(str, i, i2, i3);
    }

    public static /* synthetic */ long e(String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 1;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return rv7.c(str, j, j4, j3);
    }
}
