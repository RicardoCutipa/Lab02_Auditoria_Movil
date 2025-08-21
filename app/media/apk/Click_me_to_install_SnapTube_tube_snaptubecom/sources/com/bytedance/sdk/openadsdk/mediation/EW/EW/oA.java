package com.bytedance.sdk.openadsdk.mediation.EW.EW;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import java.util.Map;
/* loaded from: classes.dex */
public class oA extends com.bytedance.sdk.openadsdk.mediation.EW.oA {
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF seu;

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void EW(Context context, Map<String, Object> map) {
        String str;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np = this.bTk;
        if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF) {
            this.seu = (com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF) np;
            Bundle EW = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(this.oIF, oA(), this.NP.xW(), map);
            if (!EW.containsKey("adn_slot_id")) {
                EW.putString("adn_slot_id", Zd());
            }
            YB yb = this.lc;
            if (yb != null) {
                str = yb.ypP();
            } else {
                str = "";
            }
            this.dZO.loadNativeAd(new PAGMNativeAdConfiguration(context, str, EW, com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(this.dZO, map), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().AJB(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().ypP(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().YB(), com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(map)), new PAGMAdLoadCallback<PAGMNativeAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.EW.EW.oA.1
                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                /* renamed from: EW */
                public void onSuccess(PAGMNativeAd pAGMNativeAd) {
                    oA.this.EW(new com.bytedance.sdk.openadsdk.mediation.lc.lc(pAGMNativeAd));
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                    oA.this.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            });
            return;
        }
        EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW("ClassCastException：load ad fail mGMAdSlotNative is not GMAdSlotNative"));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public String dZO() {
        try {
            return this.dZO.getSDKVersionInfo();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void seu() {
    }
}
