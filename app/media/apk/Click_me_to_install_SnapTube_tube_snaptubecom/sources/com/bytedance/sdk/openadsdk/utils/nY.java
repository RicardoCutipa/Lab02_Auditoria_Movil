package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public class nY {
    private static final Map<String, nY> EW = new HashMap();
    private SharedPreferences NP;

    private nY(String str, Context context) {
        if (context != null) {
            this.NP = context.getSharedPreferences(str, 0);
        }
    }

    public static nY EW(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, nY> map = EW;
        nY nYVar = map.get(str);
        if (nYVar == null) {
            nY nYVar2 = new nY(str, context);
            map.put(str, nYVar2);
            return nYVar2;
        }
        return nYVar;
    }

    public String EW(String str, String str2) {
        try {
            return this.NP.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void EW(String str) {
        try {
            this.NP.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
