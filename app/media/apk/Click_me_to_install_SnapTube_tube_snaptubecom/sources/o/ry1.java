package o;

import android.content.Context;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
/* loaded from: classes2.dex */
public abstract class ry1 {
    public static final int a(Context context, int i, int i2) {
        cr3.f(context, "context");
        TypedValue a = qy1.a(context, i);
        if (a != null) {
            return a.data;
        }
        return i2;
    }

    public static final int b(Context context, int i, int i2) {
        cr3.f(context, "context");
        return a(context, i, ContextCompat.getColor(context, i2));
    }
}
