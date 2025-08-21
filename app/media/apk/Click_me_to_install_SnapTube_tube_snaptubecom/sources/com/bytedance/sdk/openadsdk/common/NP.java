package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.WDI;
/* loaded from: classes.dex */
public class NP {
    private static String EW;

    public static String EW() {
        return "open_news";
    }

    public static String NP() {
        return "1371";
    }

    public static String Zd() {
        return WDI.oIF();
    }

    public static String bTk() {
        return com.bytedance.sdk.component.utils.Jjt.oIF(com.bytedance.sdk.openadsdk.core.PS.EW());
    }

    public static String lc() {
        return BuildConfig.VERSION_NAME;
    }

    public static String oA() {
        return com.bytedance.sdk.openadsdk.core.seu.NP().bTk();
    }

    public static String oIF() {
        try {
            if (!TextUtils.isEmpty(EW)) {
                return EW;
            }
            String EW2 = com.bytedance.sdk.openadsdk.core.seu.EW("sdk_app_sha1", 259200000L);
            EW = EW2;
            if (EW(EW2)) {
                return EW;
            }
            String EW3 = com.bytedance.sdk.component.utils.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW());
            EW = EW3;
            if (!EW(EW3)) {
                return "";
            }
            String upperCase = EW.toUpperCase();
            EW = upperCase;
            com.bytedance.sdk.openadsdk.core.seu.EW("sdk_app_sha1", upperCase);
            return EW;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String EW(Context context) {
        return com.bytedance.sdk.openadsdk.core.ypP.EW(context);
    }

    private static boolean EW(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split(":")) == null || split.length < 20) {
            return false;
        }
        for (String str2 : split) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
