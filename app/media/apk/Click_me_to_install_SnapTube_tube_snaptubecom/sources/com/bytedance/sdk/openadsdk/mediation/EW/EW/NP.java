package com.bytedance.sdk.openadsdk.mediation.EW.EW;

import android.content.Context;
import java.util.Map;
/* loaded from: classes.dex */
public class NP extends com.bytedance.sdk.openadsdk.mediation.EW.oA {
    private Context AJB;
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.lc seu;

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void EW(Context context, Map<String, Object> map) {
        this.AJB = context;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np = this.bTk;
        if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.lc) {
            this.seu = (com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.lc) np;
        } else {
            EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW("ClassCastException：load ad fail mGMAdSlotDraw is not GMAdSlotDraw"));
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
