package io.intercom.android.sdk.utilities;

import android.text.TextUtils;
/* loaded from: classes5.dex */
public class ImageUtils {
    public static int getAspectHeight(int i, double d) {
        return (int) (i * d);
    }

    public static double getAspectRatio(int i, int i2) {
        double d = (i2 * 1.0d) / i;
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        return d;
    }

    public static boolean isGif(String str) {
        if (!TextUtils.isEmpty(str) && str.endsWith(".gif")) {
            return true;
        }
        return false;
    }
}
