package o;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
@RequiresApi(15)
/* loaded from: classes.dex */
public abstract class kx0 {
    @DoNotInline
    public static void a(@NonNull Resources resources, int i, int i2, @NonNull TypedValue typedValue, boolean z) {
        resources.getValueForDensity(i, i2, typedValue, z);
    }
}
