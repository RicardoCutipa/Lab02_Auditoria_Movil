package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Looper;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import o.e05;
import o.vz1;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class WDI {
    public static Integer EW;
    private static String Jjt;
    private static String Wd;
    private static final HashSet<String> YB;
    private static final byte[] dms;
    private static final byte[] ypP;
    private static final ExecutorService NP = Executors.newSingleThreadExecutor();
    private static volatile boolean lc = false;
    private static final AtomicInteger Zd = new AtomicInteger(0);
    private static volatile String oA = "";
    private static final ReentrantLock bTk = new ReentrantLock();
    private static String oIF = null;
    private static String dZO = null;
    private static String seu = null;
    private static final HashSet<String> AJB = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* renamed from: com.bytedance.sdk.openadsdk.utils.WDI$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(WDI.oA)) {
                    com.bytedance.sdk.component.seu.Zd zd = new com.bytedance.sdk.component.seu.Zd(com.bytedance.sdk.openadsdk.core.PS.EW());
                    zd.setWebViewClient(new Zd.EW());
                    String unused = WDI.oA = zd.getUserAgentString();
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", "", e);
            } catch (NoClassDefFoundError e2) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", "", e2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class EW implements Callable<String> {
        private final int EW;

        public EW(int i) {
            this.EW = i;
        }

        private String NP() {
            String str;
            Throwable th;
            try {
                str = System.getProperty("http.agent");
                if (str != null) {
                    try {
                        if (!"unKnow".equals(str)) {
                            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_ua_data", "android_system_ua", str);
                            } else {
                                com.bytedance.sdk.openadsdk.core.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW()).EW("android_system_ua", str);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.component.utils.ypP.EW("getUA", "e:" + th.getMessage());
                        return str;
                    }
                }
            } catch (Throwable th3) {
                str = "unKnow";
                th = th3;
            }
            return str;
        }

        private synchronized String lc() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.WDI.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = WDI.rHn();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", e.getMessage());
            }
            return strArr[0];
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: EW */
        public synchronized String call() throws Exception {
            String str;
            try {
                str = "unKnow";
                int i = this.EW;
                if (i == 1) {
                    str = lc();
                } else if (i == 2) {
                    str = NP();
                }
            } catch (Throwable th) {
                throw th;
            }
            return str;
        }
    }

    /* loaded from: classes2.dex */
    public static class NP {
        public final ComponentName EW;
        public final int NP;

        public NP(ComponentName componentName, int i) {
            this.EW = componentName;
            this.NP = i;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        YB = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
        EW = null;
        ypP = new byte[]{108, 111, 97, 100, 105, 110, 103};
        dms = new byte[]{97, 114, 98, 105, 116, 114, 97, 103, 101};
    }

    public static long AJB() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static void EW(@NonNull com.bytedance.sdk.openadsdk.core.model.UtC utC, @NonNull View view) {
    }

    public static String Jjt() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static int Mw() {
        try {
            String id = TimeZone.getDefault().getID();
            if (AJB.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id != null && id.startsWith("Europe/")) {
                return 4;
            }
            if (id != null && id.startsWith("America/")) {
                if (!YB.contains(id)) {
                    return 5;
                }
            }
            return 3;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    public static boolean NP(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int PS() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static String UtC() {
        int i = -PS();
        if (i >= 0) {
            return "Etc/GMT+".concat(String.valueOf(i));
        }
        return "Etc/GMT".concat(String.valueOf(i));
    }

    public static String Wd() {
        int Mw = Mw();
        if (Mw == 1 || Mw == 2) {
            return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json";
        }
        return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    private static boolean XiW() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean Zd(int i) {
        return i == 4;
    }

    public static boolean bTk(int i) {
        return i == 6;
    }

    public static String dZO() {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) com.bytedance.sdk.openadsdk.core.PS.EW().getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            if (j > 0) {
                return String.valueOf(j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String dms() {
        return String.format("https://%s", "log.byteoversea.com/service/2/app_log_test/");
    }

    public static boolean du() {
        if (Zd.get() == 1) {
            return true;
        }
        return false;
    }

    public static String fg() {
        String str = Wd;
        if (TextUtils.isEmpty(str)) {
            String str2 = new String(ypP);
            Wd = str2;
            return str2;
        }
        return str;
    }

    public static int lc(Context context, Intent intent) {
        if (intent == null) {
            return 0;
        }
        try {
            return context.getPackageManager().queryIntentActivities(intent, 65536).size();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean oA(int i) {
        return i == 5;
    }

    public static int oIF(int i) {
        if (i != 1) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        return i;
                    }
                    return 5;
                }
                return 4;
            }
            return 1;
        }
        return 0;
    }

    public static String phC() {
        String str = Jjt;
        if (TextUtils.isEmpty(str)) {
            String str2 = new String(dms);
            Jjt = str2;
            return str2;
        }
        return str;
    }

    public static /* synthetic */ String rHn() {
        return rkJ();
    }

    private static String rkJ() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.PS.EW());
            webView.setWebViewClient(new Zd.EW());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                    com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    com.bytedance.sdk.openadsdk.core.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW()).EW("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    public static String seu() {
        return lc("MemTotal");
    }

    public static boolean ypP() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static long YB() {
        try {
            if (XiW()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return statFs.getBlockCount() * statFs.getBlockSize();
            }
            return 0L;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    public static String Zd() {
        return rHn.EW();
    }

    public static synchronized String bTk() {
        String str;
        synchronized (WDI.class) {
            try {
                if (TextUtils.isEmpty(dZO) && com.bytedance.sdk.openadsdk.core.PS.EW() != null) {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.PS.EW().getPackageManager().getPackageInfo(oA(), 0);
                    dZO = String.valueOf(packageInfo.versionCode);
                    seu = packageInfo.versionName;
                }
                str = dZO;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static void dms(Context context) {
        try {
            AtomicInteger atomicInteger = Zd;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean isEnabled = accessibilityManager.isEnabled();
            boolean isTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (isEnabled && isTouchExplorationEnabled) {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.Wd.lc.EW().lc();
                return;
            }
            atomicInteger.set(2);
        } catch (Exception unused) {
            Zd.set(2);
        }
    }

    public static synchronized String oA() {
        String str;
        Context EW2;
        synchronized (WDI.class) {
            try {
                if (TextUtils.isEmpty(oIF) && (EW2 = com.bytedance.sdk.openadsdk.core.PS.EW()) != null) {
                    oIF = EW2.getPackageName();
                }
                str = oIF;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static synchronized String oIF() {
        String str;
        synchronized (WDI.class) {
            try {
                if (TextUtils.isEmpty(seu) && com.bytedance.sdk.openadsdk.core.PS.EW() != null) {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.PS.EW().getPackageManager().getPackageInfo(oA(), 0);
                    dZO = String.valueOf(packageInfo.versionCode);
                    seu = packageInfo.versionName;
                }
                str = seu;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static boolean seu(Context context) {
        if (context == null) {
            return false;
        }
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    private static String ypP(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", bTk()).toString();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", e.getMessage());
            return str;
        }
    }

    public static Intent EW(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static long Zd(Context context) {
        return com.bytedance.sdk.openadsdk.core.lc.EW(context).NP("free_internal_storage", 0L).longValue();
    }

    @NonNull
    public static NP NP(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
            ActivityInfo activityInfo = queryIntentActivities.get(0).activityInfo;
            if (activityInfo != null && !TextUtils.isEmpty(activityInfo.packageName) && !TextUtils.isEmpty(activityInfo.name)) {
                return new NP(new ComponentName(activityInfo.packageName, activityInfo.name), queryIntentActivities.size());
            }
            return new NP(null, queryIntentActivities.size());
        }
        return new NP(null, 0);
    }

    public static int Wd(Context context) {
        List<ResolveInfo> queryIntentActivities;
        Integer num = EW;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        int size = queryIntentActivities.size();
        EW = Integer.valueOf(size);
        return size;
    }

    public static String Zd(String str) {
        return EW(str, false);
    }

    public static boolean lc(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                com.bytedance.sdk.component.utils.NP.EW(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean seu(String str) {
        if (com.bytedance.sdk.openadsdk.core.Wd.oA()) {
            return true;
        }
        com.bytedance.sdk.component.utils.ypP.NP("You must use method '" + str + "' after initialization, please check.");
        return false;
    }

    public static int AJB(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", th.getMessage());
            return -1;
        }
    }

    public static boolean Zd(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        return utC != null && utC.ktR() == 3 && utC.oKp() && (utC.XDO() == 4 || utC.XDO() == 5);
    }

    public static boolean dZO(Context context) {
        if (context != null) {
            return !(context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30);
        }
        throw new IllegalArgumentException("params context is null");
    }

    public static long oA(Context context) {
        return com.bytedance.sdk.openadsdk.core.lc.EW(context).NP("total_sdcard_storage", 0L).longValue();
    }

    public static void AJB(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.ypP.NP("You should use method '" + str + "' on the asynchronous thread,it may cause anr, please check.");
    }

    public static long YB(Context context) {
        int i = -1;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                i = context.getApplicationInfo().minSdkVersion;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", th.getMessage());
        }
        return i;
    }

    public static String oA(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.bytedance.sdk.openadsdk.core.PS.Zd().DF();
        }
        if (!TextUtils.isEmpty(str)) {
            return !str.startsWith("http") ? Format.DOWNLOAD_HTTPS.concat(str) : str;
        } else if (Mw() == 2) {
            return "https://log.sgsnssdk.com/service/2/app_log/";
        } else {
            return "https://log-mva.isnssdk.com/service/2/app_log/";
        }
    }

    public static int ypP(Context context) {
        return oIF(com.bytedance.sdk.component.utils.rHn.EW(context, 0L));
    }

    public static boolean EW(Context context, Intent intent) {
        return lc(context, intent) > 0;
    }

    public static boolean EW() {
        return (com.bytedance.sdk.openadsdk.core.Jjt.EW() == null || com.bytedance.sdk.openadsdk.core.Jjt.EW().Zd()) ? false : true;
    }

    public static String lc(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    return "open_ad";
                }
                if (i != 7) {
                    if (i != 8) {
                        return "embeded_ad";
                    }
                    return "fullscreen_interstitial_ad";
                }
                return "rewarded_video";
            }
            return "interaction";
        }
        return "banner_ad";
    }

    public static String EW(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 7) {
                                return null;
                            }
                            return "rewarded_video";
                        }
                        return "fullscreen_interstitial_ad";
                    }
                    return "open_ad";
                }
                return "interaction";
            }
            return "banner_ad";
        }
        return "embeded_ad";
    }

    public static int bTk(Context context) {
        return com.bytedance.sdk.openadsdk.core.lc.EW(context).NP("is_root", -1);
    }

    public static void dZO(final String str) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW();
        com.bytedance.sdk.openadsdk.Wd.lc.EW("reportMultiLog", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.utils.WDI.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                if (!WDI.lc && com.bytedance.sdk.openadsdk.core.PS.Zd().vx()) {
                    boolean unused = WDI.lc = true;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error", str);
                    return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("reportMultiLog").NP(jSONObject.toString());
                }
                return null;
            }
        });
    }

    public static String oIF(@NonNull Context context) {
        Locale locale;
        LocaleList locales;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locales = context.getResources().getConfiguration().getLocales();
                locale = locales.get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static boolean bTk(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean dZO(int i) {
        if (i <= 0) {
            return false;
        }
        return i >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i;
    }

    public static String NP(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 7) {
                                return "unknow";
                            }
                            return "rewarded_video_landingpage";
                        }
                        return "fullscreen_interstitial_ad";
                    }
                    return "splash_ad_landingpage";
                }
                return "interaction_landingpage";
            }
            return "banner_ad_landingpage";
        }
        return "embeded_ad_landingpage";
    }

    public static String lc() {
        if (!TextUtils.isEmpty(oA)) {
            return oA;
        }
        com.bytedance.sdk.openadsdk.multipro.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW());
        String EW2 = com.bytedance.sdk.openadsdk.core.seu.EW("sdk_local_web_ua", (long) SignalManager.TWENTY_FOUR_HOURS_MILLIS);
        oA = EW2;
        if (TextUtils.isEmpty(EW2)) {
            ReentrantLock reentrantLock = bTk;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(oA)) {
                            oA = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.PS.EW());
                        }
                        com.bytedance.sdk.openadsdk.core.seu.EW("sdk_local_web_ua", oA);
                        reentrantLock.unlock();
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", "", e);
                        bTk.unlock();
                        return oA;
                    } catch (NoClassDefFoundError e2) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", "", e2);
                        bTk.unlock();
                        return oA;
                    }
                }
            } catch (Throwable th) {
                bTk.unlock();
                throw th;
            }
        }
        return oA;
    }

    public static String oIF(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    public static String EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC == null) {
            return null;
        }
        try {
            return lc(utC.Kps());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int EW(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c = 3;
                    break;
                }
                break;
            case 564365438:
                if (str.equals("cache_splash_ad")) {
                    c = 4;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 2;
            case 1:
                return 7;
            case 2:
            case 4:
                return 4;
            case 3:
                return 5;
            case 5:
                return 3;
            default:
                return 1;
        }
    }

    public static String EW(Context context) {
        String NP2 = com.bytedance.sdk.openadsdk.core.lc.EW(context).NP("total_memory", (String) null);
        if (NP2 == null || NP(NP2) <= 0) {
            NP2 = lc("MemTotal");
            if (NP(NP2) <= 0) {
                NP2 = dZO();
            }
            com.bytedance.sdk.openadsdk.core.lc.EW(context).EW("total_memory", NP2);
        }
        return NP2;
    }

    public static int NP(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC == null) {
            return -1;
        }
        int Kps = utC.Kps();
        int i = 1;
        if (Kps != 1) {
            if (Kps != 3) {
                if (Kps != 5) {
                    i = 7;
                    if (Kps != 7) {
                        return Kps != 8 ? -1 : 5;
                    }
                }
                return i;
            }
            return 4;
        }
        return 2;
    }

    public static String NP() {
        String NP2;
        String str = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW());
        try {
            NP2 = com.bytedance.sdk.openadsdk.multipro.NP.lc() ? com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("sp_multi_ua_data", "android_system_ua", "unKnow") : com.bytedance.sdk.openadsdk.core.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW()).NP("android_system_ua", "unKnow");
        } catch (Exception unused) {
        }
        if (NP2 == null || "unKnow".equals(NP2)) {
            FutureTask futureTask = new FutureTask(new EW(2));
            NP.execute(futureTask);
            str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
            com.bytedance.sdk.component.utils.ypP.EW("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str)));
            return str;
        }
        return NP2;
    }

    public static String EW(@NonNull String str, boolean z) {
        String str2;
        String nY = com.bytedance.sdk.openadsdk.core.PS.Zd().nY();
        if (TextUtils.isEmpty(nY)) {
            int Mw = Mw();
            if (Mw == 1) {
                str2 = Format.DOWNLOAD_HTTPS + "pangolin16.sgsnssdk.com" + str;
            } else if (Mw == 2) {
                str2 = Format.DOWNLOAD_HTTPS + "pangolin16.sgsnssdk.com" + str;
            } else {
                str2 = Format.DOWNLOAD_HTTPS + "pangolin16.isnssdk.com" + str;
            }
            if (!z) {
                return DF.EW(str2);
            }
            return ypP(str2);
        }
        String str3 = Format.DOWNLOAD_HTTPS + nY + str;
        if (DF.EW() && !z) {
            str3 = DF.EW(str3);
        }
        return z ? ypP(str3) : str3;
    }

    public static long NP(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String lc(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String readLine;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", th.getMessage());
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            return null;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused3) {
                                }
                            }
                        }
                    }
                } while (!readLine.contains(str));
                if (readLine == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused4) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused5) {
                    }
                    return null;
                }
                String str2 = readLine.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused6) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused7) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static String NP(Context context) {
        return com.bytedance.sdk.openadsdk.core.lc.EW(context).NP("total_memory", MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }

    public static JSONObject EW(boolean z, com.bytedance.sdk.openadsdk.core.model.UtC utC, long j, long j2, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, utC.QK());
            jSONObject.put("load_time", j);
            e05 kso = utC.kso();
            if (kso != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, kso.F());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, kso.L());
            }
            if (!z) {
                jSONObject.put("error_code", j2);
                if (TextUtils.isEmpty(str)) {
                    str = "unknown";
                }
                jSONObject.put("error_message", str);
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", "getVideoDownload json error", e);
        }
        return jSONObject;
    }

    public static long lc(Context context) {
        return com.bytedance.sdk.openadsdk.core.lc.EW(context).NP("total_internal_storage", 0L).longValue();
    }

    public static JSONObject EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, long j, vz1 vz1Var) {
        if (utC == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, utC.QK());
            jSONObject.put("buffers_time", j);
            e05 kso = utC.kso();
            if (kso != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, kso.F());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, kso.L());
            }
            EW(jSONObject, vz1Var);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", "getVideoAction json error", e);
        }
        return jSONObject;
    }

    public static boolean lc(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC == null) {
            return true;
        }
        int NP2 = com.bytedance.sdk.openadsdk.core.PS.Zd().NP(utC.KO());
        int lc2 = com.bytedance.sdk.component.utils.Jjt.lc(com.bytedance.sdk.openadsdk.core.PS.EW());
        if (NP2 != 1) {
            if (NP2 == 2) {
                return oA(lc2) || Zd(lc2) || bTk(lc2);
            } else if (NP2 != 3) {
                return NP2 != 5 || Zd(lc2) || bTk(lc2);
            } else {
                return false;
            }
        }
        return Zd(lc2);
    }

    private static void EW(JSONObject jSONObject, vz1 vz1Var) {
        if (jSONObject.has(CampaignEx.JSON_KEY_VIDEO_RESOLUTION) || vz1Var == null) {
            return;
        }
        try {
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(vz1Var.Zd()), Integer.valueOf(vz1Var.oA())));
        } catch (Throwable unused) {
        }
    }

    public static void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, String str) {
        if (utC != null) {
            try {
                String eZ = utC.eZ();
                if (TextUtils.isEmpty(eZ) && utC.XS() != null && utC.XS().lc() == 1 && !TextUtils.isEmpty(utC.XS().NP())) {
                    eZ = utC.XS().NP();
                }
                String str2 = eZ;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.xW.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), str2, utC, EW(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static void EW(String str, String str2, Context context) {
        int i;
        if (TextUtils.isEmpty(str2) || !seu(context)) {
            return;
        }
        int length = str2.length();
        int i2 = 1;
        if (length % 3572 == 0) {
            i = length / 3572;
        } else {
            i = (length / 3572) + 1;
        }
        int i3 = 3572;
        int i4 = 0;
        while (i2 <= i) {
            if (i3 < length) {
                Log.d(str, i + "-" + i2 + ":" + str2.substring(i4, i3));
                i2++;
                i4 = i3;
                i3 += 3572;
            } else {
                Log.d(str, i + "-" + i2 + ":" + str2.substring(i4));
                return;
            }
        }
    }

    public static void EW(StringBuilder sb, String str, String str2) {
        int indexOf;
        if (sb == null || TextUtils.isEmpty(str) || (indexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(indexOf, str.length() + indexOf, str2);
    }

    public static com.bytedance.sdk.openadsdk.common.Zd EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, com.bytedance.sdk.component.seu.Zd zd, Context context, String str) {
        int XDO = utC.XDO();
        if (utC.oKp() && (XDO == 1 || XDO == 3)) {
            zd.EW(true, (View) new com.bytedance.sdk.openadsdk.common.lc(context));
            return new com.bytedance.sdk.openadsdk.common.Zd(utC, zd, str, false);
        }
        return null;
    }

    public static void EW(JSONObject jSONObject) {
        int intValue;
        try {
            Pair<String, Long> Zd2 = com.bytedance.sdk.openadsdk.core.seu.Zd("oem_store");
            int i = -1;
            if (Zd2 != null && ((intValue = Integer.valueOf((String) Zd2.first).intValue()) != -2 || System.currentTimeMillis() - ((Long) Zd2.second).longValue() < com.bytedance.sdk.openadsdk.fg.EW.EW("oem_store_state_time", 259200000))) {
                i = intValue;
            }
            jSONObject.put("oem_store", i);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", th.getMessage());
        }
    }

    public static void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, com.bytedance.sdk.component.seu.Zd zd) {
        com.bytedance.sdk.openadsdk.core.model.oA AJB2;
        if (utC == null || zd == null) {
            return;
        }
        int XDO = utC.XDO();
        if (utC.oKp()) {
            if ((XDO == 2 || XDO == 3 || XDO == 5) && (AJB2 = utC.AJB()) != null) {
                zd.EW(true, AJB2.Zd(), AJB2.oA(), AJB2.bTk(), AJB2.oIF(), AJB2.lc());
            }
        }
    }

    public static int EW(WebView webView) {
        if (webView == null) {
            return -1;
        }
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            int size = copyBackForwardList.getSize();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                if (itemAtIndex != null) {
                    String url = itemAtIndex.getUrl();
                    if (!arrayList.contains(url)) {
                        arrayList.add(url);
                    }
                }
            }
            return arrayList.indexOf(webView.getUrl()) + 1;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.ToolUtils", th.toString());
            return -1;
        }
    }

    public static JSONObject EW(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("is_sb", !TextUtils.isEmpty(adSlot.getBidAdm()));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
