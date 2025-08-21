package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.AJB;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public class ypP implements com.bytedance.sdk.openadsdk.oem.EW {
    private static final ypP EW = new ypP();
    private static com.bytedance.sdk.openadsdk.component.reward.EW.EW NP;
    private static boolean lc;

    public static void EW(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        com.bytedance.sdk.openadsdk.core.model.phC drW = ew.NP.drW();
        if (drW == null || !drW.EW()) {
            return;
        }
        NP = ew;
        IPMiBroadcastReceiver EW2 = IPMiBroadcastReceiver.EW(ew.kso);
        if (EW2 != null) {
            EW2.EW(EW);
        }
    }

    public static void NP() {
        lc = true;
    }

    public static void EW() {
        if (NP == null) {
            return;
        }
        NP = null;
        IPMiBroadcastReceiver EW2 = IPMiBroadcastReceiver.EW(com.bytedance.sdk.openadsdk.core.PS.EW());
        if (EW2 != null) {
            EW2.EW();
        }
        lc = false;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.EW
    public void EW(String str, final int i) {
        com.bytedance.sdk.openadsdk.core.model.lc XN;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = NP;
        if (ew == null || (XN = ew.NP.XN()) == null) {
            return;
        }
        String lc2 = XN.lc();
        if (TextUtils.isEmpty(lc2) || !lc2.equals(str)) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ypP.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                boolean z;
                if (ypP.NP != null && (i2 = i) > 0 && i2 <= 5) {
                    boolean z2 = true;
                    if (i2 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ypP.lc) {
                        ypP.NP.qcH.Zd();
                        HashMap hashMap = new HashMap();
                        hashMap.put("click_scence", 4);
                        com.bytedance.sdk.openadsdk.Zd.lc.EW("click", ypP.NP.NP, new AJB.EW().EW(), ypP.NP.oA, true, (Map<String, Object>) hashMap, 1);
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        ypP.EW();
                    }
                }
            }
        });
    }
}
