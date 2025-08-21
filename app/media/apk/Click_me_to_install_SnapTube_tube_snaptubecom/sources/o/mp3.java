package o;

import android.content.res.Resources;
import android.util.TypedValue;
/* loaded from: classes3.dex */
public abstract class mp3 {
    public static final float a(int i) {
        return TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }
}
