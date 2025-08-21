package o;

import android.content.Context;
import android.util.TypedValue;
/* loaded from: classes2.dex */
public abstract class qy1 {
    public static final TypedValue a(Context context, int i) {
        cr3.f(context, "context");
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        return typedValue;
    }
}
