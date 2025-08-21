package com.bytedance.sdk.openadsdk.mediation.EW.EW;

import android.content.Context;
import java.util.Map;
/* loaded from: classes.dex */
public class Zd extends com.bytedance.sdk.openadsdk.mediation.EW.oA {
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oA seu;

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void EW(Context context, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np = this.bTk;
        if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.bTk) {
            this.seu = ((com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.bTk) np).NP();
        } else if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oA) {
            this.seu = (com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oA) np;
        } else {
            EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW("ClassCastException：load ad fail mGMAdSlotFullVideo is not GMAdSlotInterstitialFull or GMAdSlotInterstitial"));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public String dZO() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void seu() {
    }
}
