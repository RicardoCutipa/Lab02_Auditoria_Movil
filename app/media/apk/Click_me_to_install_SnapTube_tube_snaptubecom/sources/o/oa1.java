package o;

import android.content.Context;
import android.os.Build;
import com.snaptube.ads.daemon.RebirthJobService;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public class oa1 {
    public static boolean a() {
        if (Build.VERSION.SDK_INT < 24) {
            return true;
        }
        return false;
    }

    public static void b(Context context) {
        com.snaptube.ads.keeper.a.a(context);
    }

    public static void c(Context context) {
        if (Build.VERSION.SDK_INT >= 24 && !ai.f()) {
            try {
                RebirthJobService.c(context);
            } catch (Exception e) {
                ProductionEnv.logException("RebirthJobServiceException", e);
            }
        }
        if (ai.f()) {
            try {
                RebirthJobService.b(context);
            } catch (Exception e2) {
                ProductionEnv.logException("RebirthJobServiceException", e2);
            }
        }
    }
}
