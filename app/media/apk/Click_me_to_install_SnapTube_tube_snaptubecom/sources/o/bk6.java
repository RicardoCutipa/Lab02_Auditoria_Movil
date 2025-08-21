package o;

import android.content.Context;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public class bk6 {
    public static String a(Context context, int i) {
        return "android.resource://" + context.getPackageName() + "/drawable/" + i;
    }

    public static String b(Context context, int i, int i2) {
        return context.getResources().getQuantityString(i, i2, Integer.valueOf(i2));
    }

    public static String c(Context context, int i) {
        if (ProductionEnv.isLoggable() && context != null) {
            String resourceName = context.getResources().getResourceName(i);
            return resourceName + " " + i;
        }
        return String.valueOf(i);
    }
}
