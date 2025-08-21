package o;

import android.app.ActivityManager;
import android.os.Process;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class op2 extends com.tencent.matrix.lifecycle.a {
    public static final Field d;
    public static ActivityManager e;
    public static final op2 f = new op2();

    static {
        Field field;
        try {
            field = Class.forName("android.app.Service").getDeclaredField("mActivityManager");
            field.setAccessible(true);
        } catch (Throwable th) {
            hj4.d("Matrix.lifecycle.FgService", th, "", new Object[0]);
            field = null;
        }
        d = field;
    }

    public op2() {
        super(false, 1, null);
    }

    public final boolean r() {
        ActivityManager activityManager = e;
        if (activityManager != null) {
            try {
                cr3.c(activityManager);
                List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
                cr3.e(runningServices, "activityManager!!.getRun…ngServices(Int.MAX_VALUE)");
                ArrayList<ActivityManager.RunningServiceInfo> arrayList = new ArrayList();
                for (Object obj : runningServices) {
                    ActivityManager.RunningServiceInfo runningServiceInfo = (ActivityManager.RunningServiceInfo) obj;
                    if (runningServiceInfo.uid == Process.myUid() && runningServiceInfo.pid == Process.myPid()) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return false;
                }
                for (ActivityManager.RunningServiceInfo runningServiceInfo2 : arrayList) {
                    if (runningServiceInfo2.foreground) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                hj4.d("Matrix.lifecycle.FgService", th, "", new Object[0]);
                return false;
            }
        }
        throw new IllegalStateException("NOT initialized yet");
    }
}
