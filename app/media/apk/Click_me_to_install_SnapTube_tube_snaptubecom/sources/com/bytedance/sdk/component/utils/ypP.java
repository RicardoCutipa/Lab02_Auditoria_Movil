package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
/* loaded from: classes.dex */
public class ypP {
    private static boolean EW = false;
    private static int NP = 4;
    private static String Zd = "";
    private static com.bytedance.sdk.component.EW lc;

    public static void EW(String str) {
        Zd = str;
    }

    public static void NP() {
        EW = true;
        EW(3);
    }

    public static boolean Zd() {
        return EW;
    }

    public static void lc() {
        EW = false;
        EW(7);
    }

    public static void EW(int i) {
        NP = i;
    }

    public static boolean EW() {
        return NP <= 3;
    }

    public static void NP(String str) {
        if (EW) {
            EW("Logger", str);
        }
    }

    public static String lc(String str) {
        if (TextUtils.isEmpty(Zd)) {
            return str;
        }
        return EW("[" + Zd + "]-[" + str + "]");
    }

    public static void EW(String str, String str2) {
        if (lc != null) {
            lc(str);
        }
        if (EW && str2 != null && NP <= 6) {
            Log.e(lc(str), str2);
        }
    }

    public static String NP(String str, String str2) {
        if (TextUtils.isEmpty(Zd)) {
            return str;
        }
        return EW(str2 + "]-[" + str);
    }

    public static void EW(String str, String str2, String str3, Throwable th) {
        if (EW) {
            EW(NP(str, str2), str3, th);
        }
    }

    public static void EW(String str, String str2, Throwable th) {
        if (lc != null) {
            lc(str);
        }
        if (EW) {
            if (!(str2 == null && th == null) && NP <= 6) {
                Log.e(lc(str), str2, th);
            }
        }
    }

    public static void EW(String str, Object... objArr) {
        if (lc != null) {
            lc(str);
            EW(objArr);
        }
        if (EW && objArr != null && NP <= 6) {
            Log.e(lc(str), EW(objArr));
        }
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
