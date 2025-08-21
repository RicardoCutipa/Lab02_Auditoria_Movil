package com.bytedance.sdk.openadsdk.core.AJB.EW;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static volatile NP EW;
    private final ArrayList<String> NP = new ArrayList<>();
    private final AtomicBoolean lc = new AtomicBoolean(false);
    private long Zd = System.currentTimeMillis();
    private long oA = 0;
    private long bTk = 0;
    private String oIF = "";
    private String dZO = "";
    private String seu = "";
    private boolean AJB = false;
    private boolean YB = false;

    public static NP EW(Application application) {
        if (EW == null) {
            synchronized (NP.class) {
                try {
                    if (EW == null) {
                        NP np = new NP();
                        EW = np;
                        np.AJB = EW((Context) application);
                        EW.YB = EW(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                        EW.EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public void NP(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.NP.contains(localClassName)) {
            this.NP.remove(localClassName);
        }
        if (this.NP.size() == 0) {
            this.Zd = System.currentTimeMillis();
            this.lc.set(true);
            this.dZO = localClassName;
        }
    }

    private static int EW(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return Build.VERSION.SDK_INT >= 23 ? -1 : 0;
        }
    }

    private static boolean EW(Context context) {
        ApplicationInfo applicationInfo;
        return (context == null || (applicationInfo = context.getApplicationInfo()) == null || (applicationInfo.flags & 1) <= 0) ? false : true;
    }

    public void EW(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.NP.size() == 0) {
            this.oIF = localClassName;
            this.oA = System.currentTimeMillis();
            this.bTk = System.currentTimeMillis() - this.Zd;
            this.lc.set(false);
        }
        if (!this.NP.contains(localClassName)) {
            this.NP.add(localClassName);
        }
        if (localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") || localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity")) {
            return;
        }
        this.seu = localClassName;
    }

    private void EW() {
        int size;
        boolean z = true;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(invoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField("stopped");
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i = 0; i < size; i++) {
                    Object valueAt = arrayMap.valueAt(i);
                    if (!((Boolean) declaredField2.get(valueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(valueAt)).getLocalClassName();
                        if (!this.NP.contains(localClassName)) {
                            this.NP.add(localClassName);
                        }
                    }
                }
                AtomicBoolean atomicBoolean = this.lc;
                if (this.NP.size() > 0) {
                    z = false;
                }
                atomicBoolean.set(z);
            }
        } catch (Throwable unused) {
        }
    }

    public String EW(String str, long j, int i) {
        String str2;
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.oA;
        long j3 = currentTimeMillis - j;
        int i2 = j3 < 500 ? 1 : 0;
        if (this.lc.get() && this.YB) {
            i2 |= 2;
        }
        if (!this.lc.get() && this.bTk >= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS && j2 < 1000) {
            i2 = this.dZO.equals(this.seu) ? i2 | 4 : i2 | 8;
        }
        try {
            str2 = new JSONObject().put("rst", i2).put("adtag", str).put("bakdur", this.bTk).put("rit", i).put("poptime", j2).put("unlocktime", j3).put("bakground", this.lc).put("alert", this.YB).put(NotificationCompat.CATEGORY_SYSTEM, this.AJB).put("actsize", this.NP.size()).put("mutiproc", com.bytedance.sdk.openadsdk.multipro.NP.lc()).toString();
        } catch (JSONException unused) {
            str2 = "";
        }
        this.oIF = "";
        this.bTk = 0L;
        this.oA = 0L;
        this.Zd = System.currentTimeMillis();
        return str2;
    }
}
