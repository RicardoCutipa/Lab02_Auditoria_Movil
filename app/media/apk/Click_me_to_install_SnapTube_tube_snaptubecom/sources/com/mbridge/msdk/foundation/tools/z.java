package com.mbridge.msdk.foundation.tools;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.af;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class z extends j {
    private static String A = "";
    private static Object B = null;
    private static int C = 0;
    private static int D = 0;
    private static String E = "";
    private static String e = "";
    private static String f = "";
    private static int g = -1;
    private static String h = "";
    private static int i = -1;
    private static int j = 0;
    private static String k = "";
    private static int l = -1;
    private static String m = "";
    private static String n = "";

    /* renamed from: o  reason: collision with root package name */
    private static volatile int f301o = -1;
    private static String p = "";
    private static String q = "";
    private static int r = -1;
    private static int s = -1;
    private static int t = 0;
    private static String u = "";
    private static String v = null;
    private static int w = 0;
    private static String x = "";
    private static int y = -1;
    private static int z;

    private static void A() {
        String str = Build.VERSION.RELEASE;
        String h2 = h();
        String str2 = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(h2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Mozilla/5.0 (Linux; Android ");
            sb.append(str);
            sb.append("; ");
            sb.append(h2);
            sb.append(" Build/");
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
            x = sb.toString();
            return;
        }
        x = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    }

    private static long B() {
        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
        if (c != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) c.getSystemService("activity")).getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem;
        }
        return 0L;
    }

    private static String C() {
        String str;
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            str = (String) cls.getMethod("getOsBrand", null).invoke(cls, null);
        } catch (Throwable th) {
            ad.b("SameDiTool", th.getMessage());
            str = null;
        }
        try {
            if (!TextUtils.isEmpty(str) && str.equals("harmony")) {
                jSONObject.put("osType", str);
                Class<?> cls2 = Class.forName("ohos.system.version.SystemVersion");
                jSONObject.put("version", (String) cls2.getMethod("getVersion", null).invoke(cls2, null));
                jSONObject.put("pure_state", Settings.Secure.getInt(com.mbridge.msdk.foundation.controller.c.m().c().getContentResolver(), "pure_mode_state", -1));
                String jSONObject2 = jSONObject.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    jSONObject2 = x.b(jSONObject2);
                }
                h = jSONObject2;
            } else {
                h = "android";
            }
        } catch (Throwable th2) {
            ad.b("SameDiTool", th2.getMessage());
        }
        return h;
    }

    public static String a(Context context, int i2) {
        TelephonyManager telephonyManager;
        if (i2 == 0 || i2 == 9) {
            return "";
        }
        try {
            if (!com.mbridge.msdk.foundation.same.a.z || (telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE)) == null) {
                return "";
            }
            return String.valueOf(telephonyManager.getNetworkType());
        } catch (Throwable th) {
            ad.a("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    public static int b(int i2) {
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 3;
            case 13:
            case 18:
            case 19:
                return 4;
            case 20:
                return 5;
            default:
                return 0;
        }
    }

    public static int c(String str) {
        if (D == 0) {
            D = ai.f(str);
        }
        return D;
    }

    public static int f() {
        try {
        } catch (Throwable th) {
            ad.a("SameDiTool", th.getMessage(), th);
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            Context c = com.mbridge.msdk.foundation.controller.c.m().c();
            long j2 = 0;
            long longValue = ((Long) al.a(c, "FreeRamSize", 0L)).longValue();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - longValue <= 1800000) {
                if (r == -1) {
                }
                return r;
            }
            Context c2 = com.mbridge.msdk.foundation.controller.c.m().c();
            if (c2 != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) c2.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j2 = memoryInfo.availMem;
            }
            r = Long.valueOf((j2 / 1000) / 1000).intValue();
            al.b(c, "FreeRamSize", Long.valueOf(currentTimeMillis));
            return r;
        }
        return 0;
    }

    public static String g() {
        if (TextUtils.isEmpty(x)) {
            f(com.mbridge.msdk.foundation.controller.c.m().c());
        }
        return x;
    }

    public static String h() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MODEL;
    }

    public static String i() {
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA);
        return "";
    }

    public static void j() {
        try {
            Object a = al.a(com.mbridge.msdk.foundation.controller.c.m().c(), MBridgeConstans.SP_GA_ID, "");
            Object a2 = al.a(com.mbridge.msdk.foundation.controller.c.m().c(), MBridgeConstans.SP_GA_ID_LIMIT, 0);
            if (a instanceof String) {
                String str = (String) a;
                if (!TextUtils.isEmpty(str)) {
                    e.a(str);
                }
                if (a2 instanceof Integer) {
                    e.d = ((Integer) a2).intValue();
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                ad.b("SameDiTool", e2.getMessage());
            }
        }
    }

    public static int k() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return Build.VERSION.SDK_INT;
        }
        return -1;
    }

    public static String l() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER;
    }

    public static String m() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static String n() {
        Context c;
        long a;
        long B2;
        String z2;
        String str;
        String str2;
        String str3 = "";
        try {
            c = com.mbridge.msdk.foundation.controller.c.m().c();
            a = y.a();
            B2 = B();
            z2 = z(c);
            str = "app_tki_" + a + "_" + B2 + "_" + z2;
            str2 = (String) al.a(c, str, "");
            try {
            } catch (Exception e2) {
                e = e2;
                str3 = str2;
                e.printStackTrace();
                return str3;
            }
        } catch (Exception e3) {
            e = e3;
        }
        if (TextUtils.isEmpty(str2)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("1", z2);
                jSONObject.put(MBridgeConstans.API_REUQEST_CATEGORY_APP, String.valueOf(B2));
                jSONObject.put("3", String.valueOf(a));
                jSONObject.put("4", "");
                jSONObject.put(CampaignEx.CLICKMODE_ON, "");
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            str3 = a.a(jSONObject.toString());
            al.b(c, str, str3);
            return str3;
        }
        return str2;
    }

    public static int o() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            if (s < 1) {
                try {
                    Context c = com.mbridge.msdk.foundation.controller.c.m().c();
                    long longValue = ((Long) al.a(c, "TotalRamSize", 0L)).longValue();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - longValue <= 1800000) {
                        if (s == -1) {
                        }
                    }
                    s = Long.valueOf((B() / 1000) / 1000).intValue();
                    al.b(c, "TotalRamSize", Long.valueOf(currentTimeMillis));
                } catch (Throwable th) {
                    ad.a("SameDiTool", th.getMessage(), th);
                }
            }
            return s;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.BufferedReader] */
    public static String p() {
        FileReader fileReader;
        Throwable th;
        Exception e2;
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (w > 0) {
            return w + "GB";
        }
        ?? r1 = "/proc/meminfo";
        w = 0;
        try {
            try {
                try {
                    fileReader = new FileReader("/proc/meminfo");
                    try {
                        r1 = new BufferedReader(fileReader, FragmentTransaction.TRANSIT_EXIT_MASK);
                        try {
                            String str = r1.readLine().split("\\s+")[1];
                            r1.close();
                            if (str != null) {
                                w = (int) Math.ceil(new Float(Float.valueOf(str).floatValue() / 1048576.0f).doubleValue());
                            }
                            try {
                                fileReader.close();
                            } catch (IOException unused) {
                            }
                            r1.close();
                        } catch (Exception e3) {
                            e2 = e3;
                            ad.a("SameDiTool", e2.getMessage(), e2);
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (r1 != 0) {
                                r1.close();
                            }
                            return w + "GB";
                        } catch (Throwable th2) {
                            th = th2;
                            ad.a("SameDiTool", th.getMessage(), th);
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (r1 != 0) {
                                r1.close();
                            }
                            return w + "GB";
                        }
                    } catch (Exception e4) {
                        e2 = e4;
                        r1 = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        r1 = 0;
                    }
                } catch (Throwable th4) {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th4;
                }
            } catch (Exception e6) {
                fileReader = null;
                e2 = e6;
                r1 = 0;
            } catch (Throwable th5) {
                fileReader = null;
                th = th5;
                r1 = 0;
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return w + "GB";
    }

    public static int q(Context context) {
        if (context == null) {
            return z;
        }
        int i2 = z;
        if (i2 == 0) {
            try {
                int i3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                z = i3;
                return i3;
            } catch (Exception e2) {
                e2.printStackTrace();
                return -1;
            }
        }
        return i2;
    }

    public static int r() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int s() {
        return y;
    }

    public static int t() {
        if (C == 0) {
            C = ai.e();
        }
        return C;
    }

    public static int u() {
        return l;
    }

    public static String v() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            if (TextUtils.isEmpty(p)) {
                int r2 = r();
                p = r2 + "";
            }
            return p;
        }
        return "";
    }

    private static void x(final Context context) {
        try {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.z.2
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    try {
                        str = WebSettings.getDefaultUserAgent(context);
                    } catch (Throwable unused) {
                        str = null;
                    }
                    try {
                        if (!TextUtils.isEmpty(str) && !str.equals(z.x)) {
                            String unused2 = z.x = str;
                            z.y(context);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(Context context) {
        try {
            al.b(context, "mbridge_ua", x);
        } catch (Throwable th) {
            ad.a("SameDiTool", th.getMessage(), th);
        }
    }

    public static Object b(String str) {
        if (B == null) {
            B = ai.g(str);
        }
        return B;
    }

    public static String e(Context context) {
        if (context == null) {
            return q;
        }
        try {
            if (TextUtils.isEmpty(q)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                q = str;
                return str;
            }
            return q;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String s(Context context) {
        Locale locale;
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(k)) {
            if (context == null) {
                return "en-US";
            }
            try {
                if (context.getResources() == null || context.getResources().getConfiguration() == null || (locale = context.getResources().getConfiguration().locale) == null) {
                    return "en-US";
                }
                String languageTag = locale.toLanguageTag();
                k = languageTag;
                return languageTag;
            } catch (Throwable th) {
                ad.a("SameDiTool", th.getMessage());
                k = "en-US";
            }
        }
        return k;
    }

    public static int u(Context context) {
        if (g == -1) {
            g = ai.c(context, "com.tencent.mm") ? 1 : 0;
        }
        return g;
    }

    public static String w() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.BRAND;
    }

    private static String z(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(f)) {
                    f = ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getSimOperatorName();
                }
            } else {
                f = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f = "";
        }
        return f;
    }

    public static void d(final Context context) {
        if (context == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                e.b(context);
            } else {
                new Handler(context.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.z.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.b(context);
                    }
                });
            }
        } catch (Exception e2) {
            ad.a("SameDiTool", "", e2);
        }
    }

    public static int i(Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) && context != null) {
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap h2 = h(context);
                return h2.get("width") == null ? displayMetrics.widthPixels : ((Integer) h2.get("width")).intValue();
            } catch (Exception e2) {
                e2.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    public static String k(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(n)) {
                    if (context == null) {
                        n = "";
                        return m;
                    }
                    String simOperator = ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getSimOperator();
                    if (ai.j(simOperator)) {
                        n = simOperator.substring(Math.min(3, simOperator.length()));
                    }
                }
            } else {
                n = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            n = "";
        }
        return n;
    }

    public static int r(Context context) {
        Configuration configuration;
        return (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || configuration.orientation != 2) ? 1 : 2;
    }

    public static int y() {
        if (i == -1) {
            i = ai.f() ? 1 : 0;
        }
        return i;
    }

    public static void c(int i2) {
        l = i2;
    }

    public static int g(Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) && context != null) {
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap h2 = h(context);
                return h2.get("height") == null ? displayMetrics.heightPixels : ((Integer) h2.get("height")).intValue();
            } catch (Exception e2) {
                e2.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    public static HashMap h(Context context) {
        HashMap hashMap = new HashMap();
        if (context == null) {
            return hashMap;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            hashMap.put("height", Integer.valueOf(displayMetrics.heightPixels));
            hashMap.put("width", Integer.valueOf(displayMetrics.widthPixels));
        } catch (Exception e2) {
            ad.a("SameDiTool", e2.getMessage(), e2);
        }
        return hashMap;
    }

    public static int l(Context context) {
        try {
            final Context c = com.mbridge.msdk.foundation.controller.c.m().c();
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (c == null) {
                    return f301o;
                }
                if (f301o != -1) {
                    Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.z.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                ConnectivityManager connectivityManager = (ConnectivityManager) c.getSystemService("connectivity");
                                if (connectivityManager != null && com.mbridge.msdk.foundation.same.a.z) {
                                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                    if (activeNetworkInfo == null) {
                                        int unused = z.f301o = 0;
                                    } else if (activeNetworkInfo.getType() == 1) {
                                        int unused2 = z.f301o = 9;
                                    } else {
                                        TelephonyManager telephonyManager = (TelephonyManager) c.getSystemService(AttributeType.PHONE);
                                        if (telephonyManager == null) {
                                            int unused3 = z.f301o = 0;
                                        } else {
                                            int unused4 = z.f301o = z.b(telephonyManager.getNetworkType());
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                ad.a("SameDiTool", e2.getMessage(), e2);
                                int unused5 = z.f301o = 0;
                            }
                        }
                    };
                    if (com.mbridge.msdk.foundation.same.f.b.f().getActiveCount() < 1) {
                        com.mbridge.msdk.foundation.same.f.b.f().execute(runnable);
                    }
                    return f301o;
                }
                f301o = 0;
                return f301o;
            }
            return f301o;
        } catch (Exception e2) {
            ad.a("SameDiTool", e2.getMessage(), e2);
            f301o = 0;
            return f301o;
        }
    }

    public static String m(Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) && context != null) {
            try {
                return Settings.System.getString(context.getContentResolver(), "time_12_24");
            } catch (Exception e2) {
                ad.a("SameDiTool", e2.getMessage(), e2);
                return "";
            } catch (Throwable th) {
                ad.a("SameDiTool", th.getMessage(), th);
                return "";
            }
        }
        return "";
    }

    public static int t(Context context) {
        if (context == null) {
            return t;
        }
        if (t == 0) {
            try {
                t = context.getApplicationInfo().targetSdkVersion;
            } catch (Exception e2) {
                ad.b("SameDiTool", e2.getMessage());
            }
        }
        return t;
    }

    public static String x() {
        try {
        } catch (Throwable th) {
            ad.a("SameDiTool", th.getMessage(), th);
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_OTHER)) {
            return "";
        }
        if (TextUtils.isEmpty(u)) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.z.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String unused = z.u = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }).start();
            return u;
        }
        return u;
    }

    public static int q() {
        try {
        } catch (Exception e2) {
            j = 0;
            ad.b("SameDiTool", e2.getMessage());
        }
        if (af.a.a.a("v_a_d_p", false)) {
            if (ai.h()) {
                j = 1;
            } else if (ai.i()) {
                j = 2;
            } else {
                j = 0;
            }
            return j;
        }
        return 0;
    }

    public static boolean v(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static String a(String str, Context context) {
        try {
        } catch (Exception e2) {
            ad.a("SameDiTool", e2.getMessage(), e2);
        }
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        if (!TextUtils.isEmpty(str) && context != null) {
            e = context.getPackageManager().getInstallerPackageName(str);
            ad.a("SameDiTool", "PKGSource:" + e);
        }
        return e;
    }

    public static void o(Context context) {
        try {
            e.a(context);
            v();
            e(context);
            p(context);
            q(context);
            r(context);
            h();
            w();
            s(context);
            x();
            com.mbridge.msdk.foundation.same.a.B = false;
            com.mbridge.msdk.foundation.same.a.z = ai.a("android.permission.ACCESS_NETWORK_STATE", context);
            t(context);
            C();
            e.e();
            com.mbridge.msdk.foundation.same.f.b.g().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.z.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.mbridge.msdk.f.c.a();
                    } catch (Exception e2) {
                        ad.b("SameDiTool", e2.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            ad.b("SameDiTool", th.getMessage());
        }
    }

    public static String j(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(m)) {
                    if (context == null) {
                        m = "";
                        return "";
                    }
                    String simOperator = ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getSimOperator();
                    if (ai.j(simOperator)) {
                        m = simOperator.substring(0, Math.min(3, simOperator.length()));
                    }
                }
            } else {
                m = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            m = "";
        }
        return m;
    }

    public static String f(Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            if (TextUtils.isEmpty(x)) {
                try {
                    x = al.a(context, "mbridge_ua", "").toString();
                } catch (Throwable th) {
                    ad.a("SameDiTool", th.getMessage(), th);
                }
            }
            try {
                if (Looper.myLooper() == Looper.getMainLooper() && !MBridgeConstans.DNT_GUA_ON_UI) {
                    if (TextUtils.isEmpty(x)) {
                        try {
                            x = WebSettings.getDefaultUserAgent(context);
                        } catch (Throwable unused) {
                        }
                        if (TextUtils.isEmpty(x)) {
                            Constructor declaredConstructor = WebSettings.class.getDeclaredConstructor(Context.class, WebView.class);
                            declaredConstructor.setAccessible(true);
                            x = ((WebSettings) declaredConstructor.newInstance(context, null)).getUserAgentString();
                            declaredConstructor.setAccessible(false);
                            if (TextUtils.isEmpty(x)) {
                                x = new WebView(context).getSettings().getUserAgentString();
                            }
                            if (TextUtils.isEmpty(x)) {
                                A();
                            }
                        }
                    } else {
                        x(context);
                    }
                } else {
                    if (TextUtils.isEmpty(x)) {
                        A();
                    }
                    x(context);
                }
            } catch (Throwable th2) {
                ad.a("SameDiTool", th2.getMessage(), th2);
            }
            y(context);
            return x;
        }
        return null;
    }

    public static String n(Context context) {
        FileReader fileReader;
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(v)) {
            return v;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    fileReader = new FileReader("/proc/meminfo");
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader, FragmentTransaction.TRANSIT_EXIT_MASK);
                        try {
                            String formatFileSize = Formatter.formatFileSize(context, Long.valueOf(bufferedReader2.readLine().split("\\s+")[1]).longValue() * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
                            v = formatFileSize;
                            try {
                                bufferedReader2.close();
                            } catch (IOException e2) {
                                ad.a("SameDiTool", e2.getMessage(), e2);
                            }
                            try {
                                fileReader.close();
                            } catch (IOException e3) {
                                ad.a("SameDiTool", e3.getMessage(), e3);
                            }
                            return formatFileSize;
                        } catch (IOException e4) {
                            e = e4;
                            bufferedReader = bufferedReader2;
                            ad.a("SameDiTool", e.getMessage(), e);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e5) {
                                    ad.a("SameDiTool", e5.getMessage(), e5);
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return "";
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            ad.a("SameDiTool", th.getMessage(), th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    ad.a("SameDiTool", e6.getMessage(), e6);
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return "";
                        }
                    } catch (IOException e7) {
                        e = e7;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e8) {
                    ad.a("SameDiTool", e8.getMessage(), e8);
                    return "";
                }
            } catch (IOException e9) {
                e = e9;
                fileReader = null;
            } catch (Throwable th3) {
                th = th3;
                fileReader = null;
            }
        } catch (Throwable th4) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e10) {
                    ad.a("SameDiTool", e10.getMessage(), e10);
                }
            }
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (IOException e11) {
                    ad.a("SameDiTool", e11.getMessage(), e11);
                }
            }
            throw th4;
        }
    }

    public static String p(Context context) {
        if (context == null) {
            return A;
        }
        try {
            if (TextUtils.isEmpty(A)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                A = str;
                return str;
            }
            return A;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
