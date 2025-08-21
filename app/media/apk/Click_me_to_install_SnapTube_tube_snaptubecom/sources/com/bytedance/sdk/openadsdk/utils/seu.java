package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
/* loaded from: classes2.dex */
public class seu {
    public static void EW(String str) {
        EW("any_door_id", str);
    }

    private static String NP(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String EW() {
        return NP("any_door_id", null);
    }

    private static void EW(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW((String) null, str, str2);
        } catch (Throwable unused) {
        }
    }
}
