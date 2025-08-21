package com.bytedance.sdk.openadsdk.mediation.EW.lc;

import android.util.Log;
/* loaded from: classes.dex */
public class EW {
    static boolean EW = true;
    private static boolean NP = false;
    private static int lc = 4;

    public static void EW(int i) {
        lc = i;
    }

    public static boolean NP() {
        return NP;
    }

    public static void Zd(String str, String str2, Throwable th) {
        if (NP()) {
            if (!(str2 == null && th == null) && lc <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public static void lc(String str, String str2, Throwable th) {
        if (NP()) {
            if (!(str2 == null && th == null) && lc <= 4) {
                Log.i(str, str2, th);
            }
        }
    }

    public static void oA(String str, String str2, Throwable th) {
        if (NP()) {
            if (!(str2 == null && th == null) && lc <= 6) {
                Log.e(str, str2, th);
            }
        }
    }

    public static void EW() {
        NP = true;
        EW(3);
    }

    public static void NP(String str, String str2, Throwable th) {
        if (NP()) {
            if (!(str2 == null && th == null) && lc <= 3) {
                Log.d(str, str2, th);
            }
        }
    }

    public static void EW(String str, String str2, Throwable th) {
        if (NP()) {
            if (!(str2 == null && th == null) && lc <= 2) {
                Log.v(str, str2, th);
            }
        }
    }

    public static void Zd(String str, Object... objArr) {
        if (NP() && objArr != null && lc <= 5) {
            Log.w(str, EW(objArr));
        }
    }

    public static void lc(String str, Object... objArr) {
        if (NP() && objArr != null && lc <= 4) {
            Log.i(str, EW(objArr));
        }
    }

    public static void oA(String str, Object... objArr) {
        if (NP() && objArr != null && lc <= 6) {
            Log.e(str, EW(objArr));
        }
    }

    public static void NP(String str, Object... objArr) {
        if (NP() && objArr != null && lc <= 3) {
            Log.d(str, EW(objArr));
        }
    }

    public static void EW(String str, Object... objArr) {
        if (NP() && objArr != null && lc <= 2) {
            Log.v(str, EW(objArr));
        }
    }

    public static void Zd(String str, String str2) {
        if (NP() && str2 != null && lc <= 6) {
            Log.e(str, str2);
        }
    }

    public static void lc(String str, String str2) {
        if (NP() && str2 != null && lc <= 5) {
            Log.w(str, str2);
        }
    }

    public static void NP(String str) {
        if (NP()) {
            NP("Logger", str);
        }
    }

    public static void EW(String str) {
        if (NP()) {
            EW("Logger", str);
        }
    }

    public static void NP(String str, String str2) {
        if (NP() && str2 != null && lc <= 4) {
            Log.i(str, str2);
        }
    }

    public static void lc(String str) {
        if (NP()) {
            Zd("Logger", str);
        }
    }

    public static void EW(String str, String str2) {
        if (NP() && str2 != null && lc <= 3) {
            Log.d(str, str2);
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
