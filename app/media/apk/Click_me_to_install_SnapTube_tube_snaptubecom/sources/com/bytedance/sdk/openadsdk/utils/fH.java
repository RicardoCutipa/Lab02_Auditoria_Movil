package com.bytedance.sdk.openadsdk.utils;

import android.content.SharedPreferences;
/* loaded from: classes2.dex */
public class fH {
    public static boolean EW = EW();

    private static boolean EW() {
        SharedPreferences sharedPreferences;
        try {
            if (com.bytedance.sdk.openadsdk.core.PS.EW() != null && (sharedPreferences = com.bytedance.sdk.openadsdk.core.PS.EW().getSharedPreferences("pag_sp_prop_switch", 0)) != null) {
                return sharedPreferences.getInt("perf_con_use_prop", 1) == 1;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
        }
        return true;
    }

    public static void EW(int i) {
        try {
            SharedPreferences.Editor edit = com.bytedance.sdk.openadsdk.core.PS.EW().getSharedPreferences("pag_sp_prop_switch", 0).edit();
            edit.putInt("perf_con_use_prop", i);
            edit.apply();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
        }
    }
}
