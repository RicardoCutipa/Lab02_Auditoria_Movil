package com.bytedance.sdk.openadsdk.Wd;

import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.openadsdk.Wd.EW.oA;
import com.bytedance.sdk.openadsdk.Zd.EW.bTk;
import com.bytedance.sdk.openadsdk.core.rHn;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class EW {
    public static void EW() {
        if (MP.oA()) {
            MP.EW(new dZO("DailyTaskHelper") { // from class: com.bytedance.sdk.openadsdk.Wd.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    EW.lc();
                }
            });
        } else {
            lc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lc() {
        com.bytedance.sdk.openadsdk.Zd.EW.EW.NP();
        oA.lc();
        bTk.EW();
        rHn.EW();
    }
}
