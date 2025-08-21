package o;

import android.content.Context;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public class jk1 {
    public static int a(Context context, float f) {
        if (context == null) {
            context = GlobalConfig.getAppContext();
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int b(Context context, int i) {
        return a(context, i);
    }

    public static float c(Context context, int i) {
        if (context == null) {
            context = GlobalConfig.getAppContext();
        }
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int d(Context context, float f) {
        if (context == null) {
            context = GlobalConfig.getAppContext();
        }
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int e(Context context, float f) {
        if (context == null) {
            context = GlobalConfig.getAppContext();
        }
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
