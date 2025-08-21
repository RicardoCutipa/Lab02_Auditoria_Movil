package io.intercom.android.sdk.utilities;

import android.content.res.Resources;
/* loaded from: classes5.dex */
public class WindowUtils {
    public static int getStatusBarHeight(Resources resources) {
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
