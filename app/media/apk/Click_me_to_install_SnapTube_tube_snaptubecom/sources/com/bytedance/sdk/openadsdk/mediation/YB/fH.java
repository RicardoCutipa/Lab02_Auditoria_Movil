package com.bytedance.sdk.openadsdk.mediation.YB;

import android.text.TextUtils;
import java.util.Map;
/* loaded from: classes.dex */
public class fH {
    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, boolean z) {
        if (lcVar != null && lcVar.kso()) {
            if (jjt == null) {
                lcVar.EW(0.0d);
            }
            String Wd = lcVar.Wd();
            Map<String, String> PVN = jjt.PVN();
            if (TextUtils.isEmpty(Wd)) {
                if (z) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(jjt, lcVar2, lcVar, 40061, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40061));
                }
                lcVar.dZO(com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40061));
                lcVar.EW(0.0d);
            } else if (PVN == null) {
                if (z) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(jjt, lcVar2, lcVar, 40062, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40062));
                }
                lcVar.dZO(com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40062));
                lcVar.EW(0.0d);
            } else {
                String str = PVN.get(Wd);
                if (TextUtils.isEmpty(str)) {
                    if (z) {
                        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(jjt, lcVar2, lcVar, 40062, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40062));
                    }
                    lcVar.EW(0.0d);
                    return;
                }
                try {
                    lcVar.EW(Double.valueOf(str).doubleValue());
                } catch (Exception unused) {
                    lcVar.EW(0.0d);
                }
            }
        }
    }
}
