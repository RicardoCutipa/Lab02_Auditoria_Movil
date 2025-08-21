package o;

import android.content.Context;
import android.util.DisplayMetrics;
/* loaded from: classes4.dex */
public final class gj9 {
    public static int a(DisplayMetrics displayMetrics, int i) {
        cj9.a(displayMetrics);
        return (int) ((i / displayMetrics.density) + 0.5f);
    }

    public static int b(Context context) {
        int c = c(context.getApplicationContext());
        if (c == 0) {
            return 0;
        }
        if (c < 480) {
            return 1;
        }
        if (c < 600) {
            return 2;
        }
        if (c < 720) {
            return 3;
        }
        return 4;
    }

    public static int c(Context context) {
        return context.getResources().getConfiguration().smallestScreenWidthDp;
    }
}
