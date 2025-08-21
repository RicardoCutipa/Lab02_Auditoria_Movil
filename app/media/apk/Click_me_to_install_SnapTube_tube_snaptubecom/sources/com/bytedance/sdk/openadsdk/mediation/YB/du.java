package com.bytedance.sdk.openadsdk.mediation.YB;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class du {
    private static final CharSequence lc = "sony";
    private static final CharSequence Zd = "amigo";
    private static final CharSequence oA = "funtouch";
    private static final ExecutorService bTk = com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW("romutils", 2, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.mediation.YB.du.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });
    public static boolean EW = false;
    public static boolean NP = false;

    /* loaded from: classes.dex */
    public static class EW implements Callable<String> {
        private final String EW;

        public EW(String str) {
            this.EW = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: EW */
        public String call() throws Exception {
            long currentTimeMillis = System.currentTimeMillis();
            String lc = du.lc(this.EW);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("RomUtils", "property:" + lc + ",getSystemProperty use time :" + currentTimeMillis2);
            if (!TextUtils.isEmpty(lc)) {
                try {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc("RomUtils", "SP-getPropertyFromSP:".concat(String.valueOf(lc)));
                    fg.EW("rom_info", com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).EW("rom_property_info", lc);
                } catch (Throwable unused) {
                }
            }
            return lc;
        }
    }

    public static String AJB() {
        if (YB()) {
            return "eui_" + Zd("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String EW() {
        if (Jjt()) {
            return Mw();
        }
        if (oA()) {
            return ypP();
        }
        if (NP()) {
            return PS();
        }
        if (UtC()) {
            return du();
        }
        String dms = dms();
        if (TextUtils.isEmpty(dms)) {
            if (oIF()) {
                return bTk();
            }
            if (dZO()) {
                return seu();
            }
            if (Zd()) {
                return lc();
            }
            String AJB = AJB();
            return !TextUtils.isEmpty(AJB) ? AJB : Build.DISPLAY;
        }
        return dms;
    }

    public static boolean Jjt() {
        if (!"smartisan".equalsIgnoreCase(Build.MANUFACTURER) && !"smartisan".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return true;
    }

    public static String Mw() {
        if (Jjt()) {
            try {
                return "smartisan_".concat(String.valueOf(Zd("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String PS() {
        String str = Build.DISPLAY;
        if (str != null && str.toLowerCase().contains("flyme")) {
            return str;
        }
        return "";
    }

    public static boolean UtC() {
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo")) {
            return true;
        }
        return false;
    }

    public static String Wd() {
        return Zd("ro.build.version.emui");
    }

    public static boolean YB() {
        if (!TextUtils.isEmpty(Zd("ro.letv.release.version"))) {
            return true;
        }
        return false;
    }

    public static boolean Zd() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static String bTk() {
        return Zd("ro.vivo.os.build.display.id") + "_" + Zd("ro.vivo.product.version");
    }

    public static boolean dZO() {
        String str = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(Zd)) {
            return true;
        }
        return false;
    }

    public static String dms() {
        String Wd = Wd();
        if (Wd != null && Wd.toLowerCase().contains("emotionui")) {
            return Wd + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String du() {
        if (UtC()) {
            return "coloros_" + Zd("ro.build.version.opporom") + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static boolean fg() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String lc() {
        return Zd("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean oA() {
        if (!NP) {
            try {
                Class.forName("miui.os.Build");
                EW = true;
                NP = true;
                return true;
            } catch (Exception unused) {
                NP = true;
            }
        }
        return EW;
    }

    public static boolean oIF() {
        String Zd2 = Zd("ro.vivo.os.build.display.id");
        if (!TextUtils.isEmpty(Zd2) && Zd2.toLowerCase().contains(oA)) {
            return true;
        }
        return false;
    }

    private static String phC() {
        try {
            String NP2 = fg.EW("rom_info", com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).NP("rom_property_info", "");
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("RomUtils", "get Property From SP...=".concat(String.valueOf(NP2)));
            return NP2;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String seu() {
        return Build.DISPLAY + "_" + Zd("ro.gn.sv.version");
    }

    public static String ypP() {
        if (oA()) {
            return "miui_" + Zd("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    public static boolean NP() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lc(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String str2 = "";
        try {
            Process exec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
            try {
                str2 = bufferedReader.readLine();
                exec.destroy();
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA("ToolUtils", "Exception while closing InputStream", e);
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                try {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                    return str2;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e2) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA("ToolUtils", "Exception while closing InputStream", e2);
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    private static String Zd(String str) {
        String str2;
        try {
            str2 = phC();
            try {
                if (TextUtils.isEmpty(str2)) {
                    FutureTask futureTask = new FutureTask(new EW(str));
                    bTk.execute(futureTask);
                    str2 = (String) futureTask.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str2 = "";
        }
        return str2 == null ? "" : str2;
    }

    public static boolean EW(String str) {
        if (TextUtils.isEmpty(str)) {
            str = Wd();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || fg();
    }
}
