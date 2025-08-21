package o;

import android.content.Context;
import java.util.Set;
/* loaded from: classes2.dex */
public class g21 {
    public static long a(Context context, String str, long j) {
        return context.getSharedPreferences("hybrid_configuration", 0).getLong(str, j);
    }

    public static Set b(Context context, String str, Set set) {
        return context.getSharedPreferences("hybrid_configuration", 0).getStringSet(str, set);
    }
}
