package o;

import android.content.Context;
import android.util.TypedValue;
/* loaded from: classes3.dex */
public class om1 {
    public static float a(float f, Context context) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static int b(float f, Context context) {
        return (int) (a(f, context) + 0.5f);
    }
}
