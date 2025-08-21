package com.bytedance.sdk.openadsdk.core.YB;

import android.content.Context;
import com.bytedance.sdk.component.oIF.lc.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.PS.NP;
import com.bytedance.sdk.openadsdk.PS.lc;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.bTk;
/* loaded from: classes.dex */
public class EW {
    public static boolean EW = false;
    private static final int NP = Integer.parseInt("1371");
    private static long lc = System.currentTimeMillis();

    public static void EW() {
        Context EW2;
        if (!PS.Zd().seu() || EW || (EW2 = PS.EW()) == null) {
            return;
        }
        try {
            lc.EW().NP().EW(EW2, true, new NP(EW2));
            lc.EW().NP().EW(EW2, com.bytedance.sdk.openadsdk.multipro.NP.lc());
            lc = System.currentTimeMillis();
            EW = true;
        } catch (Exception e) {
            ypP.EW("TncHelper", "initTTAdNet: ", e.getMessage());
        }
    }

    public static void NP() {
        if (!EW) {
            return;
        }
        bTk Zd = PS.Zd();
        if (Zd.seu()) {
            long chG = Zd.chG();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - lc >= chG) {
                lc = currentTimeMillis;
                Context EW2 = PS.EW();
                if (EW2 == null) {
                    return;
                }
                dZO.EW().EW(NP, EW2).lc();
            }
        }
    }
}
