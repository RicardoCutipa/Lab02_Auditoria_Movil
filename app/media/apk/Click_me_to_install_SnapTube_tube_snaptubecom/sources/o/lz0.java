package o;

import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class lz0 {
    public static /* synthetic */ String a(long j, int i) {
        long a;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i2 == 0) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        if (i2 > 0) {
            return Long.toString(j, i);
        }
        i = (i < 2 || i > 36) ? 10 : 10;
        int i3 = 64;
        char[] cArr = new char[64];
        int i4 = i - 1;
        if ((i & i4) == 0) {
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                i3--;
                cArr[i3] = Character.forDigit(((int) j) & i4, i);
                j >>>= numberOfTrailingZeros;
            } while (j != 0);
        } else {
            if ((i & 1) == 0) {
                a = (j >>> 1) / (i >>> 1);
            } else {
                a = hc8.a(j, i);
            }
            long j2 = i;
            cArr[63] = Character.forDigit((int) (j - (a * j2)), i);
            i3 = 63;
            while (a > 0) {
                i3--;
                cArr[i3] = Character.forDigit((int) (a % j2), i);
                a /= j2;
            }
        }
        return new String(cArr, i3, 64 - i3);
    }
}
