package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import android.util.Log;
/* loaded from: classes2.dex */
public class fg {
    private static boolean EW = false;

    public static void EW() {
        EW = true;
    }

    public static void NP() {
        EW = false;
    }

    private static String Zd(String str, String str2) {
        if (TextUtils.isEmpty("PangleSDK-6469")) {
            return str;
        }
        return EW(str2 + "]-[" + str);
    }

    public static void lc(String str, String str2) {
        if (!EW || str2 == null) {
            return;
        }
        Log.e(EW(str), str2);
    }

    public static void EW(String str, String str2, Object... objArr) {
        EW(Zd(str, str2), objArr);
    }

    public static void NP(String str, String str2) {
        if (EW && str2 != null) {
            Log.i(EW(str), str2);
        }
    }

    public static void EW(String str, String str2) {
        if (EW && str2 != null) {
            Log.d(EW(str), str2);
        }
    }

    public static void NP(String str, String str2, Object... objArr) {
        NP(Zd(str, str2), objArr);
    }

    public static void EW(String str, Object... objArr) {
        if (EW && objArr != null) {
            Log.d(EW(str), EW(objArr));
        }
    }

    public static void NP(String str, Object... objArr) {
        if (EW && objArr != null) {
            Log.e(EW(str), EW(objArr));
        }
    }

    private static String EW(String str) {
        if (TextUtils.isEmpty("PangleSDK-6469")) {
            return str;
        }
        return EW("[PangleSDK-6469]-[" + str + "]");
    }

    private static String EW(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append(obj.toString());
                } else {
                    sb.append(" null ");
                }
                sb.append(" ");
            }
            return sb.toString();
        }
        return "";
    }
}
