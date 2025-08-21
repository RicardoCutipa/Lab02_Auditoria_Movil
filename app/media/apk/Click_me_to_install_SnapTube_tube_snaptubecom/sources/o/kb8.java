package o;

import android.content.Context;
import android.util.TypedValue;
/* loaded from: classes3.dex */
public class kb8 {
    public static int a(Context context, int i) {
        if (context == null) {
            return 0;
        }
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static int b(Context context) {
        return wv6.f(context);
    }

    public static int c(Context context) {
        return wv6.h(context);
    }
}
