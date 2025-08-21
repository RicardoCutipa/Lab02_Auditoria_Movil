package o;

import android.content.Context;
import com.snaptube.mixed_list.util.FilterAppNameUtils;
/* loaded from: classes3.dex */
public abstract class ej2 {
    public static final boolean a(Context context, String str) {
        cr3.f(context, "context");
        if (FilterAppNameUtils.a.l(context, str) != null) {
            return true;
        }
        return false;
    }
}
