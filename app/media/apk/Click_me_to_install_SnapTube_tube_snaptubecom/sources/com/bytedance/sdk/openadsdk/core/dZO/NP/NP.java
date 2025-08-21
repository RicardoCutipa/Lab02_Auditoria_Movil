package com.bytedance.sdk.openadsdk.core.dZO.NP;

import android.content.Context;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
/* loaded from: classes.dex */
public class NP {
    public static boolean EW = false;
    private static int NP = Integer.parseInt("1371");

    public static void EW() {
        Context EW2;
        if (EW || (EW2 = PS.EW()) == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.dZO.EW.EW.EW(EW2, true, new EW(EW2));
            com.bytedance.sdk.openadsdk.core.dZO.EW.EW.EW(EW2, com.bytedance.sdk.openadsdk.multipro.NP.lc());
            EW = true;
        } catch (Exception e) {
            ypP.EW("TncHelper", "initTTAdNet: ", e.getMessage());
        }
    }
}
