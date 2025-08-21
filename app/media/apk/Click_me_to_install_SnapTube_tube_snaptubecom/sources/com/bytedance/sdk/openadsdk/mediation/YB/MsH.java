package com.bytedance.sdk.openadsdk.mediation.YB;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.Locale;
import java.util.TimeZone;
/* loaded from: classes.dex */
public class MsH {
    private static String EW = null;
    private static String NP = null;
    private static String Zd = "ToolUtils";
    private static String lc;

    public static synchronized String EW() {
        String str;
        synchronized (MsH.class) {
            try {
                if (TextUtils.isEmpty(EW) && com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW() != null) {
                    EW = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW().getPackageName();
                }
                str = EW;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static synchronized String NP() {
        String str;
        synchronized (MsH.class) {
            try {
                if (TextUtils.isEmpty(NP) && com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW() != null) {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW().getPackageManager().getPackageInfo(EW(), 0);
                    NP = String.valueOf(packageInfo.versionCode);
                    lc = packageInfo.versionName;
                }
                str = NP;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static String Zd() {
        String str;
        try {
            str = System.getProperty("http.agent");
        } catch (Exception unused) {
            str = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(";");
        if (lastIndexOf != -1 && str.length() > lastIndexOf) {
            int i = lastIndexOf + 1;
            String substring = str.substring(0, i);
            String substring2 = str.substring(i);
            str = substring.concat(" " + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(substring2);
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt > 31 && charAt < 127) {
                sb.append(charAt);
            } else {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            }
        }
        return sb.toString();
    }

    public static synchronized String lc() {
        String str;
        synchronized (MsH.class) {
            try {
                if (TextUtils.isEmpty(lc) && com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW() != null) {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW().getPackageManager().getPackageInfo(EW(), 0);
                    NP = String.valueOf(packageInfo.versionCode);
                    lc = packageInfo.versionName;
                }
                str = lc;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static String oA() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(Zd, e.toString());
            return "";
        }
    }
}
