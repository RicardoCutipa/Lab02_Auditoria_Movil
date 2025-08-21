package o;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class wn {
    public static final wn a = new wn();
    public static WeakReference b;

    public final ApplicationExitInfo a() {
        ActivityManager activityManager;
        List historicalProcessExitReasons;
        Object obj;
        String processName;
        ApplicationExitInfo a2;
        WeakReference weakReference = b;
        if (weakReference != null && (a2 = hp2.a(weakReference.get())) != null) {
            return a2;
        }
        try {
            Context appContext = GlobalConfig.getAppContext();
            Object systemService = appContext.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            } else {
                activityManager = null;
            }
            if (activityManager == null) {
                return null;
            }
            String a3 = q46.a(appContext);
            historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(appContext.getPackageName(), 0, 0);
            cr3.e(historicalProcessExitReasons, "activityManager.getHisto…ontext.packageName, 0, 0)");
            Iterator it2 = historicalProcessExitReasons.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    processName = hp2.a(obj).getProcessName();
                    if (cr3.a(processName, a3)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            b = new WeakReference(hp2.a(obj));
            return hp2.a(obj);
        } catch (Throwable th) {
            ProductionEnv.toastExceptionForDebugging("UnExpectedException", th);
            return null;
        }
    }
}
