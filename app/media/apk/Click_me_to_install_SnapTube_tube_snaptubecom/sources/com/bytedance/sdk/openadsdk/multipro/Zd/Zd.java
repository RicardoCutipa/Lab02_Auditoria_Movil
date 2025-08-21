package com.bytedance.sdk.openadsdk.multipro.Zd;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.NP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.seu;
/* loaded from: classes.dex */
public class Zd {
    private static boolean EW() {
        return PS.EW() == null;
    }

    private static String NP(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    public static void EW(String str, String str2, Boolean bool) {
        if (EW()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW.EW(NP(str), str2, bool);
        } else {
            EW(NP(str), str2, bool);
        }
    }

    public static String NP(String str, String str2, String str3) {
        if (EW()) {
            return str3;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return EW.NP(NP(str), str2, str3);
        }
        return EW.EW(PS.EW(), NP(str), str2, str3);
    }

    public static void EW(String str, String str2, Long l) {
        if (EW()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW.EW(NP(str), str2, l);
        } else {
            EW(NP(str), str2, l);
        }
    }

    public static void EW(String str, String str2, String str3) {
        if (EW()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW.EW(NP(str), str2, str3);
        } else {
            EW(NP(str), str2, str3);
        }
    }

    public static void EW(String str, String str2, Integer num) {
        if (EW()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW.EW(NP(str), str2, num);
        } else {
            EW(NP(str), str2, num);
        }
    }

    public static int EW(String str, String str2, int i) {
        if (EW()) {
            return i;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return EW.EW(NP(str), str2, i);
        }
        return EW.EW(PS.EW(), NP(str), str2, i);
    }

    public static boolean EW(String str, String str2, boolean z) {
        if (EW()) {
            return z;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return EW.EW(NP(str), str2, z);
        }
        return EW.EW(PS.EW(), NP(str), str2, z);
    }

    public static long EW(String str, String str2, long j) {
        if (EW()) {
            return j;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return EW.EW(NP(str), str2, j);
        }
        return EW.EW(PS.EW(), NP(str), str2, j);
    }

    public static void EW(String str, String str2) {
        if (EW()) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                EW.NP(NP(str), str2);
            } else {
                NP.NP(PS.EW(), NP(str), str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void EW(String str) {
        if (EW()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW.EW(NP(str));
        } else {
            NP.NP(PS.EW(), NP(str));
        }
    }

    private static <T> void EW(String str, String str2, T t) {
        String EW = EW.EW(str, str2);
        if (seu.oIF(EW)) {
            NP.lc NP = com.bytedance.sdk.component.NP.EW(PS.EW(), NP(EW)).NP();
            NP.EW(NP, str2, (Object) t);
            NP.apply();
            return;
        }
        SharedPreferences EW2 = NP.EW(PS.EW(), NP(EW));
        if (EW2 == null) {
            return;
        }
        SharedPreferences.Editor edit = EW2.edit();
        NP.EW(edit, str2, t);
        edit.apply();
    }
}
