package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Wd {
    public static volatile boolean EW = false;
    public static long oA;
    private static volatile HandlerThread oIF;
    public static AtomicBoolean NP = new AtomicBoolean(false);
    public static long lc = 0;
    private static volatile int bTk = 0;
    public static float Zd = 1.0f;
    private static volatile Handler dZO = null;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_init_handle", 10);
        oIF = handlerThread;
        handlerThread.start();
        oA = System.currentTimeMillis();
    }

    public static void EW(long j) {
        oA = j;
    }

    public static Handler NP() {
        if (oIF != null && oIF.isAlive()) {
            if (dZO == null) {
                synchronized (Wd.class) {
                    try {
                        if (dZO == null) {
                            dZO = new Handler(oIF.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } else {
            synchronized (Wd.class) {
                try {
                    if (oIF != null) {
                        if (!oIF.isAlive()) {
                        }
                    }
                    HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                    oIF = handlerThread;
                    handlerThread.start();
                    dZO = new Handler(oIF.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dZO;
    }

    public static int Zd() {
        return bTk;
    }

    public static void bTk() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - lc <= 10000) {
            return;
        }
        lc = elapsedRealtime;
        com.bytedance.sdk.openadsdk.utils.MP.EW(new com.bytedance.sdk.component.dZO.dZO("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.Wd.1
            @Override // java.lang.Runnable
            public void run() {
                String lc2 = com.bytedance.sdk.openadsdk.core.settings.dms.lc(PS.EW());
                if (!TextUtils.equals(lc2, com.bytedance.sdk.openadsdk.core.settings.dms.Zd)) {
                    com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(6, true);
                    com.bytedance.sdk.openadsdk.core.settings.dms.Zd = lc2;
                }
            }
        });
    }

    public static Handler lc() {
        return new Handler(Looper.getMainLooper());
    }

    public static boolean oA() {
        if (Zd() == 1) {
            return true;
        }
        return false;
    }

    public static void oIF() {
        NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.Mw.lc.EW(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.Wd.2.1
                        @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                        public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                            com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                            ew.NP("init");
                            return ew;
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("InitHelper", th.getMessage());
                }
            }
        });
    }

    public static long EW() {
        return oA;
    }

    public static void EW(int i) {
        bTk = i;
    }

    public static void EW(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if ("mediation".equals(jSONObject.optString("name", ""))) {
                    seu.NP().NP(jSONObject.optString("value", ""));
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("InitHelper", th.getMessage());
        }
    }
}
