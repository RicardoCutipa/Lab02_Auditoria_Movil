package o;

import android.content.Context;
/* loaded from: classes3.dex */
public final class hi4 {
    public static int[] a(int i) {
        return new int[]{i >>> 24, (16711680 & i) >>> 16, (65280 & i) >>> 8, i & 255};
    }

    public static int[] b(Context context, int i) {
        int[] a = a(i);
        for (int i2 = 0; i2 < a.length; i2++) {
            int i3 = a[i2];
            if (i3 != 0) {
                a[i2] = jk1.b(context, i3);
            }
        }
        return a;
    }
}
