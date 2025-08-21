package com.bytedance.sdk.openadsdk.Wd.NP;

import com.bytedance.sdk.component.dZO.lc;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.Wd.NP;
import com.bytedance.sdk.openadsdk.core.PS;
/* loaded from: classes.dex */
public class EW implements lc {
    @Override // com.bytedance.sdk.component.dZO.lc
    public void EW(final com.bytedance.sdk.component.dZO.NP.EW ew) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW();
        com.bytedance.sdk.openadsdk.Wd.lc.EW("stats_sdk_thread_num", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.NP.EW.1
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                com.bytedance.sdk.component.dZO.NP.EW ew2;
                if (!PS.Zd().vx() || (ew2 = ew) == null || ew2.EW() == null) {
                    return null;
                }
                return Zd.NP().EW("stats_sdk_thread_num").NP(ew.EW().toString());
            }
        });
    }
}
