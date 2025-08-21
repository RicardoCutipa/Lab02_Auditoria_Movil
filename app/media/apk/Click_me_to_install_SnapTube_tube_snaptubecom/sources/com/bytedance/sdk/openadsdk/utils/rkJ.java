package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes2.dex */
public class rkJ {
    public static boolean EW = false;
    public static boolean NP = false;
    private static int bTk = Integer.MAX_VALUE;
    private static String oA;
    private static final CharSequence lc = "amigo";
    private static final CharSequence Zd = "funtouch";
    private static final ConcurrentHashMap<String, String> oIF = new ConcurrentHashMap<>();

    /* loaded from: classes2.dex */
    public static class EW implements Callable<String> {
        private final String EW;

        public EW(String str) {
            this.EW = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: EW */
        public String call() throws Exception {
            String str = (String) rkJ.oIF.get(this.EW);
            if (str == null) {
                String lc = rkJ.lc(this.EW);
                if (lc != null) {
                    rkJ.oIF.put(this.EW, lc);
                }
                return lc;
            }
            return str;
        }
    }

    public static String AJB() {
        if (YB()) {
            return "eui_" + Zd("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String EW() {
        if (!TextUtils.isEmpty(oA)) {
            return oA;
        }
        String EW2 = com.bytedance.sdk.openadsdk.core.seu.EW("sdk_local_rom_info", 604800000L);
        oA = EW2;
        if (TextUtils.isEmpty(EW2)) {
            String Ps = Ps();
            oA = Ps;
            com.bytedance.sdk.openadsdk.core.seu.EW("sdk_local_rom_info", Ps);
        }
        return oA;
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

    private static String Ps() {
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
        if (!TextUtils.isEmpty(dms)) {
            return dms;
        }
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
        if (!TextUtils.isEmpty(AJB)) {
            return AJB;
        }
        return Build.DISPLAY;
    }

    public static boolean UtC() {
        if (bTk == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String oIF2 = WDI.oIF("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(oIF2)) {
                bTk = 1;
            } else {
                bTk = 0;
            }
        }
        if (bTk != 1) {
            return false;
        }
        return true;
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
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(lc)) {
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
            String oIF2 = WDI.oIF("ro.build.version.kllkrom");
            return "coloros_" + Zd(oIF2) + "_" + Build.DISPLAY;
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
        if (!TextUtils.isEmpty(Zd2) && Zd2.toLowerCase().contains(Zd)) {
            return true;
        }
        return false;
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
        Process exec;
        String str2 = "";
        Process process = null;
        try {
            try {
                try {
                    exec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
                    } catch (IllegalThreadStateException unused) {
                        bufferedReader = null;
                    }
                } catch (IOException e) {
                    com.bytedance.sdk.component.utils.ypP.EW("ToolUtils", "Exception while closing InputStream", e);
                }
            } catch (Throwable th2) {
                bufferedReader = null;
                th = th2;
            }
        } catch (IllegalThreadStateException unused2) {
            bufferedReader = null;
        }
        try {
            str2 = bufferedReader.readLine();
            exec.exitValue();
            bufferedReader.close();
        } catch (IllegalThreadStateException unused3) {
            process = exec;
            try {
                process.destroy();
            } catch (Throwable unused4) {
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            return str2;
        } catch (Throwable th3) {
            th = th3;
            try {
                com.bytedance.sdk.component.utils.ypP.EW("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                return str2;
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        com.bytedance.sdk.component.utils.ypP.EW("ToolUtils", "Exception while closing InputStream", e2);
                    }
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String Zd(java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = com.bytedance.sdk.openadsdk.utils.rkJ.oIF
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Ld
            return r1
        Ld:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L35
            com.bytedance.sdk.openadsdk.utils.rkJ$EW r1 = new com.bytedance.sdk.openadsdk.utils.rkJ$EW     // Catch: java.lang.Throwable -> L34
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L34
            com.bytedance.sdk.component.dZO.oIF r4 = new com.bytedance.sdk.component.dZO.oIF     // Catch: java.lang.Throwable -> L34
            r2 = 5
            r3 = 2
            r4.<init>(r1, r2, r3)     // Catch: java.lang.Throwable -> L34
            com.bytedance.sdk.openadsdk.utils.rkJ$1 r1 = new com.bytedance.sdk.openadsdk.utils.rkJ$1     // Catch: java.lang.Throwable -> L34
            java.lang.String r2 = "_getSystemPropertyTask"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L34
            com.bytedance.sdk.openadsdk.utils.MP.NP(r1)     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L34
            r2 = 1
            java.lang.Object r4 = r4.get(r2, r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L34
            goto L36
        L34:
        L35:
            r4 = r0
        L36:
            if (r4 != 0) goto L39
            goto L3a
        L39:
            r0 = r4
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.rkJ.Zd(java.lang.String):java.lang.String");
    }

    public static boolean EW(String str) {
        if (TextUtils.isEmpty(str)) {
            str = Wd();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || fg();
    }
}
