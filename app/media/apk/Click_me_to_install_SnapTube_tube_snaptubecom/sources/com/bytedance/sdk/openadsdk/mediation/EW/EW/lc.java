package com.bytedance.sdk.openadsdk.mediation.EW.EW;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import java.util.Map;
/* loaded from: classes.dex */
public class lc extends com.bytedance.sdk.openadsdk.mediation.EW.oA {
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd seu;

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void EW(Context context, Map<String, Object> map) {
        String str;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np = this.bTk;
        if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.bTk) {
            this.seu = ((com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.bTk) np).EW();
        } else if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd) {
            this.seu = (com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd) np;
        } else {
            EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW("ClassCastException：load ad fail mGMAdSlotFullVideo is not GMAdSlotInterstitialFull or GMAdSlotFullVideo"));
        }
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
        this.dZO.loadInterstitialAd(new PAGMInterstitialAdConfiguration(context, str, EW, com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(this.dZO, map), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().AJB(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().ypP(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().YB(), com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(map)), new PAGMAdLoadCallback<PAGMInterstitialAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.EW.EW.lc.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            /* renamed from: EW */
            public void onSuccess(PAGMInterstitialAd pAGMInterstitialAd) {
                lc.this.EW(new com.bytedance.sdk.openadsdk.mediation.lc.lc(pAGMInterstitialAd));
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                lc.this.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public String dZO() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void seu() {
    }
}
