package com.bytedance.sdk.openadsdk.mediation.EW.EW;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdConfiguration;
import java.util.Map;
/* loaded from: classes.dex */
public class oIF extends com.bytedance.sdk.openadsdk.mediation.EW.oA {
    public seu seu;

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA
    public void EW(Context context, Map<String, Object> map) {
        String str;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np = this.bTk;
        if (np instanceof seu) {
            this.seu = (seu) np;
        } else {
            EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW("ClassCastException：load ad fail mGMAdSlotSplash is not GMAdSlotSplash"));
        }
        Bundle EW = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(this.oIF, oA(), this.NP.xW(), map);
        if (!EW.containsKey("adn_slot_id")) {
            EW.putString("adn_slot_id", Zd());
        }
        Jjt jjt = this.NP;
        if (jjt != null) {
            EW.putInt("max_timeout", jjt.uZU());
        }
        YB yb = this.lc;
        if (yb != null) {
            str = yb.ypP();
        } else {
            str = "";
        }
        this.dZO.loadAppOpenAd(new PAGMAppOpenAdConfiguration(context, str, EW, com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(this.dZO, map), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().AJB(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().ypP(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().YB(), com.bytedance.sdk.openadsdk.mediation.EW.EW.EW(map)), new PAGMAdLoadCallback<PAGMAppOpenAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.EW.EW.oIF.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            /* renamed from: EW */
            public void onSuccess(PAGMAppOpenAd pAGMAppOpenAd) {
                oIF.this.EW(new com.bytedance.sdk.openadsdk.mediation.lc.lc(pAGMAppOpenAd));
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                oIF.this.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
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
