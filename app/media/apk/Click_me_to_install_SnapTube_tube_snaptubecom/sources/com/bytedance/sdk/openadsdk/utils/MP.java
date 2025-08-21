package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.lc.bTk;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class MP {
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk AJB;
    private static volatile ThreadPoolExecutor EW;
    private static volatile boolean NP;
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk Zd;
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk bTk;
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk dZO;
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk lc;
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk oA;
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk oIF;
    private static volatile com.bytedance.sdk.component.dZO.lc.bTk seu;

    static {
        com.bytedance.sdk.component.dZO.lc.lc.EW(new com.bytedance.sdk.component.dZO.lc.EW() { // from class: com.bytedance.sdk.openadsdk.utils.MP.1
            @Override // com.bytedance.sdk.component.dZO.lc.EW
            public void EW(com.bytedance.sdk.component.dZO.lc.bTk btk, com.bytedance.sdk.component.dZO.lc.NP np) {
                np.NP();
                new RuntimeException();
            }
        });
        com.bytedance.sdk.component.dZO.lc.lc.EW(new com.bytedance.sdk.component.dZO.lc.oA() { // from class: com.bytedance.sdk.openadsdk.utils.MP.3
            @Override // com.bytedance.sdk.component.dZO.lc.oA
            public void EW(final com.bytedance.sdk.component.dZO.lc.bTk btk) {
                if (!KW.EW && btk != null) {
                    try {
                        LinkedHashMap<String, com.bytedance.sdk.component.dZO.lc.EW.EW> EW2 = btk.EW();
                        if (EW2 != null && EW2.size() > 0) {
                            for (Map.Entry<String, com.bytedance.sdk.component.dZO.lc.EW.EW> entry : EW2.entrySet()) {
                                final com.bytedance.sdk.component.dZO.lc.EW.EW value = entry.getValue();
                                if (value != null) {
                                    com.bytedance.sdk.openadsdk.Wd.lc.EW();
                                    com.bytedance.sdk.openadsdk.Wd.lc.EW("pag_thread_pool_state", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.utils.MP.3.1
                                        @Override // com.bytedance.sdk.openadsdk.Wd.NP
                                        public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                                            int NP2;
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("name", value.EW());
                                                jSONObject.put("times", value.NP());
                                                jSONObject.put("runMaxTime", value.bTk());
                                                jSONObject.put("waitMaxTime", value.oA());
                                                if (value.NP() == 0) {
                                                    NP2 = 1;
                                                } else {
                                                    NP2 = value.NP();
                                                }
                                                long j = NP2;
                                                jSONObject.put("avgRunTime", value.Zd() / j);
                                                jSONObject.put("avgWaitTime", value.lc() / j);
                                                jSONObject.put("poolType", btk.NP());
                                            } catch (Exception e) {
                                                com.bytedance.sdk.component.utils.ypP.EW("ThreadUtils", "run: ", e);
                                            }
                                            return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("pag_thread_pool_state").NP(jSONObject.toString());
                                        }
                                    });
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            }
        });
        EW = null;
        NP = false;
    }

    public static com.bytedance.sdk.component.dZO.lc.bTk AJB() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = AJB;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(AJB)) {
                        AJB = EW("net", AJB);
                    }
                    btk = AJB;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    public static ScheduledExecutorService EW() {
        return com.bytedance.sdk.component.dZO.bTk.bTk();
    }

    private static com.bytedance.sdk.component.dZO.lc.bTk Jjt() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = oA;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(oA)) {
                        oA = EW("aidl", oA);
                    }
                    btk = oA;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    private static com.bytedance.sdk.component.dZO.lc.bTk Mw() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = dZO;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(dZO)) {
                        dZO = EW(AppearanceType.IMAGE, dZO);
                    }
                    btk = dZO;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    public static ExecutorService NP() {
        if (YB()) {
            return Mw();
        }
        return com.bytedance.sdk.component.dZO.bTk.AJB();
    }

    private static com.bytedance.sdk.component.dZO.lc.bTk PS() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = oIF;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(oIF)) {
                        oIF = EW("io", oIF);
                    }
                    btk = oIF;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    private static com.bytedance.sdk.component.dZO.lc.bTk Wd() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = Zd;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(Zd)) {
                        Zd = EW("log", Zd);
                    }
                    btk = Zd;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    public static boolean YB() {
        if (com.bytedance.sdk.openadsdk.core.settings.dms.HYR()) {
            return com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Fs();
        }
        return true;
    }

    public static ExecutorService Zd() {
        if (YB()) {
            return dZO();
        }
        return com.bytedance.sdk.component.dZO.bTk.NP();
    }

    public static boolean bTk() {
        String str;
        if (YB()) {
            str = "pag_log";
        } else {
            str = "csj_log";
        }
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith(str);
    }

    public static com.bytedance.sdk.component.dZO.lc.bTk dZO() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = bTk;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(bTk)) {
                        bTk = EW("cache", bTk);
                    }
                    btk = bTk;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    private static ThreadPoolExecutor dms() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = lc;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(lc)) {
                        lc = EW("ad", lc);
                    }
                    btk = lc;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    public static ExecutorService lc() {
        if (YB()) {
            return Wd();
        }
        return com.bytedance.sdk.component.dZO.bTk.Zd();
    }

    public static boolean oA() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static ExecutorService oIF() {
        if (YB()) {
            return PS();
        }
        return com.bytedance.sdk.component.dZO.bTk.lc();
    }

    public static com.bytedance.sdk.component.dZO.lc.bTk seu() {
        com.bytedance.sdk.component.dZO.lc.bTk btk;
        com.bytedance.sdk.component.dZO.lc.bTk btk2 = seu;
        if (EW(btk2)) {
            synchronized (MP.class) {
                try {
                    if (EW(seu)) {
                        seu = EW("express", seu);
                    }
                    btk = seu;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return btk;
        }
        return btk2;
    }

    private static ThreadPoolExecutor ypP() {
        int i;
        if (EW == null) {
            synchronized (MP.class) {
                try {
                    if (EW == null) {
                        if (com.bytedance.sdk.openadsdk.core.settings.dms.HYR()) {
                            int Dz = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Dz();
                            NP = true;
                            i = Dz;
                        } else {
                            i = 4;
                        }
                        EW = new ThreadPoolExecutor(i, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public static void EW(Runnable runnable) {
        if (runnable == null || KW.EW) {
            return;
        }
        if (oA()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.core.Wd.lc().post(runnable);
        }
    }

    public static void oA(final com.bytedance.sdk.component.dZO.dZO dzo) {
        if (KW.EW) {
            return;
        }
        if (YB()) {
            dms().execute(new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName(), dzo) { // from class: com.bytedance.sdk.openadsdk.utils.MP.2
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            });
            return;
        }
        ThreadPoolExecutor ypP = ypP();
        ypP.execute(dzo);
        if (NP || !com.bytedance.sdk.openadsdk.core.settings.dms.HYR()) {
            return;
        }
        NP = true;
        ypP.setCorePoolSize(com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Dz());
    }

    public static void NP(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.Wd.lc().removeCallbacks(runnable);
    }

    public static void Zd(final com.bytedance.sdk.component.dZO.dZO dzo) {
        if (dzo == null || KW.EW) {
            return;
        }
        if (YB()) {
            dms().execute(new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.MP.9
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            });
        } else {
            com.bytedance.sdk.component.dZO.bTk.oA(dzo);
        }
    }

    public static void lc(final com.bytedance.sdk.component.dZO.dZO dzo) {
        if (dzo == null || KW.EW) {
            return;
        }
        if (YB()) {
            Wd().execute(new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.MP.7
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            });
        } else {
            com.bytedance.sdk.component.dZO.bTk.lc(dzo);
        }
    }

    public static void NP(final com.bytedance.sdk.component.dZO.dZO dzo) {
        if (KW.EW) {
            return;
        }
        if (YB()) {
            PS().execute(new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.MP.5
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            });
        } else {
            com.bytedance.sdk.component.dZO.bTk.NP(dzo);
        }
    }

    public static void EW(final com.bytedance.sdk.component.dZO.dZO dzo) {
        if (KW.EW) {
            return;
        }
        if (YB()) {
            dZO().execute(new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.MP.4
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            });
        } else {
            com.bytedance.sdk.component.dZO.bTk.EW(dzo);
        }
    }

    public static void lc(final com.bytedance.sdk.component.dZO.dZO dzo, int i) {
        if (dzo == null || KW.EW) {
            return;
        }
        if (YB()) {
            Jjt().execute(new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.MP.10
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            });
        } else {
            com.bytedance.sdk.component.dZO.bTk.lc(dzo, i);
        }
    }

    public static void NP(final com.bytedance.sdk.component.dZO.dZO dzo, int i) {
        if (dzo == null || KW.EW) {
            return;
        }
        if (YB()) {
            com.bytedance.sdk.component.dZO.lc.NP np = new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.MP.8
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            };
            np.EW(i);
            Wd().execute(np);
            return;
        }
        com.bytedance.sdk.component.dZO.bTk.NP(dzo, i);
    }

    public static void EW(final com.bytedance.sdk.component.dZO.dZO dzo, int i) {
        if (dzo == null || KW.EW) {
            return;
        }
        if (YB()) {
            com.bytedance.sdk.component.dZO.lc.NP np = new com.bytedance.sdk.component.dZO.lc.NP(dzo.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.MP.6
                @Override // java.lang.Runnable
                public void run() {
                    dzo.run();
                }
            };
            np.EW(i);
            PS().execute(np);
            return;
        }
        com.bytedance.sdk.component.dZO.bTk.EW(dzo, 5, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static bTk.EW NP(String str) {
        char c;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        bTk.EW ew = new bTk.EW();
        str.hashCode();
        switch (str.hashCode()) {
            case -1308979344:
                if (str.equals("express")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3107:
                if (str.equals("ad")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3366:
                if (str.equals("io")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 107332:
                if (str.equals("log")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 108957:
                if (str.equals("net")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 2993840:
                if (str.equals("aidl")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 94416770:
                if (str.equals("cache")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 100313435:
                if (str.equals(AppearanceType.IMAGE)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1236319578:
                if (str.equals("monitor")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return ew.EW(str).EW(2).NP(4).lc(0).EW(10000L).EW(true).oA(-1).Zd(10).NP(false);
            case 1:
                return ew.EW(str).EW(4).NP(4).lc(0).EW(20000L).EW(true).oA(-1).Zd(10).NP(false);
            case 2:
                return ew.EW(str).EW(4).NP(10).lc(0).EW(20000L).EW(true).oA(-1).Zd(10).NP(false);
            case 3:
                return ew.EW(str).EW(4).NP(6).lc(2).EW(20000L).EW(true).oA(-1).Zd(10).NP(false);
            case 4:
                return ew.EW(str).EW(10).NP(10).lc(0).EW(10000L).EW(true).oA(-1).Zd(10).NP(false);
            case 5:
                return ew.EW(str).EW(2).NP(4).lc(0).EW(10000L).EW(true).oA(-1).Zd(10).NP(false);
            case 6:
                return ew.EW(str).EW(0).NP(0).lc(0).EW(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS).EW(true).oA(-1).Zd(20).NP(false);
            case 7:
                return ew.EW(str).EW(3).NP(3).lc(0).EW(20000L).EW(true).oA(-1).Zd(10).NP(false);
            case '\b':
                return ew.EW(str).EW(2).NP(2).lc(0).EW(10000L).EW(true).oA(-1).Zd(10).NP(false);
            default:
                return ew.EW(str).EW(8).NP(16).lc(2).EW(20000L).EW(true).oA(-1).Zd(10).NP(false);
        }
    }

    public static void EW(com.bytedance.sdk.component.dZO.lc.NP np) {
        AJB().execute(np);
    }

    private static boolean EW(com.bytedance.sdk.component.dZO.lc.bTk btk) {
        if (btk != null) {
            return !btk.lc() && com.bytedance.sdk.openadsdk.core.settings.dms.HYR();
        }
        return true;
    }

    private static com.bytedance.sdk.component.dZO.lc.bTk EW(String str, com.bytedance.sdk.component.dZO.lc.bTk btk) {
        bTk.EW EW2 = EW(str);
        if (btk == null) {
            return EW2.EW();
        }
        btk.EW(EW2);
        return btk;
    }

    private static bTk.EW EW(String str) {
        bTk.EW NP2 = NP(str);
        try {
            if (com.bytedance.sdk.openadsdk.core.settings.dms.HYR()) {
                NP2.NP(true);
                JSONObject YG = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().YG();
                JSONObject optJSONObject = YG != null ? YG.optJSONObject(str) : null;
                if (optJSONObject != null) {
                    NP2.NP(true);
                    if (optJSONObject.has("coreSize")) {
                        NP2.EW(optJSONObject.optInt("coreSize"));
                    }
                    if (optJSONObject.has("maxSize")) {
                        NP2.NP(optJSONObject.optInt("maxSize"));
                    }
                    if (optJSONObject.has("createSize")) {
                        NP2.lc(optJSONObject.optInt("createSize"));
                    }
                    if (optJSONObject.has("keepAlive")) {
                        NP2.EW(optJSONObject.optInt("keepAlive"));
                    }
                    if (optJSONObject.has("allowCoreTimeOut")) {
                        NP2.EW(optJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (optJSONObject.has("reportLogThreshold")) {
                        NP2.oA(optJSONObject.optInt("reportLogThreshold"));
                    }
                    if (optJSONObject.has("logTaskCount")) {
                        NP2.Zd(optJSONObject.optInt("logTaskCount"));
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return NP2;
    }
}
