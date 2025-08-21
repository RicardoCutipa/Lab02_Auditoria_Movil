package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ypP {
    private static String EW;
    private static String NP;
    private static boolean Zd;
    private static String lc;

    public static String EW(Context context) {
        if (!TextUtils.isEmpty(EW)) {
            return EW;
        }
        bTk(context);
        return EW;
    }

    public static String NP(Context context) {
        if (NP == null && !Zd) {
            synchronized (ypP.class) {
                try {
                    if (!Zd) {
                        oA(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    private static Context Zd(Context context) {
        if (context == null) {
            return PS.EW();
        }
        return context;
    }

    private static void bTk(Context context) {
        Context Zd2 = Zd(context);
        if (Zd2 == null) {
            return;
        }
        String NP2 = lc.EW(Zd2).NP("abcd", (String) null);
        if (!TextUtils.isEmpty(NP2)) {
            try {
                JSONObject jSONObject = new JSONObject(NP2);
                int optInt = jSONObject.optInt("cypher", -1);
                String optString = jSONObject.optString("message");
                if (optInt == 3) {
                    String lc2 = com.bytedance.sdk.component.utils.EW.lc(optString);
                    if (!TextUtils.isEmpty(lc2)) {
                        EW = new JSONObject(lc2).optString("abcd");
                        EW();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_WIFI_STATE"})
    @SuppressLint({"HardwareIds"})
    private static void oA(Context context) {
        Context Zd2;
        if (Zd || (Zd2 = Zd(context)) == null) {
            return;
        }
        NP = String.valueOf(Build.TIME);
        lc = lc.EW(Zd2).NP("uuid", (String) null);
        Zd = true;
    }

    public static String lc(Context context) {
        if (TextUtils.isEmpty(lc) && !Zd) {
            synchronized (ypP.class) {
                try {
                    if (!Zd) {
                        oA(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lc;
    }

    public static void EW(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(EW)) {
                EW = str;
            }
            EW();
        }
        if (TextUtils.isEmpty(EW)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.AJB.lc.NP(EW);
        YB.EW(EW);
    }

    public static String NP() {
        Locale locale;
        LocaleList localeList;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                localeList = LocaleList.getDefault();
                locale = localeList.get(0);
            } else {
                locale = Locale.getDefault();
            }
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String locale2 = locale.toString();
            if (locale.toString().length() >= 5) {
                locale2 = locale2.substring(0, 5);
            }
            if (Locale.SIMPLIFIED_CHINESE.toString().equals(locale2)) {
                return "zh";
            }
            return "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void EW() {
        if (TextUtils.isEmpty(EW)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.MP.NP(new com.bytedance.sdk.component.dZO.dZO("update_did") { // from class: com.bytedance.sdk.openadsdk.core.ypP.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(SiteExtractLog.INFO_TIME, SystemClock.elapsedRealtime());
                    jSONObject.put("abcd", ypP.EW);
                    lc.EW(PS.EW()).EW("abcd", com.bytedance.sdk.component.utils.EW.EW(jSONObject).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }
}
