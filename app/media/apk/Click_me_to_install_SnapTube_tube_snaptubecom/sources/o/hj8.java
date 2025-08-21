package o;

import android.content.res.Resources;
import android.util.TypedValue;
/* loaded from: classes3.dex */
public class hj8 {
    public static boolean a(Resources resources) {
        if (resources.getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public static int b(Resources resources, float f) {
        return (int) (f * resources.getDisplayMetrics().density);
    }

    public static int c(Resources resources, float f) {
        return (int) TypedValue.applyDimension(2, f, resources.getDisplayMetrics());
    }
}
